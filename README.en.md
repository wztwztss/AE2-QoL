# AE2 QoL

> **English** | [简体中文](README.md)

An AE2 quality-of-life mod for **Minecraft 1.7.10 / GT New Horizons**: NEI pattern uploading, network stock and crafting hints, merged terminals, wireless AE links, and GT energy/stock-management tools.

> ⚠️ **Install on BOTH client and server** (stated explicitly since 3.25.0-fix17):
> the mod registers GT machines and hatches (Universal Maintenance Hatch 32000, adaptive power grid 32102–32106/32110/32111,
> stock monitor terminal 32107 …), registers its own network channel and runs the thread engine **server-side**.
> Client-only installs will show the GUIs but the features will not work; server-only installs leave clients without them.
> (If a Modrinth page marks this mod as client-only, that metadata is wrong — this note is authoritative.)

**Author: wztwzt · Current source version: 4.5.0-fix45 · Reference pack: GTNH 2.9.0 stable**

> **4.2.0 is the full GTNH 2.9.0 stable compatibility release.** The build baseline and dependency table
> moved to the 2.9.0-series versions, and it fixes the 2.9.0 stable regression where the MK.III / MK.IV
> pattern window fell back to PH's stock 36 slots. **Versions 4.1.0-fix8 and older have a broken
> MK.III/IV pattern window on 2.9.0 stable.**


> **Development branch testing**　The fix40–fix45 audit covers independent receiver disconnects, physical AE connections after reload, adaptive-grid debits at negative frequencies, merged-terminal slot refresh, opening the stock monitor terminal, browsing an Infinity Cell, and a real GT macerator batch on a stock GTNH 2.9.0 dedicated server. See the [Windows test record](docs/GTNH_WINDOWS_LIVE_FIX40.md) for individual results.

## Installation and upgrades

1. Stop the game/server and back up the **complete world and configuration**, retaining the previous JAR for rollback. Infinity Cell contents live in the world save; backing up item NBT alone is insufficient.
2. In a matching GTNH installation, replace the old QoL JAR with `AE2-QoL-4.5.0-fix30.jar`. Do not retain multiple versions.
3. **Use the same version on client and server.** fix41 changed upload-related packets; upgrading only one side is unsupported.
4. This JAR includes `aeinfinitycell` (bundled metadata remains `1.0.4-ae2qol`). Do not also install the standalone AE2 Infinity Cell JAR. Test old cells in a copied world before migrating.
5. Check startup logs, generated configuration and Mixin loading, then exercise the features you use in a test world. Deployment to the development test instance requires separate approval.

### Environment and dependencies

The mod uses **GTNH fork APIs**, not arbitrary Forge 1.7.10/AE2/NEI combinations. See [dependencies.gradle](dependencies.gradle) and [gradle.properties](gradle.properties) for the full build declarations. A `compileOnly` declaration does not prove that startup without that integration has been tested.


> Local fix31/fix32 is not a released or in-game-validated build. See [actual pinned dependencies](docs/GTNH_2.9.0_COMPAT_FIX31.md) and [fix32 tests](docs/INFINITY_STORAGE_FIX32.md); the table below is the historical 4.2.0 reference.

| Component | Build reference (4.2.0 / 2.9.0 stable) | Compared instance |
|---|---|---|
| Minecraft / Forge | 1.7.10 / 10.13.4.1614; MCP stable 12 | GTNH 2.9.0 stable |
| AE2 Unofficial | rv3-beta-1083-GTNH (instance jar + `rfg.deobf`) | Same |
| AE2FluidCraft-Rework | 1.5.113-gtnh (instance jar + `rfg.deobf`) | Same |
| GregTech | 5.09.54.205 | Same |
| ModularUI2 | 2.3.92-1.7.10 | Same |
| NEI | 2.8.155-GTNH | Same |
| NotEnoughEnergistics | 1.7.41 | Same |
| GT Not Leisure | 0.2.7-rc2 | Same |
| Programmable Hatches / Wireless Nexus | 0.2.0p31 / 1.0.2 | Same |
| BetterQuesting | 3.8.84-GTNH | Quest API reviewed against 3.8.70; built against 3.8.84 |
| GuideNH | 1.3.41 | Same |
| Thaumic Energistics | 1.7.60-GTNH | Same |
| Avaritia | 1.99 | Same |
| StructureLib | 1.4.45 | Same |
| Explicit extras | GTNHLib 0.11.52, waila 1.19.34, JOML 1.10.8, fastutil 8.5.18 | File dependencies carry no transitives, so they must be declared |

Before fix49 this table still listed beta-1-era versions (AE2 977 / GT 5.09.52.594 / NEI 2.8.19 /
MUI2 2.3.73 / NEE 1.7.14 / GTNL pre1 / PH 0.2.0p8 / BQ 3.8.70) — compile-capable but not aligned with b3.
The upgrade exposed and fixed 6 API breaks.

Other integrations involve CodeChickenLib, Thaumcraft and Eternal Singularity. Chromatic Tooltips is not a
dependency of this mod but the comparison environment for F4/F5 (fix42 inspected Chromatic 1.0.29 /
Compat 1.0.31 / NEI 2.8.101). The build uses Java 17 / Jabel and targets JVM 8 bytecode; use the game Java
version required by your pack's lwjgl3ify/launcher setup.

## Configuration and administration

Main directory: `config/ae2_qof/`.

| File | Purpose |
|---|---|
| `settings.json` | IO rate, smart-doubling limit, NEI display, pin defaults and stock-cover presets |
| `remembered_providers.json` | Remembered recipe → provider associations |
| `recipe_names.json` | User recipe-name/target mappings, used alongside bundled defaults |

Current `settings.json` fields:

| Key | Default | Meaning |
|---|---|---|
| `io_port_rate` | `1024` | Enhanced IO multiplier, 1–2147483647; high rates still have a tick cost |
| `smart_doubling_max_rounds` | `0` | No configured cap; material, energy and medium limits still apply |
| `nei_overlay_enabled` | `true` | Local client preference for NEI network information |
| `pin_row_enabled` | `true` | Default pin behavior; native terminal Pins Rows settings still apply |
| `stock_monitor_presets` | `1万=10000;100万=1000000;10亿=1000000000;清零=0` | Cover buttons; semicolon-separated `label=nonnegative value` entries |
| `gtnl_steam_elevator.json` | Steam Elevator module tuning (see F23); `enabled=false` restores upstream behaviour |

- Relevant code paths check `settings.json` timestamps at intervals of at least one second. This is **not** a guarantee that every JSON file updates every client one second after saving.
- `/ae2qof reload` reloads settings and recipe-name mappings; `/ae2qof status` displays settings. Server administration commands require permission level 2. Not every single-player/LAN participant automatically has it.
- In-game: Mods → AE2 QoL → Config. Gameplay settings undergo server permission checks; the NEI display toggle is local, and the config page writes it directly to the local `settings.json`, **without an OP check**, so it works in singleplayer even when cheats are disabled.
- Prefer the terminal **OV** button for NEI display; `/apu-overlay` remains available as an alternative entry point, and `/apu-overlay status` reports the client-local switch, `settings.json` path and read/write errors. Use OV in dedicated-server scenarios.
- Confirm changes through the status command, UI and logs. Saving a file alone is not proof of a successful reload.

## Features and usage

The numbering below matches the historical [F1–F22 test script](docs/SINGLEPLAYER_TEST_SCRIPT.md). These are capabilities and usage notes, not a test-pass table.

### F1 · Pattern upload, recall and output swap

Standard/extended pattern terminals provide **↑ Upload, ← Recall, ⇄ Swap and OV**. Standard, GT ultimate and ae2fc fluid encoded patterns are supported.

Provider selection uses a sole candidate, remembered mapping, or manual selection. It does **not** promise first-use automatic recipe-map detection for every GT machine. The selector separates search/paging, machine rows, action buttons and mapping controls; rows include location/free slots, with double-click upload and a selected-machine mapping shortcut.

fix41 introduced dimension/position/part-side locators, failure feedback and checking all available pattern slots. A locator does not guarantee that a replacement block is the original machine. Bundled mappings and NEI names assist searching; historical mapping counts are not a coverage guarantee.

### F2 · NEI extraction and crafting requests

In supported terminal/wireless contexts, **Shift+left-click** attempts to extract a stack to the inventory; **middle-click** opens crafting amount confirmation. A craftable item can be requested with zero stored stock. Server-side permissions, network access and inventory capacity still apply.

### F3 · Crafting-output pin rows

Crafting outputs are pinned in separate rows above the terminal grid, showing total network stock. The current design expands up to three rows. Use native **Pins Rows** settings to adjust/disable them; `pin_row_enabled` controls default behavior. This is not the former overlay drawn over the item grid.

### F4 · NEI network tooltips

Cyan counts show cached network stock with K/M/G/T/P/E suffixes; green `+` and `Craft` indicate craftability. Craftability can appear without stored stock.

- Ordinary items use item stock and the `AE` label. **GT fluid-display stacks and ae2fc pure-fluid representations** use the existing fluid lookup and show `mB` plus the fluid name.
- **Real buckets/cells remain container items for stock queries**, rather than universally being converted to their contents.
- The inspected Chromatic Compat converts a fluid-only context to a GT fluid-display stack before calling the same item handler. fix42 adds no fluid adapter.
- Data comes from the terminal-fed client cache, not a fresh server query on each hover. Disabled display, expired/missing cache, or neither stock nor craftability produces no added line.

### F5 · NEI count overlays

Network counts/craftability badges are drawn on relevant NEI item, bookmark and recipe displays. They share the cache with F4 but are a separate rendering path. fix42 changes only the tooltip text entry point.

### F6 · Crafting-completion notifications

AE2-style banners show the output and elapsed time to the recorded requesting player, with sound and queued display. Manual CPU following is not required for every order. Cancellation, offline players and fluid outputs still need scenario-specific testing.

### F7 · Replan

The crafting-confirmation **Replan** button recalculates the current job. It does not change the machine's recipe or forcibly complete an order.

### F8 · Enhanced IO Port

`ex_io_port` reuses AE2's IO mechanism, scaling transfers by `io_port_rate` (default 1024). Back up large transfers and monitor server tick cost.

### F9 · Infinite Water and Lava Cell

In an ME Drive, the cell supplies water/lava using a creative-cell-style mechanism with a very large finite displayed amount. Check the instance's NEI for the recipe; the display is not ordinary persisted cell inventory.

### F10 · Wireless AE transceivers and connector

Sender/receiver transceivers on a matching channel link ME networks. **Sneak-right-click a sender** with the connector to bind its channel; right-click supported ME devices to link/unlink. Includes channel management, cross-dimension links and block highlighting. Endpoint loading, network state and permissions still matter; cross-dimension support is not automatic chunk loading.

### F11 · Quartz Knife name copying

Hold a Quartz Knife and **sneak-right-click** a supported block, AE part or GT machine to write its name onto the knife and copy it to the clipboard. Name resolution and inventory-synchronization edge cases are noted in the audit.

### F12 · F-key search filling

In supported AE2/ae2fc screens, hover an item and press **F** to fill the search field. Typing into an already-focused search field should not be intercepted.

### F13 · NEI display toggle

The terminal **OV** button controls network information and saves a local preference. It is separate from server gameplay multipliers; players choose their own display setting.

### F14 · Smart Doubling

Enabled supported ME interfaces, GT/GTNL pattern hatches and Programmable Hatches media attempt to push multiple processing rounds at once. A zero configuration cap still respects available material, energy, buffers and simulated medium capacity.

Fallback conditions include fake crafting, blocking and pending items. **Bulk material pushing is not machine parallelism or overclocking.** Cross-medium buffering/accounting has open static-review findings; there is no blanket no-loss/no-overproduction guarantee.

### F15 · Pattern & Interface Merged Terminal

Block, cable-part and wireless-handheld forms combine pattern editing with the interface list:

- Crafting 3×3 / paged processing grids; encode, clear, multiply, substitute/backup substitute and invert.
- Upload, recall, primary-output swap, OV, and a conditional GTNL assembly-matrix AM entry point.
- Pattern read-back, editing snapshots, GT/ae2fc fluid representations and PH Programming Toolkit integration.
- Middle-click amount editing, Shift+middle-click naming and other shortcuts. Limits depend on slots and encoding; not every quantity is unbounded.
- Wireless binding through an ME Security Terminal, cross-dimension access, and binding/permission checks.

### F16 · ME Quest Detector

Checks ME stock for the bound player's/team's BetterQuesting non-consuming retrieval tasks. Consuming submissions are skipped: visibility is not consumption. Network/offline conditions apply; NBT variants and persistent owner binding have review findings.

### F17 · Infinity Storage Cell

Integrates dancing snow's AE2 Infinity Cell for items, fluids and essentia. **Items hold a UUID; contents live in the world save. Copies share the same backend inventory.**

NEI `U` opens paged contents; tooltips show statistics and Ctrl switches scientific notation. AppEU energy is not included. Save-failure/migration findings remain open: back up before upgrades and bulk migration rather than assuming risk-free compatibility.

### F18 · Universal Maintenance Hatch

Provides wireless EU, maintenance behavior and circuit-board parallel mapping. **Maintenance bypass currently applies through a global Mixin, not only to machines fitted with this hatch.** Wireless EU requires an already-funded account. Circuit mapping, cross-recipe consumption and output merging need focused regression testing.

### F19 · GT wireless EU

Wireless Output Hatch **32110** contributes to the wireless EU account; Wireless Input Hatch **32111** draws from it. This is separate from wireless AE item/fluid networking, does not generate free power, and is not Tesla Tower behavior.

### F20 · Adaptive energy grid

Terminal **32106** has five pages: status, settings, frequency, monitoring and hatch list. Companion hatches: input **32102**, laser source **32103**, dynamo **32104**, laser target **32105**.

**Sneak-right-click the terminal** with a Network Data Stick to write configuration → right-click hatches to bind → right-click the terminal to read. Includes team networks, highlighting/permission-controlled teleportation, controller names and statistics. Sampled monitoring data is not proof of correct resource accounting.

### F21 · Stock Monitor Cover

Queries items/fluids through adjacent AE or Nexus wireless binding and outputs control signals according to threshold/mode. Includes a marker slot, quantity presets and synchronized status UI. Mounting, machine behavior and wireless state depend on the actual environment.

### F22 · Stock Statistics Terminal

GT information terminal, ID **32107**, designed to centrally inspect/edit standard AE level emitters and this mod's stock covers, including thresholds, status and location. **Client/server UI construction, emitter enumeration and remote-edit authorization have open review findings.** Registration or compilation alone does not demonstrate complete functionality.


### F23 · GTNL Steam Elevator module tuning

Configurable tuning for GT-Not-Leisure's Steam Elevator (MTE 21155) attachment modules: **per-recipe duration, batch size, per-tick parallel count**. Config: `config/ae2_qof/gtnl_steam_elevator.json` (hot-reloaded, ~1 s); `enabled=false` restores upstream behaviour exactly.

- **Covered modules**: Ore Processor, Apiary, Greenhouse, Bee Breeding, Oil Drill I/II/III, Entity Crusher (Pneumatic Spawner Cage). Beacon / Monster Repellent / Flight / Weather are out of scope.
- **Defaults**: single recipe 1 tick + batch 128 (one operation per 6.4 s) + global parallel 1; the oil drill ships with parallel 8 (no inputs, pure speed-up).
- **Steam is unchanged**: batching and parallel do not scale steam/tick (`steamFollowsSpeed=false`).
- **Auto-degrade when inputs run short**; the **anti-lag gate** (`minBatchesToApplyTuning`, default 8) keeps upstream behaviour instead of raising the check rate.
- ⚠️ Do not stack acceleration torches / time bottles on these modules; use ME output for the large settlements.
- Design and numbers: [GTNL_STEAM_ELEVATOR_DESIGN.md](docs/GTNL_STEAM_ELEVATOR_DESIGN.md).

### F25 · Machine Index: feature × voltage auto-index (4.5.0, needs BetterQuesting + NEI)

Aggregates every machine in the pack by "recipe/feature type → voltage tier" and writes the result into a
dedicated quest-book chapter, answering "which machines at this tier can do this job".

- **Chapter**: `机器索引` (single chapter, 300 quests per volume, then `机器索引 II/III…`); machines with an
  unresolvable voltage go to a separate `机器索引·未知` volume. Chapter icon = AE2 ME Controller.
- **Quest granularity**: all machines of the same "feature type + tier" are **merged into one quest**
  (e.g. `[HV] 洗矿机 ×3`); the quest detail page lists each machine and every slot supports the NEI shortcuts.
- **Completion**: index cards **never complete** and do not count toward quest totals (by design, not a bug).
- **Voltage rule**: single-block machines report their own tier; **multiblocks use "the lowest voltage needed to
  craft the machine"** (scanning the controller recipe for the highest-tier circuit/casing); only when that is
  unavailable does it fall back to "lowest recipe voltage of the feature".
- **Trigger**: one scan on world join, cached to `config/ae2_qof/machindex/cache.dat`; later logins only reconcile
  (also self-heals after `/bq_admin default load` wipes the database).
- **Commands**: `/ae2qol machindex status` (read-only), `validate` (reconcile from cache), `rebuild` (rescan,
  client side), `clear_cache`, `clear` (delete only this mod's chapters/quests).
- **Dependencies**: no NEI → no scanning (server can still reconcile from an existing cache); no BQ → the whole
  feature is disabled. Both skip branches log a line, so "not working" is distinguishable from "guard misjudged".

## Known issues and verification scope

A01–A19 in the [fix41 full-function audit](docs/mcp-full-function-audit-fix41.md) are static-review findings, not a claim that every issue was reproduced in-game. They are **not closed by any later round**. Priorities include Infinity Cell saving/migration, cross-recipe conservation, wireless EU, smart doubling, stock-terminal behavior, provider-list budgets and NBT identity.

Every change after fix44 (v7 textures, in-world middle-click pick, MTE ID migration, the b3 dependency upgrade) has **only a successful build and artifact inspection behind it — no in-game acceptance run**. Untested items are not passes. For A13/A14/A15 the code direction has landed (`util/ItemIdentity`), but the audit status column is not back-filled and nothing has been re-tested.

For reports, include both sides' JAR versions, pack/integration versions, GUI and item/fluid, reproduction steps, expected/actual behavior, logs and screenshots. Tooltip regression should cover stock/craftability combinations, rapid switching, fluid displays, real containers, and both native NEI and Chromatic paths.

## Building and development

Use matching dependencies, repository-local `libs/`, and a populated Gradle cache. Missing offline dependencies should be restored at their exact versions, not upgraded merely to make the build pass.

```powershell
$env:JAVA_HOME = 'E:\java17'
$env:GRADLE_USER_HOME = 'C:\Users\29357\.gradle'
.\gradlew.bat build --offline -x spotlessJavaCheck -x spotlessCheck
```

The fix49 round passed an offline Java17 build (`compileJava` and `build` both `BUILD SUCCESSFUL`, with the produced JAR unpacked to confirm the new Mixins are present and their members reobfuscated). The fix42 script [tooltip-fix42-regression.sh](docs/tooltip-fix42-regression.sh) passes 59 assertions using dependency stubs rather than game integration; re-run with `JAVA_HOME=/e/java17 bash docs/tooltip-fix42-regression.sh`. Gradle `test` itself reported `NO-SOURCE`.

Adjust paths and use `./gradlew` on other environments. This is the current Java17 verification command and **explicitly skips Spotless**; it does not establish a formatting-check pass. Jabel permits modern syntax while emitting JVM 8 bytecode. Artifacts are in `build/libs/`; actual test execution and checksums are recorded in the handover.

Before changes, read the [handover](docs/AGENT_CHECKPOINT.md), [development guide](docs/GTNH-开发指南.md), [build/reference guide](docs/GTNH-构建与代码参考.md), and [code style](docs/GTNH-代码风格.md). Do not substitute modern Minecraft APIs or reintroduce RFB `childDelegations` interference.

## Documentation

| Document | Purpose |
|---|---|
| [CHANGELOG.md](CHANGELOG.md) | Root version log and historical fixes |
| [AGENT_CHECKPOINT.md](docs/AGENT_CHECKPOINT.md) | Current implementation, artifacts, untested cases and handover actions |
| [Tooltip investigation](docs/mcp-tooltip-duplicate-investigation.md) | Pre-fix42 callback/version evidence and proposal |
| [Full-function audit](docs/mcp-full-function-audit-fix41.md) | F1–F22 mapping, A01–A19 and priorities |
| [MOD_MAP.md](docs/MOD_MAP.md) | Feature entry points; verify historical mappings against code |
| [Single-player test script](docs/SINGLEPLAYER_TEST_SCRIPT.md) | Historical F1–F22 cases, not proof of this version passing |
| [Mixin notes](docs/mixin_notes.md) | Injection/compatibility notes |
| [GTNL_STEAM_ELEVATOR_DESIGN.md](docs/GTNL_STEAM_ELEVATOR_DESIGN.md) | Steam Elevator tuning design, numbers and upgrade-compat analysis |
| [CREDITS.md](CREDITS.md) | Code, texture and licensing records |

## Credits and licensing

Adapted from **GaLicn's [AE2-Auto-Pattern-Upload](https://github.com/GaLicn/AE2-Auto-Pattern-Upload/)**, with thanks for the original upload and F-key search implementations.

- **GTNH / Applied Energistics 2, NEI and AE2FluidCraft**: core APIs, terminals, fluid and recipe ecosystem.
- **小飘 (mynamexiaopiao)**: AE-Wireless-Transceiver code; **麦淇淋 (@麦淇淋)**: wireless blocks, connectors and GUI artwork. Permission records are in CREDITS.
- **dancing snow (DancingSnow0517)**: AE2 Infinity Cell; the original MIT license is retained in the JAR.
- **asdflj / AE2Things**: the F-module pattern encoding core references/ports its 1.3.0 `PatternContainer.encode()`/`PatternEncodingHelper` path; the `PatternPanel`/virtual-slot GUI remains the current implementation and will be replaced next. This project is distributed under GPL-3.0 with the original copyright notice preserved. Enhanced IO textures come from **AE2's original BlockIOPort**, not AE2Things.
- **Waila, GT5-Unofficial, GT-Not-Leisure, GTLCore, Programmable-Hatches, ExtendedAE_Plus, ExampleMod1.7.10**, and the other referenced projects.

This repository's code is distributed under **GPL-3.0** (see the root `LICENSE`); third-party code and artwork remain subject to their own licenses. AE2-sourced textures include non-commercial, attribution and share-alike requirements. Personal archival does not replace third-party permission. Any public release requires renewed review of code, artwork, author permissions and licenses; this README grants no blanket redistribution license.
