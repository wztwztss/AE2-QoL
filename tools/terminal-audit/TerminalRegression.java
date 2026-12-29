package com.wztwzt.ae2_qof.network;
import java.lang.reflect.Field;
import io.netty.buffer.ByteBuf;
import io.netty.buffer.Unpooled;
public final class TerminalRegression {
    private static int checks, failures;
    private static void check(boolean ok,String name){checks++;if(!ok){failures++;System.out.println("FAIL "+name);}else System.out.println("PASS "+name);}
    private static Object action(MergedTerminalActionPacket packet)throws Exception {
        Field f=MergedTerminalActionPacket.class.getDeclaredField("action");f.setAccessible(true);return f.get(packet);
    }
    private static boolean bool(Object object,String key)throws Exception {
        Field f=object.getClass().getDeclaredField(key);f.setAccessible(true);return f.getBoolean(object);
    }
    private static boolean validAction(Object object)throws Exception {
        java.lang.reflect.Method method=object.getClass().getDeclaredMethod("validAction");
        method.setAccessible(true);return (Boolean)method.invoke(object);
    }
    private static final class Endpoint implements com.wztwzt.ae2_qof.util.PatternSlotTransfer.Endpoint {
        net.minecraft.item.ItemStack stack, replace;
        boolean reject, throwAfter; Runnable onSet;
        Endpoint(net.minecraft.item.ItemStack s){stack=s;}
        public net.minecraft.item.ItemStack get(){return stack;}
        public void set(net.minecraft.item.ItemStack x){
            if(reject)return;
            stack=replace==null?x:replace.copy(); if(onSet!=null)onSet.run();
            if(throwAfter)throw new IllegalStateException("test callback after write");
        }
    }
    public interface ProviderHost extends appeng.api.networking.IGridHost,appeng.api.networking.crafting.ICraftingProvider {
        appeng.api.util.DimensionalCoord getLocation();
    }
    private static ProviderHost provider(int x,int y,int z) {
        return (ProviderHost)java.lang.reflect.Proxy.newProxyInstance(ProviderHost.class.getClassLoader(),
            new Class<?>[]{ProviderHost.class},(p,m,a)-> {
                if(m.getName().equals("getLocation"))return new appeng.api.util.DimensionalCoord(x,y,z,0);
                if(m.getName().equals("hashCode"))return System.identityHashCode(p);
                if(m.getName().equals("equals"))return p==a[0];
                return null;
            });
    }
    private static appeng.api.networking.IGrid grid(ProviderHost... providers) {
        java.util.List<appeng.api.networking.IGridNode> nodes=new java.util.ArrayList<>();
        for(ProviderHost provider:providers)nodes.add((appeng.api.networking.IGridNode)java.lang.reflect.Proxy.newProxyInstance(
            ProviderHost.class.getClassLoader(),new Class<?>[]{appeng.api.networking.IGridNode.class},(p,m,a)->m.getName().equals("getMachine")?provider:null));
        appeng.api.util.IReadOnlyCollection<?> classes=(appeng.api.util.IReadOnlyCollection<?>)java.lang.reflect.Proxy.newProxyInstance(
            ProviderHost.class.getClassLoader(),new Class<?>[]{appeng.api.util.IReadOnlyCollection.class},(p,m,a)->m.getName().equals("iterator")?java.util.Collections.singleton(ProviderHost.class).iterator():null);
        appeng.api.networking.IMachineSet set=(appeng.api.networking.IMachineSet)java.lang.reflect.Proxy.newProxyInstance(
            ProviderHost.class.getClassLoader(),new Class<?>[]{appeng.api.networking.IMachineSet.class},(p,m,a)->m.getName().equals("iterator")?nodes.iterator():null);
        return (appeng.api.networking.IGrid)java.lang.reflect.Proxy.newProxyInstance(ProviderHost.class.getClassLoader(),
            new Class<?>[]{appeng.api.networking.IGrid.class},(p,m,a)->m.getName().equals("getMachinesClasses")?classes:m.getName().equals("getMachines")?set:null);
    }

    public static void main(String[] args)throws Exception{
        MergedTerminalActionPacket packet=new MergedTerminalActionPacket();
        ByteBuf broken=Unpooled.buffer(); broken.writeByte(127);
        packet.fromBytes(broken);check(action(packet)==null,"truncated unknown action must not become CLEAR");broken.release();
        ByteBuf invalid=Unpooled.buffer();invalid.writeByte(127);invalid.writeBoolean(false);invalid.writeBoolean(false);invalid.writeBoolean(false);invalid.writeInt(0);invalid.writeInt(0);invalid.writeInt(0);
        packet.fromBytes(invalid);check(action(packet)==null,"unknown action must be rejected");invalid.release();
        ByteBuf badLen=Unpooled.buffer();badLen.writeByte(MergedTerminalActionPacket.Action.FILL.ordinal());badLen.writeBoolean(false);badLen.writeBoolean(false);badLen.writeBoolean(false);badLen.writeInt(0);badLen.writeInt(65);badLen.writeInt(0);
        packet.fromBytes(badLen);check(action(packet)==null,"oversized array must not execute FILL");badLen.release();
        ByteBuf valid=Unpooled.buffer();MergedTerminalActionPacket.simple(MergedTerminalActionPacket.Action.CLEAR).toBytes(valid);
        packet.fromBytes(valid);check(action(packet)==MergedTerminalActionPacket.Action.CLEAR,"valid clear still works");valid.release();
        // Malformed optional data must not be interpreted as a different operation.
        ByteBuf badMap=Unpooled.buffer();
        badMap.writeByte(MergedTerminalActionPacket.Action.FILL.ordinal());badMap.writeBoolean(false);badMap.writeBoolean(false);badMap.writeBoolean(false);badMap.writeInt(0);badMap.writeInt(0);badMap.writeInt(0);badMap.writeBoolean(false);badMap.writeBoolean(true);badMap.writeShort(2049);
        packet.fromBytes(badMap);check(action(packet)==null,"invalid recipe map rejects entire operation");badMap.release();
        ByteBuf old=Unpooled.buffer();old.writeByte(MergedTerminalActionPacket.Action.CLEAR.ordinal());old.writeBoolean(false);old.writeBoolean(false);old.writeBoolean(false);old.writeInt(0);old.writeInt(0);old.writeInt(0);
        packet.fromBytes(old);check(action(packet)==MergedTerminalActionPacket.Action.CLEAR,"legacy packet without optional fields accepted");old.release();
        ByteBuf swap=Unpooled.buffer();new SwapPatternPacket().toBytes(swap);
        SwapPatternPacket swapPacket=new SwapPatternPacket();swapPacket.fromBytes(swap);
        check(bool(swapPacket,"valid")&&bool(swapPacket,"request"),"valid empty swap request");swap.release();
        ByteBuf badSwap=Unpooled.buffer();badSwap.writeInt(-1);badSwap.writeByte(0);swapPacket.fromBytes(badSwap);
        check(!bool(swapPacket,"valid"),"malformed swap must not trigger operation");badSwap.release();
        ByteBuf badUpload=Unpooled.buffer();badUpload.writeLong(33);badUpload.writeBoolean(true);badUpload.writeShort(257);
        UploadPatternPacket upload=new UploadPatternPacket();upload.fromBytes(badUpload);
        check(!bool(upload,"valid"),"oversized provider location rejected");badUpload.release();
        ByteBuf goodUpload=Unpooled.buffer();new UploadPatternPacket(33,"D0:1,2,3").toBytes(goodUpload);upload.fromBytes(goodUpload);
        check(bool(upload,"valid"),"valid provider packet accepted");goodUpload.release();
        ByteBuf badName=Unpooled.buffer();badName.writeInt(3);badName.writeShort(257);
        MergedTerminalRenamePacket name=new MergedTerminalRenamePacket();name.fromBytes(badName);
        Field slotNumber=MergedTerminalRenamePacket.class.getDeclaredField("slotNumber");slotNumber.setAccessible(true);
        check(slotNumber.getInt(name)==-1,"malformed name cannot clear slot name");badName.release();

        net.minecraft.item.Item item=new net.minecraft.item.Item();
        net.minecraft.item.Item other=new net.minecraft.item.Item();
        net.minecraft.item.ItemStack type=new net.minecraft.item.ItemStack(item,1);
        net.minecraft.item.ItemStack tagged=new net.minecraft.item.ItemStack(item,5);
        net.minecraft.nbt.NBTTagCompound tag=new net.minecraft.nbt.NBTTagCompound();tag.setString("specific","a");tagged.setTagCompound(tag);
        net.minecraft.item.ItemStack[] inv={new net.minecraft.item.ItemStack(item,80),new net.minecraft.item.ItemStack(item,60),tagged,null,new net.minecraft.item.ItemStack(other,64)};
        check(com.wztwzt.ae2_qof.util.InventoryTransfer.capacity(inv,type,64)==68,"capacity skips overfull and mismatched NBT");
        long inserted=com.wztwzt.ae2_qof.util.InventoryTransfer.insert(inv,type,Long.MAX_VALUE,64);
        check(inserted==68&&inv[1].stackSize==64&&inv[3].stackSize==64,"long request bounded to actual room");
        check(inv[0].stackSize==80&&tagged.stackSize==5&&type.stackSize==1,"overfull/NBT/prototype untouched");
        net.minecraft.item.Item single=new net.minecraft.item.Item().setMaxStackSize(1);
        net.minecraft.item.ItemStack[] small={null,null,new net.minecraft.item.ItemStack(single,1)};
        check(com.wztwzt.ae2_qof.util.InventoryTransfer.insert(small,new net.minecraft.item.ItemStack(single),7,64)==2,
            "nonstackable item only one per empty slot");
        check(small[0].stackSize==1&&small[1].stackSize==1,"nonstackable item sizes exact");
        net.minecraft.item.ItemStack[] capped={null,new net.minecraft.item.ItemStack(item,12)};
        check(com.wztwzt.ae2_qof.util.InventoryTransfer.capacity(capped,type,16)==20,"inventory-specific cap");
        check(com.wztwzt.ae2_qof.util.InventoryTransfer.insert(capped,type,50,16)==20,"insert respects inventory cap");
        check(com.wztwzt.ae2_qof.util.InventoryTransfer.insert(capped,type,1,16)==0,"full inventory does not destroy or add item");

        Endpoint source=new Endpoint(new net.minecraft.item.ItemStack(item,3)), dest=new Endpoint(null);
        check(com.wztwzt.ae2_qof.util.PatternSlotTransfer.moveOne(source,dest)==com.wztwzt.ae2_qof.util.PatternSlotTransfer.Result.MOVED,"one pattern transfer successful");
        check(source.stack.stackSize==2&&dest.stack.stackSize==1,"stacked source preserves remaining patterns");
        dest=new Endpoint(null);dest.reject=true;
        check(com.wztwzt.ae2_qof.util.PatternSlotTransfer.moveOne(source,dest)==com.wztwzt.ae2_qof.util.PatternSlotTransfer.Result.UNCHANGED,"silent destination rejection rolled back");
        check(source.stack.stackSize==2&&dest.stack==null,"rollback exact and no duplicate");
        source.reject=true;dest.reject=false;
        check(com.wztwzt.ae2_qof.util.PatternSlotTransfer.moveOne(source,dest)==com.wztwzt.ae2_qof.util.PatternSlotTransfer.Result.UNCHANGED,"silent source rejection refuses destination write");
        check(dest.stack==null&&source.stack.stackSize==2,"failed removal cannot duplicate");
        source.reject=false;dest.throwAfter=true;
        check(com.wztwzt.ae2_qof.util.PatternSlotTransfer.moveOne(source,dest)==com.wztwzt.ae2_qof.util.PatternSlotTransfer.Result.MOVED,"callback throws after write still verified successful");
        check(source.stack.stackSize==1&&dest.stack.stackSize==1,"callback rejection does not double-refund");
        Endpoint named=new Endpoint(tagged.copy()), recalled=new Endpoint(null);
        check(com.wztwzt.ae2_qof.util.PatternSlotTransfer.moveOne(named,recalled,one->{one.getTagCompound().removeTag("specific");return one;})
            ==com.wztwzt.ae2_qof.util.PatternSlotTransfer.Result.MOVED,"transform one pattern only");
        check(named.stack.stackSize==4&&named.stack.getTagCompound().hasKey("specific")&&!recalled.stack.getTagCompound().hasKey("specific"),"recall metadata cleanup does not mutate remainder");
        Endpoint conflict=new Endpoint(null); conflict.replace=new net.minecraft.item.ItemStack(other,1);
        check(com.wztwzt.ae2_qof.util.PatternSlotTransfer.moveOne(source,conflict)==com.wztwzt.ae2_qof.util.PatternSlotTransfer.Result.UNCERTAIN,
            "unexpected destination stops automatic replay");
        check(source.stack==null&&conflict.stack.getItem()==other,"uncertain destination not blindly refunded");

        Endpoint callbackDest=new Endpoint(null), callbackSource=new Endpoint(new net.minecraft.item.ItemStack(item,1));
        callbackSource.onSet=()->callbackDest.stack=new net.minecraft.item.ItemStack(item,1);
        check(com.wztwzt.ae2_qof.util.PatternSlotTransfer.moveOne(callbackSource,callbackDest)==com.wztwzt.ae2_qof.util.PatternSlotTransfer.Result.UNCERTAIN,
            "callback destination mutation stops automatic retry");
        check(callbackSource.stack==null&&callbackDest.stack.stackSize==1,"source callback move never gets duplicated by refund");
        ProviderHost p1=provider(1,2,3), p2=provider(4,5,6), p3=provider(1,2,3);
        appeng.api.networking.IGrid grid=grid(p1,p2);
        check(com.wztwzt.ae2_qof.util.ProviderLocator.find(grid,"D0:1,2,3",System.identityHashCode(p2))==p1,"exact provider location preferred");
        check(com.wztwzt.ae2_qof.util.ProviderLocator.find(grid,"D0:9,9,9",System.identityHashCode(p2))==null,"missing explicit location never selects unrelated ID");
        check(com.wztwzt.ae2_qof.util.ProviderLocator.find(grid,null,System.identityHashCode(p2))==p2,"legacy ID still supported");
        appeng.api.networking.IGrid collision=grid(p1,p3);
        check(com.wztwzt.ae2_qof.util.ProviderLocator.find(collision,"D0:1,2,3",0)==null,"ambiguous position without ID rejected");
        check(com.wztwzt.ae2_qof.util.ProviderLocator.find(collision,"D0:1,2,3",System.identityHashCode(p3))==p3,"position collision disambiguated by exact ID");

        // Exact real ItemStack transfers, including failed native encoding and a nearly full inventory.
        net.minecraft.item.ItemStack encodedType=tagged.copy();encodedType.stackSize=1;
        java.util.function.Predicate<net.minecraft.item.ItemStack> encodedPredicate=x->x.getItem()==item&&x.hasTagCompound();
        java.util.function.Predicate<net.minecraft.item.ItemStack> blankPredicate=x->x.getItem()==other;
        Endpoint bulkOut=new Endpoint(encodedType.copy()), bulkIn=new Endpoint(new net.minecraft.item.ItemStack(other,5));
        net.minecraft.item.ItemStack[] bulkSlots={null};
        int transferred=com.wztwzt.ae2_qof.util.PatternSlotTransfer.moveEncodedToInventory(false,true,bulkOut,bulkIn,encodedPredicate,blankPredicate,bulkSlots,64);
        check(transferred==0&&bulkOut.stack.stackSize==1&&bulkIn.stack.stackSize==5&&bulkSlots[0]==null,"failed encode leaves old output and all blanks unchanged");
        bulkSlots[0]=encodedType.copy();bulkSlots[0].stackSize=62;
        transferred=com.wztwzt.ae2_qof.util.PatternSlotTransfer.moveEncodedToInventory(true,true,bulkOut,bulkIn,encodedPredicate,blankPredicate,bulkSlots,64);
        check(transferred==2&&bulkOut.stack==null&&bulkIn.stack.stackSize==4&&bulkSlots[0].stackSize==64,"batch fills exact remaining capacity and retains unconverted blanks");
        check(bulkSlots[0].getTagCompound().equals(encodedType.getTagCompound()),"batch retains full encoded NBT");
        bulkOut=new Endpoint(encodedType.copy());bulkIn=new Endpoint(new net.minecraft.item.ItemStack(other,3));
        transferred=com.wztwzt.ae2_qof.util.PatternSlotTransfer.moveEncodedToInventory(true,true,bulkOut,bulkIn,encodedPredicate,blankPredicate,bulkSlots,64);
        check(transferred==0&&bulkOut.stack.stackSize==1&&bulkIn.stack.stackSize==3,"full inventory cannot remove either slot");
        bulkSlots[0]=null;bulkIn=new Endpoint(type.copy());
        transferred=com.wztwzt.ae2_qof.util.PatternSlotTransfer.moveEncodedToInventory(true,true,bulkOut,bulkIn,encodedPredicate,blankPredicate,bulkSlots,64);
        check(transferred==1&&bulkIn.stack.stackSize==1&&bulkSlots[0].stackSize==1,"nonblank input never converted");
        bulkOut=new Endpoint(encodedType.copy());bulkIn=new Endpoint(new net.minecraft.item.ItemStack(other,3));
        transferred=com.wztwzt.ae2_qof.util.PatternSlotTransfer.moveEncodedToInventory(true,false,bulkOut,bulkIn,encodedPredicate,blankPredicate,bulkSlots,64);
        check(transferred==1&&bulkIn.stack.stackSize==3&&bulkSlots[0].stackSize==2,"Shift transfers only output");
        bulkOut=new Endpoint(encodedType.copy());bulkOut.reject=true;bulkSlots[0]=null;
        transferred=com.wztwzt.ae2_qof.util.PatternSlotTransfer.moveEncodedToInventory(true,true,bulkOut,bulkIn,encodedPredicate,blankPredicate,bulkSlots,64);
        check(transferred==0&&bulkSlots[0]==null&&bulkOut.stack.stackSize==1&&bulkIn.stack.stackSize==3,"source rejection cannot duplicate output or convert blanks");
        bulkOut=new Endpoint(new net.minecraft.item.ItemStack(other,1));
        transferred=com.wztwzt.ae2_qof.util.PatternSlotTransfer.moveEncodedToInventory(true,true,bulkOut,bulkIn,encodedPredicate,blankPredicate,bulkSlots,64);
        check(transferred==0&&bulkSlots[0]==null&&bulkIn.stack.stackSize==3,"invalid encoded output cannot convert blanks");

        WirelessDistributorRequestPacket request=new WirelessDistributorRequestPacket();
        ByteBuf refresh=Unpooled.buffer();new WirelessDistributorRequestPacket(0,0,0).toBytes(refresh);request.fromBytes(refresh);
        check(bool(request,"valid"),"complete refresh packet is valid at origin");refresh.release();
        ByteBuf shortRefresh=Unpooled.buffer();shortRefresh.writeInt(0);request.fromBytes(shortRefresh);
        check(!bool(request,"valid"),"short refresh cannot silently target origin");shortRefresh.release();
        ByteBuf extraRefresh=Unpooled.buffer();new WirelessDistributorRequestPacket(1,2,3).toBytes(extraRefresh);extraRefresh.writeByte(1);request.fromBytes(extraRefresh);
        check(!bool(request,"valid"),"refresh with trailing bytes rejected");extraRefresh.release();
        check(validAction(new StockMonitorActionPacket(0,1,0,1,2,3,0,4,5,6)),"valid stock monitor highlight");
        check(!validAction(new StockMonitorActionPacket(99,1,0,1,2,3,0,4,5,6)),"unknown stock action rejected before world lookup");
        check(!validAction(new StockMonitorActionPacket(1,99,0,1,2,3,0,4,5,6)),"unknown stock kind rejected");
        check(validAction(new HatchActionPacket(1,"owner",0,0,1,2,3,3)),"valid hatch teleport");
        check(!validAction(new HatchActionPacket(0,"owner",0,0,1,2,3,4)),"invalid hatch highlight color rejected");
        check(!validAction(new HatchActionPacket(-1,"owner",0,0,1,2,3,0)),"malformed hatch action rejected");

        System.out.println("Terminal checks: "+checks+", failures: "+failures);
        if(failures!=0)throw new AssertionError(failures+" checks failed");
    }
}
