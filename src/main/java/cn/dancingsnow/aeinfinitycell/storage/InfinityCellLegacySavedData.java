package cn.dancingsnow.aeinfinitycell.storage;

import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.UUID;

import net.minecraft.nbt.NBTTagCompound;
import net.minecraft.nbt.NBTTagList;
import net.minecraft.world.WorldSavedData;

public final class InfinityCellLegacySavedData extends WorldSavedData {

    public static final String DATA_NAME = "aeinfinitycell_infinity_cells";

    private static final String KEY_RECORDS = "records";
    private static final String KEY_ID = "id";
    private static final String KEY_DATA = "data";

    private final Map<UUID, InfinityCellRecord> records = new LinkedHashMap<UUID, InfinityCellRecord>();

    public InfinityCellLegacySavedData(String name) {
        super(name);
    }

    public Map<UUID, InfinityCellRecord> getRecords() {
        return Collections.unmodifiableMap(records);
    }

    private boolean loadedCompletely;

    public boolean isLoadedCompletely() {
        return loadedCompletely;
    }

    @Override
    public void readFromNBT(NBTTagCompound tag) {
        // MapStorage 在 readFromNBT 抛出异常后仍可能保留对象，不能留下半份迁移记录。
        loadedCompletely = false;
        records.clear();
        Map<UUID, InfinityCellRecord> parsed = new LinkedHashMap<>();
        if (!(tag.getTag(KEY_RECORDS) instanceof NBTTagList list)
            || (list.tagCount() > 0 && list.func_150303_d() != 10)) {
            throw new IllegalArgumentException("Invalid legacy cell records");
        }
        for (int i = 0; i < list.tagCount(); i++) {
            NBTTagCompound entry = list.getCompoundTagAt(i);
            UUID id = parseUuid(entry.getString(KEY_ID));
            if (id == null || !entry.hasKey(KEY_DATA, 10) || parsed.containsKey(id)) {
                throw new IllegalArgumentException("Invalid or duplicate legacy cell entry at index " + i);
            }
            InfinityCellRecord record = new InfinityCellRecord();
            record.readFromNBT(entry.getCompoundTag(KEY_DATA));
            parsed.put(id, record);
        }
        records.putAll(parsed);
        loadedCompletely = true;
    }

    @Override
    public void writeToNBT(NBTTagCompound tag) {
        // read-only: only used during migration, never rewritten
    }

    private static UUID parseUuid(String s) {
        try {
            return UUID.fromString(s);
        } catch (IllegalArgumentException ignored) {
            return null;
        }
    }
}
