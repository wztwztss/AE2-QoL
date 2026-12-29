package com.wztwzt.ae2_qof.wireless;

import java.lang.reflect.Field;
import java.lang.reflect.Proxy;
import java.util.Map;
import java.util.ArrayList;
import java.util.List;
import java.util.UUID;
import java.util.concurrent.atomic.AtomicInteger;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraftforge.common.util.ForgeDirection;
import appeng.api.networking.IGridNode;
import appeng.api.networking.IGridConnection;
import appeng.api.util.IReadOnlyCollection;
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

    // The actual GTNH AE2 interfaces, with an in-memory graph double. No Minecraft world required.
    private static final class Endpoint extends TileWirelessTransceiver {
        private final List<IGridConnection> graph = new ArrayList<>();
        private final IGridNode node = (IGridNode) Proxy.newProxyInstance(IGridNode.class.getClassLoader(),
            new Class<?>[] { IGridNode.class }, (p,m,a) -> {
                switch (m.getName()) {
                    case "getMachine": return this;
                    case "getConnections": return (IReadOnlyCollection<IGridConnection>) Proxy.newProxyInstance(
                        IReadOnlyCollection.class.getClassLoader(), new Class<?>[]{IReadOnlyCollection.class},
                        (q,n,b) -> {
                            switch (n.getName()) {
                                case "iterator": return new ArrayList<>(graph).iterator();
                                case "contains": return graph.stream().anyMatch(edge -> edge == b[0]);
                                case "size": return graph.size();
                                case "isEmpty": return graph.isEmpty();
                                default: throw new UnsupportedOperationException(n.getName());
                            }
                        });
                    default: throw new UnsupportedOperationException(m.getName());
                }
            });
        Endpoint(boolean sender, String frequency) {
            setOwnerUUID(OWNER);
            setMode(sender);
            setFrequency(frequency);
        }
        @Override public IGridNode getGridNode(ForgeDirection direction) { return node; }
        @Override public void markDirty() {}
    }
    private static final class Edge {
        final Endpoint a,b;
        int destroys;
        boolean fail;
        final IGridConnection conn;
        Edge(Endpoint a, Endpoint b, boolean wireless) {
            this.a=a;this.b=b;
            conn=(IGridConnection)Proxy.newProxyInstance(IGridConnection.class.getClassLoader(),
                new Class<?>[]{IGridConnection.class},(p,m,args)-> {
                    switch(m.getName()) {
                        case "getOtherSide": return args[0]==a.node ? b.node : a.node;
                        case "destroy": destroys++; if(fail)throw new IllegalStateException("injected"); unlink(); return null;
                        case "hasDirection": return !wireless;
                        case "equals": return p==args[0];
                        case "hashCode": return System.identityHashCode(p);
                        default: throw new UnsupportedOperationException(m.getName());
                    }
                });
            a.graph.add(conn);b.graph.add(conn);
            if(wireless) {
                a.setWirelessConnection(conn);b.setWirelessConnection(conn);
                a.setConnected(true);b.setConnected(true);
            }
        }
        void unlink(){a.graph.remove(conn);b.graph.remove(conn);}
    }

    private static void testTransceiverLifecycle(WirelessData registry) {
        Endpoint sender=new Endpoint(true,"f40"), left=new Endpoint(false,"f40"),right=new Endpoint(false,"f40");
        Endpoint cable=new Endpoint(false,"");
        check(registry.tryRegister("f40",sender),"live sender registered");
        Edge a=new Edge(sender,left,true), b=new Edge(sender,right,true), physical=new Edge(left,cable,false);
        sender.setWirelessConnection(a.conn); // repeated state updates must not duplicate edges
        left.setUsedChannels(5);
        left.setOriginalSenderPos("0:10:64:20");
        left.setFrequency("");
        check(a.destroys==1&&left.getWirelessConnection()==null&&!left.isConnected(),"clearing one receiver destroys exact wireless edge");
        check(left.getUsedChannels()==0&&!left.graph.contains(a.conn)&&!sender.graph.contains(a.conn),"cleared receiver graph and channel count reset");
        check(right.isConnected()&&right.getWirelessConnection()==b.conn&&b.destroys==0,"other receiver remains connected");
        check(sender.isConnected()&&sender.getWirelessConnection()==b.conn,"sender still shows remaining receiver");
        check(physical.destroys==0&&left.graph.contains(physical.conn),"physical cable edge is not destroyed");
        check(registry.getSender("f40")==sender,"receiver change preserves sender registration");
        check(left.getOriginalSenderPos().isEmpty(),"changing frequency clears the obsolete sender position");
        sender.setFrequency("different");
        check(b.destroys==1&&!right.isConnected()&&!sender.isConnected(),"changing sender frequency disconnects all owned links");
        check(registry.getSender("f40")==null,"changing sender detaches exact prior registration");
        check(physical.destroys==0,"unrelated physical edge still intact");

        sender.setFrequency("new");
        right.setFrequency("new");
        left.setFrequency("new");
        Edge c=new Edge(sender,left,true), d=new Edge(sender,right,true);
        sender.setPaused(true);
        check(c.destroys==1&&d.destroys==1&&!left.isConnected()&&!right.isConnected(),"pausing sender releases every receiver");
        check(sender.getWirelessConnection()==null&&!sender.isConnected(),"paused sender has no phantom link");
        sender.setPaused(false);
        Edge e=new Edge(sender,left,true);
        e.unlink(); // graph invalidated externally
        sender.pruneWirelessConnections();
        check(e.destroys==0&&sender.getWirelessConnection()==null&&left.getWirelessConnection()==null,
            "externally removed edge is forgotten at both ends without repeated destroy");
        Edge f=new Edge(sender,left,true);
        f.fail=true;
        left.setFrequency("");
        check(f.destroys==1&&left.getWirelessConnection()==f.conn&&sender.hasWirelessConnection(f.conn),
            "failed destroy retains the edge for a retry");
        f.fail=false;
        left.destroyWirelessConnection();
        check(f.destroys==2&&!left.isConnected()&&!sender.isConnected(),"retry clears only the confirmed destroyed edge");

        sender.setFrequency("mode");
        left.setFrequency("mode");
        check(registry.tryRegister("mode",sender),"sender registered before mode change");
        Edge g=new Edge(sender,left,true);
        sender.setMode(false);
        check(g.destroys==1&&!left.isConnected()&&!sender.isConnected(),"direct sender mode change detaches its edge");
        check(registry.getSender("mode")==null,"direct sender mode change unregisters old sender only");
        Edge ghost=new Edge(left,right,true);
        left.setConnected(false); // a stale visual flag must not block graph cleanup
        left.setFrequency("");
        check(ghost.destroys==1&&left.getWirelessConnection()==null&&!right.isConnected(),"false visual status does not hide a live tracked edge");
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
            registry.clear();
            testTransceiverLifecycle(registry);
        } finally { registry.clear(); }
        System.out.println("Wireless regression: "+assertions+" assertions passed");
    }
}
