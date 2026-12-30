# fix44 智能倍增可选依赖复测

基线 `4d375a9`（fix43）。使用官方 GTNH 2.9.0 客户端及专用服、Minecraft 1.7.10、Java 26、AE2 1095、GregTech 5.09.54.265。服务器世界 `AE2QOL_AUDIT_DEDICATED_FIX40` 只监听 `127.0.0.1:25579`，启用正版验证和白名单。安装和测试都在隔离目录。

| 检查 | 预期 | 实际 |
| --- | --- | --- |
| fix43 使用普通 ME 接口处理三轮铁锭磨粉 | CPU 向 GT 磨粉机派单 | 实际订单被 CPU 接受后，普通 GT 介质在倍增入口触发 `NoClassDefFoundError`，缺少 `IMultiplePatternPushable`。CPU 按安全策略暂停，磨粉机输入和输出均为 0。失败。证据 `evidence/dedicated-fix43-forge.log` 17:24:51–17:25:27。 |
| fix44 普通 ME 接口和真实 GT 磨粉机 | 首次推送收到 3 个铁锭，磨粉后输出恰好 3 个铁粉、输入清空 | 在重新摆放的隔离夹具中由 ME CPU 下单。磨粉机停机时首推收到 3 个铁锭，启机后输出槽有 3 个矿词注册为 `dustIron` 的产物，输入为 0。通过。证据 `evidence/dedicated-fix44-forge.log` 17:33:06–17:33:15。 |
| 精确 2.9.0 的独立服务器和真实客户端 | 已登录用户可连接并进入存档 | fix43 的官方 2.9.0 客户端通过 Multiplayer → Direct Connect 登录回环专用服并进入真实世界。通过。证据 `evidence/dedicated-fix43-console.log` 和 `evidence/official-client-fix43.log` 17:27:51。 |
| fix44 专用服复跑 | 真实世界探针全部完成 | 原隔离专用服存档重进，123/123 项通过。证据 `evidence/dedicated-fix44-forge.log` 17:33:52。 |
| fix44 普通玩家的双接收器 GUI 操作 | 分别暂停两端时另一端仍能访问，恢复 B 后库存再次可取 | 普通账号实际从两个方块 GUI 点击。暂停 B 的取量为 A=7/B=0，恢复为 7/7。暂停 A 为 0/7，A 切换到无在线发送器的备用频率仍为 0/7。发送端均为 137。尝试切回夹具所有者控制的频道时，服务器明确拒绝该普通账号。证据 `evidence/dedicated-fix44-forge.log` 17:35:57–17:37:10。 |
| fix44 普通玩家无线权限 | 选择及确认删除异主频道都应被拒绝 | 两个真实 GUI 数据包均收到服务器拒绝消息，原频道仍在列表，B 原有状态与实际库存保留。证据 `evidence/official-client-fix44.log` 17:36:11–17:36:21。 |
| fix44 官方 AE2 1095 二合一方块终端 | 普通客户端对在线方块右键后界面正常打开 | 专用服 B 侧终端在官方客户端正常绘制界面，样板列表为空的联机开窗检查通过。 |

`CraftingCPUCluster` 在普通 GT 的倍增路径中执行了直接 `instanceof IMultiplePatternPushable`。GTNH 2.9.0 官方包未安装 PH，JVM 在执行该分支时才解析该可选接口。fix44 将接口探测和多轮调用移至可选集成桥接；探测只读取类型，普通 GT 介质继续使用现有容量模拟与 AE2 推送。原有的材料预留、PH 部分接收结算、异常暂停和禁止不确定推送重放的逻辑保留。

新增回归先用 fix43 JAR 复现 CPU 混入类直接依赖 PH 类型。fix44 在没有 PH 的类路径断言普通 GT 介质可以完成探测，在 PH 0.3.0p1 的类路径使用真实接口签名验证检测、缓冲和轮数传递，以及 7 轮请求部分接收 3 轮只调用一次。第二段为接口契约回归，PH 真机器产出有单独验收项。

Windows 本地 Java 17 构建与 Checkstyle 通过，七组 279 项回归通过。智能倍增为 38 项通用及 7 项 PH 接口断言；无线 53、通配 28、终端 55、自适应 22、机器索引 26、无限存储 50。6 项 Windows 文件锁验证包含拒绝覆盖、保留字节及 SHA256。日志为仓库 `build/audit-local/fix44-*.log`。

单独执行完整 Gradle `check --continue --offline` 时，`spotlessJavaCheck` 报告仓库范围的源码格式差异，退出码 1；`test` 无 Gradle 测试源。生产构建使用 `build --offline -x spotlessJavaCheck -x spotlessCheck`。完整检查日志 `build/audit-local/fix44-gradle-check.log`。

测试 JAR `build/libs/AE2-QoL-4.5.0-fix44.jar`，SHA256 `17D460350EB202567800CA11C2AE95E04C6E0496AB6266E5EBAC9ACF803FD293`。两个 Mod ID 的 `mcmod.info` 均为 `4.5.0-fix44`。
