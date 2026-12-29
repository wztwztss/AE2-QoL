package com.wztwzt.ae2_qof.wireless;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import net.minecraft.world.World;

import com.wztwzt.ae2_qof.wireless.link.WirelessBlockLinkData;
import com.wztwzt.ae2_qof.wireless.link.WirelessBlockLinkManager;

/**
 * Global wireless channel registry with persistence via WirelessWorldData.
 * In-memory map holds sender TileEntity references for quick lookup.
 * Channel names are persisted to WorldSavedData on disk.
 */
public class WirelessData {

    private static final WirelessData INSTANCE = new WirelessData();

    private final Map<String, TileWirelessTransceiver> senderMap = new HashMap<String, TileWirelessTransceiver>();

    private WirelessData() {}

    public static WirelessData instance() {
        return INSTANCE;
    }

    public void register(String freq, TileWirelessTransceiver te) {
        tryRegister(freq, te);
    }

    /** 与现有改频鉴权一致：不允许直接覆盖属于其他玩家的活跃发信器。 */
    public boolean tryRegister(String freq, TileWirelessTransceiver te) {
        if (freq == null || freq.isEmpty() || te == null) return false;
        TileWirelessTransceiver current = senderMap.get(freq);
        if (current != null && current != te && current.isMode() && !current.isInvalid() && current.getGridNode(null) != null
            && (current.getOwnerUUID() == null || !current.getOwnerUUID().equals(te.getOwnerUUID()))) {
            return false;
        }
        senderMap.put(freq, te);
        World world = te.getWorldObj();
        if (world != null && !world.isRemote) WirelessWorldData.get(world).addChannel(freq);
        return true;
    }

    /** 生命周期注销只影响确实属于该 Tile 的登记，不删除持久化频道或链接。 */
    public boolean unregisterSender(String freq, TileWirelessTransceiver sender) {
        return freq != null && sender != null && senderMap.remove(freq, sender);
    }

    /** 实际拆除或安全断开时，旧/重复发信器不能删除当前登记的其他发信器。 */
    public boolean removeChannelForSender(String freq, TileWirelessTransceiver sender, World world) {
        if (freq == null || senderMap.get(freq) != sender || sender == null) return false;
        unregister(freq, world);
        return true;
    }

    public void unregister(String freq) {
        if (freq == null || freq.isEmpty()) return;
        senderMap.remove(freq);
    }

    /**
     * Unregister from a specific world's persistence.
     */
    public void unregister(String freq, World world) {
        if (freq == null || freq.isEmpty()) return;
        senderMap.remove(freq);
        if (world != null && !world.isRemote) {
            WirelessWorldData data = WirelessWorldData.get(world);
            data.removeChannel(freq);
            data.removeBlockLinksForFrequency(freq);
        }
        WirelessBlockLinkManager.instance()
            .unregister(freq);
    }

    public TileWirelessTransceiver getSender(String freq) {
        return senderMap.get(freq);
    }

    public List<String> getAllFrequencies() {
        World overworld = net.minecraftforge.common.DimensionManager.getWorld(0);
        if (overworld != null) {
            return WirelessWorldData.get(overworld)
                .getActiveChannels();
        }
        return new ArrayList<String>(senderMap.keySet());
    }

    /**
     * Register a global channel name without assigning to a sender.
     */
    public void addGlobalChannel(String freq) {
        if (freq == null || freq.isEmpty()) return;
        World overworld = net.minecraftforge.common.DimensionManager.getWorld(0);
        if (overworld != null) {
            WirelessWorldData.get(overworld)
                .addChannel(freq);
        }
    }

    /**
     * 3.35.0-fix13（审查 P2-6）：当前全局频道列表的**副本**——供 addChannel 前的上限校验，
     * 避免暴露 WirelessWorldData 的内部列表。主世界未装载时返回空列表。
     */
    public java.util.List<String> getGlobalChannels() {
        World overworld = net.minecraftforge.common.DimensionManager.getWorld(0);
        if (overworld == null) return new java.util.ArrayList<String>();
        return WirelessWorldData.get(overworld)
            .getActiveChannels();
    }

    public boolean isFrequencyTaken(String freq) {
        if (senderMap.containsKey(freq)) return true;
        World overworld = net.minecraftforge.common.DimensionManager.getWorld(0);
        if (overworld != null) {
            return WirelessWorldData.get(overworld)
                .hasChannel(freq);
        }
        return false;
    }

    /**
     * Restore registrations from WorldSavedData.
     */
    public void restoreFromWorldData(World world) {
        if (world == null || world.isRemote) return;
        WirelessWorldData wwd = WirelessWorldData.get(world);
        List<WirelessBlockLinkData> links = wwd.getBlockLinks();
        for (WirelessBlockLinkData link : links) {
            WirelessBlockLinkManager.instance()
                .register(link.frequency, link);
        }
    }

    public void clear() {
        senderMap.clear();
        WirelessBlockLinkManager.instance()
            .clear();
    }
}
