# 4.5.0-fix45（2026-12-30）

- 无限存储元件提示显示当前 NEI「用途」绑定。未绑定时仅显示 Ctrl 科学计数提示；玩家原有快捷键保持原样。
- 原隔离 2.9.3 存档确认新版提示显示 G，实际按 G 可查看已保存元件的物品与水。Windows 283 项回归通过，含 6 项文件锁。详见 `docs/INFINITY_NEI_KEY_FIX45.md`。

# 4.5.0-fix44（2026-12-30）

- 修复未安装 Programmable Hatches 时，普通 GT 接口开启智能倍增导致 AE 合成 CPU 报错并暂停的问题。只在已确认支持多轮推送的仓调用 PH 接口。
- 官方 GTNH 2.9.0 专用服的真实 ME 合成 CPU 首次推送 3 个铁锭，GT 磨粉机产出恰好 3 个铁粉，输入槽清空。
- Windows 构建、Checkstyle 和七组 279 项回归通过，包括 6 项 Windows 文件锁检查。详见 `docs/SMART_BATCH_OPTIONAL_PH_FIX44.md`。

# 4.5.0-fix43（2026-12-29）

- 修复 AE2 1104 打开二合一终端时的容器类型转换崩溃。布局使用客户端专用视图，物品、样板及同步仍由现有合并容器处理。
- 在原 GTNH 2.9.3 隔离存档重新打开方块界面，100 个客户端 tick 正常，接口样板取出与放回已见服务端记录。Windows 构建、Checkstyle 与 270 项回归通过。详见 `docs/MERGED_TERMINAL_LAYOUT_FIX43.md`。

# 4.5.0-fix42（2026-12-29）

- 修复收发器从存档重新加载后相邻实体 AE 边未恢复的问题。隔离实例实测清空无线频率仍保留该实体边。
- 270 项 Windows 回归全过。详细实机范围见 `docs/WIRELESS_PHYSICAL_RELOAD_FIX42.md`。

# 4.5.0-fix41（2026-12-29）

- 修复自适应仓在合法负频率下跳过扣电和解绑的问题。官方 GTNH 2.9.0 专用服已确认频率 `-43240` 实际扣 7 EU，解绑后旧成员移除。
- Windows 本地重编译、Checkstyle、270 项回归通过。详见 `docs/ADAPTIVE_SIGNED_FREQUENCY_FIX41.md` 和 `docs/GTNH_WINDOWS_LIVE_FIX40.md`。

# 4.5.0-fix40（2026-12-29）：无线收发器实机断链修复

- 修复清空接收端频率后 tick 跳过实际断链，改频、切换角色及暂停清理当前连接。
- 连接按对象身份跟踪，多接收器互不误伤；只销毁自身无线边，不误删物理 AE 连接。
- 自动生成两个模组的 mcmod.info 版本；fix39 实机 22 项中 21 通过 1 失败。云端完整构建成功，真实 Minecraft 依赖下七组常规回归259项全部通过（Windows锁文件6项未复跑）；旧版2个模拟复现均失败、修复版均通过。实际 GTNH fix40 复测尚未完成。详见 docs/WIRELESS_LIVE_FIX40.md。

# 4.5.0-fix39（2026-12-29）：批量编码、定位与快捷合成

- 批量编码失败不转移旧输出；逐张校验实际空白样板和背包容量，满包保留剩余物品。
- 快捷合成切换至服务器任务重新读取库存和终端；刷新/定位拒绝损坏包、过期容器和未加载的目标。
- 自适应索引排除未成型或被替换的主机，兼容激光仓写入前重新确认当前归属；安全落脚要求实体承载面。
- 17 项新增回归，累计 245 项通过；离线构建成功，未部署，实际游戏验证尚未完成。详见 docs/TERMINAL_HOST_FIX39.md。

# 4.5.0-fix38（2026-12-29，终端物品守恒与操作包）

- 无线取物在模拟前限制真实背包容量，按实际插入数处理余量；上传、召回和矩阵样板单件转移按槽位读回确认，拒绝则在明确条件下回滚。
- 供应者位置优先精确匹配，冲突需 ID 消歧；访问权限、当前 GUI 会话及损坏包校验进一步收紧，非法动作不默认清空。
- 新增38项回归，累计228项全部通过，离线构建成功；不部署，实际游戏验证仍待进行。详见 docs/TERMINAL_FIX38.md。

# 4.5.0-fix37（2026-12-29，自适应能源仓与机器索引）

- 修复 ULV 被旧仓覆盖、存档电流未恢复、统计读档旧数据、终端加载顺序导致历史统计丢失及重复采样。
- 动力仓和激光接收仓按实际扣除 EU 量入账、明确拒绝回滚，不再将蒸汽或未扣电量当作电网收入。
- 机器索引分片按玩家隔离，限制大小/数量/超时，使用服务端线程写库，缓存原子替换且失败保留旧文件。
- 新增 43 项回归，累计 190 项通过；本地离线构建成功，独立修复源码分支，仍待游戏集成验证。详见 docs/ADAPTIVE_MACHINDEX_FIX37.md。

# 4.5.0-fix36（2026-12-29，智能通配符修复）

- 多输入规则按槽解析真实矿词；多输出显式匹配及数量按槽生效，缺失对应物不再误生成模板产物。
- 固定输入/输出 NBT、空槽、整数数量保留；验证规则边界、全候选黑白名单、排除列表拷贝和缓存隔离。
- 旧版 11 项探针中 6 项失败，修复后全部通过；扩展至 28 项，累计 147 项回归通过。本地离线构建成功，未部署；详见 docs/SMART_WILDCARD_FIX36.md。

# 4.5.0-fix35（2026-12-29，本地无线 AE 修复）

- 修复单方块破坏误拆整个频道、带冒号的频道误断开、频道删除后持久化幽灵绑定。
- 修复暂停后重连、发信器生命周期误删其他发信器、活跃异主发信器被覆盖、连接器切换残留以及高亮开关反转。
- 本地离线构建成功；无线 33、无限存储 50、倍增 36，共 119 项独立 JVM 断言通过。未部署，实际游戏验证仍待进行。详见 docs/WIRELESS_FIX35.md。

# 4.5.0-fix34（2026-12-29，本地智能倍增守恒修复）

- 修正倍增轮数实际受 pushCap、剩余轮数、整数边界与产物数量约束；单轮不降为零，乘法和退款精确计算，非法 PH 接收数/任务余额中止而不重放；实际不足量的处理样板拒绝推送。
- TenkeiTech 1.1.7 原生批量桥兼容五/六参数（真实 WrapOperation 类型），实际 factor 使用 long，清除批次标记，校验任务扣减，未知调用异常暂停 CPU。
- 修正批量产物诊断数量与 int 回调溢出，任务读写错误不静默忽略。
- 36 项批量算术/桥接断言 + 50 项存储回归全部通过，构建成功；未运行整合包、未部署，真实跨模组守恒仍待实机验证。详见 docs/SMART_BATCH_FIX34.md。

# 4.5.0-fix33（2026-12-29，本地存储并发修复）

- 物品、流体、源质三个 InfinityInventoryHandler 不再先读余额再扣减且忽略实际返回值；统一返回记录锁内 extractX 的实际结果，SIMULATE 不改变账本。
- ItemStackKey 的 UID/物品缓存采用同步的二次检查，先写完整结果再发布 volatile 完成标志，防止暂时不可见的 null 被下游原型缓存永久认定为缺失。
- fix32 的 43 项回归与新增 7 项并发/模拟断言全部通过，共 50 项：8 线程并发抽取三通道各 1000，实际累计与账本扣减一致；320 次并发 UID 读均完整。编译成功，未做游戏内并发复现。Apeiron 直接 shadow 字段的外部并发路径仍需另查。
- 未部署，未推送，未触碰正式存档。

# 4.5.0-fix32（2026-12-29，本地无限存储安全修复）

- 归档恢复：归档期间不再创建同 UUID 空账本；恢复前拒绝未落盘数据、已存在活动文件和待核对临时文件，验证归档 NBT，成功后清除旧缓存。
- 旧版 NBT：读取合法整型数量且保持新字符串格式；损坏、负数或重复记录拒绝加载整份记录，避免静默丢弃。旧 WorldSavedData 不再发布部分迁移记录；新文件磁盘回读确认后才归档旧文件。
- 快照：物品、流体、源质及 EU 的 CellCount 独立复制，外部写入不影响真实账本。
- 保存：同目录临时文件 force 后原子替换旧文件；失败保留旧文件、候选文件及 dirty，不使用旧 safeWrite 的先删后改名方案。
- 43 项独立合成数据回归通过，包括 Windows 文件锁失败仍保持原文件哈希。构建成功（Checkstyle/Spotless 跳过）；未部署，未碰真实存档。详见 docs/INFINITY_STORAGE_FIX32.md。

# 4.5.0-fix31（2026-12-29，本地 GTNH 2.9.0 兼容修复分支）

- 修复 PH 编程样板输入总成镜像在 PH 创造页重复出现：父类构造器添加一个新的 ItemStack，原 remove(new ItemStack(...)) 按对象引用匹配失败；改为按物品、数量、meta、NBT 内容匹配移除。保留 MTE ID 32112、配方、绑定及 NBT 行为。
- 将 20 项游戏 Mod 依赖对齐实际 GTNH 2.9.0_migrated 实例，解决旧 NEI 与 Thaumic Energistics 依赖离线缺失问题；逐个校验依赖 SHA256。
- OTH 2.2.1.5 的大型电路装配机类名迁移到 com.newmaa.othtech.common.machine.OTELargeCircuitAssembler。javap 确认 checkEnergyHatchTier 两处 mTier 读取仍在。已同步到源码，保留实际运行 fix30 中既有的单类热补丁。
- 构建：Java 17，Gradle build --offline -x spotlessJavaCheck -x spotlessCheck -x checkstyleMain 成功；Checkstyle 依赖未缓存，未执行；无 JUnit 测试源。仍有 Mixin 注解处理器警告，游戏内注入与功能需要实测。
- 不改 master、不推送、不替换游戏 JAR、不修改正式存档。本轮依赖清单及验收步骤见 docs/GTNH_2.9.0_COMPAT_FIX31.md。

# 4.5.0-fix30 —— 自适应电网 UI 偏移 + 9.2E 显示上限（2026-11-14）

## 审查范围

- 只修用户实测的两个问题：设置/状态页内容整体向下偏移；监控页电网蓄电到 `9.2E`（约 `Long.MAX_VALUE`）后不再增长/不显示真实值。
- 同步四个自适应仓 GUI 的 Grid 行与两处补电逻辑，避免“终端显示无上限、仓 GUI/补电仍有 9.22E 语义”的半修状态。
- 不改 GT 全局电网账户、不改四个仓的槽位/白名单/主机反查、不改 WAILA 既有精确显示。

## 根因

1. **页面偏移**：MUI2 2.3.92 的 `PagedWidget.addPage()` 只把子页加入列表并 `setEnabled(false)`，**不做 pos/size 布局**；`DimensionSizer.applyMarginAndPaddingToPos()` 在子页没有显式位置时会把父控件 padding 加到页面位置。`buildStatusTab` 用 `.size(CONTENT_W,0)`，`buildSettingsTab` / `buildFrequencyTab` 用 `.coverChildren()`，页面既无显式原点、高度又由内容决定；设置页内容实测约 `227px`，超过 `PAGE_H=180`，于是整体下移/被裁。`buildMonitorTab` / `buildHatchListTab` 也没有显式原点。
2. **9.2E 显示上限**：监控页总量行走 `LongSyncValue` + `AdaptiveHatchHelper.getGridEULong()`，后者执行 `eu.min(BigInteger.valueOf(Long.MAX_VALUE)).longValue()`；客户端 `networkOwner == null` 时 `formatGridEUPrecise` 直接回退钳制值，固定显示 `9.22E`。预测行的 `biGridExact()` 在客户端同样返回 `ZERO`，导致预计耗尽时间显示 `∞`。统计行早已走 `StringSyncValue`，所以只有总量/预测漏改。
3. **补电语义**：`AdaptiveNetHatch` / `AdaptiveNetLaserHatch` 仍先 `getGridEULong` 再 `Math.min`；虽然 `headroom` 不会超过 long，实际补电量未被压低，但代码仍保留 9.22E 钳制语义，与“无上限”目标不一致。

## 变更

1. **五个页面全部显式定位/定尺**：`buildStatusTab` / `buildSettingsTab` / `buildFrequencyTab` / `buildMonitorTab` 改为 `.pos(0,0).size(CONTENT_W,PAGE_H)`；`buildHatchListTab` 补 `.pos(0,0)`。页面不再依赖 MUI2 的隐式锚点，也不再把父 padding 算进页面位置。
2. **设置页压回 180px**：混插提示 `40→28px`，页面 `childPadding(4→1)`；四行槽位与两行提示不变，内容约 `176px`，不再溢出 `PAGE_H=180`。
3. **终端总量/预测改精确串**：`gridEUSync` 由 `LongSyncValue("wGE")` 改为 `StringSyncValue("wGX")`，服务端 getter 直接 `getGridEUBigInteger(owner).toString()`；监控页总量行与预测行都用 `biFromString` 解析同一串，不再读客户端 GT 全局账户。
4. **四个仓 GUI 的 Grid 行改精确串**：`AdaptiveNetHatch` / `AdaptiveNetLaserHatch` / `AdaptiveNetDynamoHatch` / `AdaptiveNetLaserTargetHatch` 的 `LongSyncValue` 改为 `StringSyncValue`，显示走 `AdaptiveHatchHelper.parseEUString` + `formatEUExact`；删除各仓私有 `formatEU(long)`。
5. **两处补电改 BigInteger 域取 min**：`AdaptiveNetHatch` / `AdaptiveNetLaserHatch` 先取 `getGridEUBigInteger(owner)`，`gridBig.min(BigInteger.valueOf(headroom)).longValue()` 补电；`lastGridEU` 仍保留 long 快照，供旧显示/兼容路径使用。`getGridEULong` 保留但不再是这两条链的数据源。
6. **超大值显示兜底**：`AdaptiveNetTerminal.formatKMG(BigInteger)` 在 `E` 档仍 `>=1000` 时改用科学计数（如 `1.00e21`），避免 `1000000.00E` 巨串；这只是显示格式，不是数值上限。

## 验证

- `JAVA_HOME=E:\java17`、`.\gradlew.bat compileJava --offline` 通过。
- `.\gradlew.bat spotlessApply --offline` 通过；完整 `.\gradlew.bat build --offline` 通过（含 `spotlessJavaCheck` / `spotlessCheck` / `checkstyleMain` / `jar` / `reobfJar` / `sourcesJar`）。
- 主 jar `build/libs/AE2-QoL-4.5.0-fix30.jar`：`2,067,898 B`，SHA256 `9B1DCC5078DAF1F0EE9CE787119EEE613E3093611658A73A7C4E69408B3ACD56`；`-dev.jar`：`2,062,099 B`，SHA256 `AAA8F4AC4BBBB5FADC9ECA42DCD1BE26ADDC367FEC0EB40ABCC37DA20EFEA5FA`；`-sources.jar`：`1,557,344 B`，SHA256 `426D0FF796949DD428BE49890E60B96DBBEAFDE858769308642C976FC553931C`。
- 主 jar 内 `mcmod.info` 两个条目的版本均为 `4.5.0-fix30`；`jar tf` 复核五个自适应类与 `AdaptiveHatchHelper` 均在包内。
- 交付副本 `D:\下载\需更新模组\AE2-QoL-4.5.0-fix30.jar` 与本地主 jar 同大小、同 SHA256；**未替换游戏内 mods**。

## 待实测

- 打开终端设置/状态页，确认首行不再整体下移、设置页四行槽位与两行提示都完整可见。
- 电网余额超过 `9.22E` 后，监控页总量继续显示真实值（如 `15.80E`），预测行不再因客户端余额为零显示 `∞`。
- 四个仓 GUI 的 Grid 行在超 9.22E 时显示精确值；两处补电仓在电网超限时仍按 `halfStore - currentStored` 正常补电。

---

# 4.5.0-fix29 —— 删除两个死入口 + 无线/Wild/命令/蒸汽自检修复（2026-11-14）

## 审查范围

- 基于只读审计确认的“用户可见入口、可直接复现”的问题；不重构无关逻辑。
- 用户明确选择：APG 102 仓储/详情 **删除**，复合通配样板 GUI 141 **删除**；不强行接线，也不注册成新入口。

## 变更

1. **删除 APG 102 虚拟仓储/详情整族**：移除 `GuiPatternStorage` / `GuiPatternDetail` / `ContainerPatternStorage` / `ApgStubs`、`PatternStorage`、`PacketStorageAction`、`apgport` 的死代理与死物品注册；`ItemPatternGenerator` 不再有 `GUI_ID_STORAGE`、蹲下开 102 或导出仓储的分支；`GuiHandler` / `MergedGuiHandler` 只接受 101。**保留** APG 101 主生成器、`GuiPatternGen`、`RecipeCacheStorage` / `RecipeCacheService` 与其余网络包。
2. **`PacketGeneratePatterns` 不再被旧仓储文件阻断**：原逻辑只要 `PatternStorage` 非空就拒绝生成；仓储删除后同步移除该检查，旧存档残留文件不再影响主生成器。
3. **删除复合通配样板 GUI 141 整族**：移除 `ItemCompositeWildcardPattern` / `CompositeWildcardPatternWindow` / `CompositeWildcardPatternState` / `CompositeWildcardPatternGenerator` / `CompositeWildcardRecipe` / `MessageUpdateCompositeWildcardConfig`，以及 `WildportIds` 的 141、`WildcardGuiHandler` 的 141 分支、`WildcardNetwork` 的复合包注册、`ModItems` 的复合物品字段。`WildcardPatternGenerator` 中所有 composite 分支同步剥离；**普通通配样板 130/140、Wild 窗口、普通生成/计数/预览/候选材料路径保持不变**。
4. **无线网络分配器 GUI ID 冲突修复**：`BlockWirelessDistributor.GUI_ID` 从 `130` 改为 `142`。130 被 `ItemSmartWildcardPattern` 占用且 `MergedGuiHandler` 先处理 130，导致分配器右键永远打不开；142 为空闲 ID，分配器分支现在可达。
5. **Wild「改」按钮重开修复**：`MessageReopenWildGui` 从“打开 130、坐标固定 0”改为打开 `WildportIds.GUI_WILDCARD_PATTERN`（140），并把 `player.inventory.currentItem` 作为槽位传入；不再依赖快捷栏第 0 格，也不会打开旧 `GuiSmartWildcard`。
6. **机器索引 `export` 帮助/Tab 补全**：`CommandAe2QoL` 的 `machindex` usage 与补全列表补上 `export`，与 `MachIndexCommand` 已有的 `case "export"` 对齐。
7. **GTNL 蒸汽自检补漏**：`SteamElevatorTuning.TARGET_CLASSES` 增加 `SteamEntityCrusherModule`，自检从 5 个模块变为 6 个；`MixinSteamEntityCrusherTuning` 静默失败时不再被“5/5 通过”掩盖。
8. **文档同步**：`docs/MOD_MAP.md` 更新 APG 102 已删除、分配器 GUI 142、复合 141 已删除、Wild 编辑器/NEI 已交付、PH 真实 modid；README 中英版本与 jar 名更新为 `4.5.0-fix29`；`CHANGELOG` 记录本版。

## 刻意不动

- 不恢复 APG 102 仓储写入；不把复合样板重新注册成物品/配方。
- 不改变普通通配样板 130/140 的规则、展开、计数与预览逻辑。
- 不把无线分配器已有存档数据迁移到新 GUI ID（GUI ID 只影响界面分发，不写入方块 NBT）。
- 线程引擎保持“用户拍板停用”的现状，不当作 bug 修复。
- 旧库存统计终端 32101 迁移缺口按用户实测“当前正常”处理，不列入本版修复。

## 验证

- `.\gradlew.bat compileJava --offline` 通过（Java 17）。
- `.\gradlew.bat spotlessApply --offline` 通过；完整 `.\gradlew.bat build --offline` 通过（含 `spotlessJavaCheck` / `spotlessCheck` / `checkstyleMain` / `jar` / `reobfJar` / `sourcesJar`）。
- 主 jar `build/libs/AE2-QoL-4.5.0-fix29.jar`：`2,068,869 B`，SHA256 `481C18A691DB114A36A4E8D1A544C76491C2E8D73EC3C8B1F39D92A37ADB3891`；`jar tf` 复核已无 `CompositeWildcard*`、`GuiPatternStorage`、`GuiPatternDetail`、`PatternStorage`、`PacketStorageAction`，普通通配 `WildcardPatternGenerator` 与 `WildportIds` 仍在包内。
- `-dev.jar`：`2,063,044 B`，SHA256 `873D077D4EE1F125B69199F538BDE64DE4BD8366F925AE9AA54FF77A8F977C68`；`-sources.jar`：`1,557,214 B`，SHA256 `B194921DA8EF7F2CD63473C3CA471B435D4BE28E659CE4E0969144E54E65E5B3`。
- 交付副本 `D:\下载\需更新模组\AE2-QoL-4.5.0-fix29.jar` 与本地主 jar SHA256 一致；**未替换游戏内 mods**。
- GitHub `master` 已推送至 `3ef98c2`；tag `v4.5.0-fix29` 已推送；release：`https://github.com/wztwztss/AE2-QoL/releases/tag/v4.5.0-fix29`，资产仅 `AE2-QoL-4.5.0-fix29.jar`、`-dev.jar`、`-sources.jar`。release 主 jar 同为 `2,068,869 B`，SHA256 `087FA09E993D1C23793FA49CED2B9B0F27138203B8C19AA60B704521D53E6B11`（CI 重新打包与本地构建存在压缩时间戳差异；已下载核对 `mcmod.info` 版本与删除/保留类清单一致）。
- `Build and test` run 43548111660、`Release tagged build` run 43548131537 均成功。

---

# 4.5.0-fix28 —— 配置读写/同步/GUI/命令审查项逐项修复（2026-11-14）

## 审查范围

- 基于 fix27 的只读审查结论，逐项修复配置读写、单机/多人同步、GUI 反馈、命令口径与文件编码问题。
- 不重构配置系统以外的逻辑；不改变游戏内玩法参数语义。

## 变更

1. **单机未开作弊时非 NEI 字段不再被静默丢弃**：`GuiConfigScreen.applySingle` 检测 `Minecraft.isIntegratedServerRunning()`，
   单机/局域网主机直接调用 `Config.applySetting` 写本地 `settings.json`；只有远程服务器才发 `ConfigSetPacket`。
2. **写入改为“读当前文件 → 只改目标键 → 保留其它字段和未知键”**：`Config.setNeiOverlayEnabled`、`applySetting`、
   `applyAll` 不再用内存静态字段全量重写；新增 `writeSettings` 读-改-写路径，避免覆盖玩家运行期间手动改的
   `nei_auto_upload_enabled`、`stock_monitor_*`、`v7_textures`、`quest_detect_interval` 等。
3. **写失败不再被当成成功**：`Config.applySetting`、`setNeiOverlayEnabled`、`applyAll` 返回布尔；
   写入失败不改内存值、不更新 `lastLoadedMtime`，并记录 `lastWriteError`；GUI 显示真实失败原因。
4. **写成功后清空旧的 `load_error`**：`writeSettings` 成功时同时清空 `lastReloadError`，`/ae2qof status` 不再显示过期解析错误。
5. **`reload()` 改为全量解析成功后再提交**：任何字段解析失败直接保留整套旧值，不再出现“前几个字段已生效、后面还是旧值”的部分应用。
6. **写入改为临时文件 + 原子替换**：先写 `settings.json.tmp`，再 `ATOMIC_MOVE`（不支持时回退 `REPLACE_EXISTING`）；
   写入中途崩溃/被杀不会留下截断的正式文件；失败时原文件保持不变。
7. **GUI 显示加载/写入错误并取消打开页面时的 1 秒节流**：`initGui` 直接 `Config.reload()`；加载失败时把
   `load_error` 显示在页面上；`ConfigSetResultPacket` 回执到达后显示“服务器已确认/服务器拒绝”；
   状态文字按成功/失败切换颜色。
8. **多人 `/status` 口径标注**：`/ae2qof status` 的 `nei_overlay_enabled` 标注为 server value，并提示客户端本地值用
   `/apu-overlay status` 查看；`/apu-overlay status` 输出本地 `settings=`、`load_error`、`write_error`。
9. **overlay 协议半废弃清理**：`ConfigSetPacket` 拒绝 `nei_overlay_enabled` C2S 修改（旧客户端会收到“NEI 开关是客户端本地设置”的回执）；
   `ConfigUpdatePacket.overlay` 保留为协议兼容字段并标记 `@Deprecated`，客户端继续忽略。
10. **编码与显示细节**：`settings.json` 读取优先严格 UTF-8，失败回退 GBK/ANSI，继续剥离 UTF-8 BOM；
    写回统一 UTF-8；读-改-写保留未知键；成功提示由红色改为绿色；修正“单机/局域网主机默认即 OP”的过期注释。

## 验证

- `JAVA_HOME=E:\java17`、离线 Gradle `build` 通过，产物 `build/libs/AE2-QoL-4.5.0-fix28.jar`。
- 已用 Java 17 在本机验证 `ATOMIC_MOVE + REPLACE_EXISTING` 对已存在目标文件可用。
- 待实测：单人未开作弊时配置页改 io/倍增/推送上限并重启；运行中手动改其它键后点应用，确认不被覆盖；
  写保护/占用文件时 GUI 显示失败；远程服务器 OP/非 OP/无效值的回执；GBK 保存的 `settings.json` 读取；
  `/ae2qof status` 与 `/apu-overlay status` 的多人口径。

---

# 4.5.0-fix27 —— 修单人配置页 NEI 开关不生效（2026-11-13）

## 现象

- GitHub issue #2（`skyjack2033`）：单人游戏内修改 NEI overlay 开关不生效；退出游戏后改 `config/ae2_qof` 也不生效。

## 根因

- `nei_overlay_enabled` 在文档和实现中都是**纯客户端渲染偏好**，但 `GuiConfigScreen` 仍把它和其它服务端玩法参数一起发 `ConfigSetPacket`；
- `ConfigSetPacket` 服务端要求权限等级 2。单人世界未开作弊时该包被静默丢弃，配置页却显示“已应用”；
- 配置页不会主动按文件 mtime 重读，手动改 `settings.json` 后若 NEI 渲染路径没有触发 `ensureFresh()`，页面仍显示旧值；
- `settings.json` 用 Gson 直接解析，Windows 记事本保存的 UTF-8 BOM 会导致解析失败并保留旧值，现象同样像“改了不生效”。

## 变更

- `client/gui/GuiConfigScreen`：NEI 开关改为直接调用 `OverlayConfig.setEnabled` 写本地 `settings.json`，不走 OP 校验；打开配置页时先 `Config.ensureFresh()`；
- `Config`：`reload()` 改按字节读取并剥离 UTF-8 BOM，`/ae2qof status` 新增 `settings=` 实际路径与 `load_error=` 解析错误；配置文件不存在时补写后同步 mtime；
- `MergedTerminalPanelHandler`：OV 按钮点击后立即刷新 `OV/--` 标签，不再等下一次布局；
- README 明确配置页 NEI 开关为本地设置、无需 OP。

## 验证

- `JAVA_HOME=E:\java17`、离线 Gradle `build` 通过，产物 `build/libs/AE2-QoL-4.5.0-fix27.jar`。
- 待实测：单人未开作弊时配置页切换 NEI 开关立即生效并写入 `settings.json`；外部编辑该文件（含 UTF-8 BOM）后重开配置页/NEI 页面生效；
  `/ae2qof status` 能看到实际路径和 `nei_overlay_enabled`。

---

# 4.5.0-fix26 —— 迁移 AE2Things 1.3.0 无线分配器 + 混合自动上传（2026-11-13）

## 变更

- 新增 **ME 无线网络分配器（GT ME 仓室）**，对应上游 `BlockWirelessDistributor` / `TileWirelessDistributor`
  / `GuiWirelessDistributor` 的能力，但按本项目结构重写：
  - 方块 `ae2qol.wireless_distributor`，GUI id `130`，贴图复用 AE2 `BlockWireless`；
  - 只接受半径内的 GT `BaseMetaTileEntity`，通过 `AEApi.createGridConnection` 接到本网络；
  - 支持 1x1 / 3x3 区块半径、颜色频道、最多 40 条连接；扫描与绑定由玩家显式触发，不在 tick 里自动全连；
  - owner 校验：已有主人的 GT 仓室只允许同一 owner 的分配器连接；连接/断开/范围/颜色/扫描均由服务端校验；
  - 世界 NBT 保存连接坐标，区块卸载时先销毁运行时连接、坐标转入 pending，重载后自动恢复，
    避免“连接对象已销毁但 NBT 写出空列表”导致重载丢连接。
- **NEI 转移后自动编码 + 混合自动上传**（默认关闭，`settings.json` 的 `nei_auto_upload_enabled=false`）：
  - 开启后 NEI「+」把配方填入二合一终端，服务端随后立即编码，并用 `MergedTerminalResultPacket.autoUpload`
    通知客户端；客户端等输出槽同步后调用现有上传管线。
  - 上传语义保持本项目原样：`ISecurityGrid.INJECT` 权限校验、稳定位置（维度+坐标）定位、失败回执、
    `remembered_providers.json` 持久映射；唯一候选直接放置，多候选打开现有 `GuiProviderSelect`。
  - 不把上游 `ContainerWirelessDualInterfaceTerminal.tryPlacePattern` 的槽位写入路径搬进来，避免绕过权限/位置/回执。
- `UploadPatternPacket` 增加样板去重：写入前按 item/damage/NBT 与目标供应器现有样板比较，
  重复时回执 `ae2_qof.info.upload_duplicate`，不覆盖/重复插入（对应上游 `DUPLICATE` 失败原因）。

## 验证

- `JAVA_HOME=E:\java17`、离线 Gradle `build` 通过（`BUILD SUCCESSFUL`）。
- 待实测：分配器右键/Shift 右键、GUI 列表与绑定/解绑、颜色/半径、区块卸载重载后的连接恢复、
  GT ME 仓室 owner 校验、Tier2 3×3 扫描性能、40 条上限；NEI 自动上传开关打开后的单候选/多候选/重复样板路径；
  关闭开关时 NEI 只填配方、不自动编码/上传。

---

# 4.5.0-fix25 —— F 模块虚拟槽绘制、Shift 滚轮与 NEI 编码事件补齐（2026-11-13）

## 变更

- 新增 `MergedVirtualPatternSlot`：面板非空槽改为按 AE2 原生 `VirtualMESlot` 的
  `drawStackAndOverlay` 路径绘制，物品/流体栈使用 AE 栈显示，不再把流体当成普通物品图标。
  真实槽位仍负责点击、NEI 拖拽与容器同步，避免替换整套容器协议带来的回归。
- Shift+滚轮在样板格上改为 1.3.0 的“调整数量”语义；原同类型替换改由 Ctrl+Shift+滚轮触发。
- 新增并抛出 `EncodeEvent`（NEI Alt + 编码按钮），为外部 NEI 集成/附属模组保留 1.3.0 兼容钩子。
- 空白样板槽仍保留网络空白样板总数的虚拟显示。

## 验证

- `JAVA_HOME=E:\java17`、离线 Gradle `build` 通过。
- 待实测：虚拟槽物品/流体图标与数量、Shift+滚轮数量、Ctrl+Shift 替换、Alt 编码事件。

---

# 4.5.0-fix24 —— F 模块补齐 1.3.0 输入格排序与面板状态持久化（2026-11-13）

## 变更

- 移植 1.3.0 `IPatternTerminal.sortCraftingItems()`：处理模式 Shift 点击「优先流体」按钮时，
  按当前 `prioritize` 状态把扩展输入格中的流体/物品重新排列（优先流体开启则流体在前，否则物品在前）。
- `combine` / `prioritize` 不再只存在于本次 GUI 会话：关闭界面时写入方块、部件、无线终端三种宿主 NBT，
  重新打开或换客户端后由容器恢复，键名为 `apuSavedCombine` / `apuSavedPrioritize`。
- 新增 `SORT_CRAFTING` 网络动作；客户端点击后先本地重排，再通知服务端权威重排。

## 验证

- `JAVA_HOME=E:\java17`、离线 Gradle `build` 通过（`BUILD SUCCESSFUL`）。
- 待实测：处理模式 Shift 点优先按钮的排序结果、重开 GUI 后 combine/prioritize 状态恢复。

---

# 4.5.0-fix23 —— F 模块面板层补齐 AE2Things 1.3.0 交互（2026-11-13）

## 变更

- 面板新增 AE2FC 流体样板的「合并同类输入（combine）」与「优先流体（prioritize）」按钮，
  位置、贴图状态与 1.3.0 `PatternPanel` 对齐；处理模式点击后同步到服务端 `PatternContainer`。
- 处理模式 NEI 填充按上述状态处理：`combine` 合并同种输入/输出，`prioritize` 把流体排到物品前，
  避免同一流体被拆成多格。
- 编码按钮接入 1.3.0 的修饰键语义：Shift 编码后把产物放入玩家背包；
  Ctrl+Shift 连输入槽里的空白样板一起放入背包。
- `SlotPatternFake` 补 1.3.0 同名的 `getDisplayPositionOffset()`，供隐藏槽位偏移使用。
- 仍保留本模组现有真实槽位、分页/反转与自定义上传/召回/交换按钮；未改用 MUI2
  `VirtualMESlot` 虚拟槽体系，面板分区坐标继续按 1.3.0 的 133×202 布局绘制。

## 验证

- `JAVA_HOME=E:\java17`、离线 Gradle `build` 通过（`BUILD SUCCESSFUL`）。
- 待实测：流体样板 combine/prioritize 按钮状态、Shift 编码入背包、处理模式 NEI 填充合并排序。

---

# 4.5.0-fix22 —— F 模块样板编码切换到 AE2Things 1.3.0 同源路径（2026-11-13）

## 变更

- F 模块「样板与接口二合一终端」的样板编码不再使用手搓的
  `PatternContainer.encodeItemPattern` / `encodeFluidPattern`，改为
  `AE2PatternEncoder`：把当前页/当前反转布局下可见的输入输出格转换成 AE2 原生
  `IAEStackInventory`，调用 `appeng.helpers.PatternEncodingHelper.encode(...)`。
- 这条路径与 AE2Things 1.3.0 的 `PatternContainer.encode()` → `IPatternTerminal.encode()`
  → `PatternEncodingHelper` 一致，区别只在宿主适配层，避免 2.8 时期手搓编码的配方映射、
  流体/物品判定与样板 NBT 写入偏差。
- 编码仍保留本模组的面板槽位、分页、反转、快照与网络同步；尚未替换
  `PatternPanel`/虚拟槽 GUI，后续按 1.3.0 继续。

## 验证

- `JAVA_HOME=E:\java17`、离线 Gradle 编译通过。
- 待实测：合成/处理样板编码、物品/流体样板、分页与反转状态下的输入输出是否只取当前可见格。

## 许可证

- 按 AE2Things（asdflj，GPL-3.0）的移植口径，根 `LICENSE` 已替换为 GPL-3.0，
  `CREDITS.md` / `README.md` / `README.en.md` 同步注明。

---

# 4.5.0-fix20 —— 修复 ME 任务检测器邻居更新 ClassCastException（2026-11-13）

## 现象

GitHub issue #1（<https://github.com/wztwztss/AE2-QoL/issues/1>，报告者 `skyjack2033`）：
在 GTNH stable 290 / `sciencenotleisure-dev-290` 环境放置「ME 任务检测器」时崩溃，日志
<https://mclo.gs/dvtUSSP>。崩溃报告：

```
Description: Exception while updating neighbours
java.lang.ClassCastException: com.wztwzt.ae2_qof.tile.TileQuestDetector
    cannot be cast to appeng.tile.storage.TileIOPort
    at appeng.block.storage.BlockIOPort.onNeighborBlockChange(BlockIOPort.java:40)
```

报告者怀疑 SNL，但调用链与 SNL 无关：`BlockEntityTagPlacement.placeItemIntoWorld`
（GTNL/SNL 的放置路径）→ `World.markAndNotifyBlock` → `notifyBlockChange` →
邻方块的 `onNeighborBlockChange`。日志中该环境为 `AE2-QoL-4.5.0-fix15.jar`、AE2
`rv3-beta-1095-GTNH`；当前 fix19 源码仍保留同一继承关系，缺陷未修。

## 根因（行号级证据）

1. `block/BlockQuestDetector.java:21`：`extends BlockIOPort`（仅为复用 AE2 机器渲染管线）；
   `:29` 构造里 `setTileEntity(TileQuestDetector.class)`。
2. `tile/TileQuestDetector.java:39`：`extends AENetworkTile`，**不是** `TileIOPort`。
3. AE2 `BlockIOPort` 的邻居回调 `func_149695_a`（`onNeighborBlockChange`）是 **`public final`**，
   字节码先 `getTileEntity(...)`，再 `checkcast appeng/tile/storage/TileIOPort`，最后调用
   `updateRedstoneState()`。任务检测器收到任何邻居更新时，`TileQuestDetector` 必然强转失败。
4. 该方法为 final，子类无法覆写；此前修复右键崩溃的 `onBlockActivated` 覆盖（走
   `BlockIOPort.onActivated` 的另一条强转路径）对它无效。

## 修复

新增 `mixin/ae/MixinBlockIOPortNeighborGuard.java`（通用段）：

```java
@Mixin(value = BlockIOPort.class, remap = false)
@Inject(method = "func_149695_a", at = @At("HEAD"), cancellable = true, remap = false)
if (!(world.getTileEntity(x, y, z) instanceof TileIOPort)) ci.cancel();
```

- 只在实体不是 `TileIOPort` 时跳过父类回调；普通 IO 端口（含 `TileExIOPort`）行为不变。
- 覆盖所有 `BlockIOPort` 子类里「非 IO 端口实体」的情形，不再需要子类覆写 final 方法。
- `mixins.ae2_qof.json` 根副本与 `src/main/resources` 副本同步新增条目。
- 未改方块 ID、渲染器、存档格式；`BlockQuestDetector` 与 `RenderBlockQuestDetector` 保持原样。

## 影响面与风险

- 仅改变「`BlockIOPort` 的邻居回调遇到非 `TileIOPort` 实体」这一条路径；正常 IO 端口仍执行
  `updateRedstoneState()`。
- Mixin 配置沿用项目既有的 `required: false` + `injectors.defaultRequire: 1`；构建与入包需核对，
  运行期以 `mixin.log` 是否出现本 mixin 为准。
- 若未来 AE2 把 `func_149695_a` 改名或移除，注入会失效（配置不会打崩启动，但崩溃会回来）；
  升级 AE2 时需重新 `javap` 核对。

## 验证结果（本地）

- `.\gradlew.bat build --offline -x spotlessJavaCheck -x spotlessCheck` 构建通过；
  产物 `build/libs/AE2-QoL-4.5.0-fix20.jar`。
- `jar tf` 核对 `MixinBlockIOPortNeighborGuard.class` 入包；两份 `mixins.ae2_qof.json` 均含
  `ae.MixinBlockIOPortNeighborGuard`。
- 未部署游戏；按用户要求只复制到 `D:\下载\需更新模组`。

## 待实测（用户/报告者）

| 项 | 预期 |
|---|---|
| 在任务检测器旁放置/破坏任意方块 | 不再崩溃，检测器继续工作 |
| 相邻放置第二个任务检测器 | 不再崩溃 |
| 普通 AE2 IO 端口 / 强化 IO 端口 | 红石状态与传输行为不变 |
| 启动日志 | Mixin 成功应用（无 `MixinBlockIOPortNeighborGuard` 的注入失败错误） |

---

# 4.5.0-fix19 —— TenkeiTech 自带模板输入总线接入智能倍增（2026-11-13）

## 需求（用户原话）

「B１，默认自动倍增，关闭恢复它本身的机制」

目标机器是 TenkeiTech 1.1.2 的三台**自带模板输入总线**：固定模板（挤压/流体固化，基类
`MTEHatchAutoTemplateInputME`）、线缆机（`MTEHatchWiremillTemplateInputME`）、卷板机
（`MTEHatchBenderTemplateInputME`）。用户明确纠正：**不是** ME 超级样板总成。

## 现象

这三台接在合成 CPU 上时没有智能倍增开关，发配表现为「一份一份发」。

## 根因（行号级证据）

1. **开关根本不存在（~95%）**：`MixinCraftingCPUCluster.java:488-505` 的倍率判定要求
   `medium instanceof ISmartDoublingMedium && isSmartDoublingEnabled()`，否则 `return 1`；
   `MixinMTEHatchInputBus.java:39-41` 的开关还要求 `ICraftingProvider`（三台都满足，1.1.2 字节码已核实）。
   但三台 GUI `com.tenkeitech.gui.MTEAutoTemplateInputGui` 继承
   `MTEHatchBaseGui → MTEMachineWithFluidScreenBaseGui → MTETieredMachineBlockBaseGui`，
   **没有覆写** `createBottomLeftCornerFlow`（1.1.2 javap 仅见 `getBasePanelWidth/Height`、
   `doesAddGregTechLogo`、`createContentSection`）。现有开关只挂在 GT 样板输入仓 / GTNL 超级样板总成 /
   PH 双口仓 / AE2 接口 GUI——三台一个都不沾，flag 恒 false ⇒ `effectiveN=1`。
2. **我们的整 tick 接管掐死对方原生批量（~90%）**：`MixinCraftingCPUCluster.java:516 @Inject(HEAD,
   cancellable)`、`:530 ci.cancel()` 让 vanilla `executeCrafting` 方法体不执行，而 TenkeiTech 的
   多轮发配正是该方法体内的 `@Redirect`（`com.tenkeitech.mixin.ae2.CraftingCPUClusterMixin:302-317`，
   分支包含 `MTEHatchAutoTemplateInputME`）。方法体不跑 ⇒ 对方批量静默失效；三台 flag 又 false ⇒ 只进 1 轮。

## 修复（B1：默认自动倍增；关闭恢复它本身机制）

1. `mixin/gt/MixinMTEHatchInputBus.java`：开关改**三态**（0=未设置 / 1=显式开 / 2=显式关）。
   未设置时仅 TenkeiTech 三台默认开，其余 GT 仓默认关；`setSmartDoubling` 才置显式态；
   `saveNBTData` 只在显式态写 `ae2qolSmartDoubling` + `ae2qolSmartDoublingExplicit`；
   `loadNBTData` 有显式标记按标记，否则旧键仅对非 TenkeiTech 仓生效
   （三台忽略历史恒 false 的旧键，避免默认开被旧存档钉成关闭）。
2. 新增 `mixin/gt/MixinAutoTemplateInputGuiToggle.java`（`client` 段）：注入
   `MTETieredMachineBlockBaseGui.createBottomLeftCornerFlow` 的 RETURN，按机器类型过滤后追加
   `ToggleButton`；复用 GT 版 `BooleanSyncValue` + 坐标包 + `TooltipTextButton` 写法，一处覆盖三台。
3. 新增 `compat/TenkeiTechIntegration.java`：
   `Class.forName("com.tenkeitech.machine.MTEHatchAutoTemplateInputME")` + `isInstance` 可选判定；
   未装 TenkeiTech 时不影响任何 GT 仓，并打一条 INFO。
4. 新增 `compat/TenkeiTechNativeBatchBridge.java`：开关显式关闭时，反射调用 TenkeiTech 注入到
   `CraftingCPUCluster` 的 `*$pushPatternBatch(ICraftingMedium, ICraftingPatternDetails, InventoryCrafting,
   IEnergyGrid, CraftingGridCache)Z`（按后缀 + 完整描述符匹配、缓存），并用 `*$batchFactor` 读取它本轮
   实际发配轮数。返回值：`>0` 成功轮数；`0` 已尝试但被拒（本轮不重试，与原版语义一致）；
   `-1` 不可用（退回单轮）。
5. `mixin/ae/MixinCraftingCPUCluster.java` 原版逐轮分支接入桥：开关关闭且介质是三台之一时先走原生批量；
   成功后按其契约补齐第 1 轮记账（`accountSmartPush(factor)` + `sum` 功率 + `taskValue -= 1`），
   合计 factor 轮；失败/不可用按原版语义返回物品或退回单轮。

## 影响面与风险

- 默认开只作用于 `MTEHatchAutoTemplateInputME` 家族；GT 其它输入仓行为不变（未设置仍默认关）。
- 关闭态不再降级为 1×：原生批量通过反射桥恢复；反射按「后缀 + 描述符」匹配，缺失只打一条日志并降级 1×。
- 三台 GUI 共用基类，一处 mixin 覆盖全部；镜像 `MTEHatchAutoTemplateInputProxy` 不实现
  `ICraftingProvider`，不显示开关、不参与倍增。
- N× 推送仍受现有 `medium.isBusy()` 闸约束，必须落在 `MachinePatternBatch` 的接受窗口。
- 反射依赖 TenkeiTech 1.1.2 的 mixin 私有方法名/字段名；上游改名时桥自动降级（日志可见）。

## 验证结果（本地）

- `.\gradlew.bat build --offline -x spotlessJavaCheck -x spotlessCheck` BUILD SUCCESSFUL；
  产物 `build/libs/AE2-QoL-4.5.0-fix19.jar`。
- `jar tf` 核对：`TenkeiTechIntegration`、`TenkeiTechNativeBatchBridge`、
  `MixinAutoTemplateInputGuiToggle` 均入包；`mixins.ae2_qof.json` 的 `client` 段含新 mixin。

## 待实测（用户端）

| 项 | 预期 |
|---|---|
| 三台 GUI | 底部出现智能倍增开关，初始为 ON（默认） |
| 大订单 | 一次进入 N 轮（池内数量一次跳 N），CPU 等待量按 N 记账，原料零回流 |
| 手动关闭 | 首次走到原生批量时日志出现一条 INFO（`已回退到 TenkeiTech 原生批量（…）：本轮 factor=N`）；行为回到 TenkeiTech 自身批量（仍可一次进多轮，倍率按它的规则） |
| 移除 TenkeiTech 的测试环境 | 开关不显示；桥降级单轮；日志有「未检测到 TenkeiTech」或「未找到原生批量方法」 |

## 修改文件

- `src/main/java/com/wztwzt/ae2_qof/mixin/gt/MixinMTEHatchInputBus.java`
- `src/main/java/com/wztwzt/ae2_qof/mixin/ae/MixinCraftingCPUCluster.java`
- `src/main/java/com/wztwzt/ae2_qof/mixin/gt/MixinAutoTemplateInputGuiToggle.java`（新增）
- `src/main/java/com/wztwzt/ae2_qof/compat/TenkeiTechIntegration.java`（新增）
- `src/main/java/com/wztwzt/ae2_qof/compat/TenkeiTechNativeBatchBridge.java`（新增）
- `src/main/resources/mixins.ae2_qof.json`
- `gradle.properties`、`src/main/resources/mcmod.info`（版本号 4.5.0-fix19）

---

# 4.5.0-fix18 —— 服务器剪贴板失效修复 + 样板总成拆除按钮（2026-11-11）

## 需求（用户原话）

「修复样板剪切复制工具在服务器上失效，然后再把我们目前的样板总成 mk3 和 mk4，增加一个拆除按钮
点击后直接拆除保留完整的 nbt，保留内部样板，保留总成改名情况，并直接显示改名的名字」

用户拍板：① 触发方式 = **反转优先级**（非潜行右键 = 剪贴板，潜行右键 = 机器 GUI）；
② 拦截范围 = **整个总成家族**（PH 原版 / MK.II / Only Items / Super / MappingSlave / 本模组 MK.III / MK.IV）；
③ 两件事共用 fix18。

---

## A. 剪贴板在服务器失效

### 现象

单机能用（GUI 能开、按钮有反应），**服务器上**对着样板总成右键毫无效果；GUI 打开的是机器自己的界面。

### 根因（行号级证据，双端都已核对）

1. **GT 先吃掉了右键**：`gregtech/common/blocks/BlockMachines.java:402-440`
   `onBlockActivated` → 对非潜行右键直接 `return gtTE.onRightclick(...)`（返回 true）。
   `Item.onItemUse` 只在 block 返回 **false** 时才被 `ItemInWorldManager` 调用，而该 false 仅出现在
   「潜行 + 手持非工具物品」（`BlockMachines:411-420`）。
   ⇒ **非潜行右键永远到不了 `ItemPatternClipboard.onItemUse`**，剪贴板自然是死的。
2. **客户端不能取消事件**：`Minecraft.java:1528-1529`（build/rfg 反编译源码）——
   `boolean result = !ForgeEventFactory.onPlayerInteract(...).isCanceled();`
   `if (result && playerController.onPlayerRightClick(...))`；
   而发往服务端的 C08 包是在 `PlayerControllerMP.onPlayerRightClick`（:389）里发出的。
   ⇒ **客户端一 cancel，包就不发**，服务端事件也不触发，业务永远不执行。
3. **服务端取消才是正确语义**：`ItemInWorldManager.activateBlockOrUseItem`（:386-390）——
   事件被取消后直接 `return false`，既不走 `item.onItemUseFirst`，也不走 `block.onBlockActivated`
   （即 GT 的机器 GUI）。

### 修复

新增 `ph/PatternClipboardInterceptHandler`（注册于 `MinecraftForge.EVENT_BUS`，`PlayerInteractEvent`
由 `ForgeEventFactory#onPlayerInteract` 投递到该总线，**不是** FML 总线）：

| 场景 | 行为 |
|---|---|
| 非潜行 + 手持剪贴板 + 右键总成家族 | **仅服务端** `setCanceled(true)`，按剪贴板当前模式执行复制/剪切/粘贴（覆盖/追加）；GT GUI 与 `item.onItemUse` 都不执行 |
| 潜行 + 手持剪贴板 + 右键总成家族 | **仅服务端** `setCanceled(true)`，手动分发 `IMetaTileEntity#onRightclick` → 机器自己的 GUI（含 PH 切割刀改名、文件/锯子开关） |
| 客户端（两种场景） | **什么都不做**（不 cancel）—— 保证 C08 包正常发出 |

潜行分支为何要自己分发：`BaseMetaTileEntity#onRightclick`（:1643）末尾是
`if (!aPlayer.isSneaking() && hasValidMetaTileEntity()) return mMetaTileEntity.onRightclick(...)`
—— GT **故意**在潜行时不分发给 MTE；且上游 `ItemInWorldManager:405-412` 在「潜行 + 手持物品」时
已把 `useBlock` 置 false，`block.onBlockActivated` 根本不会被调用。两条路都断，必须显式调 MTE 层。

**权限守卫（自查发现并修复）**：手动调 MTE 层会跳过 GT 原有的两道校验，因此潜行分支补
`if (!gtTE.isUseableByPlayer(player)) { setCanceled; return; }`。`BaseMetaTileEntity.isUseableByPlayer`
（:896-903）本就聚合了 `canAccessData` / `playerOwnsThis(..,false)` / `mTickTimer` / 距离 64 /
`mMetaTileEntity.isAccessAllowed`，等价于 `BlockMachines:432-437` + `BaseMetaTileEntity:1417`
那两处判断，直接复用不重复实现策略。**不补的话「非主人手持剪贴板 + 潜行右键」能打开别人私有机器的 GUI。**

`ItemPatternClipboard` 新增两个 public 包装 `doCopyIntercepted` / `doPasteIntercepted`
（薄委托，逻辑仍走原私有方法，不改既有语义）。剪贴板 tooltip 增第 4 行说明新交互语义（中英）。

### 影响面与风险

- 只影响「手持剪贴板 + 右键样板总成」；手持其它物品、或目标不是总成家族时**完全不接管**；
- 客户端预测性执行不会造成重复：`ItemPatternClipboard.onItemUse`/`onItemRightClick` 均有
  `if (world.isRemote) return` 守卫（:115 / :130）；
- GT 的 GUI 打开入口 `CommonMetaTileEntity#openGui`（:630）内部有 `NetworkUtils.isClient` 守卫，
  客户端不会误开；
- 取消事件的副作用：服务端会给客户端回一个 `S23PacketBlockChange`（`ItemInWorldManager:389`），
  仅用于纠正客户端预测，属正常行为。

---

## B. MK.III / MK.IV 拆除按钮

### 语义（用户拍板）

点一下「拆除」→ 机器**整机**（完整 NBT）+ **内部样板**（保留在机器里，不掉出来）+ **改名**
一起进玩家背包，作为**一个物品**；物品名直接显示改名后的名字。

### 实现

新增 `ph/PatternBufferDismantle`（服务端逻辑）+ `ph/PatternBufferWidgets`（按钮 handler）。
MK.III / MK.IV 的批量页各加一个 16×16 拆除按钮（`GTGuiTextures.BUTTON_STANDARD` +
`OVERLAY_BUTTON_CROSS`）+ 一行标签。

**执行顺序（每一步都为防数据丢失/防复制而设计）**：

1. `te.writeToNBT(teNbt)` —— 序列化完整 TE NBT；
2. `new ItemStack(GregTechAPI.sBlockMachines, 1, gtTE.getMetaTileID())` + `setTagCompound(teNbt)`；
3. `stampCustomName` —— 把 `ICustomNameObject.getCustomName()` 写进原版 `display.Name`
   （GT `ItemMachines.getItemStackDisplayName`（:231-241）只返回模板 `getLocalName()`、不读 NBT，
   但 `ItemStack.getDisplayName()` → `getTooltip` 首行会优先读 `display.Name`，见 vanilla
   `ItemStack.java:520-535` 与 `:587-595`）；
4. `player.inventory.addItemStackToInventory(machine)` —— **先入包**，背包满就直接中止、
   世界里的机器与样板原样不动（零丢失）；
5. `clearTileContents` —— 清空 `pattern[]`（PH `onBlockDestroyed` 的 refundAll 来源）与
   `getRealInventory()`（GT `breakBlock` 的掉落来源），这两份内容此时已在物品 NBT 里；
6. `setBlockToAir` + `removeTileEntity`；
7. `player.closeScreen()`。

**为什么 NBT 能原样复活**（对称性已字节码核对）：
`BaseMetaTileEntity.writeToNBT`（:127-158）→ `saveMetaTileNBT`（`CommonBaseMetaTileEntity.java:302-331`，
写 `Inventory` + `getMetaTileEntity().saveNBTData(aNBT)`）→ MK.III/MK.IV 的 `PatternSlotPersistence.save`
与 PH 的 `patternSlots`/`customName`/`multiplier`；放置侧 `ItemMachines.placeBlockAt`（:254-320）
对物品 NBT 调 `setInitialValuesAsNBT` → `loadMetaTileNBT`，与存档读档同一条路径、幂等。
cover NBT 也已核对对称（`writeCoverNBT` :138 ↔ `readCoverNBT` :205）。

**二次确认**：10 秒内点两次才真拆（MK.IV 有 360 格样板，误点代价高），第一次点击发黄字提示。

**线程安全（自查发现并修复）**：MUI2 的 C2S 回调（`PacketSyncHandler.executeServer`
→ `ModularNetworkSide.receivePacket` → `ReceiveWidgetUpdate` → `readOnServer`）注册在
`SimpleNetworkWrapper` 的裸 handler 上，**没有主线程归队**（MUI2 的
`SimpleNetworkWrapperMixin` 只插 handler 槽位、不切线程，已用字节码核对）。拆除要做
`setBlockToAir` / `removeTileEntity` / 写玩家背包，都是主线程独占操作（本项目 2026-09 踩过
同类坑：AE2 包处理器在 Netty 线程里改容器无效），因此改为经
`com.gtnewhorizon.gtnhlib.util.ServerThreadUtil.addScheduledTask` 归队主线程执行，
并在任务内**重新校验** TE（排队的若干 tick 里玩家可能已手动拆掉该机器，含维度校验）；
PH 自带的 refund 按钮没归队（它只动 NBT + spawn 实体，影响面小），我们动的是方块级生命周期，
不能照抄。

### 影响面与风险

- 仅 MK.III / MK.IV 开放（`PatternBufferDismantle` 内类型判定），PH 原版仓不受影响；
- 拆除后 ME 代理随 `invalidate()`（`BaseMetaTileEntity:911-920` → `invalidateAE`）正常摘除，
  重放机器时重新注册，不会留幽灵样板；
- 未调用 GT 的 `onBlockDestroyed` 退款路径（有意）：样板要留在 NBT 里，`pattern[]` 在清方块前已置空；
- 若玩家背包已满：`addItemStackToInventory` 返回 false → 直接中止，**不消耗任何东西**。

---

## 验证

- `compileJava --offline` 通过；`build --offline -x spotless*` **BUILD SUCCESSFUL**；
- 产物 `build/libs/AE2-QoL-4.5.0-fix18.jar`，`jar tf` 核对新增三类的 class 都已入包；
  解包 `javap -p` 核对：`PatternBufferDismantle.dismantle/clearTileContents/displayName/stampCustomName`、
  `PatternClipboardInterceptHandler.register/onRightClickBlock`、
  `PatternBufferWidgets.makeDismantleHandler` 签名与源码一致，未被重混淆；
- MUI2 API 已按实际编译用的 `libs/modularui2-2.3.92-1.7.10.jar` 用 `javap` 核对：
  `PanelSyncManager.isClient()/getPlayer()`、`ISyncRegistrar.syncValue(String, SyncHandler)`、
  `ButtonWidget.syncHandler(...)` → `InteractionSyncHandler.onMousePressed` 均存在且签名匹配。

## 待实测（用户端）

1. **服务器**（专服，非单机）：非潜行右键样板总成 → 剪贴板按模式执行（复制/剪切/粘贴覆盖/追加）；
2. 服务器：潜行右键同一台 → 正常打开机器 GUI（含 PH 切割刀改名、文件/锯子开关）；
3. 手持其它物品右键总成 → 行为与升级前完全一致（不被接管）；
4. MK.III 放若干样板 + 改名 → 点「拆除」两次 → 背包出现**一个**物品，名字是改名后的名字，
   样板数量与改名前一致，世界里没有掉落一地的样板；
5. MK.IV 同上（360 格）；
6. 拆出来的物品重新放置 → 样板、倍率、改名、朝向、cover 全部还原；
7. 背包满时点拆除 → 提示中止，机器与样板原样留在世界里。

## 已知限制

- 拆除时会关闭玩家当前 GUI（`player.closeScreen()`），因为面板里的槽位/syncHandler 都指向已销毁的 TE
  （GT 自己的多块 GUI 也是这么收尾的：`MTEMultiBlockBaseGui:404`）；
- 二次确认的待确认表是**服务端进程内静态表**（`ConcurrentHashMap<UUID, Long>`），重启即清空，无持久化需求；
- `display.Name` 在 tooltip 里会被原版按「有自定义名」渲染成斜体（`ItemStack:592-595`），属原版行为。

---

# 4.5.0-fix17 —— 智能倍增 PH 介质多轮推送守恒修复（对齐 PH 官方调用契约）（2026-11-11）

## 现象（用户实测）

下单 100 个最终产物时，前一层的中间材料被发布 200 份（且产物只有 100 个），多余材料最终回流到 AE 网络存储；小订单一般正常，大订单（触发智能倍增的大 N 推送）明显。

## 根因（行号级证据）

介质为 **ProgrammableHatches 双口输入仓**（`IMultiplePatternPushable`，走 `pushPatternMulti`）时：

- PH 官方调用契约（reference_src_2.9.0/programmablehatches-v0.2.0p38-beta 的
  `reobf/proghatches/main/mixin/mixins/part2/MixinMultiPattern.java`）：调用 `pushPatternMulti` **之前**，
  调用方必须先从 CPU 的 `MECraftingInventory` 预提取多轮材料（`nums[x]`），推送后在 finally 里
  `injectItems(nums[x] - used×单轮用量)` 归还差额。因为 PH 仓内部
  `PatternDualInputHatch.pushPatternMulti`（:1278-1347）→ `BufferedDualInputHatch.addExtraRuns`（:1620）
  会把 `(todo)×单轮用量` **直接计数物化进缓冲**（`stackSizeInc`），其物理背书就是调用方扣住的那些材料。
- AE2-QoL 旧实现（`MixinCraftingCPUCluster.ae2qol$executeCraftingSmart` 的 useMulti 分支）：
  `craftingInventory` 只装 1× 单轮材料（`target = useMulti ? slotInput : slotInput×N`），**从不预提取
  第 2..N 轮材料，也不归还差额**，但按 `accepted` 轮记账（taskValue 扣 accepted、waitingFor 记
  accepted×产出、扣 accepted 轮电费）。
- ⇒ `(accepted-1)×单轮用量` 的材料凭空物化进机器缓冲，CPU 侧却按 accepted 轮扣账：
  机器做掉缓冲里的材料后，多出来的量回流 AE 存储（现象吻合）；大订单 accepted 可达数千，放大明显；
  小订单 accepted 常为 1，守恒恰好成立。

## 修复

`MixinCraftingCPUCluster.java` useMulti 分支重写为与官方契约同构：

1. 推送前：从 `craftingInventory` 逐槽（`getAEStackInSlot`）预提取 `(effectiveN-1)×单轮用量` 的额外材料
   （`this.inventory.extractItems(MODULATE)` + `postChange`），并按实际取到的轮数把 `maxtry` 收缩；
2. 额外材料不足一轮时全额归还并退回单轮推送（`useMulti=false, effectiveN=1`，走原版逐轮记账）；
3. `pushPatternMulti` 返回 `accepted` 后：`injectItems(预提取量 - (accepted-1)×单轮用量)` 归还差额
   （`accepted==0` 时全额归还）；
4. 记账语义不变：按 `accepted` 轮记账、扣 `sum×accepted` 功率。

与官方探针（`Long.MAX_VALUE`）不同，本实现只探取需要的量（更保守，归还逻辑等价）。

## 影响面与风险

- 仅影响 PH 双口输入仓 + 智能倍增开启 + 非 craftable 样板的路径；ME 接口 / GT 样板输入机路径不变；
- 智能倍增关闭、craftable 样板、假合成模式均不走该分支，零影响；
- 失败模式：预提取失败时退回单轮推送（性能退化为逐轮，不破坏守恒），不会静默丢料。

## 验证结果

- 构建通过（`gradlew build --offline`，BUILD SUCCESSFUL，版本 4.5.0-fix17）；
- 产物核对：`build/libs/AE2-QoL-4.5.0-fix17.jar`（SHA256 前 16 位 `ce3e3eff20d37632`），
  `MixinCraftingCPUCluster.class` 字节码含 1 处 `pushPatternMulti` 调用、2 处 `injectItems` 归还调用；
- 待游戏内验收：① 下单 100 个（1出1样板、PH 双口仓）材料发布量恰为 100 份、无回流；
  ② 大订单（如 45869）总量守恒；③ 智能倍增关闭后行为与旧版一致。

# 4.5.0-fix16 —— 第三方多方块「按注册档封顶电压」的适配（TST / GTNL / OTH-123）（2026-11-11）

## 现象（用户实测）

对照实例 `GT New Horizons 2.9.0_migrated`（GT 5.09.54.265，AE2-QoL 4.5.0-fix15）：

- TST「集成装配矩阵」（`TST_IntegratedAssemblyMatrix`，配方池显示名就叫「巨型装配线」）等部分机器，
  能源仓换成自适应仓、接高等级电网后**仍只按 IV 判电压**，高电压配方一律「电压不足」；
- 同一批机器里有的显示正常、有的恒为 IV；换成同档位普通能源仓则正常；
- 用户原话：「针对tst，gtnl，gtnotgood，123机器等进行特殊适配一下，部分机器还是无法识别到正确的电压，
  就比如tst的大型装配线（功能是装配线，名字不确定是不是这个），先探查原因然后修复」。

## 根因（字节码实证）

1. **仓侧无法修**：实例 `gregtech-5.09.54.265.jar` 的 `MTETieredMachineBlock` 里档位是
   `public final byte mTier`（`javap -p` 实证）。`final` ⇒ 自适应仓**没有任何合法手段**让这个字段
   跟着电网档位走；fix15 只能覆写 `getInputTier()` 这类 accessor。
2. **机器侧直接读字段**：下列模组在自己的多方块里读 `MTEHatchEnergy.mTier` / `MTEHatch.mTier`
   （均为 `javap -p -c` 的 `getfield`），并在**结构检查时**把结果缓存成电压上限：

| 模组 / 类 | 方法 | 字节码偏移 | 缓存字段 | 用途 |
|---|---|---|---|---|
| TST `TST_IntegratedAssemblyMatrix` | `checkEnergyLimitation()` | 33 / 75 | `maxVoltage` | `validateRecipe` 里 `recipe.mEUt > maxVoltage → insufficientVoltage` |
| GTNL `MultiMachineBase` | `checkEnergyHatchTier()` | 33 / 75 | `mEnergyHatchTier`（`setupParameters()`） | `getMachineVoltageLimit()`；被 `PrecisionAssembler`、`EngravingLaserPlant`、`IntegratedAssemblyFacility`、`NanoAssemblerMarkL`、`EdenGarden`、`GrandAssemblyLine` 直接当电压上限 |
| OTH(123) `OTELargeCircuitAssembler` | `checkEnergyHatchTier()` | 36 / 83 | `machineLimitedVoltage` | `setProcessingLogicPower()` 的 `logic.setAvailableVoltage(...)` |

3. 普通能源仓不受影响：它们的 `getInputTier()` 就是 `mTier`，读数相同。

## 改动（只改读取来源，**不动对方 jar 文件**）

- 新增 `hatch/adaptive/AdaptiveTierAdapter.java`：`effectiveTier(hatch, site)` = `(byte) clamp(getInputTier(), 0, 15)`，
  每个站点首次被调用打一行 INFO（判据见下）。
- 新增三个跨模组 Mixin（`mixin/compat/`），用 `@Redirect` 只替换那两处 `getfield ...mTier:B`：
  - `MixinTSTIntegratedAssemblyMatrix` → `checkEnergyLimitation`
  - `MixinGtnlEnergyHatchTier` → `MultiMachineBase.checkEnergyHatchTier`
  - `MixinOthLargeCircuitAssemblerTier` → `OTELargeCircuitAssembler.checkEnergyHatchTier`
  - 三者均 `remap = false`、`require = 0`（对方未装/换版本时静默跳过而不崩游戏）。
- `mixins.ae2_qof.json` 注册三项；`dependencies.gradle` 新增两条 `compileOnly(libs/TwistSpaceTechnology-0.8.1.jar)`、
  `compileOnly(libs/OTHTechnology-2.2.1.1.jar)`——Mixin 注解处理器要求目标类在编译期可解析，
  字符串 `targets` 也逃不掉这层校验（第一版构建就报 `Mixin target ... could not be found`）。
  两个 jar 直接从实例 `mods/` 拷入 `libs/`，不做 `rfg.deobf`，不改编译基线语义。
- 版本号 `4.5.0-fix16`。

## 刻意不动（附理由）

- **结构 / 玻璃等级校验**：`TST_BigBroArray.checkMachine`、`TST_SwelegfyrBlastFurnace.checkMachine`、
  `TST_IndistinctTentacle.checkMachine`、`TST_CoreDeviceOfHumanPowerGenerationFacility.checkMachine`、
  `MM_BottledChaos.checkMachineMM`、GTNL `checkGlassEnergyHatchRequirement` / `PrecisionAssembler.checkHatch` /
  `LargeEssentiaGenerator.checkHatch`、OTH `OTEMegaEBFGTpp.checkMachine`。
  这些是放置门槛（仓档 ≤ 玻璃/外壳档），应随**注册档**走；跟电网档位联动会导致换档后放不进/拆不出仓。
- **GTNotGood**：对实例 `gtnotgood-1.7.0.jar` 的 2188 个类做了 `javap -p -c` 全量扫描，
  命中的 `mTier` 读点都在无线仓配方目录 / 命名（`EasyWirelessRecipes.supports`、`findWiredLaser`、
  `NativeWirelessMultiAmpMixin`），**没有**「用能源仓 mTier 当电压上限」的读点 ⇒ 本轮无改动。

## 风险与限制

- **命中依赖对方符号**：TST 0.8.1 / GTNL dev-290 / OTH 2.2.1.1 的方法名与字段描述符。上游改名后
  `require = 0` 会静默跳过（不崩游戏），**判据是启动日志里没有**「`[AE2QoL] 电压档位适配生效：…`」这一行。
- **缓存时机未改**：三个缓存字段仍只在结构检查时写入。若电网档位是在机器成型**之后**才升高，
  需让机器重检结构（重成型/拆装仓）才刷新；GT 的 `mUpdated → mUpdate = 50` 只在特定事件触发。
  本轮刻意不注入"强制重检"，避免把结构检查变成每 tick 行为。
- **不改源码重构建的原因**：本地 `Twist-Space-Technology-Mod-main` / `GT-Not-Leisure-dev-290` /
  `2.9.0\CallmeSHaobe__123Technology-2.2.0.1` 三份源码都比实例 jar **旧**
  （类集对比：TST 少 98 个类、GTNL 少 20 个、OTH 少 50 个），重构建等于给模组降级，
  与「尽量贴合游戏内模组的文件版本」冲突。

## 验证

- 构建：`BUILD SUCCESSFUL`；产物 `build/libs/AE2-QoL-4.5.0-fix16.jar`（2,190,567 B）。
- 产物核对：`javap -v` 显示三个 Mixin 的 `@Redirect` 目标描述符
  `Lgregtech/api/metatileentity/implementations/MTEHatchEnergy;mTier:B`、
  `Lgregtech/api/metatileentity/implementations/MTEHatch;mTier:B` 与实例 jar 的 `getfield` 偏移一一对应。
- 实机待测（用户手动替换 jar 后）：
  1. TST 集成装配矩阵挂自适应仓、接 UEV 网络：配方 EU/t 上限应为 `V[10]`，不再报「电压不足」；
  2. 日志出现 `[AE2QoL] 电压档位适配生效：TST/集成装配矩阵 改为读取 getInputTier()，首个读数 tier=10`；
  3. 同机器换普通 IV 仓 ⇒ 仍按 `V[5]` 封顶（行为与旧版一致，证明没有放宽普通仓）；
  4. GTNL：`PrecisionAssembler` / `EngravingLaserPlant` / `IntegratedAssemblyFacility` / `NanoAssemblerMarkL` /
     `EdenGarden` / `GrandAssemblyLine` 的可用电压是否跟随电网档位；
  5. OTH 大型电路装配机：并行逻辑可用电压是否跟随。

---

# 4.5.0-fix15 —— 自适应仓「档位接口」与「供电接口」不同源（2026-11-06）

## 现象（用户实测）

GTNH 2.9.0-RC-2，自适配能源仓（32102）绑到 UEV 档网络后：

- 调试扫描仪（丝之歌 19008）显示
  `Max Energy Input: 8,388,608 EU/t (1024A IV) Power Tier: UEV`
  ——同一行里分子按 UEV 算、除数却按 IV 算；
- TenkeiTech 线缆机模板输入总线的「当前电压」显示 **IV**，只放出 61/69 配方；
- 更换机器/机器型号不同，有的显示正确、有的恒为 IV；
- 同位置换成两个普通 IV 能源仓则一切正常。

## 根因

GT 存在两族互不相干的读取路径（均以实例 `gregtech-5.09.54.205.jar` 的 `javap` 核对）：

| 族 | 实现 | 自适应仓返回值 |
|---|---|---|
| **供电族** | `BaseMetaTileEntity.getInputVoltage()` → `maxEUInput()`；`getMaxInputEu()` / `getAverageInputVoltage()` 均基于它 | **动态，正确** |
| **档位族** | `MTETieredMachineBlock.getInputTier()` = `getfield mTier; i2l`（`final`，注册档 5 = IV）；`MTEHatch.getTierForStructure()` = `getfield mTier` | **恒为 IV，错误** |

四个自适应仓只 override 了 `maxEUInput/maxEUOutput`、`maxAmperesIn/maxAmperesOut`、`maxEUStore`，
**没有** override `getInputTier()/getOutputTier()`。于是：

- `ProcessingLogic.setAvailableVoltage(getAverageInputVoltage())` 走供电族 ⇒ 配方电压与超频一直正确
  （这正是"机器看起来能识别高电压"的来源）；
- `MTEMultiBlockBase.getInputVoltageTier()`（= `mEnergyHatches.get(0).getInputTier()`）、
  扫描仪 WAILA 的 MEI 行、WAILA `energyTier`、Bartworks `MTEManualTrafo`、
  `MTENanochipAssemblyComplex.getEnergyHatchTier()`、gtnhlanth `MTELINAC/MTESourceChamber/MTETargetChamber`
  的 `VP[getInputVoltageTier()]`、TenkeiTech `getCurrentMachineTier()` 全走档位族 ⇒ 拿到 IV。

**哪台机器显示正确，取决于它读哪一族**——这就是"按机器型号固定、有的识别不到"的成因。
普通能源仓两族恒等（都取 `mTier`），所以从不暴露该差异，与"SAME 电压下放两个普通仓正常"一致。

## 改动（四个仓，各 3 行实现 + Why 注释）

- `AdaptiveNetHatch.getInputTier()` → `helper.isBound() ? helper.getCurrentVoltageTier() : mTier`
- `AdaptiveNetLaserHatch.getInputTier()` → 同上（回报**网络档位**，不回报 `V[tier]*2` 浮上去的 tier+1，
  理由见该类 javadoc：需与终端设置值一致；精确电压请读 `maxEUInput()`）
- `AdaptiveNetDynamoHatch.getOutputTier()` → 同上
- `AdaptiveNetLaserTargetHatch.getOutputTier()` → 同上（该仓 `maxEUOutput()` 是 `Long.MAX_VALUE/2`，
  不能用 `GTUtility.getTier(getOutputVoltage())` 反推，只能直取网络档位）

未绑定时回落 `mTier` 而非 0：`getInputVoltageTier()` 里 0 是"各仓档位不一致"的哨兵，
且 TenkeiTech 等第三方把 `<=0` 当"特殊模式/不限电压"全量放行配方。

**未改动** `getTierForStructure()`（保持静态 `mTier`）：它是放置/结构门槛
（`GTStructureUtility.filterByMTETier`、`MTELargeFusionComputer:552` 的 `if (getTierForStructure() < tier()) return false`），
跟着动态档走会导致换档后无法放置/拆出仓，属于新回归。

## 影响面

- 修复：扫描仪 MEI 行的档位/安培、WAILA 能源等级、TenkeiTech 模板总线放行档位与配方可用数、
  Bartworks/nanochip/gtnhlanth 基于档位的计算。
- 不变：配方电压、超频、EU/t 吞吐（供电族本就正确）。
- 已知口径（非本次缺陷）：同机混插自适应仓 + 普通仓 ⇒ `getInputVoltageTier()` 返回 0（GT 自身语义）；
  网络档位设为 ULV 时单仓同样返回 0。见 4.3.0-fix1 的已知口径说明。
- 结构档位门槛不变，所以融合机/化工厂等 `filterByMTETier` 的最小档要求仍按注册档判定。

## 验证（待游戏实测）

- 构建通过；产物 `javap` 核对：四个仓均出现 `getInputTier()/getOutputTier()`，
  字节码为 `isBound → getCurrentVoltageTier:i2l / mTier:i2l`。
- 实测项：① 单自适应仓 + UEV 网络，扫描仪应显示 `8,388,608 EU/t (1A UEV)`（不再 `1024A IV`）；
  ② 线缆机模板总线「当前电压」由 IV → UEV，可用配方数增加；③ 把网络档调回 IV，显示应回落 IV；
  ④ 回归：两个普通 IV 仓、单个普通 UEV 仓显示与改前一致。

---

# 4.5.0-fix14 —— 修复扩展样板终端（Ex）输出槽反射必败（2026-11-04）

## 问题（2.9.0 适配审计 P0-3，既有缺陷）

5 处代码在 `ContainerPatternTermEx` 分支用
`ContainerPatternTermEx.class.getDeclaredField("outputs" / "patternSlotOUT")` 取字段，但这两个
字段声明在**父类** `ContainerPatternTerm`（AE2 1095 `ContainerPatternTerm.java:76,81`；1083 基线
同样如此——非 2.9.0 回归）。`getDeclaredField` 只查目标类自身、不沿父类查找 → Ex 分支每次必抛
`NoSuchFieldException`，被 `catch (Throwable ignored)` 吞掉；普通样板终端（Term）分支正常。

## 后果（修复前）

扩展样板终端（Ex）下：客户端输出槽回放不刷新（ClientProxy）、上传/撤回/换位/上传按钮的
OUT 槽与 outputs 解析失败（对应各 Packet）——全部静默降级。

## 改动（5 处同构，一行级）

Ex 分支的 `getDeclaredField` 目标类 `ContainerPatternTermEx.class` → 父类
`ContainerPatternTerm.class`（`field.get(pte)` 传 Ex 实例取继承字段，语义不变）：

- `ClientProxy.java`（outputs，输出槽回放）
- `network/SwapPatternPacket.java`（outputs，换位）
- `network/RecallPatternPacket.java`（patternSlotOUT，撤回）
- `network/UploadPatternPacket.java`（patternSlotOUT，上传）
- `client/event/GuiUploadButtonHandler.java`（patternSlotOUT，上传按钮）

## 验证（未实测）

- 编译通过；进游戏用扩展样板终端：编码后 OUT 槽显示、上传到样板供应器/装配矩阵、
  撤回、换位、上传按钮均应恢复正常；普通样板终端行为不变（路径未动）。

# 4.5.0-fix13 —— 修复二合一终端→装配矩阵样板上传静默失效（2026-11-04）

## 问题（2.9.0 适配审计 P0-2，既有缺陷）

`MergedTerminalMatrixUploadPacket` 第二轮用
`AssemblerMatrix.getMethod("insertPattern", ItemStack.class)` 插样板。但 GTNL 的
`insertPattern` 声明在其**内部类** `CombinationPatternsIInventory` 上（GTNL 源码
`AssemblerMatrix.java:1770`，rc2/v0.2.3/dev-290 三口径一致，编译基线 rc2 即如此——非 2.9.0
回归），主类上不存在 → `NoSuchMethodException` 被 `catch (Throwable ignored)` 无痕吞掉。

## 后果（修复前）

二合一终端「上传到装配矩阵」完全静默失效：查重命中时返还空白样板，否则按钮无任何反应、
无日志，样板留在终端 OUT 槽。

## 改动

- `network/MergedTerminalMatrixUploadPacket.java`：改走主类 public `getPatterns()`
  （dev-290 实机 javap 实证存在，返回内部类实例）拿样板库再调 `insertPattern`；
  `insert` Method 按首个非空样板库的运行时类解析一次并复用。
  第二轮独立 try-catch 并打 WARN（能走到该轮说明 GTNL 已装、主类已解析成功，此阶段失败
  属 GTNL 内部结构变化，必须留痕）；「GTNL 未装时静默忽略」的外层兜底语义不变。

## 验证（未实测）

- 编译通过；进游戏：对装配矩阵上传样板应成功插入并清空 OUT 槽；样板库满时 insertPattern
  返回 false（样板保留、无异常）；GTNL 移除该内部类签名时日志出现 WARN 而非静默。

# 4.5.0-fix12 —— 修复 GTNL 超级样板总成 GUI 智能倍增开关失效（2.9.0 正式版回归，2026-11-04）

## 问题（2.9.0 适配审计 P0-1，唯一 2.9.0 新回归）

GTNH 2.9.0 正式实例的 GTNL（`sciencenotleisure-dev-290`）把 `SuperCraftingInputHatchMEGui`
从 `com.science.gtnl.common.gui.modularui` 移入 `...gui.modularui.hatch` 子包
（rc2 旧包 / dev-290 新包，双 jar `unzip -l` 实证）。`MixinSuperCraftingInputHatchMEGui`
按旧包名编译 → 运行时目标类永不加载，mixin 静默不应用（required=false 跳过）。
RC-2 实机（旧包）上它是生效的，2.9.0 正式起失效。

## 后果（修复前）

GTNL「超级样板输入总成 (ME)」（meta 21504/21505）GUI 上的智能倍增开关消失；
机器本体倍增能力与 NBT 持久化经 `MixinMTEHatchInputBus`（挂基类）不受影响，
只是无 UI 可勾选。不崩溃、无日志。

## 改动

- `mixin/gt/MixinSuperCraftingInputHatchMEGui.java`：import/@Mixin 目标改新包名
  `com.science.gtnl.common.gui.modularui.hatch.SuperCraftingInputHatchMEGui`（全项目仅此一处引用）。
- `dependencies.gradle`：GTNL 编译基线由 `libs/sciencenotleisure-0.2.7-rc2.jar` 换为
  `libs/sciencenotleisure-dev-290.jar`（从 2.9.0 实例 mods 拷入，SHA256 f24749b4…与实机 jar 一致）。
  dev-290 javap 已核：GUI 构造器 `(SuperCraftingInputHatchME)` 与
  `createBottomLeftCornerFlow(ModularPanel, PanelSyncManager)` 签名未变，仅包名漂移。
- 旧 rc2 jar 保留在 libs 作历史基线，不再被引用。

## 验证（未实测）

- 编译通过（编译期即真验 dev-290 GUI 类签名）；mixin refmap 指向新包名。
- 进游戏开 2.9.0 实例：GTNL 超级样板总成 (ME) GUI 底部应出现智能倍增开关（贴图
  OVERLAY_BUTTON_PATTERN_OPTIMIZE），勾选后写回仓 NBT 并走 N× 推样板。



# 4.5.0-fix11 —— 修复配方池检测的输出校验失效（2026-11-04）

## 问题

`RecipeMapDetector` 反射初始化用旧类名 `gregtech.api.objects.GT_Recipe` 取 `mOutputs` 字段。
GT 5.09.54（含 2.9.0 正式版 264/265 与旧基线 205）里该类早已更名 `gregtech.api.util.GTRecipe`
（字段签名 `public ItemStack[] mOutputs` 未变），`Class.forName` 从未命中 → `OUTPUTS_FIELD=null`
静态降级，配方池识别退化为「仅按输入匹配」。

## 后果（修复前）

同一输入物品存在于多个配方池时（如钢锭同时是高炉/电解机输入），仅凭输入反查随 HashMap
遍历顺序随机命中——影响「配方参考」页与自动上传的配方池标注正确性。失效为静默降级，
不崩溃、无日志。

## 改动

- `util/RecipeMapDetector.java`：反射目标类名 `gregtech.api.objects.GT_Recipe` →
  `gregtech.api.util.GTRecipe`（已在 GT 205/264 基线 javap 核对 `mOutputs` 可用），
  输出校验恢复生效；同步修正注释类名。其余逻辑零改动。

## 验证（未实测）

- 编译通过；进游戏后在同输入多配方池场景（如钢锭）编码/自动上传，配方池名应稳定命中
  与输出物匹配的池，不再随机漂移。

# 4.5.0-fix10 —— 库存监控盖板：跨盖板共享物化快照 + 全局对齐读取（2026-10-31）

## 背景（spark SsMNj7bsBU / ZEAsUk3fja，2026-10-31）

- 服务器 44 块库存监控盖板全部挂在**同一张** ME 网络上（`ae2_qof_cover_registry.dat`：44 条记录、
  1 个 networkId、44 个不同方块、每块 1 个活动槽）。
- 盖板按 20t 各读一次 ⇒ 平均 **2.2 次读取/tick**；每次 `readStocks` 都对 `NetworkItemList` 调
  `buildFinalItemList()` 全表物化（~2ms 常态）⇒ `doCoverThings` 常态 **4.5ms/tick**。
- 网络变化后第一次读取会触发 AE2 的 `NetworkMonitor.getStorageList` 全量重建（**44ms**，其中无限
  存储单元枚举 22ms、最终列表物化 14ms），实测 **1.2 次/秒**；该 tick 若同时撞上 GT 机器 20t
  配方完成突发（43ms），单 tick 达 **133ms**（慢 tick 占 16.5% 墙钟，TPS 掉到 18.9）。

## 改动

1. **AeStockReader：按网络共享物化快照**（`WeakHashMap<IGrid, Snapshot>`，TTL 250ms）。
   44 块盖板在同一刷新窗口内只物化一次；物品表压成可复用的 `IItemList`，流体表压成
   `fluidId -> 数量` 的 HashMap（原实现每次读取都要重扫流体表）。
   数值新鲜度仍 ≤ 一个刷新周期，与旧行为一致；GUI 5t 刷新时 TTL 250ms 对齐。
2. **StockMonitorCover：全局对齐读取**。`nextReadTick = ((now / interval) + 1) * interval + 7`：
   同一间隔的所有盖板落在同一 tick 读取（AE2 重建只付一次），整体偏移 7 tick 避开 GT 机器
   20t 配方完成的节拍，避免「重建 44ms + 机器突发 43ms」叠成 133ms。
3. 新增 `AeStockReader.invalidate(IGrid)` 供网络重建/调试时强制失效。

## 预期

- 常态 `doCoverThings`：4.5 → ~0.5 ms/tick（44 次物化/秒 → ≤4 次/秒）
- 慢 tick（>100ms）：重建不再与机器突发同 tick，预计从 1.2 次/秒降到 ≤0.2 次/秒
- MSPT 均值：51.2 → 约 47；TPS 1m：18.9 → 19.9+

## 验证（未实测）

```
/spark sampler --only-ticks-over 100 --timeout 60
/spark sampler --timeout 60
```
判据：`StockMonitorCover.doCoverThings` 常态 self 降到 <1ms/tick；慢 tick 频率 ≤0.2/s；MSPT 均值 ≤49。

## 回滚

`_backup_before_fix10/`（StockMonitorCover.java / AeStockReader.java / CHANGELOG.md 原件），
jar：`build/libs/AE2-QoL-4.5.0-fix10.jar`，SHA256 `36cf4778ce1c700d7fbea2bb51d2fe825a7d87593a2e31a045954957c35e4108`。

---

# 4.5.0-fix9 —— 章节内改行优先矩阵布局（2026-10-29）

用户：「做成矩阵，别老是一个长竖条」。

## 问题

fix6 起的布局是「**竖向**填满 14 行再开右栏」。48 条任务算下来正好是 **14 行 × 4 列** ——
一个细长竖条，横屏下极难看，也浪费横向空间。

## 改法

- 改成**行优先矩阵**：`x = (i % 6) * 48`、`y = (i / 6) * 48`；
- 步长 `STEP = 24 + 24 = 48`：24 是任务框边长，另 24 是留白 ——
  紧贴（步长 24）时 BQ 的边框/选中高亮会压在相邻框上，看着像粘连；
- 列数 `COLUMNS = 6`：加工 26 条 → 5 行（末行 2 个）、生产 22 条 → 4 行，画布约 288×240，接近正方；
- **坐标必须幂等**：直接用 `i` 计算，不用累加偏移 —— 进服自愈与 rebuild 都会重跑，累加写法会二次偏移；
- 不动 `lineOrder`：章节置顶（fix7）归 lineOrder 管，矩阵只管坐标，两者互不影响。

## 版本标识

`CACHE_SCHEMA_VERSION` 7 → **8**（布局算法变了，坐标存在扫描缓存里，必须重扫才能生效）。

## 产物与部署

- `build/libs/AE2-QoL-4.5.0-fix9.jar`（SHA256 `2a16e6c941e3d2931dcbc0230ccac70ced0eb227648ba9ea60a418d27c0f7156`）
- 已部署实例 + `D:\下载\`（mods 内唯一一份，SHA 一致）；旧 fix8 移入 `_ae2qol_jar_backup/`
- 字节码核对：`bipush 6`（列数）与 `bipush 48`（步长）在 `QuestAggregator.layout` 内、schema=8

## 待实测

1. 任务在章节里呈 **6 列网格**、不再是竖排；加工章 5 行、生产章 4 行；
2. 框之间不粘连、无重叠（BQ 对同格叠放不报错，只能肉眼看）；
3. 章节仍置顶，章节内顺序（类别 → 电压降 → 名称）不变；
4. 重进世界后布局保持，不回到竖条。

---

# 4.5.0-fix8 —— 只留 UHV 及以上 / 按「同系列 + 同功能」合并任务（2026-10-29）

用户：「我看机器还是太多了，把 UHV 之下的机器删掉吧」「处理相同工作的放一起，同一系列的可以放一起，比如刚才的束流系列」。

## ① 电压闸门（MachineFilter）

- `MIN_TIER = 9`（UHV）：只保留**合成电压 ≥ UHV** 的多方块主机；
- 实测效果（13:30 缓存，fix6 已修好 meta 索引）：571 台 → 保留 181 台（UHV 37 / UEV 55 / UIV 38 / UMV 16 / UXV 22 / MAX 13）；
- 分档自证：UHV 及以上 181 + 低于 UHV 336 + 电压未知 54 = **571** ✓
- 闸门做成常量，改一个数即可放宽/收紧，不用重做分类。

## ② 电压未知的 54 台：默认保留 + 人工点名剔除

- 未知＝**解析缺口**，不等于低档：里面既有不可视之触、兰波顿工厂、特大等离子涡轮、终极压缩巨型加工厂等终局机器，也有地热锅炉、焦炉这类低压机器；
- 用户挑出 16 台确认属于低档/蒸汽的，按 `registry:meta` 显式列入 `UNKNOWN_EXCLUDE`：加固砖高炉、焦炉、熔炉组、地热锅炉、大型焦炉、大型蒸汽洗矿厂/机、工业洗矿厂、原木拟生场 ×2、藻类农场、大气离心机、空气压缩机、蒸汽流体钻井、自驱式机械蒸汽压缩机、自动售货机；
- 其余 38 台保留（单列在各自功能组里，描述标 `?`）。

## ③ 任务合并：先同系列，再同功能（MachineGrouping）

- **系列优先**（16 个）：纳米铸造厂、生态圈、合金炉、束流系列、研磨机、锻造锤、恒星锻炉、压模机、流体固化器、流体提取机、电弧炉、魔力灌注、太空采矿、奇迹顶点、合金冶炼炉、稀土综合处理；
- **其余按功能类别**合并；
- 原「其他」89 项再拆成 10 组（太空/戴森球、核/反应堆、粒子/对撞/激光、超维度/奇点、炼金/魔法/仪式、净化/水处理/热交换、蒸汽系列、矿石/粉体/铸造、大型工厂综合体、信息/模拟），杂物堆消失；
- 筛选后结构：**48 条任务、181 台机器**（加工 26 / 生产 22），单条最多 31 台（之前最多 84 台）。

## ④ 版本标识

`CACHE_SCHEMA_VERSION` 6 → **7**；`QUEST_NAMESPACE` v4 → **v5**（分组口径与筛选都变了，必须重建）。

## 产物与部署

- `build/libs/AE2-QoL-4.5.0-fix8.jar`（SHA256 `60cfe8778d59db1efe45a9b7ccd36a3564efd4be24ca433c68650c8fb88b4efc`）
- 已部署实例 + `D:\下载\`（mods 内唯一一份，SHA 一致）；旧 fix7 移入 `_ae2qol_jar_backup/`
- 字节码核对：`MachineFilter`/`MachineGrouping` 入包、schema=7、`quest:v5:`、排除项字符串存在

## 待实测

1. 任务数约 48 条，机器约 181 台（+38 台未知）；
2. 低档机器（LV/HV/EV/IV 等）不再出现在任何任务里；
3. 束流系列、纳米铸造厂、生态圈等各自成一条，不再被埋进「其他」；
4. 章节仍只有「机器索引·加工」「机器索引·生产」且置顶；
5. 每条任务内多台机器之间显示 `OR`。

---

# 4.5.0-fix7 —— 两章置顶 + 333 项分类清单（2026-10-29）

用户：「把俩任务章节放最上面，然后这300多个你给我选择题我给你分」。

## ① 章节置顶

- BQ 的章节显示顺序由 `QuestLineDatabase.lineOrder` 决定；
  `setOrderIndex(id, i)` 的实现（字节码核对）是 `lineOrder.remove(id)` 后
  `lineOrder.add(clamp(i,0,size), id)`，因此对「加工」「生产」依次传 `0`、`1` 即可稳定占住表头，
  **其它章节保持原有相对顺序顺延**（不重排别人的顺序）。
- 放在 `BqQuestWriter.apply()` 里（新增 `pinIndexChapters()`），而不是单开命令：
  `repairFromCache`（进服自愈）与 `/bq_admin default load` 之后的修复都会走 apply，
  等于顺手把顺序也修回来 —— 否则章节一被重载，置顶就丢了。
- 只对**存在**的章节调用（`containsKey` 判空），不会凭空造章节。

## ② 333 项分类清单

- 生成 `docs/machindex-categories.csv`（334 行，含表头）与 `docs/machindex-categories.md`：
  编号｜显示名｜typeId｜主机数｜二级类别｜**默认章节（可改）**。
- 默认分配（按既有规则）：**加工 169 项 / 生产 164 项**；
  其中「其他（未命中规则）」100 项**默认落在生产章**，正是需要人工裁决的部分。
- 编号在会话里可直接引用（例：`#012 B` 表示把第 12 项改到生产章）。

## 产物与部署

- `build/libs/AE2-QoL-4.5.0-fix7.jar`（SHA256 `378bca2ef9c3a1bf48d29608cd061671ad83e2625f89c85153c6a6ce975bdffb`）
- 已部署实例 + `D:\下载\`（mods 内唯一一份，SHA 一致）；旧 fix6 移入 `_ae2qol_jar_backup/`
- 字节码核对：`setOrderIndex` / `pinIndexChapters` 均已入包

## 待实测

1. 任务书章节列表最上方是「机器索引·加工」「机器索引·生产」两章；
2. 其余章节顺序未被打乱；
3. 重进世界（自愈路径）后仍保持置顶。

---

# 4.5.0-fix6 —— 修「571 台全被标 ULV」+ 两章（加工/生产）+ 每配方类型一条 + 章内文字目录（2026-10-29）

## ① 致命 bug：GT 装配索引漏 meta ⇒ 571 台多方块全部 ULV

**证据**（解析实例 `config/ae2_qof/machindex/cache.dat`，2026-10-29 12:07 实机扫描）：

```
多方块按电压分布: [(0, 571)]        ← 571 台全是 tier 0
超维度等离子锻炉            tier=0  src=crafting_recipe  meta=1004
超维度物质等离子锻炉原型机MK-II  tier=0  src=crafting_recipe  meta=19054
枢纽卫星工厂 MkII          tier=0  src=crafting_recipe  meta=28540
```

**根因**（`VoltageResolver.ensureGtIndex`）：GT 装配类配方索引只按 `Item` 建键、**不带 meta**：

```java
idx.computeIfAbsent(out.getItem(), ...)   // 所有 GT 机器共用 gregtech:gt.blockmachines
```

查询时取该 Item 下**全部配方的最低档** ⇒ 命中上万条机器配方 ⇒ 恒等于 ULV(0)。
原版工作台索引有 `sameStack` 校验（带 meta）所以正确，**只有 GT 索引漏了这层**。

**修复**：新增内部类 `GtTier(int meta, int tier)`，索引改存 `(meta, tier)`，查询时
`if (c.meta != target.getItemDamage()) continue;`。这是「电压一直不对」的真正原因
（此前误判为「多方块退回配方电压」）。

## ② 章节收敛为两个（用户拍板「最多加工章节和生产章节」）

- `MachineCategory.chapterOf(category)`：**加工**＝改变物品/流体形态成分的工序
  （研磨、洗矿、离心、电解、化学反应、蒸馏、加热/熔炼/低温、卷板、压模、压缩、切割、组装、线材、极性、车床、扫描、包装/装罐）；
  **生产**＝持续产能或产出资源（发电、聚变/核/加速器、种植/生物、废料处理、太空/行星、复制/增殖、特殊、未归类）。
- `groupByChapter()` 不再按电压/上限滚动切卷，改为按 `q.groupKey`（章节标签）分卷，
  章节名 `机器索引·加工` / `机器索引·生产`。
- `isOurChapterName` / `clearAll` 三处判定补上 `机器索引·` 前缀，保证新章节被识别与清理。

## ③ 任务粒度回到「每配方类型一条」

用户 2026-10-29 用实例确认：「超维度等离子锻炉的 4 台多方块主机 = 一条任务」。
`aggregate()` 按 `typeId` 分桶（约 333 条），组内按**合成电压降序**；
全局排序 `章节 → 类别 → 电压降 → 类型名`，决定章内目录顺序。
`layout()` 改为纯矩阵填充（每栏 14 行、排满右移）——旧版按 typeId 强制换栏会让一栏只放一条。

## ④ 「或」= 单任务内 OR（用户拍板）

`retrieval.requireOnlyOneItem = true`：BQ 的 `PanelTaskRetrieval` 会在每两个物品之间画
`OR`（**写死的英文，不是翻译键**），且每项占 48px。
不用任务级 `EnumLogic.OR` 的原因：`OR.getResult = inputs > 0`，而 `TaskOptionalRetrieval.ignored()`
恒 true ⇒ `done = total` ⇒ **索引卡立刻被打勾**；保持 `NAND` + 单任务内 OR 才能「显示或、但永不完成」。

## ⑤ 任务书里写字（回答用户「不能写字吗」）

能写：`NativeProps.NAME` / `DESC` 是纯文本，支持 `\n` 与 `§` 颜色码。
- **章节 DESC** 改为**文字目录**：收录数量 + 排序规则 + 按类别分组的类型清单；
- **任务 DESC** 改为带颜色的明细：章节/类别、类型 ID、主机数、电压口径、逐台 `名称 [电压] 来源`。

## ⑥ 版本标识

`CACHE_SCHEMA_VERSION` 5 → **6**；`QUEST_NAMESPACE` v3 → **v4**（粒度与章节都变了，必须重建）。

## 产物与部署

- `build/libs/AE2-QoL-4.5.0-fix6.jar`（SHA256 `4db203e36201dda5d75fba109d7538b49b0ce4fb06ebcf6db7b79d1d501fbf46`）
- 已部署实例 + `D:\下载\`（mods 内唯一一份，SHA 一致）；旧 fix5 移入 `_ae2qol_jar_backup/`
- 字节码核对：`GtTier` 类已入包、`加工`/`生产` 常量在 `MachineCategory`、`requireOnlyOneItem` 引用存在、schema=6、`quest:v4:`

## 待实测

1. **电压**：多方块应出现 HV/EV/IV/LuV/ZPM/UV/UHV 等分布，而不是清一色 ULV；
   抽查「超维度物质等离子锻炉原型机MK-II」应为高档（用户实测为 UXV）；
2. **章节**：任务书只有「机器索引·加工」「机器索引·生产」两章；
3. **粒度**：超维度等离子锻炉一条任务，内含 4 台主机、按电压降序、之间有 `OR`；
4. **文字**：章节详情页能看到分类目录；任务详情页有彩色机器清单；
5. **永不完成**：索引卡不应自己打勾。

---

# 4.5.0-fix5 —— 按功能大类合并 / 服务器双轨生成 / 旧分卷清理 / 导出未归类（2026-10-29）

用户 2026-10-29 反馈四条，逐条对应：

| 用户反馈 | 取证结论 | 本版处置 |
|---|---|---|
| 「其他任务没有消失」 | 存档里我们的任务实际 **1241 条**（应 333）：旧版分卷「机器索引 II/III/IV/·未知」不再被写入，而孤儿清理只遍历「本轮写入的卷」⇒ **旧卷里的任务永远清不掉** | 新增 `removeObsoleteChapters()`：清理「属于本模组命名空间、但不在本轮期望卷集合」的章节及其任务（用户已授权） |
| 「任务数量确实偏多」 | 一配方类型一条 ⇒ 333 条 | 改为**按功能大类合并**：一个大类一条（约 25~30 条） |
| 「任务能不能分类」 | — | 新增 `MachineCategory`：48 个 GT 配方表 + 9 个显式 category 归到 23 个大类（研磨/粉碎、卷板/弯曲、压模/成型、发电…），单章内按类别分区 |
| 「服务器没有」 | **双因**：① 服务器用的 `GTNH-sync/mods` 里是 **4.2.0-fix1**，`jar tf` 核 **0 个 machindex 类**；② 即使换 jar，专用服也不会生成——NEI 是客户端 mod，且原实现只在「集成服务器（单机）」时写库 | **C 轨（A+B）**：A 新增 `MachIndexSyncPacket`（C2S 分片同步，OP 鉴权）；B 新增 `ServerSideIndexBuilder`（服务端枚举 GT 注册表兜底） |

## A 轨：客户端 → 服务端同步

- 新增 `machindex/network/MachIndexSyncPacket`：`ScanResult` → NBT → gzip → 按 **16 KB** 分片（1.7.10 自定义 payload 上限约 32 KB）；
- 服务端按 `transferId` 重组，全部到齐后反序列化并写库；
- **安全**：只接受 **OP（权限等级 2）** 推送，避免任意客户端污染任务库；
- `ScanPipeline` 判断「是否多人」后传参给桥接层 —— 桥接类被双端共用，**里面不能出现 `net.minecraft.client.*`**（本项目踩过同类坑；`javap` 已核 `MachIndexServerBridge` 的客户端类引用 = **0**）。

## B 轨：服务端兜底

- 新增 `machindex/server/ServerSideIndexBuilder`：遍历 `GregTechAPI.METATILEENTITIES` 取 `MTEMultiBlockBase`，
  分类取 `getRecipeMap()`（GTNG 等有 `getAvailableRecipeMaps()` 的用反射取全部），
  电压走同一套 `VoltageResolver`（合成电压）；
- `repairFromCache` 在**无缓存**时自动启用它；
- **已知边界**：只覆盖 GT 注册表里的多方块，第三方自注册 MTE 会漏 —— 所以它是兜底，主路径仍是 A 轨。

## 分类（新）

`MachineCategory` 规则表（按顺序命中，先具体后宽泛）：
研磨/粉碎 · 卷板/弯曲 · 压模/成型 · 压缩 · 切割 · 洗矿 · 离心 · 电解 · 化学反应 · 蒸馏 · 加热/熔炼 ·
组装/装配 · 线材/拉丝 · 极性/磁化 · 车床/加工 · 扫描/研究 · 包装 · 复制/增殖 · 聚变/核 · 发电 · 种植/生物 · 废料处理 · **其他**

匹配顺序：先按 **typeId 后缀**（英文，稳定），再按**显示名**兜底；都不命中 → `其他`，
并可用 `/ae2qol machindex export` 导出成 JSON 供人工指定。

## 新指令

`/ae2qol machindex export` —— 把「自动归类失败」的多方块导出到
`config/ae2_qof/machindex/unclassified.json`（字段：显示名/注册名/meta/合成电压档/配方类型/来源模组 + 空 `category` 待填）。

## 缓存与 ID

- `CACHE_SCHEMA_VERSION` 4 → **5**（聚合算法变了，必须强制重扫）；
- `QUEST_NAMESPACE` v2 → **v3**（任务身份从「配方类型」改成「功能大类」，旧任务靠孤儿清理+废弃卷清理删除）。

## 产物与部署

- `build/libs/AE2-QoL-4.5.0-fix5.jar`（SHA256 `4b8275770f0c4b01c95bd591277a679e415cadc7572efd36c4704e2790b603fa`）
- 已部署到实例与 `D:\下载\`（三处 SHA 一致，mods 内唯一一份）
- **服务器 jar 未动**：`E:\wzt\MC\GTNH-sync\mods\` 是 git 同步仓库，更换需你确认

## 待实测

1. 任务数应从 333 降到约 25~30（按大类合并）；
2. 章节只剩一卷「机器索引」，旧的 II/III/IV/·未知 及其任务被清掉（日志应有「清理废弃旧分卷 N 个，连带任务 M 条」）；
3. 单机：进世界即有；专用服：客户端扫描后日志出现「已向服务端发送索引（N 片）」，服务端出现「收到客户端索引 … → 写库」；
4. `/ae2qol machindex export` 生成 JSON，可交给人工指定未归类项；
5. 任务描述里有「电压口径：合成该机器所需电压（非工作电压），从高到低」。

---

# 4.5.0-fix4 —— 任务粒度重构：只留多方块主机 / 一个类型一条任务 / 四卷合一（2026-10-27）

用户实测 fix3 后提出新口径（原话要点）：「把单方块的机器都删掉」「也不用按电压等级了，
研磨机就一个任务，把能处理研磨配方的**多方块机器的主机**都标进去，里面按主机的**合成电压等级从上往下**
排序」「按矩阵排」「四页合成一页」。

## 为什么这样改是对的（与旧口径的对照）

| 维度 | 旧（fix3 及以前） | 新（fix4） | 收益 |
|---|---|---|---|
| 机器范围 | 单方块 + 多方块全收 | **只留多方块主机** | 单方块是「每电压档一台」的廉价变体，占了任务量九成以上；多方块才是「这功能有哪些高级机器」的真正答案 |
| 任务粒度 | (类型 × 电压) 一条 | **一个类型一条** | 研磨机不再拆成 15 条，任务数从 1438 量级降到几百 |
| 组内排序 | 按显示名 | **按合成电压从高到低** | 玩家一眼看到顶配；低档变体沉底 |
| 分卷 | 300/卷 ⇒ 4~5 卷 | **2000/卷 ⇒ 1 卷**（用户「四页合一」） | 不用翻卷 |
| 任务 ID | `quest:v1:typeId|tier` | **`quest:v2:typeId`** | 粒度变了，旧 UUID 全作废；旧任务靠孤儿清理自动删除 |

标题也相应简化：去掉 `[电压]` 前缀（电压明细在 DESC 逐台列），变为 `研磨机 ×3`。
DESC 明确标注「仅多方块主机，按合成电压从高到低」。

## 实现要点

- `QuestAggregator.aggregate()`：入口处 `if (!machine.isMultiblock) continue;` 过滤；
  分桶键从 `typeId|tier` 改回纯 `typeId`；组内排序 `Comparator.comparingInt(m -> -sortKey(m.mainTier))`（降序）；
  任务主电压 = 组内**最高档**（顶配）；图标 = 排序后首台（最高档机器）。
- `IndexConfig`：`maxQuestsPerChapter` 300 → **2000**；`QUEST_NAMESPACE` v1 → **v2**；
  `CACHE_SCHEMA_VERSION` 3 → **4**（三处全部字节码核对入包）。
- 「没变化」的说明：fix3 构建了但**未部署**（上一轮止于产物核对），用户实测的仍是 fix2；本轮 fix4 已部署。

## 产物与部署

- `build/libs/AE2-QoL-4.5.0-fix4.jar`（SHA256 `3becc0031de5ef10429b73ff13bcaf922eb3a41e1cfb0e55dd5b6a6632963cdd`）
- 字节码核对：`CACHE_SCHEMA_VERSION=4`、`quest:v2:`、`isMultiblock` 过滤全部入包
- **已部署**：实例 mods 唯一一份、SHA 一致；旧 fix2 移入 `_ae2qol_jar_backup/`；`D:\下载\` 同步

## 待实测

1. 任务书**只有一卷**「机器索引」（不再有 II/III/·未知）；
2. 每条任务 = 一个配方类型，标题无电压前缀；任务内机器全部是**多方块**；
3. 组内机器按电压**从高到低**（抽查：同类型里 UXV/UV 的排前面、HV/LV 排后面）；
4. 分栏布局不变：每栏 14 行、排满右移；
5. 旧的多条任务被自动清理（孤儿清理 + v2 命名空间双保险）。

---

# 4.5.0-fix2 —— 修「布局叠成一条竖线」+「电压全表错档」（像素网格 / GT 装配类配方反查）（2026-10-27）

用户实测反馈两条（附 6 张截图）：**任务全部挤成一条竖线**、**抽查多台机器电压错**（例：「枢纽卫星工厂 MkII」
真值 UXV，被标成 LV）。这两个是**独立**缺陷，各有明确根因，本版一并修。

## 缺陷 A：布局叠成一条竖线

**根因（我自己的单位错误）**：`QuestLineEntry` 的坐标单位是**像素**、条目默认 **24×24**，
而我 4.5.0 写的是 `q.x = 列 * 2`、`q.y = 行 * 2` —— 把「格数」当成了像素，
等于每 2 像素摆一个 24 像素的方块 ⇒ 全部重叠在一条线上（截图现象完全吻合）。

**修复**：改为像素网格。`CELL=24 / GAP_X=8 / GAP_Y=10 / PER_ROW=8 / GROUP_GAP=24`
⇒ 列宽 **32**、行高 **34**；按「功能类型」分段（段间留 24 像素），段内从左到右填、满 8 列换行。
排序主键改用 **typeId**（稳定英文键），不再用本地化显示名——否则本地化一改整卷位移。

## 缺陷 B：电压错档（系统性，不是个别机器）

**根因 1（主因）：只反查了原版工作台，漏掉 GT 装配类配方表。**
GT 的高压机器几乎不用工作台；装配机（`assemblerRecipes`）/装配线（`assemblylineVisualRecipes`）/
电路装配机才是主途径。4.5.0 的 `resolveByCrafting` 只查 `CraftingManager` ⇒ 这一整类反查失败
⇒ 退回「配方表最低电压」⇒ 被压到 LV。

洞察「枢纽卫星工厂 MkII」的实证：
- 配方在 `LightHunterSpaceStationRecipes`，走 **`assemblerRecipes`**；
- 字节码里 **`TierEU.RECIPE_UXV`** + **`OrePrefixes.circuit × Materials.UXV`** 双证据；
- ⇒ 真值 **UXV(tier 14)**，与用户判断一致。

**根因 2：万能工厂的 `getRecipeMap()` 不可信。**
「枢纽卫星工厂」一台挂几十张配方表（`getFactoryRecipeMaps()`），
其 `getRecipeMap()` = `getFactoryRecipeMaps()[machineMode]`，而**原型实例的 `machineMode` 恒为 0**
⇒ 永远拿到第一张表（`minEUt` 极低）⇒ 拉到 LV。修复：用反射调 `getAvailableRecipeMaps()`，
表数 > 1 时直接判定 `recipe_voltage` **不可信**，不再用它定档。

**根因 3：配方表名写错（自查发现，用户尚未看到）。**
初版写的 `gt.recipe.assemblyline`、`gt.recipe.partsassembler` 在 GT 里**根本不存在**，
从字节码读到的真名是：
| 用途 | 真实 unlocalizedName |
|---|---|
| 装配机 | `gt.recipe.assembler` |
| 装配线 | `gt.recipe.fakeAssemblylineProcess` |
| 电路装配 | `gt.recipe.circuitassembler` |
| 芯片组装 | `gt.recipe.nanochip.assemblymatrix` |
写错会**静默跳过**（`ALL_RECIPE_MAPS.get()` 返回 null 后 `continue`），
因此本版加了 **缺表 WARN** 与 **每表配方条数 INFO**，让「名字错」在日志里可见。

**修复后的解析优先级**：
1. `machine_tier`（单方块读 `MTETieredMachineBlock.mTier`，最可靠）；
2. `crafting_recipe` = 工作台 **+ GT 装配类表**，取全部候选的**最低档**（= 最容易造出它的电压）；
3. `machine_tier` 兜底（非 Tiered 的 `maxEUInput()`，> 0 才算）；
4. `recipe_voltage`（仅**单表**机器可信）；
5. UNKNOWN。

GT 配方档位取「<b>成分最高档</b>」与「<b>配方 mEUt 档</b>」的**较大者**：成分里的 UXV 电路代表
「你得先有这个电压才能造」，`mEUt` 代表「运行至少要这个电」，取门槛更高者。

## 缺陷 C（连带修的）：缓存会让修复「看不见」

**根因**：`CACHE_SCHEMA_VERSION` 仍是 1，而本次改的是**电压口径与布局算法**——
两者都不在缓存键的其它字段里 ⇒ 老缓存继续命中 ⇒ 用户看不到任何修复效果。

**修复**：`CACHE_SCHEMA_VERSION` 1 → **2**（字节码已核 `ConstantValue = Integer 2`）。
凡改动扫描/聚合/布局算法都必须递增此值，已写入代码注释。

## 产物与部署

- `build/libs/AE2-QoL-4.5.0-fix2.jar`（2,158,339 B，SHA256 `4ad21ae054d34f67f9021b60f5d90ab3fa7c49e59829dfeb6ec2b214e4b052ab`）
- 字节码核对：四个配方表名全对、`CACHE_SCHEMA_VERSION=2`、布局常量 `24/32/34` 全部入包
- **已部署**：实例 mods 内 `【自制】AE2-QoL-4.5.0-fix2.jar` 唯一一份，SHA256 一致；
  旧 `4.5.0-fix1` 移入 `_ae2qol_jar_backup/prev-…`；`D:\下载\` 同步同一份

## 待实测

1. **布局**：任务成块排列、不再重叠；同类机器聚在一起，段与段之间有留白；
2. **电压**：「枢纽卫星工厂 MkII」= **UXV**；抽 2~3 台单方块机器（对照 NEI 页电压）应一致；
3. **日志**（新增，能直接判定电压推断是否生效）：
   - `machindex GT 表 gt.recipe.assembler：配方 N 条`（四张表各一行；**缺表会 WARN**）；
   - `machindex GT 装配类配方索引：4 表 / N 配方 / M 输出物品`（若 `4 表` 少于 4 ⇒ 名字又错了）；
4. **缓存重建**：日志应出现 `machindex 缓存 schema 不符（1 != 2），视为无效`（这条即「已强制重扫」的证据）；
5. 其余 4.5.0 待测项不变。

---

# 4.5.0-fix1 —— 修「扫描到 537 个类型但 0 台机器」（NEI 催化剂 API 用错入口）（2026-10-27）

## 现象（用户实机，日志 11:01:14）

```
[AE2QoL] machindex 扫描完成：配方类型数=537；机器主机数=0；任务数=0；
         来源模组数=0；多方块数=0；UNKNOWN 电压数=0；耗时ms=181
[AE2QoL] machindex 缓存已写入：…\config\ae2_qof\machindex\cache.dat（任务 0 条）
```

任务书里没有「机器索引」章节。**不是没扫描、不是开关没开、不是需要重新载入**——
事件收到了、扫描跑完了、缓存也写了，问题在**催化剂取到 0 条**。

## 根因（字节码实证，决定性）

`RecipeCatalysts.getPositionedRecipeCatalystMap()` 在 **NEI 2.8.155 里是空实现**：

```
javap -p -c codechicken.nei.recipe.RecipeCatalysts
  public static java.util.Map<...> getPositionedRecipeCatalystMap();
     0: new           #225   // class java/util/HashMap
     3: dup
     4: invokespecial #226   // Method java/util/HashMap."<init>":()V
     7: areturn                      ← 直接返回一个空 HashMap，永远如此
```

我 4.5.0 按 prompt 的「getPositionedRecipeCatalystMap() 返回整张 Map」写死了遍历入口，
于是**催化剂循环从未执行过一次** ⇒ 机器 0、任务 0。类型 537 之所以有值，
是因为类型来自 handler 列表（那条路是对的），不是我误以为的催化剂表。

## 正确入口（已用字节码逐环验证）

```
getRecipeCatalysts(IRecipeHandler)
  → getRecipeID(handler)          // = getOverlayIdentifier() 优先，否则 getHandlerId()
  → getRecipeCatalysts(String)    // getstatic recipeCatalystMap → getOrDefault
  → 私有 Map<String, List<PositionedStack>> recipeCatalystMap   ← 真数据在这
```

填充链路也核实了：
- `NEIClientConfig$25.run()` 字节码顺序 = `loadCatalystInfo()`（idx 42）→ **之后**才 `post(NEIConfigsLoadedEvent)`（idx 65-72）
  ⇒ 事件到达时催化剂表**已经**建好，时机无问题；
- `loadCatalystInfo()` 末尾 = `recipeCatalystMap.clear()` → 遍历 `resolveAdderQueue` 的结果 `put(...)`；
- `resolveAdderQueue` 读 `catalystsAdderFromAPI`（GT 走 `API.addRecipeCatalyst(...)` 填的就是这张表）；
- GT 侧键一致性：`GTNEIDefaultHandler.getOverlayIdentifier()` 返回 `recipeCategory.unlocalizedName`，
  而 `NEIGTConfig.registerCatalysts()` 调 `API.addRecipeCatalyst(mte.getStackForm(1), recipeCategory.unlocalizedName, ...)`
  —— 两边**同一个字符串**，键对得上。

## 修复

`NeiScanService`：改为**按 handler 实例**逐一取催化剂，并保留 handlerId → 实例的映射：

- `buildTypeIndex(handlers)` 不再接收催化剂表键集，`TypeAccumulator` 新增 `handlersById`（`Map<String, IRecipeHandler>`）；
- 扫描时对每个类型的每个 handler 调 `RecipeCatalysts.getRecipeCatalysts(handler)`，汇总后再解析机器；
- 删除 `snapshotCatalysts()`，原位留一段**废弃说明**（防后来者"顺手再用"那个空方法）；
- 新增一行可判定诊断日志：`催化剂遍历：有催化剂的类型=N，无催化剂的类型=M，催化剂条目=K`
  —— 下次若仍为 0，一眼就能看出是「类型侧没绑 handler」还是「催化剂真空」。

## 产物与部署

- `build/libs/AE2-QoL-4.5.0-fix1.jar`（2,156,796 B，SHA256 `dd2cffbedf45cc8b3f3331153f9ff548a8f31459ea567cd2987f82d1ca1e1d1e`）
- jar 内 `mcmod.info` 两处版本 = `4.5.0-fix1`
- **已部署**：实例 mods 内 `【自制】AE2-QoL-4.5.0-fix1.jar` 唯一一份，SHA256 与本地一致；
  旧 `4.5.0` 移入 `_ae2qol_jar_backup/prev-【自制】AE2-QoL-4.5.0.jar`（只移不删）；
  `D:\下载\` 同步同一份供服务端。

## 待实测

1. 日志新增的 `催化剂遍历：有催化剂的类型=…` 中，**有催化剂的类型数应远大于 0**；
2. `扫描完成` 行的 `机器主机数` / `任务数` 应为非零；
3. 任务书出现「机器索引」章节（若机器非 0 但仍无章节，则下一个怀疑点是 lineOrder，见 4.5.0 记录）；
4. 其余 4.5.0 待测项不变。

---

# 4.5.0 —— 新功能：GTNH「机器功能—电压等级」自动索引（写进 Better Questing）（2026-10-27）

## 需求

把整合包里所有机器按「配方/功能类型 → 电压等级 → 机器主机」聚合，写进 BQ 任务书的专用章节，
让玩家在任务界面里按电压翻阅每个功能有哪些机器，并能用 NEI 快捷键在任务详情页查配方/加书签。

用户 2026-10-27 拍板的六项口径（**与本轮实现一一对应**）：

| # | 拍板 | 实现落点 |
|---|---|---|
| Q1 | 落在 ae2_qof 新顶层包 | `com.wztwzt.ae2_qof.machindex`（复用 MyMod 生命周期/命令/构建链） |
| Q2 | **多方块按「合成该机器所需的最低电压」算** | `VoltageResolver.resolve()`：多方块优先 `crafting_recipe`（反查合成表取成分最高档），`recipe_voltage` 仅兜底 |
| Q3 | `includeUnknown=true` + UNKNOWN 单独分卷 | `IndexConfig.includeUnknown` + `IndexConfig.CHAPTER_UNKNOWN_NAME`「机器索引·未知」 |
| Q4 | 单卷 + **同类型同电压的机器合并成一个任务** | `QuestAggregator.aggregate()`：按 `(typeId, mainTier)` 分桶，一桶一任务，桶内逐台列进任务物品列表 |
| Q5 | `/ae2qol machindex` 子命令 | `MachIndexCommand` + `CommandAe2QoL` 分发 |
| Q6 | 先升 libs 再写码 | `libs/BetterQuesting-3.8.89-GTNH.jar` + `dependencies.gradle`；NEI 2.8.155 编译依赖本已存在 |

## 实现结构（8 新文件 + 3 处接线）

```
machindex/
├─ MachIndexPlugin.java        总开关：NEI/BQ 双守卫 + NEI 事件注册（@SideOnly CLIENT）
├─ MachIndexCommand.java       /ae2qol machindex status|validate|rebuild|clear_cache|clear
├─ common/
│  ├─ IndexModel.java          POJO（ScanResult / RecipeTypeIndex / MachineEntry / QuestDefinition）+ NBT 编解码
│  ├─ IndexConfig.java         口径常量与开关（默认值 = 用户拍板值）
│  ├─ VoltageResolver.java     电压解析（machine_tier → crafting_recipe → recipe_voltage → UNKNOWN）
│  ├─ ModSourceResolver.java   来源模组（findUniqueIdentifierFor → Block 兜底 → 注册名前缀）
│  ├─ QuestAggregator.java     聚合/布局/签名（同类型同电压合并）
│  └─ MachineIndexCache.java   缓存键 + cache.dat 读写（NBT，先写 tmp 再改名）
├─ client/
│  ├─ NeiScanService.java      **唯一 import codechicken.nei.\* 的类**
│  └─ ScanPipeline.java        扫描编排（NEI 后台事件 → 主线程）
└─ server/
   ├─ BqQuestWriter.java       **唯一 import betterquesting.\* / bq_standard.\* 的类**
   ├─ MachIndexServerBridge.java  跨端桥（写缓存 / 反射调用写库，**零 BQ 类型引用**）
   └─ JoinRepairHandler.java   首个玩家进服后 60t 对账（BQ 清库自愈）
```

接线：`MyMod.init()`（插件初始化 + 进服自愈注册）、`CommandAe2QoL`（machindex 分发 + tab 补全）、`dependencies.gradle`（BQ 3.8.89）。

## 关键设计决策（都带"为什么"）

### 1. recipeId → handler 的桥接（方案里未提的必要环节）

`RecipeCatalysts.getPositionedRecipeCatalystMap()` **只返回 `recipeId → List<PositionedStack>`，没有 handler 实例**；
而「类型显示名」与 `GTNEIDefaultHandler.getRecipeMap()` 都必须拿到实例。
因此扫描时同时遍历 `GuiCraftingRecipe.craftinghandlers` + `GuiUsageRecipe.usagehandlers`，
按 `RecipeCatalysts.getRecipeID(handler)` 建 recipeId → handler 索引，再与催化剂表**求并集**：
只在 handler 侧出现 → 标 `noCatalyst`；只在催化剂侧出现 → 保留（displayName 回落 typeId）。
**不做这层桥接，`recipe_voltage` 兜底根本无法实现**。

### 2. 不碰 `TemplateRecipeHandler.arecipes`

它是懒加载（打开对应 GUI 才填充），离线读既不可靠又会触发大量无谓配方计算。
本索引只需类型元数据 + 催化剂列表；电压走 `VoltageResolver`（只有兜底路径才读 GT 的 `RecipeMap.getAllRecipes()`，
且按 map 名缓存结果，同一张表只遍历一次）。

### 3. 任务 ID **不含**坐标与机器清单

`questUuid = nameUUIDFromBytes("ae2qof:machindex:quest:v1:" + typeId + "|" + mainTier)`。
理由：机器增减/布局重排只改内容，不该改身份；否则整合包加一台变体，玩家已读状态会整卷丢失。
内容变更检测靠塞进 DESC 末尾的 `[sig:...]` 签名（标题+描述+图标+机器集+坐标的 SHA-256）。

### 4. 完成态：`TaskOptionalRetrieval` + 显式 `LOGIC_TASK = NAND`

- `TaskOptionalRetrieval.ignored(uuid)` **恒 true** → 计入 `done`；
- `QuestInstance.update()` 里 `qInfo.getProperty(LOGIC_TASK).getResult(done, tasks.size())`；
- `EnumLogic.NAND.getResult(n, n) = (n < n) = false` ⇒ **永不完成**（索引卡的正确语义）；
- 另设 `COUNT_AS_QUEST=false`，不污染玩家的任务完成数统计。

**为什么不用纯图标 quest（无 task）**：`tasks.size() <= 0` 时 BQ 直接 `setComplete` ⇒ 一进世界就自动打勾，
且 quest 的 ICON **不接 NEI**（已核实：`betterquesting` 包内 grep `codechicken` 零命中）。
挂 `TaskOptionalRetrieval` 才能同时满足「图标是机器」+「可用 NEI 快捷键」（`PanelInteractiveItemSlot` → `ShortcutInputHandler`）。

### 5. 三段隔离（专用服务器生存的关键）

| 层 | 禁止内容 | 验证方式 |
|---|---|---|
| `common/*` | 任何 `codechicken.*` / `betterquesting.*` | `javap` 核 `IndexModel` 常量池命中数 = **0** |
| `client/NeiScanService` | 只此一个类 import NEI | `javap` 核其余类无 NEI 引用 |
| `server/BqQuestWriter` | 只此一个类 import BQ | `javap` 核 `MachIndexServerBridge` 的**类型引用** = 0（只剩两处字符串常量：反射类名 + `isModLoaded("betterquesting")`） |

`MachIndexServerBridge` 用**反射**调 `BqQuestWriter.apply`，就是为了让这个被双端共用的桥接类在字节码层面
不出现 BQ 类型——否则未装 BQ 的整合包会在类解析阶段 `NoClassDefFoundError`。

### 6. 线程

`NEIConfigsLoadedEvent` 由 NEI 的**后台线程** post（已核实 `NEIClientConfig$25 extends Thread`），
所以监听器只做一件事：`Minecraft.func_152344_a(...)` 切主线程后再扫描（碰 NEI 集合与 ItemStack 必须主线程）。

## 本轮修复的实现期问题（自测记录）

| 问题 | 根因 | 处置 |
|---|---|---|
| `cannot access ISpecialElectricItem` | `MetaBaseItem` 实现 IC2 接口，项目从不依赖 IC2，javac 解析成员签名时读不到类文件 | 改为反射调 `getTier`，不引入 IC2 依赖 |
| `GameRegistry.findUniqueIdentifierFor` 返回类型写错 | 实际是 `GameRegistry.UniqueIdentifier`（字段 `modId`），不是 `String[]` | 改按真实类型取，并加 Block/注册名前缀两级兜底 |
| AE2 控制器图标取不到 | `blocks()` 是方法但 `blockController` 是 **public 字段**（`AEItemDefinition`），无 `controller()` 方法 | 改 `blocks().blockController.stack(1)` |
| `BigItemStack(ItemStack,int)` 不存在 | 只有 `BigItemStack(ItemStack)`（数量取自堆本身） | 先把 `stackSize=1` 再构造 |
| 布局重叠 | 初版「先电压后类型」排序导致同一 (类型,电压) 反复落到同一 y | 改为「先类型分段、段内按电压」，y 全局递增 |
| 签名没写进库 | `writeQuest` 写的是 `def.desc`，签名另存他处 | 改为 `appendSignature(def.desc, def.signature)` 一起写 |
| `MinecraftServer.func_152344_a` 不存在 | 那是客户端 `Minecraft` 的方法 | 单机里客户端线程 == 集成服务器线程，直接调用 |

## 产物

- `build/libs/AE2-QoL-4.5.0.jar`（2,156,737 B，SHA256 `abc2a14dd2e2ac4aa243b3e033ca13b98661f0b7b35ec984c5011c925877bd44`）
- jar 内 25 个 machindex 类全部入包（`jar tf` 核对）
- `.\gradlew.bat build --offline -x spotlessJavaCheck -x spotlessCheck` → **BUILD SUCCESSFUL**（`GRADLE_EXIT=0`）
- `spotlessApply` 已跑（只改动新增文件，无无关文件被格式化）

## 部署（2026-10-27，已执行）

- **前置判据**：`java`/`javaw` 进程数 = 0，且按「命令行含实例路径 / `launchwrapper` / `net.minecraft`」严格判据复核**零命中** ⇒ 游戏完全退出，才动手。
- **顺序**：移出旧 jar → 复制新 jar → 比对 SHA256 → 确认 mods 内只有一份。
- **结果**：
  - 实例 mods 内 `【自制】AE2-QoL-4.5.0.jar`（2,156,737 B），SHA256 `ABC2A14D…BD44` 与本地**一致**；
  - 旧 `【自制】AE2-QoL-4.4.0-fix1.jar` 移入 `mods/_ae2qol_jar_backup/prev-【自制】AE2-QoL-4.4.0-fix1.jar`（**只移不删**）；
  - `AE2QOL_JAR_COUNT = 1`（无重名 mod 风险）；
  - 同一份 jar 复制到 `D:\下载\【自制】AE2-QoL-4.5.0.jar`（SHA256 相同）供服务端上传——本模组无端侧拆分，**同一 jar 双端通用**。

## 待实测（未验证，不算通过）

1. **首次进世界**：日志出现 `machindex 收到 NEIConfigsLoadedEvent（线程=...）` + `machindex 扫描完成：...`，
   `config/ae2_qof/machindex/cache.dat` 生成，「机器索引」章节出现在任务书里；
2. **任务形态**：同类型同电压只有一条任务；标题形如 `[HV] 洗矿机 ×3`；任务详情页逐台列出且可滚动；
3. **完成态**：任务**不会**自动打勾、不计入完成数（COUNT_AS_QUEST=false）；
4. **NEI 交互**：任务详情页物品槽悬浮按 A 加书签、按 U 出配方（对应验证清单 #3，需实机记录 `bookmark.add` 键位）；
5. **再次进世界**：0 次 NEI 扫描（缓存命中），无重复任务、无重复章节；
6. **`/ae2qol machindex status`**：分卷数/任务数/缓存键/上次写入统计齐全；
7. **`validate`**：diff=0（内容未变时不产生改动）；
8. **`/bq_admin default load` 清库后进服**：任务自动重建（自愈）；
9. **GT 三档抽查**：洗矿机（单方块，machine_tier）、蒸馏塔/装配线（多方块，crafting_recipe）、
   无合成表第三方机器（UNKNOWN，进「机器索引·未知」卷）；
10. **未装 BQ**：启动日志出现 `未检测到 BetterQuesting` 跳过行，无异常、无崩溃；
11. **旧存档**：不覆盖官方章节，玩家自建任务不受影响。

---



## A. 修「打开剪贴板 GUI 被服务器踢出」（服务器实测，日志 14:55:48）

- **现象**：右键空中打开样板剪贴板 GUI ⇒ 服务器 `NullPointerException: this.container is null →
  ModularSyncManager.getPlayer → PatternClipboardGui.buildUI:84` ⇒ `Failed to handle packet`
  ⇒ 玩家被踢（`Internal server error`）。
- **根因**：与 4.4.0-fix1 的产线页 NPE **同一类坑**（纪律见 `ProLinePage` 头注第 1 条）：
  `buildUI` 构建期 `syncManager.getPlayer()` 必 NPE——`ModularContainer` 尚未建立。fix1 修产线页
  时只扫了 proline 包，漏了 4.4.0 自己新写的 `PatternClipboardGui`。
- **修复**：`buildUI` 改从**工厂入参**取玩家：`guiData.getPlayer()`（构建期可用、对本面板实例
  恒定）。全仓扫描复核：其余 `getPlayer()` 调用点全部在「子面板打开回调 / sync getter /
  点击回调」（container 已建立），构建期违例仅此一处。

## B. 镜像可用性（用户实测反馈：没标 ae2qof、想直达主仓页面）

1. **绑定后右击 = 直接打开主仓样板页**：`onRightclick` 路由改为「数据棒绑定最优先 →
   已绑定且未潜行 = `master.onRightclick`（与父类左击转发同一条服务端线程安全路径）→
   其余 = 本镜像设置面板」；潜行 + 右击 = 本镜像设置。父类的左击转发保留。
   数据棒处理按父类私有 `tryLinkDataStick` 行为复刻（跨包无法调用，含"不支持GT5u总成"拒绝提示）。
2. **镜像 GUI 补品牌与状态**：父类面板只有一个排序按钮，无归属无状态——`buildUI` 追加
   「[AE2 QoL] 编程样板输入总成镜像」标题行 + 绑定状态行（未绑定红字提示 / 已绑定绿字显示
   主仓名与坐标；S2C sync value 下发，getter 延迟求值，构建期安全）。
3. **tooltip / desc 补交互说明**（中英）：绑定后右击/潜行右击的口径写进物品说明。

## 待实测（未验证）

- 右键空中打开剪贴板 GUI 不再被踢，四个模式按钮/预览/翻页/清空正常（双端）；
- 镜像：tooltip 有 [AE2 QoL + ProgrammableHatches] 行；GUI 显示标题与绑定状态；
  绑定后右击直接打开主仓样板页；潜行+右击打开镜像设置；数据棒重绑/格雷棒拒绝不变；
- 启动日志无 already registered / MK.III 注册失败；服务器启动无 TextureMap not found；
- 切割刀对单方块 GT 机器复制出「冲压机床」式短名；产线第三页零 WARN。

---

# 4.4.0-fix1 —— 修「GUI 工厂双重注册 / 切割刀英文前缀 / 产线页 NPE」（2026-10-25）

来源：RC2 全量审计（客户端日志 + 服务器日志 `fml-server-latest.log` 双端取证）+ 用户实测切割刀。

## P0-1：MUI2 GUI 工厂双重注册（4.3.0-fix1 引入）

- **现象**：客户端与服务器每次启动各一条
  `[ERROR] 编程样板输入总成 MK.III 注册失败` + `IllegalArgumentException: Factory with name
  'ae2_qof:pattern_clipboard' is already registered!`（客户端 12:09:38 / 服务器 12:02:52）。
- **根因**（字节码实证）：MUI2 `ItemStackGuiFactory` **构造器自带
  `GuiManager.registerFactory(this)`**；4.3.0-fix1 修「玩家被踢」时在 `PatternClipboardGui.init()`
  里构造后又显式注册了一次 ⇒ 第二次必抛。物品与 GUI 实际都注册成功（第一次生效），
  但异常中断了 `PhIntegration.register()` 的 try 块尾部并误导排查。
- **修复**：`init()` 只构造不再显式注册（-1 行），注释写明"构造即注册"防再犯。

## P0-2：切割刀复制名称带英文前缀（用户实测「内容不对」）

- **根因**：GT 5.09.54.205 的 `zh_CN.lang` **没有任何单方块机器翻译**
  （en_US 有 604 条 `basicmachine.*` 键，zh 为 0）⇒ 中文客户端拿到英文全名
  （"Basic/Advanced Assembling Machine II" 等）；`getGTSingleBlockName` 的前缀剥离正则
  只认中文（基础|进阶|精英|史诗|终极）⇒ 英文原样保留。
- **修复**：正则双语化（新增 Basic/Advanced/Elite/Epic/Ultimate/Extreme/Insane/
  Imprecise/Primitive + MV/HV/EV/IV 电压前缀组，`replaceFirst` 只剥开头一次）；
  罗马/阿拉伯数字尾巴的正则本就兼容英文。多方块名、AE 部件名链路经核实无恙。

## P0-3：产线页「数据收集异常」——每次开终端 12 条 WARN + 列表空窗（服务器实锤）

- **现象**：服务器日志 12 次 `产线页数据收集异常`，堆栈
  `NPE: this.container is null → ModularSyncManager.getPlayer → ProLinePage.lambda$buildPage$6:168`。
- **根因**（MUI2 字节码实证）：`GenericListSyncHandler` **构造器立即调用一次 getter**
  （构造内 `Supplier.get() → setCache`）；chips/steps/summary 三个 getter 是
  `cached(() -> collect*(syncManager.getPlayer()))`——`buildPage` 阶段 container 未建立 ⇒ 必 NPE。
  `ProLinePage.java:59-60` 的注释本就写着"buildUI 期不碰 getPlayer"，getter 违反了它；
  `cached()` 吞异常导致首次打开列表短暂为空。
- **修复**：新增 `ae2qol$playerAware(syncManager, collector)` 包装——getter 内**每次现取
  player 并判空**（null 返回空列表），三处 getter 同改。

## P1-4：`client.MixinTextureMap` 放错段（服务器每次启动 WARN）

通用列表里的客户端专用 mixin 在专用服上 target 加载不到（`Attempted to load class bpz for
invalid side SERVER`）⇒ 每服每启动一条 `@Mixin target TextureMap was not found`。
移入 `mixins.ae2_qof.json` 的 `client` 段（**改的是打包正本 `src/main/resources/`，
根目录副本同步**）。

## 其余扫描结论（不修，登记）

- SteamElevator「未登记上游单份时长」WARN 为设计内留痕（SNL dirty 构建数值漂移，已按运行期读回处理）；
- `stock_monitor_cover` 图标 MISSING_ICON 为日志噪声（运行时借 GT 图标逻辑有效）；
- 自适应仓电网记账 WARN 零出现；服务器无 TPS 告警；36 条 mixin 对 RC2 实例 jar 全部验活命中。

## 待实测（未验证）

- 启动日志无 `pattern_clipboard is already registered` 与 `MK.III 注册失败`（双端）；
- 切割刀对单方块 GT 机器复制出「冲压机床」式短名（中英前缀均剥）；
- 开库存统计终端第三页：日志零 `产线页数据收集异常`，chips/步骤/汇总首次打开即有数据；
- 服务器启动无 `TextureMap was not found`。

---

# 4.4.0 —— 新功能「编程样板输入总成镜像」+ 修「4.3.0 从属机 mixin 从未进包」（2026-10-25）

## 新功能：编程样板输入总成镜像（MTE 32112）

GTNG / Apeiron / 原版格雷都有「总成 + 镜像」配对，唯独 PH 缺「编程样板输入总成」
（`BufferedDualInputHatch`）的专用镜像。本版补上：多台「支持样板输入总成」的机器共用一台主总成。

- **实现**（方案 A，`ph/MTEBufferedDualInputMirror`）：`extends DualInputHatchSlave<BufferedDualInputHatch>`，
  仅 override 四处——`trySetMasterFromCoord`（主仓校验：全家族 = PH 直系 MK.I/II/III/配方表/Quad +
  PatternDualInputHatch 家族 + 本模组 MK.III/MK.IV）、`getTierForStructure`（委托主仓，对齐格雷 Slave）、
  `getDescription`/`newMetaEntity`。委托面（inventories 三态/watcher 转发/配方处理链/MUI2 GUI/
  WAILA/NBT/100t 重连）全部继承，**零新增每 tick 逻辑**（性能红线达标）。
- **绑定 UX**：PH 同款闪存链（空手持数据棒左击主仓 → 右击镜像）。
- **配方**（装配机，5s/16EUt）：编程样板输入总成 MK.I + 数据棒 + 虚拟电路(16) + 灰烬粉×2 + 萤石粉×2；
  基底 meta 用 `Config.metaTileEntityOffset + Registration.BufferedDualInputHatchOffset` 拼（默认 22032）。
- **ID 32112**：对实例 40+ jar 做字节码审计（'gregtech/' 引用类 + sipush 321xx，javap 复核），
  32112-32139 全段无注册/无引用（自家 32102-32111；OTH 配方引用段 32140-32184；MessTech 32400）。
- **守卫**：`PhIntegration` 锚类扩为三个（Pattern/Buffered/Slave），PH 缺失时整体不注册（留跳过日志）。

## 修复：4.3.0 的从属机 mixin 从未进包（打包正本搞错）

- **现象链**：`src/main/resources/mixins.ae2_qof.json`（真正打包进 jar 的正本）在 4.3.0 漏了
  `ph.MixinPatternDualInputHatchMappingSlaveAccess` 条目——当时改的是仓库**根目录**的同名副本
  （不进包）。后果：样板剪贴板右键「库存映射从属机」时 accessor 强转 ClassCastException
  ⇒ 玩家被踢（与 4.3.0-fix1 修的 GUI 工厂问题同症状叠加）。
- **修复**：正本补上条目（根目录副本与正本同步为同一内容）；`PatternHostAdapter.resolveHost`
  加防御——bind 失败按「不受支持」降级 + WARN 留痕，不再让 mixin 缺失变成踢人。
- 顺带：`mcmod.info` 版本号自 4.2.0-fix1 起一直滞后，本版与 gradle.properties 一并对齐 4.4.0。

## 待实测（未验证）

- 绑定链：左击 MK.I 写棒 → 右击镜像绑定成功；两台机器共用一台总成各跑不同配方、物料隔离不串；
- 主仓增删样板/改缓冲 → 接入机器配方重检；镜像 GUI 缓冲顺序三态独立生效；
- 主仓被拆/区块卸载重载/NBT 恢复自动重连；格雷系闪存被拒（提示同 PH）；
- MK.III/MK.IV 作主仓可用；PH 未装时启动无注册、日志出现跳过行；
- 未绑定镜像放输入仓位不识别 / 输入总线位识别（GT 消费条件不对称，属预期）；
- 装配机配方产出与 NEI 可查；创造页仅 ae2qof 页出现（若 PH 页也出现会有 WARN 可查）；
- 剪贴板右键「库存映射从属机」不再踢人（本次 mixin 正本修复的回归验证）。

---

# 4.3.0-fix5 —— 修「自适应仓 WAILA 悬浮提示显示旧档/旧余额」（2026-10-25）

## 根因

WAILA 的正确架构：**服务端** `getWailaNBTData` 把动态值写进同步 tag（每次请求约 250ms）→
**客户端** `getWailaBody` 读 `accessor.getNBTData()`（GT 基类即此模式）。四个仓只重写了客户端
`getWailaBody` 且读**本地 helper 字段** —— GT 的 MTE 没有 TE 描述包，客户端字段只在区块(重)加载
时从 NBT 恢复一次 ⇒ 悬浮提示的档位/安培/电网余额永远是旧值（改档不刷新、余额不动、
>9.22E 时因 BigInteger 不进 NBT 而显示 0）。

## 修复

- `AdaptiveHatchHelper` 新增共享 WAILA 通道：`writeWailaNBT`（服务端写实时档/安培/余额，
  余额超 long 时附精确十进制串）+ `appendWailaBody`（客户端渲染 V/A、Grid、绑定行）+
  共享 `formatEU/formatEUExact`；
- 四个仓（能源/动力/激光源/激光靶）各自重写 `getWailaNBTData` 写 tag、`getWailaBody` 改为委托
  共享渲染（读 tag），并清理各自已死的 `formatGridEUForWaila/formatEUBigInteger`。

## 待实测（未验证）

- 对着仓看悬浮提示：改档后 ~0.25s 内档位/安培刷新；电网余额实时变化；绑定状态正确；
- 电网 >9.22E 时 Grid 行显示精确值（如 15.80E）而不是 0/9.22E 停住。

---

# 4.3.0-fix4 —— 修「双仓升压有时不生效」（2026-10-25）

## 机制（字节码取证）

GT5u 多方块：配方可用电压 = 各能源仓电压**平均**（`getAverageInputVoltage`→`ProcessingLogic`）；
允许最大电压 = 各仓电压**之和**（`getMaxInputVoltage`）。GT 电压每档翻倍 ⇒ 双仓玩法成立的前提是
**两块仓的档位在同一时刻完全一致**——任何一块在判定瞬间档位偏低，升压就失效。

## 四个失效窗口与处置

| 窗口 | 场景 | 处置 |
|---|---|---|
| ① 终端不在已加载区块 | 机器+仓的区块加载了、放终端的区块没加载 ⇒ 网络重建档位表全 0，仓一注册就被打到 ULV（自身存档档位也被覆盖） | **已修**：`AdaptiveNetwork.addHelper` 在档位表为空且仓存档有档时，**用仓的存档档位回填网络**；终端随后加载时其持久化配置仍为权威 |
| ② 改档后几秒 | 推送/拉取相位差 | **核实无需改码**：终端改档走 `applySettings→updateAllHelpers`，同 tick 同步写全部仓；仓的 4t 拉取读的是同一张共享表，不存在读到中间态 |
| ③ 运行期动了终端槽位 | 旧实现任一槽变化就把四格档位全部按槽内物品重算 ⇒ 玩家手改值被顺带弹回默认 | **已修**：`updateParamsFromSlots` 改为**只重算发生变化的槽位**，未变化的保留现值；总档位在重算后按整表取最大 |
| ④ 混插异档仓 | 同机混插普通能源仓/异网络自适应仓 ⇒ GT 按平均/最低识别 | **已加提示**：终端设置页新增灰字说明（中英），明示"同机全部能源仓须同档" |

## 待实测（未验证）

- 双仓升压：重启后**不去终端附近**（终端区块不加载）直接看机器电压/超频档是否保持；
- 在终端槽位放/取物品后，其它类型的手改档位不再回弹；
- 终端设置页显示三行混插提示。

---

# 4.3.0-fix3 —— 修「自适应能源仓系列：每次重启/更新模组后机器电压识别错乱」（2026-10-25）

## 根因（已完整取证，见上一轮根查报告）

1. **主因：冷启动配置回弹**。终端每 20 tick 跑 `updateParamsFromSlots`，防覆盖保护是
   "槽位签名没变就跳过"，但对照数组 `lastSlotSignature` **不持久化、冷启动全 null** ⇒
   重启后第一次巡检必判"槽位变了"⇒ 玩家在终端配置的档位/安培被整体回弹
   （自家能源/动力仓→LV 1A、激光仓→LuV，槽空/不足 64→ULV），并 `applySettings`
   推给全网；各仓 `maxEUInput()=V[tier]` 随之回弹，机器按 `getInputVoltage()` 读到
   回弹后的电压 —— 表现为"电压识别有问题"。
2. **次因：启动空窗**。`registerTerminal→setTerminal` 只同步 voltageTier/autoReconnect，
   网络的 `hatchTiers[]`（纯内存，重启即 0）只在玩家操作时才被 `applySettings` 推送 ⇒
   重启后到玩家首次操作前，网络档位恒为 0，各仓被拉到 ULV。

## 修复（AdaptiveNetTerminal，两处）

1. `loadNBTData` 末尾**预热槽位签名**：把 `lastSlotSignature` 对齐到当前实际槽内容，
   第一次巡检即走"未变化"早退 —— NBT 恢复的档位/安培不再被回弹覆盖；
2. `onFirstTick` 注册终端后**立即 `applySettings()`**：把 NBT 恢复的 hatchTiers/hatchAmps
   推给网络，消除启动空窗。

## 已知口径（不属缺陷，使用注意）

- GT5u 多方块的电压语义：所有能源仓 `getInputTier()` 必须一致，否则监控显示按 ULV；
  配方电压=各仓平均。**同一台机器混挂"自适应仓+普通能源仓"或两块绑不同网络/频率的
  自适应仓**时，机器会按上述语义识别（显示 ULV/平均电压）——同机请保持全部自适应仓
  且同一网络。
- 存档里已被旧版回弹过的值（`ae2qolHT`）按现状保留，需在终端 GUI **重新设置一次**
  档位/安培，此后重启不再丢。

## 待实测（未验证）

- 终端配好 UMV/16A 之类的档位 → 完全重启游戏/服务器 → 仓的 WAILA 与机器面板应保持
  该档，不再回弹 LV/ULV；机器配方超频档正常。

---

# 4.3.0-fix2 —— 修「每次更新模组，库存检测覆盖板的流体标记变成另一个流体」（2026-10-25）

## 现象（用户实测）

每次更新 ae2qof（或整合包内模组列表变动）后，库存检测覆盖板内部标记的流体会被替换成
**另一个流体**。用户建议参考 AE2 原版发信器的标记方式。

## 取证（javap AE2 rv3-beta-1083 实证）

- **AE2 原版方案就是按名字**：`AEFluidStack.writeToNBT` 写的是 `FluidName`（fluid.getName()
  字符串）+ Cnt/Req/Craft；读回走 `FluidStack.loadFluidStackFromNBT`（按 FluidName 反查）。
  发信器的标记即此链路 —— 跨版本/模组增删稳定。
- 我们的存档**一直有一份按名字存的 Target 标签**（`Platform.writeStackNBT` 泛型路径 =
  `writeToNBTGeneric` = `StackType` 判别 + 委托 `writeToNBT`，流体侧即 FluidName）。
- 病根：`readFromNbt` 的"**phantom 存在时一律以重建结果为准**"。phantom（GT 流体显示物品，
  `ItemFluidDisplay`）的 damage = **动态流体 ID**（按模组加载顺序分配）；非 GT 材料的流体
  没有 `mFluidMaterialName` NBT（3.35.0-fix9 只救了 GT 材料流体）⇒ 重建走到
  `FluidRegistry.getFluid(damage)` 数字 ID 兜底 ⇒ 流体 ID 一重排，标记就变成"该 ID 现在
  对应的另一个流体"——稳定名字存了却不用，被不稳定的数字覆盖。

## 修复（对齐 AE2 发信器：名字优先）

`StockMonitorCoverData.readSlot`（新槽位读取入口，新旧存档格式统一走它）解析顺序：

1. **`TargetFluid`（新键）**：流体注册名，saveToNbt 对流体目标额外写入（仅新增键，存档兼容）；
2. **`Target`（既有键）**：AE2 Platform 格式，流体侧本就按 FluidName 字符串存；
   **这同时是旧档自愈通道**——即使此前已被换错，存档里的名字仍是当年正确的那个，加载即还原；
3. 兜底：按 phantom 重建（最老存档 / Target 缺失；数字 ID 兜底仍是最后手段）。

目标确定后若 phantom 重建出**不同的流体**（= 漂移证据），用
`GTUtility.getFluidDisplayStack` 重建 phantom 显示物品，GUI 图标与后续存档一并归位。
旧单槽格式键名（PhantomItem / MonitorTarget）由 readSlot 一并兼容。

## 待实测（未验证）

- 复现路径回归：标记一个**非 GT 材料**流体（如其它模组流体）→ 增删任一模组使流体 ID 重排
  → 重进世界，覆盖板应仍监测原流体（含已被换错的老存档，加载即自愈）；
- 物品目标监测不受影响；GUI phantom 图标在自愈后显示正确流体。

---

# 4.3.0-fix1 —— 修「复制/粘贴/剪切把玩家踢下线」（2026-10-25）

## 现象（用户实测）

4.3.0 里复制、粘贴、剪切都会把玩家**强制退出服务器**，服务器本身不崩。

## 根因

MUI2 的 `OpenGuiPacket` 在**客户端**按工厂名走 `GuiManager.getFactory(name)` 查客户端自己的
注册表。4.3.0 的 GUI 工厂只在服务端 `open()` 时懒构造、从未注册，更没注册到客户端 ⇒
服务端发开屏包 → 客户端查不到工厂 → 包处理抛异常 → 踢下线。

触发路径与"三个操作都踢"完全吻合：玩家沿 3.24.0 的旧习惯**右键空中切模式**来切换
复制/粘贴/剪切，而新版右键空中改为**打开 GUI**——每次切模式都发一个必然踢人的开屏包。

## 修复

`PatternClipboardGui.init()`：构造工厂并 `GuiManager.registerFactory`（双端），在
`PhIntegration.register()`（CommonProxy.init，客户端/服务端都会走到、PH 守卫之后）调用；
`open()` 复用已注册实例。

## 待实测（未验证）

- 右键空中开 GUI 不再踢人，GUI 内可正常选模式/翻页/清空；
- 复制 / 覆盖粘贴（含二次确认）/ 剪切 / 追加粘贴在 MK.III/MK.IV 与 PH 家族机器上的完整流程。

---

# 4.3.0 —— 样板剪贴板重做：管理 GUI + 全家族适配 + 破坏操作二次确认（2026-10-25）

## 彻查结论（旧版 3.24.0 的问题清单）

1. **只认自家机器**：`resolveOurMachine` 用 instanceof 白名单只接受 MK.III/MK.IV，对 PH 自带的总成
   （原版 36 槽 / MK.II / 仅物品变体）、超级样板总成（`SuperPatternDualInputHatch`）、库存映射从属机
   （`PatternDualInputHatchInventoryMappingSlave`）一律报「不是本模组的样板总成」。
2. **没有 UI**：模式靠右键空中循环切换（复制→粘贴→剪切），剪贴板内容只有聊天栏一行字，
   看不到具体样板与倍率，也无法选择粘贴策略。
3. **操作逻辑的破坏性**：粘贴=静默整体覆盖目标已有样板（无确认）；360→144 截断只在事后提示；
   模式存在每个物品各自的 NBT 里，多块剪贴板模式不一致易误操作。

## PH 样板总成家族盘点（javap libs/programmablehatches-0.2.0p31 实证）

- **主流支系**（共享 `pattern[]/multiplier[]/patternItemCache[]/patternDetailCache[]` 字段与
  `onPatternChange()`）：`PatternDualInputHatch`（PH 原版/MK.II/仅物品三种注册实例）、
  `SuperPatternDualInputHatch`（继承，`setPattern` 写的就是父类 `pattern[]`）、本模组 MK.III/MK.IV。
- **从属支系**（独立类，同名字段，自己的 `onPatternChange()`）：`PatternDualInputHatchInventoryMappingSlave`。
- `PatternHousing` 无样板数组（纯外壳），不适用。

## 新设计

- **右键空中 = 打开管理 GUI**（MUI2 `ItemStackGuiFactory`，服务端权威，专用服可用）：四个模式按钮
  （复制/覆盖粘贴/剪切/追加粘贴，选中高亮）、剪贴板概要、9 行/页的样板预览（槽位号+名称+倍率，可翻页）、
  清空按钮、随模式变化的说明文字。
- **右键机器 = 快捷执行当前模式**（保留老肌肉记忆）；右键非样板总成不再拦截原版交互。
- **破坏性操作二次确认**：覆盖粘贴遇目标非空或需截断时，先黄字告知将清除/丢弃几张，
  10 秒内对**同一台机器**再右键一次才执行。
- **追加粘贴**（新模式 3）：按槽位号只填目标空槽，绝不覆盖已有样板，适合合并搬家。
- **适配层 `PatternHostAdapter`**：`DUAL_INPUT`（instanceof 基类，全覆盖主流支系）+
  `MAPPING_SLAVE`（新 accessor mixin）两个适配器，写入统一收尾（清缓存→onPatternChange→
  refresh→markDirty→区块跟踪者 TE 同步）。老 mixin 只用于主流支系，语义不变。
- 存档兼容：物品模式 NBT 旧值 0/1/2 含义不变（追加=新增 3）；剪贴板 NBT 键名沿用 3.24.0。

## 待实测（未验证）

- 各家族机器上复制/剪切/覆盖（含二次确认）/追加的实际效果与样板窗即时刷新；
- GUI 预览翻页、模式切换持久到物品、清空按钮；
- 旧存档里已复制的剪贴板数据可继续粘贴。

---

# 4.2.0-fix2 —— 服务器性能：库存监控盖板/任务检测器节流 + 批量读取（2026-10-25）

## 背景（spark 9M1qle327X，2026-10-24，TPS 14.25）

- `StockMonitorCover.doCoverThings` 占全服 **7.82%**：每 10 tick、每槽位（最多 9）各调一次
  `AeStockReader.readStock`。每次调用 = `NetworkMonitor.getStorageList`（网络有变化时**全网络
  重扫**，含无限存储元件/存储总线/样板缓存，7.17%）+ 返回的 `NetworkItemList.findPrecise`
  每次又 `buildFinalItemList()` 把整张表**重新物化**（1.97%）。9 槽 = 最多 18 次全网络遍历。
- `TileQuestDetector.onQuestDetectTick` 占 **3.01%**：每 20 tick 全表快照 + `findFuzzy` 收集
  （每轮 new 两个大集合）+ BQ `retrieveItems` 匹配。
- 附带：`CoverRegistry.upsert` 每个盖板 tick 无条件 `markDirty` + 重建摘要（displayName
  解析 / ItemStack 拷贝）；`CoverRegistry.get` 每次调用重扫 legacy 迁移数据。

## 改动

1. **AeStockReader 批量读取**：新增 `readStocks(grid, targets, results)` —— 物品表一次
   `buildFinalItemList` 物化后全部槽位退化为哈希查找；流体表单次遍历同时匹配所有目标。
   旧单目标 `readStock` 保留（内部走批量实现）。
2. **StockMonitorCover 节流**：真正读网络的间隔默认 **20t**（`stock_monitor_read_interval`，
   5~1200 可配，settings.json 热加载），盖板 NBT 新增 `ReadInterval`（>0 时按盖板自身值，
   仅新增键，存档兼容；GUI 主面板新增"刷新间隔"输入框）。其余 tick 直接用缓存判定。
3. **GUI 打开提频**：GUI 的 MUI sync supplier 打开期间每 tick 被服务端求值，回调
   `noteGuiPoll()` 即可零开销检测"有人在看"⇒ 读取间隔压到 `stock_monitor_gui_interval`
   （默认 5t）；关闭后自动回落。盖板最小 tick 率 10→5 以便 5t 可达。GUI 库存数字改由
   MUI 同步值驱动（打开时实时刷新，比旧的"仅打开瞬间同步一次"更好）。
4. **TileQuestDetector 节流**：检测间隔改 `quest_detect_interval`（默认 **80t**，20~1200 可配）；
   取模对齐让同网络多检测器共享 AE2 存储列表重建。
5. **QuestDetectLogic 集合复用**：每轮 `available` 列表（上限 2048 项）与去重集挂到玩家缓存
   对象上 clear 复用，不再每轮重建。
6. **CoverRegistry**：`upsert` 只在摘要真正变化时 `markDirty`（displayName/ItemStack 拷贝
   只在签名变化时重建）；legacy 迁移每维度成功一次后不再重扫。

## 行为口径

- 库存数值与任务检测**数值本身不变**，可见反馈最多延迟一个刷新周期（默认 1s / 4s，可配）；
- 盖板 NBT 仅新增 `ReadInterval` 键，不改任何已有键含义；公开 API 无变化；
- 未订阅每 tick 注册/反注册的监听器（无监听器生命周期风险，缓存为纯时间节流）。

## 待实测（未验证）

- 单机开档：ME 网络 + 盖板 + 任务检测器，数据显示正确、间隔按配置生效、GUI 打开时刷新更快；
- spark 对比：`doCoverThings` ~7.8% → <1%，`onQuestDetectTick` ~3.0% → <1%。

---

# 4.2.0-fix1 —— NEI 流体角标：改用 NEI 官方识别入口 + 可判定诊断（2026-10-21）

## 现象（用户报 A）

GT 配方页上的**流体格完全没有角标**（物品格正常）。历史口径是"支持流体"（3.0.1 起），
所以要么识别层断了，要么数据层没数据——两者现象完全一样。

## 取证

- GT 流体格是 `GTNEIDefaultHandler$FixedPositionedStack`，它的 `draw()` 里用
  `codechicken.nei.recipe.StackInfo.getFluid(this.item)` 自绘流体 ⇒ `stack.item` 非空，
  我们角标循环能走到 `getCount(item)`，不是被 `item == null` 挡掉。
- 旧识别的三条路径全是**硬编码**：GT 类名 `gregtech.common.items.ItemFluidDisplay` + NBT
  `mFluidMaterialName`、ae2fc `ItemFluidPacket` + NBT `FluidStack`、流体方块映射。
- NEI 2.8.155 把"流体怎么显示"收敛成 `StackInfo`（按 `IStackStringifyHandler` 分派，
  `isFluidDisplayItem` / `getFluid`）——这是旧版本没有的权威入口。
- 数据来源**只有一处**：`MixinGuiMEMonitorable` 在终端 `postUpdate` 里 `putFluid`。
  终端快照不带流体（类型过滤关闭 / 普通物品终端）时，`fluidCache` 恒为 0 条。

## 改动

1. `NetworkInventoryCache.getFluid` 优先走 `StackInfo.isFluidDisplayItem / getFluid`（版本无关）；
   新增加 `FluidContainerRegistry.isFilledContainer` 守卫，保住 3.1.2 的"桶/单元按物品计数"口径。
2. 角标跳过流体格时打一行**限频**日志（15 秒最多一条）：
   `[AE2QoL] NEI fluid badge miss: item=<名> fluidCacheSize=<N>`。
   这行的作用是把"识别失败"和"缓存没数据"分开——两者在画面上都是"什么都没有"。

## 待实测（未验证）

- 有角标且无 miss 日志 ⇒ 识别层修好。
- 有 miss 日志且 `fluidCacheSize=0` ⇒ 数据层问题，需要下一步做"按需向服务端查询流体"（动网络包）。
- 有 miss 日志且 `fluidCacheSize>0` ⇒ 流体键不匹配，按日志里的名字对键。

---

# 4.2.0 —— GTNH 2.9.0-RC-2 全量兼容（2026-10-21）

> 用户拍板：本次按 **4.2.0** 发布（不是 `-fixN`），因为「换整合包基线」被视作一次功能性发布；
> 编译器、依赖表、README 依赖表一并换到 RC-2 实机版本。

## 背景：整合包从 beta-3 换到 RC-2

| 依赖 | beta-3（旧基线） | **RC-2（新基线）** | 变化 |
|---|---|---|---|
| GregTech | 5.09.54.133 | **5.09.54.205** | 新增 JOML 数学库依赖 |
| AE2 Unofficial | rv3-beta-1050 | **rv3-beta-1083** | `addRenamedEntry` 多一个 ItemStack 参数；接口终端新增「样板供应器」标志 |
| AE2FC | 1.5.106 | **1.5.113** | — |
| ModularUI2 | 2.3.88 | **2.3.92** | — |
| NEI | 2.8.130 | **2.8.155** | `NEIRecipeWidget` 被 `codechicken.nei.recipe.widget.RecipeWidget` 取代 |
| ProgrammableHatches | 0.2.0p24 | **0.2.0p31** | 样板窗方法签名变化、shift 槽位排序变化 |
| StructureLib / GuideNH / GTNL / ServerUtilities | 1.4.42 / 1.3.29 / 0.2.7-dev-290 / 2.4.9 | **1.4.45 / 1.3.41 / 0.2.7-rc2 / 2.4.14** | — |

## 本次修的问题（按严重度）

### P0：MK.III / MK.IV 的样板窗退回原版 36 格

- **现象**：整合包更新后，MK.III（144 槽）/ MK.IV（360 槽）打开样板窗只显示 PH 原版的 4×9=36 格，
  等于「样板数量变回去了」；方块本体与存档里的槽位其实仍是 144/360（启动日志有
  `样板槽=144/360` 为证），坏的是**窗口**。
- **根因（字节码证据）**：PH 0.2.0p31 把 `createPatternWindow2` 的签名从
  `(PanelSyncManager)` 改成 `(PanelSyncManager, IPanelHandler)`。我们两个子类重写的是旧签名，
  **不再构成重写**（编译期只报 `method does not override or implement a method from a supertype`，
  若去掉 `@Override` 就会完全静默），于是 PH 父类那套原版窗被调用。
- **修法**：两个子类改重写新签名；同时跟齐 PH p31 的三处行为变化：
  1. 槽位过滤器加 `panelHandler.isPanelOpen()`（关窗后 shift 进来的样板会掉进看不见的槽）；
  2. `registerSlotGroup("pattern_inv", 9, ProghatchesUtil.POPUP_SLOT_SHIFT_PRIORITY)`
     （原 `-1` 会让 shift 排序落在错误的槽组）；
  3. 补 `ProghatchesUtil.sortShiftTargetsOfPopup(syncManager)`（MUI2 晚注册槽位排序 bug 的规避）。
- **验证**：`javap` 产物确认 `MTEPatternCraftingBufferMKIII/MKIV.createPatternWindow2` 已是新描述符。

### P1：库存统计终端（合并终端）的两个静默退化

- **`PacketInterfaceTerminalUpdate.addRenamedEntry` 第 4 参**：AE2 1083 新增 `ItemStack`（接口展示代表物，
  原版传 `machine.getDisplayRep()`）。不补则编译失败；补了之后「接口改名」才会连图标一起刷新。
- **`setIsCraftingPatternProvider`**：AE2 1083 新增该标志与配套的「只看样板供应器」过滤器。
  我们这份 fork 不发送该标志 ⇒ 用户一旦开启该过滤器，列表恒空（看起来像终端坏了）。已补发。

### P1：依赖/编译基线

- AE2 1083、AE2FC 1.5.113 在 GTNH Maven 上取不到（Cloudflare 525），改为
  「实例 jar → `libs/` → `rfg.deobf()`」，既与实机同字节码，又保证编译期拿到 MCP 名。
- 文件依赖没有 POM 传递依赖，显式补 `GTNHLib 0.11.52`、`waila 1.19.34`、`org.joml:joml:1.10.8`、
  `it.unimi.dsi:fastutil:8.5.18`；Maven 依赖加 `transitive = false`（新版 POM 会拖 GTNHExtLib/lwjgl3ify，离线缓存没有）。

### P2：NEI 配方页叠加层（此前已改，本次确认生效）

- `MixinNEIRecipeWidget` 目标从 `codechicken.nei.recipe.NEIRecipeWidget` 改为
  `codechicken.nei.recipe.widget.RecipeWidget`，`handlerRef` 字段改为 `getRecipeHandlerRef()`。
- 运行日志已见 `Mixing nei.MixinNEIRecipeWidget ... into codechicken.nei.recipe.widget.RecipeWidget`，
  注入点 `draw(II)V` 命中。

## 待实测（未验证，不算通过）

1. MK.III 打开样板窗应显示 9 列、可见 9 行、可滚动到 144 格；MK.IV 同样可见 9 行、可滚动到 360 格。
2. 两窗的「样板 / 单独倍率 / 批量倍率 + 退货」三页仍可用；关窗后从背包 shift 点样板**不应**消失。
3. 库存统计终端：接口改名后图标随之刷新；开「只看样板供应器」过滤器能看到样板供应器接口。
4. 其余功能（NEI 上传、无限元件、自适应电网、万能维护仓、库存监控覆盖板、通配样板、产线管理器）
   仅在「编译 + Mixin 应用」层面确认，需进游戏逐项过一遍。

## 回退

- `git revert <本次提交>`；或把实例 mods 里的 JAR 换回 `4.1.0-fix8`（RC-2 上该版本 MK.III/IV 窗是坏的）。
- 依赖回退需同时回退 `dependencies.gradle` 与 `libs/` 新拷入的 5 个 jar。

---

# 版本号规则与「旧号 ↔ 新号」对照表（2026-09-27 起）

**规则（用户定）**：只有**新增功能**才升 **0.1** 个小版本；之后**所有修 bug 的发布一律挂 `-fixN`**，
不再持续升小版本号。

**基准**：`3.20.0` 就是"第一次增加通配样板（编程样板输入总成 MK.III）"的那次功能发布；
**从它之后的每一次发布都算 fix**，序号按真实发布顺序（数据取自本仓提交历史）编排。
**当前版本 = `4.1.0-fix1`**（实践口径：真加功能升 0.1（`3.31.0 → 3.32.0`）；修 bug 用 `-fixN` 叠加在同一基线上）。

| 旧号 | 新号 | 旧号 | 新号 |
|---|---|---|---|
| 3.20.1 | 3.20.0-fix1 | 3.26.0 | 3.20.0-fix23 |
| 3.20.2 | 3.20.0-fix2 | 3.27.0 | 3.20.0-fix24 |
| 3.20.3 | 3.20.0-fix3 | 3.28.0 | 3.20.0-fix25 |
| 3.20.4 | 3.20.0-fix4 | 3.29.0 | 3.20.0-fix26 |
| 3.21.0 | 3.20.0-fix5 | 3.30.0 | 3.20.0-fix27 |
| 3.21.1 | 3.20.0-fix6 | 3.31.0 | 3.20.0-fix28 |
| 3.21.2 | 3.20.0-fix7 | 3.32.0 | 3.20.0-fix29 |
| 3.21.3 | 3.20.0-fix8 | 3.33.0 | 3.20.0-fix30 |
| 3.21.4 | 3.20.0-fix9 | 3.34.0 | 3.20.0-fix31 |
| 3.22.0 | 3.20.0-fix10 | 3.35.0 | 3.20.0-fix32 |
| 3.23.0 | 3.20.0-fix11 | 3.36.0 | 3.20.0-fix33 |
| 3.23.1 | 3.20.0-fix12 | 3.37.0 | 3.20.0-fix34 |
| 3.23.2 | 3.20.0-fix13 | 3.38.0 | 3.20.0-fix35 |
| 3.23.3 | 3.20.0-fix14 | 3.39.0-diag | 3.20.0-fix36 |
| 3.23.4 | 3.20.0-fix15 | 3.40.0 | 3.20.0-fix37 |
| 3.23.5 | 3.20.0-fix16 | 3.41.0 | 3.20.0-fix38 |
| 3.24.0 | 3.20.0-fix17 | 3.42.0-diag | 3.20.0-fix39 |
| 3.25.0 | 3.20.0-fix18 | 3.43.0 | 3.20.0-fix40 |
| 3.25.1 | 3.20.0-fix19 | 4.0.0 | 3.20.0-fix41 |
| 3.25.2 | 3.20.0-fix20 | 4.1.0 | 3.20.0-fix42 |
| 3.25.3 | 3.20.0-fix21 | | |
| 3.25.4 | 3.20.0-fix22 | | |

> 注：`3.20.0` 本身（基准）与更早的 `3.19.0-fixNN` **不改**；本表与全文的替换只涉及上表左列这些号。

## 工作区决策记录 2026-10-16 (133) - **4.1.0（第二轮）：暂停改**真停机** + 线设置面板 + 步骤行高亮/传送 + wiki 原始 JSON 解析**

- **真暂停（用户 2026-10-16 拍板，取代 §七软暂停铁则）**：步骤/整线暂停 = 对绑定机器写 `BaseMetaTileEntity.disableWorking()`，恢复 = `enableWorking()`；采样轮对"已暂停步骤的复活机器"自愈重放停机位（循环内唯一写、只在确被暂停时执行）；解绑/删线一律恢复可工作。设计文档 §七 已同步改写。
- **线设置面板**：产线行尾【设置】→ 重命名（C2S StringSync）/ 暂停整线 / 删除整线（3 秒内二次点击确认，O4）。
- **步骤行高亮/传送**：有绑定机器的行新增两键，复用 `StockMonitorActionPacket`（会话+AE BUILD 服务端校验）。
- **wiki 原始 JSON**：导入器新增 `recipeQuery[].{name,type,input,output,branch,hierarchy}` 原始格式分支（直接吃 huijiwiki 原文，含逗号分隔串与"名字 数量"记号）；`start[]`/`env[]` 记入起点记账步骤；未解析名称逐条报错（专用服中文名受限，单人可解析）。
- 产物：`AE2-QoL-4.1.0.jar` SHA256 `5ce7509f7a5bd676f3e3aa48611566c3cb66eaf7e7593040d3c1db30f8d27d8e`（spotless 后）。
- 仍未做：NEI 配方捕获按钮（需 NEI 2.8 配方内省 API 的独立取证轮）。



## 工作区决策记录 2026-10-16 (132) - **4.1.0：产线管理器第 1 期（终端第三页 + Δ 采样 + 绑定 + wiki JSON 导入）**

### 一、需求与拍板
用户四点原始需求（自动检测团队已加载机器的工作情况 / 每步产物 / 停机记上次产物 / 在产排前）→ 设计文档 `docs/PRODUCTION_LINE_MANAGER_DESIGN.md` 评审至 v6（A1–A7 技术缺口 + O1–O8 产品决策全部拍板，详见文档 §十一）。第一期锚点 = **4.1.0**（用户 2026-10-16 定），第二期 4.2.0。

### 二、实现清单（9 新文件 + 6 处接线）
- `proline/{ItemRow, MachineRef, ProductionStep, ProductionLine, ProLineData}.java`：数据模型（**stepId 稳定键 A1**、`line.networkId+终端锚点 O2`、BigInteger 累计、schemaVersion B2、WorldSavedData 落盘）；
- `proline/ProLineGate.java`：ServerUtilities 接入（compileOnly jar 锁 2.4.9 + modid `serverutilities`/关键类双判据 + 三态日志，O1/坑 #18#19）；
- `proline/ProLineManager.java`：控制面（建/删线、步骤增删移、软暂停、绑定/解绑互斥、团队上限 16、活跃产线 FIFO）；
- `proline/ProLineSampler.java`：10s Δ 采样（活跃线一次全表快照按键匹配 A3；`mMaxProgresstime` 只读；连败退避 5 分钟 B6）；
- `proline/ProLineSummary.java`：总输入/总输出口径 + 累计/平均(BigInteger) + KMG 简写；
- `proline/ProLineImporter.java`：huijiwiki RecipeCalculator JSON 解析（key 化条目；未解析项逐条报错不静默 A5）；
- `proline/ItemProductionLineCard.java`：产线绑定卡（stepId 写卡 + §5.2 四条校验）；
- `proline/gui/ProLinePage.java`：终端第三页（产线列表/步骤行+徽标/汇总行/步骤小面板/候选点选绑定 50ms 预算 B5/导入面板 ≤28KB O8）——名称与图标全部**客户端解析**（A2，专用服英文链路规避，fix31 范式）；
- 接线：`StockMonitorTerminalGui`（第三页签）、`StockMonitorTerminal`（页夹取 0..2）、`CommonProxy`（注册卡+采样器）、`dependencies.gradle`（SU compileOnly）、lang 中英各 +22 条。

### 三、实现效果（玩家视角）
库存统计终端新增**「产线」页签**：新建产线（自动锁定创建时终端的 AE 网络口径）→ wiki 粘贴导入或手工建步骤 → 步骤行实时显示 `在产/绑定台数、状态徽标（在产/部分/空闲/已暂停/失效）、主产物每周期量` → 点选候选机器绑定（或绑定卡 Shift+右键兜底）→ 底部汇总行显示每外购物料的**累计（跨重启持久）与 ≈速率/小时**（10s 一拍，Δ存量口径）→ 软暂停只改状态位、绝不触碰 GT 机器。

### 四、已知偏差与限制（诚实清单）
1. 汇总口径 v1 不分 branch（branch chips 只过滤视图）——与 §6.2 的偏差已登记，4.2.0 补；
2. wiki 导入单段 ≤28KB（分块上传留 4.2.0；超限明确拒绝）；wiki 中文名在**专用服**可能解析为"未注册"（服务端语言表英文），单人无此问题；
3. NEI 配方界面捕获按钮未实现（下一刀，任务表 #3 余项）；重命名/删除整线的子面板入口未挂（数据模型与 Manager API 已就绪）；
4. 累计计数器不随口径重置（A4 明示取舍）；采样网络口径 = 创建时刻锚定的那台终端（终端被拆 → 该线显示"口径失效"）。

### 五、构建与产物
`BUILD SUCCESSFUL`（离线，spotlessApply 后复建）；`build/libs/AE2-QoL-4.1.0.jar`（SHA256 `01a02efcdd087a97fc0c79dc59f558dc2c2bad7fb7af76b38d687ee0ff24ff7f`）；包内 proline 15 类核对在案；版本三处同步（gradle.properties / mcmod.info ×2）。已本地提交 `0b3a19d`（未推送、未部署）。

### 六、待用户实测（部署后）
① 终端第三页能开、三页切换记忆正常；② 新建产线 + wiki 粘贴导入一条真实产线；③ 步骤行徽标与"在产/总数"随机器启停变化（≤10s 延迟）；④ 候选面板点选绑定/解绑、跨产线互斥提示；⑤ 汇总累计重进存档不丢、速率随时间增长；⑥ 未装 ServerUtilities 的环境整页禁用 + 三态日志；⑦ 绑定卡写卡→Shift+右键绑定/团队外拒绝。

### 七、下一步
NEI 配方捕获按钮（任务 #3 余项）→ 重命名/删线子面板 → 部署实测（需用户同意）→ 推送前 `spotlessApply`。


## 工作区决策记录 2026-10-16 (131) - **3.35.0-fix23：监控页统计全 BigInteger 精确化——超 9.2E 不再截断（用户实测回归）**

### 一、现象（用户实测）
电网监控页统计超 9.2E 后被"截断"——fix11 的**饱和口径**把总量/窗口封顶在 9.22E，且变化/预测行的数据源
更早一步失真：`getGridEULong` 把电网钳到 9.22E ⇒ 两个历史快照相减恒 0（变化行 = "↑ 0.00 EU"）。

### 二、根因链（三处叠加）
1. fix11 饱和：`totalInput/totalOutput/窗口和` 封顶不绕回但仍封顶；
2. 统计数据源 `tickStats(getGridEULong(owner))`——**钳制值**进统计域；
3. 显示格式化行内还有 long 运算（平均速率/预测分除）。

### 三、本轮改动（用户拍板：全 BigInteger 精确化）
1. `GridEnergyStats` **核心 BigInteger 化**：总量/100-tick 窗口和/lastEU/1h-10m 历史快照全 BigInteger；
   `tick(BigInteger)`；精度不再退化。`saturatedAdd` 与全部 long 版 getter 退役（剩余调用者已穷举为空）。
2. `AdaptiveNetwork.tickStats(BigInteger)`；调用源 = `getGridEUBigInteger(owner)`（fix3 的精确电网，`wGE` 总览行同源）——
   **刻意保留 long 域的调用**（补电算术 `AdaptiveNetHatch/LaserHatch`、仓 WAILA、`wGE` 兜底）原样不动（它们是 3.33-fix3 定义的口径）。
3. 7 个统计 sync（wTI/wTO/wII/wIO/wC1/wCM/wAO）改 **`StringSyncValue` 承载十进制串**（BigInteger 无原生 sync 类型）；
   客户端 `biFromString` 解析 → **displayMode 感知格式化**（`formatEUBig`：常规千分位/科学 e 记法/KMG——
   三种显示模式切换按钮继续有效）；安培档名对超 long 值封顶取量级（`capToLong`）。
4. **预测行**分子分母都 BigInteger（`gridEU/avgOut` 的 divideAndRemainder + 进位取整），>100 年阈值 BigInteger 比较——
   旧链在超限电网下恒"∞"。
5. **存档兼容**：新十进制键 `gridTotalInX/OutX、gridEU10mX/1hX`（精确），**旧 long 键继续写**（钳制值，旧版本模组读新档不崩），
   读档优先新键、缺失回退旧键（非法串 WARN + 回退，不许静默）。

### 四、验证
- 构建：BUILD SUCCESSFUL（EXIT=0）+ **spotlessApply 后 spotlessCheck 本地绿**（fix22 的 CI 教训落实）。
- 待游戏实测（用户执行）：① 电网 >9.2E 下：变化 1h/10m 显示真实数值（不再恒 0）、预测恢复合理、瞬时速率正确（核心验收）；
  ② 总能量行不变（本来就是精确的）；③ 三种显示模式切换都作用于这些行；④ 读旧档打开监控页不出错（兼容路径）。

---

## 工作区决策记录 2026-10-16 (130) - **3.35.0-fix22：空 catch 批量清理——高风险 3 处补 WARN + 余量口径登记（P2-17 收口）**

### 一、现象（复盘实测 204 处，比审计快照的 183 多）
`catch(...){}` 形态的空 catch 全仓 **204 处**（202 处在 ae2_qof 包 + 2 处在无限元件），其中 `Throwable` 形 161 处
——绝大多数是本项目刻意的**防御边界**（包 UI/网络"尽力而为"操作）。按"try 块含存储写操作"筛出**高风险子集仅 3 处**：
1. `CoverRegistry.migrateFromLegacy`（覆盖板 legacy 迁移合并整块吞掉——**老存档升级丢数据不可见**，真问题）；
2. `SmartDoublingTogglePacket` 的 `te.markDirty()`（开关状态落盘标志，近乎不可能抛，MC 周期保存兜底）；
3. `StockMonitorTerminal.setUiPage` 的 `base.markDirty()`（翻页状态落盘标志，同上）。

### 二、本轮改动（用户拍板：按方案修）
1. 上述 3 处空 catch **升级为带原因的 WARN**（低频路径，无需限频；CoverRegistry 保留原始异常便于定位）；
2. 其余 ~201 处确认为防御边界，**登记口径不修改**（全量加日志 = 新刷屏源且 diff 巨大）；
   处理准则写进审查报告 P2 表后的"批处理记录"：**若未来某处进入存储写路径，按 fix22 形态补 WARN**；
3. 审查报告同时记录 P2 全批 12 项的修复/跳过状态与出口版本（fix10~fix22 + fix9 专项）。

### 三、验证
- 构建：BUILD SUCCESSFUL（EXIT=0），产物 `build/libs/AE2-QoL-3.35.0-fix22.jar`。
- 待游戏实测（用户执行）：老存档升级到本版时，若"覆盖板 legacy 迁移合并失败"发生，日志可见 WARN（此前无痕）；
  正常路径零变化。

---

## 工作区决策记录 2026-10-16 (129) - **3.35.0-fix21：元件数据文件管理命令——归档回收而非删除（P2-10）**

### 一、现象
拆掉/丢失的元件数据文件（`data/AEInfinityCell/<uuid>.dat`）**永久保留**——磁盘只涨不减，
且无任何管理面可以查看/清理它们。

### 二、为什么是"管理命令 + 归档"而不是自动 GC（设计取舍，证据在案）
精确判定"没有任何物品引用该 UUID"需要对**整个世界存档**做物品级扫描（全部区块 TE + 玩家数据 + 实体），
且元件可能躺在**未加载区块**里——不可行；误删即不可逆数据丢失。因此判定交给管理员：
命令提供全部证据（文件列表 + 内容摘要 + 最后修改时间），回收操作是**移动**而非删除，随时可恢复。

### 三、本轮改动（用户拍板：修）
1. `InfinityCellStorage` 新增管理面：
   - `listCellFiles()`（时间倒序列出全部 .dat；无法解析为 UUID 的文件计数 WARN——不许静默）；
   - `isDirtyCell(id)`（归档前置校验：**有未落盘修改时拒绝**）；
   - `inspectCell(id)`（只读检视，不污染缓存）；
   - `archiveCell(id)`（**移动**到 `data/AEInfinityCell/archive/`，已存在同名拒绝；仅非脏缓存逐出）；
   - `restoreCell(id)`（移回现网，活动文件已存在时拒绝覆盖）。
2. `/ae2qof cell` 命令组（**OP 等级 2**，与 reload 同守卫）：
   `list [页]`（每页 10 条：大小/最后修改/UUID）、`info <uuid>`（物品/流体/源质/EU 四通道类型数+数量）、
   `archive <uuid>`、`restore <uuid>`；Tab 补全同步；`getCommandUsage` 更新。
3. 归档语义诚实提示（聊天内给出）：归档后对应元件物品若重新出现将读成**空元件**，内容可 restore 找回。

### 四、验证
- 构建：BUILD SUCCESSFUL（EXIT=0），产物 `build/libs/AE2-QoL-3.35.0-fix21.jar`。
- 待游戏实测（用户执行）：① `/ae2qof cell list` 列出你存档里的元件文件；② 对一个**确认已拆掉**的元件
  `archive` → 目录里出现 `archive/<uuid>.dat`、现网消失；③ `restore` 立即找回；④ 对**使用中**的元件
  archive 被拒绝（脏数据保护）。

---

## 工作区决策记录 2026-10-16 (128) - **3.35.0-fix20：通配样板编辑器会话化——9 个 static 状态改每次打开一份（P2-15）**

### 一、现象（逐行取证，精确化审计）
`WildcardEditorPanel` 的面板会话状态全部是 static 可变字段，MUI2 面板**双端各构建一次**（单机共享 JVM）：
1. `lastCircuit`（build 写 / saveRules 客户端读）与 `IN_ORE/OUT_ORE`（作为参数共享同一数组）——
   另一次 build（服务端重建/另一玩家的构建）会**重置/覆盖**它们 ⇒ **保存可能写错电路号/矿辞开关**；
2. `DROP_TARGETS.clear()` 在每次 build 都跑——单机下**服务端 build 会清空客户端已注册的拖放落点**
   （NEI 拖入失效窗口）；
3. `PAGE/PREVIEW_PAGE/EXCLUDE_RULE`：双端互写 + 跨会话互踩；
4. `NON_CONSUMED_REF`、`PREVIEW_SEARCH`：**只写不读（死静态，审计计入但实为死代码）**，直接删除。

### 二、本轮改动（用户拍板：修；"编译器护航"机械化改造）
1. 9 个 static 会话状态全部改为 **build 内局部变量**（`pageState/previewPage/excludeRule/inOre/outOre/circuit`
   单元素数组/数组，被 lambda 捕获 = 每次打开一份）；删除静态后 javac 强制所有引用点显式改造
   （共 20+ 处谓词/回调）——旧名代码引用**零残留**（剩余 5 处均为说明性注释）。
2. `DROP_TARGETS/DROP_APPEND_TARGETS` 改 **WeakHashMap**（控件销毁自动出表：无泄漏、无跨会话清除）
   + **只在客户端登记**（`data.isClient()` 守卫，服务端 build 从此不碰落点表）。
3. 拖放目标从 `int[]{行,侧}` 改 **`DropTarget(row, input, inOre, outOre)`**——落点自带**所属会话的
   矿辞数组**，拖入写到正确的会话（`applyDropToHovered` 同步转换）。
4. 行为差异（有意，已记录）：重开编辑器回到第 1 页——旧"记住上次页面"只是静态泄漏的副产品，非设计。

### 三、验证
- 构建：BUILD SUCCESSFUL（EXIT=0），产物 `build/libs/AE2-QoL-3.35.0-fix20.jar`。
- 待游戏实测（用户执行）：① 四页编辑 + 保存照常（电路号/矿辞开关/黑名单/不消耗物品全链路——核心验收）；
  ② NEI 拖入到匹配框/「加」按钮照常，日志行仍打"第 N 行输入/输出"；③ 重开面板从第 1 页开始（预期变化）。

---

## 工作区决策记录 2026-10-16 (127) - **3.35.0-fix19：无限元件内容/统计回传补归属校验（P2-13）**

### 一、现象（触发面 + UUID 生成方式实证）
`InfinityCellStatsPacket`（统计）与 `InfinityCellViewPacket`（**完整内容分页**）的服务端 handler 只凭
请求里的 storageId 就把数据回传给请求者——元件 UUID 虽是 122 位随机数（`UUID.randomUUID()`，`ItemInfinityStorageCell:183`，
存在物品 NBT 里不可枚举），但**一旦泄漏即无任何门槛**：知道 UUID 的人能拉走该元件的完整内容与统计。
合法触发面取证：NEI U 键 / tooltip 的请求必然发生在"客户端正打开的 GUI 里悬停带 storageId NBT 的元件"
（NEI 物品列表面板自身不带 NBT ⇒ 靠 `getStorageId==null` 短路，不会误伤）。

### 二、本轮改动（用户拍板：修）
新增 `cn/dancingsnow/aeinfinitycell/storage/InfinityCellAccessPolicy`：
1. `mayView(player, id)`：**背包 ∪ 当前打开容器槽位**里必须真实持有该 UUID 的元件（1.7.10 的
   `Container.inventorySlots` 含玩家自身 inventoryContainer ⇒ 空闲态也覆盖）——口径与合法触发面精确对应，
   不破坏"元件在驱动器/箱里悬停"的流程；
2. 两个 handler 接入（**放在 hasCellFile 磁盘 IO 之前**，拒得越早越省）：拒绝时 View 回 null 分页
   （与"存档不存在"同语义，客户端缓存节奏不变）、Stats 回 null 统计；
3. `warnDenied`：每玩家 60 秒限频 WARN（限频表有界 1024）——"有人在探测"必须可见，但不给攻击者频率反馈。

### 三、验证
- 构建：BUILD SUCCESSFUL（EXIT=0），产物 `build/libs/AE2-QoL-3.35.0-fix19.jar`。
- 待游戏实测（用户执行）：① **自己背包/已打开容器里的元件**：NEI U 键预览 + tooltip 统计照常（核心验收）；
  ② 单人模式不受影响（本地直读路径不发包）。

---

## 工作区决策记录 2026-10-16 (126) - **3.35.0-fix18：兼容仓安培写入的扫描节流——空网络短路 + 5 秒发现缓存（P2-12）**

### 一、现象（调用链 + 行号实证）
`AdaptiveHostIndex.scan()` 全仓只有 2 个调用者：
1. `AdaptiveNetTerminal.sendHatchListSync(:162)` —— 已被 `network.isHatchListDirty()` 门控（非问题）；
2. `applyCompatAmps(:335)` —— 被 `onPreTick` **每 20 tick（1 秒）无条件调用**，
   内部对 `MultiblockRegistry.snapshot()`（全部已注册多方块）逐主机遍历仓清单——
   即使网络里一台 TecTech 兼容仓都没有。

### 二、本轮改动（用户拍板：修；两级，均不改写入语义）
1. **可证明等价的短路**：网络没有任何本模组仓（`getAllHelpers()` 为空）时直接 return——
   `scan()` 内部本来就会把"只有兼容仓、没有本模组仓"的分组丢弃（`g.adaptive.isEmpty()` removeIf），
   此分支下必然写不到任何东西 ⇒ 行为逐 bit 一致。
2. **发现与写入解耦**：兼容仓清单按 `(owner, frequency)` 缓存 **5 秒 TTL**（`CompatEntry`/`CompatCache`
   静态结构，缓存有界 256 条超限清空）；**安培写入仍每秒执行**（写到缓存清单上）。
   全量扫描 20 tick → 100 tick 一次（×1/5）；新激光仓插上最多 5 秒被发现
   （安培本来就要周期重写——不进 NBT——5 秒发现延迟无感知）。

### 三、验证
- 构建：BUILD SUCCESSFUL（EXIT=0），产物 `build/libs/AE2-QoL-3.35.0-fix18.jar`。
- 待游戏实测（用户执行）：① 无激光仓的网络照常零影响；② 插 TecTech 兼容激光仓后 ≤5 秒内安培按配置生效
  （此前 ≈1 秒））；③ 终端列表页照常（脏标记路径未动）。

---

## 工作区决策记录 2026-10-16 (125) - **3.35.0-fix17：仓识别反射补负缓存 + getter 缓存（P2-11）**

### 一、现象（源码逐行实证）
`AdaptiveHostIndex` 的三个反射点全在**周期性热路径**上（`AdaptiveNetTerminal.onPreTick` 每 20 tick 调一次
`updateParamsFromSlots` + `applyCompatAmpsTick`），且旧实现反复重付代价：
1. `ratedAmps`：类**没有** `maxAmperes` 字段时（普通 GT `MTEHatchEnergy`/`MTEHatchDynamo` —— 白名单允许放进
   四个槽位，走的是同一 `else` 分支），`getField` 每次抛 `NoSuchFieldException`（构造异常要填栈），
   且**失败结果从不写缓存** ⇒ 每个仓每 20 tick 重抛一次；
2. `getAmperes`：`getMethod("getAmperes")` **完全没有缓存**，每次调用都做一次方法查找；
3. `writeAmperes`：`setAmperes` 只缓存成功，失败每次重试。

### 二、本轮改动（用户拍板：修）
新增三组**负缓存**与一组 getter 缓存：`MAX_AMPERES_MISSING` / `GET_AMPERES`（新增缓存）+
`GET_AMPERES_MISSING` / `SET_AMPERES_MISSING` —— 探测一次即永久跳过，`rateAmps` 的 WARN 语义不变
（`warnOnce` 本来就按类名去重）。
**关键设计约束**：负缓存**只对查找失败**（`NoSuchFieldException`/`NoSuchMethodException`）写入；
**调用期失败不写**（`f.get()`/`invoke()` 抛可能是瞬时问题，下个周期必须仍能重试）——
否则一次偶发异常会被固化成"该类永久禁用"，这正是审查里"不许静默降级"要避免的方向。

### 三、验证
- 构建：BUILD SUCCESSFUL（EXIT=0），产物 `build/libs/AE2-QoL-3.35.0-fix17.jar`。
- 待游戏实测（用户执行）：① 四个槽位的仓**档位/安培读数不变**（核心验收——负缓存只省代价，不改结果，
  普通 GT 仓仍按 `maxAmperesIn/Out` 回退值显示）；② TecTech 兼容激光仓的安培周期写入照常生效。

---

## 工作区决策记录 2026-10-16 (124) - **3.35.0-fix16：畸形动作包 NPE 拦截 + 零注入死 Mixin 摘除 + 配置漂移补齐（P2-14 + P2-16 + 附带发现）**

### 一、现象（源码 + 协议双重实证）
1. **P2-14**：`HatchActionPacket.Handler.handleServer` 的 `UUID.fromString(msg.hatchOwner)` 只 catch
   `IllegalArgumentException`，但 `hatchOwner` 在协议里**允许为 null**（`toBytes` 用
   `writeBoolean(hatchOwner != null)` 标记有无）⇒ `UUID.fromString(null)` 抛 **NPE** 不被接住，
   逃到外层 `catch (Throwable)` **每个畸形包打一整条 ERROR 堆栈**（伪造包可刷屏日志/撑爆磁盘）。
2. **P2-16**：`MixinBaseMetaTileEntityWaila` 零 `@Inject`（3.25.0-fix5 因启动崩溃主动停用），
   却仍登记在 `mixins.ae2_qof.json` 的 **`mixins`（双端）段** ⇒ `BaseMetaTileEntity` 在专用服上
   也会被它转换，而类里引用 `net.minecraft.client.Minecraft`（潜在 NoClassDefFoundError）+ 死重量。
3. **附带发现（本次取证时查出）**：仓库根 `mixins.ae2_qof.json` 与 `src/main/resources/` 那份
   **又不一致**——根副本缺 `gt.MixinSteamEntityCrusherTuning`（3.32.0-fix5 只改了进 jar 的那份），
   正是 mixin_notes 第 14-19 行警告过的同款漂移；且文档记的"43 条"实际是 44 条（本就差一）。

### 二、本轮改动（用户拍板：一起修）
1. **NPE 拦截**：`handleServer` 增加 `hatchOwner == null || isEmpty()` 前置判定，catch 从
   `IllegalArgumentException` 放宽到 **`RuntimeException`**（NPE 也在此列，杜绝再次漏网）；
   两条路径都调用新的 `ae2qol$warnMalformedOwner` —— **限频 60 秒/玩家**的 WARN
   （限频必须有：否则告警本身仍可被伪造包刷屏），限频表有界（>1024 清空）。
2. **死 Mixin 摘除**：从两份 `mixins.ae2_qof.json` 移除 `gt.MixinBaseMetaTileEntityWaila`；
   类文件保留并加注释说明"已摘除 + 未来实施前提（waila compileOnly 依赖 + 写全 4 参数）"。
   行为零变化（本来不注入任何东西）。
3. **配置漂移补齐**：根副本补上 `gt.MixinSteamEntityCrusherTuning`，两份 `cmp` 校验**逐字节一致**。
4. **文档同步**：`mixin_notes` 建"未注册（保留参考）"分区、计数改准为 **43 条 = mixins 27 + client 16**
   （并记录 44→43 的来源）、根副本漂移的修复记录写入第 14-19 行警示段。

### 三、验证
- 构建：BUILD SUCCESSFUL（EXIT=0），产物 `build/libs/AE2-QoL-3.35.0-fix16.jar`。
- 配置校验：两份 `mixins.ae2_qof.json` **逐字节一致**（cmp 通过）；jar 内配置不含 Waila 条目。
- 待游戏实测（用户执行）：① **高亮/传送照常**（核心验收——NPE 拦截不能误伤正常包）；
  ② 启动日志无新增 Mixin 警告（摘除后条目数少 1 属预期）。

---

## 工作区决策记录 2026-10-16 (123) - **3.35.0-fix15：无限元件原型缓存收缩 + NbtKey 驻留（P2-7 + P2-8 成对）**

### 一、现象（源码逐行实证）
1. **P2-7**：`InfinityItemInventoryHandler.prototypes` 只在 `addAvailable` 里 `put`，**全类无移除路径**——
   元件里存过又取空的物品，其原型（`ItemStackKey` + `IAEItemStack` + NBT）永久驻留，
   长期反复存删不同物品时内存只涨不消（含"解析不出物品"的 null 哨兵）。
2. **P2-8**：`NbtKey.of` 固定付**两次全树遍历**——`canonicalizeCompound`（深拷贝整棵树 + 键排序）
   + `canonicalString`（再次遍历建串）；而每次物品存取（注入/抽取/数量查询）都经
   `ItemStackKey.from → NbtKey.of`。同一物品（编码样板、带 NBT 的工具/机器）在会话内被查询成千上万次，
   这份代价被反复支付。

### 二、本轮改动（用户拍板：成对修）
1. **P2-7 收缩**：`addAvailable` 枚举结束后调 `ae2qol$prunePrototypes(record)` ——
   仅在 `prototypes.size() > 账本条目数 + 64` 时动作（判断是 O(1) 的 `items.size()`，正常枚举零额外开销），
   真正清理时用 `getItemsView().keySet()`（fix1 起返回快照副本）`retainAll` 掉**已不在账本**的键。
   仍在账本里的键（含 null 哨兵）一律保留 —— 避免反复重试失败的注册表反查。
2. **P2-8 驻留**：`NbtKey.of` 改为**单次遍历先算 canonical 串**（不深拷贝）→ 命中驻留缓存即直接返回；
   未命中才深拷贝并 `putIfAbsent`。缓存 `ConcurrentHashMap`、上限 256 条、超限整体清空（有界）。
3. **语义严格不变（关键约束）**：canonical 串决定账本条目匹配身份，**规则一字未改**（仍是键排序、
   列表保序、叶子取 `id:toString`）；`NbtKey` 不可变，驻留只是让内容相等的 key 共享实例 ⇒
   老存档条目照样匹配（改了 canonical 规则才会导致重复记账）。
   同时附带收益：`FluidStackKey`/`EssentiaStackKey` 走同一 `NbtKey.of`，一并受益。

### 三、验证
- 构建：BUILD SUCCESSFUL（EXIT=0），产物 `build/libs/AE2-QoL-3.35.0-fix15.jar`。
- 待游戏实测（用户执行）：① **无限元件存取照常**（核心验收——尤其带 NBT 的物品：编码样板、
  带附魔/自定义名的物品）；② 反复存删多种带 NBT 物品后内存平稳（可选，长时间观察）；
  ③ **旧存档兼容**：读档后原有条目数量与内容不变（驻留不改身份，理论上必然兼容）。

---

## 工作区决策记录 2026-10-16 (122) - **3.35.0-fix14：库存统计终端 viewer 会话补齐注销——会话校验恢复真实语义（P2-5）**

### 一、现象（grep 穷举实证）
`StockMonitorTerminal.activeViewers` 只有 `registerActiveViewer`（GUI 打开时登记），**全仓无任何移除调用**
——玩家开过一次界面就永久登记（TE 生命周期内），P1-011 的"只有正打开界面的玩家才能触发高亮/传送"
会话保护退化为"曾经打开过就行"（第二道 `hasBuildPermission` 闸仍在，不构成越权，但保护打折）。

### 二、本轮改动（用户拍板：修）
1. `StockMonitorTerminal` 新增 `unregisterActiveViewer(EntityPlayer)`；
2. `StockMonitorTerminalGui.build` 注册 **`PanelSyncManager.addCloseListener`**（MUI2 双端关闭路径，
   携带与登记侧同源的 EntityPlayer）——GUI 关闭时注销该玩家的 viewer；
3. 自适应终端的 `onCloseAction` 注销路径经审查确认只在客户端跑（P2-2 遗留问题），未照搬——本条用
   `addCloseListener` 是确认可执行的关闭点。

### 三、验证
- 构建：BUILD SUCCESSFUL（EXIT=0），产物 `build/libs/AE2-QoL-3.35.0-fix14.jar`。
- 待游戏实测（用户执行）：① 打开终端 → 高亮/传送照常（核心验收——注销不能误伤打开中的会话）；
  ② 关闭界面后用改包客户端发高亮/传送包被拒（可选，多人环境才有意义）。

---

## 工作区决策记录 2026-10-16 (121) - **3.35.0-fix13：无线频道上限双向修复（P2-4 + P2-6 成对）**

### 一、现象（源码逐行实证）
1. **服务端无上限**（P2-6）：`WirelessActionPacket.handleAddChannel` 对频道名不截断（单条最长 32KB）、
   总数不设限；`WirelessWorldData.activeChannels` 全部 `markDirty` 写进世界存档——恶意刷频道可撑大存档。
2. **客户端误伤**（P2-4）：`WirelessChannelSyncPacket.fromBytes` 的 `size > 256 → size = 0` 防攻击夹紧，
   在服务端频道数超 256 的**合法场景**下把客户端列表静默清空且无日志——两个 bug 组合成"频道一多界面就瞎"。

### 二、本轮改动（用户拍板：成对修）
1. `WirelessActionPacket` 新增 `MAX_CHANNELS=256`、`MAX_CHANNEL_NAME_LENGTH=64`：
   `handleAddChannel` 对名字超长先截断并提示；**总数达 256 时拒绝新建**并给玩家明确提示（从源头保证 ≤256）。
2. `WirelessData` 新增 `getGlobalChannels()`（返回副本，供上限校验）。
3. `WirelessChannelSyncPacket.fromBytes`：负值才置空；**超限改为读前 256 条 + WARN**（防御纵深——
   存量旧档超限时显示前 256 条好过全部消失，且服务端已从源头封死新增长）。
4. 正常玩家（频道 <256、名字 ≤64 字符）零感知。

### 三、验证
- 构建：BUILD SUCCESSFUL（EXIT=0），产物 `build/libs/AE2-QoL-3.35.0-fix13.jar`。
- 待游戏实测（用户执行）：① 建/删频道照常（核心验收）；② 尝试建第 257 个频道被拒并有提示；③ 超长频道名被截断并提示。

---

## 工作区决策记录 2026-10-16 (120) - **3.35.0-fix12：覆盖板/终端 GUI 聊天提示去重——回调双端各跑一次（P2-3）**

### 一、现象（MUI2 2.3.91 字节码实证）
`InteractionSyncHandler.onMousePressed` **本地先执行一次回调、再 `syncToServer` 让服务端执行一次**——
本模组 4 处"只该在服务端发生"的聊天提示没有做端判定 ⇒ 未装 Nexus 时的黄色提示、离线网络的红色提示**显示两遍**。

### 二、本轮改动（用户拍板：修）
四处回调统一加 `!syncManager.isClient()`（`PanelSyncManager.isClient` 是 MUI2 公开 API）端判定：
1. `cover/stockmonitor/gui/StockMonitorCoverGui.java`（连接按钮的"未安装 Nexus"提示）；
2. 同文件断开按钮的"邻接覆盖板不可断开"提示；
3. `cover/stockmonitor/gui/NetworkSelectPanel.java`（离线网络绑定提示）；
4. `terminal/StockMonitorTerminalNetworkPanel.java`（同款离线提示）。
聊天之外的业务动作（开面板/写 networkId）不在本轮范围（多数本就只在服务端有效）。

### 三、验证
- 构建：BUILD SUCCESSFUL（EXIT=0），产物 `build/libs/AE2-QoL-3.35.0-fix12.jar`。
- 待游戏实测（用户执行）：未装 Nexus 点连接按钮、点离线网络、邻接覆盖板点断开——**每个提示只出现一次**（核心验收）。

---

## 工作区决策记录 2026-10-16 (119) - **3.35.0-fix11：监控页统计饱和化 + 瞬时速率去 int 截断（P2-2）**

### 一、现象（用户量级下必然触发）
`GridEnergyStats`：`totalInput += delta`、100-tick 窗口和 `bufferSumInput` 均为裸 long 累加 ——
用户电网单 tick 增幅 1E18 级，几十 tick 即越过 long 上限绕回负数 ⇒ 监控页"总输入/总输出"显示乱码；
`AdaptiveNetTerminal` 的瞬时速率 `(int) getInstantInputRate()` 把 long 强转 int —— 速率 >2^31 直接变错值/负数。

### 二、本轮改动（用户拍板：修；口径=饱和而非 BigInteger）
1. `GridEnergyStats` 新增 `saturatedAdd(a, b)`（符号判定溢出 → 封顶 `Long.MAX_VALUE`/`MIN_VALUE`），
   应用于 `totalInput/totalOutput` 累加与 `bufferSumInput/bufferSumOutput` 窗口和 ——
   极端值显示"封顶在 9.22E"（信息量上限）而非绕回负数；小数值场合与普通加法完全一致。
2. `AdaptiveNetTerminal`：`instantInputSync/instantOutputSync` 从 `IntSyncValue` 改 **`LongSyncValue`**
   （消费点 4 处 `getIntValue()` → `getLongValue()`、`int` → `long`；`buildMonitorTab` 签名同步）。
3. 不改用 BigInteger 统计：每 tick 大数运算代价不值，饱和口径已保证正负与量级正确。

### 三、验证
- 构建：BUILD SUCCESSFUL（EXIT=0），产物 `build/libs/AE2-QoL-3.35.0-fix11.jar`。
- 待游戏实测（用户执行）：电网量级下监控页"总输入/总输出/瞬时速率"不再显示负数或乱码（封顶 9.22E 为正常表现）。

---

## 工作区决策记录 2026-10-16 (118) - **3.35.0-fix10：无线输入/输出终端的电网余额显示精确化（P2-1）**

### 一、现象
3.33.0-fix3 修了自适应终端监控页的 9.22E 显示冻结，但两个无线终端（`WirelessEnergyInputTerminal`/`WirelessEnergyOutputTerminal`）是漏网点：
GUI"电网余额"行与 WAILA"Grid"行经 `eu.min(BigInteger.valueOf(Long.MAX_VALUE)).longValue()` 钳制 ——
电网超 9.22E 后显示永远停在 9.22E（用户电网已实测超过）。

### 二、本轮改动（用户拍板：修）
两文件同款（与 3.33.0-fix3 的自适应终端口径一致）：
1. 新增 `formatGridEUPrecise(long fallback)`（余额 ≥ Long.MAX_VALUE 时走 `formatEUBigInteger(BigInteger)`，
   否则维持旧 `formatEU` 路径避免双轨不一致）与 `formatEUBigInteger`（精确 E/P/T/G/M/K 格式化）；
2. GUI"电网余额"行与 WAILA"Grid"行切换到精确路径；输入终端 `ownerUuid == null` 时回退旧路径。
3. **算术路径零改动**：补电/推送仍走 long 快照（`gridEUSync` 的钳制保留）——显示层修复不付性能代价。

### 三、验证
- 构建：BUILD SUCCESSFUL（EXIT=0），产物 `build/libs/AE2-QoL-3.35.0-fix10.jar`。
- 待游戏实测（用户执行）：电网 >9.22E 时两个无线终端的 GUI 与 WAILA 显示真实值（如 15.80E）。

---

## 工作区决策记录 2026-10-16 (117) - **3.35.0-fix9：库存控制覆盖板流体"随机变换"修复——GT display 物品稳定键优先（用户实测恶劣 bug）**

### 一、现象（用户实测）
每次模组更新/增删后，库存检测覆盖板里已标记的流体**随机变成别的流体**。

### 二、根因（GT 字节码 + 本仓代码双证，因果链闭合）
1. GT 的 `ItemFluidDisplay`（NEI 里所有流体的占位物品）**meta = `Fluid.getID()`** ——
   `GTUtility.getFluidDisplayStack` 字节码 offset 13-22：`istore_3 = FluidStack.getFluid().getID()` 后
   `ItemList.Display_Fluid.getWithDamage(1, id)`。**流体 ID 是启动时按模组加载顺序动态分配的** ⇒
   模组列表一变，ID 表整体漂移 ⇒ 同 meta 解出另一个流体。
2. 本仓两处按这个不稳定 meta 解读流体：
   - `cover/stockmonitor/StockMonitorCoverData.tryRecognizeFluidItem`：`FluidRegistry.getFluid(stack.getItemDamage())`
     —— 覆盖板 NBT 存的 Phantom 就是这种物品，重进存档按新 ID 表解读 ⇒ 标记流体错乱；
   - `client/NetworkInventoryCache.getFluid`：同款（NEI tooltip 显示路径）。
3. **对照组**：`PatternContainer.getFluidFromGTDisplay` 早用稳定键（NBT `mFluidMaterialName` 字符串）——同仓已有正确范式。

### 三、本轮改动（用户拍板：修）
两个文件同款修复——**稳定键优先，meta 兜底**：
1. 优先读物品 NBT 的 `mFluidMaterialName`（GT 写入的 GT 材料名，`GTUtility.getFluidDisplayStack`
   字节码 offset 127-148 实证为写入方；跨版本/跨模组列表稳定）；
2. 名称解析：精确匹配 → `fluid.` 前缀剥离 → 全注册表大小写精确匹配（**绝不做模糊 contains**——
   注册表遍历顺序不定，模糊匹配是"随机错流体"的另一个来源，`PatternContainer.findFluidByName` 注释早有此教训）；
3. 无 NBT 的老数据才回退 `getItemDamage()`（旧行为不回退）；
4. `NetworkInventoryCache` 顺带修正 amount 缺省（≤0 → 1000）。

### 四、对"已错数据"的影响（用户问：关服后放修复版还会错吗）
- **不会**。覆盖板 NBT 里的 Phantom 物品自带 GT 写的 `mFluidMaterialName`，修复版按名字解出**正确的原流体**——
  即使你动过其它 mod、流体 ID 表已漂移。
- 个别老数据物品若 NBT 里没有 `mFluidMaterialName`（极端旧数据），meta 兜底可能仍按新 ID 表解——这些只能重放一次流体；但修复后新写入的标记全部带稳定键，不再恶化。

### 五、验证
- 构建：BUILD SUCCESSFUL（EXIT=0），产物 `build/libs/AE2-QoL-3.35.0-fix9.jar`。
- 待游戏实测（用户执行）：① 在覆盖板标记若干流体 → 添加/移除任意其它模组（使流体 ID 表漂移）→ 重进存档，标记的流体**保持不变**（核心验收）；② NEI tooltip 的流体名同步验证。

---

## 工作区决策记录 2026-10-15 (116) - **3.35.0-fix8：文档同步收官（P1-17）**

### 一、现象（版本口径核对实证）
- `docs/MOD_MAP.md` 只记录到 `3.32.0-fix2`，**fix3~fix7 的 15 个提交涉及的类变更全部缺失**；
- `docs/mixin_notes.md` 台账缺 5 条（`MixinPatternSlotAccess`/`MixinGtHostAccess`/`MixinGtnlPatternSlotAccess`/`MixinBaseMetaTileEntityWaila`/`MixinPatternDualInputHatchProgrammingCircuit`）、
  仍列着**已不存在**的 `mixin/mui/MixinItemSlotWildcardGesture`、汇总数写 **30**（实际 43）；
- `README.md`/`README.en.md` 版本口径停在 `3.32.0-fix5`。

### 二、本轮改动（纯文档，零代码）
1. `README.md` + `README.en.md`：版本口径 3.32.0-fix5 → **3.35.0-fix7**（安装说明里的 jar 名同步）；
2. `docs/mixin_notes.md`：汇总数 30 → **43**（与配置逐条对应、注明 onUnload 新注入）；删除陈旧 MUI 行；**补 5 条缺失台账**（其中 `MixinBaseMetaTileEntityWaila` 明确标注"零注入 + 双端段客户端引用风险"）；
3. `docs/MOD_MAP.md`：新增一条"全仓审查修复 3.33.0-fix1~3.35.0-fix7"总表条目（按 网络与安全 / 能量与数据 / Mixin / 无限元件 / UI 与内存 / 文档 分域，全部文件名可检索）。
4. 版本号 3.35.0-fix8（文档同步本身也按铁则占一个 fix 号，保证"每个 commit = 一个可追溯发布点"）。

### 三、验证
- 构建：BUILD SUCCESSFUL（EXIT=0），产物 `build/libs/AE2-QoL-3.35.0-fix8.jar`。
- **第 3 批（P1 收尾 8 条）至此全部完成**；剩余 P2（17 条）按需另行排期。

---

## 工作区决策记录 2026-10-15 (115) - **3.35.0-fix7：多方块登记簿补齐生命周期——卸载注销 + 停机清空（P1-16）**

### 一、现象（grep 穷举实证）
`MultiblockRegistry` 是静态强引用 Set，所有加载过的 `MTEMultiBlockBase` 在 `handleFirstTick` 注册后**从不移除**：
`unregister()` 全仓零调用者、无 `clear()` 方法、`CommonProxy.serverStopping` 也不清。
主机与 World 互相强引用 ⇒ `cleanupInvalid` 的 `base.getWorld() == null` 判据判不掉 ⇒
旧世界的多方块跨存档滞留内存，`AdaptiveHostIndex.scan`/`findAttachedMachine` 还要遍历这些陈旧条目。
（旧审计 P1-012 只清了 AdaptiveNetworkManager，登记表漏了——本轮闭合。）

### 二、本轮改动（用户拍板：修）
1. **新注入**：`MixinCommonBaseMetaTileEntityMultiblockRegistry` 增加 `onUnload` HEAD 注入 →
   机器被拆/区块卸载时自动 `unregister`（GT `CommonBaseMetaTileEntity.onUnload` 非 final 可注入，字节码已核；从 Set 移除不存在的元素幂等）。
2. **`MultiblockRegistry.clear()`** 新增，挂进 `CommonProxy.serverStopping`（与 AdaptiveNetworkManager.shutdown 等既有清理并列）。
3. 原有 `cleanupInvalid`/`snapshot`/`register` 零改动。

### 三、影响面与风险
- 卸载的机器本来就该从登记表消失（下次加载 handleFirstTick 会重新注册）——行为闭环；
- 服务器重启后 `AdaptiveHostIndex.scan` 从零开始扫真实加载的机器（更快）；
- 无存档数据变化（登记表是纯内存索引）。

### 四、验证
- 构建：BUILD SUCCESSFUL（EXIT=0），产物 `build/libs/AE2-QoL-3.35.0-fix7.jar`。
- 待游戏实测（用户执行）：① 自适应仓照常识别主机（核心验收——注销不能误伤在线机器）；② 长时间游玩/多次换存档后内存平稳（可选）；③ 拆掉自适应仓后立即建新仓，列表/识别正常。

---

## 工作区决策记录 2026-10-15 (114) - **3.35.0-fix6：子仓列表改数据驱动重建——首开即有数据、变化即时刷新（P1-15）**

### 一、现象（源码逐行实证）
`AdaptiveNetTerminal.buildHatchListTab` 把行控件在建树那一刻**一次性 `list.child(...)` 印死**；
数据最快 20 tick 后到达，而到达路径（`ClientProxy.handleHatchListSync:265`）只替换静态缓存
`ClientState.hatchListCache`——全仓 4 处引用里**没有任何重建行控件的路径**。
⇒ 首次打开列表页大概率为空；仓增删/换频率后要"关掉重开"才看得到（用户实测的"481 行是上一次快照"即此）。

### 二、本轮改动（用户拍板：修；范式与库存统计终端 3.31.0 同款）
1. `HatchListCache` 补 `HatchEntry` 的 PacketBuffer `writeEntry/readEntry`（快照走网络的必要条件，含 Sub 明细）；
2. `AdaptiveNetTerminal`：
   - 注册 `GenericListSyncHandler<HatchEntry>`（getter = 当前缓存快照，S2C；序列化器见上）+
     `DynamicLinkedSyncHandler` 包它并挂 `widgetProvider` → **快照到达/变化时重建全部行控件**；
   - 行构建抽成 `buildHatchListRows(entries, rowW, ...)`（原 for 循环体平移，按钮回调/tooltip 逻辑一行不动）；
   - `DynamicSyncedWidget` 的 initialChild 用当前快照即时构建（与范例同款：滚动由内部 ListWidget 承担）。
3. 行为：首开即有数据（getter 在面板同步阶段就求值）；仓变化 → 服务端 dirty → S2C → widgetProvider 自动重建。

### 三、影响面与风险
- "定位"按钮的按坐标寻址逻辑原样保留（重建后仍按坐标发包，不受行序影响）；
- 行控件里的 IKey.dynamic（实测/额定行）在重建后继续生效；
- HatchEntry 快照走网络：条目多时包体增大——但与服务端原 `HatchListSyncPacket` 的列表同步量级相同（原本就在发）。

### 四、验证
- 构建：BUILD SUCCESSFUL（EXIT=0），产物 `build/libs/AE2-QoL-3.35.0-fix6.jar`。
- 待游戏实测（用户执行）：① **首次打开**列表页即有数据（核心验收）；② 增删仓/换频率后列表自动刷新（不再需要关掉重开）；③ 定位/传送按钮照常。

---

## 工作区决策记录 2026-10-15 (113) - **3.35.0-fix5：CraftingCPUCluster 注入成员加 ae2qol$ 前缀——消除与 wtct 的实测撞名（P1-14）**

### 一、现象（运行日志实证）
实例日志 `:93240/:93241`：
```
Method overwrite conflict for setAsNull / isSameNetworkKey ... from mod wtct,
previously written by com.wztwzt.ae2_qof.mixin.ae.MixinCraftingCPUCluster. Skipping method.
```
我方 `@Unique` 成员用了未命名空间化的短名（`setAsNull`/`isSameNetworkKey` + 字段 `player`/`output`/`networkKey`），
先加载占坑 ⇒ wtct 的同名成员被框架丢弃、字段被改名——**对方的调用点会落到我方实现上**（两模组状态串味）。
这些成员在"合成完成通知"功能内被实际调用（`:180-247`），非死代码撞名。

### 二、本轮改动（用户拍板：修；先问清方法用途再动手）
5 个成员全部加 `ae2qol$` 前缀（与同文件其它 20+ 成员一致）：
`setAsNull → ae2qol$setAsNull`、`isSameNetworkKey → ae2qol$isSameNetworkKey`、
`player → ae2qol$player`、`output → ae2qol$output`、`networkKey → ae2qol$networkKey`。
逻辑零改动（纯机械改名）；所有调用点都在本文件内（已穷举 grep），改名后编译零错误、旧名零残留。

### 三、验证
- 构建：BUILD SUCCESSFUL（EXIT=0），产物 `build/libs/AE2-QoL-3.35.0-fix5.jar`。
- 待游戏实测（用户执行）：① 合成完成通知照常（下单 → 完成 → 收到聊天提示/终端通知）；② 启动日志不再出现本模组相关的 overwrite conflict（wtct 侧方法恢复）。

---

## 工作区决策记录 2026-10-15 (112) - **3.35.0-fix4：四处电网转账失败语义修复——回滚/留痕分开处理（P1-13）**

### 一、现象（GT 字节码 + 源码逐行实证）
`WirelessNetworkManager.addEUToGlobalEnergyMap` 在"账相加为负"时 **return false 且不改账**（字节码 `signum<0 → iconst_0`）。
本模组 4 处调用**全部不查返回值**：
1. `AdaptiveNetDynamoHatch:181` / `AdaptiveNetLaserTargetHatch:181`（**正数存入**）：先 `decreaseStoredEnergyUnits(stored)` 再转账——
   GT 拒收时电已从仓里扣掉却没进电网 = **真蒸发**；
2. `AdaptiveNetHatch:132` / `AdaptiveNetLaserHatch:133`（**负数记账**，扣消耗）：GT 拒收时消耗留在电网（偏高而非蒸发）——
   失败本身无害，但连续拒收说明"消耗上报"失效、账目持续偏高，必须留痕。
同仓正确范式：`util/WirelessEnergyTransfer.deposit`（失败回滚 + markDirty）。

### 二、本轮改动（用户拍板：修；按语义分两档）
1. **正数存入**（Dynamo/LaserTarget）：失败 ⇒ `increaseStoredEnergyUnits(stored)` 把电**塞回仓**（回滚）+ WARN + return（本 tick 不再上报流量）；
2. **负数记账**（Hatch/Laser）：失败 ⇒ WARN（带金额与 owner），不回滚（回滚会让机器白用电——消耗已发生）；
3. 成功路径零变化。

### 三、验证
- 构建：BUILD SUCCESSFUL（EXIT=0），产物 `build/libs/AE2-QoL-3.35.0-fix4.jar`。
- 待游戏实测（用户执行）：① 正常发电/用电照常（核心验收——回滚不误触发）；② 电网余额极端场景（接近扣负）时日志出现 WARN 而非静默。

---

## 工作区决策记录 2026-10-15 (111) - **3.35.0-fix3：读档兼容性丢弃留痕 + 迁移跳过可见（P1-12 + P2-A6）**

### 一、现象（源码实证）
`InfinityCellRecord.readEntries` 对 `amount` 非 String（旧 long 格式）的条目**静默 continue**（`:334-336`）；
迁移链 `InfinityCellDataAccess.migrateLegacy` 读取→丢弃→验证→归档旧文件全程无"丢了几个"的痕迹。
`migrateLegacy` 取不到世界时也是静默 return（P2-A6）——"没有旧数据"与"这次没跑"日志上无法区分。
已核实范围：本仓所有已发布版本写的都是 String 格式 ⇒ 目前没人真的踩到，但静默丢弃本身违反"不许静默"铁则。

### 二、本轮改动（用户拍板：修；纯日志零风险）
1. `readEntries` 签名 `void` → **`int`（返回实际载入数）**；丢弃语义不变（上游 1.0.5 单元测试把它写成预期行为）。
2. `readFromNBT` 对 items/fluids/essentia 三通道分别比对"总数 vs 载入数"，
   `载入 < 总数` 时 **WARN**：`{通道} {总数} 条中只有 {载入} 条载入，{差} 条因数量字段为旧格式（long）被忽略——这些内容无法恢复，重新存入即可`。
3. `migrateLegacy` 世界未就绪分支补 INFO（P2-A6 顺带）。
4. 行为零变化：什么条目被丢的判定、迁移幂等性、归档逻辑全部不动。

### 三、验证
- 构建：BUILD SUCCESSFUL（EXIT=0），产物 `build/libs/AE2-QoL-3.35.0-fix3.jar`。
- 待游戏实测（用户执行）：正常启动读档，日志**不应**出现"只有 N 条载入"的 WARN（没有旧格式档时）；若出现即说明你手里真有旧格式档，按提示重存即可。

---

## 工作区决策记录 2026-10-15 (110) - **3.35.0-fix2：无限元件拒收不可识别物品——原样退回 + 限频警告（P1-11）**

### 一、现象（源码逐行实证）
`AbstractInfinityInventoryHandler.injectItems` 在 `MODULATE` 时调用子类 `add(...)` 后**无条件 return null**
（AE2 契约：返回 null = 全部接收 ⇒ AE2 删除源物品）。而 `InfinityItemInventoryHandler.key()` 解析失败
（物品不在注册表/`getItemStack()` 为 null）时 `catch (IllegalArgumentException) → return null` 静默、
`add` 里 `key != null` 才存——即"**什么都不存 + 报全部接收**"= 物品凭空消失且零日志。
同一方法 `:45-48` 对 `record == null` 就是 `return input`（正确语义），证明此处是遗漏。

### 二、本轮改动（用户拍板：修）
1. `AbstractInfinityInventoryHandler.add` 抽象签名 `void` → **`boolean`**（true=已存，false=拒收）；
   `injectItems` 收到 false ⇒ **`return input`**（原样退回给 AE2，源物品保留）。
2. `InfinityItemInventoryHandler.add`：识别失败 → 限频 WARN（按物品 id 进程内去重，同物品只报一次）→ return false。
3. `InfinityFluidInventoryHandler.add`：`fs == null || getFluid() == null` → return false（拒收）。
4. `InfinityEssentiaInventoryHandler.add`：`getAspect() == null` → return false（拒收）。
5. 正常物品路径（识别成功）零变化。

### 三、验证
- 构建：BUILD SUCCESSFUL（EXIT=0），产物 `build/libs/AE2-QoL-3.35.0-fix2.jar`。
- 待游戏实测（用户执行）：① 正常物品存取照常（核心验收）；② 极端物品（未注册）塞入时被退回 + 日志一条 WARN（可选，需构造场景）。

---

## 工作区决策记录 2026-10-15 (109) - **3.35.0-fix1：无限元件记录加锁 + 视图快照 + ItemStackKey 构造期定哈希（P1-9/P1-10 同根因）**

### 一、现象（静态可证的跨线程共享 + 撕裂自证）
1. `InfinityCellRecord` 三个 `LinkedHashMap` **零同步**，且 `getXxxView()` 返回 `Collections.unmodifiableMap`（**只挡写、不复制**）。
   账本被两线程触碰：服务端 tick（AE2 MODULATE 插入/抽取）与客户端 NEI（单机 U 键直读）——遍历期间结构性修改 ⇒ CME / 半更新读。
   外层 `InfinityCellStorage` 的 synchronized 罩不到记录内部（getOrCreate 返回引用后锁即释放）。
2. `ItemStackKey` 记忆化缓存（`cachedHash/hashCached/uid/item`）非 volatile：代码保证"算出的 hash 永不为 0"（==0 改写 1），
   所以**读到 0 即撕裂自证** ⇒ 同物品两笔账（一份永远取不出）、`toStack()` 返回 null → handler 把 null 哨兵永久写入
   ⇒ 物品从 ME 网络列表消失且不重试。

### 二、本轮改动（用户拍板：修）
1. `InfinityCellRecord`：新增实例锁 `lock`，**全部**触碰 map/EU 计数的公共方法（读数量/写/取/视图/计数/sum/序列化 27 个方法）挂锁；
2. 三个 `getXxxView()` 改为**锁内快照拷贝**（`new LinkedHashMap<>(map)` 包 unmodifiable）——消费方拿到的是副本，不再握活账本；
3. `ItemStackKey`：全部缓存字段 `volatile`；**hashCode 在构造期一次算完**（先于任何发布可见）——撕裂读在构造期封死；
   `readAmount` 消费口径（`Cnt` long）不受影响。
4. 性能：每次 AE 操作多一次无竞争锁获取（纳秒级）；视图拷贝 O(n) 只发生在枚举路径（本就 O(n)）。

### 三、验证
- 构建：BUILD SUCCESSFUL（EXIT=0），产物 `build/libs/AE2-QoL-3.35.0-fix1.jar`。
- 待游戏实测（用户执行）：① 无限元件存/取/NEI 预览全部照常（核心验收——锁不误伤）；② 长时间高频存取后容量统计不虚增、物品不消失。
- 说明：单机 NEI 直读的线程前提（`DimensionManager.getWorld(0)` 在客户端线程非 null）为设计路径；本修复使该路径即使成立也安全。

---

## 工作区决策记录 2026-10-14 (108) - **3.34.0-fix7：apgport 7 包 + wildport 3 包全部归队服务端 tick 线程（P1-8）**

### 一、现象（源码逐行实证 + FML 字节码）
`SimpleChannelHandlerWrapper.channelRead0` **内联调用** `IMessageHandler.onMessage`（对 `MinecraftServer|addScheduledTask` 引用数 0）⇒ 包处理器跑在 **Netty IO 线程**。主通道（apu）23 个 C2S 包全部正确归队，但：
- `apgport/network/` 全部 7 个 C2S 包未归队（`PacketCreateCache`/`PacketPreviewRecipeCount`/`PacketGeneratePatterns`/`PacketSaveFields`/`PacketStorageAction`/`PacketResolveConflicts`/`PacketResolveConflictsBatch`）——在网络线程读 GT 全局配方表（非线程安全）、写玩家背包、操作非线程安全静态 Session/Gate；
- `wildport/network/` 3 个未归队（`MessageUpdateWildcardConfig`/`MessageUpdateCompositeWildcardConfig`/`MessageReopenWildGui`）——写背包物品 NBT，且 `MessageReopenWildGui` 与 `PacketSaveFields` 的 `openGui` 在网络线程**不会生效**（项目已验证机制）——这正是"改对话框确认后界面不回来""对照表选行后回不了主页"的根因。

### 二、本轮改动（统一改法 = 主通道同一范式）
10 个包全部包进 `ServerTerminalHelper.scheduleServerTask(...)`（public static，跨包可用）：
- 体量小的直接 lambda 包整段；体量大的（PacketGeneratePatterns / PacketSaveFields / 两个 ResolveConflicts）把正文抽成 `handleServerTask(player, message)` 方法再归队；
- 顺带：`MessageUpdateCompositeWildcardConfig` 的静默 return 补 WARN（违反"不许静默"铁则）。
- 正常玩家感知：操作响应"立即 → 下一 tick"（16-50ms 级），肉眼不可见。

### 三、影响面与风险
- 消除一整类并发问题（背包/NBT/静态状态与 tick 线程互斥）；
- 两个失效的界面返回（Wild"改"对话框回主页、生成器对照表选行回主页）恢复工作；
- 包格式/协议零变化。

### 四、验证
- 构建：BUILD SUCCESSFUL（EXIT=0），产物 `build/libs/AE2-QoL-3.34.0-fix7.jar`。
- 待游戏实测（用户执行）：① 生成器对照表选行后**能回到主页**（此前不生效）；② Wild"改"对话框确认后界面回来；③ 样板存储提取/清空/删除、缓存构建、冲突解决、配方生成全部照常。

---

## 工作区决策记录 2026-10-14 (107) - **3.34.0-fix6：区块存在性前置到 getTileEntity 之前——堵住强制区块加载卡服（P1-7）**

### 一、现象（源码逐行实证）
三处 C2S 包在身份/距离校验**之前**按客户端坐标 `getTileEntity`：MC 会对未加载坐标强制 `provideChunk`
（不存在则**现场生成**）——恶意客户端循环发远坐标包即可让服务端持续做昂贵的地形生成（经典卡服手法）。
- `WirelessActionPacket.java:109`（无线收发器动作）
- `SmartWildcardSlotCircuitPacket.java:120`（样板槽手势，距离校验在取实体之后）
- （`SmartDoublingTogglePacket` 已在 fix2 一并修过 `blockExists` 前置，本条不再重复）
正确先例在仓内：`HatchActionPacket:196` 的 `blockExists` 前置。

### 二、本轮改动
1. `WirelessActionPacket.handleServer`：入口加 `blockExists` 前置（不过即拒，不触发区块加载）。
2. `SmartWildcardSlotCircuitPacket`：距离闸**前置**到 `getTileEntity` 之前 + 补 `blockExists` 前置；
   原位置的距离块删除（避免重复）。
3. 正常玩家零感知：自己的收发器/样板仓必然已加载且在身边。

### 三、验证
- 构建：BUILD SUCCESSFUL（EXIT=0），产物 `build/libs/AE2-QoL-3.34.0-fix6.jar`。
- 待游戏实测（用户执行）：① 无线频道管理、样板槽手势全部照常（核心验收）；② 伪造远坐标包不再触发区块生成（可选，服务端日志可观测区块加载行为）。

---

## 工作区决策记录 2026-10-14 (106) - **3.34.0-fix5：通配样板模板产物服务端校验——堵住伪造配方口子（P1-6）**

### 一、现象（源码实证）
`SmartWildcardRulesPacket` 服务端把客户端 NBT 里的 `TemplateIn`/`TemplateOut` **原样写进样板**
（`:256-265`），不校验产物物品是否存在、数量是否合法 —— 改包客户端可造出
"输入任意 → 输出任意（含未注册 id）"的样板交给机器执行。目标物品限玩家自己的（`:219-238`），无跨玩家面。

### 二、本轮改动（用户拍板：数量上限 21 亿）
服务端 `handleServer` 在写回前新增 `ae2qol$templateOutLooksSane(templateOut)` 校验，两条判据（都不过整包拒）：
1. **物品真实存在**：`loadItemStackFromNBT` 解析非 null 且 `getItem() != null`（伪造 id 在此被滤）；
2. **数量合法**：`Cnt`（展开时的产物数量，long，`SmartWildcardExpander.readAmount` 的消费口径）∈ [1, 21 亿]（与幽灵格上限同口径）。
被拒时 WARN 带 player（不静默）。**输入侧（TemplateIn）不做存在性校验**——输入允许通配/标签宽场景，误伤面大，
由 GT 机器"扣不到料不开工"兜底。
正常流程（NEI 真实配方如实转发）100% 通过。

### 三、验证
- 构建：BUILD SUCCESSFUL（EXIT=0），产物 `build/libs/AE2-QoL-3.34.0-fix5.jar`。
- 待游戏实测（用户执行）：① 正常走 NEI 加号推导 + 写回，全部照常（核心验收——校验不能误伤）；② 伪造未注册产物 id 的包被拒（可选）。

---

## 工作区决策记录 2026-10-14 (105) - **3.34.0-fix4：幽灵格 ×2/×8 防溢出 + 数量上限 999 → 21 亿（P1-5，用户定案）**

### 一、现象（2026-10-14 用户指正后定案）
1. **×2/×8 int 溢出**：`PatternContainer.doubleStacks` 的物品分支 `st.stackSize * factor`（顶格 2147483647×8 = −8）
   与流体分支 `fs.amount * factor` 同病——负数被写进面板格并编入样板。
2. **物品分支封顶语义错误**：用 `st.getMaxStackSize()`（物品堆叠上限如 64）当幽灵格天花板——幽灵格数量是
   **样板内容的大小**（GTNH 大并行/批处理合法到几十万~21 亿），×8 直接被卡死在 64。
3. **输入框 999 上限**：`GuiStackSizeDialog`/`GuiMergedAmount` 把合法输入卡死在 999；
   而 `MergedAmountOverlay`（计算器入口）允许 21 亿——同一功能的三个入口口径不一致。

### 二、本轮改动（用户定案：合法上限 = Integer.MAX_VALUE）
1. `PatternContainer` 新增常量 `MAX_GHOST_STACK_SIZE = Integer.MAX_VALUE`；
2. `doubleStacks` 物品分支（两处循环）：封顶 `getMaxStackSize()` → `MAX_GHOST_STACK_SIZE`，乘法改 long 中间量；
3. `multiplyFluidItem`：`fs.amount * factor` 补 long 中间量（封顶口径本就对）；
4. 两个输入框 999 → `PatternContainer.MAX_GHOST_STACK_SIZE`（与 MergedAmountOverlay 统一）；
5. 服务端 `setStackSize` 不动（只拒负数、收 0..21 亿本来就是对的——上一轮已定案）。

### 三、影响面与风险
- 正常玩家正面收益：大样板终于能直接输 21 亿、×2/×8 不再卡死也不再变负数；
- 已按"先堵溢出再放开输入"的顺序在同一提交内完成（放开当天不会再有人按出负数）；
- 服务端写入口径未动，恶意大数值行为与修复前一致（幽灵格不构成刷物）。

### 四、验证
- 构建：BUILD SUCCESSFUL（EXIT=0），产物 `build/libs/AE2-QoL-3.34.0-fix4.jar`。
- 待游戏实测（用户执行）：① 数量框输入 2000000000 → 面板格显示 21 亿内数值；② ×2/×8 顶格时不再变负数；③ ÷2/÷8 照常。

---

## 工作区决策记录 2026-10-14 (104) - **3.34.0-fix3：样板生成请求夹紧 ≤4096 + 5 秒节流——防手滑卡服/防洪水（P1-4）**

### 一、现象
`SmartPatternGenPacket.maxPatterns` 全链路无上界（`fromBytes` 原样收下；`SmartPatternGenerator.generate:146` 只护下界 ≤0→512）：
`maxPatterns=Integer.MAX_VALUE` 的包让服务端对命中 RecipeMap 的**全部**配方逐条编码样板——主线程冻结、内存峰值、装不下的 `entityDropItem` 成实体洪水。
且该包**无任何节流**（对比 apgport 的 `PacketGeneratePatterns` 有 `PatternGenerationRequestGate`）。

### 二、本轮改动（用户拍板：上限 4096）
1. `SmartPatternGenPacket`：
   - 解码期夹紧 `maxPatterns > 4096 → 4096`（客户端 UI 校验不构成防护）；
   - 新增同玩家 **5 秒节流**（`shouldProcess`，全模式统一含 dryRun，防"预览按钮被脚本狂点"等效绕过）；
   - 节流表带 1024 条上限 + 过期清理（无界增长防护）。
2. `SmartPatternGenerator.generate`：服务端兜底 `cap = (≤0 || >4096) ? 512 : maxPatterns`（与包侧同值，双端一致）。
3. 客户端 UI 不改（它本来就只护下界；服务端夹紧后超大输入自动落到 4096）。

### 三、影响面与风险
- 正常玩家唯一可感知变化：单次最多生成 4096 张（正常按几万分批，实际无感）；
- 5 秒内连点生成/预览按钮：只处理第一次（同参数），窗口过后照常；
- 不改生成逻辑/过滤/dryRun 语义/产物入包方式。

### 四、验证
- 构建：BUILD SUCCESSFUL（EXIT=0），产物 `build/libs/AE2-QoL-3.34.0-fix3.jar`；字节码核对 `MAX_PATTERNS=4096` 与 `shouldProcess` 均在包。
- 待游戏实测（用户执行）：① 正常生成一批（≤4096）照常；② 输入超大数量后单次产出封顶 4096 且不卡服；③ 5 秒内连点只出一次。

---

## 工作区决策记录 2026-10-14 (103) - **3.34.0-fix2：智能倍增开关加距离/区块双闸——堵住远程篡改他人机器（P1-3 + P1-7 同源）**

### 一、现象（源码逐行实证 + 同仓正确范式对照）
`SmartDoublingTogglePacket.applyAtCoords`（`:187-212`）允许客户端指定**维度+坐标**直接改任何 `ISmartDoublingMedium` 机器的开关：
无距离校验（世界另一头也能拨）、无归属校验（机器是谁的没人问）、且 `MODE_QUERY` 会把任意机器的开关真值回给发包者（信息泄露）。
同作者在 `SmartWildcardSlotCircuitPacket:129-136` 有现成正确范式：`getDistanceSq > 64` 拒绝，注释原话"防止构造包远程改别人机器"。
另：`getTileEntity` 在身份校验**之前**执行（P1-7 同源）——伪造远坐标包可逼服务端先做区块加载/生成。

### 二、本轮改动（applyAtCoords 入口双闸）
1. **距离闸**：`player.dimension != msg.dim || getDistanceSq(...) > 64.0D` 直接拒绝（8 格；跨维度按过远处理——正常玩法不跨维度拨开关）。查询与设置同样受限（MODE_QUERY 的信息泄露一并堵上）。
2. **区块存在性前置**：`blockExists` 先于 `getTileEntity`——伪造远坐标不再触发区块加载。
3. 被拒时记一条 INFO（player + 坐标），可定位攻击来源；不静默。

### 三、影响面与风险
- 正常玩家零感知：拨开关必然站在机器旁（打开界面时 ≤8 格）；
- MODE_CONTAINER 路径（容器内拨动）不走坐标，不受影响；
- 单机无感知；多人环境堵住"可脚本化批量篡改他人机器 + 探测他人机器状态"的口子。

### 四、验证
- 构建：BUILD SUCCESSFUL（EXIT=0），产物 `build/libs/AE2-QoL-3.34.0-fix2.jar`。
- 待游戏实测（用户执行）：① 正常打开自己机器界面拨开关照常；② 专用服上用改包客户端远坐标拨开关被拒（可选）。

---

## 工作区决策记录 2026-10-14 (102) - **3.34.0-fix1：高亮/传送目标必须属于终端所在网络——堵住"跨网络传送进他人基地"（P1-2）**

### 一、现象（源码逐行实证）
两个"传送/高亮"包在"会话 + 团队/BUILD"鉴权之后，对目标坐标只验**类型**不验**归属**：
- `HatchActionPacket.java:196-213`（自适应终端）：任意 GT 方块实体即可；
- `StockMonitorActionPacket.java:194-215`（库存统计终端）：任意贴着库存覆盖板的方块 / 任意 AE 主机（`IGridHost`）即可。
后果：拿着自己的合法终端，伪造一个"别人家 AE 设备"的坐标包，即可跨维度绕墙进入他人基地（传送）/ 对任意坐标高亮。
旧审计 fix41 A08 的**动作路径**缺口，本轮闭合（列表可见性已于 fix41 修复）。

### 二、本轮改动（两包同款"目标归属"闸）
1. `HatchActionPacket`：新增 `isTargetOwnedByNetwork(network, world, x, y, z)` —— 目标必须
   ① 在 `network.getAllHelpers()` 名单内（服务端维护的仓坐标），或
   ② 是 AE 设备（`IGridHost`）且 `IGrid.getId()` 与终端所在电网相同（AE2 1083 公开 API，同一网络 Grid 单例共享 UUID；
   终端侧网格经 `IGridProxyable.getProxy().getNode().getGrid()` 解析）。不满足即拒绝并记 INFO（限频可见，不静默）。
2. `StockMonitorActionPacket`：新增 `isTargetOwnedByTerminalNetwork(...)` ——
   覆盖板目标在 `CoverRegistry.getByNetwork(terminal.networkId)`（与 GUI 列表**同源**的服务端集合）里找坐标；
   AE 设备目标用 `terminal.resolveGrid()`（现成方法）与目标网格比 `getId()`；终端未联网时保守拒绝。
3. 正常玩家零感知：客户端列表本就只显示本网络条目，合法点击 100% 通过新闸。

### 三、影响面与风险
- 传送到"本网络之外的自适应仓"不再可能——但那种仓本来就不该出现在本网络列表里；
- 兼容 TecTech 激光仓挂在他人 AE 主机但已接入本网络的场景（走 ② 网格判等放行）；
- 单机无影响；多人/开服环境这是最实用的越权口子修复。

### 四、验证
- 构建：BUILD SUCCESSFUL（EXIT=0），产物 `build/libs/AE2-QoL-3.34.0-fix1.jar`；字节码核对两 Handler 均含新校验方法。
- 待游戏实测（用户执行，多人环境）：① 正常点列表传送/高亮全部照常；② 用改包客户端伪造他人设备坐标传送被拒（可选）。

---

## 工作区决策记录 2026-10-14 (101) - **3.33.0-fix6：ae2fc 流体样板改数量按原生口径写回——修"改完数量流体身份被毁"（P1-1）**

### 一、现象（读写字节码不对称实证）
对 ae2fc `ItemFluidDrop` 样板用中键设精确数量或 ×2/×8 后，该格流体身份被永久毁掉：
- **读侧** `getFluidFromItem`（本文件）按 ae2fc 口径读：`getString("Fluid")` + `stack.stackSize` 即毫升级数；
- **写侧** `setFluidItemAmount` / `multiplyFluidItem` 却 `fs.writeToNBT(tag)` 后 `setTag("Fluid", tag)` ——
  塞进去的是 **Compound（NBT 类型 10）**，而 ae2fc `ItemFluidDrop.getFluidStack`（实例 jar 字节码）
  `hasKey("Fluid", 8)` **只认 String（类型 8）** ⇒ 写完后读恒 null ⇒ 该格退化成"无名 drop 物品"，
  被 `AEItemStack.create` 当普通物品编进样板（机器永远凑不出料），全程无日志。

### 二、本轮改动（两个方法同修，PatternContainer.java）
`setFluidItemAmount` 与 `multiplyFluidItem` 的 ae2fc 分支改为**原生口径写回**（与实例 ae2fc 1.5.106
`ItemFluidDrop.newStack` 字节码逐条对齐）：
```java
stack.stackTagCompound.setString("Fluid", fs.getFluid().getName());  // String，非 Compound
stack.stackSize = Math.max(1, Math.min(newAmount, Integer.MAX_VALUE)); // stackSize 即数量
```
- 读侧/写侧/ae2fc 官方三方口径完全一致；
- IFluidContainerItem（真容器）分支不受影响；
- 历史已写坏的样板（Fluid 已是 Compound）：读侧 getString 得空串 → getFluidFromItem 先返回 null →
  本方法直接退出，**不会加重损坏**；坏样板需重编一张。

### 三、验证
- 构建：BUILD SUCCESSFUL（EXIT=0），产物 `build/libs/AE2-QoL-3.33.0-fix6.jar`。
- 待游戏实测（用户执行）：① 编一张 ae2fc 流体样板 → 中键改数量 → 编码后机器能正常执行（核心验收）；
  ② ×2/×8/÷2/÷8 后同样正常；③ WAILA/物品名显示流体名（不变成无名物品）。

---

## 工作区决策记录 2026-10-14 (100) - **3.33.0-fix5：PH 编程电路转写注入目标改到父类 DualInputHatch——修"从未生效"（P0-5）**

### 一、现象（日志 + 字节码双证）
`MixinPatternDualInputHatchProgrammingCircuit` 的两个 `@Inject`（`func_70299_a` / `setInventorySlotContents`，均 `require=0`）
从未命中：实例日志里该 Mixin 只有类级 `Mixing ...` 一行、**零 handler 注册行**，`grep -c wrapOnInsert` = 0。
javap 实证（PH 0.2.0p24，编译基线与实例同 jar）：`func_70299_a` 声明在**父类 `DualInputHatch:88`**，
`PatternDualInputHatch` 与中间层 `BufferedDualInputHatch` 均不声明 —— Mixin 的 `@Inject` 只匹配目标类自己声明的方法。
即：fix20 钉错了类、fix21 换名字也没用（名字对了类还是错的）。历史注记：fix21 注释里"日志实证 Mixin apply failed"实为
当年 MCP/SRG 名问题的一次失败申请记录，与本次的目标类问题叠加，导致从未生效。

### 二、本轮改动
1. `@Mixin` 目标：`PatternDualInputHatch` → **`DualInputHatch`**（方法真实声明处）。
2. 回调收窄：`instanceof PatternDualInputHatch` —— 父类的其它子类（StockingDualInputHatchME、DualInputHatchSlave 系列、
   各类输入总线等）一律原样放行，行为面与原意图完全一致。
3. `MixinPatternDualInputHatchAccess`（同为 PatternDualInputHatch 的 accessor mixin）不受影响——它注入的是**字段 accessor**，
   目标类的字段在自己的类里，继续有效（日志实证它一直正常）。
4. 其余逻辑（RETURN 注入、双名挂钩、wrapPlainPattern 早退、失败 WARN）原样保留。

### 三、影响面与风险
- 只影响装了 PH 的环境（未装 PH 本 Mixin 不加载）；
- 转写动作只在"样板被放进 PatternDualInputHatch 系仓"时发生，与原设计意图一致；
- 极端场景：若某天 PH 把 `func_70299_a` 上移/改名，本注入再次失效 —— **require=0 会静默**，建议后续把 GTNL 式注入自检推广到本 Mixin（已列入报告建议）。

### 四、验证
- 构建：BUILD SUCCESSFUL（EXIT=0），产物 `build/libs/AE2-QoL-3.33.0-fix5.jar`。
- 待游戏实测（用户执行）：① 启动日志里本 Mixin 出现 handler 注册行（`ae2qol$wrapOnInsertSrg`）；② 往 PH 样板仓放一张带 GT 编程电路的样板，确认被转写为编程器电路；③ 往 StockingDualInputHatchME 等非样板仓放电路样板，确认**不**被转写（收窄生效）。

---

## 工作区决策记录 2026-10-14 (99) - **3.33.0-fix4：MixinGuiMEMonitorable @Shadow 类型对齐 AE2 1083——救活 NEI 角标与 pin 行扩展（P0-4）**

### 一、现象（实例运行日志实证）
`fml-client-latest.log:23539`：
```
Mixin apply for mod ae2_qof failed ... @Shadow field repo was not located
in the target class appeng.client.gui.implementations.GuiMEMonitorable
```
全日志唯一一条本模组 Mixin 应用失败。后果：`NetworkInventoryCache`（NEI 网络存量/可合成角标的数据源）与合成 pin 行自动扩展**自 AE2 升级日起整体失效**。

### 二、根因（版本漂移，非代码笔误）
编译基线 AE2 rv3-beta-1050 里该字段是 `private final appeng.api.storage.data.IDisplayRepo repo`（当时的写法正确）；
实例实跑 rv3-beta-1083 已重构为 `private final appeng.client.me.ItemRepo repo`（两侧 javap 对比实证）。
Mixin 要求 @Shadow 声明类型与目标字段**精确匹配**，类型一变整个 Mixin 被拒。

### 三、本轮改动
`mixin/nei/MixinGuiMEMonitorable.java`：`@Shadow private IDisplayRepo repo` → **`private appeng.client.me.ItemRepo repo`**，
并移除已无引用的 `IDisplayRepo` import。函数体零改动——`getAEPin(int)` 由父接口 `IPinsHandler` 声明、`ItemRepo` 实现（1083 javap 已核），调用点 `:108` 不受类型变化影响。
另核对：该 Mixin 其余 3 个注入目标（postUpdate/setPinsRows/setAEPins/reinitalize）在 1083 全部健在。

### 四、验证
- 构建：BUILD SUCCESSFUL（EXIT=0），产物 `build/libs/AE2-QoL-3.33.0-fix4.jar`。
- 待游戏实测（用户执行）：① 启动日志**不再出现** `Mixin apply for mod ae2_qof failed`（核心验收）；② NEI 配方页物品格角落的网络存量/可合成角标重新显示；③ 合成界面 pin 行在产物种类多时自动扩展。
- 兼容性备忘：若将来实例 AE2 再升级，需复核本 @Shadow 类型（建议把"目标成员比对"纳入升级检查单）。

---

## 工作区决策记录 2026-10-14 (98) - **3.33.0-fix3：补电加法溢出修复（修"电网>9.2E 后机器疯狂开关机"）＋ 去掉 9.2E 显示上限（P0-3 + P2-6）**

### 一、现象（用户实测 + 精确算式复核）
`AdaptiveNetHatch.java:141` / `AdaptiveNetLaserHatch.java:142` 的补电公式：
```java
long target = Math.min(halfStore, currentStored + gridEU);   // 溢出点
long diff = target - currentStored;
```
`AdaptiveHatchHelper.getGridEULong` 把电网钳到 `Long.MAX_VALUE`（9.223e18）。用户电网实测 >9.2E 后：
`currentStored + gridEU` 环绕为负（算式复核：存量 1 → 和 = −9.22e18；存量 1000 → −9.22e18+999）⇒ `target` 负 ⇒ `diff<0` ⇒
**补电被静默跳过**，唯一例外是存量恰好为 0（0+Long.MAX 不溢出）。机器"抽干→停机→归零补满→重启→再抽干"——即用户实测的疯狂开关机。

### 二、本轮改动（用户拍板：修，并顺带去掉 9.2E 显示上限）
1. **补电算术**（两个文件同修）：改用数学等价的「剩余空间」式：
   `long headroom = halfStore - currentStored; long diff = Math.min(headroom, gridEU);`
   等价性：`min(halfStore, c+g) - c == min(halfStore-c, g)`；新式全部是"小数减小数"，永不溢出。
2. **显示上限去除**（P2-6 一并修）：
   - `AdaptiveHatchHelper` 新增 `lastGridEUBigInteger`（BigInteger 显示快照，不进 NBT——显示缓存下一 tick 即刷新）与 `getGridEUBigInteger` 已有的精确读数配套；
   - `AdaptiveNetwork.updateAllHelpers()` 统一给**全部四类仓**推送 long 快照 + BigInteger 精确值（顺带修掉 Dynamo/LaserTarget 的 WAILA Grid 行长期显示 0/陈旧值的存量缺口）；
   - `AdaptiveNetTerminal` GUI"电网蓄电"行走 `formatGridEUPrecise`（>9.22E 时按 BigInteger 格式化，如 15.80E；未超界维持旧路径显示，避免双轨不一致）；
   - 四个仓 WAILA"Grid"行统一走 `formatGridEUForWaila()`（超界走新增的 `formatEUBigInteger`）。
3. **算术路径不动**：补电/统计/tickStats 仍用 long 快照（getGridEULong 的钳制保留）——热路径零 BigInteger 代价。

### 三、影响面与风险
- 补电语义与旧式**数学等价**（仅在旧式会溢出的场景从"跳过"变为"正常补"）；
- 显示层只有"电网余额"一处走精确格式，其余数字（总输入/变化量/清空时间估算）保持 long 口径（它们的饱和是另一条 P2，未列入本批）；
- BigInteger 快照不进 NBT：客户端首帧可能短暂显示 9.22E 封顶值，下一 tick 被精确值覆盖。

### 四、验证
- 构建：BUILD SUCCESSFUL（EXIT=0），产物 `build/libs/AE2-QoL-3.33.0-fix3.jar`。
- 待游戏实测（用户执行）：① 电网 >9.2E 时机器不再周期性开关机（核心验收）；② 终端监控页"电网蓄电"显示真实值（如 15.80E）而非停在 9.22E；③ 四个仓 WAILA 的 Grid 行均有值且一致。
- 过程事故记录：编辑期间因脚本重写导致 AdaptiveNetHatch.java 一度清空，已从 git 恢复并重放全部修改；期间曾误用 Set-Content 引入 BOM/CRLF，已按坑位 #17 规程清除（终检 15 个 adaptive 文件 BOM/CRLF 全 False，diff 无行尾噪声）。

---

## 工作区决策记录 2026-10-14 (97) - **3.33.0-fix2：自适应动力仓 maxEUOutput 改回真实电压档——修"电压×安培"溢出炸多方块（P0-2）**

### 一、现象（静态审查 + GT 字节码双证）
`AdaptiveNetDynamoHatch.maxEUOutput()` 报 `Long.MAX_VALUE / 2`。GT 在
`MTEMultiBlockBase.addEnergyOutputMultipleDynamos`（字节码 offset 50-62 `lmul`、94-97 `ladd`、190-211 判据）按
「Σ(每仓 电压×安培)」累加输出预算，`totalOutput < aEU` 即 `explodeMultiblock()`。
旧值下：amps=2 → 乘积 −9.22e18（负）、amps=4 → 0 —— 都判负 ⇒ **放 ≥2A 动力仓的发电多方块每 tick 被真引爆**；
TecTech 机（`TTMultiblockBase.powerPass`）则负注入 → 机器白得 EU + 仓内 EU 变负。
**触发门槛**：`docs/ADAPTIVE_HATCH_WHITELIST.md:14` 明示 DYNAMO 槽接受 MTEHatchDynamoMulti（4/16/64/256A）。

### 二、根因定性：同族修复漏抄
同模组的 `WirelessEnergyOutputTerminal.maxEUOutput()` 在 3.25.0-fix16 已改为 `V[mTier]`（注释原话"与 GT 自己的动力仓一致"）；
`AdaptiveNetHatch.maxEUInput()` 也是 `V[helper.getCurrentVoltageTier()]`。唯独自适应**动力仓**还留着天文数字。

### 三、本轮改动（用户拍板：修；安培不设上限）
1. `AdaptiveNetDynamoHatch.maxEUOutput()`：`Long.MAX_VALUE / 2` → **`V[helper.getCurrentVoltageTier()]`**
   （tier 由 `setVoltageTier` 钳制 0..15；网络未配置时 tier=0 → `V[0]=8`，偏保守方向，不会误爆）。
2. **安培不加钳制**（用户明确选择）。算术安全复核（BigInteger 精确计算）：
   **全部 16 个电压档 × 2^31−1 安培的乘积都 < Long.MAX_VALUE**（最大即 MAX 档 2147483640 × 2147483647 = 4.61e18 < 9.22e18），
   单仓乘法在"安培不封顶"前提下依然安全；多仓累加时 Σamp×V 超界只会再次落入 GT 的"预算不足"分支（停机判定），不再产生负数误判爆点
   ——因为每仓乘积均为正数，累加只有正向溢出可能，而正向溢出需要 Σ(V×amp) > 9.2e18，即 MAX 档 × 21 亿安 × 多仓的极端组合，正常游戏不可达。
3. 体验变化：GT 侧"输出预算"从天文数字变为真实口径（电压×安培），喂不饱大机器时会**缺电停机**（GT 正常行为），不再爆炸。

### 四、验证
- 构建：BUILD SUCCESSFUL（EXIT=0），产物 `build/libs/AE2-QoL-3.33.0-fix2.jar`。
- 待游戏实测（用户执行）：① 给发电多方块放一个 4A+ 动力仓，确认不再爆炸；② 确认输出预算显示为合理数值；③ TecTech 机上不再出现 EU 白得。

---

## 工作区决策记录 2026-10-14 (96) - **3.33.0-fix1：堵住"远程炸弹包"——冲突批量提交包解码期无界分配（远程 DoS）**

### 一、现象（静态审查发现 + 字节码/协议取证）
`apgport/network/PacketResolveConflictsBatch.java` 的 `fromBytes()` 按客户端声明的 int 直接 `new int[len]`，**无任何夹紧**：
```java
int len = buf.readInt();          // 客户端可控
selectedIndices = new int[len];   // 分配先于读取
```
`fromBytes` 在 **Netty 解码阶段**执行，早于 `Handler.onMessage` 里的 `ConflictSession.get(uuid)` 会话判定 —— 恶意客户端**无需打开任何界面、无需任何会话**，发一个声明 `len=Integer.MAX_VALUE` 的包即可让服务端在解码期直接 `OutOfMemoryError`（或 `NegativeArraySizeException`）。异常抛在 FML 解码器内（`FMLIndexedMessageToMessageCodec.decode` 无异常表），失败模式为断连/堆抖动，可反复触发。

**评级依据**：这是全仓 33 个 C2S 包里唯一"远程、零前置条件、可重复"的服务端打崩点。同类解码夹紧在同通道其余 7 个包里早已存在（`RequestProvidersListPacket:117` ≤64 等），唯独此包遗漏。

### 二、本轮改动（用户拍板：上限用 360，不用 64）
1. `PacketResolveConflictsBatch.fromBytes()`：`len < 0 || len > 360` 时按**空数组**处理并直接返回，不再按声明值分配。
2. **为什么 360 够**：服务端每批冲突组数由 `ForgeConfig.MAX_CONFLICT_BATCH_SIZE = 64` 封顶（默认 6），正常客户端单包最多 64 个下标（`GuiRecipePicker.buildSubmittedSelections`，按 batchSize 构建）—— 360 留 5 倍余量，纯拦恶意/损坏包。
3. 客户端正常路径零变化：合法提交（≤64 个）不受任何影响。

### 三、影响面与风险
- 只动一个 `fromBytes()` 的分配守卫；**协议不变**（仍是 int 数组），旧客户端/新客户端互通无影响。
- 失败模式从"OOM/断连"降级为"攻击包被当空包丢弃"。
- 无存档/游戏行为变化；不需要游戏内回归（可选用：开一次冲突解决界面正常提交一批，确认功能如常）。

### 四、验证
- 构建：`JAVA_HOME=E:\java17 GRADLE_USER_HOME=C:\Users\29357\.gradle ./gradlew build --offline -x spotlessJavaCheck -x spotlessCheck`，产物 `build/libs/AE2-QoL-3.33.0-fix1.jar`。
- 产物核对：`mcmod.info` 双条目 = 3.33.0-fix1；jar 内 `PacketResolveConflictsBatch.class` 含 360 常量与守卫分支。

---

## 工作区决策记录 2026-10-14 (95) - **3.32.0-fix5：蒸汽屠宰场模块（气动刷怪笼）加入调速（专用键，默认 8）**

### 一、用户口径
用户问"蒸汽刷怪的是不是没修改啊"——确认：**蒸汽屠宰场模块**（`SteamEntityCrusherModule`，配方类型"气动刷怪笼"）在最初点名的排除名单里，本轮按用户拍板加入：**专用键 `entityCrusherMaxParallel`（默认 8，0=跟随全局）**；**信标 / 驱怪 / 飞行 / 天气 4 个保持不动**（非"产量"型）。

### 二、关键取证（决定实现方式）
1. **输入是 0 数量的刷怪笼**：配方生成器 `ExtremeExtremeEntityCrusherRecipes.java:92` 写的是 `GTUtility.copyAmount(0, spawner)` ⇒ **根本不消耗刷怪笼** ⇒ 并行/批处理**无需输入补偿**，纯倍率（与抽油同类）。
2. **它走 GT 原生 processingLogic**（`SteamEntityCrusherModule.checkProcessing:57` 调用 `setupProcessingLogic`）⇒ GT 原生批处理对它**生效**（机器自身批处理开 + 单份 <128t 时）⇒ 必须防**双重叠加**：机器自身批处理开启时本处理器**直接放行**。
3. 上游"双倍产出"判定（2% + 0.5%/同款刷怪笼，上限 34%）在 RETURN 前已掷一次 ⇒ 本处理器把该结果 ×total（n 份共享同一次判定：**均值不变、方差变大**，与其余 5 个模块同一语义）。

### 三、改动
新增 `mixin/gt/MixinSteamEntityCrusherTuning.java`（`@Mixin(..., remap=false)` + `checkProcessing` RETURN + `require=0` + `@Unique ae2qof$steamTuningApplied()`）；`SteamElevatorTuning` 加 `entityCrusherMaxParallel` + `effectiveEntityCrusherParallel()` + JSON 读写 + `hasMissingKeys` 补键清单；`mixins.ae2_qof.json` 通用段第 6 条。

### 四、验证与部署
- `build --offline -x spotless*` **BUILD SUCCESSFUL**（`EXITCODE=0`）；产物 `build/libs/AE2-QoL-3.32.0-fix5.jar`（**1,919,432 B**，SHA256 `540BC30362F6BE827A2BBE46F4A174EC5774186F61B188A0BD4CA5CE9B00C125`）；`javap` 核对：新键/新方法/标记方法/处理器均入包。
- **已部署**（2026-10-14）：旧 `【私货】AE2-QoL-3.32.0-fix4.jar` 只移不删入 `_ae2qol_jar_backup`，SHA256 一致，`mods` 内仅 1 份，实例配置未改动（首次启动会自动补出 `entityCrusherMaxParallel: 8`）。
- ⚠️ **发现并解开"备份目录消失"之谜**：`_ae2qol_jar_backup` 里的旧 jar 不是被用户删的——**另一会话的部署流程会清空/重建该目录**（本轮部署后里面只剩 prev-3.32.0-fix4）。真正的回退材料一直在 `build/libs`（3.28.0/3.29.0/3.30.0/fix1/fix2 全在）。
- **已提交并推送**：commit `e94eeca`（`7dac84f..e94eeca`，2026-10-14；随行还有另一会话的 3.31.0 / 3.32.0 系列）。

### 五、待用户实测
① 启动日志"注入自检通过（**6/6** 个模块已生效）"；② 屠宰场模块面板进度 = **6.40s**（128 tick）且日志有 `每操作 1024 份（并行 8）`；③ **不要在它上面开机器自身的批处理按钮**（开了会走 GT 原生批处理、本模组自动放行，日志有 `不再叠加`）；④ 产出含怪物掉落（带概率）与 120 mB 经验汁/份 ⇒ 单次结算量 ×(128×8)，**必须 ME 输出**。

---

## 工作区决策记录 2026-10-13 (94) - **3.32.0-fix4：实测流量换算成真正的 EU/t（修「实测是额定的 4 倍」）＋ 第二行配色/字号可读性**

### 一、现象（用户实测截图）
1. 「实测 16,777,216 EU/t」正好是「额定 4,194,304」的 **4 倍**，用户直接问"为什么实际消耗远高于额定"；
2. 列表**第二行小字看不清、颜色不清晰**。

### 二、根因（都在我们这边）
1. **流量口径错**：四个仓都在 `aTick % 4 == 0` 的节拍上采样（`AdaptiveNetHatch.onPreTick:118` 等），
   `consumed = lastStoredEU - currentStored` 是**4 tick 窗口内的增量**，却被直接当成 EU/t 存进 `realFlowEUt`
   ⇒ 恰好放大 **4 倍**（16,777,216 = 4,194,304 × 4）。动力仓/激光靶仓同理：把"每 4 tick 推给电网的累计缓存量"当成了速率。
2. **配色错**：第二行用 `EnumChatFormatting.GRAY`（§7）＋ scale 0.8 画在 MUI2 的**浅色面板**上（灰字＋小字＝对比度极低）；
   第一行主机名用 WHITE（§f）在浅底上同样发糊；`配方` 值与 `实测` 值都是红色，语义分不清。

### 三、改动
1. **换算成真正的 EU/t**：`AdaptiveHatchHelper` 新增 `FLOW_WINDOW_TICKS = 4` 与 `updateRealFlowEUt(deltaInWindow)`
   （内部 `Math.max(0, delta) / 4`），四个仓改调它 ⇒ 列表「实测」= EU/t，与「额定」「配方」同口径可比。
   修好后截图里那台 Void Miner EX III 应显示 **4,194,304 EU/t**（= 额定 = |配方|），而不是 16,777,216。
2. **浅底用深色 + 小字放大**：主机名 → BLACK；`运行` → DARK_GREEN、`待机` → GRAY；`实测` 标签 → DARK_AQUA、
   值 → DARK_RED（>0）/ DARK_GRAY（0）；第二行 `额定` 值 → DARK_BLUE、`配方` 值 → DARK_PURPLE；
   第二行高度 10 → **11**、scale 0.8 → **0.85**；行高保持 24（不牺牲可见行数）。

### 四、影响面与风险
- 只改"取值换算 + 显示"，协议/存档/绑定逻辑未动 ⇒ 可叠加在 fix3 之上（两端仍需同版本，协议在前几版已改）。
- **语义变化要知悉**：同一台机器修好后「实测」会比 fix3 小 4 倍——**那才是 EU/t**；之前的数是 4 tick 的窗口增量。
- 若某台机器实测仍明显高于额定，那说明真有并行/多配方在抽电（额定只是该类仓的额定上限），可再看 tooltip 逐仓明细。

### 五、验证与待测
- 构建：`JAVA_HOME=E:\java17`、`.\gradlew.bat build --offline -x spotlessJavaCheck -x spotlessCheck` →
  **BUILD SUCCESSFUL**（`EXIT=0`）；产物 `build/libs/AE2-QoL-3.32.0-fix4.jar`
  （**1,916,891 B**，SHA256 `DEDB0490F806E17AFB4EA34560F5D3A8362B09F09B23284549368883B2FA8008`）。
- **待用户实测 3 项**：① 在跑的机器「实测」不再 4 倍于额定（Void Miner EX III 应为 4,194,304 EU/t）；
  ② 停机仍是「待机 · 实测 0 EU/t」；③ 第二行小字在实机屏幕上看得清、标签与数值颜色可区分。

---

## 工作区决策记录 2026-10-13 (93) - **3.32.0-fix3：子仓列表改用「实测流量 + 运行/待机」（修「停机却显示巨额耗电」）＋ 面板给玩家背包留位置（修「背包遮挡 UI」）**

### 一、现象（用户实测截图）
1. 列表**最上面那台机器根本没工作，却写着 -458,752,000 EU/t**（同一行的「实测 0」才是真相）；
2. **玩家背包盖住了列表尾部**（压在子仓列表下面几行与页脚上）。

### 二、根因
1. **我把 `MTEMultiBlockBase.mEUt` 当成了"实时耗电"**。它其实是 GT 的**配方口径 EUt**（含并行/倍率），
   而且**停机后不清零**：截图里停机那台仍带着上一次运行的值（-458,752,000 ≈ 4,194,304 × 109，
   而该机器 2 个仓的额定合计只有 4,194,304 ⇒ 作为"输入"根本不可能）。
   真正回答"这台机器此刻从电网拿了多少"的是**我们自己仓的实测流量**（`AdaptiveHatchHelper.realFlowEUt`：
   输入仓 = `lastStoredEU - currentStored`，动力仓 = 发送量；停机即为 0，与截图吻合）。
   在跑的机器上二者关系也印证了这点：**实测 = 配方 mEUt × 并行数**（截图：-1,966,080 ↔ 实测 7,864,320 = ×4）。
2. MUI2 的 `ModularPanel.bindPlayerInventory()` **把玩家背包（36 格 ≈ 76–80px）画在面板内部的底部**，
   不会自动扩大面板；而我们把整块 370×280 面板填满了（PagedWidget 高 260，直到 y=264）⇒ 背包正好压在内容上。

### 三、改动
1. **主数值改成实测**：行首 = `主机名 · 【运行/待机】 · 实测 X EU/t`；第二行 = `N 仓 · 入/出 · 额定 X`
   ＋ **运行中才显示**「配方 Y EU/t」（GT 的 `mEUt`，仅作参考）；tooltip 同步。
   **GT 的 `mEUt` 不再作为"耗电"展示**，避免撒谎。
2. **运行判据**：新增 `AdaptiveHostIndex.isRunning(host)` = `host.mMaxProgresstime > 0`
   （公开字段，GT 空闲时为 0），随主机行 S2C（`HatchListSyncPacket` 增加 1 字节）。
3. **排序改按实测流量降序**（真正在干活的排前面，待机的自然沉底），相同再按 |mEUt| 降序。
4. **面板给背包留位置**：`PANEL_H 280 → 268`（也保证 1080p + GUI 缩放 4 的约 270 高可用区放得下）；
   新增 `INV_RESERVED = 80`、`PAGE_H = PANEL_H - 4 - 80 - 4 = 180`；PagedWidget 与子仓列表页改用 `PAGE_H`，
   列表高度 = `PAGE_H - 30`（约 6 行可见 + 滚动）。其余四页是 `coverChildren / height 0` 自适应，不受影响。

### 四、影响面与风险
- 协议再增一个布尔 ⇒ **两端必须同版本**（铁则不变）。
- 面板 280 → 268 会让每页可视高度从约 8 行降到约 6 行；换来的是背包不再压住内容（这是用户直接报的 bug）。
- 想按"配方口径"看数字仍然可以：运行中显示「配方」；待机时显示待机 + 实测 0，不再有假数字。

### 五、验证与待测
- 构建：`JAVA_HOME=E:\java17`、`.\gradlew.bat build --offline -x spotlessJavaCheck -x spotlessCheck` →
  **BUILD SUCCESSFUL**（`EXIT=0`）；产物 `build/libs/AE2-QoL-3.32.0-fix3.jar`
  （**1,916,157 B**，SHA256 `32FB2ECC03AE1EDE3DCB7CC03A80B6F1448749690FCABFB04CFC13C2D3DF1ECD`）。
- **待用户实测 4 项**：① 停机机器显示「待机 · 实测 0 EU/t」，不再出现巨额耗电；
  ② 在跑的机器「实测」与真实吞吐一致（可与 GTNL 能源监视器对照）；③ 列表按实测排序、干活的在上；
  ④ **背包不再遮挡列表**，且能直接拖 64 个仓进四个槽位。

---

## 工作区决策记录 2026-10-13 (92) - **3.32.0-fix2：修 3.32.0 的回归「任何能源仓都放不进槽位」+ 交付「能识别名单（含 ID）」**

### 一、现象（用户实测，紧接 fix1）
> 「重大恶心bug，任何能源仓都放不进去了，全都不能识别」

用户本来正是用 **GT/TecTech 的能源仓**来告诉终端"这一类仓的规格"，所以这条回归等于把该功能整体废掉。

### 二、根因（明确的自身回归）
3.32.0 把身份判据从鸭子类型改成**只认本模组自己的四个类**，而槽位的**放置门禁**是
`AdaptiveNetTerminal.isItemValidForSlot(aIndex, stack)`（MUI2 的 `ModularSlot` 会调用它）⇒
GT 标准能源仓（`MTEHatchEnergy`）与 TecTech 的能源族（`MTEHatchEnergyMulti` 等，它们**只 extends `MTEHatch`**）
在**放置那一刻**就被拒。方向错了：要修的是**从槽位物品读出来的取值**，不是"谁能进槽位"。

### 三、改动
1. `HatchType.isValidMTEType` 改成**按真实类别（继承关系）**，判据表（继承关系已用实例 GT jar 的 javap 核对）：
   - **DYNAMO** = `instanceof MTEHatchDynamo` ⇒ 我们 32104 + GT 分级动力仓(30–39) + TecTech `MTEHatchDynamoMulti` /
     `MTEHatchDynamoTunnel`（后两者都是 `MTEHatchDynamo` 子类）
   - **ENERGY** = `instanceof MTEHatchEnergy` ⇒ 我们 32102 + GT 分级能源仓(40–49) + GT 无线能源仓
     (`MTEWirelessEnergy extends MTEHatchEnergy`)；**或**类名链含 `tectech...MTEHatchEnergyMulti` ⇒ 覆盖
     TecTech 4/16/64安能源仓、无线能源仓、激光靶仓
   - **LASER_SOURCE** = 我们 32103 + TecTech `MTEHatchDynamoTunnel`（dump 名：256安…**激光源仓**）
   - **LASER_TARGET** = 我们 32105 + TecTech `MTEHatchEnergyTunnel`（dump 名：256安…**激光靶仓**）
   - **机械外壳仍拒收**：`MTEBasicHull extends MTEBasicTank`，既不是 `MTEHatchEnergy` 也不是 `MTEHatchDynamo`，
     类名也不在兼容表里（旧版的洞正是它靠 `maxEUInput()=V[mTier]>0` 混进来）
2. **取值保持 fix1**（我方四类用出厂额定；其它仓优先读评级字段 `maxAmperes`，没有再退 `maxAmperesIn/Out()`），
   **手改不被周期覆盖**也保持 fix1（只在槽位内容变化时重算）。
3. **新增 `docs/ADAPTIVE_HATCH_WHITELIST.md`**：用用户刷新的 `docs/dumps/metatileentity.csv` 生成的**完整可识别名单**
   （ID / 名称 / 类，按四个槽位分节）。条数：**能源 306、动力 150、激光源 84、激光靶 84**
   （激光源/靶仓同时也在动力/能源槽的继承链里，文档已注明这处重叠）。

### 四、影响面与风险
- 只动 `hatch/adaptive/HatchType.java` + 文档/指南页；`ratedAmps` 与 `updateParamsFromSlots` 逻辑未变，
  协议与存档结构未动 ⇒ 可与 3.32.0 / fix1 叠加（按铁则两端仍同版本）。
- 已知取舍：能源槽会同时接受 TecTech 激光靶仓、动力槽会同时接受 TecTech 激光源仓（继承链所致，已写进名单文档）。
- 名单由 dump 生成 ⇒ 只覆盖 dump 里存在的物品；以后整合包新增仓类时按同一规则自动落进对应槽位（判据是继承关系，
  不是硬编码 ID）。

### 五、验证与待测
- 构建：`JAVA_HOME=E:\java17`、`.\gradlew.bat build --offline -x spotlessJavaCheck -x spotlessCheck` →
  **BUILD SUCCESSFUL**（`EXIT=0`）；产物 `build/libs/AE2-QoL-3.32.0-fix2.jar`
  （**1,915,519 B**，SHA256 `1FCE122DF247B69304D185A2CCAEA0FB0AF50000EE69ECC2622CF0CA2D858859`）。
- **待用户实测 4 项**：① GT 标准能源仓/动力仓能放进对应槽位（分别读 **2A / 1A**）；
  ② TecTech 4/16/64安能源仓能放，且读 **4/16/64**（不是 5/20/80）；③ 我们自己的四个仓能放，读 **1A/1A/256A/256A**；
  ④ **机械外壳仍被拒**（槽位显示 `ULV 0V 0A`，且不改写网络里的档位/安培）。

---

## 工作区决策记录 2026-10-13 (91) - **3.32.0-fix1：四个槽位的档位/安培读错（放 1A 读成 2A、64A 读成 80A、机械外壳也被识别）**

### 一、现象（用户实测，紧接 3.32.0 之后）
1. 槽位里放「1A 的仓」→ 识别成 **2A**；
2. 放「64A 的仓」→ 识别成 **80A**；
3. **更严重**：放**机械外壳**也能被识别出"对应的电压和安培数"。

### 二、根因（全部用实例 GT jar 的 javap 字节码核对，非猜测）
3.32.0 只把**身份判据**改成了按类，**取值**仍沿用 `mte.getInputTier()/OutputTier()` + `mte.maxAmperesIn()/Out()`，
于是：
- **机械外壳**：旧判据 `maxEUInput()>0` 对 `MTEBasicHull` **恒成立**——
  `MTEBasicHull.maxEUInput()` / `maxEUOutput()` 的字节码就是 `getstatic GTValues.V; getfield mTier; laload`，
  即**返回 V[mTier]**（外壳=分级机器方块）⇒ 任何外壳/箱体都被当成能源/动力仓，档位取它的 tier、安培取默认值。
  （注：`MetaTileEntity` 本体的 `maxEUInput/Output` 是 `lconst_0`，问题出在子类覆写。）
- **1A→2A**：`MTEHatchEnergy.maxAmperesIn()` 字节码 `ldc2_w 2l; lreturn` ⇒ **GT 标准能源仓硬编码返回 2**。
- **64A→80A**：`MTEHatchEnergyMulti.maxAmperesIn()` 字节码为
  `getfield Amperes; getfield Amperes; iconst_2; ishr; iadd` ⇒ **`Amperes + (Amperes >> 2)` = ×1.25** ⇒ 64 + 16 = **80**。
  （动力侧无此问题：`MTEHatchDynamoMulti.maxAmperesOut()` 就是 `Amperes`。）
- 另外一处让用户"改了没用"的设计缺陷：`updateParamsFromSlots()` **每 20 tick 无条件重算**并 `applySettings()`，
  会把手动改的档位/安培按槽位物品的读数**打回**。

### 三、改动（按用户拍板的两条口径）
1. **取值改读"额定"**（`HatchType.isOwnClass` + `AdaptiveHostIndex.ratedAmps`）：
   - 本模组四类 → `HatchType.defaultTier/defaultAmps`（能源/动力 **1A/tier1**、激光 **256A/tier6**）。
     理由：我们的仓 `maxAmperesIn/Out()` 返回的是 `helper.getCurrentAmps()`，也就是**当前配置值**，
     而槽位读到的是 `GregTechAPI.METATILEENTITIES[<id>]` 那个**原型实例**（配置值仍是出厂初值）——
     拿它当额定值等于读了另一个变量。
   - TecTech 兼容类（激光源/靶仓）→ 物品档位 `getInputTier/OutputTier` + **评级字段 `maxAmperes`**（反射读，
     带缓存）；读不到字段才退回 `maxAmperesIn/Out()`，且**限频 WARN 不静默**。
2. **手改不再被周期性覆盖**：`updateParamsFromSlots()` 先比对四个槽位的物品指纹（注册名:meta:数量），
   **内容没变就直接 return**（不再 `applySettings()`）；内容变化才重算。
3. 拒收口径保持按类：机械外壳、GT 普通能源/动力仓、一切非认类物品**一律拒收且不写进网络**（3.32.0 已做）。

### 四、影响面与风险
- 只动 `hatch/adaptive/{HatchType,AdaptiveHostIndex,AdaptiveNetTerminal}.java`；协议、存档结构、绑定逻辑均未变
  ⇒ **可与 3.32.0 混用**（但仍按铁则两端同版本）。
- 语义变化（需要你在实机确认是否符合预期）：**本模组自己的仓放进槽位不再"照抄实例"**，而是套用该类出厂额定
  （能源/动力 1A、激光 256A）——档位/安培的最终值由你在终端控件上调整后**长期保留**。
- 反射读 `maxAmperes` 依赖 TecTech 保留该 public 字段；字段改名只会退回方法值（有限频 WARN），不会崩。
- 若 TecTech 把 `maxAmperes` 改成非 int（理论上不会），`instanceof Integer` 判断会安全退回。

### 五、验证与待测
- 构建：`JAVA_HOME=E:\java17`、`.\gradlew.bat build --offline -x spotlessJavaCheck -x spotlessCheck` →
  **BUILD SUCCESSFUL**（`EXIT=0`）；产物 `build/libs/AE2-QoL-3.32.0-fix1.jar`
  （**1,915,179 B**，SHA256 `164E9549CEB0FC7282672822A33A6FC142F9FE2EC02C68E0DB16608E3D1494BB`）。
- **待用户实测 4 项**：① 放机械外壳 → 槽位显示 `ULV 0V 0A`（被拒）且网络里的档位/安培不被改写；
  ② 放 GT 普通能源仓 → 同样被拒（不再出现 2A）；③ 放 TecTech「64安能源仓」→ 被拒（不再出现 80A）；
  ④ 放我们自己的四个仓 → 能源/动力显示 1A、激光显示 256A；随后在终端上手改档位/安培，**等 30 秒以上仍保持**（不被重算打回）。

---

## 工作区决策记录 2026-10-13 (90) - **3.32.0：自适应电网终端 —— 子仓列表按主机聚合 + 四仓检测按类 + TecTech 激光仓兼容**

### 一、现象（用户实机报障两条，对照 GTNL 的能源监视器）
1. **列表显示的是仓、不是耗电的机器主机**：GTNL 的能源监视器列的是一台台机器（带 EU/t），
   我们的「子仓列表」481 行却全叫「自适应电网仓」，右侧 EU/t 还是按网络配置算出来的额定值。
2. **四个仓的检测不对**：类型/档位/安培对不上、非本模组的同类仓被当成自己的仓、自动配置扫描范围不对。

### 二、根因（行号 + 字节码级证据）
**问题①（显示不出主机）**
- 行的名称来源（改前 `AdaptiveNetTerminal.java:186-189`）：`h.getMachineName()` 为空就退回 `h.getCachedName()`
  ⇒ 主机信息一空，显示的就是**仓自己**的名字；图标同理（`machineMetaId < 0 → cachedMetaId`）。
- 而 `machineName/machineMetaId` 的**唯一写点**是四个仓各自的 `onFirstTick`（如 `AdaptiveNetHatch.java:156-176`），
  内部调 `AdaptiveHatchHelper.findAttachedMachine`（改前 `:124-177`），它只搜内存注册表
  `MultiblockRegistry`（`:21-46`）；注册表由 Mixin 在**控制器自己的** `handleFirstTick` TAIL 填充
  （`MixinCommonBaseMetaTileEntityMultiblockRegistry.java:24-32`）。
- 结果写进 NBT（`ae2qolMMN / ae2qolMMI`，`AdaptiveHatchHelper.java:308-311 / 334-336`）且**没有任何重算路径**
  ⇒ 只要仓先 tick（区块加载顺序、结构未成型、服务器重启后先加载到仓的区块），就把**仓自己的名字永久缓存**，
  这正是 481 行全叫「自适应电网仓」的原因。
- 顺带：那一列 EU/t 是**额定值**（`V[tier] × amps`，激光 ×2），实测值 `realFlowEUt` 只用于排序。

**问题②（四仓检测）**
- 判据是**鸭子类型**（`HatchType.java:46-54`）：`DYNAMO→maxEUOutput()>0`、`ENERGY→maxEUInput()>0`、
  **`LASER_SOURCE→maxEUInput()>0`（与 ENERGY 同值）**、**`LASER_TARGET→maxEUOutput()>0`（与 DYNAMO 同值）**。
- 槽位验收（`isItemValidForSlot`，改前 `:1090-1097`）与"放入 64 个自动配置"（`updateParamsFromSlots`，改前 `:209-244`）
  都用它，且档位/安培直接从**放入物品的 MTE** 读（`getInputTier/getOutputTier` + `maxAmperesIn/Out`），
  空槽才回落默认（激光 256A/tier6）⇒ 任何 GT/TecTech 的能源/动力仓都能改写本网络同类仓的规格。
- **TecTech 激光仓的真身**（实例 GT jar 的 javap）：激光源仓 = `tectech...MTEHatchDynamoTunnel`
  （extends `MTEHatchDynamoMulti` extends `MTEHatchDynamo`）；激光靶仓 = `tectech...MTEHatchEnergyTunnel`
  （extends `MTEHatchEnergyMulti` extends **`MTEHatch`** ⇒ 它在 GT 里进的是 `mExoticEnergyHatches`，**不是** `mEnergyHatches`）。
  两者都提供 `public void setAmperes(int)`（**直接 putfield，不裁剪**）与 `public final int maxAmperes`；
  且 `Amperes` **不进 NBT**（jar 字节码里没有该键）。

**顺手发现的三个既有缺陷**
- 陈旧清理只判 `getTileEntity(...) == null`（改前 `:127-144`）⇒ ① 未加载区块的仓被当成"已拆除"直接注销（漏仓）；
  ② 不校验该位置**仍是我们的仓**（拆掉换机器后留幽灵条目）；
- 计数用 `helpers.size()`、行却按坐标去重后自增 ⇒ 两个基数不一致；
- 【定位】按 `helpers.get(msg.hatchIndex)` 取目标（改前 `HatchActionPacket.java:156-159`），
  而 `getAllHelpers()` 每次新建、注册/注销会改顺序 ⇒ 列表重建后**定位会跳到别的仓**。

### 三、改动（7 条）
1. **新增 `hatch/adaptive/AdaptiveHostIndex.java`**：一次遍历 `MultiblockRegistry.snapshot()`，用 GT 自己维护的
   `mEnergyHatches` / `mDynamoHatches` / `getExoticEnergyHatches()`（javap 确认均为 public）把仓认领到主机，
   **O(主机数)**、不依赖任何 tick 时序；没被认领的仓单独成组（未识别主机，信息不消失）。
2. `AdaptiveNetTerminal.sendHatchListSync` 改为**按主机出列**：主机名/图标**只发 MTE id**（客户端本地化解析）、
   主机耗电取 `MTEMultiBlockBase.mEUt`（带符号）、仓数（入/出）、额定与实测合计、逐仓明细（Sub）。
3. `HatchListCache` / `HatchListSyncPacket` 载荷重构为「主机行 + 明细数组」；排序按 |主机耗电| 降序、再按实测降序。
4. `HatchType.isValidMTEType` 改**按类**：四个槽位分别只认本模组四个类；激光两类额外兼容 TecTech 两个类
   （沿继承链比对**真实类名**，不形成编译期依赖）。
5. **TecTech 兼容仓的安培周期写入**：`AdaptiveHostIndex.applyCompatAmps(...)` 一次扫描同时处理源/靶两类，
   反射调 `setAmperes`、按 `maxAmperesIn/Out` 自己夹取，只在"已接入我们电网的主机"上写；
   失败限频 WARN（不静默）。挂在终端 `onPreTick` 的 20 tick 节奏里。
6. `dropStaleHelpers(...)`：维度/区块未加载 → **跳过**；已加载但该位置不再是我们的仓 → 注销并记一行 INFO。
7. `HatchActionPacket` 改**坐标寻址**（服务端按坐标重新校验方块存在）+ 传送补"可站立落点"检查；
   列表 UI 改成 24px 两行行高（8 行可见）、tooltip 逐仓明细。

### 四、影响面与风险
- **两份网络协议都改了**（`HatchListSyncPacket`、`HatchActionPacket`）⇒ **客户端与服务端必须同版本**（本项目铁则）。
- 每 20 tick 多 1~2 次主机反查（O(主机数)）；旧的 `onFirstTick` 解析是**每个仓各扫一次注册表**（O(仓×主机)），
  所以这次是净改善。481 仓规模的实机开销由用户实测确认。
- TecTech 写入的已知代价（**已与用户确认接受**）：档位写不了（由物品决定）；周期写入会覆盖玩家在 TecTech GUI 里的手动安培。
- GT 若改掉 `mEnergyHatches` 等公开字段名会在**编译期**失败（不是静默失效）；`getExoticEnergyHatches()` 读取异常会限频 WARN。
- 旧 NBT 缓存字段（`ae2qolMMN / ae2qolMMI`）保留但不再参与显示（老存档兼容，不做清洗）。

### 五、验证与待测
- 构建：`JAVA_HOME=E:\java17`、`.\gradlew.bat build --offline -x spotlessJavaCheck -x spotlessCheck` →
  **BUILD SUCCESSFUL**（`EXIT=0`，无管道取码）；产物 `build/libs/AE2-QoL-3.32.0.jar`
  （**1,913,711 B**，SHA256 `585371C831838F3FD89A72505C08691124851869A87D3130C39FDD337CD33601`）。
- 产物核对：`AdaptiveHostIndex` 入包；`javap` 确认新的行模型字段与 `HatchActionPacket` 坐标构造器；
  包内 mcmod 版本 = 3.32.0；两份 lang 含 9 个新键；文本文件无 BOM。
- **待用户实测 7 项**：① 子仓列表出现主机名/图标 + 主机耗电；② 同一主机的多台仓合成一行且合计正确；
  ③ 认不出主机的仓显示「未识别主机」而不消失；④ 四个槽位放 GT 普通能源/动力仓被**拒绝**、放我们四个仓被接受且档位/安培正确；
  ⑤ TecTech 激光仓出现在统计里且安培被写入（注意会覆盖它在 TecTech GUI 里的手动值）；
  ⑥【定位】定位到主机、传送落在可站立位置；⑦ 拆掉仓后行消失，重进存档后行名不再退化成仓名。

---

## 工作区决策记录 2026-10-09 (89) - **3.31.0：库存统计终端 —— 专用服中文名 + 目标真图标 + 左侧竖排双页**

### 一、现象（用户实机报障三条；服务器 = 用户自建的云服务器）
1. **专用服上目标名是英文**：同一存档单机中文、上服英文；关键判据——**同一服务器上 AE2 自己的界面仍是中文**。
2. **行里没有图标**：终端行从来只有文字（名称/阈值），用户要求补图标，且**流体必须是真流体贴图**。
3. **UI 太挤**：行高 14px、面板 340×244、一行硬塞「名称 + 数值 + 高亮 + 传送」。

### 二、根因（字节码级证据，非猜测）
- **服务端定稿**：`StockMonitorTerminalGui.collectEmitterRows` 在**服务端**求值 `getEmitterLabel()` → `config.getDisplayName()`。
  实例 AE2 jar 字节码：`AEItemStack.getDisplayName()` → `Platform.getItemDisplayName(getItemStack())`，并把结果
  `AEItemDef.setDisplayName(...)` **缓存**；`AEFluidStack.getDisplayName()` → `Fluid.getLocalizedName()` → `StatCollector`
  （Forge universal jar 内是混淆名 `dd.a`）。
- **覆盖板更彻底**：`CoverRegistry.CoverEntry.updateFrom` 只存 `slot.monitorTarget.getDisplayName()` 这个**字符串**
  （改前 `CoverRegistry.java:236`），随 `CoverRow.targetName` 原样下发。
- ⇒ 专用服的语言表只有 en_US，客户端拿到的自然是英文。我们自己的界面文字走 `IKey.lang`、在客户端解析，所以是中文
  —— 与用户观察完全吻合，也解释了"AE2 自己的界面同服是中文"。

### 三、改动（9 条）
1. **行快照改传本体**：`EmitterRow`/`CoverRow` 新增 `icon`(ItemStack，`ByteBufUtils.writeItemStack/readItemStack`) 与
   `fluidName`(UTF8 流体注册名)；显示名改由客户端 `targetLabel()` 解析（物品 `ItemStack.getDisplayName()`／流体
   `Fluid.getLocalizedName()`／老档无本体时退回旧字符串）。**不能改用发 `IAEStack`**：它的 `getDisplayName()` 会把
   服务端算出的名字写进 `AEItemDef` 缓存。
2. **图标**：`ItemDrawable` / `FluidDrawable`（真流体贴图）。**不用** `IAEStack.getItemStackForNEI()`——装了 AE2FC 时
   它返回的是流体包体/容器物品。注意 `GuiDraw.drawItem` 按 `w/16, h/16` 缩放 ⇒ 图标控件必须正好 16×16，
   行内居中靠 `Flow.row().crossAxisAlignment(Alignment.CrossAxis.CENTER)`。
3. **左侧竖排双页**：`PagedWidget.Controller` + `Flow.column()` 内 `PageButton(i, ctrl).tab(GuiTextures.TAB_LEFT, …)`
   （范式 = 本仓 `AdaptiveNetTerminal.java:550-582`）；页签文字用 `overlay(IKey…alignment(Center).scale(0.8F))`
   （`PageButton` 没有文字 API，但它继承 `Widget`，`Widget.overlay(IDrawable...)` 存在）。
4. **尺寸**：面板 380×252、行高 24、列表 328×192（8 行可见 + 滚动）。**为什么不给 10 行**：MUI2 面板不滚动，
   1080p + GUI 自动缩放(=4) 的可用区只有 480×270，300 高会被裁。**行宽必须等于列表视口宽（`LIST_W - 8`）**：
   第一版写成 `ROW_W = LIST_W` ⇒ 行比视口宽 8px，最右侧【传送】按钮被裁掉一截（自查时发现并修正：
   `ROW_W = LIST_W - 8 = 320`，名称/数值相应调成 146 / 90 以对齐宽度预算 16+146+90+30+30+8）。
5. **"记住上次选择"**：`StockMonitorTerminal` 新增 NBT 键 `UiPage` + `getUiPage/setUiPage`（越界夹回、setter 内
   `markDirty`）；GUI 用 `IntSyncValue(...).allowC2S()`：`PagedWidget.onPageChange` 回写，
   `syncValue.setChangeListener(...)` 在 S2C 存量到达后补一次切页（同步值晚于控件构建）。
6. **覆盖板本体入库**：`CoverEntry` 新增 `targetItem` / `targetFluidName` / `slotIndex`；`refreshOnlineStatus()` 改为
   `findCover(...)` 拿到覆盖板后，对"区块已加载 + 有目标 + 尚无本体"的老条目补写一次（`identityBackfillTried` 每会话一次，
   避免每次刷新都 `markDirty`）。**为什么必须在这里补**：覆盖板没有 AE 网格时 `doCoverThings`
   （`StockMonitorCover.java:84-92`）提前 return、不会走 `upsert`，只靠 upsert 补不齐。
7. **槽位口径修正**：编辑面板按行携带的 `slotIndex` 写入（旧实现固定 slot 0，而行显示的是"第一个非空槽"，
   多槽覆盖板会出现"看的是 A、改的是 B"）。
8. **排序键**换成语言无关的 `getEmitterSortKey`（旧实现按服务端英文名排序，客户端显示中文时行序看着是乱的）。
9. **性能**：行快照值语义比较新增 `stackKey(ItemStack)`（Item 注册名 + meta + NBT 哈希）——`ItemStack` 没有值语义
   equals，直接用对象身份会让 20 tick 节流短路失效、变成每 tick 发包。

### 四、影响面与风险
- 只动 `terminal/` 三件 + 两份 lang + 两份指南页；**未触碰** `cover/stockmonitor/` 的覆盖板逻辑与其 GUI
  （注册表扩展是唯一交叉点，`StockMonitorCover` 一行未改）。
- 旧存档：旧条目无新字段 ⇒ `readFromNBT` 得到 null/空 ⇒ 照旧显示旧字符串名；区块加载后自动补写本体。
  **不崩、不丢数据、无需迁移代码**。
- **待实机确认（本仓无先例）**：① `PageButton.overlay` 的中文是否按预期居中；② `PagedWidget` 页内嵌
  `DynamicSyncedWidget` 时两页列表是否都能刷新/滚动；③ 页签"记住上次选择"在**首次打开**是否直接落在上次那页
  （依据见 skill 坑位 24，本轮按设计约束处理）。
- 两个列表的同步处理器都在 `build()` 里**无条件注册**（skill 坑位 21 的硬要求）。
- **红线全部保留**：覆盖板"只列本终端所连网络"（含"另有 N 个已隐藏"）、高亮/传送的会话 + BUILD 鉴权、
  列表 20 tick 节流与行快照值语义、阈值/模式仍只在服务端 setter 里校验后写入。

### 五、验证与待测
- 构建：`JAVA_HOME=E:\java17`、`.\gradlew.bat build --offline -x spotlessJavaCheck -x spotlessCheck` →
  **BUILD SUCCESSFUL**（`GRADLE_EXIT=0`）；产物 `build/libs/AE2-QoL-3.31.0.jar`
  （**1,898,047 B**，SHA256 `C8FCD38E2F736795B2299CA57613830779B0FA22084A4CF071423B28CBC512C0`）。
- 产物核对（解包到**临时目录**，未落工作区根）：`StockMonitorTerminalGui$EmitterRow/$CoverRow/$CoverScan` 均入包；
  `javap` 确认 `getUiPage/setUiPage/NBT_UI_PAGE`、`slotIndex/targetItem/targetFluidName/hasTargetIdentity`、
  `targetLabel/stackKey/iconWidget/pageTab/selectedSlot`；包内 `mcmod.info` 两处版本 = 3.31.0；
  两份 lang 都含 `ae2_qof.terminal.page.emitters|covers`；指南页为新版；两份文本文件无 BOM。
- **实测结果：用户自行部署到客户端 + 云服务器后反馈「没啥问题了」，上列 7 项验收全部通过**（2026-10-09）：
  ① 专用服两页都显示中文名；② 物品/流体图标都出现（流体是真流体贴图）；③ 两页都能滚动、行高合适、页签文字可读；
  ④ 页签记住上次选择（重开界面/重登仍是上次那页）；⑤ 旧存档覆盖板加载区块后自动变中文 + 图标；
  ⑥ 高亮/传送、阈值/模式编辑仍正常；⑦ 未接网覆盖板显示灰字 [OFF]、图标留空。
- **部署归属**：**AI 本轮未触碰任何实例 `mods/`**，部署是用户自行完成的（"客户端/服务端同版本"这一条因此由用户自行保证）。
  用户拿到的应是本轮最终产物 `C8FCD38E…`；若误用更早的 `4F1FA4E1…` 那份，右端【传送】会被裁掉 8px
  （行宽 8px 越界，已在最终产物里修掉）。
- **既有不一致（非本轮引入）已在 `b4a36e0` 修掉**：仓库根 `mixins.ae2_qof.json` 原先缺 5 条
  `gt.MixinSteam*Tuning`（来自 3.29.0 那一轮），两份已恢复**逐字节一致**（43 条）。进 jar 的一直是
  `src/main/resources` 那份，运行时从未受影响。

---

## 工作区决策记录 2026-10-08 (88) - **3.30.0-fix2：抽油默认并行 64 → 8**

- 用户口径：「给我改成默认 8，而不是 64」。
- 改动：`SteamElevatorTuning.oilDrillMaxParallel` 默认值 `64 → 8`（连同写进配置的注释文案）⇒ **全新安装 / 配置里没有该键时**，抽油 P=8（约 640,000 L/s 原油、每 6.4 s 落地约 4.10M L）；全局 `moduleMaxParallel` 仍为 1。
- **实例现状**：用户的 `config/ae2_qof/gtnl_steam_elevator.json` 里**已经写着 `"oilDrillMaxParallel": 8`**（**文件值优先于代码默认**），因此实例生效值与本次新默认一致，**无需改动实例文件**。
- **历史口径不回改**：本 CHANGELOG 的 (86)(87) 条目按当时事实保留（3.30.0 时默认确为 64），版本演进以本条目为准。
- 验证：`build --offline -x spotless*` **BUILD SUCCESSFUL**（`EXITCODE=0`）；产物 `build/libs/AE2-QoL-3.30.0-fix2.jar`（**1,889,461 B**，SHA256 `1455DE5AB76B2097E00F0C0F4FB2B5CDCDDD878314608D70CECEAC5F5EB98928`）。
- **已部署**（2026-10-08）：旧 `【私货】AE2-QoL-3.30.0-fix1.jar` 只移不删入 `_ae2qol_jar_backup`，新 `【私货】AE2-QoL-3.30.0-fix2.jar` 复制到位、SHA256 一致、`mods` 内仅 1 份。**未提交**。

---

## 工作区决策记录 2026-10-08 (87) - **3.30.0-fix1：配置缺少新增键时自动补写（修"抽油的 P 看不到/改不了"）**

### 一、现象与根因
用户问"抽油模块的 P 不能修改吗"。**不是不能改，而是配置文件里根本没有这个键**：实例那份 `gtnl_steam_elevator.json` 是 **3.29.0** 生成的（当时不存在 `moduleMaxParallel` / `oilDrillMaxParallel`），而本模组的加载器**只读不补写** ⇒ 新键不会出现在文件里，用户打开文件看不到、自然以为改不了。
另有一个**优先级陷阱**要一并说清：抽油走 `oilDrillMaxParallel`（默认 64），**改全局 `moduleMaxParallel` 对抽油无效**；要让抽油跟随全局，把 `oilDrillMaxParallel` 写成 `0`。

### 二、改动
`gtnl/SteamElevatorTuning.java`：`reload()` 解析后调用 `hasMissingKeys(o)`，缺任一"已知键"（17 个）就用**当前已加载值**补写回文件（`writeDefaults()`，值保持用户原值不变），并刷新 `lastMtime` 避免重复触发。版本 `3.30.0 → 3.30.0-fix1`。

### 三、验证与部署
- `build --offline -x spotless*` **BUILD SUCCESSFUL**（`EXITCODE=0`）；产物 `build/libs/AE2-QoL-3.30.0-fix1.jar`（**1,889,464 B**，SHA256 `4FE74818A8FBAE56439DBE2D5A438EC4C9EBE2C88187759C6A6185BE498C423D`）。
- **已部署**（2026-10-08）：旧 `【私货】AE2-QoL-3.30.0.jar` 只移不删入 `_ae2qol_jar_backup`，新 `【私货】AE2-QoL-3.30.0-fix1.jar` 复制到位、SHA256 一致、`mods` 内仅 1 份，**实例配置未改动**。
- 下次启动后：配置文件会自动补上 `moduleMaxParallel`（1）与 `oilDrillMaxParallel`（64），日志有 `配置缺少新增键，已补写（值保持原样）`。
- **未提交**。

### 四、想立刻改 P 的两种方式
1. **不等重启**：现在就在 `config/ae2_qof/gtnl_steam_elevator.json` 里**手动加一行** `"oilDrillMaxParallel": 8,`（热加载约 1 秒生效，设 `0` 即跟随全局）。
2. **等 fix1 启动后**：键会自动出现在文件里，直接改数字即可。

---

## 工作区决策记录 2026-10-08 (86) - **3.30.0：蒸汽楼梯「每 tick 并行份数 P」旋钮（唯一能提高"每秒产出"的开关）**

### 一、用户口径
实测反馈"感觉还是不够快"。取证结论：**当前设计（单份 1 tick + 批 n）的每秒产出天花板 = 1 配方/tick = 20 份/秒**——因为一次操作时长 = n tick、产出 = n 份 ⇒ n/n = 1 份/tick。**把 `batchSize` 调大不会变快**，只会变成"每 51 s 交 1024 份"（每秒产出不变，仅操作频率下降）。⇒ 唯一能提高"每秒产出"的是**并行 P（每 tick 处理 P 份）**。用户拍板：**先实现旋钮、默认 P=1（不改现状）**，且**严格按 P 倍扣材料**。

### 二、改动
- `gtnl/SteamElevatorTuning.java`：新增配置 `moduleMaxParallel`（默认 1，范围 1~1024）+ `effectiveParallel()`（总开关关闭时恒 1）+ `consumeJellyBatchesDeplete()`（育种按上游 `depleteInput` 方式批量扣）。
- 5 个 mixin：抗卡顿闸门通过后计算 `total = n + 追加份数`；**产出一律按 `total` 放大**，输入按 `(n×P − 1)` 份实扣；**时长仍按 n** ⇒ 检查频率 20/n 与闸门判定**都不受 P 影响**（并行只改"每 tick 干几份"，不改"多久检查一次"）。
  - 抽油（无输入）：`total = n×P`，纯倍率；
  - 蜂箱 / 温室 / 矿处 / 育种：P>1 时逐份实扣蜂王浆/水/矿石，**扣不满就按实得份数产出**（严格配平，不白送）。
- 版本 `3.29.0 → 3.30.0`（新增能力 + 新配置键；保持已部署验证过的 3.29.0 产物可区分）。

### 三、效果（抽油 III，原油；材料无输入 ⇒ 纯加速）
| P | 每秒产出 | 每操作产出（128 t 一次） |
|---|---|---|
| 1（默认，= 3.29.0 行为） | 约 80,000 L/s | 512k L |
| 8 | 约 640,000 L/s | 4.10M L |
| 16 | 约 1.28M L/s | 8.19M L |

其余 4 类模块吞吐 ×P，**材料消耗同步 ×P**。

### 四、验证
- `build --offline -x spotless*` **BUILD SUCCESSFUL**（`EXITCODE=0`）；产物 `build/libs/AE2-QoL-3.30.0.jar`（**1,889,152 B**，SHA256 `0515DA9A599DD2EC51D5D8E1012A54C2933B0D4518061DE87A19C31B0D0F1E02`）。
- 产物 `javap` 核对：`moduleMaxParallel` / `effectiveParallel` / `oilDrillMaxParallel` / `effectiveOilDrillParallel` / `consumeJellyBatchesDeplete` 齐全，5 个 mixin 的 `ae2qof$…` 标记与处理器仍在。
- **抽油单独一个覆盖键 `oilDrillMaxParallel`（代码默认 64）**：需求方口径是"抽油拉高、其余留 1"，但 `moduleMaxParallel` 是全局键 ⇒ 用**代码默认值**实现该意图，**用户的配置文件一行都不用动**（配置里写 0 即跟随全局）。其余 4 类要 ×P 会 ×P 吃材料，故默认仍是 1。
- **已部署**（2026-10-08）：旧 `【私货】AE2-QoL-3.29.0.jar` 只移不删进 `mods\_ae2qol_jar_backup\prev-…`，新 `【私货】AE2-QoL-3.30.0.jar` 复制到位，本地/实例 SHA256 一致，`mods` 内仅 1 份，**实例配置文件未改动**。**未提交**。

### 五、风险
- **单次结算量 ×P**（P=16 时抽油一次落地 8.19M L）⇒ 必须用 **ME 流体/物品输出**，否则溢出或卡机风险显著上升。
- P>1 时材料 ×P；供料不足会按实得份数降级（不会白送），日志会打印"并行 P"。

---

## 工作区决策记录 2026-10-08 (85) - **3.29.0：GTNL 蒸汽楼梯（Steam Elevator）模块调速 + 批处理（单份 1 tick，每 6.4 s 128 份）**

### 一、用户口径（本轮定稿）
「把这几个模块默认速度超频到 **1 tick**，然后开批处理，**固定 6.4 s 一次**，相当于每 6.4 s 完成 **128 次配方**」；
蒸汽走 **`steamFollowsSpeed=false`**（蒸汽/t 不随速度变化）；输入不足时**自动降级**（能供几份跑几份，不卡机不空转）；
注入失败一律**不崩**（全部 `require=0`），且**不做版本白名单**（改用"注入自检 + 两级行为指纹"把失效变可见）。

### 二、范围（只动这 5 类；Beacon / MonsterRepellent / Flight / Weather / EntityCrusher **一律不动**）
`SteamOreProcessorModule`、`SteamApiaryModule`、`SteamGreenhouseModule`、`SteamBeeBreedingModule`、`SteamOilDrillModule`(I/II/III)。

### 三、关键语义证据（决定实现方式，均来自参考源码 + 实例字节码）
1. **批处理不放大 EUt**：GT 先按 pre-batch 并行算 EUt（`GTNLParallelHelper:655-656`），之后才加份数、**只拉伸时长**（`:658-675`）⇒ 本实现**不把份数乘进 `lEUt`**（否则会多烧 n 倍蒸汽）。
2. **单份时长 ≥128 tick 不触发批处理**（`GTNLParallelHelper:659` 判 `duration < MAX_BATCH_MODE_TICK_TIME`）⇒ 不改时长时，Apiary(6000)/育种(12000)/抽油(400~1200)/矿处(200~640) **都不会触发**；"提速"只能靠压单份时长。
3. **输入补偿按"逐份尝试"而非"先算余量"**：这 5 个模块各自用不同方式取料（Apiary 直接改 `ItemStack.stackSize`、温室直接改 `FluidStack.amount`、育种走 `depleteInput`、矿处改 `ore.stackSize`），且本模组**没有** forestry / cropsnh / fastutil 编译依赖 ⇒ 采用"扣成功一份算一份"，天然实现自动降级，并规避全部外部类型。
4. **矿处的水/润滑剂不做额外扣减**：`SteamMultiMachineBase.depleteInput(FluidStack,*)`（`:670-715`）**只遍历蒸汽输入仓**，而水/润滑剂进不了被锁定的蒸汽仓 ⇒ **上游本来就没真正扣过**（只当并行上限条件读）；本实现保持上游行为。
5. **抽油输出容量夹紧默认关闭**（`oilDrillOutputClamp=false`）：ME 流体输出仓在 `mOutputHatches` 的容量语义不可靠，硬夹紧会把 ME 玩家的批处理**静默降成 n=1**（与目标相反）。需要严格护仓时可显式打开。

### 四、改动（新增 6 个文件 + 2 处接线 + 版本）
- 新增 `gtnl/SteamElevatorTuning.java`：独立配置 `config/ae2_qof/gtnl_steam_elevator.json`（热加载，缺文件即写默认值）、批处理/时长/蒸汽数学、逐份输入补偿、启动自检、两级指纹、一次性日志。
- 新增 5 个 mixin（`mixin/gt/`）：`MixinSteamBeeBreedingTuning` / `MixinSteamOilDrillTuning` / `MixinSteamApiaryTuning` / `MixinSteamGreenhouseTuning` / `MixinSteamOreProcessorTuning`。全部 `@Mixin(..., remap=false)` + `@Inject(method="checkProcessing", at=@At("RETURN"), require=0)` + `@Unique ae2qof$steamTuningApplied()` 标记方法。
- `mixins.ae2_qof.json` 通用段登记 5 条（**必须放通用段**：服务端也要生效）。
- `MyMod.preInit` → `SteamElevatorTuning.init(configDir)`；`MyMod.postInit` → `selfCheck()`。
- 版本 `3.28.0` → **`3.29.0`**（新增功能，按版本规则升 0.1）：`gradle.properties` + `mcmod.info`（两处，均无 BOM）。

### 五、验证
- `build --offline -x spotless*` **BUILD SUCCESSFUL**（`EXITCODE=0`；无管道取码）；首轮编译仅 1 个真实错误（漏 `SteamMultiMachineBase` import，4 处）已修。
- 产物 `build/libs/AE2-QoL-3.29.0.jar`（**1,887,873 B**，SHA256 `66A9D208D1A4A1CB44DC734B426E5B2CCA32B9621961349145B59772D9A1DFCC`）。
- 解包核对：6 个新类均入包；jar 内 `mixins.ae2_qof.json` 含 5 条蒸汽条目；`javap` 确认标记方法 `ae2qof$steamTuningApplied()` 与处理器 `ae2qof$tuneApiary(CallbackInfoReturnable<CheckRecipeResult>)` 齐全。
- **出包前的三处抗卡顿/开销修正（用户口径："我最初就是为了减少加速火把带来的卡顿"）**：
  1. **抗卡顿闸门 `minBatchesToApplyTuning`（默认 8）**：只有能凑够 ≥8 份时才应用"1 tick + 批处理"；凑不够就**完全不改**（保持上游时长/蒸汽/产出）并 WARN 一次。**为什么必须有**：本方案靠"合并操作"降卡顿——一次操作 n 份 ⇒ `checkProcessing` 频率 = 20/n 次/秒；若供料不足而降级到 n=1，会退化成**每 tick 一次配方检查**（Apiary 上游是每 6000 tick 一次），**比改前更卡**。设计原则改为：**宁可不提速，也不提高检查频率**。
  2. **产出超堆不切叠**：原按 64 切叠是错的——GT 自己的并列产出就是"一个超大堆"（`ParallelHelper.addItemsLong:633-641` 只在 >`Integer.MAX_VALUE` 时拆），输出仓 `MTEHatchOutputBus.storePartial:185-216` 会逐槽自拆；按 64 切会把 5 个堆变成**上万个 ItemStack**，反而放大输出路径开销。已改为与 GT 一致（单堆，仅按 `Integer.MAX_VALUE` 夹紧）。
  3. **热路径反射缓存 + 批量扣减**：`ALL_PROCESSABLE` 反射句柄缓存（原每批次每物品都 `Class.forName`+`getField`+`getMethod`，128 份级下每次操作上万次反射）；矿石/蜂王浆改「一次取列表 + 批量实扣」（`consumeOreBatches`/`consumeJellyBatches`，每份必须凑齐才扣），不再每份重建输入列表。
- **给玩家的警告**：不要在这些模块上再叠加**加速火把/时间之瓶**——那会把"每 6.4 s 一次操作"重新变回高频操作 + 高频结算，等于把本改动省下的开销又加回去（且 NH-Utilities 的加速是直接改写 `mProgresstime`，会跳过 tick 上的推进与结算）。

### 六、影响面与风险
- 只改"时长 / 蒸汽 / 份数"三个量，**不碰产出逻辑、概率、模式、NBT**；旧存档可逆；config 文件不存在时取默认。
- **默认即开启**（用户要求"方便自用"）⇒ 装上后吞吐 = 原单份时长倍数（Apiary ×6000、育种 ×12000、温室 ×100、抽油 ×1200/600/400、矿处 ×(20~640)×并行），**材料消耗速率同步上升**；要回到上游行为把 `enabled` 设为 false。
- **蒸汽/t 与改动前完全相同**（不联动），缓冲续航不变。
- **TPS**：每 6.4 s 一次操作（操作频率 ÷128）是降卡顿来源；单次结算 128 份产出属集中尖峰，建议输出走 ME 总线。
- `require=0` ⇒ 注入失败**不崩**，但必须靠启动日志确认（`[AE2QoL] SteamElevator 调速: 注入自检...`）。
- 未做（保留在设计稿）：`moduleMaxParallel` / 电压超频放开 / 缓冲倍率 / 分配周期 / 配方 OC 上限等项目，见 `docs/GTNL_STEAM_ELEVATOR_DESIGN.md` §3.3。

### 七、部署（2026-10-08）
按部署铁则执行：① 部署前用**精准判据**（命令行含实例路径 / `launchwrapper` / `net.minecraft`）确认无游戏进程（当时的两个 java 进程是构建工具，命令行不含上述特征）；② 旧 `【私货】AE2-QoL-3.28.0.jar` **只移不删** → `mods\_ae2qol_jar_backup\prev-【私货】AE2-QoL-3.28.0.jar`；③ 复制新 jar 为 `【私货】AE2-QoL-3.29.0.jar`（保留实例的 `【私货】` 命名约定）；④ SHA256 比对一致（`66A9D208…DFCC`，1,887,873 B）；⑤ `mods` 内 AE2-QoL jar **仅 1 份**。**未提交、未推送**（需另行授权）。**回退方式**：把 `prev-【私货】AE2-QoL-3.28.0.jar` 移回 `mods` 并移除新 jar；或运行期把 `config/ae2_qof/gtnl_steam_elevator.json` 的 `enabled` 设为 `false`。**注意**：客户端与服务端必须同版本；jar 只在启动时加载，需重启游戏。

### 八、待用户实测
① 启动日志出现"注入自检通过(5/5)"；② 5 个模块面板里 Waila/机器的 `maxProgress` = 128（或按输入降级的份数×1）；③ 蒸汽/t 与改前相同；④ 供料不足时降级为 1 份并只 WARN 一次；⑤ 矿处的水/润滑剂行为与改前一致（本就不扣）。

---

## 工作区决策记录 2026-10-08 (84) - **3.28.0：停用多线程引擎（只保留并行与速度）+ 隐藏线程 UI + 删并行诊断噪音**

### 一、用户口径（本轮定稿）
> "你把线程相关的也**全部删掉**吧，**仅仅保留并行和速度**"；
> 追问后拍板：**(b) 只停用与隐藏、代码保留**（不做物理删除）｜旧存档线程字段**忽略即可**｜版本 **3.28.0**｜顺手**删掉并行诊断噪音**。

### 二、只读取证（总闸只有一处，证据带行号）
| 环节 | 位置 | 事实 |
|---|---|---|
| **总闸** | `hatch/AE2MaintenanceHatchUniversal.java:169-170` `getEffectiveThreads(){ return Math.max(1, Math.min(userThreads, getMaxThreadsForLevel())); }` | 线程数唯一出口 |
| **引擎开关** | `hatch/thread/Ae2qolThreadEngine.java:192` `isEnabled(){ return hatch != null && hatch.getEffectiveThreads() > 1; }` | **>1 才启用** |
| **混入入口** | `mixin/gt/MixinMTEMultiBlockBase.java:267`（`doCheckRecipe` HEAD，`:271` 判 `!isEnabled()` → 走 GT 原逻辑）、`:360`（`incrementProgressTime` HEAD，`:365` → `clearAll()`） | 多线程行为全部经此 |
| **必须保留** | 同文件 `:140-141` `ae2qol$acceptSuperDynamo` | 无线输出终端的动力仓绕过，与线程无关 |
| **UI/同步值** | 同维护仓 `:271+` 线程页 builder；`ae2qol_threads_*` 在 `:310-317 / :331 / :336` | 隐藏即不再注册 |
| **常驻开销** | `CommonProxy.java:259-260` 注册 `ThreadStatusTicker`（每 10 tick 全量广播） | 停掉注册即无开销 |

### 三、改动（**零删除**，全部保留代码）
1. **停用**：`getEffectiveThreads()` **恒返回 1**（注释写明用户决定与恢复方法）⇒ `isEnabled()` 永久 false ⇒ 全部多线程分支失效，机器回到"**单次配方 + 设定并行**"。
2. **隐藏线程 UI**：不再构建线程页（`buildThreadsPage` 保留并标注"不再被调用"）⇒ 其内 `ae2qol_threads_*` 同步值**不会注册**；
   左侧标签条**移除线程页签**、参数页**删除"线程数"输入框**；并行页与速度页一字未动。
3. **去常驻开销**：`CommonProxy` **不再注册** `ThreadStatusTicker`（原行注释保留 + 恢复说明）。
4. **删噪音**：`mixin/gt/MixinProcessingLogicSpeed.java:128` 的"并行设定诊断"注入**整段注释掉**（原实现保留备查）；
   **并行逻辑本身一字未动**。
5. **保留**：并行/速度设定（含 15 级电路板表）、`ae2qol$acceptSuperDynamo`、无限元件/自动上传等全部非线程功能。
6. **存档兼容**：`userThreads` 照常读写、**不清洗不改写**（用户口径"忽略即可"）。

### 四、验证（待回填）
- 构建与产物：待回填。

## 工作区决策记录 2026-10-08 (83) - **3.27.0：并入上游 AE2InfinityCell 1.0.5（修 Apeiron 无限元件契约崩溃）+ IO 端口改轮询实现**

### 一、现象（用户实机，2026-10-08 10:53–10:54，单机集成服）

三份 crash-report：`10.53.29` / `10.54.01` / `10.54.52`。前两份是**同一个**崩溃；`10.54.52` 的顶层是另一回事（见「六」）。
死亡链（原始报告行号）：

```text
TileDrive.powerRender → getCellStatus → InfinityCellHandler.getStatusForCell
  → InfinityCellStorage.loadFromDisk → NoClassDefFoundError: .../storage/InfinityCellRecord
Caused by: ClassNotFoundException: Exception caught while transforming class ...InfinityCellRecord
Caused by: MixinApplyError: Mixin [mixins.apeiron.json:aeinfinitycell.storage.InfinityCellRecordBigMixin from mod apeiron] FAILED during APPLY
Caused by: InvalidMixinException: @Shadow field eu was not located in the target class ...InfinityCellRecord
```

### 二、根因（jar 字节码实证，不是推测）

- Apeiron `alpha0.0.5`（sha256 `E1F79C3E…`）的 `InfinityCellRecordBigMixin` 用 `@Shadow @Final` 声明四个字段
  `Map<ItemStackKey,CellCount> items` / `fluids` / `essentia` / `CellCount eu`；`CellCountBigMixin` 以 `CellCount` 为注入目标；
  `InfinityPreviewCountAccessor` 是 `@Pseudo @Mixin(targets = "...InfinityCellViewHandler$ViewItemStack")` + `@Accessor("amount")`，返回 `CellCount`。
- 我们并入的 `aeinfinitycell` 一直是**上游 1.0.4 基线**：四个字段是 `Map<*,BigInteger>` / `BigInteger eu`，
  且全环境**从未存在 `CellCount` 类**（上游 1.0.4 jar、本模组 3.19.0-fix47 / 3.25.0-fix16 / -fix24 / 3.26.0 都没有；
  git 历史里也从未有过 `CellCount.java`）。
- `CellCount` 是**上游 1.0.5 才引入**的（参考源码 `reference_src_290b3\AE2InfinityCell-1.0.5`；文件级差异 6 个新增：
  `storage/CellCount.java`、`mixin/TileIOPortMixin.java`、`AEInfinityCellLateMixins.java`、`integration/appeu/*`×2、上游自己的 `mixin/TileDriveMixin.java`）。
- 因此：**Apeiron 的无限元件适配是对着上游 1.0.5 写的，我们并的是 1.0.4** ⇒ 目标类契约不匹配 ⇒ Mixin APPLY 失败
  ⇒ 该类永久无法加载 ⇒ 每次查询元件状态都崩。**不是并入时改坏了字段**（我们的字段布局与上游 1.0.4 逐字一致，
  1.0.4 同样没有 `CellCount`）。

### 三、本次改动（3.27.0）

1. 新增 `storage/CellCount.java`（上游 1.0.5 原样，MIT；本 jar 已有 aeinfinitycell 署名）。
2. `storage/InfinityCellRecord.java` 重写为**合并版**：
   - 四个字段改为 `CellCount`（`final`），满足 Apeiron 的 `@Shadow @Final` 契约；
   - 保留本项目 API：`clampAmount`、`getStored*Units`、`getEUAmountExact`、`add*(…, BigInteger)`、`remove*`；
   - 同时提供上游 API：`getEUCount()`、`extractItem/Fluid/Essentia(key, requested, modulate)`、`extractEU(requested, modulate)`；
   - 序列化改用上游的 `writeEntries`/`readEntries`，条目数量与 EU 仍写 **NBTTagString**（`amount` / `eu`）——
     与 1.0.4 基线**双向兼容**（双方源码逐行核对过，`FluidStackKey`/`EssentiaStackKey` 两侧逐字节相同）。
3. `ae/AbstractInfinityInventoryHandler`：补上游的 `getCellStack()`（IO 端口轮询 mixin 的 `matches`/`shouldMove` 注入要用）。
4. `ae/Infinity{Item,Fluid,Essentia}InventoryHandler`：视图泛型 `BigInteger → CellCount`；物品通道保留 fix18 原型缓存；
   流体/源质通道改为直接取 `entry.getValue().longValue()`（与 `getXAmount` 同口径，少一次 map 查找）。
5. `nei/InfinityCellViewPreview`：`Entry.amount` 恢复 `CellCount`，并在快照时 `copy()`（CellCount 可变，预览不能持有活对象）。
6. `nei/InfinityCellViewHandler`：`ViewItemStack.amount` 恢复 `CellCount` —— **这正是 Apeiron `@Accessor("amount")` 的目标字段**，
   不改则它的 NEI mixin 仍会 APPLY 失败；tooltip 显示改用 `amount.toBigInteger()`。
7. `network/InfinityCellViewResponsePacket`：数量编解码 `BigInteger → CellCount.parse`（协议里仍是十进制字符串，**线上格式不变**）。
8. `mixin/ae/MixinTileIOPort`：改为上游 1.0.5 的**逐 tick 轮询 + 全通道 matches/shouldMove 判定**，替换 fix51 的补搬实现；
   **保留本项目 ExIOPort 传输倍率注入**。理由见「四」。
9. 版本：`gradle.properties` / `mcmod.info` → `3.27.0`；`Tags.VERSION` → `1.0.5-ae2qol`。
10. **未做**：AppEU（EU 通道）集成源码未恢复，原因见「七」。
11. 版本号口径：按用户 2026-10-08 拍板用功能版号 `3.27.0`（文首 2026-09-27 那条 `-fixN` 规则仍在，对照表里 `3.27.0 = 3.20.0-fix24`；两者并存，不冲突）。

### 四、IO 端口为什么换实现

fix51 的"原版跑完后补搬其余通道"有两个实测出来的语义缺陷：

1. 补搬给**每个剩余通道各发一份完整预算**（256 × 速度升级档位）⇒ 多通道元件把 IO 端口吞吐放大到 n 倍；
2. 补搬不参与原版的 `shouldMove` "搬空后弹出元件"判定 ⇒ 可能出现"校验通道空了、别的通道还有货就弹出"。

上游轮询方案每 tick 只服务一个通道（总吞吐与原版一致），且 `matches`/`shouldMove` 都以"全部通道"为准，因此取代原实现。
**已知代价**：批量搬运变慢（原来一 tick 把所有通道搬完，现在按通道轮转，n 个 tick 一轮）。

### 五、验证

- `compileJava --offline` 通过；完整 `build --offline -x spotlessJavaCheck -x spotlessCheck` **BUILD SUCCESSFUL**（GRADLE_EXIT=0）。
- 产物核对（`javap` 发布 jar `AE2-QoL-3.27.0.jar`，sha256 `015B748131C8A0AD5259E6789E919F6542D8CF0DC1BEDA87B698C963C3D52560`）：
  - `InfinityCellRecord` 四字段 = `Map<ItemStackKey,CellCount>` / `Map<FluidStackKey,CellCount>` / `Map<EssentiaStackKey,CellCount>` / `CellCount eu`，**全部 `final`**；
  - `CellCount` 已入包；
  - `InfinityCellViewHandler$ViewItemStack.amount` 类型 = `CellCount`；
  - `MixinTileIOPort` 六个方法（`ae2qol$rotateChannels` / `matchesAllChannels` / `shouldMoveAllChannels` / `transferContents` / `cellDrained` / `networkDrained` / `channelInventory`）齐全。
- **待实测（部署后第一件事）**：启动日志确认 Apeiron 的 4 个 storage mixin + NEI accessor 全部 APPLY 无异常；
  进存档驱动器不再崩；旧存档无限元件内容可读；IO 端口三通道搬迁与"搬空才弹出"正常。

### 六、尚未处理（本次范围外）

- `crash-2026-10-08_10.54.52-server.txt` 顶层的 **StackOverflowError**：区块递归指纹
  `AnvilChunkLoader.loadEntities ↔ World.addTileEntity ↔ MonitoredTileList(MobiusCore/Opis) ↔ World.getBlock ↔ syncChunkLoad`，
  各出现 62–64 次；本模组的 `AdaptiveNetHatch` 只出现 3 帧（栈耗尽那刻正在构造的方块实体），**不是递归单元**。
  历史报告里该指纹仅此一次，需单独排期。
- Apeiron 无限元件适配的**编译基线版本**需向其作者确认（我们只能从字节码反推是上游 1.0.5）。
- `reference_src_290b3` 里上游 1.0.5 的 `AEInfinityCellLateMixins` / `mixins.aeinfinitycell.late.json` **未引入**：
  本项目已有自己的 mixin 注册体系（`mixins.ae2_qof.json`），引入会形成第二套配置；上游那两个 mixin 的职责
  已由 `TileDriveMixin`（两侧逐字节相同）+ `ae.MixinTileIOPort` 承担。

### 七、AppEU 为什么没恢复

上游 1.0.5 的 `integration/appeu/*` 依赖 `cn.dancingsnow.appeu:appeu:1.0.2:dev`（上游用 `devOnlyNonPublishable`）。
本机 Gradle 缓存无该坐标（`~/.gradle/caches/modules-2/files-2.1/cn.dancingsnow.appeu` 不存在），
GTNH Nexus 的 `repositories/releases` 与该 jar 的直链均 404、`repositories/public` 不可直接浏览 ⇒ **离线无法编译**。
**当前运行时行为不变**：`CommonProxy` 的反射加载 + `try/catch` 兜底保留，检测到 appeu 但类缺失时只记一条警告。
（依赖到位后可直接补：源码已在参考源码树里就位。）

### 八、影响面与风险

- **存档**：`amount` / `eu` 仍为 NBTTagString，格式双向兼容；但类型重构后仍建议升级前备份 `saves/<世界>/data/AEInfinityCell/`。
- **风险 A（要盯启动日志）**：`MixinTileIOPort` 的 `@Shadow currentCell / cachedInventory / manager` 若与 AE2 的字段名不匹配，
  由于本模组 mixin 配置是 `required: false`，Mixin 只记警告并**静默跳过** → IO 端口退回原版单通道行为（不崩但功能失效）。
- **风险 B**：Apeiron 其余 aeinfinitycell mixin（`InfinityInventoryBigMixin` 依赖 `record()` 与新增的 `getCellStack()`）需实机确认 APPLY。
- **风险 C**：客户端与服务端必须使用同一版 jar（mixin 与网络协议同源）。

---

GT-Not-Good 编程电路注入（改挂真汇聚点）+ 隐藏我们的按钮 + 版本纠正**

### 一、用户口径（本轮）
> "我要的不是改（宿主侧改写），而是**不开启对方开关**时，**玩家身上带着 PH 编程样板工具箱**，**编写样板时直接添加编程电路**"；
> "**带着就行**，不是要隔一会点一下"；"那 4 个按钮（交换/撤回/上传/OV 开关 NEI 显示）**不要在他的页面显示**"。

### 二、三步定位过程（每步都有日志/字节码证据）
1. **fix22**：挂 `ae2thing.nei.QuickTerminalRecipeTransferHandler.collectStacks`，判据用 PH 的 `holding()`。
   实测无效 ⇒ 日志显示**连 `Mixing` 行都没有** ⇒ 该类在"点 NEI +"的路径上**从未被加载**。
2. **fix23**：把判据改成"**带着就算**"（PH `holding()` 为假时扫玩家主背包/盔甲/饰品栏，同 tick 缓存）。
   实测仍无效（因为上一条：钩子所在类根本不跑）。
3. **fix24**：`javap` 实例 jar 后改挂**所有客户端来源的汇聚点**
   `ContainerQuickEncodingTerminal.requestRecipeTransfer(RecipeTransferPayload)`
   （方法体在操作 `*SyncHandler.setLocalValue` ⇒ 只有客户端才有意义 ⇒ 客户端唯一汇聚点；
   配合 `@Accessor("inputs")` 原地改写载荷里 `private final IAEStack<?>[] inputs`）。

### 三、本轮代码（提交 a7d3e56 / b3dee34）
- **新增** `mixin/gtng/MixinContainerQuickEncodingTerminal`（HEAD 注入 + 判据 + 注入逻辑 + 首次 INFO + 异常 WARN）
  与 `mixin/gtng/MixinRecipeTransferPayload`（inputs 访问器）；两者登记在**两份一致的** mixin 配置的 **client** 段。
- **新增编译依赖** `compileOnly(project.files("libs/gtnotgood-1.3.1.jar"))`（仅让 Mixin AP 能解析目标类；
  用户已确认该 jar **留在 Git**）；运行期仍是软依赖（`required:false` + 只按类名匹配）。
- **隐藏我们的按钮**：`GuiUploadButtonHandler` 在 GUI 类名以 `com.xyp.gtnotgood.` 开头时直接 return
  （根因：他们的 `GuiQuickEncodingTerminal extends appeng…GuiPatternTerm` ⇒ 命中我们的 `instanceof GuiPatternTerm`）。

### 四、本轮踩到/纠正的坑
- **坑位 #1 复现**：fix20 的 `setInventorySlotContents` 在 PH jar 里是 **SRG 名 `func_70299_a`** ⇒ 已改成"双名字注入 + require=0"。
- **PowerShell 手改 `gradle.properties` 写出 UTF-8 BOM**（项目明令禁止）⇒ 已从提交恢复并用 `edit` 工具重改，并每轮校验首字节。
- **版本漂移**：`gradle.properties` 曾为 fix23 而 `mcmod.info` 停在 fix22 ⇒ 本轮统一到 **fix24**（两处同步）。
- Mixin 接口强转必须先经 `(Object)`（javac 不接受从目标类型直转）。

### 五、验证（待回填）
- 构建与产物：待回填。

## 工作区决策记录 2026-10-05 (81) - **3.25.0-fix22：GT-Not-Good 终端"写样板时"注入 PH 编程器电路（复刻 PH 工具箱语义）**

### 一、用户口径（本轮定稿）
> "我要的不是改（宿主侧改写），而是**不开启对方开关**的时候，玩家**携带 PH 编程样板工具箱**，**编写样板的时候直接添加编程电路**。"

并确认：① 判据用 **PH 语义**（`ItemProgrammingToolkit.holding()` —— 工具箱**被激活/手持**，10 tick 内）；② **两条都做**：零尺寸电路/催化剂 → 编程器电路 + 兜底模式补一块归零电路。

### 二、取证（决定实现位置与方式）
| 事实 | 证据 |
|---|---|
| PH 两个判据是**客户端专用**，且 `holding()` 判"最近 10 tick 被激活过"（不是背包里有） | `ItemProgrammingToolkit.java` L82/L88 均 `@SideOnly(Side.CLIENT)`；`holding()` = `\|lastholdingtick − ticker\| ≤ 10`；`addEmptyProgCiruit()` = `mode == 2` |
| 他们的转写管道 | `QuickTerminalRecipeTransferHandler.overlayRecipe`：L73（`shouldKeepNonConsumables` 开关）→ L83/84 `NEIUtils.clearNull` → **L95 `collectStacks(transferInputs)`** / **L103 `collectStacks(transferOutputs)`** → `new RecipeTransferPayload(...)` → L109 `terminal.transferRecipe(payload, interfaceSearch)` |
| **挂钩点**：`collectStacks` | L180 `private static IAEStack<?>[] collectStacks(List<OrderStack<?>> ordered)`：**返回纯 AE2 类型**、入参是 `List` ⇒ 我们**不引用他们任何类**（软依赖 + 不怕对方改内部结构）；零尺寸幻影就在这个列表里（`order.getStack()` 反射取） |
| 区分输入/输出 | 用"进入 `overlayRecipe` 后第几次调用 `collectStacks`"（第一次=输入）——比按 INVOKE 描述符匹配稳，对方重排代码也不会错 |

### 三、改动（新增 2 个类 + 1 个方法 + 登记）
1. **新增** `ph/PhToolkitGate`：反射 `ItemProgrammingToolkit.holding()` / `addEmptyProgCiruit()`；
   取不到（未装 PH / 专用服务端）⇒ 记一条 INFO 后恒为 false（**不静默、不崩**）；调用失败 ⇒ WARN 一次。
2. **新增** `mixin/gtng/MixinQuickTerminalRecipeTransferHandler`（`@Mixin(targets = "com.xyp.gtnotgood.ae2thing.nei.QuickTerminalRecipeTransferHandler", remap = false)`）：
   - `overlayRecipe` HEAD ⇒ 计数清零；`collectStacks` HEAD ⇒ 存下列表并标记"本次是输入/输出"；
   - `collectStacks` RETURN ⇒ **仅当输入调用 + `holding()` 为真**：把 `stackSize == 0` 的条目换成
     `ItemProgrammingCircuit.wrap(目标)` 的 AE 栈并写回**原槽位**；一块都没有且 `addEmptyProgCiruit()` 为真 ⇒ 第一个空槽补**归零电路**；
   - 首次注入打一条 INFO；异常 ⇒ WARN 且原样放行。
3. `ph/PhCircuitWrap` 增加 `wrapAsProgrammingCircuit(ItemStack)`（`target == null` ⇒ 归零电路）。
4. **两份** `mixins.ae2_qof.json` 同步登记（登记在 **client** 段：目标是 NEI/客户端 GUI 类，专用服务端不加载）。

### 四、与 fix20/fix21 的关系
fix20/fix21 的**宿主侧改写保留**作为兜底（只有当样板里真的留下 GT 电路时才触发）；
本方案在**终端转写那一刻**就注入，因此**不需要**玩家打开 GT-Not-Good 的"保留不消耗物品"开关。

### 五、验证（待回填）
- 构建与产物：待回填。

## 工作区决策记录 2026-10-05 (80) - **3.25.0-fix21：修 fix20 的 PH 钩子没生效（坑位 #1：SRG 名）**

### 一、用户实测反馈（fix20 未达效果）
> "FC Ultra Terminal 新写样板 → 放进 MK.III **他直接没有电路**" → 追问后确认：
> 打开 FC Ultra Terminal 的"保留不消耗物品"开关后，**样板里有 GT 电路了**，但**放进 MK.III 后没有被转换成编程器电路**。

### 二、根因（**我的 fix20 钩子根本没生效**，日志实证）
```
[09:15:40] [mixin/ae2_qof] Mixing ph.MixinPatternDualInputHatchProgrammingCircuit … into reobf.proghatches…
[09:15:40] [mixin/ae2_qof] **Mixin apply for mod ae2_qof failed** …MixinPatternDualInputHatchProgrammingCircuit…
```
`setInventorySlotContents` 是 **MC `IInventory` 接口方法**，在 PH 的运行期 jar 里是 **SRG 名 `func_70299_a`**；
而 fix20 里写的是 MCP 名 + `remap = false` ⇒ Mixin **找不到方法、注入失败**（本项目**坑位 #1** 的又一次复现）。

### 三、修法（fix21）
同一个钩子**挂两个名字**，各自 `require = 0`（对不上不报错、不崩溃）：
- `@Inject(method = "func_70299_a", …)`（SRG，当前 PH 实际使用的名字）
- `@Inject(method = "setInventorySlotContents", …)`（MCP，兜底）
两者都命中也不会**双重包装**：第二次进来时样板里已无 GT 电路（只剩编程器电路），
`PhCircuitWrap.wrapPlainPattern` 会原样返回（首次改写时仍有一条 INFO 日志，便于确认是否生效）。

### 四、顺带确认的事实（供后续参考）
- GT-Not-Good 的转写链路 `QuickTerminalRecipeTransferHandler.overlayRecipe`：
  `L73 transferInputs = (!crafting && terminal.shouldKeepNonConsumables()) ? retainSupportedNonConsumables(namedInputs) : namedInputs;`
  —— **只有打开它界面上的 `keepNonConsumables` 开关**，`stackSize==0` 的电路幻影才会被保留进样板
  （L117 注释与 L124 判据：`copy.stackSize == 0 && copy.getItem() instanceof ItemIntegratedCircuit`）；
  否则会被后面的 zero filtering 丢掉 ⇒ 表现为"样板里直接没有电路"。
  ⇒ **正确用法：在 FC Ultra Terminal 里打开该开关**，再由我们把它转成 PH:编程器电路。

### 五、验证（待回填）
- 构建与产物：待回填。

## 工作区决策记录 2026-10-05 (79) - **3.25.0-fix20：宿主侧适配 PH 编程工具箱（任何终端放进 PH 仓的样板都改写电路）**

### 一、用户任务
> "GT-Not-Good（1.3.1）也提供了一个类似我们二合一终端的三合一终端（FC Ultra Terminal），但它没有适配 Program 模组的编程工具箱、无法自动添加编程电路；把功能写在咱们模组、**软依赖**，两个模组都装了才自动支持，缺一个就跳过。"

### 二、取证（只读）
1. **他们的转写入口**：`com.xyp.gtnotgood.ae2thing.network.CPacketTransferRecipe$Handler.onMessage`
   → `IPatternTerminalAdapter.transfer(...)`（服务端一处覆盖其全部终端；另有 `ContainerQuickEncodingTerminal` 的 sync action 路径）。
2. **我们已有可复用件**：`client/NeiRecipeCapture.phWrap(...)`（**反射**调 `reobf.proghatches.item.ItemProgrammingCircuit`，无编译依赖）；
   4.1.0 的 `MixinPatternDualInputHatchWildcard.ae2qol$wrapProgrammingCircuits(...)`（但**只走通配样板**那条路）。
3. **软依赖机制现成**：我们的 `mixins.ae2_qof.json` 本来就是 `"required": false`（L2）⇒ 目标类缺失时混入自动跳过。
4. **PH 侧唯一的样板写入口**（源码确证）：`PatternDualInputHatch.setInventorySlotContents` L239-240 `pattern[index] = stack;`
   （`pattern` 是 `private ItemStack[] pattern = new ItemStack[36]`，我们已有 `MixinPatternDualInputHatchAccess` 的 `@Accessor` 拿数组）；
   **读档路径 L538 直接写数组**，不经过该写入口。

### 三、方案选择（用户拍板）
- 走**宿主侧（B2）**：不碰第三方终端的内部结构、不依赖其报文/物品类 ⇒ 对方升级也不会弄坏我们；范围 = **所有进入 PH 家族的样板**（含 GT-Not-Good、GT 原生终端等）。
- 被否决的 B1（索引期像通配样板那样"追加"一份改写副本）：同一产物会出现**两个来源**，AE 可能挑中未改写那张 ⇒ **时好时坏**。
- 用户口径：**只处理新插入的样板，不动旧样板** ⇒ 本轮**不做读档期扫描**。

### 四、改动
1. 新增 `ph/PhCircuitWrap`：GT 电路识别（`gt.integrated_circuit*`）、编程器电路识别（**已是则原样保留，绝不二次包装**）、
   `programmingCircuitTag(...)`（复用 4.1.0 的写法：`wrap` + `writeToNBT` + `Count/Cnt=1`）、`wrapPlainPattern(...)`
   （**不需要改写就返回原对象**：零分配零副作用；异常 ⇒ WARN 且原样放行）。
   判"是否我们的通配样板"用**纯判据** `SmartWildcardState.isSmartWildcard`（只读 NBT），
   刻意**不用** `SmartWildcardGate` 的统一门——后者在缺我们 NBT 时会**懒同步写入**，会在"放样板"这条路径上产生玩家可见副作用。
2. 新增 `mixin/ph/MixinPatternDualInputHatchProgrammingCircuit`：`setInventorySlotContents` 的 **RETURN** 注入，
   先让 PH 原实现照常跑完，再把落在 `pattern[]` 里的引用换成改写副本（**不 cancel**，比 HEAD+cancel 更保守）。
3. **两份** `mixins.ae2_qof.json`（`src/main/resources` 与仓库根）**同步登记**该混入（坑位：两份必须一致）。
4. 首次改写打一条 INFO（此后不重复），符合"不许静默失效"铁律。

### 五、已知边界（诚实登记）
- **只识别 GT 编程电路**：AE 样板里**没有"不消耗物品"标记** ⇒ 第三方终端写进来的普通不消耗催化剂无法判断，
  那部分仍需玩家用 PH 编程工具箱手动转写（与我们 4.1.0 在通配路径上的能力差异源于**信息不足**，不是遗漏）。
- 不改 GT 2714 / GTNL 21504 宿主（它们没有编程器模式）；不改读档结果（用户口径）。

### 六、验证（待回填）
- 构建与产物：待回填。

## 工作区决策记录 2026-10-05 (78) - **3.25.0-fix19：每 tick 路径减负（线程页轮询/显示产物/扣料闸）**

### 一、用户提问
> "我们还有其他的性能可以优化吗"（并选择先做 P1 的 1+2+3；目前没有新的采样数据）

### 二、取证结论（先读源码再动手）
- ✅ `WirelessBlockLinkManager.processAll()` **已经节流为每 25 tick 一次**（`tickCounter < 25 return`）⇒ 不用动。
- ✅ `PatternSlotPersistence.save` 由 `MTEPatternCraftingBufferMKIII/IV.saveNBTData`（L178）调用 ⇒ **不是每 tick**，
  只在 TE 写档时（chunk 保存/`markDirty` 后的存档）发生；360 槽的写档缓存列为 **P2（未做）**。
- ⚠️ **已排查但判定"当前无害"**：`slot.items = processingLogic.getOutputItems()` 拿的是 GT 的**内部字段**
  （`ProcessingLogic` L614-615 直接 `return outputItems;`），但 GT 在每次 `process()` 里是**替换数组引用**
  （L513 `outputItems = helper.getItemOutputs()`）而非原地写入 ⇒ 各线程握的是各自那份数组，**不构成互相覆盖**，
  故**不为此加防御性拷贝**（省开销），仅在此登记。

### 三、本轮改动（P1：1+2+3）
1. **线程页轮询（`Ae2qolThreadEngine.activeRows()`）**：
   - **没有活跃线程时返回空列表常量**（零分配）——"机器闲着但界面开着 / WAILA 一直在看"才是常态；
   - **同一 tick 内多次轮询只构建一次并返回同一实例**（新增 `tickStamp`，在每 tick 的 `updatePowerBudget` 里自增）
     ⇒ 面板轮询与 WAILA 广播共用一份快照，且 MUI2 的列表比较会走 `AbstractList.equals` 首行"同引用"短路（O(1)）。
2. **显示用产物并集（`ae2qol$fillDisplayOutputs`）**：原实现**每 tick**分配两个 List + 合并去重 + 逐栈 copy；
   改为**每 4 tick 刷新一次**（`(mProgresstime & 3) == 0`）且**没有活跃线程时不动**
   —— 它只喂 GT 主界面/WAILA 的显示，4 tick 的陈旧肉眼无差别。
3. **扣料校验闸（`ae2qol$checkOne`）**：它只是**告警**诊断（真防护是 P0「每 tick 最多一条线程」），
   而每次检查要付**两遍全仓扫描**（输入总线逐槽 + 双输入仓 + `getStoredFluids()` 分配）。
   现限制为**每台机器前 8 次起步**才检查（`ae2qol$GATE_MAX_CHECKS = 8`），超限后连 `before` 指纹都不再计算。

### 四、仍未做（登记）
- **P1-4**：`InfinityCellRecord.add/remove` 的 `amount(map,key)` + `map.put/get` 双哈希 ⇒ 可改 `merge`/`computeIfPresent`；
  `getItemsView()` 每次分配 `unmodifiableMap` 包装。
- **P1-5**：流体/源质两个 handler 的 `toStack` → `AEStack.create` 同款优化（需各自确认 copy 语义）。
- **P2-6**：MK.III/MK.IV 360 槽写档缓存（脏标记 + 缓存复合标签）。
- **P2-7**：`NbtKey.of` 规范化（带 NBT 物品的入站路径）——不能简单按 NBT 引用缓存。

### 五、验证（待回填）
- 构建与产物：待回填。

## 工作区决策记录 2026-10-05 (77) - **3.25.0-fix18：aeinfinitycell 枚举热路径优化（addAvailable 5.7% → ~1%）**

### 一、取证（先读源码/字节码再动手）——**两处对用户分析的更正**
1. **`AEItemStack.create` 在 rv3 里只有一个重载**：`create(final ItemStack stack)`（`AEItemStack.java` L141，内部 `new AEItemStack(stack)`）
   ⇒ 方案 B 里建议的 `AEItemStack.create(Item, int, long, NBTTagCompound)` **不存在**，不能照写。
2. `ItemStackKey` 存的**不是 long 编码**，而是 `String itemName`（"modid:name"）+ `int damage` + `NbtKey tag`。
   `toStack(long)` 的真实开销 = `new GameRegistry.UniqueIdentifier(itemName)`（内部 String.split，0.2%）
   + `GameRegistry.findItem(modId,name)`（注册表反查，0.4%）+ `new ItemStack` + **`tag.copyTag()` NBT 深拷贝**，
   外加**把 `stackSize` 赋值了两次**（构造器已设过）。
3. 另有用户未提及的白付：`addAvailable` 在**正在遍历的同一个 map** 上又调了一次
   `record.getItemAmount(entry.getKey())`（一次哈希查找 + `ItemStackKey.hashCode` 重算），而值就在 `entry.getValue()`。

### 二、修法（A/C 采纳并加强；B 换成**更强且可行**的版本）
- **A（采纳+加强）**：`ItemStackKey` **惰性**缓存"拆名结果"与"解析出的 Item 引用"；`from()` 增加
  `Item → "modid:name"` 的进程内缓存。⚠️ 刻意**不在构造时解析**：`readFromNBT` 可能发生在注册表尚未就绪的载入阶段。
- **B（改为原型缓存，比原方案更强）**：`InfinityItemInventoryHandler` 为每个键缓存**原型 `IAEItemStack`**，
  枚举时只 `prototype.copy() + setStackSize(amount)`（`AEItemStack.copy()` 实测存在，L359）
  ⇒ 连 `AEItemStack.create(ItemStack)` 里的 `OreHelper.isOre` / `AESharedNBT` 共享表 / `AEItemDef` 查表也一并省掉。
  两个安全点：① 用 `null` 值作"解析不出物品"的哨兵，避免每次枚举重试失败反查；② **原型绝不出门**（AE 会改字段，永远发 copy）。
- **C（采纳）**：`ItemStackKey.hashCode` 改为**手写 + 缓存**（去掉 `Objects.hash` 的装箱与数组分配）。
- **D（额外）**：`addAvailable` 改用 `entry.getValue()`，并新增 `InfinityCellRecord.clampAmount(BigInteger)`
  （与 `getItemAmount` 同一口径夹取，避免逻辑漂移）；删掉 `toStack` 里重复的 `stackSize` 赋值。

### 三、本轮**未做**（诚实登记）
- `NbtKey.of(tag)` 对**带 NBT** 的物品每次都要规范化 + 拼规范字符串（入站路径）——未动：按 NBT 引用做缓存
  遇到"原地修改 NBT"的物品会拿到过期键，风险大于收益，需单独设计。
- `InfinityFluidInventoryHandler` / `InfinityEssentiaInventoryHandler` 的 `addAvailable` 是**同样形状**
  （`toStack` → `AEStack.create`），可按同一模式优化，留待下一轮。

### 四、预期
`addAvailable` 链 **~5.7% → ~1%**（命中原型时只剩一次 map 查找 + 一次 `copy()` + `setStackSize`）。

### 五、验证（待回填）
- 构建与产物：待回填。

## 工作区决策记录 2026-10-05 (76) - **3.25.0-fix17：减噪（智能倍增/并行诊断/上传日志）+ 上传"重复全网同步"取证 + 双端安装说明**

### 一、用户反馈与我的核对（三条）
| # | 反馈 | 核对结论 |
|---|---|---|
| ① | `[AE2QoL] 智能倍增开关 = true …` 高频刷屏（14:22~14:31 每几秒一条） | **成立**。根因：`SmartDoublingTogglePacket.applyAtCoords` **每次**收到设置包都打一条 INFO；而客户端在每次打开/交互界面时都会回补一份设置 ⇒ 服务端被刷屏 |
| ② | `[ae2_qof] [Upload] pattern inserted into provider` 多次，疑似每次插入触发全网扫描 | **不完全成立**：该字符串**在本模组源码中不存在**（全仓检索无匹配）；且我们的插入路径 `apgport/ItemPatternGenerator` **本来就是批量的** —— 循环内只 `setInventorySlotContents`，**循环结束后只调用一次** `inv.markDirty()`（L202）。真正存在的是每次上传各一条 `[Upload] strategy*` INFO |
| ③ | Modrinth 标记"客户端专用"，服务端却有行为日志 | **前提需更正**：本模组**必须双端安装**（GT 机器/仓室、网络通道、线程引擎都在服务端跑）；Modrinth 页面标记不准 |

### 二、改动（本轮）
1. **① 智能倍增日志**：`SmartDoublingTogglePacket` 改为**先读旧值、仅状态变化时**记录，并从 INFO **降为 DEBUG**。
2. **并行诊断减噪**：`MixinProcessingLogicSpeed.ae2qol$logParallelOnce` 增加 `actual <= 0 ⇒ return` ——
   不再对"这次没跑"的机器打 0（世界加载时那上百条 `实测本次并行=0` 消失），且**不消耗**"只报一次"的机会。
3. **② 上传日志降级**：`ClientProxy`（6 处 `[Upload] strategy*`）与 `client/event/MergedTerminalPanelHandler`
   （3 处 `[Upload] …`）的 **INFO → DEBUG**；**插入路径本身不改**（已批量，避免无谓回归风险）。
4. **③ 文档**：`README.md` / `README.en.md` 开头加**"必须同时安装在客户端与服务端"**的醒目说明（并注明 Modrinth 元数据不准）；
   `mcmod.info` 两个条目描述末尾补 `Install on BOTH client and server.`

### 三、验证（待回填）
- 构建与产物：待回填。

## 工作区决策记录 2026-10-05 (75) - **3.25.0-fix16：输出终端电流改为 21 亿 A（mixin 绕过 GT 的 ≤4A 判定）**

### 一、用户提问与结论
> "为什么电流写的4A，不能写21亿或者9.2E吗" → "那我目前到底能输入到电网的功率是多少"

**改动前的实际上限**（全部有代码依据）：
| 环节 | 数值 | 依据 |
|---|---|---|
| 对外电压 | 2,147,483,640（MAX） | GT `GTValues.V[14]`（`Integer.MAX_VALUE - 7`；V[15] 是 GT 的"错误档"占位 8.59e9） |
| 对外电流 | 4A | 我们 fix14 为过 GT 判定而写 |
| **机器→终端上限** | `2,147,483,640 × 4 = ` **8,589,934,560 EU/t** | `MTEMultiBlockBase.addEnergyOutputMultipleDynamos`：`aTotal = aDynamo.maxAmperesOut() * aVoltage`（多动力仓累加） |
| **终端→电网（我们侧）** | **无额外速率上限** | `onPreTick` 每 4 tick 把终端缓存**全部**推给 `WirelessNetworkManager.addEUToGlobalEnergyMap(uuid, stored)` 再清空 |
| 终端缓存 | 4.61e18 EU（`Long.MAX/2`） | `maxEUStore()` |

### 二、本轮改动（用户选「真写成 21 亿 A」）
1. `WirelessEnergyOutputTerminal.maxAmperesOut()`：`4` → **`2_147_483_647`**（21 亿）。
   吞吐变为 `2,147,483,640 × 2,147,483,647 ≈ 4.61e18 EU/t`（**不溢出**：< `Long.MAX = 9.22e18`，且正好等于缓存容量）。
2. **绕开 GT 判定**：`MixinMTEMultiBlockBase` 在 `addDynamoToMachineList` 的 **HEAD** 注入
   `ae2qol$acceptSuperDynamo`：若部件是我们的输出终端，则按 GT 原逻辑 `updateTexture` + `updateCraftingIcon`
   + 塞进 `@Shadow mDynamoHatches`，然后 `cir.setReturnValue(true)` 取消原判定（原判定硬卡 `maxAmperesOut() <= 4`）。
   （`updateTexture` / `updateCraftingIcon` 均为 `public final`，可直接调用 —— 已核对 GT 源码。）
3. ⚠️ **风险须知（已写进代码注释）**：`addEnergyOutputMultipleDynamos` 会把所有动力仓的"电压×安培"**累加**，
   两个这种终端就是 9.2e18 ⇒ **long 溢出** ⇒ **同一台机器只放一个**。
   ❌ 9.2e18 A 更不能写（`2.1e9 × 9.2e18` 直接溢出）。

### 三、更正我上一轮的一个误判
我曾说"输入终端档位表错位（V[14] 是 UXV 却标成 MAX）"——**查 GT 源码后确认是我错了**：
`V[13] = 536,870,912 (UXV)`、**`V[14] = 2,147,483,640 (MAX)`**、`V[15] = 8,589,934,592`（GT 的"错误档"占位）。
⇒ 输入终端 `voltageTier = 14` **本来就是正确的 MAX**，标签无误，无需改动。

### 四、验证
- 构建：`BUILD SUCCESSFUL`（`EXIT=0`）；
- 产物：`build/libs/AE2-QoL-3.25.0-fix16.jar`（**1,854,979 B**，
  SHA256 `80B54F58E18E275279B2BF1C8027F45950DA291F0227E41EFD8A5BC2D92C0CE9`）；
- **已部署（用户批准「现在就部署 fix16」）**：`mods\【私货】AE2-QoL-3.25.0-fix16.jar`（实例 SHA256 与本地一致；
  旧 fix15 已移入 `_ae2qol_jar_backup\prev-…`；`mods` 内仅 1 份；部署前确认无 MC 进程）。**需重启加载**；
- ⚠️ **本版含 mixin 变更**，按铁则**重启后第一件事看启动日志**：若出现 `InvalidInjectionException`
  或 `Mixin apply for mod ae2_qof failed` ⇒ 立刻回退（备份已在 `_ae2qol_jar_backup\prev-【私货】AE2-QoL-3.25.0-fix15.jar`）。

## 工作区决策记录 2026-10-05 (74) - **3.25.0-fix15：输入终端默认档位改为 MAX（与输出终端的 MAX 外观对齐）**

### 一、用户要求与现象
> "把这个也整成MAX 的外观"（截图：`无线电网输入终端 #32111` 的 WAILA 显示 `电压输入: 8（ULV）`）

### 二、取证（只读）
- 该行**不是**来自 MTE 注册等级，而是输入终端**自己的可配置档位**：
  `WirelessEnergyInputTerminal.maxEUInput()` → `getVoltage()` → `V[voltageTier]`（默认 `voltageTier = 0` ⇒ `V[0] = 8` = ULV）；
  电流同理 `maxAmperesIn()` → `AMP_TIERS[ampTier]`（默认 `ampTier = 0` ⇒ 1A）。
- 这两个字段**没有写 NBT**（`readFromNBT/writeToNBT` 里没有它们）⇒ **每次加载都回到默认值**，
  所以改默认值即可让所有终端默认呈现新档位；玩家仍可在终端界面里调低（可配置性保留）。

### 三、改动（一处字段默认值）
`hatch/wireless/WirelessEnergyInputTerminal.java`：
- `voltageTier = 0` → **`14`（MAX，`V[14] = 2,147,483,647`）** ⇒ WAILA 从 `8 (ULV)` 变为 `2,147,483,647 (MAX)`；
- `ampTier = 0` → **`5`（1GA）**，与"超级能源仓"的定位一致。
语义不变：终端仍通过 `onPreTick` 把全局电网的电灌进自身缓存（供多方块取用）。

### 四、验证
- 构建：`BUILD SUCCESSFUL`（`EXIT=0`）；
- 产物：`build/libs/AE2-QoL-3.25.0-fix15.jar`（**1,854,494 B**，
  SHA256 `F411F6905C2402C033BAE9CA0AC816658077606BA4BE2097DEB54B6BAAA35409`）；
- **已部署（用户批准「现在就部署 fix15」）**：`mods\【私货】AE2-QoL-3.25.0-fix15.jar`（实例 SHA256 与本地一致；
  旧 fix14 已移入 `_ae2qol_jar_backup\prev-…`；`mods` 内仅 1 份；部署前确认无 MC 进程）。**需重启加载**；
- **待实测**：① 输入终端 WAILA 显示 `2,147,483,647（MAX）`；② 其界面档位仍可调；③ 顺带验 fix14（输出终端被认作动力仓）。

## 工作区决策记录 2026-10-05 (73) - **3.25.0-fix14：让「无线电网输出终端」被 GT 认成动力仓（基类用错 + 数值非法）**

### 一、用户反馈
> "这个舱室目前不会被识别为动力仓"（WAILA 显示 `无线电网输出终端 #32110`，
> `电压输出 9.22e18 (Invalid Voltage Tier)`、`电流 9.22e18`，多方块结构不接受它）

### 二、根因（GT 源码级，两个条件**都不满足**）
`MTEMultiBlockBase.addDynamoToMachineList`（L2275）：
```java
if (aMetaTileEntity instanceof MTEHatchDynamo hatch && hatch.maxAmperesOut() <= 4) { … mDynamoHatches.add(hatch); }
```
| 条件 | 我们的 `WirelessEnergyOutputTerminal`（改前） | |
|---|---|---|
| `instanceof MTEHatchDynamo` | **`extends MTEHatchEnergy`**（能源仓＝**输入**基类） | ❌ |
| `maxAmperesOut() <= 4` | 报 `Long.MAX_VALUE`（9.22e18） | ❌ |

旁证：GT 自己的 `MTEHatchDynamo` 全是"合法小数值"——`maxEUOutput()=V[mTier]`、`maxEUStore()=512+V[tier+1]*2`、
`isValidSlot=false`；`9.22e18` 超出 GT 电压表，故工具提示出现 `Invalid Voltage Tier`（同一根因）。
另核对：`addEnergyInputToMachineList`（L2234）**只查 `instanceof MTEHatchEnergy`**（无安培限制）
⇒ 我们的**输入**终端（32111）本来就合规，无需改。

### 三、修法（用户批准 ①②④ + 等级提到 MAX）
1. `WirelessEnergyOutputTerminal`：**基类 `MTEHatchEnergy` → `MTEHatchDynamo`**（类名/ID 32110 不变 ⇒ **存档无需迁移**）；
2. `maxEUOutput()` → **`V[mTier]`**（合法电压，与 GT 动力仓一致）；`maxAmperesOut()` → **4**（GT 结构判定硬条件）；
   `maxEUStore()` **保持超大缓存** —— 因为我们的无线推送只看自身缓存：
   `onPreTick` 每 4 tick 把 `getStoredEU()` 推给 `WirelessNetworkManager` 再清空 ⇒ **无线吞吐不受这两个值影响**；
3. 注册等级 **EV(5) → MAX(15)**：被 GT 认成合法动力仓后，"机器→终端"的送入上限 = `V[mTier] × 4A`，
   EV 级只有 `2048×4 = 8192 EU/t`；MAX 级是 1e13 量级 ⇒ 等于不设限（同时消除 `Invalid Voltage Tier`）；
4. 贴图索引加夹取 `overlayIndex()`（等级提到 MAX 后 `mTier+1` 可能越界）。

### 四、验证
- 构建：`BUILD SUCCESSFUL`（`EXIT=0`）；
- 产物：`build/libs/AE2-QoL-3.25.0-fix14.jar`（**1,854,492 B**，
  SHA256 `0E3628E5C80016E12CCD06CDD221624A37A15DC384766FC43562568A33C912D5`）；
- **已部署（用户批准「现在就部署 fix14」）**：`mods\【私货】AE2-QoL-3.25.0-fix14.jar`（实例 SHA256 与本地一致；
  旧 fix12 已移入 `_ae2qol_jar_backup\prev-…`；`mods` 内仅 1 份；部署前确认无 MC 进程）
  ⇒ **fix13（线程页底部计数）+ fix14 一起进入实例**。**需重启游戏加载**；
- **待实测**：① 多方块结构接受该终端为动力仓；② WAILA 不再显示 `Invalid Voltage Tier`（电压 = MAX 级、电流 4）；
  ③ 机器发电正常灌入无线电网（吞吐不受影响）；④ 线程页底部四项计数。

## 工作区决策记录 2026-10-05 (72) - **3.25.0-fix13：线程页底部补全状态计数（非活跃线程的去向可见）**

### 一、用户实测截图（fix12 生效的证据）
- 机器"合成运行中"，**不再闪"电力不足"** ✔（fix12 生效）；
- WAILA **当前耗电 131,040 EU/t（16A IV）**、机器功率 131,040 ✔（G2 耗电正确；16A×IV 8192 = 131,072 吻合）；
- 并行列 **`4096→139776`** ✔（并行口径显示生效）；参数页 **速度 max 35%**（电路槽为 **LuV** 板）✔（fix11 新表对上）；
- 线程行"产物"列是**蓝色方块** ⇒ **G4 真流体图标（蒸馏水）生效** ✔；
- 现象：**活跃 1/16、空闲 0、缺电降级 0**。

### 二、现象解释（数字自洽，非 bug）
```
单线程实测并行 139776（= 2184 × 批处理 64）；单线程耗电 131,040 EU/t
机器能源仓上限 = 16A × IV(8192) = 131,072 EU/t  ← fix12 的预算闸正是用它
```
⇒ **第一条线程一个人就吃掉了整机电力上限**（131,040 < 131,072，刚好塞下），起步闸判定"再起必超"⇒ 只跑 1 条；
原料同理被 4096 并行一次吃光 ⇒ 其余 15 条落在"**输入不足**"。

### 三、用户决策（本轮只做 UI）
- **并行语义保持 A（每线程吃满设定的并行）** —— 不做"按线程均分"；
- 但底部必须**把非活跃线程的去向全列出来**（原先只显示"空闲/缺电降级"，
  于是"输入不足/输出已满"的去向在界面上**完全看不见**）。

### 四、改动（一处 UI + 两个同步值）
`hatch/AE2MaintenanceHatchUniversal.java`：
- 新增 `starvedSync`（`ST_STARVED`）与 `outputFullSync`（`ST_OUTPUT_FULL`），并 `syncManager.syncValue` 注册
  （键 `ae2_qof_threads_starved` / `ae2_qof_threads_outputfull`）；
- 底部文案改为：**`空闲 X  输入不足 Y  输出已满 Z  缺电降级 W`**（复用已有 lang key `threads.state.starved` / `threads.state.output_full`）。

### 五、验证（待回填）
- 构建与产物：待回填。

## 工作区决策记录 2026-10-05 (71) - **3.25.0-fix12：修「只要开多线程就闪电力不足」（电力预算用错数据源）**

### 一、用户反馈与日志证据
> "我只要设置多线程他就会失效，显示电不足什么的"

`fml-client-latest.log`（14:26:59 ~ 14:27:40）：
```
线程引擎：multimachine.distillationtower @136,28,78 电力不足，自动降线程 1 条（活跃 0 条，需求 0 EU/t，可用 0 EU）
线程引擎：multimachine.distillationtower @136,28,78 电力恢复，降级线程已恢复（活跃 0 条）
…（此后每 1~2 秒在"不足/恢复"间反复横跳）
```
### 二、根因（**我的实现错误，与用户供电无关**）
1. **用错数据源**：ticker 里 `stored = Math.max(0L, base.getStoredEU())` 当"可用电力"，
   而 **GT 多方块平时不缓存 EU**（每 tick 直接从能源仓拉走，`mStoredEU` 只服务于单方块机器）
   ⇒ 该值恒为 0 ⇒ 每条线程**一起步就被判定"超预算"而降级**；
2. **来回横跳**：降级后 `totalEutPerTick()` 变 0 ⇒ 下一 tick 不再降级 ⇒ 代码打出"电力恢复"（**假日志**）⇒
   线程再起步 ⇒ 又降…… 机器状态因此一直闪"电力不足"；
3. **附带缺陷**：`ST_POWER` 的槽在两个起步循环里都被 `continue` 跳过 ⇒ **永远不会恢复**（"已恢复"只是计数变化的假象）。

### 三、修法（fix12，两个文件）
- **预算改用 GT 自己的口径**：`@Shadow abstract long getMaxInputEu()`
  （= `getMaxInputVoltage() × getMaxInputAmps()`，见 GT `MTEMultiBlockBase` L1632/1643/1651）；
  日志同时改为打印**降级前的真实需求**（`demandBefore`）与预算，不再自欺。
- 引擎新增 `updatePowerBudget(budget)`：**只在确有线程在跑且超预算时**从尾部降级；
  **预算变大才**解除封锁并让被暂停的槽回到空闲（**不再每 tick 横跳**）。
- 引擎新增起步闸 `powerAllowsMore(budget)` / `noteOvershoot(budget, idx)`：
  起一条线程后若把总量推过预算 ⇒ 把它退回暂停并封锁后续起步，直到预算变大。
- **安全阀**：`budget <= 0`（读不到能源仓/无能源仓）时**不做任何电力干预** ——
  宁可让 GT 自己报"电力不足"，也不能因为我们读不到就把线程全锁死。

### 四、验证
- 构建：`BUILD SUCCESSFUL`（`EXIT=0`）；
- 产物：`build/libs/AE2-QoL-3.25.0-fix12.jar`（**1,854,148 B**，
  SHA256 `D24284515F16BB9E15FE2794DE67373310F3EC41620E502B27EA4DEBC741B285`）；
- **已部署（用户批准「部署吧」）**：`mods\【私货】AE2-QoL-3.25.0-fix12.jar`（实例 SHA256 与本地一致；
  旧 fix11 已移入 `_ae2qol_jar_backup\prev-【私货】AE2-QoL-3.25.0-fix11.jar`；`mods` 内仅 1 份；部署前确认无 MC 进程）。
  **需重启游戏加载**；
- **待实测**：线程设 >1 后 ① 机器不再闪"电力不足"、能跑起来；② `[AE2QoL] 线程引擎：…` 只在**真的**电力不够时出现
  （不再每 1~2 秒刷）；③ 16 条线程逐步到位；④ 总耗电 ≈ 活跃线程数 × 单线程 EU/t。

## 工作区决策记录 2026-10-05 (70) - **3.25.0-fix11：速度上限表与「任意 XX 电路板」一一对齐（15 项，MAX = 100）**

### 一、用户强调（原话）
> "我再强调一下这里面放到是'任意XX电路板'不是'编程电路'"

### 二、取证（只读，确认等级来源与项数）
- 等级来源是**我们自己的** `AE2MaintenanceHatchUniversal.getCircuitLevel()` →
  `circuitLevelOf(mInventory[CIRCUIT_SLOT])` → **返回该物品在 `CIRCUIT_KEYS` 里的下标**；不是 tier、更不是"编程电路"。
- `CIRCUIT_KEYS` 恰好 **15 项**（均为 dreamcraft 的"任意 XX 电路板"）：
  `[0]CircuitULV [1]LV [2]MV [3]HV [4]EV [5]IV [6]LuV [7]ZPM [8]UV [9]UHV [10]UEV [11]UIV [12]UMV [13]UXV [14]MAX`
- **不放电路板 ⇒ 返回 `-1`** ⇒ `getMaxSpeedForLevel()` 的 `lvl >= 0` 判据不成立 ⇒ 上限 **0（原速）**
  （所以表里**不需要**再留一个 0 项）。

### 三、实现（修正上一版的"错位"）
`SPEED_MAX` 改为 **15 项**，与 15 块电路板一一对应：
```java
{ 5, 10, 15, 20, 25, 30, 35, 40, 45, 50, 60, 70, 80, 90, 100 }
// ULV  LV  MV  HV  EV  IV  LuV ZPM  UV UHV UEV UIV UMV UXV MAX
```
- 前 10 级（ULV..UHV）每级 **+5** ⇒ 5..50；后 5 级（UEV..MAX）每级 **+10** ⇒ 60..**100**；
- 校验 `10×5 + 5×10 = 100` ✔ **MAX 板正好 100**；
- ⚠️ **纠正**：fix9/fix10 里我担心"电路号 ≥16 会越界返回 0"是**基于对等级来源的错误假设**
  （以为等级是自由电路号）——实际上等级只可能是 0..14 或 −1，**永远不会越界**，故表无需加长。

### 四、验证
- 构建：`BUILD SUCCESSFUL`（`EXIT=0`）；**表长自检 = 15**（与 `CIRCUIT_KEYS` 一致）；
- 产物：`build/libs/AE2-QoL-3.25.0-fix11.jar`（**1,853,403 B**，
  SHA256 `8CA0F4BD2ECEAB0D8579A8CE100EE292A564B557980CE053BEE78BCE424D69E7`）；
- **已部署（用户批准「完成后部署吧」）**：`mods\【私货】AE2-QoL-3.25.0-fix11.jar`（实例 SHA256 与本地一致；
  旧 fix8 已移入 `_ae2qol_jar_backup\prev-【私货】AE2-QoL-3.25.0-fix8.jar`；`mods` 内仅 1 份；部署前确认无 MC 进程）；
  ⇒ **fix9 + fix10 + fix11 三版一起进入实例**。**需重启游戏加载**。

## 工作区决策记录 2026-10-05 (69) - **3.25.0-fix10：速度上限按用户口径定稿（15 级：前 10 级 +5、后 5 级 +10，第 15 级正好 100）**

### 一、用户口径（原话）
> "一共15个等级前10级+5递增后五级+10递增，到max正好100"

### 二、实现（`SPEED_MAX`，索引 = 电路板等级）
| 电路 | 上限 |
|---|---|
| 不放电路 (0) | **0**（原速） |
| 1..10 | 5, 10, 15, 20, 25, 30, 35, 40, 45, **50**（每级 +5） |
| 11..15 | 60, 70, 80, 90, **100**（每级 +10，**第 15 级正好 100**） |
| 16..32 | 100（封顶；同时避免越界掉进 `: 0` 分支） |

校验：`10 × 5 + 5 × 10 = 50 + 50 = 100` ✔
语义不变（`时长 = 原时长 × (1 − 速度/100)`，EU/t 不变 ⇒ 加速时总耗电等比减少）。

### 三、验证（待回填）
- 构建与产物：待回填。

## 工作区决策记录 2026-10-05 (68) - **3.25.0-fix9：速度上限改为「每级 +5」（并纠正一个我上轮说错的点）**

### 一、用户要求
> "改5的递增吧，10的话太快到100了"

### 二、先纠正一个事实（我上一轮说错了）
**速度上限的"等级"是电路板等级**（`getMaxSpeedForLevel()` → **`getCircuitLevel()`**），**不是维护仓 tier**。
因此：
- **不放电路（=0）⇒ 上限 0 ⇒ 原速**（这才是"默认不加速"的正解，我上轮说的"1 级 = 0"是错的）；
- 电路 1 = 5、电路 5 = 25、**电路 10 = 50（2 倍速）**、**电路 20 起 = 100（封顶）**。

### 三、改动（一处常量，顺带修掉一个静默缺陷）
`SPEED_MAX`：`{0,10,20,…}`（16 项）→ **每级 +5、并按电路号延伸到 32 项**：
```java
{ 0, 5, 10, 15, 20, 25, 30, 35, 40, 45, 50, 55, 60, 65, 70, 75, 80, 85, 90, 95, 100,
  100, 100, 100, 100, 100, 100, 100, 100, 100, 100, 100, 100 }
```
- **为什么延伸到 32**：`getMaxSpeedForLevel()` 对 `lvl >= SPEED_MAX.length` **返回 0**
  ⇒ 旧表 16 项时，**电路 ≥16 的机器会完全不能加速**（静默失效）。现在电路 21~32 一律 100。
- 语义不变（`时长 = 原时长 × (1 − 速度/100)`，EU/t 不变 ⇒ 加速时总耗电等比减少）。

> 备注（**未改，仅提示**）：`PARALLEL_MAX` / `THREAD_MAX` 也是按电路号索引、且同样只有 16 项，
> 其越界兜底分别是 `1`（并行）与 `1`（线程）⇒ 电路 ≥16 时会**掉到最小档**。本轮按"不动无关逻辑"未改，
> 若需要我把这两张表也延伸到 32 / 或改成"越界取末位"，说一声即可。

### 四、验证（待回填）
- 构建与产物：待回填。

## 工作区决策记录 2026-10-05 (67) - **3.25.0-fix8：速度字段等级上限改为「每级 +10、递增到 100」**

### 一、用户要求
> "数值前面给的太保守了，每个等级直接差10，改成这样递增到100吧"

### 二、改动（一处常量）
`hatch/AE2MaintenanceHatchUniversal.SPEED_MAX`：
- 旧：`{ 0, 0, 2, 5, 8, 13, 18, 25, 33, 41, 51, 62, 73, 86, 100, 100 }`
- 新：`{ 0, 10, 20, 30, 40, 50, 60, 70, 80, 90, 100, 100, 100, 100, 100, 100 }`（`min(100, 等级 × 10)`，10 级起封顶）

语义不变（仍是时长百分比修正：`时长 = 原时长 × (1 − 速度/100)`），只是**放宽各等级能设的上限**：
例如 2 级仓从"最多 2"放宽到"最多 20"（时长最长可减 20%），5 级从 8 → 50（**2 倍速**），10 级起可到 100（最短）。

> 备注：只改了**速度**上限表。并行上限表（`PARALLEL_MAX`，上限 10 亿级）与线程上限表（`THREAD_MAX`，上限 64）**不适用**"递增到 100"，故未动。
> 若用户本意是"1 级也应为 10（而不是 0）"，只需把表首的 `0` 改为 `10` 即可（一行）。

### 三、验证
- 构建：`BUILD SUCCESSFUL`（`EXIT=0`）；
- 产物：`build/libs/AE2-QoL-3.25.0-fix8.jar`（**1,853,390 B**，
  SHA256 `AE91C9FDAAF74084B8848258B46EFE6CD48E5B02DEE9D6768B022D2B49AB8EE1`）；
- **已部署（用户批准「现在就部署」）**：`mods\【私货】AE2-QoL-3.25.0-fix8.jar`（实例 SHA256 与本地一致；
  旧 fix7 已移入 `_ae2qol_jar_backup\prev-【私货】AE2-QoL-3.25.0-fix7.jar`；`mods` 内仅 1 份；部署前确认无 MC 进程）；
- 用户确认：**1 级上限保持 0**（最低级不加速），从 2 级起为 20、3 级 30 …… 10 级起 100。

## 工作区决策记录 2026-10-05 (66) - **3.25.0-fix7 部署 + 维护仓「速度」字段语义定性（用户提问）**

### 一、维护仓「速度」字段到底是什么（用户提问，证据链）
| 环节 | 证据 |
|---|---|
| 我们喂给 GT 的值 | `AE2MaintenanceHatchUniversal.getEffectiveSpeedBoost()`：**`return 1.0 - clamped / 100.0;`** |
| GT 如何取用 | `ProcessingLogic` L584：`.setDurationModifier(speedBoost)` |
| GT 的公式 | `OverclockCalculator.calculateOverclock()`：**`duration = this.duration * durationModifier`** |
| EU 是否随之变化 | 同文件 `recipePower = recipeEUt * parallel * eutModifier * …` ⇒ **`durationModifier` 不进 EU 公式** |

**结论**：它不是"速度倍率"，而是**合成时长的百分比修正** ——
`实际时长 = 原时长 × (1 − 速度/100)`：
- `0` = 原速；`25` = 时长 75%（≈1.33×）；**`50` = 2 倍速**；`75` = 4 倍速；`100` = 时长 0%（GT 兜底到最短）；
- **负值 = 减速**（如 −50 ⇒ 时长 150%），这是刻意保留的能力；
- 上限按维护仓等级：`SPEED_MAX = {0,0,2,5,8,13,18,25,33,41,51,62,73,86,100,100}`。

⚠️ **副作用（必须记住）**：因为 `durationModifier` **不影响 EU/t**，所以速度调高时 **EU/t 不变、时长变短 ⇒ 总耗电等比减少**
（即"更快 + 更省总电"）。这是 GT 自己的 `durationModifier` 语义（GT 精密装配机也用 0.5），**不是 bug**，但它很"白给"，调参时要知道。
与线程的叠加：**每条线程各自**享受该时长修正，并各自保留自己的并行数。

**用户决定（2026-10-05）**：该字段的界面呈现**保持不动**（不改编作文案、也不改成"倍数"语义）。

### 二、fix7 部署记录（用户批准「现在就部署」）
- 前置检查：实例 **MC 进程未运行** ✔；
- 旧 `【私货】AE2-QoL-3.25.0-fix6.jar` → `_ae2qol_jar_backup\prev-【私货】AE2-QoL-3.25.0-fix6.jar`（**只移不删**，一次成功）；
- 新 `【私货】AE2-QoL-3.25.0-fix7.jar` 入 `mods`，本地/实例 SHA256 均为
  `A1EC8A98CFEA0D961D7B94F44220A4E98611F4B783D11220F7A384EF685AC750`（**MATCH**）；
- `mods` 内 AE2-QoL 数量 = **1** ✔；**需重启游戏加载**。

### 三、本轮验证
- 构建：`BUILD SUCCESSFUL`（`EXIT=0`）；产物 `build/libs/AE2-QoL-3.25.0-fix7.jar`（**1,853,394 B**，SHA256 同上）。

## 工作区决策记录 2026-10-05 (65) - **3.25.0-fix7：扣料闸加流体（消除假警报）+ 并行口径显示「设定×批处理=实际」**

### 一、证据（fix5 时期日志，用户要求我自己看）
```
并行设定诊断：multimachine.distillationtower @136,28,82 维护仓设定=1000 实测本次并行=64000
并行设定诊断：multimachine.distillationtower @133,28,82 维护仓设定=1000 实测本次并行=64000
并行设定诊断：multimachine.blastfurnace    @128,28,71 维护仓设定=1    实测本次并行=256
并行设定诊断：dissolution_tank            @147,29,15 维护仓设定=4096 实测本次并行=106
并行设定诊断：multimachine.chemicalreactor @187,31,87 维护仓设定=1    实测本次并行=20
线程引擎：multimachine.distillationtower @136,28,78 启动线程后输入未见减少（0 → 0）
```
**P1「并行设定被忽略」= 误判，已定性**：
- 蒸馏塔 1000 → **64000 = 1000 × 64**（该机器"批量处理 已开启"）⇒ **设定确实生效**；
- 溶解罐 4096 → 106 ⇒ 被**输入/电力上限**压低（不是被忽略）；
- 设定=1（高炉 256 / 化学反应堆 20）⇒ 我们**刻意不覆盖**（`parallel > 1` 才喂 `maxParallelSupplier`），机器用它自己的并行。
- 用户旧观感"改 1000→10 没变化"的最可能解释：那时**只有 1 条线程真正在跑**（fix2~fix5 的"坏槽堵死"bug），
  而并行变化主要改变**每次操作的产出量**、不改机器主界面耗时，再叠加 ×64 批处理，肉眼难辨。

### 二、扣料校验闸的假警报（我的缺陷）
`0 → 0` ⇒ 我的"输入指纹"**只统计物品、不含流体**，而蒸馏塔吃的是**流体** ⇒ 0→0 被误判成"没扣料"。

### 三、本轮修法
1. **指纹加流体**：`ae2qol$inputFingerprint()` 追加
   - 双输入仓的 `IDualInputInventory.getFluidInputs()`；
   - 机器自己的输入仓流体（`@Shadow getStoredFluids()`，对应 GT 的 `MTEMultiBlockBase.getStoredFluids()` L1903）。
2. **两读都为 0 时不判定**（`before > 0` 才进入判定）——没有可观测输入（纯流体/ME 供给）不是"没扣料"。
3. **并行口径显示**：`Ae2qolThreadEngine.Row` 新增 `setting`（= 维护仓设定值，经 `parallelSetting()` 取 `getEffectiveParallel()`），
   GUI 并行列显示 **`设定×批处理=实际`**（整除时，如 `1000×64=64000`）；不整除时显示 **`设定→实际`**（说明被上限压低）；
   列宽随之重排（12/16/28/26/32/**88**/42 = 244），进度条改 4 格让位。

### 四、验证（待回填）
- 构建与产物：待回填。

## 工作区决策记录 2026-10-05 (64) - **3.25.0-fix6：修「设 16 线程却只跑 1 条」+ 修「总耗电恒 0」**

### 一、现象（用户截图）
线程页：**活跃 1/16**、**空闲 14**、**总耗电 0 EU/t**；唯一在跑的那条 `#2` 显示进度 73%、剩 34t、
**并行 69888**、状态"运行中"。用户疑问："设 16、只有一个配方时，不该跑 16 份相同配方吗？"

### 二、根因（**两个都是我的实现错误**）
1. **只跑 1 条线程 = 空闲槽补位被"坏槽"堵死**（`ae2qol$tickThreads`）：
   3.25.0-fix2 的 P0 写法是"从 0 开始找第一个空闲槽，**失败就 `break`**"。
   于是一个**持续失败**的槽（典型是"刚完成那条线程的槽"——它下一份配方此刻可能正好起不来）
   会把**后面所有空闲槽永远挡在门外** ⇒ 永远只有 1 条线程在跑 ✔ 与截图完全吻合。
2. **总耗电恒 0 = EU 符号写反**（`ae2qol$fillSlotFromLogic`）：
   GT 的 `getCalculatedEut()` 返回的是**正数**（GT 自己在 `setEnergyUsage` 里才取负写 `mEUt`），
   我却写成 `-getCalculatedEut()` ⇒ 被 `Math.max(0L, …)` 夹成 0 ⇒ 每条线程的 `eutPerTick` 恒为 0
   ⇒ 汇总恒 0（机器的实际耗电仍由 GT 家族自己算，所以**没有免电**，只是**我们的显示与求和全错**）。

### 三、修法
1. 引擎新增 **`startCursor`（轮转游标）**：空闲槽补位改为"从上次的下一个槽开始轮转尝试"，
   坏槽最多消耗**一次**尝试，不再阻塞其余槽；仍然"**每 tick 最多起一条**"（P0 的防刷物品语义不变）
   ⇒ 16 条线程约在 16 tick（≈0.8 秒）内**逐个到齐**。
2. `slot.eutPerTick` 改为 `getCalculatedEut()`（**去掉那个负号**）⇒ 汇总/显示与"喂给 mEUt 的求和"都正确。

### 四、仍未定论（等日志）
**P1「并行/速度设定被忽略」**：截图里单线程并行 = **69888**（≈ 64 × 1092）。这既可能是
"批处理 64 × 按输入/EU 自适应出的 1092"，也可能是"设定值被覆盖"——由 fix4 加的**一次性诊断日志**
`[AE2QoL] 并行设定诊断：… 维护仓设定=… 实测本次并行=…` 判定（用户下次启动后即可给出）。

### 五、验证（待回填）
- 构建与产物：待回填。

## 工作区决策记录 2026-10-05 (63) - **3.25.0-fix5（紧急）：回退 WAILA 的 `@Local` 注入 —— 它导致启动即崩**

### 一、现象（用户报"游戏一直在崩溃"）
崩溃报告 `crash-2026-10-05_13.51.01-client.txt`（以及 13.49/13.50 共 4 份）：
`Description: Initializing game`，顶层 `LoaderException: java.lang.NoClassDefFoundError: gregtech/api/metatileentity/BaseMetaTileEntity`。

### 二、根因（**是 fix4 的 G5 引入的，我的责任**）
报告里紧跟的因果链：
```
Caused by: org.spongepowered.asm.mixin.injection.throwables.InjectionError: Critical injection failure:
    Callback method ae2qol$appendThreadLines(...)
Suppressed: com.llamalad7.mixinextras.sugar.impl.SugarApplicationException:
    Failed to validate sugar @Local(argsOnly = true, index = 1) List on method ...
```
- 本包的 **unimixins 0.3.1 不接受这种 `@Local` 写法**（sugar 校验失败）；
- 而注入失败在此被当作**致命**错误（`Critical injection failure`）⇒ `BaseMetaTileEntity` 的**类转换中断**
  ⇒ 后续连 `gregtech/api/metatileentity/BaseMetaTileEntity` 都 `NoClassDefFoundError` ⇒ **启动即崩**。
- 结论：**`@Local` 方案（fix4 的 G5 方案 b）在本包不可用**，必须改为
  **加 compileOnly 的 waila 依赖 + 写全 4 个参数**（方案 a，不使用 MixinExtras sugar）。

### 三、修复（本轮，最小且立即恢复可启动）
- `mixin/gt/MixinBaseMetaTileEntityWaila`：**移除 `@Inject` 与 `@Local`**，方法体保留作参考、不再注入
  ⇒ WAILA 只是**少几行**，绝不再影响类转换与启动。
- 版本号 → **3.25.0-fix5**（`gradle.properties` + `mcmod.info` 两条目）。

### 四、教训（记入坑位）
**带 sugar（`@Local`/`@ModifyExpressionValue` 等 MixinExtras）的注入一旦校验失败，在本包是"致命"而非"跳过"**：
它会打断目标类（这里是 GT 的 `BaseMetaTileEntity`）的类转换，导致**整个游戏起不来**。
⇒ 以后用 sugar 类注入必须先确认该写法在本包被接受（或先用 `require = 0` 试水），
且**部署前必须有一次“能启动到主菜单”的实机验证**（本轮的漏检点）。

### 五、下一步
- 按方案 (a) 重做 WAILA 线程行：在 `dependencies.gradle` 加 compileOnly 的 waila 依赖，处理器写全
  `(ItemStack, List<String>, IWailaDataAccessor, IWailaConfigHandler)`；**先只在本机启动验证不崩**，再谈功能。
- 其余 fix4 内容（P0/G1/G2/G3/G4/G6/扣料闸/P1 诊断）**与本次崩溃无关**，保持不动。

### 六、验证（待回填）
- 构建与产物：待回填。

## 工作区决策记录 2026-10-05 (62) - **3.25.0-fix4（续）：G6 广播改中央 server tick + P1 并行诊断**

### 一、G6：线程状态广播改由**中央 server tick** 驱动
- 新增 `hatch/thread/ThreadStatusTicker.java`：`@SubscribeEvent` 订阅 `TickEvent.ServerTickEvent`，
  每 `10` tick 调一次 `ThreadStatusBroadcaster.broadcastAll()`；
- `ThreadStatusBroadcaster.broadcastAll()`：遍历 `Ae2qolThreadEngine.allEngines()`（引擎新增的快照 API + `machine()`），
  对每台已启用的机器把计数清零后走原发送路径（不重复实现发送逻辑）；
- 在 `CommonProxy` 的 FML 总线注册处（紧跟 `WirelessBlockLinkManager` 之后）注册该 ticker；
- **移除** `MixinMTEMultiBlockBase` 里原先的两处 `maybeBroadcast(...)`（避免双倍流量）。
- **为什么必须改**：NH-Utilities 等加速机制对普通 GT 多方块走"直接跳 `mProgresstime` 并 `return true` /
  跳过 `updateEntity`"的快路径 ⇒ 挂在机器 tick 上的广播会稀疏甚至停发，WAILA 那行就不稳。

### 二、P1（并行/速度设定被忽略）——先定性，不盲改
- **已有证据**：启动日志（11:45:33）显示我们的 `MixinProcessingLogicSpeed` **确实被应用**
  （`Mixing gt.MixinProcessingLogicSpeed … into gregtech.api.logic.ProcessingLogic` +
  `@Inject::ae2qol$hatchControl` 注册成功）⇒ "设定被忽略"**不是**注入没生效。
- **新的判断（更可能）**：`64000 = 1000 × 批处理 64`（用户 WAILA 显示"批量处理 已开启"），
  而"改 1000→10 无变化"很可能是 **P0 那个根因的表象** —— 同一 tick 内多条线程都看到"未被扣减的完整输入"，
  于是每条都被**输入量**顶到上限，看起来就像"按电力与原料自适应"。
  该根因已由 P0（每 tick 只起一条线程）消除，**需要重新实测**才能判断 P1 是否仍存在。
- **因此本轮只加诊断、不改行为**：在 `MixinProcessingLogicSpeed` 增加一次性的
  `process()` RETURN 注入，打印「维护仓设定值 vs 本次实测并行值」：
  - 两者相等 ⇒ 设定生效，问题在别处（显示口径 / 输入快照）；
  - 两者不等 ⇒ 被机器自身并行或批处理覆盖，再按机器适配。

### 三、验证
- 构建：`BUILD SUCCESSFUL`（`EXIT=0`）；
- **最终产物**：`build/libs/AE2-QoL-3.25.0-fix4.jar`，**1,852,926 字节**，
  SHA256 `5B12CE4FD4DFB7F7A270503BB65471546CCE0DBE4B2281B7BE45577D0498E9B0`
  （包内 `mcmod.info` 两条目 `3.25.0-fix4`、`ThreadStatusTicker`/`ThreadStatusBroadcaster` 均已入包、
  WAILA 混入已登记）。**尚未部署**（等用户同意）。

## 工作区决策记录 2026-10-05 (61) - **3.25.0-fix4：真流体产物图标（G4）+ 扣料校验闸（先只告警）+ WAILA 线程行（G5）**

### 一、G5 WAILA 线程行（用户选定方案 b）
`mixin/gt/MixinBaseMetaTileEntityWaila` 改为**零参数处理器 + MixinExtras
`@Local(argsOnly = true, index = 1) List<String>`** 取 tip 列表 ⇒ 不再引用任何 waila 类型，
从而不会重演上次的 `InvalidInjectionException: Invalid descriptor`（那是"只写前两个参数"导致的）。
`compileJava` 通过、且**已核对** `@Local` 在编译基线中可用（`libs/modularui2-2.88` 同套 MixinExtras）。

### 二、G4 真流体产物图标
- `Ae2qolThreadEngine.Row` 增加 `FluidStack fluid` 字段（含值语义 equals/hashCode），
  并在 `PacketBuffer` 序列化里用 `writeNBTTagCompoundToBuffer(fluid.writeToNBT(...))` /
  `FluidStack.loadFluidStackFromNBT(readNBTTagCompoundFromBuffer())` 传输；
- `activeRows()` 口径：**物品优先**，没有物品输出（如蒸馏水这类纯流体配方）才用第一个流体输出；
- GUI `threadRow`：`row.icon != null` → `ItemDrawable`；否则 `row.fluid != null` →
  **MUI2 的 `com.cleanroommc.modularui.drawable.FluidDrawable`**（API 已用不含中文路径的 javap 副本确认：
  `FluidDrawable(FluidStack)` / `setFluid` / 实现 `IDrawable`）；
- `ThreadStatusBroadcaster`：WAILA 那一行的名字也改为"物品名优先、否则 `fluid.getLocalizedName()`"，
  纯流体配方不再显示成 `-`。

### 三、扣料校验闸（**先只告警**，不改行为）
- 在 `ae2qol$checkOne()`（= `doCheckRecipe()` + `postCheckRecipe()`）里对
  **输入总线 + 双输入仓**（`mInputBusses` / `mDualInputHatches`，Programmable-Hatches 的"限制输入仓"就是后者）
  取"物品总量指纹"，比较启动线程前后：**未减少**即说明"扣料对下一次计算不可见"，打一条 `WARN`（每台机器只报一次）。
- **为什么先只告警不当场拦**：ME 输入等"虚拟供给"机器的本机库存本来就不会变，直接拦会误伤正常机器；
  真正的防护是 P0 的"**每 tick 最多启动一条线程**"。本条负责把可疑情况**留痕**（本项目铁律：绝不静默）。
- **踩到的两个坑（值得记）**：
  1. 在 **GT 类型**上调用 MC 接口方法必须写 **SRG 名**：`bus.func_70302_i_()`（getSizeInventory）、
     `bus.func_70301_a(i)`（getStackInSlot）—— 这是坑位 #1 的又一次复现；
  2. 混入里用 `this.mInputBusses/mDualInputHatches` 前必须**先 `@Shadow` 它们**（否则 `cannot find symbol`）；
     另外 `IDualInputHatch.inventories()` 返回**通配迭代器**，要用 `var` 承接。

### 四、待回填 / 仍未做
- 构建与产物：待回填；
- 仍待办：**P1 并行/速度设定被忽略**的取证与修复；**G6** 线程状态广播改中央 server tick 驱动；
  CHANGELOG (60) 的产物数字；MOD_MAP/README/AGENT_CHECKPOINT 同步。

## 工作区决策记录 2026-10-05 (60) - **3.25.0-fix3：恢复主机 UI 输出显示（G1）+ 恢复耗电记账与 WAILA 耗电（G2）**

### 一、用户实测反馈（接着 (59)）
补报：① **主机 UI 里"生产中/输出"那一栏直接没有了**；② **WAILA 里看不到耗电**。
（另：线程页重叠、>8 条滚不动、参数页标签位置 —— 已在 `46f2ef2` 一并修完：列宽重排 + 行固定高度 +
`scrollDirection(GuiAxis.Y)` + 标签条移到左侧。）

### 二、根因
- **G1**：我在"外壳"里把**产物清空**（`overwriteOutputItems/overwriteOutputFluids` 空数组）以防重复结算，
  而 GT 的主界面正是读 `mOutputItems/mOutputFluids` 来显示"生产中" ⇒ 显示栏空了。
- **G2**：GT 的顺序是 `doCheckRecipe() → postCheckRecipe(result, processingLogic) → 才取 getCalculatedEut() 写 mEUt`；
  我在 `doCheckRecipe()` 一返回就读 EU ⇒ **每线程都读到 0** ⇒ 外壳 EU=0 ⇒ 家族把 `mEUt` 写成 0
  ⇒ WAILA/主界面的耗电整段消失（GT 对 0 耗电是隐藏不显示的）。

### 三、修法
- **G2**：新增 `@Invoker("postCheckRecipe")`，并加 `ae2qol$checkOne()` = `doCheckRecipe()` + `postCheckRecipe()`
  （三处计算入口统一走它）；`ae2qol$writeEnvelope` 里 **只有 `totalEut > 0` 才写 EU**，
  否则保留 `processingLogic` 里已定稿的值 ⇒ 家族写出的 `mEUt` 是真实值。
- **G1**：每 tick 把"**活跃线程待落地产物的并集**"写回 `mOutputItems/mOutputFluids`（**仅显示**）；
  而当 `mProgresstime + 1 >= mMaxProgresstime`（**本 tick 将要结算**）时**先置空**再让 GT 结算
  ⇒ 显示恢复且**不会重复落地产物**（不刷物品）。

### 四、待回填 / 未做
- 构建与产物：`BUILD SUCCESSFUL`（`EXIT=0`）；产物 `build/libs/AE2-QoL-3.25.0-fix3.jar`（**1,848,907 字节**，
  SHA256 `53909F3DA47B24812F00858463B9E4CC925BCBE1B8B21C653C76DA404A24E408`；后被 fix4 取代）；
- 仍未做（下一轮 fix4）：G4 的**真流体图标**（引擎 `Row` 加流体字段 + PacketBuffer 序列化 + `FluidDrawable`）、
  G5 WAILA 线程行（零参数 + `@Local` 修签名）、**扣料校验闸**（需先确认 `mInputBusses` 的 SRG 名）、
  **P1 并行/速度设定被忽略**、G6 广播改中央 server tick 驱动。

## 工作区决策记录 2026-10-05 (59) - **3.25.0-fix2（P0）：堵住多线程刷物品（每 tick 只起一条线程）**

### 一、用户实测（关键安全反馈）
溶解罐 + Programmable-Hatches 的**限制输入仓**（上下限 100×）：**1 线程**输出正好 100×；
**16 线程**却输出约 **16 × 100×**，而输入只扣了 100× ⇒ **刷物品**（用户未记录精确数字，但现象明确）。

### 二、根因（与 fix1 的"每线程各自算配方"设计直接相关）
同一 tick 内连续调用 N 次 GT 的 `doCheckRecipe()` → `processingLogic.process()`：每次都读到
**同一份尚未被扣减的输入快照**（虚拟/按配方供给的限制输入仓，其扣料在同 tick 内对下一次计算不可见）
⇒ N 次计算都按**同一份输入**算出 N 份产出，而实际只扣了 1 份（或远少于 N 份）。

### 三、修法（P0，最小改动，只动一个文件）
- `MixinMTEMultiBlockBase.ae2qol$runThreadCompute`（配方检查入口）：新增 **`startsLeft = 1`** 预算，本轮只起一条；
- `MixinMTEMultiBlockBase.ae2qol$tickThreads`（每 tick）：新增 **`startedThisTick`** 预算 ——
  线程完成后的"接续"与空闲槽的"补位"**合计每 tick 只允许起一条**；
- ⇒ 16 条线程在约 **16 tick（≈0.8 秒）**内逐步到位，**每次计算都发生在上一线程扣料生效之后**；
  这也更符合用户要的"错峰"语义。
- 产物落地仍**只用** GT 自己的 `addItemOutputs/addFluidOutputs`（不自行发明产物）。

### 四、本轮**未做**（诚实登记，下一轮）
- **扣料校验闸**（启动线程前后比对输入指纹，未减少则本 tick 停止起线程 + `WARN`）：**未实施**。
  原因：它要读 `mInputBusses` 里各仓的库存计数，涉及 MC 接口方法的 **SRG 名**（本项目坑位 #1），
  必须先确认签名再动，否则很容易变成"静默失效"；当前由"每 tick 一条"从根上消除同 tick 快照问题。
- 仍待办：**并行/速度设定被忽略**（P1）、**G1 主界面输出栏 / G2 WAILA 耗电 / G3 标签左置 / G4 线程页重排+流体图标 / G7 滚动**（P2）。

### 五、验证
- 构建：`.\gradlew.bat build --offline -x spotlessJavaCheck -x spotlessCheck` ⇒ **`BUILD SUCCESSFUL`（`EXIT=0`）**；
- 产物：`build/libs/AE2-QoL-3.25.0-fix2.jar`，**1,847,588 字节**，
  SHA256 `A392FF49C857A242BFE24836A7BC0E09D591ED6BF0893DF6155DA095220364A6`；版本号两条目 → `3.25.0-fix2`。
- **待用户实测**：同配方（溶解罐 + 限制输入仓 100×）下 **1 线程 vs 16 线程的产出必须相同**（输入相同 ⇒ 产出相同）；
  16 线程的"到齐"会分成约 16 tick，属预期。

## 工作区决策记录 2026-10-05 (58) - **3.25.0-fix1：线程引擎跟随机器进度（修"加速机制失效"）+ 耗电不再写 0 + 线程页列宽**

### 一、用户实测反馈（8 张截图）
线程页确实跑起来了（16/16 活跃、逐条进度、关闭后回到 0/1 空闲），但暴露：
① **并行/速度设定被整体忽略**（改 1000→10 产出与耗时完全不变；现象是"按电力与原料自适应最大并行"）；
② **加速火把 / 时间之瓶等加速机制全部失效**；
③ **总耗电恒 0 EU/t**；
④ **WAILA 完全没有"线程"行**；
⑤ 线程页列宽不足（"15%" 与 "剩108t" 叠在进度条上）。

### 二、根因（逐条，含证据）
- **② 加速失效**：用户指出时间之瓶来自 **NH-Utilities** 且"所有加速机制都类似"⇒ 读其源码实证：
  `BaseMetaTileEntityAcceleration_Mixin.tickAcceleration()` 对普通 GT 多方块走**快路径**——
  `multiBlockBase.mProgresstime = Math.min(maxProgress, currentProgress + tickAcceleratedRate); return true;`
  即**直接改写 `mProgresstime` 并跳过该 TE 的 updateEntity**（不跑 tick）。
  而我们的引擎把"推进"写在 `incrementProgressTime` 里、且**每 tick 无条件把 `mMaxProgresstime` 重写成"最长线程剩余"**
  ⇒ 既无视它跳的进度，又把它跳上去的进度压回去 ⇒ 加速完全失效（**双重**原因）。
- **④ WAILA 一行都没有**：日志硬证据（`fml-client-latest.log` 11:45:20）：
  `[mixin/ggfab] Mixin apply for mod ae2_qof failed mixins.ae2_qof.json:gt.MixinBaseMetaEntityWaila … InvalidInjectionException: Invalid descriptor`
  ⇒ 我把注入处理器写成 `(ItemStack, List<String>, CallbackInfo)`（以为可省略尾部参数），而目标
  `getWailaBody(ItemStack, List, IWailaDataAccessor, IWailaConfigHandler)` 有 4 个参数 ⇒ **整个混入没有被应用**。
  与"加速跳过 tick"无关，是我的签名错误。
- **③ 耗电 0**：我在 `doCheckRecipe()` 返回后立刻读 `processingLogic.getCalculatedEut()`，而 GT 的顺序是
  `doCheckRecipe → postCheckRecipe → 才取 getCalculatedEut()`（见 GT `checkProcessing()` 与 `setEnergyUsage`）。
- **① 并行/速度被忽略**：**根因仍未定**（本轮未取证完；待查该机器 `setupProcessingLogic` 是否自设
  `maxParallelSupplier`、以及 `64000 = 1000 × 批处理 64` 是否成立）。**已明确记录为未结项**，下一轮继续。

### 三、本轮改动
- `mixin/gt/MixinMTEMultiBlockBase.java`：
  - **F1** 新增 `ae2qol$lastProgress`，每 tick 计算 **`delta = mProgresstime - 上次观察值`**（下限 1、处理完成归零），
    线程按 `remain -= delta` 推进 ⇒ 任何"跳进度"式加速（NH-Utilities 等）自动对线程生效，无需逐个模组适配；
  - **F2** 总时长改为**只许向外扩展**：`if (mProgresstime + maxRemain > mMaxProgresstime) mMaxProgresstime = …`，
    不再无条件重写（这是把加速进度压回去的直接原因）；
  - **F4** `mEUt` **只有拿到正值才改写**，拿不到就保留家族/GT 自己算好的值 ⇒ 杜绝"耗电显示 0"的免电路径。
- `hatch/AE2MaintenanceHatchUniversal.java`：**F5** 线程行分列宽度重排（进度条 52 / 进度+剩余 72 / 并行 48 / 状态 44），
  不再叠字。
- `mixin/gt/MixinBaseMetaTileEntityWaila.java`：**暂时停用注入**（保留代码与注释，说明两种正确修法），
  避免启动时报 `InvalidInjectionException`；WAILA 的正式修法待用户选择依赖方案后实施。
- 版本号：`gradle.properties` / `mcmod.info`（两条目）→ **3.25.0-fix1**。

### 四、未结项（下一轮）
1. **WAILA**：二选一修签名——(a) 加 compileOnly 的 waila 依赖写全 4 参数；(b) 处理器零参数 + MixinExtras `@Local(argsOnly=true,index=1)` 取 tip 列表；
2. **并行/速度被忽略**：查 `setupProcessingLogic`/批处理 ×64/`maxParallelSupplier` 三处；
3. **F3**：把广播从"机器 tick"迁到**中央 server tick 驱动**（加速时机器 tick 会稀疏，WAILA 需要稳定节拍）。

## 工作区决策记录 2026-10-02 (57) - **3.25.0（提交 2/2）：WAILA 显示线程进度**

### 一、口径（线框稿已确认）
常态：**1 行汇总**（活跃 x/N · 总并行 · 总耗电 EU/t）+ **最慢的 2 条**线程；**潜行(Shift) 展开到最多 8 条**；
取不到快照时**一行都不追加**（不影响其它 WAILA 信息）。

### 二、取证（决定注入点）
- GT 自己的 Waila 提供器 `gregtech/crossmod/waila/GregtechTEWailaDataProvider.getWailaBody(...)` 会调用
  `((IGregtechWailaProvider) tile).getWailaBody(itemStack, currenttip, accessor, config)`，而 `tile` 就是
  **`BaseMetaTileEntity`**（其 `getWailaBody` 在 GT 源码 :617）⇒ 在它的 **RETURN** 追加行即可覆盖**所有 GT 机器**（含第三方，它们同样被它包着）。
- **本模组编译依赖里没有 waila** ⇒ 注入方法只声明目标参数的前两个（`ItemStack` 与 `List<String>`，原版/JDK 类型）
  加 `CallbackInfo`（Mixin 允许省略尾部参数），**不引用 `IWailaDataAccessor`**；潜行判断直接用客户端玩家 `isSneaking()`。
- **WAILA 读的是客户端那份 TE**，而 GT 没有下发入口（3.24.0-fix2 的取证）⇒ 必须自建通道。

### 三、实现
- **新增 `network/ThreadStatusPacket.java`**（S2C）：汇总（活跃/总数/总并行/总耗电）+ **最多 8 条**明细
  （编号/状态/百分比/剩余/并行/**产物显示名**，不带 ItemStack）；**每 10 tick 一次、只发给正在跟踪该区块的玩家**；
  客户端按 `dim:x:y:z` 存小表，**超过 2 秒未更新即失效**（机器被拆/停转/离开视距后自动不再显示，无需额外的卸载钩子）。
- **新增 `hatch/thread/ThreadStatusBroadcaster.java`**：按 10 tick 节流组包（**只取剩余最多的 8 条**，与潜行展开上限一致），
  发送对象与区块包一致（`PlayerManager.isPlayerWatchingChunk`）。
- **新增 `mixin/gt/MixinBaseMetaTileEntityWaila.java`**：`@Inject(getWailaBody, RETURN)` 追加行（常态 2 条、潜行 8 条）；
  **已在两份 `mixins.ae2_qof.json`（`src/main/resources/` 与仓库根）同时登记**（本项目坑位：两份必须一致，漏登记会**静默失效**）。
- `mixin/gt/MixinMTEMultiBlockBase.java`：在"计算"与"每 tick 推进"两处调用广播器（内部自行节流）。
- `network/ModNetwork.java`：注册 `ThreadStatusPacket`（`Side.CLIENT`，沿用 `discriminator++`）。
- lang：中/英各 +1 条 `ae2_qof.threads.waila.summary`。

### 四、构建与最终产物（含 WAILA，取代 (56) 里记录的中间产物数字）
- `.\gradlew.bat build --offline -x spotlessJavaCheck -x spotlessCheck` ⇒ **`BUILD SUCCESSFUL`（`EXIT=0`）**；
- 产物 `build/libs/AE2-QoL-3.25.0.jar`，**1,847,373 字节**，
  SHA256 `962073123F746F708CED0661C3B98989F7B4736961DB209A1C68908E5D926FB5`；
- 包内核对：`ThreadStatusPacket`(+`$Handler`)、`ThreadStatusBroadcaster`、`MixinBaseMetaTileEntityWaila` 均已入包；
  **包内 `mixins.ae2_qof.json` 已登记 WAILA 混入**；包内 lang 含 `ae2_qof.threads.waila.summary`。

### 五、待实测（与提交 1/2 一起）
① 看那台机器的 WAILA：常态应出现「线程 活跃 x/N 总并行 总耗电」+ 最慢 2 条（产物名/百分比/剩余/并行/状态）；
② **按住 Shift** 应展开到最多 8 条；③ 拆掉维护仓或线程改回 1 ⇒ 这行**消失**（快照失效）；
④ 停转的机器 2 秒后这行自动消失（不残留脏数据）。

## 工作区决策记录 2026-10-02 (56) - **3.25.0（提交 1/2）：线程引擎 + 维护仓「线程」页**

### 一、用户口径（Stage 0 拍板）
TST 式 **N 条线程**：各自匹配配方、各自计时、各自扣料与落地产物；只匹配到一个配方时就跑 **N 份相同配方**、每份各有自己的并行；
**沿用「万能维护仓」的线程字段**（上限 64）、**以"装了我们的维护仓且线程>1"为开关**、**电力不够自动降线程**、**替掉旧的跨配方合并逻辑**；
必须在 **机器 UI 或 WAILA 里看见每条线程的进度**（线框稿已确认：汇总一行 + 只列活跃线程的可滚动列表，可见 8 行，空闲折叠计数；浅底深字）。

### 二、架构取证（决定实现骨架）
- GT 机器只有**一套**进度/耗电/产物字段（`MTEMultiBlockBase.runMachine()` / `checkProcessing()`）⇒ "N 条线程各自进度"必须在机器之外维护；
- 各家族共享的"算配方"入口是 **`MTEMultiBlockBase.doCheckRecipe()`**（GT 原生 `checkProcessing()` L1103 调它；
  TST 的机器如 `TST_HephaestusAtelier:512`、`GT_TileEntity_IndustrialMagicMatrix:559` 也调它）；GT 原生实现**只跑一个配方**（遍历双输入仓，第一个成功即 return）；
- 共享的"推进/落地"入口是 **`incrementProgressTime()`**（每 tick）与 `addItemOutputs/addFluidOutputs`（完成时）；
- ⇒ 拦截点定为 `doCheckRecipe`（计算）+ `incrementProgressTime`（推进），"应用结果"那一步不动（各家族自己写）。

### 三、实现
- **新增 `hatch/thread/Ae2qolThreadEngine.java`**：每台机器一份引擎（`WeakHashMap`），**64 条线程槽**，每槽记
  `状态/总时长/剩余/本线程并行/每 tick 耗电/产物/图标`；汇总（活跃数、最长剩余、总并行、总耗电）；
  **`applyPowerLimit(可用EU)`：缺电时从尾部把装不下的线程降级为 `缺电降级`，而不是整台停机**（用户口径）；
  开关 = 找到该机器里的 `AE2MaintenanceHatchUniversal` 且 `getEffectiveThreads() > 1`；
  另带 **维护仓→主机反查表**（维护仓在 GT 里没有指向主机的后向引用）与给 UI 的行快照 `Row`（**PacketBuffer 序列化**，
  与库存统计终端的 `GenericListSyncHandler` 写法一致；`equals/hashCode` 做值语义，避免同步每 tick 狂发包）。
- **`mixin/gt/MixinMTEMultiBlockBase.java`**（原 `shouldCheckMaintenance()` 恒 false 保留）：
  ① `@Inject(doCheckRecipe, HEAD, cancellable)`：接管时**循环 N 次调用 GT 原始的 `doCheckRecipe()`**
  （`@Invoker` + `computing` 递归防护），每条线程各自消耗自己的输入份额；随后把 `processingLogic` 改写成
  **外壳结果**（产物留空、时长=最长线程剩余、耗电=活跃线程求和）；
  ② `@Inject(incrementProgressTime, HEAD)`：每 tick 递减各线程，**完成时用 GT 自己的 `addItemOutputs/addFluidOutputs` 落地产物**，
  并**立刻为该线程找下一个配方**（这就是"错峰"）；同时按可用电量降线程（只在降级数量变化时记一行日志，不刷屏也不静默）；
  ③ 只要还有线程在跑就把 `mMaxProgresstime` 顶到最长线程剩余（保证机器不提前结算）；`mEUt` 按活跃线程求和（沿用 GT 的负数约定）。
- **`mixin/gt/MixinProcessingLogicSpeed.java`**：旧的"跨配方合并接管"分支**摘除**（职责归线程引擎），
  该方法标 `@Deprecated` 留作对照（下一轮清理）；并行/速度仍按原样喂给 GT 自己的计算。
- **`hatch/AE2MaintenanceHatchUniversal.java`**：界面分成**「参数」/「线程」两页**（右侧标签条，沿用 MK.III 样板窗做法），
  线程页 = **汇总一行（活跃 x/N · 总并行 · 总耗电 EU/t）+ 表头 + 只列活跃线程的可滚动列表（8 行，含编号/产物图标/进度条+剩余t/本线程并行/状态）+ 空闲与缺电降级折叠行**；
  数据走 **MUI2 实时同步**（`IntSyncValue/LongSyncValue` + `GenericListSyncHandler` + `DynamicSyncedWidget`，实时、只对打开界面的玩家，不新增网络包）。
- 语言键：中/英各新增 21 条 `ae2_qof.threads.*`（页签、汇总、表头、状态、剩余）。

### 四、构建与产物
- `.\gradlew.bat build --offline -x spotlessJavaCheck -x spotlessCheck` ⇒ **`BUILD SUCCESSFUL`（`EXIT=0`）**；
- 产物 `build/libs/AE2-QoL-3.25.0.jar`，**1,838,048 字节**，
  SHA256 `838865CEF407596EB1857CCF336789F90C9B02B6EC6940ED5AC1CEA3A519AFD0`
  （注：首次构建时 `mcmod.info` 尚未改成 3.25.0，重建后包内两条目均为 `3.25.0`，以上为最终产物）；
- 版本号：`gradle.properties` / `mcmod.info`（两条目）→ **3.25.0**（加功能升 0.1）。

### 五、风险与已知边界（务必配合实测）
1. **产物落地**用 GT 自己的 `addItemOutputs/addFluidOutputs`，算配方时 GT 已校验输出空间；但**多条线程同时起跑**时，
   它们看到的是同一份"当前输出空间"，若总产出超过输出总线容量，完成时的落地可能装不下 ⇒ 已加 **WARN** 留痕（不静默丢）；
2. **完全自研配方循环**的机器（例如 PH 的 `IngredientDistributor`，用自家 calculator）不走 `doCheckRecipe` ⇒ **本引擎不生效**（已与用户确认"能覆盖才覆盖"）；
3. 覆写 `onPostTick` 且**不调 `super`** 的机器不会走到 `runMachine`/`incrementProgressTime` ⇒ 同样不生效（逐类核对留待 Phase 2）；
4. 旧的跨配方方法仍留在文件里（`@Deprecated`，无调用点），下一轮清理。

### 六、待实测（Phase 1 验收，3-4 台典型机器）
① 装了我们的维护仓、线程设为 4~8 的 GT 多方块：打开维护仓 → **「线程」页**应看到汇总与逐条进度在跑；
② 线程=1 或拆掉维护仓 ⇒ 完全回到 GT 原生行为（可逆性）；
③ 只放一种输入 ⇒ 应看到 **N 条线程跑同一配方**、每条各自进度；混放多种输入 ⇒ 不同线程跑不同配方（错峰）；
④ 拉低电力 ⇒ 活跃线程数下降且状态显示"缺电降级"，**机器不停机**；
⑤ 产物/耗电与 GT 原生单线程对照（同配方下总产出与总耗电应约为 N 倍，且**不得出现凭空多出/吞掉物品**）。

### 七、下一步
- **提交 2/2（WAILA）**：常态 1 行汇总 + 最慢 2 条，潜行展开最多 8 条；因 WAILA 读客户端 TE，需新增**每 10 tick 的降频 S2C 小包** + 客户端按坐标小表（方块移除/区块卸载清理）。

## 工作区决策记录 2026-10-02 (55) - **3.24.0-fix2：修「样板剪贴板剪切/粘贴后，机器的样板窗不立即刷新」**

### 一、现象（用户实测 + 截图）
用样板剪贴板**剪切**（或**粘贴**）之后，机器的**样板窗格子**仍旧显示旧样板；**把窗关掉重开也不行**，
必须**走开再回来（区块重载）**才正确；而 **AE2 接口终端 / 下单侧一直是即时正确的**。
用户给的验收标准：**不关窗、不走开**，剪切完成后那台机器的格子应**立刻变空**。

### 二、根因链（全部有证据）
1. 样板窗的格子读的是**客户端自己 TE 里的 `pattern[]`**：`MTEPatternCraftingBufferMKIII.java:422-424`
   把 `new ItemStackHandler(acc.getAe2qolPattern())` 交给 `ModularSlot`（L441 / L462）；MUI2 的
   `ItemStackHandler(ItemStack[])` 内部是 `Arrays.asList(该数组)` ⇒ **绑的是那个数组对象**；
2. 样板剪贴板只在**服务端**改数组，随后调 `onPatternChange()` / `refresh()` —— 这两者只影响 **AE 侧**，
   所以"AE 接口终端/下单即时正确"与"窗里不刷新"同时成立；
3. GT 5.09.54.133 **没有**给外部用的"通知客户端刷新本机数据"入口（实例 `gregtech-5.09.54.133.jar` 字节码实证）：
   `IGregTechTileEntity` 无 `issueClientUpdate`；`issueTileUpdate()` 是 **default 空实现**（`Code: 0: return`）；
   `BaseMetaTileEntity` 只覆写 `readFromNBT`/`writeToNBT`/`receiveClientEvent`，**不实现** `getDescriptionPacket`；
4. ⇒ 客户端那份数组只能靠**区块包**（1.7.10 区块包内含 TE 的完整 NBT）更新 ⇒ **只有"走开再回来"生效**；
   "重开窗口无效"也随之解释：重开的窗仍读同一份陈旧数组。

### 三、修法（用户选定「方案 A：原版 TE 数据包直推」）
- 新增 `ph/PatternClientSync.java`：动作完成后构造**原版** `S35PacketUpdateTileEntity`
  （第四参数 1，内容 = `((TileEntity) base).writeToNBT(nbt)`），只发给**正在跟踪该区块**的玩家
  （`PlayerManager.isPlayerWatchingChunk(player, chunkX, chunkZ)`）。客户端收到后走
  `TileEntity.onDataPacket → readFromNBT` —— **与区块重载完全同一条应用路径**
  （GT 自己的 `IGregTechTileEntity` 注释即 `@see TileEntity#onDataPacket(NetworkManager, S35PacketUpdateTileEntity)`）
  ⇒ 不需要新网络包、不需要客户端处理器，也不会出现"自行解析 NBT"的语义偏差；
- `ph/PatternSlotPersistence.load` 改为**长度一致时原地写入**（不替换数组对象）：这样**已经打开的窗口**里那份
  `Arrays.asList(数组)` 视图也能立刻看到新值（否则只有重开窗才刷新）；
- 调用点：`item/ItemPatternClipboard` 的**剪切**与**粘贴**后各下发一次；**复制**只改剪贴板、不改机器 ⇒ 无需下发。

### 四、风险与边界
- 载荷是这台机器的**整份 TE NBT**（含 `BUFFER_*` 与样板，与区块重载同内容）；由玩家手动动作触发、频率极低；
- 只发给区块跟踪者（不广播全服）；下发失败**只记 WARN**，不影响服务端数据、AE 侧与业务流程；
- 选它而不是自建分片包：分片包要额外写分片/缺片校验/客户端应用，收益只是省流量（备选方案 B，未采用）。

### 五、验证与产物
- 构建：`.\gradlew.bat build --offline -x spotlessJavaCheck -x spotlessCheck` ⇒ **`BUILD SUCCESSFUL`（`EXIT=0`）**；
- 产物：`build/libs/AE2-QoL-3.24.0-fix2.jar`，**1,821,856 字节**，
  SHA256 `04804B36C311F99400E6D7E3695291CA9D9F74201969209E8C618B4B1C813BA2`；
- 产物核对：`ph/PatternClientSync.class` 已入包；字节码实证 `new S35PacketUpdateTileEntity(IIIILNBTTagCompound;)`；
  包内 `mcmod.info` 两条目均为 `3.24.0-fix2`。

### 六、待用户实测
1. **剪切**：对 MK.III（或 MK.IV）剪切 → **不关窗、不走开** → 打开该机器样板窗 ⇒ 格子**应已是空的**；
2. **粘贴**：粘贴后立刻开窗 ⇒ 应已是新样板；
3. **复制**：机器状态不应有任何变化（回归检查）；
4. AE2 接口终端/下单侧保持即时正确；
5. 若仍不刷新：看日志有没有 `[AE2QoL] 样板同步：… 的 TE 数据已下发给 N 名跟踪该区块的玩家`；
   **N=0 说明"区块跟踪者"判定没命中**（那就要改用半径广播），按这条日志即可分辨。

### 七、未解决（另开一轮）
同一轮里用户还报了**「样板网格第一列显示不全」**。已量清几何（面板 `WIDTH=168`、滚动区 `size(162,162)` 且 `pos(3,3)`、
内容宽 162），并用字节码**推翻了"左侧滚动条压住第一列"的猜测**：`new VerticalScrollData()` → `this(false,-1)`
⇒ `axisStart=false` ⇒ `drawScrollbar` 里 `x = area.w() - thickness`，滚动条画在**右**侧。
用户补充"红框那条竖条是**两个 UI 之间的背景**"，仍缺一张局部图定案 ⇒ **本轮不改**，等局部截图后再动。

## 工作区决策记录 2026-10-02 (54) - **3.24.0-fix1：给「样板剪贴板」补图标染色（用户追问"材质/本地化/tooltip"后自查出的缺口）**

### 一、用户追问与逐项自查（只读取证）
用户问「你材质，和本地化键都做了吗，tooltips 写了吗」。逐项核对结果：

| 项 | 结论 | 证据 |
|---|---|---|
| **本地化键** | ✅ **已做** | 3.24.0 新增中/英各 **25 条**（MK.IV 7 条 + 剪贴板 18 条），已在**构建产物 jar 内**核对到 |
| **tooltip** | ✅ **已做** | MK.IV：GT 机器 tooltip + 3 行 `desc`；剪贴板：`addInformation` 三行用法 + **当前模式**（切模式后 tooltip 会变） |
| **材质** | ❌ **有缺口**（本轮补一半） | ① 剪贴板 `setTextureName(appliedenergistics2:ItemEncodedPattern)` 但**漏了染色** ⇒ 显示为未染色的 AE2 编码样板原图，与真样板几乎无法区分（本模组另两个物品都染色：通配样板绿 `0x5CE65C`、批量生成器青 `0x5CE6E6`）；② **MK.III 本就没有贴图代码**，外观继承 PH 基类的 `getTexturesActive/getTexturesInactive`（`BlockIcons.OVERLAY_ME_CRAFTING_INPUT_BUFFER`）⇒ 复制的 MK.IV 外观与 MK.III、乃至 PH 原版机器**完全相同** |

### 二、本轮改动（用户选择"只补剪贴板染色"）
- `item/ItemPatternClipboard` 新增 `getColorFromItemStack` → **紫 `0xC77DFF`**（注释写明与绿/青的取值依据）；
- lang 中/英 `ae2_qof.clipboard.tooltip.0` 首行加 `§d` 标记，并注明三色区分（紫=剪贴板 / 绿=通配样板 / 青=生成器）；
- 版本 `3.24.0` → **`3.24.0-fix1`**（`gradle.properties` + `mcmod.info` 两条目）。
- **不改** MK.IV 外观（用户决定，理由：PH 家族机器本就同款外观，硬换 GT 现成覆盖层反而会与其它 ME 机器撞脸）；
  已登记为**外观约定**（见 README / 本节）：MK.IV 靠**显示名与 tooltip** 区分；要专属外观需另行提供 16×16 素材。

### 三、坑位复现（值得记）
核对编译产物时我用 `javap | Select-String getColorFromItemStack` **查不到该方法**，一度以为没编进去 ——
真实原因是 **1.7.10 编译产物里方法名是 SRG 名**：
`getColorFromItemStack` → **`func_82790_a`**、`addInformation` → `func_77624_a`、
`onItemRightClick` → `func_77659_a`、`onItemUse` → `func_77648_a`。
**教训**：核对 1.7.10 字节码要么用 SRG 名，要么直接看 `-c` 里的 `ldc` 常量，不能按源码方法名 grep（本项目老坑的又一次复现）。

### 四、验证与产物
- 构建：`.\gradlew.bat build --offline -x spotlessJavaCheck -x spotlessCheck` ⇒ **`BUILD SUCCESSFUL`（`EXIT=0`）**；
- 产物：`build/libs/AE2-QoL-3.24.0-fix1.jar`，**1,819,553 字节**，
  SHA256 `72C21052A3DC465C9FE5E5BF1469ADA69BE965CF6A87C03339D602AEF0028AD6`；
- 产物核对：`func_82790_a` 字节码 = `ldc #88 // int 13073919`（**= 0xC77DFF 紫** ✅）；
  包内 `mcmod.info` 两条目均为 `3.24.0-fix1`；包内 `zh_CN.lang` 的 `clipboard.tooltip.0` 已带 `§d` 与新文案。

## 工作区决策记录 2026-10-02 (53) - **3.24.0：新增「编程样板输入总成 MK.IV」（360 槽）+ 修 MK.III「样板不进存档」+ 新增「样板剪贴板」**

### 一、用户诉求（三条，逐条对应下面的实现）
1. **样板总成从 144 槽扩到 360 槽**；做法选「**新做 MK.IV**，玩家自己把 MK.III 换成 MK.IV」（不就地改 MK.III）。
2. 迁移手段：**做一个剪切/粘贴工具**（因为换机器不会自动带数据）。
3. 附带发现并同意修：**MK.III 疑似"样板不进存档"**（见 §三），本轮一起修。

### 二、MK.IV（新机器）
- `ph/MTEPatternCraftingBufferMKIV.java`：**MK.III 的复制品**，只改 `PATTERN_SLOTS 144 → 360`
  （`TOTAL_ROWS` 自动 40、`GRID_COLS=9`/可见 9 行滚动不变）、`MTE_ID = **32109**`、
  `MTE_NAME = ae2qof.hatch.input.buffered.me.mkiv`，其余（24 缓冲、每缓冲 32 物品 + 32 流体、
  tier 10、内部 `Inst`、样板窗布局与"改"按钮等）与 MK.III **逐字一致**。
- `ph/PhIntegration.register()`：同一 PH 守卫内注册 MK.IV，配方 **`cCc/CXC/cCc`，X = MK.III ×1**
  （C = 大师电路、c = 高级电路）⇒ 玩家的路径就是"拿 144 那台 + 电路"；并把
  `MTEPatternCraftingBufferMKIV.Inst.class` 注册进 **AE2 接口终端注册表**（漏了它 AE2 接口终端与本模组
  样板终端都看不见这台机器 —— 与 MK.III 同一个坑）；创造页 `AE2QoLCreativeTab` 追加 `mkivStack`。
- ⚠️ 为什么不能"继承 MK.III 再覆盖常量"：`PATTERN_SLOTS` 是 `public static final int` 且被
  **私有方法** `ae2qol$ensureSlots()` 直接引用（编译期内联 + 私有方法只认本类常量）⇒ 只能独立复制。

### 三、修 MK.III「样板不进存档」（既有 bug，根因如下）
- **根因**：PH 只在自己的内部类 `PatternDualInputHatch$Inst` 里实现 `saveNBTData/loadNBTData`
  （写 `patternSlots` 的 `i0..iN` + `multiplier`）；而我们的方块实体是
  `MTEPatternCraftingBufferMKIII$Inst`，**直接继承 `PatternDualInputHatch`、不在那条继承链上**
  ⇒ 基类链只保存 `BUFFER_*` 等缓冲，**`pattern`/`multiplier` 从来没有被写过**
  （全仓搜索：除 PH 自己那个内部类外，没有任何代码写这两个键）。
- **修法**：新增 `ph/PatternSlotPersistence.java`（我们的、PH 键名兼容的存读档），并给
  `MixinPatternDualInputHatchAccess` 增加 5 个 `@Accessor`（`customName`/`additionalConnection`/
  `allowopt`/`normalopt`/`saved`）+ 1 个 `@Invoker`（`updateValidGridProxySides`），
  把 PH 的伴生状态（含 AE 代理 `getProxy().readFromNBT/writeToNBT`）也一并持久化。
  MK.III 与 MK.IV 都接上（`loadNBTData` 读 + `ensureSlots()` 自愈；新增 `saveNBTData` 写）。
  读档按目标槽位重建数组 ⇒ **144 的旧档可被 360 新机器安全读入**（前 144 原位、其余留空、倍率补 1）。
- 兼容性：键名与语义完全照 PH ⇒ 两个模组的存档可互读；`allowopt` 在 PH 里默认 true，
  故老档缺该键时按 true 处理（不照抄 PH 的 `getBoolean` 默认 false，避免把开关误关）。

### 四、样板剪贴板（`item/ItemPatternClipboard.java`）
- **用法**：右键空中 = 循环切换模式（复制 / 粘贴 / 剪切，聊天栏提示）；**潜行 + 右键空中** = 查看状态；
  **右键机器** = 按当前模式执行。
- **只在我们的 MK.III / MK.IV 上生效**（`instanceof` 判定，不误伤 PH 自己的机器与其它模组）。
- **全部逻辑在服务端、不新增网络包**：1.7.10 里右键方块会走服务端 `onItemUse`、右键空中走
  `onItemRightClick`（两端都调，故用 `world.isRemote` 只让服务端改状态）⇒ **"点哪台机器"由服务端按坐标解析，
  样板数据根本不经过网络**，天然避开 1.7.10 的单包上限（360 张样板 NBT 上百 KB，塞一个包必炸）。
- **剪贴板存玩家存档** `PlayerPersisted`（`EntityPlayer.getEntityData()`）下的 `ae2qolPatternClipboard`
  ⇒ 跨维度、退出重进都在，可当临时备份；内容与 PH 存读档同格式（`patternSlots` + `multiplier`）。
- **剪切的安全性**：读取 → 写入玩家剪贴板 → **确认写入之后**才清空源；写失败则源不动并打 WARN。
- **粘贴**：按目标槽位重建数组（超出部分明确提示"未搬入"，不静默截断）、倍率一并搬运、
  复位两个缓存数组并 `onPatternChange()` + `refresh()`（与样板窗改完槽位后的动作一致）。
- 物品在 `PhIntegration.register()` 里注册（**只在装 PH 时存在**）：它引用 PH 类型，必须与两台机器同一套
  "守卫之后再加载"的纪律；物品贴图按名引用 AE2 的样板贴图（不分发素材，与通配样板同一做法）。

### 五、验证与产物
- 构建：清 `build\classes|tmp\mixins|libs` 后 `.\gradlew.bat build --offline -x spotlessJavaCheck -x spotlessCheck`
  ⇒ **`BUILD SUCCESSFUL`（无管道取码 `EXIT=0`）**；
- **产物核对**（`jar tf` + 解包后 `javap`）：
  `ph/MTEPatternCraftingBufferMKIV.class`、`…MKIV$Inst.class`、`ph/PatternSlotPersistence.class`、
  `item/ItemPatternClipboard.class`、`mixin/ph/MixinPatternDualInputHatchAccess.class` **均已入包**；
  `javap -constants` 实证 MK.IV：`MTE_ID = 32109`、`PATTERN_SLOTS = 360`、`TOTAL_ROWS = 40`；
  **MK.III 与 MK.IV 均已有 `saveNBTData` + `loadNBTData`**；包内 `zh_CN.lang` 含 `me.mkiv.*` 与
  `item.ae2_qof.pattern_clipboard.name` 等键；
- 产物：`build/libs/AE2-QoL-3.24.0.jar`，**1,819,391 字节**，
  SHA256 `42756A0AA120D07504B989D008DA1FA6CDA66B5A44A3E6D521AC6DC997ACC4AF`（含更新后的指南页）；
- 版本号：`gradle.properties` / `mcmod.info`（两条目）→ **3.24.0**（按"加功能升 0.1"）。

### 六、待用户实测（进游戏后）
1. **MK.IV 存在且能合成**：创造页能看到「编程样板输入总成 MK.IV」；用 MK.III ×1 + 大师/高级电路 合成；
2. **MK.IV 装到多方块上**：AE2 接口终端与本模组样板终端都能看见它；样板窗 9 列 × 9 可见行、可滚动 40 行；
3. **搬家流程**：样板剪贴板 右键空中 切到「复制」→ 右键 MK.III → 切到「粘贴」→ 右键 MK.IV
   ⇒ 144 张样板与倍率原样出现在 MK.IV 前 144 槽；随后可「剪切」清空 MK.III（或手动清）；
4. **存档修复验证（关键）**：往 MK.III **与** MK.IV 各放几张样板 → 退出世界 → 重进 ⇒ **两台都还在**
   （这是本轮修的 bug 的验收点）；
5. 反例保护：对非我们机器（例如 PH 原版总成 / 普通方块）右键应提示"目标不是本模组的样板总成"，
   且不产生任何改动。

### 七、风险与回退
- 风险：① `32109` 已按 b3 全表 + 我们已用号核对，若整合包里还有别的私货模组占用它会在启动时报错（日志会点名）；
  ② `rows()` 变 40 会让 AE 接口终端多 24 行（AE 条目按像素滚动，需实测滚动条）；
  ③ 剪贴板内容存玩家存档，360 张样板的 NBT 体积较大（数十~上百 KB），属正常范围；
- 回退：`git revert <本提交>`；或单独把 `PhIntegration` 里的 MK.IV/剪贴板注册段落去掉（MK.III 与其余功能不受影响）。

## 工作区决策记录 2026-09-28 (52) - **3.23.2-fix1：修「专用服务器上右键打不开 Wild 窗口/批量生成器界面」（服务端加载到客户端类）**

### 一、用户现象
「智能通配样板和样板生成器，在服务器上无法打开 ui」。用户在**远程托管服务器**（`play.simpfun.cn:37395`）上
手持这两个物品右键 ⇒ **完全没反应**；**单机正常**；同一服务器上**其它我们的界面都能打开**
（库存统计终端 32107 / 自适应电网终端 / 覆盖板 GUI / 合并终端）。客户端版本与服务端**同为 3.23.2**
（客户端那份 `【私货】AE2-QoL-3.23.2.jar` 与本仓 `build/libs/AE2-QoL-3.23.2.jar` **SHA256 一致**）。

### 二、根因（服务端日志一击命中）
```text
[Server thread/WARN] [ae2_qof/]: [AE2QoL] 打开通配样板界面失败（shift=false）
java.lang.NoClassDefFoundError: net/minecraft/client/gui/GuiScreen
  at ...wildport.gui.WildcardGuiHandler.getServerGuiElement(WildcardGuiHandler.java:28)
  at ...merged.MergedGuiHandler.delegateUi(MergedGuiHandler.java:106)
  at cpw.mods.fml.common.network.NetworkRegistry.getRemoteGuiContainer(NetworkRegistry.java:243)
  at cpw.mods.fml.common.network.internal.FMLNetworkHandler.openGui(FMLNetworkHandler.java:75)
  at net.minecraft.entity.player.EntityPlayer.openGui(EntityPlayer.java:2209)
  at ...wildcard.ItemSmartWildcardPattern.func_77659_a(ItemSmartWildcardPattern.java:189)
Caused by: java.lang.RuntimeException: Attempted to load class bdw for invalid side SERVER
  at cpw.mods.fml.common.asm.transformers.SideTransformer.transform(SideTransformer.java:50)
```
（生成器同理：`apgport.gui.GuiHandler.getServerGuiElement(GuiHandler.java:27)` ← `ItemSmartPatternGenerator.func_77659_a:62`。）

两个搬运界面（MUI1：Wild 窗口 / 批量生成器）的 `getServerGuiElement` **也调用各自的 `createWindow(...)`**
去构建完整窗口，而那些窗口类里含**客户端专用**代码（fix43 起「改」按钮＝`Minecraft.getMinecraft()
.displayGuiScreen(new GuiTextInputDialog(...))`，`GuiTextInputDialog extends GuiScreen`）：
`WildcardPatternWindow` 6 处、`CompositeWildcardPatternWindow` 4 处、`GuiPatternGen` 6 处、
`GuiRecipePicker` 17 处、`GuiComboBox` 7 处。**专用服务器**上 Forge 的 `SideTransformer` 拒绝加载客户端类
（`bdw` = `GuiScreen` 的 notch 名）⇒ 异常发生在 FML 取「服务端容器」那一步 ⇒ 容器取不到 ⇒
**开窗包 `S2DOpenWindow` 根本不发** ⇒ 客户端「右键完全没反应」。
**单机为什么正常**：单机是 CLIENT 侧，`SideTransformer` 不拦客户端类。
**其它界面为什么正常**：它们走 MUI2（`com.cleanroommc.modularui`）或原版容器；这两个是我们**仅有**的 MUI1 界面。

补充取证（用于确定改法）：
- 触发点在**第一次执行到引用该类的指令**，不是"类加载"——异常栈因此指向 `getServerGuiElement` 里的
  `createWindow` 调用而**没有** `createWindow` 帧（HotSpot 校验是惰性的）；
- 这两个界面**零槽位**：`ItemSlot / SlotWidget / SlotGroup / PlayerInventory / addSlotToContainer`
  在其 gui 包内计数为 **0**，MUI1 的 `ModularUIContainer` 构造器自身也不加背包槽（javap 实证）
  ⇒ 服务端用「空窗口容器」与客户端完整窗口的**槽位集合一致**（都是空）；
- 这两个界面**不使用 MUI1 同步**（零 `SyncHandler/SyncValue/syncManager`），跨端走自家通道 `_wild` / `_apg`
  ⇒ 服务端不需要 MUI1 同步上下文；
- MUI1 的 `ModularWindow` / `ModularWindow$Builder` / `UIBuildContext` / `ModularUIContainer`
  类常量池里 `net/minecraft/client/` 引用数为 **0**（已扫）⇒ 服务端可安全加载；
- **整合包自带先例**：GT 的 `gtPlusPlus/core/handler/GuiHandler.getServerGuiElement` 也只 `new ContainerXXX(...)`。

### 三、修法（方案 A：服务端只建"空窗口容器"，窗口只在客户端建）
1. 新增 `src/main/java/com/wztwzt/ae2_qof/merged/ServerSafeModularContainer.java`：
   `slotless(player)` = `new ModularUIContainer(new ModularUIContext(new UIBuildContext(player), () -> {}),
   ModularWindow.builder(176,166).build())`；异常记 WARN（含堆栈）并返回 null —— **不静默**，
   以便区分"服务端没能建容器"与"包没发出去"。
2. `wildport/gui/WildcardGuiHandler.getServerGuiElement`：两个 id 分支都改为只 `return ServerSafeModularContainer.slotless(player)`；
   **不再调用** `WildcardPatternWindow.createWindow` / `CompositeWildcardPatternWindow.createWindow`。
3. `apgport/gui/GuiHandler.getServerGuiElement`：`GUI_ID(101)` / `GUI_ID_STORAGE(102)` 同样处理；
   顺手把每次右键都刷的两条 `[AE2PatternGen] …Side=SERVER/CLIENT` **INFO 降为 `FMLLog.fine`（DEBUG）**。
4. **`getClientGuiElement` 一字未改**（客户端照旧构建完整窗口）；两个物品的右键入口未改
   （`openGui` 本身是对的，问题在 handler 内部）；fix53 的「保存后重开」链路（`MessageReopenWildGui`
   走同一条服务端 `openGui`）**自动一并修好**。
5. 同 commit 顺带：`item/ItemNetworkDataStick.hasData(...)` 里那行热路径 `LOG.debug("hasData: result={}")`
   **删除**（实测单个客户端会话刷 **4146** 条，只复述返回值、无诊断价值）。

### 四、验证与产物
- 构建：清 `build\classes|tmp\mixins|libs` 后 `.\gradlew.bat build --offline -x spotlessJavaCheck -x spotlessCheck`
  ⇒ **`BUILD SUCCESSFUL`（无管道取码 `EXIT=0`）**；
- **产物字节码核对**（解包到临时目录后 `javap -c`）：
  `WildcardGuiHandler.getServerGuiElement` 只剩 `invokestatic ServerSafeModularContainer.slotless`；
  `apgport GuiHandler.getServerGuiElement` 只剩 `FMLLog.fine` + `slotless`（**无** `createWindow`/`GuiPatternGen`）；
  新类只引用 `ModularUIContext / UIBuildContext / ModularWindow.builder(II) / ModularWindow$Builder.build() /
  ModularUIContainer`，**没有任何客户端类**；
- 产物：`build/libs/AE2-QoL-3.23.2-fix1.jar`，**1,797,885 字节**，
  SHA256 `FB5BBC5DAF05660CF0FFF7458A6212439D4CD421A4B5C9E2D085852D48A9501F`；
- 版本号：`gradle.properties` / `mcmod.info`（两条目）→ `3.23.2-fix1`。

### 五、待用户实测（**必须在服务器上**；本次只能部署到本地实例）
1. 专用服务器上右键 **智能通配样板** ⇒ Wild 窗口能打开；右键 **批量样板生成器** ⇒ 生成器界面能打开；
2. **服务端日志**不再出现 `NoClassDefFoundError: net/minecraft/client/gui/GuiScreen` /
   `Attempted to load class bdw for invalid side SERVER`；
3. 窗口内既有功能照常：Wild 的「改」→ 确认 → **能重开**；生成器里 `[对照表]` 选行 → 能回到生成器；
4. 单机两个界面照常；库存统计终端 / 自适应电网 / 覆盖板 / 合并终端不受影响；
5. 日志里 `[AE2QoL] hasData: result=…` 归零；`[AE2PatternGen] getServerGuiElement …` 不再出现在 INFO。

### 六、风险与回退
- 风险：服务端空窗口与客户端完整窗口若**槽位集合不同**会导致槽位错位 —— 已核实两边都是 **0 槽位**，风险低；
- 回退：`git revert <本提交>`；或单独恢复 `WildcardGuiHandler` / `apgport/gui/GuiHandler` 的旧 `getServerGuiElement`；
- 若第 1 条在服务器上仍失败，请把**服务端日志**再给一次：新代码会打
  `[AE2QoL] 服务端无槽位容器创建失败：…`（那时改用"纯原版 `Container`"的 B 方案）。

## 工作区决策记录 2026-09-28 (51) - **文档轮（无代码变更）：Wireless Nexus 的许可是 LGPL-3.0 + 吞并可行性审计**

### 一、用户问题
「`E:\wzt\MC\modcreater\reference_src_290b3\Applied-Energistics-Wireless-Nexus-1.0.2` 看一下这个模组的版权，是什么，
我们是否可以完整吞并这个模组」。

### 二、版权结论：**LGPL-3.0（GNU LGPL v3）**，不是 MIT

| 证据 | 结果 |
|---|---|
| 参考树根 `LICENSE`（7,652 B） | LGPL-3.0（2007-06-29）全文；SHA256 `E3A994D82E644B03A792A930F574002658412F62407F5FEE083F2555C5F23118` |
| 上游 `master/LICENSE` | HTTP 200，**同为 LGPL-3.0 全文**（交叉验证一致） |
| `src/main/resources/LICENSE`（也被打进 jar 根，1,068 B） | GTNH 模板的**未填写** MIT 占位（`Copyright (c) [year] [fullname]`）⇒ **不构成有效授权** |
| 上游 `LICENSE-template` | **HTTP 404**（不存在）——对比同作者 `AE2InfinityCell` 当时有 MIT 模板，故那次判 MIT 成立、**本次不成立** |
| 逐文件头声明 | 全量 `.java` 无任何 copyright / license / SPDX 行 |

**⇒ 该模组应按 LGPL-3.0 对待；不存在"当 MIT 搬"的依据。**（不能因为同作者的 `AE2InfinityCell` 是 MIT 就推广过来。）

### 三、能不能完整吞并：**技术上可以，法律上必须付 LGPL 成本**
- **法律**：并进本模组的 jar = LGPL-3.0 §4 **Combined Work** ⇒ 必须做到四件套：① 显著声明"使用了该 Library 且受 LGPL-3.0 覆盖"；
  ② 随附 **LGPL-3.0 与 GPL-3.0 全文**；③ 运行期版权声明含该部分；④ 提供该部分的对应源码（含我们的修改、**继续以 LGPL 授权**、公开可得）
  并保持可替换/可重链接；**不得限制修改与反向工程、不得混淆该部分**。我们自己的代码仍可 MIT，但**被吞并部分不能改写成 MIT**。
- **技术**：规模小（**39 个类 / 2,693 行** + 13 个资源 + 10 个 GuideNH 页）；私货 jar 与上游源码**逐类一致**（只多构建期 `Tags`，未被改过）；
  运行期依赖齐备（`backhand-1.8.14` 的 `BackhandUtils.getOffhandItem` 已 javap 确认；`+unimixins-all-1.7.10-0.3.1` 提供 GTNHMixins）。
- **4 个硬坑**：① 实例已独立安装同名 modid ⇒ 吞并后**必须先删**那份，否则双注册；② 存档契约需一字不改
  （方块 `wireless_controller`/`wireless_connector`、TileEntity `ae_wireless_nexus.*`、`WorldSavedData` 键 `ae_wireless_nexus.networks`），
  且 `registerBlock` 用的是**两参重载**、域取自"当前活跃 mod 容器"（本项目坑位 #20）；③ 本项目**此前没有 late mixin 注册面**，
  需按审计 §3.4 的 A（照上游引入 GTNHMixins，抽取件放 `libs/`）或 B（MANIFEST 追加配置 + 自写 plugin）补；
  ④ Nexus 的 `BaseMetaTileEntity` / `CommonMetaTileEntity` mixin 与我们既有 mixin **同目标类**，需逐方法审计共存。

### 四、本轮实际做了什么（**只写文档，未动任何代码/资源**）
- 新增 `docs/DESIGN_wireless_nexus_merge_audit.md`（完整审计：证据、注册/存档契约、依赖、mixin 注入点与共存分析、吞并步骤草案、风险与待决策）；
- `docs/THIRD_PARTY_NOTES.md`：§一 表格新增一行（LGPL-3.0、当前仅外部依赖、未分发其代码）+ 新增 §六（许可结论 + §4 四件套 + 技术可行性）；
- `CREDITS.md`：新增第 8 条（原「其他参考模组」顺延为第 9 条）；
- 本文档记录 (51)。
- **无版本号变更**（本轮无代码变更，与记录 (12) 同类）。

### 五、用户拍板与本轮之后的状态
- 用户选择：**先只记录事实、暂不动代码**；动机 = **想减少一个 mod 文件**；若吞并则**保留原 modid `ae_wireless_nexus`**（存档无缝）；
  分发范围 = **以后可能公开** ⇒ 合规按最保守口径准备。
- 待办（等用户下次决定）：① 是否真的要吞并（收益 = 少一个 jar；成本 = LGPL §4 合规 + mixin 共存风险）；
  ② 若吞并，先按审计 §3.4 选 A/B 并做 mixin 逐方法比对；③ 是否改为先去问 DancingSnow 要 MIT/双许可；
  ④ 若实施，版本按"加功能"升到 **3.24.0**。
- **本轮无构建、无部署**：产物仍是已部署的 `3.23.2`（见记录 (50)）。



## 工作区决策记录 2026-09-28 (50) - **3.23.2：删除 3.23.0/3.23.1 自研「Ctrl+中键复制方块完整 NBT」——整合包 SNL 已自带同款且更完整**

### 一、用户诉求与实测现象
- 起因（3.23.0 需求）：创造模式下 Ctrl+中键复制方块**完整 NBT**（含方块全部数据）。
- 3.23.1 交付后的用户反馈：**「你这获取的东西完全不是正确的，箱子里放东西也不能一起复制，mc原版就有中键复制，
  只是让你加上nbt，这个功能好像原版就有，你调查一下，如果有的话就删除吧」**。

### 二、只读取证：这个能力**整合包早已自带**，而原版/Forge 1.7.10 **从来没有**
1. **原版/Forge 1.7.10 没有带 NBT 的中键取物**（证据 = RFG 反编译源码 + 全树字符串扫描）：
   - `Minecraft.func_147112_ai()`（= `middleClickMouse`，`build/rfg/mcp_patched_ated_minecraft-sources.jar`
     解出的 `net/minecraft/client/Minecraft.java` 第 2441–2456 行）：方法体**已被 Forge 掏空**，只剩
     `ForgeHooks.onPickBlock(...)` 调用 + 创造模式槽位同步，**没有任何 Ctrl/NBT 分支**；
   - `net/minecraftforge/common/ForgeHooks.java` 第 219–277 行 `onPickBlock(...)`：只做 `block.getPickBlock()`
     + 快捷栏查重 + 创造模式塞空格，**无 Ctrl 判断、无 TileEntity 写入**；
   - `net/minecraft/item/ItemBlock.java` 第 229–244 行 `placeBlockAt(...)`：**没有 `BlockEntityTag` 还原**
     （该机制 1.8 才引入）；
   - 全树扫描：MC+Forge 共 **1833 个 `.java`**（含 `net/minecraftforge`），字符串 `BlockEntityTag` 出现 **0 次**。
2. **本整合包由私货 SNL 自带完整同款**（`【私货】sciencenotleisure-0.2.7-pre3-dev-290.37+082483e468.jar`，
   证据 = 实例 jar 字节码 `javap -v -p -c`）：
   - `com/science/gtnl/mixins/early/minecraft/MixinMinecraft.onBeforePickBlock`：
     `@Inject(method=["func_147112_ai"], at=HEAD, cancellable=true)` → 调
     `ClientUtils.onBeforePickBlock(player, world, false)`，返回 true 就 `ci.cancel()`（**中键整个归它**）；
   - `ClientUtils.onBeforePickBlock`：`Keyboard.isKeyDown(29)` 或 `isKeyDown(157)`（左右 Ctrl）→
     **`onPickBlockNBTRange(player, world, 1000.0D, ·)`**；否则 → `onPickBlockRange(...)`（远程取物、**无** NBT）；
   - `onPickBlockNBTRange` → C2S `GetTileEntityNBTRequestPacket(x,y,z,blockID,blockMeta)` → 服务端读该坐标
     TileEntity 并 `writeToNBT` → S2C `TileEntityNBTPacket.apply()`：`new ItemStack(Block.getBlockById(id),1,meta)`
     + setTag `{BlockEntityTag:<TE 完整 NBT>, display:{Lore:["§5§o(+NBT)"]}}`，且**仅创造模式**
     （`capabilities.field_75098_d`）经 `ItemUtils.placeItemInHotbar(...)` 进快捷栏；
   - 放置写回：`com/science/gtnl/mixins/early/forge/MixinForgeHook.preOnPlaceItemIntoWorldRewrite`
     （改写 `ForgeHooks.onPlaceItemIntoWorld`）在放置成功后把 `BlockEntityTag` 写进新 TE（补 x/y/z）
     —— 等于把 1.8 的 `ItemBlock.placeBlockAt` 行为搬到 ForgeHooks。
   ⇒ **创造模式 Ctrl+中键 = 1000 格远程取物 + 容器/机器的全部数据**（物品带 `(+NBT)` 一行），放下即还原。
3. **排除干扰项**：Hodgepodge 的 `MixinForgeHooks_ModernPickBlock`（`config/hodgepodge.cfg` 第 1359–1360 行
   `B:modernPickBlock=true`）**只做生存模式快捷栏选取**，字节码里**没有任何 NBT 写入** ⇒ 与本需求无关。

### 三、我们的实现为什么"完全不对"（根因）
`client/PickBlockCompatHandler` 的 Ctrl 分支挂在 Forge `InputEvent.MouseInputEvent` 上，而**该事件不可取消**：
第 79 行的 `return true` 只跳过**自家**的 AE2 取物补发，**拦不住** SNL 的 `middleClickMouse`。于是 Ctrl+中键时
两条链路**同时写同一个快捷栏格**：SNL 给的是正确的 `BlockEntityTag` 物品，我们给的是只有自家 mixin 认得的
`ae2qol_blockcopy` 死键物品（mixin 一旦未生效，放下就是空箱子）⇒ 用户看到「拿到的东西完全不对」
「箱子里的东西没带过来」。

### 四、修法（整体删除，不留半截功能）
`git revert --no-commit 5f89641 0bcc12d` 撤掉两个功能提交（`0bcc12d` 3.23.0、`5f89641` 3.23.1），**-552 行**：
- 整体删除：`blockcopy/BlockCopyService.java`（266 行）、`network/BlockCopyRequestPacket.java`（131 行）、
  `mixin/mc/MixinItemBlockOnItemUse.java`（98 行）；
- `src/main/resources/mixins.ae2_qof.json`：移除 `"mc.MixinItemBlockOnItemUse"`；
- `network/ModNetwork.java`：移除 `BlockCopyRequestPacket` 的 C2S 注册（-7 行）；
- `client/PickBlockCompatHandler.java`：移除 `ae2qol$tryCopyBlockWithNbt()` 与调用点（-45 行），
  **保留 fix54 的 `ae2qol$sendPickBlockIfApplicable()`**（AE2 世界中键取物补发 = 独立需求，用户已验收通过）。
- 本记录同时充当 3.23.0/3.23.1 的撤销记录：**这两个版本没有单独的 CHANGELOG 条目**（当时未写文档），
  其内容随本次删除一并撤回，不再补记。

### 五、防回归（已写进 `docs/mixin_notes.md` 已知风险第 9 条与 `docs/MOD_MAP.md` 已废弃方案行）
- **本整合包「中键取物（含 NBT）」的主人是 SNL**：创造模式 Ctrl+中键已能满足「复制方块完整数据 + 放置还原」，
  **不要再自研、也不要抢 `Minecraft.middleClickMouse` 的注入点**。
- 判断"谁注入了哪个方法"用 `javap -v` 看 `@Inject(method=[...])` + 读 `config/*.cfg`；
  **不要用 `findstr` 扫 jar**（jar 条目是 deflate 压缩，常量池字符串搜不到——本轮先据此得出了
  "没有任何 jar 引用 BlockEntityTag"的**错误**结论，改用 `System.IO.Compression.ZipFile` 解压后按 ASCII
  扫常量池才拿到正确结果）。

### 六、验证与产物
- 构建：清 `build\classes`、`build\tmp\mixins`、`build\libs` 后
  `.\gradlew.bat build --offline -x spotlessJavaCheck -x spotlessCheck` ⇒ **`BUILD SUCCESSFUL`（无管道取码 `EXIT=0`）**；
- 产物核对（`jar tf` + 解包到临时目录）：`blockcopy/BlockCopyService.class`、
  `network/BlockCopyRequestPacket.class`、`mixin/mc/MixinItemBlockOnItemUse.class` **均已不在包内**；
  包内 `mixins.ae2_qof.json` 与 `mixins.ae2_qof.refmap.json` 里**没有任何** `ItemBlock`/`MixinItemBlockOnItemUse` 残留；
  仓库内（除本文档与 `MOD_MAP`/`mixin_notes` 的说明文字外）无 `BlockCopy|blockcopy` 残留；
- 产物：`build/libs/AE2-QoL-3.23.2.jar`，**1,796,713 字节**，
  SHA256 `54423272EA385938FF88EB21927A7442271D46FCCFC266E800FC1CA8BB027A8D`（版本号：`gradle.properties`
  与 `mcmod.info` 两处条目同改 3.23.2）；
- 部署：**已部署到 `GT_New_Horizons_2.9.0-beta-3_Java_17-26` 实例**（2026-09-28）。按 skill 3.3 流程执行：
  ① 前置判据（`Get-CimInstance` 过滤命令行含实例路径 / `launchwrapper` / `net.minecraft`）**未命中** ⇒ 允许动 mods；
  ② 旧 `AE2-QoL-3.23.1.jar` **移出**（未删除）到 `_ae2qol_jar_backup\prev-AE2-QoL-3.23.1.jar`；
  ③ 复制新 jar；④ 实例内 SHA256 `54423272EA385938FF88EB21927A7442271D46FCCFC266E800FC1CA8BB027A8D` 与本地**一致**；
  ⑤ `mods` 内 AE2-QoL 数量 = **1**。（新 jar 只在下一次启动时加载。）

### 七、待用户实测（4 项）
1. 创造模式对**装了东西的箱子**按 **Ctrl+中键** ⇒ 快捷栏里出现该箱子物品，且物品 lore 多出 **`(+NBT)`** 一行；
2. 把该物品**放下** ⇒ 箱子里的东西原样回来（SNL 的放置写回）；
3. **普通中键（不按 Ctrl）**行为不变：仍是远程取物、**不带** NBT；
4. **生存模式**下我们 fix54 的 AE2 取物补发仍正常（对"网络无存量 + 有样板"的方块按中键应弹「要合成多少个」）。



## 工作区决策记录 2026-09-27 (49) - **3.22.0-fix45：把两个参考模组的 lang 条目并入本模组（删掉它们后界面不再出现生键名）**

### 一、问题（用户实测）
用户删除了参考模组 `WildcardPatternforGTNH` 与 `AE2PatternGen` 之后，通配窗口变成一片**生键名**
（`gui.wildcardpattern.title`、`...drag_hint`、列名 `col_*`、按钮 `clear/dedupe/preview_all/save` …）。

### 二、根因（历史遗留债，如实说明）
通配窗口（`wildport/`，约 25 文件）与批量生成器界面（`apgport/`）是**从这两个模组整窗搬过来的**，
**界面文案一直调用它们的 lang 键**（`gui.wildcardpattern.*` / `gui.ae2patterngen.*`）；搬运时**没有把语言条目
一起搬**，只在本模组 lang 里补了 16 条自用条目 ⇒ 一旦原版模组被删，其余键就失去来源。

### 三、修法
1. 从参考源码（`reference_src_290b3/WildcardPatternforGTNH-1.7.10-1.1.0/.../assets/wildcardpattern/lang/{zh_CN,en_US}.lang`
   与 `AE2PatternGen-1.5/.../assets/ae2patterngen/lang/{zh_CN,en_US}.lang`）**全量提取**
   `gui.wildcardpattern.*` / `gui.ae2patterngen.*` / `wildcardpattern.*` / `ae2patterngen.*` 条目，
   **只补本模组 lang 里尚不存在的**（不覆盖我们已有的定制文案）⇒ 每种语言各并入 **50 条**；
2. 完整性校验：代码里的**字面键 56 个**现已**全部**有条目；并核对界面文案**没有动态拼接键**
   （无 `"gui.wildcardpattern." + x` 之类）；
3. 从此本模组界面**不再依赖**那两个模组存在（它们仍可作为独立模组安装，互不影响）。

### 四、验证与待测
- 构建 `BUILD SUCCESSFUL`（无管道取码 `EXIT=0`）；产物 `build/libs/AE2-QoL-3.22.0-fix45.jar`
  （1,787,313 字节，SHA256 `207949D8AAFF6EF2B689896B5A45875F2C86A6D3588E1ADE90BF5353C204CE82`）。
- **待用户实测**（在**已删除**那两个模组的环境下）：① 右键通配样板 ⇒ 标题/列名/按钮/提示**全部中文**，
  不再出现 `gui.wildcardpattern.*` 生键名；② 电路页 / 不消耗页 / 预览页 / 去重页 / 排除页文案正常；
  ③ 批量生成器界面文案正常；④ 若仍有生键名，把那行文字发我，按同一手法再补。

---

## 工作区决策记录 2026-09-27 (48) - **3.20.0-fix44：批量样板生成器 —— 机器名片段 + Tab 循环候选 + 机器↔编码对照表**

### 一、需求（用户）
> 「现在要输入机器 id 编码太麻烦了，最好改成玩家输入其中的一部分，然后按 tab 帮助填充，然后再给一个表格，提供参考。」

口径（用户逐条拍板）：改的是 **RecipeMap 关键字框**；**中文名 / 英文名 / 关键字三者任一**模糊匹配；
**Tab = 循环切换候选**；对照表**单独一页**、入口是输入框右侧 `[对照表]` 按钮；
列 = **中文名 | 英文名 | 关键字**；**点整行 = 填入并返回主页**；要**提示行**；**分页 10 行**。

### 二、取证
- 生成器界面：`generator/GeneratorPanel.java`（MUI2，关键字框是 `TextFieldWidget`）；
- 数据源：`RecipeMap.ALL_RECIPE_MAPS`（`SmartPatternGenerator.listRecipeMaps()/findMatchingRecipeMaps()` 已在用）；
- **GT `RecipeMap` 只暴露 `public final String unlocalizedName`，没有显示名 getter** ⇒ 显示名必须自己拼：
  中文名走 `StatCollector.translateToLocal(unlocalizedName)`（客户端当前语言），英文名从资源包
  `gregtech:lang/en_US.lang` 读一次并缓存（GTNH 用自己资源包覆盖 GT 同名文件）；
- MUI2 的 `BaseTextFieldWidget` 声明了 `public Interactable.Result onKeyPressed(char, int)`
  ⇒ **Tab 可以拦**（返回 `SUCCESS` 吞掉按键，不让焦点跳走）。

### 三、实现
1. **`generator/RecipeMapNames.java`**（数据层）：`Entry{id, zh, en}`；
   `matchIds(fragment)`（**关键字/中文名/英文名任一**，不区分大小写；排序 精确 &gt; 前缀 &gt; 子串，同级按中文名序；
   片段为空 ⇒ 整表）；
   `englishName` 读不到资源时回落"关键字尾巴转 Title Case"（`electricimplosioncompressor` →
   `Electric Implosion Compressor`），**首次回落记一条 INFO**（不许静默降级）；枚举失败记 WARN 并返回空表。
2. **`generator/RecipeMapKeywordField.java`**：`Tab`（`Keyboard.KEY_TAB`）触发 `cycle()`；
   **单独锁定"用户输入的片段"**——填充后框里是关键字的坑由此避开，只有玩家手动按键才解锁；
   候选为 0 记 WARN + 提示行给出引导；`pickFromTable(id)` 供对照表选行后填入。
3. **`client/gui/GuiRecipeMapTable.java`**：轻量 `GuiScreen`；搜索框用**原版 `GuiTextField`**
   （自绘 MUI 界面里 IME 不可用，见 fix43）；表头 + 每页 10 行 + 上一页/下一页/返回；
   行悬停高亮；**点整行 = 回调填关键字并返回**；`共 N 条 · 第 x/y 页`。
4. **`generator/GeneratorPanel.java`**：关键字框换成 `RecipeMapKeywordField`；其下加一行
   `[对照表]` 按钮 + **动态提示行**（`IKey.dynamic(() -> mapHint[0])`，Tab 时显示
   `当前候选 x/y：中文 · 英文 · 关键字`）；点按钮 `displayGuiScreen(new GuiRecipeMapTable(field::pickFromTable))`。

### 四、验证与待测
- 构建 `BUILD SUCCESSFUL`（无管道取码 `EXIT=0`）；产物 `build/libs/AE2-QoL-3.20.0-fix44.jar`
  （1,785,577 字节，SHA256 `B1A91B3D6E8C66E7511DDE38AD06D10562C6D10B5BBE58EEEA9CA70E17D3136A`）。
- **待用户实测**：① 关键字框里输"滚"/"rolling"/"roll" 后按 **Tab** ⇒ 框内容在候选间循环，
  提示行显示"当前候选 x/y：中文 · 英文 · 关键字"；② 清空片段再按 Tab ⇒ 按整表（中文名序）循环；
  ③ 点 `[对照表]` ⇒ 表格页，搜索框可打中文、翻页正常、**点整行填入并返回**；
  ④ 用填入的关键字点「生成样板」能正常出样板；⑤ 英文名若显示为"关键字生成的 Title Case"，
  说明该键不在 `gregtech:lang/en_US.lang`（日志里有一条 INFO，不代表出错）。


## 工作区决策记录 2026-09-27 (47) - **3.20.0-fix43：给自绘界面的文本框加"改"按钮 —— 走原版输入框，中文/输入法可用**

### 一、问题（用户实测）
通配样板窗口（预览页的"搜索"、去重页的"搜索"等输入框）**打不了中文**，用户进一步明确：**开着该界面时"切换不了中文输入法"**。

### 二、取证结论（只读）
1. **不是我们拦字符**：MUI1(GTNH-ModularUI 1.3.4) 的插入路径是
   `BaseTextFieldWidget.onKeyPressed` → `TextFieldHandler.test(String.valueOf(typedChar))` → `insert(...)`；
   而 `test` 只在**设了正则（`setPattern`）或超过 `maxCharacters`** 时才返回 false。
   全仓 grep `setPattern/setValidator/Pattern.compile`（在 `wildport/` 内）**只命中通配匹配用的正则**，
   我们这些框**没有设任何字符正则** ⇒ 不是我们的校验拦的。
2. **环境是好的**：同一整合包里**别的模组用原版 `GuiTextField` 的搜索栏能打中文**（用户确认）。
3. **现象是"切不了输入法"** ⇒ 根因在**自绘 GUI 与系统输入法之间**这一层：MUI1/MUI2 自绘界面里 IME 无法启用
   （这不是 mod 层能"强制打开"的）。**旁证**：MUI1 的框**支持 Ctrl+V 粘贴**（字节码实证：
   `KeyboardUtil.isKeyComboCtrlV` → 读剪贴板 → 插入），粘贴走剪贴板、不需要 IME。

### 三、修法（不改宿主窗口布局）
1. 新增 `client/gui/GuiTextInputDialog.java`：一个轻量 `GuiScreen`，里面是**原版 `GuiTextField`**
   （原版输入框 ⇒ 中文/输入法正常），回车或"确定"写回，Esc/取消不改；浅底深字、不用 § 颜色码。
2. 在 `wildport/gui/WildcardPatternWindow.addPreviewTextField(...)`（**预览页与去重页两个搜索框共用**这一个
   helper）里：把文本框宽度**让出 20px**，在右侧加一个 **"改"按钮**；点开上面的对话框，回调里
   `setter.accept(value)`（沿用原 setter ⇒ 列表即时刷新）并 `field.setText(...)` + `markForUpdate()`。
   —— 按钮文字用「改」而不是「✎」：MC 默认字体对 U+270E 不一定有字形，中文在整合包里确定能渲染。

### 四、验证与待测
- 构建 `BUILD SUCCESSFUL`（无管道取码 `EXIT=0`）；产物 `build/libs/AE2-QoL-3.20.0-fix43.jar`
  （1,773,449 字节，SHA256 `868D95F7D42317AA2AA26E8482AE6E9335583CA3583E9192ECBF0C03C4390E45`）。
- **待用户实测**：① 预览页/去重页搜索框右侧出现「改」按钮；② 点开后能在**原版输入框**里打中文
  （切换输入法正常）、回车写回、列表按该关键词过滤；③ Esc/取消不改动；④ 若发现别的页面的文本框
  （规则行输入/输出、批量生成器）也需要，按同一手法铺开（下一阶段与批量生成器一起做）。

---

## 工作区决策记录 2026-09-27 (46) - **3.20.0-fix42：删掉我们的按格电路/催化剂，电路改走 PH:编程器电路（只对 PH 家族生效）**

### 一、用户实测后的定论（推翻 3.20.0-fix41 的按格电路方案）
3.20.0-fix41 让同舱两张样板不再互相覆盖，但代价被用户当场指出：
> 「为什么需要消耗真实的电路，并且合成完电路会留在样板总成中。」

原因是 `SlotCircuitBaker` 把本格电路**烧成具体样板的真实输入** ⇒ AE 必须为每次合成**备货 GT 电路**（截图里
"合成数量 10 / 可用数量 10"），合成后没消耗完的**电路残留在总成缓冲里**。

用户给定正确路线：
> 「mk3 本来就是原版 program 的样板总成，样板槽数量的升级，本身不需要任何改动，只要改我们的通配符样板中的
> 编程电路为编程器电路就可以了。不消耗物品也自动转化为编程器版本的。」

### 二、PH:编程器电路是什么（PH 官方说明要点）
- 它是 PH 用于**传递虚拟输入配置**的消耗品：记录一个目标物品（编程电路／铸模／模头／透镜…）；
- 它**作为样板的输入项**与普通材料一起发配；进入支持"编程器模式"的输入设备后被**移除**，
  记录的目标写入设备的**虚拟槽**（所以设备不必真有那件物品，也不会被当普通材料吃掉）；
- AE 需要能取到它 ⇒ 由 PH 的**编程器电路提供器**（`ProgrammingCircuitProvider`）按需生成；
- 缓冲型仓室**每缓冲各自处理**，因此不同订单可以带各自的虚拟输入。

### 三、本版改动（只改"我们通配样板喂进去的东西"，界面一行不动）
1. **删掉 3.20.0-fix41 的整套按格电路与催化剂**（`SlotSettings*`、`SlotSettingsAccess`、`SlotCircuitBaker`、
   `GuiSlotSettings`、三个网络包、PH 宿主 mixin、中键手势与其配置条目）——见提交 `48863ca`；
   `state.circuit` 也不再有任何"自动写机器电路"的行为；
2. **新增转换**（`mixin/ph/MixinPatternDualInputHatchWildcard.ae2qol$wrapProgrammingCircuits`）：
   在 PH 家族宿主（22069 / MK.II / 我们的 **MK.III 32108**）注册展开结果时，把该张具体样板输入里的
   - **GT 编程电路** → `ItemProgrammingCircuit.wrap(该电路)`（记录目标＝那号 GT 电路）；
   - **样板"不消耗物品"清单里的物品** → 同样 wrap 成编程器电路；
   - 样板自带**电路号**存在但输入里没有电路项时**补一条**；不消耗物品里没进输入列表的也**补一条**；
   - 已经是编程器电路的条目**原样保留**（避免二次包装）；
   接着才解码并注册。转换**先 `copy()` 再改**（保护展开 LRU 缓存），异常原样返回并记日志；
   限额日志：`已把具体样板输入里的电路/不消耗物品转换为 PH:编程器电路：电路=… 不消耗=…`。
3. **只对 PH 家族生效**：GT 2714 / GTNL 21504 没有编程器模式，不参与（它们的电路由玩家手动设置）。

### 四、验证与待测
- 构建 `BUILD SUCCESSFUL`（无管道取码 `EXIT=0`）；产物 `build/libs/AE2-QoL-3.20.0-fix42.jar`
  （1,770,283 字节，SHA256 `5CB774A78D86776142D5BB43C174FBAFF66EC993FDA9C2504180C6C0C242DC7F`）。
- **待用户实测**：① 通配样板放进 **MK.III**，AE 的合成计划里应出现**PH:编程器电路**（而不是 GT 电路）；
  ② 订单执行时 MK.III **自动消耗该电路并把目标写进对应缓冲的虚拟槽**（可在 PH 自己的界面看到）；
  ③ **不再需要在 AE 里备货 GT 电路**，总成里也不会残留用剩的 GT 电路；
  ④ 样板带"不消耗物品"（铸模/模头/透镜）时，同样以编程器电路形式生效；
  ⑤ 回归：3.20.0-fix40 已验收的识别/下单/合成行为不变；GT 2714 / GTNL 21504 行为不变。

---

## 工作区决策记录 2026-09-27 (45) - **3.20.0-fix41：每个样板格独立电路槽 + 9 个催化剂位（鼠标中键打开）**

### 一、要解决的问题（用户实测）
同舱放两张通配样板时，**后放进来的会把先前那张的电路覆盖掉** ⇒ 实际等于"一个舱室只能放一张通配样板"。
根因：电路存在**样板**里，索引期由 `SmartWildcardCircuit.apply(...)` 写进**机器唯一**的虚拟电路槽。

### 二、口径（用户 2026-09-27 晚逐条拍板）
1. **保留**样板自带电路与不消耗物品、**保留**整机电路控件（不删任何东西）；
2. 新增"**每格设置**"：该格独立电路 + 9 个催化剂位，**鼠标中键**点样板格打开（一屏弹窗）；
3. 取值三级：**玩家手改的每格值 > 样板自带（插入时自动填入本格） > 整机设置**；
4. 样板自带电路**插入时自动填入本格**，**不再去改机器全局电路槽**（全局旋钮从此归玩家手动）；
5. 催化剂：「每次我单独放，合成的时候被推进总线，合成完返回」⇒ 每格 **9 格**；该格 push 时随该格输入
   推进总线；不进样板 `in` 列表（AE 不会去凑）；按 GT notConsumed 语义不消耗；合成后收回本格；
6. 上线范围：**一次交付，但催化剂的 push 先在 GT 2714 与 MK.III 32108 启用**（PH 的缓冲参与配方树判定，风险最高）。

### 三、本版已完成
- **数据层**：`wildcard/SlotSettings.java`（电路 + 9 催化位 + 手改标记，稀疏 NBT）、
  `SlotSettingsStore.java`（按槽位下标、`autoFillCircuitFromPattern`、`effectiveCircuit`、save/load）、
  `ISlotSettingsHolder.java`；
- **宿主挂载**（机器 NBT 键 `ae2qolSlotMeta`，注入各机器自己的 `saveNBTData/loadNBTData`）：
  GT 2714/2715、GTNL 21504/21505、PH 22069 + MK.II 22179 + MK.III 32108（PH 一处 mixin 覆盖三台）；
- **网络三件包**：`SlotSettingsPacket`（C2S 整格写入，带距离校验 + 机型校验 + 日志）、
  `SlotSettingsRequestPacket`（C2S 打开时回读）、`SlotSettingsSyncPacket`（S2C 权威状态）；
- **中键弹窗** `client/gui/GuiSlotSettings.java`：`GuiContainer + 9 个真实催化格`（NEI 拖入天然可用）
  + 电路 1~24/继承 + 清除本格 + 关闭；**浅底深字、不用 § 颜色码**；手势由"Shift+中键"改为"**中键**"；
- **电路生效方式**（替换掉写全局槽的旧路径）：`wildcard/SlotCircuitBaker.bake(...)` 把本格电路烧进
  **该格展开出的具体样板**的 `in` 列表（`gt.integrated_circuit`，无则补一条）——GTNH 原生机制，三族通用；
  bake **先 `copy()` 再改**，保护展开 LRU 缓存；
- **GT 催化剂注入**：覆写 `SmartWildcardPatternSlot.insertItemsAndFluids(...)`，在父类放进该格缓冲后，
  把该格 9 格里**尚未存在**的催化剂按指纹**幂等镜像**进槽位 `itemInventory`。
  **为什么不做"移出→回收"**：javap 确证 GT/GTNL 的 `refund(...)` 是把缓冲 `poweredInsert` **回 AE**，
  自建三步搬运在中断时会丢/复制；镜像方案让催化剂**源头始终留在那 9 格**，机器侧按 notConsumed 不消耗。

### 四、本版**未**完成（如实记录，下一批）
- **MK.III（PH 32108）的催化剂注入**：需要先挖准 `BufferedDualInputHatch$DualInvBuffer` 与样板格的映射，
  且该缓冲参与 `recipeLocked/inTree/lock` 配方树判定 ⇒ **不盲改**（避免污染机器缓冲）；
- **GTNL 21504 与 PH 22069/MK.II 的催化剂**：按口径下批再开（本轮它们只享"按格电路 + 催化位数据"）。

### 五、验证与待测
- 构建 `BUILD SUCCESSFUL`（无管道取码 `EXIT=0`）；产物 `build/libs/AE2-QoL-3.20.0-fix41.jar`
  （1,803,176 字节，SHA256 `DBE51C604EDD2154EA12B94F297D9EA6A937C30855D30F8F7FDE3C19B32DB9E0`）。
- **待用户实测**：① 同舱放两张样板，中键分别设 1 号与 2 号电路 ⇒ 两张都能按各自电路合成（不再互相覆盖）；
  ② 样板自带电路的样板插进去后，中键打开应看到**本格已自动填入该号**；③ 整机那个电路控件**不再被我们改动**；
  ④ GT 2714 上放催化剂（如模头）→ 配方能用且不被消耗；⑤ 中键弹窗里 9 格可放入/取出/NEI 拖入；
  ⑥ 回归：3.20.0-fix40 已验收的识别/下单/合成行为不变。

---

## 工作区决策记录 2026-09-27 (44) - **3.20.0-fix40：修根因 L——原版 WildcardPattern 的 mixin 把我们的具体样板当通配样板，解码成"预览 details"**

> 由 3.20.0-fix39 的**配对打印**一击命中，证据与修法都写在 `docs/AGENT_CHECKPOINT.md` 4.1a。

### 一、证据（3.20.0-fix39 日志原文）
```
配对样本（GT）：concrete@1967ead7 out=out-empty ‖ details=WildcardPreviewPatternDetails
                details.getPattern()@3dd13aa2 out=out-empty 与concrete同一对象=false ‖ details.getOutputs()[0]=铁板
```
⇒ `getPatternForItem(concrete)` 返回的**不是 AE2 的 `PatternHelper`**，而是原版模组的"轻量预览 details"。

原版 `com.myname.wildcardpattern.mixin.ItemEncodedPatternMixin`（javap 实证）在
`appeng.items.misc.ItemEncodedPattern.getPatternForItem` HEAD 处注入：
```java
if (!WildcardPatternGenerator.isWildcardPattern(stack)) return;   // stack.getItem()==其物品
                                                                  // || tag.getBoolean("CompositeWildcardPattern")
                                                                  // || tag.getBoolean("WildcardPattern")
cir.setReturnValue(<轻量预览 details>);                            // 输出恒为模板的代表输出（铁板）
```
（同一 mixin 还截胡 `getOutput(ItemStack)`、`getOutput(IAEStack)` 与 tooltip。）

### 二、根因：具体样板"长得像通配样板"
搬入的端口代码会给样板打 `WildcardPatternGenerator.markAsWildcard(stack)`（键 `WildcardPattern=true`；
调用点 `MessageUpdateWildcardConfig:72`、`WildcardPatternWindow:1934/2768/2779` 等），而
`SmartWildcardExpander.buildConcretePattern` 克隆样板时**只剥掉了我们自己的子树** `ae2qolSmartWildcard`，
**原版那个键随整份 NBT 被复制进每一张具体样板** ⇒ 原版注入命中。

**后果（与用户全部症状吻合）**：三族 `注册 details=396` 但 `输出种类=1`（全是模板那块铁板）；
AE 终端只认铁板、其他板下不了单；GT 1714/21504/32108 里"下单铁板能合成"（那其实是**模板本身那一张真样板**）；
原版模组自己的样板识别正常（它自洽）。

### 三、修复（三步）
1. **`SmartWildcardExpander.buildConcretePattern`：具体样板抹掉原版标记键**（新
   `WildcardPatternGenerator.clearWildcardMarker(stack)` → 同时清 `WildcardPattern` 与
   `CompositeWildcardPattern`；通配样板**本体**保留该键，Wild 窗口桥接与预览依赖它）——**根因修复**；
2. **统一解码入口**（新 `wildcard/SmartWildcardDecoder.java`）：本模组物品**直连
   `new appeng.helpers.PatternHelper(stack, world)`**（= AE2 `getPatternForItem` 内部那条真身路径，
   不经任何注入、无内部缓存、不回写 NBT），其它物品仍走 `ICraftingPatternItem.getPatternForItem`
   （AE2FC 等有各自的 details 实现，不能一律替换）。四处调用点全部改到该入口：
   `SmartWildcardPatternSlot`（GT）、`SmartWildcardGtnlPatternSlot`（GTNL）、
   `MixinPatternDualInputHatchWildcard`（PH/MK.III）、`MixinDualityInterface`（AE2 ME 接口）。
   —— 这条同时救回**已存进机器、NBT 里还留着旧标记的历史具体样板**（3.20.0-fix40 之前生成的）。
3. **复核 `markAsWildcard` 调用点**：全部作用于通配样板**本体**（`MessageUpdateWildcardConfig`、
   `WildcardPatternWindow`、`ItemWildcardPattern`、端口生成器自身），具体样板从不经过 ⇒ 无需改动，
   已在代码注释中写明"本体保留、具体样板必须抹掉"。

### 四、验证与待测
- 构建 `BUILD SUCCESSFUL`（无管道取码 `EXIT=0`）；产物 `build/libs/AE2-QoL-3.20.0-fix40.jar`
  （1,770,171 字节，SHA256 `F606CFE4C645246776EDD06933D053F4C30A86ADAAAE7CDE5735C3B87E1EAD6D`）；
  字节码核对：`clearWildcardMarker` 已在 `buildConcretePattern` 内被调用；`SmartWildcardDecoder.decode`
  在四处调用点均出现；解码器内部确认 `new appeng.helpers.PatternHelper(...)` 且**仅对本模组物品**，
  其余回退 `getPatternForItem`。
- **待用户实测**：① 日志注册行 `输出种类` 变为 **396**（不再是 1）、样本里出现不同材料的板；
  ② AE 终端里各种板材可合成、可下单；③ 下单后能真正制作、材料能正常退回（此前"点总成退回无东西、
  只有取消合成才返回"的现象应随之消失 —— 它本就是"AE 手里是预览 details、槽位身份对不上"的下游表现）；
  ④ 回归：原版模组的样板识别行为不变。
- **不在本次范围**：原版模组的样板在样板总成里"能识别但不能合成"（手动电路也不行）——那是它自己那条链的
  行为，本次修改不碰它（遵守"两套模组互不干扰"）。

---

## 工作区决策记录 2026-09-27 (43) - **3.20.0-fix38：输出前缀改为"存在性驱动"——修掉 `输出种类=1` 的真正上游**

> 用户实测 3.20.0-fix37 后报"完全没修，和刚才一模一样"。日志取证：**加载的确是 3.20.0-fix37**、
> `输出种类=1` 依旧，而我 3.20.0-fix37 新加的"输出槽没找到可替换项"WARN **一次都没出现**（计数 0）。

### 一、为什么 3.20.0-fix37 那一条修在"永远不执行的代码路径"上

3.20.0-fix37 修的是 `buildConcretePattern` 里**输出槽的替换判据**（`info.material.equals(material)` → 前缀匹配）。
但那段代码整体被包在 **`if (outStack != null)`** 里，而 `outStack` 只在
`outputPrefix != null && !outputPrefix.isEmpty()` 时才会被求值：
```java
ItemStack outStack = null;
if (outputPrefix != null && !outputPrefix.isEmpty()) {
    outStack = firstOreStack(outputPrefix + material);
    if (outStack == null) { skipped++; continue; }
}
```
⇒ **`outputPrefix` 为空时，整段（含替换与那条新 WARN）都不会执行**，几百张具体样板于是**原样保留模板输出
（铁板）**——这既解释了 `输出种类=1`，也解释了"新 WARN 计数为 0"这条关键反证。

### 二、根因 J：`outputPrefix` 为什么是空的 —— 材料名判等遇上 GT 的 `*Any*` 双矿辞名

旧路径 `templateOutputPrefix(templateOut, templateMaterial)` 要求"模板输出槽解析出的**材料名** == 模板输入的
材料名"。而 GT 板材**同时注册两个矿辞名**：`plateIron` 与 `plateAnyIron`（用户早先的截图里就能看到），
`oreInfo` 取到哪个取决于注册顺序：
- 取到 `plateIron` ⇒ 材料 `Iron` ⇒ 判等通过 ⇒ 前缀 `plate`（能工作，但不保证）；
- 取到 `plateAnyIron` ⇒ 材料 `AnyIron` ⇒ **判等失败** ⇒ 该方法返回 **null** ⇒ `outputPrefix` 空 ⇒ 输出永不改写。

### 三、修复：不再猜材料名，改为"这个矿辞真实存在吗"

1. **候选前缀**（新 `collectOutputPrefixCandidates`）：从模板每个输出槽的**全部矿辞名**里收集前缀候选 ——
   ① 以模板材料名结尾的，头即前缀（`plateIron` → `plate`）；
   ② 兜底按"第一个大写字母"切（`plateAnyIron` → `plate`）。规则里显式写的输出匹配（如 `plate*`）优先。
2. **逐材料选前缀**：在候选里挑**第一个"前缀+材料"在矿辞表里真实存在**的（`plateAnyCopper` 不存在 ⇒ 自动
   回落到 `plateCopper` ✓）。这使判据**与材料名解析无关**，从此免疫 `*Any*` 双矿辞名。
3. **候选为空时明确留痕**（新 `logNoOutputPrefixOnce`，打出模板材料与模板输出的全部矿辞名）——此时产不出
   任何具体样板，机器退回"只认模板那一张"，属于可见的降级而不是静默。
4. **窗口的"输出不填充"同源**：`displayOutputPrefix`（加号/桥给界面填输出行用的）改用同一套候选，
   不再走会返回 null 的 `templateOutputPrefix`。
5. **展开样本诊断**（新 `logSampleOnce`，每 JVM 只打 3 条）：
   `展开样本：material=Copper prefix=plate in=铜锭 out=铜板 产出out=铜板` —— 直接给出"材料 → 前缀 → 产出输出"，
   下一次不用再靠推测。

### 四、验证与待测

- 构建 `BUILD SUCCESSFUL`（无管道取码 `EXIT=0`）；产物 `build/libs/AE2-QoL-3.20.0-fix38.jar`
  （1,766,805 字节，SHA256 `FCA5FECAA52FAF0047C26EEB5B639E10AC1F874E1C27DA97D729295800C23705`）；
  字节码核对：`collectOutputPrefixCandidates` / `logNoOutputPrefixOnce` / `logSampleOnce` / `firstOutputNameOf` 均已入包。
- **待用户实测**（这次日志自带"自证"）：
  1. 日志应出现 **`展开样本：material=… prefix=plate in=… out=… 产出out=…`** 三行，且三行的 `material/产出out` **各不相同**；
  2. 注册行应变成 **`输出种类=396`**（不再是 1）；
  3. AE 终端里各种板材可合成、可下单；GT 样板仓下单后能真正合成；
  4. 若出现 `展开时找不到任何可用的输出前缀`（WARN），请把那行发我 —— 它自带模板输出的全部矿辞名，能直接定位。

---

## 工作区决策记录 2026-09-27 (42) - **3.20.0-fix37：修「几百张具体样板全部输出同一块铁板」——"锭→板"塌成一张的真凶**

> 用户按上一轮要求用 3.20.0-fix36 复现（三台机器各放一次）后退出游戏，日志一次命中。

### 一、诊断一击命中：`输出种类=1`

```
GT 通配样板注册：注册 details=396 … 输出种类=1 样本=[铁板(craftable=false,prio=0), 铁板, 铁板]
GTNL 通配样板注册：注册 details=396 … 输出种类=1 样本=[铁板, 铁板, 铁板]
PH  通配样板注册：注册 details=396 … 输出种类=1 样本=[铁板, 铁板, 铁板]
GT 通配样板 诊断：AE 合成表条目=388；抽样 3 条命中 3 条 [铁板→AE已收录 …]
```
⇒ **396 张具体样板的输出全是同一块"铁板"（模板输出）**，AE 收录的也确实只有它。
三台机器表现不同只因各自网络里其它样板不同；`AE 合成表 388 条` 也已证明**AE 并没有挡我们**
（上一轮怀疑的"注册侧/网格"方向被排除）。

### 二、根因 I：输出槽的替换判据写错了对象（致命一行）

`wildcard/SmartWildcardExpander.buildConcretePattern`：
```java
OrePrefixInfo info = oreInfo(stack);                     // ← 模板输出那块铁板
if (info != null && info.material.equals(material)) {     // ← 拿"候选材料"比"模板输出的材料名"
    stack = outStack.copy();                              //    模板输出的材料名恒为 Iron
}
```
原意是"只替换与模板同材料的那个输出槽、副产物原样保留"，但 **`info.material` 是模板输出的材料名（恒为
`Iron`），而 `material` 是当前候选材料**（Copper/Tin/…）⇒ **只有候选恰好是 Iron 时才替换**，
其余几百张**全部保留模板输出（铁板）**。这也解释了 GT 那台"能看到全部样板、能下单但不合成"：
AE 的计划按各材料算，而机器实际收到的样板全是铁板 ⇒ 材料对不上 ⇒ `insertItemsAndFluids` 走不下去、
GT 记 `SOMETHING_STUCK` 并返回 false ⇒ 任务卡住。

### 三、修复

1. **替换判据改为"该输出槽的某个矿辞名以本规则的输出前缀开头"**（新增
   `matchesOutputPrefix(stack, outputPrefix)`，例如前缀 `plate` 命中 `plateIron` / `plateAnyIron`）。
   之所以不继续用 `oreInfo` 的单次解析：GT 板材常同时注册 `plateIron` 与 `plateAnyIron`，
   单次解析取到哪个取决于注册顺序 ⇒ 前缀可能被算成 `plateAny` 与规则里的 `plate` 对不上。
2. **只替换第一个命中的输出槽**（副产物槽保持模板原样，语义与原来一致，只是判据修对了）。
3. **不许静默**：替换槽没命中时打一条限频 WARN（`具体样板的输出槽没找到可替换项：material=… outputPrefix=…
   模板输出槽=[…]`），这类"数据看着对、其实全一样"的隐性疾病下次能自己暴露。
4. 3.20.0-fix36 的两项诊断（`输出种类=… 样本=[…]` 与 **AE 合成表回读**）**保留但改成只在限频日志触发时
   才算**（避免每次网格重建都遍历几百条 details）。

### 四、验证与待测

- 构建 `BUILD SUCCESSFUL`（无管道取码 `EXIT=0`）；产物 `build/libs/AE2-QoL-3.20.0-fix37.jar`
  （1,764,914 字节，SHA256 `D4EAC91750BC64CC632DF7FFDABC18DE92CBB417B06D9FF89501C77EC57B3AC0`）；
  字节码核对 `matchesOutputPrefix` / `logOutputSlotMissOnce` 已入包。
- **待用户实测**：
  1. 日志的注册行应变成 **`输出种类=396`**（不再是 1），样本里能看到**不同材料**的板；
  2. AE 终端里**各种板材都可合成、能下单**；
  3. GT 样板仓里下单后**机器真的开始合成**（不再卡在 `SOMETHING_STUCK`）；
  4. 回归：原版模组的样板行为不变。

---

## 工作区决策记录 2026-09-27 (41) - **3.20.0-fix35：不再 cancel 原方法 —— 修回"两套通配模组互斥（都只剩一张）"**

> 用户实测 3.20.0-fix34 后报：「坏了，现在是都只能识别到一个，之前原版的样板总成可以正常识别到全部的锭出板的
> 配方，现在都只能识别到一个铁板的了」。

### 一、先说好消息：**我们自己的展开已经成功了**

3.20.0-fix34 会话日志（`AE2-QoL-3.20.0-fix34.jar`）：
```
GT 样板仓发现通配样板并展开：slot=0 produced=512 matched=4393 skippedMissingCounterpart=8 TRUNCATED
智能通配样板展开：produced=396 matched=4393 skippedMissingCounterpart=3997
GT 样板仓发现通配样板并展开：slot=0 produced=396 matched=4393 skippedMissingCounterpart=3997
```
⇒ 3.20.0-fix32（矿辞前缀）＋3.20.0-fix33（下标对齐）＋3.20.0-fix34（匹配函数）三处修复**全部生效**，
一次展开能产出 396～512 张（512 是配置上限，`TRUNCATED`），不再有 `材料交集为空`、不再有 `槽位越界`。

### 二、回归的真因：**只要我们把原方法 cancel 掉，同机原版模组的展开就塌成一张**

用户在无意中跑出了一个干净的 **A/B/A 对照**（同一总成里两套模组的样板各放一张）：

| 版本 | 我们是否 `ci.cancel()` | 结果 |
|---|---|---|
| 3.20.0-fix32 | **总是** cancel（旧实现无条件接管） | 两边都只剩一张 |
| 3.20.0-fix33 | **没有** cancel（我们的展开还没修好 ⇒ `wildcardSlots` 空 ⇒ 走"不介入"分支） | **原版恢复全部**，只有我们不行 |
| 3.20.0-fix34 | **又** cancel（我们的展开修好后重新接管） | 两边又都只剩一张 |

⇒ 结论（与 javap 证据一致）：原版 WildcardPattern 的处理器与 GT 本体是**同一条链上的**，
而 `CallbackInfo.cancel()` 是**共享标志** —— 我们 cancel 掉 `provideCrafting`，对方的展开就一并被跳过。
3.20.0-fix33 那次"互不干扰"只是**碰巧**成立（因为我们的展开失败、没触发接管），机制并没有修对。

### 三、修复：**只追加，永不 cancel**

- `MixinMTEHatchCraftingInputMEWildcard` / `MixinSuperCraftingInputHatchMEWildcard`：
  去掉 `cancellable = true` 与全部 `ci.cancel()`；**不再替对方注册普通槽位**，只把**我们展开出来的
  details** 追加进 `craftingTracker` 并逐条写 `patternDetailsPatternSlotMap`；本机没有我们的样板时
  一行代码都不做。代价是 GT/GTNL 本体仍会为我们的槽位登记"模板那一张"（与我们展开出的同材料那张重复，无害）。
- `MixinDualityInterface`（AE2 ME 接口侧）同原则处理：展开结果**只追加**，不再 `ci.cancel()`，
  让 AE2 原生继续登记模板那一张。
- 顺手修两个**从未打出来的诊断日志**：两个 mixin 的限频哨兵用 `Long.MIN_VALUE`，
  `now - Long.MIN_VALUE` **溢出成负数** ⇒ 那两个 `if` 永远不成立（与检查点里记过的 `RowCache` 哨兵坑同一类）。
  初值改 `0L`；`GT 通配样板注册` / `GTNL 通配样板注册` 现在会带 `本机含原版样板=N` 一起打出来。
- 字节码核对：三个 mixin 的 `CallbackInfo.cancel` 调用次数**均为 0**。

### 四、验证与待测

- 构建 `BUILD SUCCESSFUL`（无管道取码 `EXIT=0`）；产物 `build/libs/AE2-QoL-3.20.0-fix35.jar`
  （1,759,116 字节，SHA256 `4F80BEBD8097E210F4761F0208D526EBB030E6FD29F762ADDEF3A6C69A09052B`）。
- **待用户实测**：
  1. **同一总成**里放两张（我们的 + 原版的）：**两张都能展开出全部锭→板配方**（不再只认铁板）；
  2. 日志出现 `GT 通配样板注册（只追加拿，未 cancel）：通配槽=1 注册 details=N 本机含原版样板=M …`
     且 `N>0`；
  3. 我们的样板：AE 里能看到整批展开样板并能按任意材料接单；
  4. 回归：原版模组单独使用时行为不变。

---

## 工作区决策记录 2026-09-27 (40) - **3.20.0-fix34：修「通配匹配恒为 false」——本模组通配样板"从未成功过"的最后一个根因**

> 用户实测 3.20.0-fix33 反馈：识别到了，但**只有原版模组的样板能展开**，我们那张「只能识别到铁板一个」
> （因为 NEI 是按铁板转移的 ⇒ 只登记了模板那一张）。

### 一、日志把范围收窄到"规则没问题、匹配函数在骗人"

3.20.0-fix33 实测（`AE2-QoL-3.20.0-fix33.jar` 已由用户自行部署）：
```
规则 slot=0 mode=矿辞 matcher='ingot*' outMatcher='plate*' amount=1 excludes=[]
智能通配样板展开：produced=0 matched=0 skippedMissingCounterpart=0 reason=no-material-matched  （24 条）
```
- `规则槽位越界` **0 条**、`模板重建后已重排规则槽位` 1 条 ⇒ 3.20.0-fix33 的**下标对齐生效**；
- `matcher='ingot*'`、`outMatcher='plate*'` ⇒ **矿辞串与输出行都对了**；
- 但 `matched=0`（= 材料集大小为 0）⇒ 规则"参与了推导却枚举不到任何材料"。

### 二、根因 H：`SmartWildcardState.matches()` 构造出的正则**必然非法**，而异常被静默吞掉

```java
else regex.append(Pattern.quote(String.valueOf(c)));      // \Qi\E\Qn\E…
return token.toLowerCase().matches(regex.toString().toLowerCase());   // ← 把正则串整体小写
```
`Pattern.quote` 产出的 `\Q…\E` 被 `toLowerCase()` 压成 `\q…\e`，Java 正则对 `\q` 直接抛
`PatternSyntaxException: Illegal/unsupported escape sequence`，而当时的 `catch` **静默返回 false**。
**最小 Java 用例实证**（`%TEMP%\ae2qol-regex-probe`）：
```
raw regex   = \Qi\E\Qn\E\Qg\E\Qo\E\Qt\E.*
lowercased  = \qi\e\qn\e\qg\e\qo\e\qt\e.*
   EXCEPTION swallowed -> false: PatternSyntaxException: Illegal/unsupported escape sequence
matches(ingot*, ingotIron) = false
```
**影响面（全部同时失效，这解释了"从未成功过"）**：
1. 展开器的材料枚举 → `materials` 恒空 → `no-material-matched` → 产出 0 → 回退模板那一张
   （用户看到的"只能识别到铁板一个"）；
2. `acceptsCandidate` 的**黑名单/白名单**判定恒 false ⇒ 排除功能其实一直是死的；
3. `excludedByRule` 的**规则级排除**同样恒 false。

### 三、修复

`SmartWildcardState.matches` 改为**逐字符显式转义正则元字符**（不再用 `Pattern.quote` 拼串）
＋ `Pattern.compile(..., CASE_INSENSITIVE)`（保留"不分大小写"语义），并且**异常不再静默**（记 WARN，
把 pattern/token 打出来）。修好后用同一套最小用例复核：
```
ingot* vs ingotIron = true   | plate* vs plateIron = true | plateDouble* vs plateDoubleIron = true
ingot* vs plateIron = false  | plate* vs ingotIron = false
```
全仓 grep 确认只有这一处犯了"对正则串整体 toLowerCase"的错（其余 `Pattern.quote` 用法都是直接
`Pattern.compile`，未受影响）。

### 四、验证与待测

- 构建 `BUILD SUCCESSFUL`（无管道取码 `EXIT=0`）；产物 `build/libs/AE2-QoL-3.20.0-fix34.jar`
  （1,759,863 字节，SHA256 `A96D4C3A378535B9DAF34811A371E902FBE65E4A6E4D53A07628B08AD2B84E03`）。
- **待用户实测**：
  1. 放进总成后日志出现 **`GT 通配样板注册：通配槽=1 注册 details=N`** 且 **N>0**，
     以及 `GT 样板仓发现通配样板并展开：slot=… produced=N …`；
  2. AE 合成监控/样板列表里能看到**整批**展开出来的样板（不再只有铁板那一张）；
  3. 机器能按展开出的任意材料接单；
  4. 回归：黑名单/排除项现在**开始真正生效**（以前是死的），若发现"某些材料被排除了"，
     请检查该样板的总排除/规则级排除里是否有旧条目（那正是它们应有的效果）。

---

## 工作区决策记录 2026-09-27 (39) - **3.20.0-fix33：修「界面行 / 规则槽 / 模板下标三者错位」+ 与两套通配模组互不干扰**

> 用户实测 3.20.0-fix32 反馈：加号**只填输入不填输出**、放进去仍是"按样板自己的合成"、而且**原版 wildcardpattern
> 模组的样板放同一个总成里也只识别到一个**。按要求只读取证（日志计数 + 三段 javap）。

### 一、3.20.0-fix32 的成果（先确认前进的部分）

- `NEI 推导规则明细：#0 ore:ingot*` ⇒ 矿辞前缀**已修好**（不再是 `gt.oreprefix.ingot`）；
- `通配样板模板自愈：已从 Wild 的行数据重建原生模板（in=1 out=1）` ⇒ 自愈机制能工作。

### 二、根因 F（核心）：界面行 / 规则槽 / 模板输入下标 **三套编号错位**

**证据链**（3.20.0-fix32 实测日志）：
```
智能通配样板规则槽位越界，已忽略：slot=1 inSize=1 matcher=ingot*
展开失败诊断：材料交集为空（各规则匹配不到共同材料）…
智能通配样板展开：produced=0 matched=0 reason=no-material-matched   （16 条）
桥：我们的状态已推给 Wild 界面（输入 1 条、输出 0 条…）              （多数是"输出 0 条"）
桥：已把 Wild 界面的配置拉回我们的模型（规则 2 条…）                 （越保存越多）
```
**机理**：
1. 机器侧 `rule.slot` 是**模板输入列表下标**（模板可能是 `[电路, 铁锭]`，规则指向铁锭 ⇒ `slot=1`）；
2. 而 `WildcardBridge.pushToWild` 旧实现是**按"有规则的条目"推行** —— 电路那一行从来没进界面，
   于是界面行号 ≠ 模板下标；
3. `ensureNativeTemplate` 从"只有规则行"的界面数据重建模板 ⇒ `in=1` ⇒ 规则 `slot=1` **越界** ⇒
   规则被丢弃 ⇒ 材料集为空 ⇒ 产出 0 ⇒ 机器继续按模板那一张走（用户看到的"AE 直接按这个样板自己的合成"）；
4. 输出侧同理：输出条目只随规则生成，落不到正确的行，于是"加号只填输入、输出空白"；
5. `pullFromWild` 还用「已收集规则数」当 `slot` ⇒ 每次保存下标再漂移一次（日志里"规则 2 条"就是这么攒的）。

**修复（G-1/G-2）**：桥改为**以模板行为单位**：
- `pushToWild` 遍历**模板输入槽位**（`max(9, templateIn/Out 行数)`）：有规则且 `slot==row` 的行用规则的匹配串，
  没有规则的行（电路）产出**占位空行**（匹配串空、无 stack）以保住行号；输出侧按**同一行自己的模板输出**
  推前缀（`plate*`）⇒ 界面行 = 模板行，用户看到的正是期望的 `ingot*` → `plate*`；
- `pullFromWild` 用**行号**当 `rule.slot`（模板下标），不再用"已收集规则数"；
- `ensureNativeTemplate` 重建模板（会丢没有 stack 的占位行）后，**按"该行之前有 stack 的行数"重排规则槽位**，
  并记一条 INFO —— 存量坏样板也能自愈成一致状态，不再出现"越界静默丢规则"。

### 三、根因 G-3：两套"完全接管"的处理器叠加，把对方的展开压成一张

javap 实证：原版 WildcardPattern 1.1.0 的 `MTEHatchCraftingInputMEMixin` **同样**在
`MTEHatchCraftingInputME.provideCrafting` 上 HEAD + `ci.cancel()` 并自己全量注册（字节码里
`hasWildcardPattern()` → `CallbackInfo.cancel()` → 逐槽注册），还会对**共享的**
`patternDetailsPatternSlotMap` 做 `Map.values().removeIf(...)` 清理。
我们旧实现**无条件 cancel + 全量注册**（对不是我们的槽位只注册 `getPatternDetails()` 一张），
在两套模组同时装着、同一总成各放一张时就会把对方的展开一起压成一张 —— 与用户观察一致。

**修复**：
- **G-3（互不干扰）**：GT 与 GTNL 两个处理器改为**先扫描**；本机若一张"我们的已配置通配样板"都没有，
  就**完全不介入**（不注册、不 cancel），直接交回 GT/GTNL 本体与原版模组；只有确实有我们的样板时才接管。
  另加限频诊断日志：检测到原版模组的样板时明确说明"本机没有我们的样板 ⇒ 不介入（其展开由对方处理器负责）"。
- **G-5（反向自愈）**：`pushPattern` 的反查守卫改为**先自查我们自己的展开结果** —— 共享映射被第三方
  `removeIf` 清掉时**就地补回映射并放行原方法**，而不是直接 `return false` 把我们的样板永久拒收。

### 四、验证与待测

- 构建 `BUILD SUCCESSFUL`（无管道取码 `EXIT=0`）；产物 `build/libs/AE2-QoL-3.20.0-fix33.jar`
  （1,759,609 字节，SHA256 `D7D18D828306B4D00B01BCC1B99000335F488B7A274D06F024C17872AABEA6F5`）；
  字节码核对：`ae2qol$isForeignWildcard`/`ae2qol$lastForeignLogTick` 在 GT 与 GTNL mixin 内，
  `WildcardBridge.ruleForSlot` / `derivedOutputMatcherForRow` / `remapRuleSlots` 在包内，包内版本 3.20.0-fix33。
- **待用户实测**：
  1. 加号后窗口第 1 行 **输入 `ingot*`、输出 `plate*`**（同一行）；
  2. 放进 GT 样板输入总成：日志出现 **`GT 通配样板注册：通配槽=1 注册 details=N`** 且 **N>0**，
     机器能接单；不再出现 `规则槽位越界` / `材料交集为空`；
  3. 旧样板：`模板自愈…` 之后若触发重排，应看到 `模板重建后已重排规则槽位`；
  4. **两套模组各放一张**在同一总成：我们的能展开，**原版模组的也照常展开**（互不干扰）；
     日志会出现"检测到原版 WildcardPattern 的样板 … ⇒ 不介入"或正常的注册行；
  5. 若仍只认一张，请把该总成的日志段给我 —— 我已把"外来样板识别"打点埋好。

---

## 工作区决策记录 2026-09-27 (38) - **3.20.0-fix32：修「加号推出的矿辞串是 GT 本地化键 / 样板原生模板被删」——通配样板放进总成终于能展开**

> 用户实测 3.20.0-fix31 后给了 4 张截图 + 一句"你自己也去查一下日志吧"。工具：DeepSeek Harness（DSH Web GUI）｜模型：DeepSeek-V4.1-Flash。
> 只读取证（日志计数 + javap 三段字节码）→ 提问确认（4 项拍板）→ 实施。

### 一、3.20.0-fix31 的修复**已经生效**（先确认前进的部分）

- 机器侧链路这次真的走到了：日志 `GT 通配槽位展开为空，已回退注册模板那一张：slot=0 produced=0 …`
  **23 次**、`GT 通配样板槽位已重建` ⇒ 3.20.0-fix31 的"判据 + `rebuild(world)` 接线"生效；
- 加号也真的写进窗口了：`NEI 加号：已就地把推导结果写进 Wild 窗口（槽位 7，in=2 out=1 oreRules=1 … circuit=1）`
  ＋ `通配样板写回成功（指定槽位）：slot=7 rules=1` ⇒ 3.20.0-fix31 的"目标槽位 + 就地刷新"生效。
- **卡点**：`reason=template-in-out-missing` ⇒ 展开器拿到的**模板（物品原生 `in`/`out`）是空的**。

### 二、根因 E-1：三处把 **GT 的本地化键**当矿辞前缀用（这是"加号推不出可用规则"的真因）

`OrePrefixes.getOreprefixKey()` 返回的**不是**矿辞前缀，而是**本地化键**。javap 实证：
```
public java.lang.String getOreprefixKey(IOreMaterial);
  getDefaultLocalNameFormatForItem(m).toLowerCase().replace(" ", "_").replace("%material", "material")
  … 常量池里就是 String gt.oreprefix.
```
⇒ 返回值形如 `gt.oreprefix.ingot`，拼出来的规则是 `gt.oreprefix.ingot*` ——
**永远匹配不上任何矿辞名**（矿辞名是 `ingotIron`）。用户体验就是界面行里那串被截断的 `gt.orepr...`
（截图 1），而期望值是 `ingot*`（截图 4）。**三处调用点全中**：
`client/SmartWildcardRecipeDeriver:138`（NEI 加号推导）、`wildcard/SmartWildcardExpander:454`（展开器的
`oreInfo`，影响输出前缀推导）、`wildcard/WildcardEditorPanel:832`（MUI2 编辑器的 NEI 拖入）。

**修复**：新增 `SmartWildcardExpander.oreDictPrefixOf(stack, material)` —— 从**真实矿辞名**反推前缀
（`ingotIron` − 材料 `Iron` ⇒ `ingot`），与展开器的 `matcherLiteralPrefix` 正好互逆，因此
`crushedPurifiedIron` / `plateDoubleIron` 这类多段前缀也能切对；三处调用点统一改用它。
`getOreprefixKey()` 只在"明显不是本地化键"（不以 `gt.` 开头且不含 `.`）时才作兜底，命中陷阱打**一条 WARN**。
另外推导器新增 `NEI 推导规则明细` 日志（把每条 matcher 打出来）——3.20.0-fix31 就是因为缺这一行，
这个 bug 一直藏到用户截图才暴露。

### 三、根因 E-2：搬进来的 Wild 代码**把我们样板的原生 `in`/`out` 删掉了**（"AE 直接按这个样板自己的合成"的真因）

`wildport/item/WildcardPatternState.ensureInitialized` → `cleanupLegacyPatternSlots`：
没有 `WildcardGeneratedPatternId` 时执行 `tag.removeTag("in"); tag.removeTag("out")` ——
那是**参考实现自己的数据模型**（把行数据搬进 `WildcardInputComponents` 后删原生编码槽）。
而本模组的展开器**以原生 `in`/`out` 当模板**逐候选克隆 ⇒ 物品第一次被 Wild 代码碰到
（开窗保存、按加号都会）模板就没了 ⇒ `template-in-out-missing` ⇒ 产出 0 ⇒ 回退注册模板那一张
⇒ 表现就是"AE 直接用这张样板自己的合成"。

**修复（两半，缺一不可）**：
1. **不再删**：`cleanupLegacyPatternSlots(stack, tag)` 增加对我们的样板的早退（`CommonProxy.smartWildcardPattern`）。
   **刻意只对我们生效** —— 原版 WildcardPattern 模组的物品保持原行为（用户要求两侧互不干扰）。
2. **模板自愈**：新增 `WildcardBridge.ensureNativeTemplate(stack)` —— 原生 `in`/`out` 缺失时，从 Wild 的行数据
   重建（`importPatternList → fromPatternSlot → fromStack` **保留了原始 stack**，已实证）并写回物品，
   每张样板只记一次日志。调用点：`SmartWildcardExpander.expand()`（四个机器入口共用）、`pushToWild`、
   `pullFromWild`（保存路径）、`MixinDualityInterface`（对**真身**自愈后再复制，否则只在副本上生效）。
   ⇒ **用户存档里已经坏掉的样板不必重配**，第一次被展开时自动救回。

### 四、根因 E-3：界面输出行永远是空的（与截图 4 的差距）

`WildcardBridge.pushToWild` 的输出 entry 取 `rule.outMatcher`，而推导器不填它 ⇒ 输出行空白；
用户期望的 `plate*` 只存在于展开器内部，界面上看不到。

**修复**：规则没填 `outMatcher` 时，用 `SmartWildcardExpander.displayOutputPrefix(stack, state)`（**复用展开器
自己的** `templateMaterialName` + `templateOutputPrefix`，单一来源，避免"显示与行为不一致"）推出
`plate` 并显示为 `plate*`；该值也会经 Wild 的键回到 `rule.outMatcher`（等价，展开行为不变）。

### 五、验证与待测

- 构建：`gradlew build --offline -x spotlessJavaCheck -x spotlessCheck` **无管道取码 `EXIT=0`**、
  `BUILD SUCCESSFUL`。产物 `build/libs/AE2-QoL-3.20.0-fix32.jar`（1,756,835 字节，
  SHA256 `0F3699B927DF9C3EE731F2985A511A6342DB5A0C45C46D1A6F9B998BF44B3F98`）。
- 字节码核对：`oreDictPrefixOf` 已入包且被 `oreInfo` 调用；`SmartWildcardExpander` 内只剩
  `legacyPrefixKeyOrNull` 里那一处 `getOreprefixKey`（且被"本地化键"判据挡住）；
  `WildcardBridge.ensureNativeTemplate` / `derivedOutputMatcher` 均在；`expand()` 里调用自愈；
  包内 `mcmod.info` 版本 = 3.20.0-fix32。
- **待用户实测**（本轮验收）：
  1. 右键样板 → Wild 窗口里按 NEI 加号：**输入行出现 `ingot*`、输出行出现 `plate*`**（不再是 `gt.orepr...`）；
  2. 日志出现 `NEI 推导规则明细：#0 ore:ingot* / …`；
  3. 把样板放进 GT 样板输入总成：日志应出现 **`GT 通配样板注册：通配槽=1 注册 details=N 映射总数=…`** 且 **N>0**
     （不再只有 `展开为空`），机器能接单；
  4. **存量旧样板**（已被删过 in/out 的那张）应出现 `通配样板模板自愈：已从 Wild 的行数据重建原生模板`，
     然后同样能展开；
  5. 对照组：原版 WildcardPattern 模组的样板在原版总成里仍正常；未配置的通配样板仍按模板工作。
- **诚实边界**：本轮修完后展开路径是**第一次真正跑到"产出 N 张"**；若仍有产出偏少/配对不对，
  下一轮按 `注册 details=N` 与 `produced/matched` 诊断收敛。回退注册模板那张的兜底保留（机器不会变哑）。

---

## 工作区决策记录 2026-09-27 (37) - **3.20.0-fix31：修「通配样板放进总成不被识别 / NEI 加号无效 / 电路与不消耗物品没有独立页」**

> 用户实测 3.20.0-fix30 的三条报障 + 一条我侦察发现的静默失效。工具：DeepSeek Harness（DSH Web GUI）｜模型：DeepSeek-V4.1-Flash。
> 流程：先只读取证（实例 jar/日志/原版 mod 字节码）→ 三轮提问确认到 99%（用户拍板 16 项）→ 方案确认 → 实施。

### 一、问题 C（核心）：有规则的通配样板放进**任何**总成都不被识别

**现象**：GT 样板输入仓 / GTNL 超级总成 / PH 22069 / MK.II / 我们的 MK.III（32108）全部不识别；样板放得进槽位、
机器无任何动作、无任何提示；AE 合成 CPU/合成监控里看不到展开出的配方；用户确认**从未成功过**（非回归）。
对照组：同一台 GT ME 样板输入总成，**原版 WildcardPattern 1.1.0 的样板能正常工作**。

**根因一（结构性，与玩家数据无关）**：`SmartWildcardPatternSlot.rebuild(World)` 与
`SmartWildcardGtnlPatternSlot.rebuild(World)` **全仓零调用者**（`grep rebuild` 只有两处定义）。
两个槽位类的 `expanded` 列表因此恒为空 ⇒ GT 与 GTNL 两条链**即使判据通过也注册 0 条**。
证据：`build/libs/AE2-QoL-3.20.0-fix30.jar` 与源码内 `rebuild` 均无调用点；3.20.0-fix30 实测日志里
`GT 样板仓发现通配样板并展开` / `GT 通配样板注册` / `GTNL ...` **一条都没有**。

**根因二（判据次序，3.20.0-fix29 的修复对自己要修的场景不可达）**：四个入口
（`MixinMTEHatchCraftingInputMEWildcard:265`、`MixinSuperCraftingInputHatchMEWildcard:231`、
`MixinPatternDualInputHatchWildcard:79`、`MixinDualityInterface:87`）的判据都是
`SmartWildcardState.isSmartWildcard`（要求 NBT 里**已有**我们的子树 `ae2qolSmartWildcard`）。
该子树只有两条写入路径：`WildcardBridge.pullFromWild`（仅由 `MessageUpdateWildcardConfig`
＝ **Wild 窗口保存**调用）与 `SmartWildcardRulesPacket`（编辑器/加号）。
3.20.0-fix29 把"懒同步"写在 `SmartWildcardExpander.expand()` 内部，而 `expand()` **只有判据通过后才会被调用**
⇒ 那段兜底永远救不到它想救的"只有 Wild 键、没有我们 NBT"的样板。
**实测计数（3.20.0-fix30 会话）**：`pushToWild` 24 次、`pullFromWild` **2 次且两次都是"规则 0 条"**、
`展开前懒同步` **0 次** ⇒ 四处判据全部判否，而 GT/GTNL 的判否分支是**静默**的
（直接落 `plainSlots`，一行日志都不打）⇒ 现象正是"放得进、机器不动、无提示"。

**修复**：
1. 新建 `wildcard/SmartWildcardGate`：判据链 = **物品实例**（`isOurs`，不看 NBT）→ 缺我们 NBT 时
   **先懒同步**（`pullFromWild`，只读 Wild 键、不联网）→ `isConfigured()` 至少一条规则。
   四个入口全部改用 `isConfiguredWildcard(stack, where)`，**判否必留限频 WARN**（区分"不是我们的物品"/
   "是我们的但没配置"/"懒同步失败"三种完全不同的情况）。
2. GT / GTNL 两处包装点（`provideCrafting` 与 `onPatternChange`/`loadNBTData` 的重包路径）
   **补上 `rebuild(world)`** 调用（世界经 `getBaseMetaTileEntity().getWorld()` 取，失败记 WARN）。
3. **不静默降级**：GT/GTNL 展开为空时不再"注册 0 条"，改为**退回注册模板那一张**（+ WARN）；
   AE2 ME 接口侧同样从 `ci.cancel()`（什么都不注册）改为**放行原生逻辑**（退化为模板那一张）。
   守住的**不变量**：未配置的通配样板仍是一张合法普通样板，绝不能让原本可用的模板配方失效。

### 二、问题 A：Wild 窗口里 NEI「+」无效（配方不落界面）

**时序指纹（3.20.0-fix30 实测日志）**：
```
14:57:30 [AE2QoL] NEI 加号推导并写回通配样板：in=2 out=1 oreRules=1 ...
14:57:30 [AE2QoL] 通配样板写回成功（MUI2 编辑器）：rules=1 ... revision=1
14:57:32 [AE2QoL] 桥：已把 Wild 界面的配置拉回我们的模型（规则 0 条、总排除 0 项、电路 1）
```
外加同一张样板 revision 出现 `2 → 3 → 1` 的**回退**。

**根因**（三个独立毛病叠加）：
1. **写错物品**：`SmartWildcardRulesPacket` 服务端处理里目标是"**背包里第一张**我们的样板"
   （`SmartWildcardRulesPacket:191-197`），**不是窗口那张** ⇒ revision 回退即"写到另一张"的指纹。
2. **界面不刷新**：Wild 窗口是**构建期**读 NBT，加号只发包 + 聊天栏提示"关掉重开"，
   窗口内存态没变 ⇒ 用户看到"点了没反应"。
3. **旧内存态覆盖**：窗口保存时 `MessageUpdateWildcardConfig` → `pullFromWild` 用**窗口内存态**
   重建我们的规则；内存态是旧的（0 行）⇒ 把加号刚写进去的规则**清成 0 条**（上表 14:57:32 那行）。

**修复**：
1. `SmartWildcardRulesPacket` 新增**目标槽位**（`-1` = 旧行为），服务端**优先写该槽位**那张样板、
   找不到才退回背包搜索（并 WARN 说明）；成功日志区分"指定槽位/背包搜索"。
2. Wild 窗口新增 `applyDerivedFromNei(window, derived)`：**就地**把推导结果**整页替换**进 9 行
   （用户拍板：整页替换）→ 刷新行控件 → 立刻持久化（带槽位的规则包 + 原生 in/out 模板，再走一次
   Wild 自己的保存）→ 聊天回执"已按 NEI 配方填入界面并写回样板"。
3. `MixinGuiOverlayButton`：GTNH-MUI 分支改为**只认"当前主窗口就是 Wild 通配样板窗口"**
   （`WildcardPatternWindow.ACTIVE_WINDOW` 身份比较）⇒ 当场刷新；同时不再误伤别的 GTNH-MUI 窗口
   （例如批量样板生成器）——旧实现把**任何** `ModularGui` 都当通配编辑器。
   MUI2 分支加 `ModularScreen.isActive(MODID,"ae2qol_wildcard_editor")` 收紧。
4. 新增"窗口级唯一写路径" `WindowState.pushOurState(...)`：读—改—**立刻**整包写回；
   `materializeOurs` 在读不到我们的子树时**先懒同步一次**（防止发空包把服务端规则覆盖成 0；
   这正是"电路带把规则清掉"的机理）。写回失败时**就地回滚**界面（不允许界面与服务端静默不一致）。

### 三、问题 B：电路与不消耗物品没有独立页（Wild 窗口）

- **撤掉** 3.20.0-fix30 的底部 50px「内置电路」带，窗口高度回到 292。
- 新增**顶部右侧三个页签按钮**（主页 / 电路 / 不消耗，用户选定位置），沿窗口既有页面机制
  （页签按钮 + 每页控件挂 `setEnabled(谓词)` 控显隐，双端控件树一致 → 不会重演 32107 那个
  "只有服务端建控件"的坑）；新增两页后，主/预览/排除/去重四页的谓词也一并排除新页。
- **电路页**：1~24 按 **4 列 × 6 行**（按钮 90×22，列距 96，行距 26）＋「清除（继承）」＋「返回」；
  点号**当场生效、当场高亮**（缓存值 + `buttonBackground(active,…)` supplier），不再"关掉重开"。
- **不消耗物品页**：**NEI 拖入**（复用搬进来的 Wild 自带物品拖放框 `WildcardEntryDropTextField`
  —— 本模组的 `SmartWildcardNeiDragHandler` 只服务 Cleanroom MUI2 编辑器，对 GTNH-MUI 窗口**不生效**）
  ＋「加入手持」＋ 8 行/页（**图标 + 名称**，`ItemDrawable(supplier)` 逐帧求值）＋ 逐行「删」
  ＋ `<`/`>` 分页 ＋「返回」；增删**立即写回**服务端。
- 语言键：新增 16 个 `gui.wildcardpattern.*`（中英各一份）。**注意**：这个窗口其余 `gui.wildcardpattern.*`
  键**不在本模组资源里**，一直靠实例内**原版 WildcardPattern mod 的 lang 文件**提供；
  因此新键必须自带（否则会显示原始键名）。

### 四、问题 D：`mui.MixinItemSlotWildcardGesture` 注入失败（静默失效）

3.20.0-fix30 日志唯一一条 mixin 失败：`InvalidInjectionException: ... ae2qol$openCircuitPicker(...CallbackInfo)V!
CallbackInfoReturnable is required!`。javap 实证目标方法签名为
`public Interactable$Result com.cleanroommc.modularui.widgets.slot.ItemSlot.onMousePressed(int)`
（`libs/modularui2-2.3.88-1.7.10.jar`）⇒ 回调类型必须是 `CallbackInfoReturnable<Interactable.Result>`。
修复后**不调用 `setReturnValue`**（中键对槽位本无原版语义，放行原逻辑最稳）。
⇒ MUI2 槽位上的「Shift+中键 → 电路选择屏」手势从 3.20.0-fix10 起**从未生效过**，本版起才真正可用。

### 五、验证与待测

- 构建：`gradlew build --offline -x spotlessJavaCheck -x spotlessCheck`，**无管道取码 `EXIT=0`**，
  `BUILD SUCCESSFUL`。产物 `build/libs/AE2-QoL-3.20.0-fix31.jar`（1,753,773 字节，
  SHA256 `EB5FBC222D60E3466395985A4D70ACFD9DFFC6D71D58F1712964735C6F780F0D`）。
- **产物字节码核对**（不是只看源码）：
  - `javap` 产物内 `MixinItemSlotWildcardGesture.ae2qol$openCircuitPicker` 已是
    `CallbackInfoReturnable<Interactable$Result>`；
  - `MixinMTEHatchCraftingInputMEWildcard` 与 `MixinSuperCraftingInputHatchMEWildcard` 各自
    **2 处** `invokevirtual ...PatternSlot.rebuild(World)`；
  - 四个入口均 `invokestatic SmartWildcardGate.isConfiguredWildcard(ItemStack, String)Z`；
  - `SmartWildcardGate.class` 入包；包内 `mcmod.info` 版本 = 3.20.0-fix31；包内 `mixins.ae2_qof.json`
    通配条目齐全（`mui.MixinItemSlotWildcardGesture` 仍在 **client 段**，其余在通用段）。
- **待用户实测**（本轮验收清单）：
  1. Wild 窗口（右键样板）里按 NEI 加号 ⇒ **界面 9 行当场出现配方**（整页替换）且关掉重开仍在；
  2. 电路页签：点号**当场高亮**；「清除（继承）」可用；
  3. 不消耗物品页签：NEI 拖入 / 加入手持 / 逐行删 均立即生效，8 行分页正常；
  4. 把配好的样板放进 GT 样板输入仓 / GTNL 超级总成 / PH 22069 / MK.II / MK.III，
     **机器能接单**；日志应出现 `发现通配样板并展开：slot=… produced=N …` 与 `通配样板注册：… details=N`；
  5. 对照组：**原版 WildcardPattern 的样板在原版总成里仍正常工作**（两套 mixin 同改一批类，必须不退化）；
  6. 未配置的通配样板/普通 AE2 样板仍按模板工作（不变量验证）。
- **已知文档债（如实登记）**：`CHANGELOG` 的 3.20.0-fix26～3.20.0-fix30、`README`/`README.en` 的 3.20.0-fix27～3.20.0-fix30
  **没有各自的记录/章节**（本轮只做 3.20.0-fix31 记录，未追写历史）；`CHANGELOG.md` 末尾与
  `zh_CN.lang` 尾部存在**历史编码损坏（乱码）**段落（3.20.0-fix28 合并 AE2PatternGen 语言文件时引入的
  非 UTF-8 字节），本轮未修，需单独一轮按 UTF-8 重写并核对。

---

## 工作区决策记录 2026-09-26 (36) - **3.20.0-fix20 → 3.20.0-fix25：通配样板接线修复 + 生成器界面整窗移植 AE2PatternGen**

### 一、3.20.0-fix20～3.20.0-fix22：Wild 界面接线的三个真问题（全部由用户实测日志定位）

1. **保存被拒 —— 用户口中"无法转移"的直接原因**：`MessageUpdateWildcardConfig` 的守卫用了
   `SmartWildcardState.isSmartWildcard(stack)`，而它的实现要求"物品上**已经有**我们的 NBT"
   （`hasTagCompound() && hasKey(KEY_ROOT)`）⇒ **全新未配置**的样板必然被判成"不是通配样板"。
   用户日志铁证：`Wild 界面保存被拒绝：槽位 6 不是通配样板（item=ItemSmartWildcardPattern）`。
   改为判**物品实例**（`stack.getItem() == CommonProxy.smartWildcardPattern`）✓。
2. **批量样板生成器界面只画出标题与一个框**：同"子容器没写尺寸 ⇒ MUI2 按 0 高布局"的老坑（`row()` 与 `capRow` 缺 `size`）；
   该文件还残留 **16 处 `§` 颜色码**（用户最早批评过的"浅底深灰字"）⇒ 一并清除 ✓。
3. **NEI 加号在新窗口里失效**：`MixinGuiOverlayButton` 只认 MUI2 的 `GuiContainerWrapper`，而新窗口宿主是 GTNH-MUI 的
   `ModularGui`。javap 取证：`ModularGui extends GuiContainer implements INEIGuiHandler` ⇒ NEI 本就会把 `+` 派发过来，
   是判据漏了它 ⇒ 补齐 ✓。

### 二、3.20.0-fix23：批量样板生成器界面**整窗移植 AE2PatternGen**（用户指令"直接复制过来再改再优化"）

- **取证**：AE2PatternGen 的界面**也是 GTNH-MUI**（声明 `ModularUI:1.3.1`）⇒ 与已放进 `libs/` 的
  `modularui-1.3.4.jar` 同一套，可直接照搬 ✓。
- **搬运**：`apgport/` **65 个文件 / 9,983 行**（gui / filter / recipe / encoder / storage / network / config / util / command），
  每份文件头保留 **MIT** 来源声明；包名改 `com.wztwzt.ae2_qof.apgport`；新增 `ApgStubs` 收口其 proxy 的三处调用
  （关闭屏幕照常实现；存储/详情面板记 WARN 待接线，不静默）。
- **又拦下一个启动崩溃级缺陷**：其 `NetworkHandler.INSTANCE = newSimpleChannel(MyMod.MODID)` 与我们的 `ModNetwork`
  **同名** ⇒ `NetworkRegistry` 遇重名直接抛异常 ⇒ 改 `_apg` 独立通道 ✓（与 Wild 那次的 `_wild` 同一坑）。
- **接线**：`CommonProxy` 注册其 `GuiHandler`（101 生成器 / 102 存储）并调用 `NetworkHandler.init()`，成功与失败各留日志；
  生成器物品右键改开它的窗口（`GuiPatternGen.createWindow(buildContext, 手持物品)` 从手持物品读配置）。

### 三、3.20.0-fix24：通配样板恢复**双入口**（用户要求"电路 1~24 与不消耗物品要有入口"）

- **直接右键** → Wild 界面；**Shift+右键** → 我们原有的**四页签 MUI2 编辑器**（含**内置电路**与**不消耗物品**两页）。
- 旧编辑器因此不再是无入口死代码，而是**备选入口**；两入口都记日志，Shift 那次还在聊天栏说明区别 ✓。

### 四、3.20.0-fix25：加号/保存写回后的明确反馈

- 服务端写回我们的 NBT 之后，**同一状态也推到 Wild 的键**，并聊天提示「关掉重开一次即可看到」——
  Wild 窗口是**构建期**读 NBT、无法就地刷新（限制写在此处，属"说清而不是静默"）✓。

### 五、验证与待测

- 验证：每版 `BUILD SUCCESSFUL`（无管道取码 0）；3.20.0-fix20 / 3.20.0-fix21 / 3.20.0-fix22 / 3.20.0-fix23 / 3.20.0-fix24 / 3.20.0-fix25 各自部署，
  `mods` 内恒一份且 SHA256 一致；`jar tf` 确认 `wildport/` 与 `apgport/` 全量入包。
- **待用户实测**：Wild 界面的加号与保存回写；Shift+右键的四页签编辑器（电路/不消耗物品）；AE2PatternGen 界面的打开与使用。
- **我自己的两次过程失误（记账）**："提交消息写了功能、代码其实没落地"（脚本锚点未命中却照写）✗，以及一次 `mods` 内
  短暂出现两份 jar（同轮已恢复为一份）✗。⇒ 已固定两条规矩：**代码改写一律用 `edit`**（脚本只做复制/改包名/加声明头）、
  **提交一律卡在构建成功之后**。

---

## 工作区决策记录 2026-09-26 (35) - **3.20.0-fix17 → 3.20.0-fix19：界面整窗移植 WildcardPatternforGTNH（GTNH-MUI）**

> 用户指令：「你不如直接把 wild 模组的复制过来，在此基础改」。路线（用户拍板）：**整窗搬运** Wild 的界面子系统
> （它用的是另一套 MUI：`com.gtnewhorizons.modularui`，与我们的 Cleanroom MUI2 控件体系不通用），
> 再用**双向桥**接上我们自己的数据模型与展开器 —— **机器侧行为不变**。

### 一、3.20.0-fix17：三个真 bug（先交付，不让人干等）

1. **流体幻影误判**（用户日志 `ingredientStacks=2 / skippedFluid=2`）：javap 核对 GT jar 后确认
   `GTNEIDefaultHandler$IFluidAlternativeStack` 由 `GTNEIDefaultHandler$FixedPositionedStack` 实现，
   而后者是 GT NEI 装**所有**原料的类 ⇒ 原 `instanceof` 对每个原料都成立（两个物品原料被判成两个流体）。
   改判 `gregtech.common.items.ItemFluidDisplay`（GT 表示流体的占位物品）。
2. **展开失败诊断**：`no-material-matched` 时逐条打印规则的 slot / 模式 / 匹配串 / 输出匹配 / 数量 / 排除项，
   并区分「所有规则都没参与推导（无规则/空串/槽位越界/精确匹配）」与「规则跑了但材料交集为空」。
3. **NEI 拖入命中测试**：MUI2 的 `getHovered()` 在帧外恒为 null（日志 `hovered=null mouse=(104,101)`），
   新增按 `IWidget.getArea()` 的**坐标命中测试**兜底；两条都失败时打印鼠标坐标与所有候选区域。

### 二、3.24.x：编译基线 + 整窗搬运

- 运行期实例本身就有 GTNH-MUI（`modularui-1.3.4.jar`，SHA256 `9221B07C…`），复制进 `libs/` 并在
  `dependencies.gradle` 以 `compileOnly(project.files(...))` 声明（离线构建只能走本地 jar，与既有 10 个基线一致）。
- **机械搬运**（复制 → 包名改 `com.wztwzt.ae2_qof.wildport` → 文件头加 MIT 来源声明 → 编译）：
  **25 个文件 / 7,870 行**（主窗 2143、复合窗 1871、entry 975、generator 451、config 415…）。
  依赖顺序全靠编译器收敛：23 类一次编译 ⇒ 6 个错误全是缺 `ModItems` ⇒ 补搬 ⇒ 只剩
  `MyMod.GUI_*` 常量缺失 ⇒ 收口到 `WildportIds`（不污染 `MyMod`）⇒ 全绿。
- **两条"险些出事"的隐患**（部署前扫掉）：
  1. `WildcardNetwork` 的通道名经包名改写后等于 `MyMod.MODID`，与我们的 `ModNetwork.CHANNEL` **同名** ——
     `NetworkRegistry.newSimpleChannel` 遇重名会直接抛异常（**启动崩溃**）⇒ 改为 `MODID + "_wild"`；
  2. 它的保存处理器守卫是 `stack.getItem() != ModItems.wildcardPattern` ⇒ 用**我们的**样板点保存会被
     **静默丢弃** ⇒ 改为两种物品都接受，拒绝时记 WARN。
- **NBT 键核实**：它的键全在根（`WildcardInputComponents` 等），我们的键在子树 `ae2qolSmartWildcard`
  ⇒ **零重叠** ✓（唯一共用 `in`/`out` 模板键，本就该共用）。

### 三、3.20.0-fix18 / 3.20.0-fix19：入口 + 双向桥

- `wildport/bridge/WildcardBridge.java`：`pushToWild`（9 行规则 → 它的 entry，走它的 `fromNbt` NBT 往返；
  另写总排除与规则级排除）与 `pullFromWild`（它的 entry/排除列表 → 我们的 `Rule`/`blacklist`，
  `writeAndBumpRevision` + 清展开器缓存）。
- 入口：右键**先推再** `openGui(GUI_WILDCARD_PATTERN, 手持槽位)`；保存由它的 `MessageUpdateWildcardConfig`
  转发 `pullFromWild`。
- 3.20.0-fix19 自检发现：`pushToWild` 原先只在服务端分支执行 ⇒ **客户端仍是旧 NBT、新界面打开会是空的** ⇒ 改为两侧都推。

### 四、验证与待测

- 验证：每个里程碑 `BUILD SUCCESSFUL`（无管道取码 0）；`jar tf` 确认 `wildport/` 全量入包；
  3.20.0-fix17 / 3.20.0-fix18 / 3.20.0-fix19 各自部署（`mods` 内恒一份、与本地 SHA256 一致）。
- **待用户实测**：窗口能否打开、是否显示已配置内容、保存是否回写（日志那三行）、机器侧展开是否跟随变化。
  **移植目前只到「编译通过 + 数据流按其源码接对」这一层 —— 界面尚未在游戏内验证。**

---

## 工作区决策记录 2026-09-26 (34) - **3.20.0-fix17：三个真 bug 修复（流体误判 / 展开诊断 / 拖入命中测试）**

> 用户实测 3.20.0-fix16 后又给了截图与日志，据此定位并修掉三个**确定性**缺陷。界面本身按用户拍板的路线
> （**整窗移植 WildcardPatternforGTNH 的窗口 + GTNH-MUI**）在后续版本重做，本记录只含这三个修复。

### 一、流体幻影误判（导致加号推导 `no-inputs`）

- **现象**：用户日志 `推导未产生规则：handler=gregtech.nei.GTNEIDefaultHandler recipeIndex=0
  ingredientStacks=2 otherStacks=1 skippedFluid=2` —— 配方只有 **2 个物品原料**，却**两个都被判成流体**。
- **根因（javap 取证）**：GT 5.09.54.133 的 `gregtech.nei.GTNEIDefaultHandler$IFluidAlternativeStack` 接口
  被 `GTNEIDefaultHandler$FixedPositionedStack` 实现 —— 而后者是 GT NEI handler 用来装**所有**原料的类
  ⇒ 原来的 `positioned instanceof IFluidAlternativeStack` 对**每个**原料都为真。
- **修复**：改判 `positioned.item.getItem() instanceof gregtech.common.items.ItemFluidDisplay`
  （GT 用这个占位物品表示流体，jar 里同时存在 `FluidDisplayStackMode` 佐证）；判定异常时记 WARN 并**按物品处理**
  （宁可多给一条规则，也不要把整条配方变成"无输入"）。

### 二、展开失败 `reason=no-material-matched` 无法定性

- **现象**：用户样板有 3 条矿辞规则，展开却是 `produced=0 matched=0 reason=no-material-matched`。
- **修复**：展开失败时逐条打印规则的 `slot / 模式 / 匹配串 / 输出匹配 / 数量 / 排除项`，
  并区分两种完全不同的原因 —— "所有规则都没参与推导（无规则 / 空串 / 槽位越界 / 无通配符的精确匹配）"
  与 "规则跑了但材料交集为空"。

### 三、NEI 拖入恒 `hovered=null`

- **现象**：`NEI 拖入未消费（没有落在匹配框上）：hovered=null mouse=(104,101)`。
- **根因**：MUI2 的悬停状态在 `drawScreen` 期间计算，NEI 的拖放事件在帧外到达时取不到。
- **修复**：新增**坐标命中测试**兜底 —— 遍历候选控件，用 `IWidget.getArea()`（继承 `java.awt.Rectangle`，
  逐帧更新的绝对区域）判断落点；两条都失败时把鼠标坐标与所有候选区域一并记进日志，便于一次定位。

---

## 工作区决策记录 2026-09-26 (33) - **3.20.0-fix12 → 3.20.0-fix15：通配样板界面按用户设计稿重做（四页签）**

> 用户实测 3.20.0-fix11 后给出四条反馈（附截图与日志）：① 界面「完全不能用」——只画出标题/表头，9 行规则与后续内容全不见；
> ②「字的颜色太不清晰」；③ 按钮缺失（参考图底部有 全部预览/清空/修改所属模组/保存，每行 4 个按钮）；
> ④ 聊天栏每次打开都刷 3.20.0-fix10 的旧自测信息。并明确要求：**先给设计稿、敲定后再改代码**（已照做：线框稿 → 用户选定
> **四页签** / **模式用切换按钮** / **NEI 拖入与不消耗物品都要**）。

### 一、逐条根因与修复

1. **内容不渲染** — 根因：子 `Flow` **没有显式 size** ⇒ MUI2 按 0 高布局，只有写了尺寸的标题/提示/表头被画出来。
   修复：每个容器与控件都写 size；重做时把四页各自成 Flow 并逐页给尺寸，整块再放进固定尺寸的面板。
2. **字色不清** — 根因：在 MUI2 的**浅色面板**上用了 `§7`/`§b` 等深灰/青色码。修复：**删除全部 `§` 颜色码**，
   改用默认深色文字（与参考图「浅底深字」一致）。
3. **按钮缺失** — 修复：每行 `预/筛/x2/清`；底部 `全部预览/清空本页/重新载入/保存`；排除页 `加/清空/逐行删/手持加入`。
4. **聊天栏刷屏** — 根因：`ItemSmartWildcardPattern.onItemRightClick` 里还留着 M1 的「打印配置摘要 + 跑一次展开」。
   修复：整块删除（配置交给编辑器与 tooltip，诊断进日志）。
5. **MUI2 警告** `IGuiHolder.createScreen() should be overridden … or else it will crash` — 修复：两个物品都覆写
   `createScreen(data, panel)` 传入 `MyMod.MODID`。
6. **加号曾报 `no-inputs`** — 加诊断：推导失败时打印 handler 类名 / ingredientStacks / otherStacks / resultStack /
   skippedEmpty / skippedFluid；用户第二次实测已成功（`in=3 out=1 oreRules=3`）。

### 二、四页签实现方式（MUI2 无 TabWidget）

用「页签按钮 + 四个页面容器 + `setEnabledIf(页号谓词)`」：谓词逐帧求值 ⇒ 点页签即时切换；
**四个页面容器无条件构建**（只在启用状态上不同）⇒ 满足 MUI2「两端控件树必须一致」的要求。
（技能第 21 条同源：绝不能用 `!world.isRemote` 决定要不要建控件。）

### 三、NEI 拖入匹配框（本轮新增能力）

NEI 的官方扩展点就是 `codechicken.nei.api.INEIGuiHandler.handleDragNDrop(...)`（参考模组那套
`com.gtnewhorizons.modularui.IDragAndDropHandler` 也只是转发它）。实现：注册第二个 `INEIGuiHandler`，
用 `ModularScreen.isActive(modid, 面板名)` 判定是我们的界面，再用 `ModularGuiContext.getHovered()` 取鼠标下的控件：
拖到输入/输出匹配框 ⇒ 有矿辞就按 GT 权威前缀写成 `<前缀>*` 并切**矿辞模式**，无矿辞写显示名并切**名称模式**；
拖到不消耗物品的「加（拖入）」按钮 ⇒ 记入该列表；未命中则不消费事件（NEI 走默认）并记一条 INFO 说明原因。

### 四、规则级排除与真 bug 修复

- **规则级排除**：`Rule.excludes` 落 NBT 键 `Excludes`（老样板无此键 ⇒ 空列表、行为不变）；展开器对**每条规则**剔除命中项
  （排除串可对完整矿辞名或材料名匹配，都支持 `*`/`?`），**总排除优先**。
- **真 bug**：`reason=no-material-matched` —— **没有 `*`/`?` 的规则**被当成"前缀"去推材料 ⇒ 材料交集被推成空集 ⇒ 整张样板
  展开不出任何候选（用户实测 `in=3 oreRules=3` 但 `produced=0` 即此）。修复：这类规则按**精确匹配**保留、不参与材料推导，
  其槽位保持模板原样。
- **保存接线**：规则级排除与不消耗物品一并写回（否则是"能编辑却不保存"的静默失败）。

### 五、验证与待测

- 验证：每个版本 `BUILD SUCCESSFUL`（无管道取码 0）、各自出包并部署（3.20.0-fix12 `88b2ef5`、3.20.0-fix13 `fe22638`、3.20.0-fix14 `b1e2379`），
  部署后 `mods` 内恒为**一份** AE2-QoL jar 且与本地 SHA256 一致。
- **待用户实测**：四页签切换是否即时、行高是否够松、NEI 拖入是否真的落框、规则级排除是否让预览少一项、
  「手持加入 / 拖入」不消耗物品后展开是否正确。

---

## 工作区决策记录 2026-09-26 (32) - **3.20.0-fix11：智能通配样板界面重做（吞并两个参考模组并优化，进行中）**

> 产物 `build/libs/AE2-QoL-3.20.0-fix11.jar`。起因：用户实测 3.20.0-fix10 后给出明确差评 ——
> 「ui完全不行，而且貌似完全不可用」（只有几个按钮 + 大片空白 + 文字重叠，且**没有手动编辑能力**，
> 只能靠 NEI 加号推导）。方向改为**吞并 WildcardPatternforGTNH 与 AE2PatternGen 并优化**：
> 既要加号推导，也要两个模组那种可手写的编辑界面，再加上我们自己的东西（内置电路、非静默日志、展开上限）。

### 一、已确认的四项决策（用户拍板）

1. **规则模型 = 自动推导 + 可手改的 9 行编辑表**（每行「输入匹配 + 数量 → 输出匹配 + 数量」）；
2. **界面框架 = Cleanroom ModularUI 2 重做**（`com.cleanroommc.modularui`，编译基线 `libs/modularui2-2.3.88-1.7.10.jar`）；
3. **连 AE2PatternGen 的批量生成也吞并**（过滤器/排除规则/预览数量/生成样板），作为"要一堆具体样板"时的另一条路；
4. **材质 = 绿色**：原版编码样板形状 + 绿色染色（参考模组用紫色）。

### 二、当前已交付（本记录随进度更新）

- **版权合规**（详见 `docs/THIRD_PARTY_NOTES.md`）：审计确认**未复制任何参考模组代码**（9 个特征标识全未出现）；
  早前复制进仓库的 AE2 贴图（LGPL 素材）**已删除**，改为运行时按名引用 `appliedenergistics2:ItemEncodedPattern`；
  `LICENSE` 版权行由模板作者改为 `Copyright (c) 2026 wztwzt`（正文仍 MIT）；`docs/research/` 四份调研报告
  **移出仓库**到仓外私有目录并加入 `.gitignore`（含"历史仍在、发布需过滤"的提醒）。
- **规则模型扩展**：`Rule` 增加输出侧 `outMatcher/outOreDictMode/outAmount` 并落 NBT，展开器**优先采用规则里的输出前缀**
  （老样板无这些键 ⇒ 行为与从前一致）。
- **MUI2 编辑器首版**：物品实现 `IGuiHolder<PlayerInventoryGuiData>`，右键经 `PlayerInventoryGuiFactory.openFromMainHand`
  打开（带容器屏由 MUI2 的 `GuiContainerWrapper` 承担，**NEI 加号仍然可用**）。面板内容：
  **9 行规则表**（匹配串用 `ore:`/`name:` 前缀自解释模式；每行 清 / x2）、**内置电路 1~24**（空=继承，非法值保持原值并 WARN）、
  **总排除黑名单**（添加/清空）、**覆盖预览区**（构建期展开，列出候选名 + 逐行「排除」进黑名单）、**保存**
  （客户端解析 → 既有 C2S 包 → 服务端写 NBT；同时新增"MUI2 容器下写主手样板"这条分支）。
- **NEI 加号已重接到新界面**：在 MUI2 编辑器里按加号 = 按当前配方推导规则与模板并**立即写回**，配聊天栏与日志回执。

### 三、本版新增：批量样板生成器（已交付）

- **新物品「批量样板生成器」**（青色样板图标，配方 = 1 张 AE2 空白样板）：右键打开 MUI2 界面，填
  **配方设置**（RecipeMap id 或其片段，如 `rolling` → `gt.recipe.rolling`）+ **过滤器**（输入/输出黑名单、
  输入/输出矿辞、NC 不消耗物品；留空即不启用，支持 `*` 与 `?`，可匹配显示名与矿辞）+ **数量上限**，
  点「生成样板」后由**服务端**扫描该 RecipeMap 生成普通样板，产物进背包（放不下掉脚下），
  聊天栏与日志给出 `seen / produced / skippedFluid / filtered / truncated` 的**全量计数**。
- **代码来源与许可**：生成器核心改编自 **AE2PatternGen**（MIT）的 `GTRecipeSource` / `PatternEncoder` / 过滤器，
  改编文件的文件头保留了其版权与许可声明，并在 `docs/THIRD_PARTY_NOTES.md` 记录；我们**没有**搬它的
  缓存 / 冲突解决 / 虚拟存储 / 自建网络子系统，而是复用本仓库既有的写回与日志口径。

### 四、生成器功能面（与参考模组逐项对齐）

界面字段：**配方 Map** / 输入排除 / 输出排除 / 输入矿辞 / 输出矿辞 / **NC 物品** / **替换规则**（`源矿辞=目标矿辞`，
多条 `;` 分隔）/ **电压等级**（0=ULV…，用 `GTUtility.getTier(mEUt)` 换算）/ **数量上限**；
按钮：**「生成样板」**与**「预览数量」**（dry-run，只统计不产出）。
所有非法输入（上限空/非法/≤0、电压等级越界/非法、替换片段非法、目标矿辞无物品）都**按默认值或原样处理并记 WARN**。

**刻意省略并已写进指南**：参考模组的**构建缓存**与**冲突解决子系统** —— 本生成器按需、单次、有上限，
产物是自洽的普通样板，不存在其会话模型；若实测有需要再补。

### 五、与两个参考模组的差异（每一项都是有意为之，理由写明）

| 参考模组的功能 | 我们的处理 | 理由 |
|---|---|---|
| 规则级排除（每条规则独立黑白名单） | **并入全局黑名单 + 每行「筛」按钮** | 本编辑器每行都有「筛」，点一下即把该行那一整类排除，效果等价于"规则级"；参考模组的两级模型是它没有行内快捷方式时的补偿 |
| 预览页搜索 / 翻页 | **不做**（每次列前 6 条；完整计数在聊天栏与日志；每行「预」按钮还会把该行前 5 个候选打出来） | MUI2 面板是构建期生成的，搜索/翻页需要动态控件（另起一套屏或 ScrollWidget 改造整块布局）；当前"6 条 + 聊天栏 + 行内预"已能完成"看清再排除"的闭环，收益不抵改造风险 |
| 生成器的构建缓存 | **不做** | 本生成器按需、单次、有上限（默认 512），不需要跨会话缓存 |
| 生成器的冲突解决子系统 | **不做** | 我们产出的每张样板都是自洽的普通样板，不存在"同一条配方多张样板互相冲突"的会话模型 |
| 材质 | **绿色染色 + 运行时按名引用 AE2 贴图** | 用户指定绿色（参考模组是紫色）；按名引用而不是复制素材，避免再分发 LGPL 素材 |

---

## 工作区决策记录 2026-09-26 (31) - **3.20.0-fix10：智能通配样板（完整交付）**

> 产物 `build/libs/AE2-QoL-3.20.0-fix10.jar`。**本版已完整交付**：M1（数据模型 / 索引期展开器 / 物品 / AE2 接口接管 / 自测命令）、
> M1 剩余（**PH、GT、GTNL 三族样板仓接管**，全部零反射）、M2（可视化界面 + NEI 加号自动推导 + 服务端写回）、
> M3（内置电路写入机器虚拟电路槽 + 界面「电路」页）。
> 前置调研报告：`docs/research/wildcardpattern-forensics.md`、`docs/research/gt-pattern-buffer-hook.md`、
> `docs/research/ph-gtnl-hatch-hook.md`、`docs/research/nei-plus-hook.md`。
> **手势也已交付**：在 GT 样板仓 / PH 家族 / GTNL 超级总成的界面里 **Shift+中键**点样板槽 → 弹出电路选择屏
> （1~24 / 清除（继承） / 手持物品记为不消耗）→ C2S 写进该样板自己的 NBT。AE2 ME 接口的样板槽是 AE2 自己的
> `Slot`（非 MUI2 `ItemSlot`），该手势不触发，请用右键样板的「电路」页。

### 一、路线确认（读参考实现源码后修正了一次架构判断）

参考实现**不是**“一张样板动态匹配多类配方”，而是**在宿主建样板索引时把一条规则展开成 N 张各自合法的普通样板**
（逐候选 `template.copy()` + 改写原生 `in`/`out` NBT）⇒ AE2/机器永远只看到普通样板，这才是它能被所有总成接受的原因。
本模组沿用这条路（见 `SmartWildcardExpander` 类注释），并修正了参考实现的三处硬伤。

### 二、本批交付（M1）

| 文件 | 内容 |
|---|---|
| `wildcard/SmartWildcardState.java`（新） | 规则（槽位+矿辞/名称匹配串+数量）、**每张样板独立的黑白名单**、自带电路号、自带不消耗物品、**修订号**；模板仍留在原生 `in/out` ⇒ 未配置时它仍是一张合法样板（参考实现会删掉 in/out 导致原生解析失败） |
| `wildcard/SmartWildcardExpander.java`（新） | **材料配对展开**：从规则匹配的矿辞取材料名 → 输出前缀由模板输出矿辞名去掉模板材料名得到 → 逐材料实例化；对侧矿辞缺失则跳过并计数；同时写 `Count`/`Cnt`（参考实现踩过的坑）；展开后**剥掉规则子树**防止二次展开 |
| `wildcard/ItemSmartWildcardPattern.java`（新） | 继承 AE2 原版 `ItemEncodedPattern`（⇒ 所有总成天然接受）；tooltip 直出规则/黑名单/电路/上限；右键跑一次展开并回报计数（M1 自测入口） |
| `Config.smart_wildcard_expand_cap`（新配置） | 默认 **512**、可热加载、可在配置页与 `/ae2qof status` 改；**超限截断并打 WARN**（参考实现是无界展开，是明确卡服点） |
| `mixin/ae/MixinDualityInterface`（改） | `addToCraftingList` HEAD+cancel：ME 接口建索引时把通配样板展开成 N 张普通样板，优先级沿用原生 `slot - 36 * getPriority()`；解析不出候选/全部解码失败记 WARN 并取消，展开异常则放行原生并记 WARN（**无静默回退**） |
| `CommandAe2QoL`（改） | `/ae2qof wildcard [矿辞前缀]`：把手持样板写成一条矿素规则并立即展开回报（M2 的 NEI 流程复用同一写入路径） |

### 三、**尚未交付**（M1 之后的计划，已与用户确认）

> **进展（续）**：PH 族接管已完成并编译通过 —— `mixin/ph/MixinPatternDualInputHatchWildcard`
> 在 `PatternDualInputHatch.provideCrafting` 的 RETURN 补注册展开 details（复现 `isActive()` 守卫、
> 只读不改 PH 的缓存数组、空结果/截断都记日志）；因注入在 PH 基类上，**PH 总成 22069 / MK.II 22179 与
> 我们的 MK.III（32108）同时受益**。同时修正 `SmartWildcardExpander` 取矿辞前缀的实现：
> 原先“第一个大写字母”切分对 `dustSmallIron`/`plateDoubleIron`/`crushedPurifiedIron` 会得到错误材料名，
> 现改用 GT 权威 `OrePrefixes.detectPrefix(ItemStack)`（失败才回退并记 WARN）。
> 另发现根目录 `mixins.ae2_qof.json` 与 `src/main/resources/` 那份**已不一致**（历史事故遗留），已同步。
> **仍未交付**：GT 样板仓接管、GTNL 超级总成接管、M2 可视化界面与 NEI 加号推导、M3 每槽电路、M4 文档收口。

1. **M1 剩余**：GT 样板输入仓（`MTEHatchCraftingInputME.provideCrafting`/`pushPattern`/`onPatternChange` + `PatternSlot` 子类：GT 的 `patternDetails` 是 `final`，一槽一 details，必须子类化并重建 `patternDetailsPatternSlotMap`）；
2. **M2**：NEI **加号** → 自动推导规则（矿辞优先、无矿辞按 RecipeMap+电路兜底）→ 确认窗（可视化查看/当场排除）→ 写回样板；本仓已有 `MixinGuiOverlayButton`/`MixinGuiRecipe` 现成钩子；
3. **M3**：**每槽电路**（`Shift+中键`点样板槽 → 列表选择电路 1~32 与“其他不消耗物品”，优先级**样板自带 > 槽位 > 整机**；写入走 GT 官方 `GhostCircuitItemStackHandler.setCircuitConfig()`），覆盖 GT 仓 / PH 总成 / GTNL 超级总成 / ME 接口 / MK.III；
4. **M4**：文档（指南页中英）、README×2、版本收口、游戏内验收清单。

### 四、验证（M1 范围）

- 构建 `BUILD SUCCESSFUL`（无管道取码 `GRADLE_EXIT=0`）；`AE2-QoL-3.20.0-fix10.jar`；入包核对 `wildcard/` 下 7 个类均在；
- 编译期修正记录：① `readAmount` 返回 long 赋给 int 需显式收窄；② 同方法内局部变量 `result` 重名。
- **可测路径（M1）**：装 PH/GT 与 ME 接口 → 用样板终端编码一条“1 锭→1 板”模板 → 合成/取得「智能通配样板」→
  `/ae2qof wildcard ingot` → 聊天栏应回报 `produced=… matched=… skippedMissingCounterpart=…`；
  放进 ME 接口后下单任意材质的板，应能对应到具体配方。

---

## 工作区决策记录 2026-09-26 (30) - **3.20.0-fix9**：智能倍增单次推送上限改可配 + 修 3.20.0-fix8 诊断误报

> 产物 `build/libs/AE2-QoL-3.20.0-fix9.jar`（1192155 字节，SHA256 `8DB5EBBCD5C89CD6CB00F7FDCCCC175CD86B84F8C3508368C2402B9ADA842A57`）。
> 前置：3.20.0-fix8 已由用户实测确认（服务端日志出现「智能倍增开关 = true …（样板介质=true）」，倍增生效）。

### 一、用户反馈的定性（不是 bug）

用户实测："倍增有效果了，但不是一键直接全部发配——下单 100M，不开就 1 个 1 个发，开了大概几万几万地发"。

取证结论：**设计如此**。
- `MixinCraftingCPUCluster` 的功率钳制把单次推送**显式封顶 4096 轮**（源码注释原文：「单次推送封顶 4096 轮，
  剩余轮数下一 tick 继续推送」）。这是审计项 #51 的修复产物：AE2 `EnergyGridCache.simulateExtract`
  是"凑够即停"的遍历，一次索要上亿点电量会强制走遍全部储能设备（O(P)）。
- 审计项 #73（1T 级订单客户端被海量物品更新淹没）同样要求分批推送。
- "几万" = 4096 轮 × 样板每轮产出 ⇒ 与用户观察吻合。
⇒ 保留分批语义（每 tick 继续推送），把"单次上限"做成**配置项**，由服务器管理员按算力调。

### 二、改动

1. `Config` 新增热加载字段 **`smart_doubling_push_cap`**（默认 4096，范围 1..Integer.MAX_VALUE）：
   javadoc / 读 JSON / 写 JSON / `applySetting` 全通道接通；**写文件走重载**（6 参版本委托到 7 参版本），
   既有 5 处调用点签名不动 ⇒ 回归面最小。
2. `MixinCraftingCPUCluster`：功率钳制上界由硬编码 `4096` 改为 `Config.smartDoublingPushCap`
   （`max(1, …)` 兜底），注释同步更新。
3. 游戏内「Mods → AE2 QoL → Config」页新增该字段（含范围标签），`/ae2qof status` 一并输出；
   `joinStatus` 改为 varargs 以容纳第 4 个字段。
4. **修掉 3.20.0-fix8 的一条诊断误报**：`SmartDoublingTogglePacket` 在 `SET(false)` 时清除"期望开启"登记
   —— 否则用户手动关闭开关后，CPU 侧仍会在 5 分钟窗口内误报「服务端开关仍为 false」（实测出现过）。
5. 指南同步：两语言 `smart_doubling.md` 配置表补 `smart_doubling_push_cap` 并说明与 `max_rounds` 的关系及代价；
   两语言 `index.md` 配置表各加一行。

### 三、验证

- 构建 `BUILD SUCCESSFUL`（**无管道取退出码：GRADLE_EXIT=0**）；产物 `AE2-QoL-3.20.0-fix9.jar` 1192155 字节 / SHA256 `8DB5EBBC…`；
- 入包核对：`Config` / `GuiConfigScreen` / `CommandAe2QoL` / `SmartDoublingTogglePacket` 均在，包内版本 3.20.0-fix9；
- **待验收**：① 服务器 `settings.json` 出现 `smart_doubling_push_cap`；把它改成 16384 后热重载（改文件约 1 秒或 `/ae2qof reload`）；
  ② 同订单每批明显变大；③ 手动关闭开关后日志**不再**出现误报的「服务端开关仍为 false」。

---

## 工作区决策记录 2026-09-26 (29) - **3.20.0-fix8**：修「智能倍增在专用服务器上不生效」（开关写入被 MUI2 静默丢弃）

> 产物 `build/libs/AE2-QoL-3.20.0-fix8.jar`（1190908 字节，SHA256 `B5A4E7919195C82012A727EAD018D84EFC824DC1887EEEB1C1B28CE2453BC137`）。
> 用户报：智能倍增在**云上专用服务端**不生效——开关能勾住，但合成仍一次一轮；**同一个 3.20.0-fix7 jar 在单人下正常**。

### 一、阶段 0 收敛（只读侦察 + 逐轮提问）

| 事实 | 结论 |
|---|---|
| 服务端与该实例同版本 3.20.0-fix7；mods 与本地一致 | 排除"没装 / 版本不一致" |
| 服务端 `smart_doubling_max_rounds=0` | 排除"配置把轮数卡成 1" |
| 开关勾住、**关掉界面再打开仍然勾住** | 排除"没点中 / 控件没渲染"（但**不能**证明写到了服务端） |
| 其它功能（无限元件 / 强化 IO 端口 / MK.III 144 槽 / 指南页）在服务器上全正常 | 排除"整个 jar 在服务端没生效" |
| **单人 3.20.0-fix7 正常、只有专用服务端不行** | 环境相关，不是普通代码回归 |
| 现象 = 机器/输入仓材料**一次只进一轮**，无异常、无日志 | 指向"服务端看到的开关是 false" |

### 二、阶段 1 取证（先证伪，再定位）

1. `javap -v` 扫智能倍增链全部关键类：**没有任何 `net/minecraft/client/*`、`appeng/client/*` 引用**
   ⇒ **推翻**"服务端缺客户端类导致 NoClassDefFoundError 静默降级"。
2. `javap` 核对反射目标：`TaskProgress.value` / `consumeCraftSession`、`finalOutput` / `diagnostics` /
   `tasks` / `workableTasks` / `getServerTick`、`CraftingCpuDiagnostics.recordExpectedOutput(...)` **全部命中**，
   且 `CraftingCPUCluster` **无任何 `@SideOnly`** ⇒ **推翻**"反射失败静默降级"。
3. 找到真正的**结构性不对称**：
   - `mixins.ae2_qof.json` 里三处开关 mixin（`gt.MixinSuperCraftingInputHatchMEGui`（GTNL 21504/21505）、
     `gt.MixinMTEHatchCraftingInputMEGui`（GT）、`gt.MixinDualInputHatchUI`（PH））**都在 `client` 段**；
   - 它们用 `new BooleanSyncValue(getter, setter).allowC2S()` 写机器字段——这条写入**要求服务端存在同名同步处理器**；
   - MUI2 2.3.88 `PanelSyncManager.receiveWidgetUpdate`：`if (!syncHandlers.containsKey(mapKey)) { LOGGER.warn(...); return; }`；
     而更早的两条丢弃分支（`ModularNetworkSide.receivePacket` 的 `activeScreens` 查不到、
     `ModularSyncManager.receiveWidgetUpdate` 的 `psm == null` 且面板名在历史里）**都不写日志**
     ⇒ 与"服务端日志里找不到相关行"完全吻合；
   - 目标类本身**不是 client-only**（`javap -v`：GTNL `SuperCraftingInputHatchMEGui` 无 `@SideOnly`、
     `extends gregtech...MTEHatchBaseGui`、含 `buildUI` / `createBottomLeftCornerFlow`；GT 与 PH 的目标类同理）
     ⇒ 服务端**会**构建该面板，只是**没有**我们的注入。
   ⇒ 服务端机器 `ae2qol$smartDoubling` 恒 false ⇒ `isSmartDoublingEnabled()` false
   ⇒ `hasSmartDoublingTask` false ⇒ **静默走原版一次一轮**。
4. 单人为何正常：SP 是**同一个客户端 JVM**，`client` 段 mixin 照样变换了该类，
   集成服务端调用面板构建方法时跑的就是注入后版本。

### 三、修复（与 MUI2 面板机制解耦）

1. `network/SmartDoublingTogglePacket` 扩展为三模式：容器（旧，ME 接口）/ **坐标设置** / **坐标查询**；
   坐标模式在服务端 `scheduleServerTask` 内**按坐标重新定位 MTE**、校验 `ISmartDoublingMedium`、
   写入开关并 `markDirty()`，随后回读真值。
2. 新增 `network/SmartDoublingStatePacket`（S2C）：把服务端真值写进**客户端**机器对象，
   界面 getter 立刻显示权威值；打开界面时查询一次，重登后显示与服务端一致。
3. 三处客户端 mixin 去掉 `allowC2S()`，改为 setter 里发坐标包 + 创建控件时查询一次
   （顺带消掉服务端那条 `does not exist for panel` 的 WARN 噪声）。
4. **补诊断（不再静默）**：服务端应用开关记 INFO（机器类型/坐标/是否样板介质）、目标非法记 WARN；
   CPU 侧新增"玩家刚要求开启、但服务端看到的仍是 false"的 WARN
   （15 秒限频 + 5 分钟期望窗口 ⇒ 正常运行零噪声）。这正是以前完全查不出的那类故障。
5. **未改动**：CPU 推送/记账逻辑、NBT 键名、单人行为、ME 接口的容器路径（那条本来就能在服务端工作）。

### 四、验证

- 构建 `BUILD SUCCESSFUL`（**无管道取退出码：GRADLE_EXIT=0**）；
- 产物 `AE2-QoL-3.20.0-fix8.jar` 1190908 字节 / SHA256 `B5A4E791…`；
- 入包核对：`SmartDoublingTogglePacket`（+`$Handler`）、`SmartDoublingStatePacket`（+`$Handler`）、
  四个 mixin、`ModNetwork` 均在；
- **待游戏内验收（服务器）**：① 服务端日志出现「智能倍增开关 = true @ <机器> d<dim> [x,y,z]」；
  ② 重启服务端后开关仍勾住；③ 下单后机器/输入仓**一次进 N 轮材料**；④ 单人行为不变（回归自测）。

---

## 工作区决策记录 2026-09-26 (28) - **3.20.0-fix7**：修行内名称空白 + 发信器数量改不动（两个根因都读源码/字节码取证）

> 产物 `build/libs/AE2-QoL-3.20.0-fix7.jar`（1183439 字节，SHA256 `09BDD665A4E100D49E64A17409B555D4054B57A69B8713FBBF53B4AEBA674517`）。
> 用户报（截图证据：行内只剩「未知 · 1.0G」这类右半边，名称整列空白）：① 看不到物品/流体名称；② 点行后发信器数量改不动。

### 一、取证过程（先证伪传输层，再落到渲染层——不靠猜）

1. **先怀疑字符串没同步过去**，于是用 `javap -c` 反编译**自己刚构建的** `StockMonitorTerminalGui$EmitterRow`：
   `write`/`read` 里 `cpw.mods.fml.common.network.ByteBufUtils.writeUTF8String/readUTF8String` 成对出现、
   顺序一致、与构造器字段顺序一致 ⇒ **传输层无罪**（3.20.0-fix4 能显示名称也印证这点）。
2. 读 MUI2 2.3.88 源码 `widgets/ButtonWidget.java` → `ButtonWidget extends SingleChildWidget`；
   再读 `SingleChildWidget.child()`：
   ```java
   if (this.child != null) { this.child.dispose(); }   // 旧子控件被 dispose
   this.child = child;                                  // 只保留最后一个
   ```
   **根因①**：我给按钮加了"名称 + 数值"两个子 `TextWidget` ⇒ **名称被直接扔掉** ⇒ 名称列空白。
3. **根因②**：装进按钮里的文本会**吞掉点击**（本仓 PH 的 `NonInteractiveText` 就是为这个坑而写）
   ⇒ "点行打开编辑子面板"失效 ⇒ 选中目标为 null ⇒ 子面板里的数量自然改不动（与用户描述完全一致）。
4. **根因③（"未知"）**：`javap appeng.api.config.LevelType` 显示常量是 **`ITEM_LEVEL` / `ENERGY_LEVEL`**
   （该 AE2 线根本没有 `ITEM`/`FLUID`/`ENERGY`）⇒ 3.20.0-fix5 的 `typeLabel` 用等值比较必然落到 unknown 分支。
   （也解释了 3.20.0-fix4 为何看着正常：那时显示的是 `typeName.substring(0,1)` 取的 "I"。）

### 二、修复

1. 行结构改为：左「名称按钮」+ 右「数值按钮」（两者都可点开编辑，各自一个 `InteractionSyncHandler`
   ——同一 handler 实例绑两个控件的行为未经验证，不冒险）+【高亮】【传送】；
   文字一律走 **`overlay(IKey)`**：这是 3.20.0-fix4 实测能渲染文字的路径，且 overlay **不参与点击命中**，
   一并解决根因①②。
2. `typeLabel` 改为**前缀匹配**（`ITEM*`/`FLUID*`/`ENERGY*`），兼容不同 AE2 版本的常量命名。
3. 未触碰其它文件（覆盖板 GUI、动作包、高亮渲染器等均不变）。

### 三、验证

- 构建 `BUILD SUCCESSFUL`（无管道取码 `GRADLE_EXIT=0`）；产物 `AE2-QoL-3.20.0-fix7.jar` 1183439 字节 / SHA256 `09BDD665…`；
- **待游戏内验收**：① 每行左侧能看到物品/流体名称；② 类型显示中文（物品/能量）而非"未知"；
  ③ 点行能打开编辑子面板且**数量可改、立即生效**；④ 高亮/传送按钮仍可用。

---

## 工作区决策记录 2026-09-26 (27) - **3.20.0-fix6**：覆盖板列表改为「只看本终端所连网络」

> 产物 `build/libs/AE2-QoL-3.20.0-fix6.jar`（1183287 字节，SHA256 `74BBBA2A6F591850FA5B99A8E8B28FFC3B4E91E59D574C1C7BB15F27CDA22058`）。
> 用户拍板：把覆盖板列表改成只看本终端所连网络（记录 (26) 第五节遗留的待决策项）。

### 一、改动（`terminal/StockMonitorTerminalGui`）

1. 覆盖板列表由 `CoverRegistry.getAll()`（全服）改为 `CoverRegistry.getByNetwork(terminal.getNetworkId())`
   —— 这正是该方法注释一直写着的设计意图（"统计终端只显示同网络的覆盖板"），
   此前 GUI 用 `getAll()` 属于**实现与注释不一致**，本次对齐。
   - **终端未绑定网络（邻接直连，`networkId` 为空）时 `getByNetwork("")` 仍返回全部**（该方法既有语义），
     此路径行为不变；
   - 只有"终端已绑网络"时才会隐藏"绑到别的网络"或"未绑定的邻接覆盖板"。
2. 新增 `IntSyncValue`（`sm_terminal_covers_hidden`）把**被过滤掉的数量**同步给客户端：
   列表为空时显示「本终端所连网络下没有覆盖板（另有 N 个属于其他网络，已隐藏）」，
   而不是留一片空白——否则"覆盖板怎么不见了"会变成无法定性的现象（本项目一贯原则）。
3. 扫描逻辑从 `collectCoverRows` 收拢进新的 `CoverScan` 内部类（行列表与隐藏计数共用**一次**扫描，
   维持 20 tick 节流，避免 getter 每 tick 遍历注册表）。发信器侧仍用 `RowCache`。

### 二、验证

- 构建 `BUILD SUCCESSFUL`（无管道取码 `GRADLE_EXIT=0`）；
- 产物 `AE2-QoL-3.20.0-fix6.jar` 1183287 字节 / SHA256 `74BBBA2A…`；
- **待游戏内验收**：① 已绑网络的终端里只看到本网络的覆盖板；② 若全被过滤掉，空列表显示带数字的说明；
  ③ 邻接直连（未绑定）的终端仍能看到全部覆盖板（老行为不回归）。

---

## 工作区决策记录 2026-09-26 (26) - **3.20.0-fix5**：库存统计终端 —— 高亮 / 传送 + 行内 UI + 汉化

> 产物 `build/libs/AE2-QoL-3.20.0-fix5.jar`（1180817 字节，SHA256 `5590DCC0A19ADF333DA4CAAA46C22D44B9108825A7DC7328664419EC88ADCD9B`）。
> 前置：3.20.0-fix3 已修复"只有两行标题 / 读不到库存"（记录 25），用户截图确认列表与连接均正常。

### 一、需求（用户逐项确认）

| 项 | 决定 |
|---|---|
| 高亮 | 目标**方块级**发光框，持续 **10 秒**；目标在别的维度时不做无意义高亮，改给提示 |
| 传送 | 落点 = 目标**旁/上的可站立格**；**支持跨维度** |
| 鉴权 | 沿用自适应电网终端那套：**会话**（必须正打开该终端 GUI）+ 权限 |
| 行内 | 每行**两个独立小按钮**【高亮】【传送】 |
| UI | 名称左对齐 / 数值右对齐；类型与模式显示**中文**；悬停 tooltip（完整名称 + 坐标/维度）；标题配色微调 |
| 汉化 | 物品名、行内缩写（I/F/E、ABO/BEL）、硬编码英文（Close、Type:、(unset)、Emitter） |

### 二、实现（全部复用既有范式，不发明新机制）

| 项 | 复用什么 | 说明 |
|---|---|---|
| 高亮 | `WirelessHighlightPacket`（`{dim,x,y,z,colorType}`）+ `WirelessHighlightRenderer` + `HatchActionPacket.scheduleClear` | 200 tick = 10 秒自动清除；颜色索引复用渲染器自带调色板（覆盖板=蓝、发信器=紫） |
| 传送 | `HatchActionPacket.handleTeleport` 那份**匿名 `Teleporter`**（覆写 `placeInPortal` 直接落坐标，`placeInExistingPortal`/`makePortal` 短路） | 绕开 `new Teleporter(world)` 去找/建下界门的老 bug（记录 3.18.1-fix11） |
| 鉴权 | 自适应终端的 **P1-011 会话**思路 + 本终端已有的 AE **BUILD** 权限 | 会话集合放在终端本体（`registerActiveViewer`/`isActiveViewer`），GUI 打开时登记（仅服务端） |
| 行内按钮 | 自适应终端用 `.onMousePressed(...)`（**客户端**回调）发 C2S 包 | 明确不用 `keyBindSneak.getIsKeyPressed()` 判 Shift——GUI 打开时它恒 false（fix11 老坑） |
| 列表行 | 3.20.0-fix3 已有的 `GenericListSyncHandler` + `DynamicSyncedWidget` | 行快照（发信器）新增"宿主方块坐标"字段，供动作按钮使用 |

**新增文件**：`network/StockMonitorActionPacket.java`（C2S 高亮/传送请求 + 服务端解析 / 鉴权 / 执行）。
**改动**：`terminal/StockMonitorTerminal.java`（覆写 `getLocalName()`、会话集合、把 `resolveGrid()`/`hasBuildPermission()`
从 GUI 下移到终端本体、`onPostTick` 推进高亮清除队列）、`terminal/StockMonitorTerminalGui.java`（行布局 / 中文标签 /
tooltip / 动作按钮 / 覆盖板未加载提示 / 未选中时不再提前 return）、`network/ModNetwork.java`（注册新包）、
中英 lang（新增 26 个键）。
**未触碰**：覆盖板自身 GUI 与逻辑、`HatchActionPacket`/`WirelessHighlightPacket`/渲染器（只调用不改）、
Nexus 集成、AE2/GT 本体。

### 三、安全设计（为什么这么做）

1. 客户端**只发坐标**、不做任何判定；服务端在 tick 线程里依序校验：
   `player.openContainer != null` → 定位终端 → `isActiveViewer(UUID)` → `hasBuildPermission(player)`
   → `blockExists` → **目标真实性**（覆盖板必须真贴在该方块某面；发信器要求该方块是 `IGridHost`）→ 才执行。
2. 跨维度高亮在服务端就被拦成"提示"（渲染器 `if (dim != currentDim) continue;` 本来也画不出来），
   避免发一个永远不可见的包。
3. 传送落点先做 `isStandable` 检查（脚/头两格空气 + 脚下实心），找不到就拒绝并提示，不硬塞坐标。

### 四、验证

- 构建 `BUILD SUCCESSFUL`（**无管道取退出码：GRADLE_EXIT=0**）；
- 产物 `AE2-QoL-3.20.0-fix5.jar` 1180817 字节 / SHA256 `5590DCC0…`；
- 入包核对：`network/StockMonitorActionPacket`（+`$Handler`/`$Handler$1`）、
  `terminal/StockMonitorTerminalGui`（+`$EmitterRow`/`$CoverRow`/`$RowList`/`$RowCache`）均在；
- 编译期修正记录：`ThresholdMode` 的枚举常量是 `BELOW_THRESHOLD_RUN`/`ABOVE_THRESHOLD_RUN`
  （我最初按 `BELOW`/`ABOVE` 猜，编译立刻报错并已修正——再次印证"每改必编译"）。
- **待游戏内验收**：① 物品名为中文；② 行内左对齐 + 中文类型/模式 + 悬停 tooltip；
  ③ 点【高亮】出现发光框、10 秒后消失（同维度）；④ 点【传送】落到目标旁安全点（同维度与跨维度各一次）；
  ⑤ 无权限 / 会话失效时给出提示。

### 五、仍未决策（不擅自扩大范围）

覆盖板列表目前仍列出**全服所有**覆盖板（`CoverRegistry.getAll()`，一直如此）；而
`CoverRegistry.getByNetwork()` 的注释写着"统计终端只显示同网络的覆盖板"——也就是说**显示范围与注释不一致**。
本次**没有**改显示范围（怕你在意"覆盖板突然消失"），但高亮/传送已加会话 + BUILD 双重门禁。
是否改成"只看本终端所连网络的覆盖板"需要你拍板。

---

## 工作区决策记录 2026-09-26 (25) - **3.20.0-fix3**：修库存统计终端（32107）GUI 只有两行标题 / 读不到库存

> 产物 `build/libs/AE2-QoL-3.20.0-fix3.jar`（1167679 字节，SHA256 `85BB3AE7AABCF5A94B49BC5EDF4D8D2846AAA2F39325653314A4E1986F757A58`）。
> 用户报：「打开无法连接 AE、没有 nex 那个模组的连接 UI、连不上 AE、无法实时修改，没实现之前的设计预期」。

### 一、问题定性（阶段 0：只读侦察 + 逐轮提问，未读源码）

- 出问题的**只有库存统计终端（32107）**；**覆盖板自身 GUI 是好的**（用户确认阈值/模式能改能存）；
- 终端**自始至终不能用**（不是回归）：打开后只有两行区块标题，没有列表/连接入口/数值框，读不到库存；
- Nexus 1.0.2 已安装且**自身可用**；`libs/` 编译依赖与实例 jar **SHA256 逐字节一致**；
  `WirelessSelectionPanel.build(String, WirelessBindableEndpoint, EntityPlayer, PanelSyncManager, boolean)`
  签名与设计文档一致；日志有 `[StockMonitor] AE Wireless Nexus integration loaded successfully`，
  且**全程无异常**（典型"静默不工作"）；
- 设计预期（自 fix38/fix5 文档还原，用户确认）：邻接直连 **或** Nexus 原生面板无线绑定 → 两个列表 →
  点行实时改阈值。

### 二、根因（两条，第二条是隐藏的）

**根因 1：控件建在 `if (isServer)` 之后——而 MUI2 面板双端各构建一次、渲染的是客户端那棵树。**

| 旧代码位置 | 代码 | 后果 |
|---|---|---|
| `StockMonitorTerminalGui:87` | `boolean isServer = !player.worldObj.isRemote;` | 客户端恒为 false |
| 同文件 115 / 143 / 153 | `if (isServer) { 连接状态+连接按钮 / 发信器列表 / 覆盖板列表 }` | 客户端**一个都不建**，只剩标题与两个区块标题 |

⇒ 与用户现象（"就两行字、没有数框"）**逐字对应**；"连不上 AE"是因为**连接按钮在客户端根本不存在**，
所以 Nexus 原生面板永远没有入口。

**根因 2：发信器枚举用错了 AE2 API。**
`IMachineSet extends IReadOnlyCollection<IGridNode>`（已用**实例** `appliedenergistics2-rv3-beta-1050-GTNH.jar`
`javap` 核对）：`Grid.getMachines(Class)` 枚举出来的是**节点**；旧代码
`for (Object machine : grid.getMachines(PartLevelEmitter.class)) if (machine instanceof PartLevelEmitter)`
**永远匹配不到** ⇒ 即使修好根因 1，发信器列表仍然是空的。必须走 `node.getMachine()`。

**附带（实现中静态自查发现，发布前即修）**：`RowCache` 用 `Long.MIN_VALUE` 当"未初始化"哨兵时，
`now - Long.MIN_VALUE` 会**溢出成负数**，首次调用被判为"未到刷新间隔"而永远返回空列表。

### 三、修复（3.20.0-fix3）

改造集中在 `terminal/StockMonitorTerminalGui.java`（重写）+ 新增 `terminal/StockMonitorTerminalNetworkPanel.java`，
**只用两套已验证范式，不发明新机制**：

| 范式 | 出处 | 用途 |
|---|---|---|
| 静态结构双端一致 + `*SyncValue` 承载实时数据 | 本模组**覆盖板 GUI**（用户确认可用） | 连接状态、阈值/模式的双向同步 |
| `GenericListSyncHandler`（服务端 getter → S2C 快照）+ `DynamicSyncedWidget` + `ListWidget` + 每行 `getOrCreateSyncHandler` | **Nexus 自己的 `WirelessSelectionPanel`** | 变长列表跨端渲染 + 行点击回传服务端 |

1. 删除 `isServer` 与三处 gate，**双端构建同一棵树**；
2. 行数据改为**不可变快照**（`EmitterRow` / `CoverRow`，带值语义 `equals/hashCode`——否则
   `detectAndSendChanges` 每 tick 都判定"变了"而持续发包），各挂一个 `GenericListSyncHandler`；
   服务端行另持一个**不参与序列化**的引用（`PartLevelEmitter` / `CoverEntry`）供点击回调使用；
3. 两个列表改为**可滚动 `ListWidget`**，**取消"只显示 5 行"上限**（用户确认要列出全部）；
4. 行点击经 `getOrCreateSyncHandler("sm_terminal_emitter_row_i" / "..._cover_row_i")` 回服务端执行
   （客户端第 i 行 == 服务端第 i 行：客户端列表即服务端快照；两侧都按确定规则排序，保证行序稳定）；
5. 编辑子面板不再读服务端静态表、不再"未选中就提前 return"；显示值走
   `StringSyncValue/LongSyncValue/IntSyncValue` 的服务端 getter，写入在服务端 setter 里做 BUILD 权限校验后落盘
   （P1-015 语义不变）；
6. 连接按钮无条件构建；Nexus 不可用时**回退到自定义选择面板**（与覆盖板同策略）——新增
   `StockMonitorTerminalNetworkPanel`，刻意**不去改那份用户已确认可用的覆盖板面板的签名**，守住"本次不触碰覆盖板"的边界；
7. 覆盖板注册表的 `refreshOnlineStatus()` 移入服务端 getter，并按 20 tick 节流重算
   （getter 每 tick 都被调用；节流避免每 tick 遍历注册表与读 AE 配置）。

**未改动**：`StockMonitorCoverGui`、`StockMonitorCover*`、`WirelessAeConnector`、
`StockMonitorTerminalWirelessEndpoint`、Nexus 本体、AE2。终端 NBT 字段与覆盖板注册表格式**均未变**（老存档兼容）。

### 四、验证

- 构建 `BUILD SUCCESSFUL`（**无管道取退出码：GRADLE_EXIT=0**）；
- 产物 `AE2-QoL-3.20.0-fix3.jar` 1167679 字节 / SHA256 `85BB3AE7…`；
- 入包核对：`terminal/StockMonitorTerminalGui`（含 `$RowList`/`$RowCache`/`$EmitterRow`/`$CoverRow`）、
  `terminal/StockMonitorTerminalNetworkPanel`（含 `$NetworkEntry`）均在；
- **待游戏内验收**：① 打开终端能看到连接状态 + 连接按钮 + 两个可滚动列表；
  ② 点「连接 AE」弹出 **Nexus 原生面板**并可成功绑定；③ 点某行改阈值**立即生效**；④ 全程无异常。

### 五、教训（已写入 skill 第 21/22 条）

21. **MUI2 的 `buildUI` 双端各构建一次，渲染的是客户端那棵树**：控件结构必须双侧一致，
    服务端专有数据一律经 SyncValue/同步包下发；**绝不能用 `!worldObj.isRemote` 决定"要不要建控件"**。
22. **AE2 `Grid.getMachines(Class)` 返回的是 `IGridNode` 集合**（`IMachineSet extends IReadOnlyCollection<IGridNode>`），
    机器要 `node.getMachine()` 取；且它是**精确类名**查表，传父类会漏掉子类。

### 六、3.20.0-fix4：给列表收集补"首次失败 WARN"（不改行为，只为让下一轮必然可定性）

3.20.0-fix3 的两个列表收集器沿用旧的 `catch (Throwable ignored)` —— 一旦枚举抛异常，
"列表为空"会与"确实没有发信器/覆盖板"**完全无法区分**（正是 skill 第 6 条反对的静默兜底）。
3.20.0-fix4 只在**首次**失败时各记一条 `[StockMonitor] …列表枚举失败` WARN（同步去重，不会刷屏），
行为、NBT 与网络格式完全不变。

- 产物 `build/libs/AE2-QoL-3.20.0-fix4.jar`；构建 `BUILD SUCCESSFUL`（无管道取码 `GRADLE_EXIT=0`）。
- 自检记录：改这段时**误删了 `buildEmitterList` 的方法签名**，编译立刻报错并已定位修好
  —— 这正是"每改必编译、不靠肉眼"的价值。
- 部署：3.20.0-fix3 与 3.20.0-fix4 都已按规范换入测试实例（旧件只移不删，mods 内始终仅一份）。

---

## 工作区决策记录 2026-09-26 (24) - **3.20.0-fix2**：修 GuideNH 指南页的图标/物品 ID 写错（5 个页面 · 中英各一份）

> 产物 `build/libs/AE2-QoL-3.20.0-fix2.jar`（1152731 字节，SHA256 `3B7189EF06F1B249E2D0B0E10E9FE6570AEA59EFAA0AE1B0C7EBC5C12D8D69F5`）。
> **纯资源修正，无 Java 代码改动**。

### 一、现象与根因

启动日志反复出现 4 条 ERROR（每个页面一条）：

```
[GuideNH] [NavigationUtil] Couldn't find icon item ae2_qof:universal_maintenance_hatch for page ae2_qof:universal_maintenance_hatch.md
[GuideNH] [NavigationUtil] Couldn't find icon item ae2_qof:adaptive_terminal          for page ae2_qof:adaptive_grid.md
[GuideNH] [NavigationUtil] Couldn't find icon item ae2_qof:wireless_input_hatch      for page ae2_qof:wireless_eu_grid.md
[GuideNH] [NavigationUtil] Couldn't find icon item ae2_qof:stock_monitor_terminal    for page ae2_qof:stock_monitor_terminal.md
```

根因：`navigation.icon` / `item_ids` 里写的是**凭想象拼出来的名字**，不是真实注册名。
GuideNH 的解析链已核实：
`Frontmatter.parseIconEntryString` → `IdUtils.parseItemRef`（按前两个冒号切成 `modid:name:meta`，
第三个字段是 meta，可再接 `:{SNBT}`）→ `NavigationUtil.resolveItemStack`（`Item.itemRegistry.getObject(itemId)`，
取不到就记 ERROR）。

**本模组这些机器是 GT 机器**：注册名是 `gregtech:gt.blockmachines` + **meta（= MTE ID）**，
根本不存在 `ae2_qof:<机器名>` 这样的物品 ⇒ 必然查不到。

### 二、修正内容（5 页 × 中英 = 10 个文件）

| 页面 | 原（错） | 现（真实注册名） |
|---|---|---|
| universal_maintenance_hatch | `ae2_qof:universal_maintenance_hatch` | `gregtech:gt.blockmachines:32000` |
| adaptive_grid | `ae2_qof:adaptive_terminal` / `adaptive_input_hatch` / `adaptive_laser_source_hatch` / `adaptive_dynamo_hatch` / `adaptive_laser_target_hatch` | `gregtech:gt.blockmachines:32106` / `:32102` / `:32103` / `:32104` / `:32105`（`ae2_qof:network_data_stick` 本来就对，保留） |
| wireless_eu_grid | `ae2_qof:wireless_input_hatch` / `wireless_output_hatch` | `gregtech:gt.blockmachines:32111` / `:32110` |
| stock_monitor_terminal | `ae2_qof:stock_monitor_terminal` | `gregtech:gt.blockmachines:32107`（并补上真实物品 `ae2_qof:stock_monitor_cover`） |
| knife | `appliedenergistics2:certus_quartz_cutting_knife` / `nether_quartz_cutting_knife` | `appliedenergistics2:item.ToolCertusQuartzCuttingKnife` / `appliedenergistics2:item.ToolNetherQuartzCuttingKnife` |

第 5 页（knife）**不在那 4 条报错里**（它没写 `icon:`，而 `item_ids` 解析失败是**不记日志**的），
是按同一类问题主动审计出来的，依据是 AE2 的注册名规则：
`ItemFeatureHandler.register()` 里 `GameRegistry.registerItem(item, "item." + name)`，
而刀的 name 来自 `FeatureNameExtractor("ToolQuartzCuttingKnife", "CertusQuartzTools")`
→ 把类名里的 `Quartz` 替换成 `CertusQuartz` ⇒ `item.ToolCertusQuartzCuttingKnife`（下界石英同理）。

### 三、全量审计（不做"只修报错那几页"）

把 16 个页面 × 2 语言声明的**所有** `icon` / `item_ids` 与本模组真实注册名逐一对照：

- **GT 机器 9 个**：32000 / 32102–32107 / 32110 / 32111 全部改为 `gregtech:gt.blockmachines:<id>`；
- **本模组真实物品**：`ex_io_port`、`quest_detector`、`merged_terminal`、`merged_terminal_part`、
  `wireless_merged_terminal`、`wireless_transceiver`、`wireless_connect`、`infinity_water_lava_cell`、
  `network_data_stick`、`stock_monitor_cover` —— 与 `GameRegistry.registerItem/registerBlock` 的实参一一一致；
- `aeinfinitycell:infinity_storage_cell` 的域经核实是 `aeinfinitycell`（该 mod 有自己的 `@Mod`，
  日志模组表 `aeinfinitycell(...)` 可见）；
- 审计后包内**已不存在**任何旧错误 ID（解包 grep 验证，见下）。

### 四、验证

- 构建 `BUILD SUCCESSFUL`（exit 0，无管道取码）；产物 `AE2-QoL-3.20.0-fix2.jar` 1152731 字节 / SHA256 `3B7189EF…`；
- 解包到临时目录核对：包内 md **已无旧 ID**，新 ID 齐全（`gregtech:gt.blockmachines:*` 与 AE2 刀名）；
- **待游戏内确认**：启动日志里那 4 条 `Couldn't find icon item` 应消失，指南页图标显示为对应机器贴图。

### 五、教训（已写入 skill 第 20 条）

GuideNH 页面的 `icon:` / `item_ids:` **只能写真实注册名**：`modid:name`，
GT 机器写 `gregtech:gt.blockmachines:<MTE ID>`（需要时再接 `:{SNBT}` 覆盖 NBT）。
凭"看起来合理"的名字拼（尤其把**机器内部名**当成物品名）不会报任何编译错，
只会静默丢掉图标与物品关联；而且**只有 `icon:` 会记 ERROR，`item_ids` 写错完全静默** ——
所以改这类页面后必须做**全量对照审计**，不能只看日志里报错的那几页。

---

## 工作区决策记录 2026-09-26 (23) - **3.20.0-fix1**：修 modid 守卫写错导致 MK.III 完全静默（用户报「没找到这个物品」）

> 产物 `build/libs/AE2-QoL-3.20.0-fix1.jar`（1152678 字节，SHA256 `D0F0017755C22154604A09581ABA403931E374D8D30DECB91005D9C21CECCFEC`）。
> 3.20.0 功能内容正确但**物品实际从未注册**；本版是修正版，功能与 3.20.0 相同。

### 一、现象与证据链（全部来自实例日志，不猜）

| # | 证据 | 结论 |
|---|---|---|
| 1 | `fml-client-latest.log:16238` → `ae2_qof(AE2 QoL:3.20.0)` | 3.20.0 **确实被加载**了 |
| 2 | `:37656` → `[AE2QoL] GuideNH guide registered`（17:43:40） | 本模组的 `CommonProxy.init` **确实跑过**（不是没进初始化） |
| 3 | 全日志搜不到 `[AE2QoL] PH 编程样板输入总成 MK.III 已注册`，**也搜不到 `注册失败`** | 卡在 `PhIntegration.register()` 的**第一句守卫**：既没注册、也没抛异常 |
| 4 | `:37933` → `[mixin/programmablehatches]: Mixing ph.MixinPatternDualInputHatchAccess from mixins.ae2_qof.json into reobf.proghatches.gt.metatileentity.PatternDualInputHatch` | **accessor mixin 应用成功**，且全日志无任何 mixin 失败 ⇒ 排除 mixin |
| 5 | PH jar 内 `mcmod.info`（`"modid": "programmablehatches"`）+ PH 源码 `MyMod.MODID = "programmablehatches"` + 日志 `:16263` → `programmablehatches(ProgrammableHatches:0.2.0p24)` | 真实 modid 是 **`programmablehatches`**；我写的 `proghatches` 是它的**包名前缀**（`reobf.proghatches.*`，连 coremod 类名都是 `reobf.proghatches.main.asm.FMLPlugin`） |

### 二、根因

`PhIntegration.register()` 用 `Loader.isModLoaded("proghatches")` 做守卫 ⇒ **恒为 false** ⇒ 直接 `return`。
后果：物品不注册、不进 NEI 与创造页，而且**一条日志都不打**——用户看到的只有「找不到这个物品」。

### 三、修复（3.20.0-fix1）

1. `PH_MODID = "programmablehatches"`（取对方 `@Mod(modid = MyMod.MODID)` 的真实值）；
2. 守卫升级为**两道判据**：modid 命中 **且** `Class.forName("reobf.proghatches.gt.metatileentity.PatternDualInputHatch", false, ...)`
   能解析——真正决定「功能能不能跑」的是**类是否存在**，这样即使对方 modid 变更也不会误判；
3. 「跳过」分支补 `INFO` 日志：此后「未装 PH」「守卫判错」「注册失败」三种情况在日志里**可区分**；
4. `CommonProxy` 中对应注释同步更正（原注释里也写着错的 modid）。

### 四、教训（已写入 skill 第 18 条）

- **可选依赖判定只能取对方 `@Mod` / `mcmod.info` 里的 modid**，不能从包名、coremod 类名或 jar 文件名猜。
  本例最坑之处是「包名前缀恰好看起来像 modid」，而且全程无报错。
- **守卫的「跳过」分支也必须留日志**：否则「没装依赖」「守卫判错」「注册失败」在日志里无法区分。
- **部署后先看我们自己主动打的那行日志**：本次起无论走哪条分支都会有一行，可直接定性。

### 五、验证

- 构建 `BUILD SUCCESSFUL`（exit 0，无管道取码）；
- 字节码核对 `PhIntegration`：常量池同时含 `programmablehatches` 与 `reobf.proghatches.gt.metatileentity.PatternDualInputHatch`，
  `ae2qol$programmableHatchesPresent()` 依次调用 `Loader.isModLoaded` 与 `Class.forName`；
- 部署：有缺陷的 `【私货】AE2-QoL-3.20.0.jar` 改名 `【私货】AE2-QoL-3.20.0-modid-bug.jar` **移入备份（只移不删）**，
  新 jar `【私货】AE2-QoL-3.20.0-fix1.jar` 已就位，SHA256 与本地一致，mods 内仅 1 份。

### 六、实测结果（用户实机 · 2026-09-26）

**✅ 通过**：用户复测结论「**样板确实扩充了没问题**」。

日志证据（实例 `fml-client-latest.log`，修正版启动）：

| 行号 | 日志 | 说明 |
|---|---|---|
| 16238 | `ae2_qof(AE2 QoL:3.20.0-fix1)` | 修正版已加载 |
| 37664 | `[mixin/ae2_qof]: Mixing ph.MixinPatternDualInputHatchAccess ... into reobf.proghatches.gt.metatileentity.PatternDualInputHatch` | accessor mixin 应用成功 |
| **37679** | **`[AE2QoL] PH 编程样板输入总成 MK.III 已注册：id=32108，样板槽=144（16 行 × 9 列）`** | **注册成功**——正是修复前完全缺失的那一行 |
| 96133 | `成功将 ... [编程样板输入总成 MK.III] ... 给予 ...` | 物品存在，且**中文显示名生效**（GT `getLocalNameKey()` → `gt.blockmachines.<mName>.name` ✓） |

全日志**没有**任何 `MTEPatternCraftingBufferMKIII` / `PhIntegration` / `PatternWindowWidgets` 的异常或堆栈；
仅有的 `[GuideNH] Couldn't find icon item ae2_qof:...` 是既有问题，与本次无关。

**未逐项复测（如需可补测）**：记录 (22) 清单里的第 4 项「第 100 格倍率存读」、第 7 项「上传/撤回写到第 100 格」、
第 8 项「>36 种样板的订单」、第 9 项「换回原版总成后前 36 格仍在」。这几项共同依赖 `loadNBTData` 的数组补齐逻辑，
本轮未取到证据，按「不写推断」原则**不声明已验证**。

---

## 工作区决策记录 2026-09-26 (22) - **3.20.0**：新增「编程样板输入总成 MK.III」（ProgrammableHatches 可选依赖，144 样板槽）

> 产物 `build/libs/AE2-QoL-3.20.0.jar`（1152357 字节，SHA256 `F85883A8CF09ED073C44415797089396D2B0210A5636965C16E2C202EAA6EFDD`）。
> 本轮是**新增功能**，不是修 bug。PH 未安装时该物品**整体不存在**（不注册、不进创造页）。

### 一、需求（与用户逐项确认）

| 项 | 决定 |
|---|---|
| 样板槽 | **144**（原型 36 的 4 倍）⇒ AE2 接口终端 16 行 × 9 列 |
| 样板窗 | **可滚动网格**：9 列 × 9 可见行，滚动覆盖 16 行 |
| 屏幕基线 | 1920×1080 + GUI 缩放 4（约 480×270 逻辑像素），窗口停靠位置按屏幕裁剪 |
| 输入结构 | 与 **MK.II** 一致：每缓冲 32 物品 + 32 流体（`page()==2`），24 个隔离缓冲 |
| 获取 | 工作台配方 **+** 进 AE2 QoL 创造标签页 |
| 名称 | 编程样板输入总成 MK.III / Programmable Crafting Input Buffer MK.III |
| 存档兼容 | NBT 键与原版完全一致；>36 样板换回原版总成时取不出（用户确认可接受，**不做**迁移工具） |
| MTE ID | 32108（备选 32109，已按 290b3 全表核对：32xxx 仅本模组与 fissionevolved 32100/32101 占用） |
| 版本 | `3.19.0-fix54` → **`3.20.0`** |

### 二、为什么这样改能成（根因级证据）

1. PH 的容量**写死在数组长度里**：`PatternDualInputHatch` 的 `pattern` / `multiplier` / `patternItemCache` /
   `patternDetailCache` 四个字段都是 `new ...[36]`（`javap -c` 两个构造器里各 4 次 `bipush 36`），
   而类内所有功能循环都按 `pattern.length` 走 ⇒ **换数组 = 换容量**，无需触碰 PH 的任何逻辑。
2. 但 4 个字段是**包私有**，跨包子类读不到 ⇒ 新增接口式 accessor mixin
   `mixin/ph/MixinPatternDualInputHatchAccess`（`@Accessor` 读写 4 个字段 + `@Invoker` 两个 private 方法
   `onPatternChange()` / `refundAll()`）。可行性证据：运行时 Mixin（UniMixins 0.3.1）的
   `AccessorInfo$AccessorType` 含 `FIELD_SETTER`；本仓已有同类先例 `mixin/GuiContainerAccessor`。
3. 样板窗由 `protected ModularPanel createPatternWindow2(PanelSyncManager)` 构建，`populateUI` 虚调用它
   ⇒ 子类覆写即可重排网格（PH 原版固定 4 列 × 9 行 = 36 格）。
4. AE2 的 `InterfaceTerminalRegistry` 与 `Grid.getMachines(Class)` 都是**精确类名**查表
   ⇒ 必须把我们的内部类 `Inst.class` 注册进去，否则 AE2 接口终端与**本模组的样板终端**都看不见它。
5. 本模组的样板上传/撤回走 `IInterfaceViewable`（容量 = `rows()*rowSize()`）⇒ 只要乘积 = 144 就自动接管，
   `UploadPatternPacket` / `RecallPatternPacket` / `ProviderLocator` **三处零改动**。
6. 9 列的来历：AE2 `GuiInterfaceTerminal.VIEW_WIDTH = 174`，每行最多 9 格；行数不限
   （条目高度 `rows*18+1` 且逐行做可见性判断，16 行能滚到底）。
7. 编译/运行基线一致：实例 `【私货】programmablehatches-0.2.0p24.jar` 与 `libs/programmablehatches-0.2.0p24.jar`
   SHA256 完全相同（`77470645…`）；MUI2 编译 2.3.88 与实例运行 2.3.91 的
   `ScrollWidget` / `scroll.VerticalScrollData` **同名同包**。

### 三、新增与改动

**新增（4 个类，均在 `com.wztwzt.ae2_qof.ph` / `...mixin.ph`）**

| 文件 | 职责 |
|---|---|
| `ph/MTEPatternCraftingBufferMKIII.java` | 主体：144 槽数组替换、`rows/rowSize`、`newMetaEntity`、`loadNBTData` 补齐、样板窗覆写 |
| `ph/PatternWindowWidgets.java` | PH 三个包私有内部部件的等价副本 + 两个按钮工厂（跨包无法复用） |
| `ph/PhIntegration.java` | 可选依赖入口：`Loader.isModLoaded("proghatches")` 守卫 → 注册 MTE / 配方 / AE2 接口终端注册表 |
| `mixin/ph/MixinPatternDualInputHatchAccess.java` | 接口式 accessor/invoker（换数组 + 两个 private 方法） |

**改动**：`CommonProxy`（init 末尾调用 `PhIntegration.register()`）、`AE2QoLCreativeTab`（追加 MK.III 物品堆）、
`mixins.ae2_qof.json` **两份**（公共列表 +1 ⇒ 通用 14 + client 16 = 30）、中英 lang（名称/工具提示/描述）、
`gradle.properties` 与 `mcmod.info`（版本）。

### 四、关键坑位（本轮踩到或刻意规避）

1. **`loadNBTData` 会把倍率数组缩回 36**：PH 里有 `if (multiplier.length < 36) multiplier = new int[36];`，
   新机器首次读档必然命中 ⇒ 必须在 `super.loadNBTData()` 之后重新补齐 4 个数组，否则样板窗第 37 格起的倍率读写越界。
2. **`pattern` 不能无条件重建**（会丢光已放样板）：只在长度不符时重建 + `System.arraycopy` 搬运。
3. **`newMetaEntity` 必须返回我们自己的 `Inst`**：PH 的实现返回 PH 的 `PatternDualInputHatch.Inst`，
   照抄会让真实方块实体退回 36 槽。
4. **`getStackForm` 必须覆写**：GT 默认实现走 `getBaseMetaTileEntity().getMetaTileID()`，而模板实例在 init 阶段
   base 为 null ⇒ 注册配方时 NPE（与库存统计终端同一个坑）；`getMachineCraftingIcon` 一并覆写。
5. **`ItemDrawable` 的包名是 `com.cleanroommc.modularui.drawable`**，不是 `api.drawable`（首次编译即报此处）。
6. **显示名走 GT 的 `getLocalNameKey()`**：`gt.blockmachines.<mName>.name`，与「万能维护仓」完全同款；
   `getDescription()` 用 `.desc` / `.desc.N` 懒翻译（构造发生在 FML init，那时语言文件可能还没好）。
7. PH 的 `bufferNum` / `dirty` 是包私有：`bufferNum` 从构造参数自己存一份；`dirty` 不需要
   （`refundAll()` 自己会 `markDirty(); dirty = true;`）。
8. PH 的 `DualInputHatch.openGui` 有 `GTGuis.GLOBAL_SWITCH_MUI2 || hasBadge(player)` 前置条件
   ⇒ MK.III 的样板窗与 PH 自己的机器**同条件**生效（本机已满足，否则 PH 原版样板窗也用不了）。

### 五、验证与核对（已完成部分）

- 构建 `BUILD SUCCESSFUL`（exit 0，**无管道取码**）；
- 产物 `AE2-QoL-3.20.0.jar`：`ph/` 下 4 个类 + `MTEPatternCraftingBufferMKIII$Inst` + `$1`（匿名面板）+
  3 个窗口部件类 + `mixin/ph/MixinPatternDualInputHatchAccess.class` **全部入包**；
- **PH / MUI2 / GT 的类没有被打进我们的 jar**（`compileOnly` 生效，已用 `jar tf` 反查确认为空）；
- 包内 `mixins.ae2_qof.json` 含 `ph.MixinPatternDualInputHatchAccess`（解包到**临时目录**核对，未落工作区根）；
- 字节码核对：`PhIntegration.register()` 的首条指令就是 `Loader.isModLoaded("proghatches")`
  （PH 缺失时不会加载任何 PH 类型），`sipush 32108` 说明常量已内联；
  MTE 经 `invokeinterface` 调用 accessor 读写 PH 字段（`getAe2qolPattern`/`setAe2qolMultiplier`/…）。

### 六、待测项（游戏内验收，需用户配合）

1. 启动日志出现 `[AE2QoL] PH 编程样板输入总成 MK.III 已注册：id=32108，样板槽=144（16 行 × 9 列）`，且无 Mixin 报错；
2. NEI / AE2 QoL 创造页能找到该物品（中文名「编程样板输入总成 MK.III」）；
3. 装成多方块仓室 → 点加号打开样板窗：144 格可滚到最后一行，**第 144 格能放样板**；
4. 单独倍率页改第 100 格倍率 → 退档重进仍保留（验证 `loadNBTData` 补齐逻辑）；
5. 批量倍率 ×2 / =1 / ×N / =N 与退款按钮生效；
6. 放 >40 个样板后 ME 接口终端能看到这台机器，16 行条目能滚到底；
7. 本模组样板终端的「上传 / 撤回样板」对新机器生效（例如上传到第 100 格）；
8. 发一份需要 >36 种样板的订单，能正常接单出料；
9. 换回原版总成（22069）：前 36 格样板仍在（多的取不出，符合确认过的取舍）。

---

## 工作区决策记录 2026-09-25 (21) - **正式版 3.19.0-fix54**：三问题全部实测通过，诊断埋点已剥离

> 产物 `build/libs/AE2-QoL-3.19.0-fix54.jar`。fix50 / fix51 / fix52+fix54 全部经用户实机验证通过。

### 一、最终验证结果（用户实机）

| 问题 | 结论 | 证据 |
|---|---|---|
| 万能维护仓电路板槽全拒（fix50） | ✅ 通过 | 用户实测"完全修好了" |
| IO 端口搬不出无限磁盘流体（fix51） | ✅ 通过（转出方向；用户固定用 EMPTY 模式） | 流体被抽干、元件随后正常弹走 |
| 世界里键无存量+有样板不弹下单页（fix52+fix54） | ✅ 通过 | 日志 `branch E`（已排入开界面任务）→ `branch G7`（**界面已打开，样板数=1**）；物品到手后再按中键走 `branch B`（正确放行原版）。用户确认"完美，可以使用了" |

### 二、正式版相对 fix54-diag 的变化（**只删埋点，不动修复逻辑**）

1. `network/ServerTerminalHelper`：删除 `diagLogged` / `diagOnce` / `diagNeeded`，
   改为生产用的 **`warnOnce(branch, detail)`**——只有「本不该发生」的失败分支才记一次 WARN
   （任务排入失败、空参数、终端无 grid、无 craftingGrid、终端槽位非法、界面未打开、
   反射读不到 `pickedBlock`、`AEItemStack.create` 返回空）；
   **正常放行一律不记**（背包已有 / 无终端 / 有存量 / 无样板 / 已在下单界面内）。
2. `mixin/ae/MixinTileIOPort`：删除 IO 端口诊断段（`ae2qol$lastCell`/`ae2qol$lastInv` 字段、
   `getInv` RETURN 与 `shouldMove` HEAD 两个注入、及其两个辅助方法），
   **保留 fix51 的 `ae2qol$fanOutExtraChannels` 补搬逻辑**；同时清理随之失效的 import。
3. `mixin/ae/MixinPacketPickBlock`：A~E 分支日志按上述口径收敛（A/A2 → `warnOnce`，B/C/D/E 删除）。
4. 删除三份诊断专用 Mixin 及其配置条目：
   `mixin/ae/MixinKeyBindHandler`、`mixin/ae/MixinClientHelperPickBlock`、
   `mixin/client/MixinMinecraftPickBlockDiag`。
   `mixins.ae2_qof.json` 回到 **通用 13 + client 16 = 29 条**（两份副本 SHA256 一致）。
5. 版本 `3.19.0-fix54`（`gradle.properties` + `src/main/resources/mcmod.info`）。

### 三、验证与核对

- 构建 `BUILD SUCCESSFUL`（含 checkstyle，故 import 清理完备）；
- 产物内已无诊断 Mixin 类，`client/PickBlockCompatHandler.class`、`MixinPacketPickBlock.class`、
  `MixinTileIOPort.class` 均在；
- 源码中已无 `diagOnce` / `diagNeeded` / `diagLogged` / `[AE2QoL][diag]` 残留；
- 文档同步：README 双语（版本、本版变化段）、`docs/MOD_MAP.md`（新增 fix54 类）、
  `docs/mixin_notes.md`（基线版本）、`docs/AGENT_CHECKPOINT.md`。

### 四、顺带记一条操作教训（已写入 skill）

用 PowerShell 的 `Set-Content -Encoding UTF8` 改仓库文本文件会**加 BOM 并整文件重写**
（README 出现 197/191 行的噪声差异）。**仓库文本改动一律用 edit 工具**；
`gradle.properties` 与 `mcmod.info` 的 BOM 是更早一轮就已提交的（游戏读取正常，暂不清理）。

### 五、交付状态

- **已部署**到 b3 实例：`【私货】AE2-QoL-3.19.0-fix54.jar`，SHA256 `38845A04…`
  （与本地 `build/libs/AE2-QoL-3.19.0-fix54.jar` 逐字节一致），mods 内仅一份；
  旧的 `fix54-diag` 已移入 `_ae2qol_jar_backup`（未删除，可回退）。
- **已推送**到 `origin/master`（`223c8c5..59f1c11`，18 个 commit），工作树与远端同步。

---

## 工作区决策记录 2026-09-25 (20) - fix54：为问题 2 增加**客户端触发补丁**（方案 A，已部署待验证）

> 产物 `build/libs/AE2-QoL-3.19.0-fix54-diag.jar`（SHA256 `666B7AE1…`），已部署到 b3 实例。
> 本版 = fix53-diag 的全部埋点 **+ fix54 的实际修复**（埋点留到验证通过后再剥离）。

### 一、背景（见 (19) 的根因）

整合包内的 `sciencenotleisure` 在原版 `Minecraft.middleClickMouse()`（SRG `func_147112_ai`）的
HEAD 注入并 `ci.cancel()`，导致 GTNHLib 的 `PickBlockEvent` 不会发出、**AE2 永不发送
`PacketPickBlock`** ⇒ `MixinPacketPickBlock`（fix52）永远不执行。

### 二、实现：新增 `client/PickBlockCompatHandler`（客户端，非 Mixin）

- 监听 **Forge 的 `InputEvent.MouseInputEvent`**（FML 总线，与 AE2 自身
  `KeyBindHandler` 同一条总线、同一个事件类型）——**与 SNL、与原版方法完全无关**，
  因此不会受 SNL 的 `ci.cancel()` 影响；
- 中键按下的**边沿检测**（`Mouse.isButtonDown(2)` 状态变化），不依赖事件投递粒度；
- 前置条件逐条对齐 AE2 的 `KeyBindHandler.handlePickBlock()`：
  开着 GUI 不动作、创造模式交给原版、准星必须是方块、空气 / `getPickBlock` 为空都不发；
- **额外增加一条 AE2 没有的前置检查**：`PlayerInventoryUtil.getFirstWirelessTerminal(player) != null`。
  原因：AE2 服务端在没有终端时会 `addChatMessage(PlayerMessages.PickBlockTerminalNotFound)`
  （见 `PacketPickBlock.serverPacketData`），若不预检，没有终端的玩家**每次中键都会被刷一条提示**。
  这里直接复用 AE2 自己的方法，与其服务端口径（含饰品栏）完全一致；
- 通过 `NetworkHandler.instance.sendToServer(new PacketPickBlock(picked))` 补发，
  之后由已有的服务端兜底（fix52 → `ServerTerminalHelper.openCraftAmountIfCraftable`）接管；
- 任何异常只记一次 warn 并放弃本次，绝不影响原版与其它模组。

**为什么不会重复发包**：AE2 客户端只有两条发包路径——① GTNHLib 事件路径（被 SNL 挡死）；
② 鼠标事件路径，但要求"AE2 的 Pick Block 与原版选取方块**不相等**"。本模组推荐并采用的"两键相等"配置下，
②对**方块**永不触发，故方块取物包只可能来自本补丁。

### 三、注册位置

`ClientProxy.init()` 中紧接 `GuideNHIntegration.register()` 之后 `PickBlockCompatHandler.register()`。

### 四、验证状态

构建通过（`BUILD SUCCESSFUL`，checkstyle 通过），产物内含 `PickBlockCompatHandler.class`，
`mcmod.info` 版本为 `3.19.0-fix54-diag`；部署后实例与本地 SHA256 一致、mods 内仅一份。
**待用户一次性验证**：生存模式下对"网络无存量 + 有合成样板"的方块按中键 → 应弹出「要合成多少个」，
并在日志中看到 fix52 的服务端分支行（`branch E` 或 D/C/B）。

---

## 工作区决策记录 2026-09-25 (19) - 问题 2 最终根因：**SNL 在 `middleClickMouse()` HEAD 取消原版取物**，AE2 链路整条不执行

> 纯代码/字节码取证结论（用户已表示不再进游戏测试）。**尚未实施修复。**

### 一、事实链（全部有据）

1. 用户实测：**原版对照组"快捷栏会跳"**；但同一次会话的诊断日志里
   **`CLIENT-EVENT`（GTNHLib PickBlockEvent 到达 AE2）一次都没有**，只有 `CLIENT-BINDS`。
2. 我在客户端链路上的三个埋点**都已正确注入**（`Mixing ae.MixinClientHelperPickBlock … into
   appeng.client.ClientHelper`、`Mixing ae.MixinKeyBindHandler … into appeng.client.KeyBindHandler`），
   且运行时 AE2 字节码确认 `ClientHelper.onPickBlockEvent(com.gtnewhorizon.gtnhlib.event.PickBlockEvent)`
   存在、带 `@SubscribeEvent(priority = LOW)`，`ClientHelper` 也确实 `MinecraftForge.EVENT_BUS.register(this)`。
3. GTNHLib 的钩子本身无条件：`@Mixin(Minecraft)` + `@Inject(method=["func_147112_ai"], at=HEAD)`
   → `if (MinecraftForge.EVENT_BUS.post(new PickBlockEvent())) ci.cancel();`
   （`func_147112_ai` = **`middleClickMouse`**，映射表原文确认）。
4. **凶手**：`sciencenotleisure-0.2.7-pre3` 的
   `com.science.gtnl.mixins.early.minecraft.MixinMinecraft.onBeforePickBlock`：

   ```java
   @Inject(method = "func_147112_ai", at = @At("HEAD"), cancellable = true)   // = middleClickMouse
   private void onBeforePickBlock(CallbackInfo ci) {
       if (ClientUtils.onBeforePickBlock(this.field_71439_g, this.field_71441_e, false)) ci.cancel();
   }
   ```

   而 `ClientUtils.onBeforePickBlock` 的字节码为：

   ```java
   if (tryOpenMultiEssentiaJarBlock(world)) return true;
   if (tryHandlePickBlockHandler(player))  return true;
   boolean alt = Keyboard.isKeyDown(29) || Keyboard.isKeyDown(157);
   if (!onPickEntity(player, 1000.0D, flag)) {         // 准星没瞄到实体
       if (alt) return onPickBlockNBTRange(...);
       onPickBlockRange(...);                          // SNL 自己的 1000 格远程取物
       return true;                                    // ← 无条件取消原版
   }
   return false;
   ```

   SNL 自带 `com.science.gtnl.common.packet.WirelessPickBlock`，即它**自己实现了一套远程取物**。

### 二、结论

- **中键点方块 ⇒ SNL 取消原版 `middleClickMouse()` ⇒ GTNHLib 的 `PickBlockEvent` 不会发出
  ⇒ AE2 永远不发 `PacketPickBlock` ⇒ 挂在 `PacketPickBlock.serverPacketData` 的 fix47/fix52
  永远不会被执行**（代码本身没错，是**触发源在本整合包里不存在**）。
- 用户看到的"快捷栏跳格"是 **SNL 的**行为，不是原版；21:53 那次 `CLIENT-EVENT` 能出现，
  是因为当时准星大概对着**实体**（SNL 走 `onPickEntity` 分支返回 false、未取消）。
- SNL **没有配置开关**（`MainConfig` 内无取物相关项），无法用配置关掉。

### 三、可选修复方向（待用户决定）

- **A（推荐）**：本模组在**客户端**另取触发点（Forge `InputEvent.MouseInputEvent`，与 SNL/原版方法无关），
  在"世界中 + 非创造 + 中键按下 + 准星为方块 + `getPickBlock` 非空"时**自行发送 `PacketPickBlock`**，
  由已有的服务端兜底逻辑接管。`KeyBindHandler.onMouseInput` 可用性受 SNL 无关；此路径不与 SNL 冲突，
  且因"两键相等"时 AE2 自身不会发方块取物包，**不会重复发送**。
- **B**：报告给整合包作者（SNL 与 AE2 的取物集成冲突）。
- **C**：什么都不做，仅在文档中登记该整合包冲突。

---

## 工作区决策记录 2026-09-25 (18) - fix53-diag 增补**客户端**埋点（仍为诊断版，非发布）

> 产物 `build/libs/AE2-QoL-3.19.0-fix53-diag.jar`（SHA256 `153D02CC…`），已部署到 b3 实例。

### 为什么还要加埋点

上一版埋点**全在服务端**，它只能证明"包没到服务端"，证明不了"客户端卡在哪一步"。
本轮把客户端这一侧的三处关键判定补上：

| 标记 | 位置 | 含义 |
|---|---|---|
| `CLIENT-EVENT` | `appeng.client.ClientHelper.onPickBlockEvent` HEAD | GTNHLib 的 `PickBlockEvent` 路径是否被触发（**只有两键相等时才会走到这里**） |
| `CLIENT-BINDS` | `appeng.client.KeyBindHandler.arePickBlockBindsEqual` RETURN | AE2 的 Pick Block 是否与原版「选取方块」同键 |
| `CLIENT-HANDLE` | `appeng.client.KeyBindHandler.handlePickBlock` RETURN | AE2 是否真的决定发包（true = 已发 `PacketPickBlock`） |

新增两个 Mixin：`mixin/ae/MixinKeyBindHandler`、`mixin/ae/MixinClientHelperPickBlock`，
登记在 `mixins.ae2_qof.json` 的 **client** 段；根副本与 `src/main/resources/` 副本已同步
（SHA256 均为 `90D7D733…`）。仍然**只记录、不改变任何行为**。

### 验证

- 构建 `BUILD SUCCESSFUL`，退出码 0；产物内两个新 Mixin 类与其注入方法已入包，
  jar 内 `mixins.ae2_qof.json` 已登记两者；
- 部署后实例 SHA256 与本地一致，mods 内只有一份 AE2-QoL。

### 顺带记一条操作教训（已写入 skill）

核对产物时我用了 `jar xf <产物.jar> mixins.ae2_qof.json`，**在工作区根目录解包**，
覆盖并随后移走了仓库里的同名根副本 ⇒ 等于删除了 `mixins.ae2_qof.json`。
已从 `src/main/resources/` 恢复并校验两份一致。
**以后核对产物只解到临时目录，或只用 `jar tf` 看清单。**

---

## 工作区决策记录 2026-09-25 (17) - 实测结果回填（第二轮）：fix50 ✅ / fix51 ✅ / fix52 根因查明于客户端键位

> 无代码变更（本轮只回填结论 + 改了一条用户侧配置）。产物仍为 `build/libs/AE2-QoL-3.19.0-fix53-diag.jar`。

### 一、fix50（万能维护仓电路板槽）—— ✅ 通过

用户实测"完全修好了"。`func_94041_b`（SRG 名）覆写路线成立。

### 二、fix51（IO 端口搬不出无限磁盘流体）—— ✅ 通过（转出方向）

诊断版日志给出运行期实证：

```
[21:24:16] [AE2QoL][diag] branch IO-PICK: 端口为该无限磁盘选中的通道 = item
[21:25:33] [AE2QoL][diag] branch IO-MOVE: OperationMode=EMPTY, FullnessMode=EMPTY, didWork=true,
           被选中通道还有内容=true, 其余通道还有内容=true
```

- "端口只取第一个匹配通道 = item"**被实机证实**，与 (14) 的源码推断一致；
- 该 tick 两个通道都还有内容 ⇒ 按 `matches` 的 `EMPTY` 规则此时**不该**搬走元件
  ⇒ 元件留在输入半区 ⇒ RETURN 注入的补搬有条件把其余通道搬完；
- **用户实测结果：流体被抽干，元件随后正常弹到输出半区** ✓ —— 这正是修复后的预期行为
  （**搬空之后**才判"完成"并弹出，而不是一开始就被误判）。

**仍待补测 / 已知边界**：
- `FILL`（转入）方向；以及"普通流体元件对照行为不变"。
- ⚠️ **`FullnessMode=HALF` 下本修复不成立**：`matches()` 在 `HALF` 时**无条件返回 true（总是搬）**，
  元件会在第一次搬运后就被弹到输出半区，流体仍搬不空。本次实测成功的是
  `OperationMode=EMPTY + FullnessMode=EMPTY` 组合（诊断行已记录该组合）。
  **用户决策（2026-09-25）**：该端口固定使用 `EMPTY`，**不需要**为 HALF 追加 `shouldMove` 覆写；
  因此该项仅作为已知边界登记，**不作为待办**。（若将来要用 HALF，再按上一轮修复思路实施。）

### 三、fix52（世界中键下单）—— 根因**不在服务端，而在客户端键位**

诊断版在服务端包处理器埋了 A~G 全分支日志，但整场会话**一条都没出现**
⇒ `PacketPickBlock.serverPacketData` **从未被调用** ⇒ **客户端根本没发包**。

读 AE2 源码 + 用户的 `options.txt` 定位到：

| 路径 | 触发条件 | 用户实际状态 |
|---|---|---|
| 鼠标事件路径 | `isKeyPressed(PICK_BLOCK) && !arePickBlockBindsEqual()` | AE2 键未绑定 ⇒ 永远 false ✗ |
| GTNHLib `PickBlockEvent` 路径 | `arePickBlockBindsEqual()` | `-98 ≠ 0` ⇒ 不接管 ✗ |

- AE2 `ActionKey.PICK_BLOCK` 默认 **`Keyboard.KEY_NONE`（未绑定）**；
- 用户 `options.txt`：`key_key.pickItem:-98`（原版中键）、**`key_key.pick_block.desc:0`**（AE2 未绑定）。

⇒ **两条互补路径同时失效，AE2 的世界中键取物在该环境下完全未激活**；
fix47 / fix52 的服务端实现因此从未被执行——这也是它一直"完全没反应"的真正原因。

**处理（用户侧配置，非代码）**：把 AE2 的 Pick Block 也绑定到中键（`-98`）。
1.7.10 的控件界面无法设置鼠标键，故直接改 `options.txt`：

```
key_key.pick_block.desc:-98      # 原为 0
```

改动前已备份 `options.txt.bak-before-pickblock-key`；与备份比对**仅 1 行不同、行数不变（354）**。

**待用户复测**：① AE2 原生取物是否恢复（对"有存量"的方块中键应从网络到手）；
② 再跑场景 A，日志中应出现 `[AE2QoL][diag] branch X:`。

### 四、本轮顺带查明但**与本模组无关**的两件事

1. **"进不去存档 / 新建世界也不行"的根因是内存，不是模组**：
   实例被设成 `-Xms8192m -Xmx9192m`，在 15.6 GB 机器上叠加 Windows 与后台程序后仅剩 0.79 GB 可用
   → 换页 → 世界载入走不完。此前 19:52/19:56 的两次 `OutOfMemoryError` 同源；
   崩溃报告里 `Memory: 10 MB / 8192 MB up to 8192 MB` 说明"堆满但活跃集极小"，
   属**同一客户端反复载入失败世界累积垃圾**，并非"世界真的需要 8 GB 以上"。
   用户重启电脑后顺利进入世界（本轮日志的 `IO-PICK` 由 `[Server thread]` 打印即为证据）。
2. **21:18:44 的 `StackOverflowError`**：递归环为纯原版
   `Chunk.addTileEntity → TileEntityChest.invalidate → checkForAdjacentChests → World.getBlock
   → 加载相邻区块 → Chunk.addTileEntity …`，即**跨区块边界的箱子**触发的区块加载递归，
   与内存无关、与本模组无关（栈帧中没有本模组）。若复现再单独排查。

---

## 工作区决策记录 2026-09-25 (16) - fix53-diag：实测结果回填 + 诊断构建（仅取证，不发布）

> **非发布版本**。产物 `build/libs/AE2-QoL-3.19.0-fix53-diag.jar`，用途只有一个：把两个仍未修好的问题
> 从「静默失败」变成「日志可判读」。本版**不改变任何行为**。

### 一、实测结果回填（fix50 / fix51 / fix52）

| 问题 | 修复 | 结论 |
|---|---|---|
| 3. 万能维护仓电路板槽 | fix50 | **通过**——用户实测"完全修好了"。SRG 名覆写路线得到验证 |
| 1. IO 端口搬不出无限磁盘流体 | fix51 | **未达成**：元件被端口**自动**从输入半区搬到输出半区；流体只搬了一点点就停；对照的普通流体元件正常 |
| 2. 世界里键无存量+有样板不弹下单页 | fix52 | **未通过**：完全无动静；背包确定没有该物品；终端内该条目数量为 0 |

日志证据（用户测试会话 `fml-client-3.log`，启动于 19:54）：
`ae2_qof(AE2 QoL:3.19.0-fix52)` 已加载；`MixinPacketPickBlock` 与 `MixinTileIOPort` **均注入成功**；
本模组三条新增警告**计数全部为 0** ⇒ 我们的代码**没有抛异常**，是**静默**走掉的。

> 推论（重要）：NEI 面板中键那条路径同样靠 `scheduleServerTask` 归队、且实测可用，
> 因此**若世界中键真的走到了"排任务"那一行，界面本应弹出**。它没弹 ⇒ 命中了更早的**静默分支**。
> 而源码无法区分运行期命中哪一条——这正是本轮要做诊断构建的原因。

### 二、问题 1 的根因（**源码级证据**，fix51 的介入点错了）

读 AE2 rv3-beta-1050 `appeng/tile/storage/TileIOPort.java` 得到：

- IO 端口只有**一个** `cells` 库存，另有 `input[]` / `output[]` 索引数组与
  `INPUT_SLOT_INDEX_*` / `OUTPUT_SLOT_INDEX_*` 常量；GUI 里左右两组 6 格是**同一库存的两个半区**。
- `moveSlot(int x)`（586-597 行）用 `WrapperInventoryRange(this, this.output, true)` 把槽 `x` 的物品
  搬进**输出半区**再清空 —— 即用户看到的「从左边一下跑到右边」。
- 是否搬走由 `shouldMove(...)`（572-584 行）决定，其主体是 `matches(...)`（599-625 行）：
  - `FullnessMode.HALF` → **直接 `return true`（总是搬）**；
  - `FullnessMode.EMPTY` + `OperationMode.EMPTY` → **`getAvailableStacks(src).isEmpty()` 就搬**；
  - 其中 `src` 是 `getInv` 选中的**那一个**通道（多通道元件只取第一个匹配，见 CHANGELOG (14)）。
- 另外 `shouldMove` 在 `inventory == null` 时也**直接返回 true**。

⇒ **根因确认**：我们的无限磁盘只装流体时，端口选中的**物品通道为空**，
`matches` 由此判定"元件已空/已完成" → 立刻 `moveSlot` 搬进输出半区 → 该槽位不再被循环处理
（循环只遍历输入半区），于是**流体只搬了一点点就被打断**。
这也解释了对照实验：普通流体元件只有一个通道，"唯一匹配"恰好就是流体，判定正确、能被抽干。

**结论：fix51 的介入点（在循环结束后补搬）形状错误——判定发生在补搬之前，补搬救不回来。**

### 三、本轮新增的诊断埋点（仅日志，不改判定）

`network/ServerTerminalHelper.java`
- 新增 `diagOnce(branch, detail)`：每个分支只记一次；
- `scheduleServerTask` 原本**完全静默**的 `catch` 改为记录（分支 `F`）；
- `openCraftAmountIfCraftable` 的每个出口加标记：`G0` 参数为空 / `G1` grid 为空 / `G2` craftingGrid 为空 /
  `G3` 样板集合为空 / `G4` 槽位非法 / `G5` openGUI 后容器类型不符 / `G6` 已在下单界面 / `G7` 界面已打开。

`mixin/ae/MixinPacketPickBlock.java`
- 四条静默放行分支加标记：`A` 解析不出被点物品 / `B` 背包已有 / `C` 未解析到可用无线终端 /
  `D` 判定为有存量；另加 `A2`（AEItemStack 创建失败）与 `E`（已排入开界面任务）。

`mixin/ae/MixinTileIOPort.java`
- `getInv` RETURN 记录"端口为该磁盘选中的通道"（`IO-PICK`）；
- `shouldMove` HEAD 记录该次判定（`IO-MOVE`）：`OperationMode`、`FullnessMode`、`didWork`、
  被选通道是否还有内容、**其余通道是否还有内容**；
- 新增两个同口径辅助：`ae2qol$availableStacks`、`ae2qol$otherChannelsHaveContent`。

### 四、验证

- 构建：`JAVA_HOME=E:\java17` + 离线 build → `BUILD SUCCESSFUL`，**无管道复核进程退出码 0**；
- 产物 `AE2-QoL-3.19.0-fix53-diag.jar`（1,131,588 字节）；解包核对：`diagOnce`、
  `ae2qol$diagRememberChannel`、`ae2qol$diagShouldMove`、`ae2qol$availableStacks`、
  `ae2qol$otherChannelsHaveContent` 与两个诊断字段均已入包。

### 五、用法与期望输出

1. 部署本诊断版并**完全重启游戏**（mods 仅启动时加载）；
2. 复现一次「世界里中键无存量+有样板的方块」→ 日志中应出现 `[AE2QoL][diag] branch X:`（X 为 A~G 之一）；
3. 复现一次「无限磁盘接 IO 端口、操作模式设为 EMPTY 抽流体」→ 日志中应出现 `IO-PICK` 与 `IO-MOVE`
   两行，其中 `IO-MOVE` 会直接给出"其余通道还有内容=…"；
4. 把 `fml-client-*.log` 回填后即可定案，随后删除埋点、交正式修复。

### 六、部署教训（本次实际踩到，已写入 skill）

首次部署本诊断版时**游戏仍在运行**，Windows 锁定了 `【私货】AE2-QoL-3.19.0-fix52.jar`，
`Move-Item` 失败而新 jar 已经复制进去 ⇒ **mods 里一度同时存在 fix52 与 fix53-diag 两份同名 mod**
（重复 modId，会导致启动异常）。已立即把新 jar 移出 mods 恢复一致状态
（暂存于 `…\_ae2qol_jar_staging\`），并把「**先确认进程退出，再移旧、再复制、再校验、再确认只剩一份**」
写进 `.dsh/skills/ae2qol-workflow/SKILL.md` 的部署章节。

---

## 工作区决策记录 2026-09-25 (15) - fix52：世界里键下单在网络线程上开界面，静默无效

> 未提交；产物 `build/libs/AE2-QoL-3.19.0-fix52.jar`。

### 现象

生存模式下，身上带着已绑定且在范围内的 ME 无线终端、背包与 ME 网络都没有该物品、
但网络里**确实存在**可合成它的样板时，对着世界里的方块按中键**完全没有反应**，
不弹「要合成多少个」。对照：对**有存量**的方块中键能正常取到手；
对**无存量且无样板**的方块中键与目标情形现象完全相同。

### 排查过程与证据（逐步排除）

| 假设 | 结论 | 依据 |
|---|---|---|
| 注入未生效 | **排除** | 运行日志 `Mixing ae.MixinPacketPickBlock … into … PacketPickBlock`，且注入体标注 `does use it's CallbackInfo` |
| 客户端不发包 | **排除** | AE2 1050 `KeyBindHandler` 只在 `capabilities.isCreativeMode` 时 `return false`；实测为生存模式，`PacketPickBlock` 无条件发出 |
| 原版路径被破坏 | **排除** | 「有存量」时能正常取到手 |
| 背包已有 → 放行 | **排除** | 背包里没有该物品 |
| 样板不在合成网格缓存（`patterns.isEmpty()`） | **排除** | **决定性 A/B**：同一位置、同一终端、同一物品，用 **NEI 左侧物品面板中键能正常弹出**下单页——两条路径共用 `resolveTerminal` + `openCraftAmountIfCraftable`，故样板、终端、网格缓存全部正常 |
| `hasNetworkStock` 误判为有存量 | 可能性低 | 已核对 `PlayerSource` 是纯数据类、`MEMonitorHandler.extractItems(SIMULATE)` 直接委托，空网络按 AE2 契约返回 `null` |

⇒ 排除后只剩**最后一步**：`openCraftAmountIfCraftable` 里
`Platform.openGUI(...)` 之后 `player.openContainer instanceof ContainerCraftAmount` 不成立，
即**界面没有真正打开**。

### 根因

两条路径唯一的**结构性差异是线程**：

- NEI 面板中键 → `network/RequestCraftingPacket.java` 第 53 行显式
  `ServerTerminalHelper.scheduleServerTask(...)`，注释写明「归队到服务端 tick 线程执行，
  避免 Netty IO 线程并发访问 grid/container」——**实测可用**；
- 世界中键 → 注入在 `PacketPickBlock.serverPacketData` 里**同步**执行同一个开界面方法。

AE2 的包处理器走的是 FML `FMLEventChannel` 的 `ServerCustomPacketEvent`
（`NetworkHandler.serverPacket` → `AppEngServerPacketHandler.onPacketData`），
该事件在**网络线程**上触发。在网络线程里替换 `player.openContainer`／打开界面不会生效，
于是整条兜底逻辑静默失败。

fix47 原先的注释写的「与原版同上下文，故不额外归队线程」是**错误推理**：
同上下文只说明不会额外引入并发问题，并不说明网络线程上可以开界面。该注释已一并更正。

### 修复

- `src/main/java/com/wztwzt/ae2_qof/mixin/ae/MixinPacketPickBlock.java`
  - 判定部分（解析被点物品、背包检查、终端解析、存量判定）仍在同步段完成，**保持廉价**；
  - 真正的开界面动作改为 `ServerTerminalHelper.scheduleServerTask(...)`，
    与 NEI 路径完全对齐；
  - **不再 `ci.cancel()`**：目标情形下原版自身必然无操作（网络无存量 → 提取结果为空 →
    落到 `PacketPickBlock.serverPacketData` 的收尾分支直接 `return`），
    因此「不拦截」与「拦截」等价，却不必在网络线程上改变原版流程；
    相应地移除了注入上的 `cancellable = true`（不再需要）。
- `src/main/java/com/wztwzt/ae2_qof/network/ServerTerminalHelper.java`
  - `hasNetworkStock` 的异常兜底由「按有存量返回 `true`」改为「按无存量返回 `false`」并记一条警告。
    原行为的问题：调用方据此**直接放行**，一次判定异常就会让「世界中键下单」**永久静默失效**
    且不留痕迹——这正是本问题此前难以定位的原因（参见审查 P2-027 对静默捕获的要求）。
    改为 `false` 后，调用方会继续走开界面流程，而界面**只在真的存在可用样板时才打开**
    （`openCraftAmountIfCraftable` 内部会再校验样板），最坏结果只是多弹一次无害的合成界面。

### 影响面与风险

| 项 | 结论 |
|---|---|
| 网络有存量时的原版取物 | 不受影响（仍在同步段提前放行） |
| NEI 面板中键、Shift+左键取物 | 不受影响（未改这两条路径） |
| 网络协议 | 未改动，无 fix41 那种双端同版本约束 |
| 行为差异 | 界面延后 1 个服务端 tick 出现；已保留「已在 `ContainerCraftAmount` 时不重复打开」的防连点逻辑 |
| 风险 | 若在服务端线程上开界面仍失败，最坏表现与本次修复前一致（无反应），届时需查 `Platform.openGUI` 在 1050 上的容器契约 |

### 验证（已完成）

- 构建：`$env:JAVA_HOME='E:\java17'` + `.\gradlew.bat build --offline -x spotlessJavaCheck -x spotlessCheck`
  → `BUILD SUCCESSFUL`，**进程退出码 0**。
- 产物：`build/libs/AE2-QoL-3.19.0-fix52.jar`。
- 元数据：`gradle.properties` 与 `src/main/resources/mcmod.info` 主版本均为 `3.19.0-fix52`。

### 待用户实测（未实测前不标通过）

1. 世界里中键「无存量 + 有样板」的方块 → 弹出 AE2 原生「要合成多少个」，**不代玩家点确认**；
2. 有存量 → 原样取物到手；都没有 → 原生无反应（两条均无回归）；
3. 连点中键不重复开界面、不清空已填数量；
4. 日志无 `[AE2QoL] pick-block craft-amount task failed` 与
   `[AE2QoL] hasNetworkStock check failed`。

---

## 工作区决策记录 2026-09-25 (14) - fix51：IO 端口搬不出无限磁盘的流体（AE2 每元件只取一个存储通道）

> 未提交；产物 `build/libs/AE2-QoL-3.19.0-fix51.jar`。

### 现象

无限磁盘（本模组内置的 AE2 Infinity Cell，**物品 + 流体 + 源质多通道**）里存有流体，接进 IO 端口后搬不出去：
**物品能搬、只有流体搬不动**；**强化 IO 端口与 AE2 原生 IO 端口都试过、都失败**；
同一时刻该磁盘的流体在 ME 网络里**可见且数量正确**；**对照**：普通的单通道流体元件放进
**原生** IO 端口，流体**能正常搬**。

### 根因（AE2 rv3-beta-1050 上游代码）

`appeng/tile/storage/TileIOPort.java` 第 488–502 行：

```java
private IMEInventory<?> getInv(final ItemStack is) {
    if (this.currentCell != is) {
        this.currentCell = is;
        this.cachedInventory = null;
        for (IAEStackType<?> type : AEStackTypeRegistry.getAllTypes()) {
            IMEInventory<?> inventory = AEApi.instance().registries().cell().getCellInventory(is, null, type);
            if (inventory != null) {
                this.cachedInventory = inventory;
                break;                    // ← 只取「第一个匹配的通道」
            }
        }
    }
    return this.cachedInventory;
}
```

调用它的 `tickingRequest(IGridNode,int)`（第 357 行起）在 6 个槽位的循环里（393–428 行）
**对每个元件每 tick 只调用一次 `getInv`、只搬运一个通道**。
再叠加 `AEStackTypeRegistry.getAllTypes()` 返回的是 `registry.values()`（**HashMap 顺序**），
于是无限磁盘只会被选中一个通道（实机表现为物品），**流体通道从不进入搬运循环**。

### 证据链（与全部实测一一对应）

| 观测 | 解释 |
|---|---|
| 流体在 ME 网络可见、数量正确 | 元件注册进电网存储与「IO 端口直接读驱动器元件」是两套路径，前者正常 |
| 普通流体元件在**原生**端口能搬 | 单通道元件的「唯一匹配」恰好就是流体 → 该路径本身支持流体 |
| 无限磁盘物品能搬、流体不能 | 多通道元件只被选中一个通道 |
| 强化端口与原生端口都失败 | 失效点在被两者共用的 `TileIOPort.getInv`；本模组的 `MixinTileIOPort` 原先只放大了 `transferContents` 的 `itemsToMove`，没有改通道选择 |
| `TileExIOPort` 只是 `extends TileIOPort` 加供电渲染 | 强化端口不改变通道语义 |

### 修复

只改一个文件 `src/main/java/com/wztwzt/ae2_qof/mixin/ae/MixinTileIOPort.java`，
新增对 `tickingRequest` 的 `@At("RETURN")` 注入 `ae2qol$fanOutExtraChannels`：

1. 只在端口已上线（`getProxy().isActive()`）时继续——因为 `RETURN` 会在每个 return 前触发，
   包含「未供电 → IDLE」那条，此时取能源/存储会抛 `GridAccessException`；
2. 只处理插入的元件是 `ItemInfinityStorageCell`（本模组无限磁盘）的槽位，**单通道元件立即跳过**；
3. 按**与 `getInv` 完全相同的枚举顺序**取出该元件支持的通道列表，**跳过索引 0**
   （即原版已经处理过的那个通道），只补搬其余通道；
4. 每个剩余通道用 AE2 自己的 `transferContents` 搬运一次，方向沿用端口的
   `OperationMode`（`EMPTY` = 元件 → 网络，`FILL` = 网络 → 元件），预算沿用主循环口径；
5. 取能源/存储与预算计算**懒求值**，未插无限磁盘的普通 IO 端口每 tick 只多做几次廉价判断。

`transferContents` 用**反射**调用：它的返回类型是私有内部类 `TileIOPort$TransferResult`，
`@Shadow` / `@Invoker` 都必须声明完整签名，而源码无法引用那个私有内部类（方案阶段原写的
「用 @Shadow」经实施确认不可行，故改用反射；返回值不需要）。

### 影响面与风险

| 项 | 结论 |
|---|---|
| 普通物品元件 / ae2fc 流体元件 / 其它模组元件 | **完全不受影响**（单通道，走原路径） |
| 原生 IO 端口对其它模组的多通道元件 | 不受影响（闸门只放行本模组无限磁盘，符合用户确认的边界①） |
| 账目守恒 | 补搬仍走 AE2 自身的 `transferContents`（内部 `poweredInsert` / `extractItems` / 失败回注），未新增记账路径 |
| 已知差异 | 补搬不参与原版「搬空后把元件弹到输出口」（`shouldMove`）判定；每个剩余通道按与主循环相同的**初始**预算处理，不递减原循环配额 |
| 热路径日志 | 异常只记一条警告（静态去重），避免每 tick 刷屏 |
| 风险 | 反射靠方法名 + 描述符，写错会**运行期静默不生效**（不崩溃），已用实例 AE2 jar `javap` 核对签名为 `(IEnergySource, IMEInventory, IMEInventory, long)`；解析失败时会记录一条明确警告 |

### 验证（已完成）

- 构建：`$env:JAVA_HOME='E:\java17'` + `.\gradlew.bat build --offline -x spotlessJavaCheck -x spotlessCheck`
  → `BUILD SUCCESSFUL`，**进程退出码 0**（无管道复核）。
- 产物：`build/libs/AE2-QoL-3.19.0-fix51.jar`，1,127,880 字节。
- 解包核对：`MixinTileIOPort` 中 `ae2qol$fanOutExtraChannels`、`ae2qol$tickBudget`、
  `ae2qol$resolveTransferContents` 与两个静态缓存字段均已入包，名称未被重混淆改动。
- 签名依据：对**实例正在运行的** `appliedenergistics2-rv3-beta-1050-GTNH.jar` 执行 `javap`，
  确认 `TileIOPort.transferContents(IEnergySource, IMEInventory, IMEInventory, long)`、
  `IStorageMonitorable.getMEMonitor(IAEStackType)`、`AEStackTypeRegistry.getAllTypes()`、
  `IAEStackType.getAmountPerUnit()`、`OperationMode.EMPTY/FILL`、`Upgrades.SPEED/SUPERSPEED/SUPERLUMINALSPEED` 均存在。

### 待用户实测（未实测前不标通过）

1. 驱动器内**只插**该无限磁盘（同时存有物品与流体），IO 端口另一侧接储存元件；
2. **转出**：流体被搬出；**转入**：流体能被搬回（此前只测过转出，本轮必须双向都测）；
3. 同一批测试中**物品通道仍正常**，`io_port_rate` 倍率语义不变；
4. **对照**：普通流体元件行为与改动前完全一致；
5. 搬运前后两侧总数守恒，无丢物/刷物；日志无 `[AE2QoL] IO port multi-channel fan-out skipped`。

---

## 工作区决策记录 2026-09-25 (13) - fix50：万能维护仓电路板槽因 GT 5.09.54 新增校验链而全拒（回归修复）

> 未提交；产物 `build/libs/AE2-QoL-3.19.0-fix50.jar`。

### 现象

b3 实例上，万能维护仓（MTE 32000）的**电路板槽**放进不去东西：各电压电路板全部被拒；
槽位仍正常显示，**之前放进去的物品仍在槽内**；**新放置的万能维护仓同样放不进**（与存档无关）；
无任何异常日志。同一物品在 b1 实例（GT 5.09.52.594 + 本模组 fix47）上可以放入。

### 根因：GT 5.09.52 → 5.09.54 之间为 MTE 接通了一条新的物品校验链

用 `javap` 对比两版 GT 的字节码（**注意：jar 中的方法名是 SRG 名**，
`IInventory.isItemValidForSlot` 在 GT 产物里叫 `func_94041_b`，第一次比对时用 MCP 名去 grep 是无效的，
下表为修正后的结果）：

| 方法（jar 中的真实名字） | 5.09.52.594 | 5.09.54.133 |
|---|---|---|
| `MTEItemStackHandler.isItemValid(int,ItemStack)` | **不存在**（继承 MUI2 默认 `true`） | **新增** |
| `MTEHatchMaintenance.func_94041_b(int,ItemStack)` | **不存在** | **新增**（`IsAutoMaintenanceInput(stack) && super`） |
| `CommonMetaTileEntity.func_94041_b(int,ItemStack)` | 存在 | 存在 |

5.09.52 时 `MTEItemStackHandler` 只有 `getSlotLimit`，其 `isItemValid` 继承 MUI2 默认的 `true`，
因此 MUI2 槽位控件接受任何物品；5.09.54 起这条链被接通，末端对我们恒为 `false`：

1. 槽位控件：`AE2MaintenanceHatchUniversal.buildUI()` 用
   `new ModularSlot(inventoryHandler, CIRCUIT_SLOT)`（`CIRCUIT_SLOT = 0`）；
2. MUI2：`ItemSlotSH.isItemValid` → `ModularSlot.isItemValid` → `SlotItemHandler.isItemValid`
   → `ItemStackHandler.isItemValid`；
3. GT：`MetaTileEntity` 构造里 `inventoryHandler = new MTEItemStackHandler(mInventory, this)`，
   其 `isItemValid` = `mte.func_94041_b(...) || mte.isItemValidForPhantomSlot(...)`；
4. `MTEHatchMaintenance.func_94041_b`（5.09.54 新增）= `IsAutoMaintenanceInput(stack) && super...`；
   各电压电路板不是自动维护输入 → 前半段即 `false`；
5. `super`（`CommonMetaTileEntity.func_94041_b`）= `getBaseMetaTileEntity().isValidSlot(index)`，
   而 `MTEHatchMaintenance.isValidSlot` = `mAuto && GTMod.proxy.mAMHInteraction`；
   本仓两个构造函数都传 `aAuto = false` → 恒 `false`。

所以是**与物品类型无关的全拒**，与"任意物品都放不进、旧内容仍在、无异常日志"完全吻合。

### 修复

只改一个文件 `src/main/java/com/wztwzt/ae2_qof/hatch/AE2MaintenanceHatchUniversal.java`：

- 把 `getCircuitLevel()` 的物品判据抽成静态 `circuitLevelOf(ItemStack)`，让"槽位校验"与"档位读取"
  共用同一份判据，避免两处漂移；
- 新增 **`func_94041_b(int, ItemStack)`** 覆写（这是 `IInventory.isItemValidForSlot` 的 SRG 名）：
  **只对电路板槽放行本模组认得的各电压电路板**（`CIRCUIT_KEYS` 对应的 dreamcraft 电路物品），
  其余索引与物品一律交回 `super`。

> **方法名为什么是 SRG 名**：本项目编译依赖的 `libs/gregtech-*.jar` 是**未反混淆**的 GT 产物，
> MC 接口成员在其中保留 SRG 名。第一次按参考源码写成 MCP 名 `isItemValidForSlot` 时
> `compileJava` 直接报"找不到符号"（找不到可覆写的方法）——属**显式失败**，不会静默失效。
> 仓库里已有同类先例：`merged/GuiMergedTerminal.java:219` 的 `func_146977_a(Slot)`。

### 实施中纠正的一处判断（如实登记）

方案阶段曾用 MCP 名 `isItemValidForSlot` 去 `javap` 比对两版 GT，得出"5.09.54 新增
`CommonMetaTileEntity.isItemValidForSlot`"——**该结论错误**：jar 里该成员名为 `func_94041_b`，
且两版都有。修正后结论不变（新增的是 `MTEHatchMaintenance.func_94041_b` 与
`MTEItemStackHandler.isItemValid`），但**方法名与归属必须按 jar 字节码为准**，
不能拿 `reference_src` 的源码当作编译基线的真身。

### 为什么这样改能解决根因

被拒绝的位置正是第 4 步那条链的末端方法。在 `CIRCUIT_SLOT` 上返回 `true`，
等价于把该槽恢复到 5.09.52 的可用状态；其余索引仍走 `super`，GT 的自动维护仓语义、
其它槽位、以及管道自动化（本仓 `allowPutStack`/`allowPullStack` 恒 `false`）都不受影响。
该修复**与 MUI2 版本无关**（失效发生在 `isItemValid` 的返回值，不在 MUI2 控件行为）。

### 影响面与风险

- 只影响本模组这一个仓的槽位 0；GT 原版维护仓与其它机器完全不变。
- 代价：本覆写与 GT ≥ 5.09.54 的编译基线绑定（当前基线即 5.09.54.133）。若将来回退 GT 版本，
  会**编译失败**而不是静默失效。
- 若下游 `dreamcraft` 电路物品改名，`circuitLevelOf()` 与档位读取会同时失效（共用判据），
  不会出现"只坏一半"。

### 验证（已完成）

- 构建：`$env:JAVA_HOME='E:\java17'` + `.\gradlew.bat build --offline -x spotlessJavaCheck -x spotlessCheck`
  → `BUILD SUCCESSFUL`；**无管道复核进程退出码 0**（本项目的管道命令退出码不可信，按交接文档要求另跑一次）。
- 产物：`build/libs/AE2-QoL-3.19.0-fix50.jar`，1,124,645 字节。
- 解包核对：产物中 `com.wztwzt.ae2_qof.hatch.AE2MaintenanceHatchUniversal` 确实声明
  `public boolean func_94041_b(int, net.minecraft.item.ItemStack)`，**SRG 名未被重混淆改名**，
  运行期会正确覆盖 `MTEHatchMaintenance.func_94041_b`；同类的静态 `circuitLevelOf(ItemStack)` 亦已入包。
- 元数据：`gradle.properties` 与 `src/main/resources/mcmod.info` 主版本均为 `3.19.0-fix50`（内置 aeinfinitycell 仍为 `1.0.4-ae2qol`）。

### 待用户实测（未实测前不标通过）

1. 各电压电路板逐个放入 → 能放入；取出 → 能取出；
2. 放入后 GUI 里 `max` 值随电压变化（证明档位真的读到了）；
3. 存读档后槽内内容保留；
4. 放入**非**电路板物品 → 仍被拒绝（本次刻意保留的语义）；
5. 其它机器与 GT 原版维护仓无变化，无异常日志。

---

## 工作区决策记录 2026-09-25 (12) - 文档与仓库真实状态对齐（无代码变更）

> 未提交；本轮只改文档，未触碰任何 `.java`、资源或依赖。产物仍为 `build/libs/AE2-QoL-3.19.0-fix49.jar`。

### 为什么做这一轮

fix47 / fix48 / fix49 已经提交并推送（`63153ed` / `d783448` / `223c8c5`，`master` 与 `origin/master` 同步、工作树干净），
但文档层长期停在 fix49 开工前：交接文档写着"未提交、未推送"、起点 `ffe946a`、基线 beta-1，
README 的"本版变化"停在 fix43、依赖对照表还是 beta-1 时代。
下一个接手的智能体若照着这些文档干活，会得到错误的起点与错误的依赖认知。故本轮做一次纯文档对齐。

### 核实到的事实（据此改写文档）

| 项目 | 文档原写法 | 实测 |
|---|---|---|
| git 状态 | 未提交、未推送；HEAD `ffe946a` | `63153ed`/`d783448`/`223c8c5` 已提交并推送，工作树干净 |
| 产物 | `AE2-QoL-3.19.0-fix45/47.jar` 等 | `build/libs/` 只有 fix49 三件（含 `-dev`/`-sources`） |
| 依赖 | AE2 977 / GT 5.09.52.594 / NEI 2.8.19 / MUI2 2.3.73 / NEE 1.7.14 / GTNL pre1 / PH p2.0p8 / BQ 3.8.70 | 已全部升到 b3（AE2 1050 / GT 5.09.54.133 / NEI 2.8.130 / AE2FC 1.5.106 / MUI2 2.3.88 / NEE 1.7.41 / GTNL 0.2.7-pre3 / PH 0.2.0p24 / BQ 3.8.84 / TE 1.7.60 / Avaritia 1.99 / GuideNH 1.3.29） |
| Mixin 数量 | MOD_MAP 列 15 条、mixin_notes 列 22 条 | `mixins.ae2_qof.json` 实为 **29 条** |
| v7 材质 | "方案 P：GT 图标队列" | 实为**方案 B**：`MixinTextureMap` 在 `registerIcons()` 尾部补注册 |
| 历史日志 | 根目录 4 个 `build_compile*.log` 为保留项 | 已随 `63153ed` 清理并入库，不再存在 |

### 如实登记：fix42~fix46 没有独立 commit

fix42（Tooltip 单入口）、fix43（覆盖板堆叠 64）、fix44/fix45（v7 材质方案 B）、fix46（机器透明修复）
的业务改动**没有各自成 commit**，而是与 fix47 一起并入 `63153ed`。
这与项目约定"一个功能/bug 一个 commit、代码与文档与版本号放同一个 commit"不符。
本轮只做记录，**不重写历史、不拆分既有提交**；后续每轮请严格一次修复一个 commit。

### 本轮修改的文档

- `docs/AGENT_CHECKPOINT.md`：会话元数据（改为当前平台/模型、起点 `223c8c5`）、项目基线改 b3/fix49、
  新增本轮完成条目、第四节提交状态、第五节待办与实测项、第六节约束第 2/8 条、
  第七节 v7"现行做法"注记、第八节版本状态/F22 根因/协作环境、第九节本轮日志、第十/十一节后置说明、使用说明。
- `README.md` / `README.en.md`：`本版变化` 由 fix43 改为 fix49（并压缩列出 fix43~fix48 累积变更）；
  依赖对照表全量更新为 b3 版本；验证边界补充"fix44 之后无游戏内验收记录"。
- `docs/MOD_MAP.md`：v7 描述改方案 B；Mixin 表补全为 29 条；新增 `ItemIdentity`、
  `WirelessEnergyTransfer`、F22 终端、F16 任务检测器、F11 石英刀、F17 无限元件等定位行；
  修正 F12 的入口描述（`client/event/KeyInputHandler`，不是 `MixinGuiRecipe`）；外部参考目录改 `reference_src_290b3`。
- `docs/mixin_notes.md`：基线改 b3/rv3-beta-1050；新增"上传取物/材质/GT 注册与迁移"6 条清单；
  已知风险补充 API 变动、MTE 数字 ID 独占、图集"sprite 0×0 = 透明"三条；汇总表对齐 29 条。
- `docs/GTNH-构建与代码参考.md`：第五节"本项目配置"由模板占位值改为真实取值。
- `docs/GTNH-迁移移植指南.md`：Mixin 适配基线改 b3。
- `docs/v7-材质方案结论档案.md`：第十节加注——实例路径与基线已变（b3 实例），其余结论仍有效。

### 未做的事（明确边界）

- 未编译、未运行游戏、未部署、未提交、未推送；未改任何 `.java`/资源/依赖。
- **不改** fix41 全功能审查 A01–A19 的状态列：A13/A14/A15 虽有代码落地（`util/ItemIdentity`），
  但既未回填报告、也未实测，不得据此宣称已修复。
- 历史文档（`docs/mcp-full-function-audit-fix41.md`、`docs/mcp-tooltip-duplicate-investigation.md`、
  `docs/SINGLEPLAYER_TEST_SCRIPT.md`、`docs/v7-材质任务全程记录-2026-09-18.md`）按其记录的时点保留原貌。

---

## 工作区决策记录 2026-09-21 (11) - fix49：依赖全量对齐 GTNH 2.9.0-beta-3 实机版本

> 未提交、未推送；产物 `build/libs/AE2-QoL-3.19.0-fix49.jar`。

### 背景

fix48 已把文档基线切到 290b3，但**编译依赖仍停留在 beta-1 时代**——
此前只是"能跑"，并未真正对齐 b3 的 API。本轮把全部依赖升到 b3 实机版本，
让编译期就能暴露 API 断裂（而非等到游戏里才炸）。

### 依赖升级对照（13 项，12 项有变化）

| 依赖 | 原（b1 时代） | 现（b3 实机） |
|---|---|---|
| AE2 | rv3-beta-977 | **rv3-beta-1050** |
| AE2FluidCraft | 1.5.88-gtnh | **1.5.106-gtnh** |
| NEI | 2.8.19-GTNH | **2.8.130-GTNH** |
| GT 本体 | 5.09.52.594 | **5.09.54.133** |
| BetterQuesting | 3.8.70-GTNH | **3.8.84-GTNH** |
| ThaumicEnergistics | 1.7.53-GTNH | **1.7.60-GTNH** |
| Avaritia | 1.97 | **1.99** |
| GuideNH | 1.3.5 | **1.3.29** |
| NotEnoughEnergistics | 1.7.14 | **1.7.41** |
| GTNotLeisure | 0.2.7-pre1 | **0.2.7-pre3** |
| ModularUI2 | 2.3.73 | **2.3.88** |
| ProgrammableHatches | 0.2.0p8 | **0.2.0p24** |
| StructureLib | 1.4.42 | 1.4.42（本就一致） |

本地 jar 依赖已放入 `libs/` 并更新 `dependencies.gradle`；
Maven 依赖直接用缓存中的 b3 版本坐标。

### 升级后暴露并修复的 API 断裂（6 处，4 个文件）

这正是本轮升级的价值——这些断裂在旧依赖下是隐性的。

1. **`RenderBlockExIOPort` / `RenderBlockQuestDetector`**
   AE2 1050 把 `BlockIOPort.getRenderer()` 的返回类型由 `BaseBlockRender<?,?>` 收窄为
   具体的 `RenderIOPort`，原继承 `BaseBlockRender` 的写法不再合法。
   改为继承 `RenderIOPort`，但**渲染仍走 `BaseBlockRender` 通用路径**以保持既有外观。
   注意 `TileQuestDetector` 继承 `AENetworkTile` 而非 `TileIOPort`，
   不能套用 `RenderIOPort` 的 IO 端口专用逻辑（其内部会取 `TileIOPort.getUp()`）。

2. **`ClientProxy.applyClientSwap`**
   AE2 1050 移除了 `ContainerPatternTerm.outputSlotsClient` 数组字段，
   改由 `outputsSync`（`AEStackInventorySyncHandler`）统一同步。
   现改为：仍通过反射读取私有 `outputs` 拿到底层 `IAEStackInventory`，
   然后直接用 `putAEStackInSlot` 写入，槽位长度取自 `getSizeInventory()`。

3. **`ContainerMergedTerminal`（2 处）**
   AE2 1050 把 `IInterfaceViewable.getNameSuffix()` 的返回类型由 `String` 改为
   `IChatComponent`（为在客户端按本地语言翻译后缀）。
   新增私有 `serializeSuffix(IChatComponent)`，与 AE2 `ContainerInterfaceTerminal.serializeSuffix`
   行为一致（null 保持 null），序列化后再交给签名未变的
   `PacketInterfaceTerminalUpdate.addRenamedEntry/setSuffix`。

### 验证

- `gradlew compileJava` 与 `build`（Java 17、offline）均 `BUILD SUCCESSFUL`；
- `gradlew dependencies` 确认实际解析到 rv3-beta-1050 / 5.09.54.133 / 2.8.130 / 1.5.106 / 2.3.88 等 b3 版本；
- 与升级前成功构建日志比对，`Unable to locate obfuscation mapping` 警告数量一致（27 条），
  属于既有现象，非本轮引入。

---

## 工作区决策记录 2026-09-20 (10) - fix48：MTE ID 让位 fissionevolved + 旧存档自动迁移 + 适配 290b3

> 未提交、未推送；产物 `build/libs/AE2-QoL-3.19.0-fix48.jar`。
> 基线由 GTNH `2.9.0-beta-1` 切换为 **`2.9.0-beta-3`**。

### 问题（b3 日志实据）

```
[AE2QoL] StockMonitorTerminal registration FAILED: MetaTileEntity id 32101 is already occupied!
         Existing MTE is fissionevolved.colossal_fission_reactor_controller(com.shenfnx.fissionevolved.MTEColossalFissionReactor).
[AE2QoL] AdaptiveNetTerminal registration FAILED: MetaTileEntity id 32100 is already occupied!
         Existing MTE is fissionevolved.fission_reactor_controller(com.shenfnx.fissionevolved.MTEFissionReactor).
```

fissionevolved 0.1.1 的 `Config.java` 默认值即 `32100`/`32101`，属稳定占用。
两个终端因此完全无法注册（b3 `metatileentity.csv` 4606 条记录中查无此二者）。

### 处理：AE2-QoL 退让号段

| 用途 | 旧 ID | 新 ID |
|---|---|---|
| 自适应电网终端 AdaptiveNetTerminal | 32100 | **32106** |
| 库存统计终端 StockMonitorTerminal | 32101 | **32107** |

依据 b3 `docs/dumps/metatileentity.csv` 全表核对，32106/32107 均无占用；
并与既有 32102～32105、32110/32111 连成整块，同时避开 GTNL 写死的 32301~32331、32350~32377。

### 旧存档自动迁移（本次关键）

GT 存档只记录 MTE 数字 ID（NBT `mID`），不记类名。直接换号会让旧存档里已摆放的终端
被当成 fission 的机器加载，其配置（`ae2qolNF` 频率 / `ae2qolVT` 电压 / `ae2qolHT*`+`ae2qolHA*` 配对表）
将在下次保存时丢失——即「终端消失、频率丢失、全基地子仓解绑」。

新增 `mixin/gt/MixinBaseMetaTileEntityIdMigration.java`：

- 注入 `BaseMetaTileEntity.setInitialValuesAsNBT(NBTTagCompound, short)` 的 `HEAD`（`remap = false`）；
- 判定：`mID` 为 32100/32101 **且** NBT 含本模组专属键（`ae2qolNO`/`ae2qolNF`/`ae2qolVT`）；
- 动作：改写 `mID` 为新号后交回原逻辑，配置原样保留，对玩家无感。

fissionevolved 的 NBT 键为 `Fission*` 前缀，与本模组 `ae2qol*` 互不相交，不会误迁移。

### 存档影响面核实（逐区块解析 NBT）

| 存档 | 32100 | 32101 | 终端物品 |
|---|---|---|---|
| b3 `World` | 1 台（主世界 49,29,44） | 0 | 无 |
| b3 `新的世界` | 0 | 0 | 无 |
| b1 `world(1)` | 1 台 | 0 | 无 |

两存档均无携带旧 ID 的物品，故无需处理物品栏/箱子/AE 存储残留。

### 文档同步

- `docs/MTE_ID冲突说明.md` 重写为「已解决 + 新号段 + 迁移说明 + 影响面核实」；
- `README.md`/`README.en.md`：版本 fix48、基线 beta-3、终端 ID 32106/32107；
- `guidenh` 中英 `adaptive_grid.md` 的终端 ID 同步；
- 根目录与 `src/main/resources` 的 `mixins.ae2_qof.json` 同步注册新 Mixin。

### 验证

- `gradlew compileJava` + `build`（Java 17、offline）均 `BUILD SUCCESSFUL`；
- 解包产物核对：新 Mixin class 已入包，且 Minecraft 成员引用已重混淆
  （`func_74762_e`/`func_74768_a`/`func_74764_b`），运行期不会静默失效。
- 迁移前已备份存档至 `World_bak_before_id_migration`（445 MB）。

---

## 工作区决策记录 2026-09-20 (9) - fix47：世界中键取物的「可合成即打开下单页」

> 未提交、未推送；产物 `build/libs/AE2-QoL-3.19.0-fix47.jar`。

### 需求

对着**世界里的方块**按鼠标中键（AE2 原生 pick-block）时：

| 情况 | 改动前 | 改动后 |
|---|---|---|
| 背包里已有该物品 | 原版切槽 / 从 ME 补齐 | 不变 |
| 网络有存量 | 取到手上 | 不变 |
| 网络没存量、**有合成样板** | 完全没反应 | **打开「要合成多少个」界面** |
| 网络没存量、也没样板 | 完全没反应 | 不变 |

只打开数量输入界面，不会代为下单；玩家仍需自己填数量并点确认。

### 实现

- 新增 `mixin/ae/MixinPacketPickBlock.java`，注入 AE2 `PacketPickBlock.serverPacketData` 的 `HEAD`
  （`remap = false`，方法名按生产字节码写成完整描述符形式）。
- 判定顺序刻意做成「能不管就不管」，除目标情况外一律放行给原版：
  解析不出物品 → 放行；背包已有同物品 → 放行；没有可用无线终端 → 放行（保留原版「未找到终端」提示）；
  网络还有存量 → 放行；剩下「没存量 + 有样板」才接管并 `cancel()`。
- 被点物品取自 `PacketPickBlock.pickedBlock` 私有字段，用反射读取（取不到就放行原版），
  避免字段改名导致 Mixin 应用期硬失败。
- 开界面逻辑抽到 `ServerTerminalHelper.openCraftAmountIfCraftable(...)`，与既有 NEI 中键下单
  `RequestCraftingPacket` 共用同一段代码，消除重复实现。
- 新增 `ServerTerminalHelper.hasNetworkStock(...)`：只做 `SIMULATE` 读取、不经耗电判定，
  避免「终端没电」被误判成「网络没存量」而弹出合成界面。
- 终端查找顺序对齐 AE2 原版（先饰品栏 Baubles、再主背包），并把饰品栏槽位换算为 AE2 的
  虚拟索引 `100012 + i`；开界面用的槽位直接取「已解析终端自身的槽位」。
  这两点确保「校验样板的网络」与「界面里实际操作的网络」始终是同一个终端——
  玩家同时带两个绑定不同网络的终端时才不会错判。
- 已在 `gui.craftAmount` 中时直接返回成功、不重复打开：界面弹出有延迟，点击过快可能在
  界面出现前连发包，重复打开会清空玩家已填的数量。
- 整个注入体用 try/catch 包裹，任何异常都退化为「放行原版」，不会冒泡到网络线程。

### 不改动的部分

- 不改材质相关代码；不改 NEI 面板中键那条链路（`MixinPanelWidgetClick`）。
- 不自动替玩家点「开始合成」。

### 验证

- `gradlew compileJava` + `gradlew build`（Java 17、`--offline`）均 `BUILD SUCCESSFUL`。
- 已解包产物核对：新 Mixin class 已入包；反编译确认 Minecraft 成员引用已重混淆为
  `field_71071_by` / `field_70462_a` / `func_77969_a` / `func_77970_a`，运行期不会静默失效。
- 版本号、`mcmod.info`、README 同步 `3.19.0-fix47`。

### 线程说明（复核结论）

已查 FML 1.7.10 字节码：`FMLEventChannel.fireRead` → `EventBus.post(ServerCustomPacketEvent)`，
与 AE2 原版取物在同一调用上下文；本注入做的又是原版逻辑的子集（读背包、模拟取物、查样板、开界面），
因此不额外归队线程，行为与原版一致。

---

## 工作区决策记录 2026-09-19 (8) - fix46：修复方案 B「装包后机器变透明」

> 未提交、未推送；产物 `build/libs/AE2-QoL-3.19.0-fix46.jar`。

### 现象

用户部署 fix45 并启用完整 25 张资源包后，机器方块**变成透明（渲染不出来）**；
不装资源包时正常显示 GT 原版外观。

### 根因（实据）

用户 14:46 那次游戏日志中 25 张贴图全部输出：

```
[AE2QoL-TEX] getIcon HIT gregtech:blocks/ae2qol/universal_maintenance_hatch/TOP UV=[0.0,0.0]-[0.0,0.0]
```

UV 宽度与高度都是 0，说明拿到的是**从未被装订进图集**的空 sprite（尺寸 0×0），
渲染出来即为透明。资源包本身无问题：25 张 PNG 均为 16×16、全不透明、路径正确。

代码根因：`MixinTextureMap` 里用了「只注册一次」的静态开关。而 `TextureMap.registerIcons()`
开头会 `mapRegisteredSprites.clear()` 清空整张清单，且方块图集在启动期会经历多次
`registerIcons()`（构造器一次、首次 `loadTextureAtlas` 一次且 `skipFirst` 跳过装载、
之后每次 `refreshResources()` 再一次）。只注册一次 ⇒ 真正装载的那一轮清单里没有这 25 条 ⇒
sprite 永远是 0×0。

### 修复

- 删除 `ae2qol$v7Registered` 开关，改为**每次 `registerIcons()` 都补注册**，与
  `registerIcons()` 自身的 clear/重建语义对齐。
- `ModTextures` 增加退化 UV 兜底：`getMaxU()/getMaxV()` 均为 0 时判定 sprite 未装订，
  回退 GT 机箱而非返回空 sprite（避免再次出现透明）。
- 兜底图标改为多级安全取值（机箱 → 固体钢机箱 → 原版石头），保证任何情况下都不返回 null；
  1.7.10 的 GT 渲染器拿到 null icon 会提前 return 且不关闭 Tessellator，
  下一帧抛 `Already tesselating!` 崩溃。
- 版本号、`mcmod.info`、README 同步 `3.19.0-fix46`。

### 验证

- 完整离线构建 `BUILD SUCCESSFUL`。
- 待用户在游戏内实测：装完整资源包后 8 台机器应正常显示分面贴图；
  日志中 `getIcon HIT` 的 UV 应互不相同且非 0。

---

## 工作区决策记录 2026-09-19 (7) - fix45：材质方案 B 落地 + NEI 捕获修复

> 未提交、未推送；产物 `build/libs/AE2-QoL-3.19.0-fix45.jar`（1,119,638 B，14:32 构建）。

### 用户决策

- 材质选定方案 B：Mixin 注入原版方块图集，保留 FRONT/TOP/SIDE 分面。
- NEI 配方捕获挂空补丁必须修复。
- 维护仓因 R2 覆层丢发光层、开关无效，回归 GT 原有状态逻辑。

### 本轮改动

- 新增 `client/MixinTextureMap`：在方块图集 `registerIcons()` 尾部补注册 25 张 v7 路径；
  注册成功的图集图标回填到 `ModTextures.registerBaked(...)`。
- `ModTextures` 渲染端改为优先读取 Mixin 回填图标；旧 stitch 事件通道保留但不再使用。
- `AE2MaintenanceHatchUniversal` 删除无条件覆层，恢复 GT 发光/启用状态贴图；
  `v7_textures` 开启时使用自有分面贴图，关闭或资源不可达时完全回到 GT 默认。
- `MixinGuiRecipe` 同时注入 MCP 名 `updateScreen` 与运行时名 `func_73876_c`，
  修复生产环境 NEI 当前配方捕获注入挂空。
- 版本号与 `mcmod.info` 同步为 `3.19.0-fix45`。

### 预期行为

- 使用 `AE2QoL-v7-resourcepack.zip` 并置顶：8 台机器按三面分色渲染。
- 不使用该包：自动模式回退 GT 默认外观；`v7_textures=off` 强制回退。
- 不再覆盖 GT 原版维护仓共用覆层。

### 待用户实测

- 加包/不加包、`auto/on/off` 三种开关组合；
- 观察日志 `[AE2QoL-TEX] getIcon HIT` 的 UV 是否互不相同；
- 确认维护仓发光与启用状态是否恢复。

---

## 工作区决策记录 2026-09-19 (6) - 方案 R2：覆层同名覆盖（首次成功渲染 v7 图案，面位待修正）

> 未发布、未提交、未推送。用户选定：先只跑通万能维护仓一台。

### 实测结果（用户反馈）

- **装 `AE2QoL-v7-overlay-test.zip` 后，万能维护仓的图案变了** —— 这是 8 轮排查以来 **v7 素材首次真正渲染到机器上**，证明「覆层同名覆盖」机制**确实可行**。
- 问题：**只有正面变了，而且出现的面位不对（用户描述「这个正面应该是底面」）**。

### 根因（对照 GT 源码确认）

反编译 `MTEHatchMaintenance.getTexturesActive/Inactive`，GT 自己的写法是：

```java
TextureFactory.builder()
    .addIcon(Textures.BlockIcons.OVERLAY_AUTOMAINTENANCE)
    .extFacing()          // ← 关键：负责覆层的朝向/面位分配
    .build()
```

而本 mod 之前写的是 `TextureFactory.of(OVERLAY_AUTOMAINTENANCE)` —— **漏了 `.extFacing()`**，覆层朝向信息丢失 → 被贴到默认面（即用户看到的错误面位）。此外还**叠了三张覆层**（FRONT/TOP/SIDE），实际是三个覆层叠加。

### 本轮改动

- `hatch/AE2MaintenanceHatchUniversal.java`：
  - `getTexture(...)` 改为直接 `return super.getTexture(...)`（不注册任何新图标）。
  - 新增 `v7Overlays(aBaseTexture)`，按 GT 原写法构建：`builder().addIcon(OVERLAY_AUTOMAINTENANCE).extFacing().build()`，**只用一张图**。
  - `getTexturesActive`/`getTexturesInactive` 均委托 `v7Overlays`。
- `util/ModTextures.java` / `client/render/V7TextureStitchHandler.java`：本轮未再改动（方案 R 版保留，8 台机器的 `front/top/side/bottom` 调用仍在，但**对万能维护仓已不生效**）。
- 资源包新增 `AE2QoL-v7-overlay-test.zip`：覆盖 GT 覆层路径 `assets/gregtech/textures/blocks/iconsets/OVERLAY_AUTOMAINTENANCE{,_IDLE,_GLOW}.png`。

### 产物与部署

- `build/libs/AE2-QoL-3.19.0-fix44.jar`（1,117,273 B，11:00 构建），`BUILD SUCCESSFUL`；字节码核对 `builder→addIcon→extFacing→build` 调用链完整。
- `AE2QoL-v7-overlay-test.zip`（2,733 B，零反斜杠）。
- 两者均已部署到 GTNH 实例。

### ⚠️ 方案层面的重要结论（影响后续所有决策）

**GT 覆层机制不支持「分面」。** `OVERLAY_*` 是整体贴附、由 `extFacing()` 决定朝向，
不存在「这个覆层只管正面、那个只管顶面」的概念。

因此 v7 的 **FRONT / TOP / SIDE 三张不同设计，在覆层方案下无法分别呈现**。可选路径：

| 方案 | 效果 | 代价 |
|---|---|---|
| **A. 每台机器挑 1 张 v7 图做整机覆层** | 整机统一图案，最贴近 Modernity | 放弃 v7 的分面设计 |
| **B. Mixin 注入图集** | 保留分面 + 不影响 GT 其他机器 | 改动更深，需对 GTNH 2.9 + Angelica 调；这是之前提过的「方案 2」 |

### 已知副作用（用户此前已确认接受）

`OVERLAY_AUTOMAINTENANCE` 是 **GT 原版维护仓也在用**的覆层 —— 装包后
**GT 原版维护仓外观也会一起变成 v7**。不装包时两者都是 GT 原样，无差异。

### 下次进游戏判读

- **不装 overlay-test 包** → 万能维护仓应为 GT 原版外观（验证「不加包无影响」）。
- **装包 + 列表置顶** → 图案应贴在**正确的面**（对比上次的错误面位）。
- 需回报：**图案出现在哪一面？整机统一还是只有一面？** 据此决定走 A 还是 B。

---


## 工作区决策记录 2026-09-19 (5) - 方案 R：改挂 gregtech 命名空间 + ae2qol 子目录（对标 Modernity 做法）

> 未发布、未提交、未推送。用户选定方案 R：贴图放 `assets/gregtech/textures/blocks/ae2qol/<机器名>/`，代码用 gt 命名空间引用，只影响本 mod 这 8 台机器。

### 决策依据：对比其他材质包（用户建议「看看别的材质包怎么搞的」直接破案）

实测对比 Modernity-GTNH-2026-09-07（同环境正常显示）：

| | Modernity | 改前的我们 |
|---|---|---|
| 贴图位置 | `assets/**gregtech**/textures/blocks/basicmachines/<机器>/OVERLAY_*.png` | `assets/**ae2_qof**/textures/blocks/machine/*.png` |
| 覆盖对象 | **GT 已有、代码已引用的路径** | 全新路径，需注册 |
| 是否注册 | **不注册**，纯文件同名覆盖 | 需注册 → 撞 sBlockIcons 时序 → missingno |

已排除的三个候选原因（均有实测数据）：**不是图太多**（Modernity 有 4433 张 PNG、每机器 34 张）；**不是「一张图含六面」**（它同样每面独立 16×16）；**不是色彩格式**（它含 932 张 RGBA 真彩 16×16，同样正常）。

### 本轮改动

- `util/ModTextures.java`：
  - `BASE` 由 `ae2_qof:blocks/machine/` → **`gregtech:blocks/ae2qol/`**；新增 `F_FRONT/F_TOP/F_SIDE`（`/FRONT`、`/TOP`、`/SIDE`）与 `SHARED_BOTTOM`（`gregtech:blocks/ae2qol/_shared/BOTTOM`）。
  - **弃用 GT 队列通道**：移除 `GTCustomBlockIconContainer` 调用；`GtFallbackContainer` → **`StitchedContainer`**（只认当前 atlas 注册结果，取不到则兜底 GT 机箱图标，保证非 null）。
  - `init()` 改为仅预创建容器（不再入队）；面级方法改为 `front(name)/top(name)/side(name)/bottom()`；`firstMissing`/`checkAllResourcesReachable` 同步改到新路径结构。
- `client/render/V7TextureStitchHandler.java`：注册路径同步改为 `<机器名>/FRONT|TOP|SIDE` + `_shared/BOTTOM`。
- **8 个机器类**统一改调新 API（32 处替换 + 清理 8 行无用 `base` 变量）：改用 `ModTextures.front/top/side/bottom`，零 `ModTextures.tex(` 残留。

### 资源包结构（重建）

```
pack.mcmeta
assets/gregtech/textures/blocks/ae2qol/<8 个机器名>/FRONT.png | TOP.png | SIDE.png
assets/gregtech/textures/blocks/ae2qol/_shared/BOTTOM.png
```

- 产物：`AE2QoL-v7-resourcepack.zip`（17,887 B，已生成于交付目录），**zip 条目零反斜杠**（逐条解析中央目录核实），8×FRONT + 8×TOP + 8×SIDE + 1×BOTTOM + pack.mcmeta。
- mod jar：`build/libs/AE2-QoL-3.19.0-fix44.jar`（1,116,067 B，09:55），`BUILD SUCCESSFUL`；反编译确认常量已是 `gregtech:blocks/ae2qol/`、`StitchedContainer` 已取代 `GtFallbackContainer`。
- 部署：jar → 实例 `mods/`；资源包 → 实例 `resourcepacks/`（均 09:55）。

### 下次进游戏判读（本方案成否的判定点）

- `stitch(Pre) done: registered=25 failed=0` → 当前 atlas 注册成功（**前提：资源包已启用并拖到列表顶部**）。
- `getIcon STITCHED <path> UV=[...]` 且**各贴图 UV 互不相同** → **成功**（此前 25 张 UV 完全相同 = missingno 的紫黑症状应消失）。
- 若仍 `NOT-STITCHED` → 当前 atlas 上注册失败，需查资源包启用状态与事件触发。

---


## 工作区决策记录 2026-09-19 (4) - UV 实锤：GT 的 sBlockIcons atlas 早于资源包，改用当前活动 atlas

> 未发布、未提交、未推送。用户实测：`isReady()=true`、图标名/尺寸全对，但**仍紫黑**；UV 诊断给出决定性证据。

### 决定性证据（UV 全部相同）

```
casing_side                       UV=[0.17187744,0.5273462]-[0.1757788,0.53124756]
universal_maintenance_hatch       UV=[0.17187744,0.5273462]-[0.1757788,0.53124756]
universal_maintenance_hatch_top   UV=[0.17187744,0.5273462]-[0.1757788,0.53124756]
wireless_energy_input_top         UV=[0.17187744,0.5273462]-[0.1757788,0.53124756]
adaptive_net_terminal[_top|_side] UV=[0.17187744,0.5273462]-[0.1757788,0.53124756]
```

- **25 张不同的贴图，UV 完全相同** → 全部指向 atlas 中同一个格子。
- UV 宽度 `0.1757788 - 0.17187744 = 0.0039 ≈ 1/256`，为 16px / 4096px atlas 的单格尺寸。
- 即：`registerIcon` 返回的是 **missingno 占位 sprite**（缺失纹理），而非我们的贴图 → 渲染即紫黑。

### 根因（终于定位）

`GTCustomBlockIconContainer.run()` 注册进的是 `GregTechAPI.sBlockIcons`——**GT 在 `registerBlockIcons` 阶段绑定的那个 atlas 实例**，该阶段**早于资源包参与 atlas 重建**。本 mod 的 PNG 来自资源包，在那个旧 map 中不存在，`registerIcon` 一律返回 missingno。

这也解释了「GT++ 正常而本 mod 不行」：GT++ 的贴图在 mod jar 内、在 `registerBlockIcons` 之前已加载，走的同一个 map 且能找到；而资源包贴图晚于该阶段。

**同时解释了此前所有现象**：icon 非 null（拿到的是 missingno，非 null）、名字正确（注册名回填）、尺寸 16x16（missingno 也是 16x16）——所以此前「icon 正常」的判断是被 missingno 误导的。

### 本轮改动（最终修复）

- **新增** `client/render/V7TextureStitchHandler.java`：监听 `TextureStitchEvent.Pre`（方块图集，textureType==0），用**当前活动 atlas**（`event.map`）注册全部 25 张，写入 `ModTextures.STITCHED`。该 map 已纳入资源包，能拿到带正确 UV 的 sprite。
- `util/ModTextures.java`：
  - 新增 `STITCHED` map 与 `registerStitched`/`hasStitched`。
  - `GtFallbackContainer.getIcon()` 改为三段优先：**STITCHED（正确 UV）→ GT mIcon（保底非 null）→ GT 机箱图标**；诊断标签相应改为 `getIcon STITCHED` / `GT-ONLY` / `NULL`。
  - 类注释更新，写明「GT 队列单通道不可用」的原因。
- `CommonProxy.init()`：接入 `V7TextureStitchHandler.init()`。

### 产物与部署

- 产物：`build/libs/AE2-QoL-3.19.0-fix44.jar`（1,117,991 B，2026-09-19 09:40 构建）。
- 验证：`gradlew build` → **BUILD SUCCESSFUL**（16s），无 error；jar 内确认含 `V7TextureStitchHandler.class`。
- 部署：已覆盖复制到 GTNH 实例 `mods/`（1,117,991 B，09:40）。

### 下次进游戏判读

- `stitch(Pre) done: registered=25 failed=0` → 当前 atlas 注册成功（前提：资源包已启用）。
- `getIcon STITCHED <path> -> ... UV=[...]` 且**各贴图 UV 互不相同** → 修复成功，材质应正常显示。
- 若仍出现 `getIcon GT-ONLY ...` → 说明 STITCHED 为空（当前 atlas 上注册失败），需查资源包是否启用 / 事件是否触发。

---


## 工作区决策记录 2026-09-19 (3) - 资源包链路全通，紫黑收敛到 UV 层（UV 诊断）

> 未发布、未提交、未推送。用户实测：`isReady()=true`、25 张全可读、`getIcon HIT` 全部正常，**但仍紫黑**。

### 实测日志（决定性证据）

```
[09:25:51] resource check enabled (postInit reached)
[09:27:53] isReady()=true (25 png all reachable)                  ← 资源层完全通过
[09:27:53] getIcon HIT ae2_qof:blocks/machine/casing_side
             -> name=ae2_qof:blocks/machine/casing_side size=16x16 ← 图标名正确、尺寸正常
[09:27:55] getIcon HIT ae2_qof:blocks/machine/wireless_energy_input ...
[09:27:58] getIcon HIT ae2_qof:blocks/machine/universal_maintenance_hatch[_top|_side] ...
```

### 结论：三个前置环节全部排除

1. **资源可达性** —— `isReady()=true`，25 张 PNG 全部读到（含 PNG 魔数校验通过）。
2. **GT 队列注册** —— `GTCustomBlockIconContainer.run()` 字节码确认执行 `sBlockIcons.registerIcon(mIconName)` 并写入 `mIcon`；日志显示 `mIcon` **非 null**、`getIconName()` 返回正确路径、尺寸 **16x16**（非 0x0、非 missingno）。
3. **渲染取用** —— `getIcon HIT` 由 `Chunk Render Task Executor` 打印，说明 GT 渲染器确实取到了我们的 IIcon。

三项全通过而仍紫黑 → **问题只剩 UV 分配层**：IIcon 对象存在且数据正常，但其 `getMinU/getMaxU/getMinV/getMaxV` 未能指向 atlas 中的有效区域，渲染取到 atlas 空白/错误位置。这与第 4 轮「resource OK + getIcon HIT 16x16 仍紫黑」的观测一致，当时未能证实，现在链条已补齐。

### 本轮改动（纯诊断，未改逻辑）

- `util/ModTextures.java`：`getIcon()` 的命中日志增加 **UV 坐标输出**（`getMinU/getMaxU/getMinV/getMaxV`），用于证实/证伪 UV 未分配；新增 `HIT_LOGED` 去重集合。
- 产物：`build/libs/AE2-QoL-3.19.0-fix44.jar`（1,115,909 B，09:31 构建），`BUILD SUCCESSFUL`，已部署实例。

### 下次判读（决定最终修复方向）

- 若 UV 为 `0.0,0.0-0.0,0.0` 或全 0 区域 → **实锤 UV 未分配**。修复方向：不再依赖 `sBlockIcons`（GT 在 registerBlockIcons 阶段的 atlas bound），改为在 `TextureStitchEvent.Post` 之后注册，或直接用 `TextureAtlasSprite`/自持 `TextureMap`。
- 若 UV 是合理非零值（如 `0.125,0.25-0.1875,0.3125`）→ UV 正常，紫黑另有原因（需查 GT 渲染时的 GL 状态 / `renderFaceYNeg` 的 Tessellator 与纹理绑定），方向转向渲染管线。

---


## 工作区决策记录 2026-09-19 (2) - 实测：回退通过；「装包无变化」= isReady 缓存 false（fix44 二次修复）

> 未发布、未提交、未推送。用户实测：**不装包已恢复 GT 默认外观（回退验收通过）**；但启用资源包后机器外观无变化。

### 实测日志（`fml-client-latest.log`，修复前）

```
[09:02:52] init(): forceMode=auto, containers queued        ← 25 个 GT 容器全部入队
[09:03:20] resource check enabled (postInit reached)        ← postInit 钩子生效
[09:04:46] isReady()=false (all 25 png checked)             ← 进世界时判定为不可用
```

- `options.txt` 中 `resourcePacks` 已包含 `AE2QoL-v7-resourcepack.zip`（列于**最末位**）。
- 实例内该 zip 内容完好：`pack.mcmeta` 在、27 张 PNG 在。

### 根因

1. **`isReady()` 永久缓存 false（主因）**：旧实现用 `if (ready == null)` 判定后即永久缓存，**false 也被锁死**。资源包在**进入世界时会再次 reload**，而首次判定发生在资源尚未就绪的时刻（09:03:20 允许判定，09:04:46 进世界时才首次询问），一旦判成 false 就再不会重算 → 表现为「装了材质包也没变化」。
2. **资源包优先级最低（次要，待用户操作）**：`AE2QoL-v7-resourcepack.zip` 位于 `resourcePacks` 列表末尾，Minecraft 1.7.10 中列表越靠后优先级越低，会被 `Modernity-GTNH-*` 等包覆盖。

### 本轮改动

- `util/ModTextures.java`：
  - `isReady()` 改为 **只缓存 true**（`if (ready != null && ready)` 提前返回）；false 每次重查，代价三次 `getResource` 调用，可忽略。
  - 新增 `firstMissing()`：返回第一个不可读贴图路径，`isReady()=false` 时打印该路径，便于下次直接定位是「哪张读不到」还是「全都读不到」。
  - 更新 `isReady` javadoc，写明「只缓存 true」的原因。

### 产物与部署

- 产物：`build/libs/AE2-QoL-3.19.0-fix44.jar`（1,115,402 B，2026-09-19 09:08 构建）。
- 验证：`gradlew build --rerun-tasks` → **BUILD SUCCESSFUL**（31s），无 error。
- 部署：已覆盖复制到 GTNH 实例 `mods/`（1,115,402 B，09:08）。

### 下次进游戏判读

- **务必先把 `AE2QoL-v7-resourcepack.zip` 在 Resource Packs 界面拖到列表最顶部**（最高优先级），这步不做则大概率仍无变化。
- `isReady()=true (25 png all reachable)` → 判定成功，v7 应显示。
- `isReady()=false, first missing: ae2_qof:blocks/machine/xxx` → 按打印的路径定位是包未生效还是个别缺失。
- 若全部可读（true）但仍显示默认外观，则问题收敛到 **GT 图标队列入队时机**（`ModTextures.init()` 位于 FMLInitialization，`sGTBlockIconload` 可能已 flush），下一步把入队前移到 `preInit()` 末尾。

---



> 未发布、未提交、未推送。用户实测：**不加材质包紫黑，加了也紫黑**——即「回退到改材质之前」根本没生效。

### 根因（代码实锤 + 实例核对）

1. **`isReady()` 误判为 true（主因）**：旧实现只探 `MACHINES[0]`（universal_maintenance_hatch）一张 PNG，且在 `init()` 阶段探一次就永久缓存（`if (ready == null)`）。资源管理器处于 reload 中间态时可能拿到兜底资源而不抛异常，判定成「可达」→ 8 台机器全部走 v7 分支 → 实际 PNG 不可读 → **不论加不加材质包都紫黑**。
2. **实测核对结果**：
   - GTNH 实例 `resourcepacks` 内 `AE2QoL-v7-resourcepack.zip` **存在且完全正常**——25 张 PNG 路径正斜杠、`pack.mcmeta` 齐全，**此前「zip 反斜杠」的根因在本包上已不复现**；
   - 部署 jar 内 **0 张 machine PNG**（符合方案 P 设计）；
   - `config/ae2_qof/settings.json` 中并无 v7 相关开关，无法手动回退。

### 本轮改动

- `util/ModTextures.java`：
  - 新增 `forceMode`（0=auto / 1=强制开 / -1=强制关），`isReady()` 首先响应它；**强制关时必定返回 false，不依赖任何资源探测**——这是「彻底回到改材质之前」的可靠回退手段。
  - `isReady()` 自动模式改为**全部 25 张全可读才 true**（原：只探第 1 张）。
  - `checkResourceReachable()` 增加 **PNG 魔数校验**（前 4 字节须为 89 50 4E 47），杜绝读到兜底资源被判为可达。
  - 新增 `allowResourceCheck()`：判定时机推迟到 postInit 之后；**postInit 前一律返回 false 且不缓存**，避免把 reload 中间态锁死成错误结论。
  - 删除死字段 `ICONS`、死方法 `putIcon`/`iconCount`，`GtFallbackContainer` 简化为「GT mIcon → GT 机箱」单一兜底；`ServerSafeContainer.getIcon()` 返回 null。
- `CommonProxy.java`：`postInit()`（原空实现）接入 `ModTextures.allowResourceCheck()`；`init()` 移除对已删类的调用。
- `Config.java`：新增 `v7_textures` 配置项（auto/on/off，默认 auto，热加载），`reload()` 中同步到 `ModTextures.forceMode`；`writeFile` 增加 v7 参数并更新全部 4 个调用点。
- **删除死代码** `client/render/ClientTextureRegistry.java`（用户已确认）——`TextureStitchEvent` 通道早已不被 `ModTextures` 使用，仅剩诊断用途。

### 产物与部署

- 产物：`build/libs/AE2-QoL-3.19.0-fix44.jar`（1,115,207 B，2026-09-19 08:52 构建，version=3.19.0-fix44）。
- 验证：`gradlew compileJava --rerun-tasks` 与 `build --rerun-tasks` 均 **BUILD SUCCESSFUL**，无 error/warning；jar 内已无 `ClientTextureRegistry`。
- 部署：已复制到 GTNH 实例 `...\.minecraft\mods\`，**先删旧 jar 再复制，新旧不共存**（实例内现仅 `AE2-QoL-3.19.0-fix44.jar` 一个 AE2-QoL jar）。

### 待实测（下次进游戏判读 `[AE2QoL-TEX]`）

- **回退验证（优先）**：不启用任何 v7 资源包进游戏 → 8 台机器应恢复 GT 默认外观（这是「彻底改回去」的验收点）。
- `isReady()=true (all 25 png checked)` → 25 张齐全，启用 v7 分支。
- `isReady()=false` → 走 GT 默认外观（预期）。
- `resource check enabled (postInit reached)` → postInit 钩子生效。
- 若强制关：配置 `v7_textures` 改 `off`（或 `/ae2qof reload`）→ 必定回默认外观，不再紫黑。

### 仍未定位

- 若「强制开 + 资源包启用」下仍紫黑，则问题收敛到 **GT 图标队列注册时机**（`ModTextures.init()` 位于 FMLInitialization，此时 `sGTBlockIconload` 可能已 flush，入队等于白排）——下一步需把入队时机前移到 preInit 末尾。

---
## 工作区决策记录 2026-09-18 - 方案 P 终版：条件化贴图（装包才变、不装包原样）（fix44）



> 未发布、未提交、未推送。用户要求：彻底变回改材质之前；**加材质包才变，不加材质包维持原样**。

### 本轮改动（实现"资源包开关"语义）

- ModTextures 新增 isReady()：FMLInitialization 阶段用资源管理器检测 e2_qof:textures/blocks/machine/universal_maintenance_hatch.png 是否可达（缓存一次）；init() 仅在 ready 时预创建 GT 队列容器。
- 8 个机器 getTexture override 改为条件化：isReady() ? v7 贴图 : super.getTexture(...)——**未装资源包时走 MTEHatch 基类默认渲染（GT 机箱+覆层，与改材质前完全一致，不紫黑）**；装资源包时走 v7（GT 队列 + 资源包 PNG）。
- 2 个物品保持 AE2 原贴图（v7 前状态，git diff 为空）；物品无"缺贴图安全兜底"机制，不参与资源包切换（资源包内物品 PNG 暂不引用）。
- 资源包：AE2QoL-v7-resourcepack.zip（正斜杠路径、英文名，jar 工具打包；修复 Compress-Archive 反斜杠导致 resource MISSING 的根因），已部署游戏 resourcepacks。
- 产物：uild\libs\AE2-QoL-3.19.0-fix44.jar（1,117,548 B，21:21 构建，0 张 machine PNG，version=3.19.0-fix44），已覆盖复制到游戏 mods。

### 行为矩阵（最终语义）

| 状态 | 8 机器外观 | 崩溃风险 |
|---|---|---|
| 未启用资源包 | GT 默认外观（改材质前原样） | 无 |
| 启用资源包 | v7 材质（GT 队列 + 资源包 PNG） | 无（mIcon null 兜底机箱） |

### 日志判读（logs\fml-client-latest.log [AE2QoL-TEX]）

- isReady()=true + 	ex() created GT-queue container（启动阶段，非渲染线程）→ 装包生效，v7 显示。
- isReady()=false + init() skipped → 资源包未启用，机器原样（符合预期）。

---
## 工作区决策记录 2026-09-18 - 方案 P 实施：GT 队列引用恢复 + 资源包提供 PNG（fix44）

> 未发布、未提交、未推送。用户选定方案 P：恢复 8 机器面级 getTexture 引用（ae2_qof 路径），PNG 全部由资源包提供（优先级高于 mod jar）。

### 本轮改动

- 重建 util/ModTextures.java（修复#5 版）：客户端 	ex() 走 **GTCustomBlockIconContainer**（GT 官方图标队列，注册于 TextureStitchEvent.Pre 之前的 registerBlockIcons 阶段，sprite 正常参与 stitch/UV 分配，GT++ 同路径）；GtFallbackContainer 兜底（GT mIcon → Pre ICONS → GT 机箱图标）；服务端 ServerSafeContainer 安全。
- 重建 client/render/ClientTextureRegistry.java（实例注册 + 资源层可达性检查 + 全链路 [AE2QoL-TEX] 诊断）。
- 8 个机器类恢复面级 getTexture(IGregTechTileEntity, ...) override（ae2_qof:blocks/machine/<机器名>[,_top,_side] + casing_side 底面）；CommonProxy.init() 恢复客户端注册调用。
- **jar 不含 v7 PNG（0 张 machine 贴图）**——PNG 由资源包 AE2-QoL-v7-材质包.zip（已在游戏 resourcepacks 目录）提供。
- 产物：uild\libs\AE2-QoL-3.19.0-fix44.jar（1,116,169 B，21:01 构建，version=3.19.0-fix44），已覆盖复制到游戏 mods。

### 测试前提（重要）

**必须在游戏主菜单 Options → Resource Packs 启用 AE2-QoL-v7-材质包**（jar 内无 PNG，未启用资源包则贴图不可达 → 渲染兜底 GT 机箱、不紫黑不崩）。

### 重测判读（logs\fml-client-latest.log 的 [AE2QoL-TEX]）

- 
esource OK ae2_qof:textures/blocks/machine/xxx.png + 	ex() created GT-queue container + 方块显示 v7 → 方案 P 成功。
- 
esource MISSING → 资源包未启用/未生效，检查 Resource Packs 列表。
- getIcon MISS ... fallback GT casing → GT 队列 mIcon null 且 ICONS 空（注册未命中），游戏显示机箱贴图（安全），继续查注册时机。
- 仍紫黑且 getIcon HIT size=16x16 → UV/stitch 层问题与资源来源无关（代码方案终局失败），维持回退版。

---
## 工作区决策记录 2026-09-18 - v7 材质彻底回退 + 材质包方案落地（fix44 收尾）

> 未发布、未提交、未推送。用户拍板：放弃代码贴图方案，代码彻底改回，v7 材质改为资源包形式。

### 决策背景

修复 #1-#5 历程：v7 贴图在 GTNH 2.9 + Angelica 环境下经 5 轮代码方案均未显示成功——GTCustomBlockIconContainer 队列（#1/#5）、vanilla TextureStitchEvent 静态/实例注册（#2/#3/#4）。最终实测证据（#4 日志）：资源层可达（resource OK）、注册成功（iconCount=25）、渲染图标命中且数据正常（getIcon HIT size=16x16），但仍紫黑——sprite 疑似未被 GTNH 2.9 atlas stitch 纳入 UV 分配（Pre 事件注册时机晚于 stitch，GT 图标因注册于 registerBlockIcons 阶段而正常）。用户按预定后备方案拍板：**代码彻底改回 + 材质包**。

### 本轮改动（代码回退，git 精确还原）

- 8 个机器类 git checkout 还原（v7 面级 getTexture override 移除）：AE2MaintenanceHatchUniversal、AdaptiveNetTerminal/Hatch/LaserHatch/DynamoHatch/LaserTargetHatch、WirelessEnergyInput/OutputTerminal → 恢复 GT 默认渲染（机箱 aBaseTexture + OVERLAY 系）。
- 2 个物品 git checkout 还原：ItemWirelessMergedTerminal → setTextureName("appliedenergistics2:ToolWirelessTerminal")；ItemPartMergedTerminal → setTextureName("appliedenergistics2:ItemPart.Terminal")。
- 删除 util/ModTextures.java、client/render/ClientTextureRegistry.java；CommonProxy.init() 移除 v7 注册调用。
- 移除 src/main/resources 中 v7 新增贴图（blocks/machine 25 张 + items 2 张）——jar 内不再含 v7 PNG。
- 产物：uild\libs\AE2-QoL-3.19.0-fix44.jar（1,106,452 B，20:47 构建，验证无 ModTextures/ClientTextureRegistry/machine PNG、version=3.19.0-fix44），已覆盖复制到游戏 mods。

### 材质包交付

- AE2-QoL-v7-材质包.zip（16,356 B，27 张 PNG + pack.mcmeta pack_format=1）：ssets/ae2_qof/textures/blocks/machine/（25 张）+ items/merged_terminal_part.png、merged_terminal_wireless.png。
- 已复制到游戏 
esourcepacks\ 目录 + 项目根目录。**注意**：当前回退代码不引用 ae2_qof 路径（GT 机器渲染走 GT 内置图标），资源包启用后不会立即改变 8 机器外观；其价值是**贴图资源与 mod 解耦**——如需恢复 v7 专属外观，恢复 8 机器面级 getTexture 引用（ae2_qof 路径）即可，PNG 全由资源包提供、无需重打包 mod。

### 后续可选路径（未执行，待用户决定）

- 方案 P：最小恢复——恢复 8 机器面级 getTexture（ae2_qof 路径）+ 保留资源包提供 PNG，利用资源包优先级高于 mod jar 的机制；若紫黑根因确在 jar 内 PNG 的 stitch 层而资源包 PNG 可正常加载，则可能成功（未验证）。
- 方案 Q：保持现状（GT 默认外观 + 资源包待命）。

---
## 工作区决策记录 2026-09-18 - v7 材质修复 #5：改走 GT 官方图标队列（UV/stitch 层定位）

> 未发布、未提交、未推送。修复 #4 实测：资源可达、注册成功、图标数据正常，但仍紫黑。

### 修复 #4 实测结果（用户 fml-client-latest.log，20:18-20:21）

- **资源层完全可达**：25 条 
esource OK ae2_qof:textures/blocks/machine/xxx.png（getResource 读取成功）。
- **注册成功**：25 张 registered，iconCount=25。
- **渲染图标命中且数据正常**：getIcon HIT ... -> ae2_qof:... size=16x16（全部命中、尺寸 16x16 = sprite 数据正常，非 missingno 数据）。
- **结论（决定性）**：sprite 条目存在、PNG 数据加载正常，但渲染仍紫黑 → **sprite 未被 GTNH 2.9 的 atlas stitch 阶段纳入 UV 分配**（TextureStitchEvent.Pre 注册时机晚于 stitch，或 mixin 改写后 Pre 注册的 sprite 被跳过 stitch），渲染时取到 atlas 错误区域（左上角 missingno 附近）→ 紫黑。

### 本轮改动（修复 #5：GT 官方图标队列）

- util/ModTextures.java：客户端 	ex() 改用 **GTCustomBlockIconContainer.create(path)**（gregtech.client.iconContainers.blocks）——构造即入队 GregTechAPI.sGTBlockIconload，在 GT 
egisterBlockIcons 阶段（**TextureStitchEvent.Pre 之前**）由 sBlockIcons.registerIcon 注册，与 GT++（GTNH 2.9 正常显示）同路径；外层包 GtFallbackContainer：GT mIcon 为 null 时兜底到 Pre 注册 ICONS → GT 机箱图标，渲染永不为 null。
- 服务端：ServerSafeContainer（纯接口实现，无 gregtech.client 依赖，服务端安全）。
- 保留 ClientTextureRegistry Pre 事件双通道注册（幂等不冲突）+ 诊断日志。
- 产物：uild\libs\AE2-QoL-3.19.0-fix44.jar（1,132,722 B，20:28 构建），已覆盖复制到游戏 mods。

### 判读与后备

- 重启进游戏：	ex() created GT-queue container 出现 + 方块显示 v7 材质 → 修复成功。
- 若仍紫黑且 getIcon fallback ICONS/MISS 出现 → GT 队列也失败（sBlockIcons 注册后 sprite 仍 UV 坏），**执行用户定下的后备方案**：代码改回 GT 默认贴图（去 v7 override），v7 材质做成资源包覆盖同名路径。

---
## 工作区决策记录 2026-09-18 - v7 材质修复 #4：资源层可达性诊断（注册已成功但数据 missingno）

> 未发布、未提交、未推送。修复 #3 实测：不再崩溃（兜底生效），但仍全紫黑。

### 修复 #3 实测结果（用户上传 fml-client-latest.log，20:01-20:04）

- **实例注册生效**：TextureStitchEvent.Pre fired, textureType=0 + 25 行全部 
egistered ae2_qof:blocks/machine/xxx -> ae2_qof:...（图标名正确、非 missingno 字符串）+ stitch complete, iconCount=25；Mipmap 生成与 blocks atlas 重载正常完成（6.165s）。
- **渲染图标命中**：getIcon MISS 0 条（无兜底触发）；4 台基地机器（adaptive_net_terminal、wireless_energy_input、universal_maintenance_hatch、casing_side 底面）的 	ex() created container 说明面级 getTexture override 确实被调用。
- **结论**：注册条目成功、getIcon 命中，但纹理数据仍紫黑 = **sprite 数据是 missingno（PNG 数据加载失败但 1.7.10/MCPatcher 静默不报错）**。PNG 源文件与 jar 内字节完全一致（377 B 逐字节比对）、16x16 RGBA 标准格式，构建未破坏。

### 本轮改动（修复 #4：定位资源层）

- ClientTextureRegistry.register()：注册前用 Minecraft.getMinecraft().getResourceManager().getResource(new ResourceLocation(domain, "textures/.../x.png")) 直接读 PNG 前 16 字节，打印 
esource OK head=89504E47... 或 
esource MISSING——一锤定音区分「资源层不可达」（TX Loader/资源包）与「atlas 解码层问题」；注册后打印 icon 尺寸（16x16 为正常数据，0x0/异常为 missingno）。
- ModTextures.IconContainer.getIcon()：命中时一次性打印 getIcon HIT <path> -> <iconName> size=WxH，确认渲染实际拿到的图标与数据。
- 产物：uild\libs\AE2-QoL-3.19.0-fix44.jar（1,131,708 B，20:13 构建），已覆盖复制到游戏 mods。

### 重测判读

- 
esource OK ... 89504E47 + getIcon HIT ... size=16x16 → 资源可读、图标正常，紫黑来自其他渲染层（查 GTRendererBlock/atlas 绑定），下一步换渲染通道（GT 队列 / 直接 TextureAtlasSprite）。
- 
esource MISSING → ae2_qof 资源在运行时不可达，换资源投放方式（复制进 GT 命名空间 / 资源包 / 改 TX Loader 配置）。

---
## 工作区决策记录 2026-09-18 - v7 材质修复 #3：实例注册 + GT 图标兜底 + 全链路诊断日志

> 未发布、未提交、未推送。修复 #2（vanilla TextureStitchEvent 静态类注册）实测仍全紫黑且崩溃，此轮改为实例注册 + 兜底。

### 决定性根因（实证，崩溃报告 + fml-client-latest.log 98756-98762 行）

- Caused by: NullPointerException: Cannot invoke "IIcon.func_94215_i()" because "this.baseIcon" is null at GTIconFlipped.getIconName:89 ← GTRenderedTexture.renderFaceYNeg:244 ← 
enderYNeg:152（Waila 触发渲染）。
- 即：8 机器面级 getTexture 返回的 ITexture 内部 IIconContainer.getIcon() 为 **null**，GT 渲染器对 null icon 提前 return 留下未关闭 Tessellator → 下一帧 
enderSky 抛 IllegalStateException: Already tesselating! 崩溃。
- [AE2QoL-TEX] 注册诊断 **0 条输出**：修复 #2 用 MinecraftForge.EVENT_BUS.register(ClientTextureRegistry.class) 静态类注册，GTNH 2.9 + Angelica 环境下事件未命中（静态 @SubscribeEvent 注册不可靠）。
- 同时确认：CommonProxy.init() 的 isClient 分支正确编译进 jar（javap 反编译验证）；FMLInitializationEvent 正常发送（日志 29107/29109 行）；ae2_qof mod 正常加载；STDOUT 捕获机制正常（其他 mod 的 System.out 可见于日志）；GregTech.log 2744-2749 行 GT 自身图标注册流程（Setting up Icon Register → Block Icon Load Phase）执行正常。

### 本轮改动

- client/render/ClientTextureRegistry.java：静态类注册 → **单例实例注册**（MinecraftForge.EVENT_BUS.register(INSTANCE)，实例方法 @SubscribeEvent，1.7.10 最可靠路径）；注册失败 try/catch 不吞；补 [AE2QoL-TEX] 全链路日志（init 注册、事件触发、每图标注册、stitch 完成计数）。
- util/ModTextures.java：IconContainer.getIcon() 增加 **GT 机箱兜底**——ICONS 未命中时返回 Textures.BlockIcons.MACHINE_LV_SIDE.getIcon()（非 null），杜绝 null icon 渲染崩溃；首次未命中打印一次性诊断行；	ex() 首次创建容器打印诊断。
- 产物：uild\libs\AE2-QoL-3.19.0-fix44.jar（1,130,471 B，19:55 构建），验证 25 张贴图齐全、mcmod.info version=3.19.0-fix44、新 class 入包；已覆盖复制到游戏 mods（19:55:43，唯一 AE2-QoL jar）。

### 重测与判读指引

覆盖安装后进游戏，看 logs\fml-client-latest.log：
- 有 [AE2QoL-TEX] TextureStitchEvent.Pre fired + 25 行 
egistered ae2_qof:blocks/machine/xxx -> ae2_qof:... → 注册成功、getIcon 命中、v7 材质正常显示。
- 有 Pre fired 但 
egistered ... -> missingno → PNG 加载失败（资源层问题，查 TX Loader/MCPatcher）。
- 无 Pre fired、有 getIcon MISS ... -> fallback GT casing → 事件未命中，但游戏不再紫黑/崩溃（兜底显示 GT 机箱贴图），继续查事件注册时机。
- 无 Pre fired 也无 MISS → 8 机器 getTexture override 未被调用（渲染链路问题），查 GTRendererBlock 纹理数组来源。

---
## 工作区决策记录 2026-09-18 - v7 材质修复 #2：弃用 GTCustomBlockIconContainer，改 vanilla TextureStitchEvent 注册

> 未发布、未提交、未推送。用户两次实测均紫黑/粉黑缺失纹理（missingno），修复 #1（init 预创建 + 缓存）后仍全紫黑，此轮换注册通道并加诊断日志。

### 已排除项（实证）

- 贴图未进 jar / PNG 损坏：排除（25 张 machine + 2 张 items PNG 签名 PNG-OK、jar 内齐全）。
- 旧版/重复 jar 冲突：排除（mods 仅 AE2-QoL-3.19.0-fix44.jar，1,127,037 B = 修复版）。
- 图标加载队列 flush 异常：排除（fml-client-latest.log 19:15:54 Starting/Finished Block Icon Load Phase 无堆栈）。
- 渲染链路：已 javap 确认 BlockMachines.getIcon(IBlockAccess) 固定返回 MACHINE_LV_SIDE（兜底，非渲染主路径）；真实渲染走 GTRendererBlock（getRenderType=RENDER_ID）→ TE ITexturedTileEntity.getTexture(Block, ForgeDirection) → 转调 MTE 面级 getTexture（签名与我们的 override 一致）。

### 本轮改动

- util/ModTextures.java 重写：不再用 GTCustomBlockIconContainer（其 getTextureFile 返回具体资源而非 blocks atlas，路径语义在 GTNH 2.9 + Angelica/MCPatcher 环境下不可靠）；改为自实现 IIconContainer（getIcon 从注册表取、getTextureFile 返回 blocks atlas 位置，与 GT++ CustomIcon 一致）。
- 新增 client/render/ClientTextureRegistry.java（@SideOnly CLIENT）：监听 TextureStitchEvent.Pre（type 0 blocks atlas），注册 25 张贴图并打印 [AE2QoL-TEX] registered <path> -> <iconName> 诊断行；服务端安全（CommonProxy.init 仅客户端分支注册）。
- CommonProxy.init()：ModTextures.init() 预创建调用 → 改为客户端注册 ClientTextureRegistry。
- 产物：uild\libs\AE2-QoL-3.19.0-fix44.jar（1,129,369 B，19:34 构建），反编译确认无 GTCustomBlockIconContainer 依赖、25 PNG 在 jar 内。

### 重测指引

覆盖安装后进游戏：正常 → 8 机器六面显示 v7 材质；仍紫黑 → 看 logs\fml-client-latest.log 中 [AE2QoL-TEX] 行：
- 25 行均 -> ae2_qof:blocks/machine/xxx（注册成功）→ 问题在渲染/atlas 层，继续查 GTRendererBlock 纹理数组来源；
- 出现 -> missingno → PNG 未加载（TX Loader/MCPatcher 资源层问题），需换资源注入通道。

---

## 工作区决策记录 2026-09-18 - v7 材质包接入：8 GT 机器方块 + 2 AE 物品切到自定义贴图

> 未发布、未提交、未推送。按用户要求「根据这个更换吧」将项目从借用 GT 内置 BlockIcons / AE2 原版贴图切换为使用 v7 材质包。

### 改动

- 贴图复制：`docs\AE2-QoL-textures-v7 (1)\assets\ae2_qof\textures` 的 25 张 `blocks\machine` PNG（8 机器 × {主体,_side,_top} + casing_side）+ 2 张 `items` PNG → `src\main\resources\assets\ae2_qof\textures\` 对应目录。
- 新增 `util/ModTextures.java`：`tex/front/top/side/bottom` 便捷方法，基于 `GTCustomBlockIconContainer.create(String)` + `TextureFactory.of`（GTNH 官方自定义贴图姿势，javap 确认签名）。
- 8 个机器类新增**面级** `getTexture(IGregTechTileEntity, ForgeDirection side, ForgeDirection facing, int, boolean, boolean)` override（优先于原 getTexturesActive/Inactive）：正面=机器名主体图、UP=_top 图、DOWN=casing_side、四侧面=_side 图；原 getTexturesActive/Inactive 保留未动。
  - `AE2MaintenanceHatchUniversal` → universal_maintenance_hatch；`AdaptiveNetTerminal` → adaptive_net_terminal；`AdaptiveNetHatch` → adaptive_net_hatch；`AdaptiveNetLaserHatch` → adaptive_net_laser_hatch；`AdaptiveNetDynamoHatch` → adaptive_net_dynamo_hatch；`AdaptiveNetLaserTargetHatch` → adaptive_net_laser_target；`WirelessEnergyInputTerminal` → wireless_energy_input；`WirelessEnergyOutputTerminal` → wireless_energy_output。
- 2 个物品 `setTextureName` 切换：`ItemWirelessMergedTerminal` → `ae2_qof:items/merged_terminal_wireless`；`ItemPartMergedTerminal` → `ae2_qof:items/merged_terminal_part`（脱离 AE2 原版贴图）。

### 验证

- JDK21 `gradlew compileJava` → `BUILD SUCCESSFUL`；`processResources` 后 build 产物含全部 25+2 张新贴图；8 机器 + 2 物品改动类的 .class 均已生成。
- **未做游戏内渲染验证**（材质包 README 亦声明未做游戏内验证）：需启动客户端确认 8 方块六面贴图与 2 物品图标实际显示、GTCustomBlockIconContainer 图标注册正常；注意面级 getTexture 返回单层贴图后**不再叠加** GT 内置 OVERLAY（OVERLAY_SCREEN / OVERLAY_AUTOMAINTENANCE / OVERLAYS_ENERGY_*_WIRELESS），新贴图自带部件区，如有意保留叠加需后续调整。

---

## 工作区决策记录 2026-09-18 - 无线EU输入侧恢复「镜像实时共享」语义（方案A）

> 未发布、未提交、未推送。记录 A04(P1) 审计建议与用户真实需求冲突的取舍，供后续接续。

### 背景与冲突

- fix41 全功能审计 `docs/mcp-full-function-audit-fix41.md` A04(P1) 指出：无线输入侧「镜像余额」模式不守恒——本地缓冲免费镜像电网余额、只在消耗后补扣，多舱室可同时持有同一份未扣余额（双重花费），且 `addEUToGlobalEnergyMap(uuid, 负数)` 余额不足返回 false 被忽略，没有守恒保证。
- A04 建议改为「成功从全局扣款后才充入本地」的预付所有权模型（工作区曾据此实施：`WirelessEnergyTransfer.fill()` 先扣款再充本地，缓冲上限 4×V×A，拆除/改绑 `deposit()` 退还）。
- **冲突**：用户明确要求「所有舱室共享无线电网的全部能量，实时从电网扣除消耗的能量」——即 3.18.0 已提交版语义，与预付模型直接冲突。指南文档 `wireless_eu_grid.md` 亦写明「电网本身不储能、EU 实时传输」。

### 决策

按用户要求执行方案 A：恢复 3.18.0 镜像实时语义；**A04(P1) 缺陷保持开放**（用户需求优先，不关闭）。后续如需同时满足「全共享」与守恒，走方案 B：机器实际取电时直接从电网实时扣款（重写取电路径），而非恢复预付缓存。

### 改动

- `WirelessEnergyInputTerminal`：`onPreTick` 恢复镜像余额 + 消耗后实时补扣；移除 `prepaidBuffer`、`onRemoval`、改绑/解绑 `deposit()`。
- `AdaptiveNetHatch` / `AdaptiveNetLaserHatch`：`onPreTick` 恢复 3.18.0 镜像逻辑（现与已提交版零差异）。
- `WirelessEnergyTransfer`：移除预付 `fill()` / `bufferTarget()`，仅保留输出侧 `deposit()`。
- 保留绑定持久化修复（`bindingInitialized` / `markDirty` / NBT `removeTag`）与输出侧 deposit 安全回滚。

### 验证

- JDK21（`D:\zulu21.38.21-ca-jdk21.0.5-win_x64`）`gradlew compileJava` → `BUILD SUCCESSFUL in 1m`，27 条已知 mixin mapping 警告与基线一致；改动类的 .class 均已重新生成。
- 未做游戏实测、未提交/推送。

---

## 3.19.0-fix44 - v7 材质包接入 + 版本号发布

> 作者：wztwzt | 更新时间：2026-09-18 | 基于 fix43 工作区

- 8 个 GT 机器方块（万能维护仓、五个 AdaptiveNet 系列、无线EU输入/输出终端）从借用 GT 内置 BlockIcons 切换为 v7 材质包自定义贴图：新增 `util/ModTextures.java` + 各机器类面级 `getTexture` override（正/顶/底/侧分面），2 个 AE 物品（合并无线终端、合并终端部件）`setTextureName` 切到自有贴图，详见上方「工作区决策记录 2026-09-18 - v7 材质包接入」。
- 版本号两处同步提升：`gradle.properties` `modVersion` 与 `src\main\resources\mcmod.info` `version` → `3.19.0-fix44`。
- 验证：JDK21 `gradlew build -x spotlessCheck -x spotlessJavaCheck` 成功；产物 `build/libs/AE2-QoL-3.19.0-fix44.jar`（1,126,435 字节），jar 内 mcmod.info 版本为 fix44、含全部 25 张 blocks\machine 新贴图 + 2 张 items 贴图 + `ModTextures.class` + 8 个机器改动类。
- 未做游戏实测、未提交/推送；Spotless 全项目格式检查（76 个历史文件）与本次改动无关，构建时按惯例跳过。
- **19:07 首版实测崩溃修复**：Already tesselating!（Tessellator 未关闭）+ 材质缺失。根因：ModTextures.tex() 在渲染期才首次 GTCustomBlockIconContainer.create()，错过 GT 图标加载队列 flush（纹理拼接阶段），getIcon() 返回 null → 渲染成缺失纹理，且 GT 渲染器对 null icon 在 startDrawing 后提前 return 不 draw()，Tessellator 残留打开，下一帧渲染天空即崩。修复：ModTextures 改为静态预创建全部 25 张贴图容器 + 缓存，CommonProxy.init() 开头调用 ModTextures.init()（早于纹理拼接）；19:12 重建 AE2-QoL-3.19.0-fix44.jar（1,127,037 字节），反编译确认 init()/CACHE 已编译入包。待用户重测。
- 独立问题（非崩溃根因，后续处理）：mixins.ae2_qof.json 中 
ei.MixinGuiRecipe.captureCurrentRecipe 注入 GuiRecipe.updateScreen 失败（InvalidInjectionException，UniMixins WARN 容忍不崩），NEI 自动上传相关功能可能失效，需核对 NEI 2.8.101 的方法签名。

---

## 3.19.0-fix43 - 库存检测覆盖板堆叠上限 64

> 作者：wztwzt | 更新时间：2026-09-18 | 基于 fix42 工作区

- `ItemStockMonitorCover`：`setMaxStackSize(1)` → `setMaxStackSize(64)`。
- 仅调整物品堆叠上限，不改库存检测阈值、覆盖板配置 NBT、安装/拆卸或绑定逻辑；不同 NBT 配置仍不能混堆。
- 保留 fix42 Tooltip 修复，同步主版本、双语 README 和交接状态。
- 验证：Java17 离线 `build --offline -x spotlessJavaCheck -x spotlessCheck` 成功，退出码 0；发布 JAR 构造器字节码确认堆叠上限 64，元数据为 fix43。Spotless 跳过，Gradle test 为 NO-SOURCE；未部署、未游戏实测、未提交/推送。
- 产物：`build/libs/AE2-QoL-3.19.0-fix43.jar`；SHA256：`be4d6490698d4d4e931f6b93394e1d607e8d6a2d723aacdfebe1efd9c7ac2869`；日志 `build_cover_stack64_fix43.log`。堆叠/安装/拆卸待游戏验证，详见交接第十一节。

---

## 3.19.0-fix42 - NEI / Chromatic Tooltip 单入口修复与文档更新

> 作者：wztwzt | 更新时间：2026-09-18 | 基于 fix41 工作区 | 实施：Arena.ai Agent Mode / ShunCode MCP

### 原因与版本范围

已安装的 Chromatic Compat 1.0.31 先收集通用 `handleTooltip`，随后 Core 1.0.29 的 `ContextInfoEnricher` 经 Compat `NEIHandler` 在另一列表中调用 `handleItemTooltip`，最后合并两份列表。fix41 两条路径都追加网络行，因而重复。对照 NEI 为 2.8.101-GTNH；编译依赖仍为 2.8.19-GTNH。

原生 NEI 的非空通用列表会跳过正常物品提示路径，不能把“有两个回调”泛化成原生 NEI 必然重复。精确字节码和流体桥接依据见 [调查报告](docs/mcp-tooltip-duplicate-investigation.md)。

### 修复内容

1. `NetworkTooltipHandler.handleTooltip` 原样返回输入列表；只有 `handleItemTooltip` 追加网络信息。
2. 替换接手前已有但未部署的“一秒相同文本抑制”修改，移除时间戳、共享文本、Chromatic 存在标志和无用导入；不再跨物品抑制同样数量。
3. 保留 `buildNetworkLine`、缓存查询、开关、有效期、数量与 Craft 格式。当前 Compat 流体上下文转换为 GT 展示物品，继续由原缓存识别；真实桶/单元仍按物品库存计数。
4. 只改一个业务类；没有改 Mixin、依赖、网络协议、服务端逻辑或存档格式。主版本更新为 `3.19.0-fix42`，内置 aeinfinitycell 仍为 `1.0.4-ae2qol`。

### 文档与验证

- 完整刷新中英文 README：对齐 F1–F22、依赖版本、配置范围、流体/容器语义、开放审查项、构建限制和来源署名；修正英文错误日志链接及 IO 贴图归属。
- 更新 `docs/MOD_MAP.md` 的 Tooltip/角标入口与五页电网 UI；交接结果已写入 `docs/AGENT_CHECKPOINT.md`。
- 新增 `docs/tooltip-fix42-regression.sh`，用真实 handler / CountFormatter 与依赖桩运行 **59 项隔离断言，全部通过**。覆盖单入口、同数量快速切换、状态组合、流体文本格式、开关/无效缓存门控及列表合并模型；**不是 MC/NEI/Chromatic 集成测试**。
- Java **17.0.19** 离线构建：`./gradlew build --offline -x spotlessJavaCheck -x spotlessCheck` → `BUILD SUCCESSFUL`。首次实际编译 56s；命令管道后退出码取值出错，外层返回 2，随后无管道命令复核 3s 成功、退出码 **0**。
- `checkstyleMain` 通过；Spotless 显式跳过；Gradle `test` 为 `NO-SOURCE`。首次编译保留 27 条 Mixin mapping 警告及弃用/unchecked 提示，未顺带整改。
- 打包检查：`mcmod.info` 为 fix42；handler major version 52；通用回调字节码只返回列表；无旧去重字段。`git diff --check` 无差异格式错误。

### 制品与交付边界

- 发布 JAR：`build/libs/AE2-QoL-3.19.0-fix42.jar`（**1,104,409 字节**）。
- SHA256：`75961bacd0e6085dcc78fff7476757c1a5926b41cccb7bebad1f6f37d6850739`。
- 日志：根目录 `build_tooltip_fix42.log`、`build_tooltip_fix42_verify.log`、`build_tooltip_fix42_regression.log`；既有四份 build_compile 日志保留。
- **未部署、未启动游戏、未做单人/专用服真实 GUI 验收，未提交/推送。** 当前实例仍需另行授权升级；不要把构建/隔离断言当作实机通过。
- 待验收：原生/Chromatic、各终端/配方/书签、GT/ae2fc 流体、容器计数、快速切换及真实缓存过期。逐项预期见 [交接第十节](docs/AGENT_CHECKPOINT.md)。
- 不关闭 [fix41 全功能审查](docs/mcp-full-function-audit-fix41.md) 的 A01–A19；原有删除、未跟踪资料和工作区修改不批量清理。
- 回退必须另行确认：保留原 JAR/完整存档备份，精确撤销本轮变更，不整仓 reset，不恢复旧的一秒文本去重作为兼容方案。

---

## 3.19.0-fix41 - 自动上传可靠性：稳定定位目标 + 失败回执 + 样板槽逐个判断

> 作者：wztwzt | 更新时间：2026-09-18 | 基于 3.19.0-fix40

### 背景

fix40 重做了选择界面后，复查自动上传链路时发现三处会实际影响玩家的隐患。

### 修复

1. **目标定位改用稳定坐标（不再依赖内存地址）**
   - 旧实现用 `System.identityHashCode(machine)` 当供应器 ID。该值随对象重建变化：区块卸载重载、
     机器拆装、服务器重启后都会失效，表现为「选好机器后放一会儿再点上传，毫无反应」。
   - 新增 `util/ProviderLocator`，用「维度 + 坐标 + 部件朝向」作为稳定标识，随列表一起下发；
     上传时服务端先按坐标匹配，匹配不到再回退按旧 ID 匹配，两条都失败才判定目标已不存在。
   - 单供应器直传、记住目标自动上传、手动选择上传三条路径都会带上该标识。

2. **上传失败不再静默**
   - 新增 `network/UploadFeedbackPacket`（S2C）与三个语言键；目标丢失、目标拒绝写入（槽满/类型不接受）、
     无 INJECT 权限这三种情况会在聊天栏给出明确原因，不再只是写服务端日志。

3. **样板槽「能否接收」改为逐个空槽判断**
   - 旧实现只看第一个空槽：若某台机器的样板槽分类型（前段收物品样板、后段收流体样板），
     会把本来放得下的机器误判成「收不下」并从候选列表剔除。
   - 现在遍历全部空槽，只要有一个空槽接受该样板即判定可接收；服务端实际写入逻辑同步一致。
## 3.19.0-fix40 - 重做样板上传选择界面（分区排版 + 配方映射区）

> 作者：wztwzt | 更新时间：2026-09-17 | 基于 3.19.0-fix39

### 背景

fix31 照着 GTNH-ECO 把选择界面重做成「图标卡片列表」时，只抄了列表外观，没有安排本模组自己的
控件位置：配方映射输入框和「添加/删除/刷新/取消」四个按钮被画在同一行，实测互相遮挡（输入框被按钮
压住、按钮只剩黑块），并且自己的「配方 → 机器名映射」功能在界面上看不出来。玩家反馈“有点劣质，
还不如改回原来的”。

### 修复

- **重新分区排版**：面板自上而下固定为 标题栏 → 搜索栏 → 机器列表 → 操作按钮 → 配方映射区 → 底部提示，
  各区域纵坐标独立计算，不再出现控件互相覆盖。
- **窗口自适应**：面板宽度、可见行数随窗口尺寸调整（宽度 280~400，行数 3~7），小分辨率下优先保证
  底部映射区与按钮完整可见。
- **补上本模组自己的映射区**：新增「配方 -> 目标机器 映射」区，左侧输入配方 ID、右侧输入目标机器名，
  下方为 添加 / 删除 / 刷新 / 用选中机器 四个按钮。
- **新增「用选中机器」按钮**：一键把列表里选中的那台机器的展示名（含 `@D 维度 x,y,z` 后缀）填进
  目标机器名框，避免手打出错导致自动上传匹配不到。
- **打开界面时自动填入**：配方 ID 默认填本次配方，目标机器名在该配方已有映射或能对应到列表中的机器时
  自动填入；没有把握时留空，不写入错误内容。
- **删除更精确**：配方 ID 非空时按 key 精确删除单条映射，只填了机器名时沿用旧的按值删除。
- **上传记忆修正**：上传成功后记住的目标名改用与自动上传查询一致的 key，保证「记住的目标」下次真的命中。
- **取消不再误改终端搜索框**：点「取消」直接返回，只有真正上传后才同步终端搜索关键字。

- 交互补充：单击选中、双击（350ms 内）直接上传、滚轮翻页、右键搜索框清空。
## 3.19.0-fix39 - 紧急修复：移除 RFB childDelegations 注入（fix38 启动崩溃根因）

> 作者：wztwzt | 更新时间：2026-09-17 | 基于 3.19.0-fix38

### 现象

使用 3.19.0-fix38 启动时在 FML preInit 阶段崩溃：

```
java.lang.RuntimeException: Enum net.minecraftforge.event.terraingen.PopulateChunkEvent$Populate$EventType
was not made extensible, add it to lwjgl3ify configs.
    at me.eigenraven.lwjgl3ify.EnumHelper.addEnum(EnumHelper.java:141)
    at net.minecraftforge.common.util.EnumHelper.addEnum(EnumHelper.java)
    at mods.railcraft.common.worldgen.GeodePopulator.<clinit>(GeodePopulator.java:34)
```

### 根因

- fix12 曾把 F22「加入库存统计终端就崩溃」误判为 RFB 类加载问题，因此往 RFB 系统类加载器的
  `childDelegations` 集合里加入 `"net.minecraft"`，希望让 RFB 委托给 LaunchClassLoader。
- 但该代码实际从未生效：`childDelegations` 的真实类型是 `HashSet`，而旧实现只处理
  `List` 与 `String[]`，因此一直走空分支。fix14 日志中的 `[AE2QoL-RFB] VERIFY FAIL` 即为证据，
  游戏也因此一直能正常启动。
- fix32 在清理日志时顺带补上了 `Set` 分支，使这段补丁**第一次真正生效**。
- 加入 `"net.minecraft"` 前缀后，`net.minecraftforge.*` 同样被委托给子类加载器加载，
  绕过了 RFB 的 `ExtensibleEnumTransformer`，使 lwjgl3ify 的「可扩展枚举」改写失效，
  Railcraft 注册枚举时即抛异常并中断启动。
- F22 崩溃的真实根因（已在 fix30 查明）是 MetaTileEntity ID 32001 与 GT 本体重号，与 RFB 无关。
  该补丁既无必要，又有害。

### 修复

- 彻底删除 `CommonProxy.preInit` 中的 RFB `childDelegations` 注入代码块，恢复 fix14 的类加载行为。
- 保留说明性注释，记录误判历史与真实根因，避免后续智能体再次「修好」这段代码。

### 验证

- `gradlew build --offline -x spotlessCheck -x spotlessJavaCheck` → `BUILD SUCCESSFUL`
- 产物：`build/libs/AE2-QoL-3.19.0-fix39.jar`
## 3.19.0-fix38 - 质检整改：功能缺陷修复 + 安全加固 + 生命周期清理（阶段 3）

> 作者：wztwzt | 更新时间：2026-09-17 | 基于 3.19.0-fix14
>
> 本节汇总阶段 1 静态审查（32 条问题）与阶段 2 单机实测发现问题后的全部修复，
> 逐条对应 `docs/STATIC_AUDIT_ISSUES.md` 的编号，便于追溯。

### 安全（P0/P1）

- P0-001：合并终端 Shift+滚轮替换改为槽对象白名单，仅允许样板虚拟槽；候选物必须来自当前 ME 网络并经 `Actionable.MODULATE` 真实扣除，封堵「伪造槽号往玩家背包写物品」的刷物路径
- P1-010：合并终端重命名包同样限制为目标样板虚拟槽；清空名称只改 `display.Name`，保留 lore/颜色等 NBT
- P1-002：无线收发器删除频道/改频/切模式增加所有者与团队鉴权，禁止删除他人全局频道
- P1-011：自适应终端定位/传送/高亮增加会话与团队鉴权，避免跨团队设备坐标泄露
- P1-003/P1-015/P1-016：库存统计终端恢复注册（ID 冲突根因见下），覆盖板远程编辑按 AE 网络 `BUILD` 权限校验，选中条目按玩家 UUID 隔离

### F22 库存统计终端（P1-003/P1-032）

- 根因：MetaTileEntity ID **32001 已被 GT 本体 LegacyUniversalChemicalFuelEngine 占用**，构造期抛 `IllegalArgumentException`，被 Log4j/RFB 二次加载错误掩盖成「类加载崩溃」
- 改用空闲 ID **32101** 后 F22 可正常注册与获取
- 覆盖板注册表改为全局主世界存储（P1-007），并对旧 per-dimension 数据做一次性合并迁移；打开终端时刷新在线/存在状态（P1-008），列表不再按当前维度过滤（P1-032）

### F1 样板自动上传 / 上传 UI（用户实测重点）

- 供应器展示名追加 `@D维度 x,y,z` 后缀，同名机器可区分；按样板可接纳性过滤候选；工作台类配方走独立分支，优先复用上次记住的目标，找不到时列出全部可选目标，避免「随机乱传送」
- 上传选择界面参考 GTNH-ECO 重做为图标卡片列表：每行 = 机器图标 + 名称 + 「空闲/总数」槽位，支持鼠标滚轮翻页、搜索、回车确认、右侧滚动条；顶部显示配方类型与候选数量；同名机器聚合为一张卡片并固定指向空槽最多的那台
- 协议扩展总槽位与图标字段，并对包大小做预算保护（图标超预算时整包退化为不带图标发送，保证列表永远可达）

### 合成与智能倍增（P1-018/P1-019/P1-020）

- 合成完成通知放宽投递条件：没有安全终端/未携带绑定无线终端时退化为直接通知下单玩家，修复「合成完成却没有提示」
- 智能倍增：`submitJob` 被拒（CPU 忙）时不再清空正在运行任务的通知状态；批量输出记账乘法前做 `Long.MAX_VALUE` 饱和检查；跨配方并行的 EU、时长、电压×电流、输出合并全部提前判界，避免静默停机

### 生命周期与跨存档（P1-012/P1-021/P1-023/P1-024/P2-026/P2-030）

- 服务器/单机世界停止时保存并清空自适应电网静态网络、无线频道与方块链接、供应器列表缓存
- 客户端在世界卸载时清空无线高亮、自适应仓列表与 NEI 网络库存缓存
- 任务检测器定期清理离线玩家的需求键缓存

### 兼容性与工程（P1-004/P1-005/P1-006/P1-009/P1-017/P1-022/P1-031）

- RFB `childDelegations` 注入改为适配 Set 类型的最小实现，诊断刷屏降为 debug
- NEI 存量提示兼容 `chromatictooltipscompat`（其 HEAD 注入 cancel 会截断 tooltip）
- 无限磁盘统计查询拒绝磁盘上不存在的 UUID，字符串长度收紧且解码加保护
- 配置迁移保留 `smartDoublingMaxRounds=0` 的「不限」语义，且新 `settings.json` 写入成功后才删除旧 cfg
- `ensureFresh()` 加锁，消除配置热加载竞态
- 根目录 `mixins.ae2_qof.json` 与 `src/main/resources/` 版本完全同步（打包实际使用 resources 版本）
- 版本号统一：`gradle.properties`、`mcmod.info`、README ×2、CHANGELOG 全部为 `3.19.0-fix38`（本轮追加 fix38 的自适应终端改频顺序与配置鉴权修复）

### 日志清理（P1-004 附带）

- 清理网络数据棒、自适应终端、RFB 诊断的 info 级刷屏日志，统一降为 debug
## 3.19.0-fix38 - M6 库存统计终端（发信器+覆盖板集中管理 + Nexus 无线连接）

> 作者：wztwzt | 更新时间：2026-09-11 | 基于 3.19.0-fix10

### 新增：M6 库存统计终端（P1，文档 §12 设计落地）

- GT 单方块免电信息终端（ID 32001，继承 MTEHatch，0 库存槽，isElectric=false）
- 集中查看/修改 AE2 标准发信器（`PartLevelEmitter`）与本模组库存检测覆盖板
- GUI 双列表：上半部分发信器列表，下半部分覆盖板列表，点击条目弹出编辑子面板

### 新增：覆盖板全局注册表 CoverRegistry（WorldSavedData）

- `DATA_ID="ae2_qof_cover_registry"`，键格式 `dim:x:y:z:side`
- 存储覆盖板位置+配置摘要（networkId/targetName/targetIsFluid/threshold/modeOrdinal/online）
- `StockMonitorCover.doCoverThings` 每 10tick upsert，`onCoverRemoval` 移除
- 支持跨维度枚举，区块未加载时标记离线（灰色显示）

### 新增：Nexus 无线网络连接（与覆盖板完全相同的机制）

- 新建 `StockMonitorTerminalWirelessEndpoint`（实现 `WirelessBindableEndpoint`，14 方法，不占频道）
- GUI 顶部连接状态显示 + "连接 AE"按钮，弹出 Nexus 原生 `WirelessSelectionPanel`
- 终端存储 `networkId`（NBT 持久化），支持绑定/解绑/切换网络
- 发信器枚举双模式：优先 Nexus 无线（`WirelessAeConnector.getGridForNetwork`），回退邻接（`NeighborAeConnector.findGrid`）

### 新增：编辑子面板（MUI2 syncedPanel + SyncValue 双向同步）

- 覆盖板编辑：阈值输入框（`LongSyncValue.allowC2S`）+ 模式切换（BELOW/ABOVE，`IntSyncValue.allowC2S`）+ 位置信息 + 关闭按钮
- 发信器编辑：阈值输入框 + 类型显示（物品/流体/能量）+ 能量类型只读提示
- 修改自动写回服务端，覆盖板调用 `markCoverDirty()` 标记脏，发信器调用 `setReportingValue()`
- 发信器修改需 AE2 网络 `SecurityPermissions.BUILD` 权限拦截

### 修复：覆盖板模式切换不同步（fix10，P1）

- 根因：模式切换按钮 `onMousePressed` 是客户端-only，只改客户端内存，服务端 mode 不变，下次 GUI 刷新从服务端同步回来就变回"低于N开机"
- 修复：模式改用 MUI2 `IntSyncValue.allowC2S()`，点击时通过 `modeSync.setValue()` 修改，MUI2 自动推送到服务端并写回 `coverData.setMode()`

### 修复：维护仓跨配方纯流体配方 NPE（fix9，P0）

- 根因：纯流体配方 `helper.getItemOutputs()` 返回 null，`for (ItemStack out : null)` 抛 NPE，被 catch 吞掉返回 NO_RECIPE
- 日志定位：第二次 process() 输入 `fluid.oxygenx2147483647` → matched recipes=1 → build ok=true → 紧接着 NPE
- 修复：输出数组遍历前加 null 检查 + 元素 null 检查，去掉调试日志

### 修复：覆盖板流体库存读取为 0（fix7，P0，用户多次反馈"流体就识别不到"）

- 根因：AE2UEL `AEFluidStack.equals`（302-303行）对 `AEFluidStack` 参数比较的是 **Fluid 实例引用（==）和 NBT 引用（==）**，不是比较流体 ID 或 NBT 内容。新建的 target 的 Fluid 实例和 AE2 网络里存储的实例不是同一个对象引用 → `findPrecise` 永远匹配不到 → 返回 0
- 修复：`AeStockReader.readStock` 流体分支改用遍历 `getStorageList()` + `getFluid().getID()` 比较

### 修复：phantom 槽改进（fix7）

- 新建 `StockMonitorPhantomSlot`（继承 `PhantomItemSlot`），重写 `drawSlotAmountText` 为空（不显示数量）、重写 `onMousePressed` 检测 Shift+左键时清空标记
- 用户需求："只用标记，不用显示数量，shift 左键点击取消标记"

### 修复：覆盖板 GUI 实时刷新（fix6）

- `lastChannel/lastStock/lastShouldWork` 注册为 MUI2 `IntSyncValue/LongSyncValue/BooleanSyncValue`（S2C 自动推送），动态文本改读 SyncValue
- 断开按钮邻接连接时提示"邻接连接无法断开，请移除覆盖板"

### 工程：版本号升级 + 文档同步 + GuideNH

- `gradle.properties` + `mcmod.info`：`3.19.0-fix5` → `3.19.0-fix38`（两个文件同步）
- GuideNH 新增 `stock_monitor_terminal.md`（中英文），index.md 功能列表从 20 项更新为 21 项
- 构建产物：`build/libs/AE2-QoL-3.19.0-fix38.jar`（1,059,821 字节，编译通过）

### 变更文件

| 文件 | 内容 |
|---|---|
| `terminal/CoverRegistry.java`（新） | WorldSavedData 全局覆盖板注册表 |
| `terminal/StockMonitorTerminal.java`（新） | GT MTE 统计终端（免电，networkId NBT 读写，IInventory/ISidedInventory 全实现） |
| `terminal/StockMonitorTerminalGui.java`（新） | MUI2 GUI（发信器+覆盖板双列表 + 编辑子面板 + Nexus 连接） |
| `terminal/StockMonitorTerminalWirelessEndpoint.java`（新） | Nexus WirelessBindableEndpoint 包装 |
| `cover/stockmonitor/StockMonitorCover.java` | doCoverThings 加 upsert、onCoverRemoval 加 remove、新增 markCoverDirty() |
| `cover/stockmonitor/gui/StockMonitorCoverGui.java` | fix6 SyncValue 实时刷新 + fix10 模式切换 SyncValue |
| `cover/stockmonitor/gui/StockMonitorPhantomSlot.java`（新，fix7） | phantom 槽不显示数量 + Shift 左键取消 |
| `cover/stockmonitor/ae/AeStockReader.java`（fix7） | 流体分支遍历+getFluidID 比较 |
| `mixin/gt/MixinProcessingLogicSpeed.java`（fix9） | 输出数组 null 检查 |
| `CommonProxy.java` | 注册 StockMonitorTerminal（ID 32001）+ 合成配方 |
| `lang/zh_CN.lang` + `lang/en_US.lang` | 终端相关 14 个键 |
| `guidenh/_zh_cn/stock_monitor_terminal.md` + `_en_us/`（新） | GuideNH 页面 |
| `guidenh/_zh_cn/index.md` + `_en_us/index.md` | 功能列表 20→21 |
| `gradle.properties` + `mcmod.info` | 版本号 fix5→fix11 |

---

## 3.19.0-fix5 - 三大模块实测问题全量修复（维护仓线程/覆盖板流体与断开与Nexus原生UI/终端原生流体）

> 作者：wztwzt | 更新时间：2026-09-10 | 基于 3.19.0-fix4

### 修复：万能维护仓线程数增加后机器停止工作（P0）

- 问题：维护仓 GUI 把线程数设为 >1 后，机器完全停止工作（线程=1 时正常）
- 根因（`MixinProcessingLogicSpeed.ae2qol$crossRecipeProcess` 三处）：
  1. `prepareCatalyst(inputItems)` 结果只赋给局部变量 `items`，未写回 `this.inputItems`，导致 `createParallelHelper`/`findRecipeMatches` 仍用旧输入——对催化剂机器配方匹配失败 → NO_RECIPE
  2. 多配方遍历共用同一输入数组：`ParallelHelper.build()` 会原地消耗 `itemInputs`/`fluidInputs`，第一个 recipe 消耗后后续 recipe 用已耗尽输入 → 全部失败
  3. `catch (Throwable)` 静默吞异常，无法定位真正的运行时错误
- 修复：
  1. `this.inputItems = prepareCatalyst(this.inputItems)` 写回字段
  2. 每个 recipe 调用 `helper.setItemInputs(Arrays.copyOf(...))` / `setFluidInputs(Arrays.copyOf(...))` 使用输入副本
  3. catch 块改为 `MyMod.LOG.warn("[AE2-QoL] crossRecipeProcess failed", t)` 打印完整异常栈
- 变更文件：`mixin/gt/MixinProcessingLogicSpeed.java`

### 修复：库存检测覆盖板流体仍识别为物品（P1）

- 问题：物品检测正常，但流体目标仍被识别为物品，库存读数永远为 0
- 根因：`tryRecognizeFluidItem` 只识别三类（ae2fc ItemFluidPacket / ItemFluidDrop、GT ItemFluidDisplay），GT 流体单元、ae2fc 流体存储单元（FCBaseItemCell）等实现 `IFluidContainerItem` 接口的容器未覆盖
- 修复：
  1. 新增 `IFluidContainerItem` 接口识别：`((IFluidContainerItem) item).getFluid(stack)` 读取流体
  2. 新增通用 NBT 兜底：`"FluidStack"` 复合标签（FluidStack.writeToNBT 格式）+ `"Fluid"` 字符串键 + amount
- 变更文件：`cover/stockmonitor/StockMonitorCoverData.java`

### 修复：库存检测覆盖板连接网络后无法断开（P1）

- 问题：点"断开"按钮无效果，服务端仍保持绑定状态
- 根因：断开按钮用 `ButtonWidget.onMousePressed(event -> { coverData.setNetworkId(""); return true; })`——这是**客户端回调**，`setNetworkId("")` 只改了客户端 coverData，服务端未同步（对比连接按钮用 `InteractionSyncHandler` 双端执行）
- 修复：断开按钮改为 `InteractionSyncHandler`（`syncManager.syncValue("disconnect", ...)`），双端执行 `setNetworkId("")`
- 变更文件：`cover/stockmonitor/gui/StockMonitorCoverGui.java`

### 修复：库存检测覆盖板只能关机不能自动开机（P1，联动修复）

- 问题：库存高于阈值时能正常关机，但低于阈值后不会自动开机
- 根因：流体被识别为物品 → `AeStockReader.readStock` 读物品通道（流体数量=0 或物品通道里有"液态氧液滴"物品）→ count 永远高于阈值 → `shouldWork` 永远 false → 永远不触发 `enableWorking()`
- 修复：随"流体识别为物品"修复联动解决；流体正确识别后 count 读流体通道，低于阈值时 `shouldWork=true` → 自动开机
- 变更文件：随 `StockMonitorCoverData.java` 流体识别修复联动

### 增强：库存检测覆盖板网络选择 UI 替换为 Nexus 原生面板（P1）

- 问题：自定义网络选择面板只有网络名+在线状态+关闭按钮，缺少优先级、频道数（0/288）、断开按钮，与 Nexus 原生 UI 体验不一致
- 修复：
  1. 新增 `StockMonitorWirelessEndpoint` 类，实现 Nexus `WirelessBindableEndpoint` 接口（14 个方法：getTargetNetworkId/getWirelessPriority/getRequestedChannels/getBindingPlayerId/getStableEndpointKey/getWirelessGridNode/isWirelessEndpointValid/setWirelessLease + getEndpointWorld/getEndpointDisplayName/getWirelessLeaseStatus/bindToNetwork/unbindFromNetwork/setWirelessPriority），不调用 registerEndpoint，不占用无线频道，仅用于网络选择/绑定
  2. `StockMonitorCoverGui` 网络子面板 builder 改为：Nexus 可用时调用 `WirelessSelectionPanel.build("ae2qol_net_select", endpoint, player, syncManager, true)`（原生面板，含优先级输入框/频道数/断开按钮）；Nexus 不可用时回退自定义 `NetworkSelectPanel`
- 变更文件：`cover/stockmonitor/ae/StockMonitorWirelessEndpoint.java`（新增）、`cover/stockmonitor/gui/StockMonitorCoverGui.java`

### 修复：二合一终端不识别原生流体（P0，用户多次反馈）

- 问题：终端编码样板时把 1000L 液态氧编码成"1,000 液态氧液滴"物品（ae2fc ItemFluidDrop），而非原生流体，合成 CPU 无法识别为流体
- 根因（两处）：
  1. `PatternContainer.convertToAEStack` 流体分支用 `ItemFluidDrop.newAeStack(fs)` 返回 `IAEItemStack`（物品），而非 `IAEFluidStack`
  2. `FluidPatternDetails.writeToStack()` 内部用 `this.inputs`（legacy 物品数组）写 NBT，而 `setInputs` 会把 `IAEFluidStack` 经 `stackConvert` 转成 ItemFluidDrop 存入 legacy——即使 convertToAEStack 返回流体，writeToStack 仍会写成物品
- 修复：
  1. `convertToAEStack` 流体分支改返回 `AEFluidStack.create(fs)`（原生 `IAEFluidStack`）
  2. 绕过 `FluidPatternDetails.writeToStack()`，自己构造 NBT：用 `pattern.getCondensedAEInputs()`/`getCondensedAEOutputs()`（原生流体数组）+ `FluidPatternDetails.writeStackArray()` 写入 "in"/"out" 键，保留 combine/beSubstitute 字段
- 变更文件：`merged/PatternContainer.java`

### 工程：版本号升级 + 文档同步

- `gradle.properties`：`modVersion = 3.19.0-fix4` → `3.19.0-fix5`
- 三份文档同步更新：
  - `docs/AE库存检测覆盖板-开发指南.md` v0.6 → v0.7（新增 B10/B11/B12/B13 修复记录）
  - `docs/AE2-QoL流体识别问题调研与解决方案.md`（新增 fix5 终端原生流体彻底修复状态）
  - `docs/万能维护仓-并行速度与线程跨配方并行-方案.md` v1.1 → v1.2（新增 crossRecipeProcess 三处根因修复）
- 构建命令：`$env:JAVA_HOME="E:\java17"; .\gradlew.bat build --offline -x spotlessCheck -x spotlessJavaCheck`
- 构建产物：`build/libs/AE2-QoL-3.19.0-fix5.jar`（1,036,596 字节，编译通过）

### 变更文件

- `src/main/java/com/wztwzt/ae2_qof/mixin/gt/MixinProcessingLogicSpeed.java`：crossRecipeProcess 补 prepareCatalyst 写回 + 输入副本 + catch 日志
- `src/main/java/com/wztwzt/ae2_qof/cover/stockmonitor/StockMonitorCoverData.java`：流体识别扩展 IFluidContainerItem + 通用 NBT 兜底
- `src/main/java/com/wztwzt/ae2_qof/cover/stockmonitor/gui/StockMonitorCoverGui.java`：断开按钮改 InteractionSyncHandler + Nexus 原生面板
- `src/main/java/com/wztwzt/ae2_qof/cover/stockmonitor/ae/StockMonitorWirelessEndpoint.java`：新增，实现 WirelessBindableEndpoint
- `src/main/java/com/wztwzt/ae2_qof/merged/PatternContainer.java`：convertToAEStack 改原生流体 + 绕过 writeToStack 自己写流体 NBT
- `gradle.properties`：版本号 fix4 → fix5
- `docs/AE库存检测覆盖板-开发指南.md`、`docs/AE2-QoL流体识别问题调研与解决方案.md`、`docs/万能维护仓-并行速度与线程跨配方并行-方案.md`

---

## 3.18.1-fix18 - 供应器选择界面搜索框中文修复 + .ai_cache 加入 gitignore

> 作者：wztwzt | 更新时间：2026-09-04 | 基于 3.18.1-fix17

### 修复：供应器选择界面搜索框中文输入

- 问题：供应器选择界面的搜索框无法正确输入/搜索中文名称，导致玩家难以通过中文名过滤供应器
- 修复：修复搜索框的中文输入处理，支持中文名称过滤
- 变更文件：供应器选择界面相关 GUI 代码

### 工程：.ai_cache 目录加入 gitignore

- 将 `.ai_cache/` 加入 `.gitignore`，避免开发缓存文件污染仓库
- 变更文件：`.gitignore`

### 变更文件

- 供应器选择界面 GUI 代码
- `.gitignore`

---

## 3.18.1-fix17 - 样板自动上传功能优化（中文名称识别 + 搜索框自动填入 + 完整映射表）

> 作者：wztwzt | 更新时间：2026-09-04 | 基于 3.18.1-fix16

### 增强：配方名称识别——NEI 中文名称兜底（方案A）

- 问题：`ClientRecipeNameUtil.mapRecipeHandlerToSearchKey()` 在映射表查不到 overlayId 时，直接返回 `toDisplayString(overlayId)`（英文 id 拆分），供应器选择界面显示 `gt recipe largechemicalreactor` 而非"大型化学反应釜"
- 修复：映射表查不到时，优先调用 `handler.getRecipeName()`（NEI 已提供中文名称），仍为空才 fallback 到英文拆分
- 变更文件：`client/ClientRecipeNameUtil.java`

### 增强：二合一终端搜索框自动填入（搜索框优化）

- 问题：`NeiRecipeCapture.fillMergedTerminal()` 中 `!resolved.equals(recipeMap)` 条件导致映射表查不到时搜索框留空，玩家从 NEI 转移配方后需手动输入机器名过滤
- 修复：
  - `ClientState` 新增 `pendingRecipeCnName` 字段，`extractFrom()` 中捕获 `handler.getRecipeName()` 中文名称
  - `fillMergedTerminal()` 中映射表查不到时用 `pendingRecipeCnName` 兜底，只要非空就填入搜索框
- 变更文件：`client/ClientState.java`、`client/NeiRecipeCapture.java`

### 增强：内置映射表从46条扩充至313条（方案B）

- 问题：内置 `recipe_type_names.json` 只有46条，覆盖率17.6%，大部分多方块机器（工业电解机、煮解池、化工厂、细菌培养缸等）显示英文 id
- 修复：用从 `handlers.json`（GTNH 2.9.0-beta-1 游戏内导出，494个NEI配方处理器）提取的313条完整映射表替换，覆盖 GT/GT++/GTNL/BartWorks/TST/gtnhlanth/GTNHCoreMod 等所有 mod
- 变更文件：`resources/apu/recipe_type_names.json`

### 变更文件

- `client/ClientRecipeNameUtil.java`：getRecipeName 中文兜底
- `client/ClientState.java`：新增 pendingRecipeCnName 字段
- `client/NeiRecipeCapture.java`：捕获中文名 + 搜索框兜底填入
- `resources/apu/recipe_type_names.json`：46条 → 313条

---

## 3.18.1-fix16 - 退出重进绑定丢失修复（P0）+ 服务器兼容性确认

> 作者：wztwzt | 更新时间：2026-09-04 | 基于 3.18.1-fix15

### 修复：退出存档重进后仓室显示"未绑定"（P0）

- 根因：`AdaptiveNetwork.destroy()` 中遍历所有 helpers 调用 `helper.unbind()`，把仓室的 `networkOwner` 设为 null。退出存档时，世界卸载触发所有仓室 `onRemoval` → `unregisterHatch`，最后一个仓室移除后网络为空 → `removeNetwork` → `destroy()` → 所有仓室 `networkOwner=null`。此时若 NBT 保存在 destroy 之后触发，`ae2qolNO` 不会被写入，重进后绑定丢失
- 修复：`destroy()` 只清理网络自身的 `helpers` 列表和 `terminal` 引用，**不修改仓室的绑定状态**。仓室的绑定信息由 NBT 持久化，重进后 `onFirstTick` 自动重新 `registerHatch`
- 变更文件：`hatch/adaptive/AdaptiveNetwork.java`

### 服务器兼容性确认

- `MultiblockRegistry`：register 检查 `world.isRemote`，只注册服务端主机 ✓
- `AdaptiveNetworkManager`：所有操作在 `isServerSide` 检查后执行 ✓
- 网络包（HatchAction/HatchListSync/WirelessHighlight）：均检查 `ctx.side`，服务端用 `scheduleServerTask` 调度 ✓
- 传送：服务端检查团队权限 + `worldServerForDimension` 获取目标世界 ✓
- 客户端类（ClientState/Renderer）：仅在 `ctx.side == CLIENT` 分支引用，服务器不会加载 ✓

---

## 3.18.1-fix15 - 机器识别简化（只认多方块主机，认不到显示仓室本身）

> 作者：wztwzt | 更新时间：2026-09-04 | 基于 3.18.1-fix14

### 修复：子仓列表仍显示输入总线名而非主机名

- 根因：fix14 注册表方案中 `findAttachedMachine` 检查 `mMachine`，但仓室 `onFirstTick` 可能早于主机的结构检查（checkMachine），此时主机 `mMachine=false`，注册表中的主机被跳过，回退到背面邻居（输入总线），显示"编程样板输入总成 MK.II"
- 修复：
  - 去掉 `mMachine` 检查：注册表中的主机均为 `MTEMultiBlockBase`，未成型主机的 center/radius 为默认值，不会误匹配
  - 去掉背面邻居单方块机器返回：不再显示输入总线/能量仓等附属方块名
  - 去掉兜底 4×4×4 搜索：认不到主机就返回 null
  - 返回 null 时，仓室 `onFirstTick` 自动用仓室本身的名字和图标（自适应能源仓/动力仓/激光仓等）
- 变更文件：`hatch/adaptive/AdaptiveHatchHelper.java`

---

## 3.18.1-fix14 - 多方块主机识别重构（全局注册表方案）

> 作者：wztwzt | 更新时间：2026-09-04 | 基于 3.18.1-fix13

### 重构：多方块主机识别——从空间搜索改为全局注册表

- 问题：fix13 的"背面半球两轮搜索"仍是空间搜索，当两个多方块结构紧挨着且主机在仓室背面半球内距离相近时，仍可能选错主机；17×17×17 遍历性能也较差
- 方案：借鉴 GTNL `EnergyMonitorRegistry`，改用全局注册表
  - 新建 `MultiblockRegistry`：全局 `Set<MTEMultiBlockBase>`，线程安全（ConcurrentHashMap 支撑）
  - 新建 `MixinCommonBaseMetaTileEntityMultiblockRegistry`：注入 `CommonBaseMetaTileEntity.handleFirstTick(boolean)` TAIL，所有多方块主机加载时自动注册
  - 重写 `findAttachedMachine`：
    1. **查注册表**：遍历所有已注册主机，过滤同维度 + `mMachine=true`，用 `center/radius` 判断仓室坐标是否在主机范围内，选最近的返回。紧邻多方块不会干扰——每个主机有自己的 center 和 radius，仓室坐标只落在一个主机范围内
    2. **背面邻居**：单独放地上的单方块机器（非自适应仓室、非多方块主机）直接返回，显示本身名字和图标
    3. **兜底**：周围 4×4×4 内找第一个非自适应仓室的 MTE
- `MTEEnhancedMultiBlockBase` 用 `getCenter()/getApproximateRadius()`；普通 `MTEMultiBlockBase` 用主机坐标 + 默认 radius=4
- 注册表每次查询前 `cleanupInvalid()` 自动清理已拆除/已失效的主机

### 变更文件

- 新增 `hatch/adaptive/MultiblockRegistry.java`：全局多方块主机注册表
- 新增 `mixin/gt/MixinCommonBaseMetaTileEntityMultiblockRegistry.java`：Mixin 自动注册
- 修改 `mixins.ae2_qof.json`：注册新 Mixin
- 修改 `hatch/adaptive/AdaptiveHatchHelper.java`：重写 findAttachedMachine

---

## 3.18.1-fix13 - 多方块主机识别增强（背面半球优先）

> 作者：wztwzt | 更新时间：2026-09-04 | 基于 3.18.1-fix12

### 增强：多方块主机识别——紧邻多方块场景下避免选错主机

- 问题：当两个多方块结构紧挨着时，17×17×17 全方向搜索可能选到旁边机器的主机（距离更近），而非仓室所属机器的主机
- 修复：两轮搜索
  - 第一轮：只搜索**背面半球**（主机位置与仓室背面方向的点积 > 0），即主机必须在仓室背面方向，排除正面/侧面的其他机器
  - 第二轮：若背面半球内未找到主机，全方向搜索兜底（兼容特殊结构/单方块机器）
- 对 `MTEEnhancedMultiBlockBase` 用 `center` 计算方向点积；对普通 `MTEMultiBlockBase` 用方块坐标计算
- 变更文件：`hatch/adaptive/AdaptiveHatchHelper.java`

---

## 3.18.1-fix12 - 机器识别修复 + 监控Tab遮挡修复 + 仓室GUI遮挡修复

> 作者：wztwzt | 更新时间：2026-09-04 | 基于 3.18.1-fix11

### 修复：子仓列表机器名识别错误（多方块主机识别）

- 根因：`findAttachedMachine` 第 1 步检查背面邻居时，只要是非自适应仓室的 GT MTE 就直接返回。当背面是输入总线/输出总线等附属方块时，直接返回了附属方块名（如"编程样板输入总成 MK.II"），未继续搜索多方块主机
- 修复：
  - 背面邻居是 `MTEMultiBlockBase` 且 `mMachine=true` 时才直接返回（背面即主机）
  - 背面邻居是普通单方块机器时，记为 `singleBlockCandidate`，不直接返回
  - 17×17×17 范围搜索多方块主机，找到则优先返回主机
  - 未找到主机时返回 `singleBlockCandidate`（单方块机器）
  - 最后兜底 9×9×9 搜索任意 MTE

### 修复：监控 Tab 底部被玩家背包遮挡

- 根因：4 个灰色区块标签（总览/能量变化/预测/瞬时速率）各占 10px+padding，内容总高约 227px，超出面板可见区域（约 200px），瞬时输出速率和能量活动被背包遮挡
- 修复：
  - 去掉 4 个灰色区块标签（分隔线已能区分区块，且灰色小字本身可读性差）
  - `childPadding` 4→2，进一步压缩行间距
  - 内容总高降至约 160px，全部行可见

### 修复：4个仓室 GUI 电网电量行被背包遮挡

- 根因：`Flow.column().childPadding(6).top(10)` 间距过大，电量行 y 坐标过低，与玩家背包第一行物品槽重叠，"EU" 后缀被遮挡
- 修复：`childPadding(6).top(10)` → `childPadding(2).top(6)`，整体上移 20px，电量行不再被遮挡

### 变更文件

- `hatch/adaptive/AdaptiveHatchHelper.java`：findAttachedMachine 多方块主机优先逻辑
- `hatch/adaptive/AdaptiveNetTerminal.java`：监控 Tab 去掉区块标签 + 压缩 padding
- `hatch/adaptive/AdaptiveNetHatch.java`：仓室 GUI 上移
- `hatch/adaptive/AdaptiveNetDynamoHatch.java`：同上
- `hatch/adaptive/AdaptiveNetLaserHatch.java`：同上
- `hatch/adaptive/AdaptiveNetLaserTargetHatch.java`：同上

---

## 3.18.1-fix11 - 传送修复 + UI全面美化 + 仓室电量单位修复

> 作者：wztwzt | 更新时间：2026-09-04 | 基于 3.18.1-fix10

### 修复：传送按钮完全不可用（P0）

- 根因：`AdaptiveNetTerminal` 用 `Minecraft.getMinecraft().gameSettings.keyBindSneak.getIsKeyPressed()` 检测 Shift，GUI 打开时 keyBind 状态不更新，永远返回 false，导致永远发高亮而非传送
- 修复：改用 ModularUI `event.isShiftKeyDown()`（与 GTNL EnergyMonitorGui 同款用法）

### 修复：跨维度传送位置错误

- 根因：`HatchActionPacket.handleTeleport` 用 `new Teleporter(targetWorld)` 默认传送器，会搜索/建造下界传送门，不放到指定坐标
- 修复：匿名类重写 `placeInPortal` 直接 setLocationAndAngles 到目标坐标，覆写 `placeInExistingPortal` 返回 false 强制不走现有传送门

### 新增：传送权限提示

- 非团队成员 Shift+点击"定位"按钮时，聊天提示红色"无传送权限：不属于该电网团队"，避免静默失败

### 美化：子仓列表 Tab 全面重构

- 行占满宽度（`CONTENT_W-8`）+ 左对齐，消除左侧大片空白
- 行高 18→20px，图标垂直居中，行间 1px 分隔线
- 行文本三段式布局：`[图标] 机器名(白色左对齐,超16字符截断)  EU/t(绿色右对齐)  tier(彩色右对齐)`
- 去掉 `[E]/[LS]/[D]/[LT]` 类型标签（图标已区分）
- 机器名从 tooltip 移到主行显示，tooltip 保留全名+坐标+容量+操作提示
- 传送+高亮合并为行末右侧"定位"按钮（42×18，BUTTON_CLEAN 背景），左键=高亮、Shift+左键=传送，热区明确可点
- 标题行合并标题（左）+ 总数（右），去掉单独的"绑定总数"行
- ListWidget 高度 170→148px，footer 前加分隔线，不再被背包遮挡

### 美化：监控 Tab 分区重构

- 数据分 4 区块：总览 / 能量变化 / 预测 / 瞬时速率，每区块灰色小字标签 + 分隔线
- 每行标签左对齐、数值右对齐（`Flow.row` + `textAlign(CenterRight)`），不再纯文字堆砌
- 变化率加 ↑/↓ 箭头（绿充/红放），直观显示充放电状态
- 耗空时间 >100 年简化为 `>100年（近似无穷）`，避免 672376年4月24天... 超长文本
- 计数按钮（常规/科学/KMG）移到标题行右侧，尺寸 64×14，统一样式

### 美化：状态 Tab

- 标题（左）+ 频率（右）合并为一行，节省空间

### 修复：4个仓室 GUI 电网电量缺少单位

- 根因：`formatEU(gridEU)` 返回 `"1.11E"`（KMG 格式 E=exa），但未拼接 `" EU"` 后缀，显示为 `"电网电量: 1.11E"` 看似被截断
- 修复：4 个仓室（能量仓/动力仓/激光源仓/激光靶仓）GUI 电网电量行加 `" EU"` 后缀

### 变更文件

- `network/HatchActionPacket.java`：自定义 Teleporter + 传送权限提示
- `hatch/adaptive/AdaptiveNetTerminal.java`：Shift 检测修复 + 列表Tab重构 + 监控Tab重构 + 状态Tab合并
- `hatch/adaptive/AdaptiveNetHatch.java`：电量加 EU 后缀
- `hatch/adaptive/AdaptiveNetDynamoHatch.java`：同上
- `hatch/adaptive/AdaptiveNetLaserHatch.java`：同上
- `hatch/adaptive/AdaptiveNetLaserTargetHatch.java`：同上

---

## 3.18.1-fix10 - 重复条目去重 + int溢出修复 + 文字溢出修复 + Footer截断修复

> 作者：wztwzt | 更新时间：2026-09-04 | 基于 3.18.1-fix9

### 修复：子仓列表重复条目

- 根因：chunk 卸载后重建 TileEntity，旧 helper 仍留在 network 的 LinkedHashSet 中，新 helper 重复注册
- 修复：`sendHatchListSync()` 新增按坐标去重（`LinkedHashSet<String>` 按 x,y,z,dim 去重），相同位置只保留一条

### 修复：Capacity 显示 -2,147,483,648（int 溢出）

- 根因：`eut` 字段为 `int`，`(int)(V[14] * amps)` 对 tier ≥14 溢出为 Integer.MIN_VALUE
- 修复：`eut` 全链路改为 `long`：
  - `HatchListCache.HatchEntry.eut` → `long`
  - `HatchListSyncPacket.toBytes/fromBytes` → `writeLong/readLong`
  - `sendHatchListSync()` 计算去掉 `(int)` 强转

### 修复：机器图标/名称错误（machineMetaId short 截断）

- 根因：`machineMetaId` 为 `short`，GT MetaTileEntity ID 可能超过 Short.MAX_VALUE (32767)
- 修复：`machineMetaId` 全链路改为 `int`：
  - `AdaptiveHatchHelper.machineMetaId` → `int`，`setMachineInfo` 参数 → `int`
  - `HatchListCache.HatchEntry.machineMetaId` → `int`
  - `HatchListSyncPacket` → `writeInt/readInt`
  - NBT 存储 → `setInteger/getInteger`
  - 4 个舱室 `onFirstTick` 去掉 `(short)` 强转

### 修复：Status/Monitor Tab 文字溢出

- 根因：`buildStatusTab`/`buildMonitorTab` 的 `Flow.column().coverChildren()` 不约束宽度，中文文字超出面板边界
- 修复：改为 `Flow.column().size(CONTENT_W, 0).childPadding(4)` 显式约束宽度

### 修复：子仓列表 Footer 被背包遮挡

- 根因：ListWidget 高度 188px 过大，footer 位置过低被玩家背包覆盖
- 修复：ListWidget 高度 188px → 170px

### 变更文件

- `hatch/adaptive/AdaptiveHatchHelper.java`：machineMetaId 改 int + NBT 改 setInteger/getInteger
- `hatch/adaptive/HatchListCache.java`：eut 改 long + machineMetaId 改 int
- `network/HatchListSyncPacket.java`：eut 改 writeLong/readLong + machineMetaId 改 writeInt/readInt
- `hatch/adaptive/AdaptiveNetTerminal.java`：sendHatchListSync 去重 + int 溢出修复 + Flow 宽度约束 + ListWidget 高度调整
- `hatch/adaptive/AdaptiveNetHatch.java`：onFirstTick 去掉 (short) 强转
- `hatch/adaptive/AdaptiveNetDynamoHatch.java`：同上
- `hatch/adaptive/AdaptiveNetLaserHatch.java`：同上
- `hatch/adaptive/AdaptiveNetLaserTargetHatch.java`：同上
- `hatch/adaptive/AdaptiveHatchHelper.java`：findAttachedMachine 重写（多方块控制器优先）

---

## 3.18.1-fix9 - GT数据棒链接 + 跨维度传送修复

> 作者：wztwzt | 更新时间：2026-09-03 | 基于 3.18.1-fix8

### 新增：GT 数据棒链接（MergedTerminal）

- 在二合一终端的接口列表中，手持 GT 数据棒点击接口条目
- 自动将接口方块坐标写入数据棒 NBT（type/x/y/z/dim）
- 数据棒显示名称更新为 "Crafting Input Buffer Link Data Stick (x, y, z)"
- 聊天提示链接成功

### 修复：跨维度传送

- `HatchActionPacket.handleTeleport` 修复传送后位置同步
- 传送成功后发送聊天提示（绿色文字显示目标坐标和维度）

### 变更文件

- `merged/ContainerMergedTerminal.java`：GT 数据棒链接逻辑
- `network/HatchActionPacket.java`：传送后聊天提示 + 位置同步修复

---

## 3.18.1-fix8 - 高亮增强 + 所有者显示 + 机器名/图标 + Footer修复

> 作者：wztwzt | 更新时间：2026-09-03 | 基于 3.18.1-fix7

### 修复：高亮增强（更容易发现目标仓室）

- 线宽：3px → 5px（更粗更醒目）
- Alpha 范围：0.40-0.70 → 0.60-1.0（更亮）
- Box 尺寸：1.06 → 1.12（更大覆盖范围）
- 高亮持续时间：5秒 → 10秒（更充裕的观察时间）

### 修复：Status Tab 所有者显示玩家名

- 新增 `ownerNameSync` (StringSyncValue) 同步玩家名到客户端
- 不再显示截断 UUID（如 "abc12345..."），改为显示在线玩家名（如 "wztwztwzt"）
- 离线时回退显示 UUID 前8位

### 修复：子仓列表显示所连接机器名 + 机器图标

- `AdaptiveHatchHelper` 新增 `machineMetaId` / `machineName` 字段
- 新增 `findAttachedMachine()` 方法：查找舱室背后的 GT 机器
  - 优先检查 `getBackFacing()` 方向的相邻方块
  - 回退搜索 8 格范围内的所有 GT 机器
- 所有 4 个舱室（Energy/Dynamo/Laser/LaserTarget）的 `onFirstTick` 改用 `findAttachedMachine`
- `HatchEntry` 新增 `machineMetaId` 字段（用于客户端图标渲染）
- 列表图标改用机器图标（`machineMetaId`）而非舱室图标（`metaId`）

### 修复：Footer "输入仓/输出仓" 遮挡修复

- 子仓列表高度：200px → 188px，确保底部统计行可见

### 变更文件

- `client/render/WirelessHighlightRenderer.java`：线宽/Alpha/Box 尺寸
- `network/HatchActionPacket.java`：高亮持续时间 100→200 tick
- `hatch/adaptive/AdaptiveHatchHelper.java`：+machineMetaId/machineName +findAttachedMachine
- `hatch/adaptive/AdaptiveNetHatch.java`：onFirstTick 改用 findAttachedMachine
- `hatch/adaptive/AdaptiveNetDynamoHatch.java`：同上
- `hatch/adaptive/AdaptiveNetLaserHatch.java`：同上
- `hatch/adaptive/AdaptiveNetLaserTargetHatch.java`：同上
- `hatch/adaptive/HatchListCache.java`：HatchEntry +machineMetaId
- `network/HatchListSyncPacket.java`：序列化 machineMetaId
- `hatch/adaptive/AdaptiveNetTerminal.java`：+ownerNameSync + 机器名/图标 + footer 修复

---

## 3.18.1-fix7 - owner同步 + 跨维度传送 + ownerName + 列表布局修复

> 作者：wztwzt | 更新时间：2026-09-03 | 基于 3.18.1-fix6

### 修复：客户端 owner/frequency 同步（高亮+传送前提）

- `buildUI` 新增 `StringSyncValue ownerSync` 显式同步 owner UUID 到客户端
- `buildHatchListTab` 签名加 `ownerSync` + `frequencySync` 参数
- 行点击回调改用 `ownerSync.getValue()` 而非 `networkOwner`（解决客户端 MTE 字段为 null 导致 packet 发不出去的问题）

### 新增：跨维度传送

- `HatchActionPacket.handleTeleport` 加 `dim` 参数
- 同维度：`setPositionAndUpdate`（原有逻辑）
- 跨维度：`transferPlayerToDimension` + `setPositionAndUpdate`

### 新增：仓室归属玩家名（ownerName）

- `HatchListCache.HatchEntry` 新增 `ownerName` 字段
- `HatchListSyncPacket` 协议新增 `ownerName` 序列化（UTF8String）
- 服务端 `sendHatchListSync` 解析 ownerName（在线用玩家名，离线用 UUID 前8位）
- 仓室列表 tooltip 新增归属行：`归属: PlayerName`

### 优化：子仓列表 Tab 布局修复

- 标题高度 16→14，列表高度 185→200，footer 不再被遮挡
- 整体布局：标题14 + 总数12 + 列表200 + footer12 = 238px（< 260px，留有余量）

### 变更文件

- `hatch/adaptive/AdaptiveNetTerminal.java`：ownerSync + ownerName + 布局修复
- `hatch/adaptive/HatchListCache.java`：HatchEntry.ownerName
- `network/HatchListSyncPacket.java`：ownerName 序列化
- `network/HatchActionPacket.java`：跨维度传送

---

## 3.18.1-fix6 - 团队归一 + 仓室图标 + UI 全面优化

> 作者：wztwzt | 更新时间：2026-09-03 | 基于 3.18.1-fix5

### 新增：SpaceProjectManager 团队归一

- 新增 `AdaptiveTeamHelper.java`：`resolveLeader(UUID)` / `resolveMembers(UUID)` / `isMemberOf(player, leader)`
- `AdaptiveNetworkManager` 所有 owner 入口（`getOrCreateNetwork`/`getNetwork`/`removeNetwork`/`registerTerminal`/`registerHatch`/`unregisterTerminal`/`unregisterHatch`/`updateAllHatches`/`migrateHatches`）均先 `resolveLeader` 归一
- `AdaptiveNetTerminal.onFirstTick`：`networkOwner = AdaptiveTeamHelper.resolveLeader(aBase.getOwnerUuid())`
- `HatchActionPacket` 传送权限：`player.getUniqueID().equals(uuid)` → `AdaptiveTeamHelper.isMemberOf(player.getUniqueID(), uuid)`
- `ItemNetworkDataStick.writeData`：写入时存 leader UUID，团队成员共享闪存

### 新增：仓室物品图标

- 仓室列表每行左侧渲染16x16仓室物品图标（`ItemDrawable`）
- 通过 `GregTechAPI.METATILEENTITIES[metaId].getStackForm(1L)` 获取 ItemStack
- `metaId == -1` 时显示空占位

### 优化：UI 全面优化

- **统一宽度**：所有 Tab 控件宽度统一为 `CONTENT_W` (330px)，修复 Monitor Tab 350px 溢出
- **分隔线**：每个 Tab 标题下方、各区块之间加1px分隔线（`separator()`）
- **UUID 截断**：Status Tab owner 显示截取前8位 + `...`
- **Settings Tab**：4个 slot 行之间加分隔线
- **Monitor Tab**：模式按钮加 `BUTTON_CLEAN` 背景
- **Hatch List Tab**：
  - 行布局改为 `[图标] [文本]`，图标16x16 + 4px间距
  - 名称移入 tooltip 第一行，主显示只显示 `[D] amps tier EU/t`
  - 列表高度从175增至185
  - footer 分隔符改为 ` | `
- **间距统一**：childPadding 统一为4px

### 变更文件

- 新增 `hatch/adaptive/AdaptiveTeamHelper.java`
- `hatch/adaptive/AdaptiveNetworkManager.java`：所有 owner 入口 resolveLeader
- `hatch/adaptive/AdaptiveNetTerminal.java`：onFirstTick 归一 + UI 全面重写 + 图标
- `network/HatchActionPacket.java`：传送权限改团队
- `item/ItemNetworkDataStick.java`：写入时存 leader

---

## 3.18.1-fix5 - 仓室高亮颜色区分

> 作者：wztwzt | 更新时间：2026-09-03 | 基于 3.18.1-fix4

### 优化：仓室高亮按类型着色

- `WirelessHighlightPacket` 协议每个位置新增 `type` 字段（byte），从 `{dim,x,y,z}` 扩展为 `{dim,x,y,z,type}`
- `HatchActionPacket.handleHighlight` 传递 `hatchType` 给高亮包
- `WirelessHighlightRenderer` 按仓室类型着色：
  - 0 动力仓 → 橙色 (255, 160, 0)
  - 1 能量仓 → 蓝色 (0, 160, 255)
  - 2 激光源 → 紫色 (180, 0, 255)
  - 3 激光目标 → 黄色 (255, 255, 0)
- 保留脉冲 alpha 效果（0.40~0.70）
- 无线收发器高亮兼容4元素数组，默认橙色

### 变更文件

- `network/WirelessHighlightPacket.java`：协议加 type 字段
- `network/HatchActionPacket.java`：传递 hatchType
- `client/render/WirelessHighlightRenderer.java`：按类型着色

---

## 3.18.1-fix4 - 多人共享电网支持

> 作者：wztwzt | 更新时间：2026-09-03 | 基于 3.18.1-fix3

### 新增：多人共享电网仓室列表同步

- `AdaptiveNetwork` 新增 `activeViewers` 集合，跟踪当前打开终端 GUI 的所有玩家 UUID
- `addViewer()` 注册观看者时自动标记 `hatchListDirty`，确保新观看者能收到同步
- `removeViewer()` 注销观看者
- `buildUI()` 中注册当前打开 GUI 的玩家为观看者
- `ModularPanel.onCloseAction()` 关闭 GUI 时自动注销观看者
- `sendHatchListSync()` 改为遍历 `network.getActiveViewers()` 发送给所有观看者，而非仅发送给 networkOwner
- 新增 `findPlayerByUUID()` 工具方法，通过 UUID 查找在线玩家

### 变更文件

- `hatch/adaptive/AdaptiveNetwork.java`：`activeViewers` 集合 + `addViewer/removeViewer/getActiveViewers`
- `hatch/adaptive/AdaptiveNetTerminal.java`：`buildUI` 注册/注销观看者 + `sendHatchListSync` 多播 + `findPlayerByUUID`

---

## 3.18.1-fix3 - 子仓 BigInteger 简化 + 仓室列表同步频率优化

> 作者：wztwzt | 更新时间：2026-09-03 | 基于 3.18.1-fix2

### 优化：子仓 BigInteger 简化

- `AdaptiveHatchHelper` 新增 `getGridEULong(UUID)` 和 `getGridEUBigInteger(UUID)` 静态工具方法，封装 BigInteger→long 转换
- 4 个子仓（能量/激光源/动力/激光目标）的 `addEUToGlobalEnergyMap` 调用改用 long 重载，移除 `BigInteger.valueOf()` 包装
- 4 个子仓 GUI 和 WAILA 中电网余额显示改用 `getGridEULong()`，移除冗余 BigInteger 转换
- 4 个子仓文件移除 `import java.math.BigInteger`（不再需要）
- Terminal 的 `tickStats` 和 `gridEUSync` 也改用 `getGridEULong()`
- 监控 Tab 总电量显示仍保留 BigInteger 路径（后期整合包可能超 long 上限）
- 无线终端 BigInteger 保持不变（终局手段可能超 long）

### 优化：仓室列表同步频率

- `AdaptiveNetTerminal.onPreTick` 新增 `syncTick` 计数器
- 仓室列表同步从每 tick 检查改为每 20 tick（1秒）检查一次 dirty 标记
- 减少网络数据包发送频率，降低网络流量

### 变更文件

- `hatch/adaptive/AdaptiveHatchHelper.java`：新增 `getGridEULong` / `getGridEUBigInteger` 工具方法
- `hatch/adaptive/AdaptiveNetHatch.java`：BigInteger→long 简化
- `hatch/adaptive/AdaptiveNetLaserHatch.java`：同上
- `hatch/adaptive/AdaptiveNetDynamoHatch.java`：同上
- `hatch/adaptive/AdaptiveNetLaserTargetHatch.java`：同上
- `hatch/adaptive/AdaptiveNetTerminal.java`：BigInteger 简化 + syncTick 计数器

---

## 3.18.1-fix2 - WorldData 持久化 + 真实负载 EU/t + 耗尽时间汉化 + 彩色 Tier

> 作者：wztwzt | 更新时间：2026-09-03 | 基于 3.18.1-fix1

### 新增：电网监控数据 WorldData 持久化（修复重启丢数据）

- `GridEnergyStats` 在 `AdaptiveNetwork` 中从 `final` 改为可替换，新增 `replaceStats()` 方法
- `GridEnergyWorldData` 新增 `setStats()` 方法，支持写入
- `AdaptiveNetworkManager` 新增 `serverWorld` 字段，`registerTerminal/registerHatch` 新增 `World` 参数重载
- 终端/仓室在 `onFirstTick` 中存储 `World` 引用，注册时传入 Manager
- 网络创建时自动从 `GridEnergyWorldData` 加载历史 stats
- `AdaptiveNetwork.tickStats()` 每 6000 tick（5分钟）自动保存到 WorldData
- `removeNetwork()` 和 `serverStopping()` 触发即时保存
- 服务端关闭时 `CommonProxy.serverStopping()` 调用 `saveAllStats()`

### 新增：仓室真实负载 EU/t 显示

- `AdaptiveHatchHelper` 新增 `realFlowEUt` 字段 + getter/setter
- 4 种仓室在 `onPostTick` 中计算实际 EU/t 流量：
  - 能量输入仓：`lastStoredEU - currentStored`（消耗量）
  - 激光源仓：同上
  - 动力仓：`stored`（发送量）
  - 激光目标仓：同上
- `HatchEntry` 新增 `realFlowEUt` 字段
- `HatchListSyncPacket` 协议新增 `realFlowEUt` 字段（readInt/writeInt）
- 仓室列表 Tab 主显示改为真实流量，tooltip 显示 Capacity + Flow 双行
- 排序改为按真实流量降序

### 优化：耗尽时间全中文显示

- `formatDuration()` 英文单位改为中文：`y→年`、`d→天`、`h→时`、`m→分`、`s→秒`
- `月` 保持不变（原本就是中文）
- 无限时间显示 `Infinite` → `∞`

### 变更文件

- `hatch/adaptive/AdaptiveNetworkManager.java`：World 持久化 + `saveStatsForKey` + `saveAllStats`
- `hatch/adaptive/AdaptiveNetwork.java`：`replaceStats` + `saveCounter` 定期保存
- `hatch/adaptive/GridEnergyWorldData.java`：`setStats()` 方法
- `hatch/adaptive/AdaptiveHatchHelper.java`：`realFlowEUt` 字段
- `hatch/adaptive/HatchListCache.java`：`HatchEntry.realFlowEUt` + 排序改为按真实流量
- `hatch/adaptive/AdaptiveNetTerminal.java`：`world` 字段 + `formatDuration` 汉化 + 真实流量显示
- `hatch/adaptive/AdaptiveNetHatch.java`：`world` 字段 + 真实流量计算
- `hatch/adaptive/AdaptiveNetLaserHatch.java`：同上
- `hatch/adaptive/AdaptiveNetDynamoHatch.java`：同上
- `hatch/adaptive/AdaptiveNetLaserTargetHatch.java`：同上
- `network/HatchListSyncPacket.java`：`realFlowEUt` 协议字段
- `CommonProxy.java`：`serverStopping` 中调用 `saveAllStats()`

---

## 3.18.1-fix1 - 自适应电网监控数据正确性修复 + 子仓列表优化

> 作者：wztwzt | 更新时间：2026-09-03 | 基于 3.18.0

### 修复：监控数据单位错误（审计核对）

- **1h 平均速率大 20 倍**：`AdaptiveNetTerminal` L722 `÷3600L` → `÷72000L`（应除以 tick 数而非秒数）
- **10min 平均速率大 20 倍**：同文件 L732 `÷600L` → `÷12000L`
- **瞬时速率大 100 倍**：`GridEnergyStats.getInstantInputRate()/getInstantOutputRate()` 返回 `bufferSumInput/Output`（100 tick 累计），现改为 `÷100` 输出真实 EU/t

### 修复：电压切换后子仓列表不刷新

- `AdaptiveNetwork.setVoltageTier()`/`setHatchTier()`/`setHatchAmps()` 在修改配置后未标记 `hatchListDirty`，导致子仓 Tab 的 tier/amps/EU-t 停留旧值
- 三个方法均添加 `markHatchListDirty()` 调用

### 优化：子仓列表去掉 50 行上限

- 移除 `MAX_HATCH_COORD_DISPLAY` (50) 硬编码上限和 `...N more` 截断提示
- `ListWidget` 全量渲染所有条目（本身支持滚动），通常几十条性能可接受

### 修复：电网监控时间窗口常量（此前轮次修复，本轮确认）

- `GridEnergyStats.WINDOW_10M` 600 → 12000（10 分钟 = 12000 tick）
- `GridEnergyStats.WINDOW_1H` 3600 → 72000（1 小时 = 72000 tick）
- 预计耗尽时间公式移除 `×20L`（avgOut 已是 EU/tick）

### 修复：ams 溢出 + 仓室破坏残留（此前轮次修复，本轮确认）

- `HatchListSyncPacket` amps 编码从 `writeByte` 改为 `writeShort`（防止 256A 溢出）
- `AdaptiveNetDynamoHatch`/`AdaptiveNetLaserTargetHatch` 添加 `onRemoval()` 调用 `unregisterHatch()`
- `AdaptiveNetwork.setHatchAmps`/`AdaptiveHatchHelper.setAmps` 钳制 `Math.max(1, amps)`
- 4 个仓室 `onFirstTick` 添加 `getStackForm()` null 检查（非标准 MTE 无 StackForm 时 fallback 用翻译 key）
- `formatDuration` 月份显示 `"mo "` → `"月 "`

### 变更文件

- `hatch/adaptive/AdaptiveNetTerminal.java`：÷72000/÷12000、去掉 50 行上限
- `hatch/adaptive/GridEnergyStats.java`：瞬时速率 ÷100
- `hatch/adaptive/AdaptiveNetwork.java`：三处 setter 加 markHatchListDirty

---

## 3.18.0 - 自适应电网系统大重构（4仓类型 + 4-tab UI + 权限指纹 + 自动迁移）

> 作者：wztwzt | 更新时间：2026-08-31 | 基于 3.17.1

### 修复：自适应终端 UI 三重Bug

- **Tab切换**：emoji `TextWidget` → `PageButton` + `GuiTextures.TAB_LEFT` + `PagedWidget.Controller`，只有当前tab内容可见
- **仓室等级检测**：`detectTierFromItemName(registryName)` → `GregTechAPI.METATILEENTITIES[damage].getInputTier()`，从GT MTE元数据读取等级
- **电流检测**：`HatchType.defaultAmps` → `mte.maxAmperesIn()`/`mte.maxAmperesOut()`，从GT MTE原型读取实际电流
- **客户端同步**：`hatchTiers[]`/`hatchAmps[]` 通过 `IntSyncValue` 同步到客户端，UI实时更新
- **空槽显示**：空槽显示"ULV 0V 0A"而非默认值
- **数据棒绑定**：普通右键终端+数据棒→读取数据棒频率并设置到终端
- **面板尺寸**：350×340→350×240，消除底部空白
- **Shift右键自动初始化**：终端未绑定时shift+右键数据棒，自动用玩家UUID初始化终端再写入
- **Tab tooltip中文**：主状态/自适配设置/频率设置
- **Tab偏移修复**：CONTENT_X从29改为32，tab和内容不再重叠
- **空槽文字颜色**：GRAY→YELLOW，在浅蓝面板上更清晰

### 修复：无线输入终端 UI

- 面板高度 280→340，参考表不再与背包重叠
- 所有文字统一白色，提高可读性
- 默认电压档位从LV(1)改为ULV(0)

### 数据棒tooltip完善

- 新增三条使用说明：Shift+右键终端写入、右键仓室绑定、右键终端读取

### 重构：自适应电网终端 4-tab UI

- 终端 GUI 重写为 **4 标签页** 布局，左栏 4 个图标按钮切换：
  - **主状态**（⚙）：显示频率、所有者、4 种仓的加载数量/安培/电压
  - **自适配设置**（⚡）：4 个仓插槽（动力仓/能源仓/激光源仓/激光靶仓），各放 64 个自动配置
  - **权限控制**（🔒）：指纹槽位，玩家 UUID 指纹权限
  - **频率设置**（📡）：宽幅文本输入框，范围 `[-2147483648, 2147483647]`
- 频率改变时自动触发**仓室迁移**：原同频段适配仓自动跟随新频率
- 5 个物品槽位（4 仓 + 1 指纹）

### 新增：自适应电网动力仓（ID 32104）

- 能量输出仓，继承 `MTEHatchDynamo`，1A 输出
- 每 4 tick 将存储 EU 推入无线电网（`WirelessNetworkManager.addEUToGlobalEnergyMap`）
- 使用 GT 内置无线 overlay 贴图

### 新增：自适应电网激光靶仓（ID 32105）

- 高功率能量输出仓，继承 `MTEHatchDynamo`，256A 输出，双倍电压
- 最大存储 `V[tier] × 16`

### 架构重构：组合模式（Composition）

- **删除** `AdaptiveNetHatchBase.java`（原继承 `MTEHatchEnergy`，无法同时支持动力仓/激光靶仓的 `MTEHatchDynamo` 父类）
- **新增** `AdaptiveHatchHelper.java`：提取通用绑定/NBT/电压同步/数据棒逻辑
- **新增** `HatchType.java`：4 种仓类型枚举 + 物品注册名关键字识别
- 各子仓持有 `AdaptiveHatchHelper` 实例，委托调用绑定方法
- `AdaptiveNetwork` 支持 4 种仓分别计数 + 迁移支持

### 修复

- 仓室安培数从物品注册名读取（不再硬编码默认值）
- 终端 `getSizeInventory` 改为 5（适配 5 槽位）
- `isUseableByPlayer` 支持指纹权限控制

### 材质

- 动力仓/激光靶仓使用 `OVERLAYS_ENERGY_OFF_WIRELESS`（静态无线 overlay）
- 能源仓/激光源仓使用 `OVERLAYS_ENERGY_ON_WIRELESS`（动画无线 overlay）

### 变更文件

- 新增 `hatch/adaptive/HatchType.java`、`AdaptiveHatchHelper.java`、`AdaptiveNetDynamoHatch.java`、`AdaptiveNetLaserTargetHatch.java`
- 删除 `hatch/adaptive/AdaptiveNetHatchBase.java`
- 重写 `AdaptiveNetTerminal.java`（4-tab UI + 权限 + 迁移）
- 重写 `AdaptiveNetHatch.java`、`AdaptiveNetLaserHatch.java`（适配 Helper）
- 重写 `AdaptiveNetwork.java`、`AdaptiveNetworkManager.java`（4 类型支持）
- 更新 `CommonProxy.java`（注册 2 个新仓 + 配方）
- 更新 `en_US.lang`、`zh_CN.lang`

---

## 3.17.1 - 修复与优化

> 作者：wztwzt | 更新时间：2026-08-31 | 基于 3.17.0

### 修复

- 修复自适应电网仓/激光仓无法绑定（子类覆盖 onRightclick 绕过了父类绑定逻辑）
- 修复自适应电网仓基类副手检测（MC 1.7.10 无副手系统）
- 无线电网输入终端 UI 字体颜色优化，增强可读性
- 无线电网输入终端 UI 布局对齐

### 优化

- 无线电网输入终端添加每档电压/电流对应的 EU/t 数值注释
- 万能维护仓删除电压调节功能（由能量仓决定）
- 万能维护仓删除线程调节功能（未实现）
- 万能维护仓速度调节上限统一：MAX 电路板 = 100%，其他按比例递减

### 材质

- 网络配置闪存使用 GTMAdvancedHatch 材质（带 10 帧闪烁动画）
- 无线电网输入/输出终端使用 GT 内置无线 overlay（带开机动画）
- 自适应电网仓/激光仓使用 GT 内置无线 overlay（带开机动画）
- 电网能源仓/动力仓使用 GT 内置无线 overlay
- 万能维护仓使用 GT 自动维护仓 overlay（带动画）

---

## 3.17.0 - GT 电网仓室系统（自适应电网 + 无线电网终端 + 电网仓）

> 作者：wztwzt | 更新时间：2026-08-30 | 基于 3.16.1

### 新增：自适应电网系统

- **自适应电网终端**（ID 32100）：主控方块，管理整套自适应电网网络
  - GUI 两个物品槽位：放入 64 个能源仓/激光仓自动设置电压/安培参数
  - Shift+右键闪存写入配置，右键打开 GUI
  - 一键切换全基地仓室电压等级
- **自适应电网仓**（ID 32102）：跟随终端自动同步电压等级的能源仓
- **自适应电网激光仓**（ID 32103）：激光版本，更大功率和容量
- **网络配置闪存**：复制/迁移网络配置，支持副手绑定

### 新增：无线电网终端

- **无线电网输入终端**（ID 32111）：超级能源仓，按钮式电压/电流选择
  - 电压：ULV ~ MAX（15档），点击即选
  - 电流：1A ~ 1GA（6档，64倍递增），点击即选
  - 自动安培计算，功率墙保护
- **无线电网输出终端**（ID 32110）：超级动力仓，无功率限制，全量注入电网

### 新增：普通电网仓

- **电网能源仓**（ID 32104）：无线仓升级版，直接共享电网电量
- **电网动力仓**（ID 32105）：无线仓升级版，输出电力注入电网

### 修复

- 修复 MetaTileEntity ID 冲突（32001/32003 与 GoodGenerator 冲突 → 改为 32100+）
- 修复自适应电网终端 GUI 崩溃（null UUID 检查）
- 修复无线终端 GUI 显示"未绑定"（UUID 同步问题）
- 修复 GUI 翻译 key 缺失（补全所有 ae2_qof.gui.* key）
- 修复 getDescription() key 与 lang 文件不匹配
- 修复 GUI 布局拥挤（增大面板、增加行间距）

### 后续计划

#### 中期（优先完成）

- 电网激光仓/大安培电网仓实现
- 自适应电网终端 GUI 按钮式电压/电流选择（当前为物品槽自动设置）
- 自定义材质（网络配置闪存、各仓室）
- WAILA 信息完善
- 万能维护仓维护绕过（MixinMTEMultiBlockBase 已移除，需找到不改变加载顺序的实现方式）

#### 代码质量改进

- P1 清理模板注释残留（MyMod.java、CommonProxy.java 等）
- P2 补全 mixin_notes.md（当前仅登记 2/23 个 Mixin）
- P4 switch 语法迁移（10 处旧式语法，需确认 Jabel 支持）

#### 待验证

- 自动上传记忆功能（v3.16.1 调试日志已加，待游戏内验证）

#### 远期

- **智能配方仓**（v3.19.0）：仿 GT-Shanhai 的"星律样板供料系统"
  - 配方类型过滤 + 虚拟电路 + 非消耗输入 + 卡死检测
  - 物品名 `AE2PatternBufferHatchSmart`，GT 仓室形态
  - 4 个样板槽 + 4 个配方类型过滤槽 + 4 个虚拟电路槽 + 4 个非消耗输入槽
- **产线聚合器**（v3.20.0）：仿 GTL 的一步产线系统
  - 将复杂多步骤产线合并为单一方块处理
  - JSON 配方数据包 + 机器消耗系统 + 电压等级限制
  - 物品名 `MTEProductionLineAggregator`，GT 多方块机器

### 变更文件

- 新增 `hatch/adaptive/` 包（AdaptiveNetworkManager, AdaptiveNetwork, AdaptiveNetTerminal, AdaptiveNetHatch, AdaptiveNetLaserHatch, AdaptiveNetHatchBase）
- 新增 `hatch/net/` 包（NetEnergyHatch, NetPowerHatch）
- 新增 `hatch/wireless/` 包（WirelessEnergyInputTerminal, WirelessEnergyOutputTerminal）
- 新增 `item/ItemNetworkDataStick.java`
- `CommonProxy.java`（注册所有新方块）
- `assets/ae2_qof/lang/zh_CN.lang` + `en_US.lang`（翻译）
- 版本号 `gradle.properties` → 3.17.0

---

## 3.16.1 - TST 兼容修复 + Quest Detector 稳定性

> 作者：wztwzt | 更新时间：2026-08-29 | 基于 3.16.0

### 修复：TST 极限合成配方崩溃（Critical）

- **现象**：加入 AE2-QoL 后 TST `ExtremeCraftRecipeHandler.initECRecipe` 崩溃（`IllegalArgumentException: null in argument`）
- **根因**：`@Mod dependencies` 中添加 `after:gregtech` 改变了 Forge mod 加载顺序，导致 TST 处理 Avaritia 极限合成配方时某些 GT 物品注册顺序异常
- **修复**：移除 `after:gregtech` 依赖声明（恢复为原始 `required-after:appliedenergistics2;after:guidenh`），MTE 注册维持在 `init()` 阶段（不依赖加载顺序）

### 修复：右键 Quest Detector 崩溃

- **现象**：右键 Quest Detector 方块触发 `ClassCastException: TileQuestDetector cannot be cast to TileIOPort`
- **根因**：`BlockQuestDetector extends BlockIOPort`，父类 `onActivated` 将 TileEntity 强转为 `TileIOPort`，但 `TileQuestDetector extends AENetworkTile` 不是 `TileIOPort` 子类
- **修复**：`BlockQuestDetector` 中 override `onBlockActivated`，`instanceof TileQuestDetector` 时直接处理，跳过父类逻辑

### 修复：Quest Detector 任务检测无效

- **现象**：检测器运行但无法匹配任何任务物品，日志显示 `rebuild keys failed: NoSuchMethodError`
- **根因**：`OreDictionary.getOres()` 展开某些矿辞时触发 `func_150895_a` 的 `NoSuchMethodError`，整个 key 缓存构建失败返回空列表
- **修复**：`collectRequiredKeys` 中将每个 `BigItemStack` 的处理包在 try-catch 内，单个物品矿辞展开失败不影响其余物品的 key 收集

### Mixin 变更

- 从 `mixins.ae2_qof.json` 移除 `gt.MixinMTEMultiBlockBase`（`after:gregtech` 导致 TST 崩溃，Mixin 已移除）
- **维护绕过暂未生效**：需要找到不改变加载顺序的实现方式

### 已知问题

- **自动上传记忆功能**：配方名映射/记忆供应器/工作台配方映射可能失效，调试日志已加（已注释），待游戏内验证

### 变更文件

- `MyMod.java`（移除 `after:gregtech` 依赖）
- `CommonProxy.java`（MTE 注册保持 init 阶段）
- `BlockQuestDetector.java`（+override `onBlockActivated`）
- `TileQuestDetector.java`（+详细诊断日志）
- `QuestDetectLogic.java`（矿辞展开 try-catch 容错）
- `mixins.ae2_qof.json`（-MixinMTEMultiBlockBase）

---

## 3.16.0 - 万能维护仓（维护绕过 + 无线能源 + 电路板并行映射）

> 作者：wztwzt | 更新时间：2026-08-29 | 基于 3.15.1

### 新增：万能维护仓

- 新物品「万能维护仓」：GT 仓室形态，放置于多方块结构维护槽位
- **维护绕过**：Mixin 注入 `MTEMultiBlockBase.shouldCheckMaintenance()` 返回 false，所有多方块机器永远无维护问题（注：Mixin 方案已移除，维护绕过暂未生效）
- **无线能源**：放置时绑定放置者 UUID，定期从全球无线电网拉取 EU 到本地存储（需提前注入 EU）
- **电路板并行映射**：插入 GT 电路板设置并行数，公式为 4^level（LV=4, MV=16, HV=64, ...）
- 配方：铁锭 ×4 + 玻璃 ×2 + 红石 ×2 + LV 电路板（3×3）

### 修复：万能维护仓注册失败（IllegalAccessError）

- **根因**：GT `CommonMetaTileEntity` 要求 MTE 注册必须在 init 阶段（Load Phase），preInit 时 `GregTechAPI.sPreloadStarted` 为 false 导致 `IllegalAccessError`
- **修复**：MTE 构造和合成表注册从 `preInit()` 移至 `init()`

### 变更文件

- 新增 `hatch/AE2MaintenanceHatchUniversal.java`（主仓室类）
- `CommonProxy.java`（注册仓室 + 配方，init 阶段注册）
- `assets/ae2_qof/lang/zh_CN.lang` + `en_US.lang`（翻译）
- 版本号 `gradle.properties` → 3.16.0

---

## 3.15.0 - 通知横幅对齐 AE2 原生样式（含耗时）+ pin 行开关修复与总开关

> 作者：wztwzt | 更新时间：2026-08-25 | 基于 3.14.0

### 重做：合成完成通知横幅（对齐 AE2 原生外观）

- 自绘横幅退役，改用 **AE2 原生 GuiNotification** 渲染——原版成就横幅贴图、滑入/滑出动画、
  队列展示，与原生「自动合成完成」通知外观完全一致
- 标题/描述复用 AE2 lang key，自动显示**中文**：「自动合成完成 / N 物品名, 耗时 HH:mm:ss」
- **新增耗时显示**：`CraftingCompletePacket` 携带任务耗时（取自 CPU `elapsedTime`），
  客户端按 `ETAFormat`（HH:mm:ss）格式化
- 触发保持**下单者自动接收**（无需像原生那样每次去 CPU 界面点关注）
- 删除 `client/render/CraftingNotificationOverlay.java`

### 修复：pin 置顶行开关失效（3.14.0 引入）

- 根因：自动扩展逻辑把行数下限钳到 1 行，用户在终端设置中选择 DISABLED 后仍被强制拉回 ONE
- 修复：`DISABLED` 状态下不再做任何自动提升——原生终端设置（齿轮 → Pins Rows）现在
  **真正可控**：选 DISABLED 完全关闭，选 N 则至少 N 行（自动扩展只在 >DISABLED 时生效）

### 新增：pin 置顶行总开关（settings.json）

- `pin_row_enabled`（默认 true，热加载，配置页/`/ae2qof` 可改）：关闭时 pin 行默认回退为关闭，
  玩家仍可在终端设置手动开启；`Config`/`MixinPinsHolder` 全链路接入

### 变更文件

- `mixin/nei/MixinGuiMEMonitorable.java`（DISABLED 短路）、`mixin/ae/MixinPinsHolder.java`（总开关）、
  `mixin/ae/MixinCraftingCPUCluster.java`（发包携带耗时）、`network/CraftingCompletePacket.java`（+elapsedTimeMillis）
- `ClientProxy.java`（handleCraftingComplete 改调原生 NotificationManager；移除旧横幅渲染订阅）、
  `Config.java`（pin_row_enabled）、删除 `client/render/CraftingNotificationOverlay.java`
- 版本号 `gradle.properties` + `mcmod.info`

---

## 3.14.0 - 展示条重做为原生 pin 置顶行 + 科学计数法修复 + GuideNH 指南修复

> 作者：wztwzt | 更新时间：2026-08-24 | 基于 3.13.0

### 重做：合成产物置顶行（替换 3.10.0 覆盖式展示条）

- **移除**覆盖式展示条（黑色遮罩、遮挡第一行、点击拦截全部成为历史）；
  改用 GTNH rv3 AE2 **原生 pin 系统**（`PinsHandler` + `PacketPinsUpdate` + `VirtualMEPinSlot` 独立行渲染）
- **mixin `PinsHolder`**：crafting pin 行数对「从未设置的玩家」默认 `DISABLED → ONE`——
  标准 ME 终端 / 原生无线终端 / 终端部件**开箱即得 1 行置顶区**；
  玩家手动在终端设置选 DISABLED 仍可关闭（显式 put 不走缺省值）
- **自动扩展行数**（mixin `GuiMEMonitorable`）：pin 产物种类超过当前行容量时本地提升可见行数
  （上限 3 行，如 18 种占两行），减少时自动回落；不回写玩家持久化设置
- 置顶条目显示的是**网络全部存量**（原生 repo 条目），独立行渲染、原网格下移、无任何遮罩
- 右上角「合成完成」横幅保留不变
- 范围说明：二合一终端（自定义布局）本轮未接入 pin；原计划下版本接入，现已**废弃**（用户决策：不需要），详见 `docs/TODO.md`

### 修复：科学计数法指数/尾数错乱（3.13.0 引入）

- `BigNumFormatter.formatSci` 误用 `bitLength()`（二进制位数）当十进制指数，
  且 double 精度不足导致尾数恒 `0.00`（如 `0.00×10^25`）——
  改用十进制位数（`toString().length()-1`），现正确显示 `1.85×10^25`

### 修复：GuideNH 指南从未生效（3.8.0 遗留）

- 根因：只放了 md 资源文件，**从未注册 Guide 实例**（`Guide.builder(...).build()`），
  物品索引（frontmatter `item_ids`）不生效 → 悬停本 mod 物品无「长按 G」提示
- 新增 `client/GuideNHIntegration`（init 注册，GuideNH 缺失静默跳过）
- `quest_detector.md` 补 `item_ids`；新增「无限存储元件」指南页（中英，绑定
  `aeinfinitycell:infinity_storage_cell`）；`crafting_tools.md` 补「合成产物置顶行」说明（中英）

### 变更文件

- `mixin/ae/MixinPinsHolder.java`（新增）、`mixin/nei/MixinGuiMEMonitorable.java`（重写：
  移除展示条注入，新增 pin 自适应）、`mixins.ae2_qof.json`（+MixinPinsHolder）
- 删除 `client/render/RecentCraftedOverlay.java`、`client/render/TerminalLayoutAccessor.java`；
  `ClientProxy` 清理展示条接入
- `client/GuideNHIntegration.java`（新增）、`util/BigNumFormatter.java`（formatSci 修复）
- assets：guidenh 新页/更新（中英）；版本号 `gradle.properties` + `mcmod.info`

---

## 3.13.0 - 无限磁盘悬停统计（总计/物品/流体/源质 + 大数格式化）

> 作者：wztwzt | 更新时间：2026-08-24 | 基于 3.12.0

### 新增：无限存储元件 tooltip 实时统计

- 悬停无限磁盘即显示：**总计行**（`∞ Bytes | 共 N 类 / M 件 ≈N B`）→ **物品** → **流体** → **源质** →
  （EU 有数据时）逐行明细，每行末尾附 AE2 公式字节估算（每类型 8B + 存量折算）
- 大数格式化：默认字母单位链 `K→M→B→T→Qa→Qi…`（如 `12.34M`）；**按住 Ctrl** 切换科学计数法
  （如 `1.23×10^7`）；内部 BigInteger，网络序列化防溢出
- 数据链路：内容存服务端世界存档（客户端无法直读），tooltip 未命中缓存（TTL 2s）时节流发送 C2S
  请求 → 服务端主线程汇总 → S2C 回包渲染；空元件显示提示而非空白
- 新增 `util/BigNumFormatter`、`network/InfinityCellStatsPacket`（C2S/S2C）、
  `client/InfinityCellTooltipCache`；`ItemInfinityStorageCell.addInformation` 接入渲染

---

## 3.12.0 - 吞并 AE2InfinityCell：无限存储元件整体并入本 jar

> 作者：wztwzt | 更新时间：2026-08-24 | 基于 3.11.0

### 合并说明（原 aeinfinitycell-1.0.4，作者 dancing snow，MIT）

- **双 @Mod 同 jar**：本 jar 现同时注册 `ae2_qof` 与 `aeinfinitycell` 两个 mod 身份；
  与独立版 AEInfinityCell **严格互斥**（同 modid 共存必触发 DuplicateModsFoundException）——
  安装本版本前必须移除原 aeinfinitycell jar
- **零迁移无缝接管**：保留原 modid / 物品注册名（`aeinfinitycell:infinity_storage_cell`）/
  包名 `cn.dancingsnow.aeinfinitycell` / 世界存档数据路径——背包与硬盘中的磁盘、
  存档内 per-cell 数据文件全部原样可读
- **并入功能**：物品/流体/源质三通道无限存储；UUID 引用 NBT + 复制共享同一后端库存；
  TileDriveMixin（drive 多通道挂载，改入本项目标准 mixin 体系）；NEI 四通道分页查看器
  （Infinity Cell View）；旧单文件格式自动迁移逻辑；中英 lang 与贴图
- **裁剪**：AppEU（EU 通道）可选集成未随迁（环境无该 mod）——检测到 appeu 时静默跳过并打日志
- **依赖新增**：`ThaumicEnergistics:1.7.53-GTNH`、`Avaritia:1.97`（compileOnly），
  本地 libs 引入 Thaumcraft/eternalsingularity 发布 jar 仅作编译期符号（运行时由整合包提供）
- **合规（MIT）**：CREDITS.md 新增署名条目；`assets/aeinfinitycell/LICENSE` 随 jar 附原 MIT 文本
- 版本标识：aeinfinitycell 显示 `1.0.4-ae2qol`

### 变更文件

- 新增 `cn/dancingsnow/aeinfinitycell/**`（29 类）、`mixin/TileDriveMixin.java`（自原 mod 移包）、
  `assets/aeinfinitycell/**`（贴图/lang/LICENSE）
- `mcmod.info` 双条目；`mixins.ae2_qof.json` +TileDriveMixin；`dependencies.gradle` +TE/Avaritia/libs×2
- `CREDITS.md` 署名；版本号 `gradle.properties` → 3.12.0

---

## 3.11.0 - 新增「ME 任务检测器」：ME 网络物品自动完成 BQ 检索型任务

> 作者：wztwzt | 更新时间：2026-08-24 | 基于 3.10.1

### 新增：ME 任务检测器方块（BetterQuesting 联动）

- 接入 ME 网络的新方块**ME 任务检测器**（`quest_detector`）：网络中存储的物品每秒与
  BetterQuesting **检索型任务**（consume=false）比对，库存达标即由 BQ 官方逻辑自动完成任务——
  任务物品存进网络即算提交，无需手动取出或使用提交站
- **零消耗保证**：仅调用 GTNH BQ fork 特供的只读检测钩子 `IItemTask.retrieveItems()` /
  `IFluidTask.retrieveFluids()`（对齐官方观察站 TileObservationStation 机制）；
  消耗型（consume=true）任务在官方实现入口直接 return，绝不从网络扣走任何物品
- **绑定放置者 UUID**（放置时记录、NBT 持久化）；进度经 `ParticipantInfo.getSharedQuests()`
  自动兼容 BQ 组队共享进度；绑定玩家离线跳过；拆下重放可重新绑定
- 门控与性能：20tick 周期 + 供电/频道激活检查（`IPowerChannelState`，复用 TileIOPort 网格代理）；
  任务需求键按玩家缓存 10 秒重建（矿辞 OreDictionary 展开），网络侧按键 findFuzzy 收集，
  需求/命中双上限保护（4096/2048）
- WAILA/JADE 显示绑定玩家与网络状态（IMC 注册，未装 WAILA 零影响）；
  GuideNH 游戏内指南新增第 15 页（中英双语）
- 配方：铁锭 ×4 + 玻璃 ×2 + 红石 ×2 + 书（3×3 标准合成）

### 安全设计

- BQ 未安装环境零影响：`Loader.isModLoaded("betterquesting")` 守卫置于 tick 首行；
  全部 betterquesting/bq_standard 类型引用隔离在 `quest/QuestDetectLogic` 单文件内
  （BQ 缺失时该类永不执行到 BQ 符号解析，规避 #74 式专用服 NoClassDefFoundError）
- 编译期依赖 `com.github.GTNewHorizons:BetterQuesting:3.8.70-GTNH:dev`（implementation）

### 变更文件

- 新增 `quest/QuestDetectLogic.java`（核心检测逻辑）、`tile/TileQuestDetector.java`、
  `block/BlockQuestDetector.java`、`client/render/RenderBlockQuestDetector.java`、
  `quest/QuestDetectorWailaProvider.java`
- `CommonProxy.java`：方块/TE 注册 + WAILA IMC + 配方；`dependencies.gradle` +BQ dev 依赖
- assets：贴图、lang 中英、GuideNH 中英指南页与索引
- 版本号：`gradle.properties` + `mcmod.info`

---

## 3.10.1 - 修复合成完成展示条渲染位置错误

> 作者：wztwzt | 更新时间：2026-08-24 | 基于 3.10.0

### 修复：展示条画到网格中间而非第一行（用户实测反馈）

- **根因**：GTNH rv3 ME 终端的网络物品网格是 `VirtualMEMonitorableSlot` **虚拟槽**，不在 `inventorySlots`
  中——原 `locateRow()` 遍历 Slot 取最小 `yDisplayPosition` 行，实际定位到 view cell/升级槽等错误行，
  展示条被画在物品网格中间并遮挡真实物品
- **修复**：新增 duck 接口 `mixin/TerminalLayoutAccessor`（由 `MixinGuiMEMonitorable` 实现，
  @Shadow 布局字段），按官方布局公式取第一行：
  - 第一行 x = `offsetRepoX`（容器相对）
  - 第一行 y = `offsetRepoY + pinsRows*18`，其中 `pinsRows = rows - monitorableSlots.length/perRow`
- 覆盖全部 GuiMEMonitorable 系终端子类（标准/合成/样板/接口/无线）；非标准宿主保留旧兜底逻辑；
  展示条格数随终端样式自适应（min(9, perRow)）

### 变更文件

- 新增 `mixin/TerminalLayoutAccessor.java`（duck 接口）
- `mixin/nei/MixinGuiMEMonitorable.java`：@Shadow 五个布局字段 + 实现接口
- `client/render/RecentCraftedOverlay.java`：locateRow 重写（duck 优先 + 兜底保留）
- 版本号：`gradle.properties` + `mcmod.info`
- **勘误（3.13.0 起）**：duck 接口移至 `client/render/` 包——SpongePowered Mixin 禁止直接引用
  mixin 专属包（`com.wztwzt.ae2_qof.mixin.*`）内未注册类，原位置导致启动即崩
  （`IllegalClassLoadError ... cannot be referenced directly`）

---

## 3.10.0 - 合成完成产物终端第一行展示 + 中键下单放宽 + ModularUI tooltip 换行真修复

> 作者：wztwzt | 更新时间：2026-08-24 | 基于 3.9.0

### 新增：合成完成产物展示条（终端第一行，保留 60 秒）

- 合成 CPU 完成订单后，产物自动显示在**标准 ME 终端第一行**（搜索框下方，模仿标记区视觉：半透明底 + 物品图标 + 数量），每条保留 **60 秒**后消失（最后 5 秒渐隐）
- 与右上角横幅并存：横幅即时提醒，第一行持续展示；数据同源（CraftingCompletePacket）
- **点击格子提取一组到背包**（复用提取链路，失败走既有聊天提示）；悬停显示物品名 ×数量
- 同物品新完成时合并数量并刷新保留时间；满 9 格顶掉最旧；仅标准 `GuiMEMonitorable` 显示（合成/样板/接口/无线/二合一终端等子类不显示，`getClass` 精确排除）
- 纯客户端实现（`client/render/RecentCraftedOverlay` + `MixinGuiMEMonitorable` drawScreen/mouseClicked 注入），覆盖期间原第一行物品不可点（过期即恢复）
- 已知取舍：展示条占据第一行的 60 秒内无法点击该行的网络物品

### 修复：NEI 中键下单对「仅有样板」物品无效

- **根因**：`NetworkInventoryCache.put()` 把 `stackSize<=0` 一律当"已移除"删除条目——而 AE2 同步列表中「仅有样板、网络无存量」的物品正是 `stackSize=0 + craftable=true` 形式，永不进缓存 → 客户端 `isCraftable()` 恒 false → 中键在 `MixinPanelWidgetClick.handleCraftRequest` 被拦截不发包。只有网络实际存有物品（count>0）时才工作
- **修复**：`put()`/`putFluid()` 对 `stackSize<=0 且 craftable` 保留条目（count=0）——中键对有样板的物品即可下单；tooltip/书签角标渲染端本就按 `count>0` 才显示数量、craftable 独立显示绿色 +Craft，无需改动；服务端 `RequestCraftingPacket` 早已用 `getCraftingFor` 支持样板下单，未改

### 修复：PH/GTNL/GT 智能倍增按钮 tooltip 换行（真根因）

- **根因（勘误 3.9.0 的判断）**：Java `split("\\n")` 的参数是正则——`\n` 在正则中转义为**真实换行符 LF**，并非字面反斜杠+n！lang 文件里的字面 `\n` 从未被拆开，**3.3.7 的换行"修复"实际从未生效**（`String.replace("\\n","\n")` 非正则才是正确写法）
- **修复**：GT 样板输入机 / PH 双口输入仓 / GTNL 超级样板输入总成三个 ModularUI mixin 统一改用 `TooltipTextButton.langLines(key).split("\n")`（先字面替换再按 LF 拆行）

### 变更文件

- 新增 `client/render/RecentCraftedOverlay.java`
- `mixin/nei/MixinGuiMEMonitorable.java`（+drawScreen/mouseClicked 注入）、`network/CraftingCompletePacket` 客户端处理（ClientProxy.handleCraftingComplete 接入展示条）
- `client/NetworkInventoryCache.java`（craftable-only 保留）、三个 `mixin/gt/*Gui` 换行修复
- `client/render/CraftingNotificationOverlay.getRenderItem` 改 public 共享
- 版本号：`gradle.properties` + `mcmod.info`

---

## 3.9.0 - GTNL 超级样板输入总成(ME) 接入智能倍增

> 作者：wztwzt | 更新时间：2026-08-24 | 基于 3.8.1

### 新增：21504/21505 超级样板输入总成 (ME) 智能倍增

- GTNotLeisure「超级样板输入总成 (ME)」（meta 21504 流体版 / 21505 纯物品版，`SuperCraftingInputHatchME`）GUI 左下角新增「智能倍增」循环箭头开关，勾选后合成 CPU 对其一次性推送 N 轮材料
- **勘误**：原规划中写作"21504 SuperDualInputHatchME"有误——SuperDualInputHatchME 是 GTNL 的补货型机器（22620），不可作合成介质；正确目标为 SuperCraftingInputHatchME
- **实现说明（Why）**：能力层零改动即已支持——该机器 `extends MTEHatchInputBus`，既有 `MixinMTEHatchInputBus` 挂基类注入 `ISmartDoublingMedium` + NBT 持久化（saveNBTData/loadNBTData TAIL 经 super 链生效）；CPU 经能力接口自动走 GT pushPattern N× 分支（其缓冲单堆叠 Integer.MAX_VALUE 无上限、pushPattern 恒成功、isBusy() 恒 false 由 knownBusyMediums 冷却兜底）。唯一缺口是 GUI 开关：新增 `mixin/gt/MixinSuperCraftingInputHatchMEGui` 注入其 ModularUI `createBottomLeftCornerFlow` RETURN 追加同款 ToggleButton（BooleanSyncValue.allowC2S 直写 NBT 字段）
- 兼容：GTNL 为可选依赖，mixin 目标类缺失时静默跳过；未安装零影响；lang 复用现有 `gui.ae2_qof.smart_doubling*`

### 修复：按钮 tooltip 多行失效 + 悬停延迟显示

- **多行失效根因**：MC 的 lang 文件不转义 `\n`（读出来是字面反斜杠+n 两个字符），而各渲染路径拆行方式不一——AE2 `drawTooltip`/手动绘制按真实换行符 `split("\n")` 拆不开字面 `\n` → 全部挤成一行
- **修复**：`TooltipTextButton.getMessage()` 统一把字面 `\n` 替换为真实换行；二合一终端 6 按钮（↑/←/⇄/AM/OV 等）与无线收发器 GUI 6 按钮全部恢复多行
- **智能倍增按钮**：三个 AE2 接口 GUI mixin（ME 接口/GTNL 超级接口/超级二合一接口）的 hint 实参改为预翻译+显式换行替换，不再依赖各版本渲染器内部行为
- **悬停延迟**：自研按钮 tooltip 现在悬停满 **1 秒**才显示（`shouldRenderTooltip` 计时闸门，接入 AE2 自动路径 `handleTooltip` override 与 GuiWireless 手动路径）；移开鼠标即重置计时

### 变更文件

- 新增 `src/main/java/com/wztwzt/ae2_qof/mixin/gt/MixinSuperCraftingInputHatchMEGui.java`
- `mixins.ae2_qof.json` client 列表注册
- `client/gui/TooltipTextButton.java`（langLines + 1s 延迟闸门）、`merged/GuiMergedTerminal.java`（handleTooltip override）、`wireless/gui/GuiWireless.java`、`mixin/ae/MixinGuiInterface.java` / `MixinGuiSuperInterface.java` / `MixinGuiSuperDualInterface.java`
- 版本号：`gradle.properties` + `mcmod.info`

---

## 3.8.1 - 专用服务器网络包半注册崩溃修复（P0）

> 作者：wztwzt | 更新时间：2026-08-24 | 基于 3.8.0

### 修复（🔴 P0，仅专用服务器必现）

- **#74** 二合一终端在专用服务器上「转移合成表 / 切换处理模式 / 上传装配矩阵」全部踢人：`Undefined message for discriminator 17 in channel ae2apu`
- **根因**：S2C 包 Handler 类内直接引用 client 专属类型——`Minecraft.thePlayer` 的字段声明类型为 `net.minecraft.client.entity.EntityClientPlayerMP`。注册 Handler 时 `SimpleNetworkWrapper.instantiate()` → `Class.newInstance()` 触发类链接验证，验证器解析方法体中该字段引用 → 专用服 JVM 无此类 → `NoClassDefFoundError`
- **半注册**：异常被 `MyMod.preInit` 的 try/catch 吞掉，注册在 discriminator 11（CraftingResponsePacket）处中断，11~25 共 15 个包未注册；已存活的 C2S 仅 0/2/3/4/7/9/10（故 NEI 上传/提取/下单正常，极具迷惑性）；客户端发送 id=17（MergedTerminalActionPacket）即 Undefined 踢人
- **单机为何不复现**：单人/局域网同 JVM 含 client 类，全量注册成功。此 bug 对一切专用服必现
- **修复模式**：10 个 S2C Handler 全部改为「壳 + proxy 分发」——`onMessage` 仅剩 `if (ctx.side == Side.CLIENT) MyMod.proxy.handleXxx(message)`，经 `CommonProxy` 声明类型虚分派到 `ClientProxy` override 实现（归队 `func_152344_a` + 原 client 逻辑整体搬迁）。network 包内零 client 类型引用，编译期保证
- **顺带修复**：CraftingResponsePacket / ReplaceCandidatesPacket 此前未归队客户端主线程（审查遗留 ⚠️），本次随搬迁统一归队；SwapPatternPacket 解码 count 补上界钳制 ≤64（审查 #45 同类遗留，堵 OOM 攻击面）
- **fail-fast 加固**：`MyMod.preInit` 网络注册失败从"吞异常继续运行"改为直接抛出——半注册比启动失败危害大得多
- 消息类字段 private → public（Handler 逻辑迁至 ClientProxy 后需跨包访问）

### 变更文件

- `network/`：ProvidersListS2C、WirelessChannelSync、WirelessHighlight、SwapPattern、CraftingResponse、CraftingComplete、ConfigUpdate、MergedTerminalResult、MergedTerminalBlankCount、ReplaceCandidates 共 10 个包
- `CommonProxy.java`（+10 分发空方法）、`ClientProxy.java`（+10 override 实现）、`MyMod.java`（fail-fast）
- 版本号：`gradle.properties` + `mcmod.info`

---

## 3.8.0 - 全量 Tooltip + GuideNH 游戏内指南集成

> 作者：wztwzt | 更新时间：2026-08-23 | 基于 3.7.0

### 新增：全量物品与按钮 Tooltip

- 物品：二合一终端面板部件、无线终端（含绑定状态显示）、二合一方块、强化 IO 端口补齐悬停说明；无限磁盘硬编码英文改为双语 lang
- GUI 按钮：二合一终端 `↑/←/⇄/AM/OV` 六个按钮、无线收发器 GUI 全部六个按钮新增悬停说明
  （新 `TooltipTextButton` 实现 AE2 ITooltip——AE2 基类自动渲染；原版 GuiContainer 路径手动绘制）
- 智能倍增开关三处按钮此前已带 tooltip，本次无改动

### 新增：GuideNH 游戏内指南（可选依赖）

- 集成 [GuideNH](https://github.com/ABKQPO/GuideNH) 框架：安装该 mod 后悬停本 mod 物品**按住 G** 即可打开对应详细指南页
- 内置中英双语指南 9 页：总览（14 功能一览表）、NEI 集成全家桶、合成通知与重规划、切割刀复制名称、强化 IO 端口、无限磁盘、无线组网、智能倍增、二合一终端三形态
- 零代码集成：资源目录 `assets/ae2_qof/guidenh/_zh_cn|_en_us` 由 GuideNH 自动发现注册；物品绑定经页面 frontmatter `item_ids`
- GuideNH 未安装时零影响；`@Mod dependencies` 声明软依赖 `after:guidenh`

---

## 3.7.0 - 二合一终端多形态（线缆面板部件 + 手持无线）

> 作者：wztwzt | 更新时间：2026-08-23 | 基于 3.6.1

### 新增：样板与接口二合一终端面板（部件形态）

- 新物品「样板与接口二合一终端面板」：可像原版 ME 终端一样安装到 AE2 线缆/泛用线缆（FMP）任意面上
- 外观与原版 ME 终端部件一致（三层显示器造型 + 通道/供电状态灯），需要 ME 通道并消耗 idle 电力
- GUI 与方块形态完全一致（面板编辑 + 接口列表 + 上传/撤回/交换按钮全套），三种形态共用同一容器逻辑
- 样板槽与编辑快照经部件 NBT 存入宿主线缆；扳手拆下返还物品，数据随部件保留

### 新增：无线二合一终端（手持）

- 新物品「无线二合一终端」：随时随地右键打开完整二合一界面，**支持跨维度**（任意地点、任意维度）
- **绑定方式与原版无线终端一致**：放入 ME 安全终端编码槽完成绑定（NBT `encryptionKey`）
- 安全终端被拆除后终端自动失效（打开提示"站点无法定位"，已打开的界面自动关闭）；重绑新站即可恢复
- 免电设计（无需充电）；对网络的存取权限仍由安全终端生物卡强制，绑定不绕过任何权限
- 面板数据（75 格编辑快照）持久化在物品 NBT，关界面即回写

### 技术说明

- 三形态（方块/部件/手持）统一抽象为 `IMergedTerminalHost` 宿主接口，Container/Gui/PatternContainer 业务层零分叉
- 无线定位复用 AE2 LocatableRegistry + `IWirelessTermHandler.hasInfinityRange` 官方跨维度钩子；权限校验链 performCheck 全量复用（本地化错误消息免费）
- 零新增 Mixin；`ContainerTerminalResolver` 天然兼容三形态（anchor 反射沿类层级）

---

## 3.6.1 - 深度审查修复批次（智能倍增/网络/客户端）

> 作者：wztwzt | 更新时间：2026-08-23 | 基于 3.6.0

### 修复（P0/P1）

- **#73** 智能倍增大订单（如 1T）客户端无响应：GT 样板输入机 `isBusy()` 恒 false 导致每 tick 重复推送巨量材料，现倍增推送成功后同 tick 冷却
- **#46** 合成完成通知包未切客户端主线程 → 数据竞争，已归队
- **#47** 无线高亮开关在专用服务器只能开不能关：状态改由包参数携带
- **#45** 网络包数组长度无上界 OOM DoS：4 个包解码钳制（≤64/1024/1024/256）
- **#48** NEI 叠加层开关改纯客户端本地设置，多人登录不再被服务端值覆盖；README 注明 `/apu-overlay` 仅单机/局域网可用

### 修复（P2/P3）

- **#51** 智能倍增探测优化：容量探测指数扩张+区间二分（31 次→个位数 probe）；功率探测有限上界查询（O(P)→通常 O(1)）
- **#52** 渲染热路径：RenderItem 复用 / tooltip 流体识别 3 遍并 1 遍 / 数量格式化记忆化
- **#57** 超大网络供应器列表发送前按 32KB 包预算截断，不再静默失效

### 行为调整

- **#49** NEI tooltip 网络存量缓存改时间窗过期：终端开启时实时刷新；进 NEI 配方界面依然显示；彻底退出终端 5 分钟后自动消失（原"关闭即清"方案经用户反馈回退）

### 复核结论

- **#53** 无线连接器跨维度实际已支持（审查误判），拒绝分支为不可达死代码仅加注释
- **#55** 死代码按仓库规范仅标记不删除

### 已知问题

- #50 无线全局频道无归属权维持现状（用户决策不做）

---

## 2026-08-23 - 全代码库深度审查报告（仅登记问题，无代码变更）

> 作者：wztwzt | 审查时间：2026-08-23 | 版本基线：3.6.0
> 范围：`src/main/java` 全部约 120 个 Java 源文件 + `mixins.ae2_qof.json`；重点为**前十三个功能的实现完整性**、服务端 tick 与 Mixin 注入正确性、客户端渲染热路径性能、网络包安全。
> 方法：三路并行静态审查（① 客户端渲染/NEI 叠加层；② 服务端 Mixin/智能倍增/强化 IO 端口；③ 网络包安全 + 十三功能逐项核对），关键结论均经人工二次复核源码确认。

### 一、十三功能核对结论

**13 项功能全部存在完整代码路径（GUI 按钮 / Mixin / 网络包 / 服务端处理器四环齐备），无缺失项：**

| # | 功能 | 结论 | 关键证据链 |
|---|---|---|---|
| 1 | NEI 样板上传/撤回/交换 | ✅ 完整 | `GuiUploadButtonHandler` 四按钮 + `UploadPatternPacket`/`RecallPatternPacket`/`SwapPatternPacket` + 三策略选择 `ProvidersListS2CPacket` |
| 2 | NEI 取物品/合成下单 | ✅ 完整 | `MixinPanelWidgetClick` + `ExtractItemPacket`（SIMULATE 预检+归还防丢物）/`RequestCraftingPacket` 双路径 |
| 3 | NEI tooltip 存量/可合成 | ✅ 完整 | `NetworkTooltipHandler` + `NetworkInventoryCache`（按 item+damage 键，忽略普通 NBT 差异） |
| 4 | NEI 书签数量叠加 | ✅ 完整 | `MixinPanelWidgetDraw`（PanelWidget.draw TAIL）+ `NetworkInventoryDrawHandler` |
| 5 | 合成完成通知 | ✅ 完整（含缺陷 #46） | `submitJob` 捕获发起者 + `completeJob` 校验密钥后发包 + `CraftingNotificationOverlay` 绘制 |
| 6 | 合成重新规划 Replan | ✅ 完整 | `MixinGuiCraftConfirm` + `ReplanPacket` + `Replanner`（对已完成模拟的 job 重提 beginCraftingJob） |
| 7 | 强化 IO 端口 | ✅ 完整 | `TileExIOPort` + `MixinTileIOPort` @ModifyVariable（long 溢出钳制 + 热加载） |
| 8 | 无限水岩浆磁盘 | ✅ 完整 | `ItemInfinityWaterLavaCell`（AEBaseInfiniteCell + 配方 `"wbw"," "," "` 与 README 一致） |
| 9 | 无线收发器+连接器 | ✅ 完整（含缺陷 #53） | wireless/ 整包；「跨维度」仅收发器链路成立，连接器绑定实际拒绝跨维度 |
| 10 | 石英切割刀复制名称 | ✅ 完整 | `KnifeNameCopyHandler`（HIGHEST 右键事件 + GT 单方块/多方块名解析 + 剪贴板） |
| 11 | F 键搜索填充 | ✅ 完整 | `KeyInputHandler`（NEI IContainerInputHandler，appeng./ae2fc GUI 判定 + 反射定位搜索框） |
| 12 | NEI 叠加层开关 | ⚠️ 含缺陷 #48 | `CommandOverlay` 注册位置导致专用服务器无命令；OV 多人权威归属混乱 |
| 13 | 智能倍增 | ✅ 完整（含缺陷 #44/#51/#58） | 安全边界全对齐 README；注入接管/批量记账/溢出钳制均在 |

**Mixin 注入正确性评估（对照 rv3-beta-977 dev jar 逐一实证）**：@Shadow 字段与方法、@Inject 目标（`executeCrafting` HEAD+cancellable、`submitJob` RETURN、`handleCraftBranchFailure`/`completeJob` TAIL、`DualityInterface.writeToNBT/readFromNBT` TAIL、`ContainerInterface.<init>` RETURN）、反射目标（`TaskProgress.value`/`consumeCraftSession()`/`finalOutput` 私有内部类/`CraftingCpuDiagnostics`/静态 `getServerTick()` 等）**全部命中，零 @Overwrite/@Redirect**；智能路径反射失败与执行异常均有安全降级回原版。HEAD 注入 + cancel 替代 @Overwrite 保留了原方法字节码骨架，PH `MixinInstantComplete` 等其它 mod 注入不受破坏。

### 二、新增风险登记摘要（#44-#58，详见下方登记表）

| 编号 | 摘要 | 等级 |
|---|---|---|
| #44 | 智能倍增 PH 介质 `pushPatternMulti` 返回 0 回退单发时按 N 轮记账（实际仅交 1 轮材料）→ 少产出 + 白扣功率 + 任务假完成 | 🔴 |
| #46 | `CraftingCompletePacket`(S2C) 未切客户端主线程，Netty IO 线程写非线程安全队列 | 🔴 |
| #45 | `RequestProvidersListPacket` 数组长度无上界 → 恶意包 OOM DoS（另有 3 个 S2C 同类） | 🟡 |
| #47 | 无线高亮开关服务端读客户端静态字段 → 专用服务器只能开不能关 | 🟡 |
| #48 | `/apu-overlay` 专用服务器不可用 + OV 开关多人权威归属混乱 | 🟡 |
| #49 | `NetworkInventoryCache.invalidate()` 从未被调用 → 缓存永不过期显示陈旧数据 | 🟡 |
| #50 | 无线全局频道无归属权，任何玩家可删他人频道 | 🟡 |
| #51 | 智能倍增容量二分固定 31 轮 do-while 每次推送重跑 + 全网电力探测 O(P) | 🟢 |
| #52 | 渲染热路径浪费：每帧 new RenderItem / tooltip 流体识别×3 遍×每槽位 / 格式化无 memo | 🟢 |
| #53 | README 功能 9「跨维度」与实现不符（连接器拒绝跨维度死分支） | 🟢 |
| #54 | 8 个文件残留 `System.out.println` 调试日志 | 🟢 |
| #55 | 死代码遗留（lastProviderName/getLastUpdateTick/BUTTON_HALVE_ID/Replanner 等） | 🟢 |
| #56 | `docs/MOD_MAP.md` 为空模板，违反文档驱动规范 | 🟢 |
| #57 | `ProvidersListS2CPacket` 无应用层尺寸预算，超大网络静默失效 | 🟢 |
| #58 | 智能倍增部分提前 return 分支疑似遗漏 `parallelismProvider` 回写（静态审查发现，待复核） | 🟢 |

### 三、修复优先级建议

- **P0（发布前必修）**：#44 记账缺陷、#46 线程归队
- **P1**：#45/#47/#48/#49/#50（安全与专用服正确性）
- **P2**：#51/#52（大网络性能）
- **P3（卫生整改）**：#53/#54/#55/#56/#57/#58

---

## 3.6.0 - 二合一终端面板体验升级批次

> 作者：wztwzt | 更新时间：2026-08-22

### 新增：样板回读（二次编辑）

- 把编码好的样板放回 OUT 槽，自动解码回填面板格子（输入/输出/模式/替代开关一并恢复），无需重新拖放配方
- 数据链路：`ICraftingPatternDetails` 主路径 + GT 终极样板 NBT（`in`/`out` AE2 栈格式）兜底读取
- 流体输入还原为 GT 展示物品（tooltip 带温度/状态），与 NEI 填充时的格子表示一致；`ItemFluidDrop` 包装同样识别
- 样板内 `apu:recipeMap` 保留，回读后再编码/上传仍可识别供应器映射

### 新增：编辑快照持久化

- 关闭终端 GUI 时自动保存面板全部格子（合成 3×3 + 扩展输入 32 + 输出 32）与合成模式到方块 NBT；重新打开完整恢复
- 合成模式经 `@GuiSync(0)` 同步客户端，GUI 背景与按钮布局即时正确
- 存档兼容：纯新增 NBT 字段（`apuSavedGrid` / `apuSavedMode`），旧存档无字段按默认空面板处理

### 新增：PH 编程工具箱 MK.II 适配

- 二合一终端 NEI 转写时，自动把配方中 `stackSize==0` 的不消耗催化剂替换为对应编程电路；工具箱处于兜底模式且配方无催化剂时追加归零电路
- 反射调用 PH API（`holding()` / `addEmptyProgCiruit()` / `ItemProgrammingCircuit.wrap`），PH 未安装时自动跳过、零影响
- 补齐与原生样板终端的能力差异：原生 hook 位于 NEE `GregTech5RecipeProcessor`，二合一终端走自研直通链路绕过了该注入点

### 新增：装配矩阵上传按钮（AM）

- 面板新增 `AM` 按钮（仅合成模式且 GTNL 已安装时显示）：点击将编码好的样板上传至网络中 GTNL 装配矩阵样板库
- 行为对齐 GTNL 原生样板终端按钮：OUT 槽为空先编码；仅接受普通合成样板；矩阵已有相同输出时提示并返还空白样板；否则插入第一个有空位的矩阵并清空 OUT 槽
- 全程反射访问 GTNL，模组未安装时按钮隐藏

### 修复：流体解析严格匹配（「气态氧变液态氧」根因）

- 根因：`findFluidByName()` 旧模糊匹配用 `contains` 双向包含——`"liquidoxygen".contains("oxygen")` 为真，HashMap 无序遍历导致气态氧被随机解析成液态氧写入样板 NBT
- 修复：改为精确匹配 → 完全相等 → 唯一前缀匹配 → 多候选放弃（宁可不解析也不写错流体）
- 附带：识别 ae2fc `ItemFluidDrop` 物品（NBT `Fluid` 键）参与流体解析，重编码不再退化为普通物品序列化

### 修复：数量编辑与物品消失

- 移除数量编辑 999 硬上限；超大输入 clamp 到 `Integer.MAX_VALUE` 防溢出
- **输出格禁止中键编辑**：编辑后 `getAndUpdateOutput()` 配方重算会覆盖/清空输出格（物品消失根因之一），客户端+服务端双重拦截
- `setStackSize` 后补 `slot.onSlotChanged()`
- 中键编辑覆盖层移至背包区域居中显示，交互改为模态弹窗（点击覆盖层以外关闭并吞掉点击，防止误触下方槽位）；标题「编辑数量:」/「重命名:」
- Shift+点加号=乘法、Shift+点减号=除法（右键减号同为除法），独立 ÷ 按钮移除

### 修复：Shift+滚轮 OreDict 替换循环推进

- 原实现向上滚永远跳第 0 个候选、向下滚跳最后一个；改为基于当前物品在候选序列中的索引循环推进
- 新增候选查询包（`RequestReplaceCandidatesPacket` / `ReplaceCandidatesPacket`）供预览扩展使用

### 其他

- `TileMergedTerminal` 实现 `IPowerChannelState`（对齐 TileExIOPort 模式），WAILA 等可正确读取供电/频道状态
- 面板按钮布局调整：上传 `↑`/召回 `←` 贴紧编码按钮两侧，交换 `⇄` 移入处理模式右上 AE 按钮区（合成模式隐藏），`OV` 固定右下

---
# AE2 QoL - Changelog

> 当前版本：3.6.1 | 适配：GTNH 2.9.0-beta-1 | 依赖：AE2 `rv3-beta-977-GTNH`，ae2fc `1.5.88-gtnh`

---

# 功能总览

> 状态图例：✅ 可用 ｜ ⚠️ 已失效（需修复） ｜ 🕐 规划中

| 功能 | 核心类 | 状态 |
|---|---|---|
| NEI 样板上传/撤回/交换（样板终端 GUI 内 4 个按钮） | `client/event/GuiUploadButtonHandler` + `network/UploadPatternPacket`/`RecallPatternPacket`/`SwapPatternPacket` | ✅ 可用 |
| Provider 列表请求 + 三策略自动上传 + 选择界面 | `network/RequestProvidersListPacket` + `network/ProvidersListS2CPacket` + `client/gui/GuiProviderSelect` | ✅ 可用 |
| 配方映射持久化（内置 47+ 条 GT 配方池映射） | `util/RecipeNameUtil` + `common/RecipeMapNameConfig` + `client/ClientRecipeNameUtil` | ✅ 可用 |
| **NEI 配方页 AE 角标**（编码样板图标 + 数量角标） | `mixin/nei/MixinNEIRecipeWidget` | ✅ 可用（3.1.0 改为注入 `draw(II)V`，功能恢复） |
| NEI 书签面板数量/可合成角标 | `mixin/nei/MixinPanelWidgetDraw` + `client/NetworkInventoryDrawHandler` | ✅ 可用 |
| NEI 悬浮 tooltip（青色存量 + 绿色可合成；流体容器直接显示 `mB` 流体量） | `client/nei/NetworkTooltipHandler` | ✅ 可用 |
| NEI Shift+左键提取 / 中键合成下单 | `mixin/nei/MixinPanelWidgetClick` + `network/ExtractItemPacket`/`RequestCraftingPacket`/`CraftingResponsePacket` | ✅ 可用（3.0.1 修复服务器踢出） |
| 合成完成通知（屏幕横幅 + 音效） | `mixin/ae/MixinCraftingCPUCluster` + `network/CraftingCompletePacket` + `client/render/CraftingNotificationOverlay` | ✅ 可用 |
| 合成重新规划（Replan） | `mixin/ae/MixinGuiCraftConfirm` + `network/ReplanPacket` + `util/Replanner` | ✅ 可用 |
| 强化 IO 端口（方块 + 传输倍率） | `block/BlockExIOPort` + `tile/TileExIOPort` + `mixin/ae/MixinTileIOPort` | ✅ 可用 |
| 无限水岩浆磁盘 | `item/ItemInfinityWaterLavaCell` | ✅ 可用 |
| 无线收发器 + 无线连接器（跨维度 + 直连绑定） | `wireless/` 包全套 | ✅ 可用 |
| 石英切割刀 Shift+右键复制方块/AE部件/GT机器名 | `client/event/KnifeNameCopyHandler` | ✅ 可用 |
| F 键将鼠标下物品名填入终端搜索框 | `client/event/KeyInputHandler` | ✅ 可用 |
| 叠加层开关 `/apu-overlay` + GUI OV 按钮 | `client/CommandOverlay` + `client/OverlayConfig` | ✅ 可用 |
| **智能倍增（Smart Doubling）**：ME 接口/样板输入机复选框 + CPU 一次性推送 N 轮（默认不限 0=不限，可配） | `api/ISmartDoublingMedium` + `mixin/ae/MixinDualityInterface` + `mixin/ae/MixinCraftingCPUCluster` + `mixin/ae/MixinGuiInterface`/`MixinContainerInterface` + `mixin/gt/MixinMTEHatchInputBus` | ✅ 可用（3.2.0；3.3.2 兼容 GTNotLeisure 超级接口；3.3.3 支持 GT/SNL/PH 样板输入机；3.3.5 修复实测失效；3.3.6 默认 0=不限；3.3.7 批量记账/功率 O(1) 修复大订单卡死） |
| 统一配置文件 `settings.json` + 热加载 + OP 命令 `/ae2qof reload` + 游戏内配置 GUI（含范围显示 + 名字映射热编辑） | `Config` + `CommandAe2QoL` + `client/gui/ConfigGuiFactory`/`GuiConfigScreen` + `network/ConfigSetPacket`/`ConfigUpdatePacket` | ✅ 可用（3.3.0；3.3.6 新增 GUI 页面；3.3.7 范围显示 + 映射编辑） |
| **F：样板 + 接口二合一终端**（独立有线方块） | `merged/GuiMergedTerminal` + `ContainerMergedTerminal` + `PatternContainer` + `BlockMergedTerminal`/`TileMergedTerminal` + `client/event/MergedTerminalPanelHandler` + `client/gui/MergedPanelLayout` + `network/MergedTerminalActionPacket`/`MergedTerminalResultPacket` + `api/IMergedPatternTerminal` | ✅ 可用（3.4.0 起；3.5.0 改为独立有线方块 + 原生 AE2Things 风格面板，移除两个 mixin；3.5.1 修复 openContext NPE 崩溃/NEI 返回错位/处理样板改终极样板/网络拉空白样板/NEI「+」与 `↓` 读回/隐藏 NEI 面板）；**3.6.0 新增：样板回读二次编辑、编辑快照持久化、PH 编程工具箱适配、装配矩阵上传按钮（AM）、流体解析严格匹配修复、数量上限移除与输出格禁编、覆盖层模态化 |
| **自适应电网系统**（终端+4仓+监控+列表） | `hatch/adaptive/AdaptiveNetTerminal`/`AdaptiveNetHatch`/`AdaptiveNetLaserHatch`/`AdaptiveNetDynamoHatch`/`AdaptiveNetLaserTargetHatch` + `AdaptiveNetwork`/`AdaptiveNetworkManager`/`AdaptiveHatchHelper`/`HatchType`/`HatchListCache`/`GridEnergyStats` + `network/HatchListSyncPacket`/`HatchActionPacket` | ✅ 可用（3.17.0；3.18.0 重构为4仓类型+4-tab UI+权限指纹+自动迁移；3.18.1-fix1 修复监控速率单位/列表dirty/50行上限） |

# 已知风险登记表

> 等级：🔴 高（可能崩溃/丢物/踢人） ｜ 🟡 中（潜在） ｜ 🟢 低。
> 状态：❌ 未修复 ｜ ✅ 已修复 ｜ ⏳ 已兜底（防踢但不防业务异常）。
> 本表用于每次改动后快速回归检查，避免修复引发恶劣问题。

| # | 风险 | 位置 | 等级 | 状态 |
|---|---|---|---|---|
| 1 | 合成通知 `(EntityPlayerMP)` 强转：假玩家/非 MP 玩家发起合成 → `ClassCastException` 打崩服务端线程 | `mixin/ae/MixinCraftingCPUCluster.java:90` | 🔴 | ✅ |
| 2 | 长合成任务期间玩家下线 → `completeJob` 遍历已断线玩家并 `sendTo` → NPE + 内存滞留 | `mixin/ae/MixinCraftingCPUCluster.java:74-90` | 🔴 | ✅ |
| 3 | 提取物品丢失：先 `MODULATE` 从网络扣物品，再塞背包；背包满/部分失败时**剩余物品凭空消失** | `network/ServerTerminalHelper.java:145-156` | 🔴 | ✅ |
| 4 | 样板撤回无所有权校验：共享网络可**窃取/清空**其他玩家接口中的样板 | `network/RecallPatternPacket.java` | 🔴 | ✅ |
| 5 | 全部 C2S 包在 **Netty IO 线程**执行，未 `addScheduledTask` 归队 → 并发访问 grid/container 与 tick 竞争（CME/状态不一致） | 所有 C2S Handler | 🔴 | ✅ |
| 6 | NEI 配方页 AE 角标注入点失效，功能不工作 | `mixin/nei/MixinNEIRecipeWidget.java:39` | 🟡 | ✅ |
| 7 | 样板上传无所有权校验：共享网络可向任意 provider 植入垃圾样板 | `network/UploadPatternPacket.java` | 🟡 | ✅ |
| 8 | GT `RecipeMap.ALL_RECIPE_MAPS` 全量反射扫描无速率限制 → 恶意连发卡服 | `network/RequestProvidersListPacket.java:146` | 🟡 | ✅ |
| 9 | IO 端口传输倍率 `itemsToMove *= rate` 极端配置下 long 溢出（配置上限 Integer.MAX_VALUE） | `mixin/ae/MixinTileIOPort.java:21` | 🟡 | ✅ |
| 10 | 收发器动作无权限校验 + 无 try/catch：可对任意坐标 Tile 发动作，异常踢人 | `network/WirelessActionPacket.java` | 🟡 | ✅ |
| 11 | 合成下单无全局 try/catch：服务端异常直接踢人 | `network/RequestCraftingPacket.java` | 🟡 | ✅ |
| 12 | 提取包无全局 try/catch + 恶意负数 count | `network/ExtractItemPacket.java` | 🟡 | ✅ |
| 13 | 交换样板反射字段 null → NPE；改库后未 `saveChanges` → 输出槽显示与真实内容不同步 | `network/SwapPatternPacket.java` | 🟡 | ✅ |
| 14 | 日志刷屏：流体缓存逐条 `LOG.info` / 书签每次传输 `System.out.println` | `mixin/nei/MixinGuiMEMonitorable.java` / `mixin/nei/MixinDefaultOverlayHandler.java` | 🟢 | ✅ |
| 15 | 所有自定义包 `fromBytes` 解码异常 → FML 断连踢玩家 | 全部 `network/*Packet` | 🔴 | ✅ 已兜底（3.0.1 全包 try-catch） |
| 16 | `CraftingResponsePacket` ItemStack 序列化字节错位 → `DecoderException` 踢人 | `network/CraftingResponsePacket.java` | 🔴 | ✅ 已修复（3.0.1 改 String 传输） |
| 17 | Replan 点击 `lists.clear()` 误清 map 导致 NPE 崩溃 | `util/Replanner.java` | 🔴 | ✅ 已修复（3.0.1） |
| 18 | 合成通知/IO 端口 mixin 在 `server` 列表单机不注入 → 功能无效 | `mixins.ae2_auto_pattern_upload.json` | 🟡 | ✅ 已修复（3.0.1 移入公共列表） |
| 19 | 流体误判：`FluidRegistry.getFluid(itemDamage)` 把 damage 命中流体 ID 的物品（damage=0→水）误判为流体 → 随机物品显示 mB 量 | `client/NetworkInventoryCache.java`（3.0.2 引入，3.1.2 修复） | 🟡 | ✅ 已修复（3.1.2 改类名+NBT 识别，见 3.1.2 条目） |
| 20 | 智能倍增 `@Overwrite executeCrafting` 全量重写 CPU 主循环：移植偏差导致合成丢物/倍率错账；N× 放大 long 溢出 | `mixin/ae/MixinCraftingCPUCluster.java` | 🔴 | ✅ 已修复（3.2.0 逐行移植 + N==1 走原版路径；反射失败安全降级；3.3.5 改 GTLCore 式单次推送，功率/原料不足按可提取轮数钳制 N，异常回退原版） |
| 21 | 智能倍增 `pushPattern` 只返回成功布尔，无实际轮数反馈：部分提取/缓冲时 CPU 与接口记账不一致 → 超产或漏产 | `mixin/ae/MixinCraftingCPUCluster.java` + `MixinDualityInterface.getMaxMultiplier` | 🟡 | ✅ 已修复（3.3.5 GT/PH 按实际推送轮数记账；PH 走 `pushPatternMulti` 返回实际轮数，GT 单次 `pushPattern` 收 N× 一次记账 N 轮） |
| 22 | 配置文件热加载：`settings.json` 语法错误 / 值越界 / 编辑中途被读取 → 解析失败或字段不一致 | `Config.reload` + `ensureFresh`（3.3.0 引入） | 🟢 | ⏳ 已兜底（解析失败保留上次生效值；数值越界 clamp 回默认；mtime 校验限流 1 秒一次） |
| 23 | mixin 冲突：`@Overwrite executeCrafting` 整体替换方法体 → 其它模组（ProgrammableHatches `MixinInstantComplete`）对同一方法的 `@Inject/INVOKE` 找不到注入点崩溃 | `mixin/ae/MixinCraftingCPUCluster.java`（3.2.0 引入 @Overwrite） | 🔴 | ✅ 已修复（3.3.1 改 `@Inject(HEAD)+cancel`，保留原方法字节码结构；仅在存在智能倍增任务时接管 tick） |
| 24 | `@GuiSync(19)` 与 GTNotLeisure `ContainerSuperInterface` 的 `@GuiSync(19) sidelessMode` 同 id 冲突 → `DataSynchronization.collectFields` 遍历类层级发现重复 key 抛 `IllegalStateException` 崩溃 | `mixin/ae/MixinContainerInterface.java`（3.2.0 引入 @GuiSync(19)） | 🔴 | ✅ 已修复（3.3.2 改 `@GuiSync(30)`，高于 AE2 链内 18 且不与 GTNL 19 冲突） |
| 25 | `MixinMTEHatchInputBus` 应用于 GT 输入仓全族（普通总线/补货输入仓/样板输入仓），注入的 NBT 保存/加载方法对全类族生效 | `mixin/gt/MixinMTEHatchInputBus.java`（3.3.3 引入） | 🟢 | ⏳ 已兜底（`instanceof ICraftingProvider` 门控，仅样板输入机启用；开关默认关闭；NBT key `ae2qolSmartDoubling` 带独立前缀不冲突） |
| 26 | GT/PH/GTNL ModularUI 与 GUI 按钮注入点偏移：GTNL 超级二合一接口方块/面板两形态布局相差 18px；PH 面板布局不同 → 按钮不显示或遮住翻页 | `mixin/gt/MixinMTEHatchCraftingInputMEGui.java` + `mixin/gt/MixinDualInputHatchUI.java` + `mixin/ae/MixinGuiSuperDualInterface.java`（3.3.3 引入） | 🟢 | ⏳ 已兜底（GTNL 按 host 形态动态计算偏移；注入点经 javap 逐一验证存在；配置级 `required=false`，注入失败仅警告不崩溃） |
| 27 | 自动上传把 GT/PH 样板输入机当普通 `IInventory`（GT `IMetaTileEntity extends ISidedInventory`），通用库存排样板槽之前 → 编码样板误投进原料缓存槽，多方块收不到配方 | `network/UploadPatternPacket.java` + `network/RequestProvidersListPacket.java` + `network/RecallPatternPacket.java`（3.3.4 修复） | 🟢 | ✅ 已修复（3.3.4 改用 `IInterfaceViewable.getPatterns()` 优先定位专属样板槽；GT/PH 写入后 `markDirty` 持久化，`setInventorySlotContents` 触发机器内部重建与网络同步） |
| 28 | 智能倍增（GT/PH 样板输入机）实测失效：功率门槛 `sum*effectiveN` 不足即 `continue` 跳过介质（无回退）→ CPU 永不推送；`getExtractItems` 严格全量匹配导致 N 静默降为 1 → 勾选后完全无效 | `mixin/ae/MixinCraftingCPUCluster.java`（3.3.3 引入） | 🔴 | ✅ 已修复（3.3.5 改 GTLCore 式：原料不足按 SIMULATE 可提取轮数钳制 N、功率不足逐轮下调 N、N==1 走原版路径、`onExecuteCrafting` try/catch 异常回退原版不拖死 CPU） |
| 29 | 游戏内配置 C2S 包无权限校验：任何玩家可改 `settings.json`（改 `io_port_rate` 刷倍率/改倍增上限） | `network/ConfigSetPacket.java`（3.3.6 引入） | 🟡 | ✅ 已修复（服务端 `canCommandSenderUseCommand(2, "ae2qof")` OP 校验 + key/范围白名单校验，非 OP 直接丢弃） |
| 30 | 智能倍增 0=不限后 `N` 可能等于剩余全部轮数：`remaining` 为 long 但推送侧用 int，>2^31 时 `(int)` 强转溢出为负 → 死循环/错账 | `mixin/ae/MixinCraftingCPUCluster.java` `ae2qol$smartMultiplier`（3.3.6 引入） | 🔴 | ✅ 已修复（`cap = (int) Math.min(cap, Math.min(remaining, Integer.MAX_VALUE))` 封顶；GT 仓 `getMaxMultiplier` 返回 `Integer.MAX_VALUE`，`roundSize*mid` 为 long ≤2^62 不溢出） |
| 31 | 智能倍增 0=不限且下单 10000+ 轮时 `ae2qol$accountSmartPush` 逐轮记账：大 N 下单有可见卡顿 | `mixin/ae/MixinCraftingCPUCluster.java`（3.3.6 行为变更） | 🟢 | ✅ 已修复（3.3.7 批量记账 + 功率钳制 O(1) + int 溢出钳制） |
| 32 | 批量记账后 `waitingFor` 单栈数量可超 `Integer.MAX_VALUE`（long 承载，语义等价） | `mixin/ae/MixinCraftingCPUCluster.java`（3.3.7） | 🟢 | ⏳ 已兜底（long 算术，无溢出；AE 内部以 long 承载堆叠） |
| 33 | O(1) 功率钳制与逐轮递减存在 <0.01 AE 的舍入差 | `mixin/ae/MixinCraftingCPUCluster.java`（3.3.7） | 🟢 | ⏳ 已兜底（保留原版 `requiredPower - 0.01` 兜底判断，行为一致） |
| 34 | `ClientState.removeRememberedProvider` 为新增客户端方法，仅本地生效 | `client/ClientState.java`（3.3.7） | 🟢 | ✅（映射本就仅客户端使用） |
| 35 | 配置页两页切换 `initGui` 重建控件，字段值需保留 | `client/gui/GuiConfigScreen.java`（3.3.7） | 🟢 | ✅ 已核对（TextField 对象复用，跨页不清空） |
| 36 | 二合一终端面板混入依赖 `@Shadow` MCP 名运行时解析（GTNH 去混淆环境正常；若未来 SRG 重映射则面板失效） | `mixin/ae/MixinGuiInterfaceTerminal.java`（3.4.0） | 🟢 | ✅ 已移除（3.5.0 删除该 mixin，改为直接继承 `GuiInterfaceTerminal`，不再依赖 `@Shadow`） |
| 37 | `InterfaceTerminalList` 为私有内部类 → 面板按钮/槽点击需绕过 masterList 手动分发；面板区域与视图口右缘重叠 | `merged/GuiMergedTerminal.java`（3.4.0 起） | 🟢 | ✅ 已兜底（3.5.0 直接 override `mouseClicked`，`isInPanel` 判定优先于列表项；按钮 id 940-953 高于列表项；重叠区面板优先，用户反馈后调整） |
| 38 | 二合一终端上传：编码槽为空或 NBT 无 `apu:recipeMap` 且无后备时静默返回，无提示 | `client/event/MergedTerminalPanelHandler.java` `handleUpload`（3.4.0） | 🟢 | ⏳ 已兜底（不抛异常；编码后上传走 recipeMap 分支；升级走 ICraftingPatternDetails 降级） |
| 39 | NEI 配方填充（`MixinGuiRecipe`）依赖 NEI 配方页 GUI 内部结构，NEI 版本升级可能失效（仅影响 `N` 按钮） | `mixin/nei/MixinGuiRecipe.java`（3.4.0） | 🟡 | ⏳ 已兜底（`required=false` + try/catch，失败仅 N 按钮无效，其余面板功能正常） |
| 40 | 二合一终端编码/清空/×2/模式包无服务端权限校验，但仅作用于玩家自身打开的容器 | `network/MergedTerminalActionPacket.java`（3.4.0） | 🟢 | ⏳ 已兜底（操作限于玩家 own container，无网络侧越权面） |
| 41 | 面板悬垂区绘制采用 `xSize=1000` 放大法：槽位命中依赖 `GuiContainer.getSlotAtPosition` 使用 `guiLeft/guiTop` 字段（不随 xSize 重算），已验证不破坏槽点击 | `merged/GuiMergedTerminal.java` `drawScreen`（3.5.0） | 🟢 | ✅ 已兜底（javap 核对 `func_146978_c`/`getSlotAtPosition` 用字段坐标；`initGui` 按 xSize=209 计算 guiLeft，命中逻辑不受影响） |
| 42 | 面板按钮/滚动条/页码为客户端静态字段，仅随 GUI 打开重置；多容器/多窗口切换时由每帧 `reposition` 从客户端容器刷新覆盖 | `client/event/MergedTerminalPanelHandler.java`（3.5.0） | 🟢 | ✅ 已兜底（drawFG 每帧以 `pc.isCraftingMode()/isInverted()/getActivePage()` 重刷静态，状态不串窗口） |
| 43 | `GuiTabButton` 图标渲染需 `RenderItem`：反射读 `GuiScreen.itemRender`（protected static），失败回退 `new RenderItem()` | `client/event/MergedTerminalPanelHandler.java` `getRenderItem`（3.5.0） | 🟢 | ✅ 已兜底（try/catch + 回退，反射失败仅 tab 图标缺失，不影响按钮功能） |
| 44 | 智能倍增 PH 介质记账缺陷：`useMulti && effectiveN>1` 时按 **1 轮量**提取材料（target 不乘 N），若 `pushPatternMulti` 返回 `accepted==0`（介质忙/缓冲满）则落到下方 `pushPattern` 单发回退分支；该分支因 `effectiveN>1` 走 GT 倍增记账 → 实际只交付 1 轮材料却**扣 N 轮功率、executedTasks+=N、taskValue-=N** → 合成少产出 N-1 轮、白扣功率、任务提前假完成（材料未丢，留在网络存储，但订单数量错误） | `mixin/ae/MixinCraftingCPUCluster.java:764-839`（回退分支判定应为 `!useMulti && effectiveN>1`；useMulti 回退时须走原版逐轮记账） | 🔴 | ✅ 已修复（→ #71，2026-08-23） |
| 45 | 网络包 OOM DoS：`readItemStackArray` 直接 `new ItemStack[buf.readInt()]` 无上界钳制——恶意 C2S 包 len=2^31-1 触发瞬时巨量分配（分配先于读取发生，外层 catch(Throwable) 接不住已打爆的堆压力）；同类 S2C 预分配 `ArrayList<>(readInt())` 见 `ProvidersListS2CPacket` / `WirelessHighlightPacket` / `WirelessChannelSyncPacket`（低危：服务端→自己客户端）。修复：四处解码长度钳制（镜像 `MergedTerminalActionPacket` 超界归零风格）——配方数组 ≤64、供应器/高亮列表 ≤1024、频道列表 ≤256，超界按空容器处理，合法包不受影响 | `network/RequestProvidersListPacket.java:107-114` 等 4 文件 | 🟡 | ✅ 已修复（2026-08-23） |
| 46 | `CraftingCompletePacket`(S2C) Handler 未切客户端主线程：Netty IO 线程直接向非线程安全 `ArrayDeque`（CraftingNotificationOverlay.events）add，渲染线程并发 poll/draw → 数据竞争偶发崩溃/渲染异常；为全部 S2C 包中唯一漏归队者（其余均已 `func_152344_a`）。修复：Handler 业务逻辑包进 `mc.func_152344_a` 归队主线程，镜像项目内其余 S2C 包既有模式 | `network/CraftingCompletePacket.java:56-65` | 🔴 | ✅ 已修复（2026-08-23） |
| 47 | 无线高亮开关失效于专用服务器：`handleToggleHighlight` 在**服务端**读客户端静态字段 `ClientState.highlightEnabled`（仅客户端 WirelessHighlightPacket.Handler 写入），专用 JVM 恒 false → 高亮只能开不能关（单机同 JVM 共享静态字段才碰巧正常）。修复：目标状态由包参数携带——客户端发送 `ACTION_TOGGLE_HIGHLIGHT` 时传 `!ClientState.highlightEnabled`（modeValue 字段在该动作中原本空闲），服务端改用 `msg.modeValue`，无状态、专用服/单机行为一致 | `network/WirelessActionPacket.java:266` + `wireless/gui/GuiWireless.java:339` | 🟡 | ✅ 已修复（2026-08-23） |
| 48 | NEI 叠加层开关双问题：① `/apu-overlay` 注册于 `ClientProxy.serverStarting` → 仅单人/局域网主机存在命令，**专用服务器不可用**（只能用 OV 按钮）；② 多人时 GUI OV 按钮写本地 settings.json，会被登录时 `ConfigUpdatePacket` 的服务端值覆盖 → 开关权威归属混乱（本地 vs 服务端二义性）。修复（按决策仅修②+README 注明①）：NEI 叠加层为纯客户端渲染功能，登录同步不再覆盖客户端本地 `nei_overlay_enabled`——`Config.applyAll` 去掉 overlay 参数（包字段保留作协议兼容），README 注明 `/apu-overlay` 仅单机/局域网可用、专用服用 OV 按钮、开关为纯客户端本地设置 | `network/ConfigUpdatePacket.java` + `Config.java applyAll` + `README.md` | 🟡 | ✅ 已修复（2026-08-23） |
| 49 | 库存缓存生命周期。**最终方案：时间窗过期（5 分钟）**——用户需求模型：① 开终端时显示；② 开终端状态下进 NEI 配方界面（GuiRecipe）依然显示；③ 彻底退出终端后可不显示。技术约束：进 GuiRecipe 底层也会关闭终端容器（MC 单 GUI），"GUI 关闭即清"会误伤场景②，"永不过期"违背③。实现：`hasData()` 统一闸门加 `now - lastUpdateTick <= STALE_MS(5min)` 判断；终端开启期间 postUpdate 持续刷新时间戳永不过期，关闭后保留 5 分钟供查配方，超时 tooltip/书签角标自动消失。曾尝试 onGuiClosed 清缓存被用户反馈回退 | `client/NetworkInventoryCache.java` hasData + STALE_MS | 🟡 | ✅ 已修复（2026-08-23 用户需求澄清后） |
| 50 | 无线全局频道无归属权：任何玩家打开任意收发器 GUI 即可 `ACTION_REMOVE_CHANNEL` 删除他人全局频道并强制拆除发送端连接（共享服务器干扰向量）；频道应有创建者归属或 OP 保护 | `network/WirelessActionPacket.java` `handleRemoveChannel` | 🟡 | ❌ 未修复（2026-08-23 审查发现） |
| 51 | 智能倍增探测开销：ME 接口容量二分探测固定 ~31 轮 do-while 且每次推送重跑；全网电力探测 `extractAEPower(MAX_VALUE, SIMULATE)` 为 O(P) 网格遍历；大网络高频推送时有放大效应。修复：① 容量探测改"指数扩张 + 区间二分"——先倍增 probe 找失败点再在小区间二分，常见小容量场景从 31 次降到个位数次 `simulateAddStack`（顺带修正原实现未实测 1 轮的边界，机器满仓时准确回退逐轮）；② 功率探测查询上界改为 `sum × min(effectiveN, 4096)`——AE2 `simulateExtract` 凑够即停，有限查询通常 O(1)，电量充足时视为"电不是瓶颈"，单次推送封顶 4096 轮、剩余下一 tick 继续 | `mixin/ae/MixinDualityInterface.java:122-133` + `mixin/ae/MixinCraftingCPUCluster.java:690-706` | 🟢 | ✅ 已修复（2026-08-23） |
| 52 | 客户端渲染热路径浪费（叠加层全开 + 大网络时有可感知 GC 抖动）。修复 ①②③：① 合成通知横幅 `new RenderItem()` 每帧分配 → 静态缓存复用（dev 字段名 itemRender 与 SRG 名 field_146296_j 都尝试——原 MergedTerminalPanelHandler 同类实现在生产环境因只试 dev 名实际仍每帧 new）；② tooltip 路径同一 ItemStack 流体识别/NBT 解析 3 遍 → `NetworkInventoryCache.query()` 单次合并返回 count/craftable/fluid；③ `CountFormatter.format` 加单槽记忆化（仅渲染线程调用，无并发）。④ 无线高亮 Tessellator 批次合并**暂缓**：高亮方块数量通常个位数、独立提交开销可忽略，方案收益不抵复杂度 | `client/render/CraftingNotificationOverlay.java:103` + `client/nei/NetworkTooltipHandler.java` + `util/CountFormatter.java` + `client/NetworkInventoryCache.java` | 🟢 | ✅ 已修复（④暂缓）（2026-08-23） |
| 53 | README 功能 9 称无线连接器「支持跨维度」，审查判定实现拒绝跨维度绑定。**复核结论：审查误判，跨维度功能实际已完整支持，无需修改**——① L119 拒绝分支不可达（玩家只能右键自己所在维度的方块，te.getWorldObj() 与 player.worldObj 恒同维度）；② 各维度分别绑定后由 `WirelessBlockLinkManager.processAll` 按 `link.dimension` 用 `DimensionManager.getWorld` 跨维度取 World 建链；③ AE2 `GridConnection` 构造无维度校验（与收发器对同款机制）；④ 存档经主世界 `WirelessWorldData` 持久化 + `restoreFromWorldData` 启动恢复。已给死分支加注释标记 | `wireless/ItemWirelessConnector.java:119` + `README.md` 功能 9 | 🟢 | ✅ 已复核无问题（2026-08-23） |
| 54 | 调试日志残留：8 个文件仍有 `System.out.println`；另多处 handler 用 `t.printStackTrace()`。已清理：8 文件 println 全部删除（grep 归零）、17 处 printStackTrace 换 logger；仅 CommonProxy（6 处）/MyMod（1 处）入口保留——preInit 早期阶段 logger 可能未就绪，属既定保留 | 8 个源文件 + CommonProxy/MyMod | 🟢 | ✅ 已修复（2026-08-23，状态补记） |
| 55 | 死代码遗留（按仓库规范仅标记暂不删除）：`ClientState.lastProviderName` 字段及 `clear()`、`NetworkInventoryCache.getLastUpdateTick()` 与 put 冗余 count 参数、BUTTON_HALVE_ID 死分支、Replanner 吞异常路径等 | `client/ClientState.java` 等多处 | 🟢 | 📌 已按规范标记，不删除（2026-08-23） |
| 56 | `docs/MOD_MAP.md` 为空模板（功能↔源码映射缺失、Mixin 列表未登记），违反文档驱动开发规范 §5.1；新开发者无法按图索骥 | `docs/MOD_MAP.md` | 🟢 | ✅ 已修复（2026-08-23，随 #73 commit 填充主逻辑映射表 + Mixin 列表） |
| 57 | S2C 无应用层尺寸预算：超大网络供应器列表（ids+names+emptySlots 三列表）可超 1.7.10 自定义负载 ≈32KB 上限 → 发送侧失败、上传选择界面静默无响应。修复：服务端发送前按预算（32000 字节，留 FML 头部余量）逐条估算序列化尺寸、截断尾部供应器并记录 warn 日志；recipeMap 占用一并计入预算 | `network/RequestProvidersListPacket.java` handleMessage | 🟢 | ✅ 已修复（2026-08-23） |
| 58 | 智能倍增部分提前 return 分支疑似遗漏 `parallelismProvider.put(details, mediumListCheck)` 回写 → 并行度信息丢失致下 tick 重探测（轻微性能损耗；静态审查标记，修 #44 时一并复核） | `mixin/ae/MixinCraftingCPUCluster.java:790-793` 附近 | 🟢 | ✅ 已复核无问题（→ #72，2026-08-23） |
| 59 | 二合一终端编码产出坏样板：`encodeItemPattern` 对未填满的输出列把 null 槽写成**空 NBT compound** → `UltimatePatternHelper` 解码后 `getAEOutputs()` 含 null → `CraftingGridCache.setPatternsFromCraftingMethods:340 out.copy()` NPE。PH 仓（22179）每 tick `postMEPatternChange` 重扫即每 tick NPE 刷屏 + **AE2 合成缓存重建被中断** → CPU 永远收不到样板。原生终端 `getOutputs()` 跳过空槽故从不触发。修复：编码循环过滤 null/空槽（对齐原生语义） | `merged/PatternContainer.java` `encodeItemPattern`（3.4.0 引入） | 🔴 | ✅ 已修复（2026-08-23 实测 22179 每 tick NPE 后定位） |
| 60 | 二合一终端上传静默失效：`UploadPatternPacket.resolveTerminal/resolveOutputSlot` 仅支持原生 `ContainerPatternTerm(Ex)`，无合并终端分支 → 服务端解析返回 null 直接 return，上传从未执行；撤回因依赖 lastProviderId 连带失效。修复：resolveTerminal 委托 `ContainerTerminalResolver`（已覆盖三种终端），resolveOutputSlot 增加 `IMergedPatternTerminal.getMergedEncodedSlot()` 分支 | `network/UploadPatternPacket.java:146-170`（3.4.0 引入） | 🔴 | ✅ 已修复（2026-08-23） |

> **#59 存量坏样板清理指引**：编码修复仅防新增。若网络中已插入坏样板（症状：22179 每 tick NPE），需打开该 PH 编程样板输入总成 GUI，手动取出坏样板销毁后重新编码上传。
| 61 | 处理配方池反查不准：「钢锭高炉配方被识别成电解机」。同一输入物品常存在于多个 GT 配方池，服务端 `RecipeMapDetector` 按 HashMap 无序遍历仅凭输入反查会随机命中；且编码时服务端反查结果**优先于** NEI 转写捕获的精确 `pendingRecipeMap`（顺序颠倒）。修复：① 编码时 pendingRecipeMap 优先、反查兜底；② 反查命中后用用户填写的输出物与 `GT_Recipe.mOutputs` 校验，输入+输出双匹配才确定，仅输入匹配降为候选 | `merged/PatternContainer.java` `encodeItemPattern` + `util/RecipeMapDetector.java` | 🟡 | ✅ 已修复（2026-08-23 用户实测反馈） |
| 62 | 二合一终端上传↑按钮左侧 3px 点击盲区：按钮容器坐标 [206,218] 横跨面板判定区左边界（x≥209），越界部分点击走原生逻辑静默失效。修复：面板按钮命中检测移出 isInPanel 判定，按 id 白名单（940-955）独立分发，不误抢 AE 原生按钮 | `merged/GuiMergedTerminal.java` `mouseClicked` + `client/event/MergedTerminalPanelHandler.java` `isPanelButton` | 🟢 | ✅ 已修复（2026-08-23） |
| 63 | 上传链路零日志：#54 清理时把上传/撤回全链路的调试输出一并删除且未留 logger 记录，故障排查无迹可循（本次"点击没反应"即无法定位）。修复：关键分支补 `MyMod.LOG.info("[Upload] ...")`——客户端 handleUpload 各 return 分支/策略选择、服务端容器解析失败/供应器查找失败/写入成功各一条，单次点击最多数条不刷屏 | `client/event/MergedTerminalPanelHandler.java` + `network/RequestProvidersListPacket.java` + `network/UploadPatternPacket.java` + `network/ProvidersListS2CPacket.java` | 🟢 | ✅ 已修复（2026-08-23） |
| 64 | **二合一终端服务端终端解析永久失败（#60 的真正根因）**：`ContainerTerminalResolver.resolveTerminal` 对合并终端分支反射读取 AE2 `ContainerInterfaceTerminal.anchor` 字段——但 3.5.0 重构后 `ContainerMergedTerminal` 是独立 `AEBaseContainer` 子类（自有 `anchor` 字段，类型 `IInterfaceTerminal extends IActionHost`），不再继承原生容器 → NoSuchFieldException 被吞 → 返回 null。诊断日志实测：`[Upload] server: terminal resolve failed for ContainerMergedTerminal`。**上传/撤回/供应器列表请求三条链路的服务端环节全部因此静默失败**。修复：反射改为沿容器类层级查找自有 `anchor` 字段（findDeclaredField 逐级向上），命中后强转 IActionHost | `util/ContainerTerminalResolver.java`（3.4.0 引入错误目标，3.5.0 重构后必然失败） | 🔴 | ✅ 已修复（2026-08-23 日志定位） |
| 65 | 操作链路诊断日志大检查：撤回（[Recall] 服务端 8 个分支+结果）、编码（[Encode] 面板空/非样板拦截/空白样板不足/成功含 recipeMap）、交换（[Swap] 输出槽缺失/少于2格）全部补齐 logger 日志，与 [Upload] 统一前缀便于 grep 排查 | `network/RecallPatternPacket.java` + `merged/PatternContainer.java` + `network/SwapPatternPacket.java` | 🟢 | ✅ 已补齐（2026-08-23） |
| 66 | 面板槽点击取物时而无效：自发 `windowClick`（vanilla C07 包）在服务端 `Container.slotClick` 对 SlotFake 系假槽行为不完整，且无客户端本地预测——服务端拒绝时 GUI 永不变化，表现为"点不掉、拖动才消失"。修复：镜像原生 `AEBaseGui.handleClickOrDragFakeSlot`——改发 `PacketClickOrDragFakeSlot`（含 NEI 幽灵物品支持，复用父类 getStackFromHand）+ 客户端本地 putStack 预测。不能落 super 是因为 GuiInterfaceTerminal.mouseClicked 的 masterList 判定会吞掉面板悬垂区点击 | `merged/GuiMergedTerminal.java` `mouseClicked`（3.5.0 引入 windowClick 方案） | 🔴 | ✅ 已修复（2026-08-23 用户实测反馈） |
| 67 | 上传成功后接口列表不实时更新：外部代码写入 provider 样板不会触发接口终端增量推送（原生仅 GUI 内操作走 syncIfaceSlot），需重开 GUI 才能看到。修复：UploadPatternPacket 写入成功后对打开中的合并终端容器调 `scheduleFullUpdate()`（forceNextUpdate 机制与原生一致，下 tick 全量 updateList 推送） | `merged/ContainerMergedTerminal.java` + `network/UploadPatternPacket.java` | 🟡 | ❌ 升级为 #68 |
| 68 | #67 的 scheduleFullUpdate 无效根因：`updateList()` 移植自原生但**缺失样板内容对比**——tracked 分支仅对比名字/在线/可见性/尺寸/优先级，从不比较样板槽内容 → forceNextUpdate 跑完判定"无变化"返回 null 不发包。原生同款限制（外部写入本就不实时）。修复：InvTracker 增加 slotCache 快照 + hasContentChanged() 逐槽对比；updateList 加 checkContents 参数，仅在调度刷新时对比内容并生成 overwrite 条目（常规 tick 不做对比避免逐槽开销） | `merged/ContainerMergedTerminal.java` updateList + InvTracker | 🔴 | ✅ 已修复（2026-08-23） |
| 69 | 新增：面板槽位滚轮调数量。悬停面板输入格滚动滚轮：上滚 +1、下滚 -1、**最小保持 1**（清空用左键取出或中键设 0；输出格禁改）；Shift+滚轮保留 OreDict 替换循环 | `merged/GuiMergedTerminal.java` `mouseWheelEvent` | 🟢 | ✅ 已实现（2026-08-23 用户需求，下限按反馈调整） |
| 70 | 撤回后接口列表不实时更新（#68 的撤回侧遗漏）：RecallPatternPacket 取走样板后未调度刷新。修复：撤回成功且玩家打开合并终端时同样调用 scheduleFullUpdate() | `network/RecallPatternPacket.java` | 🟡 | ✅ 已修复（2026-08-23 用户实测反馈） |
| 71 | 智能倍增 PH 介质记账缺陷（审查登记 #44）：`useMulti` 时按 **1 轮量**提取材料，若 `pushPatternMulti` 返回 `accepted==0`（介质忙/缓冲满）回退 `pushPattern` 单发成功后，因 `effectiveN>1` 走 GT 倍增分支 → 实际只交付 1 轮材料却**扣 N 轮功率、executedTasks+=N、taskValue-=N** → 合成少产出 N-1 轮、白扣 (N-1)×sum 功率、任务提前假完成。修复：倍增记账判定改为 `!useMulti && effectiveN>1`，useMulti 回退走原版逐轮路径（按实际交付的 1 轮记账） | `mixin/ae/MixinCraftingCPUCluster.java` executeCrafting 倍增回退分支 | 🔴 | ✅ 已修复（2026-08-23） |
| 72 | 审查登记 #58 复核结论：智能倍增所有退出路径（3 处提前 return、break 跳出后方法尾部 L941）均已有 `parallelismProvider.put` 回写，静态审查疑虑不成立，无需修改 | `mixin/ae/MixinCraftingCPUCluster.java` | 🟢 | ✅ 已复核无问题（2026-08-23） |
| 73 | 智能倍增大订单（如 1T）客户端无响应：GT `MTEHatchCraftingInputME.isBusy()` 始终返回 false → `knownBusyMediums` 永远不被填充 → do-while 循环每 tick 重复推送 `effectiveN` 轮（可达 Integer.MAX_VALUE），ME 网络每 tick 大额 extractItems + postChange → 客户端被海量物品更新淹没。修复：① `ae2qol$executeCraftingSmart` 开头 `knownBusyMediums.clear()` 重置跨 tick 残留；② GT/PH 路径倍增推送成功后 `knownBusyMediums.add(medium)` 冷却，防止同 tick 重复推送 | `mixin/ae/MixinCraftingCPUCluster.java` executeCraftingSmart + GT/PH 推送分支 | 🔴 | ✅ 已修复（2026-08-23） |
| 74 | **专用服务器网络包半注册**：10 个 S2C Handler 类内直引 client 类型（致命点为 `mc.thePlayer`——其字段声明类型 `EntityClientPlayerMP` 仅客户端存在）。注册时 `SimpleNetworkWrapper.instantiate()` 触发类链接验证 → 解析该字段引用失败 → `NoClassDefFoundError`，被 `MyMod.preInit` try/catch 吞掉后**注册在 id=11 处中断，id≥11 共 15 个包未注册**。症状：专用服上 NEI 上传/提取正常（id<11），但二合一终端「转移合成表/切模式/AM 上传」（id=17 MergedTerminalActionPacket）全部 `Undefined message for discriminator 17` 踢人；单机永不复现（JVM 含 client 类）。修复：① 10 个 Handler 全部壳化——onMessage 仅经 `MyMod.proxy`（声明类型 CommonProxy）分发到 ClientProxy override 实现，network 包零 client 引用（编译期保证）；② 顺带统一 CraftingResponse/ReplaceCandidates 的主线程归队（审查遗留 ⚠️）；③ MyMod 注册 fail-fast（半注册宁可启动失败） | `network/` 全部 10 个 S2C 包 + `CommonProxy.java` + `ClientProxy.java` + `MyMod.java:42-53` | 🔴 | ✅ 已修复（2026-08-24 云面板服实测崩溃定位） |

# 回滚指南

| 目标版本 | 使用 jar | 说明 |
|---|---|---|
| 3.8.1（当前） | `build/libs/AE2-QoL-3.8.1.jar` | 专用服务器 P0 修复：S2C Handler 壳化 + proxy 分发（#74），修复半注册踢人 |
| 3.8.0 | `build/libs/AE2-QoL-3.8.0.jar` | 全量 Tooltip + GuideNH 游戏内指南（**专用服务器存在 #74 踢人 bug，勿用于专用服**） |
| 3.6.1（当前） | `build/libs/AE2-QoL-3.6.1.jar` | 深度审查修复批次：智能倍增冷却/探测优化、网络包安全钳制、S2C 归队、高亮开关专用服修复、渲染热路径优化、缓存时间窗过期 |
| 3.6.0 | `build/libs/AE2-QoL-3.6.0.jar` | 面板体验升级：样板回读二次编辑 / 编辑快照持久化 / PH 编程工具箱适配 / 装配矩阵上传按钮 / 流体解析严格匹配修复 / 数量上限移除与输出格禁编 |
| 3.5.1 | `build/libs/AE2-QoL-3.5.1.jar` | 二合一终端修复：openContext NPE 崩溃 / NEI 返回错位 / 处理样板改终极样板 / 网络拉空白样板 / NEI「+」填充与 `↓` 读回 / 隐藏 NEI 面板 |
| 3.5.0 | `build/libs/AE2-QoL-3.5.0.jar` | F 模块改为独立有线方块「样板与接口终端」+ 原生 AE2Things 风格面板（4×4×2 页 + 滚动条 + 反转），移除两个 mixin |
| 3.4.0 | `build/libs/AE2-QoL-3.4.0.jar` | 样板 + 接口二合一终端（F 模块）+ 配置页「配方参考」子页 |
| 3.3.5 | `build/libs/AE2-QoL-3.3.5.jar` | 修复智能倍增实测失效：功率/原料不足按轮数钳制 N、PH 走 pushPatternMulti、异常回退原版 |
| 3.3.4 | `build/libs/AE2-QoL-3.3.4.jar` | 修复自动上传把样板误投进 GT/PH 样板输入机原料缓存槽 |
| 3.3.3 | `build/libs/AE2-QoL-3.3.3.jar` | 样板输入机（GT/SNL/PH）智能倍增 + 流体显示回归验证 |
| 3.3.2 | `build/libs/AE2-QoL-3.3.2.jar` | 修复与 GTNotLeisure 的同步 id 冲突崩溃 + 超级接口智能倍增 |
| 3.3.1 | `build/libs/AE2-QoL-3.3.1.jar` | 修复与 ProgrammableHatches 的 mixin 冲突崩溃 |
| 3.3.0 | `build/libs/AE2-QoL-3.3.0.jar` | 统一配置文件 + 热加载 + `/ae2qof` OP 命令 |
| 3.2.0 | `build/libs/AE2-QoL-3.2.0.jar` | 智能倍增（Smart Doubling） |
| 3.1.2 | `build/libs/AE2-QoL-3.1.2.jar` | 修复流体误判显示 bug |
| 3.1.1 | `build/libs/AE2-QoL-3.1.1.jar` | 修复汉化乱码 |
| 3.1.0 | `build/libs/AE2-QoL-3.1.0.jar` | 全量安全加固（14 项风险修复） |
| 3.0.2 | `build/libs/AE2-QoL-3.0.2.jar` | 含流体直接显示 + 刷屏日志清理 |
| 3.0.0 | `build/libs/AE2-QoL-3.0.0.jar` | 功能最全（无限磁盘/角标/通知/Replan/IO端口），但含 B/C 已知崩溃问题 |
| 2.14.1 | `build/libs/AE2-QoL-2.14.1.jar` | 稳定基线（无线直连完整版），无 3.x 新功能 |

回退步骤：删除测试包 `mods/AE2-QoL-<旧版本>.jar`，复制目标 jar 为 `mods/AE2-QoL-<目标版本>.jar`，重启客户端。
依赖固定：AE2 `rv3-beta-977-GTNH`、ae2fc `1.5.88-gtnh`、NEI `2.8.19-GTNH`。

---

## 3.5.1 - 二合一终端修复批次

> 作者：wztwzt | 更新时间：2026-08-19

### 修复：openContext 空指针崩溃（`PacketInventoryAction`/`PacketSwitchGuis` 等）

- 根因：`PacketInventoryAction.serverPacketData` 对任何 `instanceof AEBaseContainer` 的 openContainer 无条件调用 `createPrimaryGui()`（`appeng/container/AEBaseContainer.java:1116` 的 `context.getTile()`），而合并终端从未调用 `setOpenContext(...)`（原生终端经 `GuiBridge.updateGui` 设置，我们走 IGuiHandler 打开故未设）→ `getOpenContext()` 为 null → NPE，网络握手致命错误导致退出
- 修复：`ContainerMergedTerminal` 构造函数补 `setOpenContext(new ContainerOpenContext(anchor))` + world/x/y/z/side（`ForgeDirection.UNKNOWN`）；`PrimaryGui.gui` 为 null 无害（`open()` 已空判）。中键对 NEI 面板可合成物品下单现会正常打开「合成数量」子界面

### 修复：查看 NEI 返回后界面整体偏左/主题丢失/空白样板「消失」

- 根因：`GuiMergedTerminal.drawScreen` 末尾临时放大 `xSize=1000`（让面板悬垂区参与 `GuiContainer` 行 361/507 的「点击出界」判定），从 NEI（`GuiRecipe`）返回触发 `displayGuiScreen`→`initGui()` 重新计算 `guiLeft=(width-1000)/2` → 巨负偏左
- 修复：覆写 `initGui()` 在 `super.initGui()` 前复位 `xSize=209`，保证任何重初始化使用正确尺寸；drawScreen 的放大技巧仅在绘制后到下一帧输入阶段生效，不再污染重新初始化

### 修复：处理模式样板编码产出终极样板 + 网络自动扣空白

- 根因：GTNH 原生 `ContainerPatternTerm.encode()`（`ContainerPatternTerm.java:305-311`）处理模式产出 `encodedUltimatePattern`，GT 机器仅识别终极样板；我们始终产出普通 `encodedPattern` → GT 机器不识别
- 修复：`PatternContainer.encodeItemPattern()` 按模式产出 `encodedPattern`（合成）/`encodedUltimatePattern`（处理）；`notPattern()` 增加终极样板判定（二次编码不拦截）；`patternSlotOUT` 类型 `ENCODED_PATTERN` 经继承天然接受终极样板
- 修复：空白样板槽为空时（网络有空白）`Platform.poweredExtraction` 自动扣取 1 张（能量用 `grid.getCache(IEnergyGrid.class)`，`getPowerSource()` 为 null 故直接用网格能量缓存）；`ContainerMergedTerminal.slotClick` 覆写镜像原生 `ContainerPatternTerm.slotClick`——空手左/右键点空空白槽拉取 1 张（`pickupStoredItems/splitStoredItems` 为 `ContainerMEMonitorable` 私有，改为内联 `poweredExtraction`）

### 新增：NEI 配方界面「+」覆盖层对合并终端生效 + 面板 `↓` 读回按钮

- `ClientProxy` 注册 `API.registerGuiOverlay(GuiMergedTerminal.class, "crafting", TerminalCraftingSlotFinder)` + `registerGuiOverlayHandler(..., DefaultOverlayHandler, "crafting")`（与 AE2 原生终端一致），使 NEI 配方页「+」对合并终端可见
- `MixinDefaultOverlayHandler.transferRecipe` HEAD 拦截：`gui instanceof GuiMergedTerminal` 时取消原逻辑（原逻辑对假槽 `FastTransferManager.clickSlot` 不适配本终端），改从 handler 提取配方（`NeiRecipeCapture.extractFrom`）→ 判定合成/处理 → 本地切模式 + 发 `MergedTerminalActionPacket.FILL`
- 面板顶部新增第 5 个 `↓` 按钮（`BUTTON_LOAD_ID=954`，y=57）：把 `patternSlotOUT` 已编码样板经 `ICraftingPatternDetails` 解码读回面板网格（`isCraftable()` 判模式 + FILL）

### 修复：NEI 物品面板不再覆盖终端右侧样板面板

- 根因：NEI 2.8 `ItemsGrid` 逐格调用已注册 `INEIGuiHandler.hideItemPanelSlot(gui,x,y,w,h)`（屏幕坐标）；AE2 自带 `NEIGuiHandler` 只转发 `GuiMEMonitorable` 系，我们的 GUI 继承 `GuiInterfaceTerminal→AEBaseGui` 不在转发范围
- 修复：新增 `client/nei/MergedNeiHandler`（extends `INEIGuiAdapter`），面板矩形 `[guiLeft+209, guiTop, 133, 202]` 与格子相交即隐藏；`ClientProxy` 注册 `API.registerNEIGuiHandler`

---

## 3.5.0 - F 模块重构：独立有线方块 + 原生 AE2Things 风格面板

> 作者：wztwzt | 更新时间：2026-08-18

### 变更：二合一终端改为独立有线方块「样板与接口终端」

- 原 3.4.0 通过 `MixinGuiInterfaceTerminal`/`MixinContainerInterfaceTerminal` 混入原生接口终端实现二合一；3.5.0 改为**独立有线方块**（`merged/BlockMergedTerminal` + `TileMergedTerminal` + `MergedGuiHandler` + `client/render/RenderBlockMergedTerminal`），合成配方 `[铁][玻璃][铁] / [红石][钻石][红石] / [铁][玻璃][铁]`，移除两个 mixin（不再依赖 `@Shadow` MCP 名解析）
- GUI/容器直接继承原生实现：`merged/GuiMergedTerminal extends GuiInterfaceTerminal`、`ContainerMergedTerminal extends AEBaseContainer`，面板逻辑内聚到 `merged/PatternContainer`（移植 AE2Things `PatternContainer`：4×4×2 页槽布局、`isSlotEnabled`/`offsetSlots`、`updateOrderOfOutputSlots`）
- 顶部保留上传(↑)/召回(←)/轮换(⇄)/OV 覆盖按钮（`GuiUploadButtonHandler` 同款样式，竖排放面板左上）

### 变更：面板改为 AE2Things 原生样式

- **原生控件**：`GuiImgButton`（编码/清空/×2/替代/备份替代/反转）、`GuiTabButton`（合成⇄处理 tab，`GuiText.CraftingPattern/ProcessingPattern`）、`GuiScrollbar`（处理模式翻页，`pattern.png` 纹理，非反转不显示）
- **处理模式 4×4×2 页网格**：输入 4 列 × 4 行 × 2 页（滚动条翻页），输出 4 列；**反转按钮**切换输入/输出列方向；合成模式为 3×3 + 结果槽
- **面板位置**：`offsetX+209` 绘制，槽显示 `y + 68` 与纹理孔位精确对齐（参照 AE2Things `PatternPanel` 布局常量）
- **删除**：`N`（NEI 配方填充）按钮与 NEI 联动不再作为面板按钮
- **交互**：面板槽点击走 `playerController.windowClick`（空光标）/ AE 拖拽放置（非空光标，`mouseClickMove` 完成）；滚动条点击与滚轮翻页；面板区域点击优先于接口列表
- **悬垂绘制**：`drawScreen` 用 `xSize=1000` 放大法绘制面板悬垂区，槽位命中依赖 `guiLeft/guiTop` 字段，已验证不破坏点击
- **状态同步**：`MergedTerminalActionPacket` 新增 `SET_INVERTED`/`SET_PAGE`（新增 `int value` 字段），面板模式/替代/反转/页码随包同步服务端容器

### 修复

- 修复 `en_US.lang` 中 `ae2qol.extract.success` 与上一 key 同行（缺换行）的文本丢失问题

### 风险登记（本版新增）

- 见「已知风险登记表」#41-#43：xSize 悬垂绘制槽位命中、面板客户端静态状态、`GuiTabButton` RenderItem 反射回退

---

## 3.4.0 - 样板 + 接口二合一终端（F 模块）

> 作者：wztwzt | 更新时间：2026-08-17

### 功能：改造原生接口终端为「样板 + 接口」二合一

- **思路**：原生 AE2 接口终端（`GuiInterfaceTerminal`/`ContainerInterfaceTerminal`）已经覆盖了接口/样板总成的浏览管理；样板终端（Pattern Terminal）则负责编码。F 模块直接把**样板编码面板**嵌入接口终端 GUI 右侧，实现「看接口 + 编样板」同一界面完成。因直接改造原生 GUI，**有线接口终端与 ae2fc 无线接口终端自动共用同一面板**，无需额外配置。
- **新增文件**：
  - `api/IMergedPatternTerminal.java`：面板契约 + 布局常量（`PANEL_X=149`/`PANEL_Y=56`/`SLOT_SIZE=18`/`INPUT_MAX=27`/`OUTPUT_MAX=9`）+ `mergedSwapOutputs()`。
  - `client/gui/MergedPanelLayout.java`：面板几何计算（activeInputs/activeOutputs、输出/结果/空白/编码行、4 行按钮、机器名行、`isInPanel`）。
  - `client/event/MergedTerminalPanelHandler.java`：按钮创建/摆位/标签刷新 + 全部动作分发（上传/召回/交换/NEI 填充/编码/清空/×2/模式/替代/备份替代/OV）。
  - `mixin/ae/MixinGuiInterfaceTerminal.java`：drawFG TAIL 画面板（GL 关 SCISSOR/DEPTH、半透明底+边框、槽格、机器名）+ mouseClicked HEAD 面板点击拦截（按钮直发 `onButtonClicked`，槽点击 windowClick）。
  - `mixin/ae/MixinContainerInterfaceTerminal.java`：容器侧槽布局/编码/填充/输出轮换 + 新增 `mergedSwapOutputs()`。
  - `mixin/nei/MixinGuiRecipe.java` + `client/NeiRecipeCapture.java`：从 NEI 当前配方页提取输入/输出/是否处理配方。
  - `util/ContainerTerminalResolver.java`：容器 → `IActionHost` 统一解析（含反射读 `ContainerInterfaceTerminal.anchor` 私有字段）。
  - `network/MergedTerminalActionPacket.java`（C2S：ENCODE/CLEAR/DOUBLE/SET_MODE/SET_SUBSTITUTE/SET_BE_SUBSTITUTE/FILL）、`network/MergedTerminalResultPacket.java`（S2C：机器名回显）。
- **网络包共用**：`RequestProvidersListPacket`/`RecallPatternPacket`/`SwapPatternPacket` 经 `ContainerTerminalResolver` 支持合并终端容器。
- **上传链路**：优先读已编码槽 NBT `apu:recipeMap` → `RequestProvidersListPacket(recipeMap, forceGui)` 三策略；无映射则降级 `ICraftingPatternDetails` 读输入/输出再请求。
- **点击拦截方案**：`InterfaceTerminalList` 为私有内部类无法 @Redirect → `@Inject mouseClicked HEAD + ci.cancel()` 手动分发（按钮 → `onButtonClicked`；槽 → `playerController.windowClick`），光标持有物品时的放置由 vanilla `mouseMovedOrUp` 完成；`findSlotAt` 复用 `GuiContainerAccessor.getGuiLeft()/getGuiTop()`。
- **@Shadow 结论**：本工程编译时 AP 对 @Shadow 报 "Cannot find target" 警告为常态（既有 mixin 同样如此且运行正常），refmap 基本为空 → 运行时类为 MCP 名，@Shadow 用正确 MCP 名即可；但 **@Shadow 不能用于继承自父类的 protected 方法**（`isPointInRegion`/`handleMouseClick` 失败），字段无此限制。
- **1.7.10 API 修正**（编译验证）：`CraftingManager.findMatchingRecipe(InventoryCrafting, World)` 返回 `ItemStack`；`maybeStack(int)` 返回 Guava `Optional` 用 `.orNull()`；`SoundHandler` 无 `playSoundEffect` → `mc.thePlayer.playSound("random.click", 1.0F, 1.0F)`。
- **状态同步**：客户端静态字段 `mergedCraftingMode/mergedSubstitute/mergedBeSubstitute`；InitGuiEvent.Post 打开终端时重置并清 `ClientState.mergedMachineName`；包携带状态。
- **已知接受项**：面板 x149..203 与玩家背包右侧 2 列 / 视图口右缘重叠；鼠标拖拽/双击未完整复刻（迭代 1 可接受）；`lastClickSlot/lastClickTime/lastClickButton/ignoreMouseUp/dragSplitting` 驱动部分已接入，完整复刻留待反馈。

### 新增：配置页「配方参考」子页

- 反射 `gregtech.api.recipe.RecipeMap.ALL_RECIPE_MAPS` 的 `unlocalizedName` 枚举**当前整合包全部配方池 UID**（含 GT++/gtpp），经 `RecipeMapNameConfig.resolveSearchKeyword` 解析中文，支持按 UID/中文筛选；新增 `RecipeNameUtil.getAllRecipeMapUids()`。供玩家对照填写「记住的供应器」配方名。

### 风险登记（本版新增）

- 见「已知风险登记表」#36-#40：@Shadow MCP 名解析、列表点击 vs 面板重叠、上传无提示、NEI 捕获依赖、包无越权面。

---

## 3.3.7 - 性能修复 + tooltip 换行 + 配置页范围/映射编辑

> 作者：wztwzt | 更新时间：2026-08-17

### 性能：超大订单卡死修复（1T 量级）

- **根因 1**：功率钳制 `while (N>1 && 电不足) N--` 每次 `extractAEPower(SIMULATE)` 都是一次网格查询，N 达 2^31 量级时直接卡死。
- **根因 2**：`ae2qol$accountSmartPush` 逐轮循环执行 N 次 `postChange` + `waitingFor.add` + `postCraftingStatusChange`，同样 O(N)。
- **修复**：
  - 功率钳制改 **O(1)**：一次 `extractAEPower(Double.MAX_VALUE, SIMULATE)` 取可用电总量，`available/sum` 直接算出可负担最大轮数（收敛结果与原逐轮递减一致；`< sum - 0.01` 的兜底判断保留原版语义）。
  - 批量记账：`accountSmartPush` 改为每输出栈一次，按 `rounds` 缩放总量后各记账一次（`waitingFor` 为 `IItemList` 同物品自动合并，语义等价）；诊断会话按本次 push 消耗 **1 个**（与原版 `pushPattern` 一致，顺带修正原先逐轮多消耗会话的问题）。
  - 原料钳制加 **int 溢出钳制**：`perRound × N ≤ Integer.MAX_VALUE`，防止 GT 缓冲 ItemStack 数量为负导致合成错乱。

### 修复：PH / GT 舱室 tooltip `\n` 换行不生效

- 根因：lang 值中的 `\n` 是字面量（Minecraft lang 不转义），ModularUI `addTooltipLine` 不拆行。
- 修复：`MixinDualInputHatchUI` / `MixinMTEHatchCraftingInputMEGui` 按 `\n` split 逐行 `addTooltipLine`；同步更新 hint 文案为「默认 0=不限，可在配置页修改」（zh/en）。

### 新增：配置页显示可调范围 + 名字映射热编辑

- 配置页标签补范围：`io_port_rate`(1~2147483647)、`smart_doubling_max_rounds`(0=不限/1~2147483647)、`nei_overlay_enabled`(true/false)。
- 新增第二页「名字映射编辑」：
  - **配方名映射 `recipe_names.json`**：配方 key + 中文搜索词 输入框 + 添加/更新/删除（删除按中文搜索词）。
  - **记住的供应器 `remembered_providers.json`**：配方名 + 供应器名 输入框 + 添加/更新/删除。
  - 均为**客户端本地**即时生效并热写入文件（供 NEI 叠加层 / 自动上传使用），无需 OP。
  - **3.3.7 增补**：映射页改为「列表 + 编辑」——左右两个分类切换按钮，左侧滚动列表展示全部已有映射（点击行选中并回填编辑框），右侧编辑框 + 添加/更新、删除(选中=按 key)、删除(按值)；新增 `RecipeNameUtil.removeMappingByKey` 与 `ClientState.removeRememberedProvidersByValue`。
  - **3.3.7 再增补（布局 + 配方参考）**：修复各层文字重叠（标题/切换按钮/列表头/副标题/编辑区全部垂直分离，副标题用 0.8 倍缩放灰色小字居列表上方）；新增第三个子页「配方参考」——反射 `gregtech.api.recipe.RecipeMap.ALL_RECIPE_MAPS` 的 `unlocalizedName` 枚举**当前整合包全部配方池 UID**（含 GT++/gtpp），经 `RecipeMapNameConfig.resolveSearchKeyword` 解析出中文，支持按 UID/中文筛选，供玩家对照填入「记住的供应器」配方名；新增 `RecipeNameUtil.getAllRecipeMapUids()`。

### 风险登记（本版新增）

- `#32`：批量记账后 `waitingFor` 单栈数量可超 `Integer.MAX_VALUE`（long 承载，语义等价）→ 低。
- `#33`：O(1) 功率钳制与逐轮递减存在 <0.01 AE 的舍入差 → 兜底判断保留，行为一致。
- `#34`：`removeRememberedProvider` 新客户端方法仅本地生效 → 低。
- `#35`：配置页两页切换 `initGui` 重建控件，字段值保留 → 已核对。

---

## 3.3.6 - 智能倍增默认不限 + 游戏内配置页面

> 作者：wztwzt | 更新时间：2026-08-17

### 新增：游戏内配置页面

- 「Mods → AE2 QoL → Config」打开配置页（Forge 标准 `guiFactory` 入口，`IModGuiFactory`），可编辑 `io_port_rate` / `smart_doubling_max_rounds` / `nei_overlay_enabled` 并即时应用。
- 改动经 `ConfigSetPacket`（C2S）提交服务端：**OP 校验**（`canCommandSenderUseCommand(2)`）+ key/范围白名单校验，成功后写服务端 `settings.json` 并广播 `ConfigUpdatePacket`（S2C）同步给所有客户端（含本地写盘）。
- 玩家登录时服务端自动推送当前配置（`PlayerLoggedInEvent`，走 FML 总线），配置页面始终显示服务端真实值。
- 新增 `Config.applySetting(key,value)` / `Config.applyAll(io,rounds,overlay)`，与热加载/`/ae2qof reload` 共用同一套校验与写盘逻辑。

### 变更：`smart_doubling_max_rounds` 默认 0 = 不限

- 默认值 `64 → 0`，范围 `1..4096 → 0..Integer.MAX_VALUE`；`0` 表示一次发配**剩余全部轮数**。
- 三个取整点同步支持 0=不限：CPU `ae2qol$smartMultiplier`（0 时跳过配置钳制）、GT 输入仓 `getMaxMultiplier`（0→`Integer.MAX_VALUE`，GT 缓冲本就无上限）、ME 接口 `getMaxMultiplier`（二分上界放宽）。
- 防溢出：`remaining` 为 long，取 N 时以 `Math.min(remaining, Integer.MAX_VALUE)` 封顶，避免 `(int)` 强转负数。
- 实际效果：GT 仓一次全发（受功率/CPU 缓冲钳制）；PH 仓按缓冲空间自取；ME 接口按相邻机器容量上限发配（物理极限，无法字面全发）。
- 旧 `settings.json` 里显式写的 64 仍生效（尊重玩家设置）；仅「未配置」时默认 0。

### 风险登记（本版新增）

- `#29`：配置 C2S 包权限 → OP 校验已修复。
- `#30`：0=不限后 long→int 溢出 → 封顶已修复。
- `#31`：大 N 逐轮记账性能 → 已兜底（N≤1e5 毫秒级；极端配置才需关注）。

---

## 3.3.5 - 修复智能倍增（GT/PH 样板输入机）实测失效

> 作者：wztwzt | 更新时间：2026-08-17

### 背景

3.3.3 为 GT 样板输入总成/输入总线 (ME)（meta 2714/2715）与 ProgrammableHatches 双口输入仓（meta 22130/22179）新增智能倍增，但实测发现：**勾选后完全无效，且无法发配物品**（关闭后恢复原版逐轮推送）。关闭仅影响智能倍增，其余功能正常。

### 根因（两个独立 Bug）

- **Bug 1（无法发配）**：倍增分支的功率门槛写成 `eg.extractAEPower(sum * effectiveN, SIMULATE) < sum*effectiveN - 0.01 → continue`，无任何回退。`extractAEPower` 的 SIMULATE 只返回**部分可提取值**（`Math.min(可提取, 请求)`），一旦网络 AE 不足 N 轮总电，该介质被**永久跳过**，CPU 对整个任务零推送；原版只查 `sum`（1×），所以关闭即恢复
- **Bug 2（无效）**：原料探测用 `getExtractItems(N×, details)` 并要求**严格全量匹配**（候选堆大小 == 请求大小），缓冲稍差一点即判定放不下，`effectiveN` 被静默降为 1——看起来勾选了但实际还是逐轮推送

### 修复方案（对齐 GTLCore 的单次推送模型）

- **原料钳制**：改为 `inventory.extractItems(N×, SIMULATE)` 求每个输入实际可提取轮数，`N = min(N, 各输入可提取轮数)`，**允许部分提取**（不再严格全量匹配）；取不到任何材料时 N 自然降为 1
- **功率钳制**：`while (N>1 且功率不足 sum*N) N--`，N 降到 1 时与原版一样只查 `sum`——**不再整体跳过介质**
- **PH 双口输入仓**：走 `pushPatternMulti(details, ci(1×), N)`，由仓内缓冲空间自取轮数并返回**实际接受轮数** `m`，CPU 按 m 记账（一次推送 m 轮）
- **GT 及其它**：构造 N× 配方缓冲调 `pushPattern`，成功即记账 N 轮
- **记账**：按实际轮数一次性扣电、逐轮消耗诊断会话、逐轮追加 waitingFor/输出、`executedTasks += m`、`remainingOperations--`、任务剩余轮数 `-= m`；余量 ≤ 0 时按原版清理
- **防御**：`ae2qol$onExecuteCrafting` 全链路 try/catch，异常记日志且**不 cancel**——回退到原版 `executeCrafting` 接管本 tick，任何情况下不会拖死 CPU
- **结构不变**：保持 `@Inject(HEAD)+cancel`，保留原方法字节码，ProgrammableHatches `MixinInstantComplete` 的注入点不受影响

### 变更文件

- `mixin/ae/MixinCraftingCPUCluster.java` —— 倍增分支重写：原料/功率钳制、PH `pushPatternMulti` 路径、GT N× 单次推送、按实际轮数记账（`ae2qol$accountSmartPush`）、`onExecuteCrafting` try/catch 兜底

### 回归要点

- GT 2714/2715：任务一次推 N 轮、机器缓冲连续消耗、任务完成时 waitingFor 平衡、不超产不丢物
- PH 22130/22179：`pushPatternMulti` 返回轮数与缓冲一致、开启 PH `fastPatternDualInput` 配置（默认开）
- 材料不足 / 功率不足：按可提取轮数钳制 N，禁止再出现"整体跳过介质导致零推送"
- 关闭智能倍增后行为与 3.3.2 完全一致（走原版路径）

---

## 3.3.4 - 修复自动上传把样板误投进 GT/PH 样板输入机原料缓存槽

> 作者：wztwzt | 更新时间：2026-08-16

### 修复

- **根因**：AE2 Auto Pattern Upload 自动上传/撤回把「样板输入机」当普通 `IInventory` 处理。GT 机器与 PH 机器（GT `MTEHatchCraftingInputME` meta 2714/2715、PH `PatternDualInputHatch` meta 22130/22179）经 GT `IMetaTileEntity extends ISidedInventory` 实现了 `IInventory`，而其通用库存（原料缓冲槽）排号在专属样板槽之前——自动上传遍历空槽时把编码样板投进了原料缓存槽，多方块收不到配方；样板槽只能手动打开 GUI 放置
- **修复方案**：上传 / 空位统计 / 撤回三处逻辑统一改为**优先使用提供器自带的专属样板槽库存** `appeng.api.util.IInterfaceViewable.getPatterns()`：
  - AE2 接口（`IInterfaceHost extends IInterfaceViewable`）、GT 样板输入机、PH 双口输入仓均实现 `IInterfaceViewable`，其 `getPatterns()`/`rows()`/`rowSize()` 指向样板专用区域
  - `UploadPatternPacket.insertPatternIntoProvider`：先走 `IInterfaceViewable` 分支写入样板槽；GT/PH 写入后调 `MetaTileEntity.markDirty()` 标记存档（`setInventorySlotContents` 已自动触发机器内部样板重建与 ME 网络同步）；AE2 接口仍走 `IInterfaceHost.saveChanges()`，行为不变
  - `RequestProvidersListPacket.estimateEmptySlots`：只统计样板槽空位，避免把原料缓存槽误报为可用空位导致自动选择投递目标
  - `RecallPatternPacket`：撤回限定在 `rows()*rowSize()` 样板区域，不再把缓存槽里的原料误当样板
- **影响范围**：GT「样板输入总成/总线 (ME)」（2714/2715）、ProgrammableHatches「编程样板输入总线」（22130）、「编程样板输入总成 MK.II」（22179）；AE2 ME 接口 / 超级接口原有自动上传行为不变

### 修改文件

- `network/UploadPatternPacket.java` —— `insertPatternIntoProvider` 改用 `IInterfaceViewable` 优先 + 新增 `markProviderDirty`（`IInterfaceHost`→`saveChanges`；`MetaTileEntity`→`markDirty`）
- `network/RequestProvidersListPacket.java` —— `estimateEmptySlots` 改用 `IInterfaceViewable` 统计样板空位
- `network/RecallPatternPacket.java` —— `findProviderInventory` 重构为 `findProvider` + `resolvePatternInventory`/`resolvePatternLimit`，撤回限定在样板槽区域

---

## 3.3.3 - 样板输入机（GT/SNL/PH）智能倍增 + 流体显示修复

> 作者：wztwzt | 更新时间：2026-08-16

### 新功能

- **GT 样板输入机（ME）智能倍增**：`MTEHatchCraftingInputME`（GT 机器「样板输入总成 (ME)」meta 2714 / 「样板输入总线 (ME)」meta 2715）GUI 左下角新增循环箭头开关按钮（ModularUI），勾选后合成 CPU 对挂在其上的样板**一次性推送多轮材料**，机器连做多轮不再逐轮补料
  - 通过 `mixin/gt/MixinMTEHatchInputBus` 为 GT 输入仓全族（`MTEHatchInputBus` 及子类）注入 `ISmartDoublingMedium` 实现，仅 `instanceof ICraftingProvider`（即样板输入机）生效，普通输入总线、补货输入仓、`MTEHatchPatternProvider` 不受影响
  - 开关状态写入机器 NBT（键 `ae2qolSmartDoubling`）随存档持久化，默认关闭
  - 每轮最大轮数沿用配置 `smart_doubling_max_rounds`（默认 64），CPU 侧剩余轮数与原料可取性会进一步裁剪
- **ProgrammableHatches 双口输入仓智能倍增**：`PatternDualInputHatch`（meta 22130 / 22179）同样支持，ModularUI 内 `(7, 62)` 位置新增开关按钮（`populateUI` TAIL 注入）
- **GTNotLeisure 超级二合一 ME 接口（SuperDualInterface）智能倍增**：方块与线缆面板两形态 GUI 左侧新增复选框（方块 `guiTop+134`、面板 `guiTop+116`，位于 fuzzyMode 与翻页之间，按 host 形态自适应偏移）；物品侧 `DualityInterface` 已由 `MixinDualityInterface` 覆盖、容器同步字段已具备，无需重复注入
- **流体显示回归验证**：3.1.2 流体误判修复（`isGtFluidDisplay` 类名识别）并入本次发布，回归确认 GT 流体容器在 NEI 角标与悬浮提示中仍按 `mB` 显示流体量
- **兼容性**：GT（`MTEHatchInputBus`/`MTEHatchCraftingInputME` 等）、ProgrammableHatches、ModularUI2、GTNotLeisure 均为可选依赖（compileOnly + mixin 配置级 `required=false`），任一缺失时对应注入静默跳过，不影响其余功能

### 修改文件

- `mixin/gt/MixinMTEHatchInputBus.java` —— **新增**：GT 输入仓族 `ISmartDoublingMedium` 实现 + NBT 持久化（`saveNBTData`/`loadNBTData` TAIL 注入，`remap=false`）
- `mixin/gt/MixinMTEHatchCraftingInputMEGui.java` —— **新增**：GT 样板输入机 ModularUI 左下角开关按钮（构造器 TAIL 捕获机器引用，规避继承字段 @Shadow 风险；`createBottomLeftCornerFlow` RETURN 注入）
- `mixin/gt/MixinDualInputHatchUI.java` —— **新增**：PH 双口输入仓 `DualInputHatch.populateUI` RETURN 注入开关按钮
- `mixin/ae/MixinGuiSuperDualInterface.java` —— **新增**：GTNL 超级二合一接口 GUI 智能倍增复选框（addButtons/`func_146284_a`/drawFG 三处 TAIL，`remap=false`，按 host 形态计算偏移）
- `mixins.ae2_qof.json` —— 公共列表新增 `gt.MixinMTEHatchInputBus`；客户端列表新增 `ae.MixinGuiSuperDualInterface`、`gt.MixinMTEHatchCraftingInputMEGui`、`gt.MixinDualInputHatchUI`
- `dependencies.gradle` —— 新增 `compileOnly`：GT（`libs/gregtech-5.09.52.594.jar`）、ModularUI2（`libs/modularui2-2.3.73-1.7.10.jar`）、ProgrammableHatches（`libs/programmablehatches-0.2.0p8.jar`）

---

## 3.3.2 - 修复与 GTNotLeisure 的同步字段冲突崩溃 + 超级接口智能倍增

> 作者：wztwzt | 更新时间：2026-08-16

### 修复

- **崩溃根因**：智能倍增在 `ContainerInterface` 注入的同步字段用了 `@GuiSync(19)`，而 GTNotLeisure 的 `ContainerSuperInterface`（extends `ContainerInterface`）自己声明了 `@GuiSync(19) sidelessMode`。AE2 的 `DataSynchronization.collectFields` 会遍历整个类层级收集 `@GuiSync` 字段，发现同一个 sync id 被声明两次时直接抛 `IllegalStateException`，游戏崩溃。
- **修复方案**：同步 id 从 `@GuiSync(19)` 改为 `@GuiSync(30)`：
  - AE2 `ContainerInterface` 继承链已用 id：`ContainerUpgradeable`=0/1/5/6，`ContainerInterface`=3/4/7~18
  - GTNL `ContainerSuperInterface` 用 19，AE2 无其它子类占用 19~30
  - `@GuiSync(30)` 与两边都不冲突，`DataSynchronization` 不再抛异常，智能倍增同步功能不变

### 新功能

- **GTNotLeisure 超级接口智能倍增**：GTNL 超级接口（Super Interface，即样板总成）GUI 左侧新增「智能倍增」复选框（位于 fuzzyMode 与翻页按钮之间，`guiTop + 152`）。
  - GTNL 超级接口方块基于 AE2 `DualityInterface`（`TileEntitySuperInterface` 直接持真实 duality），本模组的 `MixinDualityInterface`/`MixinContainerInterface` 天然作用于其上，其容器自动获得同步字段与持久化
  - 新增 `MixinGuiSuperInterface` 注入 GTNL `GuiSuperInterface`（extends `GuiUpgradeable`，非 `GuiInterface`），复刻原版 ME 接口的复选框逻辑
  - 勾选后，挂在该超级接口上的样板同样由合成 CPU 一次性推送多轮材料
- **兼容性**：GTNotLeisure 为可选依赖（compileOnly + mixin 配置级 `required=false`），不安装时其余功能不受影响；GTNL 发布包为 SRG 混淆，`actionPerformed` 运行时名为 `func_146284_a`，注入按该名处理
- **ProgrammableHatches**：其样板合成器（`TileMolecularAssemblerInterface`）实现 `ICraftingMachine.acceptsPlans()`，本模组自动按单轮（N==1）处理，不超产

### 修改文件

- `mixin/ae/MixinContainerInterface.java` —— `@GuiSync(19)` → `@GuiSync(30)`（含 javadoc）
- `mixin/ae/MixinGuiSuperInterface.java` —— **新增**：GTNL 超级接口 GUI 智能倍增复选框（addButtons/drawFG/`func_146284_a` 三处 TAIL 注入）
- `mixins.ae2_qof.json` —— 客户端列表新增 `ae.MixinGuiSuperInterface`
- `dependencies.gradle` —— 新增 `compileOnly` GTNotLeisure（`libs/sciencenotleisure-0.2.7-pre1-dev-290.jar`）

---

## 3.3.1 - 修复与 ProgrammableHatches 的 mixin 冲突崩溃

> 作者：wztwzt | 更新时间：2026-08-16

### 修复

- **崩溃根因**：智能倍增此前用 `@Overwrite` 整体重写 `CraftingCPUCluster.executeCrafting()`，替换了整个方法体。ProgrammableHatches（`programmablehatches-0.2.0p8.jar`）的 `eucrafting.MixinInstantComplete` 也要向同一方法 `@Inject`（`@At("INVOKE")`），因找不到注入点而崩溃。
- **修复方案**：`@Overwrite` → `@Inject(method = "executeCrafting", at = @At("HEAD"), cancellable = true)` + `ci.cancel()`：
  - HEAD 注入不改动原方法字节码结构（INVOKE 指令原样保留），其它模组对同一方法的注入点仍可正常定位 → 不再崩溃
  - 仅当检测到**存在启用智能倍增的介质任务**（剩余轮数 > 1 且非 craftable）时才接管整个 tick（`ae2qol$hasSmartDoublingTask` 预扫描）
  - 无智能倍增任务时完全不接管，原版 executeCrafting（含其它模组的注入代码）原样执行
  - 接管时内部 N==1 分支仍与原版逐行等价，功能与 3.2.0 完全一致
- **兼容性**：智能倍增开启前/关闭后与 ProgrammableHatches 共存正常；开启期间该 tick 由本模组接管，PH 的注入代码该 tick 不执行（不影响其它 tick）。

### 修改文件

- `mixin/ae/MixinCraftingCPUCluster.java` —— `@Overwrite` 改 `@Inject(HEAD)+cancel` + 新增 `ae2qol$hasSmartDoublingTask` 预扫描 + 原循环体移入 `ae2qol$executeCraftingSmart`（逻辑不变）

---

## 3.3.0 - 统一配置文件 + 热加载 + OP 管理命令

> 作者：wztwzt | 更新时间：2026-08-16

### 新功能

- **统一配置文件** `config/ae2_qof/settings.json`（取代旧 `config/ae2_qof.cfg`）：
  - `io_port_rate`：强化 IO 端口传输倍率（默认 1024，1..Integer.MAX_VALUE）
  - `smart_doubling_max_rounds`：智能倍增最大轮数（默认 64，1..4096）
  - `nei_overlay_enabled`：NEI 叠加层开关（吸收原 `OverlayConfig` 同路径文件，避免覆盖其它字段）
- **热加载**：直接编辑 `settings.json` 保存后约 1 秒自动生效（单机/服务端均可，无需重启）。`MixinTileIOPort`、`MixinDualityInterface.getMaxMultiplier`、`MixinCraftingCPUCluster.executeCrafting` 均接入 mtime 限流校验。
- **OP 命令** `CommandAe2QoL`（`/ae2qof`，权限等级 2）：
  - `/ae2qof reload` —— 立即热重载 `settings.json` + `recipe_names.json`（含 `RecipeMapNameConfig` 缓存刷新）
  - `/ae2qof status` —— 显示当前生效配置值
  - 服务端需 OP；单机/局域网主机默认 OP 可直接使用；`/apu-overlay` 维持无需 OP
- **旧配置迁移**：首次启动检测到旧 `config/ae2_qof.cfg` 时自动把 `exIOPortTransferContentsRate`/`smartDoublingMaxRounds` 数值迁入 `settings.json`，并删除旧 cfg，玩家已有调优值不丢失。

### 修改文件

- `Config.java` —— 重写为 `settings.json` 管理器（JSON 读写 + 数值 clamp + mtime 热加载 + 旧 cfg 迁移）
- `client/OverlayConfig.java` —— 改为委托 `Config`（统一文件、保留其它字段）
- `mixin/ae/MixinTileIOPort.java` —— 传输前 `Config.ensureFresh()`
- `mixin/ae/MixinDualityInterface.java` / `mixin/ae/MixinCraftingCPUCluster.java` —— 计算前 `Config.ensureFresh()`
- `CommonProxy.java` —— `serverStarting` 注册 `CommandAe2QoL`
- `README.md` / `README.en.md` —— 新增智能倍增功能说明 + 配置文件/命令文档
- `gradle.properties` / `mcmod.info` —— 版本 3.3.0

### 新增文件

- `CommandAe2QoL.java` —— `/ae2qof` 管理命令

---

## 3.2.0 - 智能倍增（Smart Doubling）

> 作者：wztwzt | 更新时间：2026-08-16

### 新功能

- **智能倍增**：ME 接口（DualityInterface）新增「智能倍增」复选框。勾选后，CPU 对挂在接口上的样板一次性推送 **N 轮**材料，GT 机器连做 N 次，补料不再逐轮等待。
- N 计算：`N = min(剩余轮数, 配置上限 smartDoublingMaxRounds（默认 64）, 各输入槽可提取量/单轮量)`；接口侧 `getMaxMultiplier` 按面×输入用 `simulateAddStack` 二分探测机器最大可吞轮数，任一面/输入放不下则整体回退 N==1。
- 安全边界（N==1 与逐轮原版路径逐行等价）：
  - craftable 输入、假合成（fake crafting）、流体接口、阻塞模式（BLOCKING）、接口有滞留未推送物品、机器无任何面有 adaptor、GT `ICraftingMachine.acceptsPlans()` 机器 → 一律 N==1
  - 提取前全槽 SIMULATE 探测 N，提取中任一模槽部分提取 → 回退单轮路径（防丢物/超产）
- 能耗按 N×sum 记账；`value -= N`、`waitingFor` 累加 N× 产出、`executedTasks += N`；每轮 `consumeCraftSession()`，产出分批推送（接口次 tick 缓冲）。
- 私有内部类（`TaskProgress`/`finalOutput`/`CraftingCpuDiagnostics`）与 CPU 私有字段经**缓存反射**访问；反射失败自动降级为不启用智能倍增，不影响原版合成。

### 新增文件

- `api/ISmartDoublingMedium.java` — 介质接口（`isSmartDoublingEnabled`/`setSmartDoubling`/`getMaxMultiplier`）
- `api/ISmartDoublingContainer.java` — 容器接口（同步界面开关）
- `mixin/ae/MixinDualityInterface.java` — 实现介质接口；`writeToNBT`/`readFromNBT` 注入持久化开关；`getMaxMultiplier` 全安全边界探测
- `mixin/ae/MixinContainerInterface.java` — `@GuiSync(19)` 布尔开关 + 构造初始化
- `mixin/ae/MixinGuiInterface.java` — 复刻 `patternOptimization` 的 `GuiToggleButton` 复选框（icon 178/194）
- `network/SmartDoublingTogglePacket.java` — C2S 切换，归队 `ServerThreadUtil.addScheduledTask`

### 修改文件

- `mixin/ae/MixinCraftingCPUCluster.java` — `@Overwrite executeCrafting`（逐行移植 + 智能倍增 N 分支）
- `network/ModNetwork.java` — 注册 `SmartDoublingTogglePacket`
- `Config.java` — `smartDoublingMaxRounds = 64`（范围 1..4096）
- `lang/zh_CN.lang` + `lang/en_US.lang` — `gui.ae2_qof.smart_doubling` / `.hint`
- `mixins.ae2_qof.json` — 注册 `MixinDualityInterface`/`MixinContainerInterface`（公共列表）、`MixinGuiInterface`（client 列表）

### 使用说明

在 ME 接口的 GUI 左侧点击「智能倍增」复选框（图标为循环箭头），将该接口设为支持一次推送多轮的介质；机器只吃 N 轮时接口会缓冲补推。全局上限在 `config/ae2_qof.cfg` 的 `smartDoublingMaxRounds` 调整。

---

## 3.1.2 - 修复流体数量随机出现在物品上的显示 bug

> 作者：wztwzt | 更新时间：2026-08-16

### 修复

- **J（流体误判）**：`NetworkInventoryCache` 用 `FluidRegistry.getFluid(itemDamage)` 判定"是否为流体"。Forge `FluidRegistry` 按注册序分配 ID（水=0、岩浆=1…），任何 damage 恰好命中流体 ID 的物品（最常见 damage=0 → 水）都被误判为流体，导致 NEI 配方角标/书签角标/tooltip 在**随机物品**上显示 `X mB 水/岩浆/…`（"随机"取决于网络缓存里当时有哪些流体），并干扰 NEI 面板 Shift+左键提取/中键合成的取出/合成判定
- **J（识别方式修正）**：ae2fc `ItemFluidPacket` 实际把流体编码在物品 NBT（`"FluidStack"` 复合标签 + `"Amount"` long），`newStack()` 从不写 damage——3.0.2"damage 编码流体 ID"假设错误（damage 仅用于 `getColorFromItemStack` 取渲染色）。现改为：① 按物品类名精确识别 ae2fc `ItemFluidPacket`（不 import ae2fc，保持模组独立）；② 流体直接从 NBT 读取；③ 流体方块物品走 `fluidItemMap` 反查（该 map 此前写了从未读，为死代码，现启用）；④ 其余物品一律按普通物品处理
- **J（回归确认）**：水/岩浆/蒸馏水等纯流体在 NEI 角标/tooltip 仍正确显示流体量（mB）；桶/单元等容器物品仍按容器数量显示；普通物品不再出现流体量

### 技术说明

- 消费方 `MixinNEIRecipeWidget`/`NetworkTooltipHandler`/`NetworkInventoryDrawHandler`/`MixinPanelWidgetClick` 无需改动，统一走修正后的 `getCount`/`isCraftable`/`getFluidStack`
- 对应风险表 #19；开发调研备忘见文末「附：开发调研记录（2026-08-16）」

---

## 3.1.1 - 修复汉化文件乱码

> 作者：wztwzt | 更新时间：2026-08-16

### 修复

- **汉化文件乱码**：`zh_CN.lang` 曾被双重编码损坏（UTF-8 字节被误按 GBK 解码后再存回 UTF-8），导致全部中文值变乱码、多条条目被挤到同一行、全角标点（`。？：（）`）丢失。已按最初提交 `f288457` 的完好原文重建，恢复全部 67 条中文翻译（添加/刷新/删除、映射、无线收发器/连接器、频道绑定/断开、tooltip 等），并按新 key 前缀 `ae2_qof` 对齐
- **一致性校验**：确认 `en_US` 与 `zh_CN` 的 67 个 key 集合完全一致，代码中引用的全部 key 均存在于语言文件

---

## 3.1.0 - 全量安全加固（14 项已知风险修复）

> 作者：wztwzt | 更新时间：2026-08-16

### 修复

- **A（合成通知强转崩溃）**：`MixinCraftingCPUCluster` 合成通知增加 `instanceof EntityPlayerMP` 判断后再强转，假玩家/非 MP 玩家发起合成不再 `ClassCastException` 打崩服务端线程（风险 #1）
- **A（下线玩家合成通知）**：长合成任务期间玩家下线时跳过已断线玩家（`playerNetServerHandler == null`），不再 `sendTo` NPE + 内存滞留（风险 #2）
- **A（提取丢物）**：`ServerTerminalHelper` 提取物品改为先 `SIMULATE` 计算、背包容量预检，再按上限实际提取；放入失败/背包满时剩余物品经 `injectItems` 归还网络，杜绝凭空消失（风险 #3）
- **A（样板上传/撤回权限）**：`RecallPatternPacket`（EXTRACT）与 `UploadPatternPacket`（INJECT）增加 `ISecurityGrid` 所有权校验；无安全站的网络默认放行（风险 #4/#7）
- **A（C2S 归队服务端线程）**：全部 8 个 C2S 包处理改用 GTNHLib `ServerThreadUtil` 归队到服务端 tick 线程，不再于 Netty IO 线程并发访问 grid/container（风险 #5）
- **C（NEI 配方页 AE 角标修复）**：注入点改为 NEI 2.8.19-GTNH 实际存在的 `draw(II)V`，经 `RecipeHandlerRef` 取配方栈绘制样板图标与数量角标，功能恢复（风险 #6）
- **C（Provider 列表限流）**：`RequestProvidersListPacket` 全量反射扫描 GT 配方池增加 3 秒/玩家冷却 + 结果缓存，防恶意连发卡服（风险 #8）
- **C（IO 端口溢出）**：`MixinTileIOPort` 传输倍率乘法改为溢出安全计算（风险 #9）
- **C（无线动作加固）**：`WirelessActionPacket` 全局 try/catch + 仅允许操作玩家当前打开 GUI 的收发器（风险 #10）
- **C（合成/提取包加固）**：`RequestCraftingPacket`、`ExtractItemPacket` 全局 try/catch + 恶意负数 count 钳制（风险 #11/#12）
- **C（样板交换加固）**：`SwapPatternPacket` 反射字段异常兜底 + 改库后 `saveChanges` 持久化（风险 #13）
- **C（日志清理）**：移除 NEI 书签传输的 `System.out.println`（风险 #14）

### 技术说明

- 本环境编译用的 RFG recompiled Minecraft 中 `MinecraftServer`/`Minecraft` 均无 MCP 名 `addScheduledTask`（1.7.10 Forge 运行时亦无该方法），故服务端线程归队改用 GTNHLib `ServerThreadUtil.addScheduledTask`（其 `MixinMinecraftServer` 每 tick 排空任务队列，AE2 依赖自带 GTNHLib）；客户端 `SwapPatternPacket` 归队使用 SRG 名 `func_152344_a`

---

## 3.0.2 - 流体直接显示（fix）

> 作者：wztwzt | 更新时间：2026-08-15

### 修复

- **I（流体直接显示）**：NEI 角标与 tooltip 中，桶/单元等流体容器物品不再以"容器数量"显示，而是**直接显示流体本身的量**（mB）。`NetworkInventoryCache.getCount`/`isCraftable` 改为：对能识别出流体的容器物品，优先查询流体缓存返回流体量；只有流体缓存无数据时才回退容器物品缓存
- **I（纯流体识别）**：ae2fc `ItemFluidPacket` 的 damage 值直接编码流体注册 ID（`FluidRegistry.getFluid(damage)`）。`getFluidStack` 新增第五条识别路径——通过 damage 查 `FluidRegistry`，使水/岩浆/氢气/氧气等纯流体在 NEI 角标和 tooltip 中正确显示流体量
- **I（容器与流体分离）**：**只有 ae2fc 纯流体 packet（damage 编码流体）才显示流体量（mB）**；水桶/单元等容器物品一律按普通物品返回其在网络中的**容器数量**（AE 里真的有该容器才显示，不再把容器当流体显示总量）
- **I（流体 tooltip 标识）**：流体容器 tooltip 追加流体本地名，格式从 `4.5P AE` 变为 `4.5P mB 蒸馏水`，可合成状态不变
- **刷屏日志清理**：移除 `NetworkInventoryCache.getFluidStack` 两条 `LOG.info`、`getCount` 一条 `LOG.info`、`MixinGuiMEMonitorable` 一条 `Cached fluid` `LOG.info`——之前每次渲染/hover 都打印，严重刷屏（对应风险表 #14 部分修复）

---

## 3.0.1 - 崩溃修复 + 数值扩展 + 流体角标 + 合成表

> 作者：wztwzt | 更新时间：2026-08-15

### 修复

- **H（服务器 Shift+左键提取踢出）**：修复在服务器上 shift+左键从 NEI 面板取 AE 物品时客户端被踢（`DecoderException: readerIndex(11) + length(2) exceeds writerIndex(12)`）。`CraftingResponsePacket` 不再序列化 `ItemStack`（损坏物品/带 NBT 物品在部分场景下字节不对称导致解码越界），改为仅传物品名称字符串；同时给**所有**自定义网络包的 `fromBytes` 加防御性 try-catch，任何解码异常只丢弃该包、不再导致玩家断连
- **C（Replan 崩溃）**：修复点击"重新规划"时因 `Replanner.clearIItemList` 误调用 `lists.clear()` 清空 `IAEStackList` 内部 map 导致的 NPE 崩溃（`GuiCraftConfirm.drawListFG` → `findPrecise`）。现仅清空各类型子表，map 结构保留
- **B（合成通知未生效）**：`MixinCraftingCPUCluster` 与 `MixinTileIOPort` 原位于 mixin json 的 `server` 列表，单机（integrated server）下 MixinBooter 不会应用该列表，导致两处逻辑均未注入。已移入公共 `mixins` 列表并加 `"target": "@env(DEFAULT)"`——顺带修复了 IO 端口倍率从未生效的问题
- **D（强化 IO 端口外观/数值）**：复制 AE2 原生 IO 端口贴图（`ex_io_port`/`ex_io_portBottom`/`ex_io_portSide`），补充 lang 名称（强化 IO 端口/Enhanced IO Port），默认传输倍率 256 → 1024

### 改进

- **H（提取/合成反馈提示）**：shift+左键提取与中键合成现在会在聊天栏给出明确结果提示（成功/无库存/不可合成/背包已满），不再静默
- **E（科学计数法扩展）**：统一新增 `CountFormatter` 工具（K/M/G/T/P/E），替换 NEI 配方角标、书签角标、tooltip 三处仅到 G 的格式化；覆盖 Long 全范围
- **E（流体支持）**：`NetworkInventoryCache` 新增流体缓存（按键为流体名）；`MixinGuiMEMonitorable` 处理 `IAEFluidStack`；tooltip/书签/配方角标对携带 `FluidStack` NBT 的物品（如 ae2fc `ItemFluidPacket`）自动回退查询流体数量
- **G（合成表）**：新增本 mod 方块/物品的原版工作台合成配方——强化 IO 端口、无线收发器、无线连接器；无限水岩浆磁盘：水桶 + 岩浆桶左右放置（中间及其他格为空）→ 无限水岩浆磁盘

---

## 3.0.0 - 无限水岩浆磁盘 + NEI 配方界面 AE 角标 + 合成通知/重规划/强化IO端口

> 作者：wztwzt | 更新时间：2026-08-14

### 新功能

- **无限水岩浆磁盘**：新增物品 `infinity_water_lava_cell`（无限水与岩浆磁盘）。放入 ME 驱动器后提供无限的水与岩浆（每种数量 ≈ 2^52-1 ≈ 4.5e15）。复用 977 原生 `CreativeCellInventory`：构造时读取预置的水桶/岩浆桶配置并转换为流体，数量置为 Long 上限级别，达到近乎无限的效果。idleDrain 2000，可编辑，2 种类型
- **NEI 配方界面 AE 角标**：任意 NEI 配方页（合成/机器配方）的每个物品格上叠加显示 AE 网络数据——可合成物品叠加编码样板小图标（0.4 缩放），有存量的物品在角落显示数量角标（0.6 缩放，K/M/G 格式化）。数据来自 AE 终端 `postUpdate` 填充的 `NetworkInventoryCache`，受 `/apu-overlay` 开关（settings.json `nei_overlay_enabled`）控制。注入点 `NEIRecipeWidget.drawItem` TAIL，覆盖任意配方界面，不依赖 NEI 的 itemPresenceOverlay 配置
- **合成完成通知**：AE 合成 CPU 完成一次合成任务时，客户端屏幕中央弹出通知横幅（物品图标 + 数量 + "合成完成"），自动淡出
- **合成重新规划（Replan）**：服务端指令/客户端请求可对指定合成任务进行重新规划（清空原流程重新规划配方分配）
- **强化版 IO 端口**：新增 `ex_io_port` 方块，继承 AE2 IO 端口行为，支持基于频道状态的增强模式；传输内容量按倍率放大（默认 256 倍，可配置）
- **NEI 配方 tooltip 悬浮提示**：NEI 物品面板悬浮显示 AE 网络数量/可合成信息

### 关键决策

- **F（无线双接口终端）**：调研确认 AE2 977 已原生实现接口终端（`PartInterfaceTerminal`/`WirelessInterfaceTerminalGuiObject`），ae2fc 1.5.88 自带 `ItemWirelessInterfaceTerminal` 可直接打开 977 原生接口终端——该功能已被原生覆盖，放弃约 6000 行完整移植，改为上述 NEI 配方界面 AE 角标增量增强
- **G（创造流体磁盘）**：ae2fc 已自带 `ItemCreativeFluidStorageCell`（无限存储）——但用户实际需要的是"内置水/岩浆的无限供应磁盘"，故实现本 mod 的无限水岩浆磁盘
- **H（AdvItemRepo 线程化刷新）**：977 `ItemRepo` 已重构（`IAEStack<?>` 泛型、无 `dsp` 字段），参考 `AdvItemRepo` 依赖 AE2Things 自有接口无法直接移植，经确认跳过（977 GTNH 分支已做性能优化）

### 新增文件

- `item/ItemInfinityWaterLavaCell.java` — 无限水岩浆磁盘（复用 977 `CreativeCellInventory` + ae2fc `Util.getAEFluidFromItem`）
- `mixin/nei/MixinNEIRecipeWidget.java` — NEI 配方界面 AE 角标
- `network/CraftingCompletePacket.java` — 合成完成 S2C 通知包
- `client/overlay/CraftingNotificationOverlay.java` — 合成完成屏幕通知
- `network/ReplanPacket.java` + `util/Replanner.java` — 合成重新规划
- `block/BlockExIOPort.java` + `tile/TileExIOPort.java` + `render/RenderBlockExIOPort.java` — 强化版 IO 端口
- `client/NetworkTooltipHandler.java` — NEI 配方 tooltip

### 修改文件

- `CommonProxy.java` — 注册 `ItemInfinityWaterLavaCell`、`BlockExIOPort`、`TileExIOPort`
- `mixin/nei/MixinGuiMEMonitorable.java` — 缓存 AE 网络数据（数量 + 可合成）到 `NetworkInventoryCache`
- `mixin/ae/MixinCraftingCPUCluster.java` — 合成完成事件捕获
- `mixin/ae/MixinTileIOPort.java` — 强化 IO 端口倍率
- `mixins.ae2_auto_pattern_upload.json` — 注册新 mixin
- `lang/zh_CN.lang` + `lang/en_US.lang` — 新物品/提示翻译
- `textures/items/infinity_water_lava_cell.png` — 新磁盘贴图
- `gradle.properties` — modVersion = 3.0.0
- `mcmod.info` — version = 3.0.0
- `CHANGELOG.md` — 新增 3.0.0 条目

---

## 2.14.1 - Bug修复：记住供应器丢失 + 绑定消息中文 + WAILA频道数修正 + 书签去反射

> 作者：wztwzt | 更新时间：2026-08-13

### Bug修复

- **记住的供应器丢失（映射中文名消失）**：`ClientState.rememberedProviders` 声明在 `static {}` 块之后，`loadRemembered()` 在静态初始化时执行导致 `rememberedProviders` 为 null，NPE 被吞掉后每次启动都加载失败。将 Map 声明移到 static 块之前，重启后 `remembered_providers.json`（配方池→供应器中文名映射）正常恢复，"自动上传匹配上次供应器"策略重新生效
- **绑定消息服务端英文**：`ItemWirelessConnector` 13 处服务端聊天消息用 `StatCollector.translateToLocal(Formatted)` 在服务端（en_US）翻译成英文。全部改为 `ChatComponentTranslation` + `ChatStyle` 颜色，客户端按中文 locale 渲染
- **WAILA 频道数上限**：`updateChannelCounts()` 原显示 `32 - receiverUsed`，改为 `computeMaxChannels()`——遍历收发器物理连接对端节点（cast `appeng.me.GridNode` 取 `getMaxChannels()`），取最小值为可分发频道上限。普通线缆接入显示 8，密集线缆 32，控制器 MAX，无物理连接回退 32
- **NEI 书签优先级去反射**：`getBookmarkPriorities()` 不再反射访问 `BookmarkGrid.bookmarkItems` 私有字段，改用公开 API `grid.getBookmarkItem(i)` 循环读取（越界返回 null），并输出 `[APU] Bookmark priorities: N` 日志便于确认

### 修改文件

- `client/ClientState.java` — `rememberedProviders` 声明移到 static 块之前
- `wireless/ItemWirelessConnector.java` — 13 处服务端消息改 `ChatComponentTranslation` + `ChatStyle`
- `wireless/WirelessLinkManager.java` — 新增 `computeMaxChannels()` 取物理连接对端最小容量
- `mixin/nei/MixinDefaultOverlayHandler.java` — 书签优先级改用公开 API + 日志
- `gradle.properties` — modVersion = 2.14.1
- `mcmod.info` — version = 2.14.1
- `CHANGELOG.md` — 新增 2.14.1 条目

---

## 2.14.0 - Bug修复：书签优先级恢复 + NEI 中键冲突 + 无线收发器全面修复

> 作者：wztwzt | 更新时间：2026-08-13

### Bug修复

- **NEI 书签优先级恢复**：`MixinDefaultOverlayHandler` 的 `@Overwrite assignIngredients()` 返回值从 `ArrayList` 改为 `List`，与运行时 NEI 方法描述符精确匹配。此前返回值类型参与 JVM 方法描述符导致 Mixin 找不到目标，整个覆盖被静默跳过，书签优先级从未生效
- **NEI 中键合成冲突**：LWJGL 按钮 0=左键/1=右键/2=中键。原代码用 `button == 1` 拦截的是右键，中键落回 NEI 原生拖出逻辑。改为 `button == 2`，仅在物品可合成时拦截，不可合成仍走原生拖出
- **无线收发器方块消失**：`securityBreak()` 原实现直接 `removeTileEntity` + `setBlockToAir`，AE2 在方块接入受保护网络时调用导致方块被销毁。改为仅断开连接、注销频道并标记未连接，不再销毁方块
- **发送端状态不同步**：`WirelessLinkManager` 此前只对接收端调用 `setConnected(true)`，发送端 `isConnected` 永不为 true。新增 `markConnected()` 统一同步两端连接、频道数和方块更新
- **服务器收发器连不上**：块卸载时 `onChunkUnload` 置空 `gridNode` 但不注销，残留失效发送端阻塞重注册。发送端分支现在检测 map 条目为 null/失效/无 gridNode 时强制重注册；接收端分支额外校验 `sender.getGridNode(null) != null`
- **WAILA 频道数恒为 0**：原实现客户端读取服务端专用静态 `WirelessData.getAllFrequencies()`。改为实现 `getNBTData()` 在服务端计算频道数写入 NBT，`getWailaBody` 从 accessor NBT 读取
- **高亮线不可见**：`WirelessHighlightRenderer` alpha 从 0.3–0.45 提升至 0.55–0.70，新增 `GL11.glLineWidth(3.0F)`，包围盒外扩 ±0.06，绘制结束恢复线宽

### 修改文件

- `mixin/nei/MixinDefaultOverlayHandler.java` — @Overwrite 返回值 `ArrayList` → `List`
- `mixin/nei/MixinPanelWidgetClick.java` — 中键按钮值 `button == 1` → `button == 2`
- `wireless/TileWirelessTransceiver.java` — `securityBreak()` 不再销毁方块
- `wireless/WirelessLinkManager.java` — 新增 `markConnected()` 同步两端；发送端失效重注册；接收端 gridNode 校验
- `wireless/TransceiverWailaProvider.java` — `getNBTData()` 服务端计算频道数
- `client/render/WirelessHighlightRenderer.java` — alpha/线宽/包围盒增强
- `gradle.properties` — modVersion = 2.14.0
- `mcmod.info` — version = 2.14.0
- `CHANGELOG.md` — 新增 2.14.0 条目

---

## 2.13.0 - NEI Shift+左键取出物品 + 中键合成下单 + 书签优先级

> 作者：wztwzt | 更新时间：2026-08-12

### 新功能

- **NEI Shift+左键取出物品**：在任意 GUI 中，Shift+左键点击 NEI 书签面板中的物品，从 AE2 网络取出一组物品到背包。若网络中无该物品但可合成，自动跳转合成下单流程
- **NEI 中键合成下单**：在任意 GUI 中，中键点击 NEI 书签面板中可合成的物品，打开 AE2 原版合成确认界面（ContainerCraftAmount）。需要玩家身上携带无线终端且在范围内
- **NEI 书签优先级**：NEI 配方传输时，书签中的物品在矿辞替代选择中获得优先加成（书签列表越靠前优先级越高）

### 兼容性

- 与 AE2Things 兼容：检测 `cir.getReturnValue()` 避免冲突；在 AE2 终端 GUI 中使用 AE2 原版 `PacketInventoryAction`，非 AE2 GUI 中使用自定义数据包

### 技术实现

- MixinPanelWidgetClick：注入 `PanelWidget.handleClick()` HEAD，拦截 Shift+左键和中键点击
- ExtractItemPacket（C2S）：客户端发送目标物品 → 服务端通过无线终端从 AE2 网络提取到背包
- RequestCraftingPacket（C2S）：客户端发送目标物品 → 服务端通过 `Platform.openGUI` 打开 ContainerCraftAmount
- CraftingResponsePacket（S2C）：服务端发送操作结果 → 客户端聊天栏提示
- ServerTerminalHelper：服务端无线终端解析工具，从玩家背包（含 Baubles）查找无线终端
- MixinDefaultOverlayHandler @Overwrite：`assignIngredients()` 添加书签优先级加成

### 新增文件

- `network/ServerTerminalHelper.java` — 无线终端解析工具
- `network/ExtractItemPacket.java` — 取出物品 C2S 数据包
- `network/RequestCraftingPacket.java` — 合成下单 C2S 数据包
- `network/CraftingResponsePacket.java` — 操作结果 S2C 数据包
- `mixin/nei/MixinPanelWidgetClick.java` — NEI 面板点击处理

### 修改文件

- `mixin/nei/MixinDefaultOverlayHandler.java` — @Overwrite `assignIngredients()` 添加书签优先级
- `network/ModNetwork.java` — 注册 3 个新数据包
- `mixins.ae2_auto_pattern_upload.json` — 注册 MixinPanelWidgetClick
- `gradle.properties` — modVersion = 2.13.0
- `CHANGELOG.md` — 新增 2.13.0 条目

---

## 2.12.1 - Bug修复：样板交换支持流体产物 + 只轮转非空槽位

> 作者：wztwzt | 更新时间：2026-08-11

### Bug修复

- **流体产物序列化丢失**：交换后服务端将 `IAEStack<?>` 转为 `ItemStack` 发送给客户端，`IAEFluidStack`（流体）因 `instanceof IAEItemStack` 判定失败被丢弃为 null，导致流体产物在客户端显示为空。改用 NBT 序列化（`FluidStack.writeToNBT` / `loadFluidStackFromNBT`），同时支持 `IAEItemStack` 和 `IAEFluidStack`
- **空槽位参与轮转**：旧逻辑对所有槽位做循环左移，空槽位"吸收"了物品导致显示错位。改为只收集非空槽位轮转，空槽位保持不动。例如 `[空单元, 流体, 空]` → `[流体, 空单元, 空]` 而非 `[流体, 空, 空单元]`

### 修改文件

- `SwapPatternPacket.java` — 序列化从 `List<ItemStack>` 改为 `List<IAEStack<?>>`，type byte 区分物品(1)/流体(2)；交换逻辑改为只轮转非空槽位；客户端直接使用 `IAEStack<?>` 不再经 `ItemStack` 中转

---

## 2.12.0 - 改名 AE2 QoL + 样板交换实时同步 + NEI 叠加层按钮

> 作者：wztwzt | 更新时间：2026-08-11

### 改名

- **模组名称**：从 "AE2 Auto Pattern Upload" 改为 "AE2 QoL"，反映功能范围扩大（样板管理 + 无线访问 + NEI 增强）
- **导出文件名**：从 `ae2_auto_pattern_upload-x.x.x.jar` 改为 `AE2-QoL-x.x.x.jar`

### Bug修复

- **样板交换按钮实时同步**：交换后服务端立即发送 S2C 同步包，客户端收到后更新 `outputSlotsClient`，无需等待编码即可看到产物变化
- **循环交换逻辑**：2个产物直接互换；3+个产物循环左移（123→231→312→123）
- **移除客户端 nonNullCount 预检**：`outputSlotsClient` 在服务端同步前可能全为 null，不再拦截交换请求

### 新功能

- **NEI 叠加层切换按钮**：在样板终端 GUI 新增 OV/-- 按钮（位于 ⇄ 交换按钮右侧），点击切换 NEI 书签面板物品数量/可合成标记的显示/隐藏，替代 `/apu-overlay` 命令

### 按钮布局

```
          OV(996) ←(998)
  ⇄(997)  ↑(999)
         编码按钮
```

### 修改文件

- `SwapPatternPacket.java` — 重写：C2S 触发交换 + S2C 携带新值同步；ByteBufUtils 序列化；2=互换 / 3+=循环左移
- `ModNetwork.java` — SwapPatternPacket 注册为双向（SERVER + CLIENT）
- `GuiUploadButtonHandler.java` — 移除 `countOutputSlots()`；新增 OVERLAY_ID 按钮
- `MyMod.java` — `@Mod` name 改为 "AE2 QoL"
- `mcmod.info` — name/description/version 更新
- `gradle.properties` — modName = AE2 QoL, modVersion = 2.12.0, customArchiveBaseName = AE2-QoL
- `settings.gradle.kts` — rootProject.name = "AE2-QoL"

---

## 2.11.1-fix1 - Bug修复：样板交换按钮读取错误槽位

> 作者：wztwzt | 更新时间：2026-08-11

### 问题

交换按钮点击无效果。`getPatternFromOutputSlot()` 读取 `patternSlotOUT`（编码后样板输出槽），但编辑模式下产出物在 `outputs` 虚拟显示槽（`IAEStackInventory`），`patternSlotOUT` 为空导致 `patternStack=null`。

### 修复

- **SwapPatternPacket**：改为通过反射读取 `outputs`（`IAEStackInventory`），用 `getAEStackInSlot` / `putAEStackInSlot` 交换第0和第1个槽位，调用 `markDirty()` 同步
- **客户端校验**：改为检查 `outputSlotsClient`（公开字段）中非null元素数量 ≥ 2

### 修改文件

- `SwapPatternPacket.java` — 交换 `outputs` IAEStackInventory 而非 pattern NBT
- `GuiUploadButtonHandler.java` — 客户端校验改为 `countOutputSlots()`

---

## 2.11.1 - Bug修复：样板交换按钮逻辑修正 + 位置调整

> 作者：wztwzt | 更新时间：2026-08-10

### Bug修复

- **交换逻辑修正**：从"交换 `in`/`out` 整个列表"改为"交换 `out` 列表内第0和第1个元素"，正确实现主副产物交换
- **按钮位置调整**：从上传按钮左侧移到上传按钮正上方
- **客户端校验**：点击前检查 `out` 列表至少有 2 个元素

### 修改文件

- `SwapPatternPacket.java` — 交换逻辑改为 `outTag.func_150304_a(0, out1)` / `func_150304_a(1, out0)`
- `GuiUploadButtonHandler.java` — 按钮位置 `swapBtnY = uploadBtnY - btnSize - 2`；客户端校验改为检查 `out` 标签

---

## 2.11.0 - 新功能：样板主副产物交换按钮

> 作者：wztwzt | 更新时间：2026-08-10

### 新功能

- **样板交换按钮**：在 AE2 样板终端 GUI 新增 ⇄ 交换按钮（位于 ↑上传 按钮左侧），点击后交换当前样板的输入/输出物品
- 支持 `ContainerPatternTerm` 和 `ContainerPatternTermEx`（ExtendedAE 扩展样板终端）
- 需要输出槽中已有编码样板，且样板包含 `in`/`out` 标签

### 按钮布局

```
  ⇄(997)  ↑(999)  ←(998)
         编码按钮
```

### 新增文件

- `SwapPatternPacket.java` — 客户端→服务端，交换样板 NBT 的 `in`/`out` 标签

### 修改文件

- `ModNetwork.java` — 注册 `SwapPatternPacket`
- `GuiUploadButtonHandler.java` — 添加交换按钮 + 点击事件处理

---

## 2.10.0-fix11 - Bug修复：绑定逻辑不生效（C08数据包未发送）

> 作者：wztwzt | 更新时间：2026-08-09

### 问题

fix10 的绑定逻辑仍然不生效。客户端 `onItemUseFirst` 对绑定目标返回 `true`，导致客户端 `PlayerControllerMP.onPlayerRightClick` 在行371直接 `return true`，**C08PacketPlayerBlockPlacement 永远不会发送**（行389被跳过）。服务端从未收到右键数据包，`activateBlockOrUseItem` 从未被调用，服务端的绑定逻辑为死代码。

### 修复

- **客户端 `onItemUseFirst` 返回 `false`**：让C08数据包正常发送到服务端，服务端正常执行绑定逻辑

### 修改文件

- `ItemWirelessConnector.java` — 客户端 `onItemUseFirst` 返回 `false`

---

## 2.10.0-fix10 - Bug修复：绑定器shift+右键收发器失效 + 绑定逻辑架构修复

> 作者：wztwzt | 更新时间：2026-08-09

### 问题

- **shift+右键收发器绑定频道失效**：fix9新增的 `onItemUseFirst` 返回 `true` 会同时跳过 `onBlockActivated` **和** `onItemUse`，导致绑定逻辑永远不执行
- **ME接口/GT舱室方块链接失效**：同样原因，`onItemUse` 中的方块链接逻辑也无法执行

### 根因

Forge 1.7.10 调用链：`onItemUseFirst → onBlockActivated → onItemUse`，`onItemUseFirst` 返回 `true` 会跳过**全部后续调用**，包括 `onItemUse` 中的绑定逻辑

### 修复

- **绑定逻辑前移**：将全部绑定逻辑（收发器绑定、方块链接、解绑等）从 `onItemUse` 移入 `onItemUseFirst` 服务端分支，`onItemUseFirst` 返回 `true` 时直接执行绑定
- **`onItemUse` 简化**：仅保留 `return true` 兜底（非绑定目标不会到达此处）
- **`doesSneakBypassUse` → `false`**：潜行时不再绕过 `onBlockActivated`，避免误开非绑定目标GUI

### 修改文件

- `ItemWirelessConnector.java` — `onItemUseFirst` 包含全部绑定逻辑；`onItemUse` 简化为 `return true`；`doesSneakBypassUse` → `false`

---

## 2.10.0-fix9 - Bug修复：绑定器无法绑定GT舱室/ME接口 + GUI拦截

> 作者：wztwzt | 更新时间：2026-08-09

### Bug修复

- **绑定器拦截GUI**：新增 `onItemUseFirst()` 方法，在 `Block.onBlockActivated` 之前执行，阻止ME接口/舱室的GUI被打开
- **GT ME舱室/ME接口绑定**：所有 `instanceof IGridHost` 检查改为 `instanceof TileCableBus || instanceof IGridHost`，支持独立方块和线缆部件两种形式
- **doesSneakBypassUse**：改为返回 `true`，让潜行时也走 `onItemUseFirst` 钩子
- **onItemUse 返回值**：所有分支统一返回 `true`，确保不触发 `onBlockActivated`

### 修改文件

- `ItemWirelessConnector.java` — 新增 `onItemUseFirst()`；`isBindingTarget()` 统一判断；`TileCableBus || IGridHost`；`doesSneakBypassUse` → true

---

## 2.10.0-fix8 - Bug修复：物品栏渲染崩溃 + 绑定器UI拦截

> 作者：wztwzt | 更新时间：2026-08-09

### Bug修复

- **物品栏渲染崩溃修复**：`renderInventoryBlock` 改回 Tessellator 方式，去掉 `addTranslation` 偏移；不再调用 `renderStandardBlock`（物品栏渲染时 `IBlockAccess` 为 null 导致 NPE）
- **绑定器UI拦截**：绑定器未绑定频率时右键 IGridHost 方块（如ME接口），返回 `true` 阻止 `onBlockActivated` 打开方块GUI，并提示"请先绑定频道"

### 修改文件

- `RenderBlockTransceiver.java` — `renderInventoryBlock` 改用 Tessellator + `renderFace*` 直接传 icon
- `ItemWirelessConnector.java` — 未绑定频率时对 IGridHost 方块返回 `true` 阻止 GUI 打开

---

## 2.10.0-fix7 - Bug修复：材质偏移 + 频道切换消失 + 绑定器取消 + 高亮无效 + 绑定器适配

> 作者：wztwzt | 更新时间：2026-08-09

### Bug修复

- **材质偏移修复**：`renderInventoryBlock` 改用 `renderer.renderStandardBlock(block, 0, 0, 0)` + `setOverrideBlockTexture(iconBase)`，修复物品栏显示错误纹理的问题
- **切换频道消失修复**：`handleSetFrequency` 改用 `unregister(oldFreq)` 只删除内存 senderMap，不再从 `WirelessWorldData` 持久化中删除频道
- **绑定器取消绑定修复**：`WirelessWorldData` 新增 `removeBlockLink(freq, posKey)` 方法精确按位置删除；绑定器调用带位置参数的版本
- **高亮无效修复**：`WirelessHighlightRenderer` 改注册到 `MinecraftForge.EVENT_BUS`；事件改为 `RenderWorldLastEvent`；颜色改为红色 (255,0,0)
- **绑定器适配增强**：`getGridNodeFromTE` 策略调整 — TileCableBus 先尝试 `part.getGridNode(dir)`，再 `part.getExternalFacingNode()`；IGridHost 先指定面 → UNKNOWN → 6方向遍历

### 修改文件

- `RenderBlockTransceiver.java` — `renderInventoryBlock` 改用 `renderStandardBlock`
- `WirelessActionPacket.java` — `handleSetFrequency` 改用 `unregister(oldFreq)` 不删持久化
- `WirelessWorldData.java` — 新增 `removeBlockLink(freq, posKey)` 方法
- `ItemWirelessConnector.java` — 绑定器调用精确删除；`getGridNodeFromTE` 策略调整
- `ClientProxy.java` — 高亮渲染器改注册到 `MinecraftForge.EVENT_BUS`
- `WirelessHighlightRenderer.java` — 事件改为 `RenderWorldLastEvent`；颜色改为红色
- `WirelessBlockLinkManager.java` — `getGridNode` 同步调整

---

## 2.10.0-fix6 - Bug修复：物品栏图标 + 频道创建 + 绑定器多设备 + 舱室适配

> 作者：wztwzt | 更新时间：2026-08-09

### Bug修复

- **物品栏图标修复**：`renderInventoryBlock` 添加 Tessellator 管理（`startDrawingQuads`/`draw`），修复ISBRH渲染不提交顶点导致图标不显示的问题
- **频道创建修复**：`handleAddChannel` 只注册全局频道到 `WirelessWorldData`，不再覆盖收发器频率；用户从列表点击选择要连接的频率
- **绑定器多设备支持**：`WirelessBlockLinkManager` 从 `Map<String, WirelessBlockLinkData>` 改为 `Map<String, List<WirelessBlockLinkData>>`，同一频率可绑定多个设备
- **绑定器响应速度**：`processAll()` 处理间隔从 20 tick 缩短到 5 tick（0.25秒）
- **绑定器舱室适配**：`getGridNodeFromTE` 先尝试 `UNKNOWN` 方向，失败后遍历6个方向，适配所有 `IGridHost` 设备

### 修改文件

- `RenderBlockTransceiver.java` — `renderInventoryBlock` 添加 Tessellator 管理和居中平移
- `WirelessActionPacket.java` — `handleAddChannel` 改为 `addGlobalChannel`；`handleRemoveChannel` 支持删除指定频道
- `WirelessData.java` — 新增 `addGlobalChannel` 方法；`getAllFrequencies` 从 `WirelessWorldData` 读取；`isFrequencyTaken` 检查持久化数据
- `WirelessBlockLinkManager.java` — 改为 `Map<String, List<WirelessBlockLinkData>>`；`register` 追加不替换；`unregister(freq, positionKey)` 按位置删除；连接键改为 `freq:positionKey`
- `ItemWirelessConnector.java` — `getGridNodeFromTE` 遍历6个方向；绑定器按位置匹配切换绑定
- `WirelessWorldData.java` — `addBlockLink` 按位置去重，支持同频率多设备
- `TileWirelessTransceiver.java` — `updateEntity` 处理间隔缩短到 5 tick

---

## 2.10.0-fix5 - Bug修复：收发器不占频道 + WAILA频道数 + 严格单向 + UI改进

> 作者：wztwzt | 更新时间：2026-08-09

### Bug修复

- **收发器不占用频道**：移除 `REQUIRE_CHANNEL` 标志，收发器作为纯桥梁不消耗AE2频道
- **WAILA频道数显示**：连接后显示实际传输频道数/可用频道数（如 `3/22`），未连接时显示全局频率总数
- **UI按钮右移修复**：按钮宽度55→53，起始位置8→7，消除右侧超出GUI边界
- **绑定器右键机器**：`doesSneakBypassUse` 改为 `false`，防止潜行时绕过绑定逻辑打开机器UI
- **严格单向连接**：添加 `originalSenderPos` 验证，发送端→接收端方向锁定，互换角色后不自动连接
- **UI状态同步**：`setConnected()`/`setPaused()` 添加 `markBlockForUpdate()`，修复GUI显示"未连接"但实际已连接的问题
- **频道名无限制**：移除32频道名上限，支持任意数量频道名
- **频道列表滚动**：添加鼠标滚轮滚动和拖动滚动条，超出显示范围时自动启用

### 修改文件

- `TileWirelessTransceiver.java` — 移除REQUIRE_CHANNEL；添加usedChannels/maxChannels/originalSenderPos字段；setConnected/setPaused加markBlockForUpdate
- `WirelessLinkManager.java` — 验证发送端身份（originalSenderPos）；更新频道计数
- `WirelessActionPacket.java` — 移除32限制；模式切换时存储发送端位置
- `TransceiverWailaProvider.java` — 显示实际传输频道数/可用频道数
- `ItemWirelessConnector.java` — doesSneakBypassUse改为false
- `GuiWireless.java` — 按钮宽度调整；鼠标滚轮+拖动滚动条

---

## 2.10.0-fix4 - Bug修复：物品栏图标 + 绑定器右键 + 无线频道传输 + UI布局

> 作者：wztwzt | 更新时间：2026-08-08

### Bug修复

- **物品栏图标修复**：`BlockWirelessTransceiver.registerBlockIcons()` 设置 `this.blockIcon`，修复物品栏显示缺失材质的问题
- **绑定器右键机器修复**：`ItemWirelessConnector.onItemUse()` 客户端返回 `true`，阻止 `onBlockActivated` 干扰绑定逻辑
- **无线频道传输修复**：`blockProxy.getFlags()` 添加 `GridFlags.REQUIRE_CHANNEL`，与AE2原版 `TileWireless` 一致；创建 `GridConnection` 后调用 `receiverNode.updateState()` 确保节点加入网格
- **UI文字重叠修复**：调整标题和标签 Y 坐标，消除重叠
- **按钮拆分**：Mode 切换按钮拆分为"发送端"（蓝色）和"接收端"（黄色）两个独立按钮
- **接收端颜色**：接收端模式颜色从红色改为黄色

### 修改文件

- `BlockWirelessTransceiver.java` — `registerBlockIcons` 设置 `this.blockIcon`
- `ItemWirelessConnector.java` — `onItemUse` 客户端返回 `true`
- `TileWirelessTransceiver.java` — `blockProxy.getFlags()` 添加 `REQUIRE_CHANNEL`
- `WirelessLinkManager.java` — 创建连接后调用 `receiverNode.updateState()`
- `GuiWireless.java` — 标题Y坐标调整、按钮拆分（Sender/Receiver）、接收端黄色

---

## 2.10.0-fix3 - Bug修复 + 功能增强

> 作者：wztwzt | 更新时间：2026-08-08

### Bug修复

- **绑定器shift+右键修复**：手持绑定器shift+右键收发器不再打开GUI，改为正确绑定频道
- **频道列表同步**：修复客户端频道列表为空导致创建第二个频道时第一个消失的问题
- **断开按钮修复**：点击断开后不再立即重连，添加暂停状态；添加频道/切换模式时自动恢复连接
- **输入限制修复**：移除数字限制，支持输入中文/英文频道名
- **GUI自动聚焦修复**：打开GUI时输入框不再自动获取焦点
- **StackOverflowError修复**：修复validate()中markDirty()导致的无限递归崩溃

### 材质修复

- 方块材质从32x32四象限精灵图裁剪为16x16单WiFi图标
- 物品栏图标正常显示

### 新功能

- **最大32频道限制**：与ME控制器单面频道数一致
- **WAILA频道数显示**：显示"频道数: X/32"，暂停状态显示"已暂停"
- **高亮连接频道按钮**：点击后高亮显示当前频道连接的所有方块边框

### 新增文件

- `network/WirelessChannelSyncPacket.java` — 服务端→客户端频道列表同步包
- `network/WirelessHighlightPacket.java` — 高亮位置同步包
- `client/render/WirelessHighlightRenderer.java` — 方块高亮渲染器（RenderWorldLastEvent）

### 修改文件

- `BlockWirelessTransceiver.java` — onBlockActivated检查绑定器
- `TileWirelessTransceiver.java` — 添加paused/highlightEnabled字段
- `WirelessLinkManager.java` — 检查paused状态
- `WirelessActionPacket.java` — 添加HIGHLIGHT/SYNC频道列表同步，32频道限制
- `ContainerWireless.java` — 频道列表同步
- `GuiWireless.java` — 输入限制修复、高亮按钮、暂停状态显示、频道列表同步
- `TransceiverWailaProvider.java` — 频道数/暂停状态显示
- `ClientState.java` — 高亮渲染状态
- `ClientProxy.java` — 注册高亮渲染器
- `ModNetwork.java` — 注册新数据包
- 语言文件 — 添加highlight/paused/channels_used翻译

---

## 2.10.0-fix2 - 材质渲染 + GUI/线缆修复 + Waila改进 + 消息补全

> 作者：wztwzt | 更新时间：2026-08-08

### 自定义 ISBRH 渲染器

**新增文件：**
- `client/render/RenderBlockTransceiver.java` — 自定义 `ISimpleBlockRenderingHandler`，从32x32精灵图中根据 TileEntity 状态选择正确的子纹理区域渲染每个面

**材质子区域映射：**
| 状态 | 32x32位置 | UV区域 |
|------|-----------|--------|
| 接收端·未连接 | 左上 | u=[min,mid] v=[min,mid] |
| 发送端·未连接 | 左下 | u=[min,mid] v=[mid,max] |
| 发送端·已连接 | 右下 | u=[mid,max] v=[mid,max] |
| 已连接(侧面) | `_light.png` 动画纹理 |
| 已连接(顶面) | `_light_top.png` 动画纹理 |
| 已连接(底面) | `_light_bottom.png` 动画纹理 |

### GUI/线缆修复

**修改文件：**
- `wireless/BlockWirelessTransceiver.java` — 添加 `hasTileEntity(int)` 返回 `true`（修复 GUI 打不开和线缆无法连接）；覆盖 `getRenderType()` 返回自定义渲染器 ID；覆盖 `registerBlockIcons()` 委托给 ISBRH；覆盖 `isOpaqueCube()` 返回 `true`
- `ClientProxy.java` — 注册 `RenderBlockTransceiver` 渲染器

### Waila 注册改进

**修改文件：**
- `CommonProxy.java` — Waila IMC 注册不再静默吞掉异常，改为 `LOG.error()` 记录错误；添加小写 `"waila"` 备用尝试

### 绑定器消息补全

**修改文件：**
- `wireless/ItemWirelessConnector.java` — 右键空气非潜行时提示"请先绑定频道"或"已绑定频道，请右键ME设备"；右键非支持方块时提示"目标方块不支持无线连接"
- `lang/zh_CN.lang` — 新增3个 key：`bind.fail.invalid_target`、`hint.bind_first`、`hint.use_device`
- `lang/en_US.lang` — 同步新增对应英文翻译

---

## 2.10.0-fix1 - 诊断修复：PreInit 崩溃诊断 + 依赖声明

> 作者：wztwzt | 更新时间：2026-08-08

### 依赖声明

**修改文件：**
- `MyMod.java` — `@Mod` 注解添加 `dependencies = "required-after:appliedenergistics2"`，确保 AE2 在本 mod 之前加载

### PreInit 诊断

**修改文件：**
- `CommonProxy.java` — `WirelessBlocks.preInit()` 包裹 try-catch，捕获异常同时通过 `LOG.error()` 和 `t.printStackTrace(System.err)` 双重输出
- `MyMod.java` — `ModNetwork.registerPackets()` 包裹 try-catch，同上双重输出

**改动：**
1. **依赖加载顺序修复**：添加 `required-after:appliedenergistics2` 确保 AE2 的类（IGridHost、IGridNode 等）在我们的 mod preInit 之前可用
2. **PreInit 崩溃诊断**：Log4j 的 `ThrowableProxy` 在 RfbSystemClassLoader 下无法加载 `net.minecraft.block.Block`，导致真正的 preInit 异常被完全遮蔽。通过 try-catch + `System.err` 绕过 Log4j，可捕获并输出真实异常堆栈

---

## 2.10.0 - 无线直连功能 + BlockContainer 崩溃修复

> 作者：wztwzt | 更新时间：2026-08-08

### BlockContainer 崩溃修复

**修改文件：**
- `wireless/BlockWirelessTransceiver.java` — `extends BlockContainer` 改为 `extends Block implements ITileEntityProvider`，绕过 Java 17 环境下 `BlockContainer` 类加载失败的问题；`breakBlock()` 手动调用 `world.removeTileEntity()`

### 无线直连任意 ME 设备

**新增文件：**
- `wireless/link/WirelessBlockLinkData.java` — 直连数据类（坐标、频道、UUID、维度、方向）
- `wireless/link/WirelessBlockLinkManager.java` — 直连管理器，负责扫描、连接、断开无线直连
- `wireless/WirelessBlockEventListener.java` — Forge 方块破坏事件监听，自动清理被破坏方块的无线连接
- `wireless/ItemBlockTransceiver.java` — 收发器物品方块，提供 tooltip 说明

**修改文件：**
- `wireless/ItemWirelessConnector.java` — 新增绑定器交互逻辑：右键 IGridHost 方块建立无线连接；右键已绑定设备解除连接；AE2 线缆部件识别（通过 `TileCableBus.getPart()` 获取特定面的部件）；跨维度限制提示；tooltip 说明
- `wireless/WirelessWorldData.java` — 新增 `wireless_block_links` NBT 存储，支持 block link 持久化
- `wireless/WirelessData.java` — 引用 `WirelessBlockLinkManager`，`unregister()` 时同步清理 block link
- `wireless/TileWirelessTransceiver.java` — `updateEntity()` 中调用 `WirelessBlockLinkManager.processAll()`；新增 `removeAllBlockLinks()` 方法
- `wireless/BlockWirelessTransceiver.java` — `breakBlock()` 中额外清理关联的 block links
- `wireless/WirelessBlocks.java` — 注册 `ItemBlockTransceiver` 替代默认 ItemBlock
- `CommonProxy.java` — 注册 `WirelessBlockEventListener` 事件监听
- `network/WirelessActionPacket.java` — 硬编码字符串替换为 `StatCollector` 翻译

### Tooltip + 汉化

**修改文件：**
- `lang/zh_CN.lang` — 新增 12 个 tooltip key + 5 个新功能 chat 消息 key
- `lang/en_US.lang` — 同步新增对应英文翻译

### 绑定器完整交互逻辑

| 操作 | 目标 | 行为 |
|------|------|------|
| Shift+右键 | 收发器 | 绑定频道到连接器 |
| Shift+右键 | 空气 | 清除绑定 |
| 右键 | 收发器 | 设置为接收端 |
| 右键 | IGridHost 方块 | 建立无线直连（仅同维度） |
| 右键 | 已绑定的 IGridHost | 解除无线直连 |

---

## 2.9.0 - 重大修复：映射持久化 + 无线收发器全面重构

> 作者：wztwzt | 更新时间：2026-08-08

### 映射持久化修复

**新增文件：**
- `client/ClientRecipeNameUtil.java` — 客户端专属 NEI 配方名工具，从 RecipeNameUtil 分离

**修改文件：**
- `util/RecipeNameUtil.java` — 移除 `import codechicken.nei.recipe.IRecipeHandler`；静态初始化 try-catch 防护；`writeTemplate()` 仅在文件不存在时创建；新增 `loadBuiltinDefaults()` 加载 jar 内置 47 条默认映射；`CONFIG_FILE` 保护 null 检查；公开 `CAMEL_CASE_SPLITTER` 和 `mapStringToMapping()` 供 ClientRecipeNameUtil 使用
- `common/RecipeMapNameConfig.java` — `reload()` 和 `resolveSearchKeyword()` 加 `synchronized`；改用 volatile Map 引用原子替换避免竞态
- `mixin/nei/MixinDefaultOverlayHandler.java` — 改用 `ClientRecipeNameUtil.captureFromRecipeHandler()`
- `mixin/nei/MixinRecipeHandlerRef.java` — 同上

**改动：**
1. **NEI 依赖分离**：`RecipeNameUtil` 不再 import 客户端专属的 `IRecipeHandler`，服务器端加载不会因缺少 NEI 类而崩溃（`ExceptionInInitializerError`）
2. **静态初始化防护**：`Loader.instance().getConfigDir()` 调用包裹在 try-catch 中，即使 `Loader` 未就绪也不会导致类初始化失败
3. **配置文件写入保护**：`writeTemplate()` 仅在文件不存在时创建空 `{}`，不会覆盖已有数据
4. **内置默认映射**：启动时从 `apu/recipe_type_names.json` 加载 47 条默认映射作为后备，用户自定义映射覆盖默认值
5. **竞态条件修复**：`RecipeMapNameConfig` 改用 volatile Map 引用原子替换，`reload()` 和 `resolveSearchKeyword()` 加 synchronized

### 无线收发器全面重构

**新增文件：**
- `network/WirelessActionPacket.java` — C2S 网络包，携带 action 枚举（添加频道/删除/切换模式/断开/设置频率）+ 频道名 + 模式值

**修改文件：**
- `wireless/TileWirelessTransceiver.java` — 新增 `wirelessConnection` 字段保存 IGridConnection 引用；`validate()` 自动注册发送端；`invalidate()`/`onChunkUnload()` 先销毁无线连接再注销；新增 `destroyWirelessConnection()` 方法；`updateEntity()` 节流到每 20 tick；null 频率保护
- `wireless/BlockWirelessTransceiver.java` — `breakBlock()` 调用 `twt.destroyWirelessConnection()` + `unregister(freq, world)`；移除冗余 `node.destroy()`（由 `invalidate()` 处理）
- `wireless/WirelessData.java` — `register()` 同步写入 WirelessWorldData；新增 `unregister(freq, world)` 从持久化中移除频道；新增 `saveToWorldData()` 方法
- `wireless/WirelessWorldData.java` — 修复 `getActiveChannels()` 返回防御性拷贝而非可变引用；`get()` 方法改用 `DimensionManager.getWorld(0)` 获取主世界；去重保护
- `wireless/WirelessLinkManager.java` — 完全重写：移除反射 `GridConnection` 构造器，改用 `AEApi.instance().createGridConnection()` 公开 API；连接追踪（`te.getWirelessConnection()` / `te.setWirelessConnection()`）；连接有效性验证；错误日志记录
- `wireless/gui/ContainerWireless.java` — 重写为标准三层架构：服务端逻辑 + `detectAndSendChanges()` 数据同步
- `wireless/gui/GuiWireless.java` — 全面重写：标准 MC GUI 尺寸（176×166）；白边框黑底（#161618）；左侧频道列表（单选，绿底白字）+ 输入框（仅数字）；右侧状态面板（频道/模式/连接状态，颜色编码）；底部 2×2 按钮区（添加/删除/模式/断开）；删除确认弹窗（模态遮罩）；所有操作通过 WirelessActionPacket 发送到服务端
- `wireless/ItemWirelessConnector.java` — 聊天消息全部汉化：`StatCollector.translateToLocalFormatted()` 替换硬编码英文；新增绑定失败提示（非发送端、无频道）
- `network/ModNetwork.java` — 注册 WirelessActionPacket（discriminator 4, SERVER）

**删除文件：** 无

**改动：**
1. **频道持久化**：WirelessData 注册/注销同步写入 WirelessWorldData（WorldSavedData），服务器重启后频道名不丢失
2. **自动恢复注册**：TileEntity 在 `validate()` 时自动检查并恢复发送端注册，无需手动干预
3. **连接追踪与销毁**：TileEntity 保存 IGridConnection 引用，发送端注销或接收端断开时正确调用 `connection.destroy()`，消除幻影连接
4. **公开 API 替代反射**：`AEApi.instance().createGridConnection(nodeA, nodeB)` 替代反射创建 `GridConnection`，更稳定且兼容性更好
5. **服务端 GUI 逻辑**：所有按钮操作通过 `WirelessActionPacket` 发送到服务端，Container 处理业务逻辑后同步数据回客户端
6. **GUI 重设计**：标准 MC GUI 布局，白边框黑底，频道列表 + 状态面板 + 按钮区，删除确认弹窗
7. **性能优化**：`updateEntity()` 从每 tick 处理改为每 20 tick（1秒）处理一次
8. **绑定器汉化**：所有聊天消息使用 lang key 翻译，支持中英文切换

---

## 2.8.0-fix1 - 修复：无线收发器 GUI 背景 + i18n + Waila + Java 1.7 兼容

> 作者：wztwzt | 更新时间：2026-08-07

**修改文件：**
- `wireless/gui/GuiWireless.java` — 背景改用 wireless.png（1024x1024 纹理 Tessellator 缩放），按钮/标题/模式/状态全部改为 `StatCollector.translateToLocal()`
- `wireless/TransceiverWailaProvider.java` — Waila body 改用 `StatCollector.translateToLocal()`，修复 Java 1.7 不支持的 `instanceof TileWirelessTransceiver tile` 语法（改为传统强转）
- `lang/en_US.lang` — 新增 wireless GUI/模式/状态/频道/按钮/连接器翻译键，修复 `item.wireless.connect.name` → `item.wireless_connect.name`
- `lang/zh_CN.lang` — 同步新增中文翻译

**改动：**
1. **GUI 背景修复**：`wireless.png` 纹理为 1024x1024，`drawTexturedModalRect` 只支持 256x256。改用 `Tessellator` 直接绘制缩放 UV，正确显示无线收发器背景
2. **全量 i18n**：GUI 标题、频道列表标签、模式/状态文本、按钮文字全部使用 `StatCollector.translateToLocal()`，支持中英文切换
3. **Waila i18n**：`TransceiverWailaProvider.getWailaBody()` 原先硬编码 "Mode: Sender" 等英文字符串，改为通过 lang key 翻译
4. **Java 1.7 兼容**：`instanceof TileWirelessTransceiver tile` 是 Java 16+ 语法，改为 `instanceof TileWirelessTransceiver` + 强转
5. **连接器 lang 修正**：`setUnlocalizedName("wireless_connect")` 对应 key 应为 `item.wireless_connect.name`（下划线），原先写成 `item.wireless.connect.name`（点号）

---

## 2.8.0-beta1 - 新功能：AE2 无线收发器（测试版）

> 作者：wztwzt | 更新时间：2026-08-06

**新增文件：**
- `wireless/TileWirelessTransceiver.java` — 无线收发器 TileEntity（IGridHost + IActionHost + IGridBlock）
- `wireless/BlockWirelessTransceiver.java` — 方块注册、GUI打开、breakBlock 注销
- `wireless/WirelessData.java` — 全局频道注册器（单例 Map）
- `wireless/WirelessLinkManager.java` — 收发连接逻辑（反射创建 GridConnection）
- `wireless/WirelessWorldData.java` — WorldSavedData 频道持久化
- `wireless/WirelessBlocks.java` — 方块/物品/实体注册
- `wireless/WirelessGuiHandler.java` — IGuiHandler 实现
- `wireless/ItemWirelessConnector.java` — 无线连接器手持工具
- `wireless/gui/ContainerWireless.java` — 无线收发器 Container
- `wireless/gui/GuiWireless.java` — 无线收发器 GUI（输入框 + 列表 + 按钮）
- 材质文件（textures/blocks, items, gui）

**修改文件：**
- `MyMod.java` — 添加 `@Mod.Instance`
- `CommonProxy.java` — preInit 注册 WirelessBlocks，init 注册 GuiHandler

**改动：**
1. **无线收发器方块**：接入 AE2 网络后可通过 GUI 设置频道和收发模式
2. **发送端/接收端匹配**：同一频道仅允许一个发送端；接收端通过反射创建 GridConnection 虚拟线缆
3. **频道持久化**：WorldSavedData 保存活跃频道列表
4. **无线连接器**：手持工具，绑定频道后右键方块即可单点接入
5. **GUI**：频道输入、添加/删除/模式切换/断开连接操作
6. **已知问题**：连接建立逻辑需要游戏内验证，目前为 beta 阶段

---

## 2.7.0-fix3 - 修复：混入目标改为 PanelWidget.draw()

> 作者：wztwzt | 更新时间：2026-08-06

**修改文件：**
- `mixin/nei/MixinPanelWidgetDraw.java` — 替代 `MixinItemsGridDraw`，混入 `PanelWidget.draw(II)` TAIL，通过 `self.x` 判断左侧/右侧
- `mixins.ae2_auto_pattern_upload.json` — `MixinItemsGridDraw` → `MixinPanelWidgetDraw`

**删除文件：**
- `mixin/nei/MixinItemsGridDraw.java` — `ItemsGrid` 级别无法获取 panel 的 x 坐标，区分不了左/右面板

**改动：**
1. **修复左侧判断**：`ItemsGrid` 的 `getSlotRect(0,0).x` 在不同子类中与 panel 位置不一致。改为从 `PanelWidget.x` 直接获取面板的屏幕 x 坐标，准确区分左（书签）/右（全物品）
2. **功能完好**：书签面板显示叠加层，全物品面板不显示，数字 0.6 缩放左置，GlScissor 保护，`/apu-overlay` 开关均保留

---

## 2.7.0-fix2 - 修复：仅书签面板 + 数字左置 + 配置文件开关

> 作者：wztwzt | 更新时间：2026-08-06

**新增文件：**
- `client/OverlayConfig.java` — 配置文件 `settings.json` 读写，每次渲染实时读取
- `client/CommandOverlay.java` — `/apu-overlay` 游戏内切换命令

**修改文件：**
- `mixin/nei/MixinItemsGridDraw.java` — 左侧面板判断（`getSlotRect(0,0).x < screenWidth/2`）、GlScissor 保护
- `client/NetworkInventoryDrawHandler.java` — 数字缩小（0.6x）、放到物品框左边、检查 `OverlayConfig`
- `client/ClientState.java` — 移除 `toggleOverlay()` 方法
- `client/event/KeyInputHandler.java` — 移除 O 键逻辑
- `ClientProxy.java` — 注册 `/apu-overlay` 命令
- `gradle.properties` — 版本号 2.7.0-fix2

**改动：**
1. **仅书签面板**：通过首个 slot 的 x 坐标判断是否为左侧面板，右侧全物品不显示
2. **文字缩放**：数字和 "+" 缩小为 0.6x，放在物品框左侧（不遮挡图标）
3. **GlScissor 禁用**：绘制前禁用裁剪，防止数字被面板边缘裁切
4. **游戏内开关**：`/apu-overlay` 命令切换，或修改 `config/ae2_auto_pattern_upload/settings.json` 中 `nei_overlay_enabled` 字段

---

## 2.7.0-fix1 - 修复：NEI 物品面板叠加显示（第二版）

> 作者：wztwzt | 更新时间：2026-08-06

**新增文件：**
- `mixin/nei/MixinItemsGridDraw.java` — 混入 `ItemsGrid.draw(II)` TAIL，在完整绘制链路结束后叠加 AE2 数据

**修改文件：**
- `client/NetworkInventoryDrawHandler.java` — 静态工具类，接收 x/y/ItemStack 绘制叠加层
- `mixins.ae2_auto_pattern_upload.json` — MixinItemsGridSlot → MixinItemsGridDraw
- `ClientProxy.java` — 撤销 v2.7.0 的 `addDrawHandler` 注册

**删除文件：**
- `mixin/nei/MixinItemsGridSlot.java` — 废弃方案（inner class @Mixin 不支持 @Inject）

**改动：**
1. **修复叠加不显示**：不再注入 inner class，改为注入 `ItemsGrid.draw()` TAIL。在 `afterDrawItems()` 执行完后、GL 状态正常时遍历 `getMask()` + `getSlotRect()` 画叠加层
2. **渲染方式**：右上角绿色 +（可合成），右下角青色数字（AE2 网络存量）
3. **GL 安全**：在 draw 完整结束后画文字，不受 slot 内部 GL 变换影响

---

## 2.7.0 - 新功能：NEI 网络库存叠加显示

> 作者：wztwzt | 更新时间：2026-08-06

**新增文件：**
- `client/NetworkInventoryCache.java` — 客户端缓存 AE2 网络库存数据（数量 + 可合成标识）
- `client/NetworkInventoryDrawHandler.java` — NEI 渲染处理器，在物品槽位上叠加显示 AE2 网络存量和可合成标识
- `mixin/nei/MixinGuiMEMonitorable.java` — 拦截 AE2 终端的 `postUpdate`，将网络库存数据写入缓存

**修改文件：**
- `ClientProxy.java` — 注册 `NetworkInventoryDrawHandler` 到 NEI
- `mixins.ae2_auto_pattern_upload.json` — 新增 `MixinGuiMEMonitorable`

**改动：**
1. **NEI 物品数量显示**：打开任意 AE2 终端（终端、样板终端、合成终端）时，NEI 物品栏叠加显示 AE2 网络中的物品数量
2. **可合成标识**：有合成配方的物品在右上角显示绿色 "+" 标识
3. **数量格式化**：自动格式化为 K/M/G 单位（如 1.2K、3.5M）
4. **仅终端打开时有效**：终端关闭后缓存自动失效，数据不再残留

---

## 2.6.0-fix4 - 清理：移除 Ctrl+编码自动上传

> 作者：wztwzt | 更新时间：2026-08-06

**修改文件：**
- `client/event/GuiUploadButtonHandler.java` — 移除 Ctrl+编码自动上传相关代码（onActionPerformedPost、onClientTick、ctrlEncodePending）

**改动：**
1. **移除 Ctrl+编码功能**：该功能不稳定，已移除
2. **保留其他功能**：NEI 配方池自动检测、记忆持久化、撤回修复均保留

---

## 2.6.0-fix3 - 修复：记忆持久化 + Ctrl编码改用事件方案

> 作者：wztwzt | 更新时间：2026-08-06

**修改文件：**
- `client/ClientState.java` — 新增 `rememberedProviders` 磁盘持久化（保存/加载到 `config/ae2_auto_pattern_upload/remembered_providers.json`）
- `client/event/GuiUploadButtonHandler.java` — Ctrl+编码自动上传改用 `ActionPerformedEvent.Post` + `TickEvent` 方案（移除 MixinGuiPatternTerm）
- `mixin/MixinGuiPatternTerm.java` — 已删除
- `mixins.ae2_auto_pattern_upload.json` — 移除 MixinGuiPatternTerm

**改动：**
1. **记忆持久化**：`rememberedProviders`（配方池→供应器名映射）保存到磁盘，重启游戏不丢失
2. **移除问题 Mixin**：`MixinGuiPatternTerm` 目标 AE2 类导致 `TileEntitySpecialRenderer` 加载崩溃，改用纯事件方案
3. **Ctrl+编码流程**：`ActionPerformedEvent.Post` 检测 Ctrl+编码 → 设标记 → `TickEvent` 等待输出槽出现样板 → 自动上传

---

## 2.6.0-fix2 - 优化：Shift+编码自动上传 + 删除 Shift 上传强制GUI

> 作者：wztwzt | 更新时间：2026-08-06

**修改文件：**
- `mixin/MixinGuiPatternTerm.java` — 新增：拦截编码按钮 Shift+点击，已记忆配方池时自动编码+上传
- `client/event/GuiUploadButtonHandler.java` — 删除 Shift+点击上传打开选择页面的功能，上传按钮始终直接上传
- `mixins.ae2_auto_pattern_upload.json` — 注册 MixinGuiPatternTerm

**改动：**
1. **Ctrl+编码自动上传**：当配方池已有记忆的供应器时，Ctrl+点击编码按钮 → 自动编码（放入输出槽）+ 自动上传，省去再点上传按钮
2. **删除 Shift 上传强制 GUI**：上传按钮不再检测 Shift 键，始终执行直接上传逻辑
3. **操作流程简化**：已记忆配方池的机器只需 Shift+编码即可完成全部操作

---

## 2.6.0-fix1 - 修复：撤回功能 + IInterfaceHost 支持 + 清除旧配方池

> 作者：wztwzt | 更新时间：2026-08-06

**修改文件：**
- `network/RecallPatternPacket.java` — 修复撤回时只匹配 `IInventory`，新增 `IInterfaceHost.getPatterns()` 匹配；撤回时清除样板上的 `apu:recipeMap` 标签
- `network/ProvidersListS2CPacket.java` — 添加上传成功日志
- `client/event/GuiUploadButtonHandler.java` — 添加撤回按钮点击日志

**改动：**
1. **修复 IInterfaceHost 撤回**：撤回时对 ME Interface 等 `IInterfaceHost` 类型的供应器，通过 `host.getPatterns()` 获取样板库存，不再要求 `machine instanceof IInventory`
2. **清除旧配方池标签**：撤回时清除样板上的 `apu:recipeMap` NBT 标签，避免重新编码后继承旧配方池导致搜索框显示错误
3. **添加调试日志**：撤回按钮点击、供应器搜索、样板匹配全流程日志

---

## 2.6.0 - 功能：NEI 配方池自动检测

> 作者：wztwzt | 更新时间：2026-08-06

**修改文件：**
- `mixin/nei/MixinRecipeHandlerRef.java` — 增强 NEI hook，从 GT NEI Handler 提取 recipeMap.unlocalizedName
- `mixin/nei/MixinDefaultOverlayHandler.java` — 同上，从 DefaultOverlayHandler 提取 recipeMap
- `client/ClientState.java` — 新增 pendingRecipeMap 字段，存储 NEI 捕获的配方池 ID
- `client/event/GuiUploadButtonHandler.java` — 上传时优先使用 NBT/NEI 配方池，写入样板 NBT `apu:recipeMap`
- `network/RequestProvidersListPacket.java` — 新增 directRecipeMap 字段，客户端直接发送配方池 ID 跳过服务端检测

**改动：**
1. **NEI 混入提取配方池**：从 `gregtech.nei.GTNEIDefaultHandler` 的 `recipeMap.unlocalizedName` 字段直接读取配方池 ID（如 `gt.recipe.compressor`），不再依赖输入输出匹配
2. **样板 NBT 持久化**：上传时自动将 recipeMap 写入样板 NBT `apu:recipeMap`，后续上传可直接读取
3. **客户端直接发送配方池**：跳过服务端 328 个配方池的反射检测，减少延迟和误判
4. **fallback 兼容**：未从 NEI 捕获时仍使用旧的输入输出检测逻辑

---

## 2.5.7 - 清理：移除默认映射模板

> 作者：wztwzt | 更新时间：2026-08-06

**修改文件：**
- `util/RecipeNameUtil.java` — `writeTemplate()` 改为空 JSON

**改动：**
1. **移除 40+ 条预设映射**：默认模板改为空 `{}`，不再预填中文映射
2. **只保留手动添加的映射**：用户通过 GUI 添加的映射（如 `gt.recipe.fluidextractor → 流体提取机`）正常保留
3. **清理方式**：删除 `config/ae2_auto_pattern_upload/recipe_names.json` 重启即可

---

## 2.5.6 - 修复：预填 GT ID + Shift+点击强制选择 + 撤回修复

> 作者：wztwzt | 更新时间：2026-08-06

**修改文件：**
- `client/event/GuiUploadButtonHandler.java` — Shift 检测 + 传递 forceGui 标志
- `network/RequestProvidersListPacket.java` — 新增 forceGui 字段
- `network/ProvidersListS2CPacket.java` — 新增 forceGui 字段 + 重构上传策略
- `common/RecipeMapNameConfig.java` — 新增 extractMachineName 方法
- `client/ClientState.java` — 新增 rememberedProviders 映射记忆

**改动：**
1. **预填 GT 配方池 ID**：搜索框直接填入完整 ID（如 `gt.recipe.compressor`），不再用中文映射
2. **Shift+点击上传**：按住 Shift 点击上传按钮 → 跳过自动上传，强制打开选择页面
3. **撤回修复**：自动上传成功后正确设置 `ClientState.lastProviderId`
4. **Provider 记忆机制**：用户选择 Provider 后记住「配方池 → Provider 名字」，下次自动上传

---

## 2.5.5 - 修复：自动上传方案重构 — 预填搜索 + 记忆 Provider

> 作者：wztwzt | 更新时间：2026-08-06

**修改文件：**
- `client/ClientState.java` — 新增 `rememberedProviders` Map 存储配方池→Provider名字映射
- `network/ProvidersListS2CPacket.java` — 重写自动上传逻辑：先查记忆，再开搜索界面
- `client/gui/GuiProviderSelect.java` — 选择 Provider 后保存配方池→名字映射

**改动：**
1. **修复自动匹配永远失败的根本原因**：
   - 旧逻辑：用配方池关键字（如"压缩机"）匹配 Provider 名字 → Provider 名字是"ME 样板供应器"，永远匹配不上
   - 新逻辑：不再用配方池关键字匹配 Provider 名字
2. **引入 Provider 记忆机制**：
   - `ClientState.rememberedProviders`：Map<配方池ID, Provider名字>
   - 用户在搜索界面选择 Provider 后，自动记住「配方池 → Provider 名字」
   - 下次检测到相同配方池时，用记住的名字精确匹配 Provider → 唯一匹配则自动上传
3. **上传策略**：
   - 策略1：只有 1 个有效 Provider → 直接上传
   - 策略2：查已记住的 Provider 名字 → 精确匹配 → 唯一匹配则自动上传
   - 策略3：打开搜索界面，预填配方池关键字（如"压缩机"），用户手动选择
4. **搜索界面行为**：
   - 打开时搜索框预填配方池关键字（如"压缩机"），帮助用户快速找到相关机器
   - 用户手动选择 Provider 后记住，下次自动上传

---

## 2.5.3 - 修复：映射加载 bug + 调试日志

> 作者：wztwzt | 更新时间：2026-08-06

**修改文件：**
- `util/RecipeNameUtil.java` — 修复 `loadMappings()` 创建模板后不加载映射的 bug
- `common/RecipeMapNameConfig.java` — 添加调试日志
- `network/ProvidersListS2CPacket.java` — 添加调试日志

**改动：**
1. **修复首次加载映射不生效的 bug**：
   - 根本原因：`RecipeNameUtil.loadMappings()` 发现配置文件不存在时调用 `writeTemplate()` 创建模板，然后 `return` — 没有重新读取刚创建的文件
   - 结果：`RAW_MAPPINGS` 和 `LOOKUP_MAPPINGS` 始终为空，所有映射查找都失败
   - 修复：`writeTemplate()` 后不再 `return`，继续执行文件读取逻辑
2. **添加调试日志**（`[APU]` 前缀）：
   - `RecipeMapNameConfig.resolveSearchKeyword`：输出输入、缓存大小、匹配结果
   - `ProvidersListS2CPacket.Handler`：输出 recipeMap、resolvedKeyword、匹配的 provider

---

## 2.5.2 - 修复：统一映射系统 + 修复自动上传/撤回/手动映射

> 作者：wztwzt | 更新时间：2026-08-06

**修改文件：**
- `common/RecipeMapNameConfig.java` — 完全重写：从 RecipeNameUtil 统一读取映射
- `util/RecipeNameUtil.java` — 模板加入 GT 默认映射 + 添加/删除时同步重载 RecipeMapNameConfig

**改动：**
1. **修复两套映射系统互不通信的问题**：
   - 根本原因：`RecipeNameUtil`（GUI 手动映射）和 `RecipeMapNameConfig`（自动上传）各自管理独立的配置文件，互不通信
   - 旧方案：GUI 手动添加的映射只存在 `RecipeNameUtil`，自动上传的 `RecipeMapNameConfig` 完全不知道
   - 新方案：`RecipeMapNameConfig` 不再自己管理配置文件，改为从 `RecipeNameUtil.getMappingsView()` 读取映射
   - 配置文件统一为 `config/ae2_auto_pattern_upload/recipe_names.json`
2. **添加/删除映射时同步重载**：
   - `RecipeNameUtil.addOrUpdateMapping()` 和 `removeMappingsByCnValue()` 执行后调用 `RecipeMapNameConfig.reload()`
   - 保证手动添加的映射立即对自动上传生效
3. **模板加入 GT 默认映射**：
   - `RecipeNameUtil.writeTemplate()` 从 "example.crafting" 改为 40+ 种 GT 配方池默认映射
   - 首次加载自动生成完整默认配置
4. **RecipeMapNameConfig 重写**：
   - 不再自己管理 `config/apu/recipe_type_names.json`
   - 改为从 `RecipeNameUtil.getMappingsView()` 加载映射到内存缓存
   - 支持 `"compressor"` 和 `"gt.recipe.compressor"` 两种 key 格式

---

## 2.5.1 - 修复：配方池检测输出验证逻辑错误

> 作者：wztwzt | 更新时间：2026-08-06

**修改文件：**
- `network/RequestProvidersListPacket.java` — 删除有 bug 的输出验证逻辑

**改动：**
1. **修复配方池检测永远返回 null 的问题**：
   - 根本原因：`findRecipeQuery().items(inputs).find()` 找到的配方，其输出可能和样板输出不同（同输入多输出的配方，如编程电路不同导致输出不同）
   - 旧代码：用矿辞匹配验证输出 → 始终失败 → 返回 null → 无法匹配 Provider
   - 新代码：只检查输入匹配 → 成功返回配方池名字 → 触发配置文件关键字映射
2. **不影响配置文件方案**：删除输出验证让 `RecipeMapNameConfig` 的配置文件映射能正常工作

---

## 2.5.0 - 自动上传：配方池检测 + 配置文件关键字映射 + 搜索预填

> 作者：wztwzt | 更新时间：2026-08-06

**修改文件：**
- `network/RequestProvidersListPacket.java` — 服务端配方池检测 + 矿辞典输出匹配
- `network/ProvidersListS2CPacket.java` — 配方池关键字匹配改为使用 `RecipeMapNameConfig`
- `client/ClientState.java` — lastRecipeMap 字段
- `client/event/GuiUploadButtonHandler.java` — 读取样板内容发送给服务端
- `client/gui/GuiProviderSelect.java` — 搜索框预填 + 唯一匹配自动上传
- `common/RecipeMapNameConfig.java` — 新增：配置文件加载 + 配方池→关键字映射
- `resources/apu/recipe_type_names.json` — 新增：默认配置模板

**改动：**
1. **服务端配方池检测**（`RequestProvidersListPacket.Handler.detectRecipeMap()`）：
   - 客户端读取样板输入/输出 → 发送到服务端
   - 服务端通过反射调用 `RecipeMap.ALL_RECIPE_MAPS` 遍历 GT 配方池
   - 用 `findRecipeQuery().items(inputs).find()` 查找配方
   - 矿辞典输出匹配：用 `OreDictionary.getOreIDs()` 对比 AE2 样板输出与 GT 配方输出
2. **配置文件关键字映射**（`RecipeMapNameConfig`）：
   - 参考 ExtendedAE_Plus 方案，使用 `config/apu/recipe_type_names.json` 配置文件
   - 将硬编码的 30+ 种配方池映射改为可配置的 JSON 文件
   - 格式：`"assembler": "组装机"`, `"macerator": "粉碎机"`
   - 支持别名映射（无冒号的 key）和完整 ID 映射（带冒号的 key）
   - 首次加载自动创建默认配置
   - 支持单机和服务器：配置文件在各自的 `config/apu/` 目录
3. **搜索预填 + 唯一匹配自动上传**：
   - 打开 Provider 选择界面时，自动用 `RecipeMapNameConfig.resolveSearchKeyword()` 查找中文关键字
   - 如果过滤后只剩 1 个有效 Provider → 直接自动上传，不弹界面
   - 如果有多个匹配 → 弹出选择界面，搜索框已预填关键字
   - 示例：编码组装机配方 → 检测到 `assembler` → 查配置得"组装机" → 匹配"组装机" Provider → 自动上传
4. **网络协议变更**：
   - `RequestProvidersListPacket`：新增 `ItemStack[] recipeInputs` 和 `ItemStack[] recipeOutputs` 字段
   - `ProvidersListS2CPacket`：新增 `String recipeMap` 字段

---

## 2.4.1-fix6 - 多方块检测：修复 MTEMultiBlockBase 类名路径错误

> 作者：wztwzt | 更新时间：2026-08-06

**修改文件：**
- `client/event/KnifeNameCopyHandler.java`

**改动：**
1. **修复 `isGTMultiBlock()` 类名路径**（根本原因）：
   - 旧代码：`Class.forName("gregtech.api.metatileentity.MTEMultiBlockBase")` — 包路径缺少 `implementations`，永远抛出 `ClassNotFoundException`，导致所有 GT 多方块机器都被识别为单方块
   - 新代码：`Class.forName("gregtech.api.metatileentity.implementations.MTEMultiBlockBase")` — 正确路径
   - 影响：修复前所有多方块机器都走 `getGTSingleBlockName()` 分支，因此只能获取主机名（如"大型蒸汽洗矿机"），无法获取运行模式名（如"洗矿机"）

---

## 2.4.1-fix5 - 多方块模式名：修复接口 default 方法反射调用失败

> 作者：wztwzt | 更新时间：2026-08-06

**修改文件：**
- `client/event/KnifeNameCopyHandler.java`

**改动：**
1. **多方块模式名反射修复**（`getGTMultiBlockName()` + 新增 `findMethodInHierarchy()`）：
   - 旧逻辑：`obj.getClass().getMethod("getMachineModeKey")` — 只搜索类和父类，不搜索接口 default 方法，导致 `NoSuchMethodException`
   - 根因：`getMachineModeName()` 和 `getMachineModeKey()` 都是接口 `IControllerWithOptionalFeatures` 的 default 方法，Java 8 的 `Class.getMethod()` 无法找到接口 default 方法
   - 新逻辑：新增 `findMethodInHierarchy()` 方法，BFS 遍历整个继承层次（类→父类→接口→父接口），用 `getDeclaredMethod()` 在每一层查找
   - 查找顺序：先找 `getMachineModeKey()` → 翻译 key；找不到则找 `getMachineModeName()`（某些子类直接 override 返回已翻译名）
2. **移除旧 `getGTStringMethod()` 的多方块调用**：改用新的层次结构查找方法

---

## 2.4.1-fix3 - 石英切割刀：GT前缀修正 + 多方块模式名翻译 + GuiOpenEvent拦截重命名界面

> 作者：wztwzt | 更新时间：2026-08-06

**修改文件：**
- `client/event/KnifeNameCopyHandler.java`

**改动：**
1. **单方块前缀修正**（`getGTSingleBlockName()`）：
   - 修正前缀列表：`"基础|进阶|高级|精密|优化|改良|增强"` → `"基础|进阶|精英|史诗|终极"`
   - 正则：`cleaned.replaceAll("^(基础|进阶|精英|史诗|终极)", "")`
2. **重命名界面拦截方案重写**（`onGuiOpen()` 新增方法）：
   - 旧方案：`PlayerInteractEvent.setCanceled(true)` — 无法阻止 AE2 的 `ToolQuartzCuttingKnife.onItemUse()` 在服务端通过 `Platform.openGUI()` 打开 `GuiRenamer`
   - 新方案：新增 `@SubscribeEvent` 监听 `net.minecraftforge.client.event.GuiOpenEvent`（Forge 客户端事件）
   - 拦截逻辑：检测 `event.gui` 类名是否为 `appeng.client.gui.implementations.GuiRenamer` → 检查玩家是否潜行 + 持有石英切割刀 → `event.setCanceled(true)` 阻止 GUI 打开
   - 新增 import：`net.minecraft.client.Minecraft`（获取客户端玩家）
   - 移除旧逻辑：`onPlayerInteract()` 中的 `event.setCanceled(true)` 已删除
3. **Javadoc 更新**：
   - `getGTSingleBlockName()` 注释前缀列表同步修正

---

## 2.4.1-fix2 - 石英切割刀：多方块名称+单方块简化+取消重命名界面

> 作者：wztwzt | 更新时间：2026-08-06

**修改文件：**
- `client/event/KnifeNameCopyHandler.java`

**改动：**
1. **多方块名称修正**：格式改为"运行模式名-主机名"（如"简易洗矿池-大型蒸汽洗矿机"）
   - 通过 `getMachineModeName()` 获取运行模式名（翻译 `GT5U.` 开头的 key）
   - 通过 `gt.blockmachines.<mName>.name` 获取主机名
2. **单方块名称简化**：去掉前缀和罗马数字，仅保留配方类型名
   - 去掉前缀："基础""进阶""高级""精密""优化""改良""增强"
   - 去掉尾部罗马数字：I~XII
   - 去掉尾部阿拉伯数字
   - 如"基础冲压机床 III" → "冲压机床"
3. **取消重命名界面**：`event.setCanceled(true)` + `@SubscribeEvent(priority = EventPriority.HIGHEST)` 确保最高优先级取消

---

## 2.4.1-fix1 - 石英切割刀：GT名称本地化修复

> 作者：wztwzt | 更新时间：2026-08-06

**修改文件：**
- `client/event/KnifeNameCopyHandler.java`

**改动：**
- `getCustomName()` 返回未本地化 key → 改用 `mName` 构造 `gt.blockmachines.<mName>.name` → `StatCollector.translateToLocal()` 翻译
- 单方块/多方块区分：`MTEMultiBlockBase.isInstance(mte)`
- 剪贴板复制 + 聊天 `(copied)` 标识

---

## 2.4.1 - 石英切割刀：剪贴板 + 单方块简化 + GT 名称修复

> 作者：wztwzt | 更新时间：2026-08-06

**修改文件：**
- `client/event/KnifeNameCopyHandler.java`

**改动：**
1. **剪贴板复制**：Shift+右键后名称同时写入系统剪贴板，聊天提示末尾加 `(copied)`
2. **GT 名称修复**：
   - `getCustomName()` 对 GT 单方块返回未本地化的 key（如 `extra_start_gt.recipe.wiremill...`）
   - 改为通过 MTE 的 `mName` 字段构造本地化 key `gt.blockmachines.<mName>.name`，再用 `StatCollector.translateToLocal()` 翻译
   - fallback：`IInventory.getInventoryName()` → `blockLocalizedName`
3. **单方块/多方块区分**：通过 `MTEMultiBlockBase.isInstance(mte)` 判断
   - 单方块：仅返回简短中文名（如"线材轧机"）
   - 多方块：附加配方映射名和模式名（如"蒸汽制造商 [配方名 - 模式名]"）
4. **修复重复 import**：移除 `PlayerInteractEvent` 重复导入

---

## 2.4.0 - 石英切割刀名称复制

> 作者：wztwzt（GTNH 适配）| 更新时间：2026-08-06

**新增文件：**
- `client/event/KnifeNameCopyHandler.java` — Forge `PlayerInteractEvent` 事件监听器

**修改文件：**
- `ClientProxy.java` — 添加 `KnifeNameCopyHandler.register()` 注册

**功能：**
- 持有石英切割刀（赛特斯/下界），Shift + 右键方块/AE部件 → 名称写入刀的显示名 + 聊天提示
- 取消默认右键行为（不打开重命名界面）

**目标检测：**
- AE2 线缆部件：`TileCableBus.getPart(side)` → `ICustomNameObject.getCustomName()`
- AE2 方块：`AEBaseTile` → `ICustomNameObject.getCustomName()`
- GT 机器：`ICustomNameObject.getCustomName()` + 反射获取 `getRecipeMap().unlocalizedName` + `getMachineModeName()`
- 其他方块：`block.getLocalizedName()`

**刀检测：** `className.contains("QuartzCuttingKnife")`，覆盖 `ToolCertusQuartzCuttingKnife` 和 `ToolNetherQuartzCuttingKnife`

**Bug 修复：** 事件必须注册到 `MinecraftForge.EVENT_BUS`（Forge 事件），而非 `FMLCommonHandler.instance().bus()`（FML 事件）

---

## 2.3.0 - 多人模式修复 + 名字匹配

> 作者：wztwzt | 更新时间：2026-08-06

**核心问题：** 2.2.x 的 `lastUploadedProviderId` 是 `UploadPatternPacket.Handler` 的 static 字段，单人模式共享 JVM 可用，多人模式下客户端和服务端是不同 JVM，客户端读到的值始终为 0。

**新增文件：**
- `client/ClientState.java` — 客户端状态持有类，存储 `lastProviderName`（String）和 `lastProviderId`（long）

**修改文件：**
- `ProvidersListS2CPacket.java` — 客户端 Handler 重写自动上传策略：
  1. 策略1：只有一个有空槽的 Provider → 直接上传
  2. 策略2：`ClientState.lastProviderName` 匹配 → 找同名且有空槽的 Provider → 唯一匹配则上传
  3. 都不满足 → 打开选择 GUI
- `GuiProviderSelect.java` — `handleSelect()` 中用户手动选择后调用 `ClientState.set(name, id)` 记住名字和 ID
- `UploadPatternPacket.java` — 移除 `Handler.lastUploadedProviderId` static 字段（服务端不再维护状态）
- `RecallPatternPacket.java` — 撤回成功后调用 `ClientState.clear()` 清除客户端记录
- `GuiUploadButtonHandler.java` — 撤回按钮读取 `ClientState.lastProviderId`（原 `UploadPatternPacket.Handler.lastUploadedProviderId`）

---

## 2.2.1 - 撤回清除记录

> 作者：wztwzt | 更新时间：2026-08-06

**修改文件：**
- `RecallPatternPacket.java` — 撤回成功后设置 `UploadPatternPacket.Handler.lastUploadedProviderId = 0`

**目的：** 误上传到错误 Provider 后，撤回 → 清除记录 → 下次弹选择框重新选

---

## 2.2.0 - 智能自动上传

> 作者：wztwzt | 更新时间：2026-08-06

**修改文件：**
- `ProvidersListS2CPacket.java` — 客户端 Handler 新增策略2：检查 `lastUploadedProviderId` 是否在有效列表中，是则直接上传

**逻辑：** `validIds.size() == 1` → 直接上传；`validIds.contains(lastId)` → 直接上传；否则弹 GUI

---

## 2.1.0 - 自动上传 + 撤回按钮

> 作者：wztwzt | 更新时间：2026-08-06

**新增文件：**
- `network/RecallPatternPacket.java` — 撤回协议，服务端从 Provider 反向扫描移除最后一个编码样板，放回输出槽
- `network/ProvidersListS2CPacket.java` — 服务端→客户端 Provider 列表推送协议

**修改文件：**
- `client/event/GuiUploadButtonHandler.java` — 新增撤回按钮 `BUTTON_RECALL_ID=998`（`←`），编码按钮右侧
- `network/RequestProvidersListPacket.java` — 服务端扫描网格所有 `ICraftingProvider`，使用 `ICustomNameObject` 解析名称
- `network/ModNetwork.java` — 注册 `ProvidersListS2CPacket`（discriminator 1, CLIENT）和 `RecallPatternPacket`（discriminator 3, SERVER）

**撤回逻辑：**
1. 服务端检查输出槽是否为空（只能在空时撤回）
2. 获取 Provider 的 `IInventory`，从后往前扫描找到最后一个编码样板
3. 移除并放入输出槽

**Bug 修复：** MC 1.7.10 的 `Container.inventorySlots` 不支持 for-each（编译器报错），移除客户端对该字段的遍历

---

## 2.0.1 - 依赖对齐 + 兼容性修复

> 作者：wztwzt | 更新时间：2026-08-06

**修改文件：**
- `dependencies.gradle` — AE2 从 `rv3-beta-691` 升级到 `rv3-beta-977-GTNH`，ae2fc 从 `1.4.115` 升级到 `1.5.88-gtnh`
- `network/RequestProvidersListPacket.java` — `resolveTerminal()` 从 `(PartPatternTerm) term.getPatternTerminal()` 改为 `(IActionHost) term.getPatternTerminal()`（修复 `NoSuchMethodError`）
- `network/UploadPatternPacket.java` — 同上修复 `resolveTerminal()`

**移除文件/引用：**
- 移除所有 `GuiFluidPatternTerminal`、`GuiFluidPatternTerminalEx`、`ContainerFluidPatternTerminal`、`ContainerFluidPatternTerminalEx`、`FCContainerEncodeTerminal`、`IItemPatternTerminal` 引用（修复 `NoClassDefFoundError`）

**新增功能：**
- `isSupportedPattern()` 新增 `encodedUltimatePattern()` 检查（支持终极编码样板）
- `resolveProviderName()` 优先检查 `ICustomNameObject`（GregTech 适配器兼容）

---

## 2.0.0 - 网络协议重构

> 作者：wztwzt | 更新时间：2026-08-06

**新增文件：**
- `network/ProvidersListS2CPacket.java` — 服务端扫描网格 Provider，发送 id/name/emptySlots 列表给客户端
- `client/gui/GuiProviderSelect.java` — 带搜索/翻页/映射功能的 Provider 选择 GUI
- `util/RecipeNameUtil.java` — 配方名到 Provider 名的映射工具

**修改文件：**
- `network/ModNetwork.java` — 注册 `ProvidersListS2CPacket`（discriminator 1）

**移除：** 所有 debug `System.out.println` 输出

---

## 1.2.4 - 兼容性修复

> 作者：wztwzt | 更新时间：2026-08-06

- 修复与 GTNH 2.9.0 的兼容性问题

---

## 1.2.0 - 初始版本

> 作者：wztwzt | 更新时间：2026-08-06

- 基础 AE2 样板上传功能
- 支持标准编码样板和 ae2fc 流体编码样板

---

## 附：F 功能规划记录（样板 + 接口双页面二合一终端）

> 状态：🕐 规划中 | 作者：wztwzt | 记录时间：2026-08-15

### 功能构想

将**样板编码**与**接口（Interface）管理**合并到同一个终端 GUI，通过页面切换（"样板页" / "接口页"）在一个窗口内完成两类操作，避免玩家在样板终端与接口终端之间反复切换。

### 历史决策

- **3.0.0 调研结论**：AE2 rv3-beta-977-GTNH 已原生实现接口终端（PartInterfaceTerminal / WirelessInterfaceTerminalGuiObject），ae2fc 1.5.88 自带 ItemWirelessInterfaceTerminal 可直接打开原生接口终端——该能力已被原生覆盖。当时放弃约 6000 行完整移植，改为 NEI 配方界面 AE 角标等增量增强。
- **本记录目的**：内容单独保留，作为后续重新发布 F 功能的任务起点。重新开发前需先与使用者对齐页面布局、"写样板 → 自动填机器名"联动、与原生接口终端的差异定位等需求。

### 重新开发时需确认的点

1. 双页面切换的交互方式（Tab / 侧边栏 / 按钮）
2. 样板页与接口页是否需要同步显示同一网络的数据
3. 与 AE2 977 原生接口终端的功能差异（避免重复造轮子）
4. 无线版（复用无线终端）是否纳入

---

## 附：开发调研记录（2026-08-16）

> 作者：wztwzt | 记录时间：2026-08-16

本节记录后续功能（智能倍增、F 模块）的前置调研结论，供后续会话直接接手。

### 1. 智能倍增（Smart Doubling）调研与实现计划

> 状态：✅ **已实现（3.2.0，2026-08-16）**，下文为开发前的调研与计划存档。

#### 需求

ME 接口的样板在 GT 机器上每次只推 1 轮材料，材料补料慢、不便于自动化。目标：让接口**一次性推送 N 轮**材料，机器连做 N 次（N 可配置，默认上限 64）。

#### 调研结论

- AE2 rv3-beta-977-GTNH 与 ae2fc **均没有**"扩展样板供应器（Extended Pattern Provider）"方块；rv3 的样板供应角色 = **ME 接口（`DualityInterface`，1896 行）** + ae2fc 流体接口
- GTNH 已内置 `PatternMultiplierHelper` + `doublePatterns`/`PatternOptimization`（位运算直接改样板 NBT，把 1 轮材料的样板"加倍"）——方向相反，用户**明确不要**这种改样板方案
- 合成执行流（`CraftingCPUCluster.executeCrafting`，每 tick 调用）：
  1. 对每个样板任务（`TaskProgress`，`value` = 剩余轮数）从 CPU 私有 `MECraftingInventory` 提取 **1 轮**构建 `MEInventoryCrafting`（槽位无上限——`setInventorySlotContents` 直接存 `IAEStack`，已验证可放 N× 材料）
  2. 经 `CraftingGridCache.getMediums(details)` 找所有非忙 `ICraftingMedium`
  3. 调 `pushPattern(details, table)`；成功 → `value--`，产出累加进 `waitingFor`（`IItemList`）；非阻塞模式下同 tick 继续循环
- **关键结论：多轮推送必须由 CPU 协同**——剩余轮数与预留材料都归 CPU 私有；供应器自己从网络存储自取会**超产**。且 `pushPattern` 返回 boolean，无法告知 CPU 实际消耗了几轮
- `DualityInterface.pushPattern` 把表推到相邻机器（`InventoryAdaptor.addStack`，放不下的部分缓冲进发送列表，次 tick 再推）

#### 用户决策

1. 载体 = **现有 ME 接口加复选框**（不新增方块）
2. F 模块**维持搁置**，先做智能倍增
3. 默认合并上限 **64 轮**

#### 实现计划（版本 3.2.0）

| 文件 | 内容 |
|---|---|
| `api/ISmartDoublingMedium.java`（新） | 接口：`boolean supportsSmartDoubling()` / `int getMaxMultiplier()` |
| `mixin/ae/MixinDualityInterface.java`（新） | implements 上述接口；`writeToNBT`/`readFromNBT` 注入持久化布尔 `smartDoubling`（ConfigManager 按 `Settings` 枚举建字段，**不能加新枚举**，必须走 data 复合标签）；`getMaxMultiplier`：阻塞模式或机器是 GT `ICraftingMachine.acceptsPlans()` 时返回 1 |
| `mixin/ae/MixinCraftingCPUCluster.java` | `@Overwrite executeCrafting`（逐行移植约 250 行）：建表处按 N× 提取材料；成功分支 `value -= effectiveN`、`waitingFor` 累加 N× 产出、能耗 N×sum；`N = min(剩余轮数, 机器容量估计, 配置上限 64, 防溢出)`，`effectiveN = min(各输入槽 提取量/单轮量)` |
| `mixin/ae/MixinGuiInterface.java`（新） | 复刻 `patternOptimization` 的 `GuiToggleButton` 复选框（smartDoubling 按钮） |
| `mixin/ae/MixinContainerInterface.java`（新） | 新增 `@GuiSync(n)` 布尔字段（`standardDetectAndSendChanges` 反射同步，mixin 加字段可行） |
| `network/SmartDoublingTogglePacket.java`（新） | C2S，归队 `ServerThreadUtil.addScheduledTask`（风险 #5 合规） |
| `Config.java` | `smartDoublingMaxRounds = 64` |
| `lang/zh_CN.lang` + `lang/en_US.lang` | `gui.ae2_qof.smart_doubling` 等 |
| `mixins.ae2_qof.json` | 注册新 mixin |

#### 风险（写代码时对照风险表）

- `@Overwrite executeCrafting` 是关键路径，必须全量回归原版合成行为
- GT `ICraftingMachine.acceptsPlans()` 机器与阻塞模式必须 N=1（否则机器可能吞掉多轮材料或行为异常）
- 流体量按 N× 放大，注意 long 溢出（`waitingFor` 累加 + 消耗扣减）

### 2. F 模块（样板 + 接口双页面二合一终端）调研更新

- 复核确认：AE2 977 原生已有**完整接口终端**（`GuiInterfaceTerminal` 1958 行自定义动态槽 GUI、`ContainerInterfaceTerminal`、`PartInterfaceTerminal`、无线版 `ItemWirelessInterfaceTerminal`/`WirelessInterfaceTerminalGuiObject`），以及 `PartPatternTerminal`/`PartPatternTerminalEx`/`GuiPatternTerm`/`GuiPatternTermEx` 样板终端
- 结论：**维持搁置**（原生已覆盖接口管理；F 的增量价值仅剩"单窗口双页 + 写样板自动填机器名"联动）。重开条件与 4 个确认点见上文「F 功能规划记录」
- 若后续重开，推荐直接扩展 AE2 原生 `GuiInterfaceTerminal`（注入其类添加页面切换 + 嵌入样板编码区），而非 6000 行移植

### 3. 流体显示 bug（3.1.2 修复）备忘

- 根因、识别方式修正、回归点见上文 3.1.2 条目；风险表 #19

---

## 附：后续工作入口（checklist）

> 供下一次会话直接接手，按序执行。

1. **智能倍增（3.2.0）**：✅ **已完成并发布**（`@Overwrite executeCrafting` 逐行移植 + 接口复选框 + 配置上限）。回归要点见风险表 #20/#21 与 3.2.0 条目
2. **F 模块**：维持搁置；若重开，先与使用者对齐上文 4 个确认点
3. **统一配置 + 热加载（3.3.0）**：✅ **已完成并发布**（`config/ae2_qof/settings.json` + `/ae2qof` OP 命令 + 旧 cfg 迁移）。改动面见 3.3.0 条目与风险表 #22
4. **mixin 冲突修复（3.3.1）**：✅ **已完成并发布**（`@Overwrite executeCrafting` → `@Inject(HEAD)+cancel` + 智能倍增任务预扫描）。见 3.3.1 条目与风险表 #23
5. **GTNotLeisure 兼容（3.3.2）**：✅ **已完成并发布**（`@GuiSync(19)`→`@GuiSync(30)` 修复同步 id 冲突崩溃 + `MixinGuiSuperInterface` 超级接口 GUI 复选框；PH 样板合成器按 `acceptsPlans` 单轮处理）。见 3.3.2 条目与风险表 #24
