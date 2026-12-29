# fix37 自适应能源仓与机器索引修复（2026-12-29）

基线 2a32e7d / fix36。独立源码分支，不部署，不改正式存档。

## 自适应能源仓
- 旧版把显式 ULV(0) 和未初始化 0 混为一谈，后加载的高档位仓会覆盖玩家所选 ULV。独立记录显式配置状态；终端未加载时仍保留原有从已保存高档位恢复的行为。
- AdaptiveHatchHelper 旧存档的 Ae2qolLA 仅恢复 lastAmps 显示字段，实际 currentAmps 仍是 1。恢复当前值并在首个已保存仓先加载时初始化网络安培值；终端显式设置优先。读取无效/空 owner 清理旧实例的绑定，档位范围钳制。
- GridEnergyStats.loadNBT 先 reset 再读取 totals，避免旧滚动缓冲残留。AdaptiveNetworkManager 在首次取得可用世界数据、创建网络或保存前加载一次历史统计；不再要求终端先加载，也不会在重新注册终端时覆盖已运行的统计。恢复累积量时用新的对象，重建实时速率窗口。仅当前登记终端进行采样；终端缺位可重新登记，避免重复终端造成统计时间加速。
- 本地 GT 5.09.54.279 JAR javap：BaseMetaTileEntity.getUniversalEnergyStored = max(EU,steam)；getStoredEU 按容量钳制；MetaTileEntity.getEUVar 读取底层 mStoredEnergy；decreaseStoredEnergyUnits 会在 EU 扣减失败时尝试 steam，而 decreaseStoredEU 不会。动力仓和激光接收仓旧实现忽略扣减结果，直接按请求额入账。统一 WirelessEnergyTransfer，按真实原始 EU 前后差额入账，不将蒸汽算作 EU；明确拒绝则恢复原值并确认，未知第三方异常不猜测为拒绝自动退款。GT 自身记账 bytecode 在余额为负时 return false，成功 put 后 return true。
- 原 3.18.0 镜像后付费输入供电模型保留；多仓共享余额时消费失败可能已经供能，属于改变预付/后付模式的设计与兼容问题，本轮不擅改。

## 机器索引
- MachIndexSyncPacket 原先按 transferId 全局共享 Pending，缺少发送人隔离、真实过期/全局上限；不完整包可累积。新增 MachIndexChunkAssembler，按玩家 UUID 单独组装，每玩家一个传输、全局 16 个、每片 16KiB/最多 256 片、120 秒淘汰；重复片不重复计数，冲突片中止，超界长度拒绝。传输 epoch 在服务端关闭作废。
- 原网络回调在 PENDING 全局锁下解压、解析和写 BetterQuesting。现在先完成组装再释放锁，只允许一个待处理完整传输，使用实际 GTNHLib ServerThreadUtil.addScheduledTask，在执行时再核验玩家仍在线、OP 权限及 BetterQuesting；解压最多 32MiB 并使用 NBTSizeTracker；不把无界压缩包直接交给 readCompressed。
- MachineIndexCache.save 原先先删除已有 cache.dat 再 renameTo；失败可能失去上一份缓存。唯一路径临时文件、完成压缩后 force、原子替换；失败保留旧文件，不降级为先删除再重命名。

## 实测与剩余范围
- 旧 fix36 能源测试 6 项中 3 项失败（显式 ULV、实际 amps、旧滚动缓存）。fix37 全部 17 项通过，包括 >Long.MAX_VALUE 的统计恢复、重注册隔离、观察扣量、退款/未知失败和边界。
- 机器索引 23 项通常回归 + 2 项真实 Windows 锁回归 + 1 项 SHA256 不变，共 26 项通过；分片交叉隔离、TTL、长度上限、实际 Netty 编解码、NBT 解压上限、原子写入与锁文件保全。
- 本地 Java 17，gradlew.bat build --offline -x spotlessJavaCheck -x spotlessCheck -x checkstyleMain：BUILD SUCCESSFUL，33 条原有 Mixin 警告，离线跳过代码风格检查。
- fix37 重新运行前四组 147 项回归全部通过；总计 190 项独立 JVM/文件锁断言。未启动游戏；真实 GT 能源仓流转、实际 BetterQuesting 主线程写库和登录/断线生命周期、输入侧镜像供电设计、真实多方块识别仍须新测试存档验证。机器索引 32MiB 解压/单个完整传输限制需在真实大整合包确认。
- 正式 fix30 SHA256 853a5aa1c468488cf933cb6982764988b224f2ab44e54c1ccef35b4e53bb243d 保持不变；master 7338f07。用户已授权将独立修复分支同步至 GitHub，不合并、不发布 Release，不部署游戏。
- fix37 JAR SHA256: 894a267c211d031113266e92a3e9483d5c7f8b9ac59ed557f91886a7441ae54b

测试入口 tools/adaptive-audit/run.ps1、tools/machindex-audit/run.ps1，其余四组脚本使用 -Version 4.5.0-fix37。
