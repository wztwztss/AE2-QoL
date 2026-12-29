package com.wztwzt.ae2_qof.util;

/** 精确的批量推送算术：所有可预见的截断必须发生在实际扣料前。 */
public final class SmartBatchMath {

    private SmartBatchMath() {}

    public static int limitRounds(int capacity, long remaining, int pushCap) {
        return (int) Math.max(1L, Math.min(Math.min((long) capacity, remaining), Math.max(1, pushCap)));
    }

    /** 单轮可能超过某介质的批量限制；此时保留原版单轮路径，不得返回 0 轮。 */
    public static int limitForAmount(int rounds, long perRound, long limit) {
        if (rounds < 1 || limit < 1 || perRound < 0) throw new IllegalArgumentException("Invalid batch amount");
        return perRound == 0 ? rounds : (int) Math.max(1L, Math.min((long) rounds, limit / perRound));
    }

    public static long scaledAmount(long perRound, long rounds) {
        if (perRound < 0 || rounds < 0) throw new IllegalArgumentException("Negative batch amount");
        return Math.multiplyExact(perRound, rounds);
    }

    /** PH 约定返回 int[]{实际接收轮数}；超出已预留轮数不是可安全归还的拒绝结果。 */
    public static int acceptedRounds(int[] result, int offered) {
        if (offered < 1 || result == null || result.length == 0 || result[0] < 0 || result[0] > offered) {
            throw new IllegalStateException("Invalid PH batch acceptance: offered=" + offered
                + ", received=" + java.util.Arrays.toString(result));
        }
        return result[0];
    }

    public static long refundAmount(long reserved, long perRound, int accepted) {
        if (reserved < 0 || perRound <= 0 || accepted < 0) throw new IllegalArgumentException("Invalid batch refund");
        long used = scaledAmount(perRound, Math.max(0L, (long) accepted - 1L));
        if (used > reserved) throw new IllegalStateException("PH batch consumed more than reserved");
        return reserved - used;
    }

    /** AE2 的更新回调只接受 int；状态展示饱和，但不截断真实任务或产物数量。 */
    public static int executedCount(int previous, long added) {
        if (previous < 0 || added < 0) throw new IllegalArgumentException("Invalid executed count");
        return added > Integer.MAX_VALUE - previous ? Integer.MAX_VALUE : previous + (int) added;
    }

    /** TenkeiTech 原生批量已扣除额外轮数；不接受与实际任务变化不一致的结果。 */
    public static void validateNativeProgress(long before, long after, long accepted) {
        if (before < 1 || accepted < 0 || accepted > before
            || after != before - Math.max(0L, accepted - 1L)) {
            throw new IllegalStateException("Native batch task accounting mismatch: before=" + before + ", after="
                + after + ", accepted=" + accepted);
        }
    }

    public static long nextTaskValue(long current, long delta) {
        long next = Math.addExact(current, delta);
        if (next < 0) throw new IllegalStateException("Task decrement exceeds outstanding rounds");
        return next;
    }
}
