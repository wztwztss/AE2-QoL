package com.wztwzt.ae2_qof.compat;

import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.lang.reflect.Proxy;

import net.minecraft.inventory.InventoryCrafting;

import com.wztwzt.ae2_qof.MyMod;

import appeng.api.networking.crafting.ICraftingMedium;
import appeng.api.networking.crafting.ICraftingPatternDetails;
import appeng.api.networking.energy.IEnergyGrid;
import appeng.me.cache.CraftingGridCache;

/**
 * 反射桥接 TenkeiTech 的原生批量推送。旧版是五参数 Redirect，1.1.7 已改成六参数
 * WrapOperation。AE2-QoL 取消原 executeCrafting 时，无法获得原 Mixin 调用链，
 * 因而仅为该原生方法提供与当前自定义路径相同的 medium.pushPattern 直接调用。
 */
public final class TenkeiTechNativeBatchBridge {

    public static final long UNAVAILABLE = -1L;
    private static final String METHOD_NAME_SUFFIX = "$pushPatternBatch";
    private static final String FACTOR_FIELD_SUFFIX = "$batchFactor";
    private static final String CLEAR_METHOD_SUFFIX = "$clearBatch";
    private static final String OPERATION_CLASS = "com.llamalad7.mixinextras.injector.wrapoperation.Operation";

    private static boolean missingLogged;
    private static boolean successLogged;

    private static final class Binding {

        final Method push;
        final Field factor;
        final Method clear;
        final Object operation;

        Binding(Method push, Field factor, Method clear, Object operation) {
            this.push = push;
            this.factor = factor;
            this.clear = clear;
            this.operation = operation;
        }
    }

    private static final ClassValue<Binding> BINDINGS = new ClassValue<Binding>() {

        @Override
        protected Binding computeValue(Class<?> type) {
            return resolve(type);
        }
    };

    private TenkeiTechNativeBatchBridge() {}

    /**
     * 正数：实际执行轮数（long，不能默默截断）；0：明确拒绝；
     * UNAVAILABLE：在调用前发现缺少兼容签名，可安全降级至单轮。
     * 已尝试调用后抛异常时状态不确定，必须上抛给 CPU 暂停，不能当作拒绝自动退料或重试。
     */
    public static long tryPushNativeBatch(Object cluster, ICraftingMedium medium, ICraftingPatternDetails details,
        InventoryCrafting craftingTable, IEnergyGrid energyGrid, CraftingGridCache craftingGridCache) {
        Binding binding = cluster == null ? null : BINDINGS.get(cluster.getClass());
        if (binding == null) {
            if (!missingLogged) {
                missingLogged = true;
                MyMod.LOG.warn("[AE2QoL] TenkeiTech native batching unavailable: no verified push/factor/clear binding");
            }
            return UNAVAILABLE;
        }

        try {
            Object accepted = binding.operation == null
                ? binding.push.invoke(cluster, medium, details, craftingTable, energyGrid, craftingGridCache)
                : binding.push.invoke(cluster, medium, details, craftingTable, binding.operation, energyGrid,
                    craftingGridCache);
            if (!(accepted instanceof Boolean)) throw new IllegalStateException("Invalid native batch result");
            long factor = ((Boolean) accepted) ? binding.factor.getLong(cluster) : 0L;
            if (((Boolean) accepted) && factor < 1L) throw new IllegalStateException("Invalid native batch factor");

            // 本自定义循环自行记账，不会运行原方法的后续 scaleExpectedOutputs，必须清理批次标记。
            binding.clear.invoke(cluster);
            if (factor > 1L && !successLogged) {
                successLogged = true;
                MyMod.LOG.info("[AE2QoL] TenkeiTech native batch restored, factor={}", factor);
            }
            return factor;
        } catch (ReflectiveOperationException | RuntimeException e) {
            throw new IllegalStateException(
                "TenkeiTech batch invocation may have mutated inputs; do not automatically replay or refund", e);
        }
    }

    private static Binding resolve(Class<?> type) {
        // Mixin 私有方法可能声明在 CPU 的父类上；每个 CPU 运行时类型独立缓存。
        try {
            for (Class<?> owner = type; owner != null; owner = owner.getSuperclass()) {
                Method legacy = null;
                Method current = null;
                Method clear = null;
                Field factor = null;
                for (Method method : owner.getDeclaredMethods()) {
                    String name = method.getName();
                    if (name.endsWith(CLEAR_METHOD_SUFFIX) && method.getParameterCount() == 0
                        && method.getReturnType() == void.class) {
                        clear = method;
                    }
                    if (!name.endsWith(METHOD_NAME_SUFFIX) || method.getReturnType() != boolean.class) continue;
                    Class<?>[] params = method.getParameterTypes();
                    if (params.length < 5 || params[0] != ICraftingMedium.class
                        || params[1] != ICraftingPatternDetails.class || params[2] != InventoryCrafting.class) continue;
                    if (params.length == 5 && params[3] == IEnergyGrid.class && params[4] == CraftingGridCache.class) {
                        legacy = method;
                    } else if (params.length == 6 && OPERATION_CLASS.equals(params[3].getName())
                        && params[3].isInterface() && params[4] == IEnergyGrid.class
                        && params[5] == CraftingGridCache.class) {
                        current = method;
                    }
                }
                for (Field field : owner.getDeclaredFields()) {
                    if (field.getName().endsWith(FACTOR_FIELD_SUFFIX) && field.getType() == long.class) {
                        factor = field;
                        break;
                    }
                }
                Method push = current != null ? current : legacy;
                if (push == null || factor == null || clear == null) continue;
                push.setAccessible(true);
                factor.setAccessible(true);
                clear.setAccessible(true);
                Object operation = current == null ? null : createOperation(current.getParameterTypes()[3]);
                return new Binding(push, factor, clear, operation);
            }
        } catch (ReflectiveOperationException | RuntimeException | LinkageError e) {
            // 仅在真正尝试推送之前允许回退。
            MyMod.LOG.warn("[AE2QoL] Could not resolve TenkeiTech native batch binding", e);
        }
        return null;
    }

    private static Object createOperation(Class<?> operationType) throws ReflectiveOperationException {
        operationType.getMethod("call", Object[].class);
        return Proxy.newProxyInstance(operationType.getClassLoader(), new Class<?>[] { operationType },
            (proxy, method, args) -> {
                if ("call".equals(method.getName()) && args != null && args.length == 1
                    && args[0] instanceof Object[] callArgs && callArgs.length == 3
                    && callArgs[0] instanceof ICraftingMedium medium
                    && callArgs[1] instanceof ICraftingPatternDetails details
                    && callArgs[2] instanceof InventoryCrafting table) {
                    return medium.pushPattern(details, table);
                }
                if ("toString".equals(method.getName())) return "AE2QoL native push operation";
                if ("hashCode".equals(method.getName())) return System.identityHashCode(proxy);
                if ("equals".equals(method.getName())) return args != null && args.length == 1 && proxy == args[0];
                throw new IllegalArgumentException("Unexpected TenkeiTech original-operation arguments");
            });
    }
}
