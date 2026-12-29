package com.wztwzt.ae2_qof.machindex.network;

import java.util.UUID;
import java.util.Arrays;
import java.io.File;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.util.zip.GZIPOutputStream;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraft.nbt.CompressedStreamTools;
import io.netty.buffer.ByteBuf;
import io.netty.buffer.Unpooled;
import com.wztwzt.ae2_qof.machindex.common.MachineIndexCache;

public final class MachIndexRegression {
    private static int checks;
    private static void check(boolean value,String name) {
        if(!value)throw new AssertionError(name);checks++;System.out.println("PASS "+name);
    }
    private static MachineIndexCache.CacheFile cache(long version) {
        MachineIndexCache.CacheFile c=new MachineIndexCache.CacheFile();c.generatedAt=version;return c;
    }
    public static void main(String[] args) throws Exception {
        File dir=new File("index-config");
        if(args.length>0&&args[0].equals("locked")){
            check(!MachineIndexCache.save(dir,cache(999)),"locked cache refuses replacement");
            check(MachineIndexCache.load(dir).generatedAt==2,"locked cache content preserved");
            System.out.println("Index checks: "+checks);return;
        }
        MachIndexChunkAssembler a=new MachIndexChunkAssembler();
        UUID first=UUID.randomUUID(), second=UUID.randomUUID();
        byte[] one={1,2}, two={3,4};
        check(a.accept(first,"same",0,2,one,0)==null,"initial partial transfer");
        check(a.accept(second,"same",1,2,two,1)==null,"same ID from another player stays separate");
        check(a.pendingCount()==2,"separate player sessions");
        one[0]=9;
        MachIndexChunkAssembler.Completed complete=a.accept(first,"same",1,2,two,2);
        check(complete!=null&&Arrays.equals(complete.data,new byte[]{1,2,3,4}),"first transfer assembled exact cloned payload");
        check(a.isCurrent(complete),"completed epoch valid");
        a.clear();
        check(!a.isCurrent(complete)&&a.pendingCount()==0,"clear invalidates pending and queued result");
        check(a.accept(first,"new",1,2,two,0)==null,"out-of-order chunk permitted");
        check(a.accept(first,"new",1,2,two,1)==null,"duplicate identical chunk not double-counted");
        check(a.accept(first,"new",0,2,new byte[]{1},2)!=null,"out-of-order completion correct");
        check(a.accept(first,"x",0,3,one,0)==null,"three chunk start");
        check(a.accept(first,"x",0,3,new byte[]{8},1)==null&&a.pendingCount()==0,"conflicting duplicate abandons transfer");
        check(a.accept(first,"bad",0,257,one,2)==null&&a.pendingCount()==0,"oversize chunk count rejected");
        check(a.accept(first,"bad",0,1,new byte[16385],3)==null&&a.pendingCount()==0,"oversized chunk rejected");
        a.accept(first,"old",0,2,one,0);
        a.accept(second,"new",0,2,two,MachIndexChunkAssembler.TTL_NANOS);
        check(a.pendingCount()==1,"stale partial transfer expires");
        a.clear();
        for(int i=0;i<32;i++)a.accept(UUID.randomUUID(),"cap",0,2,one,0);
        check(a.pendingCount()==MachIndexChunkAssembler.MAX_PLAYERS,"pending transfers globally bounded");
        ByteBuf buf=Unpooled.buffer();
        new MachIndexSyncPacket("example",0,1,new byte[]{42}).toBytes(buf);
        MachIndexSyncPacket decoded=new MachIndexSyncPacket();decoded.fromBytes(buf);
        check(decoded.data.length==1&&decoded.data[0]==42&&decoded.totalChunks==1,"packet valid wire roundtrip");buf.release();
        ByteBuf bad=Unpooled.buffer();bad.writeShort(65);bad.writeZero(65);bad.writeShort(0);bad.writeShort(1);bad.writeInt(1);bad.writeByte(2);
        decoded.fromBytes(bad);check(decoded.totalChunks==0&&decoded.data.length==0,"oversized id rejected");bad.release();

        NBTTagCompound nbt=new NBTTagCompound();nbt.setString("audit","good");
        ByteArrayOutputStream bytes=new ByteArrayOutputStream();CompressedStreamTools.writeCompressed(nbt,bytes);
        check(MachIndexSyncPacket.decodeBounded(bytes.toByteArray()).getString("audit").equals("good"),"bounded NBT normal roundtrip");
        bytes=new ByteArrayOutputStream();
        try(GZIPOutputStream gz=new GZIPOutputStream(bytes)){byte[] zeros=new byte[1048576]; for(int i=0;i<33;i++)gz.write(zeros);}
        try{MachIndexSyncPacket.decodeBounded(bytes.toByteArray());throw new AssertionError("expanded payload accepted");}
        catch(IOException expected){check(expected.getMessage().contains("Oversized"),"expanded payload limit");}
        check(MachineIndexCache.save(dir,cache(1)),"initial cache write");
        check(MachineIndexCache.load(dir).generatedAt==1,"initial cache read");
        check(MachineIndexCache.save(dir,cache(2)),"atomic cache replacement");
        check(MachineIndexCache.load(dir).generatedAt==2,"replacement read");
        System.out.println("Index checks: "+checks);
    }
}
