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
        ItemStack original = copy(source.get());
        if (original == null || copy(destination.get()) != null) return Result.UNCHANGED;
        ItemStack one = original.copy();
        one.stackSize = 1;
        ItemStack moved = transform.apply(one);
        if (moved == null || moved.getItem() == null || moved.stackSize != 1) return Result.UNCHANGED;

        ItemStack remaining = original.copy();
        remaining.stackSize--;
        if (remaining.stackSize == 0) remaining = null;
        attempt(source, remaining);
        if (!same(source.get(), remaining)) {
            return same(source.get(), original) ? Result.UNCHANGED : uncertain("source changed unexpectedly");
        }

        // A callback that filled the destination may already have moved the pattern. Do not duplicate it.
        if (copy(destination.get()) != null) return uncertain("destination changed during source write");
        attempt(destination, moved);
        ItemStack observed = destination.get();
        if (same(observed, moved)) {
            return same(source.get(), remaining) ? Result.MOVED : uncertain("source changed during destination write");
        }
        if (copy(observed) == null) return restore(source, remaining, original);
        // Unknown/converted destination: do not blindly duplicate the source pattern.
        return uncertain("destination changed unexpectedly");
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
