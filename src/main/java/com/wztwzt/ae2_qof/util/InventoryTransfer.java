package com.wztwzt.ae2_qof.util;

import net.minecraft.item.ItemStack;

/** Exact capacity and insertion for the real main inventory, without creative overflow deletion. */
public final class InventoryTransfer {
    private InventoryTransfer() {}

    public static long capacity(ItemStack[] slots, ItemStack type, int inventoryLimit) {
        if (slots == null || type == null || type.getItem() == null) return 0;
        int limit = Math.min(inventoryLimit, type.isStackable() ? type.getMaxStackSize() : 1);
        if (limit <= 0) return 0;
        long room = 0;
        for (ItemStack existing : slots) {
            if (existing == null || existing.stackSize <= 0) room += limit;
            else if (existing.isStackable() && type.isStackable() && ItemIdentity.same(existing, type)) {
                room += Math.max(0, Math.min(limit, existing.getMaxStackSize()) - existing.stackSize);
            }
        }
        return room;
    }

    /** Returns the amount actually placed; never changes the supplied prototype. */
    public static long insert(ItemStack[] slots, ItemStack type, long amount, int inventoryLimit) {
        if (slots == null || type == null || type.getItem() == null || amount <= 0) return 0;
        int limit = Math.min(inventoryLimit, type.isStackable() ? type.getMaxStackSize() : 1);
        if (limit <= 0) return 0;
        long remaining = amount;
        if (type.isStackable()) {
            for (ItemStack existing : slots) {
                if (remaining <= 0) break;
                if (existing == null || existing.stackSize <= 0 || !existing.isStackable()
                    || !ItemIdentity.same(existing, type)) continue;
                int add = (int) Math.min(remaining,
                    (long) Math.max(0, Math.min(limit, existing.getMaxStackSize()) - existing.stackSize));
                existing.stackSize += add;
                if (add > 0) existing.animationsToGo = 5;
                remaining -= add;
            }
        }
        for (int i = 0; i < slots.length && remaining > 0; i++) {
            if (slots[i] != null && slots[i].stackSize > 0) continue;
            int add = (int) Math.min(remaining, (long) limit);
            ItemStack copy = type.copy();
            copy.stackSize = add;
            copy.animationsToGo = 5;
            slots[i] = copy;
            remaining -= add;
        }
        return amount - remaining;
    }
}
