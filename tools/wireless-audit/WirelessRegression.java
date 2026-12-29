package com.wztwzt.ae2_qof.wireless;

import java.lang.reflect.Field;
import java.lang.reflect.Proxy;
import java.util.Map;
import java.util.UUID;
import java.util.concurrent.atomic.AtomicInteger;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraftforge.common.util.ForgeDirection;
import appeng.api.networking.IGridNode;
import appeng.api.networking.IGridConnection;
import com.wztwzt.ae2_qof.wireless.link.WirelessBlockLinkData;
import com.wztwzt.ae2_qof.wireless.link.WirelessBlockLinkManager;

public final class WirelessRegression {
    private static int assertions;
    private static final UUID OWNER = UUID.randomUUID();
    private static void check(boolean value, String name) {
        if (!value) throw new AssertionError(name);
        assertions++;
    }
    private static WirelessBlockLinkData link(String frequency, int dimension, int x) {
        return new WirelessBlockLinkData(x, 64, -3, frequency, OWNER, dimension, 2);
    }
    private static WirelessWorldData reload(WirelessWorldData data) {
        NBTTagCompound nbt = new NBTTagCompound();
        data.writeToNBT(nbt);
        WirelessWorldData copy = new WirelessWorldData();
        copy.readFromNBT(nbt);
        return copy;
    }
    private static IGridConnection connection(AtomicInteger destroyed) {
        return (IGridConnection) Proxy.newProxyInstance(IGridConnection.class.getClassLoader(),
            new Class<?>[] { IGridConnection.class }, (p, m, a) -> {
                if (m.getName().equals("destroy")) { destroyed.incrementAndGet(); return null; }
                throw new UnsupportedOperationException(m.getName());
            });
    }
    private static final class Sender extends TileWirelessTransceiver {
        private final UUID owner;
        boolean mode = true;
        boolean paused;
        boolean alive = true;
        private final IGridNode fakeNode = (IGridNode) Proxy.newProxyInstance(IGridNode.class.getClassLoader(),
            new Class<?>[] { IGridNode.class }, (p,m,a) -> { throw new UnsupportedOperationException(m.getName()); });
        Sender(UUID owner) { this.owner = owner; }
        @Override public UUID getOwnerUUID() { return owner; }
        @Override public boolean isMode() { return mode; }
        @Override public boolean isPaused() { return paused; }
        @Override public IGridNode getGridNode(ForgeDirection direction) { return alive ? fakeNode : null; }
    }
    @SuppressWarnings("unchecked")
    public static void main(String[] args) throws Exception {
        WirelessData registry = WirelessData.instance();
        WirelessBlockLinkManager manager = WirelessBlockLinkManager.instance();
        registry.clear();
        try {
            WirelessWorldData data = new WirelessWorldData();
            data.addChannel("a"); data.addChannel("a:b");
            WirelessBlockLinkData first = link("a",0,10), second = link("a",0,11),
                crossDimension = link("a",7,10), other = link("a:b",0,12);
            for (WirelessBlockLinkData d : new WirelessBlockLinkData[] { first, second, crossDimension, other }) {
                data.addBlockLink(d);
                manager.register(d.frequency,d);
            }
            Field f = WirelessBlockLinkManager.class.getDeclaredField("activeConnections");
            f.setAccessible(true);
            Map<String,IGridConnection> active = (Map<String,IGridConnection>) f.get(manager);
            AtomicInteger removed = new AtomicInteger(), kept = new AtomicInteger(), prefixed = new AtomicInteger();
            active.put("a:" + first.getPositionKey(), connection(removed));
            active.put("a:" + second.getPositionKey(), connection(kept));
            active.put("a:b:" + other.getPositionKey(), connection(prefixed));
            WirelessBlockEventListener.removeBrokenBinding(data,0,10,64,-3);
            check(removed.get()==1, "broken tile disconnects exactly once");
            check(kept.get()==0 && prefixed.get()==0, "other live connections intact");
            check(manager.getLinks("a").size()==2, "same channel other positions retained");
            check(manager.getLinks("a").contains(crossDimension), "cross-dimension same coordinates retained");
            check(manager.getLinks("a:b").size()==1, "other channel intact");
            WirelessWorldData saved = reload(data);
            check(saved.getBlockLinks().size()==3, "NBT round-trip has only three surviving bindings");
            check(saved.hasChannel("a") && saved.hasChannel("a:b"), "breaking target does not remove channel");
            check(saved.getBlockLinks().stream().noneMatch(d -> first.getPositionKey().equals(d.getPositionKey())), "broken target not persisted");
            manager.unregister("a");
            check(kept.get()==1, "exact channel disconnects");
            check(prefixed.get()==0 && active.containsKey("a:b:"+other.getPositionKey()), "colon-prefixed channel not destroyed");
            check(manager.getLinks("a").isEmpty() && manager.getLinks("a:b").size()==1, "exact runtime channel removal");
            saved.removeChannel("a");
            saved.removeBlockLinksForFrequency("a");
            saved = reload(saved);
            check(!saved.hasChannel("a") && saved.hasChannel("a:b"), "explicit channel removal round-trip");
            check(saved.getBlockLinks().size()==1 && saved.getBlockLinks().get(0).frequency.equals("a:b"), "no ghost bindings after delete");
            registry.clear();

            Sender one = new Sender(OWNER), sameOwner = new Sender(OWNER), stranger = new Sender(UUID.randomUUID());
            check(!registry.tryRegister("",one), "blank rejected");
            check(registry.tryRegister("test",one), "first sender registers");
            check(!registry.tryRegister("test",stranger), "other-owner active sender protected");
            check(registry.getSender("test")==one, "other-owner rejection retains sender");
            check(registry.tryRegister("test",sameOwner), "same-owner handover allowed");
            check(!registry.unregisterSender("test",one), "stale sender unload cannot erase current sender");
            check(!registry.removeChannelForSender("test",one,null), "stale sender break cannot erase channel");
            check(registry.getSender("test")==sameOwner, "new sender retained");
            check(registry.unregisterSender("test",sameOwner), "active sender unload detaches");
            check(registry.getSender("test")==null, "no stale pointer");
            check(registry.tryRegister("test",one), "reload registers again");
            one.alive=false;
            check(registry.tryRegister("test",stranger), "inactive stale sender can be replaced");
            check(registry.getSender("test")==stranger, "inactive replacement stored");
            stranger.mode=false;
            check(registry.tryRegister("test",sameOwner), "demoted receiver no longer reserves sender slot");
            sameOwner.paused=true;
            WirelessBlockLinkData pausedLink=link("test",0,20);
            manager.register("test",pausedLink);
            AtomicInteger pauseDisconnects=new AtomicInteger();
            active.put("test:"+pausedLink.getPositionKey(), connection(pauseDisconnects));
            for(int i=0;i<25;i++) manager.processAll();
            check(pauseDisconnects.get()==1, "paused sender disconnects direct block link");
            check(manager.getLinks("test").size()==1, "pause retains binding");
            check(active.isEmpty(), "paused sender has no active direct connection");
            check(registry.removeChannelForSender("test",sameOwner,null), "active sender may remove channel");
            check(manager.getLinks("test").isEmpty(), "channel deletion clears runtime links");
            check(registry.getSender("test")==null,"channel deletion removes sender");
        } finally { registry.clear(); }
        System.out.println("Wireless regression: "+assertions+" assertions passed");
    }
}
