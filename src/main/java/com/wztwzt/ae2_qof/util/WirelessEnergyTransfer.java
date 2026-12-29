package com.wztwzt.ae2_qof.util;

import java.util.UUID;
import java.util.function.LongConsumer;
import java.util.function.LongPredicate;
import java.util.function.LongSupplier;

import com.wztwzt.ae2_qof.MyMod;

import gregtech.api.interfaces.tileentity.IGregTechTileEntity;
import gregtech.api.metatileentity.BaseMetaTileEntity;
import gregtech.api.metatileentity.MetaTileEntity;
import gregtech.common.misc.WirelessNetworkManager;

/**
 * Server-thread deposits only. The consumption-side mirror model is unchanged.
 * GT 5.09.54.279 getUniversalEnergyStored() includes steam and getStoredEU()
 * clamps to capacity; neither is a reliable measure of the raw EU removed.
 */
public final class WirelessEnergyTransfer {

    private WirelessEnergyTransfer() {}

    public static long deposit(IGregTechTileEntity tile, UUID owner) {
        if (owner == null || tile == null || !tile.isServerSide() || !(tile instanceof BaseMetaTileEntity base)
            || !base.canAccessData() || !(base.getMetaTileEntity() instanceof MetaTileEntity mte)) return 0;
        try {
            long moved = depositObserved(mte::getEUVar, amount -> base.decreaseStoredEU(amount, false),
                amount -> base.setStoredEU(amount), amount -> WirelessNetworkManager.addEUToGlobalEnergyMap(owner, amount));
            if (moved > 0) tile.markDirty();
            return moved;
        } catch (RuntimeException failure) {
            // An indeterminate credit cannot be blindly refunded: it may already have reached the global grid.
            MyMod.LOG.error("[AE2QoL] Wireless EU deposit failed or could not verify rollback; owner={}", owner, failure);
            return 0;
        }
    }

    /** Package-private, deterministic transfer contract shared by both dynamo types. */
    static long depositObserved(LongSupplier readEU, LongPredicate debitEU, LongConsumer restoreEU, LongPredicate credit) {
        long before = readEU.getAsLong();
        if (before <= 0) return 0;
        debitEU.test(before);
        long after = readEU.getAsLong();
        if (after < 0 || after > before) throw new IllegalStateException("Invalid local EU balance after debit");
        long removed = before - after;
        if (removed == 0) return 0;
        if (!credit.test(removed)) {
            restoreEU.accept(before);
            if (readEU.getAsLong() != before) throw new IllegalStateException("Wireless EU rollback failed");
            return 0;
        }
        return removed;
    }
}
