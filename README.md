<p align="center">
  <img src="docs/image/header.gif" alt="UFO Future" width="560" />
</p>

<p align="center">
  <img src="https://img.shields.io/badge/Minecraft-1.21.1-62B47A?style=for-the-badge&logo=mojang-studios&logoColor=white" alt="Minecraft 1.21.1"/>
  <img src="https://img.shields.io/badge/NeoForge-21.1.216-orange?style=for-the-badge" alt="NeoForge 21.1.216"/>
  <img src="https://img.shields.io/badge/AE2-19.2.17+-5C7CFA?style=for-the-badge" alt="AE2 addon"/>
  <img src="https://img.shields.io/badge/version-3.0.5-8E44AD?style=for-the-badge" alt="Version 3.0.5"/>
  <img src="https://img.shields.io/badge/License-LGPLv3%20%2F%20CC%20BY--NC--SA%203.0-blue?style=for-the-badge" alt="License"/>
</p>

<p align="center">
  <strong>An endgame Applied Energistics 2 addon for Minecraft 1.21.1 (NeoForge)</strong><br/>
  Eight multiblocks · ME-native hatches · Aggregate billion-scale crafting · Stellar materials · Transformable energy tools · BigInteger storage
</p>

<p align="center">
  <a href="https://raishxn.github.io/UFO-Future-1.21.1/">📖 Wiki</a> ·
  <a href="#-features">✨ Features</a> ·
  <a href="#-getting-started">🚀 Getting Started</a> ·
  <a href="#-progression-overview">🗺️ Progression</a> ·
  <a href="#-credits">🙏 Credits</a>
</p>

---

## 🚀 Host Your Own UFO Future Server

Running massive AE2 autocrafting networks, Stellar Nexus simulations, and endgame multiblocks? Get **25% OFF** your server with **MintServers** using code **`RAISHXN`**.

[![MintServers Official Partner - 25% OFF with code RAISHXN](https://raw.githubusercontent.com/Raishxn/UFO-Future-1.21.1/main/docs/image/mintservers-banner.png)](https://mintservers.com/aff/raishxn)

---

## ✨ Features

### 🏗️ The Multiblock Line

UFO Future 3.0 is built around eight multiblock machines that share one recipe
system, one **MK1 / MK2 / MK3** tier ladder and one set of ME-native ports.

| Machine | Role | Scale |
|---------|------|-------|
| **Quantum Matter Fabricator** | Multiblock evolution of the DMA; runs both QMF-native and DMA recipes | 27 parallel threads (9 in Safe Mode) |
| **Quantum Slicer** | Printed-component cutting stage for circuit and processor lines | 27 / 9 threads |
| **Quantum Processor Assembler** | Finishing stage that turns printed parts into processors | 27 / 9 threads |
| **Quantum Cryoforge** | Cryogenic processing stage of the universal recipe line | 27 / 9 threads |
| **Stellar Nexus** | Endgame simulation multiblock: 200B AE buffer, fuel on start, coolant while running, heat as a real constraint | 1 job, 5 with Overclock |
| **Quantum Computation Nexus** | Combines installed UFO crafting-storage and co-processor blocks into one shared AE2 CPU pool | Dynamic virtual CPUs; 25 top-tier modules of each kind unlock infinite compute |
| **Quantum Pattern Fabrication Matrix** | Searchable, field-scaled library and virtual assembler for crafting, smithing and stonecutting patterns | 5,632–22,528 slots with 22 equal-tier fields |
| **Infinity Fabrication Singularity** | Capstone Quantum Crafter replacement: enabled patterns repeat automatically and massive requests run through the same aggregate executor | Up to 128 persistent routes; all available copies execute without per-item loops |

### 🔌 Shared Multiblock Infrastructure

- **ME Massive Input / Output Hatch** — pull ingredients from and push results
  into the ME network directly, with no intermediate inventory
- **ME Massive Fluid Hatch** — fluid output plus the external coolant intake
- **AE Energy Input Hatch** — feeds the controller's internal AE buffer
- **Quantum Pattern Buffer / Proxy** — every universal processing multiblock
  requires exactly one of these parts. The Buffer stores **72 encoded patterns**
  and serves its own controller; linked Proxies let the same Buffer dispatch to
  additional multiblocks. The legacy Quantum Pattern Hatch is reserved for DMAs
- **Stellar Field Generator Mk.I / Mk.II / Mk.III** — every field-based
  multiblock requires one consistent tier across all field positions; mixing
  Mk.I, Mk.II and Mk.III makes the structure invalid
- **Tier bonus** — running a lower-tier recipe on a higher-tier machine halves
  the time and cuts energy to 75% per tier of headroom
- **Safe Mode / Overclock** — trade throughput against heat and stability
- **Coolant ladder** — Gelid Cryotheum → Stable Coolant → Temporal Fluid
- **Hologram preview and auto-build** — sneak + right-click an unformed
  controller with an empty hand to project the whole structure in world, then use
  the in-GUI quick-build button to place the blocks that are still missing
- **Connected textures** — casings use a compact 32x32 CTM sheet resolved at
  chunk rebuild, with a plain 16x16 fallback for resource packs
- **Recipe-viewer previews** — JEI and EMI both get UFO recipe categories and
  an interactive, layer-by-layer structure preview for every multiblock

### 🔧 Dimensional Matter Assembler (DMA)

The single-block machine that starts the chain and still backs the QMF recipe set:

- **9-slot shapeless input grid** with fluid inputs and dual output slots
- **Dynamic thermal system** with heat zones (Safe → Hazard → Meltdown)
- **13 catalyst upgrades** across 4 families affecting speed, energy, stability and bonus drops
- **Meltdown mechanics** with a 5-second countdown, alarm sound, red warnings and
  a global chat alert broadcasting the explosion coordinates
- **Passive and active cooling** via multiple coolant fluids with different efficiencies
- **Recipe-viewer integration** with a custom GUI and K/M/G energy formatting
- **KubeJS support** for fully scripted recipe creation and modification

### 💾 Storage and AE2 Infrastructure

**BigInteger storage cells** with capacities far beyond vanilla limits:

| Series | Type | Tiers |
|--------|------|-------|
| **White Dwarf** | Items | Echo (40M) → Beacon (100M) → Nexus (250M) → Core (750M) → Singularity (∞) |
| **Neutron Star** | Fluids | Same tier progression |
| **Infinity Cells** | Single-resource | Unlimited storage for 30+ resources (vanilla, AE2, Mekanism, dyes) |

All cells render as proper 3D models inside ME Drives.

**Event Horizon Energy Cell** stores AE energy and accepts FE from external
cables, including Mekanism Universal Cables. It also supplies adjacent FE
consumers, using AE2's configured FE/AE conversion in both directions.

**Mega crafting storages and co-processors** extend AE2 autocrafting for extreme
jobs: Event Horizon, Quantum Drive Matrix, Tesseract Unit, Dimensional Storage
Cube and Hyper-Dense Stellar crafting storages.

### ⚔️ Transformable Energy Multi-Tool

A single RF-powered tool that morphs between **10 tool types** via scroll cycling:

- Staff → Sword → Pickaxe → Axe → Shovel → Hoe → **Hammer** → Greatsword → Fishing Rod → Bow
- **Auto-Smelt** toggle on Pickaxe and Hammer
- **Area Mining** (1x1 / 3x3 / 5x5 / 7x7) on Hammer with smart energy management
- **Fast-Draw** mode on Bow
- **3x3 tilling** with auto-replant on Hoe
- Animated rainbow name effect on all tools

### 🛡️ Tiered Armor System

| Set | Tier | Key Abilities |
|-----|------|---------------|
| **Thermal Resistor Exosuit** | Mid-game | Fire/lava immunity, +15% mining speed, DMA heat protection |
| **UFO Armor** | Endgame | Resistance X, creative flight, night vision, +20 hearts (RF-powered) |

### 🧪 13 Custom Fluids

Liquid Starlight · Gelid Cryotheum · Stable Coolant · Temporal Fluid · Spatial Fluid · Primordial Matter · Raw Star Matter Plasma · Transcending Matter · UU Matter · UU Amplifier · White Dwarf/Neutron Star/Pulsar Fragment Fluids

### 🌐 Languages

- **In game:** 🇬🇧 English · 🇧🇷 Português · 🇨🇳 中文
- **Wiki:** 🇬🇧 English · 🇧🇷 Português · 🇪🇸 Español · 🇨🇳 中文

---

## 🚀 Getting Started

### Requirements

| Mod | Type | Version | Why |
|-----|------|---------|-----|
| **Minecraft** | required | 1.21.1 | — |
| **NeoForge** | required | 21.1.216+ | — |
| **[Applied Energistics 2](https://github.com/AppliedEnergistics/Applied-Energistics-2)** | required | `[19.2.17, 20)` | The network, storage and autocrafting UFO builds on |
| **[RaishxCore](https://github.com/Raishxn/RaishxCore)** | required | `[0.2.3, 1.0)` | Multiblock, exact-amount and GUI foundations |
| **[AE2 Addon Lib](https://github.com/pedroksl/AE2AddonLib)** | required | `[1.0.3-1.21.1, 2)` | Recipes, registries, menus and widgets |
| **[Mekanism](https://github.com/mekanism/Mekanism)** | optional | `[10.7.18, 11)` | Mekanism-backed cells and chemical integration |
| **[JEI](https://www.curseforge.com/minecraft/mc-mods/jei)** | optional | — | UFO recipe categories and multiblock previews |
| **[EMI](https://github.com/emilyploszaj/emi)** | optional | — | Keeps the ingredient sidebar clear of attached UFO widgets |
| **[Applied Mekanistics](https://www.curseforge.com/minecraft/mc-mods/applied-mekanistics)** | optional | — | Chemical keys when available |
| **[Applied Flux](https://www.curseforge.com/minecraft/mc-mods/applied-flux)** | optional | — | FE/RF energy integration when available |

### Installation

1. Download the latest build from the [Releases page](https://github.com/Raishxn/UFO-Future-1.21.1/releases)
2. Download the compatible Core JAR from [RaishxCore Releases](https://github.com/Raishxn/RaishxCore/releases), then drop `ufo-<version>.jar` **and** `raishxcore-<version>.jar` into your `mods/` folder
3. Make sure AE2 and AE2 Addon Lib are installed too
4. Launch the game

If autocrafting fails with `RaishxCore planning deadline exceeded` or another
RaishxCore planning error, you can temporarily use AE2's built-in planner. Close
the game (or stop the server), open `config/raishxcore/core.toml` in that instance,
and change the existing `enabled` setting under `[planner]`:

```toml
[planner]
enabled = false
```

Keep the other settings in the file and restart. For multiplayer, the server
administrator must change the server's file. This option is already available
with beta.9 and RaishxCore 0.2. To enable the Core planner again after an update,
set `enabled = true` and restart.

Mekanism enables chemical processing and Mekanism-specific cells. Those cells
remain inactive without it, and recipes that require its resources need Mekanism.
Pulsar Chambers and their housing are hidden from creative and JEI/EMI when
Mekanism is absent; their registered IDs remain available for existing saves.
UFO no longer requires GeckoLib; other mods in your pack may still require it.

### Your First Steps

1. Craft an **Obsidian Matrix** (8x Obsidian + 1x Ender Eye)
2. Build a **Graviton Plated Casing**
3. Craft the **Dimensional Matter Assembler** and connect it to your AE2 network
4. Start with **Gelid Cryotheum** as your first coolant
5. Progress through White Dwarf → Neutron Star → Pulsar materials
6. Once the single-block chain is running, move up to the **Quantum Matter
   Fabricator** and the rest of the multiblock line

---

## 🧭 Progression Overview

```
┌─────────────────────────────────────────────────────────────────┐
│                        FOUNDATION                                │
│  Obsidian Matrix → Graviton Casing → DMA                         │
└─────────────────────┬───────────────────────────────────────────┘
                      │
┌─────────────────────▼───────────────────────────────────────────┐
│                     FLUIDS & COOLANTS                            │
│  Dust Blizz → Gelid Cryotheum → Stable Coolant → Temporal Fluid  │
│  Scrap → UU Amplifier → Liquid Starlight (base fluid)            │
└─────────────────────┬───────────────────────────────────────────┘
                      │
┌─────────────────────▼───────────────────────────────────────────┐
│                   STELLAR MATERIALS                              │
│  White Dwarf Fragment → Neutron Star Fragment → Pulsar Fragment  │
└─────────────────────┬───────────────────────────────────────────┘
                      │
┌─────────────────────▼───────────────────────────────────────────┐
│                PROCESSORS & COMPONENTS                           │
│  Dimensional Processor → Component Matrices (5 tiers)            │
│  Phase Shift → Hyper Dense → Tesseract → Event Horizon → Cosmic  │
└─────────────────────┬───────────────────────────────────────────┘
                      │
┌─────────────────────▼───────────────────────────────────────────┐
│                   MATTER CHAIN                                   │
│  Neutronium Sphere → Proto Matter → Corporeal Matter             │
│  → WD/NS/Pulsar Matter → Dark Matter                             │
└─────────────────────┬───────────────────────────────────────────┘
                      │
┌─────────────────────▼───────────────────────────────────────────┐
│                    MULTIBLOCK LINE                               │
│  Quantum Matter Fabricator → Slicer → Processor Assembler        │
│  → Cryoforge → Stellar Nexus (Field Mk.I → Mk.III)               │
└─────────────────────┬───────────────────────────────────────────┘
                      │
┌─────────────────────▼───────────────────────────────────────────┐
│                     ENDGAME                                      │
│  Infinity Fabrication Singularity · Quantum Computation Nexus    │
│  UFO Armor · UFO Staff · Infinity Cells · Dimensional Catalyst   │
└─────────────────────────────────────────────────────────────────┘
```

---

## 📖 Documentation

Full documentation lives on the **[UFO Future Wiki](https://raishxn.github.io/UFO-Future-1.21.1/)**, available in 4 languages.

| Page | Description |
|------|-------------|
| [Stellar Nexus](https://raishxn.github.io/UFO-Future-1.21.1/stellar-nexus/) | Endgame simulation multiblock, field tiers, coolant, heat |
| [Quantum Matter Fabricator](https://raishxn.github.io/UFO-Future-1.21.1/quantum-matter-fabricator/) | Bulk matter processing and parallel threads |
| [Quantum Slicer](https://raishxn.github.io/UFO-Future-1.21.1/quantum-slicer/) | Printed-component cutting stage |
| [Quantum Processor Assembler](https://raishxn.github.io/UFO-Future-1.21.1/quantum-processor-assembler/) | Final processor assembly |
| [Multiblock Tiers](https://raishxn.github.io/UFO-Future-1.21.1/multiblock-tiers/) | MK1/MK2/MK3 gating and the tier bonus |
| [Dimensional Matter Assembler](https://raishxn.github.io/UFO-Future-1.21.1/dma/) | Core machine mechanics, GUI, thermal system |
| [Catalysts](https://raishxn.github.io/UFO-Future-1.21.1/catalysts/) | All 13 upgrade cards — families, tiers, stacking rules |
| [Mega Storage](https://raishxn.github.io/UFO-Future-1.21.1/mega-storage/) | Mega crafting storages and co-processors |
| [Containment](https://raishxn.github.io/UFO-Future-1.21.1/containment/) | Safe Containment Matter and Aether Containment Capsule |
| [KubeJS Recipes](https://raishxn.github.io/UFO-Future-1.21.1/kubejs-recipes/) | Full scripted recipe API documentation |
| [Tools & Weapons](https://raishxn.github.io/UFO-Future-1.21.1/tools/) | Transformable multi-tool system |
| [Armor Sets](https://raishxn.github.io/UFO-Future-1.21.1/armor/) | Thermal Resistor & UFO Armor |
| [Storage Cells](https://raishxn.github.io/UFO-Future-1.21.1/storage-cells/) | BigInteger cells & Infinity Cells |
| [Materials & Fluids](https://raishxn.github.io/UFO-Future-1.21.1/materials/) | All stellar materials and custom fluids |
| [Crafting Progression](https://raishxn.github.io/UFO-Future-1.21.1/progression/) | Step-by-step progression guide |
| [Recipe Balance Audit](https://raishxn.github.io/UFO-Future-1.21.1/recipe-balance-audit/) | Cost and throughput review of the recipe set |

---

## 🔧 For Modpack Developers

### KubeJS Integration

UFO Future exposes its recipe types for full KubeJS scripting — add, remove or
replace recipes, use tags as ingredients, and script the multiblock line as well
as the DMA. See the [KubeJS documentation](https://raishxn.github.io/UFO-Future-1.21.1/kubejs-recipes/) for examples.

### Configuration

UFO Future keeps its global configuration under `config/ufo/`:

| File | Settings |
|------|----------|
| `common.toml` | Infinity Cell idle energy cost |
| `server.toml` | Stellar safety and coolant, armor caps, external acceleration |
| `wireless.toml` | Wireless range, link capacity and machine bonuses |

Existing `ufo-common.toml` and `ufo-server.toml` files are moved automatically
on startup, including server configs stored inside a world save. The migration
preserves their contents and leaves an older file in place if the new path
already exists, so it never overwrites a newer configuration.
NeoForge stores active per-world server settings under
`saves/<world>/serverconfig/ufo/server.toml` in singleplayer; a dedicated server
uses its world directory instead.

---

## 🛠️ Building From Source

UFO Future is a Gradle composite build: it pulls **RaishxCore** from a sibling
directory instead of a published artifact.

```bash
git clone https://github.com/Raishxn/RaishxCore.git         RaishxCore
git clone https://github.com/Raishxn/UFO-Future-1.21.1.git UFO-Future-1.21.1
cd UFO-Future-1.21.1
git -C ../RaishxCore checkout "$(sed -n 's/^raishxcore_revision=//p' gradle.properties)"
./gradlew build      # compiles, runs datagen and the unit test suite
./gradlew runClient  # launches a dev client with the test modpack
```

Both checkouts must sit side by side — `settings.gradle` includes
`../RaishxCore` and substitutes the `com.raishxn.ufocore:raishxcore`
dependency with it. Build and release CI check out the exact Core commit in
`raishxcore_revision`. Each project's release publishes its own JAR and
checksums; download Core from [RaishxCore Releases](https://github.com/Raishxn/RaishxCore/releases).
The development GameTests run with `./gradlew runGameTestServer`
and `./gradlew -p ../RaishxCore runGameTestServer`. Use
`./gradlew runGameTestServer -PwithoutMekanism` to test without Mekanism or
Applied Mekanistics.
`./gradlew runVisibilityClient -PwithoutMekanism` opens a disposable copy of the
GameTest world, checks creative and JEI/EMI visibility, then closes the client.
Add `-PwithoutJei` or `-PwithoutEmi` to check each viewer separately; omit
`-PwithoutMekanism` to check visibility and chemical storage with the integration.

---

## 🤝 Contributing

Contributions, bug reports and suggestions are welcome — please open an issue or
a pull request on this repository. If a change touches textures or models, note
the source of any external asset so the credits below stay accurate.

---

## 🙏 Credits

Thank you to the **Applied Energistics 2**, **AE2 Lightning Tech**,
**GregTech: New Horizons** and **GregTech CEu Modern** teams and contributors.
Their code, structures, textures and tools helped make UFO Future possible. The
specific contributions are credited below; original authors retain credit for
their work.

If anything below is attributed incorrectly or is missing, please open an issue
and it will be fixed.

### Built on

| Project | Role |
|---------|------|
| **[Applied Energistics 2](https://github.com/AppliedEnergistics/Applied-Energistics-2)** — AppliedEnergistics team and contributors | The network, storage and autocrafting foundation, together with reused or adapted GUI visuals and assets. UFO Future follows AE2's own license split (LGPLv3 code / CC BY-NC-SA 3.0 assets). |
| **[GuideME](https://github.com/AppliedEnergistics/guideme)** — AppliedEnergistics team | In-game guide pages and 3D structure previews |
| **[NeoForge](https://github.com/neoforged/NeoForge)** | Mod loader. The project was bootstrapped from the NeoForge MDK, still covered by its MIT notice in [`TEMPLATE_LICENSE.txt`](TEMPLATE_LICENSE.txt). |
| **[ParchmentMC](https://parchmentmc.org/)** | Parameter names and javadoc mappings used at build time |
| **[AE2 Addon Lib](https://github.com/pedroksl/AE2AddonLib)** — pedroksl and contributors | Recipes, registries, menus and GUI widgets |
| **[Mekanism](https://github.com/mekanism/Mekanism)** — Mekanism team | Chemical integration and Mekanism-backed cells |
| **[RaishxCore](https://github.com/Raishxn/RaishxCore)** | Companion library: multiblock, exact-amount and GUI foundations |

### Optional integrations

- **[JEI](https://www.curseforge.com/minecraft/mc-mods/jei)** — mezz
- **[EMI](https://github.com/emilyploszaj/emi)** — Emi (emilyploszaj)
- **[KubeJS](https://www.curseforge.com/minecraft/mc-mods/kubejs)** and Rhino — the KubeJS team
- **[Applied Mekanistics](https://www.curseforge.com/minecraft/mc-mods/applied-mekanistics)**
- **[Applied Flux](https://www.curseforge.com/minecraft/mc-mods/applied-flux)**

### Adapted code and assets

- **[AE2 Lightning Tech](https://github.com/ae2lt/AE2-Lightning-Tech)** — its
  interactive multiblock preview, auto-build architecture and compact
  connected-texture geometry were ported and adapted for UFO Future under
  **LGPL-3.0**. Quantum Wireless also adapts its two-state toolbar widget logic
  and link visualization under LGPL-3.0. All toolbar icons (including `quick_build.png`
  and the 8 wireless/import/export buttons) and the Quantum Interface screen
  background were remade as original UFO Future artwork. See the
  [wireless attribution notice](src/main/resources/assets/ufo/AE2LT-WIRELESS-NOTICE.md).
- **[GregTech: New Horizons](https://github.com/GTNewHorizons/GT-New-Horizons-Modpack)** —
  the GTNH team and contributors are credited for the structure used as the
  basis for the **Stellar Nexus**, the textures used or adapted for the
  **Stellar Field Generators**, and texture references for the industrial
  material line.
- **[GregTech CEu Modern](https://github.com/GregTechCEu/GregTech-Modern)** —
  the GTCEu team and contributors are credited for the overlay textures used by
  the **Quantum Pattern Buffer**, **Quantum Pattern Proxy**, **ME Output Hatch**,
  **ME Massive Fluid Hatch** and **ME Energy Hatch**.
- **[Applied Energistics 2](https://github.com/AppliedEnergistics/Applied-Energistics-2)** —
  the multiblock supply panel reuses AE2's own
  `ae2:textures/guis/resourcesrequirementswidget.png` at its original size.
  The UFO Armor configuration also uses AE2's checkbox, cog, back and slider
  visuals. Credit belongs to the AppliedEnergistics team and asset contributors.

### Documentation tooling

- **[MkDocs](https://www.mkdocs.org/)** with **[Material for MkDocs](https://squidfunk.github.io/mkdocs-material/)**
  and the static i18n plugin power the 4-language wiki.

### Author

**Raishxn** — design, code, textures and documentation.

The author credit covers UFO Future's original contributions; adapted work
remains credited to its respective authors above. Dependencies and development
test mods listed in `build.gradle` are separate projects, not bundled UFO code.

---

## 📜 License

Code is licensed under the **GNU Lesser General Public License v3.0 or later (LGPLv3+)**.

Art, textures, models, sounds and other visual assets are licensed under
**Creative Commons Attribution-NonCommercial-ShareAlike 3.0 Unported (CC BY-NC-SA 3.0)**.

This split follows the licensing model used by Applied Energistics 2, since UFO
Future is an AE2 addon and may derive from, interoperate with or visually
reference AE2 code and assets. Third-party notices for adapted code and assets
are listed in [LICENSE.md](LICENSE.md) alongside the full project notice.

---

<p align="center">
  <sub>Built with ❤️ by <strong>Raishxn</strong> · Powered by AE2 &amp; NeoForge</sub>
</p>
