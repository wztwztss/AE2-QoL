package com.wztwzt.ae2_qof.hatch.adaptive;

import java.math.BigInteger;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Set;
import java.util.UUID;

public class AdaptiveNetwork {

    private final UUID owner;
    private final int frequency;
    private AdaptiveNetTerminal terminal;
    private final Set<AdaptiveHatchHelper> helpers = new LinkedHashSet<>();
    private int voltageTier = 0;
    private boolean autoReconnect = true;

    private final int[] hatchTiers = new int[HatchType.COUNT];
    private final int[] hatchAmps = new int[HatchType.COUNT];
    private final boolean[] tierConfigured = new boolean[HatchType.COUNT];
    private final boolean[] ampConfigured = new boolean[HatchType.COUNT];
    private boolean statsRestored;
    private GridEnergyStats stats = new GridEnergyStats();
    private boolean hatchListDirty = true;
    private int saveCounter = 0;
    private final Set<UUID> activeViewers = new HashSet<>();

    public AdaptiveNetwork(UUID owner, int frequency) {
        this.owner = owner;
        this.frequency = frequency;
        for (HatchType type : HatchType.values()) {
            hatchAmps[type.slotIndex] = type.defaultAmps;
        }
    }

    public UUID getOwner() {
        return owner;
    }

    public int getFrequency() {
        return frequency;
    }

    public AdaptiveNetTerminal getTerminal() {
        return terminal;
    }

    public void setTerminal(AdaptiveNetTerminal terminal) {
        this.terminal = terminal;
        if (terminal != null) {
            this.voltageTier = terminal.getTargetVoltageTier();
            this.autoReconnect = terminal.isAutoReconnect();
        }
    }

    public int getVoltageTier() {
        return voltageTier;
    }

    public void setVoltageTier(int voltageTier) {
        this.voltageTier = Math.max(0, Math.min(voltageTier, 15));
        updateAllHelpers();
        markHatchListDirty();
    }

    public boolean isAutoReconnect() {
        return autoReconnect;
    }

    public void setAutoReconnect(boolean autoReconnect) {
        this.autoReconnect = autoReconnect;
    }

    public int[] getHatchTiers() {
        return hatchTiers;
    }

    public int[] getHatchAmps() {
        return hatchAmps;
    }

    public void setHatchTier(HatchType type, int tier) {
        hatchTiers[type.slotIndex] = Math.max(0, Math.min(tier, 15));
        tierConfigured[type.slotIndex] = true;
        markHatchListDirty();
    }

    public void setHatchAmps(HatchType type, int amps) {
        hatchAmps[type.slotIndex] = Math.max(1, amps);
        ampConfigured[type.slotIndex] = true;
        markHatchListDirty();
    }

    public int getHatchCount(HatchType type) {
        int count = 0;
        for (AdaptiveHatchHelper h : helpers) {
            Integer hType = detectHelperType(h);
            if (hType != null && hType == type.slotIndex) count++;
        }
        return count;
    }

    public int getTotalHatchCount() {
        return helpers.size();
    }

    public void addHelper(AdaptiveHatchHelper helper) {
        helpers.add(helper);
        HatchType ht = helper.getHatchType();
        if (ht != null) {
            // 4.3.0-fix4（窗口①）：网络档位表为空（重启后尚未被终端回填）而仓自身存档里有档 ⇒
            // 以仓的存档档位**回填网络**，而不是拿空表把仓打到 ULV。
            // 这堵住"机器+仓所在区块已加载、放终端的区块没加载"时双仓升压整体失效的窗口；
            // 终端随后加载时会 applySettings 推送自己的持久化配置，重新成为权威值。
            // 档位一致的例外：玩家若真把网络档配成 0(ULV)，仓存档也会同步成 0，不会触发回填。
            if (!tierConfigured[ht.slotIndex] && hatchTiers[ht.slotIndex] == 0 && helper.getCurrentVoltageTier() > 0) {
                hatchTiers[ht.slotIndex] = helper.getCurrentVoltageTier();
                markHatchListDirty();
            }
            if (!ampConfigured[ht.slotIndex] && helper.hasSavedAmps()) {
                hatchAmps[ht.slotIndex] = helper.getCurrentAmps();
                ampConfigured[ht.slotIndex] = true;
            }
            helper.setVoltageTier(hatchTiers[ht.slotIndex]);
            helper.setAmps(hatchAmps[ht.slotIndex]);
        }
        hatchListDirty = true;
    }

    public void removeHelper(AdaptiveHatchHelper helper) {
        helpers.remove(helper);
        hatchListDirty = true;
    }

    public List<AdaptiveHatchHelper> getAllHelpers() {
        return new ArrayList<>(helpers);
    }

    public boolean isHatchListDirty() {
        return hatchListDirty;
    }

    public void clearHatchListDirty() {
        hatchListDirty = false;
    }

    public void markHatchListDirty() {
        hatchListDirty = true;
    }

    public void addViewer(UUID playerUUID) {
        if (playerUUID != null) {
            activeViewers.add(playerUUID);
            hatchListDirty = true;
        }
    }

    public void removeViewer(UUID playerUUID) {
        if (playerUUID != null) activeViewers.remove(playerUUID);
    }

    public Set<UUID> getActiveViewers() {
        return activeViewers;
    }

    public boolean isEmpty() {
        return terminal == null && helpers.isEmpty();
    }

    public void updateAllHelpers() {
        // 3.33.0-fix3：先把本网络的精确电网余额算一次，推给全部 helper（WAILA/显示用）。
        // 旧实现只有 AdaptiveNetHatch/AdaptiveNetLaserHatch 在自己的 onPreTick 里写 lastGridEU，
        // Dynamo/LaserTarget 的 WAILA"Grid"行长期显示 0 或陈旧值；且所有仓在余额 >9.22E 时
        // 只能显示钳制值。这里统一在此处刷新（long 快照 + BigInteger 精确值双份）。
        BigInteger gridEUBigInteger = owner == null ? BigInteger.ZERO : AdaptiveHatchHelper.getGridEUBigInteger(owner);
        long gridEULong = gridEUBigInteger.min(BigInteger.valueOf(Long.MAX_VALUE))
            .longValue();
        for (AdaptiveHatchHelper helper : helpers) {
            if (helper.isBound()) {
                HatchType ht = helper.getHatchType();
                if (ht != null) {
                    helper.setVoltageTier(hatchTiers[ht.slotIndex]);
                    helper.setAmps(hatchAmps[ht.slotIndex]);
                }
                helper.setLastGridEU(gridEULong);
                helper.setLastGridEUBigInteger(gridEUBigInteger);
            }
        }
    }

    public GridEnergyStats getStats() {
        return stats;
    }

    public void replaceStats(GridEnergyStats newStats) {
        this.stats = newStats;
    }

    /** Restore before any save, independent of whether the terminal or a hatch loads first. */
    void restoreStatsOnce(GridEnergyWorldData data) {
        if (statsRestored || data == null) return;
        GridEnergyStats saved = data.getStats(AdaptiveNetworkManager.makeKey(owner, frequency));
        if (saved != null) {
            net.minecraft.nbt.NBTTagCompound snapshot = new net.minecraft.nbt.NBTTagCompound();
            saved.saveNBT(snapshot);
            GridEnergyStats restored = new GridEnergyStats();
            restored.loadNBT(snapshot);
            replaceStats(restored);
        }
        statsRestored = true;
    }

    /**
     * 3.35.0-fix23（用户实测：监控页超 9.2E 截断）：统计在 BigInteger 域推进——
     * 数据源直接使用 {@code AdaptiveHatchHelper.getGridEUBigInteger(owner)} 的精确电网余额，
     * 不再经过 {@code getGridEULong} 的 9.22E 钳制（钳制值会让变化/预测行在超限电网下全程失真）。
     */
    public void tickStats(BigInteger currentEU) {
        stats.tick(currentEU);
        saveCounter++;
        if (saveCounter >= 6000) {
            saveCounter = 0;
            AdaptiveNetworkManager.saveStatsForKey(owner, frequency);
        }
    }

    public void destroy() {
        // 只清理网络自身的引用，不修改仓室的绑定状态。
        // 之前调用 helper.unbind() 会把 networkOwner 设为 null，导致退出存档时
        // NBT 保存丢失绑定信息，重进后显示"未绑定"。
        helpers.clear();
        terminal = null;
    }

    private Integer detectHelperType(AdaptiveHatchHelper helper) {
        HatchType type = helper.getHatchType();
        if (type != null) return type.slotIndex;
        return null;
    }
}
