# fix43 合并终端适配 AE2 1104

基线 fix42 `1e2a5d0`。复现发生在指定隔离客户端 GTNH 2.9.3、AE2 1104、NEI 2.8.178、Minecraft 1.7.10、Java 26，创造存档 `AE2QOL_AUDIT_FIX40`。

打开实际方块二合一终端，Forge 的 `OpenGuiHandler` 在 `GuiInterfaceTerminal.updateLayout()` 接到 `ClassCastException`，因为 `ContainerMergedTerminal` 继承自 `AEBaseContainer`，而 AE2 1104 的原版 GUI 布局强制使用 final 的 `ContainerInterfaceTerminal`。初始化停止后，NEI 的容器管理器尚未安装，下一次界面 tick 才出现最后的空指针。首次异常位于 `client-fix42.log` 19:28:27，崩溃报告为 `merged-crash-fix42.txt`。

AE2 1104 的工具箱、升级槽及输入门控查询需要原版布局容器，合并终端提供客户端专用、空物品栏的布局视图。MixinExtras 只包装继承界面里的容器转换点，实际打开的容器、用户物品槽、样板槽、网络同步及保存仍走原有合并终端。对原版终端直接使用原有容器；AE2 1095 没有相关转换点。

原复现路径保留在隔离实例的 Forge 探针中。它通过真实方块的激活入口发出开窗包，客户端观察相同 GUI 连续存活 100 tick。样板往返用鼠标点击，同时记录真实接口的槽位状态。初版修复候选缺少 MixinExtras 版本声明，冷启动日志能识别该失败，已加入 Mixin 配置声明后重新打包。

Windows Java 17 构建、Checkstyle、270/270 项 Windows 回归通过，包括 6 项文件锁。主 JAR SHA256 为 `11E1B4C20DADDE40ED86AB8E1BF4E2116C7F9F2A71E6BE83D2DD19ADA41759EA`。详见 [Windows 实机验收表](GTNH_WINDOWS_LIVE_FIX40.md)。


## 实机复测

fix43 在同一 GTNH 2.9.3 存档重复开窗。2026-12-29 19:39:51 Forge 开窗成功，19:39:56 已经过 100 客户端 tick，Computer Use 观察了完整合并终端与实际接口列表。接口第 0 槽按顺序记录 `encoded → empty → encoded`，服务器接收取出与放回操作，过程中未再次触发开窗异常。记录见隔离实例 `audit-harness/fix40/evidence/client-fix43.log`。

方块形态通过。部件和无线形态复用同一 GUI，但这两种入口未分别实测。图形层观察了取出后的刷新；放回由服务端槽记录证实，图形层放回延迟未独立测量。
