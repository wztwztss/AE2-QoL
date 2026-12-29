package com.wztwzt.ae2_qof.network;

import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.util.Collections;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;

import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.entity.player.EntityPlayerMP;
import net.minecraft.inventory.IInventory;
import net.minecraft.inventory.Container;
import net.minecraft.entity.item.EntityItem;
import net.minecraft.server.MinecraftServer;
import com.wztwzt.ae2_qof.util.InventoryTransfer;
import com.wztwzt.ae2_qof.util.ItemIdentity;
import appeng.api.config.SecurityPermissions;
import appeng.api.networking.security.ISecurityGrid;
import net.minecraft.item.ItemStack;

import com.google.common.collect.ImmutableCollection;
import com.gtnewhorizon.gtnhlib.util.ServerThreadUtil;
import com.wztwzt.ae2_qof.MyMod;

import appeng.api.AEApi;
import appeng.api.config.Actionable;
import appeng.api.features.IWirelessTermHandler;
import appeng.api.networking.IGrid;
import appeng.api.networking.IGridNode;
import appeng.api.networking.crafting.ICraftingGrid;
import appeng.api.networking.crafting.ICraftingPatternDetails;
import appeng.api.networking.security.IActionHost;
import appeng.api.networking.security.PlayerSource;
import appeng.api.storage.IMEMonitor;
import appeng.api.storage.data.IAEItemStack;
import appeng.container.implementations.ContainerCraftAmount;
import appeng.core.sync.GuiBridge;
import appeng.helpers.WirelessTerminalGuiObject;
import appeng.util.Platform;

/**
 * 服务端无线终端解析工具。
 * 从玩家背包中找到无线终端，构造 WirelessTerminalGuiObject，执行提取/合成操作。
 */
public final class ServerTerminalHelper {

    private static Field myPlayerField;
    private static Method baublesGetBaubles;
    /** 存量判定异常只记一次警告，避免热路径刷屏。 */
    private static boolean stockCheckWarned;

    // ===== 失败分支只记一次，避免热路径刷屏 =====
    // fix53-diag 的诊断埋点在 fix54 正式版里收敛：**正常放行不记**（背包已有 / 无终端 / 有存量 /
    // 无样板 / 已在下单界面内），只有异常或功能实际失效（反射读不到包字段、任务排入失败、
    // 终端或合成网格异常、界面没能打开）才走这里——避免"静默失效"。
    private static final Set<String> warnedBranches = Collections
        .newSetFromMap(new ConcurrentHashMap<String, Boolean>());

    /** 把「本不该发生」的失败分支记一次 WARN（每个分支只记一次）。 */
    public static void warnOnce(String branch, String detail) {
        try {
            if (warnedBranches.add(branch)) {
                MyMod.LOG.warn("[AE2QoL] {}: {}", branch, detail);
            }
        } catch (Throwable ignored) {}
    }

    static {
        try {
            myPlayerField = WirelessTerminalGuiObject.class.getDeclaredField("myPlayer");
            myPlayerField.setAccessible(true);
        } catch (Throwable ignored) {}

        try {
            Class<?> baublesApi = Class.forName("baubles.api.BaublesApi");
            baublesGetBaubles = baublesApi.getMethod("getBaubles", EntityPlayer.class);
        } catch (Throwable ignored) {}
    }

    private ServerTerminalHelper() {}

    public static boolean isActivePlayer(EntityPlayerMP player) {
        MinecraftServer server = MinecraftServer.getServer();
        return player != null && player.worldObj != null && !player.worldObj.isRemote
            && server != null && server.getConfigurationManager() != null
            && server.getConfigurationManager().func_152612_a(player.getCommandSenderName()) == player;
    }

    /** Queued actions must still target the same valid container when they execute. */
    public static boolean isCurrentContainer(EntityPlayerMP player, Container expected) {
        return expected != null && isActivePlayer(player) && player.openContainer == expected
            && expected.canInteractWith(player);
    }

    private static boolean hasPermission(WirelessTerminalGuiObject terminal, EntityPlayer player,
        SecurityPermissions permission) {
        IGrid grid = terminal.getGrid();
        if (grid == null || !terminal.rangeCheck()) return false;
        ISecurityGrid security = grid.getCache(ISecurityGrid.class);
        return security == null || security.hasPermission(player, permission);
    }

    public static EntityPlayer getPlayer(WirelessTerminalGuiObject terminal) {
        try {
            if (myPlayerField != null) {
                return (EntityPlayer) myPlayerField.get(terminal);
            }
        } catch (Throwable ignored) {}
        return null;
    }

    /**
     * 在玩家背包中查找可用的无线终端，构造 WirelessTerminalGuiObject。
     * <p>
     * 查找顺序与 AE2 世界取物（{@code PlayerInventoryUtil.getFirstWirelessTerminal}）一致：
     * **先饰品栏、再主背包**。顺序必须对齐，否则玩家同时携带两个绑定不同网络的终端时，
     * 本工具选中的终端可能与原版取物用的不是同一个（世界里键取物的存量判定会因此错判）。
     */
    public static WirelessTerminalGuiObject resolveTerminal(EntityPlayerMP player) {
        if (player == null) return null;

        // 先搜 Baubles（通过反射避免硬依赖），与 AE2 原版取物顺序一致
        try {
            IInventory baubles = getBaublesInventory(player);
            if (baubles != null) {
                for (int i = 0; i < baubles.getSizeInventory(); i++) {
                    ItemStack stack = baubles.getStackInSlot(i);
                    if (stack == null) continue;

                    // 饰品栏槽位要换算成 AE2 的虚拟索引，否则打开 GUI 时
                    // Platform.getItemFromPlayerInventoryBySlotIndex 会解析到错误的物品。
                    WirelessTerminalGuiObject terminal = tryCreateTerminal(
                        player,
                        stack,
                        Platform.baublesSlotsOffset + i);
                    if (terminal != null) return terminal;
                }
            }
        } catch (Throwable ignored) {}

        for (int i = 0; i < player.inventory.getSizeInventory(); i++) {
            ItemStack stack = player.inventory.getStackInSlot(i);
            if (stack == null) continue;

            WirelessTerminalGuiObject terminal = tryCreateTerminal(player, stack, i);
            if (terminal != null) return terminal;
        }

        return null;
    }

    private static IInventory getBaublesInventory(EntityPlayerMP player) {
        try {
            if (baublesGetBaubles != null) {
                return (IInventory) baublesGetBaubles.invoke(null, player);
            }
        } catch (Throwable ignored) {}
        return null;
    }

    private static WirelessTerminalGuiObject tryCreateTerminal(EntityPlayerMP player, ItemStack stack, int slotIndex) {
        IWirelessTermHandler wh = AEApi.instance()
            .registries()
            .wireless()
            .getWirelessTerminalHandler(stack);
        if (wh == null || !wh.canHandle(stack)) return null;

        try {
            WirelessTerminalGuiObject terminal = new WirelessTerminalGuiObject(
                wh,
                stack,
                player,
                player.worldObj,
                slotIndex,
                0,
                0);
            if (terminal.rangeCheck()) {
                return terminal;
            }
        } catch (Throwable ignored) {}
        return null;
    }

    /**
     * 从 AE2 网络中提取物品。
     * 
     * @return 提取到的物品堆，null 表示失败
     */
    public static IAEItemStack extractItem(WirelessTerminalGuiObject terminal, IAEItemStack target, long count) {
        return extractItem(terminal, target, count, Actionable.MODULATE);
    }

    /**
     * 从 AE2 网络中提取物品（可指定 SIMULATE 模拟 / MODULATE 真实扣减）。
     */
    public static IAEItemStack extractItem(WirelessTerminalGuiObject terminal, IAEItemStack target, long count,
        Actionable mode) {
        if (terminal == null || target == null || count <= 0) return null;

        IMEMonitor<IAEItemStack> itemInv = terminal.getItemInventory();
        if (itemInv == null) return null;

        IAEItemStack request = target.copy();
        request.setStackSize(count);

        IGridNode node = terminal.getActionableNode();
        if (node == null) return null;

        IActionHost host = (IActionHost) node.getMachine();
        EntityPlayer player = getPlayer(terminal);
        if (!(player instanceof EntityPlayerMP mp) || !isActivePlayer(mp)
            || !hasPermission(terminal, player, SecurityPermissions.EXTRACT)) return null;

        PlayerSource actionSrc = new PlayerSource(player, host);
        return Platform.poweredExtraction(terminal, itemInv, request, actionSrc, mode);
    }

    /**
     * 从 AE2 网络中提取物品到玩家背包（自动放入背包）。
     * <p>
     * 保护措施：先 SIMULATE 计算实际可提取量并预先检查背包容量，再 MODULATE 扣减；
     * 若扣减后背包放入失败（极端竞争），将物品归还网络，避免“扣物后物品凭空消失”。
     * 
     * @return true 表示成功
     */
    public static boolean extractItemToInventory(WirelessTerminalGuiObject terminal, IAEItemStack target, long count) {
        EntityPlayer player = getPlayer(terminal);
        if (!(player instanceof EntityPlayerMP mp) || !isActivePlayer(mp) || target == null || count <= 0) return false;
        ItemStack type = target.getItemStack();
        long capacity = InventoryTransfer.capacity(player.inventory.mainInventory, type,
            player.inventory.getInventoryStackLimit());
        long request = Math.min(count, capacity);
        if (request <= 0) return false;

        // Limit before SIMULATE as AE2 uses long ceilDiv/addExact when calculating extraction power.
        IAEItemStack simulated = extractItem(terminal, target, request, Actionable.SIMULATE);
        if (simulated == null || simulated.getStackSize() <= 0
            || !ItemIdentity.same(type, simulated.getItemStack())) return false;
        long extractCount = Math.min(request, simulated.getStackSize());
        IAEItemStack extracted = extractItem(terminal, target, extractCount, Actionable.MODULATE);
        if (extracted == null || extracted.getStackSize() <= 0) return false;

        long actual = extracted.getStackSize();
        ItemStack real = extracted.getItemStack();
        long inserted = 0;
        if (actual <= extractCount && ItemIdentity.same(type, real)) {
            inserted = InventoryTransfer.insert(player.inventory.mainInventory, real, actual,
                player.inventory.getInventoryStackLimit());
            if (inserted > 0) player.inventory.markDirty();
        }
        if (actual > inserted) {
            IAEItemStack residual = extracted.copy();
            residual.setStackSize(actual - inserted);
            refund(terminal, residual, player);
        }
        return inserted > 0;
    }

    /** Refund only the confirmed residual; if the monitor explicitly refuses it, preserve it as owner-tagged drops. */
    private static void refund(WirelessTerminalGuiObject terminal, IAEItemStack residual, EntityPlayer player) {
        long amount = residual.getStackSize();
        IAEItemStack remaining = residual;
        try {
            IMEMonitor<IAEItemStack> itemInv = terminal.getItemInventory();
            IGridNode node = terminal.getActionableNode();
            if (itemInv != null && node != null && node.getMachine() instanceof IActionHost host) {
                remaining = itemInv.injectItems(residual.copy(), Actionable.MODULATE, new PlayerSource(player, host));
            }
        } catch (Throwable uncertain) {
            MyMod.LOG.error("[AE2QoL] Item refund outcome unknown; refusing duplicate fallback (amount={})", amount, uncertain);
            return;
        }
        if (remaining == null || remaining.getStackSize() <= 0) return;
        long left = remaining.getStackSize();
        ItemStack type = remaining.getItemStack();
        if (left > amount || !ItemIdentity.same(residual.getItemStack(), type)) {
            MyMod.LOG.error("[AE2QoL] Invalid wireless refund remainder; no automatic replay");
            return;
        }
        // Normal extraction is bounded to the inventory capacity. A misbehaving third-party monitor must not cause an entity flood.
        long dropBudget = Math.min(left, 36L * 64);
        while (dropBudget > 0 && left > 0) {
            int chunk = (int) Math.min(Math.min(dropBudget, left), Math.max(1, type.getMaxStackSize()));
            ItemStack stack = type.copy();
            stack.stackSize = chunk;
            EntityItem entity = new EntityItem(player.worldObj, player.posX, player.posY + 0.5D, player.posZ, stack);
            entity.func_145797_a(player.getCommandSenderName());
            entity.delayBeforeCanPickup = 10;
            if (!player.worldObj.spawnEntityInWorld(entity)) break;
            left -= chunk;
            dropBudget -= chunk;
        }
        if (left > 0) MyMod.LOG.error("[AE2QoL] Unable to preserve {} refunded items; check network/target", left);
    }
    /**
     * 将任务归队到服务端 tick 线程执行（基于 GTNHLib ServerThreadUtil）。
     * 服务端未就绪/已停止时静默丢弃，避免 Netty IO 线程抛异常踢人。
     */
    public static void scheduleServerTask(Runnable task) {
        try {
            if (task != null) {
                ServerThreadUtil.addScheduledTask(task);
            }
        } catch (Throwable t) {
            // 这里原本是完全静默的 catch——若 GTNHLib 排任务抛错，功能会无声失效。
            warnOnce("pick-block:schedule-failed", "任务排入失败: " + t);
        }
    }

    /**
     * 在玩家背包中查找无线终端的物品栏索引。
     * <p>
     * 返回的是 AE2 {@code Platform.getItemFromPlayerInventoryBySlotIndex} 能直接解析的「槽位索引」：
     * 主背包 → 原样索引；Baubles 饰品栏 → {@code 100012 + 饰品索引}。
     * 查找顺序与 AE2 世界取物的 {@code PlayerInventoryUtil.getFirstWirelessTerminal} 一致
     * （先 Baubles 再主背包），保证打开下单界面时用的正是原版会用的那个终端。
     *
     * @return 物品栏索引，-1 表示未找到
     */
    public static int findTerminalSlot(EntityPlayerMP player) {
        if (player == null) return -1;

        // Baubles 优先，与 AE2 PlayerInventoryUtil.getFirstWirelessTerminal 顺序一致
        try {
            IInventory baubles = getBaublesInventory(player);
            if (baubles != null) {
                for (int i = 0; i < baubles.getSizeInventory(); i++) {
                    ItemStack stack = baubles.getStackInSlot(i);
                    if (stack == null) continue;
                    if (isWirelessTerminal(stack)) {
                        return Platform.baublesSlotsOffset + i;
                    }
                }
            }
        } catch (Throwable ignored) {}

        for (int i = 0; i < player.inventory.getSizeInventory(); i++) {
            ItemStack stack = player.inventory.getStackInSlot(i);
            if (stack == null) continue;

            if (isWirelessTerminal(stack)) {
                return i;
            }
        }
        return -1;
    }

    /** 是否为 AE2 可识别的无线终端物品。 */
    private static boolean isWirelessTerminal(ItemStack stack) {
        try {
            IWirelessTermHandler wh = AEApi.instance()
                .registries()
                .wireless()
                .getWirelessTerminalHandler(stack);
            return wh != null && wh.canHandle(stack);
        } catch (Throwable ignored) {
            return false;
        }
    }

    /**
     * 网络中既没有该物品的存量、又存在可用的合成样板时，为玩家打开 AE2 原生的
     * 「要合成多少个」输入界面（gui.craftAmount）。玩家仍需自己填数量并点确认，
     * 这里只是把入口打开，不会代为下单。
     * <p>
     * 调用方必须先确认「网络无存量」；本方法会再次校验样板是否真的存在，
     * 不存在时返回 false 且不做任何界面操作（调用方按原逻辑静默放行）。
     *
     * @param player   目标玩家（服务端实体）
     * @param terminal 已解析出的、在范围内的无线终端
     * @param target   想合成的物品
     * @return true 表示界面已成功打开，调用方应拦截后续原版逻辑
     */
    public static boolean openCraftAmountIfCraftable(EntityPlayerMP player, WirelessTerminalGuiObject terminal,
        IAEItemStack target) {
        if (player == null || terminal == null || target == null || !isActivePlayer(player) || !hasPermission(terminal, player, SecurityPermissions.CRAFT)) {
            warnOnce("pick-block:null-args", "openCraftAmountIfCraftable 收到空参数");
            return false;
        }

        // 已经在该界面里时不重复打开：界面弹出有网络延迟，点击过快可能在界面出现前
        // 连发几个包，重复打开会把玩家已经填好的数量清空。
        if (player.openContainer instanceof ContainerCraftAmount) {
            return true;
        }

        IGrid grid = terminal.getGrid();
        if (grid == null) {
            warnOnce("pick-block:no-grid", "终端 getGrid() 为空");
            return false;
        }

        ICraftingGrid craftingGrid = grid.getCache(ICraftingGrid.class);
        if (craftingGrid == null) {
            warnOnce("pick-block:no-crafting-grid", "craftingGrid 为空");
            return false;
        }

        ImmutableCollection<ICraftingPatternDetails> patterns = craftingGrid
            .getCraftingFor(target, null, 0, player.worldObj);
        if (patterns == null || patterns.isEmpty()) {
            // 正常情形：网络里既没有存量也没有样板 —— 静默（与原版一致）
            return false;
        }

        // 用已解析终端自身的槽位，保证「校验样板的网络」与「打开界面后玩家操作的网络」是同一个终端；
        // 若玩家身上有多个绑定不同网络的终端，各自查找可能选出不同对象。
        int slotIndex = terminal.getInventorySlot();
        if (slotIndex < 0) {
            slotIndex = findTerminalSlot(player);
        }
        if (slotIndex < 0) {
            warnOnce("pick-block:bad-slot", "终端槽位非法");
            return false;
        }

        Platform.openGUI(player, null, null, GuiBridge.GUI_CRAFTING_AMOUNT, slotIndex);

        if (player.openContainer instanceof ContainerCraftAmount cca) {
            cca.setItemToCraft(target);
            cca.detectAndSendChanges();
            return true;
        }
        warnOnce(
            "pick-block:gui-not-opened",
            "openGUI 之后 openContainer 仍是 " + player.openContainer.getClass()
                .getName());
        return false;
    }

    /**
     * 判断 ME 网络中当前是否还有该物品可提取（只做 SIMULATE，不扣减）。
     * 用于「世界中键取物」在开合成界面之前先确认网络确实没货，避免网络还有货时也弹界面。
     *
     * @return true 表示网络里至少还能取出 1 个
     */
    public static boolean hasNetworkStock(WirelessTerminalGuiObject terminal, IAEItemStack target) {
        if (terminal == null || target == null) return false;
        try {
            IMEMonitor<IAEItemStack> itemInv = terminal.getItemInventory();
            if (itemInv == null) return false;

            IAEItemStack request = target.copy();
            request.setStackSize(1);

            EntityPlayer player = getPlayer(terminal);
            if (player == null) return false;

            // 与 AE2 世界取物同口径：只做模拟读取，不经过耗电判定，
            // 避免「终端没电」被误判成「网络没存量」而弹出合成界面。
            IAEItemStack simulated = itemInv.extractItems(request, Actionable.SIMULATE, new PlayerSource(player, null));
            return simulated != null && simulated.getStackSize() > 0;
        } catch (Throwable t) {
            // fix52：原先这里按「有存量」返回 true（把流程让回原版）。问题是调用方据此直接放行，
            // 于是一次判定异常就会让「世界中键下单」永久静默失效，且不留任何痕迹——
            // 这正是该功能此前难以定位的原因（参见审查 P2-027 对静默捕获的要求）。
            // 改为按「无存量」返回 false 并记一条警告：调用方会继续尝试开界面，
            // 而界面只在真的存在可用样板时才会打开，最坏结果只是多弹一次无害的合成界面。
            if (!stockCheckWarned) {
                stockCheckWarned = true;
                MyMod.LOG.warn("[AE2QoL] hasNetworkStock check failed, treating as no stock: {}", t.toString());
            }
            return false;
        }
    }
}
