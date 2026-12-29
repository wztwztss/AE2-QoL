package cn.dancingsnow.aeinfinitycell.ae;

import java.util.Map;

import net.minecraft.item.ItemStack;

import appeng.api.storage.ICellCacheRegistry;
import appeng.api.storage.ISaveProvider;
import appeng.api.storage.data.IItemList;
import cn.dancingsnow.aeinfinitycell.storage.CellCount;
import cn.dancingsnow.aeinfinitycell.storage.EssentiaStackKey;
import cn.dancingsnow.aeinfinitycell.storage.InfinityCellRecord;
import thaumicenergistics.common.storage.AEEssentiaStack;
import thaumicenergistics.common.storage.AEEssentiaStackType;

public final class InfinityEssentiaInventoryHandler extends AbstractInfinityInventoryHandler<AEEssentiaStack> {

    public InfinityEssentiaInventoryHandler(ItemStack cellStack, ISaveProvider saveProvider) {
        super(cellStack, saveProvider, AEEssentiaStackType.ESSENTIA_STACK_TYPE, null, ICellCacheRegistry.TYPE.ESSENTIA);
    }

    @Override
    protected boolean add(InfinityCellRecord record, AEEssentiaStack input, long amount) {
        if (input == null || input.getAspect() == null) {
            // 3.35.0-fix2（审查 P1-11）：无法解析源质身份 ⇒ 拒收（上层原样退回，不再静默吞）
            return false;
        }
        record.addEssentia(EssentiaStackKey.from(input), amount);
        return true;
    }

    @Override
    protected long extract(InfinityCellRecord record, AEEssentiaStack request, long amount, boolean modulate) {
        EssentiaStackKey key = EssentiaStackKey.from(request);
        // 原子扣减并返回实际取出量，不能返回此前读到的余额。
        return record.extractEssentia(key, amount, modulate);
    }

    @Override
    protected long amount(InfinityCellRecord record, AEEssentiaStack request) {
        return record.getEssentiaAmount(EssentiaStackKey.from(request));
    }

    @Override
    protected void addAvailable(InfinityCellRecord record, IItemList<AEEssentiaStack> out) {
        for (Map.Entry<EssentiaStackKey, CellCount> entry : record.getEssentiaView()
            .entrySet()) {
            // 数量直接取 entry 的值：与 getEssentiaAmount 同口径（CellCount.longValue 超限钳到 long）
            long aeAmount = entry.getValue()
                .longValue();
            AEEssentiaStack stack = entry.getKey()
                .toStack(aeAmount);
            if (stack != null) {
                out.addStorage(stack);
            }
        }
    }

    @Override
    protected long usedTypes(InfinityCellRecord record) {
        return record.getUsedEssentiaTypes();
    }
}
