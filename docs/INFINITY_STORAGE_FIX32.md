# fix32 无限存储安全修复（2026-12-29）

基线 fix31 bc92e2a；本地分支，不部署、不推送。合成数据测试来自实际 fix32 dev JAR 与 Minecraft 1.7.10 编译产物，并未启动整合包或打开真实存档。

## 修复与证据

| 问题 | 根因 | 修复 | 验证 |
| --- | --- | --- | --- |
| 归档恢复覆写 | 归档期读取缓存空记录，恢复未逐出缓存 | 归档 UUID 拒绝新建、恢复前拒绝 dirty/现网文件/遗留临时文件，检查归档可读，成功后逐出缓存 | 原有 123 mB + 存入 1 mB，磁盘重读 124；恢复拒绝 dirty |
| 旧格式数量清零 | readFromNBT 仅接受字符串 | 合法旧版 byte/short/int/long 无损转 CellCount；写出仍是字符串；损坏/重复条目拒绝整份记录而非写半份账本 | 物品 41、流体 123、源质 73、EU 456 全部正确；超 long 数据往返；坏数据不改变账本 |
| 可变快照泄漏 | Map 拷贝但 CellCount 仍共享 | 记录锁内逐值 copy；EU 返回独立计数，EU 数值读取加锁 | 四通道旧快照保持稳定，外部修改不会污染账本 |
| 旧 safeWrite 假成功 | 先删旧文件再改名，忽略 renameTo 返回 | 同目录唯一候选文件写入，FileChannel.force(true)，Files.move(ATOMIC_MOVE, REPLACE_EXISTING)；不支持原子替换或改名失败时保留候选及 dirty，不降级到先删旧文件的方案 | 错误目标及 Windows 实际文件锁均触发失败；旧文件仍 123 mB、SHA256 完全不变；解除阻碍可重试 |
| 迁移部分数据发布 | MC MapStorage 即使 readFromNBT 抛异常仍可能缓存对象 | LegacySavedData 只发布完整解析的记录；迁移拒绝部分记录并回读磁盘验证新写入的 NBT，保留旧文件 | 合成坏记录不会留下半份旧账本；有效记录可正常读 |

## 验证

- Java 17，gradlew.bat build --offline -x spotlessJavaCheck -x spotlessCheck -x checkstyleMain：BUILD SUCCESSFUL。常规 Checkstyle 离线缺依赖，已跳过；原有 33 条 Mixin/编译警告仍在。
- tools/infinity-cell-audit/run.ps1：40 项正常与故障注入断言 + 2 项真实 Windows 锁文件断言 + 原文件 SHA256 断言，共 43 项通过。运行写入 build/audit-local/ 的唯一合成数据目录，不涉及世界路径。脚本仅适用于本地 Java 17/Gradle 缓存及 fix31 对齐后的依赖。
- javap 验证发布型 fix32 JAR 已包含 FileChannel.force、ATOMIC_MOVE 和深拷贝快照，且 Apeiron 依赖的 items/fluids/essentia/eu 字段及 getEUCount 签名原样保留。
- 原正式实例 AE2-QoL-4.5.0-fix30.jar SHA256 853a5aa1c468488cf933cb6982764988b224f2ab44e54c1ccef35b4e53bb243d（未改变）。
- 注意：故障注入产生的 ERROR 和日志配置警告是预期，测试成功以断言/退出码为准。

## 安全行为与边界

- 归档中的物品再次出现时不再视作新空元件，应使用管理员恢复流程；临时文件未确认不能直接归档/恢复，保留人工核对依据。
- 失败候选文件留存用于恢复，首次保存失败且主文件不存在时重启后拒绝自动新建空账本。禁止未经核对删除遗留候选。
- 原子移动、强制文件数据落盘并不保证所有文件系统/断电条件下的目录元数据持久性；不支持原子移动时明确失败、保持 dirty。仍需独立存档实测整合包联合行为。
- Apeiron 的 InfinityCellRecordBigMixin 直接访问 shadow 字段且自身不获取本模组记录锁；本轮保留字段签名，未修改其它模组。实际跨模组并发仍待验证，不能宣称全面线程安全。
- 第二轮剩余审计：三个 Handler 分开查余额与扣减并忽略实际返回量（并发条件下有风险）；ItemStackKey 先发布完成标志再写缓存结果；智能倍增长乘法边界、PH 0.3.0p1 的 PushStaging/部分接收/预扣失败守恒。均未在本轮重写，下一轮另行审计。

新构建 JAR SHA256: b2a8b570a953a13ffb16666ab7abf6a804d83e89af545708a5d85b86e19da762

## fix33 后续修复
三个 handler 已改为锁内原子 extract，ItemStackKey UID/Item 缓存使用同步二次检查及最后发布完成标志。50 项断言通过；并发测试是合成记录层验证，非实机跨模组联测。脚本默认版本更新为 fix33；旧 fix32 可用 -Version 4.5.0-fix32（新增并发用例不代表旧 Handler 安全）。
