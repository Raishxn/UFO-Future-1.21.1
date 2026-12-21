package com.raishxn.ufo.event;

import com.raishxn.ufo.util.UfoText;

import com.raishxn.ufo.UfoMod;
import com.raishxn.ufo.datagen.ModDataComponents;
import com.raishxn.ufo.item.custom.*;
import net.minecraft.ChatFormatting;
import net.minecraft.core.BlockPos;
import net.minecraft.core.component.DataComponents; // Novo Import
import net.minecraft.core.registries.Registries; // Novo Import
import net.minecraft.network.chat.Component;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.damagesource.DamageSource;
import net.minecraft.world.damagesource.DamageTypes;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.effect.MobEffects;
import net.minecraft.world.entity.item.ItemEntity;
import net.minecraft.world.entity.monster.Enemy;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.crafting.RecipeType;
import net.minecraft.world.item.crafting.SingleRecipeInput;
import net.minecraft.world.item.crafting.SmeltingRecipe;
import net.minecraft.world.item.enchantment.Enchantments; // Novo Import
import net.minecraft.world.item.enchantment.ItemEnchantments; // Novo Import
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.state.BlockState;
import net.neoforged.bus.api.EventPriority;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.neoforge.event.entity.living.LivingDeathEvent;
import net.neoforged.neoforge.event.entity.living.LivingIncomingDamageEvent;
import net.neoforged.neoforge.event.level.BlockEvent;

import java.util.List;
import java.util.Optional;

@EventBusSubscriber(modid = UfoMod.MOD_ID)
public class ModEvents {

    // --- PICKAXE AND HAMMER LOGIC (Block Break & Auto-Smelt) ---
    @SubscribeEvent
    public static void onBlockBreak(BlockEvent.BreakEvent event) {
        Player player = event.getPlayer();
        if (player == null || player.level().isClientSide) return;
        ItemStack stack = player.getMainHandItem();

        // Aplica tanto para Pickaxe quanto para Hammer
        if (stack.getItem() instanceof UfoEnergyPickaxeItem || stack.getItem() instanceof HammerItem) {

            // Lógica de Fortuna Progressiva (Apenas Pickaxe)
            if (stack.getItem() instanceof UfoEnergyPickaxeItem) {
                int currentFortune = stack.getOrDefault(ModDataComponents.PROGRESSIVE_FORTUNE.get(), 0);

                // Limite de nível 100 (ou ajuste conforme necessário)
                if (currentFortune < 300) {
                    int newFortune = currentFortune + 1;

                    // 1. Atualiza o componente customizado (para o seu controle interno e HUD)
                    stack.set(ModDataComponents.PROGRESSIVE_FORTUNE.get(), newFortune);

                    // 2. [CORREÇÃO] Aplica o Encantamento Vanilla REAL no item
                    // Isso faz o jogo entender que o item tem Fortuna X para o cálculo de drops
                    var registry = player.level().registryAccess().lookupOrThrow(Registries.ENCHANTMENT);
                    var fortuneEnchant = registry.getOrThrow(Enchantments.FORTUNE);

                    // Pega os encantamentos atuais, cria uma versão mutável, atualiza a Fortuna e salva de volta
                    ItemEnchantments.Mutable enchantmentsMap = new ItemEnchantments.Mutable(stack.getOrDefault(DataComponents.ENCHANTMENTS, ItemEnchantments.EMPTY));
                    enchantmentsMap.set(fortuneEnchant, newFortune);

                    stack.set(DataComponents.ENCHANTMENTS, enchantmentsMap.toImmutable());
                }
            }

            // --- AUTO SMELT LOGIC ---
            if (stack.getOrDefault(ModDataComponents.AUTO_SMELT.get(), false)) {
                ServerLevel level = (ServerLevel) player.level();
                BlockPos pos = event.getPos();
                BlockState state = event.getState();

                // Simula os drops que aconteceriam (agora considerando a Fortuna aplicada acima)
                List<ItemStack> drops = Block.getDrops(state, level, pos, level.getBlockEntity(pos), player, stack);
                List<ItemStack> finalDrops = new java.util.ArrayList<>(drops.size());
                boolean smelledAny = false;

                // Tenta smeltar os drops sem spawnar antes de confirmar o cancelamento do evento
                for (ItemStack drop : drops) {
                    Optional<net.minecraft.world.item.crafting.RecipeHolder<SmeltingRecipe>> recipe = level.getRecipeManager()
                            .getRecipeFor(RecipeType.SMELTING, new SingleRecipeInput(drop), level);

                    if (recipe.isPresent()) {
                        ItemStack result = recipe.get().value().getResultItem(level.registryAccess()).copy();
                        result.setCount(drop.getCount()); // Mantém a quantidade multiplicada pela fortuna

                        finalDrops.add(result);
                        smelledAny = true;
                    } else {
                        finalDrops.add(drop); // Drop normal se não tiver receita
                    }
                }

                if (smelledAny && com.raishxn.ufo.util.EnergyToolHelper.hasEnoughEnergy(stack, 50, false)) {
                    for (ItemStack drop : finalDrops) {
                        spawnItem(level, pos, drop);
                    }

                    // Impede o drop vanilla (já dropamos manualmente)
                    event.setCanceled(true);

                    // Destrói o bloco manualmente (remove block entity corretamente, sem drops vanilla)
                    level.removeBlock(pos, false);
                }
            }
        }
    }

    private static void spawnItem(Level level, BlockPos pos, ItemStack stack) {
        ItemEntity entity = new ItemEntity(level, pos.getX() + 0.5, pos.getY() + 0.5, pos.getZ() + 0.5, stack);
        level.addFreshEntity(entity);
    }

    // --- COMBAT LOGIC (Sword and Axe) ---

    @SubscribeEvent
    public static void onPlayerAttack(LivingIncomingDamageEvent event) {
        if (event.getSource().getEntity() instanceof Player player) {
            ItemStack stack = player.getMainHandItem();

            // 1. Sword Logic
            if (stack.getItem() instanceof UfoEnergySwordItem || stack.getItem() instanceof UfoEnergyGreatswordItem) {
                int kills = stack.getOrDefault(ModDataComponents.KILL_COUNT.get(), 0);
                float extraDmg = kills * 2.0f;

                long lastHit = stack.getOrDefault(ModDataComponents.LAST_HIT_TIME.get(), 0L);
                int combo = stack.getOrDefault(ModDataComponents.COMBO_COUNT.get(), 0);
                long time = player.level().getGameTime();

                if (time - lastHit < 60) {
                    combo++;
                    if (combo >= 5) {
                        extraDmg *= 1.5f;
                        player.displayClientMessage(UfoText.literal("gui.ufo.text.combo").withStyle(ChatFormatting.GOLD), true);
                        combo = 0;
                    }
                } else {
                    combo = 1;
                }
                stack.set(ModDataComponents.COMBO_COUNT.get(), combo);
                stack.set(ModDataComponents.LAST_HIT_TIME.get(), time);

                event.setAmount(event.getAmount() + extraDmg);
                if (stack.getItem() instanceof UfoEnergySwordItem) {
                    event.getEntity().addEffect(new MobEffectInstance(MobEffects.POISON, 60, 2));
                }
            }

            // 2. Greatsword Logic
            if (stack.getItem() instanceof UfoEnergyGreatswordItem) {
                float maxHp = player.getMaxHealth();
                float currentHp = player.getHealth();
                float percent = currentHp / maxHp;

                float multiplier = 1.0f;
                if (percent <= 0.10f) multiplier = 1.5f;
                else if (percent <= 0.30f) multiplier = 1.2f;

                event.setAmount(event.getAmount() * multiplier);
            }

            // 3. Axe Logic
            if (stack.getItem() instanceof UfoEnergyAxeItem) {
                float targetArmor = event.getEntity().getArmorValue();
                if (targetArmor > 0) {
                    event.setAmount(event.getAmount() + (targetArmor * 0.2f));
                }
            }
        }
    }

    @SubscribeEvent(priority = EventPriority.HIGHEST)
    public static void onLivingDeath(LivingDeathEvent event) {
        // Sword Logic
        if (event.getSource().getEntity() instanceof Player attacker) {
            ItemStack stack = attacker.getMainHandItem();
            if (stack.getItem() instanceof UfoEnergySwordItem || stack.getItem() instanceof UfoEnergyGreatswordItem) {
                if (event.getEntity() instanceof Enemy) {
                    int kills = stack.getOrDefault(ModDataComponents.KILL_COUNT.get(), 0);
                    stack.set(ModDataComponents.KILL_COUNT.get(), kills + 1);
                } else {
                    int kills = stack.getOrDefault(ModDataComponents.KILL_COUNT.get(), 0);
                    int newKills = Math.max(0, kills - 1);
                    stack.set(ModDataComponents.KILL_COUNT.get(), newKills);
                    if (kills > newKills) {
                        attacker.sendSystemMessage(UfoText.literal("gui.ufo.text.the_sword_s_power_weakens_after_a_non_hostile_kill").withStyle(ChatFormatting.RED));
                    }
                }
            }
        }

    }

    // --- HELPER METHODS ---

    private static void consumeEnergyDirect(ItemStack stack, int amount) {
        int current = stack.getOrDefault(ModDataComponents.ENERGY.get(), 0);
        if (current >= amount) {
            stack.set(ModDataComponents.ENERGY.get(), current - amount);
        }
    }

}
