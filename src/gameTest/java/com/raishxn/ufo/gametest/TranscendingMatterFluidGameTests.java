package com.raishxn.ufo.gametest;

import com.raishxn.ufo.block.ModBlocks;
import com.raishxn.ufo.fluid.ModFluids;
import net.minecraft.core.BlockPos;
import net.minecraft.gametest.framework.GameTest;
import net.minecraft.gametest.framework.GameTestHelper;
import net.minecraft.world.level.block.LiquidBlock;
import net.neoforged.neoforge.gametest.GameTestHolder;
import net.neoforged.neoforge.gametest.PrefixGameTestTemplate;

@GameTestHolder("ufo_tests")
@PrefixGameTestTemplate(false)
public final class TranscendingMatterFluidGameTests {
    private TranscendingMatterFluidGameTests() {
    }

    @GameTest(template = "empty")
    public static void sourceAndFlowingMatterHaveConsistentIdentity(GameTestHelper helper) {
        var source = ModFluids.SOURCE_TRANSCENDING_MATTER_FLUID.get();
        var flowing = ModFluids.FLOWING_TRANSCENDING_MATTER_FLUID.get();
        var neutron = ModFluids.SOURCE_NEUTRON_STAR_FRAGMENT_FLUID.get();

        helper.assertTrue(source.isSame(source), "Transcending Matter source does not recognize itself");
        helper.assertTrue(flowing.isSame(flowing), "Transcending Matter flow does not recognize itself");
        helper.assertTrue(source.isSame(flowing) && flowing.isSame(source),
                "Transcending Matter source and flow are not the same fluid");
        helper.assertTrue(!source.isSame(neutron) && !flowing.isSame(neutron),
                "Transcending Matter incorrectly identifies Neutron Star fluid as its own");

        var block = ModBlocks.TRANSCENDING_MATTER_FLUID_BLOCK.get();
        var bottom = new BlockPos(1, 1, 1);
        helper.setBlock(bottom, block.defaultBlockState());
        helper.setBlock(bottom.above(), block.defaultBlockState());
        var pos = helper.absolutePos(bottom);
        var state = helper.getLevel().getFluidState(pos);
        helper.assertTrue(state.isSource() && state.getType() == source,
                "Placed source block does not contain Transcending Matter");
        helper.assertTrue(state.getHeight(helper.getLevel(), pos) == 1.0F,
                "Stacked source blocks do not report a full fluid height");

        helper.setBlock(bottom, block.defaultBlockState().setValue(LiquidBlock.LEVEL, 1));
        var flowState = helper.getLevel().getFluidState(pos);
        helper.assertTrue(!flowState.isSource() && flowState.getType() == flowing,
                "Flowing block does not contain Transcending Matter");
        helper.assertTrue(flowState.getHeight(helper.getLevel(), pos) == 1.0F,
                "Flowing block below its source does not report a full fluid height");
        helper.succeed();
    }
}
