# fix36 智能通配符输入、输出与数量守恒（2026-12-29）

基线 fix35 75e6867。独立本地分支，未部署。

## 证据和修复

1. SmartWildcardExpander 原先按所有输入规则求材料交集，却只取第一条规则的 ore stack，写入**每个通配输入槽**。例如锭 + 粉两条规则，实际变成锭 + 锭。本轮保存每个规则、材料对应的真实矿词，分别解析具体槽位，并把所有已解析输入/输出的矿词和显示名纳入总黑白名单判断。
2. 原先只使用第一条 outMatcher 的前缀；后续输出规则、全部 outAmount 均被忽略；找不到显式输出时甚至可能保留模板产物。本轮显式输出按 WildcardBridge 已有的规则行 -> 模板输出槽行语义解析，各行独立决定产物和数量；指定的矿词无有效对应物时跳过该材料，不返回伪造的具体样板。无显式输出匹配规则时保留原隐式单输出行为；只指定输出数量时仍允许该隐式材料替换。
3. 原先重新序列化全部模板槽，空槽被跳过，固定副产物的 Count=513 被 Minecraft ItemStack 的 byte 读取路径截断；还丢失槽级额外字段。本地实际 AE2 1104 JAR 的 javap：Platform.loadItemStackFromNBT 先解析物品，再用 getInteger("Count") 设置 stackSize；PatternHelper 仅在该值为零时读取 Cnt 并转换 int。修复：非规则槽及非替换的固定输出直接深拷贝 NBT，保留空槽、数量和额外字段；替换槽精确写 Count/Cnt，超出 32 位正整数范围的规则/生成量拒绝，而不是截断或饱和。
4. Rule.copy() 原先遗漏 excludes，修复为独立拷贝。已解析行的无效/重复槽位、超界数量在展开入口明确返回 invalid-rule/invalid-output-slot。
5. 缓存 Result 虽然外层 List 不可修改，但其 ItemStack 与 NBT 可变；两次调用会互相污染，且 key 没有样板物品 ID 和 damage。修复缓存存取均深拷贝，key 纳入物品 ID、damage，服务器停止时清空缓存。没有改变 NBT 存档格式。

## 回归实测

- 在独立 JVM 使用编译出的实际 mod dev JAR 与本地 MC NBT/ItemStack 类。测试通过反射向**测试进程自己的**物品注册表插入合成物品；由于完整 Forge 初始化依赖实际游戏，使用确定性的测试 OreDictionary 替身，不宣称等同真实 GT 注册表。替身源文件只在 tools/wildcard-audit，已检查构建 JAR 不含该类或回归类。
- 基线 fix35 同一最初探针 11 项中 6 项失败：第二输入类型、第二输出、输出数量、固定输入 NBT、固定输出 NBT/513 数量、规则复制排除列表。修复后的 11 项全部通过。
- 扩展至 28 项全部通过：第二输入/输出黑名单、排除、多行结果、缺失显式输出、超界输入输出、重复与非法槽位、大小写、仅数量规则、空槽、默认副产物、公开入口缓存副本与物品 ID。GT OrePrefixes 的初始化及 ModularUI2 依赖在测试 JVM 缺失，实际代码进入既有的 fallback/catch 路径；矿词替身/GT fallback 路径与缓存验证成功，不代表真实 GT/OreDict/GUI 组合已在游戏确认。
- 本地 Java 17，gradlew.bat build --offline -x spotlessJavaCheck -x spotlessCheck -x checkstyleMain：BUILD SUCCESSFUL，33 条原有 Mixin 警告，离线跳过代码风格检查。
- fix36 上无限存储 50、倍增 36、无线 33 项原有回归均通过。合计 147 项独立 JVM/文件锁断言。
- 命令：tools/wildcard-audit/run.ps1 -Version 4.5.0-fix36；其他三组脚本同版本参数。

## 尚待验证

实际 GT 多矿辞别名/复合前缀、通配显示名模式、Wild 桥双向同步后行号和占位、非消耗品与输出数量、GT/GTNL/PH/ME 接口注入和 CPU 合成任务、空展开后宿主的 vanilla fallback 需独立审计及游戏内验收。未重写名称模式或改变存档，不能保证所有已有复杂样板都正常。固定输入保留历史行为，未新增精确输入的匹配语义。

正式 fix30 SHA256 853a5aa1c468488cf933cb6982764988b224f2ab44e54c1ccef35b4e53bb243d 保持不变；master 7338f07，无远程推送，无正式存档写入。
fix36 构建 JAR SHA256: 8f24f7080f1d86f9fa7fdaaf9483342acc10c5e102dc04f05ceef1b24b58dd9d
