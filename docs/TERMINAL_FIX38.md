# fix38 终端物流守恒、样板转移和操作数据包（2026-12-29）

基线 92d30e1 / fix37，独立修复分支。未部署。

## 证据与修复

1. 本地 MC 1.7.10 recompiled_minecraft JAR javap：InventoryPlayer.addItemStackToInventory 会更改输入 stackSize 作为余量，部分放入时可返回 true，并非全部成功；创造模式可能丢弃超额。旧 ServerTerminalHelper 只检查 boolean，未处理 true 时的余量；失败时则按原抽取量退款，忽略 ME 注入余量。旧容量计算也允许超满槽负容量。新 InventoryTransfer 使用真实 mainInventory 槽数组、物品/NBT/metadata、物品与背包容量上限，按观察到的插入数结算，非堆叠物按单件处理。AE2 1104 的 AEItemStack.getItemStack 先把 long 数量限到 int，Platform.poweredExtraction 使用 ceilDiv 及 Math.addExact，因此在模拟前先按真实有限容量限制请求。只退实际未放入的部分；ME 明确仍有余量时尝试有限数量、带原玩家 owner 的掉落。未知注入结果、拒绝生成实体或超出异常掉落预算明确报错，不假定可重复操作。未声称所有第三方异常都能自动无损恢复。
2. UploadPatternPacket 原先目标 inventory.set 后未读回即清空源槽（堆叠源也全部清空）；RecallPatternPacket 先清除整个目标样板堆再直接写出，失败可能丢失，源未扣除可能复制。PatternSlotTransfer 校验源真实 decrement 一张，再写目标、读回数量和精确身份。明确拒绝且源仍是预期状态才回滚；回调抛异常但实际写成时不退款；回调意外改槽、恢复失败及未知结果不重试。召回仅清理被移动一张的 apu:recipeMap，不修改源堆剩余项。
3. GTNL 0.2.8 实际 JAR javap：AssemblerMatrix$CombinationPatternsIInventory.insertPattern 为 getFirstEmptySlot -> setInventorySlotContents -> boolean；setInventorySlotContents 解析 details、写实际 pattern inventory、更新缓存并通知；getFirstEmptySlot 公开。矩阵上传使用同一转移契约及显式 INJECT 权限，重复输出的空白返还采用可验证单件转换，背包无空位/无法获取空白样板时留原编码样板，不再清掉原物品。
4. ProviderLocator 明确位置不匹配时不再退到无关 ID；位置唯一时允许对象重建后的新 ID，位置冲突需唯一 ID 匹配，无位置的旧协议仍接受唯一 ID。槽数按 long 乘积与实际库存容量共同限制，拒绝无效维度。
5. MergedTerminalActionPacket 旧协议在非法 action、读取失败时用 CLEAR，在超界输入数组时继续按空数组 FILL。新版异常或尺寸越界整包拒绝；正常 CLEAR 和历史不带可选字段的合法包仍工作。SwapPatternPacket 的合法 -1 请求与错误解析分开；上传、召回、重命名包也严格检查格式。编码、上传、召回、交换、配置页、改名/数量/滚轮、供应者查询和无线分发操作在开始执行前校验当前玩家仍在线、当前容器与收包时对象相同、容器可交互。矩阵和无线提取/合成额外检查 AE 权限。
6. 未改变网络包编码格式（旧可选字段仍被识别），未改变样板存档格式。不进行正式游戏部署。

## 回归
- 最早 fix37 探针 4 项中 3 项失败：非法/截断 action 及过大数组继续执行。fix38 修复后原 4 项均通过，扩展至 38 项全部通过。覆盖实际 Netty 编解码、历史合法包、真实 MC ItemStack 容量与 NBT、long 最大请求、失败/不确定回滚、源槽多张、回调变化、ProviderLocator 位置/ID 冲突与旧协议。测试使用模拟 endpoint/ME grid，不使用真实玩家档案。
- 本地 Java 17，gradlew.bat build --offline -x spotlessJavaCheck -x spotlessCheck -x checkstyleMain：BUILD SUCCESSFUL，33 条原有 Mixin 警告，离线跳过代码风格检查。
- 最终 fix38 构建的旧回归：无线 33、无限存储 50、倍增 36、通配符 28、能源 17、机器索引 26，共 190；新增 38，共 228 项独立 JVM/文件锁断言通过。
- 实际游戏待验证：真实 AE2/GT/GTNL/PH 各 provider 的写入回调和移除语义、真 ME 网络安全站与无线耗电、多人 GUI 生命周期及掉落事件、所有第三方异常的恢复，其他终端操作包和 PickBlock 原路径仍需审计。本轮明确异常结果日志不等于持久化事务保证。
- 复现入口 tools/terminal-audit/run.ps1 -Version 4.5.0-fix38。
- 正式 fix30 SHA256 853a5aa1c468488cf933cb6982764988b224f2ab44e54c1ccef35b4e53bb243d 保持不变；master 7338f07。延续用户已授权的同一修复分支 GitHub 同步，不合并、不发布 Release。
- fix38 JAR SHA256: 7e7f3d9e13b2c115a49cdc9e0d621d336621e1f468ac8b27f801e99f122602e1
