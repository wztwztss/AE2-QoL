# GTNH 2.9.0 本地兼容性修复 fix31

- 基线：master 7338f07；游戏实例 GT New Horizons 2.9.0_migrated；运行 fix30。
- 与原编译基线相比，新版 OTH 目标确有包名变化；运行 fix30 已有该热补丁，源代码未同步。逐 ZIP entry 比较旧构建与运行 fix30，唯一差异为 MixinOthLargeCircuitAssemblerTier.class。
- 20 项游戏 Mod JAR 均来自使用中的本地整合包，并逐项确认 SHA256 一致。原 libs 文件保留。CodeChickenLib、JOML、fastutil 仍保持原声明（非本轮直接 Mod 版本替换）。
- 构建命令：Java 17，gradlew.bat build --offline -x spotlessJavaCheck -x spotlessCheck -x checkstyleMain。退出码 0；无测试源；Checkstyle 依赖未缓存。编译有 33 条警告（Mixin shadow 映射及公开类目标等），不得当作游戏已验收。
- 检查 JAR：镜像类调用 ArrayList.removeIf 和 ItemStack.func_77989_b；OTH Mixin 注解指向新版 common.machine。存档及正式 mods 不动。
- 测试顺序：新建独立创造测试存档；确认启动无 Mixin 注入错误，PH 创造页无重复镜像、AE2-QoL 创造页仍有镜像；绑定主仓并使用数据棒、检查重载后绑定及 GUI；普通能量仓与自适应仓分别验证 OTH 大型电路装配机电压。随后按 SINGLEPLAYER_TEST_SCRIPT.md 逐功能验收。
- 回滚：master 不变；不部署时无需回滚游戏。此分支仅供本地验证，推送前另行核对第三方依赖的分发许可及发布策略。

## 实际依赖指纹

| JAR | SHA256 |
| --- | --- |
| Avaritia-1.102.jar | ba7ba33a71c4d9de6a7fee1320a8fa9ba9aded9484954f7b7082687ae339948c |
| BetterQuesting-3.8.96-GTNH.jar | 6a82e56ae46ff961005fd53c0741f265a95365e88afddc2f49d4c72fde49a38e |
| NotEnoughEnergistics-1.8.0.jar | 5c574fa020357393f69dece6f0e2dd450c37b5e87ebc41d9839b96f6764d9f0d |
| NotEnoughItems-2.8.178-GTNH.jar | e46d5f5c03bbf94e34efa28c45146c9d1b7b0f16d726149681801ee99c4edf7b |
| OTHTechnology-2.2.1.5.jar | e59649955f2fed1922bf7aef9c21f76afa1ddc138e54e8b79c3038343c67b5c8 |
| ServerUtilities-2.5.12.jar | 7ba8797a0385d30ea21ac3c29fcbbfb02b1e63b083c0d90d15af66c10acfffe7 |
| TwistSpaceTechnology-0.8.6.jar | 4ec69d97097c4f0bfa8f6a878937c59cb4420745095c192c7ac46c2c0dde9be8 |
| Waila-1.19.37.jar | 58125fa617366b001cd26725aea101caa77c9d64faeca03b03a2c9d1e33e1713 |
| ae2fc-1.6.3-gtnh.jar | c1600445250b006a1c3d17f8641bc46e3e6aec65d3e468a804f0547b07bb77b3 |
| ae_wireless_nexus-1.0.3.jar | 2b1aee4996a840dea6e8a7a7a719b951141f71efc0c6523ab8950add4551ca4a |
| appliedenergistics2-rv3-beta-1104-GTNH.jar | b75e8eef374eb9e0139e72491ab603fd15b1507dd0f856417badef3954081303 |
| gregtech-5.09.54.279.jar | 2a41d8fb2efa751d8e00db95ad137d459526084010dac2818d8fd295c3c48071 |
| gtnhlib-0.11.60.jar | e9cee40462483cfc64bf24ea456bafaa9273d8408ea089daeecca6ff7299cd47 |
| guidenh-1.3.61.jar | 553afd42123869b826d9dccdf51ce7eae613f2fd43ee7509de5c0fea01796c27 |
| modularui-1.3.5.jar | 5f96ebc14bce67fdd63e6aef5c1dcd46e87982ebcfc2a57a966c40ff91aeb28e |
| modularui2-2.3.99-1.7.10.jar | 941823db9138bf65f8e4a0f3bea9bf3b1378e39f30268ee0fd9432f9e4c35f90 |
| programmablehatches-0.3.0p1.jar | 671bfe9c18a8cd88a910edd2eefceba621eae04972ca696f82409adb89ac114f |
| sciencenotleisure-0.2.8.jar | 82e74900c6ed88ada4bb01c2f72340e9b32b0416221574ad7ba941b1c1d52933 |
| structurelib-1.4.47.jar | b434f3fa8be3e3f9d27bbba028a6284654bead5d4a5eb5ada88b5116187b9d90 |
| thaumicenergistics-1.8.2-GTNH.jar | 46260b92d68420584a7825d7611810fceead57ca41fb4c31c4d8bfc000ea41db |

新构建 JAR SHA256: 70fe1910a751891444eb93670d2796fdde990f5b093264805d8e725042977315
