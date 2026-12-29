package net.minecraftforge.oredict;
import net.minecraft.item.ItemStack;
import java.util.*;
/** Test double: isolated deterministic dictionary, no vanilla/FML boot. Never packaged in mod. */
public final class OreDictionary {
    private static final Map<String,ArrayList<ItemStack>> entries=new LinkedHashMap<>();
    public static void registerOre(String key,ItemStack stack) {
        entries.computeIfAbsent(key,k->new ArrayList<>()).add(stack.copy());
    }
    public static String[] getOreNames(){return entries.keySet().toArray(new String[0]);}
    public static String getOreName(int id){return getOreNames()[id];}
    public static ArrayList<ItemStack> getOres(String name){return entries.getOrDefault(name,new ArrayList<>());}
    public static int[] getOreIDs(ItemStack stack){
        ArrayList<Integer> ids=new ArrayList<>();int id=0;
        for(ArrayList<ItemStack> values:entries.values()){
            for(ItemStack item:values)if(item.getItem()==stack.getItem()&&item.getItemDamage()==stack.getItemDamage()){ids.add(id);break;}
            id++;
        }
        return ids.stream().mapToInt(Integer::intValue).toArray();
    }
}
