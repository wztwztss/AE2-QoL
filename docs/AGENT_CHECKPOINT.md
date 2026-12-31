## 2026-12-30 fix45 NEI 用途提示

基线 `b898ccf`。2.9.3 原隔离单人存档中 U 无反应，NEI 配置 G 可以访问真实元件明细。fix45 读取当前绑定，使用同一原元件确认提示与实际操作均为 G，物品 550、水 1000 mB；Windows 283 项回归通过。原存档还验证 fix44 二合一方块终端取放即时刷新，以及库存统计终端 MTE 32107 开窗和页签。2.9.3 附加模组环境的 GT 磨粉场景仍报告 `NO_TARGET`，官方 2.9.0 的实际 GT 倍增结果单独保留。

## 2026-12-30 fix44 智能倍增可选依赖

基线 `4d375a9`。官方 GTNH 2.9.0 独立服务器复现普通 GT 开启倍增后因缺少 PH 接口暂停 CPU。fix44 将可选接口检测和调用移出通用 CPU；专用服实测首次推送 3 个铁锭并产出 3 个铁粉，输入清空。原隔离专用服重进探针 123/123，真实账号联机验证无线双接收器 GUI、异主频道选取和删除权限、AE2 1095 二合一方块终端开窗。Windows 279 项回归通过，含 6 项文件锁。见 `docs/SMART_BATCH_OPTIONAL_PH_FIX44.md`。PH 真机器产出、多真实账号同时在线和未覆盖的功能脚本继续单独验证。

## 2026-12-29 fix43 合并终端运行时适配

Codex / GPT-6。基线 `1e2a5d0`。指定 GTNH 2.9.3 隔离客户端重现 AE2 1104 `GuiInterfaceTerminal.updateLayout` 类型转换崩溃，随后 NEI 容器管理器空指针。fix43 限定包装 AE2 布局对原版容器的三个面板查询路径，保留实际容器和协议。原测试存档重新开窗，稳定 100 tick，实际接口样板取出并放回。Windows 270 项回归通过。剩余重要用例为真实 GT/PH 批处理和多人功能矩阵，GT 磨粉机当前用例报告 `NO_TARGET`。

## 2026-12-29 fix42 实体 AE 重载修复

Codex / GPT-6。基线 `ad1c2d8`。fix41 专用服的延迟更新阳性对照确认根因；fix42 在 GTNH 2.9.3 指定隔离实例真实恢复相邻实体边，清频不破坏物理连接；维度卸载再加载也已实测。Windows 回归 270/270。接下来修复 AE2 1104 才存在的二合一终端强制容器转换崩溃，复现日志 `client-fix42.log` 19:28:27–29。

## 2026-12-29 fix41 Windows 实机接力

Codex / GPT-6。在 clean 独立分支上快进到 fix40 `6c38bbf`，使用指定隔离客户端（其实际为 GTNH 2.9.3）及官方 GTNH 2.9.0 独立服务器复核。fix40 双接收方独立断链通过，保存重进、无限元件守恒与归档恢复已测。修复自适应仓负频率停用及旧网络成员残留，正频率 13 EU、负频率 7 EU 扣账和解绑均有专用服日志。270 项 Windows 回归全过。下一项为复测并修复重进存档后相邻收发器物理边缺失，延迟调用 AE 节点更新的阳性对照已恢复该边。没有部署正式实例、合并 master 或创建 Release。

## 2026-12-29 fix40 无线断链实机问题

fix39 在独立测试存档实机22项（21通过1失败）；直接将接收器频率置空，100tick后仍连接。改频、模式变化及暂停即时清理确切无线边，复数接收器独立跟踪、空频率tick执行清理。云端真实AE2接口+模拟世界53条无线测试及2条新旧对照通过；完整Gradle构建成功，7组真实Minecraft依赖常规回归259项全部通过，6项Windows锁文件专用待复跑；mcmod.info改用自动版本。Windows离线，待本地接续实机验证，不修改原游戏或master。详见 docs/WIRELESS_LIVE_FIX40.md。

## 2026-12-29 fix39 批量编码、定位与快捷合成

独立分支 dot/gtnh-2.9.0-compat-20261229，基于 a21662e。成功编码才转移样板，空白逐张转换、满包保留，防止旧请求与非法定位；快捷合成重查主线程状态；主机/仓身份与绑定校验。新增 17 项，累计 245 项回归通过；实际 GTNH 运行未验证，正式 fix30 和存档未修改。详见 docs/TERMINAL_HOST_FIX39.md。保持原用户授权：仅同步独立 GitHub 分支、不合并 master、不发布；待测试真实 GUI、跨维度定位、GT 成型与激光仓。

## 2026-12-29 fix38 终端物品及数据包

独立分支 dot/gtnh-2.9.0-compat-20261229，基线 92d30e1；新增 InventoryTransfer、PatternSlotTransfer，修复取物余量、真实样板转移、供应者冲突及损坏包/失效容器。38 项新增和 190 项既有回归通过，总 228；未部署；继续按用户要求同步同一 GitHub 分支，master 未改动。详见 docs/TERMINAL_FIX38.md。

## 2026-12-29 fix37 能量网络和机器索引

独立分支 dot/gtnh-2.9.0-compat-20261229，基线 2a32e7d。能源 17、机器索引 26 项新增断言，旧回归 147 项均通过，累计 190。正式版本和存档不变。用户授权同步此修复分支至原 GitHub 仓库，不合并 master、不部署。详见 docs/ADAPTIVE_MACHINDEX_FIX37.md；下一步优先实机验证、镜像供电计费设计及多方块宿主索引。

## 2026-12-29 fix36 智能通配符

分支 dot/gtnh-2.9.0-compat-20261229。基线 75e6867；复现多个规则输入被第一条覆盖、输出规则和数量忽略、固定副产物 513 截断、Rule.copy 丢 excludes。修复逐行矿词、输出、NBT 和缓存；构建成功，28 项通配符和 119 项既有回归总计 147 通过。正式 GTNH 不变，未部署。详见 docs/SMART_WILDCARD_FIX36.md。后续优先实际 GT/AE2 集成与名称模式、能量网络、机器索引。

## 2026-12-29 fix35 本地无线 AE

独立分支 dot/gtnh-2.9.0-compat-20261229；本轮修复无线频道生命周期、精确绑定移除、暂停重连、GUI 高亮及活跃异主发送器覆盖。构建通过，累计 119 项回归断言通过。正式 GTNH mods 和存档未修改，未推送，真实游戏验证仍待用户授权。下一阶段建议审计智能通配符、能量网络、机器索引；无线实机重点见 docs/WIRELESS_FIX35.md。

## 2026-12-29 fix34：批量安全与兼容
已核实 TenkeiTech 1.1.7 六参数签名，适配新旧桥；修复倍增乘法、硬上限、实际接收/退款/任务记账边界；最终 36+50=86 项独立回归通过，构建成功，主分支/实机未动。下一轮可审无线网络、样板生成及网络包鉴权。真实游戏中的 PH chance、TenkeiTech 催化剂、跨 Mod wrapper 与异常后的中间状态待独立存档验证。详见 docs/SMART_BATCH_FIX34.md。

## 2026-12-29 fix33：无限存储并发修复
三个 handler 改为原子 extract 返回值；ItemStackKey 缓存修正发布顺序；50 项合成测试通过，未部署。下一项审查智能倍增，包括 TenkeiTech 1.1.7 的 WrapOperation 六参数桥接、PH 预提取与记账溢出。

## 2026-12-29：fix32 无限存储安全修复
用户批准第二轮：归档恢复丢失、旧整型 NBT 清零、浅快照、saveToDisk 假成功。已实现并成功构建；43 项合成数据断言全部通过，真实 Windows 文件锁时原文件 SHA256 不变。工具 tools/infinity-cell-audit/run.ps1 与说明 docs/INFINITY_STORAGE_FIX32.md。保留 master、正式 fix30 JAR 与存档，未部署。下一轮：Handler 原子抽取、ItemStackKey 缓存发布、智能倍增新版 PH 契约；先取证，勿未经确认改源码。Apeiron 直接 shadow 字段绕过记录锁的跨模组并发问题仍待验证。

## 2026-12-29：fix31 本地兼容修复（独立分支）
Dot 已按用户确认的首轮方案：从 master 7338f07 建立 dot/gtnh-2.9.0-compat-20261229；修复 PH 镜像创造页条目、同步 OTH 已有二进制热补丁、20 项实机依赖校验、Java 17 离线 build 成功（跳过缺缓存的 Checkstyle 与 Spotless，test NO-SOURCE）。详见 docs/GTNH_2.9.0_COMPAT_FIX31.md。未推送、未部署、未触碰正式存档。下一步须获准部署，创建独立测试存档并验证。

# AGENT_CHECKPOINT 跨智能体接力状态文档

**放置位置**：`docs/AGENT_CHECKPOINT.md`（原模板要求放根目录，应项目方归类要求改放 `docs/`；**根目录不存在副本**——2026-09-25 核实，以 `docs/` 下这一份为唯一来源）
**适用范围**：DeepSeek Harness（DSH）/ OpenCode / Codex / ShunCode 等所有 AI 编程智能体
**强制铁则**：任何智能体启动工作，第一步必须读取本文档；任务中断、切换智能体、阶段性完成时，必须记录自身使用的工具平台与底层模型，并更新全部进度信息。
**更高的第一优先**：先加载 skill **`ae2qol-workflow`**（`.dsh/skills/ae2qol-workflow/SKILL.md`）——它规定了本项目的工作流程（先确认问题到 99% → 口令 → 只读源码取证 → 口令 → 才可改文件），并汇总了构建/部署/文档义务与已踩坑位。本文档负责**状态与进度**，该 skill 负责**流程与纪律**。

---

## 本轮：2026-11-14 · 4.5.0-fix30（自适应电网 UI 偏移 + 9.2E 显示上限）

|项目|内容|
|---|---|
|工具平台 / 模型|Doubao（本地桌面 Agent）· 当前会话|
|任务（用户原话）|「自适应电网的ui，偏移了，放能源仓的那个页面，偏移靠下了，而且能源总量被限制到9.2E不显示了，应该改成无上限」＋「确认方案，开始修改」|
|范围|五个 PagedWidget 子页显式定位/定尺；设置页压缩回 180px；监控页总量/预测与四个仓 GUI 改精确 BigInteger 串；两处补电改 BigInteger 域 min；版本与文档同步|
|核心修复|`AdaptiveNetTerminal` 页面 `.pos(0,0).size(CONTENT_W,PAGE_H)`；设置页混插提示 `40→28`、`childPadding(4→1)`；`gridEUSync` 从 `LongSyncValue("wGE")` 改为 `StringSyncValue("wGX")`（服务端 `getGridEUBigInteger`）；四个仓 GUI 的 Grid 行改 `StringSyncValue` + `formatEUExact`；`AdaptiveNetHatch`/`AdaptiveNetLaserHatch` 用 `gridBig.min(BigInteger.valueOf(headroom)).longValue()` 补电；`formatKMG(BigInteger)` 超 E 档改科学计数|
|刻意不动|GT 全局电网账户/BigInteger 存储；四仓槽位/白名单/主机反查；WAILA 既有精确显示；`getGridEULong` 保留给旧兼容路径但不作为本轮显示/补电数据源；不扩面板高度、不改为滚动、不删任何功能|
|产物|主 jar `build/libs/AE2-QoL-4.5.0-fix30.jar`（`2,067,898 B`，SHA256 `9B1DCC5078DAF1F0EE9CE787119EEE613E3093611658A73A7C4E69408B3ACD56`）；dev `2,062,099 B`，SHA256 `AAA8F4AC4BBBB5FADC9ECA42DCD1BE26ADDC367FEC0EB40ABCC37DA20EFEA5FA`；sources `1,557,344 B`，SHA256 `426D0FF796949DD428BE49890E60B96DBBEAFDE858769308642C976FC553931C`；交付副本 `D:\下载\需更新模组\AE2-QoL-4.5.0-fix30.jar`，未替换游戏内 mods|
|验证|`compileJava --offline`、`spotlessApply --offline`、完整 `build --offline` 均通过；主 jar `mcmod.info` 版本双条 `4.5.0-fix30`；`jar tf` 含五个自适应类与 helper；交付副本 `2067898 B`、SHA256 `9B1DCC5078DAF1F0EE9CE787119EEE613E3093611658A73A7C4E69408B3ACD56` 与本地主 jar 一致|
|发布|已推送 GitHub `master` 至 `1b5b575`（提交 `fix(adaptive): 修正电网终端页面偏移与 9.2E 显示上限（4.5.0-fix30）`）；未创建 tag/release；release 资产策略仍为主 jar / `-dev.jar` / `-sources.jar`|
|待实测|设置/状态页首行不再下移、设置页内容完整；监控页余额超 9.22E 仍显示真实值且预测不再 `∞`；四仓 Grid 行超 9.22E 显示精确值；两补电仓超限电网下正常补电|

---

## 本轮：2026-11-14 · 4.5.0-fix29（删除两个死入口 + 无线/Wild/命令/蒸汽自检修复）

|项目|内容|
|---|---|
|工具平台 / 模型|Doubao（本地桌面 Agent）· 当前会话|
|任务（用户原话）|「这俩都删除吧」＋「构建并发布 release」；承接只读审计后确认的其余问题|
|范围|删除 APG 102 虚拟仓储/详情死入口；删除复合通配样板 GUI 141 死入口；修无线分配器 GUI ID、Wild「改」重开、`machindex export` 帮助/补全、GTNL 蒸汽自检；同步文档并发布|
|核心修复|`BlockWirelessDistributor.GUI_ID` 130→142；`MessageReopenWildGui` 改开 `WildportIds.GUI_WILDCARD_PATTERN`（140）并传 `inventory.currentItem`；`CommandAe2QoL` machindex usage/补全加 `export`；`SteamElevatorTuning.TARGET_CLASSES` 加 `SteamEntityCrusherModule`（6 个）|
|删除面|APG：`GuiPatternStorage`/`GuiPatternDetail`/`ContainerPatternStorage`/`ApgStubs`/`PatternStorage`/`PacketStorageAction` + 死代理/死物品注册 + 102 分支；复合：`ItemCompositeWildcardPattern`/`CompositeWildcardPatternWindow`/`CompositeWildcardPatternState`/`CompositeWildcardPatternGenerator`/`CompositeWildcardRecipe`/`MessageUpdateCompositeWildcardConfig` + 141 ID/handler/网络注册/`ModItems` 字段；`WildcardPatternGenerator` 复合分支全部剥离|
|刻意不动|普通通配 130/140、`WildcardPatternWindow`、普通 state/config/entry/generator/details 保留；APG 101、`GuiPatternGen`、`RecipeCacheStorage`/`RecipeCacheService` 保留；线程引擎维持停用；旧库存终端 32101 不再列为当前失效|
|产物|主 jar `2,068,869 B`，SHA256 `481C18A691DB114A36A4E8D1A544C76491C2E8D73EC3C8B1F39D92A37ADB3891`；dev `2,063,044 B`；sources `1,557,214 B`；交付副本 `D:\下载\需更新模组\AE2-QoL-4.5.0-fix29.jar`，未替换游戏内 mods|
|验证|`compileJava --offline`、`spotlessApply --offline`、完整 `build --offline` 均通过；`jar tf` 复核删除类不在主 jar，普通通配类仍在|
|发布|已推送 master `3ef98c2`、tag `v4.5.0-fix29`；release `https://github.com/wztwztss/AE2-QoL/releases/tag/v4.5.0-fix29`，资产为主 jar / `-dev.jar` / `-sources.jar`；release 主 jar `2,068,869 B`、SHA256 `087FA09E993D1C23793FA49CED2B9B0F27138203B8C19AA60B704521D53E6B11`（与本地同大小，内容核验一致）|
|待实测|无线分配器右键打开列表界面；Wild「改」确认后回到 140 且槽位正确；`/ae2qof machindex export` 帮助/Tab；GTNL 蒸汽自检 6/6（屠宰场 Mixin 实际注入）；APG 101 与普通通配 130/140 回归|

---

## 本轮：2026-11-14 · 4.5.0-fix28（配置读写/同步/GUI/命令审查项逐项修复）

|项目|内容|
|---|---|
|工具平台 / 模型|Doubao（本地桌面 Agent）· 当前会话|
|任务（用户原话）|「逐项修复，修完发GitHub和release」|
|范围|fix27 后只读审查的 P1/P2/P3 共 10 项：单机非 NEI 字段静默丢弃、全量重写覆盖手动修改、写失败当成功、`load_error` 不清空、解析失败部分应用、非原子写、GUI 不显示错误/1 秒节流、多人 `/status` 口径、overlay 协议半废弃、编码/未知键/成功提示颜色/注释|
|核心修复|`Config` 新增读-改-写 + 临时文件原子替换、`lastWriteError`、GBK/ANSI 回退；`reload` 全量解析成功后才提交；`applySetting`/`setNeiOverlayEnabled`/`applyAll` 返回布尔且写成功才改内存；`GuiConfigScreen` 单机直接本地写入、远程等 `ConfigSetResultPacket` 回执、打开时强制 `reload` 并显示 `load_error`；`ConfigSetPacket` 拒绝 overlay C2S 并回执；`/apu-overlay status` 输出本地值/路径/错误|
|刻意不动|不重构配置系统以外逻辑；`ConfigUpdatePacket.overlay` 保留为旧客户端字节兼容字段（`@Deprecated`，客户端仍忽略）；不把 NEI 开关改成服务端全局设置|
|产物|`build/libs/AE2-QoL-4.5.0-fix28.jar`（2,163,647 B，SHA256 `A9606897E128654999AC391D568E0557EA79E6ECD0CDE1E980F7A6C5AEC520EE`）；按用户要求复制到 `D:\下载\需更新模组`，**不替换游戏内 mods**|
|发布|tag `v4.5.0-fix28` 已推送；GitHub Actions `Release tagged build` 已创建 release `https://github.com/wztwztss/AE2-QoL/releases/tag/v4.5.0-fix28`，资产仅主 jar、`-dev.jar`、`-sources.jar` 三个|
|待实测|单人未开作弊改 io/倍增/推送上限并重启；运行中手动改其它键后点应用不被覆盖；写保护/占用文件时 GUI 显示失败；远程 OP/非 OP/无效值回执；GBK 保存的 `settings.json`；`/ae2qof status` 与 `/apu-overlay status` 多人口径|

---

## 本轮：2026-11-13 · 4.5.0-fix27（GitHub issue #2：单人配置页 NEI 开关不生效）

|项目|内容|
|---|---|
|工具平台 / 模型|Doubao（本地桌面 Agent）· 当前会话|
|任务（用户原话）|「然后又有新的issue，https://github.com/wztwztss/AE2-QoL/issues/2，找到原因修，修复完发release，然后给他回复」|
|Issue|GitHub issue #2（`skyjack2033`，2026-11-13）：单人游戏内修改 NEI overlay 不生效；退出游戏改 `config/ae2_qof` 也不生效|
|根因|`nei_overlay_enabled` 是纯客户端开关，但配置页把它与 io/倍增字段一起发 `ConfigSetPacket`；服务端要求 OP 等级 2，单人未开作弊时包被静默丢弃，页面仍显示“已应用”。另外配置页打开时未主动 `ensureFresh()`，Gson 也不容忍 UTF-8 BOM，手动改文件可能被解析失败并保留旧值|
|修复|`GuiConfigScreen` 的 NEI 开关改为直接 `OverlayConfig.setEnabled` 写本地 `settings.json`（不经过 OP）；打开页面先 `Config.ensureFresh()`；`Config.reload` 剥离 BOM、记录 `lastReloadError`；`/ae2qof status` 输出实际配置文件路径与解析错误；合并终端 OV 按钮即时刷新标签|
|刻意不动|其它 io/倍增字段仍由服务端 OP 校验；不改变服务端配置同步协议；不把 NEI 开关改成服务端全局设置|
|产物|`build/libs/AE2-QoL-4.5.0-fix27.jar`（构建通过后核对）；按用户要求不替换游戏内 mods，复制到 `D:\下载\需更新模组`|
|发布|tag `v4.5.0-fix27`；GitHub Actions `Release tagged build` run 33 成功；release 资产仅 `AE2-QoL-4.5.0-fix27.jar`、`-dev.jar`、`-sources.jar` 三个；issue #2 已由 `wztwztss` 回复|
|待实测|单人未开作弊：配置页切换 NEI 开关立即生效并持久化；外部编辑 `settings.json`（含 UTF-8 BOM）后打开配置页/NEI 页面生效；`/ae2qof status` 显示正确路径与值|

---

## 本轮：2026-11-13 · 4.5.0-fix26（候选 1 无线分配器迁移 + 候选 5 混合自动上传）

|项目|内容|
|---|---|
|工具平台 / 模型|Doubao（本地桌面 Agent）· 当前会话|
|任务（用户原话）|「把1迁移了吧，然后听你的做混合版，然后默认关闭」|
|候选 1|迁移 AE2Things 1.3.0 `BlockWirelessDistributor/TileWirelessDistributor/GuiWirelessDistributor` 的“ME 无线网络分配器（GT ME 仓室）”，按本仓结构重写：方块 + Tile + 容器 + 简化自绘 GUI + 3 个网络包；GUI id 130；只接受 GT `BaseMetaTileEntity`；1x1/3x3 区块、40 条、颜色/owner 校验；扫描/绑定显式触发，不在 tick 自动全连|
|候选 1 关键修复|`onChunkUnload/invalidate` 销毁运行时连接前，把坐标转入 `pendingCoords`；`WORLD_NBT_WRITE` 同时写 active + pending 坐标并去重。否则先销毁后写 NBT 会写出空 `connections`，重载永久丢连接|
|候选 5|混合自动上传，**默认关闭**（`settings.json` 的 `nei_auto_upload_enabled=false`）：NEI「+」填配方后服务端立即编码，客户端等输出槽同步 2 tick 后复用现有上传管线；唯一候选/remembered 直接放置，多候选打开 `GuiProviderSelect`；保留 `INJECT` 权限、稳定位置、失败回执、持久映射；`UploadPatternPacket` 增加 item/damage/NBT 重复样板拦截与回执|
|刻意不动|上游 `ContainerWirelessDualInterfaceTerminal.tryPlacePattern` 的槽位写入路径（会绕过本仓权限/位置/回执）；现有上传策略 1/2/3；TenkeiTech/智能倍增等既有逻辑|
|产物|`build/libs/AE2-QoL-4.5.0-fix26.jar`（构建通过后核对）；按用户要求复制到 `D:\下载\需更新模组`，**不部署游戏**|
|待实测|分配器右键/Shift 右键、GUI 列表/绑定/解绑、颜色/半径、区块卸载重载恢复、GT 仓 owner 校验、Tier2 扫描性能/40 上限；自动上传开关开/关、单候选、多候选、重复样板|
|已知限制|分配器 GUI 为简化自绘列表，不是上游 `Component/WirelessConnectorRepo` 的逐项复刻；方块为单类型 + Tile 颜色字段，不是上游 17 个 metadata 子物品。若后续要求完全对齐上游交互，需要再补搜索语法/行内按钮/颜色子物品|

---

## 本轮插曲：2026-11-13 · 4.5.0-fix20（GitHub issue #1：ME 任务检测器邻居更新崩溃）

|项目|内容|
|---|---|
|工具平台 / 模型|Doubao（本地桌面 Agent）· 当前会话|
|任务（用户原话）|「按A修完，并推送GitHub然后 https://github.com/wztwztss/AE2-QoL/issues/1 并且给这个人回复」|
|Issue|GitHub issue #1（`skyjack2033`，2026-11-07）：stable 290 / `sciencenotleisure-dev-290`，日志 <https://mclo.gs/dvtUSSP>；标题「似乎与snl有异常？」|
|根因（行号级证据）|`BlockQuestDetector.java:21` `extends BlockIOPort`；`:29` `setTileEntity(TileQuestDetector.class)`；`TileQuestDetector.java:39` `extends AENetworkTile`，非 `TileIOPort`。AE2 `BlockIOPort.func_149695_a`（`onNeighborBlockChange`）为 `public final`，字节码 `getTileEntity(...)` → `checkcast TileIOPort` → `updateRedstoneState()`；任何邻居更新落在任务检测器上即 `ClassCastException`。final 方法子类无法覆写，此前 `onBlockActivated` 修复覆盖不到。|
|修复|新增 `mixin/ae/MixinBlockIOPortNeighborGuard.java`：`@Mixin(BlockIOPort.class, remap=false)`，`@Inject(method="func_149695_a", HEAD, cancellable)`；`world.getTileEntity(...)` 不是 `TileIOPort` 时 `ci.cancel()`。两份 `mixins.ae2_qof.json` 同步新增 `ae.MixinBlockIOPortNeighborGuard`。|
|刻意不动|`BlockQuestDetector` 继承关系、`RenderBlockQuestDetector`、方块 ID、存档格式；普通 IO 端口/`TileExIOPort` 的红石行为。|
|产物|`build/libs/AE2-QoL-4.5.0-fix20.jar`；按用户要求复制到 `D:\下载\需更新模组`，**不部署游戏**。|
|待实测|任务检测器旁放置/破坏方块、相邻放第二个检测器不崩；普通 IO 端口红石/传输不变；启动 `mixin.log` 确认本 mixin 已应用。|
|已知限制|若 AE2 改动 `func_149695_a` 名称/签名，`required:false` 配置下注入会静默失效，崩溃回归；升级 AE2 时必须 `javap` 复核。|

---

## 本轮：2026-11-13 · 4.5.0-fix19（TenkeiTech 自带模板输入总线接入智能倍增）

|项目|内容|
|---|---|
|工具平台 / 模型|DeepSeek Harness（DSH Web GUI）· DeepSeek-V4.1-Flash|
|任务（用户原话）|「这个模组的样板舱室对我们的智能倍增没有任何效果，发配物品貌似是一份一份发，不是一次性全发，按照项目的要求是skill，进入第一步确定根因」→ 纠正「我说的不是超级样板总成，是其他的样板，那些自带样板的，自带模板的线材轧机的流体固化器的，以及卷板机的」→ 拍板「B１，默认自动倍增，关闭恢复它本身的机制」|
|目标机器|TenkeiTech 1.1.2 三台自带模板输入总线：`MTEHatchAutoTemplateInputME`（固定模板-挤压/流体固化，基类）、`MTEHatchWiremillTemplateInputME`（线缆机）、`MTEHatchBenderTemplateInputME`（卷板机）；三台同源、后两者为 1.3KB final 子类|
|根因（行号级证据）|① `MixinCraftingCPUCluster.java:488-505` 要求 `ISmartDoublingMedium && isSmartDoublingEnabled()`，否则 `return 1`；`MixinMTEHatchInputBus.java:39-41` 还要求 `ICraftingProvider`（三台满足，1.1.2 字节码已核）。三台 GUI `MTEAutoTemplateInputGui` 继承 `MTEHatchBaseGui → MTEMachineWithFluidScreenBaseGui → MTETieredMachineBlockBaseGui`，**未覆写** `createBottomLeftCornerFlow`（1.1.2 javap 仅见 `getBasePanelWidth/Height`、`doesAddGregTechLogo`、`createContentSection`），而现有开关只挂 GT 样板输入仓/GTNL 超级样板总成/PH 双口仓/AE2 接口 ⇒ flag 恒 false ⇒ `effectiveN=1`。② `MixinCraftingCPUCluster.java:516 HEAD(cancellable)`、`:530 ci.cancel()` 让 vanilla `executeCrafting` 方法体不执行，TenkeiTech 的多轮发配正是该方法体内的 `@Redirect`（`CraftingCPUClusterMixin:302-317`，分支含 `MTEHatchAutoTemplateInputME`）⇒ 对方批量静默失效|
|用户拍板|**B1**：三台默认自动倍增；关闭开关时恢复 TenkeiTech 自身机制|
|改动|① `mixin/gt/MixinMTEHatchInputBus.java` 开关三态（0 未设置/1 显式开/2 显式关）：未设置时三台默认开、其余 GT 仓默认关；`saveNBTData` 仅在显式态写 `ae2qolSmartDoubling` + `ae2qolSmartDoublingExplicit`；`loadNBTData` 旧键仅对非 TenkeiTech 仓兼容（三台忽略历史恒 false）。② 新增 `mixin/gt/MixinAutoTemplateInputGuiToggle.java`（client 段）：注入 `MTETieredMachineBlockBaseGui.createBottomLeftCornerFlow` RETURN，按机器类型过滤后追加 `ToggleButton`，复用 `BooleanSyncValue` + 坐标包 + `TooltipTextButton`。③ 新增 `compat/TenkeiTechIntegration.java`：`Class.forName` + `isInstance` 可选判定，缺失打 INFO。④ 新增 `compat/TenkeiTechNativeBatchBridge.java`：开关关闭时反射调用 `*$pushPatternBatch`（后缀+完整描述符匹配、缓存），读 `*$batchFactor` 得实际轮数；`>0` 成功 / `0` 拒绝不重试 / `-1` 不可用退回单轮。⑤ `mixin/ae/MixinCraftingCPUCluster.java` 原版逐轮分支接入桥，成功时补第 1 轮记账（`accountSmartPush(factor)` + `sum` 功率 + `taskValue -= 1`）|
|刻意不动|GT/GTNL/PH 既有开关路径；三台的 `pushPattern` 接收契约（N× 必须整除单轮用量、只在批次窗口接收）；`MixinMTEHatchCraftingInputMEGui` 等既有 GUI mixin|
|产物|`build/libs/AE2-QoL-4.5.0-fix19.jar`；`jar tf` 核对 3 个新类均入包、`mixins.ae2_qof.json` client 段含新 mixin；按用户要求**不部署游戏**，复制到 `D:\下载\需更新模组`|
|待实测|见 CHANGELOG 4.5.0-fix19「待实测」4 项（三台 GUI 默认 ON、大订单一次进 N 轮且守恒、手动关闭回原生批量、移除 TenkeiTech 后降级可见）|
|已知限制|原生批量桥依赖 TenkeiTech 1.1.2 的 mixin 私有方法名/字段名（按后缀匹配，上游改名时自动降级并留日志）；三台默认开会让其任务从原生批量切到我们的 N× 路径，物料守恒需实测|

---

## 上一轮：2026-11-11 · 4.5.0-fix18（服务器剪贴板失效 + MK.III/MK.IV 拆除按钮）

|项目|内容|
|---|---|
|工具平台 / 模型|DeepSeek Harness（DSH Web GUI）· DeepSeek-V4.1-Flash|
|任务（用户原话）|「新功能需求，先修复样板剪切复制工具在服务器上失效，然后再把我们目前的样板总成 mk3 和 mk4，增加一个拆除按钮 点击后直接拆除保留完整的 nbt，保留内部样板，保留总成改名情况，并直接显示改名的名字」|
|用户拍板|① 触发方式 = **反转优先级**（非潜行右键 = 剪贴板，潜行右键 = 机器 GUI）；② 拦截范围 = **整个总成家族**（PH 原版/MK.II/Only Items/Super/MappingSlave/MK.III/MK.IV）；③ 共用 fix18；④ 拆除后样板**留在机器物品里不掉出来**；⑤ 物品名**直接显示改名**|
|A. 剪贴板根因（行号级证据）|① GT `BlockMachines.onBlockActivated`（:402-440）非潜行右键直接 `return gtTE.onRightclick(...)`=true ⇒ `Item.onItemUse` 只在 block 返回 false 时才被调，而该 false 仅出现在「潜行+非工具」（:411-420）⇒ **非潜行右键永远到不了 `ItemPatternClipboard.onItemUse`**；② `Minecraft.java:1528-1529`：客户端 cancel 后根本不调 `playerController.onPlayerRightClick`，而 C08 包在 `PlayerControllerMP:389` 才发出 ⇒ **客户端取消=包不发=服务端收不到**；③ `ItemInWorldManager:386-390`：服务端 cancel 直接 `return false`，既不 `onItemUseFirst` 也不 `onBlockActivated` ⇒ 服务端取消才是正确语义|
|A. 改动|新增 `ph/PatternClipboardInterceptHandler`（`MinecraftForge.EVENT_BUS` + `HIGH`）：非潜行+剪贴板+总成 → 仅服务端 cancel（客户端一律不 cancel 以保证发包）并按模式执行；潜行 → 仅服务端 cancel 并手动分发 `IMetaTileEntity#onRightclick`（因 `BaseMetaTileEntity:1643` 潜行时**故意**不分发给 MTE，且上游 :405-412 已把 `useBlock` 置 false，两条路都断）。`ItemPatternClipboard` 加 `doCopyIntercepted/doPasteIntercepted` 薄包装；tooltip 第 4 行说明新语义（中英）；`PhIntegration` 注册|
|B. 拆除实现|新增 `ph/PatternBufferDismantle` + `ph/PatternBufferWidgets`；MK.III/MK.IV 批量页各加 16×16 按钮（`BUTTON_STANDARD`+`OVERLAY_BUTTON_CROSS`）。顺序：`writeToNBT` → 建 `ItemStack(sBlockMachines,1,metaId)`+挂 NBT → 写 `display.Name` → **先入包（背包满即中止，零丢失）** → 清 `pattern[]`+`getRealInventory()`（防 GT `breakBlock` 掉一地 / PH `refundAll` 退款双份）→ `setBlockToAir`+`removeTileEntity` → `closeScreen()`。10 秒内点两次二次确认|
|B. NBT 对称性（已字节码核对）|`BaseMetaTileEntity.writeToNBT`（:127-158）→ `saveMetaTileNBT`（`CommonBaseMetaTileEntity:302-331`，写 `Inventory`+`saveNBTData`）→ MK.III/MK.IV `PatternSlotPersistence.save` + PH `patternSlots`/`customName`/`multiplier`；放置侧 `ItemMachines.placeBlockAt`（:254-320）→ `setInitialValuesAsNBT`→`loadMetaTileNBT`，与读档同路径；cover 也对称（`writeCoverNBT:138` ↔ `readCoverNBT:205`）|
|B. 改名显示依据|GT `ItemMachines.getItemStackDisplayName`（:231-241）只返回模板 `getLocalName()`、**不读 NBT**；但 vanilla `ItemStack.getDisplayName()`（:520-535）优先读 `display.Name`，`getTooltip`（:587-595）首行走它 ⇒ 写原版 `display.Name` 即可显示，且对放置侧无害（只读已知键）|
|刻意不动|剪贴板既有的 `doCopy`/`doPaste` 业务逻辑；PH 原版仓（拆除只开放 MK.III/MK.IV）；GT `onBlockDestroyed` 退款路径（有意不调，样板要留在 NBT）|
|产物|`build/libs/AE2-QoL-4.5.0-fix18.jar`（2,200,175 B）；`jar tf` 三类均入包；`javap -p` 核对 4+2+1 个方法签名未被重混淆；MUI2 API 按**实际编译用**的 `libs/modularui2-2.3.92-1.7.10.jar` 核对通过|
|待实测|见 CHANGELOG 4.5.0-fix18「待实测」7 项（服务器剪贴板、服务器潜行开 GUI、其它物品不受影响、MK.III/MK.IV 拆除+改名+重放还原、背包满中止）|
|已知限制|拆除会 `player.closeScreen()`（面板槽位指向已销毁 TE）；二次确认表是服务端进程内静态表（重启清空）；`display.Name` 会让 tooltip 名字变斜体（原版行为）|

---

## 更早：2026-11-11 · 4.5.0-fix17（智能倍增 PH 介质守恒修复）

|项目|内容|
|---|---|
|工具平台 / 模型|DeepSeek Harness（DSH Web GUI）· DeepSeek-V4.1-Flash|
|任务（用户原话）|「智能倍增的功能，怀疑有发配问题，比如我下单 100 个物品后，他会发布 200 个份材料…（大订单出问题、小订单正常；怀疑只有这个功能改了发配逻辑）」|
|用户拍板|方案 A（对齐 PH 官方调用契约：预提取多轮材料 + 差额归还）；版本 4.5.0-fix17；连续工作不等逐点确认|
|根因（行号级证据）|PH 双口输入仓 `pushPatternMulti` 的官方调用契约（MixinMultiPattern）：推送前必须从 CPU 预提取多轮材料、推送后归还差额——因 PH 仓 `addExtraRuns` 会把 (todo)×单轮用量直接计数物化进缓冲，物理背书靠调用方扣料。旧实现只传 1× 且不预提取 ⇒ (accepted-1) 轮材料凭空物化、CPU 按 accepted 轮扣账 ⇒ 多余材料回流 AE 存储（用户现象吻合），大订单放大|
|改动|`mixin/ae/MixinCraftingCPUCluster.java` useMulti 分支重写：推送前从 craftingInventory 逐槽预提取 (effectiveN-1)×单轮用量（extractItems+postChange），maxtry 按实际取到轮数收缩；不足一轮全额归还退回单轮；accepted 后 injectItems 归还 (预提取量-(accepted-1)×单轮)；记账/功率语义不变。版本 `4.5.0-fix17`|
|刻意不动|ME 接口 / GT 样板输入机路径、功率钳制、push_cap、accountSmartPush 记账逻辑|
|产物|`build/libs/AE2-QoL-4.5.0-fix17.jar`（SHA256 前 16 位 `ce3e3eff20d37632`），字节码核对：pushPatternMulti 调用 1 处、injectItems 归还 2 处|
|待实测|① 下单 100（1出1、PH 双口仓）材料发布恰 100 份、无回流；② 大订单（45869）总量守恒；③ 关闭智能倍增后与旧版一致|
|已知限制|预提取失败退回单轮推送（性能退化但不破坏守恒）；额外材料不足一轮时该 tick 倍增不生效|

---

## 更早：2026-11-11 · 4.5.0-fix16（跨模组档位适配）

|项目|内容|
|---|---|
|工具平台 / 模型|DeepSeek Harness（DSH Web GUI）· DeepSeek-V4.1-Flash|
|任务（用户原话）|「针对tst，gtnl，gtnotgood，123机器等进行特殊适配一下，部分机器还是无法识别到正确的电压，就比如tst的大型装配线（功能是装配线，名字不确定是不是这个），先探查原因然后修复…尽量贴合游戏内模组的文件版本，差异过大的去GitHub下载最新的源码替换掉老源码。」|
|节奏约定变更|用户 2026-11-11 取消「一轮只改一个点并等确认」：改为连续工作，需要拍板时用提问工具直接问|
|结论（字节码实证）|`MTETieredMachineBlock.mTier` 是 `public final byte`（GT 5.09.54.265）⇒ 仓侧无法让字段跟随电网档位；TST `TST_IntegratedAssemblyMatrix.checkEnergyLimitation()`、GTNL `MultiMachineBase.checkEnergyHatchTier()`、OTH `OTELargeCircuitAssembler.checkEnergyHatchTier()` 直接读该字段，并在结构检查时缓存成电压上限|
|改动|新增 `hatch/adaptive/AdaptiveTierAdapter.java` + 3 个 `mixin/compat/*`（`@Redirect` GETFIELD → `getInputTier()`，`remap=false`/`require=0`）；`mixins.ae2_qof.json` 注册 3 条；`dependencies.gradle` 加 TST/OTH 两条 `compileOnly`（jar 已拷入 `libs/`）；版本 `4.5.0-fix16`|
|刻意不动|结构 / 玻璃等级校验（TST 多台 `checkMachine`、GTNL `checkGlassEnergyHatchRequirement`/`PrecisionAssembler.checkHatch`、OTH `OTEMegaEBFGTpp.checkMachine`）；GTNotGood 全量字节码扫描无电压封顶读点|
|产物|`build/libs/AE2-QoL-4.5.0-fix16.jar`（2,190,567 B，SHA256 `22fadca5…b6e2`），已拷 `D:/下载/需更新模组/`（hash 一致）|
|待实测|① TST 集成装配矩阵接 UEV 网络不再「电压不足」；② 日志出现「电压档位适配生效」；③ 普通 IV 仓行为不变；④ GTNL 六台机器 / OTH 大型电路装配机电压跟随|
|已知限制|缓存只在结构检查时写；电网档位在成型后升高需重成型才刷新。上游改类名/方法名时 `require=0` 静默跳过，靠日志判据|

---

## 一、当前会话元数据（每次启动工作必须先填写）

|项目|填写内容|
|---|---|
|工具平台|DeepSeek Harness（DSH Web GUI）|
|模型信息|DeepSeek-V4.1-Flash|
|工作分支|HEAD（4.2.0-fix1 后全部未提交：4.2.0-fix2→4.4.0→fix1→fix2→**4.5.0** 积压）|
|启动时间|2026-10-27（第八段：**machindex 实施轮**，接第七段的只读取证）|
|本次会话目标|**4.5.0-fix6 = 修「571 台全标 ULV」+ 两章（加工/生产）+ 每配方类型一条 + 章内文字目录**（2026-10-29）。**已完成并部署客户端**（SHA256 `4db203e3…bf46`，实例/本地/D:\下载 一致，旧 fix5 已移入备份目录）。① **电压真根因**：`VoltageResolver.ensureGtIndex` 只按 `Item` 建键、漏 meta，而所有 GT 机器共用 `gregtech:gt.blockmachines` ⇒ 查一台命中全部上万条机器配方再取最低档 ⇒ **571 台多方块全部 ULV(0)**；新增 `GtTier(meta,tier)` 存查都精确比对 meta。② **章节收敛为 2**（用户否决 28 章方案）：`MachineCategory.chapterOf()` 分「加工/生产」，`groupByChapter()` 按 `q.groupKey` 分卷，章节名 `机器索引·加工`/`机器索引·生产`；三处 ours 判定补 `机器索引·` 前缀。③ **粒度回到每配方类型一条**（约 333 条），`layout()` 改纯矩阵填充。④ **「或」= 单任务内 OR**（`requireOnlyOneItem=true`，BQ 写死英文 `OR`、每项 48px）；不用任务级 `EnumLogic.OR` 是因为 `OR.getResult=done>0` 会让 `ignored` 任务立刻打勾。⑤ **任务书能写字**：章节 DESC = 文字目录，任务 DESC = 彩色机器清单（`§` 码 + `\n`）。schema 5→**6**、quest ns v3→**v4**。**待实测 5 项**见 CHANGELOG 4.5.0-fix6「待实测」|

|上一轮会话目标（第七段 · 2026-10-27，已被本轮取代，留档）|**machindex 只读取证轮**（任务书 prompt 已给出完整设计：NEI 催化剂表只读扫描 → 电压聚合 → BetterQuesting「机器索引」章节；架构 `machindex/`：client/NeiScanService 隔离 codechicken.nei、server/BqQuestWriter 隔离 betterquesting；缓存 + 稳定 UUID + 进服自愈；零 mixin）。**该轮停在只读取证 5/7**，本轮已把剩余取证补齐并进入实施。|
|
|**machindex §3 验证进度（中断于 2026-10-27，用户令停，进度如下）**|**已完成 5/7**：①§3-1 BQ 完成态（**关键结论**：`QuestInstance.update` L134 `tasks.size()<=0` ⇒ 立即 setComplete ⇒ 纯图标 quest 恶性；`ignored` 计入 done ⇒ OptionalRetrieval 在默认 AND 下 1/1 也会自动打勾；**正确组合 = 显式 `setProperty(NativeProps.LOGIC_TASK, EnumLogic.NAND)`** ⇒ NAND(1,1)=false 永不完成——索引卡的正确语义；`TaskRetrieval.requiredItems` 是 public `List<BigItemStack>` 直接 add，consume 默认 false，NBT 键 `requiredItems`（JsonHelper.ItemStackToJson）；`EnumLogic` 无 NOT，NAND/NOR/XNOR 均可，选 NAND）②§3-2 bqapi（字节码：BQReinjector→BQApi.reinject→各家 loader 只 put/更新**自家确定性 UUID** 章节；MixinQuestCommandDefaults 用 `getSaveFilteredChapterUuids` 把自家章节排除在 default-load 清库外；**不删非 bqapi 任务**，共存无冲突，我们靠 JoinRepair 自愈）③§3-3 NEI 键位（`API.addKeyBind("bookmark.add", 30)` ⇒ **默认 B 键**（LWJGL 30），bookmark.favorite=33=F）④§3-4 NEIConfigsLoadedEvent（类在 `codechicken.nei.event`；post 者 = `NEIClientConfig$25 extends Thread`——**后台线程**跑 loadCatalystInfo 等后 post ⇒ 消费端必须 `Minecraft.addScheduledTask` 切主线程 + 催化剂表防御性快照，与任务书一致）⑤§3-5 电压口径（`MTETieredMachineBlock.mTier` public final ✓；`MTEBasicMachine` 有覆写 `maxEUInput()` ✓；`RecipeMap.getAllRecipes()` → `Collection<GTRecipe>` ✓ + `GTRecipe.mEUt` public int ✓ + `MTEMultiBlockBase.getRecipeMap()` ✓——recipe_voltage 最小 mEUt 路径可行）⑥§3-6 BQ 版本 diff（betterquesting/api 79 类 3.8.84↔3.8.89 **零增零删**，QuestingAPI/NativeProps 双版本都在 ⇒ 升 libs 编译兼容预期无破坏；BigItemStack 实际包路径 `betterquesting/api/utils/BigItemStack`、ApiReference 在 `api/factories`——扫描前缀窄了属扫描方法问题，实现时以 2.1 节路径为准）。**未完成 2 项**：§3-7 第三方机器 ItemStack 抽查（需实机，已列入实测清单）；`/bq_admin default load` 实测自愈（需实机）。**下一步（新会话接手）**：① 按上述结论写实现方案（模块结构照任务书 §4，注意 includeUnknown 默认 true→UNKNOWN 单独分卷「机器索引·未知」、命令挂 /ae2qol 子命令、NAND 完成态、章节图标=AE2 ME 控制器）→ 报告用户等「确认方案，开始修改」；② 实施前先把 libs/BetterQuesting 升 3.8.89（从实例 mods 拷 jar 改 dependencies.gradle:46）+ 拷 NEI 2.8.155 进 libs 加 compileOnly；③ **挂起**：4.4.0-fix2 部署（游戏退出后跑 /tmp/deployfix2.ps1：移旧→拷新→拷 D:/下载→SHA 校验 `f38d5d19…`），**服务器现在跑 fix1**（剪贴板 GUI 踢人 bug 未修），提醒用户两端都换 fix2。⚠️ **上一轮挂起**：4.4.0-fix2 已 BUILD SUCCESSFUL（SHA `f38d5d19…`）但**未部署**——游戏当时在运行；部署脚本 `/tmp/deployfix2.ps1` 已备好（移旧→拷新→拷 D:/下载→SHA 校验），等游戏退出后执行；**服务器现在跑 fix1**（剪贴板 GUI 在 fix1 有构建期 NPE 踢人 bug，fix2 才修），务必提醒用户两端都换 fix2。fix2 内容：A 剪贴板 GUI 构建期 NPE（guiData.getPlayer）+ B 镜像可用性（绑定后右击=主仓样板页/潜行右击=镜像设置/GUI 品牌与绑定状态行/tooltip 补交互说明）。CHANGELOG 已记。|

|工具平台|ZCode（GLM-5.3）|
|模型信息|account:zai-start-plan/GLM-5.3|
|工作分支|HEAD（积压未提交：4.2.0-fix2→4.4.0-fix1）；本轮追加 **4.4.0-fix1**|
|启动时间|2026-10-25（第六段：RC2 全量审计 + 修复）|
|本次会话目标|**RC2 全量审计**（36 条 mixin 对实例 jar 逐 javap 验活 = 36/36 命中；客户端+服务器双端日志审计）→ 修复 P0×3（GUI 工厂双重注册=构造器自带注册、切割刀英文前缀=GT205 zh 语言缺失、产线页 NPE=GenericListSyncHandler 构造期求值 getter）+ P1×1（MixinTextureMap 移入 client 段）。产物 **4.4.0-fix2**（fix1 后用户实测剪贴板 GUI 仍被踢：PatternClipboardGui.buildUI 构建期 getPlayer NPE，与产线页同类坑——改从 guiData.getPlayer() 取；全仓扫描确认无其它构建期违例）。审计结论：RC2 依赖面健康，无签名漂移|
|模型信息|account:zai-start-plan/GLM-5.3|
|工作分支|HEAD（4.2.0-fix1 提交后多轮未提交积压：4.2.0-fix2→4.4.0）；本轮产出 **4.4.0**|
|启动时间|2026-10-25（性能修复 → 剪贴板重做 → 流体标记 → 自适应仓系列 → 镜像新功能，五段连续会话）|
|本次会话目标|**4.4.0 = 新功能「编程样板输入总成镜像」**（MTE 32112，`ph/MTEBufferedDualInputMirror`，方案 A 继承 PH `DualInputHatchSlave<BufferedDualInputHatch>`，4 处 override，装配机配方，全包 ID 审计）+ **修复 4.3.0 mixin 打包正本缺失**（`src/main/resources/mixins.ae2_qof.json` 才是打包正本，根目录副本不进包；补 MappingSlaveAccess 条目 + resolveHost 防御）。产物 `AE2-QoL-4.4.0.jar`，jar 内已核：镜像类 + mixin 条目齐。**未提交**（4.2.0-fix2 起全部积压待补 commit）。待实测清单见 CHANGELOG 4.4.0「待实测」|

|工具平台|DeepSeek Harness（DSH Web GUI）|
|模型信息|z-ai/glm-5.3-flash（会话中 DSH 审查器/执行策略两次故障，用户切审批=never 后恢复；ops_bash 在执行策略修复后可用）|
|工作分支|master；本轮起点 `487a683`（3.35.0-fix23 docs），**未提交未部署**；本轮产出 **4.1.0**（产线管理器第 1 期）|
|启动时间|2026-10-16（Asia/Shanghai，产线管理器轮：3.35.0-fix23 → 4.1.0）|
|本次会话目标|**产线管理器第 1 期 = 4.1.0**：设计文档评审至 v6（缺口清单 A1–A7 + 产品拍板 O1–O8 全部落档）→ 9 新文件 + 6 处接线（数据模型/SU 门/控制面/Δ 采样/汇总/wiki 导入/绑定卡/终端第三页）→ `BUILD SUCCESSFUL`，产物 `AE2-QoL-4.1.0.jar`（SHA256 起 `5cfe44b3`）。**未提交、未部署、未推送**（推送前须 `spotlessApply`，部署须用户同意）。待实测 7 项见 CHANGELOG (132) §六；已知偏差 4 条见 §四（NEI 捕获按钮与重命名/删线面板为下一刀）|
|工具平台|DeepSeek Harness（DSH Web GUI）|
|模型信息|DeepSeek-V4.1-Flash|
|本轮追加修复（3.32.0-fix4）|用户实测截图问"为什么实际消耗远高于额定"（实测 16,777,216 vs 额定 4,194,304 = **恰好 4 倍**）＋"中间小字看不清、颜色不清晰"。根因：① 四个仓都在 `aTick % 4 == 0` 采样（`AdaptiveNetHatch.onPreTick:118` 等），`consumed = lastStoredEU - currentStored` 是**4 tick 窗口增量**，却被直接当 EU/t 存进 `realFlowEUt`（动力/靶仓同理：把"每 4 tick 推给电网的累计缓存"当速率）⇒ 放大 4 倍；② 第二行 `GRAY`(§7)+scale 0.8 画在 **MUI2 浅色面板**上对比度极低，主机名用 WHITE 也发糊，`配方`值与`实测`值同为红分不清。改动：`AdaptiveHatchHelper` 新增 `FLOW_WINDOW_TICKS = 4` + `updateRealFlowEUt(deltaInWindow)`（内部 `/4`），四个仓改调它 ⇒ 实测=真 EU/t、与额定/配方同口径可比；配色改浅底深色（主机名 BLACK、运行 DARK_GREEN、实测标签 DARK_AQUA/值 DARK_RED、额定值 DARK_BLUE、配方值 DARK_PURPLE），第二行 10→11px、scale 0.8→0.85（行高保持 24）。**未部署**；待实测 3 项见 CHANGELOG (94) §五|
|本轮追加修复（3.32.0-fix3）|用户实测截图报两条：① 列表**最上面那台机器根本没工作却写着 -458,752,000 EU/t**；② **玩家背包盖住列表尾部**。根因：① 我把 `MTEMultiBlockBase.mEUt` 当成"实时耗电"，它其实是 GT 的**配方口径 EUt**（含并行/倍率）且**停机后不清零**（截图值 ≈ 额定 4,194,304 × 109，作为输入不可能；而同行「实测 0」才是真相；在跑的机器上 实测 = mEUt × 并行数，如 -1,966,080 ↔ 7,864,320 = ×4）；② MUI2 的 `ModularPanel.bindPlayerInventory()` 把背包（36 格 ≈ 76–80px）画在**面板内部底部**且不自动扩大面板，而我们把 370×280 填满了（PagedWidget 高 260 直到 y=264）。改动：主数值改**实测流量** + 新增【运行/待机】标签（判据 `AdaptiveHostIndex.isRunning(host)` = `host.mMaxProgresstime > 0`，随行 S2C，`HatchListSyncPacket` +1 字节）；列表**按实测降序**；`mEUt` 只在运行中以「配方」显示；面板 `280 → 268` + `INV_RESERVED = 80` + `PAGE_H = PANEL_H-4-80-4 = 180`（列表高 = PAGE_H-30，约 6 行 + 滚动），其余四页自适应不受影响。**未部署**；待实测 4 项见 CHANGELOG (93) §五|
|本轮追加修复（3.32.0-fix2）|用户报**我自己造成的回归**：「任何能源仓都放不进去了，全都不能识别」（用户本来就用 GT/TecTech 能源仓当规格来源）⇒ 根因：3.32.0 把身份判据收成"只认本模组四个类"，而槽位的**放置门禁**是 `AdaptiveNetTerminal.isItemValidForSlot`（MUI2 的 `ModularSlot` 会调它），GT `MTEHatchEnergy` 与 TecTech 能源族（只 extends `MTEHatch`）在**放置那一刻**即被拒。**改回按真实类别（继承关系）**：DYNAMO=`instanceof MTEHatchDynamo`（含 GT 30–39、TecTech DynamoMulti/DynamoTunnel）；ENERGY=`instanceof MTEHatchEnergy`（含 GT 40–49、MTEWirelessEnergy）**或**类名链含 `tectech...MTEHatchEnergyMulti`（含 TecTech 4/16/64安能源仓、无线能源仓、激光靶仓）；LASER_SOURCE=32103+TecTech `MTEHatchDynamoTunnel`（dump 名：256安激光源仓）；LASER_TARGET=32105+TecTech `MTEHatchEnergyTunnel`（256安激光靶仓）；**机械外壳仍拒收**。取值保持 fix1（额定值 + 只在槽位内容变化时重算）。**新增 `docs/ADAPTIVE_HATCH_WHITELIST.md`**（按槽位分节的完整可识别名单：ID/名称/类；条数 能源 **306**、动力 **150**、激光源 **84**、激光靶 **84**，由用户刷新的 dump 生成）。**教训**：修"取值错"时不要把"谁能进槽位"一起收紧——放置门禁（`isItemValidForSlot`）与取值是两条独立的链。**未部署**；待实测 4 项见 CHANGELOG (92) §五|
|本轮追加修复（3.32.0-fix1）|用户实测质疑「安培数识别正确了吗：放 1A 读成 2A、64A 读成 80A、**机械外壳也能识别**」⇒ 只读 javap 确认三处根因：① `MTEBasicHull.maxEUInput()/maxEUOutput()` = `V[mTier]`（字节码 getstatic GTValues.V + getfield mTier）⇒ **任何外壳都满足旧的 `>0` 鸭子判据**（`MetaTileEntity` 本体虽是 0，问题在子类覆写）；② `MTEHatchEnergy.maxAmperesIn()` = 硬编码 **2**；③ `MTEHatchEnergyMulti.maxAmperesIn()` = `Amperes + (Amperes >> 2)` = **×1.25** ⇒ 64→**80**（动力侧无此问题：`MTEHatchDynamoMulti.maxAmperesOut()` 就是 `Amperes`）。用户拍板两条口径后实施：**A. 取值改读"额定"**（新增 `HatchType.isOwnClass` + `AdaptiveHostIndex.ratedAmps`：我方四类取 `defaultTier/defaultAmps`，TecTech 兼容类反射读评级字段 `maxAmperes`，读不到才退回方法值并限频 WARN）；**B. `updateParamsFromSlots` 改为只在槽位内容变化时重算**（物品指纹 = 注册名:meta:数量，未变即 return，不再 `applySettings()`）⇒ 手改档位/安培不再被 20 tick 打回。版本 `3.32.0 → 3.32.0-fix1`（修 bug 挂 -fixN）；**未部署**；待实测 4 项见 CHANGELOG (91) §五|
|工作分支|master；本轮起点 `fcd65c0`（3.31.0 已实测通过）；本轮产出 **3.32.0**（自适应电网终端：子仓列表按主机聚合 + 四仓检测按类 + TecTech 激光仓兼容），随后追加 **3.32.0-fix1**（槽位安培取额定值 + 手改不再被周期覆盖）|
|启动时间|2026-10-13（Asia/Shanghai，自适应电网终端重做轮：**3.31.0 → 3.32.0**）|
|本次会话目标|**按用户对照 GTNL 能源监视器提出的两条报障重做自适应电网终端 = 3.32.0**：① 子仓列表显示的是仓而不是耗电的机器主机；② 四个仓的检测不对（类型/档位/安培对不上、非本模组的同类仓被当成自己的、自动配置扫描范围不对）。**先把问题确认到 99%**：两轮 `ask_user_question` 拍板（列表形态=每主机一行多仓聚合；数值=主机耗电与仓流量都要；判据=按类；激光两槽要兼容 GT 原生激光仓且**纳入统计与配置**；范围=先只诊断给方案；dump 变更跟本轮代码一起提交）→ 用户给「确认方案，开始修改」；随后又就 TecTech 的两个边界追加确认（只统计"已接入我们电网的主机"上的；接受周期写入覆盖其在 TecTech GUI 的手动安培）。**只读取证（字节码/行号级）**：① 行名 `h.getMachineName()` 空则退回仓名（旧 `AdaptiveNetTerminal:186-189`），而 machineName 只在四仓 `onFirstTick` 经 `findAttachedMachine`（依赖 `MultiblockRegistry`，由 Mixin 在控制器 `handleFirstTick` TAIL 注册）解析一次并永久写进 NBT ⇒ 时序一失就全是仓名（实测 481 行）；② `HatchType.isValidMTEType` 旧为鸭子类型（`maxEUInput()>0`/`maxEUOutput()>0`）⇒ ENERGY≡LASER_SOURCE、DYNAMO≡LASER_TARGET，且外来仓会被接受并按其规格改写全网络；TecTech 真身 = `tectech...MTEHatchDynamoTunnel`(激光源, extends MTEHatchDynamoMulti) / `MTEHatchEnergyTunnel`(激光靶, extends MTEHatchEnergyMulti extends **MTEHatch** ⇒ 进 `mExoticEnergyHatches`)，两者都有 `public void setAmperes(int)`（**不裁剪**）且 `Amperes` **不进 NBT**；③ 旧清理只判 `getTileEntity==null` ⇒ 未加载区块=被拆除（漏仓）+ 不校验身份（幽灵仓）；④【定位】按 `helpers.get(下标)` ⇒ 列表重建后错位。**改动 7 条**：新增 `hatch/adaptive/AdaptiveHostIndex.java`（一次遍历 `MultiblockRegistry`，用 GT 公开清单 `mEnergyHatches`/`mDynamoHatches`/`getExoticEnergyHatches()` 反查归属，O(主机数)、不依赖 tick 时序；未认领的仓单独成组；TecTech 兼容仓也认领并周期写安培（反射 + 按 `maxAmperesIn/Out` 自夹））；`sendHatchListSync` 改按主机出列（主机名/图标**只发 MTE id** 由客户端本地化、主机 `mEUt`、仓数入/出、额定与实测合计、逐仓明细）；`HatchListCache`/`HatchListSyncPacket` 载荷重构；`HatchType` 改按类；`dropStaleHelpers` 未加载即跳过 + 身份校验；`HatchActionPacket` 改坐标寻址 + 传送找可站立落点；列表 UI 改 24px 两行行高（8 行可见）+ tooltip 逐仓明细。**产物** `build/libs/AE2-QoL-3.32.0.jar`（大小/SHA256 见 CHANGELOG (90) §五）。**未部署**（未触碰实例 mods）。**待用户实测 7 项**见 CHANGELOG (90) §五。|
|工具平台|DeepSeek Harness（DSH Web GUI）|
|模型信息|DeepSeek-V4.1-Flash|
|工作分支|master；本轮起点 `21ee503`（3.30.0-fix2 已作为基线单独提交，工作树干净）；本轮产出 **3.31.0**|
|启动时间|2026-10-09（Asia/Shanghai，库存统计终端重做轮：**3.30.0-fix2 → 3.31.0**）|
|本次会话目标|**按用户三条实机报障重做库存统计终端 = 3.31.0**：① 专用服上目标名是英文（同一存档单机中文、上服英文；**同一服务器上 AE2 自己的界面仍是中文** ⇒ 排除客户端语言设置）；② 行里从来没有图标（用户要求补图标，**流体必须真流体贴图**）；③ UI 太挤（行高 14、面板 340×244）。**先把问题确认到 99%**：三轮 `ask_user_question`（界面定位/英文范围/图标形态/拥挤点/服务器环境/版本一致性/取证授权 → 英文出现位置/AE2 自身对照/图标要求/行内字段/尺寸/编辑交互/红线/范围 → 覆盖板本体来源/分页形式/默认页/覆盖板图标/字段/行高/未加载行），用户拍板后给口令「确认理解，开始读源码」→「确认方案，开始修改」。**只读取证（字节码级，行号见 CHANGELOG (89)）**：`AEItemStack.getDisplayName()` → `Platform.getItemDisplayName(getItemStack())` 且**缓存进 `AEItemDef`**；`AEFluidStack.getDisplayName()` → `Fluid.getLocalizedName()` → `StatCollector`（Forge universal jar 内为混淆名 `dd.a`）；覆盖板侧 `CoverEntry.updateFrom` 只存名字字符串（改前 `CoverRegistry.java:236`）。**实现 9 条**：行快照改传本体（ItemStack + 流体注册名，`ByteBufUtils.writeItemStack/readItemStack`）、图标 `ItemDrawable`/`FluidDrawable`（控件必须 16×16，`GuiDraw.drawItem` 按 w/16、h/16 缩放）、左侧竖排双页（`PagedWidget` + `PageButton.tab(GuiTextures.TAB_LEFT)`，范式 = AdaptiveNetTerminal:550-582）、面板 380×252 / 行高 24 / 列表 328×192（8 行可见；MUI2 面板不滚动，1080p+缩放4 只有 480×270）、页签存 NBT `UiPage` + `IntSyncValue.allowC2S()` + `setChangeListener` 补切页、`CoverEntry` 新增 `targetItem/targetFluidName/slotIndex` 且 `refreshOnlineStatus` 对老档补写一次（覆盖板无网格时 `doCoverThings` 在 StockMonitorCover.java:84-92 提前 return、不走 upsert）、编辑按行携带的 `slotIndex` 写入、发信器排序键改语言无关、行值语义新增 `stackKey()`（ItemStack 无值语义 equals，否则 20 tick 节流失效）。**产物** `build/libs/AE2-QoL-3.31.0.jar`（**1,898,047 B**，SHA256 `C8FCD38E2F736795B2299CA57613830779B0FA22084A4CF071423B28CBC512C0`），`BUILD SUCCESSFUL`（`GRADLE_EXIT=0`）；产物核对：新内部类入包、`javap` 确认新字段/方法、包内 mcmod 版本 = 3.31.0、两份 lang 含页签键、指南页为新版、无 BOM。**实测通过**：用户**自行**部署到客户端 + 云服务器（AI 本轮**未触碰**任何实例 `mods/`）后反馈「没啥问题了」，CHANGELOG (89) §五 的 7 项验收全部通过（2026-10-09）。**既有不一致已修**：仓库根 mixin 配置缺的 5 条 `gt.MixinSteam*Tuning` 已在 `b4a36e0` 补齐，两份恢复逐字节一致（43 条；进 jar 的始终是 `src/main/resources` 那份，运行时从未受影响）。**本轮新踩/新记的坑（已写进 skill 第 23/24 条）**：① `ItemDrawable`/`FluidDrawable` 的控件尺寸必须正好 16×16（`GuiDraw.drawItem` 内部 `scale(w/16f, h/16f, 1f)`，非正方形会**拉伸变形**且不报错，行高大于 16 时用 `Flow.crossAxisAlignment(CENTER)` 居中）；② MUI2 同步值到达客户端**晚于**控件构建 ⇒ 让"存在机器 NBT 里的界面状态"（页签）首次打开就生效，必须 `setChangeListener` 补一次，且回写前做等值判断避免回环（待实机确认）。|
|工具平台|DeepSeek Harness（DSH Web GUI）|
|模型信息|DeepSeek-V4.1-Flash|
|工作分支|master；本轮产出 **3.29.0 → 3.30.0 → 3.32.0-fix5**（3.29.0：蒸汽楼梯 5 模块单份 1 tick + 批 128 + 蒸汽零增耗 + 抗卡顿闸门；3.30.0：**新增"每 tick 并行份数 P"旋钮** `moduleMaxParallel`，默认 1=与 3.29.0 完全一致；3.32.0-fix5：**蒸汽屠宰场模块加入调速**（`entityCrusherMaxParallel` 默认 8，0=跟随全局）——**全部已提交并推送（e94eeca → e0e519b（spotless 全仓）→ c7c425b → 168aad4（CI 修 client-only/permissions）→ 8bf1716（GTNL jar 改名去 -pre）→ be9d0e7（.changelogs 发布说明），2026-10-14/15）；**CI 三关修复后全绿**（Build and test ✅ / Release tagged build ✅ / Release packages ✅，sha=be9d0e7）；**Release `3.32.0-fix5` 已发布**（tag=版本号，body=`.changelogs/3.32.0-fix5.md` 即 3.28.0→fix5 的更新日志，资产= jar + sources + dev）；`mods` 内为 3.32.0-fix5、待实测。⚠️ 遗留：workflow 的 `github.ref=='master'` 判断永远为假（push 事件是 refs/heads/master）⇒ release-packages 每次走 "Release named version" 建 `master-packages` 而非更新 `latest-packages`——包是新的、命名误导，未修）|
|启动时间|2026-10-08（Asia/Shanghai，蒸汽楼梯调速轮：**3.29.0 → 3.30.0**，接 3.28.0 之后）|
|本次会话目标（3.29.0）|**按用户口径给 GTNL 蒸汽楼梯 5 个模块做"调速 + 真批处理"= 3.29.0**。用户原话：「默认速度超频到 1tic，然后开批处理，固定 6.4s 一次，相当于每 6.4s 完成 128 次配方」｜蒸汽走 `steamFollowsSpeed=false`（**不联动**）｜输入不足**自动降级**｜注入失败**不崩**（全部 `require=0`）且**不做版本白名单**（改用"注入自检 + 两级行为指纹"把失效变可见）。**范围**：`SteamOreProcessorModule` / `SteamApiaryModule` / `SteamGreenhouseModule` / `SteamBeeBreedingModule` / `SteamOilDrillModule`(I·II·III)；Beacon / 驱怪 / 飞行 / 天气 / 实体粉碎**一律不动**。**只读取证结论（决定实现方式）**：① 批处理**不放大 EUt**（`GTNLParallelHelper:655-656` 先按 pre-batch 并行算 EUt、`:658-675` 只拉伸时长）；② 单份 ≥128 tick 不触发批处理（`:659`）⇒ 提速只能靠压单份时长；③ 5 个模块取料方式各异（直接改 `ItemStack.stackSize` / 改 `FluidStack.amount` / `depleteInput`），且本模组**没有** forestry / cropsnh / fastutil 编译依赖 ⇒ 输入补偿采用「**逐份尝试、成功一份算一份**」（天然自动降级 + 零外部类型）；④ 矿处的水/润滑剂上游**本来就不扣**（`SteamMultiMachineBase.depleteInput(FluidStack,*)` 只遍历蒸汽输入仓，`:670-715`）⇒ 保持上游行为不做额外扣减；⑤ 抽油输出容量夹紧**默认关闭**（ME 流体仓容量语义不可靠，硬夹紧会把 ME 玩家静默降成 n=1）。**改动**：新增 `gtnl/SteamElevatorTuning.java`（JSON 配置 + 数学 + 逐份补偿 + 自检/指纹）与 5 个 `mixin/gt/MixinSteam*Tuning.java`（共 6 新文件）+ `MyMod` 两处接线（preInit 初始化 / postInit 自检）+ `mixins.ae2_qof.json` 通用段 5 条 + 版本 `3.28.0→3.29.0`（gradle + mcmod.info 两处，均无 BOM）。**3.30.0-fix2（已部署；已随 `e94eeca` 提交并推送）**：`build/libs/AE2-QoL-3.30.0-fix2.jar`（**1,889,461 B**，SHA256 `1455DE5AB76B2097E00F0C0F4FB2B5CDCDDD878314608D70CECEAC5F5EB98928`）——**抽油默认并行 64 → 8**（实例配置文件里本就是 8，**文件值优先于代码默认**）。⚠️ 本轮发现 `mods\_ae2qol_jar_backup` **曾被清空**（我上次部署时还在）⇒ 已重建，并从 `build/libs` 收回 3.28.0 / 3.29.0 / 3.30.0 三个回退 jar（`build/libs` 里历史 jar 全在，实际未丢失）。**3.30.0-fix1（已被 fix2 取代）**：`build/libs/AE2-QoL-3.30.0-fix1.jar`（**1,889,464 B**，SHA256 `4FE74818A8FBAE56439DBE2D5A438EC4C9EBE2C88187759C6A6185BE498C423D`）——修"配置文件只读不补写 ⇒ 新增键看不到/改不了"：`reload()` 里 `hasMissingKeys()` 命中就用当前已加载值补写回文件（不覆盖用户设置）。抽油 P 的正确键是 **`oilDrillMaxParallel`（默认 64，写 0 跟随全局）**，改全局 `moduleMaxParallel` 对抽油无效。**3.30.0 产物（已部署过、已被 fix1 取代）**：`build/libs/AE2-QoL-3.30.0.jar`（**1,889,152 B**，SHA256 `0515DA9A599DD2EC51D5D8E1012A54C2933B0D4518061DE87A19C31B0D0F1E02`）——新增"每 tick 并行份数 P"：`moduleMaxParallel`（全局，默认 1）+ `oilDrillMaxParallel`（**抽油专用，默认 64**，写 0 跟随全局）；产出 ×(n×P)、输入按 (n×P−1) 份实扣、**时长与检查频率不变**、**并行不增加蒸汽消耗**；2026-10-08 部署（旧 3.29.0 只移不删入 `_ae2qol_jar_backup`，SHA256 一致，mods 内仅 1 份，**实例配置文件未改动**）。**3.29.0 产物（已部署、待实测）**：`build/libs/AE2-QoL-3.29.0.jar`（**1,887,873 B**，SHA256 `66A9D208D1A4A1CB44DC734B426E5B2CCA32B9621961349145B59772D9A1DFCC`；含出包前三处**抗卡顿/开销修正**：① **抗卡顿闸门** `minBatchesToApplyTuning`（默认 8，凑不够就完全不改，避免退化成每 tick 一次配方检查）② **产出超堆不切叠**（对齐 `ParallelHelper.addItemsLong:633-641` + `MTEHatchOutputBus.storePartial:185-216`）③ **反射句柄缓存 + 矿石/蜂王浆批量扣减**），`build --offline -x spotless*` **BUILD SUCCESSFUL**（`EXITCODE=0`，无管道取码）；解包核对：6 类入包、jar 内 mixin json 含 5 条蒸汽条目、`javap` 确认标记方法 `ae2qof$steamTuningApplied()` 与处理器 `ae2qof$tuneApiary(CallbackInfoReturnable<CheckRecipeResult>)` 齐全。**设计稿**：`docs/GTNL_STEAM_ELEVATOR_DESIGN.md`（含 §0 运行产物实测、§5.3 目标档数值表、§7 升级兼容性 R1~R4）。**默认即开启**（用户要求"方便自用"）⇒ 装上后吞吐 = 原单份时长倍数（矿处 ×(20~640)×并行、蜂箱 ×6000、育种 ×12000、温室 ×100、抽油 ×1200/600/400），材料消耗速率同步上升；`enabled=false` 完全回上游。**已部署**（2026-10-08：部署前按精准判据确认无游戏进程；旧 `【私货】AE2-QoL-3.28.0.jar` **只移不删**进 `mods\_ae2qol_jar_backup\prev-【私货】AE2-QoL-3.28.0.jar`，新 `【私货】AE2-QoL-3.29.0.jar` 复制到位，本地/实例 SHA256 均为 `66A9D208D1A4A1CB44DC734B426E5B2CCA32B9621961349145B59772D9A1DFCC`，mods 内 AE2-QoL 仅 1 份）；**已提交 commit `e94eeca`（本地，未推送）**。**待用户实测 5 项**：① 启动日志"注入自检通过(5/5)"；② 5 个模块 `maxProgress`=128（或按输入降级）；③ 蒸汽/t 与改前相同；④ 供料不足时降级为 1 份且只 WARN 一次；⑤ 矿处水/润滑剂行为与改前一致。|
|上一轮（历史，3.28.0）|**按用户口径"把线程相关的全部删掉，仅仅保留并行和速度"实施停用与隐藏**。询问后拍板：**(b) 只停用与隐藏、代码保留**（不物理删除）｜旧存档线程字段**忽略即可**｜版本 **3.28.0**｜顺手**删并行诊断噪音**。**只读取证（带行号）**：总闸唯一 —— `hatch/AE2MaintenanceHatchUniversal.java:169-170 getEffectiveThreads()`；引擎开关 `hatch/thread/Ae2qolThreadEngine.java:192 isEnabled()` 判 `>1`；混入入口 `mixin/gt/MixinMTEMultiBlockBase.java:267 / :360`（另 `:140-141 ae2qol$acceptSuperDynamo` **必须保留**）；UI 与同步值 `AE2MaintenanceHatchUniversal.java:271+ / :310-317,331,336`；常驻开销 `CommonProxy.java:259-260` 注册 `ThreadStatusTicker`。**改动（8 处，零删除）**：① `getEffectiveThreads()` 恒 1（注释写明用户决定与恢复方法）⇒ 所有多线程分支失效，机器回到"单次配方 + 设定并行"；② 不再构建线程页（`buildThreadsPage` 保留并标注"不再被调用"）⇒ `ae2qol_threads_*` 同步值不注册；③ 左侧标签条移除线程页签；④ 参数页删除"线程数"输入框；⑤ `CommonProxy` 不再注册 `ThreadStatusTicker`（注释 + 恢复说明）；⑥ `MixinProcessingLogicSpeed` 的并行诊断 `@Inject` 整段注释保留；⑦ 版本号 `3.28.0`（gradle + mcmod.info，两处均无 BOM）；⑧ CHANGELOG (84)。**保留且确认不受影响**：并行/速度设定（含 15 级电路板表）、`ae2qol$acceptSuperDynamo`（无线输出终端 21 亿 A 动力仓绕过）、无限元件/自动上传等非线程功能。**存档兼容**：`userThreads` 照常读写、不清洗不改写。**产物** `build/libs/AE2-QoL-3.28.0.jar`（1,863,434 B，SHA256 `356685EBB975414925E3FAF8A7B614ABA6FFC027C99AA409816122A1B6254A73`），`build --offline` **BUILD SUCCESSFUL**（`GRADLE_EXIT=0`）；**已部署**到测试实例（旧 3.27.0 移入 `_ae2qol_jar_backup`，`mods` 内仅一份，实例/本地 SHA256 一致）；**已推送** GitHub（`0220006..c8eb8bd`，含之前未推的 3.27.0）。**文档**：CHANGELOG (84)、本检查点、`README.md`/`README.en.md` 版本与"本版变化"、`docs/MOD_MAP.md`、`docs/mixin_notes.md` 基线（本条即本轮同步）。**待用户实测 5 项**：① 维护仓看不到线程页签与"线程数"输入框 ② 机器行为=单线程+设定并行 ③ 服务端日志不再有"并行设定诊断"与线程广播 ④ 无线输出终端仍可插入多方块（21 亿 A 生效）⑤ 旧存档正常进入且线程值未被改写。**本轮踩坑/纠正**：① 试图用 PowerShell 改 `gradle.properties` 版本号导致 **UTF-8 BOM**（项目明令禁止，坑位 #17）⇒ 已 `git checkout` 回滚并用 `edit` 重做，且每轮校验首字节；② 版本漂移（gradle=fix23 / mcmod=fix22）⇒ 已统一；③ `RecipeTransferPayload` 混入接口强转必须先经 `(Object)`（javac 拒绝直接强转）。|
|上一轮（历史）|工具：DeepSeek Harness｜模型：DeepSeek-V4.1-Flash：**3.27.0**（并入上游 AE2InfinityCell 1.0.5，修 Apeiron 无限元件契约崩溃 + IO 端口改轮询实现）已随本轮一起推送 GitHub。|
|本次会话目标|**修「装了无限元件的驱动器一进存档就把服务端 tick 打崩」= 3.27.0**。起点是用户贴的 mclo.gs/BeYHTcK 崩溃报告 → 只读取证（javap 字节码 / 上游 1.0.5 源码 / 整包逐文件 diff / Mixin 运行时字节码）→ 三轮 `ask_user_question` 拍板（α 升 1.0.5、Record 方案 A、IO 端口 C 混合、恢复 AppEU、一步到位）→ 用户「确认方案，开始修改」→ 实施。**根因**：Apeiron alpha0.0.5 的 `InfinityCellRecordBigMixin` 用 `@Shadow @Final` 期望 `Map<*,CellCount>`/`CellCount eu`（`CellCountBigMixin` 以 `CellCount` 为注入目标、`InfinityPreviewCountAccessor` 是 `@Accessor("amount")`→`CellCount`），而本模组自 3.12.0 起并入的是**上游 1.0.4 基线**（`Map<*,BigInteger>`/`BigInteger eu`），全环境从未存在 `CellCount` 类；`CellCount` 是**上游 1.0.5 才引入**的 ⇒ Mixin APPLY 失败 ⇒ `InfinityCellRecord` 永久不可加载 ⇒ 每次查元件状态（驱动器刷新）崩在服务端 tick。**不是并入时改坏字段**（我们的字段布局与上游 1.0.4 逐字一致）。**处理**：新增 `storage/CellCount.java`（上游原样）；`InfinityCellRecord` 重写为合并版（字段 CellCount + 保留我们 API：`clampAmount`/`getStored*Units`/`getEUAmountExact`/`add*(BigInteger)`/`remove*`，同时补上游 API `getEUCount`/`extract*`）；`AbstractInfinityInventoryHandler` 补 `getCellStack()`；`ae/*` 与 `nei/*` 泛型还原 `CellCount`（含 Apeiron `@Accessor` 的目标字段 `ViewItemStack.amount`）；`InfinityCellViewResponsePacket` 改 `CellCount.parse`（线上格式不变）；`MixinTileIOPort` 换上游轮询 + 全通道 `matches`/`shouldMove` + 保留 ExIOPort 倍率；版本 `3.27.0` / `Tags` `1.0.5-ae2qol`。产物 `build/libs/AE2-QoL-3.27.0.jar`（1,864,178 B，SHA256 `015B748131C8A0AD5259E6789E919F6542D8CF0DC1BEDA87B698C963C3D52560`），`build --offline` **BUILD SUCCESSFUL**（`GRADLE_EXIT=0`，无管道取码）；`javap` 已核对：四字段=`Map<*,CellCount>`×3+`CellCount eu` 且全 `final`、`CellCount` 入包、`ViewItemStack.amount=CellCount`、mixin 六个方法齐全。**未做**：① AppEU 源码恢复——`cn.dancingsnow.appeu:appeu:1.0.2:dev` 本地 Gradle 缓存无、GTNH Nexus releases 与直链 404 ⇒ 离线无法编译，运行时行为不变（反射 + try/catch 兜底保留）；② `crash-2026-10-08_10.54.52` 顶层的**独立区块递归 StackOverflowError**（`AnvilChunkLoader.loadEntities ↔ World.addTileEntity ↔ MonitoredTileList(MobiusCore/Opis) ↔ World.getBlock ↔ syncChunkLoad`，各 62–64 次；我们的 `AdaptiveNetHatch` 仅 3 帧，不是递归单元）需另排期。**文档**：CHANGELOG 记录 (83)、本检查点、`docs/mixin_notes.md`（IO 端口条目重写 + 已知风险第 8 条重写）、`docs/MOD_MAP.md`、`README.md`/`README.en.md`。**待实测 5 项**：① 启动日志确认 Apeiron 4 个 storage mixin + NEI accessor 全部 APPLY 无异常；② 进存档（驱动器里有无限元件）不再崩；③ 旧存档元件内容可读（类型/数量）；④ IO 端口三通道搬迁与"搬空才弹出"；⑤ ExIOPort 传输倍率仍生效。|
|上一轮（历史）|工具：DeepSeek Harness｜模型：DeepSeek-V4.1-Flash：3.26.0（彻底回退 GT-Not-Good 自动加电路方案，保留三合一面板按钮隐藏与宿主侧 PH 改写）已推送 GitHub（10 个提交）。|
|工具平台|DeepSeek Harness（DSH Web GUI）|
|模型信息|DeepSeek-V4.1-Flash|
|工作分支|master；本轮起点 `5f89641`（3.23.1 交付并部署），工作树干净、与 origin/master 同步（未推送）；本轮产出 **3.23.2**|
|启动时间|2026-09-28（Asia/Shanghai，回退/删除轮：**3.23.2**，紧接用户对 3.23.1「复制方块的结果完全不对、箱子里的东西不能一起复制」的反馈）|
|本次会话目标|**按用户要求先只读调查、再删除自研的「创造模式 Ctrl+中键复制方块完整 NBT」= 3.23.2**。用户反馈：「你这获取的东西完全不是正确的，箱子里放东西也不能一起复制，mc原版就有中键复制，只是让你加上nbt，这个功能好像原版就有，你调查一下，如果有的话就删除吧」。**只读取证结论**（证据 = RFG 反编译源码 + 实例 jar 字节码）：① **原版/Forge 1.7.10 没有这个能力**——`Minecraft.func_147112_ai()`（middleClickMouse）本体已被 Forge 掏空，只剩 `ForgeHooks.onPickBlock(...)` + 创造模式槽位同步；`ForgeHooks.onPickBlock` 无 Ctrl 分支、无 TileEntity 写入；`ItemBlock.placeBlockAt` 无 `BlockEntityTag` 还原；MC+Forge 共 1833 个 `.java` 里字符串 `BlockEntityTag` 出现 **0 次**（该机制 1.8 才有）；② **本整合包私货 SNL 已自带完整同款**——`MixinMinecraft.onBeforePickBlock`（`@Inject(method="func_147112_ai", at=HEAD, cancellable=true)`）→ `ClientUtils.onBeforePickBlock` 按 Ctrl 分流 → `onPickBlockNBTRange` → C2S `GetTileEntityNBTRequestPacket` → S2C `TileEntityNBTPacket.apply()` 生成带 `BlockEntityTag` + `(+NBT)` lore 的物品（**仅创造模式**入快捷栏），放置由 SNL 的 `MixinForgeHook.preOnPlaceItemIntoWorldRewrite` 写回；③ Hodgepodge `modernPickBlock=true` **只做生存模式选取、无 NBT**（排除）。**我们的实现为什么错**：Ctrl 分支挂在 Forge `InputEvent.MouseInputEvent`（**不可取消**）上，`return true` 只跳过自家 AE2 取物补发，**拦不住 SNL**，两条链路同时写同一个快捷栏格 ⇒ 用户看到的错乱。**处理**：`git revert --no-commit 5f89641 0bcc12d`（**-552 行**：删 `blockcopy/BlockCopyService.java`、`network/BlockCopyRequestPacket.java`、`mixin/mc/MixinItemBlockOnItemUse.java`、`ModNetwork` 包注册、`PickBlockCompatHandler` 的 Ctrl 分支；**保留 fix54 的 `ae2qol$sendPickBlockIfApplicable()`**），版本 `3.22.0-fix53` → **`3.23.2`**（`gradle.properties` + `mcmod.info` 两处条目），文档同 commit：CHANGELOG 记录 (50)、`MOD_MAP.md` 已废弃方案行、`mixin_notes.md` 已知风险第 9 条、README/README.en 本版变化。产物 `build/libs/AE2-QoL-3.23.2.jar`（**1,796,713 B**，SHA256 `54423272EA385938FF88EB21927A7442271D46FCCFC266E800FC1CA8BB027A8D`），清 `build\classes|tmp\mixins|libs` 后全量构建 `BUILD SUCCESSFUL`（无管道取码 `EXIT=0`），产物内三个类与 mixin json/refmap 里的相关条目**均已消失**。**待用户实测 4 项**（CHANGELOG (50) §七）。**已于 2026-09-28 部署到实例**（旧 3.23.1 移入 `_ae2qol_jar_backup`，实例内 SHA256 与本地一致，`mods` 内仅一份；重启后生效）。**同日追加（只读）**：Wireless Nexus 许可审计（实测 **LGPL-3.0**，非 MIT）+ 吞并可行性审计，全部只写文档、未动代码 ⇒ 见 CHANGELOG 记录 (51)、`docs/DESIGN_wireless_nexus_merge_audit.md`、`docs/THIRD_PARTY_NOTES.md` §六。**再追加**：用户报「服务器上打不开 Wild/生成器界面」⇒ 依服务端日志定位为**服务端加载到客户端类**（`SideTransformer` 拒绝 `GuiScreen`）⇒ **3.23.2-fix1** 修复并部署本地实例，见 CHANGELOG 记录 (52)。|
|上一轮会话目标（3.20.0-fix38 轮，历史）|**修 `输出种类=1` 的真正上游 = 3.20.0-fix38**。用户实测 3.20.0-fix37 报"完全没修，一模一样"。日志取证：**加载的确实是 3.20.0-fix37**、`输出种类=1` 依旧，而 3.20.0-fix37 新加的"输出槽没找到可替换项"WARN **一次都没出现（计数 0）**——这条反证说明**那段代码根本没执行**：替换逻辑整体在 `if (outStack != null)` 内，而 `outStack` 只在 `outputPrefix` 非空时求值。**根因 J**：`templateOutputPrefix` 用"模板输出**材料名** == 模板输入材料名"选前缀，而 GT 板材**同时注册 `plateIron` 与 `plateAnyIron`**，取到后者时材料名被解析成 `AnyIron` ⇒ 判等失败 ⇒ 返回 null ⇒ `outputPrefix` 空 ⇒ 输出永不改写 ⇒ 几百张全保留模板输出（铁板）。修复：`collectOutputPrefixCandidates` 从模板输出槽**全部矿辞名**收集前缀候选（`plateIron`→`plate`，`plateAnyIron` 兜底切 `plate`），逐材料挑**第一个"前缀+材料"在矿辞表真实存在**的（`plateAnyCopper` 不存在则回落 `plateCopper`）；候选为空时 `logNoOutputPrefixOnce` WARN；`displayOutputPrefix`（窗口输出行）改用同一套；新增 `logSampleOnce` 每 JVM 3 条 `展开样本：material=… prefix=… in=… out=… 产出out=…` 自证。产物 `build/libs/AE2-QoL-3.20.0-fix38.jar`（1,766,805 B，SHA256 `FCA5FECA…`）。**待实测 4 项**（CHANGELOG 记录 (43) 第四节）|
|上一轮（历史）|工具：DeepSeek Harness｜模型：DeepSeek-V4.1-Flash：3.20.0-fix37（输出槽替换判据），`6e5cf04` 已部署；用户实测"完全没修"。|
|上一轮会话目标（3.20.0-fix37 轮）|**修「几百张具体样板全部输出同一块铁板」= 3.20.0-fix37**。用户按上轮要求用 3.20.0-fix36 在三台机器各复现一次后退出游戏。日志一击命中：三族注册行全部 **`输出种类=1 样本=[铁板, 铁板, 铁板]`**，AE 回读 **`AE 合成表条目=388；抽样 3 条命中 3 条`** ⇒ AE **并没有挡我们**（上轮怀疑的"注册侧/网格"方向被排除），是**我们的数据错**。**根因 I**：`SmartWildcardExpander.buildConcretePattern` 替换输出槽的判据写成了 `oreInfo(模板输出).material.equals(候选材料)` —— 模板输出的材料名恒为 `Iron`，于是**只有候选恰好是铁时才替换**，其余几百张**全部沿用模板输出（铁板）**；这也解释了 GT 样板仓"能看到全部样板、能下单但不合成"（AE 按各材料算计划、机器收到的却全是铁板 ⇒ `insertItemsAndFluids` 走不通 ⇒ GT 记 `SOMETHING_STUCK` 返回 false ⇒ 任务卡住）。修复：新增 `matchesOutputPrefix(stack, prefix)`（该槽的某个矿辞名以本规则输出前缀开头，如 `plate` 命中 `plateIron`/`plateAnyIron`）只替换第一个命中槽、副产物保持模板原样、未命中限频 WARN（不静默）；3.20.0-fix36 的诊断保留但改为只在限频触发时才算。产物 `build/libs/AE2-QoL-3.20.0-fix37.jar`（1,764,914 B，SHA256 `D4EAC917…`）。**待实测 4 项**（CHANGELOG 记录 (42) 第四节）|
|上一轮（历史）|工具：DeepSeek Harness｜模型：DeepSeek-V4.1-Flash：3.20.0-fix36（诊断包：输出种类数 + AE 合成表回读），`5408941` 已部署；用户复现后交付日志。|
|上一轮会话目标（3.20.0-fix35 轮）|**修「两套通配模组互斥（都只剩一张）」= 3.20.0-fix35**。用户实测 3.20.0-fix34 后报"现在是都只能识别到一个，之前原版可以正常识别全部锭出板"。**先确认好消息**：3.20.0-fix34 日志 `produced=512 matched=4393`／`produced=396` ⇒ 我们自己的展开**已经成功**（3.20.0-fix32 矿辞前缀＋3.20.0-fix33 下标对齐＋3.20.0-fix34 匹配函数三处全生效）。**回归真因**：用户无意中跑出 A/B/A 对照 —— 3.20.0-fix32（我们总是 `ci.cancel()`）两边都只剩一张 → 3.20.0-fix33（我们展开失败⇒未接管）**原版恢复全部** → 3.20.0-fix34（展开修好⇒又接管）两边又都只剩一张 ⇒ **`CallbackInfo.cancel()` 是共享标志：我们 cancel 掉 `provideCrafting`，同机原版 WildcardPattern 的展开会被一并跳过**。3.20.0-fix33 那次"互不干扰"只是碰巧（因为没触发接管），机制并未修对。修复：GT/GTNL/AE2 ME 接口三处**只追加、永不 cancel**（去掉 `cancellable` 与全部 `ci.cancel()`；不再替对方注册普通槽位）；顺带修两个**从未打印过**的限频日志（哨兵 `Long.MIN_VALUE` ⇒ `now-last` 溢出成负 ⇒ 条件永不成立，与检查点记过的 `RowCache` 哨兵坑同类），初值改 `0L`。字节码核对：三个 mixin 的 `CallbackInfo.cancel` 次数**均为 0**。产物 `build/libs/AE2-QoL-3.20.0-fix35.jar`（1,759,116 B，SHA256 `4F80BEBD…`）。**待实测 4 项**（CHANGELOG 记录 (41) 第四节）|
|上一轮（历史）|工具：DeepSeek Harness｜模型：DeepSeek-V4.1-Flash：3.20.0-fix34（通配匹配恒 false 的根因），`a6f911d` 已部署；用户实测后报"两套模组都只剩一张铁板"。|
|上一轮会话目标（3.20.0-fix34 轮）|**修"通配匹配恒为 false" —— 本模组通配样板"从未成功过"的最后一个根因 = 3.20.0-fix34**。用户实测 3.20.0-fix33（自行部署）反馈：识别到了，但**只有原版模组的样板能展开**，我们那张"只能识别到铁板一个"（NEI 按铁板转移 ⇒ 只登记模板一张）。日志把范围收窄：`规则槽位越界` **0 条**、`模板重建后已重排规则槽位` 1 条（3.20.0-fix33 下标对齐生效）、展开时规则状态**完全正确**（`规则 slot=0 mode=矿辞 matcher='ingot*' outMatcher='plate*' amount=1`），但 `matched=0 reason=no-material-matched` ×24。**根因 H**：`SmartWildcardState.matches` 把**整个正则串** `toLowerCase()`，把 `Pattern.quote` 的 `\Q…\E` 压成 `\q…\e` ⇒ `PatternSyntaxException: Illegal/unsupported escape sequence`，而 `catch` **静默返回 false** ⇒ **所有**通配匹配恒 false：① 展开器材料枚举恒空（产出 0 ⇒ 回退模板 ⇒ "只能识别铁板一个"）；② `acceptsCandidate` 的黑/白名单恒 false；③ `excludedByRule` 的规则级排除恒 false。已用最小 Java 用例实证（`%TEMP%\ae2qol-regex-probe`：修复前 `matches(ingot*,ingotIron)=false`，修复后 true）。修复：逐字符显式转义元字符 + `Pattern.CASE_INSENSITIVE`，异常记 WARN（不静默）。产物 `build/libs/AE2-QoL-3.20.0-fix34.jar`（1,759,863 B，SHA256 `A96D4C3A…`）。**待实测 4 项**（CHANGELOG 记录 (40) 第四节）|
|上一轮（历史）|工具：DeepSeek Harness｜模型：DeepSeek-V4.1-Flash：3.20.0-fix33（下标对齐 + 与两套模组互不干扰），`5be1d26`；用户自行部署后报"只有原版能展开、我们只认铁板一张"。|
|上一轮会话目标（3.20.0-fix33 轮）|**修 3.20.0-fix32 实机暴露的下标错位与两模组互扰 = 3.20.0-fix33**。用户实测反馈：加号只填输入不填输出、放进去仍按样板自己合成、**原版 wildcardpattern 的样板放同一总成也只识别到一个**。日志（3.20.0-fix32 会话）证据：`规则槽位越界：slot=1 inSize=1 matcher=ingot*`、`展开失败诊断：材料交集为空`、`produced=0 reason=no-material-matched`（16 条）、推送多为"输入 1 条、输出 0 条"。**根因 F**：机器侧 `rule.slot`＝模板输入下标（模板 `[电路,铁锭]` ⇒ slot=1），而桥旧实现**按"有规则的条目"排行**，电路行从未进界面 ⇒ 行号≠模板下标；自愈又从"只有规则行"重建模板 ⇒ `in=1` ⇒ slot=1 越界 ⇒ 规则被丢 ⇒ 材料集空 ⇒ 产出 0 ⇒ 机器回退模板；输出条目也落不到正确的行；`pullFromWild` 还用"已收集规则数"当 slot ⇒ 每保存一次漂移一次。**根因 G-3**：javap 实证原版 WildcardPattern 的 `MTEHatchCraftingInputMEMixin` 同样在 `provideCrafting` HEAD + `ci.cancel()` 全量接管，并对**共享的** `patternDetailsPatternSlotMap` 做 `removeIf` 清理；我们旧实现**无条件 cancel** 会把对方的展开压成一张。修复：① 桥改为**以模板行为单位**（界面行=模板槽位，非规则行占位空行保行号；输出行按该行自己的模板输出推 `plate*`；`pullFromWild` 用行号当 slot；模板重建后 `remapRuleSlots` 重排并留日志）；② GT/GTNL 处理器**先扫描**，本机没有我们的已配置样板时**完全不介入**（＋外来样板限频诊断）；③ 两处 `pushPattern` 守卫加**反向自愈**（共享映射被第三方清掉时补回并放行）。产物 `build/libs/AE2-QoL-3.20.0-fix33.jar`（1,759,609 B，SHA256 `D7D18D82…`）。**待实测 5 项**（CHANGELOG 记录 (39) 第四节）|
|更早一轮（3.20.0-fix32）|工具：DeepSeek Harness｜模型：DeepSeek-V4.1-Flash：3.20.0-fix32（矿辞前缀本地化键 + 原生模板被删 + 输出行），`a2043f3` 已部署；用户实测后报"加号只填输入、输出不填、两套模组的样板都只识别一个"。|
|本次会话目标|**修 3.20.0-fix31 实机暴露的两个更深根因 + 一处界面差距 = 3.20.0-fix32**。用户实测给了 4 张截图并要求「你自己也去查一下日志吧」。日志计数给出决定性证据：`GT 通配槽位展开为空…reason=template-in-out-missing` **23 次**（⇒ 3.20.0-fix31 的判据/接线**已生效**，卡在展开产出 0）、`NEI 加号：已就地把推导结果写进 Wild 窗口（槽位 7…）`＋`写回成功（指定槽位）：slot=7 rules=1`（⇒ 3.20.0-fix31 的加号修复**已生效**）。三个根因：**E-1** `OrePrefixes.getOreprefixKey()` 返回的是 GT **本地化键**（javap 实证常量池含 `gt.oreprefix.`，值形如 `gt.oreprefix.ingot`）⇒ 规则被写成 `gt.oreprefix.ingot*`（用户截图里那串 `gt.orepr...`），**永不匹配矿辞名**；三处调用点（推导器 / 展开器 `oreInfo` / MUI2 编辑器拖入）全中。**E-2** 搬进来的 Wild 代码在首次初始化时 `tag.removeTag("in"/"out")`（参考实现自己的数据模型），而本模组展开器以原生 `in`/`out` 当模板 ⇒ 模板被删 ⇒ 产出恒 0 ⇒ 回退注册模板那一张 = 用户看到的「AE 直接按这个样板自己的合成」。**E-3** 输出行永远空白（`pushToWild` 用 `rule.outMatcher`，推导器不填）。修复：① 新增 `SmartWildcardExpander.oreDictPrefixOf`（矿辞名减材料名反推前缀，与 `matcherLiteralPrefix` 互逆）并统一三处；② `cleanupLegacyPatternSlots` 对我们的样板不再删（原版 mod 行为不变）＋新增 `WildcardBridge.ensureNativeTemplate` 模板自愈（四个机器入口 + push/pull + AE 真身），**存量坏样板免重配**；③ `displayOutputPrefix` + `derivedOutputMatcher` 让输出行显示 `plate*`。产物 `build/libs/AE2-QoL-3.20.0-fix32.jar`（1,756,835 B，SHA256 `0F3699B9…`）。**待实测 5 项**（见 CHANGELOG 记录 (38) 第五节）|
|上一轮（历史）|工具：DeepSeek Harness｜模型：DeepSeek-V4.1-Flash：3.20.0-fix31（通配样板三类静默失效 + 加号写回 + 两页签 + mui 手势），`d0f4950` 已部署，用户实测后报「矿辞串是 gt.orepr…、放进去 AE 按样板自己合成」。|
|上一轮会话目标（3.20.0-fix31 轮）|**修用户实测 3.20.0-fix30 报的三条 + 一条我侦察到的静默失效 = 3.20.0-fix31**：① 有规则的通配样板放进**任何**总成都不被识别（GT / GTNL / PH 22069 / MK.II / 我们的 MK.III 全试）；② Wild 窗口里 NEI 加号无效（配方不落界面）；③ 电路与不消耗物品**没有独立页**（用户拍板：电路改独立页 4 列×6 行 + 撤掉 3.20.0-fix30 底部电路带；不消耗物品复用自带 NEI 拖入控件并写自己的 `NonConsumed`）；④ `mui.MixinItemSlotWildcardGesture` 注入失败（Shift+中键电路选择器从未生效）。流程：加载 skill → 只读侦察（实例 jar SHA256 / 日志计数 / 原版 mod 字节码）→ **三轮 `ask_user_question` 把问题确认到 99%（用户拍板 16 项）** → 方案确认 → 实施 → 构建 → 文档 → 提交/部署。**根因**：C = ①GT/GTNL 的槽位 `rebuild()` **全仓零调用者**（结构性，与玩家数据无关）+ ②四处入口判据要求"已有我们的 NBT"而该子树只在 Wild 窗口保存时写入（实测 `pullFromWild` 全场 2 次且都是"规则 0 条"），且 3.20.0-fix29 的懒同步写在 `expand()` 内部 ⇒ 对"缺 NBT"永远不可达，判否分支还**静默**；A = 加号写到"背包里第一张样板"而非窗口那张 + 界面不刷新 + 窗口旧内存态在保存时把刚写入的规则覆盖成 0；D = 回调类型写成 `CallbackInfo`，而 `ItemSlot.onMousePressed` 返回 `Interactable$Result`。产物 `build/libs/AE2-QoL-3.20.0-fix31.jar`（1,753,773 B，SHA256 `EB5FBC22…`），字节码已核对（`rebuild` 调用点、`SmartWildcardGate` 调用、`CallbackInfoReturnable`）。**待用户实测 6 项**（见 CHANGELOG 记录 (37) 第五节）|
|更早一轮（3.20.0-fix28～3.20.0-fix30）|工具：DeepSeek Harness｜模型：DeepSeek-V4.1-Flash：3.20.0-fix28～3.20.0-fix30（GUI handler 顶掉、写回判据、底部电路带），`e12ae06` 已部署到 b3 实例；用户实测后报本轮三条缺陷。|
|上一轮启动时间（历史）|2026-09-26（Asia/Shanghai，新功能轮：编程样板输入总成 MK.III）|
|上一轮会话目标（历史，3.20.x 轮）|**新增「编程样板输入总成 MK.III」**：ProgrammableHatches「编程样板输入总成」（MTE 22069）的扩容克隆版，样板槽 36 → **144**，样板窗改成 9 列 × 9 可见行的可滚动网格，只在装了 PH 时存在。严格按用户协议推进：先反复提问确认需求（7 项产品决策全部由用户拍板）→ 只读取证（PH 源码 + 实例 jar 字节码 + AE2/GT/MUI2 三层 API）→ 用户说「确认方案，开始修改」后才动代码。**3.20.0 首次实测失败**（可选依赖守卫把 PH 的 modid 误写成包名前缀 `proghatches`，物品从未注册且无日志），已定位并修复为 **3.20.0-fix1**（真实 modid + 关键类判据 + 三条分支日志），产物 `build/libs/AE2-QoL-3.20.0-fix1.jar`（SHA256 `D0F00177…`）**已部署到 b3 实例**（mods 内仅一份）。**已实测通过（用户：「样板确实扩充了没问题」）；日志证据见 CHANGELOG 记录 (23) 第六节。**随后按用户「你正常修就行，修完推」又完成 **3.20.0-fix2**：修 GuideNH 指南页 5 页 × 中英的 `icon:`/`item_ids:` 错误（GT 机器真实注册名是 `gregtech:gt.blockmachines:<MTE ID>`，原写成了 `ae2_qof:<机器名>`），并做了全量对照审计；产物 `build/libs/AE2-QoL-3.20.0-fix2.jar`（SHA256 `3B7189EF…`）。**3.20.0-fix2 未部署到实例**（纯资源修正）。随后用户报「库存统计终端打开无法连接 AE / 没有 nexus 的连接 UI / 无法实时修改」→ 完成 **3.20.0-fix3**：终端 GUI 双端构建重写（`GenericListSyncHandler`+`DynamicSyncedWidget` 快照渲染）、发信器枚举 API 修正（`node.getMachine()`）、列表改可滚动并取消 5 行上限、编辑值全走 SyncValue、新增 Nexus 缺失回退面板；产物 `build/libs/AE2-QoL-3.20.0-fix3.jar`（SHA256 `85BB3AE7…`）+ **3.20.0-fix4**（同版本行为不变，仅给两个列表收集器补"首次失败 WARN"，让"列表为空"与"枚举出错"可区分；SHA256 `1AF11606…`）；**3.20.0-fix4 已部署到实例（mods 内仅一份）**。随后按用户「优化 UI + 加高亮与传送（参照自适应电网终端）+ 修汉化」完成 **3.20.0-fix5**：行内【高亮】【传送】两按钮（客户端回调发坐标、服务端重新解析并做会话+BUILD 双鉴权）、高亮 10 秒自动清除、传送支持跨维度与安全落点、物品名与行内缩写全部汉化；产物 `build/libs/AE2-QoL-3.20.0-fix5.jar`（SHA256 `5590DCC0…`）；**3.20.0-fix5 待游戏内验收 5 项**。随后用户拍板「覆盖板列表只看本终端所连网络」→ 完成 **3.20.0-fix6**（改用 `CoverRegistry.getByNetwork(terminal.getNetworkId())`；被过滤数量经 SyncValue 下发，空列表时显示"另有 N 个属于其他网络"；扫描收拢进 `CoverScan` 共用一次遍历）；产物 `build/libs/AE2-QoL-3.20.0-fix6.jar`（SHA256 `74BBBA2A…`）。用户实机截图又报两处：**行内名称整列空白 + 发信器数量改不动** → **3.20.0-fix7** 修复（① MUI2 `ButtonWidget extends SingleChildWidget`，`child()` 会 dispose 旧子控件 ⇒ 名称被数值挤掉，改走 `overlay(IKey)`；② 按钮内文本吞点击（PH `NonInteractiveText` 同坑）⇒ 点行打不开编辑；③ `LevelType` 常量实为 `ITEM_LEVEL`/`ENERGY_LEVEL` ⇒ 类型恒显示"未知"，改前缀匹配）；产物 `build/libs/AE2-QoL-3.20.0-fix7.jar`（SHA256 `09BDD665…`）。随后用户报「智能倍增在**云上专用服务端**不生效（开关能勾住、合成仍一次一轮），同一 jar 单人正常」→ 完成 **3.20.0-fix8**：根因是三处开关 mixin 在 `mixins.ae2_qof.json` 的 **client 段**，而 `BooleanSyncValue.allowC2S()` 要求服务端存在同名同步处理器 ⇒ 专用服务端上写入被 MUI2 静默丢弃（两条丢弃分支都不打日志）⇒ 服务端开关恒 false ⇒ CPU 静默回退一次一轮；单人正常是因为同一客户端 JVM 里 client 段 mixin 也变换了该类。修复：改为「客户端只报坐标 → 服务端重定位并校验后写入 + S2C 权威回读」，并补上应用/未生效诊断；产物 `build/libs/AE2-QoL-3.20.0-fix8.jar`（SHA256 `B5A4E791…`），**已被用户实测确认生效**（服务端日志出现「智能倍增开关 = true …（样板介质=true）」）。用户随后反馈"倍增有效果但不是一键全发、而是几万几万一发" ⇒ 取证为**设计上限**（功率钳制显式封顶 4096 轮，#51 的 O(P) 探测与 #73 的客户端淹没都要求分批）⇒ 完成 **3.20.0-fix9**：`Config.smartDoublingPushCap`（键 `smart_doubling_push_cap`，默认 4096，热加载 + 配置页 + `/ae2qof status`），并把 3.20.0-fix8 诊断"关闭开关未清期望登记"的误报修掉；产物 `build/libs/AE2-QoL-3.20.0-fix9.jar`（SHA256 `8DB5EBBC…`）。随后用户提出**新需求：一个比现有两个参考模组更好用的通配样板**（NEI 加号自动推导 + 每槽电路）→ 调研 + 需求确认 12 项后进入 **3.20.0-fix10**，**M1 已完成并提交**（数据模型/展开器/物品/AE2 接口接管/自测命令 + `smart_wildcard_expand_cap`），M2（NEI 加号 + 可视化）与 M3（每槽电路）**未交付**。|
|上一轮（更早）|工具：DeepSeek Harness｜模型：DeepSeek-V4.1-Flash：fix50/51/52+54 三问题定位与修复，正式版 `3.19.0-fix54` 已部署到 b3 实例并推送到 `origin/master`。|

---

## 二、项目总目标

GTNH 2.9.0-beta-3（Minecraft 1.7.10 Forge + Java 17/25）环境下的 AE2 附属功能模组 **AE2 QoL**（modId `ae2_qof`，版本 `3.19.0-fix49`）的交付与质量整改：在兼容原生 AE2（本次已核对的 rv3-beta-1050-GTNH）与格雷科技本体（5.09.54.133）/GTNL/PH 机制的前提下，完成 F1~F22 全部功能的质量检测、缺陷定位与修复，最终产出一个可稳定运行于单机与专用服的发布版本（含合并终端三形态、NEI 样板自动上传、合成完成通知、智能倍增、自适应电网、库存检测覆盖板等）。当前阶段以「先审计、再修复、逐条提交」为推进方式。

---

## 三、全局已完成清单

> 按完成时间倒序排列，均标注产出文件路径。历史结论保留原貌，不等于本版验证结果。

**3.20.0-fix38 交付（输出前缀改"存在性驱动" = `输出种类=1` 的真正上游，2026-09-27）**：3.20.0-fix37 实测"完全没修"驱动。
日志反证：3.20.0-fix37 已加载、`输出种类=1` 依旧，而新版 WARN"输出槽没找到可替换项"计数 **0** ⇒ 那段代码从未执行
（替换逻辑在 `if (outStack != null)` 内，而 `outStack` 需要 `outputPrefix` 非空）。根因 J：`templateOutputPrefix`
用材料名判等，GT 板材的 `plateAnyIron` 使材料名解析成 `AnyIron` ⇒ 判等失败 ⇒ 前缀 null ⇒ 输出永不改写。
修复：`collectOutputPrefixCandidates` 收集前缀候选（全部矿辞名 + 首个大写字母兜底）+ 逐材料按
"前缀+材料是否真实存在"选择（`plateAnyCopper` 不存在则回落 `plateCopper`）；候选为空 WARN；窗口输出行同源修复；
`logSampleOnce` 自证三行。构建 `BUILD SUCCESSFUL`（`EXIT=0`）；产物 `build/libs/AE2-QoL-3.20.0-fix38.jar`
（1,766,805 B，SHA256 `FCA5FECA…`）。**待实测 4 项**（CHANGELOG (43)）。

**3.20.0-fix37 交付（修「几百张具体样板全部输出同一块铁板」= 整条通配链的真凶，2026-09-27）**：3.20.0-fix36 实测驱动。
诊断日志一击命中：三族注册行全部 `输出种类=1 样本=[铁板,…]`；AE 回读 `AE 合成表条目=388；命中 3/3`
⇒ AE 没挡我们，是**我们的数据错**。根因：`SmartWildcardExpander.buildConcretePattern` 的输出槽替换判据
写成 `oreInfo(模板输出).material.equals(候选材料)`（模板输出材料名恒为 `Iron`）⇒ 只有铁候选被改写，
其余几百张沿用模板输出（铁板）⇒ AE 里只有铁板可合成；GT 样板仓"能下单但不合成"同源
（AE 计划与实际推入材料对不上 ⇒ `insertItemsAndFluids` 失败 ⇒ GT 记 `SOMETHING_STUCK`）。
修复：`matchesOutputPrefix`（矿辞名前缀匹配）只替换第一个命中槽 + 未命中限频 WARN；诊断保留但限频。
构建 `BUILD SUCCESSFUL`（`EXIT=0`）；产物 `build/libs/AE2-QoL-3.20.0-fix37.jar`（1,764,914 B，SHA256 `D4EAC917…`）。
**待实测 4 项**（CHANGELOG 记录 (42)）。

**3.20.0-fix35 交付（不再 cancel 原方法 = 修回"两套通配模组互斥"，2026-09-27）**：3.20.0-fix34 实测驱动。
**好消息**：3.20.0-fix34 日志 `produced=512 matched=4393`／`produced=396` ⇒ 我们自己的展开**已经成功**。
**回归真因**：用户的 A/B/A 对照（3.20.0-fix32 总是 cancel ⇒ 两边都剩一张；3.20.0-fix33 我们未接管 ⇒ 原版恢复全部；
3.20.0-fix34 又接管 ⇒ 两边又都剩一张）证明 **`CallbackInfo.cancel()` 是共享标志**：cancel 掉 `provideCrafting`
会让同机原版 WildcardPattern 的展开一并被跳过（javap 亦证其处理器与 GT 本体同链）。修复：GT/GTNL/
AE2 ME 接口三处**只追加、永不 cancel**；顺带修两个从未打印过的限频诊断（`Long.MIN_VALUE` 哨兵溢出）。
构建 `BUILD SUCCESSFUL`（`EXIT=0`）；产物 `build/libs/AE2-QoL-3.20.0-fix35.jar`（1,759,116 B，SHA256 `4F80BEBD…`）；
字节码核对三个 mixin 的 `CallbackInfo.cancel` 计数均为 0。**待实测 4 项**（CHANGELOG 记录 (41)）。

**3.20.0-fix34 交付（通配匹配恒为 false = "从未成功过"的最后一个根因，2026-09-27）**：3.20.0-fix33 实测驱动。用户反馈
"只有原版能展开、我们只认铁板一张"；日志收窄到：`规则槽位越界` 0 条、展开时规则状态完全正确
（`matcher='ingot*' outMatcher='plate*' slot=0`）但 `matched=0 reason=no-material-matched` ×24。
根因：`SmartWildcardState.matches` 把**整个正则串** `toLowerCase()` ⇒ `Pattern.quote` 的 `\Q…\E` 变
`\q…\e` ⇒ `PatternSyntaxException` 被 `catch` **静默吞成 false** ⇒ 所有通配匹配恒 false（展开器枚举不到
材料、黑名单/白名单、规则级排除全失效）。已用最小 Java 用例实证并复核修复后语义
（`ingot*`↔`ingotIron` true、`plate*`↔`plateIron` true、`plateDouble*`↔`plateDoubleIron` true）。
修复：逐字符显式转义元字符 + `CASE_INSENSITIVE` + 异常记 WARN。构建 `BUILD SUCCESSFUL`（`EXIT=0`）；
产物 `build/libs/AE2-QoL-3.20.0-fix34.jar`（1,759,863 B，SHA256 `A96D4C3A…`）。**待实测 4 项**（CHANGELOG (40)）。

**3.20.0-fix33 交付（界面行/规则槽/模板下标对齐 + 与两套通配模组互不干扰，2026-09-27）**：3.20.0-fix32 实测反馈驱动。
**先确认 3.20.0-fix32 已生效**：`NEI 推导规则明细：#0 ore:ingot*`（矿辞前缀修好）、
`通配样板模板自愈：已从 Wild 的行数据重建原生模板（in=1 out=1）`（自愈能跑）。
**根因 F（核心）**：界面行 / 规则槽 / 模板输入下标**三套编号错位** —— `rule.slot` 是**模板输入下标**
（模板 `[电路,铁锭]` ⇒ slot=1），而 `pushToWild` 旧实现**按"有规则的条目"推行**（电路行从未进界面），
自愈又从"只有规则行"重建模板 ⇒ `in=1` ⇒ `slot=1` **越界被丢**（日志：`规则槽位越界`、`材料交集为空`、
`produced=0` ×16），输出条目也落不到正确的行；`pullFromWild` 还用"已收集规则数"当 slot ⇒ 每保存一次漂移一次
（日志"规则 2 条"）。**根因 G-3**：javap 实证原版 WildcardPattern 的 `MTEHatchCraftingInputMEMixin`
同样 HEAD + `ci.cancel()` 全量接管 `provideCrafting`，并对**共享的** `patternDetailsPatternSlotMap` 做
`removeIf` 清理 ⇒ 我们旧实现的无条件 cancel 会把对方的展开一起压成一张（用户实测吻合）。
修复：① 桥**以模板行为单位**（界面行=模板槽位、非规则行占位空行保行号、输出行按该行模板输出推 `plate*`、
`pullFromWild` 用行号当 slot、`remapRuleSlots` 重建后重排并记 INFO）；② GT/GTNL 处理器**先扫描**，
本机没有我们的已配置样板时**完全不介入**（＋`ae2qol$isForeignWildcard` 限频诊断）；③ 两处 `pushPattern`
守卫加**反向自愈**（第三方清掉共享映射时补回并放行，而不是拒收）。构建 `BUILD SUCCESSFUL`（`EXIT=0`）；
产物 `build/libs/AE2-QoL-3.20.0-fix33.jar`（1,759,609 B，SHA256 `D7D18D82…`）；字节码核对通过；包内版本 3.20.0-fix33。
**待实测 5 项**（CHANGELOG 记录 (39) 第四节）。

**3.20.0-fix32 交付（通配样板终于能展开：矿辞前缀取错 + 原生模板被删，2026-09-27）**：3.20.0-fix31 实测反馈驱动。
**先确认 3.20.0-fix31 已生效**：日志 `reason=template-in-out-missing` 23 次 ⇒ 判据与 `rebuild(world)` 接线通了；
`NEI 加号：已就地把推导结果写进 Wild 窗口（槽位 7…）` ＋ `写回成功（指定槽位）：slot=7 rules=1` ⇒
加号目标槽位与就地刷新通了。剩三个根因：**E-1** `OrePrefixes.getOreprefixKey()` 返回的是 GT **本地化键**
（javap 实证：实现里 `getDefaultLocalNameFormatForItem().toLowerCase().replace(" ","_").replace("%material","material")`，
常量池含 `gt.oreprefix.`）⇒ 规则被写成 `gt.oreprefix.ingot*`（界面里那串 `gt.orepr...`），
**永不匹配任何矿辞名**（矿辞名 `ingotIron`）；三处调用点全中（`SmartWildcardRecipeDeriver:138`、
`SmartWildcardExpander.oreInfo:454`、`WildcardEditorPanel:832`）。**E-2** `wildport/item/WildcardPatternState`
的 `cleanupLegacyPatternSlots` 在首次初始化时 `tag.removeTag("in"/"out")`（参考实现的数据模型），
而本模组展开器**以原生 in/out 当模板** ⇒ 模板被删 ⇒ 产出恒 0 ⇒ 回退注册模板那一张
＝「AE 直接按这个样板自己的合成」。**E-3** 输出行永远空白。修复：① 新增
`SmartWildcardExpander.oreDictPrefixOf(stack, material)`（矿辞名减材料名反推前缀，与 `matcherLiteralPrefix` 互逆，
多段前缀也正确）并统一三处，`getOreprefixKey()` 只在"明显非本地化键"时兜底 + WARN；推导器补
`NEI 推导规则明细` 日志；② `cleanupLegacyPatternSlots` 对**我们的**样板不再删 in/out（原版 mod 物品行为不变）
＋新增 `WildcardBridge.ensureNativeTemplate` **模板自愈**（`importPatternList→fromPatternSlot→fromStack`
保留了原始 stack，已实证），调用点＝`expand()`（四个机器入口共用）/`pushToWild`/`pullFromWild`/
`MixinDualityInterface`（对真身自愈后再复制）⇒ **存量坏样板免重配**；③ `displayOutputPrefix` +
`derivedOutputMatcher` 让输出行显示 `plate*`。构建 `BUILD SUCCESSFUL`（无管道取码 `EXIT=0`）；
产物 `build/libs/AE2-QoL-3.20.0-fix32.jar`（1,756,835 B，SHA256 `0F3699B9…`）；字节码核对：
`oreDictPrefixOf` 入包且被 `oreInfo` 调用、`SmartWildcardExpander` 内只剩被判据挡住的 `getOreprefixKey`、
`ensureNativeTemplate`/`derivedOutputMatcher` 在包内、包内版本 3.20.0-fix32。**待实测 5 项**
（CHANGELOG 记录 (38) 第五节）。**诚实边界**：本版起展开路径才第一次真正跑到"产出 N 张"。

**3.20.0-fix31 交付（用户实测三条报障 + 一条静默失效，2026-09-27）**：① **问题 C（核心）**：有规则的通配样板放进
GT 样板输入仓 / GTNL 超级总成 / PH 22069 / MK.II / 我们的 MK.III **全部不识别**（样板放得进槽位、机器无动作、无提示，
AE 合成监控看不到展开配方，用户确认**从未成功过**）。两个叠加根因：**C-1** `SmartWildcardPatternSlot.rebuild(World)`
与 `SmartWildcardGtnlPatternSlot.rebuild(World)` **全仓零调用者**（`grep rebuild` 只有定义）⇒ `expanded` 恒空
⇒ GT/GTNL 即使判据通过也注册 0 条；**C-2** 四个入口判据都是 `isSmartWildcard`（要求 NBT 里已有我们的子树
`ae2qolSmartWildcard`），而该子树只有 `pullFromWild`（Wild 窗口保存）与规则包两条写入路径 —— 实测
`pushToWild` 24 次、`pullFromWild` **2 次且两次都是"规则 0 条"**、`展开前懒同步` **0 次**；3.20.0-fix29 的懒同步写在
`SmartWildcardExpander.expand()` 内部，而 `expand()` 只有判据通过后才会被调用 ⇒ **对自己要救的场景永远不可达**；
且 GT/GTNL 的判否分支**完全静默**。修复：新建 `wildcard/SmartWildcardGate`（物品实例 → 缺 NBT 先懒同步 →
至少一条规则，判否必留限频 WARN）、GT/GTNL 两处包装点（`provideCrafting` + 重包路径）**补 `rebuild(world)`**、
展开为空时**退回注册模板那一张**（AE2 侧由 `ci.cancel()` 改为放行原生）。② **问题 A**：Wild 窗口 NEI 加号无效。
根因三条：写目标错（`SmartWildcardRulesPacket` 写"背包里第一张"而非窗口那张，日志指纹 revision `2→3→1`）、
界面不刷新（构建期读 NBT）、窗口旧内存态在保存时把刚写入的规则**覆盖成 0**（日志：14:57:30 写回 rules=1 →
14:57:32 拉回"规则 0 条"）。修复：包**带目标槽位**、`WildcardPatternWindow.applyDerivedFromNei` **就地整页替换
9 行 + 刷新控件 + 立即持久化**、`MixinGuiOverlayButton` 的 GTNH-MUI 分支**只认当前主窗口就是 Wild 窗口**
（不再误伤生成器窗口）、新增窗口级唯一写路径 `pushOurState`（读—改—立刻写回，失败就地回滚）。
③ **问题 B**：撤掉 3.20.0-fix30 底部电路带（高度回 292）；顶部右侧三页签（主页/电路/不消耗）；**电路页** 1~24 按
**4 列 × 6 行** + 清除（继承），点号当场生效+当场高亮；**不消耗物品页** = 复用 Wild 自带物品拖放框
（`WildcardEntryDropTextField`；本模组 `SmartWildcardNeiDragHandler` 只服务 MUI2 编辑器，对 GTNH-MUI 窗口不生效）
+ 加入手持 + 8 行/页（`ItemDrawable(supplier)` 图标 + 名称）+ 逐行删 + 分页，增删立即写回。④ **问题 D**：
`mui.MixinItemSlotWildcardGesture` 回调类型写成 `CallbackInfo`，而 javap 实证 `ItemSlot.onMousePressed(int)`
返回 `Interactable$Result` ⇒ 注入抛 `CallbackInfoReturnable is required` 被 UniMixins 吞成一条 WARN ⇒
**该手势从 3.20.0-fix10 起从未生效**；改为 `CallbackInfoReturnable<Interactable.Result>`（仍不 `setReturnValue`）。
构建 `BUILD SUCCESSFUL`（无管道取码 `EXIT=0`）；产物 `build/libs/AE2-QoL-3.20.0-fix31.jar`（1,753,773 B，
SHA256 `EB5FBC22…`）；字节码核对：两处 GT/GTNL mixin 各 2 次 `rebuild(World)` 调用、四个入口均调
`SmartWildcardGate.isConfiguredWildcard`、mui mixin 回调为 `CallbackInfoReturnable`、`SmartWildcardGate.class`
入包、包内版本 3.20.0-fix31。**待用户实测 6 项**（CHANGELOG 记录 (37) 第五节）。**遗留**：3.20.0-fix26～3.20.0-fix30 的
CHANGELOG/README 章节缺失（本轮未追写）；`CHANGELOG.md` 末尾与 `zh_CN.lang` 尾部有历史编码损坏（乱码）待单独修。

**3.20.0-fix11 交付（智能通配样板界面重做 + 批量样板生成器，2026-09-26）**：用户实测 3.20.0-fix10 后明确指出界面「完全不行、完全不可用」（控件少、空白多、文字重叠、**无手动编辑能力**）⇒ 方向改为**吞并 WildcardPatternforGTNH 与 AE2PatternGen 并优化**。① **MUI2 编辑器**：物品实现 `IGuiHolder<PlayerInventoryGuiData>`，右键经 `PlayerInventoryGuiFactory.openFromMainHand` 打开（带容器屏 = MUI2 `GuiContainerWrapper`，**NEI 加号仍可用**）；面板含 **9 行规则表**（匹配串用 `ore:`/`name:` 前缀自解释模式；每行 清/x2）、**内置电路 1~24**（空 = 继承，非法值保持原值并 WARN）、**总排除黑名单**（加/清）、**覆盖预览**（列候选 + 逐行「排除」；空结果给原因）、**保存**（客户端解析 → 既有 C2S 包 → 服务端写 NBT；新增"MUI2 容器下写主手样板"分支）。② **NEI 加号重接到 MUI2 宿主**：推导规则与模板后**立即写回**，聊天栏与日志回执。③ **规则模型扩展**：`Rule` 增加输出侧 `outMatcher/outOreDictMode/outAmount`，展开器优先采用规则输出前缀。④ **批量样板生成器**：新物品（青色）+ MUI2 界面 + `SmartPatternGenPacket`；核心 `generator/SmartPatternGenerator` **改编自 AE2PatternGen（MIT，文件头保留其版权与许可声明）**，含 RecipeMap 枚举与模糊匹配、输入/输出黑名单与矿辞、NC 物品过滤、上限截断与流体跳过计数。⑤ **版权合规**：审计确认未复制参考模组代码；移除仓库内 AE2 贴图改为运行时按名引用；`LICENSE` 版权人改为 `wztwzt`；调研笔记移出仓库并加 `.gitignore`；新增 `docs/THIRD_PARTY_NOTES.md`。**未完成**：规则级排除页与预览页的搜索/翻页、最终验收清单。构建 `BUILD SUCCESSFUL`，产物 `AE2-QoL-3.20.0-fix11.jar`。
**3.20.0-fix12 → 3.20.0-fix15 交付（通配样板界面按用户设计稿重做为四页签，2026-09-26）**：用户实测 3.20.0-fix11 后指出四条问题（界面内容不渲染 / 字色不清 / 按钮缺失 / 聊天栏刷 M1 自测信息），并明确要求**先出设计稿、敲定后再改代码** —— 已照做（线框稿 → 用户选定：**四页签** / **模式用切换按钮** / **NEI 拖入与不消耗物品都要**）。① 布局根因：子 `Flow` **没有显式 size** ⇒ MUI2 按 0 高布局，只有写了尺寸的标题/提示/表头被画出来；现已处处写 size。② 删除全部 `§` 颜色码（浅色面板用默认深色字）。③ 补齐每行 `预/筛/x2/清` 与底部 `全部预览/清空本页/重新载入/保存`。④ 删掉 `ItemSmartWildcardPattern.onItemRightClick` 里的 M1 聊天摘要。⑤ 两个物品覆写 `createScreen(data, panel)` 传 `MyMod.MODID`（消除 MUI2「未来会崩」警告）。⑥ **四页签**：MUI2 无 `TabWidget` ⇒ 「页签按钮 + 四个页面容器 + `setEnabledIf(页号谓词)`」，谓词逐帧求值 ⇒ 点页签即时切换、两端控件树一致。⑦ **NEI 拖入**：新增 `client/nei/SmartWildcardNeiDragHandler`（`INEIGuiHandler.handleDragNDrop` + `ModularGuiContext.getHovered()`），拖到输入/输出匹配框按 GT 权威前缀写 `<前缀>*` 并切矿辞模式（无矿辞写显示名切名称模式），拖到「加（拖入）」记入不消耗物品，未命中不消费且记 INFO。⑧ **规则级排除**：`Rule.excludes` 落 NBT `Excludes`，展开器按规则剔除（矿辞名或材料名匹配，`*`/`?` 支持），**总排除优先**。⑨ 修 `reason=no-material-matched`：无通配符的规则按**精确匹配**保留、不参与材料推导（否则材料交集被推成空集）。⑩ 排除页做实（总排除逐行删 / 规则 1~9 各自排除 / 不消耗物品 手持加入+拖入+逐行删）且**保存一并写回**。构建 `BUILD SUCCESSFUL`，产物 `AE2-QoL-3.20.0-fix12/2/3.jar` 分别部署（`mods` 内恒为一份且 SHA256 一致）；**待用户实测**。
**3.20.0-fix17 → 3.20.0-fix19 交付（界面整窗移植 WildcardPatternforGTNH，2026-09-26）**：用户指令「直接把 wild 模组的复制过来，在此基础改」⇒ 路线 = **整窗搬运** Wild 的界面子系统（它用另一套 MUI `com.gtnewhorizons.modularui`，与我们 Cleanroom MUI2 不通用）+ **双向桥**接我们自己的数据模型/展开器（机器侧行为不变）。① 3.20.0-fix17 先交付三个真 bug：流体幻影判据（javap 证据：`IFluidAlternativeStack` 被 `GTNEIDefaultHandler$FixedPositionedStack` 实现 ⇒ 对每个原料都成立，改判 `ItemFluidDisplay`）、展开失败逐规则诊断、NEI 拖入坐标命中测试（`getHovered()` 在帧外恒 null）。② GTNH-MUI 作为编译基线（`libs/modularui-1.3.4.jar`，SHA256 `9221B07C…`，取自实例；`compileOnly(project.files(...))`）。③ 机械搬运 25 文件 / 7,870 行（复制→改包名 `wildport`→加 MIT 来源声明→编译；依赖顺序靠编译器收敛：缺 `ModItems` ⇒ 缺 `MyMod.GUI_*` ⇒ 收口 `WildportIds`）。④ 部署前扫掉两条隐患：同名网络通道（`NetworkRegistry` 重名**直接抛异常、启动崩溃** ⇒ 改 `_wild` 后缀）、保存守卫 `getItem() != ModItems.wildcardPattern` 会**静默丢弃**我们的物品（⇒ 两种都接受 + 拒绝记 WARN）。⑤ NBT 键核实零重叠（它写根键、我们写 `ae2qolSmartWildcard` 子树）。⑥ 双向桥 `WildcardBridge` + 入口切换（右键先推再 `openGui(GUI_WILDCARD_PATTERN, 槽位)`；保存由它的包转 `pullFromWild`）。⑦ 3.20.0-fix19 自检发现 `pushToWild` 只在服务端执行 ⇒ 客户端旧 NBT ⇒ **新界面会是空的** ⇒ 改两侧都推。构建 `BUILD SUCCESSFUL`、`jar tf` 确认 `wildport/` 全量入包、3.20.0-fix17/3.20.0-fix18/3.20.0-fix19 各自部署（mods 恒一份、SHA256 一致）。**移植只到「编译通过 + 数据流按其源码接对」这一层 —— 界面尚未在游戏内验证，待用户实测。**
**3.20.0-fix23 → 3.20.0-fix27 交付（生成器界面整窗移植 AE2PatternGen + 通配样板双入口，2026-09-26）**：用户指令「另一个生成样板的 ui 按 AE2PatternGen-1.5 做，也直接先复制过来，再改再优化」＋「把你后几项打×也完成了」。① **取证**：AE2PatternGen 的界面同为 GTNH-MUI（声明 `ModularUI:1.3.1`，与已放进 `libs/` 的 `modularui-1.3.4.jar` 同一套）⇒ 可照搬；核对了其 GUI 清单、GUI id（**101 生成器 / 102 存储**）与窗口工厂 `GuiPatternGen.createWindow(buildContext, 手持物品)`。② **整树搬运**：`apgport/` **65 文件 / 9,983 行**（gui / filter / recipe / encoder / storage / network / config / util / command），每份文件头保留 **MIT** 来源声明；`ApgStubs` 收口其 proxy 三处调用（关闭屏幕实现、存储/详情面板记 WARN）；**又拦下一个启动崩溃级缺陷**：其 `NetworkHandler` 通道名原为 `MyMod.MODID`，与我们的 `ModNetwork` 重名 ⇒ 改 `_apg` 独立通道。③ **接线**：`CommonProxy` 注册其 `GuiHandler`（101/102）并调用 `NetworkHandler.init()`（成功/失败都留日志）；生成器物品右键打开其窗口。④ **行为改成我们的**：`PatternGenerationService.generateAndStore` 不再**消耗 AE2 空白样板**、不再写**虚拟仓储**，产物**进背包**（放不下掉脚下），聊天栏与日志给全量计数。⑤ **通配样板双入口**：直接右键 = Wild 界面；**Shift+右键** = 四页签 MUI2 编辑器（**内置电路 1~24**、**不消耗物品**）——旧编辑器不再是"无入口死代码"。⑥ **写回反馈**：写回我们的 NBT 后 `pushToWild` + 聊天提示"关掉重开即可看到"。⑦ **文档同步**：CHANGELOG 记录(36)、MOD_MAP（apgport 逐类清单 + 三入口）、THIRD_PARTY_NOTES（AE2PatternGen 由"核心改编"扩写为"核心改编 + 整窗搬运"台账）、README 中英（并修掉两处**停在 3.20.0-fix9** 的版本失真）、指南页中英各两页（生成器界面来源 + 通配双入口）。⑧ 版本 3.20.0-fix20→3.20.0-fix27 逐步部署，`mods` 恒一份、SHA256 一致；`jar tf` 确认 `wildport/`、`apgport/` 与四份指南资源入包。**待用户实测**：生成器产物进背包且不扣空白样板、Shift+右键的电路/不消耗物品、Wild 界面的加号与保存回执。
- [x] 2026-09-26 | 工具：DeepSeek Harness（DSH Web GUI）| 模型：DeepSeek-V4.1-Flash：**3.20.0-fix10 完整交付（智能通配样板，2026-09-26）**：① 物品与数据模型（`wildcard/ItemSmartWildcardPattern`（配方=AE2 空白样板）、`SmartWildcardState`、`SmartWildcardExpander`：索引期展开 + `smart_wildcard_expand_cap`（默认 512）+ LRU 缓存 + 超限 WARN）；② **三族样板仓接管，全部零反射**（AE2 `DualityInterface.addToCraftingList`；GT `MTEHatchCraftingInputME` 与 GTNL `SuperCraftingInputHatchME`：`PatternSlot` 子类 + 内部类 accessor + 四处注入，用 `shouldBeCached()→false` 取代参考实现那个字段已不存在的死反射；PH `PatternDualInputHatch` 一处注入即覆盖 PH 22069/MK.II/我们 MK.III）；③ M2（`ContainerSmartWildcard` + 四页 `GuiSmartWildcard` + `SmartWildcardRecipeDeriver` + `SmartWildcardRulesPacket` 服务端写回 + `MixinGuiOverlayButton` 三处接管，加号在 GT 处理配方上也可点）；④ M3（`SmartWildcardCircuit` 走 `IConfigurationCircuitSupport.getCircuitSlot()` + `GTUtility.getIntegratedCircuit()`，**绕开 MUI2 编译边界**；三族索引期自动写入，优先级 样板自带 > 槽位 > 整机）。**未实现**：MUI2 槽位上的 Shift+中键手势（等价路径 = 右键样板的「电路」页）。构建 `BUILD SUCCESSFUL`，产物 `AE2-QoL-3.20.0-fix10.jar`（1,266,252 字节，SHA256 `8942AF5C…`）。
- [x] 2026-09-26 | 工具：DeepSeek Harness（DSH Web GUI）| 模型：DeepSeek-V4.1-Flash：**3.20.0-fix10 M1：智能通配样板（进行中）**。
  1. 前置调研：两个参考模组（AE2PatternGen = 批量产具体样板；Wildcard Pattern = 单张通配样板）源码级取证，
     报告归档 `docs/research/wildcardpattern-forensics.md`；**关键更正**：参考实现是“索引期展开成 N 张普通样板”
     而非动态匹配，并需配套 GT `PatternSlot` 子类化 / `DualityInterface.addToCraftingList` 截胡 / `PatternMultiplierHelper` 处理。
  2. 与用户确认需求 12 项（新物品、一张盖一类、NEI 加号一步到位、矿辞+配方模板双判定、每张样板独立黑白名单、
     电路优先级“样板自带 > 槽位 > 整机”、覆盖五种总成、最小闭环优先、展开上限 512 可配）。
  3. M1 交付：`wildcard/SmartWildcardState`（规则/黑白名单/自带电路/自带不消耗物品/修订号，模板留原生 in/out）、
     `wildcard/SmartWildcardExpander`（材料配对展开 + 上限 + LRU 缓存 + 超限 WARN）、
     `wildcard/ItemSmartWildcardPattern`（继承 AE2 `ItemEncodedPattern`）、`MixinDualityInterface.addToCraftingList` 注入、
     `/ae2qof wildcard [矿辞前缀]` 自测命令、`Config.smart_wildcard_expand_cap`（默认 512）。
  4. 验证：`BUILD SUCCESSFUL`（`GRADLE_EXIT=0`）；`wildcard/` 下 7 个类入包；编译期修了两处（long→int 收窄、局部变量重名）。
  5. **未交付**：GT 样板仓接管、GTNL 超级总成接管、M2（可视化界面 + NEI 加号）、M3（每槽电路）、M4（文档/指南/版本收口）。
  6. 续做记录：**PH 族接管已完成**（`mixin/ph/MixinPatternDualInputHatchWildcard`，注入 PH 基类 ⇒ 同时覆盖 PH 22069/MK.II 22179 与我们的 MK.III 32108；`@Shadow public abstract boolean isActive()` 走 PH 自己声明的方法），并把 `SmartWildcardExpander` 取前缀改用 GT `OrePrefixes.detectPrefix`；同时同步了根目录与 src 两份 mixin 配置。编译均通过，未部署。
- [x] 2026-09-26 | 工具：DeepSeek Harness（DSH Web GUI）| 模型：DeepSeek-V4.1-Flash：**3.20.0-fix9：智能倍增单次推送上限改可配 + 修 3.20.0-fix8 诊断误报**（用户实测确认 3.20.0-fix8 已生效，随后反馈"几万几万一发"）。
  1. 定性：`MixinCraftingCPUCluster` 的功率钳制**显式封顶 4096 轮**（注释原文），是 #51（O(P) 探测）与
     #73（1T 订单客户端被淹没）的修复产物 ⇒ "几万几万"= 4096 × 样板每轮产出 ⇒ **设计如此**，不改分批语义。
  2. 新增 `Config.smartDoublingPushCap`（键 `smart_doubling_push_cap`，默认 4096，1..MAX）：javadoc/读/写/
     `applySetting` 全通；写文件用**重载**保持既有 5 处调用签名不变；CPU 侧硬编码 4096 改为读该字段。
  3. GUI 配置页新增输入框（含范围标签）、`/ae2qof status` 输出、`joinStatus` 改 varargs。
  4. 修误报：`SET(false)` 时清除"期望开启"登记（否则关闭后 5 分钟内 CPU 仍会误报"服务端开关仍为 false"，实测出现过）。
  5. 指南两语言同步（`smart_doubling.md` 配置表 + 两 `index.md` 各一行）。
  6. 验证：`BUILD SUCCESSFUL`（`GRADLE_EXIT=0`）；`AE2-QoL-3.20.0-fix9.jar`（1192155 字节，SHA256 `8DB5EBBC…`）；
     入包核对 `Config`/`GuiConfigScreen`/`CommandAe2QoL`/`SmartDoublingTogglePacket` 均在，版本号 3.20.0-fix9。
- [x] 2026-09-26 | 工具：DeepSeek Harness（DSH Web GUI）| 模型：DeepSeek-V4.1-Flash：**3.20.0-fix8：修「智能倍增在专用服务器上不生效」**（用户：云服务器上开关能勾住、合成仍一次一轮；同 jar 单人正常）。
  1. 阶段 0 逐条排除：服务端同版本/配置 0/其它功能正常/开关显示保持 ⇒ 收窄到"服务端看到的开关是 false"。
  2. 阶段 1 先证伪两条：`javap -v` 扫全链**无客户端类引用**（推翻 NoClassDefFoundError 说）；反射目标
     `finalOutput/diagnostics/tasks/workableTasks/getServerTick/TaskProgress.*` **全部命中**且无 `@SideOnly`
     （推翻"反射失败降级"说）。
  3. 真根因：三处开关 mixin（GTNL/GT/PH）在 **client 段**，其 `BooleanSyncValue.allowC2S()` 要求服务端
     **存在同名同步处理器**（MUI2 面板双端各构建一次才注册）；专用服务端没有该注入 ⇒ 写入被丢弃
     （`PanelSyncManager.receiveWidgetUpdate` 的 WARN 分支，以及两条**完全静默**的更早分支——
     与"服务端日志里找不到相关行"吻合）⇒ 服务端 `ae2qol$smartDoubling` 恒 false ⇒ `hasSmartDoublingTask`
     返回 false ⇒ 静默原版一次一轮。单人正常 = 同一客户端 JVM 里该 mixin 也变换了类。
  4. 修复：`SmartDoublingTogglePacket` 扩为容器/**坐标设置**/**坐标查询**三模式（服务端按坐标重定位 MTE、
     校验 `ISmartDoublingMedium`、写入 + `markDirty`）；新增 `SmartDoublingStatePacket`（S2C 权威回读，
     写回客户端机器对象供界面显示）；三处客户端 mixin 去掉 `allowC2S` 改发坐标包 + 打开时查询一次；
     补"应用 INFO / 目标非法 WARN / CPU 侧期望窗口 WARN"三层诊断（正常零噪声）。
  5. 验证：`BUILD SUCCESSFUL`（`GRADLE_EXIT=0`）；`AE2-QoL-3.20.0-fix8.jar`（1190908 字节，SHA256 `B5A4E791…`）；
     新包类与四个 mixin 均已入包。待服务器验收 4 项（日志有"开关 = true"行 / 重启后仍勾住 / 一次进 N 轮材料 / 单人回归）。
- [x] 2026-09-26 | 工具：DeepSeek Harness（DSH Web GUI）| 模型：DeepSeek-V4.1-Flash：**3.20.0-fix7：修行内名称空白 + 发信器数量改不动**（用户实机截图报障）。
  1. 取证顺序（值得复用）：先用 `javap -c` 反编译**自己构建的** `EmitterRow` 证明 `write/read` 对称、
     `ByteBufUtils` 成对 ⇒ **先排除传输层**；再读 MUI2 源码。
  2. 根因①：`ButtonWidget extends SingleChildWidget`，`SingleChildWidget.child()` 会
     `this.child.dispose()` 后替换 ⇒ 按钮里"名称 + 数值"两个子控件时**名称被扔掉** ⇒ 名称列空白。
  3. 根因②：按钮内的文本会吞点击（本仓 `ph.PatternWindowWidgets.NonInteractiveText` 同坑）⇒
     点行打不开编辑 ⇒ 未选中 ⇒ 数量改不动。
  4. 根因③：`appeng.api.config.LevelType` 常量是 `ITEM_LEVEL`/`ENERGY_LEVEL`（无 `ITEM`/`FLUID`/`ENERGY`）
     ⇒ `typeLabel` 等值比较恒落 unknown ⇒ 永远"未知"（3.20.0-fix4 用首字母才没暴露）。
  5. 修复：行改为「名称按钮 + 数值按钮 + 高亮 + 传送」，文字全走 `overlay(IKey)`（已验证路径且不挡点击），
     各自独立 `InteractionSyncHandler`；`typeLabel` 改前缀匹配。
  6. 验证：`BUILD SUCCESSFUL`（`GRADLE_EXIT=0`）；`AE2-QoL-3.20.0-fix7.jar`（1183439 字节，SHA256 `09BDD665…`）。
- [x] 2026-09-26 | 工具：DeepSeek Harness（DSH Web GUI）| 模型：DeepSeek-V4.1-Flash：**3.20.0-fix6：覆盖板列表改为只看本终端所连网络**（用户拍板，记录 (26) 遗留项）。
  1. 改动：`CoverRegistry.getAll()` → `getByNetwork(terminal.getNetworkId())`（与该方法注释的设计意图对齐；
     终端未绑网络时 `getByNetwork("")` 仍返回全部，此路径行为不变）。
  2. 新增 `IntSyncValue`（`sm_terminal_covers_hidden`）：被过滤数量 S2C，空列表显示
     「本终端所连网络下没有覆盖板（另有 N 个属于其他网络，已隐藏）」，避免"覆盖板不见了"无法定性。
  3. 扫描逻辑收拢进 `CoverScan` 内部类（行与隐藏计数共用一次扫描 + 20 tick 节流）。
  4. 验证：`BUILD SUCCESSFUL`（`GRADLE_EXIT=0`）；产物 `AE2-QoL-3.20.0-fix6.jar`（1183287 字节，SHA256 `74BBBA2A…`）。
     待验收 3 项：只显示本网络 / 空列表带数字说明 / 邻接直连仍显示全部。
- [x] 2026-09-26 | 工具：DeepSeek Harness（DSH Web GUI）| 模型：DeepSeek-V4.1-Flash：**3.20.0-fix5：库存统计终端 —— 行内高亮/传送 + UI 优化 + 汉化**（用户：「再优化一下 ui，增加一个高亮和传送，可以参考我们的自适配能源终端的高亮和传送，然后汉化有点问题」）。
  1. 阶段 0 侦察：`gt.blockmachines.stock_monitor_terminal.name` 在 zh/en **都缺**（自适应终端有、所以它是中文）；
     自适应终端的高亮/传送语义（C2S 包 → 服务端会话/团队鉴权 → `WirelessHighlightPacket` + 200 tick 清除；
     传送用匿名 `Teleporter`）；文档里两条老坑（`keyBindSneak` 判 Shift 恒 false、`new Teleporter(world)` 找/建下界门）。
  2. 用户拍板 6 项：方块级高亮 10 秒 / 跨维度传送 + 安全落点 / 沿用团队+会话鉴权 / 行内两个独立按钮 /
     UI 四项（左对齐、中文类型与模式、悬停 tooltip、标题配色）/ 汉化三类。
  3. 实现：新增 `network/StockMonitorActionPacket`（只收坐标，服务端重新解析目标真实性 + 会话 + BUILD 权限后才执行）；
     终端本体加会话集合与 `resolveGrid`/`hasBuildPermission`（从 GUI 下移，供网络包复用）+ `getLocalName()` 覆写 +
     `onPostTick` 推进高亮清除队列（没装自适应终端时高亮也会按时消失）；GUI 重写行布局与中文标签；lang 新增 26 键。
  4. 编译期修正：`ThresholdMode` 常量实为 `BELOW_THRESHOLD_RUN`/`ABOVE_THRESHOLD_RUN`（先猜错、编译立刻报出）。
  5. 验证：`BUILD SUCCESSFUL`（`GRADLE_EXIT=0`）；产物 `AE2-QoL-3.20.0-fix5.jar`（1180817 字节，SHA256 `5590DCC0…`）；
     新包类与 GUI 内部类均已入包。**待游戏内验收 5 项**。
  6. 未决策项：覆盖板列表仍列全服所有覆盖板（`getAll()`），与 `getByNetwork()` 注释"只显示同网络"不一致；
     本次未改显示范围，等用户拍板。
- [x] 2026-09-26 | 工具：DeepSeek Harness（DSH Web GUI）| 模型：DeepSeek-V4.1-Flash：**3.20.0-fix3：修库存统计终端（32107）GUI 只有两行标题、读不到库存**（用户报「打开无法连接 AE / 没有 nexus 的连接 UI / 连不上 AE / 无法实时修改」）。
  1. 阶段 0 定性：坏的**只有终端**（覆盖板自身 GUI 用户确认可用）；终端**自始至终不能用**；Nexus 1.0.2 已装且自身可用、
     编译依赖与实例 jar 逐字节一致、`WirelessSelectionPanel.build` 签名与设计一致、日志无任何异常。
  2. 根因 1：控件建在 `if (isServer)` 之后，而 **MUI2 面板双端各构建一次、渲染的是客户端那棵树** ⇒ 客户端上
     连接状态/连接按钮/两个列表全都不存在（只剩标题与两个区块标题，与用户现象逐字对应）。
  3. 根因 2（隐藏）：`Grid.getMachines()` 返回的是 **IGridNode** 集合
     （`IMachineSet extends IReadOnlyCollection<IGridNode>`，用实例 AE2 jar 核对），
     旧代码对节点做 `instanceof PartLevelEmitter` 永不匹配 ⇒ 发信器列表恒空。
  4. 附带静态自查：`RowCache` 以 `Long.MIN_VALUE` 作哨兵会让 `now - lastTick` 溢出成负 ⇒ 首次调用永不重算。
  5. 修复：结构双端一致 + `GenericListSyncHandler`/`DynamicSyncedWidget` 快照渲染（范式分别取自**覆盖板 GUI**
     与 **Nexus 自身面板**）+ 可滚动列表（取消 5 行上限）+ 编辑值全走 SyncValue（权限校验在服务端 setter）+
     新增 Nexus 缺失回退面板 `StockMonitorTerminalNetworkPanel`；**未触碰覆盖板任何文件**。
  6. 验证：`BUILD SUCCESSFUL`（无管道取码 `GRADLE_EXIT=0`）；产物 `AE2-QoL-3.20.0-fix3.jar`
     （1167679 字节，SHA256 `85BB3AE7…`）；新类与内部类均已入包。**待游戏内验收 4 项**（见 CHANGELOG 记录 (25) 第四节）。
  7. 教训已写入 skill 第 21/22 条（MUI2 双端构建；AE2 `getMachines` 返回节点 + 精确类名查表）。
- [x] 2026-09-26 | 工具：DeepSeek Harness（DSH Web GUI）| 模型：DeepSeek-V4.1-Flash：**3.20.0-fix2：修 GuideNH 指南页图标/物品 ID 写错（5 页 × 中英 = 10 个文件，纯资源修正）**。
  1. 现象：启动日志 4 条 `[GuideNH] [NavigationUtil] Couldn't find icon item ae2_qof:...`
     （万能维护仓 / 自适应电网 / 无线 EU 电网 / 库存统计终端 各一条），指南页图标空白。
  2. 根因：`icon:`/`item_ids:` 写的是凭想象拼的名字；这些机器是 **GT 机器**，真实注册名是
     `gregtech:gt.blockmachines` + meta（即 MTE ID）⇒ `ae2_qof:<机器名>` 不存在。
     解析链核实：`Frontmatter.parseIconEntryString` → `IdUtils.parseItemRef`（`modid:name:meta` + 可选 `:{SNBT}`）
     → `NavigationUtil.resolveItemStack`（`Item.itemRegistry.getObject`）。
  3. 修正：32000 / 32102–32107 / 32110 / 32111 全部改用 `gregtech:gt.blockmachines:<id>`；
     并修了**不报错**的第 5 页（AE2 切割刀 → `appliedenergistics2:item.ToolCertusQuartzCuttingKnife`，
     依据 `ItemFeatureHandler` 的 `"item." + name` 与 `FeatureNameExtractor` 的 Quartz→CertusQuartz 替换）。
  4. 全量审计：16 页 × 2 语言的**所有** `icon`/`item_ids` 与本模组注册名逐一对照；解包 grep 确认包内已无旧 ID。
  5. 产物 `build/libs/AE2-QoL-3.20.0-fix2.jar`（1152731 字节，SHA256 `3B7189EF…`），构建 exit 0。
  6. 待办：游戏内确认那 4 条 ERROR 消失；**3.20.0-fix2 未部署**（纯资源修正，需换 jar + 重启才生效）。
- [x] 2026-09-26 | 工具：DeepSeek Harness（DSH Web GUI）| 模型：DeepSeek-V4.1-Flash：**新增「编程样板输入总成 MK.III」（3.20.0，ProgrammableHatches 可选依赖，144 样板槽）——代码完成、构建通过、产物自检通过；游戏内验收待用户配合，部署尚未进行**。
  1. **需求确认（7 项产品决策全部由用户拍板）**：144 样板槽；样板窗为 9 列 × 9 可见行的**可滚动网格**（覆盖 16 行）；
     屏幕基线 1920×1080 + GUI 缩放 4；输入结构与 MK.II 一致（每缓冲 32 物品 + 32 流体，24 个隔离缓冲）；
     配方 + 进 AE2 QoL 创造标签页；中英名「编程样板输入总成 MK.III」；不做 NBT 迁移；MTE ID **32108**；版本 **3.20.0**。
  2. **只读取证结论**：实例 `programmablehatches-0.2.0p24.jar` 与 `libs/` 编译依赖 SHA256 完全一致（`77470645…`）；
     PH 的容量**写死在 4 个数组长度里**（`javap -c`：两个构造器各 4 次 `bipush 36`，类内循环全走 `pattern.length`）⇒ 换数组＝换容量；
     AE2 的 `InterfaceTerminalRegistry` 与 `Grid.getMachines(Class)` 按**精确类名**查表 ⇒ 必须注册 `Inst.class`；
     AE2 `GuiInterfaceTerminal.VIEW_WIDTH=174` ⇒ 每行最多 9 格、行数不限（条目逐行做可见性判断，故 16 行可滚到底）；
     MUI2 **2.3.88（编译）与 2.3.91（运行）**的 `widget.ScrollWidget` / `scroll.VerticalScrollData` 同名同包；
     运行时 Mixin（UniMixins 0.3.1）含 `AccessorType.FIELD_SETTER`。
  3. **实现**：新增 `ph/MTEPatternCraftingBufferMKIII`、`ph/PatternWindowWidgets`、`ph/PhIntegration`、
     `mixin/ph/MixinPatternDualInputHatchAccess`；改动 `CommonProxy`（init 调用注册）、`AE2QoLCreativeTab`（创造页追加）、
     `mixins.ae2_qof.json` **两份**（通用 14 + client 16 = 30）、中英 lang、版本号两处。**未改动 PH 本体**
     （PH 自己的总成 22069 / MK.II 22179 / 仅物品版仍是 36 槽）。
  4. **本轮坑位**：PH 的 `loadNBTData` 有 `if (multiplier.length < 36) multiplier = new int[36];`，新机器首次读档必缩回 36
     ⇒ 必须 `super` 之后重新补齐 4 个数组；`pattern` 只能「长度不符才重建 + `System.arraycopy` 搬运」；
     `newMetaEntity` 必须返回我们自己的 `Inst`（照抄 PH 会退回 36 槽）；`getStackForm` 必须覆写（模板实例 base 为 null 会 NPE，
     与库存统计终端同一个坑）；`ItemDrawable` 在 `com.cleanroommc.modularui.drawable`（不是 `api.drawable`，首次编译即报此处）。
  5. **验证（已完成部分）**：构建 `BUILD SUCCESSFUL`（exit 0、无管道取码）；产物 `build/libs/AE2-QoL-3.20.0.jar`
     1152357 字节 / SHA256 `F85883A8CF09ED073C44415797089396D2B0210A5636965C16E2C202EAA6EFDD`；
     新类（4 + `$Inst` + `$1` + 3 个窗口部件）全部入包；**PH/MUI2/GT 的类未被打包**；包内 `mixins.ae2_qof.json` 含新条目
     （解包到临时目录核对）；字节码核对 `PhIntegration.register()` 首条指令即 `Loader.isModLoaded`、MTE 经 `invokeinterface` 走 accessor。
  6. **3.20.0 实测失败 → 3.20.0-fix1 修正**（用户报「没找到这个物品」）：3.20.0 里可选依赖守卫把 PH 的 **modid**
     误写成它的**包名前缀** `proghatches`（真实值是 `programmablehatches`），守卫恒假 ⇒ 物品从未注册且**无任何日志**。
     证据：日志有 `[AE2QoL] GuideNH guide registered`（init 确实跑过）、无「已注册」也无「注册失败」（卡在守卫第一句）、
     `mixin/programmablehatches: Mixing ph.MixinPatternDualInputHatchAccess ... into ...PatternDualInputHatch`（**mixin 应用成功**，
     排除 mixin 问题）。修复：真实 modid + 「关键类可解析」第二道判据 + 三条分支各打一行日志。
     产物 `build/libs/AE2-QoL-3.20.0-fix1.jar`（SHA256 `D0F00177…`）已部署，有缺陷的 3.20.0 改名 `-modid-bug` 入备份。
     教训已写入 skill 第 18/19 条（可选依赖只能取 `@Mod`/`mcmod.info` 的真实 modid；跳过分支必须留日志）。
  7. **实测通过**（用户实机，2026-09-26）：「样板确实扩充了没问题」。日志证据：`ae2_qof(AE2 QoL:3.20.0-fix1)`、
     `Mixing ph.MixinPatternDualInputHatchAccess ... into ...PatternDualInputHatch`、
     **`[AE2QoL] PH 编程样板输入总成 MK.III 已注册：id=32108，样板槽=144（16 行 × 9 列）`**、物品中文名正常；
     全日志无新类异常。未逐项复测的 4 项见 `CHANGELOG.md` 记录 (23) 第六节（不声明未取证项为已验证）。
- [x] 2026-09-25 | 工具：DeepSeek Harness | 模型：DeepSeek-V4.1-Flash：**用户报障三问题定位与修复（fix50 / fix51 / fix52），全部代码完成并构建验证，均待实机实测**。
  1. **fix50｜万能维护仓电路板槽放不进任何物品**：根因是 GT 5.09.54 新接通 MTE 物品校验链
     （`MTEItemStackHandler.isItemValid` → `MTEHatchMaintenance.func_94041_b` → `IsAutoMaintenanceInput`），
     本仓恒以 `aAuto=false` 构造导致槽位 0 对一切物品返回 `false`（5.09.52 无此链，故 b1 可用）。
     修复：`hatch/AE2MaintenanceHatchUniversal.java` 新增 `func_94041_b` 覆写（**SRG 名**），
     只对电路板槽放行各电压电路板。产物 `build/libs/AE2-QoL-3.19.0-fix50.jar`，commit `cfc146a`。
  2. **fix51｜IO 端口搬不出无限磁盘的流体**：根因在 **AE2 上游** `TileIOPort.getInv`——
     它在 `AEStackTypeRegistry.getAllTypes()` 里取到第一个匹配通道就 `break`，
     多通道元件（内置无限磁盘）因此只搬一个通道；单通道流体元件的唯一匹配恰好是流体，所以能搬。
     修复：`mixin/ae/MixinTileIOPort.java` 新增 `tickingRequest` RETURN 注入，按相同顺序枚举通道、
     跳过索引 0，对剩余通道用 AE2 自身 `transferContents` 补搬（**反射**，因其返回私有内部类）。
     commit `5300e61`。
  3. **fix52｜世界里键无存量+有样板不弹下单页**：根因是 **AE2 包处理器运行在网络线程**，
     在其中替换 `player.openContainer`／开界面不生效；NEI 面板中键路径一直归队服务端 tick 线程
     （实测可用），两条路径共用同一开界面方法，差异只有线程。修复：世界中键也归队 + 不再 `cancel()`；
     并把 `hasNetworkStock` 的异常兜底由「当作有存量」改为「当作无存量」+ 警告，消除静默失效。
     产物 `build/libs/AE2-QoL-3.19.0-fix52.jar`。
  **三个问题的根因链、证据、影响面与验证步骤见根目录 `CHANGELOG.md` 的 (13)(14)(15) 三节。**

- [x] 2026-09-25 | 工具：DeepSeek Harness | 模型：DeepSeek-V4.1-Flash：**接力文档与仓库真实状态对齐（仅文档，未动业务代码）**。
  背景：本文档长期停留在 fix49 开工前——写"未提交、未推送"、起点 `ffe946a`、基线 beta-1；
  实测 `git log` 显示 `63153ed fix47`、`d783448 fix48`、`223c8c5 fix49` **均已提交且与 origin/master 同步**，
  工作树干净，`build/libs/AE2-QoL-3.19.0-fix49.jar` 已产出，`libs/` 与 `dependencies.gradle` 均已是 b3 版本。
  更正项：①第一节元数据改为 DSH / DeepSeek-V4.1-Flash、起点 `223c8c5`；
  ②第二节基线改 `2.9.0-beta-3` / `3.19.0-fix49`；③第四节把 fix47/48/49 从"未提交"改为"已提交"，只保留真实未完成的实测项；
  ④第六节第 8 条的 `build_compile*.log` 约束按"已随 fix47 清理"的事实改写；
  ⑤第六节第 2 条的测试实例路径补上 b3 实例 `GT_New_Horizons_2.9.0-beta-3_Java_17-26`（fix48 后的基线实例），旧 b1 实例保留原样。
  同步修正的其它文档见本文档第九节末尾清单。
  **重要事实（如实登记，不重写历史）**：fix42~fix46 的各项改动（Tooltip 单入口、覆盖板堆叠 64、
  v7 材质方案 B、fix46 透明修复）**没有各自独立 commit**，而是与 fix47 一起并入 `63153ed`，
  与"一个功能/bug 一个 commit、代码与文档与版本号同 commit"的约定不符；本轮不拆分既有提交。

- [x] 2026-09-20 | 工具：Codex | 模型：GPT-5：**fix48 MTE ID 让位 fissionevolved + 旧存档自动迁移 + 基线切 290b3**。
- [x] 2026-09-21 | 工具：Codex | 模型：GPT-5：**fix49 依赖全量对齐 290b3 实机版本**。
  背景：fix48 只切了文档基线，编译依赖仍是 beta-1 时代（AE2 977、GT 5.09.52、NEI 2.8.19 等），
  属"能跑但未对齐"。本轮将 13 项依赖全部升到 b3 实机版本（AE2→1050、GT→5.09.54.133、
  NEI→2.8.130、AE2FC→1.5.106、ModularUI2→2.3.88、GTNL→pre3、ProgrammableHatches→p24、
  GuideNH→1.3.29、NotEnoughEnergistics→1.7.41、BetterQuesting→3.8.84、ThaumicEnergistics→1.7.60、Avaritia→1.99；
  StructureLib 本就一致），本地 jar 放入 `libs/` 并更新 `dependencies.gradle`。
  **升级后编译期暴露 6 处真实 API 断裂并全部修复**：
  ① AE2 1050 将 `BlockIOPort.getRenderer()` 返回类型收窄为 `RenderIOPort` →
  `RenderBlockExIOPort`/`RenderBlockQuestDetector` 改继承 `RenderIOPort`，
  但渲染仍走 `BaseBlockRender` 通用路径保持既有外观（注意 `TileQuestDetector` 继承
  `AENetworkTile` 而非 `TileIOPort`，不可套用 IO 端口专用逻辑）；
  ② AE2 1050 移除 `ContainerPatternTerm.outputSlotsClient` →
  `ClientProxy.applyClientSwap` 改为反射取私有 `outputs` 后直接 `putAEStackInSlot`；
  ③ AE2 1050 将 `IInterfaceViewable.getNameSuffix()` 由 `String` 改为 `IChatComponent` →
  `ContainerMergedTerminal` 新增 `serializeSuffix`（对齐 AE2 `ContainerInterfaceTerminal` 做法）。
  验证：compileJava/build（Java17、offline）均 SUCCESS；`gradlew dependencies` 确认解析到 b3 版本；
  `Unable to locate obfuscation mapping` 警告数与升级前一致（27 条，既有现象）。
  版本同步 `3.19.0-fix49`。

  b3 日志实据：`MetaTileEntity id 32101/32100 is already occupied!`，占用者为 fissionevolved
  的裂变反应堆控制器/终极宇宙毁灭发电机控制器（其 `Config.java` 默认值即 32100/32101）。
  两个终端在 b3 的 `metatileentity.csv`（4606 条）中查无，即从未注册成功。
  处理：自适应电网终端 32100→**32106**、库存统计终端 32101→**32107**；
  依据 b3 全表核对空闲，且与 32102~32105、32110/32111 连成整块，避开 GTNL 写死的 32301~32331/32350~32377。
  **关键**：GT 存档只存 MTE 数字 ID，直接换号会让旧存档终端被 fission 读取并丢失配置
  （`ae2qolNF` 频率/`ae2qolVT` 电压/`ae2qolHT*`+`ae2qolHA*` 配对表 → 表现为终端消失、频率丢失、全基地子仓解绑）。
  故新增 `mixin/gt/MixinBaseMetaTileEntityIdMigration`：注入 `setInitialValuesAsNBT` HEAD，
  仅当 `mID` 为 32100/32101 **且** NBT 含本模组专属键（`ae2qolNO`/`ae2qolNF`/`ae2qolVT`）时改写为新号；
  fission 写的是 `Fission*` 前缀，互不相交，不会误迁移。
  影响面以逐区块 NBT 解析核实：b3 `World` 有 1 台 32100（主世界 49,29,44）、0 台 32101；
  两存档均无携带旧 ID 的终端**物品**，无需处理物品栏/箱子/AE 残留。
  完整构建通过；解包核对新 Mixin 已入包且 Minecraft 成员引用已重混淆（`func_74762_e`/`func_74768_a`/`func_74764_b`）；
  迁移前已备份存档 `World_bak_before_id_migration`（445 MB）。版本同步 `3.19.0-fix48`，基线切到 `2.9.0-beta-3`。

- [x] 2026-09-20 | 工具：Codex | 模型：GPT-5：**fix47 世界中键取物「可合成即打开下单页」**。
  用户需求：世界里对着方块按中键时，网络没存量但有合成样板 → 打开 AE2「要合成多少个」界面。
  新增 `mixin/ae/MixinPacketPickBlock`（注入 `PacketPickBlock.serverPacketData` HEAD，`remap=false`），
  判定顺序「能不管就不管」：解析不出物品/背包已有/无可用无线终端/网络还有存量 一律放行原版，
  仅「没存量 + 有样板」才接管并 `cancel()`；被点物品经反射读 `pickedBlock` 私有字段。
  开界面逻辑抽为 `ServerTerminalHelper.openCraftAmountIfCraftable(...)`，与 NEI 中键下单 `RequestCraftingPacket` 共用；
  另加 `ServerTerminalHelper.hasNetworkStock(...)`（只 SIMULATE、不经耗电判定）。
  终端查找顺序对齐 AE2 原版（Baubles 优先）+ 饰品栏槽位换算 `100012 + i`，
  开界面槽位取已解析终端自身的 `getInventorySlot()`，保证校验与操作是同一终端；
  已在该界面时不重复打开（防连点清空已填数量）。
  已核对 FML `FMLEventChannel.fireRead` 直接 post 事件，与原版同上下文，故不额外归队线程。
  完整构建通过；解包产物核对新 Mixin 已入包且 Minecraft 成员引用已重混淆
  （`field_71071_by`/`field_70462_a`/`func_77969_a`/`func_77970_a`）。版本同步 `3.19.0-fix47`。

- [x] 2026-09-19 | 工具：Codex | 模型：GPT-5：**fix46 修复方案 B「装包后机器透明」**。
  用户部署 fix45 + 完整资源包后机器变透明。日志证据：25 张 `getIcon HIT ... UV=[0.0,0.0]-[0.0,0.0]`，
  即 sprite 从未装订进图集（尺寸 0×0）。根因是 `MixinTextureMap` 的「只注册一次」静态开关——
  `registerIcons()` 每次都会先 clear 清单，而方块图集启动期会多次执行该方法，
  导致真正装载的那一轮没有这 25 条。修复：删除该开关改为每次补注册；`ModTextures` 增加退化 UV
  兜底（全 0 回退 GT 机箱），兜底图标多级取值保证不为 null。
  版本同步 `3.19.0-fix46`，完整构建通过。资源包本身已验证无误（25 张 16×16 全不透明）。

- [x] 2026-09-19 | 工具：Codex | 模型：GPT-5：**fix45 材质方案 B 落地 + NEI 捕获修复 + 维护仓回归修复**。
  ① 新增 `client/MixinTextureMap`，在原版方块图集 `registerIcons()` 尾部补注册 25 张 v7 路径，并把图集图标回填到 `ModTextures.registerBaked(...)`；
  ② `ModTextures` 渲染端优先读取 Mixin 回填图标，旧 stitch 事件通道只保留兼容；反射解析 MCP/SRG 成员名，降低生产环境静默挂空风险；
  ③ `AE2MaintenanceHatchUniversal` 删除无条件 `OVERLAY_AUTOMAINTENANCE` 覆层，恢复 GT 发光/启用状态逻辑；v7 关闭或资源不可达时完全回退 GT 默认；
  ④ `MixinGuiRecipe` 同时注入 MCP 名 `updateScreen` 与 SRG 名 `func_73876_c`，修复生产环境 NEI 当前配方捕获挂空；
  ⑤ 版本号与 `mcmod.info` 同步 `3.19.0-fix45`，完整离线构建通过。
  产物：`build/libs/AE2-QoL-3.19.0-fix45.jar`（1,119,638 字节，2026-09-19 14:32）。
  配套资源包：完整 25 张 `AE2QoL-v7-resourcepack.zip`；旧 overlay-test 包不再是方案 B 判断依据。
  待用户实测：加包/不加包、`v7_textures=auto/on/off`、维护仓发光与启用状态、8 台分面贴图。**未提交、未推送；未部署。**

- [x] 2026-09-19 | 工具：CloseCode（DoCode Platform）：**v7 材质 8 轮排查定案 + 万能维护仓首成功**。
  ① 定位根因：GT `registerIcon` 对自定义新路径**恒返回 missingno**（25 张不同贴图 UV 完全相同，UV 宽 0.0039≈1/16px@4096 的证据），换命名空间/换注册时机均无效；
  ② 确认唯一可行机制 = 复用 GT 已有路径 + 资源包**同名覆盖**（对标 Modernity-GTNH）；
  ③ 万能维护仓改用覆层方案（`builder().addIcon().extFacing().build()`），**v7 图案首次成功渲染**；
  ④ 新增 `util/ModTextures`（重写为 StitchedContainer）、`client/render/V7TextureStitchHandler`、删除死代码 `ClientTextureRegistry`；`Config` 新增 `v7_textures`（auto/on/off）；`CommonProxy.postInit` 接入资源判定；
  ⑤ 产出 `docs/v7-材质方案结论档案.md`（8 条已证伪路径 + 唯一可行机制 + 环境坑位）。
  产物：`build/libs/AE2-QoL-3.19.0-fix44.jar`（1,117,273 B）、`AE2QoL-v7-overlay-test.zip`（2,733 B）。
  遗留：面位待实测确认；7 台机器未铺；方案岔路 A/B 待用户决策。**未提交、未推送。**

- [x] 2026-09-18 | Arena.ai Agent Mode / ShunCode MCP：**fix43 库存检测覆盖板堆叠 1 → 64**。本轮业务变更仅 `ItemStockMonitorCover.java` 一行；Java17 构建、发布 JAR 构造器常量/元数据检查通过；主版本、README、根日志与交接已同步。未部署、未游戏实测、未提交/推送。

- [x] 2026-09-18 | 工具：Arena.ai Agent Mode / ShunCode MCP：**fix42 Tooltip 单入口修复与文档交接完成**。只修改业务类 `client/nei/NetworkTooltipHandler.java`，移除通用入口追加及既有 1 秒去重状态。Java17 离线构建成功，59 项隔离断言通过，JAR 字节码与元数据检查完成；根 CHANGELOG、中英文 README、MOD_MAP 与本交接同步更新。产物 `build/libs/AE2-QoL-3.19.0-fix42.jar`，1,104,409 字节。**未部署、未游戏实测、未提交/推送。** 详见第十节。
- [x] 2026-09-18 | 工具：Arena.ai Agent Mode：完成 fix41 全功能静态审查与精确版本 Tooltip 调查；产出 `docs/mcp-full-function-audit-fix41.md`、`docs/mcp-tooltip-duplicate-investigation.md`。前者 A01–A19 保持开放，本轮仅按已批准的 Tooltip 方案实施。

- [x] 2026-09-18 | 工具：Codex | 模型：GPT-5：**自动上传可靠性三项修复**（`fix41`）：① 新增 `util/ProviderLocator`，供应器定位从「内存地址 ID」改为「维度+坐标+朝向」稳定标识，并随列表下发、上传时回传，解决区块重载/服务器重启后 ID 失效导致的静默失败；② 新增 `network/UploadFeedbackPacket`，目标丢失/写入被拒/无权限三种失败在聊天栏明确提示；③ 「能否接收样板」从只看第一个空槽改为遍历全部空槽，修正分类型样板槽的误判。产物 `build/libs/AE2-QoL-3.19.0-fix41.jar`（1,104,660 字节）
- [x] 2026-09-17 | 工具：Codex | 模型：GPT-5：**重做样板上传选择界面**（`fix40`）：修正 fix31 照抄 GTNH-ECO 时把映射输入框与 添加/删除/刷新/取消 按钮挤在同一行导致的互相遮挡；改为 标题/搜索/列表/操作/配方映射 五区纵向排版 + 窗口自适应（宽 280~400、行数 1~7），补上本模组自己的「配方 -> 目标机器名」映射区，新增「用选中机器」按钮一键填入选中机器名，删除支持按配方 ID 精确删单条，取消不再误改终端搜索框，上传记忆改用与自动上传查询一致的 key。产物 `build/libs/AE2-QoL-3.19.0-fix40.jar`
- [x] 2026-09-17 | 工具：Codex | 模型：GPT-5：**紧急修复 fix38 启动崩溃**：定位到崩溃由 fix32「修好」的 RFB `childDelegations` 注入引起（该补丁在 fix14 中因类型判断错误实际失效，修复后反而让 `net.minecraftforge.*` 绕过 RFB 的 ExtensibleEnumTransformer，导致 Railcraft 枚举扩展失败）；现已彻底删除该注入，发布 `3.19.0-fix39`
- [x] 2026-09-17 | 工具：Codex | 模型：GPT-5：完成阶段 3 全部可修复项（fix22~fix38，共 17 个提交）：P0-001、P1-002~P1-024、P2-025、P2-026、P2-030、P1-031、P1-032 已修复或部分处理；统一版本号为 `3.19.0-fix38`，补齐 CHANGELOG/README，同步根目录 mixin 配置；完整构建 `gradlew build --offline` 通过，产物 `build/libs/AE2-QoL-3.19.0-fix38.jar`（1,096,116 字节）
- [x] 2026-09-17 | 工具：Codex | 模型：GPT-5：F22 库存统计终端恢复可用：定位到真正根因是 MTE ID 32001 被 GT 本体 LegacyUniversalChemicalFuelEngine 占用，改用空闲 ID 32101（提交 `bb45f36`）
- [x] 2026-09-17 | 工具：Codex | 模型：GPT-5：F1 样板自动上传重构：目标名加维度坐标后缀、按样板可接纳性过滤、工作台配方独立分支；上传选择界面参考 GTNH-ECO 重做为图标卡片列表（提交 `ca4120f`、`c0f2f21`）
- [x] 2026-09-17 | 工具：Codex | 模型：GPT-5：建立跨智能体接力状态文档（本次），把质检进度、约束、待办与已知坑位固化为可交接检查点，对应文件：`docs/AGENT_CHECKPOINT.md`
- [x] 2026-09-17 | 工具：Codex | 模型：GPT-5：验证当前基线（`4364e57`）可编译通过（`gradlew compileJava` 与 `gradlew build` 均 `BUILD SUCCESSFUL`，使用 `E:\java17` + `--offline`），结论记录于本文档第十节
- [x] 2026-09-16 | 工具：Codex | 模型：GPT-5：完成阶段 2 单机实测脚本与用户实测结果回填（F1~F22 结果总表、逐项日志初判），对应文件：`docs/SINGLEPLAYER_TEST_SCRIPT.md`
- [x] 2026-09-16 | 工具：Codex | 模型：GPT-5：完成阶段 1 静态审查，输出 32 条问题清单（P0×1、P1×23、P2×8，含位置/级别/现象/复现/根因/建议/修复顺序），对应文件：`docs/STATIC_AUDIT_ISSUES.md`
- [x] 2026-09-15 | 工具：Codex | 模型：GPT-5：建立审查基线提交（未修改源码，仅固化工作树状态），对应提交：`4364e57 chore: establish pre-audit baseline`
- [x] 2026-09-07 | 工具：OpenCode | 模型：CommandCode GPT-6 Astra（历史会话）：修复合并终端流体编码为物品的 bug（`isFluidItem()` 增加 `ItemFluidDrop` 检测），对应文件：`src/main/java/com/wztwzt/ae2_qof/merged/PatternContainer.java`（提交 `9f95206`）

---

## 四、当前进行中

> 状态说明（2026-09-25 核对）：fix47、fix48、fix49 的代码**均已提交并推送**
> （`63153ed` / `d783448` / `223c8c5`），工作树干净。本节条目保留"待用户实测"性质——
> **提交不等于游戏内验收通过**。

### 4.1a **根因 L（已确认并已修，2026-09-27，3.20.0-fix40）**：原版 WildcardPattern 的 mixin 截胡我们具体样板的解码

证据（3.20.0-fix39 配对打印）：
```
配对样本（GT）：concrete@1967ead7 out=out-empty ‖ details=WildcardPreviewPatternDetails
                details.getPattern()@3dd13aa2 out=out-empty 与concrete同一对象=false ‖ details.getOutputs()[0]=铁板
```
⇒ `getPatternForItem(concrete)` 返回的**不是 AE2 的 `PatternHelper`**，而是原版模组的"轻量预览 details"
（输出恒为模板的代表输出＝铁板）。

原版 mixin（javap 实证 `com.myname.wildcardpattern.mixin.ItemEncodedPatternMixin`）：
```java
private void wildcardpattern$useLightweightPatternDetails(ItemStack stack, World world,
        CallbackInfoReturnable<ICraftingPatternDetails> cir) {
    if (!WildcardPatternGenerator.isWildcardPattern(stack)) return;
    ... cir.setReturnValue(<轻量预览 details>);
}
// 判据：stack.getItem()==ModItems.wildcardPattern
//    || CompositeWildcardPatternGenerator.isCompositeWildcardPattern(stack)   // 键 CompositeWildcardPattern
//    || tag.getBoolean("WildcardPattern")                                     // 键 WildcardPattern
// 同一 mixin 还截胡 getOutput(ItemStack) / getOutput(IAEStack) / tooltip
```
**为什么我们的具体样板会命中**：搬入的端口代码会给样板打 `WildcardPatternGenerator.markAsWildcard(stack)`
（键 `WildcardPattern=true`；调用点 `MessageUpdateWildcardConfig:72`、`WildcardPatternWindow:1934/2768/2779`、
`ItemWildcardPattern` 多处），而 `SmartWildcardExpander.buildConcretePattern` 只剥掉**我们自己**的子树
`ae2qolSmartWildcard`，**原版那个键随整份 NBT 被复制进每张具体样板** ⇒ 原版 mixin 命中。

后果（与用户全部症状吻合）：三族 `注册 details=396` 但 `输出种类=1`（全铁板）；AE 终端只认铁板；
GT 2714「能下单但不合成」（注册进去的是预览 details，不是真样板）；原版模组自己的样板正常（它自洽）。

**修复思路（三部分，3.20.0-fix40 已实施 ✅）**：
1. ✅ `buildConcretePattern` 里**剥掉原版标记键**（`WildcardPattern`、`CompositeWildcardPattern`）——
   新 `WildcardPatternGenerator.clearWildcardMarker(stack)`（连带 composite 版）；样板**本体**保留
   （Wild 窗口桥接需要）；
2. ✅ 新增 `wildcard/SmartWildcardDecoder.decode(stack, world)`：本模组物品直连
   `new appeng.helpers.PatternHelper(...)`，绕开注入；其它物品仍走 API（AE2FC 等）；
   四处调用点全部改到该入口（`SmartWildcardPatternSlot`、`SmartWildcardGtnlPatternSlot`、
   `MixinPatternDualInputHatchWildcard`、`MixinDualityInterface`）；
3. ✅ 复核 `markAsWildcard` 调用点：全部作用于样板**本体**（`MessageUpdateWildcardConfig`、
   `WildcardPatternWindow`、`ItemWildcardPattern`、端口生成器自身），具体样板不经过 ⇒ 无需改动，
   已在注释中写明口径。
产物：`build/libs/AE2-QoL-3.20.0-fix40.jar`（1,770,171 B，SHA256 `F606CFE4…`）。
**待实测 4 项**：① `输出种类`=396、样本出现不同材料；② AE 各板可合成可下单；③ 下单能真正制作、
材料能正常退回（"点总成退回无东西、只有取消才返回"应随之消失）；④ 原版模组识别行为不变。
**不在本次范围**：原版模组的样板在总成里"能识别但不能合成"（手动电路也不行）——它自己那条链的行为。

**本轮静态排除的其他可能**：AE2 `PatternHelper` 不回写 NBT；`ItemStack.copy()` 深拷贝 NBT；
`getPatternForItem` 无静态缓存；`ItemStack` 不共享 NBT；电路（用户实测停用自动写＋手动设置仍不合成）。

### 4.1 3.20.0-fix38 待游戏内验收（2026-09-27，最新）

- ① 日志出现 **3 条** `展开样本：material=… prefix=plate in=… out=… 产出out=…`，且三行的 `material/产出out` **各不相同**；
- ② 注册行变成 **`输出种类=396`**（不再是 1）；
- ③ AE 终端里各种板材可合成、可下单；GT 样板仓下单后能真正合成；
- ④ 若出现 `展开时找不到任何可用的输出前缀`（WARN），把那行发我（它自带模板输出的全部矿辞名）。

### 4.2b 暂存设计稿（**不实施**，等 bug 主线验收后开工）

- **`docs/DESIGN_per-slot-catalyst-circuit.md`**（2026-09-27 记录，用户提出）：
  **移除样板侧的「电路 / 不消耗物品」设置，改为"每个样板格各自一个电路槽 + 一个催化剂槽"**，
  覆盖 GT 2714/2715、GTNL 21504/21505、PH 22069、PH MK.II 22179、本模组 MK.III 32108 五处宿主；
  样板只管"配方覆盖范围"。文档内含：动机与新证据、数据模型（机器 NBT `ae2qolSlotMeta` 按槽位对齐）、
  GUI 线框稿、同步/鉴权、移除范围与兼容口径、验收标准、**5 个待用户拍板的问题**、暂存说明。
  ⇒ **本轮不动代码**；实施前先出线框稿敲定。
- 触发它的新实测（2026-09-27，用户）：**把通配样板放进 AE2 原版样板供应器、贴到输入总线，
  可以正常发配物品材料；电路手动设置时完全正常** ⇒ 说明
  ① 我们的展开与 AE 注册这条链本身是通的；② 机器侧接受我们的具体样板；
  ③ **"电路由谁设置"是决定成败的变量**（样板自带 + M3 自动写虚拟槽 vs 玩家手动设置）。

### 4.2 3.20.0-fix37 待游戏内验收（已被 3.20.0-fix38 覆盖，保留供追溯）

- ① 日志注册行变成 **`输出种类=396`**（不再是 1），样本里能看到**不同材料**的板；
- ② AE 终端里**各种板材都可合成、能下单**；
- ③ GT 样板仓里下单后**机器真的开始合成**（不再卡在 `SOMETHING_STUCK`）；
- ④ 回归：原版模组样板行为不变；黑名单/总排除/规则级排除从 3.20.0-fix34 起生效（若发现材料被排除先查旧排除条目）。

### 4.3 3.20.0-fix35 待游戏内验收（已被 3.20.0-fix37 覆盖，保留供追溯）

- ① **同一总成**里两套模组的样板各放一张 ⇒ **两张都能展开出全部锭→板配方**（不再只认铁板）；
- ② 日志出现 `GT 通配样板注册（只追加拿，未 cancel）：通配槽=1 注册 details=N 本机含原版样板=M …` 且 `N>0`；
- ③ 我们的样板：AE 里能看到整批展开样板、能按任意材料接单；
- ④ 回归：原版模组单独使用时行为不变。

### 4.2 3.20.0-fix34 待游戏内验收（已被 3.20.0-fix35 覆盖，保留供追溯）

- ① 放进总成后日志出现 **`GT 通配样板注册：通配槽=1 注册 details=N`** 且 **N>0**，以及
  `GT 样板仓发现通配样板并展开：slot=… produced=N …`；
- ② AE 合成监控/样板列表能看到**整批**展开出的样板（不再只有铁板那一张），机器能按任意材料接单；
- ③ 回归：黑名单/总排除/规则级排除**从本版起才真正生效** —— 若发现某些材料被排除，
  先看该样板里是否有旧排除条目（那是它们应有的效果）；
- ④ 两套模组各放一张在同一总成仍都能展开（3.20.0-fix33 的互不干扰保持）。

### 4.2 3.20.0-fix33 待游戏内验收（已被 3.20.0-fix34 覆盖，保留供追溯）

- ① 加号后窗口**同一行**：输入 `ingot*`、输出 `plate*`；
- ② 放进 GT 样板输入总成：日志出现 **`GT 通配样板注册：通配槽=1 注册 details=N`** 且 **N>0**，机器能接单；
  不再出现 `规则槽位越界` / `材料交集为空`；
- ③ 旧样板：`模板自愈…` 后若触发重排，应看到 `模板重建后已重排规则槽位`；
- ④ **两套模组各放一张**在同一总成：我们的能展开，**原版 mod 的也照常展开**（互不干扰）；
- ⑤ 仍未识别时，请提供该总成的日志段（已埋好"外来样板识别"打点）。

### 4.2 3.20.0-fix32 待游戏内验收（已被 3.20.0-fix33 覆盖，保留供追溯）

- ① Wild 窗口里按 NEI 加号：**输入行出现 `ingot*`、输出行出现 `plate*`**（不再是 `gt.orepr...`）；
- ② 日志出现 `NEI 推导规则明细：#0 ore:ingot* / …`；
- ③ 样板放进 GT 样板输入总成（以及 GTNL / PH 22069 / MK.II / MK.III）：日志应出现
  **`GT 通配样板注册：通配槽=1 注册 details=N 映射总数=…`** 且 **N>0**（不再只有 `展开为空`），机器能接单；
- ④ **存量旧样板**（in/out 已被旧版删掉的）应出现 `通配样板模板自愈：已从 Wild 的行数据重建原生模板`，
  随后同样能展开（不必重配）；
- ⑤ 对照组：原版 WildcardPattern 模组的样板在原版总成里仍正常；未配置的通配样板仍按模板工作。

### 4.2 3.20.0-fix31 待游戏内验收（已被 3.20.0-fix32 覆盖，保留供追溯）

- ① Wild 窗口（右键样板）里按 NEI 加号 ⇒ **9 行当场出现配方**（整页替换），关掉重开仍在；
- ② 电路页签：点号**当场高亮**、「清除（继承）」可用；
- ③ 不消耗物品页签：NEI 拖入 / 加入手持 / 逐行删 均立即生效，8 行分页正常；
- ④ 配好的样板放进 GT 样板输入仓 / GTNL 超级总成 / PH 22069 / MK.II / MK.III **能接单**；
  日志应出现 `发现通配样板并展开：slot=… produced=N …` 与 `通配样板注册：… details=N`；
- ⑤ 对照组：**原版 WildcardPattern 1.1.0 的样板在原版总成里仍正常工作**（实例内两套模组同改一批类，硬约束）；
- ⑥ 未配置的通配样板 / 普通 AE2 样板仍按模板工作（不变量）。
- **下一轮候选**：3.20.0-fix26～3.20.0-fix30 的 CHANGELOG/README 章节补写；`CHANGELOG.md` 与 `zh_CN.lang`
  的历史乱码段按 UTF-8 重写；确认 `gui.wildcardpattern.*` 其余键是否也搬进本模组资源
  （现在依赖实例内原版 WildcardPattern mod 的 lang 文件）。

### 4.-2 用户报障三问题（2026-09-25）

**最新状态（第二轮实测，2026-09-25 晚）**

- **fix50 —— ✅ 通过**（commit `cfc146a`）。用户实测"完全修好了"。
- **fix51 —— ✅ 通过（仅 EMPTY 模式）**（commit `5300e61`）。
  `fix53-diag` 日志给出运行期实证：`IO-PICK` = 端口选中 **item** 通道；
  `IO-MOVE` = `OperationMode=EMPTY, FullnessMode=EMPTY, 被选中通道还有内容=true, 其余通道还有内容=true`。
  用户实测**流体被抽干、元件随后正常弹走**（搬空之后才判完成 = 预期行为）。
  ⚠️ **边界**：`FullnessMode=HALF` 时 `matches()` 无条件搬走元件，本修复不成立；若要支持 HALF，
  需追加"对本模组多通道元件改为全通道完成才搬"的 `shouldMove` 覆写（设计已备，未实施）。
  仍待补测：`FILL` 转入方向、普通流体元件对照行为。
- **fix52 —— 根因在客户端，且最终定位到整合包模组冲突**（commit `47654ce`）。
  诊断版在服务端包处理器埋了 A~G 全分支日志，**整场会话一条都没有** ⇒
  `PacketPickBlock.serverPacketData` 从未被调用 ⇒ **客户端根本没发包**。
  **第一层**：AE2 `ActionKey.PICK_BLOCK` 默认 `Keyboard.KEY_NONE`（未绑定）；两条互补路径分别要求
  「该键被按下」或「该键 == 原版 `key.pickItem`」。已把 `options.txt` 的
  `key_key.pick_block.desc` 由 `0` 改为 `-98`（备份 `options.txt.bak-before-pickblock-key`）。
  **第二层（最终根因，纯字节码取证）**：即便如此 `CLIENT-EVENT`（GTNHLib `PickBlockEvent` 到达 AE2）
  仍然一次都不出现，而用户的对照组证明"中键有反应"。查证：整合包内
  **`sciencenotleisure`（SNL 0.2.7-pre3）** 在 `Minecraft.middleClickMouse()`（SRG `func_147112_ai`）
  的 HEAD 注入并 `ci.cancel()`——`ClientUtils.onBeforePickBlock` 在"准星没瞄到实体"时执行完自己的
  1000 格远程取物后**无条件 return true** ⇒ 原版取物例程被整个取消 ⇒
  **`PickBlockEvent` 不会发出** ⇒ AE2 永不发 `PacketPickBlock` ⇒ fix52 永不执行。
  SNL 无配置开关；用户对照组看到的"快捷栏跳格"是 **SNL 的**行为而非原版。
  **修复（fix54，方案 A，已实施待验证）**：新增 `client/PickBlockCompatHandler`，监听 Forge
  `InputEvent.MouseInputEvent`（FML 总线，与 SNL/原版方法无关），条件对齐 AE2
  `handlePickBlock()` 并**额外预检"身上有无线终端"**（否则服务端会刷 `PickBlockTerminalNotFound`），
  自行补发 `PacketPickBlock`，交由 fix52 的服务端兜底接管。**待一次性验证**：
  生存模式下对"网络无存量 + 有样板"的方块按中键应弹出「要合成多少个」。
- 实例产物：`build/libs/AE2-QoL-3.19.0-fix54.jar`（**正式版**；`fix54-diag` 的埋点已全部剥离，
  失败分支收敛为「只记一次 WARN」，正常放行不记日志；诊断用的三份 Mixin 及其配置条目已删除，
  `mixins.ae2_qof.json` 回到通用 13 + client 16 = 29 条）。
  **用户实机验证**：日志 `branch E`（已排入开界面任务）→ `branch G7`（界面已打开，样板数=1）；
  物品到手后再按中键走 `branch B`（正确放行原版）。用户确认"完美，可以使用了"。
- **另查明两件与本模组无关的事**：① "进不去存档/新建世界也不行" = **内存不足**
  （实例 `-Xms8192m -Xmx9192m`，15.6 GB 机器上只剩 0.79 GB 可用 → 换页；用户重启电脑后正常进入世界）；
  ② 21:18:44 的 `StackOverflowError` = 纯原版 `TileEntityChest` ↔ 区块加载递归（跨区块边界的箱子）。
- 仍待补测：fix50 的「`max` 随电压变化」与「非电路板仍被拒」。

> 以下是**第一轮**实测记录（当时结论：1 通过 / 2 未达成），保留原貌；其 fix51/fix52 结论已被上方取代。

- **fix50｜万能维护仓电路板槽全拒（GT 5.09.54 新增校验链）—— ✅ 实测通过**（commit `cfc146a`）。
- **fix51｜IO 端口搬不出无限磁盘流体 —— ❌ 未达成**（commit `5300e61`）。
  实测：元件被端口**自动**从输入半区搬到输出半区，流体只搬一点点就停；普通流体元件对照正常。
  **源码级根因（本轮查实）**：`TileIOPort.moveSlot` 把元件从输入半区搬进输出半区，
  是否搬走由 `shouldMove → matches` 决定——`FullnessMode.HALF` 直接搬、`EMPTY` 模式则"**被选通道**为空就搬"，
  而端口对多通道元件只选中**第一个**通道（物品）。磁盘只装流体时物品通道为空 ⇒ 立刻判"已完成"并搬走。
  **fix51 的介入点（循环结束后补搬）形状错误**：判定发生在补搬之前。
- **fix52｜世界里键无存量+有样板不弹下单页 —— ❌ 未通过**（commit `47654ce`）。
  实测：完全无动静；背包确定无该物品；终端内该条目数量为 0。
  日志证据：fix52 已加载、两个 Mixin 均注入、**三条新增警告计数全为 0**（无异常 ⇒ 静默走掉）。
  因 NEI 中键同款归队路径实测可用，"若走到排任务那一行本应弹界面"，故命中的是更早的**静默分支**。
- 当前待复现产物：**`build/libs/AE2-QoL-3.19.0-fix53-diag.jar`（诊断版，仅埋点、不改行为，非发布）**。
  **未部署**，部署需单独授权；部署后必须完全重启游戏。
- 根因、证据链、影响面与用法：见 `CHANGELOG.md` 的 (13)(14)(15)(16) 四节。
- 复现后要看的日志行：`[AE2QoL][diag] branch X:`（X∈A~G，定位问题 2）、
  `IO-PICK` / `IO-MOVE`（定位问题 1，后者直接给出"其余通道还有内容=…"）。
- 仍待补测：fix51 的**转入（FILL）方向**；fix50 的「`max` 随电压变化」与「非电路板仍被拒」。
- 已知未测项：fix51 的补搬**不参与**原版「搬空后弹元件到输出口」判定，且每个剩余通道按与主循环相同的
  初始预算处理（不递减原循环配额）——这两条是刻意的实现边界，已在 CHANGELOG 登记。

### 4.-1 MTE ID 让位与旧存档迁移（fix48，**代码已提交 `d783448`，待用户实测**）

- 背景：b3 引入 fissionevolved 后占用 32100/32101，本模组两个终端注册失败。
- 决策（用户选定）：**保留 fission，AE2-QoL 退让号段**。
  自适应电网终端 32100→**32106**；库存统计终端 32101→**32107**。
- 迁移：`mixin/gt/MixinBaseMetaTileEntityIdMigration` 在存档读取入口把「旧号 + 本模组专属键」
  的机器改写为新号，配置零丢失；fission 的 `Fission*` 键不会误判。
- 影响面：仅 b3 `World` 中 1 台已摆放终端（主世界 49,29,44）；无终端物品残留。
- 实测要点：进入该存档后确认终端仍在原位、网络频率与电压等级保持、四个子仓仍处于绑定状态；
  日志应出现 `[AE2QoL] migrated legacy terminal in save data: MTE id 32100 -> 32106`。
- 备份：`saves/World_bak_before_id_migration`（445 MB），异常时可整体回滚。
- **已提交并推送（`d783448`）；未部署。部署前必须单独征得用户同意。**

### 4.0 世界中键取物「可合成即打开下单页」（fix47，**代码已提交 `63153ed`，待用户实测**）

- 需求（用户已确认方案）：世界里对着方块按中键时——
  背包已有该物品 / 网络有存量 → 保持 AE2 原生；**网络没存量但有合成样板 → 打开「要合成多少个」界面**；
  两者都没有 → 保持原生无反应。只打开界面，不代点合成。
- 实现：`mixin/ae/MixinPacketPickBlock.java`（注入 `PacketPickBlock.serverPacketData` HEAD，
  `remap=false`，方法名用完整描述符）+ `ServerTerminalHelper` 新增
  `openCraftAmountIfCraftable(...)` / `hasNetworkStock(...)`；`RequestCraftingPacket` 改为共用前者。
- 判定顺序「能不管就不管」，异常一律退化为放行原版；被点物品经反射读 `pickedBlock` 私有字段。
- 已核对 FML `FMLEventChannel.fireRead` 直接 post 事件，与原版取物同上下文，故不额外归队线程。
- 当前版本 `3.19.0-fix49`；产物 `build/libs/AE2-QoL-3.19.0-fix49.jar`。
- 待用户实测（与 4.1 的材质项一起跑）：分别验证「网络有存量（原版取物）」「无存量+有样板（弹下单页）」
  「都没有（无反应）」三种情况，并确认终端放背包/饰品栏都可用。
- **已提交并推送（`63153ed`）；未部署。部署前必须单独征得用户同意。**

### 4.1 v7 材质接入（fix45/fix46，**代码已提交 `63153ed`，待用户实测**）

- 任务：给 8 台机器（万能维护仓 + 自适应电网 5 仓 + 无线 EU 两终端）换 v7 材质。
- **用户已选定方案 B；fix45 完成实现，fix46 修掉"装包后机器透明"。**
  - `MixinTextureMap` 在**每次**原版方块图集 `registerIcons()` 尾部补注册 25 张 v7 路径
    （fix46 删除"只注册一次"静态开关——`registerIcons()` 开头会 clear 清单，且启动期会多次执行）；
  - 注册成功后把图集图标回填到 `ModTextures.registerBaked(...)`，渲染端优先读取；
    `getMaxU()/getMaxV()` 全 0（sprite 未装订）时回退 GT 机箱，兜底图标多级取值保证非 null；
  - 万能维护仓已删除 R2 无条件覆层，恢复 GT 发光/启用状态逻辑；
  - `v7_textures=off` 或资源不可达时强制回退 GT 默认外观。
- **必读档案**：`docs/v7-材质方案结论档案.md` —— 含方案 B 实施章节、fix46 透明根因与行为矩阵。
- 用户应使用完整 25 张资源包 `AE2QoL-v7-resourcepack.zip` 并置顶；旧 overlay-test 包不再是判断依据。
- 判读要点：`[AE2QoL-TEX] getIcon HIT` 的 UV 应**互不相同且非 0**；全 0 = 未进图集，全部相同 = missingno。
- **已提交并推送（`63153ed`）；本轮产物未部署，部署前必须单独征得用户同意。**

### 4.2 稳定性整改（2026-09-18 起，暂停中）

- 2026-09-18 用户已明确授权全面整改此前审查的问题；旧日志中“只授权 Tooltip/堆叠，不处理 A01–A19”是历史边界，已被本轮新授权取代。
- 基线 `223c8c5`（fix49），工作树干净、与 origin/master 同步。
- 顺序：存档/资源安全 → 专用服同步与权限 → 无线生命周期 → 协议与 NBT/统计；每批修改后验证，最终回填真实结果。
- 当前在核对调用契约、编写修复；**尚未完成，不是已验收稳定版**。
- 测试实例仍只读；未部署、未游戏实测。
- 补充（2026-09-25 核实）：`util/ItemIdentity` 已落地并用于 `NetworkInventoryCache`（A14）、
  `QuestDetectLogic` 候选去重（A15）与 `MergedTerminalScrollReplacePacket` 候选环（A13），
  方向与审查报告 A13/A14/A15 的建议一致；但 `docs/mcp-full-function-audit-fix41.md` 的状态列**尚未回填、也未实测**，
  不得据代码改动宣称已关闭。

> 说明：4.-1 / 4.0 / 4.1 三项代码均已提交，进入用户实测阶段；4.2 未推进。

---

## 五、待办任务队列（优先级从高到低）

### ★ 当前（3.25.0-fix16 已部署，2026-10-05）

- **现场版本**：实例 `mods\【私货】AE2-QoL-3.25.0-fix16.jar`（1,854,979 B，
  SHA256 `80B54F58E18E275279B2BF1C8027F45950DA291F0227E41EFD8A5BC2D92C0CE9`，与本地构建一致；
  旧 fix15 已移入 `_ae2qol_jar_backup\prev-…`；`mods` 内 AE2-QoL 仅 1 份）。**需重启加载**。
- **本版内容**：
  - fix13：线程页底部补全"空闲/输入不足/输出已满/缺电降级"计数；
  - fix14：输出终端换基类 `MTEHatchDynamo` ⇒ 被 GT 认成动力仓（`maxEUOutput()=V[mTier]`、等级 MAX）；
  - fix15：输入终端默认档位 `voltageTier=14(MAX)` / `ampTier=5(1GA)`（WAILA 显示 MAX）；
  - **fix16**：输出终端 `maxAmperesOut()=2,147,483,647`（21 亿 A）⇒ 吞吐 `V[MAX]×2.1e9 ≈ 4.61e18 EU/t`；
    并用 **`MixinMTEMultiBlockBase.ae2qol$acceptSuperDynamo`（HEAD 注入 + cancel）绕过 GT 的 `<= 4A` 判定**，
    照 GT 原逻辑做 `updateTexture/updateCraftingIcon/mDynamoHatches`。
- **关键换算（已核 GT 源码）**：`GTValues.V[13]=UXV(536,870,912)`、**`V[14]=MAX(2,147,483,640)`**、
  `V[15]=8,589,934,592`（GT 的"错误档"占位，不可用）。**同一台机器只放一个**输出终端
  （`addEnergyOutputMultipleDynamos` 会累加各动力仓的 电压×安培，两个即溢出）；**9.2e18 A 绝不可写**。
- [ ] **待用户实测（重启后）**：① **启动日志无 `InvalidInjectionException`**（本版含 mixin 变更，出问题立即回退）；
  ② 输出终端仍被认作动力仓、WAILA 电流显示 21 亿；③ 实际送电上限提升；④ 输入终端显示 MAX；
  ⑤ 线程页底部四项计数；⑥ **P0 核心仍未验**：线程=1 与 16 产出一致。
- [ ] 未结：**WAILA 线程行**（方案 a：compileOnly waila + 写全 4 参数，先验证启动不崩）；
  **线程页显示"正在做的配方 + 进度%"**（学 GTOLib `Thread{recipe,progress,duration,use}`）。
- ⚠️ **安全**：P0 验收通过前，**产线保持线程=1**。

### ★ 历史（3.25.0-fix15 已部署，2026-10-05）

- **现场版本**：实例 `mods\【私货】AE2-QoL-3.25.0-fix15.jar`（1,854,494 B，
  SHA256 `F411F6905C2402C033BAE9CA0AC816658077606BA4BE2097DEB54B6BAAA35409`，与本地构建一致；
  旧 fix14 已移入 `_ae2qol_jar_backup\prev-…`；`mods` 内 AE2-QoL 仅 1 份）。**需重启加载**。
- **本版内容**：
  1. **fix13**：线程页底部补全"空闲 / 输入不足 / 输出已满 / 缺电降级"四项计数；
  2. **fix14**：**输出终端 (#32110) 被 GT 认成动力仓** —— 换基类 `MTEHatchDynamo`、`maxEUOutput()=V[mTier]`、
     `maxAmperesOut()=4`、**注册等级 EV(5)→MAX(15)**、贴图索引夹取（无线推送侧不受影响）；
  3. **fix15**：**输入终端 (#32111) 默认 MAX 外观** —— 它的 WAILA 电压来自**自身可配置档位**
     `voltageTier/ampTier`（默认 ULV/1A，且**不写 NBT** ⇒ 每次加载回默认），现默认改为 **14(MAX)/5(1GA)**，
     界面里仍可调低。
- [ ] **待用户实测（重启后）**：① 输入终端 WAILA 显示 `2,147,483,647（MAX）`；② 输出终端被认作动力仓、
  WAILA 不再 `Invalid Voltage Tier`；③ 线程页底部四项计数；④ **P0 核心仍未验**：线程=1 与 16 产出一致。
- [ ] 未结：**WAILA 线程行**（方案 a：compileOnly waila + 写全 4 参数，先验证启动不崩）；
  **线程页显示"正在做的配方 + 进度%"**（学 GTOLib `Thread{recipe,progress,duration,use}`）；
  可选：线程数按等级翻倍、`duplicateCheck`、"独立线程(错峰)"开关。
- ⚠️ **安全**：P0 验收通过前，**产线保持线程=1**。

### ★ 历史（3.25.0-fix14 已部署，2026-10-05）

- **现场版本**：实例 `mods\【私货】AE2-QoL-3.25.0-fix14.jar`（1,854,492 B，
  SHA256 `0E3628E5C80016E12CCD06CDD221624A37A15DC384766FC43562568A33C912D5`，与本地构建一致；
  旧 fix12 已移入 `_ae2qol_jar_backup\prev-…`；`mods` 内 AE2-QoL 仅 1 份）。**需重启加载**。
- **本版内容（fix13 + fix14）**：
  1. **fix13**：线程页底部补全"空闲 / 输入不足 / 输出已满 / 缺电降级"四项计数（此前只看得到两项，
     15 条不跑的线程去向不可见）；
  2. **fix14**：**「无线电网输出终端」(#32110) 现在会被 GT 认成动力仓** —— 根因是它原先
     `extends MTEHatchEnergy`（能源仓＝输入基类）且 `maxEUOutput/maxAmperesOut` 都返回 `Long.MAX_VALUE`，
     而 GT `addDynamoToMachineList` 的硬条件是 `instanceof MTEHatchDynamo && maxAmperesOut() <= 4`。
     现改为：基类 `MTEHatchDynamo`、`maxEUOutput()=V[mTier]`、`maxAmperesOut()=4`、
     **注册等级 EV(5) → MAX(15)**（否则机器→终端上限只有 8192 EU/t）、贴图索引夹取；
     **无线推送侧不受影响**（`onPreTick` 只读自身缓存）。输入终端(#32111) 无需改动。
- [ ] **待用户实测（重启后）**：① 多方块接受该终端为动力仓；② WAILA 不再 `Invalid Voltage Tier`（MAX 级 / 4A）；
  ③ 发电正常灌入无线电网；④ 线程页底部四项计数；⑤ **P0 核心仍未验**：线程=1 与 16 产出一致；
  ⑥ 16 条线程在**足够电力/原料**时能否都跑起来（当前 4096 并行下第一条就吃满 ⇒ 只跑 1 条属预期）。
- [ ] 未结：**WAILA 线程行**（方案 a：compileOnly waila + 写全 4 参数，先验证启动不崩）；
  **线程页显示"正在做的配方 + 进度%"**（学 GTOLib `Thread{recipe,progress,duration,use}`）；
  可选：线程数按等级翻倍、`duplicateCheck`、"独立线程(错峰)"开关。
- ⚠️ **安全**：P0 验收通过前，**产线保持线程=1**。

### ★ 历史（3.25.0-fix12 已部署，2026-10-05）

- **现场版本**：实例 `mods\【私货】AE2-QoL-3.25.0-fix12.jar`（1,854,148 B，
  SHA256 `D24284515F16BB9E15FE2794DE67373310F3EC41620E502B27EA4DEBC741B285`，与本地构建一致；
  旧 fix11 已移入 `_ae2qol_jar_backup\prev-…`；`mods` 内 AE2-QoL 仅 1 份）。**需重启加载**。
- **本版关键修复（fix12）**：**"只要开多线程就闪电力不足"** = 电力预算用错了数据源
  （`getStoredEU()` 对 GT 多方块恒为 0）⇒ 改用 **`getMaxInputEu()`**（能源仓电压×安培），
  并把 `ST_POWER` 降级改成"每 tick 按预算重算、预算变大才恢复"，加起步闸与"预算未知不干预"安全阀。
- **参考研究结论（GTOCore/GTLCore/GTOLib）**：它们的"线程"= 每线程 `{recipe, progress, duration, use}` + 独立 `tick()`；
  线程源 = 可配置**线程仓**（UV..MAX，`1<<(tier-LuV)`，含"独立线程"模式）；UI = `DataCodec` 同步 + **Jade/WAILA tooltip 逐条列出** + 机器 configurator 面板。
  `com.gtolib` **闭源**（方法体是 native blob），但 `libs/gtolib-protected.jar` 是**未混淆版**，可用 `javap` 看签名 → 语义与 UI 形式均可对齐。
- [ ] **待用户实测（重启后）**：① 线程>1 是否**不再闪电力不足**、能正常跑；② `[AE2QoL] 线程引擎` 日志是否只在真缺电时出现；
  ③ **16 条线程逐步到位**；④ 总耗电 ≈ 活跃线程数 × 单线程 EU/t；⑤ **线程=1 与 16 产出一致**（P0 核心）；
  ⑥ 并行列 `设定×批=实际`；⑦ 速度上限逐块验（UHV=50、UEV=60、MAX=100、不放板=0）。
- [ ] 未结：**WAILA 线程行**（方案 a：compileOnly waila + 写全 4 参数，先验证启动不崩）；
  **线程页显示"正在做的配方 + 进度%"**（学 GTOLib 的 Thread 模型，需给 Slot 加配方引用）；
  可选：**"独立线程(错峰) / 重复同配方"开关**、`duplicateCheck`（禁同时重复配方）。
- ⚠️ **安全**：P0（线程=1 与 16 产出一致）验收通过前，**产线保持线程=1**。

### ★ 历史（3.25.0-fix11 已部署，2026-10-05）

- **现场版本**：实例 `mods\【私货】AE2-QoL-3.25.0-fix11.jar`（1,853,403 B，
  SHA256 `8CA0F4BD2ECEAB0D8579A8CE100EE292A564B557980CE053BEE78BCE424D69E7`，与本地构建一致；
  旧 fix8 已移入 `_ae2qol_jar_backup\prev-…`；`mods` 内 AE2-QoL 仅 1 份）。**需重启加载**。
- **本版内容**：fix1~fix11 全部。其中与"设置"相关的定稿口径：
  - **速度上限**（3.25.0-fix11）：索引 = 电路槽里那块 **dreamcraft「任意 XX 电路板」在 `CIRCUIT_KEYS` 里的下标**
    （15 块：ULV..MAX；**不是 tier、不是编程电路**）；`SPEED_MAX = {5,10,15,20,25,30,35,40,45,50,60,70,80,90,100}`
    （前 10 块每级 +5 → 50，后 5 块每级 +10 → **MAX 正好 100**）；**不放板**时等级为 −1 ⇒ 上限 **0（原速）**；
    语义：`时长 = 原时长 × (1 − 速度/100)`，EU/t 不变 ⇒ 加速时总耗电等比减少。
  - **并行上限** `PARALLEL_MAX`（16 项，1…1073741824）与**线程上限** `THREAD_MAX`（16 项，1,1,1,2,4,8,16,32,64…64）
    **保持原样**（等级只可能 0..14 或 −1，不存在越界掉档问题）。
- [ ] **待用户实测（重启后）**：① 设 16 ⇒ **16 条都在跑**；② **总耗电不再恒 0**；③ **线程=1 与 16 产出一致**（P0 核心）；
  ④ 并行列显示 `设定×批=实际`；⑤ 扣料闸不再假警报；⑥ 速度上限逐块验（UHV=50、UEV=60、MAX=100、不放板=0）。
- [ ] 未结：**WAILA 线程行**（方案 a：compileOnly waila 依赖 + 写全 4 参数；**先验证能启动不崩**再谈功能）。
- ⚠️ **安全**：P0 验收通过前，**产线保持线程=1**。

### ★ 历史（3.25.0-fix8 已部署，2026-10-05）

- **现场版本**：实例 `mods\【私货】AE2-QoL-3.25.0-fix8.jar`（1,853,390 B，
  SHA256 `AE91C9FDAAF74084B8848258B46EFE6CD48E5B02DEE9D6768B022D2B49AB8EE1`，与本地构建一致；
  旧 fix7 已移入 `_ae2qol_jar_backup\prev-…`；`mods` 内 AE2-QoL 仅 1 份）。**需重启加载**。
- **本版内容**：fix1~fix8 全部（F1 跟随机器进度 / F2 只扩不缩 / P0 每 tick 一条线程 + 轮转起步 /
  G1 主机输出栏 / G2 真实耗电 / G3 标签左置 / G4 列宽+真流体图标 / G6 中央 tick 广播 / G7 可滚动 /
  扣料闸（含流体、先只告警）/ P1 一次性诊断 / 并行口径「设定×批=实际」/ 速度上限每级 +10 到 100）。
  **不含 WAILA 线程行**（fix5 因崩溃回退，待 fix9 用方案 a 重做）。
- [ ] **待用户实测（重启后）**：① 设 16 ⇒ **16 条都在跑**；② **总耗电不再恒 0**；③ **线程=1 与 16 产出一致**（P0 核心）；
  ④ 并行列显示 `设定×批=实际`；⑤ 扣料闸不再假警报；⑥ 各等级速度上限是否如新表（2 级 20、5 级 50、10 级+ 100）。
- [ ] 未结：**WAILA 线程行**（方案 a：compileOnly waila 依赖 + 写全 4 参数，**先验证能启动**再谈功能）。
- ⚠️ **安全**：P0 验收通过前，**产线保持线程=1**。

### ★ 历史（3.25.0-fix7 已部署，2026-10-05）

- **现场版本**：实例 `mods\【私货】AE2-QoL-3.25.0-fix7.jar`（1,853,394 B，
  SHA256 `A1EC8A98CFEA0D961D7B94F44220A4E98611F4B783D11220F7A384EF685AC750`，与本地构建一致；
  旧 fix6 已移入 `_ae2qol_jar_backup\prev-…`；`mods` 内 AE2-QoL 仅 1 份）。**需重启加载**。
- **本轮关键结论**：
  1. **P1「并行设定被忽略」= 误判（已定性）**：日志实证 `蒸馏塔 设定1000 → 实测 64000`（= ×64 批处理）、
     `溶解罐 设定4096 → 106`（被输入/电力上限压低）、`设定=1 时不覆盖 ⇒ 用机器自身并行（高炉256/化学堆20）`。
     旧观感"改 1000→10 无变化"的真因是**当时只有 1 条线程在跑**（坏槽堵死 bug，fix6 已修）。
  2. **维护仓「速度」= 合成时长的百分比修正**（不是倍率）：`时长 = 原时长 × (1 − 速度/100)`；
     `50` = 2 倍速、`100` = 最短、负值 = 减速；上限按等级
     `{0,0,2,5,8,13,18,25,33,41,51,62,73,86,100,100}`；**EU/t 不变 ⇒ 总耗电等比减少**（GT 自身 `durationModifier` 语义）。
     用户决定：**界面保持不动**。
  3. **fix5 崩溃**根因 = WAILA 混入用了 MixinExtras `@Local`，本包 unimixins 0.3.1 不接受且**失败即致命**
     ⇒ `BaseMetaTileEntity` 类转换中断 ⇒ 启动崩；已在 fix5 回退（WAILA 线程行暂缺）。
- [ ] **待用户实测（重启 fix7 后）**：① 设 16 是否 **16 条都在跑**（fix6）；② **总耗电不再恒 0**（fix6）；
  ③ **线程=1 与 16 产出一致**（P0 核心）；④ 并行列是否显示 `设定×批=实际`（fix7）；⑤ 扣料闸**不再假警报**（fix7）；
  ⑥ 主机「生产中」栏、WAILA 耗电（WAILA 线程行待 fix8）。
- [ ] 未结：**fix8 = WAILA 线程行**（方案 a：加 compileOnly waila 依赖 + 写全 4 参数，**先用一次启动验证不崩**）。
- ⚠️ **安全**：P0（1 vs 16 产出一致）验收通过前，**产线保持线程=1**。

### ★ 历史（3.25.0-fix4 收尾，2026-10-05）

- **已完成并提交**：P0 每 tick 只起一条线程（`2bf37c6`：消除"同 tick 多条线程共享未扣减输入快照"⇒ 修 16× 刷产出）；
  UI G3/G4/G7（`46f2ef2`：标签左置 / 列宽重排 / 行固定高度 + `scrollDirection(GuiAxis.Y)` ⇒ 超 8 条可滚）；
  G1 主机输出栏 + G2 耗电记账（`5dd5259`：产物并集仅用于显示、结算前置空；`@Invoker postCheckRecipe` 后再读 EU、外壳 EU 只在 >0 时写）；
  G5 WAILA 线程行（`a839bee`：零参数 + `@Local`，已确认打进包）；
  G4 真流体图标 + 扣料校验闸（`7eda3ba`）；
  G6 中央 server tick 广播 + P1 并行一次性诊断（`ec79c19`）。
- **最终产物**：`build/libs/AE2-QoL-3.25.0-fix4.jar`（**1,852,926 B**，
  SHA256 `5B12CE4FD4DFB7F7A270503BB65471546CCE0DBE4B2281B7BE45577D0498E9B0`）。
- [x] **已部署（2026-10-05，用户批准）**：实例 `mods\【私货】AE2-QoL-3.25.0-fix4.jar`（实例内 SHA256 与本地一致；
  旧 `【私货】AE2-QoL-3.25.0.jar` 已按铁则移入 `_ae2qol_jar_backup\prev-【私货】AE2-QoL-3.25.0.jar`（只移不删）；
  部署前后均确认 `mods` 内 AE2-QoL **仅 1 份**、实例 MC 进程未运行）。**需重启游戏才会加载**；服务端那份由用户上传。
- [ ] **待用户实测（部署后）**：① **同配方同输入下 线程=1 与 16 的产出必须一致**（P0 核心）；
  ② 主机界面「生产中/输出」栏恢复；③ WAILA 能看到**耗电**与**线程行**（Shift 展开最多 8 条）；
  ④ 线程页不叠字、>8 条可滚、标签在左侧、纯流体配方有流体图标；
  ⑤ 时间之瓶/加速火把能**同步加速线程**（F1/F2）；
  ⑥ 关注新诊断日志：`并行设定诊断：… 维护仓设定=… 实测本次并行=…`（用于定性 P1）与
  `启动线程后输入未见减少`（扣料校验闸，**先只告警**）。
- [ ] 仍未结：**P1 并行/速度设定被忽略**（已有判据：我们的 `process()` 注入确被应用；怀疑与批处理 ×64 及"输入快照"表象有关 ⇒ 等实测日志定性）；
  **部署**需用户同意（`【私货】` 前缀、旧 jar 只移不删、SHA256 比对、mods 内仅一份）。
- ⚠️ **安全约束**：用户验收前产线保持**线程=1**。

### ★ 当前（3.25.0 线程任务 · 提交 1/2 已完成待提交，2026-10-02）

- 口径（Stage 0 拍板）：TST 式 N 条线程各自匹配/计时/扣料/产物；单配方时跑 N 份相同配方、每份各有并行；沿用维护仓线程字段（上限 64）；
  以"装了我们的维护仓且线程>1"为开关；**电力不够自动降线程**；替掉旧跨配方合并；**必须能看见每条线程进度**。
- 取证结论：GT 机器只有一套进度/耗电/产物字段；各家族共享入口 = `doCheckRecipe()`（GT 原生 `checkProcessing():1103`；TST `HephaestusAtelier:512` 等）
  与 `incrementProgressTime()`/`addItemOutputs`/`addFluidOutputs` ⇒ 拦截点就定这两处。
- 已实现（构建通过）：`hatch/thread/Ae2qolThreadEngine`（64 槽状态 + 汇总 + 缺电降级策略 + 维护仓→主机反查 + `Row` 快照的 PacketBuffer 序列化）；
  `MixinMTEMultiBlockBase`（`doCheckRecipe` HEAD 接管并循环调 GT 原始实现；`incrementProgressTime` HEAD 推进/落地/补配方；外壳写入）；
  `MixinProcessingLogicSpeed` 旧接管分支摘除（标 `@Deprecated` 待清理）；维护仓新增「线程」页（汇总+表头+活跃列表+空闲折叠，MUI2 实时同步）；
  中英 lang 各 +21 条 `ae2_qof.threads.*`；版本 3.25.0。
- 产物：`build/libs/AE2-QoL-3.25.0.jar`（1,838,048 B，SHA256 `838865CEF407596EB1857CCF336789F90C9B02B6EC6940ED5AC1CEA3A519AFD0`，包内 mcmod.info 两条目均为 3.25.0）。
- [ ] 提交 1/2（引擎 + 线程页）后 **待用户实测**：① 线程页能看到逐条进度在跑；② 线程=1/拆仓 ⇒ 回原生行为；
      ③ 单输入 ⇒ N 条跑同一配方、混放 ⇒ 错峰不同配方；④ 拉低电力 ⇒ 活跃数下降 + 显示"缺电降级"且不停机；
      ⑤ 与 GT 原生对照：同配方下总产出/总耗电≈N 倍且**不凭空多出/吞掉物品**。
- [x] **提交 2/2 = WAILA 已实现**：`network/ThreadStatusPacket`（每 10 tick 降频 S2C，只发跟踪该区块的玩家，汇总 + 剩余最多的 8 条 + 产物显示名；
      客户端按 `dim:x:y:z` 存小表、2 秒未更新即失效）+ `hatch/thread/ThreadStatusBroadcaster` + `mixin/gt/MixinBaseMetaTileEntityWaila`
      （注入 `BaseMetaTileEntity.getWailaBody` 的 RETURN；常态 2 条、潜行 8 条；不引用 waila 类型）+ `ModNetwork` 注册（Side.CLIENT）+
      两份 `mixins.ae2_qof.json` 同时登记 + lang `ae2_qof.threads.waila.summary`。最终产物 `AE2-QoL-3.25.0.jar`
      （1,847,373 B，SHA256 `962073123F746F708CED0661C3B98989F7B4736961DB209A1C68908E5D926FB5`，包内已核对 json/lang/类俱全）。
- [ ] **待用户实测（提交 1/2 与 2/2 一起）**：① 线程页逐条进度；② 线程=1/拆仓 ⇒ 回原生行为；③ 单输入 ⇒ N 条同配方、混放 ⇒ 错峰；
      ④ 低电 ⇒ 降线程不停机；⑤ 与 GT 原生对照不凭空多/吞物品；⑥ WAILA 常态 2 条 + Shift 展开 8 条、停转/拆仓后自行消失。
- [x] **已部署（2026-10-02）**：本地实例 `mods\【私货】AE2-QoL-3.25.0.jar`（1,847,373 B，实例内 SHA256 与本地一致；
      旧 `AE2-QoL-3.24.0-fix2.jar` 已移入 `_ae2qol_jar_backup\prev-AE2-QoL-3.24.0-fix2.jar`；mods 内 AE2-QoL 仅 1 份）。
      **需重启游戏才会加载**；服务端那份由用户自行上传。
- [ ] **未解决（另开一轮）**：P2「样板网格第一列显示不全」（已排除"左滚动条"猜测；等局部放大图）。
- [ ] 旧 `ae2qol$crossRecipeProcess` 死代码清理。

### ★ 当前（3.24.0-fix2 轮，2026-10-02）

- 用户实测反馈：**剪切/粘贴后机器的样板窗不立即刷新**（关窗重开也没用，必须走开再回来）；AE2 接口终端/下单侧一直即时正确。
  同轮另报：**样板网格第一列显示不全**（未解决，见下）。
- 根因（实证）：窗里格子读的是**客户端自己 TE 的 `pattern[]`**（`MTEPatternCraftingBufferMKIII:422-424` 把
  `new ItemStackHandler(acc.getAe2qolPattern())` 交给 `ModularSlot`；`Arrays.asList(array)` 绑数组对象）；
  剪贴板只改服务端数组 + 通知 AE；**GT 5.09.54.133 没有下发入口**（实例 jar 字节码：无 `issueClientUpdate`、
  `issueTileUpdate()` 是 `Code: 0: return` 空实现、`BaseMetaTileEntity` 不实现 `getDescriptionPacket`）
  ⇒ 客户端只能靠**区块包**更新。
- 修法（用户选"方案 A"）：新增 `ph/PatternClientSync`（原版 `S35PacketUpdateTileEntity` 只发给**跟踪该区块**的玩家）；
  `PatternSlotPersistence.load` 改**原地写入**（槽数一致时不换数组）；剪切/粘贴后各下发一次（复制不改机器，故不下发）。
- 产物 `build/libs/AE2-QoL-3.24.0-fix2.jar`（**1,821,856 B**，
  SHA256 `04804B36C311F99400E6D7E3695291CA9D9F74201969209E8C618B4B1C813BA2`）；构建 `BUILD SUCCESSFUL`；
  字节码核对 `new S35PacketUpdateTileEntity(IIIILNBTTagCompound;)`。
- [ ] **待用户实测**：剪切 → 不关窗不走开 → 打开窗应为空；粘贴同理；复制不应改机器；
      若仍不刷新，看日志 `[AE2QoL] 样板同步：… 已下发给 N 名…`，**N=0 即"区块跟踪者"判定没命中**（需改半径广播）。
- [ ] **未解决（另开一轮）**：样板网格**第一列显示不全**。已量清几何（面板 168 / 滚动区 `size(162,162)`@`pos(3,3)` / 内容 162），
      并用字节码**推翻**"左滚动条压第一列"（`new VerticalScrollData()` → `axisStart=false` ⇒ 滚动条在**右**侧）；
      用户说红框那条竖条是**两个 UI 之间的背景** ⇒ 仍缺一张**局部放大图**才能定案，故本轮未改。

### ★ 当前（3.24.0-fix1 轮，2026-10-02）

- 由来：用户追问「你材质，和本地化键都做了吗，tooltips 写了吗」⇒ 逐项自查后确认 **本地化键 ✅（中/英各 25 条）**、
  **tooltip ✅（MK.IV 机器 tooltip + 3 行 desc；剪贴板三行用法 + 当前模式）**，但**材质有缺口**：
  ① 剪贴板物品**漏了染色**（会显示成未染色的 AE2 编码样板，与真样板无法区分）；
  ② MK.III/MK.IV **没有专属贴图**（外观继承 PH 基类覆盖层，三台机器长相一致）。
- 用户决定：**只补剪贴板染色**，MK.IV 外观不改（登记为外观约定）。
- 已做：`ItemPatternClipboard.getColorFromItemStack` → **紫 `0xC77DFF`**；lang 中/英 `clipboard.tooltip.0` 加 `§d` 标记与三色说明；
  版本 → **`3.24.0-fix1`**；CHANGELOG 记录 (54)、MOD_MAP 外观约定、README×2。
- 产物：`build/libs/AE2-QoL-3.24.0-fix1.jar`（**1,819,553 B**，
  SHA256 `72C21052A3DC465C9FE5E5BF1469ADA69BE965CF6A87C03339D602AEF0028AD6`），构建 `BUILD SUCCESSFUL`（`EXIT=0`）。
- **坑位复现**：用源码方法名 grep 1.7.10 编译产物查不到方法 —— 产物里是 **SRG 名**
  （`getColorFromItemStack`→`func_82790_a`、`addInformation`→`func_77624_a`、`onItemRightClick`→`func_77659_a`、
  `onItemUse`→`func_77648_a`）。核对要用 SRG 名或看 `-c` 的 `ldc` 常量。
- [ ] 部署（待确认游戏未运行）＋ 用户实测：剪贴板图标应为**紫色**，与绿（通配样板）/青（生成器）区分。

### ★ 当前（3.24.0 轮，2026-10-02）

- [x] **新增 MK.IV（360 样板槽）**：`ph/MTEPatternCraftingBufferMKIV.java` = MK.III 的复制品，只改
      `PATTERN_SLOTS=360`（`TOTAL_ROWS` 自动 40）、`MTE_ID=32109`、内部名 `…me.mkiv`；MK.III 保持 144/32108 不动。
      注册在 `PhIntegration`（同一 PH 守卫），配方 **X = MK.III ×1** + 大师/高级电路，并把 `MKIV.Inst` 注册进
      AE2 接口终端注册表；创造页追加 `mkivStack`。
- [x] **修既有 bug：MK.III/MK.IV「样板不进存档」**。根因：PH 只在 `PatternDualInputHatch$Inst` 里读写
      `patternSlots`/`multiplier`，我们的方块实体是**跨包子类、不在那条链上** ⇒ 重进世界样板全丢。
      修法：新增 `ph/PatternSlotPersistence`（PH 键名兼容）+ 给 `MixinPatternDualInputHatchAccess` 加 5 个
      `@Accessor`（customName/additionalConnection/allowopt/normalopt/saved）与 1 个 `@Invoker`
      （updateValidGridProxySides）；两台机器的 `loadNBTData`/`saveNBTData` 都接上。
- [x] **新增「样板剪贴板」物品**（`item/ItemPatternClipboard.java`，只在装 PH 时注册）：右键空中切模式
      （复制/粘贴/剪切）、潜行+右键空中看状态、右键机器执行；只对 MK.III/MK.IV 生效；**全部服务端逻辑、不新增网络包**
      （样板数据不过网）；剪贴板存玩家 `PlayerPersisted`（跨维度、退出重进都在）；剪切 = 先写入剪贴板成功再清空源。
- [x] 构建 `BUILD SUCCESSFUL`（无管道取码 `EXIT=0`）+ 产物核对（新类入包；`javap -constants` 实证
      `MTE_ID=32109`/`PATTERN_SLOTS=360`/`TOTAL_ROWS=40`；两台机器均有 save/load；包内 lang 含新键）。
      产物 `build/libs/AE2-QoL-3.24.0.jar`（**1,819,391 B**，
      SHA256 `42756A0AA120D07504B989D008DA1FA6CDA66B5A44A3E6D521AC6DC997ACC4AF`，含更新后的指南页）。版本 → `3.24.0`。
- [ ] **待用户实测**：① 创造页能看到 MK.IV、用 MK.III×1+电路能合成；② MK.IV 装到多方块上，AE2 接口终端与
      本模组终端都能看见它、样板窗 9×9 可滚动 40 行；③ 剪贴板「复制 → 粘贴」把 144 张样板与倍率搬到 MK.IV；
      ④ **存档修复验收**：MK.III 与 MK.IV 各放几张样板 → 退出 → 重进 ⇒ 两台都还在；
      ⑤ 对非我们机器右键剪贴板应提示"目标不是本模组的样板总成"且无改动。
- [ ] **部署**：等用户完全退出游戏后部署本地实例（服务端那份需用户自己上传）。

### ★ 当前（3.23.2-fix1 轮，2026-09-28）

- [x] **修「专用服务器上右键打不开 Wild 窗口 / 批量样板生成器界面」**。根因（**服务端日志实证**）：这两个界面是搬运来的
      **MUI1** 窗口，其 `getServerGuiElement`（服务端那一半）**也调用 `createWindow(...)`**，而窗口类里含客户端专用代码
      （fix43 起「改」按钮 = `Minecraft.getMinecraft().displayGuiScreen(new GuiTextInputDialog(...))`）⇒ 专用服务器上
      Forge `SideTransformer` 拒绝加载客户端类（`NoClassDefFoundError: net/minecraft/client/gui/GuiScreen` /
      `Attempted to load class bdw for invalid side SERVER`）⇒ FML 取不到容器 ⇒ **开窗包不发** ⇒ 客户端「完全没反应」；
      单机是 CLIENT 侧故正常；其它界面走 MUI2/原版容器故正常。
- [x] 修法（方案 A）：新增 `merged/ServerSafeModularContainer.slotless(player)`（空 `ModularWindow` + 零槽位 `ModularUIContainer`，
      异常记 WARN 不静默）；`wildport/gui/WildcardGuiHandler` 与 `apgport/gui/GuiHandler` 的 `getServerGuiElement` 只返回它，
      **窗口只在 `getClientGuiElement` 构建**；顺手降级 `[AE2PatternGen] …Side=SERVER/CLIENT` 两条 INFO 为 DEBUG，
      并删除 `ItemNetworkDataStick.hasData` 热路径调试日志（实测单个会话 4146 条）。
- [x] 构建 `BUILD SUCCESSFUL`（无管道取码 `EXIT=0`）+ **产物字节码核对**（服务端方法只剩 `slotless`/`FMLLog.fine`，
      无 `createWindow`/窗口类）。产物 `build/libs/AE2-QoL-3.23.2-fix1.jar`（**1,797,885 B**，
      SHA256 `FB5BBC5DAF05660CF0FFF7458A6212439D4CD421A4B5C9E2D085852D48A9501F`）。版本 → `3.23.2-fix1`。
- [ ] **待用户实测（必须在专用服务器上）**：① 右键两个物品都能开窗；② 服务端日志不再有 `NoClassDefFoundError: GuiScreen`；
      ③ Wild「改」→确认→能重开、生成器对照表选行→能回生成器；④ 单机与其它界面不受影响；⑤ `hasData`/`[AE2PatternGen]` INFO 噪声归零。
      **服务端 jar 需用户自行上传**（托管机我只部署了本地实例）。
- [ ] 回退方式：`git revert <本提交>`；若服务器上仍失败，看服务端是否有
      `[AE2QoL] 服务端无槽位容器创建失败：…`（那时改用纯原版 `Container` 的 B 方案）。

### ★ 当前（3.23.2 轮，2026-09-28）

- [x] 只读取证「原版/整合包是否已有带 NBT 的中键取物」⇒ **整合包 SNL 自带**（详见 CHANGELOG 记录 (50)、`docs/mixin_notes.md` 已知风险第 9 条）。
- [x] `git revert` 删除 3.23.0/3.23.1 自研实现（-552 行），**保留 fix54 的 AE2 取物补发**；版本 → `3.23.2`；全量构建 + 产物核对通过。
- [x] **已部署 3.23.2 到 `GT_New_Horizons_2.9.0-beta-3_Java_17-26` 实例**（2026-09-28；前置进程判据未命中 → 旧 `AE2-QoL-3.23.1.jar` 移入 `_ae2qol_jar_backup\prev-AE2-QoL-3.23.1.jar` → 复制新 jar → SHA256 `54423272…` 一致 → `mods` 内只剩 **1** 份）。
- [ ] **待用户实测 4 项**：① 创造模式 Ctrl+中键点"装了东西的箱子" ⇒ 物品 lore 多 `(+NBT)` 一行；② 放下 ⇒ 内容原样回来（SNL 写回）；③ 普通中键行为不变（远程取物、**无** NBT）；④ 生存模式 fix54 的 AE2 取物补发仍正常（弹「要合成多少个」）。
- [ ] **文档债（本轮未清，如实登记）**：fix44–fix53（对照表 / 中文输入对话框 / UI 修整 / Wild 重开）与 3.23.0/3.23.1 **没有**逐条 CHANGELOG 记录，README 也停在 fix43 之前；需要时单独一轮补齐。
- [x] **2026-09-28 追加（只读审计，未动代码）**：Wireless Nexus 1.0.2 的版权实测为 **LGPL-3.0**（非 MIT；上游 `LICENSE` 交叉验证；`resources/LICENSE` 是未填写的 MIT 占位；上游无 `LICENSE-template`），
      吞并可行性审计已完成并落成文档：`docs/DESIGN_wireless_nexus_merge_audit.md` + `docs/THIRD_PARTY_NOTES.md` §六 + `CREDITS.md` 第 8 条 + CHANGELOG 记录 (51)。**未吞并、未构建、版本仍 3.23.2**。
- [ ] **待用户决定（吞并 Wireless Nexus）**：收益 = 少一个 jar；成本 = LGPL-3.0 §4 合规四件套 + 4 个硬坑（同名 modid 双注册 / 存档契约与两参 `registerBlock` 的域 / 本项目缺 late mixin 注册面 / 两个同目标类 mixin 共存）。
      用户已选：动机=减少一个 mod 文件、保留原 modid `ae_wireless_nexus`、以后可能公开分发。若实施，版本按"加功能"→ **3.24.0**，并须先让用户删除实例里的独立 `【私货】ae_wireless_nexus-1.0.2.jar`。
- [ ] 未推送：`git push` 待用户指示。

### ★ 当前主线：v7 材质接入（fix45/fix46，已提交，待实测）

**已完成**
- [x] 定位 8 轮紫黑根因：`registerIcon` 对新路径恒返回 missingno（UV 证据）。
- [x] 用户选定方案 B；实现 `MixinTextureMap` 图集尾部补注册，并打通 `ModTextures.registerBaked` 渲染链。
- [x] 万能维护仓从方案 R2 回归 GT 状态贴图；v7 生效时使用自有分面贴图。
- [x] 产出并更新 `docs/v7-材质方案结论档案.md`（8 条已证伪路径 + 方案 B 实施档案 + 行为矩阵）。
- [x] fix46 修掉"装包后机器透明"：删除"只注册一次"开关 + 退化 UV 兜底 + 非 null 兜底图标。
- [x] fix45/fix46 完整离线构建通过，版本号已随 fix47~fix49 迭代到 `3.19.0-fix49` 并提交（`63153ed`）。

**待办（按优先级）**
- [ ] **P0 用户实测方案 B**：部署 fix49 后，先不装完整包确认 8 台全为 GT 原样；再置顶完整包确认 FRONT/TOP/SIDE 分面正确。
- [ ] **P0 用户实测开关**：`v7_textures=auto/on/off` 三态分别重启验证，`off` 必须完全回退。
- [ ] **P0 用户实测维护仓**：确认发光层、启用/停用状态恢复；GT 原版维护仓不再被连带改外观。
- [ ] **P0 用户实测 fix47/fix48/fix49**：世界中键取物三态（见 4.0）；旧存档终端迁移（见 4.-1）；
      b3 依赖升级后 6 处 API 断裂（`RenderBlockExIOPort`/`RenderQuestDetector`、`applyClientSwap`、`getNameSuffix`）的实际表现。
- [ ] **P1 日志判读**：`[AE2QoL-TEX] getIcon HIT` 的 UV 互不相同且非 0 为成功；全 0 = 未进图集，完全相同 = missingno。
- [ ] **P1 方案 B 异常处理**：若 Angelica 或资源重载导致不生效，按日志决定是否需要追加 reload 后重注册逻辑。
- [ ] **P2 清理无效路径代码**：用户实测通过后移除 `V7TextureStitchHandler` 死代码，并把 `STITCHED` 旧通道降级或删除。
- [ ] **P2 诊断日志清理**：`ModTextures` 中的 `HIT_LOGED`/`MISS_LOGED`/`[AE2QoL-TEX]` 输出待收尾时移除或降级。
- [x] **P2 文档收尾（2026-09-25 完成）**：已更新 `docs/MOD_MAP.md`、`docs/mixin_notes.md`、
      `README.md`/`README.en.md`（本版变化 + 依赖对照表）、`docs/GTNH-构建与代码参考.md`、`docs/GTNH-迁移移植指南.md`。
      剩余可选：用户实测通过后再把 `MOD_MAP` 中"方案 P 遗留"字样与实测结论对齐。

**已知约束（勿重复踩坑）**
- 构建必须 `JAVA_HOME=E:\java17`（系统默认 Java 25 会失败）。
- 打包资源包必须用 `jar cfM`，**禁用 PowerShell `Compress-Archive`**（产出反斜杠条目 → 资源全 MISSING）。
- 1.7.10 资源包列表**越靠后优先级越低**，我们的包必须置顶。
- 部署 jar 前**先删旧 jar**，新旧不能共存。

### 本轮稳定性整改（暂停）

- [ ] 按 A01–A19 整改并建立可重复回归证据。
- [ ] 构建与制品检查；专用服真实验收单独记录，未测项不标通过。

### 上一轮 fix43

- [x] 堆叠上限改为 64，Java17 构建并回填结果。
- [ ] 另行获批部署后实测普通/相同 NBT 堆叠、不同配置不混堆及安装拆卸。

### 上一轮 fix42

- [x] 完成单入口修复、Java17 构建、隔离回归、文档同步并回填真实结果。
- [ ] 用户批准部署后，在真实客户端验证物品、流体、快速切换与原生/Chromatic Tooltip。
- [ ] 后续修复仍按问题逐项确认；不得因本次授权顺带处理 A01–A19。

> 阶段 3 已全部处理完毕：下列任务 1~12 均在 fix22~fix38 中完成或明确标注保留原因；
> 任务 13~15 属「需实机复测/需专门环境」的遗留项，交由下一轮实测决定。

### 已完成（对应提交见 `docs/STATIC_AUDIT_ISSUES.md` 状态列）

- [x] 任务 1（P0-001）滚轮替换包刷物漏洞 —— `7b5bf86` fix22
- [x] 任务 2（P1-010）合并终端重命名越权 —— `7b5bf86` fix22
- [x] 任务 3（P1-002/P1-011）网络包鉴权 —— `9eebd03` fix27、`5dbee32` fix28
- [x] 任务 4（F1）样板上传目标选择与工作台配方识别 —— `ca4120f` fix29、`c0f2f21` fix31
- [x] 任务 5（F14）智能倍增服务端生效 —— `0d2f500` fix23，通知与溢出补充修复见 `2b0790e` fix35
- [x] 任务 6（F6）合成完成通知 —— `0d2f500` fix23，覆盖逻辑补强见 `2b0790e` fix35
- [x] 任务 7（F4）NEI 悬浮提示 —— `2a71072` fix24
- [x] 任务 8（F17）无限元件 U 键查看 —— `ecdeb6c` fix26
- [x] 任务 9（F22）库存统计终端恢复注册 —— `bb45f36` fix30
- [x] 任务 10（P1-007/P1-008/P1-009）持久化与迁移 —— `ed9b907` fix33、`2b0790e` fix35
- [x] 任务 11（P1-018/P1-019/P1-020/P2-025）合成与数值边界 —— `2b0790e` fix35、`e7a5702` fix36
- [x] 任务 12（P1-012/P1-013/P1-021/P1-031/P1-032）生命周期与并发 —— `186f82e` fix34、`a748ec3` fix38、`ed9b907` fix33

### 仍需实机或专门环境（下一轮）

- [ ] 任务 13（F5/F10 UI 与无线连接稳定性）书签面板数量/可合成显示、无线收发器 UI 观感、无线连接概率断开：需用户复测确认具体触发条件
- [ ] 任务 14（F15）合并终端样板回读卡顿、需重开 GUI 才刷新：需用户在新 JAR 上复测并给出复现步骤
- [ ] 任务 15（P2-029）GTNL/PH 可选依赖裁剪场景 Mixin 验证：需专门的裁剪环境启动验证

---
## 六、项目固定约束（所有智能体必须遵守，不得修改）

1. 运行环境：Minecraft 1.7.10 Forge（本工程实际使用 Java 17 工具链 + Jabel 现代语法，编译目标仍为 Java 8 字节码）
2. 权限边界：仅允许读写本项目目录内文件；`reference_src` 为只读参考（当前有效目录 `E:\wzt\MC\modcreater\reference_src_290b3`，旧的 `reference_src_290b1_已过期` 已废弃），禁止复制其源码入库；测试实例严格只读——当前基线实例 `E:\wzt\MC\PL genmulu\GT_New_Horizons_2.9.0-beta-3_Java_17-26`（fix48 起），历史实例 `E:\wzt\MC\PL genmulu\GT_New_Horizons_2.9.0-beta-1_Java_17-25(1)`
3. 代码规范：遵循原有代码风格，不擅自大规模重构旧代码
4. 兼容要求：不破坏 GTNH 原版机制，兼容对应版本的 AE2、格雷科技本体
5. 安全规则：禁止自动执行删除文件操作，删除操作必须人工确认；部署 JAR 到测试实例前必须单独征得用户同意
6. 构建要求：修改代码后必须通过 gradle 编译验证，无报错（构建方式见第八节）
7. 版本对齐：所有配方、参数、数值与 GTNH 官方设定保持一致
8. 提交约束：一个修复一个 commit；代码、文档、版本号变更放在同一 commit。历史遗留的 `build_compile*.log` 已于 fix47（`63153ed`）随"清理确认无用的残留文件"一并移除并入库，**不再作为保留项**；如需重新生成构建日志，按需放临时目录，不要入库。

---

## 七、已否决方案（避免重复踩坑）

- Tooltip 按“最近一次文本 + 1 秒时间窗”全局去重：会跨物品/界面抑制相同文本，不标识一次渲染；本轮移除。这是静态风险，不冒称已在游戏复现。
- Tooltip 只在 `currentTip` 上做 contains 检查：当前 Compat 的通用与物品路径使用独立列表，合并前看不到另一列表中的重复行；不作为根因修复。
- 只读 Compat 上游 main 就添加另一种流体适配：本实例 1.0.31 实际走 `GTUtility.getFluidDisplayStack`；必须以已安装版本为准。

- 方案名称：为 F22 库存统计终端在 `init` 阶段用 `try-catch` 防御层 + RFB `childDelegations` 注入绕过启动崩溃
  - 否决原因：已尝试 5 轮（槽位调整、catch 防御、诊断输出、RFB childDelegations 注入、`try-catch` 兜底）均未解决；崩溃本质是 init 阶段 Log4j/RFB 类加载链路二次失败，异常被掩盖，继续加固只会掩盖根因，需先拿到 crash-report。
- 方案名称：样板上传**只**按「机器中文名」在网络内自动匹配目标供应器（作为唯一判据）
  - 否决原因：同名机器多台时命中不确定，实测已出现「传错目标」；工作台合成类配方写的是 `crafting` 标记，无法据此反查 GT 配方池。
  - 现行做法（fix40/fix41）：机器名只用于「记住玩家上次选过的目标」这一层，目标判据本身改为「维度 + 坐标 + 部件朝向」稳定 key（`util/ProviderLocator`），并配合上传失败回执。若要做到 GTNH-ECO 那种首次即命中，需另做基于配方池反查的配对，见「关键知识笔记」中的对照分析。
- 方案名称：用**代码注册自定义贴图路径**来给 8 台机器换 v7 材质（共 8 轮尝试）
  - 否决原因：GT `registerIcon` 对运行时新造路径**恒返回 missingno 占位贴图**，游戏内必紫黑。
  - 已证伪的 8 条路：① `GTCustomBlockIconContainer`（GT 队列）② vanilla `TextureStitchEvent.Pre` 静态注册 ③ 实例注册+机箱兜底 ④ 资源可达性检查 ⑤ 换命名空间 `gregtech:blocks/ae2qol/` ⑥ 换时机到当前 atlas ⑦ 条件开关 `isReady()` ⑧ 覆层漏写 `.extFacing()`。
  - 决定性证据：25 张不同贴图注册后 **UV 完全相同**（`[0.17187744,0.5273462]-[0.1757788,0.53124756]`，宽 0.0039 ≈ 16px@4096）= 同一个 missingno 格子；且 missingno **非 null、名字正确、16×16**，极具欺骗性。
  - **当时的现行做法**：复用 GT 已有路径 + 资源包**同名覆盖**（对标 Modernity-GTNH，它不注册、零时序问题）。
    注意：该结论随后被**方案 B 取代**——fix45/fix46 证明「在方块图集 `registerIcons()` 阶段补注册自定义路径」可行，
    与原结论的"直接调 `registerIcon` 对新路径恒 missingno"并不矛盾（是注册时机不同）。详见 `docs/v7-材质方案结论档案.md` 第一、六节。
- 方案名称：把 v7 的 FRONT/TOP/SIDE 三张图分别塞进 `getTexturesActive` 返回的 `ITexture[]` 三个元素
  - 否决原因：GT 的 `getTexturesActive` 返回值是**叠加在同一批面上的多层覆层**，不是「第 1 个给正面、第 2 个给顶面」；三张叠在一起显示错误。
  - 现行做法：覆层**不分面**，一张图由 `extFacing()` 决定朝向，整机统一。
- 方案名称：用 `TextureFactory.of(IIconContainer)` 构建 GT 覆层
  - 否决原因：丢失朝向信息（缺 `.extFacing()`），覆层被贴到错误的面。必须与 GT 自身写法一致：`TextureFactory.builder().addIcon(...).extFacing().build()`。

- 方案名称：合并终端 `Shift+滚轮替换` 直接 `slot.putStack(candidate)` 完成替换
  - 否决原因：服务端信任客户端槽号且不从 ME 网络真实扣除，可被伪造包写入玩家真实背包槽，形成刷物漏洞，必须改为槽对象白名单 + 网络扣除。

---

## 八、关键知识笔记

**回调约定（fix42 起，当前仍有效）**

- `handleTooltip` 原样返回；`handleItemTooltip` 是唯一追加入口；无时间/文本全局状态，无 Chromatic 存在标志。
- 当前 Compat 1.0.31 的流体上下文转换为 GT 展示物品，进入已有 `NetworkInventoryCache.query`。真实桶/单元仍按物品计数，不能为了“支持流体”改此语义。
- `buildNetworkLine` 与接手工作区版本逐字对比未改；缓存与格式化文件 SHA256 未变。F4 文本不是 `MixinNEIRecipeWidget` 生成；该 Mixin 只绘制角标。

**构建与验证**

- 当前 MCP/Git Bash 命令：`env JAVA_HOME=/e/java17 GRADLE_USER_HOME=C:/Users/29357/.gradle ./gradlew build --offline -x spotlessJavaCheck -x spotlessCheck`。新构建结果见第十节。
- 构建命令（PowerShell）：先 `$env:JAVA_HOME='E:\java17'`、`$env:GRADLE_USER_HOME='C:\Users\29357\.gradle'`，再执行 `.\gradlew.bat build -x spotlessJavaCheck -x spotlessCheck --offline`；仅快速编译用 `compileJava`。
- 历史构建日志 `build_compile.log`/`build_compile4.log`（2026-09-15/16 生成）曾报 `StockMonitorTerminal 未实现 ISidedInventory 的 canInsertItem(int,ItemStack,int) / closeInventory()`。2026-09-17 用当前基线源码复核时，`compileJava` 与 `build` 均 `BUILD SUCCESSFUL`（Gradle 按内容哈希判定已编译成功），说明该历史报错不对应当前源码状态；若后续再次出现同类报错，应以新日志为准重新定位，不要直接套用旧结论。
- 测试实例只读；部署新 JAR 需单独批准。产物目录 `build/libs/`，当前产物为 `AE2-QoL-3.19.0-fix49.jar`（另有 `-dev`/`-sources` 变体，**不要部署**）。历史上 fix13/fix14/fix38/fix39 等旧产物已不在目录中，不要再引用旧产物名。

**版本与文档状态（2026-09-25 核实）**

- 版本号全项目统一为 `3.19.0-fix49`：`gradle.properties`、`src/main/resources/mcmod.info`、`README.md`、`README.en.md`、`CHANGELOG.md` 一致。
- 根目录 `mixins.ae2_qof.json` 与 `src/main/resources/mixins.ae2_qof.json` SHA256 完全一致（打包实际使用 resources 版本）。
- 发布产物：`build/libs/AE2-QoL-3.19.0-fix49.jar`。
- 当前源码规模：`src/main/java` 下 **210 个 Java 文件**（fix41 审查快照为 203）。
- 当前 Mixin 清单（`mixins.ae2_qof.json` 共 **29 条**）：通用 13 条（含 `ae.MixinPacketPickBlock`、`gt.MixinBaseMetaTileEntityIdMigration`、`client.MixinTextureMap`）、client 16 条；详见 `docs/MOD_MAP.md` 与 `docs/mixin_notes.md`。

**关键机制结论**
- **RFB `childDelegations` 注入已彻底删除（fix39）**：该补丁最初为绕开被误判的 RFB 类加载问题而写，但旧实现只处理 `List`/`String[]`、真实字段是 `HashSet`，因此从未生效。修复类型判断让它真正生效后，`net.minecraftforge.*` 被委托给子类加载器，绕过 RFB 的 `ExtensibleEnumTransformer`，导致 lwjgl3ify 枚举扩展失效、Railcraft `GeodePopulator` 静态初始化抛 `was not made extensible` 崩溃。**任何智能体不得再次加入该注入**；F22 崩溃的真实根因是 MTE ID 重号（见上）。

- F1 上传策略：strategy1 唯一供应器直传 → strategy2 按「记住的机器名（含 `@D维度 x,y,z` 后缀）」匹配 → strategy3 手动选；工作台类配方强制 `apu:recipeMap=crafting` 走独立分支，不再预填「合成」关键词；供应器列表按样板可接纳性过滤，同名机器聚合为一张卡片并固定指向空槽最多的那台。

- **供应器稳定定位（fix41，重要）**：供应器 ID 从 `System.identityHashCode`（内存地址派生值，随区块卸载重载、机器拆装、服务器重启失效）改为「维度 + 坐标 + 部件朝向」稳定 key，由 `util/ProviderLocator` 计算。该 key 随 `ProvidersListS2CPacket.locationKeys` 下发，上传时由 `UploadPatternPacket.locationKey` 回传；服务端 `ProviderLocator.find` 先按 key 匹配、失败再回退旧 ID。改网络包字段时必须客户端与服务端同时升级。
- **上传失败要有回执（fix41）**：新增 `network/UploadFeedbackPacket`（S2C）与语言键 `ae2_qof.info.upload_target_missing` / `upload_rejected` / `upload_no_permission`。以后新增服务端失败分支时，请一并调用上传处理器的 `notify`，不要只写日志。
- **样板可接纳性判断（fix41）**：`RequestProvidersListPacket.acceptsPattern` 与服务端实际写入都要遍历全部空槽（用 `isItemValidForSlot` 判断），不能只看第一个空槽——分类型样板槽会导致误判。
- **GUI 布局约束（fix40）**：`GuiProviderSelect` 采用 标题 / 搜索 / 列表 / 操作按钮 / 配方映射 五区纵向排版，各区域纵坐标由 `computeLayout()` 独立计算。新增控件必须走这套布局，不要再把多个控件放在同一个 Y 上（fix31 的控件互相遮挡即由此产生）。

**GTNH-ECO 配方识别与投递机制（2026-09-18 分析，供对照参考）**

参考源码（只读，禁止复制入库）：E:\wzt\MC\modcreater\GTNH-ECO-1.7.10-main，核心在 crafting/upload/ 下
PatternUploadTarget.java、PatternRecipeMatcher.java、PatternRouteKey.java、PatternUploadSession.java。

- **识别配方**：不依赖名字与映射表。把样板输入拆成物品/流体列表，逐个调用 GT 配方池的 findRecipeQuery().items(...).fluids(...).filter(输出匹配).find() 反查，命中即确定 recipeMap。
  关键细节：NEI 生成加工样板时会省略「虚拟电路」，因此先原样查一次，查不到再补电路号；matchesAnyIntegratedCircuit 会把电路号从 0 到上限逐个试，解决带电路配方的识别。
- **机器能力档案**：每台可收样板的机器都记录它能服务的 RecipeMap 与电路号。ME 接口贴着的机器通过 IInterfaceHost.getTargets() 遍历六面、读相邻 GT 机器的配方池得到；多方块样板输入仓则顺着 processingLogics 反查它服务的多方块。ECO 还会探测 ProgrammingCover（可编程覆盖板）。
- **匹配与投递**：先按 recipeMap 过滤，再按电路号过滤，再看有无空槽，最后按「是否来自真实机器 → 电路号吻合度 → 空槽数」排序取最优，全程无需玩家选择，首次即可命中。
- **我们与它的差距**：我们没有做「反查配方池 + 读机器张贴的配方池」这套配对，而是「玩家选一次 →
  按机器名记住」。因此首次遇到某配方且多台可收时仍会弹窗；选过一次之后可自动命中（fix40 已把
  记忆 key 对齐修正）。要做到全自动，需要新增机器侧配方池探测，属独立一轮的改动，尚未实施。

- **反面教材（fix31→fix40）**：照抄其它模组的界面外观、但未安排本模组自有控件的布局，会导致
  控件互相遮挡（fix31 把映射输入框与 添加/删除/刷新/取消 画在同一行）。参考外观可以，但必须
  按本模组实际功能重新排版并做窗口自适应。
- F6 通知条件（fix23 后）：`submitJob` 只要拿到返回值就记录下单玩家与产物；完成时若玩家背包没有绑定同网络的无线终端，退化为直接通知本人。`submitJob` 返回 null（CPU 忙）时保留进行中任务的通知状态（fix35）。
- F14 倍增条件：任务值 > 1、配方非 craftable、宿主实现 `ISmartDoublingMedium` 且开关已启用；`getMaxMultiplier` 有多个提前返回 1 的分支（未启用、craftable、流体接口、假合成、`BlockingMode != NONE`、`hasItemsToSend()`、无 adaptor）。
- F22 根因（重要，含 fix48 更新）：MTE ID **32001 曾被 GT 本体 LegacyUniversalChemicalFuelEngine 占用**（fix30 先改到 32101）；**b3 起 32101 又被 fissionevolved 占用**，故 fix48 再让位到 **32107**（配套自适应电网终端 32106）。可用 `docs/dumps/metatileentity.csv` 查任意 MTE ID 是否冲突。换号必须配套存档迁移（`MixinBaseMetaTileEntityIdMigration`），否则旧存档终端配置丢失。
- CoverRegistry：已统一存主世界 `loadItemData`（P1-007），旧 per-dimension 数据做一次性合并迁移；打开统计终端时刷新在线/存在状态（P1-008）。
- 线程与平台判定用 `Platform.isServer()/isClient()`；网络包统一走 `ModNetwork.CHANNEL`，服务端任务通过 `ServerTerminalHelper.scheduleServerTask` 回主线程。
- 生命周期：`MyMod.serverStopping` → `CommonProxy.serverStopping`，统一保存并清空自适应电网、无线频道/方块链接、供应器缓存；客户端 `WorldEvent.Unload` 清空高亮与 NEI 库存缓存。
**协作与环境注意**

- **工作流程已固化为 skill**：项目版 `ae2qol-workflow`（`.dsh/skills/ae2qol-workflow/SKILL.md`，随仓库走）；
  另在 `DSH_HOME\skills\evidence-first-workflow` 放了一份**与项目无关的通用版**，其它项目也会自动命中。
  两者同时命中时**以项目版为准**（项目版含本项目构建/实例/依赖与专属坑位）。
  修改流程时请同步这两份（通用版只放可迁移内容）。

- 当前（2026-09-25）会话平台为 **DeepSeek Harness（DSH）**，工具链为原生文件读写（read/edit/write）+ PowerShell；下一位接手者请按自己的平台重写本节，不要把旧平台的专用入口（PortableGit Bash、MCP `apply_patch`、`expected_versions`）当成必需步骤。
- 构建统一以 PowerShell 命令为准（见上），不再依赖 Git Bash 的 `env JAVA_HOME=...` 写法。
- fix41 审查快照为 203 个 Java 文件，按功能域审查，未做逐分支形式化证明；当前源码 210 个文件，新增部分（`ItemIdentity`、`WirelessEnergyTransfer`、`MixinTextureMap`、`MixinPacketPickBlock`、`MixinBaseMetaTileEntityIdMigration`）在 fix41 审查范围内**未被覆盖**。

---

## 九、历史会话操作日志

### 2026-10-02 · 3.25.0 提交 1/2：线程引擎 + 维护仓「线程」页

- Stage 0（4 轮提问）→ 用户拍板：沿用维护仓线程字段/上限 64/**每线程独立进度**/**第三方也要生效**/**缺电自动降线程**/替掉旧逻辑；
  另追加要求"**必须能看见每条线程的进度**"⇒ 先出线框稿（维护仓页 + WAILA），用户敲定后开工，**分两个提交：先 GUI，后 WAILA**。
- 取证：各家族共享 `doCheckRecipe()`（GT 原生 `checkProcessing():1103`；TST `HephaestusAtelier:512`、`GT_TileEntity_IndustrialMagicMatrix:559`）
  与 `incrementProgressTime()`；GT 原生一次只跑一个配方 ⇒ 线程只能在机器之外维护，机器那套字段当"外壳"。
- 实现：引擎（64 槽状态/汇总/缺电降级/维护仓→主机反查/`Row` PacketBuffer 序列化）+ 两个注入点 + 维护仓两页界面（MUI2 实时同步）+ 中英 lang。
- 踩坑（值得记）：MUI2 的 `GenericListSyncHandler` 序列化器是 **PacketBuffer** 形式（`static void write(PacketBuffer, T)` / `static T read(PacketBuffer)`），
  不是 NBT；`Row` 必须做值语义 `equals/hashCode`，否则每 tick 都判定"变了"而狂发包。另：`@Shadow` GT 的 `processingLogic` 是 **final** 字段，必须带 `@Final`。
- 版本 3.25.0；构建 `BUILD SUCCESSFUL`（`EXIT=0`）；产物 `AE2-QoL-3.25.0.jar`（1,838,052 B，SHA256 `3637B089…`）。

### 2026-10-02 · 3.24.0-fix2：修「剪切/粘贴后样板窗不立即刷新」（客户端 TE 副本没有下发通道）

- 用户实测：剪切/粘贴后机器的样板窗格子不刷新；**关窗重开无效**、**走开再回来才正确**；AE2 侧一直即时正确。
- 取证（只读）：① 窗里格子读客户端 TE 的 `pattern[]`（`MKIII:422-424` + `ModularSlot`，`Arrays.asList(array)` 绑数组对象）；
  ② 剪贴板只改服务端数组 + `onPatternChange()`/`refresh()`（只影响 AE）；③ 实例 GT jar 字节码：**无 `issueClientUpdate`**、
  `issueTileUpdate()` 是 `Code: 0: return`、`BaseMetaTileEntity` 不实现 `getDescriptionPacket` ⇒ 没有下发通道；
  ④ 1.7.10 区块包内含 TE 完整 NBT ⇒ 只有区块重载能刷新。
- 实现（用户选"方案 A"）：`ph/PatternClientSync`（原版 `S35PacketUpdateTileEntity` → 只发区块跟踪者）+
  `PatternSlotPersistence.load` 改原地写入 + 剪切/粘贴后各调一次；版本 `3.24.0-fix1` → **`3.24.0-fix2`**。
- 验证：`BUILD SUCCESSFUL`（`EXIT=0`）；`javap -c` 实证 `new S35PacketUpdateTileEntity(IIIILNBTTagCompound;)`；
  产物 `AE2-QoL-3.24.0-fix2.jar`（1,821,856 B，SHA256 `04804B36…`）。
- 同轮另一问题（**未解决**）：样板网格第一列显示不全 —— 已排除"左滚动条"猜测（字节码证明滚动条在右侧），
  等用户局部放大图再定案。**教训**：先用字节码把假设打掉，比在界面上盲改省事。

### 2026-10-02 · 3.24.0-fix1：样板剪贴板补图标染色（用户追问材质/本地化/tooltip）

- 用户追问后逐项自查：**本地化键 ✅**（3.24.0 新增中/英各 25 条，已在 jar 内核到）、**tooltip ✅**（MK.IV 机器
  tooltip + 3 行 desc；剪贴板 addInformation 三行用法 + 当前模式）、**材质 ❌ 缺口**（剪贴板漏染色；MK.III/MK.IV 无专属贴图）。
- 按用户选择只补剪贴板染色：`getColorFromItemStack` → 紫 `0xC77DFF`（绿/青已被通配样板、生成器占用），
  lang tooltip 首行加 `§d`；版本 `3.24.0` → `3.24.0-fix1`；MK.IV 外观不改并登记为外观约定。
- 验证：`BUILD SUCCESSFUL`；`javap -c` 实证 `func_82790_a`（SRG 名 = getColorFromItemStack）字节码为
  `ldc // int 13073919` = `0xC77DFF`；包内 mcmod.info 两条目与 lang 均已是新值。
- 教训：**核对 1.7.10 产物必须用 SRG 名**（或看 `ldc` 常量），按源码方法名 grep 会误判为"方法没编进去"。

### 2026-10-02 · 3.24.0：新增 MK.IV（360 槽）+ 修「样板不进存档」+ 样板剪贴板

- 工具平台：DeepSeek Harness（DSH Web GUI）｜模型：DeepSeek-V4.1-Flash
- 由来：用户先讨论 Apeiron 的功能对比（二合一输出总成、并行手法），最后定下"**自己做 MK.IV（360 槽）+ 用剪切/粘贴工具搬家**"，
  并要求**顺手修 MK.III 疑似不写档**。三条一起交付在 3.24.0。
- 关键取证（决定做法）：
  1. **PH 的存读档只在它自己的内部类 `PatternDualInputHatch$Inst`**（`PatternDualInputHatch.java:533/558`），
     我们的方块实体是跨包子类 ⇒ **从未保存 `pattern`/`multiplier`**（全仓与 GT 侧都没有别的写入者）⇒ 这就是"样板丢"的根因；
  2. PH 的键名/语义：`patternSlots` 的 `i0..iN`（`ItemStack.writeToNBT`）+ `multiplier`（**最小 1**）+
     `customName`/`additionalConnection`/`restrictToInt`/`allowopt`/`normalopt`/`saved` + `getProxy()` 读写；
     `allowopt` 在 PH 里**默认 true**（老档缺键时不能按 `getBoolean` 的 false 处理）；
  3. `PATTERN_SLOTS` 是 `public static final` 且被**私有** `ae2qol$ensureSlots()` 引用 ⇒ **继承覆盖常量无效**，只能复制类；
  4. `getProxy()` 是 `IGridProxyable` 的公开方法、`refresh()` 也是 public，但 `updateValidGridProxySides()` 是 private
     ⇒ 需要 `@Invoker`；5 个伴生字段是包私有/private ⇒ 需要 `@Accessor`。
- 实现要点（详见 CHANGELOG 记录 (53) 与 `docs/MOD_MAP.md` 的 MK.III/MK.IV 段）：
  `PatternSlotPersistence`（共享存读档）+ accessor 扩展 + MK.IV 类 + `PhIntegration` 注册（MK.IV 与剪贴板）+
  `AE2QoLCreativeTab` 追加 + 中英 lang + 指南/文档同步 + 版本 3.24.0。
- 验证：构建一次通过；`jar tf` 新类全在；`javap -constants` 实证 32109/360/40；两台机器均有 save/load；包内 lang 有新键。
- **未做/留给下一轮**：①②③（样板剪贴板只支持我们的机器，PH 自己的机器暂不支持）；④MK.III 的 144 那台
  上线前建议先备份世界（虽然本次已按 PH 键名补齐存读档，但属于"动过的已验证代码"）。

### 2026-09-28 · 3.23.2-fix1：修「专用服务器上右键打不开 Wild 窗口 / 批量生成器界面」

- 工具平台：DeepSeek Harness（DSH Web GUI）｜模型：DeepSeek-V4.1-Flash
- 流程：加载 skill → Stage 0（`ask_user_question` 两轮：服务器类型/版本一致性/现象/其它界面/单机对照/服务端日志可得性）
  → 用户给出**服务端日志**（一击命中根因，不需要猜）→ Stage 1 只读源码取证（两个 handler + `MergedGuiHandler` +
  窗口类的客户端引用计数 + MUI1 类常量池扫描 + GT/gtpp 先例）→ 方案选择（用户选 A）→ 实施 → 构建 → 产物字节码核对 → 文档 → 提交。
- 根因与修法见本文件「★ 当前（3.23.2-fix1 轮）」与 CHANGELOG 记录 (52)。
- **本次最有价值的三条可复用经验**：
  1. **专用服务器独有的失败，客户端日志会一条错都没有** —— 必须拿服务端日志；本轮初次只读客户端侧（有"Wild 界面将以空配置打开"
     的误导性线索）几乎要走偏。
  2. **`SideTransformer` 的拒绝发生在"第一次执行到引用客户端类的指令"**（不是类加载），所以异常栈指向**调用点**那一行、
     并且**没有**被调方法的帧 —— 这是判断"是加载被调用类出问题"的重要特征。
  3. **修法先找整合包自带先例**：GT 的 `gtPlusPlus/core/handler/GuiHandler.getServerGuiElement` 只 new 纯容器，
     证明"服务端不建 GUI"才是本项目环境的正确姿势。

### 2026-09-28（同日追加）· 只读审计：Wireless Nexus 的许可与吞并可行性（**未动代码**）

- 工具平台：DeepSeek Harness（DSH Web GUI）｜模型：DeepSeek-V4.1-Flash
- 用户问题：「`…\reference_src_290b3\Applied-Energistics-Wireless-Nexus-1.0.2` 看一下这个模组的版权，是什么，我们是否可以完整吞并这个模组」。
- **结论：版权 = LGPL-3.0（GNU LGPL v3）**。证据：参考树根 `LICENSE`（7,652 B，SHA256 `E3A994D8…`）+ 上游 `raw…/master/LICENSE`（HTTP 200）交叉验证一致；`src/main/resources/LICENSE`（也被打进 jar 根）只是**未填写**的 MIT 占位（`Copyright (c) [year] [fullname]`）；上游 `LICENSE-template` **HTTP 404**。⇒ 与同作者 `AE2InfinityCell`（当时确有 MIT 模板）不同，**本模组没有任何 MIT 依据**。
- 技术审计要点：39 个类 / 2,693 行；实例私货 jar 与上游源码**逐类一致**（只多构建期 `Tags`，未被改过）；`libs/ae_wireless_nexus-1.0.2.jar` 与实例那份**逐字节相同**（SHA256 `DD3E1AB0…`）；运行期依赖齐备（backhand 1.8.14 的 `BackhandUtils.getOffhandItem` 已 javap 确认；`+unimixins-all-1.7.10-0.3.1` 提供 `ILateMixinLoader`）；4 个硬坑 = ① 同名 modid 双注册（须删独立 mod）② 存档契约一字不改（方块 `wireless_controller`/`wireless_connector`、TileEntity `ae_wireless_nexus.*`、WorldSavedData 键 `ae_wireless_nexus.networks`，且 `registerBlock` 两参重载取"当前活跃 mod 容器"= 本项目坑位 #20）③ 本项目**此前没有 late mixin 注册面**（审计给了 A/B 两条路线）④ Nexus 的 `BaseMetaTileEntity` / `CommonMetaTileEntity` mixin 与我们既有 mixin **同目标类**，需逐方法比对共存。
- 本轮产出（**全部是文档，零代码改动**）：新增 `docs/DESIGN_wireless_nexus_merge_audit.md`；`docs/THIRD_PARTY_NOTES.md` 表格加行 + 新增 §六；`CREDITS.md` 新增第 8 条（原第 8「其他参考模组」顺延为第 9）；CHANGELOG 记录 (51)；本文件待办与会话日志。
- **无版本号变更、无构建、无部署**：产物仍是已部署的 `3.23.2`。

### 2026-09-28 · 3.23.2：删除自研「Ctrl+中键复制方块 NBT」（整合包 SNL 已自带同款）

- 工具平台：DeepSeek Harness（DSH Web GUI）｜模型：DeepSeek-V4.1-Flash
- 流程：加载 skill `ae2qol-workflow` → 只读取证（RFG 反编译源码 / 实例 272 个 jar 逐类扫常量池 / `javap -v -p -c`）→ `ask_user_question` 5 项拍板（删干净 / 版本 3.23.2 / 用 `git revert` / 构建提交后待用户退游戏再部署 / 写坑位记录）→ 实施 → 构建 → 产物核对 → 文档同步 → 提交。
- 关键取证手段与教训：
  1. **`findstr` 扫 jar 无效**（jar 条目是 deflate 压缩，常量池字符串根本搜不到）——本轮先据此得出"没有任何 jar 引用 `BlockEntityTag`"的**错误**结论；改用 `System.IO.Compression.ZipFile` 逐条解压 `.class` 后按 ASCII 找字符串，才拿到正确结果（SNL + Hodgepodge 命中）。
  2. 判断"谁注入了哪个方法"：`javap -v` 看 `@Inject(method=[...], at=..., cancellable=...)` 的注解常量池（SNL 用的是 **SRG 名 `func_147112_ai`**），再结合 `config/hodgepodge.cfg` 的开关；**不要**只凭"原版应该有"的直觉。
  3. 原版基线取证：把 `build/rfg/mcp_patched_ated_minecraft-sources.jar` 解到**临时目录**（**绝不落在工作区根目录**，坑位 #15）后再 grep；结论是 `BlockEntityTag` 全树 0 次。
- 结论与产物：见「一、当前会话元数据」的「本次会话目标」行与 CHANGELOG 记录 (50)。

### 2026-09-25（续） · 三问题实测回填 + 问题 1 根因查明 + 诊断构建

- 工具平台：DeepSeek Harness（DSH）｜模型：DeepSeek-V4.1-Flash
- 用户实测结果：**fix50 通过**；**fix51 未达成**（元件被自动弹到输出半区、只搬一点点）；**fix52 未通过**。

**本轮新增的查证手段与结论**

1. 读用户测试会话日志 `fml-client-3.log`：确认加载的是 `3.19.0-fix52`、两个 Mixin 均注入、
   本模组三条新增警告**计数全为 0** ⇒ 无异常，属**静默**失败。
2. 读 AE2 rv3-beta-1050 `TileIOPort` 源码 + `javap` 全字段：
   **IO 端口只有一个 `cells` 库存**，另有 `input[]`/`output[]` 索引数组 —— GUI 左右两组 6 格是
   同一库存的**输入/输出半区**；`moveSlot` 把元件搬进输出半区，`shouldMove → matches` 决定是否搬。
   `matches` 在 `FullnessMode.HALF` 下**总是搬**、在 `EMPTY` 模式下**只看被选通道是否为空**。
   ⇒ 多通道磁盘只装流体时，物品通道为空 → 立刻被判完成并搬走 ⇒ fix51 的介入点（循环后补搬）**形状错误**。
3. 二次纠正我自己的判断：此前据不完整的 `getInventoryByName`（只读了前 8 行）与过滤后的 `javap` 输出，
   误以为 IO 端口只有一个 6 格库存；本轮以**全字段 javap + 完整方法**纠正。

**本次交付（诊断版，仅埋点、不改行为）**

- `AE2-QoL-3.19.0-fix53-diag.jar`：问题 2 的静默分支 A~G 全部加一次性标记；
  问题 1 的 `IO-PICK`（端口选中了哪个通道）与 `IO-MOVE`（是否搬走 + 其余通道是否还有内容）加标记。
- 文档：新增 `CHANGELOG.md` (16) 节（实测回填 + 根因 + 埋点清单 + 用法）；本节与 4.-2 同步。

**是否编译通过**：是（无管道复核退出码 0；解包核对 `diagOnce` 与 5 个 `ae2qol$diag*/available/otherChannels` 成员已入包）。
**是否部署**：否（待用户单独授权）。
**是否提交/推送**：本地提交，未推送。

### 2026-09-25 · 用户报障三问题：源码定位 + 修复（fix50/fix51/fix52）

- 工具平台：DeepSeek Harness（DSH Web GUI）｜底层模型：DeepSeek-V4.1-Flash｜工作分支：master
- 会话方式：**先按用户要求反复提问确认问题（5 轮），得到"确认理解，开始读源码"后才读源码；
  给出修复思路并获"确认方案，开始修改"后才动代码。** 全程未做无证据的猜测性修改。

**调查手段（全部只读）**：`javap` 对比 GT 5.09.52.594 与 5.09.54.133 字节码、核对实例正在运行的
AE2 120 与 GT jar 的成员签名、读 `reference_src_290b3` 源码、读实例 `fml-client-latest.log`（13.8 MB）、
比对编译期 `libs/` 与运行期实例的依赖版本。

**关键教训（已写入 mixin_notes 与 CHANGELOG）**

1. **不要拿 `reference_src` 的源码当编译基线的真身**：本项目 `libs/gregtech-*.jar` 是**未反混淆**产物，
   MC 接口成员保留 **SRG 名**（`IInventory.isItemValidForSlot` 在 jar 里叫 `func_94041_b`）。
   第一次用 MCP 名去 `javap` 比对，得出"5.09.54 新增 `CommonMetaTileEntity.isItemValidForSlot`"——**错的**。
2. **AE2 的 IO 端口对每个元件只取一个存储通道**（`TileIOPort.getInv` 取到就 `break`）；
   `AEStackTypeRegistry.getAllTypes()` 是 HashMap 顺序，确定顺序的是 `getSortedTypes()`。
3. **AE2 的包处理器运行在网络线程上**（FML `FMLEventChannel` 的 `ServerCustomPacketEvent`）；
   在那里开界面／替换 `openContainer` 不生效。fix47 注释里"与原版同上下文故不需归队"是错误推理。
4. **静默兜底会掩盖故障**：`hasNetworkStock` 原先异常时返回 `true`（放行原版），
   一次异常就让功能永久静默失效且无痕迹——这是问题 2 难以定位的直接原因。

**本次修改文件**

- `hatch/AE2MaintenanceHatchUniversal.java`（fix50）、`mixin/ae/MixinTileIOPort.java`（fix51）、
  `mixin/ae/MixinPacketPickBlock.java` + `network/ServerTerminalHelper.java`（fix52）；
- 版本与文档：`gradle.properties`、`src/main/resources/mcmod.info`、`CHANGELOG.md`、
  `README.md`、`README.en.md`、`docs/MOD_MAP.md`、`docs/mixin_notes.md`、本文件。

**本次是否编译通过**：是。三次构建均 `BUILD SUCCESSFUL`，并用**无管道命令**复核进程退出码为 **0**；
产物逐次解包核对新增/改动的成员已入包且名称未被重混淆（`func_94041_b`、三个 `ae2qol$` 帮助方法）。
**是否部署**：否（按用户 D4 决定"三件都做完统一部署"，且部署需单独授权）。
**是否提交/推送**：已本地提交 4 个 commit（`8b6a5a7` 文档对齐、`cfc146a` fix50、`5300e61` fix51、本提交 fix52），**未推送**。

### 2026-09-25 · 接力文档与仓库真实状态对齐（仅文档）

- 工具平台：DeepSeek Harness（DSH Web GUI）｜底层模型：DeepSeek-V4.1-Flash｜工作分支：master，起点 `223c8c5`，工作树干净
- 会话目标：人工核对"文档写的"与"仓库实际是的"之间的偏差，并一次性修正文档，不改业务代码。

**核对到的关键事实**

- `git log`：`63153ed fix47`、`d783448 fix48`、`223c8c5 fix49` 均已提交，`master` 与 `origin/master` 同步，工作树干净。
  本文档此前一直写"未提交、未推送"，属过期信息。
- `build/libs/` 仅有 fix49 三件产物；根目录 `build_compile*.log` 已不存在（随 fix47 清理并入库）。
- `libs/` 与 `dependencies.gradle` 已是 290b3 实机版本（AE2 1050、GT 5.09.54.133、NEI 2.8.130、AE2FC 1.5.106、
  MUI2 2.3.88、PH 0.2.0p24、GTNL 0.2.7-pre3-dev-290、NEE 1.7.41、BQ 3.8.84、TE 1.7.60、Avaritia 1.99）。
- `fix42~fix46` 的改动没有独立 commit，被并入 `63153ed fix47`；与"一个修复一个 commit"的约定不符，已如实登记。
- `docs/mcp-full-function-audit-fix41.md` 的 A13/A14/A15 方向已在代码落地（`util/ItemIdentity`），
  但报告状态列未回填、也未实测，本轮**不代为标记为已修复**。

**本次修改文件（全部为文档）**

- `docs/AGENT_CHECKPOINT.md`（本文件）：第一节元数据、第二节基线、第三节新增本条、
  第四节 fix47~fix49 提交状态、第五节待办与实测项、第六节约束第 2/8 条、第七节 v7 现行做法注记、
  第八节版本与文档状态/F22 根因/协作环境、使用说明。
- `README.md`、`README.en.md`：版本说明与依赖对照表。
- `docs/MOD_MAP.md`、`docs/mixin_notes.md`：v7 方案描述与完整 Mixin 清单。
- `docs/GTNH-构建与代码参考.md`、`docs/GTNH-迁移移植指南.md`：占位值与过期基线。
- `CHANGELOG.md`：追加本轮记录。

**本次是否编译通过**：未编译（仅文档，未改任何 `.java`）
**是否部署**：否
**是否提交/推送**：否（改动留在工作区，待用户确认后再决定是否提交）


### 2026-09-19 · v7 材质 8 轮排查定案与万能维护仓首成功

- 工具平台：CloseCode（DoCode Platform）｜底层模型：不记录｜工作分支：main（未提交，工作区脏）
- 会话目标：把用户手工制作的 v7 材质（8 台机器 × 3 面 + 共用底面）接入模组，要求「不加材质包 = 原样，加材质包 = v7」。

**本次完成内容**
- 完成 8 轮代码方案排查，定位根因并固化结论：GT `registerIcon` 对**运行时新造路径恒返回 missingno**。
  - 决定性证据：25 张不同贴图注册后 **UV 完全相同**（`[0.17187744,0.5273462]-[0.1757788,0.53124756]`，宽 0.0039 ≈ 16px@4096）。
  - 换命名空间（ae2_qof → gregtech:blocks/ae2qol）、换注册时机（GT 队列 → TextureStitchEvent.Pre 当前 atlas）**UV 一字不差**。
  - 破案点：用户提示「看看其他材质包怎么搞的」→ 对比 Modernity-GTNH，它**不注册**，只做 GT 已有路径的**同名覆盖**。
- 确认 GT 侧硬约束：`BlockIcons` 1845 个字段（921 OVERLAY + 206 CASING）**全部有主，无预留空位**；覆层**不支持分面**。
- 万能维护仓改用覆层方案（方案 R2），**v7 图案首次成功渲染**（用户确认「正面变了」）。
- 修复上一轮自己引入的 bug：批量脚本误删 8 个机器类的 `getTexture` 分支体（只剩空 if）。
- 修复 `extFacing()` 缺失：对照 GT 自身写法 `builder().addIcon().extFacing().build()` 重写。

**修改/新增文件**
- 新增 `src/main/java/com/wztwzt/ae2_qof/util/ModTextures.java`（`StitchedContainer`；`forceMode` 三态；`firstMissing` 诊断）
- 新增 `src/main/java/com/wztwzt/ae2_qof/client/render/V7TextureStitchHandler.java`
- 删除 `src/main/java/com/wztwzt/ae2_qof/client/render/ClientTextureRegistry.java`（死代码，用户已确认）
- 改 `hatch/AE2MaintenanceHatchUniversal.java`（覆层方案，已跑通）
- 改 `hatch/adaptive/*.java` 5 个 + `hatch/wireless/*.java` 2 个（方案 R 遗留的 front/top/side 调用，**已证无效**）
- 改 `Config.java`（新增 `v7_textures`）、`CommonProxy.java`（postInit 接入 + init 注册）
- 文档：`CHANGELOG.md`（决策记录 5/6 节）、`docs/v7-材质方案结论档案.md`（新建）、`docs/AGENT_CHECKPOINT.md`（本文件）

**遗留问题 / 给下一个智能体的提示**
- ⚠️ **先读 `docs/v7-材质方案结论档案.md`**，否则会重走 8 轮弯路。
- 待办优先级：① 用户实测确认面位 → ② 用户决策方案 A（覆层推到 8 台）/ B（Mixin 注入图集）→ ③ 另 7 台铺设 → ④ 清理无效代码与诊断日志 → ⑤ 文档与版本迭代。
- 关键坑位：构建必须 `JAVA_HOME=E:\java17`；资源包必须 `jar cfM` 打包（禁用 `Compress-Archive`）；1.7.10 资源包**置顶**才生效；部署前先删旧 jar。
- 副作用（用户已确认接受）：装包后 GT 原版维护仓也会变 v7（共用 `OVERLAY_AUTOMAINTENANCE`）。

**本次是否编译通过**：是（`gradlew build -x spotlessJavaCheck -x spotlessCheck`，BUILD SUCCESSFUL）
**是否部署**：是（jar → 实例 `mods/`；`AE2QoL-v7-overlay-test.zip` → 实例 `resourcepacks/`）
**是否提交/推送**：否
> 按时间倒序排列。

### 2026-09-18 · fix43 本轮完成记录

- 用户要求库存检测覆盖板堆叠数量改 64；工具平台 Arena.ai Agent Mode / ShunCode MCP。
- 业务修改只有 `cover/stockmonitor/ItemStockMonitorCover.java` 构造器一行，`setMaxStackSize(1)` → `setMaxStackSize(64)`；保持 NBT/检测/安装/拆卸/绑定逻辑不变。
- 同步 `gradle.properties`、`mcmod.info` 主版本为 fix43，以及根日志、双语 README 和本交接；内置 aeinfinitycell 版本不变。
- Java17 离线 build 成功，发布 JAR 字节码确认设置 64；本轮未跑游戏。详细命令、校验值和待测项见第十一节。
- 保留 fix42 Tooltip 修改（handler SHA256 仍为 `ce661d44e361edb5a1b8ba0bbbf5a42fc850aed1bd20a26732d2d156c856ddef`）及全部既有脏状态；没有自动部署、提交/推送。


### 2026-09-18 · fix42 本轮完成记录

- 工具平台：Arena.ai Agent Mode，经 ShunCode MCP；会话身份按第一节记录，不沿用旧会话的模型声明。
- 用户批准：实施已交付的 Tooltip 单入口方案，同时更新 docs 交接、根日志与 README；未授权扩大到 A01–A19，也未授权部署。
- 业务变更：仅 `src/main/java/com/wztwzt/ae2_qof/client/nei/NetworkTooltipHandler.java`；版本变更 `gradle.properties`、`src/main/resources/mcmod.info`，内置 aeinfinitycell 版本保持不变。
- 文档：`README.md`、`README.en.md` 全面重写，保留 F1–F22 与署名；更新 `CHANGELOG.md`、本文件、`docs/MOD_MAP.md`；新增可复跑的 `docs/tooltip-fix42-regression.sh`。
- 验证：Java 17.0.19 / Gradle 离线构建成功；隔离断言 59 项通过；制品元数据为 fix42，目标字节码 major 52。详见第十节。
- 构建日志：首次 Gradle 为 `BUILD SUCCESSFUL in 56s`，但命令日志管道后取退出码为空，外层 `exit` 返回 2；随后用无管道命令重新验证，**进程退出码 0 / BUILD SUCCESSFUL in 3s**。不把包装命令故障隐藏为一次无异常执行。
- 已知警告：首次编译有 27 条 Mixin mapping 警告，以及弃用/unchecked 提示；RFG 提示未来要求 Java21。本次未顺带改依赖、警告相关业务类或工具链。
- 收尾：历史删除/日志保留，暂存区未写入，HEAD 未变；未部署、未运行游戏、未提交/推送。下一位应先读下方游戏回归清单并取得部署许可。


```Plain Text
[2026-09-18 09:20] | 工具平台：Codex | 底层模型：GPT-5
- 本次完成内容：用户要求修复自动上传的三个隐患，并解释 GTNH-ECO 的配方识别与投递方式。
  一、稳定定位（fix41 核心）：旧实现用 System.identityHashCode 当供应器 ID，该值在区块卸载重载、
  机器拆装、服务器重启后都会变化，导致「选好机器放一会儿再点上传」时服务端按旧 ID 找不到目标、
  静默失败。新增 util/ProviderLocator，改用「维度 + 坐标 + 部件朝向」稳定标识；该标识随
  ProvidersListS2CPacket 下发到客户端，上传时由 UploadPatternPacket 回传；服务端先按坐标匹配，
  失败再回退旧 ID 匹配。策略 1/2/3 三条上传路径全部接入。
  二、失败回执：新增 network/UploadFeedbackPacket（S2C）与三个语言键（upload_target_missing /
  upload_rejected / upload_no_permission），目标丢失、写入被拒、无权限会在聊天栏提示，
  不再只写服务端日志让玩家以为「点了没反应」。
  三、样板槽判断：RequestProvidersListPacket.acceptsPattern 从「只看第一个空槽」改为遍历全部空槽，
  只要有一个空槽接受该样板即判定可接收，修正分类型样板槽的误判；与 UploadPatternPacket 写入条件一致。
- 修改/新增文件：src/main/java/com/wztwzt/ae2_qof/util/ProviderLocator.java（新增）、
  network/UploadFeedbackPacket.java（新增）、network/UploadPatternPacket.java、
  network/ProvidersListS2CPacket.java、network/ModNetwork.java、network/RequestProvidersListPacket.java、
  ClientProxy.java、CommonProxy.java、client/gui/GuiProviderSelect.java、
  assets/ae2_qof/lang/zh_CN.lang、assets/ae2_qof/lang/en_US.lang、CHANGELOG.md、README.md、
  README.en.md、gradle.properties、src/main/resources/mcmod.info、docs/AGENT_CHECKPOINT.md
- 验证：gradlew build --offline 通过，产物 build/libs/AE2-QoL-3.19.0-fix41.jar
- 遗留问题/给下一个智能体的提示：网络包字段有变化（UploadPatternPacket 增加 locationKey、
  ProvidersListS2CPacket 增加 locationKeys），客户端与服务端必须同时升级，不可只换一边。

[2026-09-17 23:40] | 工具平台：Codex | 底层模型：GPT-5
- 本次完成内容：处理用户对样板上传选择界面的反馈（附 ECO 与我们界面的对比截图）。
  用户指出：图1(ECO) 是我们模仿的对象，图2(我们) 排版劣质、且本模组自己的「配方映射」框没有被设计进去。
  定位：fix31 照抄 GTECO 卡片列表时，只安排了列表，把「映射名称」输入框与 添加/删除/刷新/取消
  四个按钮画在同一行（旧 initGui 里 navY+26 一组、navY 一组），互相遮挡，屏幕上表现为输入框被压成黑块。
  修复：重写 GuiProviderSelect 排版为五个纵向独立区域（标题 / 搜索+翻页 / 机器列表 / 上传+取消 / 配方映射区），
  各区域纵坐标独立计算；面板宽 280~400、行数 1~7 随窗口自适应；映射区含「配方 ID」「目标机器名」两个输入框
  与 添加/删除/刷新/用选中机器 四个按钮；新增一键填入选中机器名、按 key 精确删除、取消不改终端搜索框；
  上传记忆 key 与自动上传查询 key 对齐，保证下次真能命中。
- 修改/新增文件：src/main/java/com/wztwzt/ae2_qof/client/gui/GuiProviderSelect.java、
  src/main/resources/assets/ae2_qof/lang/zh_CN.lang、src/main/resources/assets/ae2_qof/lang/en_US.lang、
  CHANGELOG.md、README.md、README.en.md、gradle.properties、src/main/resources/mcmod.info、docs/AGENT_CHECKPOINT.md
- 验证：gradlew build --offline 通过，产物 build/libs/AE2-QoL-3.19.0-fix40.jar
- 遗留问题/给下一个智能体的提示：界面为静态排版复算 + 编译验证，观感需玩家实机确认；
  若仍觉得不好看，建议下一步按「列表加宽 / 映射区折叠」方向微调，而不是重新照抄其它模组。

[2026-09-17 23:05] | 工具平台：Codex | 底层模型：GPT-5
- 本次完成内容：处理用户反馈的 fix38 启动崩溃（crash-2026-09-17_22.53.09-client.txt）。
  定位：崩溃点虽是 Railcraft GeodePopulator，但根因是本轮 fix32 把历史上失效的
  RFB childDelegations 注入「修对」了。该注入在 fix14 中因只判断 List/String[]、
  而真实字段是 HashSet 而从未生效；修复后 net.minecraftforge.* 被委托给子类加载器，
  绕过 RFB 的 ExtensibleEnumTransformer，使 lwjgl3ify 的可扩展枚举改写失效，
  Railcraft 注册 PopulateChunkEvent$Populate$EventType 时抛
  "was not made extensible, add it to lwjgl3ify configs" 导致启动崩溃。
  F22 崩溃真实根因早已查明是 MTE ID 32001 重号（fix30），与 RFB 无关。
  处置：彻底删除该注入代码块，恢复 fix14 的类加载行为；版本号 3.19.0-fix38 → 3.19.0-fix39。
- 修改/新增文件：src/main/java/com/wztwzt/ae2_qof/CommonProxy.java、CHANGELOG.md、
  README.md、README.en.md、gradle.properties、src/main/resources/mcmod.info、
  docs/STATIC_AUDIT_ISSUES.md、docs/AGENT_CHECKPOINT.md
- 遗留问题/给下一个智能体的提示：
  1) 严禁再次加入 RFB childDelegations 注入，原因见「关键机制结论」；
  2) fix38 的其余修复保持不变，本次仅回退该注入；
  3) 部署需用户批准；F15/F10/F5 仍需用户复测反馈。
- 本次是否编译通过：是（gradlew build --offline → BUILD SUCCESSFUL，产物 AE2-QoL-3.19.0-fix39.jar）
```
```Plain Text
[2026-09-17 22:45] | 工具平台：Codex | 底层模型：GPT-5
- 本次完成内容：完成阶段 3 代码整改与文档收尾。共新增 fix22~fix38 共 17 个提交，覆盖：
  P0-001 刷物漏洞、P1-002/P1-010/P1-011 越权与坐标泄露、P1-003 F22 恢复注册（MTE ID 冲突根因）、
  P1-007/P1-008/P1-032 覆盖板注册表全局化与在线刷新、P1-009/P1-031 配置迁移与并发、
  P1-012/P1-021/P1-023/P1-024/P2-026/P2-030 跨存档生命周期与缓存清理、
  P1-013/P1-014 自适应终端改频顺序与配置鉴权、P1-017 无限磁盘查询硬化、
  P1-018/P1-019/P1-020/P2-025 合成通知与数值边界、
  F1 自动上传目标选择与 GTNH-ECO 风格上传 UI、F4/F6/F14/F17 功能修复、
  版本号统一为 3.19.0-fix38 并补齐 CHANGELOG/README、同步根目录 mixin 配置。
- 修改/新增文件：见本提交范围内的 src/main/java 多个文件 + README.md、README.en.md、CHANGELOG.md、
  gradle.properties、src/main/resources/mcmod.info、docs/STATIC_AUDIT_ISSUES.md、docs/AGENT_CHECKPOINT.md、
  docs/SINGLEPLAYER_TEST_SCRIPT.md
- 遗留问题/给下一个智能体的提示：
  1) 测试实例尚未部署 JAR，本轮全部为静态审查+编译验证结论，需用户复测确认；
  2) F15 样板回读卡顿、F10 无线连接概率断开、F5/F10 UI 观感需用户复测给出复现步骤；
  3) P2-029 需 GTNL/PH 裁剪环境验证；
  4) 一个修复一个 commit 的约束继续有效，部署 JAR 前必须单独征得用户同意。
- 本次是否编译通过：是（`gradlew build --offline -x spotlessCheck -x spotlessJavaCheck` → BUILD SUCCESSFUL，
  产物 build/libs/AE2-QoL-3.19.0-fix38.jar）
```
```Plain Text
[2026-09-17 15:51] | 工具平台：Codex | 底层模型：GPT-5
- 本次完成内容：按项目方要求建立跨智能体接力状态文档并放入 docs/；如实回填会话元数据、项目总目标、已完成清单、当前进度、待办队列、固定约束、已否决方案、关键知识笔记；复核基线（4364e57）编译状态，compileJava 与 build 均 BUILD SUCCESSFUL
- 修改/新增文件：docs/AGENT_CHECKPOINT.md（新增）
- 遗留问题/给下一个智能体的提示：源码尚未做任何修改，工作树只有未跟踪文档与历史构建日志；下一步从 P0-001（MergedTerminalScrollReplacePacket 刷物漏洞）开始修复，一个修复一个 commit；部署 JAR 前必须征得用户同意；F22 恢复注册前必须先拿到 crash-report
- 本次是否编译通过：是
```

```Plain Text
[2026-09-16 21:55] | 工具平台：Codex | 底层模型：GPT-5
- 本次完成内容：输出阶段 2 单机实测脚本（F1~F22 用例、通用规则、结果总表），并回填用户实测结果与逐项日志初判
- 修改/新增文件：docs/SINGLEPLAYER_TEST_SCRIPT.md（新增）
- 遗留问题/给下一个智能体的提示：F4/F6/F14/F17/F22 为失败项；F1 自动上传传错目标且工作台配方无法识别；需用户提供服务端日志与 crash-report 才能继续定位
- 本次是否编译通过：未编译（仅文档）
```

```Plain Text
[2026-09-16 21:11] | 工具平台：Codex | 底层模型：GPT-5
- 本次完成内容：完成阶段 1 静态审查，输出 32 条问题（P0×1、P1×23、P2×8），含位置、级别、类型、现象、复现、根因、建议与修复顺序
- 修改/新增文件：docs/STATIC_AUDIT_ISSUES.md（新增）
- 遗留问题/给下一个智能体的提示：清单为静态结论，网络包对抗、真实存档回归、专用服并发、旧存档迁移、依赖裁剪环境仍待阶段 2/3 验证；P0-001 需受控恶意包测试确认实际影响
- 本次是否编译通过：未编译（仅文档）
```

---

## 十、fix42 历史收尾与验证结果（已填写）

> 后置说明（2026-09-25 补）：本节为 fix42 当时的记录，其中"未提交、未推送"仅描述当时状态；
> 该改动**后来随 fix47 一起并入提交 `63153ed`**，未独立成 commit。本节其余文字保持原貌。

### 10.1 完成检查

- [x] 单入口代码、版本与全局已完成列表已更新。
- [x] Java17 离线构建成功，进程退出码 0（无管道复核命令）。
- [x] 隔离回归 **59 项断言通过**，进程退出码 0。
- [x] 根 CHANGELOG、中英文 README、功能映射、历史操作日志和本节结果已填写。
- [x] 制品版本、SHA256、字节码与实际修改范围已检查。
- [x] 记录未验证项与后续动作；没有自动部署、提交、推送或删除历史文件。

### 10.2 构建和产物

| 项目 | 本轮真实结果 |
|---|---|
| Java | Microsoft OpenJDK 17.0.19，`E:/java17` |
| 命令 | `env JAVA_HOME=/e/java17 GRADLE_USER_HOME=C:/Users/29357/.gradle ./gradlew build --offline -x spotlessJavaCheck -x spotlessCheck` |
| 首次实际编译 | `BUILD SUCCESSFUL in 56s`，16 tasks：8 executed / 8 up-to-date；包装退出码问题见第九节 |
| 无管道复核 | `BUILD SUCCESSFUL in 3s`，16 tasks up-to-date，命令退出码 **0** |
| Checkstyle / Spotless | `checkstyleMain` 执行成功；**Spotless 两项按命令跳过** |
| Gradle test | `compileTestJava` / `test` 为 **NO-SOURCE**，不能称 Gradle 单元测试套件通过 |
| 发布 JAR | `build/libs/AE2-QoL-3.19.0-fix42.jar`，**1,104,409 字节** |
| JAR SHA256 | `75961bacd0e6085dcc78fff7476757c1a5926b41cccb7bebad1f6f37d6850739` |
| 元数据 | `ae2_qof = 3.19.0-fix42`；`aeinfinitycell = 1.0.4-ae2qol`（未改） |
| 目标字节码 | handler class major version **52（JVM 8）** |
| 字节码检查 | `handleTooltip` 只有返回传入列表；`handleItemTooltip` 唯一 List.add；无旧标志/去重静态字段 |
| 日志 | 根目录 `build_tooltip_fix42.log`、`build_tooltip_fix42_verify.log`、`build_tooltip_fix42_regression.log`；保留原四份 build_compile 日志 |
| Git | 基线/结束 HEAD `ffe946ae18b8287731f27863dc9018991a1d8ef1`；无本轮提交或暂存 |

不要部署 `-dev.jar` 或 `-sources.jar`。本次只是产出，未复制 JAR 到实例。

### 10.3 可重复的隔离回归

脚本：[tooltip-fix42-regression.sh](tooltip-fix42-regression.sh)。在项目根目录 Git Bash 执行：

```bash
JAVA_HOME=/e/java17 bash docs/tooltip-fix42-regression.sh
```

它编译**当前真实 handler 和 CountFormatter**，以小型桩替代 MC/Forge/NEI、配置和库存缓存依赖，使用 `javac --release 8`，输出至 `build/tooltip-fix42-regression/`。不添加 Gradle 依赖，不启动游戏，不触及实例。

本轮输出：`PASS: 59 isolated handler assertions (dependency stubs, not game integration)`。

覆盖：通用列表/名称/快捷键透传；库存、仅可合成、二者兼有、二者皆无；相同数量不同物品立即切换、同一物品连续提示；大数与流体文本格式；null/显示关闭/缓存无效的门控；模拟独立列表合并与原生空通用列表路径。

**限制**：59 是断言数，不是 59 个真实游戏场景。流体来自桩 QueryResult，不验证 GT/ae2fc 的实际识别；缓存无效是桩开关，不是等待真实 5 分钟；合并是调用链模型，不加载 Chromatic、Mixin 或 NEI GUI。

静态保留证据：`buildNetworkLine` 与接手版本一致；`NetworkInventoryCache.java` SHA256 为 `f5a000982a2ae9fd3d22a0af59456e531f74e40204d0d8ef7e6692eff6ff576a`，`CountFormatter.java` 为 `589fd0a3649bcf125b58008747b3da50d3c40ddf3fa723133d7a25450c329398`，修改前后相同。

### 10.4 尚未进行的真实游戏验收

以下**全部待测**，不是通过记录：

| 场景 | 预期与观察点 |
|---|---|
| 有库存 / 仅可合成 / 两者皆有 / 两者皆无 | 分别一行数量、一行 Craft、一行组合、不追加；物品标题与其他模组行保留 |
| 数量相同的 A/B 快速切换、同一物品持续悬停 | 每次有效提示仍有一条，不因一秒窗口丢行 |
| GT 流体展示、ae2fc 纯流体、Chromatic 流体上下文 | 识别原有流体与单位；最多一条网络行，含可合成组合 |
| 普通桶/单元与对应流体分别悬停 | 容器仍按物品计数，展示流体按 mB，不混淆 |
| AE2 / ae2fc / 二合一终端，NEI 面板 / 配方 / 书签 | 实际入口均有合理显示，F5 角标不受影响 |
| OV 关闭、重新开启、真实缓存过期 | 关闭/过期不追加，刷新缓存后恢复，不改原有有效期语义 |
| Chromatic Core1.0.29 + Compat1.0.31 + NEI2.8.101 | 目标实例中无双行、无丢行；确认日志加载 fix42 |
| 不带 Chromatic 的原生 NEI 独立测试环境 | 物品名称和单行网络信息正常，不改现有实例依赖来“顺手测试” |
| 单人 / 专用服双端一致版本 | 客户端 Tooltip 回归；本次未新增协议，仍须遵守 fix41 的双端一致要求 |

### 10.5 下一位的最小动作与回退边界

1. 先征得用户批准部署；确认实例路径、双端版本、完整存档/配置备份和旧 JAR 校验值。调查时实例仍为 fix41，不用旧截图证明 fix42。
2. 部署上表唯一发布 JAR，检查实际加载版本，再执行 10.4；把实测环境、步骤、截图/日志与通过/失败逐项回填，不仅写“已测试”。
3. 若失败，优先确认是重复、整行消失、缓存数据还是流体识别问题；不要直接恢复全局时间窗、增加 Mixin 或升级 Compat。
4. 如需回退，只在另行授权后恢复原 JAR；源码精确撤销本轮补丁，保留接手前脏状态，**不要使用整仓 reset/checkout 或恢复已删除文档来清工作区**。
5. A01–A19、旧版 F15/F10/F22 等问题另行审批、逐项处理。本次没有宣称解决它们。

---

## 十一、fix43 收尾与验证结果（已填写）

> 后置说明（2026-09-25 补）：本节记的 fix42/fix43 改动当时确实"未提交"；这些改动**后来随 fix47 一起并入提交 `63153ed`**，
> 并未各自独立成 commit。本节其余文字保持当时的原貌，不作为当前 git 状态依据。

- [x] 用户要求：库存检测覆盖板**物品堆叠上限为 64**；不是把监控阈值改为 64。
- [x] 代码、主版本、双语 README、根 CHANGELOG、完成清单和会话记录同步完成。
- [x] 构建命令：`env JAVA_HOME=/e/java17 GRADLE_USER_HOME=C:/Users/29357/.gradle ./gradlew build --offline -x spotlessJavaCheck -x spotlessCheck`，Java17，**BUILD SUCCESSFUL，退出码 0**。
- [x] 发布产物：`build/libs/AE2-QoL-3.19.0-fix43.jar`；日志：根目录 `build_cover_stack64_fix43.log`。
- [x] SHA256：`be4d6490698d4d4e931f6b93394e1d607e8d6a2d723aacdfebe1efd9c7ac2869`。
- [x] `javap -c` 检查发布 JAR 中覆盖板构造器：传入常量 **64** 设置堆叠上限；`mcmod.info` 主版本 fix43，内置 aeinfinitycell 仍为 `1.0.4-ae2qol`。
- [x] 本轮业务差异仅覆盖板类一行；先前 fix42 handler 内容未变。`git diff --check` 无格式错误，未写暂存区。
- 构建范围：Spotless 显式跳过；Gradle `test` 为 `NO-SOURCE`；既有 Mixin mapping 警告未顺带修复。不把 fix42 的 59 项断言算作本轮堆叠实测。
- **尚未部署和游戏实测**：另行批准后验证无 NBT/相同 NBT 的覆盖板可合至 64、超过 64 分堆、不同配置 NBT 不混堆、安装消耗一片、拆卸保留配置。保持原生 NBT 比较规则，不抹除配置以强行合堆；原有潜行右键清配置作用于手持堆栈，不修改此语义。
- 下一步：取得部署许可，双端使用匹配版本，在测试存档实测以上项目并回填结果；本次未提交/推送。历史文档删除和日志全部保留。

---

### 使用说明

1. 模板原要求放项目根目录（`AGENT_CHECKPOINT 跨智能体接力状态文档.md`）、或另存为 `AGENT_CHECKPOINT.docx`；本文件按项目方最新要求放在 `docs/`。
2. 每次打开智能体干活前，先让 AI 读取本文档，填写「当前会话元数据」。
3. 每次结束工作或切换智能体前，让 AI 更新本文档全部进度内容，并追加操作日志。
4. 下一个智能体启动后自动读取本文档，通过日志和进度无缝承接任务。

---

## 十二、4.2.0：GTNH 2.9.0-RC-2 全量兼容（2026-10-21）

### 12.1 会话元数据

- 平台/模型：DeepSeek Harness（DSH）· deepseek/deepseek-v4.1-flash-fast
- 用户诉求原文要点：整合包整体更新到 **GTNH 2.9.0-RC-2**；「MK3 和 4 的总成的样板数量都变回去了」是巨大问题；
  还有很多小问题；按最新模组版本重新修复全部功能；参考源码看 RC-2，缺失的自己去 GitHub 下对应版本源码。
- 用户拍板（6 问）：① 混合基线（能 Maven 走 Maven，其余拷实例 jar）；② MK.III/IV 目标槽数**恢复 144/360**；
  ③ 先由我做全量审计出清单，用户再补现象；④ **产线管理器 WIP 先 stash**，本轮只做 RC-2 兼容；
  ⑤ 客户端铺实例 + 给服务端 jar；⑥ 版本号 **4.2.0**。

### 12.2 本轮已完成

- **基线整体换代**：GT 5.09.54.133→**205**、AE2 rv3-beta-1050→**1083**、AE2FC 1.5.106→**113**、
  MUI2 2.3.88→**92**、NEI 2.8.130→**155**、PH p24→**p31**、StructureLib 1.4.42→**45**、
  GuideNH 1.3.29→**41**、GTNL dev-290→**rc2**、ServerUtilities 2.4.9→**2.4.14**。
- **GTNH Maven 不可用（Cloudflare 525）** ⇒ AE2/AE2FC 走「实例 jar → `libs/` → `rfg.deobf()`」；
  文件依赖无传递依赖 ⇒ 显式补 GTNHLib 0.11.52、waila 1.19.34、JOML 1.10.8、fastutil 8.5.18；
  Maven 依赖全部 `transitive = false`（新版 POM 会拖 GTNHExtLib 1.0.5 / lwjgl3ify 3.0.34，离线缓存没有）。
- **P0 修复（用户最在意的「样板数量变回去」）**：PH p31 把 `createPatternWindow2` 改成
  `(PanelSyncManager, IPanelHandler)`，我们 MK.III/MK.IV 的旧签名重写**不再构成重写** ⇒ 退回 PH 原版 36 格窗。
  已改签名，并对齐 p31 三处行为：槽位 `panelHandler.isPanelOpen()` 守卫、
  `POPUP_SLOT_SHIFT_PRIORITY`、`ProghatchesUtil.sortShiftTargetsOfPopup()`。
- **P1 修复**：`addRenamedEntry` 第 4 参 `viewable.getDisplayRep()`；合并终端补发
  `setIsCraftingPatternProvider(...)`（否则 AE2 新版「只看样板供应器」过滤器列表恒空）。
- **保留并确认生效**：`MixinNEIRecipeWidget` 的 RC-2 适配（`RecipeWidget` + `getRecipeHandlerRef()`），
  运行日志已见注入成功。
- **产线 WIP**：`git stash@{0}`（Binder 面板、改名解析、配套 lang/docs）——**未删除**，恢复用 `git stash pop`。
- **产物**：`build/libs/AE2-QoL-4.2.0.jar`（2,062,445 B，SHA256 `7F88634B…26CC`）；
  已铺到 RC2 实例 `mods/【自制】AE2-QoL-4.2.0.jar`（mods 内 AE2-QoL 数量=1，旧 fix8 已移至 `build/rollback/`）；
  同一份 jar 复制到 `D:\下载\【自制】AE2-QoL-4.2.0.jar` 供服务端上传（本模组无端侧拆分，同一 jar 双端通用）。

### 12.3 审计方法与结论（可复用）

1. 编译期断裂：4 处（PH 窗签名 2 处、AE2 `addRenamedEntry`、fastutil 缺失）——已修。
2. **静默重写失效**：把「我们所有类的直接父类」与新旧 jar 的成员表逐一对比（37 个外部父类），
   只发现 `createPatternWindow2` 一处真断裂；其余 `jvmdowngrader$…` / `lambda$…` 是合成方法噪声。
3. 描述符比对（同名不同参、无 `@Override` 时编译器不报）只命中 `getIdleDrain(ItemStack)`——
   经核对是**我们自己的重载**，AE2 两版都只有无参版本，非退化。
4. Mixin：RC-2 运行日志中本模组注入**零失败**；`require = 0` 的注入器（6 个蒸汽调速 + PH 编程电路）
   目标成员在 GTNL rc2 / PH p31 中均存在。
5. **无法静态证明的**：行为层（配方、AE2 网络交互、GUI 手感）。必须进游戏实测。

### 12.4 待实测（未验证，不算通过）

| 项 | 预期 |
|---|---|
| MK.III 样板窗 | 9 列 × 可见 9 行，可滚动到 144 格；三页 tab 可用 |
| MK.IV 样板窗 | 同上，可滚动到 360 格 |
| 关窗后 shift 样板 | 不应掉进看不见的槽 |
| 合并终端接口改名 | 图标随名字一起刷新；「只看样板供应器」过滤器可用 |
| NEI 配方页 | 样板图标/数量角标仍显示 |
| 其它功能 | 无限元件、自适应电网、万能维护仓、库存监控覆盖板、通配样板、产线管理器——逐项过 |

### 12.5 下一步

1. 用户启动 RC-2 客户端，确认启动日志出现 `AE2 QoL:4.2.0` 且无本模组异常。
2. 按 12.4 逐项实测，把「很多小问题」的具体现象贴回来（最好带截图/日志行）。
3. 本轮结束前**产线 WIP 仍留在 stash**；下一轮开工先 `git stash pop` 再继续。
