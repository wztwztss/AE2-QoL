## fix39 PacketPickBlock

保留原有 serverPacketData HEAD 注入、不 cancel。现在包线程只读取包自身的 pickedBlock、复制物品与捕获容器；库存/无线终端/模拟取物/合成 GUI 均在服务器任务执行时校验。已编译，未验证实际 Mixin 注入及游戏内中键行为。

# Mixin 笔记

> AE2‑QoL‑1.7.10‑GTNH
> 记录所有Mixin注入点、风险、修改历史、已知副作用。

> 重要提醒
> 1. MC1.7.10 SRG名称容易变动，修改前核对方法签名。
> 2. 修改后jar放入测试环境，查看mixin.log确认注入状态。
> 3. 参考其他模组Mixin实现：`E:\wzt\MC\modcreater\reference_src_290b3`（旧的 `reference_src_290b1_已过期` 已废弃）。

> 当前基线：GTNH **2.9.0-beta-3** / MC 1.7.10 / 版本 `3.32.0-fix5`。
> 清单与 `src/main/resources/mixins.ae2_qof.json` 逐条对齐（通用 **31** 条 + client **18** 条 = **49** 条；两份副本必须逐字节一致）。
> **3.32.0 未新增任何 Mixin**：自适应电网终端的"仓→主机"权威反查用的是 GT 的**公开**清单
> （`MTEMultiBlockBase.mEnergyHatches` / `mDynamoHatches` / `getExoticEnergyHatches()`，javap 实例 jar 已确认），
> 因此不需要再往 GT 里注入；旧的多方块注册表 Mixin（`MixinCommonBaseMetaTileEntityMultiblockRegistry`）保持不变。
> **3.31.0 轮核实并已修复的既有不一致**：仓库根 `mixins.ae2_qof.json` 曾缺 5 条 `gt.MixinSteam*Tuning`
> （3.29.0 那轮只改了 `src/main/resources/` 那份）⇒ 两份不逐字节一致；已在 `b4a36e0` 补齐。
> **3.35.0-fix16 再次发现同款漂移**：根副本缺 `gt.MixinSteamEntityCrusherTuning`（3.32.0-fix5 的
> "第 6 个蒸汽 mixin"只加进了 `src/main/resources/` 那份），已在 fix16 一并补齐；
> 现两份**逐字节一致（49 条 = mixins 31 + client 18）**，`cmp` 已校验。
> **改 mixin 配置永远两份一起改**——进 jar 的是 `src/main/resources` 那份。
>
> **3.28.0 起两处"已停用但仍入包"的注入**（用户决定停用线程，代码保留）：
> 1. `mixin/gt/MixinProcessingLogicSpeed.ae2qol$logParallelOnce`（并行设定诊断）—— `@Inject` **整段注释掉**，
>    原实现与注释一并保留备查；并行逻辑（`getEffectiveParallel` 等）未动。
> 2. `mixin/gt/MixinMTEMultiBlockBase` 的线程两入口（`doCheckRecipe` HEAD / `incrementProgressTime` HEAD）
>    **仍在包里但永不生效**：维护仓 `getEffectiveThreads()` 恒返回 1 ⇒ `Ae2qolThreadEngine.isEnabled()` 恒 false
>    ⇒ 两处注入都直接返回、交回 GT 原逻辑。同文件的 `ae2qol$acceptSuperDynamo`（无线输出终端动力仓绕过）**仍生效**。

---

## Mixin 清单

### GTNL 蒸汽楼梯模块调速（3.29.0 起，3.32.0-fix5 加屠宰场）- 6个Mixin

| Mixin 类路径 | 目标类 | 注入点 | 风险/说明 |
|---|---|---|---|
| `mixin/gt/MixinSteamBeeBreedingTuning.java` | `com.science.gtnl...steamElevator.SteamBeeBreedingModule` | `checkProcessing` RETURN（`require=0`） | 单份时长→1t、批处理最多 128 份、产出×n；额外份数**逐份实扣蜂王浆**（128/份），不够就降级。蜂王浆原型走**反射**（Forestry 不在编译类路径），反射失败则**不做批处理**（防白送产出）。 |
| `mixin/gt/MixinSteamOilDrillTuning.java` | `...SteamOilDrillModule` | 同上 | 无输入，份数只受时长上限限制；产出为**流体**×n。`oilDrillOutputClamp` 输出容量夹紧**默认关闭**（ME 仓容量语义不可靠，硬夹紧会把 ME 玩家静默降成 n=1）。 |
| `mixin/gt/MixinSteamApiaryTuning.java` | `...SteamApiaryModule` | 同上 | 额外份数按 `mMaxSlots × apiaryRoyalJellyPerSlot`（默认 40/槽）逐份实扣；`mStorage.size()` 走**反射**读取。输入/输出模式（`lEUt==0`）直接放行，避免把上一周期 `mOutputItems` 重复放大。 |
| `mixin/gt/MixinSteamGreenhouseTuning.java` | `...SteamGreenhouseModule` | 同上 | 额外份数按 `greenhouseWaterPerCycle`（默认 16000 mB）逐份扣水；**用与上游相同的手法**（直接改 `getStoredFluids()` 的 `FluidStack.amount`），并只认"名字含 water"的流体。输入/输出模式放行。 |
| `mixin/gt/MixinSteamOreProcessorTuning.java` | `...SteamOreProcessorModule` | 同上 | 额外份数 = 再扣 `currentParallelism` 个矿/份（反射查 `ALL_PROCESSABLE` 过滤，避免吃掉非矿物品）。**水/润滑剂不做额外扣减**——上游 `depleteInput(FluidStack,*)` 在 GTNL 蒸汽机器里只遍历蒸汽仓（`SteamMultiMachineBase:670-715`），水/润滑剂本来就扣不到。 |
| `mixin/gt/MixinSteamEntityCrusherTuning.java`（3.32.0-fix5） | `...SteamEntityCrusherModule`（蒸汽屠宰场/气动刷怪笼） | 同上 | **与其它 5 个不同：它走 GT 原生 processingLogic** ⇒ GT 原生批处理对它生效，因此多一道**防双重叠加**守卫（机器自身批处理开关打开 ⇒ 直接放行不叠加）。输入是 **0 数量刷怪笼**（配方 `GTUtility.copyAmount(0, spawner)`，不消耗）⇒ 无需输入补偿、纯倍率。专用键 `entityCrusherMaxParallel`（默认 8，0=跟随全局）。上游"双倍产出"判定（2%+0.5%/同款刷怪笼，上限 34%）在 RETURN 前已掷，本处理器 ×total 共享该判定（均值不变、方差变大）。 |

**共同约定（务必保持）**：
1. 全部 `@Mixin(..., remap=false)` + `@Inject(method="checkProcessing", at=@At("RETURN"), require=0)` —— **永不因注入失败崩游戏**；每个 mixin 用 `@Unique ae2qof$steamTuningApplied()` 供启动自检 `SteamElevatorTuning.selfCheck()` 判定"到底落没落地"。
2. **不做版本白名单**（用户定案）：改为"注入自检 + 一级结构指纹 + 二级数值指纹（只 WARN）"。
3. **批处理不放大 `lEUt`**（对齐 GT：先算 EUt 再只拉伸时长，`GTNLParallelHelper:655-656/658-675`）。
4. 时长一律**运行期读回**（`mMaxProgresstime`）再处理，**不硬编码**上游数值 ⇒ 上游改数值时自动跟随。
5. 配置：`config/ae2_qof/gtnl_steam_elevator.json`（`enabled=false` 完全回上游行为）。
6. **抗卡顿闸门（3.29.0 出包前加入，用户口径"最初就是为了减少加速火把带来的卡顿"）**：只有能凑够 `minBatchesToApplyTuning`（默认 8）份时才应用"1 tick + 批处理"，凑不够就**完全不改**并 WARN 一次。理由：一次操作 n 份 ⇒ `checkProcessing` 频率 = 20/n 次/秒，降到 n=1 会退化成**每 tick 一次配方检查**（比改前更卡）。**原则：宁可不提速，也不提高检查频率。**
7. **产出超堆不切叠**：`multiplyItems` 与 GT 一致（`ParallelHelper.addItemsLong:633-641` 单堆、仅按 `Integer.MAX_VALUE` 夹紧）；输出仓 `MTEHatchOutputBus.storePartial:185-216` 自行逐槽拆分。**不要**按 64 切叠（会把 5 个堆变成上万个 ItemStack）。
8. **并行 P（3.30.0，3.30.0-fix2 调整默认）**：`moduleMaxParallel`（全局，默认 1）与 `oilDrillMaxParallel`（**抽油专用，默认 8**，0=跟随全局）经 `effectiveParallel()` / `effectiveOilDrillParallel()` 生效；**产出一律按 `total = n + 实扣到的追加份数` 放大，输入按 `(n×P − 1)` 份实扣**（扣不满按实得份数产出，严格配平）；**时长仍按 n** ⇒ 检查频率 20/n 与抗卡顿闸门都不受 P 影响。抽油无输入 ⇒ `total = n×P`。**并行不增加蒸汽消耗**（`lEUt` 只按 `steamCostMultiplier`/`steamFollowsSpeed` 缩放）——要按 P 倍收汽就把 `moduleSteamCostMultiplier` 设为 P。⚠️ 单次结算量 ×P，必须 ME 输出。

### 智能倍增 (Smart Doubling) - 11个Mixin

| Mixin 类路径 | 目标类 | 注入点 | 风险/说明 |
|---|---|---|---|
| `mixin/ae/MixinDualityInterface.java` | `appeng.helpers.DualityInterface` | `writeToNBT` TAIL; `readFromNBT` TAIL; 实现 `ISmartDoublingMedium` | 为 ME 接口实现智能倍增能力。`getMaxMultiplier` 使用指数扩张+二分法探测最大可推送轮数。仅对非craftable、非流体、非假合成、非阻塞模式生效。开关通过NBT持久化。 |
| `mixin/ae/MixinContainerInterface.java` | `appeng.container.implementations.ContainerInterface` | `<init>` RETURN; `@GuiSync(30)` 字段 | ME 接口容器增加智能倍增同步字段。同步id 30避免与AE2原有0/1/3~18和GTNL的19冲突。实现 `ISmartDoublingContainer`。 |
| `mixin/ae/MixinCraftingCPUCluster.java` | `appeng.me.cluster.implementations.CraftingCPUCluster` | `submitJob` RETURN; `handleCraftBranchFailure` TAIL; `completeJob` TAIL; `executeCrafting` HEAD (cancellable) | 核心mixin：(1) 合成完成通知：捕获玩家提交任务信息，完成后发送CraftingCompletePacket；(2) 智能倍增：在executeCrafting HEAD注入，当存在启用智能倍增的介质且剩余轮数>1时接管整个tick。通过反射访问私有内部类。**4.5.0-fix19**：开关显式关闭的 TenkeiTech 三台自带模板仓走 `TenkeiTechNativeBatchBridge` 反射调用其原生 `*$pushPatternBatch`（HEAD cancel 使对方方法体不执行，必须主动补调） |
| `mixin/ae/MixinGuiInterface.java` | `appeng.client.gui.implementations.GuiInterface` | `addButtons` TAIL; `actionPerformed` TAIL; `drawFG` TAIL | 在原版ME接口GUI左侧按钮列末尾追加"智能倍增"开关按钮。点击时发送SmartDoublingTogglePacket。 |
| `mixin/ae/MixinGuiSuperInterface.java` | `com.science.gtnl.client.gui.GuiSuperInterface` | `addButtons` TAIL; `func_146284_a` TAIL; `drawFG` TAIL | 在GTNL超级接口GUI追加智能倍增开关。仅当容器实现ISmartDoublingContainer时显示。GTNL为运行时可选依赖。 |
| `mixin/ae/MixinGuiSuperDualInterface.java` | `com.science.gtnl.client.gui.GuiSuperDualInterface` | `addButtons` TAIL; `func_146284_a` TAIL; `drawFG` TAIL | 在GTNL超级二合一ME接口GUI追加智能倍增开关。方块形态多一个sidelessMode按钮，按钮列整体下移18像素。 |
| `mixin/gt/MixinMTEHatchInputBus.java` | `gregtech.api.metatileentity.implementations.MTEHatchInputBus` | `saveNBTData` TAIL; `loadNBTData` TAIL; 实现 `ISmartDoublingMedium` | 为GT系样板输入仓实现智能倍增能力。仅当机器实现ICraftingProvider时倍增生效。getMaxMultiplier直接返回配置上限（GT仓缓冲无上限）。**4.5.0-fix19**：开关改三态（0 未设置/1 开/2 关）；未设置时 TenkeiTech `MTEHatchAutoTemplateInputME` 家族默认开、其余仓默认关；显式态才写 `ae2qolSmartDoublingExplicit`，旧存档的 `ae2qolSmartDoubling` 仅对非 TenkeiTech 仓兼容 |
| `mixin/gt/MixinAutoTemplateInputGuiToggle.java` | `gregtech.common.gui.modularui.singleblock.base.MTETieredMachineBlockBaseGui` | `<init>` TAIL; `createBottomLeftCornerFlow` RETURN | **4.5.0-fix19**：TenkeiTech 三台自带模板输入总线（共用 `MTEAutoTemplateInputGui`）的智能倍增开关。按机器类型 `MTEHatchAutoTemplateInputME` 过滤；TenkeiTech 为运行时可选依赖（类探测 + `isInstance`） |
| `mixin/gt/MixinMTEHatchCraftingInputMEGui.java` | `gregtech.common.gui.modularui.hatch.MTEHatchCraftingInputMEGui` | `<init>` TAIL; `createBottomLeftCornerFlow` RETURN | 在GT样板输入仓GUI（2714/2715）底部按钮行追加智能倍增开关。通过BooleanSyncValue双向同步。 |
| `mixin/gt/MixinSuperCraftingInputHatchMEGui.java` | `com.science.gtnl.common.gui.modularui.SuperCraftingInputHatchMEGui` | `<init>` TAIL; `createBottomLeftCornerFlow` RETURN | 在GTNL超级样板输入总成(21504/21505)底部按钮行追加智能倍增开关。GTNL为运行时可选依赖。 |
| `mixin/gt/MixinDualInputHatchUI.java` | `reobf.proghatches.gt.metatileentity.DualInputHatch` | `populateUI` RETURN | 在ProgrammableHatches的DualInputHatch（22130/22179）UI追加智能倍增开关。仅对实现ICraftingProvider的子类显示。PH为运行时可选依赖。 |

### ProgrammableHatches 扩容（编程样板输入总成 MK.III） - 1个Mixin

| Mixin 类路径 | 目标类 | 注入点 | 风险/说明 |
|---|---|---|---|
| `mixin/ph/MixinPatternDualInputHatchAccess.java` | `reobf.proghatches.gt.metatileentity.PatternDualInputHatch` (remap=false) | 接口式 `@Accessor`：`pattern` / `multiplier` / `patternItemCache` / `patternDetailCache` 的读写；`@Invoker`：`onPatternChange()`、`refundAll()` | 让本模组子类 `ph/MTEPatternCraftingBufferMKIII` 把 PH **写死在数组长度里的 36** 换成 144（该类所有功能循环都按 `pattern.length` 走，所以换数组＝换容量）。**不改动 PH 自身行为**，PH 自己的三种变体仍是 36 槽。条目放在公共 `mixins` 列表（服务端同样要换数组）。PH 为运行时可选依赖：目标类未被加载时该 mixin 既不应用也不报错。 |

**该域的坑位（务必保留）**

1. PH 的 `loadNBTData` 里有 `if (multiplier.length < 36) multiplier = new int[36];`——新机器**首次读档必然**把倍率数组缩回 36，
   所以子类必须在 `super.loadNBTData()` 之后重新补齐 4 个数组（`MTEPatternCraftingBufferMKIII#ae2qol$ensureSlots`），
   否则样板窗第 37 格起的倍率读写会数组越界。
2. `pattern` 只能「长度不符才重建 + `System.arraycopy` 搬运」，无条件重建会丢光已放样板；
   `patternItemCache` / `patternDetailCache` 是可重建缓存，直接换新（它们按 `pattern.length` 索引，长度不足会越界）。
3. `@Accessor` setter 依赖运行时 Mixin 的 `AccessorInfo$AccessorType.FIELD_SETTER`（UniMixins 0.3.1 已确认存在）。
   若 PH 升级后字段改名，Mixin 会在目标类加载时**硬失败**（而非静默失效）——这是有意选择的失败模式。
4. 样板窗靠覆写 `protected createPatternWindow2(PanelSyncManager)`（9 列 × 9 可见行可滚动，覆盖 16 行）。
   其中 PH 的三个包私有内部部件（`DragTab` / `PanelDragForwarder` / `NonInteractiveText`）与两个 private 按钮工厂
   已在 `ph/PatternWindowWidgets` 做了等价副本；**PH 升级后需要复核这些副本是否仍与上游一致**。
5. PH 自己的 `DualInputHatch.openGui` 有 `GTGuis.GLOBAL_SWITCH_MUI2 || hasBadge(player)` 前置条件，
   MK.III 的样板窗与 PH 自己的机器**同条件**生效。

### 智能通配样板（机器侧展开与槽位手势）- 5个Mixin（3.20.0-fix31 全部复核）

| Mixin 类路径 | 目标类 | 注入点 | 风险/说明 |
|---|---|---|---|
| `mixin/gt/MixinMTEHatchCraftingInputMEWildcard.java` | `gregtech.common.tileentities.machines.MTEHatchCraftingInputME` (remap=false) | `provideCrafting` HEAD(cancellable); `pushPattern` HEAD; `onPatternChange`/`loadNBTData` RETURN | 索引期把通配样板展开成 N 张具体样板并逐条写 `patternDetailsPatternSlotMap`（缺 key 会 NPE）。**3.20.0-fix31 修正**：包装槽位后必须调用 `SmartWildcardPatternSlot.rebuild(world)`（此前零调用者 ⇒ 永远注册 0 条）；判据改用 `SmartWildcardGate.isConfiguredWildcard`；展开为空时**退回注册模板那一张**（不静默降级成"什么都不注册"）；判否留限频 WARN |
| `mixin/gt/MixinSuperCraftingInputHatchMEWildcard.java` | `com.science.gtnl.common.machine.hatch.SuperCraftingInputHatchME` (remap=false) | 同上四处 | 同上；GTNL 的 `pushPattern` **无判空**（NPE 会穿透到 CPU tick），故 `pushPattern` HEAD 兜底守卫是保命项。3.20.0-fix31 同样补 `rebuild(world)` + 统一判据 + 空展开回退 |
| `mixin/ph/MixinPatternDualInputHatchWildcard.java` | `reobf.proghatches.gt.metatileentity.PatternDualInputHatch` (remap=false) | `provideCrafting` RETURN | 覆盖 PH 22069 / MK.II 22179 / 我们的 MK.III 32108。**3.20.0-fix31**：判据改 `SmartWildcardGate.isConfiguredWildcard`（旧判据要求"已有我们 NBT"，只在 Wild 界面配过的样板会被**静默跳过**） |
| `mixin/ae/MixinDualityInterface.java` | `appeng.helpers.DualityInterface` (@Inject remap=false) | `addToCraftingList` HEAD(cancellable) | ME 接口/样板供应器侧展开。**3.20.0-fix31**：判据同上；展开为空或全部解码失败时**不再 `ci.cancel()`**（那等于该槽一条样板都不登记）→ 放行原生逻辑退化为模板那一张 + WARN |

### NEI 增强/覆盖层 - 6个Mixin

| Mixin 类路径 | 目标类 | 注入点 | 风险/说明 |
|---|---|---|---|
| `mixin/nei/MixinGuiRecipe.java` | `codechicken.nei.recipe.GuiRecipe` (remap=false) | `updateScreen` HEAD | 每次屏幕更新时捕获玩家当前浏览的NEI配方，存储到NeiRecipeCapture，供合并终端"一键填充"按钮读取。 |
| `mixin/nei/MixinGuiOverlayButton.java` | `codechicken.nei.recipe.GuiOverlayButton` (remap=false) | `updateEnabled` TAIL; `overlayRecipe` HEAD (cancellable); `canFillCraftingGrid` HEAD (cancellable) | 合并终端增强NEI"+"按钮：(1) 每帧强制按钮可用；(2) 点击时无条件直传填充样板面板；(3) canFillCraftingGrid对合并终端始终返回true。**3.20.0-fix31**：通配样板相关分支拆成两类 —— GTNH-MUI 的 Wild 窗口走 `WildcardPatternWindow.applyDerivedFromNei`（**就地刷新界面 + 立即写回**，且只认"当前主窗口就是 Wild 窗口"，不再误伤批量样板生成器等其它 GTNH-MUI 窗口）；MUI2 编辑器分支用 `ModularScreen.isActive(MODID,"ae2qol_wildcard_editor")` 收紧后再走带槽位的写回包 |
| `mixin/nei/MixinDefaultOverlayHandler.java` | `codechicken.nei.recipe.DefaultOverlayHandler` (remap=false) | `transferRecipe` HEAD (cancellable); `@Overwrite` assignIngredients | 两大功能：(1) 合并终端NEI直传：拦截transferRecipe直传填充样板面板；(2) 书签优先级分配：重写assignIngredients加入NEI书签优先级加分。 |
| `mixin/nei/MixinPanelWidgetClick.java` | `codechicken.nei.PanelWidget` (remap=false) | `handleClick` HEAD (cancellable) | NEI面板点击快捷操作：(1) Shift+左键从AE2网络取出一组物品；(2) 中键打开AE2合成确认界面。与AE2Things兼容。 |
| `mixin/nei/MixinNEIRecipeWidget.java` | `codechicken.nei.recipe.NEIRecipeWidget` (remap=false) | `draw` TAIL | 在NEI配方界面每个物品格上叠加显示：可合成物品->编码样板小图标；有库存物品->数量角标。受OverlayConfig开关控制。 |
| `mixin/nei/MixinPanelWidgetDraw.java` | `codechicken.nei.PanelWidget` (remap=false) | `draw` TAIL | 在NEI物品面板（左半屏）每个格子上叠加AE2网络库存信息（数量角标、可合成标记）。仅对左侧面板生效。 |

### 网络库存缓存/合成通知 - 2个Mixin

| Mixin 类路径 | 目标类 | 注入点 | 风险/说明 |
|---|---|---|---|
| `mixin/nei/MixinGuiMEMonitorable.java` | `appeng.client.gui.implementations.GuiMEMonitorable` (remap=false) | `postUpdate` HEAD; `setPinsRows` TAIL; `setAEPins` TAIL | 两个功能：(1) 网络库存缓存：在终端postUpdate时缓存网络物品/流体数据到NetworkInventoryCache；(2) 合成pin行自动扩展：当pin产物种类超过当前crafting行容量时自动提升可见行数。仅标准终端：getClass()==GuiMEMonitorable.class精确排除子类。 |
| `mixin/ae/MixinCraftingCPUCluster.java` | `appeng.me.cluster.implementations.CraftingCPUCluster` | `submitJob` RETURN; `completeJob` TAIL | 合成完成通知：捕获玩家提交任务时的信息（玩家、输出物品、网络密钥），任务完成后扫描玩家背包找到匹配网络密钥的INetworkEncodable，向玩家发送CraftingCompletePacket。 |

### 自动样板上传辅助 - 2个Mixin

| Mixin 类路径 | 目标类 | 注入点 | 风险/说明 |
|---|---|---|---|
| `mixin/nei/MixinDefaultOverlayHandler.java` | `codechicken.nei.recipe.DefaultOverlayHandler` (remap=false) | `transferRecipe` HEAD | 拦截配方传输，捕获配方名和GT配方池ID，供自动样板上传使用。 |
| `mixin/nei/MixinRecipeHandlerRef.java` | `codechicken.nei.recipe.RecipeHandlerRef` (remap=false) | `fillCraftingGrid` HEAD; `craft` HEAD | 在NEI配方引用的填充/合成操作前，捕获当前配方的handler名称和GT配方池ID，存储到ClientRecipeNameUtil。 |

### 审查补录（3.35.0-fix7 台账补齐，3.35.0-fix16 摘除 1 条）- 4个已注册Mixin

| Mixin 类路径 | 目标类 | 注入点 | 风险/说明 |
|---|---|---|---|
| `mixin/gt/MixinPatternSlotAccess.java` | `appeng.parts.PatternSlot` (remap=false) | 纯 Accessor | 暴露 `pattern` 字段（protected final ItemStack），供通配样板包装读取。**3.35.0-fix7 补录**（此前台账缺失） |
| `mixin/gt/MixinGtHostAccess.java` | GT `PatternSlot<...>` 内部类 (remap=false) | 纯 Accessor | 暴露 `internalInventory`，GT 样板输入机的槽位组。**3.35.0-fix7 补录** |
| `mixin/gt/MixinGtnlPatternSlotAccess.java` | GTNL `SuperCraftingInputHatchME$PatternSlot` (remap=false) | 纯 Accessor | 暴露 `pattern`（public final ItemStack）。**3.35.0-fix7 补录** |
| `mixin/ph/MixinPatternDualInputHatchProgrammingCircuit.java` | PH `DualInputHatch`（3.35.0-fix5 起，原误钉 `PatternDualInputHatch`——`func_70299_a` 声明在父类） | `func_70299_a`/`setInventorySlotContents` RETURN（双名各一个注入器，`require=0`） | PH 样板仓插入时把 GT 编程电路转写为编程器电路；回调内 `instanceof PatternDualInputHatch` 收窄。**fix5 修复"目标类钉错导致从未生效"**。**3.35.0-fix7 补录** |

### 未注册（保留参考）- 1个Mixin

| Mixin 类路径 | 目标类 | 状态 | 说明 |
|---|---|---|---|
| `mixin/gt/MixinBaseMetaTileEntityWaila.java` | `gregtech.api.metatileentity.BaseMetaTileEntity` (remap=false) | **已从 `mixins.ae2_qof.json` 摘除注册（3.35.0-fix16）** | 3.25.0-fix5 因"注入失败被视为致命 ⇒ BaseMetaTileEntity 类转换中断 ⇒ 启动崩溃"主动停用注入（方法体保留作参考）。3.35.0-fix7 补录时标注其"零注入却仍登记在双端段"的风险；**3.35.0-fix16 正式从配置摘除**——行为零变化（本来不注入任何东西），专用服少一处 `net.minecraft.client.Minecraft` 引用的潜在类加载风险。未来正式实施：加 waila 的 compileOnly 依赖 + 写全 4 个参数（不用 MixinExtras sugar）+ 重新登记 |

### 其他 QoL - 3个Mixin

| Mixin 类路径 | 目标类 | 注入点 | 风险/说明 |
|---|---|---|---|
| `mixin/TileDriveMixin.java` | `appeng.tile.storage.TileDrive` (remap=false) | `updateState` RETURN | 为AE2 Infinity Cell提供兼容。在Drive更新状态后，遍历所有槽位，对ItemInfinityStorageCell实例将其handler附加到cellsMap。 |
| `mixin/ae/MixinTileIOPort.java` | `appeng.tile.storage.TileIOPort` (remap=false) | `transferContents` HEAD (ModifyVariable)；**`getInv` HEAD (Inject, cancellable)**；**`matches` HEAD (Inject, cancellable)**；**`shouldMove` HEAD (Inject, cancellable)** | ①强化版IO端口(TileExIOPort)的传输倍率：目标为 TileExIOPort 时按配置放大每次传输量，带溢出保护（**本项目功能，保留**）。②**3.27.0 换上游 1.0.5 的轮询实现**：AE2 的 `getInv` 每元件只取第一个匹配存储通道就 `break`，多通道元件（本模组无限磁盘）因此只搬一个通道；现在按 `@Unique` 轮转下标逐 tick 返回下一个**有内容**的通道（`EMPTY` 模式跳过 `getUsedTypes()==0` 的通道），并把 `matches`（全通道都空才算已空）与 `shouldMove`（全通道网络侧都空）的判定扩展到全部通道，因此元件只在所有通道搬空/抽空后才弹出。仅对 `ItemInfinityStorageCell` 生效，普通元件逐字节不变。依赖 `AbstractInfinityInventoryHandler.getCellStack()`（3.27.0 补）。⚠️ 本 mixin 属 `required: false` 配置：`@Shadow currentCell/cachedInventory/manager` 若不匹配，Mixin 只记警告并**静默跳过**（IO 端口退回原版单通道行为），部署后必须核对启动日志里的 Mixing 行。 |
| `mixin/ae/MixinPinsHolder.java` | `appeng.items.contents.PinsHolder` (remap=false) | `getCraftingPinsRows` (Redirect) | 合成产物pin行默认开启。原版对"从未设置过的玩家"默认返回DISABLED，此处改为ONE（当配置pinRowEnabled开启时）。 |

### Accessor - 1个Mixin

| Mixin 类路径 | 目标类 | 注入点 | 风险/说明 |
|---|---|---|---|
| `mixin/GuiContainerAccessor.java` | `net.minecraft.client.gui.inventory.GuiContainer` | 无注入，纯Accessor | 暴露GuiContainer私有字段guiLeft、guiTop、ySize，供其他mixin读取GUI布局坐标。 |

### 万能维护仓 - 1个Mixin

| Mixin 类路径 | 目标类 | 注入点 | 风险/说明 |
|---|---|---|---|
| `mixin/gt/MixinMTEMultiBlockBase.java` | `gregtech.api.metatileentity.implementations.MTEMultiBlockBase` | `@Overwrite shouldCheckMaintenance()` | **风险：@Overwrite**。重写整个方法返回 false，使所有多方块机器永远无维护问题。非 SRG 方法（`remap = false`），GTNH 环境下方法名稳定。若其他模组也 @Overwrite 此方法会冲突（目前未发现）。构造函数与 loadNBTData 中 `if (!shouldCheckMaintenance()) fixAllIssues()` 自动修复所有标志位。 |

### 上传取物 / 材质 / GT 注册与迁移 - 6个Mixin

| Mixin 类路径 | 目标类 | 注入点 | 风险/说明 |
|---|---|---|---|
| `mixin/ae/MixinPacketPickBlock.java` | `appeng.core.sync.packets.PacketPickBlock` | `serverPacketData` HEAD，`remap = false`（**fix52 起不再 cancellable**） | fix47：世界里中键取物的兜底。判定顺序刻意做成"能不管就不管"——解析不出物品 / 背包已有 / 无可用无线终端 / 网络还有存量 一律放行原版，仅「无存量 + 有样板」才接管。被点物品经反射读私有 `pickedBlock`，取不到就放行。整个注入体 try/catch 包裹，异常一律退化为放行。<br>**fix52**：判定仍在同步段，**开界面改为 `ServerTerminalHelper.scheduleServerTask` 归队服务端 tick 线程**——AE2 的包处理器走 FML `FMLEventChannel` 的 `ServerCustomPacketEvent`，**运行在网络线程上**，在那种线程里替换 `player.openContainer`／开界面不会生效（NEI 面板中键那条路径一直归队，实测可用；两条路径共用同一个开界面方法，差异只有线程）。同时不再 `cancel()`：目标情形下原版本就无操作。 |
| `mixin/client/MixinTextureMap.java` | `net.minecraft.client.renderer.texture.TextureMap` | `registerIcons` / `func_110573_f` TAIL，`remap = false` | fix45/fix46 v7 材质方案 B：**每次**调用都补注册 25 张 v7 路径，仅 `textureType == 0` 生效；图标回填 `ModTextures.registerBaked`。**不可改成"只注册一次"**——`registerIcons()` 开头会 `mapRegisteredSprites.clear()`，启动期会多次执行，只注册一次会让真正装载的那一轮没有这些路径，sprite 尺寸 0×0 → 机器透明。反射解析 MCP/SRG 两套成员名。 |
| `mixin/gt/MixinBaseMetaTileEntityIdMigration.java` | `gregtech.api.metatileentity.BaseMetaTileEntity` | `setInitialValuesAsNBT(Lnet/minecraft/nbt/NBTTagCompound;S)V` HEAD，`remap = false` | fix48：旧存档 MTE ID 迁移。仅当 `mID` 为 32100/32101 **且** NBT 含本模组专属键（`ae2qolNO`/`ae2qolNF`/`ae2qolVT`）时改写为 32106/32107；fissionevolved 的 `Fission*` 键不会误判。方法名按完整描述符写，避免重载歧义。 |
| `mixin/gt/MixinProcessingLogicSpeed.java` | `gregtech.api.recipe.ProcessingLogic` | `process` HEAD (cancellable)，`remap = false` | 仅当 `machine instanceof MTEMultiBlockBase` 时接管；跨配方并行与 EU/时长/输出合并的饱和判界。**风险点见审查 A02/A03/A19**：绕过了原生 `validateRecipe`/`applyRecipe` 链，降回 1 或拆仓后 supplier 覆盖未显式恢复。 |
| `mixin/gt/MixinCommonBaseMetaTileEntityMultiblockRegistry.java` | `gregtech.api.metatileentity.CommonBaseMetaTileEntity` | `handleFirstTick` TAIL，`remap = false` | 多方块主机识别注册表：首 tick 登记，供上传目标识别多方块主机（fix14 起）。仅对 `IGregTechTileEntity` 生效。 |
| `mixin/ae/MixinGuiCraftConfirm.java` | `appeng.client.gui.crafting.GuiCraftConfirm` | `initGui` TAIL、`actionPerformed` HEAD(cancellable)、`drawFG` HEAD | 合成确认界面的提交/产物捕获与按钮；`drawFG` 分支用 try/catch 兜底（见 P2-027 的静默捕获策略）。 |

---

## 已知风险

> 记录容易踩坑、会和其他模组冲突的注入点

1. **`split("\\n")` 陷阱**：Java 正则中 `\n` 匹配真实换行符 LF，**不是**字面反斜杠+n。拆 lang 字面 `\n` 必须用 `TooltipTextButton.langLines(key)`（内部 `replace("\\n","\n")` 字面替换）后再 `split("\n")`。3.3.7~3.9.0 的三处 ModularUI mixin 曾因此换行从未生效（3.10.0 修复）。

2. **Mixin target 静默失效**：Mixin target 写错会静默失效，不崩溃但功能无效，必须以 mixin.log 为准。

3. **AE2部分类被GTNH修改**：不能直接照搬原版AE2的Mixin，需核对GTNH 2.9.0-beta-3（rv3-beta-1050）的实际类结构。已知 API 变动例：`BlockIOPort.getRenderer()` 返回类型收窄为 `RenderIOPort`、`ContainerPatternTerm.outputSlotsClient` 字段移除、`IInterfaceViewable.getNameSuffix()` 由 `String` 改为 `IChatComponent`（均在 fix49 处理）。

4. **可选依赖的Mixin**：GTNL、ProgrammableHatches 等为运行时可选依赖，目标类缺失时需静默跳过（resources 配置 `required:false`，但**没有** `IMixinConfigPlugin`，裁剪环境未验证，见 P2-029）。

5. **反射访问私有字段**：MixinCraftingCPUCluster 通过反射访问私有内部类（TaskProgress、finalOutput、CraftingCpuDiagnostics），需注意混淆映射。同类做法还有 `MixinPacketPickBlock` 读 `pickedBlock`、`MixinTextureMap` 解析图集成员、`ClientProxy.applyClientSwap` 反射读样板终端的私有 `outputs`。

6. **MTE 数字 ID 是独占资源**：ID 只写数字、不写类名，重号会让注册直接失败（启动期抛 `IllegalArgumentException`，且常被别的类加载错误掩盖）。新增/改号前必须查 `docs/dumps/metatileentity.csv`（b3 全表），且**换号必须配套 `MixinBaseMetaTileEntityIdMigration` 之类的存档迁移**，否则旧存档终端配置丢失。历史教训：32001（GT 本体占用）→ 32101（b3 fissionevolved 占用）→ 32107。

7. **图集"sprite 尺寸 0×0"= 没进图集**：`TextureMap` 的 `registerIcons()` 会先 clear 清单，且启动期会执行多次；任何"只注册一次"的开关都会让真正装载的那一轮清单缺失，渲染结果不是紫黑而是**透明**（UV 全 0），不要误判为资源包问题。

8. **IO 端口只认一个存储通道（AE2 上游行为，fix51 踩到；3.27.0 换实现）**：`TileIOPort.getInv(ItemStack)` 在
   `AEStackTypeRegistry.getAllTypes()` 里取到**第一个**能返回非空 inventory 的通道就 `break`，
   而 `tickingRequest` 对每个元件每 tick 只搬运这一个通道。注意 `getAllTypes()` 返回的是
   `registry.values()`，即 **HashMap 顺序**（确定顺序的是 `getSortedTypes()`：ITEM→FLUID→其它），两者不要混用。
   后果：**任何多通道元件**在 IO 端口里都会静默丢掉其余通道；单通道元件不受影响，
   于是"普通流体元件能搬、多通道元件只搬物品"这种不对称很容易被误判成元件自身的问题。
   **3.27.0 起改用上游 1.0.5 的轮询实现**：`getInv` HEAD 注入按 `@Unique` 轮转下标返回下一个有内容的通道，
   并把 `matches`/`shouldMove` 的"搬空/抽空"判定扩展到**全部通道**（依赖新增的 `AbstractInfinityInventoryHandler.getCellStack()`）。
   旧 fix51 的"RETURN 补搬"已删除：它给每个剩余通道各发一份完整预算（多通道元件吞吐 ×n），
   且不参与 `shouldMove`，可能在校验通道已空、别通道还有货时弹出元件。**代价**：批量搬运变慢（按通道轮转）。
   ⚠️ 该 mixin 在 `required: false` 的配置里：若 `@Shadow` 的 `currentCell`/`cachedInventory`/`manager` 与 AE2 字段名不符，
   Mixin 只记警告并**静默跳过**（IO 端口退回原版单通道），启动日志必须核对是否真的 Mixing 过。

9. **本整合包「中键取物（含 NBT）」的主人是 SNL，不要再自研也不要抢注入点（3.23.2 删除教训）**：
   `【私货】sciencenotleisure` 的 `MixinMinecraft.onBeforePickBlock` 在 `Minecraft.func_147112_ai`
   （= `middleClickMouse`，SRG 名）HEAD 注入并 `ci.cancel()`，它自己按 **Ctrl** 分流：
   Ctrl 按下 → `ClientUtils.onPickBlockNBTRange(...)`（1000 格远程取物 + C2S `GetTileEntityNBTRequestPacket`
   取服务端 TE 的**完整 NBT** → S2C `TileEntityNBTPacket.apply()` 生成带 `BlockEntityTag`
   与 `(+NBT)` lore 的物品，**仅创造模式**入快捷栏），否则 → `onPickBlockRange(...)`（无 NBT）；
   放置写回在 SNL 的 `MixinForgeHook.preOnPlaceItemIntoWorldRewrite`（改写 `ForgeHooks.onPlaceItemIntoWorld`）。
   **原版/Forge 1.7.10 本身没有这个能力**：`ForgeHooks.onPickBlock` 无 Ctrl/NBT 分支，
   `ItemBlock.placeBlockAt` 无 `BlockEntityTag` 还原，全树 `BlockEntityTag` 出现 0 次（1.8 才引入）；
   Hodgepodge 的 `MixinForgeHooks_ModernPickBlock`（`config/hodgepodge.cfg` 的 `B:modernPickBlock=true`）
   **只做生存模式快捷栏选取**，与 NBT 无关。
   3.23.0/3.23.1 我们自研的那套（`mixin/mc/MixinItemBlockOnItemUse` + `blockcopy/*` + `BlockCopyRequestPacket`）
   已在 **3.23.2 整体删除**：Forge `InputEvent.MouseInputEvent` **不可取消**，`return true` 只跳过自家逻辑、
   拦不住 SNL，结果两条链路同时写同一个快捷栏格（用户实测「拿到的东西完全不对、箱子里的东西没带过来」）。
   **取证方法备忘**：判断"谁注入了哪个方法"要看 `javap -v` 的 `@Inject(method=[...])` 与 `config/*.cfg`；
   **不要用 `findstr` 扫 jar**（条目 deflate 压缩，字符串搜不到，会得出错误结论）。

10. **专用服务器上"加载到客户端类"会直接抛错 —— 服务端方法里绝不能出现客户端类型（3.23.2-fix1 踩到）**：
   Forge 的 `SideTransformer` 在 SERVER 侧拒绝加载 `@SideOnly(CLIENT)` 的类，报
   `Attempted to load class <notch 名> for invalid side SERVER`（`GuiScreen` = `bdw`），外层表现为
   `NoClassDefFoundError: net/minecraft/client/gui/GuiScreen`。
   **触发点不是"类加载"而是"第一次执行到引用该类的指令"**（HotSpot 的校验是惰性的）——本轮异常栈因此指向
   `getServerGuiElement` 里那条 `xxxWindow.createWindow(...)` 调用（**没有** `createWindow` 帧）。
   ⇒ **规则**：`IGuiHandler.getServerGuiElement` 里**只准建"服务端安全"的容器**（原版 `Container`，或 MUI1 的
   `ModularUIContainer` + 空 `ModularWindow`）；**窗口构建（`createWindow`）只能在 `getClientGuiElement` 里做**。
   本仓踩坑实例：Wild 通配窗口 / 批量样板生成器两个搬运界面（MUI1）在服务端也建窗口，而窗口类里有
   `Minecraft.getMinecraft().displayGuiScreen(new GuiTextInputDialog(...))`（fix43 的「改」按钮）⇒
   专用服务器上右键**完全没反应**，单机却一切正常（CLIENT 侧不受 `SideTransformer` 约束）。
   排查要点：**客户端日志一条错都没有**，必须看**服务端**日志才会出现上述 `NoClassDefFoundError`。
   修法见 `merged/ServerSafeModularContainer`（3.23.2-fix1）。

---

## 按功能域汇总

> 与 `mixins.ae2_qof.json` 对齐，共 **49 条**（`mixins` 段 31 + `client` 段 18，逐条对应；
> 3.35.0-fix16 摘除零注入的 `MixinBaseMetaTileEntityWaila` 后由 44 → 43；
> 3.35.0-fix7 起 `MixinCommonBaseMetaTileEntityMultiblockRegistry` 另含 onUnload 注入）。

| 功能域 | 文件数 | 涉及文件 |
|--------|--------|----------|
| 智能倍增 (Smart Doubling) | 11 | MixinDualityInterface, MixinContainerInterface, MixinCraftingCPUCluster, MixinGuiInterface, MixinGuiSuperInterface, MixinGuiSuperDualInterface, MixinMTEHatchInputBus, MixinAutoTemplateInputGuiToggle, MixinMTEHatchCraftingInputMEGui, MixinDualInputHatchUI, MixinSuperCraftingInputHatchMEGui |
| NEI 增强/覆盖层 | 6 | MixinGuiRecipe, MixinGuiOverlayButton, MixinDefaultOverlayHandler, MixinPanelWidgetClick, MixinNEIRecipeWidget, MixinPanelWidgetDraw |
| 网络库存缓存/合成通知 | 2 | MixinGuiMEMonitorable, MixinCraftingCPUCluster |
| 自动样板上传辅助 | 2 | MixinDefaultOverlayHandler, MixinRecipeHandlerRef |
| 其他 QoL | 4 | TileDriveMixin, MixinTileIOPort, MixinPinsHolder, MixinBlockIOPortNeighborGuard |
| Accessor | 1 | GuiContainerAccessor |
| PH 扩容（编程样板输入总成 MK.III） | 1 | MixinPatternDualInputHatchAccess |
| 万能维护仓 | 1 | MixinMTEMultiBlockBase |
| 上传取物/材质/GT 注册与迁移 | 6 | MixinPacketPickBlock, MixinTextureMap, MixinBaseMetaTileEntityIdMigration, MixinProcessingLogicSpeed, MixinCommonBaseMetaTileEntityMultiblockRegistry, MixinGuiCraftConfirm |

### ME 任务检测器邻居更新守卫（4.5.0-fix20）- 1 个 Mixin

| Mixin 类路径 | 目标类 | 注入点 | 风险/说明 |
|---|---|---|---|
| `mixin/ae/MixinBlockIOPortNeighborGuard.java` | `appeng.block.storage.BlockIOPort` | `func_149695_a`（`onNeighborBlockChange`）HEAD，`cancellable`，`remap = false` | `BlockQuestDetector` 复用 `BlockIOPort` 渲染管线，实体却是 `TileQuestDetector`；父类 final 方法会 `checkcast TileIOPort`，邻居更新必崩。仅当 `world.getTileEntity(x,y,z)` 不是 `TileIOPort` 时 `ci.cancel()`；普通 IO 端口与 `TileExIOPort` 不受影响。若 AE2 改动/移除 `func_149695_a`，注入会失效（配置 `required:false`，不会打崩启动，但崩溃会回归），升级 AE2 时必须 `javap` 复核。 |


## 2026-12-29 fix31：OTH 大型电路装配机目标包迁移
- 文件：src/main/java/com/wztwzt/ae2_qof/mixin/compat/MixinOthLargeCircuitAssemblerTier.java
- OTH 2.2.1.5 真实类：com.newmaa.othtech.common.machine.OTELargeCircuitAssembler（旧 2.2.1.1 无 common）。
- javap 验证 checkEnergyHatchTier() 的 MTEHatchEnergy.mTier、MTEHatch.mTier 读取仍为 byte，偏移 36/83；Redirect 无需改变逻辑。
- 本地旧构建 fix30 与游戏里同名 fix30 的 ZIP 内容仅该 class 不同；后者已经是新类名，本轮把热补丁同步源码。
- 实测：验证 mixin 日志、普通供电仓行为、自适应仓跨档位后处理电压；暂未部署 fix31。

## 2026-12-29 fix34：智能倍增 Mixin
MixinCraftingCPUCluster 的 executeCrafting 注入点未改变，仅修正自定义执行路径的批量限制、接收量、退款和 taskValueAdd 出错处理；实际 AE2 1104 TaskProgress.value、workableTasks/tasks/finalOutput 与 diagnostics 方法经 javap 核对。TenkeiTech 1.1.7 pushPatternBatch 改为 WrapOperation 六参数；桥兼容新旧方法但不声称模拟直接 push 完整保留全部其他 Mod wrapper。PH 0.3.0p1 仍返回 int[]{轮数}，原生 staging 机制已变化；真实联合验证未进行。详见 docs/SMART_BATCH_FIX34.md。
