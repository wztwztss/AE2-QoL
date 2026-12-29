package com.wztwzt.ae2_qof.network;

import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.entity.player.EntityPlayerMP;
import net.minecraft.item.ItemStack;
import net.minecraft.util.ChatComponentTranslation;

import com.wztwzt.ae2_qof.merged.ContainerMergedTerminal;

import appeng.api.AEApi;
import appeng.api.networking.IGrid;
import appeng.api.networking.IGridNode;
import appeng.api.storage.data.IAEItemStack;
import appeng.items.misc.ItemEncodedPattern;
import cpw.mods.fml.common.network.simpleimpl.IMessage;
import cpw.mods.fml.common.network.simpleimpl.IMessageHandler;
import cpw.mods.fml.common.network.simpleimpl.MessageContext;
import io.netty.buffer.ByteBuf;

/**
 * 二合一终端：把编码好的合成样板上传到 GTNL 装配矩阵（C2S）。
 * 行为对齐 GTNL 原生 PktPatternTermUploadPattern：
 * OUT 槽为空先编码 → 仅接受普通合成样板 → 重复配方返还空白样板 → 否则插入矩阵样板库。
 * 全程反射访问 GTNL，模组未安装时静默忽略。
 */
public class MergedTerminalMatrixUploadPacket implements IMessage {

    private static final String MATRIX_CLASS = "com.science.gtnl.common.machine.multiblock.AssemblerMatrix";
    private static final String DIRE_DETAILS_CLASS = "com.science.gtnl.utils.DireCraftingPatternDetails";

    @Override
    public void fromBytes(ByteBuf buf) { valid = !buf.isReadable(); }

    private boolean valid = true;

    @Override
    public void toBytes(ByteBuf buf) {}

    public static class Handler implements IMessageHandler<MergedTerminalMatrixUploadPacket, IMessage> {

        @Override
        public IMessage onMessage(MergedTerminalMatrixUploadPacket message, MessageContext ctx) {
            final EntityPlayerMP player = ctx.getServerHandler().playerEntity;
            if (player == null || !message.valid) return null;
            final net.minecraft.inventory.Container expected = player.openContainer;
            ServerTerminalHelper.scheduleServerTask(() -> {
                if (ServerTerminalHelper.isCurrentContainer(player, expected)) work(player);
            });
            return null;
        }
    }

    private static void work(EntityPlayer player) {
        try {
            if (!(player.openContainer instanceof ContainerMergedTerminal cmt)) return;
            IGrid grid = cmt.getGrid();
            if (grid == null) return;
            appeng.api.networking.security.ISecurityGrid security =
                grid.getCache(appeng.api.networking.security.ISecurityGrid.class);
            if (security != null && !security.hasPermission(player, appeng.api.config.SecurityPermissions.INJECT)) return;
            net.minecraft.inventory.Slot source = cmt.getMergedEncodedSlot();

            // OUT 槽空则先编码（与原生行为一致）
            ItemStack patternStack = cmt.getMergedEncodedSlot()
                .getStack();
            if (patternStack == null) {
                cmt.mergedEncode();
                patternStack = cmt.getMergedEncodedSlot()
                    .getStack();
                if (patternStack == null) return;
            }

            // 仅普通合成样板可上传（终极/处理样板不适用装配矩阵）
            if (!(patternStack.getItem() instanceof ItemEncodedPattern iep)) return;
            Object details = iep.getPatternForItem(patternStack, player.worldObj);
            if (details == null || !((appeng.api.networking.crafting.ICraftingPatternDetails) details).isCraftable()) {
                return;
            }
            Class<?> direClass = Class.forName(DIRE_DETAILS_CLASS);
            if (direClass.isInstance(details)) return;

            Class<?> matrixClass = Class.forName(MATRIX_CLASS);
            @SuppressWarnings({ "unchecked", "rawtypes" })
            appeng.api.networking.IMachineSet nodes = grid.getMachines((Class) matrixClass);
            if (nodes == null || nodes.isEmpty()) return;

            IAEItemStack out = ((appeng.api.networking.crafting.ICraftingPatternDetails) details)
                .getCondensedOutputs()[0];

            // 第一轮：矩阵已存在相同输出 → 提示并返还空白样板
            for (IGridNode node : nodes) {
                Object matrix = matrixClass.cast(node.getMachine());
                java.util.Set<?> outputs = (java.util.Set<?>) matrixClass.getMethod("getPossibleOutputs")
                    .invoke(matrix);
                if (outputs.contains(out)) {
                    player.addChatMessage(new ChatComponentTranslation("text.AssemblerMatrix.tooltip.0"));
                    com.google.common.base.Optional<ItemStack> blank = AEApi.instance().definitions().materials()
                        .blankPattern().maybeStack(1);
                    if (blank.isPresent() && blank.get() != null
                        && com.wztwzt.ae2_qof.util.InventoryTransfer.capacity(player.inventory.mainInventory,
                            blank.get(), player.inventory.getInventoryStackLimit()) > 0) {
                        com.wztwzt.ae2_qof.util.PatternSlotTransfer.Endpoint receiver =
                            new com.wztwzt.ae2_qof.util.PatternSlotTransfer.Endpoint() {
                                private ItemStack observed;
                                @Override public ItemStack get() { return observed; }
                                @Override public void set(ItemStack item) {
                                    if (item != null && com.wztwzt.ae2_qof.util.InventoryTransfer.insert(
                                        player.inventory.mainInventory, item, 1, player.inventory.getInventoryStackLimit()) == 1) {
                                        observed = item.copy();
                                        player.inventory.markDirty();
                                    }
                                }
                            };
                        com.wztwzt.ae2_qof.util.PatternSlotTransfer.moveOne(
                            com.wztwzt.ae2_qof.util.PatternSlotTransfer.slot(source), receiver, one -> blank.get().copy());
                    }
                    // If no blank item or no room, leave the original encoded pattern intact.
                    return;
                }
            }

            // 第二轮：插入第一个有空的矩阵。
            // 4.5.0-fix13：insertPattern 声明在 AssemblerMatrix 内部类 CombinationPatternsIInventory 上
            // （GTNL 源码 AssemblerMatrix.java:1770，rc2/dev-290 javap 同），主类上不存在——
            // 旧代码直接 matrixClass.getMethod 必抛 NoSuchMethodException 被外层吞掉，上传全程静默失效。
            // 改走主类 public getPatterns()（dev-290 javap 实证存在）拿内部类实例再插入；
            // 走到这里说明 GTNL 主类已解析成功，此阶段失败属于 GTNL 内部结构变化，必须留痕。
            try {
                java.lang.reflect.Method getPatterns = matrixClass.getMethod("getPatterns");
                for (IGridNode node : nodes) {
                    Object matrix = matrixClass.cast(node.getMachine());
                    Object inventory = getPatterns.invoke(matrix);
                    if (!(inventory instanceof net.minecraft.inventory.IInventory patterns)) continue;
                    Object index = inventory.getClass().getMethod("getFirstEmptySlot").invoke(inventory);
                    if (!(index instanceof Integer i) || i < 0 || i >= patterns.getSizeInventory()) continue;
                    ItemStack unit = patternStack.copy();
                    unit.stackSize = 1;
                    if (!patterns.isItemValidForSlot(i, unit)) continue;
                    com.wztwzt.ae2_qof.util.PatternSlotTransfer.Result moved =
                        com.wztwzt.ae2_qof.util.PatternSlotTransfer.moveOne(
                            com.wztwzt.ae2_qof.util.PatternSlotTransfer.slot(source),
                            com.wztwzt.ae2_qof.util.PatternSlotTransfer.inventory(patterns, i));
                    if (moved != com.wztwzt.ae2_qof.util.PatternSlotTransfer.Result.UNCHANGED) break;
                }
            } catch (Throwable t) {
                com.wztwzt.ae2_qof.MyMod.LOG.warn("[AE2QoL] 装配矩阵样板上传失败（GTNL 内部结构变化?）：上传中断，样板保留在终端 OUT 槽", t);
            }
        } catch (Throwable ignored) {}
    }
}
