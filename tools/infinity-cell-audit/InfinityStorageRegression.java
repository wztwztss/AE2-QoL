package cn.dancingsnow.aeinfinitycell.storage;

import java.io.File;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.math.BigInteger;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.nio.charset.StandardCharsets;
import java.util.Properties;
import java.util.UUID;
import net.minecraft.nbt.CompressedStreamTools;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraft.nbt.NBTTagList;

/** Standalone regression: actual compiled mod classes, synthetic records only. */
public class InfinityStorageRegression {
    private static int checks;
    private static final UUID LOCKED_ID = UUID.fromString("12345678-1111-2222-3333-123456789abc");

    private static void eq(Object expected, Object observed, String caseName) {
        if (!expected.equals(observed)) throw new AssertionError(caseName + ": expected " + expected + ", got " + observed);
        checks++;
        System.out.println("PASS " + caseName + " = " + observed);
    }

    private static void ok(boolean value, String caseName) { eq(true, value, caseName); }

    private static NBTTagCompound entry(String key, String name, long quantity) {
        NBTTagCompound n = new NBTTagCompound();
        n.setString(key, name);
        n.setLong("amount", quantity);
        return n;
    }

    private static NBTTagList list(NBTTagCompound... entries) {
        NBTTagList l = new NBTTagList();
        for (NBTTagCompound e : entries) l.appendTag(e);
        return l;
    }

    private static NBTTagCompound legacy() {
        NBTTagCompound n = new NBTTagCompound();
        n.setTag("items", list(entry("item", "test:stone", 41)));
        n.setTag("fluids", list(entry("id", "audit_water", 123)));
        n.setTag("essentia", list(entry("aspect", "audit_aspect", 73)));
        n.setLong("eu", 456);
        return n;
    }

    private static FluidStackKey fluid() { return FluidStackKey.readFromNBT(entry("id", "audit_water", 1)); }
    private static ItemStackKey item() { return ItemStackKey.readFromNBT(entry("item", "test:stone", 1)); }
    private static EssentiaStackKey essentia() { return EssentiaStackKey.readFromNBT(entry("aspect", "audit_aspect", 1)); }

    private static void rejects(Runnable action, String name) {
        try {
            action.run();
            throw new AssertionError(name + " accepted invalid data");
        } catch (IllegalArgumentException expected) {
            checks++;
            System.out.println("PASS " + name);
        }
    }

    private static InfinityCellStorage store(Path path) throws Exception {
        Files.createDirectories(path);
        return new InfinityCellStorage(path.toFile());
    }

    private static void verifyLegacyAndSnapshots() {
        InfinityCellRecord r = new InfinityCellRecord();
        r.readFromNBT(legacy());
        eq(41L, r.getItemAmount(item()), "legacy item");
        eq(123L, r.getFluidAmount(fluid()), "legacy fluid");
        eq(73L, r.getEssentiaAmount(essentia()), "legacy essentia");
        eq(456L, r.getEUAmount(), "legacy EU");

        CellCount oldItem = r.getItemsView().get(item());
        CellCount oldFluid = r.getFluidsView().get(fluid());
        CellCount oldEssentia = r.getEssentiaView().get(essentia());
        CellCount oldEU = r.getEUCount();
        r.addItem(item(), 1);
        r.addFluid(fluid(), 5);
        r.addEssentia(essentia(), 2);
        r.addEU(3);
        eq(41L, oldItem.longValue(), "item snapshot unchanged");
        eq(123L, oldFluid.longValue(), "fluid snapshot unchanged");
        eq(73L, oldEssentia.longValue(), "essentia snapshot unchanged");
        eq(456L, oldEU.longValue(), "EU snapshot unchanged");
        oldItem.add(7); oldFluid.add(7); oldEssentia.add(7); oldEU.add(7);
        eq(42L, r.getItemAmount(item()), "item external mutation isolated");
        eq(128L, r.getFluidAmount(fluid()), "fluid external mutation isolated");
        eq(75L, r.getEssentiaAmount(essentia()), "essentia external mutation isolated");
        eq(459L, r.getEUAmount(), "EU external mutation isolated");

        BigInteger huge = BigInteger.valueOf(Long.MAX_VALUE).add(BigInteger.valueOf(123));
        r.addFluid(fluid(), huge);
        r.addEU(huge);
        InfinityCellRecord restored = new InfinityCellRecord();
        NBTTagCompound serialized = r.writeToNBT();
        restored.readFromNBT(serialized);
        eq(huge.add(BigInteger.valueOf(128)), restored.getFluidsView().get(fluid()).toBigInteger(), "BigInteger fluid NBT roundtrip");
        eq(huge.add(BigInteger.valueOf(459)), restored.getEUAmountExact(), "BigInteger EU NBT roundtrip");
        ok(serialized.getTagList("fluids", 10).getCompoundTagAt(0).hasKey("amount", 8), "writes decimal string");

        NBTTagCompound bad = legacy();
        bad.getTagList("fluids", 10).getCompoundTagAt(0).setString("amount", "broken");
        rejects(() -> restored.readFromNBT(bad), "bad amount rejected");
        eq(serialized, restored.writeToNBT(), "bad read keeps entire old ledger");
        NBTTagCompound duplicate = legacy();
        duplicate.setTag("fluids", list(entry("id", "audit_water", 123), entry("id", "audit_water", 1)));
        rejects(() -> restored.readFromNBT(duplicate), "duplicate key rejected");
        NBTTagCompound wrongType = legacy();
        wrongType.setDouble("eu", 12.5);
        rejects(() -> restored.readFromNBT(wrongType), "floating EU rejected");

        InfinityCellLegacySavedData data = new InfinityCellLegacySavedData("audit");
        NBTTagCompound wrapper = new NBTTagCompound();
        NBTTagCompound good = new NBTTagCompound();
        good.setString("id", UUID.randomUUID().toString());
        good.setTag("data", legacy());
        NBTTagCompound broken = new NBTTagCompound();
        broken.setString("id", UUID.randomUUID().toString());
        broken.setTag("data", bad);
        wrapper.setTag("records", list(good, broken));
        rejects(() -> data.readFromNBT(wrapper), "legacy migration malformed record rejects full load");
        ok(!data.isLoadedCompletely() && data.getRecords().isEmpty(), "legacy migration cannot publish partial records");
        wrapper.setTag("records", list(good));
        data.readFromNBT(wrapper);
        ok(data.isLoadedCompletely() && data.getRecords().size() == 1, "valid legacy migration loads");
    }

    private static void verifyStore(Path root) throws Exception {
        Path dir = root.resolve("store");
        InfinityCellStorage s = store(dir);
        UUID id = UUID.randomUUID();
        InfinityCellRecord record = s.getOrCreate(id);
        record.addFluid(fluid(), 123);
        s.markDirty(id);
        ok(s.saveAll(), "initial save");
        ok(s.archiveCell(id).startsWith("已归档"), "archive success");
        ok(s.getOrCreate(id) == null, "archived UUID unavailable (not empty writable)");
        ok(s.inspectCell(id) == null, "archived inspect missing");
        ok(s.restoreCell(id).startsWith("已恢复"), "restore success");
        eq(123L, s.getOrCreate(id).getFluidAmount(fluid()), "restored cache reloads actual content");
        s.getOrCreate(id).addFluid(fluid(), 1);
        s.markDirty(id);
        ok(s.saveAll(), "atomic replace existing file");
        eq(124L, new InfinityCellStorage(dir.toFile()).getOrCreate(id).getFluidAmount(fluid()), "restored plus deposit survives reload");

        UUID collision = UUID.randomUUID();
        s.getOrCreate(collision).addFluid(fluid(), 8);
        s.markDirty(collision);
        Path backup = dir.resolve("archive").resolve(collision + ".dat");
        CompressedStreamTools.write(legacy(), backup.toFile());
        String rejected = s.restoreCell(collision);
        ok(!rejected.startsWith("已恢复") && s.isDirtyCell(collision) && Files.exists(backup),
            "restore refuses dirty cache and preserves archived file");

        UUID corrupt = UUID.randomUUID();
        Path corruptFile = dir.resolve(corrupt + ".dat");
        NBTTagCompound broken = legacy();
        broken.setString("eu", "bad");
        CompressedStreamTools.write(broken, corruptFile.toFile());
        byte[] before = Files.readAllBytes(corruptFile);
        ok(s.getOrCreate(corrupt) == null, "unreadable record unavailable");
        ok(java.util.Arrays.equals(before, Files.readAllBytes(corruptFile)), "corrupt file unchanged");

        Path failDir = root.resolve("failure");
        InfinityCellStorage f = store(failDir);
        UUID failed = UUID.randomUUID();
        f.getOrCreate(failed).addFluid(fluid(), 88);
        f.markDirty(failed);
        Path occupied = failDir.resolve(failed + ".dat");
        Files.createDirectory(occupied);
        Path marker = occupied.resolve("do-not-overwrite.txt");
        Files.write(marker, "sentinel".getBytes(StandardCharsets.UTF_8));
        ok(!f.saveAll() && f.isDirtyCell(failed), "failed atomic move retains dirty");
        eq("sentinel", new String(Files.readAllBytes(marker), StandardCharsets.UTF_8), "failed move leaves target intact");
        Files.move(occupied, failDir.resolve("fixture-sentinel-directory"));
        ok(new InfinityCellStorage(failDir.toFile()).getOrCreate(failed) == null, "pending save prevents empty record after restart");
        ok(f.saveAll() && !f.isDirtyCell(failed), "retry after obstruction clears dirty");
        eq(88L, new InfinityCellStorage(failDir.toFile()).getOrCreate(failed).getFluidAmount(fluid()), "retry durable content");

        Path oldTmp = failDir.resolve(UUID.randomUUID() + ".dat_tmp");
        Files.write(oldTmp, new byte[] {1});
        UUID oldId = UUID.fromString(oldTmp.getFileName().toString().replace(".dat_tmp", ""));
        ok(new InfinityCellStorage(failDir.toFile()).getOrCreate(oldId) == null, "legacy pending file prevents empty record");
    }

    private static void verifyConcurrentExtractionAndCache() throws Exception {
        InfinityCellRecord record = new InfinityCellRecord();
        record.addItem(item(), 1000);
        record.addFluid(fluid(), 1000);
        record.addEssentia(essentia(), 1000);
        java.util.concurrent.ExecutorService pool = java.util.concurrent.Executors.newFixedThreadPool(8);
        java.util.concurrent.atomic.AtomicLong itemTotal = new java.util.concurrent.atomic.AtomicLong();
        java.util.concurrent.atomic.AtomicLong fluidTotal = new java.util.concurrent.atomic.AtomicLong();
        java.util.concurrent.atomic.AtomicLong essentiaTotal = new java.util.concurrent.atomic.AtomicLong();
        java.util.List<java.util.concurrent.Future<?>> tasks = new java.util.ArrayList<>();
        java.util.concurrent.CountDownLatch begin = new java.util.concurrent.CountDownLatch(1);
        for (int i = 0; i < 8; i++) {
            tasks.add(pool.submit(() -> {
                begin.await();
                for (int j = 0; j < 80; j++) {
                    itemTotal.addAndGet(record.extractItem(item(), 3, true));
                    fluidTotal.addAndGet(record.extractFluid(fluid(), 3, true));
                    essentiaTotal.addAndGet(record.extractEssentia(essentia(), 3, true));
                }
                return null;
            }));
        }
        begin.countDown();
        try {
            for (java.util.concurrent.Future<?> future : tasks) future.get();
        } finally { pool.shutdownNow(); }
        eq(1000L, itemTotal.get(), "concurrent item extracted total");
        eq(1000L, fluidTotal.get(), "concurrent fluid extracted total");
        eq(1000L, essentiaTotal.get(), "concurrent essentia extracted total");
        ok(record.getItemAmount(item()) == 0 && record.getFluidAmount(fluid()) == 0
            && record.getEssentiaAmount(essentia()) == 0, "concurrent ledger exactly drained");
        record.addFluid(fluid(), 10);
        eq(10L, record.extractFluid(fluid(), 20, false), "simulate reports available amount");
        eq(10L, record.getFluidAmount(fluid()), "simulate leaves amount unchanged");

        java.lang.reflect.Method resolve = ItemStackKey.class.getDeclaredMethod("resolveUid");
        resolve.setAccessible(true);
        java.lang.reflect.Field mod = ItemStackKey.class.getDeclaredField("uidModId");
        java.lang.reflect.Field name = ItemStackKey.class.getDeclaredField("uidName");
        mod.setAccessible(true);
        name.setAccessible(true);
        java.util.concurrent.ExecutorService readers = java.util.concurrent.Executors.newFixedThreadPool(8);
        try {
            for (int round = 0; round < 40; round++) {
                ItemStackKey key = item();
                java.util.concurrent.CountDownLatch gate = new java.util.concurrent.CountDownLatch(1);
                java.util.List<java.util.concurrent.Future<Boolean>> results = new java.util.ArrayList<>();
                for (int i = 0; i < 8; i++) {
                    results.add(readers.submit(() -> {
                        gate.await();
                        return Boolean.TRUE.equals(resolve.invoke(key))
                            && "test".equals(mod.get(key)) && "stone".equals(name.get(key));
                    }));
                }
                gate.countDown();
                for (java.util.concurrent.Future<Boolean> result : results) {
                    if (!result.get()) throw new AssertionError("half-published item UID");
                }
            }
        } finally { readers.shutdownNow(); }
        ok(true, "320 concurrent UID reads see complete values");
    }

    private static void verifyUsageHintTranslations() throws Exception {
        String hint = "tooltip.aeinfinitycell.stats.hint";
        for (String locale : new String[]{"en_US", "zh_CN"}) {
            Properties lang = new Properties();
            String resource = "/assets/aeinfinitycell/lang/" + locale + ".lang";
            try (InputStream stream = InfinityStorageRegression.class.getResourceAsStream(resource)) {
                if (stream == null) throw new AssertionError("Missing " + resource);
                lang.load(new InputStreamReader(stream, StandardCharsets.UTF_8));
            }
            ok(!lang.getProperty(hint).matches(".*\\bU\\b.*"), locale + " fallback does not advertise an unbound key");
            String configured = lang.getProperty(hint + ".nei", "");
            ok(String.format(configured, "Numpad7").contains("Numpad7"), locale + " hint accepts custom key names");
        }
    }

    public static void main(String[] args) throws Exception {
        Path root = Paths.get(args[0]);
        if ("locked".equals(args[1])) {
            InfinityCellStorage s = new InfinityCellStorage(root.resolve("locked").toFile());
            InfinityCellRecord r = s.getOrCreate(LOCKED_ID);
            r.addFluid(fluid(), 1);
            s.markDirty(LOCKED_ID);
            ok(!s.saveAll() && s.isDirtyCell(LOCKED_ID), "real Windows file lock prevents replacement and keeps dirty");
            eq(123L, s.inspectCell(LOCKED_ID).getFluidAmount(fluid()), "old locked file still contains original data");
        } else {
            verifyUsageHintTranslations();
            verifyLegacyAndSnapshots();
            verifyConcurrentExtractionAndCache();
            verifyStore(root);
            InfinityCellStorage s = store(root.resolve("locked"));
            s.getOrCreate(LOCKED_ID).addFluid(fluid(), 123);
            s.markDirty(LOCKED_ID);
            ok(s.saveAll(), "prepare locked existing file");
        }
        System.out.println("ALL CHECKS PASSED: " + checks);
    }
}
