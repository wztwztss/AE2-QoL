package com.wztwzt.ae2_qof;

import com.wztwzt.ae2_qof.block.BlockExIOPort;
import com.wztwzt.ae2_qof.block.BlockQuestDetector;
import com.wztwzt.ae2_qof.cover.stockmonitor.ItemStockMonitorCover;
import com.wztwzt.ae2_qof.cover.stockmonitor.StockMonitorCover;
import com.wztwzt.ae2_qof.hatch.AE2MaintenanceHatchUniversal;
import com.wztwzt.ae2_qof.hatch.adaptive.AdaptiveNetDynamoHatch;
import com.wztwzt.ae2_qof.hatch.adaptive.AdaptiveNetHatch;
import com.wztwzt.ae2_qof.hatch.adaptive.AdaptiveNetLaserHatch;
import com.wztwzt.ae2_qof.hatch.adaptive.AdaptiveNetLaserTargetHatch;
import com.wztwzt.ae2_qof.hatch.adaptive.AdaptiveNetTerminal;
import com.wztwzt.ae2_qof.hatch.wireless.WirelessEnergyInputTerminal;
import com.wztwzt.ae2_qof.hatch.wireless.WirelessEnergyOutputTerminal;
import com.wztwzt.ae2_qof.item.ItemInfinityWaterLavaCell;
import com.wztwzt.ae2_qof.item.ItemNetworkDataStick;
import com.wztwzt.ae2_qof.merged.BlockMergedTerminal;
import com.wztwzt.ae2_qof.merged.MergedGuiHandler;
import com.wztwzt.ae2_qof.merged.TileMergedTerminal;
import com.wztwzt.ae2_qof.network.ConfigSetResultPacket;
import com.wztwzt.ae2_qof.network.ConfigUpdatePacket;
import com.wztwzt.ae2_qof.network.CraftingCompletePacket;
import com.wztwzt.ae2_qof.network.CraftingResponsePacket;
import com.wztwzt.ae2_qof.network.HatchListSyncPacket;
import com.wztwzt.ae2_qof.network.MergedTerminalBlankCountPacket;
import com.wztwzt.ae2_qof.network.MergedTerminalResultPacket;
import com.wztwzt.ae2_qof.network.ProvidersListS2CPacket;
import com.wztwzt.ae2_qof.network.ReplaceCandidatesPacket;
import com.wztwzt.ae2_qof.network.SwapPatternPacket;
import com.wztwzt.ae2_qof.network.UploadFeedbackPacket;
import com.wztwzt.ae2_qof.network.WirelessChannelSyncPacket;
import com.wztwzt.ae2_qof.network.WirelessDistributorSyncPacket;
import com.wztwzt.ae2_qof.network.WirelessHighlightPacket;
import com.wztwzt.ae2_qof.terminal.StockMonitorTerminal;
import com.wztwzt.ae2_qof.tile.TileExIOPort;
import com.wztwzt.ae2_qof.tile.TileQuestDetector;
import com.wztwzt.ae2_qof.wireless.WirelessBlockEventListener;
import com.wztwzt.ae2_qof.wireless.WirelessBlocks;
import com.wztwzt.ae2_qof.wireless.distributor.BlockWirelessDistributor;
import com.wztwzt.ae2_qof.wireless.distributor.TileWirelessDistributor;

import cpw.mods.fml.common.event.FMLInitializationEvent;
import cpw.mods.fml.common.event.FMLInterModComms;
import cpw.mods.fml.common.event.FMLPostInitializationEvent;
import cpw.mods.fml.common.event.FMLPreInitializationEvent;
import cpw.mods.fml.common.event.FMLServerStartingEvent;
import cpw.mods.fml.common.network.NetworkRegistry;
import cpw.mods.fml.common.registry.GameRegistry;

public class CommonProxy {

    public static BlockExIOPort blockExIOPort;
    public static BlockQuestDetector blockQuestDetector;
    public static ItemInfinityWaterLavaCell itemInfinityWaterLavaCell;
    public static BlockMergedTerminal blockMergedTerminal;
    /** 4.5.0-fix26：ME 无线网络分配器（GT ME 仓室）。 */
    public static BlockWirelessDistributor blockWirelessDistributor;
    public static com.wztwzt.ae2_qof.merged.part.ItemPartMergedTerminal itemPartMergedTerminal;
    public static com.wztwzt.ae2_qof.merged.wireless.ItemWirelessMergedTerminal itemWirelessMergedTerminal;
    public static AE2MaintenanceHatchUniversal maintenanceHatchUniversal;
    public static StockMonitorTerminal stockMonitorTerminal;
    public static AdaptiveNetTerminal adaptiveNetTerminal;
    public static AdaptiveNetHatch adaptiveNetHatch;
    public static AdaptiveNetLaserHatch adaptiveNetLaserHatch;
    public static AdaptiveNetDynamoHatch adaptiveNetDynamoHatch;
    public static AdaptiveNetLaserTargetHatch adaptiveNetLaserTargetHatch;

    public static WirelessEnergyInputTerminal wirelessEnergyInputTerminal;
    public static WirelessEnergyOutputTerminal wirelessEnergyOutputTerminal;
    public static ItemNetworkDataStick networkDataStick;
    /** 3.22.0：智能通配样板（继承 AE2 原版 ItemEncodedPattern ⇒ 所有样板总成都能识别）。 */
    public static com.wztwzt.ae2_qof.wildcard.ItemSmartWildcardPattern smartWildcardPattern;
    /** 3.23.0：批量样板生成器（按 GT RecipeMap 产出具体样板）。 */
    public static com.wztwzt.ae2_qof.generator.ItemSmartPatternGenerator smartPatternGenerator;

    public void preInit(FMLPreInitializationEvent event) {
        // ===== fix39: 已移除 RFB childDelegations 注入 =====
        // 历史背景：fix12 把 F22「加入库存统计终端就崩溃」误判为 RFB 类加载问题，
        // 于是往 RFB 系统类加载器的 childDelegations 里塞 "net.minecraft"。
        // 但当时这段代码本身是失效的——字段实际类型是 HashSet，旧代码只处理 List/String[]，
        // 所以它从未真正生效，游戏一直正常（fix14 的 VERIFY FAIL 日志即为证据）。
        //
        // 本次质检把它「修对」后（改为处理 Set），立刻引发启动崩溃：
        // 加入 "net.minecraft" 前缀后，net.minecraftforge.* 也被委托给子类加载器，
        // 绕过 RFB 的 ExtensibleEnumTransformer，导致 lwjgl3ify 的枚举扩展失效，
        // Railcraft 注册 PopulateChunkEvent$Populate$EventType 时抛
        // 「was not made extensible, add it to lwjgl3ify configs」而整局崩溃。
        //
        // 而 F22 崩溃的真实根因后来已查明是 MTE ID 32001 与 GT 本体重号（见下方 fix30），
        // 与 RFB 无关。因此这段注入既无必要、又有害，现彻底删除，恢复 fix14 的加载行为。

        Config.synchronizeConfiguration(event.getSuggestedConfigurationFile());
        MyMod.LOG.info("I am MyMod at version " + Tags.VERSION);

        try {
            WirelessBlocks.preInit();
        } catch (Throwable t) {
            MyMod.LOG.error("[DIAG] WirelessBlocks.preInit() FAILED", t);
            t.printStackTrace(System.err);
        }
        try {
            blockWirelessDistributor = new BlockWirelessDistributor();
            blockWirelessDistributor.setCreativeTab(AE2QoLCreativeTab.INSTANCE);
            GameRegistry
                .registerBlock(blockWirelessDistributor, appeng.block.AEBaseItemBlock.class, "wireless_distributor");
            GameRegistry.registerTileEntity(TileWirelessDistributor.class, "wireless_distributorTile");
            MyMod.LOG.info("[AE2QoL] ME 无线网络分配器已注册：wireless_distributor（4.5.0-fix26）");
        } catch (Throwable t) {
            MyMod.LOG.error("[DIAG] BlockWirelessDistributor registration FAILED", t);
            t.printStackTrace(System.err);
        }
        try {
            blockExIOPort = new BlockExIOPort();
            blockExIOPort.setCreativeTab(AE2QoLCreativeTab.INSTANCE);
            GameRegistry.registerBlock(blockExIOPort, appeng.block.AEBaseItemBlock.class, "ex_io_port");
            GameRegistry.registerTileEntity(TileExIOPort.class, "ex_io_portTile");
        } catch (Throwable t) {
            MyMod.LOG.error("[DIAG] BlockExIOPort registration FAILED", t);
            t.printStackTrace(System.err);
        }
        try {
            blockQuestDetector = new BlockQuestDetector();
            blockQuestDetector.setCreativeTab(AE2QoLCreativeTab.INSTANCE);
            GameRegistry.registerBlock(blockQuestDetector, appeng.block.AEBaseItemBlock.class, "quest_detector");
            GameRegistry.registerTileEntity(TileQuestDetector.class, "quest_detectorTile");
        } catch (Throwable t) {
            MyMod.LOG.error("[DIAG] BlockQuestDetector registration FAILED", t);
            t.printStackTrace(System.err);
        }
        try {
            itemInfinityWaterLavaCell = new ItemInfinityWaterLavaCell().register();
        } catch (Throwable t) {
            MyMod.LOG.error("[APU] ItemInfinityWaterLavaCell registration FAILED", t);
            t.printStackTrace(System.err);
        }
        try {
            blockMergedTerminal = new BlockMergedTerminal();
            blockMergedTerminal.setCreativeTab(AE2QoLCreativeTab.INSTANCE);
            GameRegistry.registerBlock(blockMergedTerminal, appeng.block.AEBaseItemBlock.class, "merged_terminal");
            GameRegistry.registerTileEntity(TileMergedTerminal.class, "merged_terminalTile");
        } catch (Throwable t) {
            MyMod.LOG.error("[DIAG] BlockMergedTerminal registration FAILED", t);
            t.printStackTrace(System.err);
        }
        try {
            itemPartMergedTerminal = new com.wztwzt.ae2_qof.merged.part.ItemPartMergedTerminal();
            GameRegistry.registerItem(itemPartMergedTerminal, "merged_terminal_part");
        } catch (Throwable t) {
            MyMod.LOG.error("[DIAG] ItemPartMergedTerminal registration FAILED", t);
            t.printStackTrace(System.err);
        }
        try {
            itemWirelessMergedTerminal = new com.wztwzt.ae2_qof.merged.wireless.ItemWirelessMergedTerminal();
            GameRegistry.registerItem(itemWirelessMergedTerminal, "wireless_merged_terminal");
            itemWirelessMergedTerminal.registerWirelessHandler();
        } catch (Throwable t) {
            MyMod.LOG.error("[DIAG] ItemWirelessMergedTerminal registration FAILED", t);
            t.printStackTrace(System.err);
        }
        try {
            networkDataStick = new ItemNetworkDataStick();
            networkDataStick.register();
        } catch (Throwable t) {
            MyMod.LOG.error("[DIAG] ItemNetworkDataStick registration FAILED", t);
            t.printStackTrace(System.err);
        }
        // 3.22.0：智能通配样板。注册成功必须留一行日志（坑位 19：可选/新功能的“跳过”分支绝不能静默）。
        try {
            smartWildcardPattern = new com.wztwzt.ae2_qof.wildcard.ItemSmartWildcardPattern();
            smartWildcardPattern.register();
            MyMod.LOG.info("[AE2QoL] 智能通配样板已注册：smart_wildcard_pattern（3.22.0 M1）");
        } catch (Throwable t) {
            MyMod.LOG.error("[DIAG] ItemSmartWildcardPattern registration FAILED", t);
            t.printStackTrace(System.err);
        }
        // 3.23.0：批量样板生成器（吞并 AE2PatternGen 的主要功能入口）
        try {
            smartPatternGenerator = new com.wztwzt.ae2_qof.generator.ItemSmartPatternGenerator();
            smartPatternGenerator.register();
            MyMod.LOG.info("[AE2QoL] 批量样板生成器已注册：smart_pattern_generator（3.23.0）");
        } catch (Throwable t) {
            MyMod.LOG.error("[DIAG] ItemSmartPatternGenerator registration FAILED", t);
            t.printStackTrace(System.err);
        }
        try {
            ItemStockMonitorCover itemStockMonitorCover = new ItemStockMonitorCover();
            GameRegistry.registerItem(itemStockMonitorCover, "stock_monitor_cover", MyMod.MODID);
            gregtech.api.covers.CoverRegistry.registerCover(
                new net.minecraft.item.ItemStack(itemStockMonitorCover),
                gregtech.api.render.TextureFactory.of(
                    gregtech.api.enums.Textures.BlockIcons.MACHINE_CASINGS[2][0],
                    gregtech.api.render.TextureFactory.of(gregtech.api.enums.Textures.BlockIcons.OVERLAY_CONTROLLER)),
                context -> new StockMonitorCover(
                    context,
                    gregtech.api.render.TextureFactory.of(gregtech.api.enums.Textures.BlockIcons.OVERLAY_CONTROLLER)),
                gregtech.api.covers.CoverPlacer.builder()
                    .onlyPlaceIf(StockMonitorCover::isCoverPlaceable)
                    .build());
        } catch (Throwable t) {
            MyMod.LOG.error("[DIAG] StockMonitorCover registration FAILED", t);
            t.printStackTrace(System.err);
        }
        if (itemInfinityWaterLavaCell != null) {
            try {
                GameRegistry.addShapedRecipe(
                    new net.minecraft.item.ItemStack(itemInfinityWaterLavaCell),
                    "wbw",
                    "   ",
                    "   ",
                    'w',
                    net.minecraft.init.Items.water_bucket,
                    'b',
                    net.minecraft.init.Items.lava_bucket);
            } catch (Throwable t) {
                MyMod.LOG.error("[APU] InfinityWaterLavaCell recipe registration FAILED", t);
                t.printStackTrace(System.err);
            }
        }
        registerRecipes();
        try {
            FMLInterModComms
                .sendMessage("Waila", "register", "com.wztwzt.ae2_qof.wireless.TransceiverWailaProvider.register");
        } catch (Throwable t) {
            MyMod.LOG.error("[APU] Waila registration failed with 'Waila', trying 'waila'", t);
            try {
                FMLInterModComms
                    .sendMessage("waila", "register", "com.wztwzt.ae2_qof.wireless.TransceiverWailaProvider.register");
            } catch (Throwable t2) {
                MyMod.LOG.error("[APU] Waila registration also failed with 'waila'", t2);
            }
        }
        try {
            FMLInterModComms
                .sendMessage("Waila", "register", "com.wztwzt.ae2_qof.quest.QuestDetectorWailaProvider.register");
        } catch (Throwable t) {
            try {
                FMLInterModComms
                    .sendMessage("waila", "register", "com.wztwzt.ae2_qof.quest.QuestDetectorWailaProvider.register");
            } catch (Throwable t2) {
                MyMod.LOG.error("[APU] QuestDetector Waila registration failed on both channels", t2);
            }
        }
    }

    public void init(FMLInitializationEvent event) {
        // v7 贴图（客户端，方案 B）：MixinTextureMap 在 TextureMap.registerIcons 阶段把 25 张贴图
        // 混入方块图集的注册列表，资源包正常参与解析；ModTextures.init() 只负责预创建容器。
        // 是否启用 v7 外观仍由 ModTextures.isReady()（v7_textures=auto/on/off）决定。
        if (cpw.mods.fml.common.FMLCommonHandler.instance()
            .getEffectiveSide()
            .isClient()) {
            com.wztwzt.ae2_qof.util.ModTextures.init();
        }
        NetworkRegistry.INSTANCE.registerGuiHandler(MyMod.instance, new MergedGuiHandler());
        // 3.24.x/3.26.x：搬运进来的两套 GTNH-MUI 界面（Wild 通配样板窗口 / AE2PatternGen 生成器窗口）。
        // ⚠️ `NetworkRegistry.registerGuiHandler` **每个模组只保留最后一次注册** —— 我们此前在这里各注册过一次，
        // 结果把上面的 MergedGuiHandler **整个顶掉**了（用户实测：右键通配样板打不开界面 ✗）。
        // 正确做法：只注册 MergedGuiHandler 一个，由它把这两套 id 分发给各自的 handler（见 MergedGuiHandler）。
        try {
            com.wztwzt.ae2_qof.wildport.network.WildcardNetwork.init();
            com.wztwzt.ae2_qof.apgport.network.NetworkHandler.init();
            MergedGuiHandler.setUiHandlers(
                new com.wztwzt.ae2_qof.wildport.gui.WildcardGuiHandler(),
                new com.wztwzt.ae2_qof.apgport.gui.GuiHandler());
            MyMod.LOG
                .info("[AE2QoL] 两套搬运界面已挂到唯一的 MergedGuiHandler：Wild 通道 _wild、apgport 通道 _apg（GUI id 140 / 101 / 102）");
        } catch (Throwable t) {
            MyMod.LOG.error("[AE2QoL] 搬运界面注册失败（Wild 窗口与生成器窗口将无法打开）", t);
        }
        cpw.mods.fml.common.FMLCommonHandler.instance()
            .bus()
            .register(new WirelessBlockEventListener());
        cpw.mods.fml.common.FMLCommonHandler.instance()
            .bus()
            .register(com.wztwzt.ae2_qof.wireless.link.WirelessBlockLinkManager.instance());

        // G6（3.25.0-fix4）：线程状态的降频广播改由**中央 server tick** 驱动
        // （加速机制会跳过机器 updateEntity，挂在机器 tick 上会稀疏/停发）
        //
        // 3.28.0（2026-10-08 用户决定）：**线程功能停用** ⇒ 不再注册该 ticker，
        // 服务端不再有"每 10 tick 全量遍历线程"的常驻开销；ThreadStatusTicker / ThreadStatusBroadcaster
        // 代码保留备查（需要恢复线程时把这一行取消注释即可）。
        // cpw.mods.fml.common.FMLCommonHandler.instance().bus().register(
        // new com.wztwzt.ae2_qof.hatch.thread.ThreadStatusTicker());

        try {
            maintenanceHatchUniversal = new AE2MaintenanceHatchUniversal(
                32000,
                "hatch.maintenance.universal",
                "Universal Maintenance Hatch",
                1);
            GameRegistry.addShapedRecipe(
                maintenanceHatchUniversal.getStackForm(1L),
                "ici",
                "rgr",
                "ici",
                'i',
                net.minecraft.init.Items.iron_ingot,
                'g',
                net.minecraft.init.Blocks.glass,
                'r',
                net.minecraft.init.Items.redstone,
                'c',
                gregtech.api.enums.ItemList.Circuit_Basic.get(1));
        } catch (Throwable t) {
            System.err.println("[AE2QoL] AE2MaintenanceHatchUniversal registration FAILED: " + t);
            t.printStackTrace(System.err);
        }

        // ===== fix48: StockMonitorTerminal 恢复注册（F22）=====
        // fix13 曾因“启动崩溃”禁用本终端。真正根因不是 RFB：MetaTileEntity ID 32001
        // 已被 GT 本体 LegacyUniversalChemicalFuelEngine（通用化学燃料引擎）占用。
        // CommonMetaTileEntity 构造器发现 ID 重复会抛 IllegalArgumentException，
        // 该异常在 FML init 阶段被 Log4j 记录时又触发 RFB 二次加载错误（NoClassDefFoundError），
        // 把真正的“ID 占用”异常掩盖成了类加载问题。
        // fix48：32101 随后被 fissionevolved 的终极宇宙毁灭发电机控制器占用
        // （其 Config 默认值即 32101），改用 290b3 全表核对过的空闲 ID 32107。
        try {
            stockMonitorTerminal = new StockMonitorTerminal(
                32107,
                "stock_monitor_terminal",
                "Stock Monitor Terminal",
                1);
            GameRegistry.addShapedRecipe(
                stockMonitorTerminal.getStackForm(1L),
                "ici",
                "rgr",
                "ici",
                'i',
                net.minecraft.init.Items.iron_ingot,
                'g',
                net.minecraft.init.Blocks.glass,
                'r',
                net.minecraft.init.Items.redstone,
                'c',
                gregtech.api.enums.ItemList.Circuit_Basic.get(1));
        } catch (Throwable t) {
            System.err.println("[AE2QoL] StockMonitorTerminal registration FAILED: " + t);
            t.printStackTrace(System.err);
        }

        try {
            adaptiveNetTerminal = new AdaptiveNetTerminal(32106, "adaptive_net_terminal", "Adaptive Net Terminal", 5);
            GameRegistry.addShapedRecipe(
                adaptiveNetTerminal.getStackForm(1L),
                "ece",
                "rgr",
                "ece",
                'e',
                gregtech.api.enums.ItemList.Hull_EV.get(1),
                'g',
                net.minecraft.init.Blocks.glass,
                'r',
                net.minecraft.init.Items.redstone,
                'c',
                gregtech.api.enums.ItemList.Circuit_Advanced.get(1));
        } catch (Throwable t) {
            System.err.println("[AE2QoL] AdaptiveNetTerminal registration FAILED: " + t);
            t.printStackTrace(System.err);
        }

        try {
            adaptiveNetHatch = new AdaptiveNetHatch(32102, "adaptive_net_hatch", "Adaptive Net Hatch", 5);
            GameRegistry.addShapedRecipe(
                adaptiveNetHatch.getStackForm(1L),
                "ehe",
                "rcr",
                "ehe",
                'e',
                gregtech.api.enums.ItemList.Hull_EV.get(1),
                'h',
                gregtech.api.enums.ItemList.Hatch_Energy_EV.get(1),
                'r',
                net.minecraft.init.Items.redstone,
                'c',
                gregtech.api.enums.ItemList.Circuit_Advanced.get(1));
        } catch (Throwable t) {
            System.err.println("[AE2QoL] AdaptiveNetHatch registration FAILED: " + t);
            t.printStackTrace(System.err);
        }

        try {
            adaptiveNetLaserHatch = new AdaptiveNetLaserHatch(
                32103,
                "adaptive_net_laser_hatch",
                "Adaptive Net Laser Hatch",
                6);
            GameRegistry.addShapedRecipe(
                adaptiveNetLaserHatch.getStackForm(1L),
                "ehe",
                "rcr",
                "ehe",
                'e',
                gregtech.api.enums.ItemList.Hull_LuV.get(1),
                'h',
                gregtech.api.enums.ItemList.Hatch_Energy_LuV.get(1),
                'r',
                net.minecraft.init.Items.redstone,
                'c',
                gregtech.api.enums.ItemList.Circuit_Master.get(1));
        } catch (Throwable t) {
            System.err.println("[AE2QoL] AdaptiveNetLaserHatch registration FAILED: " + t);
            t.printStackTrace(System.err);
        }

        try {
            adaptiveNetDynamoHatch = new AdaptiveNetDynamoHatch(
                32104,
                "adaptive_net_dynamo_hatch",
                "Adaptive Net Dynamo Hatch",
                5);
            GameRegistry.addShapedRecipe(
                adaptiveNetDynamoHatch.getStackForm(1L),
                "ehe",
                "rcr",
                "ehe",
                'e',
                gregtech.api.enums.ItemList.Hull_EV.get(1),
                'h',
                gregtech.api.enums.ItemList.Hatch_Dynamo_EV.get(1),
                'r',
                net.minecraft.init.Items.redstone,
                'c',
                gregtech.api.enums.ItemList.Circuit_Advanced.get(1));
        } catch (Throwable t) {
            System.err.println("[AE2QoL] AdaptiveNetDynamoHatch registration FAILED: " + t);
            t.printStackTrace(System.err);
        }

        try {
            adaptiveNetLaserTargetHatch = new AdaptiveNetLaserTargetHatch(
                32105,
                "adaptive_net_laser_target_hatch",
                "Adaptive Net Laser Target Hatch",
                6);
            GameRegistry.addShapedRecipe(
                adaptiveNetLaserTargetHatch.getStackForm(1L),
                "ehe",
                "rcr",
                "ehe",
                'e',
                gregtech.api.enums.ItemList.Hull_LuV.get(1),
                'h',
                gregtech.api.enums.ItemList.Hatch_Dynamo_LuV.get(1),
                'r',
                net.minecraft.init.Items.redstone,
                'c',
                gregtech.api.enums.ItemList.Circuit_Master.get(1));
        } catch (Throwable t) {
            System.err.println("[AE2QoL] AdaptiveNetLaserTargetHatch registration FAILED: " + t);
            t.printStackTrace(System.err);
        }

        try {
            wirelessEnergyInputTerminal = new WirelessEnergyInputTerminal(
                32111,
                "wireless_energy_input_terminal",
                "Wireless Energy Input Terminal",
                5);
            GameRegistry.addShapedRecipe(
                wirelessEnergyInputTerminal.getStackForm(1L),
                "wrw",
                "ege",
                "wrw",
                'w',
                net.minecraft.init.Items.gold_ingot,
                'r',
                net.minecraft.init.Items.redstone,
                'e',
                gregtech.api.enums.ItemList.Hull_EV.get(1),
                'g',
                net.minecraft.init.Blocks.glass);
        } catch (Throwable t) {
            System.err.println("[AE2QoL] WirelessEnergyInputTerminal registration FAILED: " + t);
            t.printStackTrace(System.err);
        }

        try {
            wirelessEnergyOutputTerminal = new WirelessEnergyOutputTerminal(
                32110,
                "wireless_energy_output_terminal",
                "Wireless Energy Output Terminal",
                // 3.25.0-fix14：等级从 EV(5) 提到 MAX(15)。
                // 原因：要被 GT 认成"动力仓"就必须是合法动力仓（`instanceof MTEHatchDynamo` + `maxAmperesOut() <= 4`），
                // 于是"机器→终端"的送入上限 = V[mTier] × 4A；用 MAX 等级才不至于把吞吐压回 EV 级（V[EV]×4 = 8192 EU/t）。
                // 终端的**无线推送侧不受影响**（onPreTick 直接把内部缓存推给全局电网）。
                15);
            GameRegistry.addShapedRecipe(
                wirelessEnergyOutputTerminal.getStackForm(1L),
                "wrw",
                "ege",
                "wrw",
                'w',
                net.minecraft.init.Items.gold_ingot,
                'r',
                net.minecraft.init.Items.redstone,
                'e',
                gregtech.api.enums.ItemList.Hull_EV.get(1),
                'g',
                net.minecraft.init.Blocks.glass);
        } catch (Throwable t) {
            System.err.println("[AE2QoL] WirelessEnergyOutputTerminal registration FAILED: " + t);
            t.printStackTrace(System.err);
        }

        // Programmable-Hatches 可选依赖：编程样板输入总成 MK.III（144 样板槽）。
        // 方法内部先用「modid + 关键类存在性」两道判据判断 PH 是否可用，未装 PH 时不会加载任何 PH 类型。
        // 注意 PH 的真实 modid 是 programmablehatches（不是包名前缀 proghatches，2026-09-26 踩过）。
        com.wztwzt.ae2_qof.ph.PhIntegration.register();
    }

    public void postInit(FMLPostInitializationEvent event) {
        // v7 贴图：postInit 时资源已全部加载完成，此后才允许做「25 张 PNG 是否齐全」的自动判定。
        // 放在这里而非 init，是因为 init 阶段资源可能仍处于 reload 中间态，会导致误判为可用。
        if (cpw.mods.fml.common.FMLCommonHandler.instance()
            .getEffectiveSide()
            .isClient()) {
            try {
                com.wztwzt.ae2_qof.util.ModTextures.allowResourceCheck();
            } catch (Throwable t) {
                MyMod.LOG.warn("[AE2QoL] v7 texture resource check init failed", t);
            }
        }
    }

    public void serverStarting(FMLServerStartingEvent event) {
        event.registerServerCommand(new CommandAe2QoL());
    }

    /**
     * 服务器/单机世界停止时的统一清理（P1-012/P1-021）。
     * 保存自适应电网统计后清空静态网络与无线频道注册表，
     * 防止单机切换存档后旧世界的终端、仓室、频道与方块链接残留。
     */
    public void serverStopping(cpw.mods.fml.common.event.FMLServerStoppingEvent event) {
        com.wztwzt.ae2_qof.machindex.network.MachIndexSyncPacket.clearPending();
        try {
            com.wztwzt.ae2_qof.wildcard.SmartWildcardExpander.clearCache();
        } catch (Throwable t) {
            MyMod.LOG.warn("[AE2QoL] wildcard cache cleanup failed", t);
        }
        try {
            com.wztwzt.ae2_qof.hatch.adaptive.AdaptiveNetworkManager.shutdown();
        } catch (Throwable t) {
            MyMod.LOG.warn("[AE2QoL] adaptive shutdown cleanup failed", t);
        }
        try {
            com.wztwzt.ae2_qof.wireless.WirelessData.instance()
                .clear();
        } catch (Throwable t) {
            MyMod.LOG.warn("[AE2QoL] wireless registry cleanup failed", t);
        }
        try {
            // P2-030：清空以 IGrid 为键的供应器列表缓存，避免旧世界网格被静态持有。
            com.wztwzt.ae2_qof.network.RequestProvidersListPacket.clearCache();
        } catch (Throwable t) {
            MyMod.LOG.warn("[AE2QoL] provider cache cleanup failed", t);
        }
        try {
            // 3.35.0-fix7（审查 P1-16）：清空多方块登记表——配合 onUnload 注销，
            // 保证换存档/重启后从零开始（旧世界的机器不再跨存档滞留内存）。
            com.wztwzt.ae2_qof.hatch.adaptive.MultiblockRegistry.clear();
        } catch (Throwable t) {
            MyMod.LOG.warn("[AE2QoL] multiblock registry cleanup failed", t);
        }
    }

    // ===== S2C 包客户端处理分发（#74）=====
    // 专用服务器 JVM 没有 client 类：S2C Handler 若直接引用 Minecraft/thePlayer，
    // 注册时 Class.newInstance 触发类验证即抛 NoClassDefFoundError，导致网络包半注册。
    // Handler 只经 MyMod.proxy（声明类型 CommonProxy）分发；真逻辑在 ClientProxy override。
    // 消息类本体仅含 ItemStack/NBT 等 common 类型，此处 import 安全。

    public void handleProvidersList(ProvidersListS2CPacket message) {}

    public void handleWirelessChannelSync(WirelessChannelSyncPacket message) {}

    public void handleWirelessDistributorSync(WirelessDistributorSyncPacket message) {}

    public void handleWirelessHighlight(WirelessHighlightPacket message) {}

    public void handleHatchListSync(HatchListSyncPacket message) {}

    public void handleSwapPattern(SwapPatternPacket message) {}

    public void handleCraftingResponse(CraftingResponsePacket message) {}

    public void handleCraftingComplete(CraftingCompletePacket message) {}

    public void handleConfigUpdate(ConfigUpdatePacket message) {}

    public void handleConfigSetResult(ConfigSetResultPacket message) {}

    public void handleMergedTerminalResult(MergedTerminalResultPacket message) {}

    public void handleMergedTerminalBlankCount(MergedTerminalBlankCountPacket message) {}

    public void handleReplaceCandidates(ReplaceCandidatesPacket message) {}

    /** fix41：样板上传失败原因回执（客户端实现见 ClientProxy）。 */
    public void handleUploadFeedback(UploadFeedbackPacket message) {}

    private void registerRecipes() {
        try {
            if (blockWirelessDistributor != null) {
                net.minecraft.item.ItemStack wireless = appeng.api.AEApi.instance()
                    .definitions()
                    .blocks()
                    .wireless()
                    .maybeStack(1)
                    .orNull();
                net.minecraft.item.ItemStack hub = appeng.api.AEApi.instance()
                    .definitions()
                    .blocks()
                    .wirelessHub()
                    .maybeStack(1)
                    .orNull();
                if (wireless != null && hub != null) {
                    // 与上游 AE2Things 1.3.0 相同：AE2 无线接入点 + 无线集线器无序合成。
                    GameRegistry.addShapelessRecipe(blockWirelessDistributor.stack(), hub, wireless);
                } else {
                    MyMod.LOG.warn("[AE2QoL] 未找到 AE2 wireless/wirelessHub，跳过无线分配器配方");
                }
            }
            if (blockExIOPort != null) {
                GameRegistry.addShapedRecipe(
                    blockExIOPort.stack(),
                    "igi",
                    "rdr",
                    "igi",
                    'i',
                    net.minecraft.init.Items.iron_ingot,
                    'g',
                    net.minecraft.init.Blocks.glass,
                    'r',
                    net.minecraft.init.Items.redstone,
                    'd',
                    net.minecraft.init.Items.diamond);
            }
            if (blockMergedTerminal != null) {
                GameRegistry.addShapedRecipe(
                    new net.minecraft.item.ItemStack(blockMergedTerminal),
                    "igi",
                    "rdr",
                    "iai",
                    'i',
                    net.minecraft.init.Items.iron_ingot,
                    'g',
                    net.minecraft.init.Blocks.glass,
                    'r',
                    net.minecraft.init.Items.redstone,
                    'd',
                    net.minecraft.init.Items.diamond,
                    'a',
                    net.minecraft.init.Items.paper);
            }
            if (blockQuestDetector != null) {
                GameRegistry.addShapedRecipe(
                    new net.minecraft.item.ItemStack(blockQuestDetector),
                    "igi",
                    "rbr",
                    "igi",
                    'i',
                    net.minecraft.init.Items.iron_ingot,
                    'g',
                    net.minecraft.init.Blocks.glass,
                    'r',
                    net.minecraft.init.Items.redstone,
                    'b',
                    net.minecraft.init.Items.book);
            }
            if (WirelessBlocks.blockWirelessTransceiver != null) {
                GameRegistry.addShapedRecipe(
                    new net.minecraft.item.ItemStack(WirelessBlocks.blockWirelessTransceiver),
                    "iii",
                    "rgr",
                    "iii",
                    'i',
                    net.minecraft.init.Items.iron_ingot,
                    'g',
                    net.minecraft.init.Items.gold_ingot,
                    'r',
                    net.minecraft.init.Items.redstone);
            }
            if (WirelessBlocks.itemWirelessConnector != null) {
                GameRegistry.addShapedRecipe(
                    new net.minecraft.item.ItemStack(WirelessBlocks.itemWirelessConnector),
                    " i ",
                    "grd",
                    "   ",
                    'i',
                    net.minecraft.init.Items.iron_ingot,
                    'g',
                    net.minecraft.init.Items.gold_ingot,
                    'r',
                    net.minecraft.init.Items.redstone,
                    'd',
                    net.minecraft.init.Items.diamond);
            }
            if (itemPartMergedTerminal != null && blockMergedTerminal != null) {
                // 部件形态：方块形态 + 铁锭简单合成（对齐原版终端部件与方块的成本关系）
                GameRegistry.addShapedRecipe(
                    new net.minecraft.item.ItemStack(itemPartMergedTerminal),
                    "i",
                    "b",
                    'i',
                    net.minecraft.init.Items.iron_ingot,
                    'b',
                    new net.minecraft.item.ItemStack(blockMergedTerminal));
            }
            if (itemWirelessMergedTerminal != null) {
                GameRegistry.addShapedRecipe(
                    new net.minecraft.item.ItemStack(itemWirelessMergedTerminal),
                    "dri",
                    "iei",
                    "iii",
                    'i',
                    net.minecraft.init.Items.iron_ingot,
                    'g',
                    net.minecraft.init.Items.gold_ingot,
                    'r',
                    net.minecraft.init.Items.redstone,
                    'd',
                    net.minecraft.init.Items.diamond,
                    'e',
                    net.minecraft.init.Blocks.diamond_block);
            }
        } catch (Throwable t) {
            MyMod.LOG.error("[APU] recipe registration FAILED", t);
            t.printStackTrace(System.err);
        }
    }
}
