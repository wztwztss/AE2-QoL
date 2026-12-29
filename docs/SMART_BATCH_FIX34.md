# fix34 智能倍增数量守恒及 TenkeiTech 兼容（2026-12-29）

基线 fix33 ec617c8。本轮只动独立分支，无实机部署。以真实运行依赖字节码为证据，再用模拟对象执行实际构建代码。

## 已核实的缺陷与修复

1. CPU 倍增 perRound * effectiveN 乘法先发生再比较，可能 long 溢出；当 GT 单轮大于 int 上限时还可能得到 effectiveN=0。前置功耗和退料语义因此不一致。新增 SmartBatchMath，用除法限制轮数、最少回落 1 轮，使用 Math.multiplyExact，PH/GT 分别按 long/int 批量范围处理。每次推送硬性遵守配置上限（包括零耗电情形）；产物乘法在推送前限制，不静默饱和截断实际数量。
2. PH 0.3.0p1 中 PatternDualInputHatch.pushPatternMulti 真实签名仍为 (ICraftingPatternDetails, InventoryCrafting, int) -> int[]。javap 确认该版本调用 PushStaging.logical、stageInto、classifyChance；addExtraRuns 根据剩余轮数与缓冲 space 取小；DualInputHatch.AZERO 为 int[]{0}。调用方保留单轮原料、预留额外材料、按已取量缩减 maxtry；合法接收范围必须为 [0, offered]，退料数使用精确算术，非法或未知结果抛异常并暂停 CPU，不能猜测为拒绝然后重放。处理样板单轮实际提取不足也拒绝推送。
3. TenkeiTech 1.1.7 实际 JAR（com.tenkeitech.mixin.ae2.CraftingCPUClusterMixin）将 pushPatternBatch 由旧五参数 Redirect 改为带 Operation<Boolean> 的六参数 WrapOperation；原桥只查五参数，故在该新签名下无法匹配。新桥识别五/六参数和同类 batchFactor:J、clearBatch()；六参数使用真实接口的反射代理，调用 medium.pushPattern(details, table)（与现有自定义 CPU 路径一致），不用编译期新增 MixinExtras 绑定。继承层次可查找，按运行时 CPU 类缓存。缺少任一契约时调用前回退；调用后异常必须抛出暂停，不能当普通拒绝退料重放。
4. 原桥将原生 factor > int 上限截断；修复 long 全量记账，只将仅支持 int 的回调计数饱和。原生调用后的任务余额必须等于 before - max(accepted-1, 0)；外来介质不遵守时暂停。任务字段读写失败不再被吞掉，不能继续自动推送。诊断期望产物使用实际缩放数量。

## 实测（不启动游戏）

- Java 17，gradlew.bat build --offline -x spotlessJavaCheck -x spotlessCheck -x checkstyleMain：BUILD SUCCESSFUL。原有 33 条警告仍存在，离线 Checkstyle/Spotless 跳过。
- tools/smart-batch-audit/run.ps1：36 项断言通过。运行实际 fix34 dev JAR，与本地真实 UniMixins/MixinExtras Operation 类型；模拟 LegacyCpu/ModernCpu 的五/六参数反射、继承层次、真实 long factor 2147483655、明确拒绝、推送后未知异常、缺失 factor 不调用、任务余额契约; 覆盖 long/int 边界及 PH 部分接收/拒绝退款算式。
- tools/infinity-cell-audit/run.ps1 -Version 4.5.0-fix34：50 项回归通过，包括文件锁时原 SHA256 保持不变。**最终合计 86 项断言通过。**
- 启动日志中测试环境无游戏 Log4j appender、受控失败注入产生异常是预期。验收依据为断言与退出码。

## 尚待实机/联合验证（不能把模拟测试当完整游戏验收）

- TenkeiTech 原 WrapOperation 在 vanilla 中会有其它 wrapper 链；自定义 HEAD cancel 路径本来就跳过该链，代理仅提供直接介质推送，不能保证等同全部其他 Mod 的注入。用新测试存档验证打开/关闭倍增后的 TenkeiTech 模板仓、自动催化剂、PH 0.3.0p1 chance 配方以及普通 GT 仓。
- 测试实际 CPU 与机器缓冲投入/消耗守恒、部分接收、低电力、满仓、退出重进、多个任务和共享介质。当前只能在已知明确拒绝情况下准确归还；若第三方调用抛异常且可能已经交付，暂停 CPU 防止重放，需人工核实未知中间状态，未宣称能自动恢复所有预扣材料。
- AE2 waitingFor 多批次累积或其它 Mod BigInteger/诊断会话归属尚需进一步验证。没有修改 PH、TenkeiTech、Apeiron 自身的第三方代码。
- 正式 fix30 JAR hash 853a5aa1c468488cf933cb6982764988b224f2ab44e54c1ccef35b4e53bb243d 保持不变，master 保持 7338f07，无远程推送，无正式存档写入。

最终构建 JAR SHA256: cd3752102a8676b7ed618256614c97915a57d551940f2123a51aad0da32d38de
