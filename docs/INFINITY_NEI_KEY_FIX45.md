# fix45 无限存储元件 NEI 用途键提示

基线 `b898ccf`（fix44）。使用原隔离实例实际加载的 GTNH 2.9.3、Minecraft 1.7.10、NEI 2.8.178 和已保存的创造存档 `AE2QOL_AUDIT_FIX40`。

| 检查 | 预期 | 实际 |
| --- | --- | --- |
| fix44 有内容元件的 NEI 提示 | 提示使用当前绑定 | 元件提示写 U，实例的 `recipe.usage` 绑定为 G。实际按 U 保持在原界面，按 G 打开明细，真实显示物品与 1000 mB 水。提示不一致。 |
| 语言资源回归 | 中英文可插入任意已配置键，未绑定时没有固定键提示 | fix44 JAR 的英文断言先失败。fix45 中英文四项断言通过。 |
| fix45 从同一存档打开同一元件 | 提示显示 G，实际按 G 打开存储内容 | 2026-12-30 17:54 在实际箱子中悬停，提示显示 G，物品为 550、水为 1000 mB。实际按 G 打开明细。同一退出前元件仍在原箱中。通过。世界启动与保存见 `evidence/migrated-client-fix45-console.log`。 |

客户端读取 NEI 的 `recipe.usage` 并用 NEI 格式化当前键名。没有 NEI 或没有设置快捷键时使用通用提示。此改动只影响提示文本，元件 ID、保存和网络内容同步不变。NEI 2.8.171（官方 GTNH 2.9.0）与 2.8.178 均有用到的两个接口。

Windows 本地 Java 17 构建和 Checkstyle 通过。七组自动化回归共 283/283，含 6 项 Windows 文件锁断言。完整 Spotless 检查仍有其他源码格式差异。日志 `build/audit-local/fix45-*.log`。

测试 JAR `build/libs/AE2-QoL-4.5.0-fix45.jar`，SHA256 `65B593CA4636CF0B68F2BEA52AF85ED5111AE5D46666D501D8877EEBCF6FD0EF`。

同一 fix45 JAR 在官方 GTNH 2.9.0 专用服启动并复跑，真实 GT 磨粉机再次由 3 个铁锭产出 3 个铁粉。实机探针 123/124，唯一失败为清理目标区块后未保持离线。实际完整维度卸载及重载通过。证据 `evidence/dedicated-fix45-forge.log`。
