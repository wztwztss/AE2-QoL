package com.wztwzt.ae2_qof.wireless;

import net.minecraft.world.World;
import net.minecraftforge.event.world.BlockEvent;

import com.wztwzt.ae2_qof.wireless.link.WirelessBlockLinkManager;

import cpw.mods.fml.common.eventhandler.EventPriority;
import cpw.mods.fml.common.eventhandler.SubscribeEvent;

public class WirelessBlockEventListener {

    @SubscribeEvent(priority = EventPriority.LOWEST)
    public void onBlockBreak(BlockEvent.BreakEvent event) {
        World world = event.world;
        if (world == null || world.isRemote || event.isCanceled()) return;

        removeBrokenBinding(WirelessWorldData.get(world), world.provider.dimensionId, event.x, event.y, event.z);
    }

    /** 单方块破坏只移除该位置的链接，不能清除频道上的其他绑定。 */
    static void removeBrokenBinding(WirelessWorldData data, int dim, int x, int y, int z) {
        WirelessBlockLinkManager.instance().removeLinksByPosition(dim, x, y, z);
        data.removeBlockLinksByPosition(dim, x, y, z);
    }
}
