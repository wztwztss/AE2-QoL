# fix41 自适应电网的负频率绑定

基线 `6c38bbf` / 4.5.0-fix40。终端和数据棒允许整个有符号 int 区间。旧 `AdaptiveHatchHelper.isBound()` 又要求频率非负，导致仓迁入负频率后列表里有仓，实际 tick 跳过供电和消耗扣账，解绑跳过旧网络注销。

`isBound()` 现在由持久化的网络所有者判断。空或无法解析的 UUID 仍为未绑定。频率格式、注册键和 NBT 字段保持兼容，无需存档转换。

| 检查 | fix40 观测 | fix41 观测 |
| --- | --- | --- |
| 读取并重存 `Integer.MIN_VALUE`，读取 `-1` | 3 个绑定断言失败 | 3/3 已恢复；`Integer.MAX_VALUE` 和错误 UUID 检查仍通过 |
| 官方 GTNH 2.9.0 专用服真实能源仓迁到 `-43240` | 19:18:31 仓被当成未绑定；19:18:32 取用 7 EU 后网络余额未动，解绑仍保留旧登记 | 19:21:07 保持绑定；19:21:08 账户准确扣 7 EU 至 9223372036854775809980，解绑清除旧登记 |
| 正频率及常规回归 | fix40 265/265（不含新增探针） | fix41 270/270；真实正频率先扣除 13 EU，六项 Windows 文件锁检查通过 |

证据为 `build/audit-local/fix40-adaptive-signed-repro.log`、`build/audit-local/fix41-*.log` 与隔离实例 `audit-harness/fix40/evidence/dedicated-fix40-repro.log`、`dedicated-fix41.log`。两轮专用服使用同一个测试存档，不使用用户旧存档。

fix41 主 JAR SHA256 为 `816B9D08C9DD56CE25FB477D9E77BEE5B2FD757CC8DA5B61E7FE5877501E0A52`。Windows 编译、重混淆、Checkstyle 通过，Spotless 现有格式差异记录见 [fix40 验收表](GTNH_WINDOWS_LIVE_FIX40.md)。
