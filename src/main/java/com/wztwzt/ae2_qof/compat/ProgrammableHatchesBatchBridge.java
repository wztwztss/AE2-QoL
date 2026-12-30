package com.wztwzt.ae2_qof.compat;

import net.minecraft.inventory.InventoryCrafting;

import appeng.api.networking.crafting.ICraftingMedium;
import appeng.api.networking.crafting.ICraftingPatternDetails;
import reobf.proghatches.gt.metatileentity.util.IMultiplePatternPushable;

public final class ProgrammableHatchesBatchBridge {

    private static final Class<?> MULTI_PATTERN_MEDIUM = findMultiPatternMedium();

    private ProgrammableHatchesBatchBridge() {}

    private static Class<?> findMultiPatternMedium() {
        try {
            return Class.forName(
                "reobf.proghatches.gt.metatileentity.util.IMultiplePatternPushable",
                false,
                ProgrammableHatchesBatchBridge.class.getClassLoader());
        } catch (ClassNotFoundException absent) {
            return null;
        }
    }

    public static boolean supports(ICraftingMedium medium) {
        return MULTI_PATTERN_MEDIUM != null && MULTI_PATTERN_MEDIUM.isInstance(medium);
    }

    /** Call only for a medium accepted by {@link #supports(ICraftingMedium)}. */
    public static int[] pushPatternMulti(ICraftingMedium medium, ICraftingPatternDetails details,
        InventoryCrafting inventory, int rounds) {
        return PhCall.pushPatternMulti(medium, details, inventory, rounds);
    }

    // Keep typed references in a class that is needed only for a supported PH medium.
    private static final class PhCall {

        private static int[] pushPatternMulti(ICraftingMedium medium, ICraftingPatternDetails details,
            InventoryCrafting inventory, int rounds) {
            return ((IMultiplePatternPushable) medium).pushPatternMulti(details, inventory, rounds);
        }
    }
}
