package com.wztwzt.ae2_qof.util;

import java.util.function.UnaryOperator;

import net.minecraft.inventory.IInventory;
import net.minecraft.inventory.Slot;
import net.minecraft.item.ItemStack;

import com.wztwzt.ae2_qof.MyMod;

/** Move exactly one real pattern; check actual slot state after every write. */
public final class PatternSlotTransfer {

    private PatternSlotTransfer() {}

    public enum Result { MOVED, UNCHANGED, UNCERTAIN }

    public interface Endpoint {
        ItemStack get();
        void set(ItemStack stack);
    }

    public static Endpoint slot(Slot slot) {
        return new Endpoint() {
            @Override public ItemStack get() { return slot.getStack(); }
            @Override public void set(ItemStack stack) { slot.putStack(stack); }
        };
    }

    public static Endpoint inventory(IInventory inventory, int index) {
        return new Endpoint() {
            @Override public ItemStack get() { return inventory.getStackInSlot(index); }
            @Override public void set(ItemStack stack) {
                inventory.setInventorySlotContents(index, stack);
                inventory.markDirty();
            }
        };
    }

    private static ItemStack copy(ItemStack stack) {
        return stack == null || stack.stackSize <= 0 ? null : stack.copy();
    }

    private static boolean same(ItemStack a, ItemStack b) {
        if (a == null || a.stackSize <= 0) return b == null || b.stackSize <= 0;
        return b != null && a.stackSize == b.stackSize && ItemIdentity.same(a,b);
    }

    private static void attempt(Endpoint target, ItemStack value) {
        try {
            target.set(copy(value));
        } catch (RuntimeException e) {
            // Some inventory callbacks throw after changing the slot. The read-back, not the exception, is authoritative.
            MyMod.LOG.warn("[AE2QoL] Pattern slot write threw; checking actual state", e);
        }
    }

    public static Result moveOne(Endpoint source, Endpoint destination) {
        return moveOne(source, destination, UnaryOperator.identity());
    }

    /** Transformation is used for recall metadata cleanup or duplicate-pattern -> blank conversion. */
    public static Result moveOne(Endpoint source, Endpoint destination, UnaryOperator<ItemStack> transform) {
        return moveOne(source, destination, transform, false, 0);
    }

    private static Result moveOne(Endpoint source, Endpoint destination, UnaryOperator<ItemStack> transform,
        boolean merge, int limit) {
        ItemStack original = copy(source.get());
        ItemStack before = copy(destination.get());
        if (original == null || (!merge && before != null)) return Result.UNCHANGED;
        ItemStack one = original.copy();
        one.stackSize = 1;
        ItemStack moved = transform.apply(one);
        if (moved == null || moved.getItem() == null || moved.stackSize != 1) return Result.UNCHANGED;

        ItemStack after = moved.copy();
        if (merge) {
            int cap = Math.min(limit, moved.isStackable() ? moved.getMaxStackSize() : 1);
            if (cap <= 0) return Result.UNCHANGED;
            if (before != null) {
                if (!before.isStackable() || !moved.isStackable() || !ItemIdentity.same(before, moved)
                    || before.stackSize >= Math.min(cap, before.getMaxStackSize())) return Result.UNCHANGED;
                after.stackSize = before.stackSize + 1;
            }
        }
        ItemStack remaining = original.copy();
        remaining.stackSize--;
        if (remaining.stackSize == 0) remaining = null;
        attempt(source, remaining);
        if (!same(source.get(), remaining)) {
            return same(source.get(), original) ? Result.UNCHANGED : uncertain("source changed unexpectedly");
        }

        // A callback that filled the destination may already have moved the pattern. Do not duplicate it.
        if (!same(destination.get(), before)) return uncertain("destination changed during source write");
        attempt(destination, after);
        ItemStack observed = destination.get();
        if (same(observed, after)) {
            return same(source.get(), remaining) ? Result.MOVED : uncertain("source changed during destination write");
        }
        if (same(observed, before)) return restore(source, remaining, original);
        // Unknown/converted destination: do not blindly duplicate the source pattern.
        return uncertain("destination changed unexpectedly");
    }

    private static Result moveToInventory(Endpoint source, ItemStack type, ItemStack[] slots, int limit) {
        if (type == null || type.getItem() == null || slots == null) return Result.UNCHANGED;
        int cap = Math.min(limit, type.isStackable() ? type.getMaxStackSize() : 1);
        if (cap <= 0) return Result.UNCHANGED;
        int empty = -1;
        int selected = -1;
        for (int i = 0; i < slots.length; i++) {
            ItemStack current = slots[i];
            if (current == null || current.stackSize <= 0) {
                if (empty < 0) empty = i;
            } else if (type.isStackable() && current.isStackable() && ItemIdentity.same(current, type)
                && current.stackSize < Math.min(cap, current.getMaxStackSize())) {
                selected = i;
                break;
            }
        }
        final int index = selected >= 0 ? selected : empty;
        if (index < 0) return Result.UNCHANGED;
        return moveOne(source, new Endpoint() {
            @Override public ItemStack get() { return slots[index]; }
            @Override public void set(ItemStack stack) { slots[index] = stack; }
        }, ignored -> {
            ItemStack one = type.copy();
            one.stackSize = 1;
            return one;
        }, true, limit);
    }

    /** Successful encode only; keep items that cannot fit in their original terminal slots. */
    public static int moveEncodedToInventory(boolean encoded, boolean includeBlanks, Endpoint output, Endpoint input,
        java.util.function.Predicate<ItemStack> isEncoded, java.util.function.Predicate<ItemStack> isBlank,
        ItemStack[] slots, int limit) {
        if (!encoded) return 0;
        ItemStack type = copy(output.get());
        if (type == null || !isEncoded.test(type)) return 0;
        int moved = 0;
        while (copy(output.get()) != null) {
            if (!ItemIdentity.same(output.get(), type)) return moved;
            if (moveToInventory(output, type, slots, limit) != Result.MOVED) return moved;
            moved++;
        }
        if (includeBlanks) {
            ItemStack blank;
            while ((blank = copy(input.get())) != null && isBlank.test(blank)) {
                if (moveToInventory(input, type, slots, limit) != Result.MOVED) break;
                moved++;
            }
        }
        return moved;
    }

    private static Result restore(Endpoint source, ItemStack expected, ItemStack original) {
        if (!same(source.get(), expected)) return uncertain("source changed during rollback");
        attempt(source, original);
        return same(source.get(), original) ? Result.UNCHANGED : uncertain("source rollback rejected");
    }

    private static Result uncertain(String detail) {
        MyMod.LOG.error("[AE2QoL] Pattern transfer indeterminate: {}; no automatic retry", detail);
        return Result.UNCERTAIN;
    }
}
