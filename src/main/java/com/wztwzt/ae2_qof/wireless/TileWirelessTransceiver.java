package com.wztwzt.ae2_qof.wireless;

import java.util.ArrayList;
import java.util.Collections;
import java.util.EnumSet;
import java.util.IdentityHashMap;
import java.util.Objects;
import java.util.Set;
import java.util.UUID;

import net.minecraft.item.ItemStack;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraft.network.NetworkManager;
import net.minecraft.network.Packet;
import net.minecraft.network.play.server.S35PacketUpdateTileEntity;
import net.minecraft.tileentity.TileEntity;
import net.minecraftforge.common.util.ForgeDirection;

import com.wztwzt.ae2_qof.MyMod;
import com.wztwzt.ae2_qof.wireless.link.WirelessBlockLinkManager;

import appeng.api.AEApi;
import appeng.api.networking.GridFlags;
import appeng.api.networking.GridNotification;
import appeng.api.networking.IGrid;
import appeng.api.networking.IGridBlock;
import appeng.api.networking.IGridConnection;
import appeng.api.networking.IGridHost;
import appeng.api.networking.IGridNode;
import appeng.api.networking.security.IActionHost;
import appeng.api.util.AECableType;
import appeng.api.util.AEColor;
import appeng.api.util.DimensionalCoord;

public class TileWirelessTransceiver extends TileEntity implements IGridHost, IActionHost {

    private boolean mode;
    private String frequency = "";
    private UUID ownerUUID;
    private boolean isConnected;
    private boolean initialized = false;
    private IGridNode gridNode;
    private boolean gridRefreshPending;
    // One receiver has one wireless edge; a sender may have many. Track by identity.
    private final Set<IGridConnection> wirelessConnections =
        Collections.newSetFromMap(new IdentityHashMap<IGridConnection, Boolean>());
    private int tickCounter = 0;
    private boolean isValidating = false;
    private boolean paused = false;
    private int usedChannels = 0;
    private int maxChannels = 32;
    private String originalSenderPos = "";

    private final IGridBlock blockProxy = new IGridBlock() {

        @Override
        public double getIdlePowerUsage() {
            return 1.0;
        }

        @Override
        public EnumSet<GridFlags> getFlags() {
            return EnumSet.of(GridFlags.DENSE_CAPACITY);
        }

        @Override
        public boolean isWorldAccessible() {
            return true;
        }

        @Override
        public DimensionalCoord getLocation() {
            return new DimensionalCoord(worldObj, xCoord, yCoord, zCoord);
        }

        @Override
        public AEColor getGridColor() {
            return AEColor.Transparent;
        }

        @Override
        public void onGridNotification(GridNotification notification) {}

        @Override
        public void setNetworkStatus(IGrid grid, int channelsInUse) {}

        @Override
        public EnumSet<ForgeDirection> getConnectableSides() {
            return EnumSet.allOf(ForgeDirection.class);
        }

        @Override
        public IGridHost getMachine() {
            return TileWirelessTransceiver.this;
        }

        @Override
        public void gridChanged() {}

        @Override
        public ItemStack getMachineRepresentation() {
            return WirelessBlocks.blockWirelessTransceiver != null
                ? new ItemStack(WirelessBlocks.blockWirelessTransceiver)
                : null;
        }
    };

    public TileWirelessTransceiver() {
        this.mode = false;
        this.frequency = "";
        this.isConnected = false;
    }

    // ===== Getters/Setters =====
    public boolean isMode() {
        return mode;
    }

    public void setMode(boolean mode) {
        boolean changed = this.mode != mode;
        if (changed && serverSide()) {
            if (this.mode) WirelessData.instance().unregisterSender(frequency, this);
            destroyWirelessConnection();
        }
        this.mode = mode;
        markDirty();
        if (changed && worldObj != null && !worldObj.isRemote) {
            worldObj.markBlockForUpdate(xCoord, yCoord, zCoord);
        }
    }

    public String getFrequency() {
        return frequency;
    }

    public void setFrequency(String frequency) {
        String next = frequency != null ? frequency : "";
        boolean changed = !Objects.equals(this.frequency, next);
        if (changed) {
            if (serverSide()) {
                if (mode) WirelessData.instance().unregisterSender(this.frequency, this);
                destroyWirelessConnection();
            }
            originalSenderPos = "";
        }
        this.frequency = next;
        markDirty();
        if (changed && worldObj != null && !worldObj.isRemote) {
            worldObj.markBlockForUpdate(xCoord, yCoord, zCoord);
        }
    }

    private boolean serverSide() {
        return worldObj == null || !worldObj.isRemote;
    }

    public UUID getOwnerUUID() {
        return ownerUUID;
    }

    public void setOwnerUUID(UUID uuid) {
        this.ownerUUID = uuid;
        markDirty();
    }

    public void savePlacer(UUID uuid) {
        this.ownerUUID = uuid;
        markDirty();
    }

    public boolean isConnected() {
        return isConnected;
    }

    public void setConnected(boolean connected) {
        this.isConnected = connected;
        markDirty();
        if (worldObj != null) {
            worldObj.markBlockForUpdate(xCoord, yCoord, zCoord);
        }
    }

    public boolean isPaused() {
        return paused;
    }

    public void setPaused(boolean paused) {
        if (paused && serverSide()) destroyWirelessConnection();
        this.paused = paused;
        markDirty();
        if (worldObj != null) {
            worldObj.markBlockForUpdate(xCoord, yCoord, zCoord);
        }
    }

    public IGridConnection getWirelessConnection() {
        return wirelessConnections.isEmpty() ? null : wirelessConnections.iterator().next();
    }

    public void setWirelessConnection(IGridConnection conn) {
        if (conn != null) wirelessConnections.add(conn);
    }

    boolean hasWirelessConnection(IGridConnection conn) {
        return wirelessConnections.contains(conn);
    }

    private void forgetWirelessConnection(IGridConnection conn) {
        if (wirelessConnections.remove(conn)) refreshConnectionStatus();
    }

    private void refreshConnectionStatus() {
        if (wirelessConnections.isEmpty()) {
            setUsedChannels(0);
            if (isConnected) setConnected(false);
        } else if (!isConnected) {
            setConnected(true);
        }
    }

    public int getUsedChannels() {
        return usedChannels;
    }

    public void setUsedChannels(int channels) {
        this.usedChannels = channels;
    }

    public int getMaxChannels() {
        return maxChannels;
    }

    public void setMaxChannels(int channels) {
        this.maxChannels = channels;
    }

    public String getOriginalSenderPos() {
        return originalSenderPos;
    }

    public void setOriginalSenderPos(String pos) {
        this.originalSenderPos = pos;
    }

    public void destroyWirelessConnection() {
        for (IGridConnection conn : new ArrayList<>(wirelessConnections)) {
            destroyTrackedConnection(conn);
        }
        refreshConnectionStatus();
    }

    private void destroyTrackedConnection(IGridConnection conn) {
        if (!hasWirelessConnection(conn)) return;
        IGridNode node = getGridNode(null);
        IGridNode other = otherSide(conn, node);
        try {
            // AE2 removes both endpoints on destroy(). If it already did so, avoid repeating it.
            if (node == null || other == null || node.getConnections().contains(conn)
                || other.getConnections().contains(conn)) conn.destroy();
        } catch (Throwable error) {
            // Do not forget a possibly still-live edge or open a second one.
            MyMod.LOG.warn("[AE2QoL] Wireless connection destroy failed; retaining reference for retry", error);
            return;
        }
        forgetBothEndpoints(conn, other);
    }

    private static IGridNode otherSide(IGridConnection conn, IGridNode node) {
        if (node == null) return null;
        try {
            return conn.getOtherSide(node);
        } catch (RuntimeException ignored) {
            return null;
        }
    }

    private void forgetBothEndpoints(IGridConnection conn, IGridNode other) {
        forgetWirelessConnection(conn);
        try {
            if (other != null && other.getMachine() instanceof TileWirelessTransceiver) {
                ((TileWirelessTransceiver) other.getMachine()).forgetWirelessConnection(conn);
            }
        } catch (RuntimeException ignored) {
            // The peer may be unloading; its own tick/lifecycle cleanup can forget the same edge.
        }
    }

    /** Forget graph edges that AE2 itself has removed, without destroying them again. */
    void pruneWirelessConnections() {
        IGridNode node = getGridNode(null);
        if (node == null) return;
        for (IGridConnection conn : new ArrayList<>(wirelessConnections)) {
            try {
                IGridNode peer = otherSide(conn, node);
                if (peer != null && (!node.getConnections().contains(conn) || !peer.getConnections().contains(conn))) {
                    destroyTrackedConnection(conn);
                }
            } catch (RuntimeException ignored) {
                // Unknown graph state: retain the reference instead of creating a second edge.
            }
        }
        refreshConnectionStatus();
    }

    // ===== IGridHost =====
    @Override
    public IGridNode getGridNode(ForgeDirection direction) {
        return gridNode;
    }

    @Override
    public AECableType getCableConnectionType(ForgeDirection dir) {
        return AECableType.DENSE;
    }

    @Override
    public void securityBreak() {
        destroyWirelessConnection();
        if (mode && frequency != null && !frequency.isEmpty()) {
            WirelessData.instance()
                .removeChannelForSender(frequency, this, worldObj);
        }
        setPaused(true);
        setConnected(false);
    }

    // ===== IActionHost =====
    @Override
    public IGridNode getActionableNode() {
        return gridNode;
    }

    // ===== TileEntity lifecycle =====
    @Override
    public void validate() {
        super.validate();
        if (!worldObj.isRemote && !initialized && !isValidating) {
            isValidating = true;
            try {
                gridNode = AEApi.instance()
                    .createGridNode(blockProxy);
                if (gridNode != null) {
                    gridNode.updateState();
                    gridRefreshPending = true;
                }
                initialized = true;
                if (mode && frequency != null && !frequency.isEmpty()) {
                    WirelessData.instance()
                        .register(frequency, this);
                }
            } finally {
                isValidating = false;
            }
        }
    }

    @Override
    public void invalidate() {
        if (!worldObj.isRemote) {
            destroyWirelessConnection();
            if (mode && frequency != null && !frequency.isEmpty()) {
                WirelessData.instance()
                    .unregisterSender(frequency, this);
            }
            if (gridNode != null) {
                gridNode.destroy();
                gridNode = null;
            }
        }
        super.invalidate();
        initialized = false;
    }

    @Override
    public void onChunkUnload() {
        if (!worldObj.isRemote) {
            destroyWirelessConnection();
            if (mode && frequency != null && !frequency.isEmpty()) {
                WirelessData.instance().unregisterSender(frequency, this);
            }
            if (gridNode != null) {
                gridNode.destroy();
                gridNode = null;
            }
        }
        super.onChunkUnload();
        initialized = false;
    }

    public void removeAllBlockLinks() {
        if (!worldObj.isRemote && mode && frequency != null && !frequency.isEmpty()
            && WirelessData.instance().getSender(frequency) == this) {
            WirelessBlockLinkManager.instance()
                .unregister(frequency);
        }
    }

    @Override
    public void updateEntity() {
        if (!worldObj.isRemote) {
            if (gridRefreshPending && gridNode != null) {
                // During validate(), the chunk may not yet expose neighboring tile entities to AE2.
                gridRefreshPending = false;
                gridNode.updateState();
            }
            tickCounter++;
            if (tickCounter >= 5) {
                tickCounter = 0;
                // Empty/paused receivers still require cleanup; process() already handles both.
                WirelessLinkManager.process(this);
            }
        }
    }

    // ===== NBT =====
    @Override
    public void writeToNBT(NBTTagCompound tag) {
        super.writeToNBT(tag);
        tag.setBoolean("mode", mode);
        tag.setString("frequency", frequency != null ? frequency : "");
        tag.setBoolean("isConnected", isConnected);
        tag.setBoolean("paused", paused);
        tag.setInteger("usedChannels", usedChannels);
        tag.setInteger("maxChannels", maxChannels);
        tag.setString("originalSenderPos", originalSenderPos != null ? originalSenderPos : "");
        if (ownerUUID != null) {
            tag.setLong("uuidMost", ownerUUID.getMostSignificantBits());
            tag.setLong("uuidLeast", ownerUUID.getLeastSignificantBits());
        }
    }

    @Override
    public void readFromNBT(NBTTagCompound tag) {
        super.readFromNBT(tag);
        mode = tag.getBoolean("mode");
        frequency = tag.getString("frequency");
        if (frequency == null) frequency = "";
        isConnected = tag.getBoolean("isConnected");
        paused = tag.getBoolean("paused");
        usedChannels = tag.getInteger("usedChannels");
        maxChannels = tag.hasKey("maxChannels") ? tag.getInteger("maxChannels") : 32;
        originalSenderPos = tag.hasKey("originalSenderPos") ? tag.getString("originalSenderPos") : "";
        if (tag.hasKey("uuidMost") && tag.hasKey("uuidLeast")) {
            long most = tag.getLong("uuidMost");
            long least = tag.getLong("uuidLeast");
            ownerUUID = new UUID(most, least);
        }
    }

    // ===== Network sync =====
    @Override
    public Packet getDescriptionPacket() {
        NBTTagCompound tag = new NBTTagCompound();
        writeToNBT(tag);
        return new S35PacketUpdateTileEntity(xCoord, yCoord, zCoord, 0, tag);
    }

    @Override
    public void onDataPacket(NetworkManager net, S35PacketUpdateTileEntity pkt) {
        readFromNBT(pkt.func_148857_g());
    }
}
