import java.io.InputStream;
import java.lang.reflect.Proxy;
import java.nio.charset.StandardCharsets;
import net.minecraft.inventory.InventoryCrafting;
import appeng.api.networking.crafting.ICraftingMedium;
import appeng.api.networking.crafting.ICraftingPatternDetails;
import appeng.api.networking.energy.IEnergyGrid;
import appeng.me.cache.CraftingGridCache;
import com.llamalad7.mixinextras.injector.wrapoperation.Operation;
import com.wztwzt.ae2_qof.compat.ProgrammableHatchesBatchBridge;
import com.wztwzt.ae2_qof.compat.TenkeiTechNativeBatchBridge;
import com.wztwzt.ae2_qof.util.SmartBatchMath;

public class SmartBatchRegression {
    private static int checks;
    private static void eq(Object expected, Object result, String name) {
        if (!expected.equals(result)) throw new AssertionError(name + " expected=" + expected + " actual=" + result);
        checks++;
        System.out.println("PASS " + name + " = " + result);
    }
    private static void fails(Runnable action, String name) {
        try {
            action.run();
            throw new AssertionError(name + " did not fail");
        } catch (IllegalArgumentException | IllegalStateException | ArithmeticException expected) {
            checks++;
            System.out.println("PASS " + name + " rejected");
        }
    }

    private static final class Medium implements ICraftingMedium {
        int pushes;
        boolean accepts = true;
        public boolean pushPattern(ICraftingPatternDetails details, InventoryCrafting table) {
            pushes++;
            return accepts;
        }
        public boolean isBusy() { return false; }
    }

    private static final class LegacyCpu {
        long tenkeitech$batchFactor = 1;
        private void tenkeitech$clearBatch() { tenkeitech$batchFactor = 1; }
        private boolean tenkeitech$pushPatternBatch(ICraftingMedium medium, ICraftingPatternDetails details,
            InventoryCrafting table, IEnergyGrid energy, CraftingGridCache cache) {
            if (!medium.pushPattern(details, table)) return false;
            tenkeitech$batchFactor = 23L;
            return true;
        }
    }

    private static class ModernCpu {
        long tenkeitech$batchFactor = 1;
        int invokes;
        boolean failAfterPush;
        private void tenkeitech$clearBatch() { tenkeitech$batchFactor = 1; }
        private boolean tenkeitech$pushPatternBatch(ICraftingMedium medium, ICraftingPatternDetails details,
            InventoryCrafting table, Operation<Boolean> original, IEnergyGrid energy, CraftingGridCache cache) {
            invokes++;
            if (!original.call(medium, details, table)) return false;
            if (failAfterPush) throw new IllegalStateException("unknown result after push");
            tenkeitech$batchFactor = 2147483655L;
            return true;
        }
    }

    private static class ChildCpu extends ModernCpu {}

    private static final class MissingFactorCpu {
        int invokes;
        private void tenkeitech$clearBatch() {}
        private boolean tenkeitech$pushPatternBatch(ICraftingMedium medium, ICraftingPatternDetails details,
            InventoryCrafting table, Operation<Boolean> original, IEnergyGrid energy, CraftingGridCache cache) {
            invokes++;
            return true;
        }
    }

    public static void main(String[] args) throws Exception {
        if (args.length > 0) {
            checkPhMedium();
            System.out.println("PH CHECKS PASSED: " + checks);
            return;
        }
        String mixin = "/com/wztwzt/ae2_qof/mixin/ae/MixinCraftingCPUCluster.class";
        try (InputStream classFile = SmartBatchRegression.class.getResourceAsStream(mixin)) {
            if (classFile == null) throw new AssertionError("Missing crafting CPU mixin");
            String bytecode = new String(classFile.readAllBytes(), StandardCharsets.ISO_8859_1);
            eq(false, bytecode.contains("reobf/proghatches/gt/metatileentity/util/IMultiplePatternPushable"),
                "the always-loaded crafting CPU does not directly link the optional PH interface");
        }
        eq(false, ProgrammableHatchesBatchBridge.supports(new Medium()), "GT medium on a server without PH");
        eq(4096, SmartBatchMath.limitRounds(Integer.MAX_VALUE, Long.MAX_VALUE, 4096), "configured push cap");
        eq(5, SmartBatchMath.limitRounds(99, 5, 4096), "remaining task cap");
        eq(1, SmartBatchMath.limitForAmount(4096, (long) Integer.MAX_VALUE + 1, Integer.MAX_VALUE),
            "large GT per-round input never zero rounds");
        eq(1, SmartBatchMath.limitForAmount(4096, Long.MAX_VALUE, Long.MAX_VALUE), "PH/output long cap");
        eq(2, SmartBatchMath.limitForAmount(4096, Long.MAX_VALUE / 2, Long.MAX_VALUE), "exact safe long cap");
        eq(Long.MAX_VALUE - 1, SmartBatchMath.scaledAmount(Long.MAX_VALUE / 2, 2), "exact scaling boundary");
        fails(() -> SmartBatchMath.scaledAmount(Long.MAX_VALUE, 2), "scaled overflow");
        eq(7, SmartBatchMath.acceptedRounds(new int[]{7}, 10), "PH partial accept");
        eq(0, SmartBatchMath.acceptedRounds(new int[]{0}, 10), "PH explicit refusal");
        fails(() -> SmartBatchMath.acceptedRounds(new int[]{11}, 10), "PH excess acceptance");
        fails(() -> SmartBatchMath.acceptedRounds(new int[]{-1}, 10), "PH negative acceptance");
        fails(() -> SmartBatchMath.acceptedRounds(null, 10), "PH unknown acceptance");
        eq(18L, SmartBatchMath.refundAmount(54, 6, 7), "PH partial refund");
        eq(54L, SmartBatchMath.refundAmount(54, 6, 0), "PH refusal refunds all extra");
        eq(54L, SmartBatchMath.refundAmount(54, 6, 1), "PH one-round acceptance refunds all extra");
        fails(() -> SmartBatchMath.refundAmount(10, 6, 3), "PH cannot refund negative material");
        eq(Integer.MAX_VALUE, SmartBatchMath.executedCount(100, Long.MAX_VALUE), "diagnostic int counter saturates");
        eq(0L, SmartBatchMath.nextTaskValue(7, -7), "last task completes exactly");
        fails(() -> SmartBatchMath.nextTaskValue(7, -8), "task overdraft");
        fails(() -> SmartBatchMath.nextTaskValue(Long.MAX_VALUE, 1), "task addition overflow");

        SmartBatchMath.validateNativeProgress(100, 94, 7);
        eq(true, true, "native batch progress contract");
        SmartBatchMath.validateNativeProgress(100, 100, 0);
        eq(true, true, "native refusal leaves task unchanged");
        fails(() -> SmartBatchMath.validateNativeProgress(100, 100, 7), "native accepted task mismatch");
        fails(() -> SmartBatchMath.validateNativeProgress(100, 99, 0), "native refused task mismatch");
        fails(() -> SmartBatchMath.validateNativeProgress(5, 1, 6), "native accepts beyond remaining");
        ICraftingPatternDetails details = (ICraftingPatternDetails) Proxy.newProxyInstance(
            ICraftingPatternDetails.class.getClassLoader(), new Class<?>[]{ICraftingPatternDetails.class},
            (obj, method, params) -> { throw new UnsupportedOperationException(method.getName()); });
        InventoryCrafting table = new InventoryCrafting(null, 1, 1);
        Medium medium = new Medium();
        LegacyCpu legacy = new LegacyCpu();
        eq(23L, TenkeiTechNativeBatchBridge.tryPushNativeBatch(legacy, medium, details, table, null, null),
            "legacy five-parameter bridge");
        eq(1L, legacy.tenkeitech$batchFactor, "legacy batch marker cleared");
        ModernCpu modern = new ChildCpu();
        eq(2147483655L, TenkeiTechNativeBatchBridge.tryPushNativeBatch(modern, medium, details, table, null, null),
            "modern six-parameter bridge preserves long rounds through superclass");
        eq(1L, modern.tenkeitech$batchFactor, "modern batch marker cleared");
        eq(2, medium.pushes, "both bridges perform exactly one direct push");
        medium.accepts = false;
        eq(0L, TenkeiTechNativeBatchBridge.tryPushNativeBatch(modern, medium, details, table, null, null),
            "explicit refusal remains refusal");
        eq(3, medium.pushes, "refusal not replayed");
        medium.accepts = true;
        modern.failAfterPush = true;
        fails(() -> TenkeiTechNativeBatchBridge.tryPushNativeBatch(modern, medium, details, table, null, null),
            "unknown post-push error is not an ordinary refusal");
        eq(4, medium.pushes, "unknown error not replayed");
        MissingFactorCpu missing = new MissingFactorCpu();
        eq(TenkeiTechNativeBatchBridge.UNAVAILABLE,
            TenkeiTechNativeBatchBridge.tryPushNativeBatch(missing, medium, details, table, null, null),
            "unverified factor safely unavailable before pushing");
        eq(0, missing.invokes, "missing factor never invokes native push");
        System.out.println("ALL CHECKS PASSED: " + checks);
    }

    private static void checkPhMedium() throws ClassNotFoundException {
        Class<?> optionalType = Class.forName("reobf.proghatches.gt.metatileentity.util.IMultiplePatternPushable");
        InventoryCrafting table = new InventoryCrafting(null, 1, 1);
        int[] pushes = {0};
        ICraftingMedium ph = (ICraftingMedium) Proxy.newProxyInstance(ICraftingMedium.class.getClassLoader(),
            new Class<?>[]{ICraftingMedium.class, optionalType}, (obj, method, params) -> {
                eq("pushPatternMulti", method.getName(), "PH bridge calls the multiple-push contract");
                eq(table, params[1], "PH bridge preserves the single-round buffer");
                eq(7, params[2], "PH bridge forwards the proposed rounds");
                pushes[0]++;
                return new int[]{3};
            });
        eq(false, ProgrammableHatchesBatchBridge.supports(new Medium()), "ordinary GT medium with PH installed");
        eq(true, ProgrammableHatchesBatchBridge.supports(ph), "PH medium recognized by its optional interface");
        eq(3, ProgrammableHatchesBatchBridge.pushPatternMulti(ph, null, table, 7)[0], "PH partial acceptance returned");
        eq(1, pushes[0], "PH bridge pushes once");
    }
}
