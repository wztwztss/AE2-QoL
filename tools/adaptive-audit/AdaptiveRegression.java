package com.wztwzt.ae2_qof.hatch.adaptive;
import java.math.BigInteger;
import java.util.UUID;
import net.minecraft.nbt.NBTTagCompound;

public final class AdaptiveRegression {
    private static int checks, failures;
    private static void check(boolean ok,String name){checks++; if(!ok){failures++;System.out.println("FAIL "+name);}else System.out.println("PASS "+name);}
    public static void main(String[] args) {
        UUID owner=UUID.randomUUID();
        AdaptiveNetwork n=new AdaptiveNetwork(owner,1);
        n.setHatchTier(HatchType.ENERGY,0);
        n.setHatchAmps(HatchType.ENERGY,7);
        AdaptiveHatchHelper h=new AdaptiveHatchHelper();
        h.setHatchType(HatchType.ENERGY); h.setVoltageTier(8); h.setAmps(99);
        n.addHelper(h);
        check(h.getCurrentVoltageTier()==0,"explicit ULV cannot be overwritten by saved higher tier");
        check(h.getCurrentAmps()==7,"explicit amp setting retained");
        AdaptiveHatchHelper original=new AdaptiveHatchHelper();
        original.setHatchType(HatchType.LASER_SOURCE); original.setVoltageTier(6); original.setAmps(123);
        NBTTagCompound saved=new NBTTagCompound(); original.saveNBT(saved);
        AdaptiveHatchHelper restored=new AdaptiveHatchHelper(); restored.setHatchType(HatchType.LASER_SOURCE);
        restored.loadNBT(saved);
        check(restored.getCurrentAmps()==123,"saved amperage restored into live configuration");
        check(restored.getCurrentVoltageTier()==6,"saved voltage restored");
        GridEnergyStats stats=new GridEnergyStats();
        stats.tick(BigInteger.ZERO); stats.tick(BigInteger.valueOf(100000));
        NBTTagCompound tag=new NBTTagCompound(); new GridEnergyStats().saveNBT(tag);
        stats.loadNBT(tag);
        check(stats.getInstantInputRate().signum()==0,"loading stats clears prior rolling buffer");
        check(stats.getTotalInput().signum()==0,"loading stats restores totals");
        GridEnergyWorldData disk=new GridEnergyWorldData("audit");
        GridEnergyStats previous=new GridEnergyStats();
        BigInteger high=BigInteger.valueOf(Long.MAX_VALUE).add(BigInteger.valueOf(500));
        previous.tick(BigInteger.ZERO);previous.tick(high);
        disk.setStats(AdaptiveNetworkManager.makeKey(owner,2),previous);
        AdaptiveNetwork hatchFirst=new AdaptiveNetwork(owner,2);
        hatchFirst.restoreStatsOnce(disk);
        check(hatchFirst.getStats().getTotalInput().equals(high),"hatch-first restore keeps exact historical EU");
        check(hatchFirst.getStats()!=previous,"restored stats are distinct data");
        hatchFirst.getStats().tick(high);hatchFirst.getStats().tick(high.add(BigInteger.TEN));
        hatchFirst.restoreStatsOnce(disk);
        check(hatchFirst.getStats().getTotalInput().equals(high.add(BigInteger.TEN)),"terminal arrival cannot overwrite live stats");
        check(previous.getTotalInput().equals(high),"stored snapshot unchanged by live update");
        AdaptiveNetwork onlyHatch=new AdaptiveNetwork(owner,3);
        onlyHatch.addHelper(restored);
        check(restored.getCurrentAmps()==123,"saved amps survive hatch-first registration");
        NBTTagCompound unbound=new NBTTagCompound();
        NBTTagCompound bound=new NBTTagCompound();bound.setString("ae2qolNO",owner.toString());
        restored.loadNBT(bound);restored.loadNBT(unbound);
        check(!restored.isBound(),"unbound NBT cannot retain old owner");

        NBTTagCompound signedBinding=new NBTTagCompound();
        signedBinding.setString("ae2qolNO",owner.toString());
        signedBinding.setInteger("ae2qolNF",Integer.MIN_VALUE);
        AdaptiveHatchHelper signedHatch=new AdaptiveHatchHelper();
        signedHatch.setHatchType(HatchType.ENERGY);
        signedHatch.loadNBT(signedBinding);
        check(signedHatch.isBound() && signedHatch.getNetworkFrequency()==Integer.MIN_VALUE,
            "saved owned hatch remains bound on the lowest signed frequency");
        NBTTagCompound signedRoundTrip=new NBTTagCompound();
        signedHatch.saveNBT(signedRoundTrip);
        restored.loadNBT(signedRoundTrip);
        check(restored.isBound() && owner.equals(restored.getNetworkOwner())
            && restored.getNetworkFrequency()==Integer.MIN_VALUE,"signed binding survives save and reload");
        signedBinding.setInteger("ae2qolNF",-1);
        signedHatch.loadNBT(signedBinding);
        check(signedHatch.isBound(),"minus one remains a valid owned frequency");
        signedBinding.setInteger("ae2qolNF",Integer.MAX_VALUE);
        signedHatch.loadNBT(signedBinding);
        check(signedHatch.isBound() && signedHatch.getNetworkFrequency()==Integer.MAX_VALUE,
            "highest signed frequency remains valid");
        signedBinding.setString("ae2qolNO","invalid-owner");
        signedHatch.loadNBT(signedBinding);
        check(!signedHatch.isBound(),"malformed owner never opens an energy binding");

        java.lang.reflect.Method deposit;
        try {
            deposit=com.wztwzt.ae2_qof.util.WirelessEnergyTransfer.class.getDeclaredMethod("depositObserved",
                java.util.function.LongSupplier.class,java.util.function.LongPredicate.class,
                java.util.function.LongConsumer.class,java.util.function.LongPredicate.class);
            deposit.setAccessible(true);
        } catch(ReflectiveOperationException e){throw new AssertionError(e);}
        java.util.concurrent.atomic.AtomicLong local=new java.util.concurrent.atomic.AtomicLong(100);
        java.util.concurrent.atomic.AtomicLong grid=new java.util.concurrent.atomic.AtomicLong(0);
        java.util.function.LongSupplier read=local::get;
        java.util.function.LongConsumer restore=local::set;
        java.util.function.LongPredicate credit=a->{grid.addAndGet(a);return true;};
        try {
            long moved=(Long)deposit.invoke(null,read,(java.util.function.LongPredicate)a->false,restore,credit);
            check(moved==0&&local.get()==100&&grid.get()==0,"failed debit cannot create grid energy");
            moved=(Long)deposit.invoke(null,read,(java.util.function.LongPredicate)a->{local.addAndGet(-35);return false;},restore,credit);
            check(moved==35&&local.get()==65&&grid.get()==35,"partial observed debit credits only actual removed EU");
            moved=(Long)deposit.invoke(null,read,(java.util.function.LongPredicate)a->{local.addAndGet(-a);return true;},restore,(java.util.function.LongPredicate)a->false);
            check(moved==0&&local.get()==65&&grid.get()==35,"explicit rejection restores actual local balance");
            local.set(Long.MAX_VALUE);grid.set(0);
            moved=(Long)deposit.invoke(null,read,(java.util.function.LongPredicate)a->{local.addAndGet(-a);return true;},restore,credit);
            check(moved==Long.MAX_VALUE&&local.get()==0&&grid.get()==Long.MAX_VALUE,"max long input conserves energy");
            local.set(15);
            try {
                deposit.invoke(null,read,(java.util.function.LongPredicate)a->{local.set(0);return true;},restore,
                    (java.util.function.LongPredicate)a->{throw new IllegalStateException("unknown credit");});
                check(false,"unknown credit rejects");
            } catch(java.lang.reflect.InvocationTargetException expected) {
                check(local.get()==0,"unknown credit is not blindly refunded");
            }
        } catch(ReflectiveOperationException e){throw new AssertionError(e);}

        System.out.println("Adaptive checks: "+checks+", failures: "+failures);
        if(failures!=0) throw new AssertionError(failures+" checks failed");
    }
}
