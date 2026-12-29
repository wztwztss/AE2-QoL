package com.wztwzt.ae2_qof.wildcard;
import java.lang.reflect.Method;
import java.util.*;
import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraft.nbt.NBTTagList;
import net.minecraftforge.oredict.OreDictionary;

public class WildcardRegression {
    private static int checks, failures;
    private static int id=20000;
    private static Item item(String name) {
        Item x=new Item() { @Override public String getItemStackDisplayName(ItemStack stack) { return name; } }.setUnlocalizedName(name);
        try {
            Method raw=Item.itemRegistry.getClass().getDeclaredMethod("addObjectRaw",int.class,String.class,Object.class);
            raw.setAccessible(true); raw.invoke(Item.itemRegistry,id++,"audit:"+name,x);
            Method delegate=x.delegate.getClass().getDeclaredMethod("setName",String.class);
            delegate.setAccessible(true); delegate.invoke(x.delegate,"audit:"+name);
        } catch (ReflectiveOperationException e) { throw new AssertionError(e); }
        return x;
    }
    private static Item ore(String name, String ore) {
        Item x=item(name); OreDictionary.registerOre(ore,new ItemStack(x)); return x;
    }
    private static NBTTagCompound slot(Item x,int count) {
        NBTTagCompound n=new NBTTagCompound();
        new ItemStack(x,1).writeToNBT(n);
        n.setInteger("Count", count); n.setLong("Cnt",count);
        return n;
    }
    private static NBTTagList list(NBTTagCompound... slots) {
        NBTTagList n=new NBTTagList(); for(NBTTagCompound s:slots)n.appendTag(s); return n;
    }
    private static ItemStack pattern(Item pattern, NBTTagList in,NBTTagList out, SmartWildcardState state) {
        ItemStack x=new ItemStack(pattern); NBTTagCompound tag=new NBTTagCompound();
        tag.setTag("in",in); tag.setTag("out",out); x.setTagCompound(tag); state.write(x); return x;
    }
    private static SmartWildcardExpander.Result expand(ItemStack x, SmartWildcardState s) throws Exception {
        Method m=SmartWildcardExpander.class.getDeclaredMethod("doExpand",ItemStack.class,SmartWildcardState.class,int.class);
        m.setAccessible(true);return (SmartWildcardExpander.Result)m.invoke(null,x,s,64);
    }
    private static NBTTagCompound at(ItemStack x,String k,int i) {return x.getTagCompound().getTagList(k,10).getCompoundTagAt(i);}
    private static Item itemAt(ItemStack x,String k,int i) {
        ItemStack y=ItemStack.loadItemStackFromNBT(at(x,k,i));return y==null?null:y.getItem();
    }
    private static ItemStack find(SmartWildcardExpander.Result result,Item input) {
        for(ItemStack x:result.patterns) if(itemAt(x,"in",0)==input)return x;
        throw new AssertionError("candidate missing: "+input);
    }
    private static void check(boolean b,String label) {
        checks++; if (!b) { failures++; System.out.println("FAIL "+label); } else System.out.println("PASS "+label);
    }
    public static void main(String[] args) throws Exception {

        Item a=ore("ingotA","auditIngotAlpha"), b=ore("ingotB","auditIngotBeta");
        Item da=ore("dustA","auditDustAlpha"), db=ore("dustB","auditDustBeta");
        Item pa=ore("plateA","auditPlateAlpha"), pb=ore("plateB","auditPlateBeta");
        Item sa=ore("sheetA","auditSheetAlpha"), sb=ore("sheetB","auditSheetBeta");
        Item fixed=item("fixed"), pattern=item("pattern");
        SmartWildcardState state=new SmartWildcardState();
        SmartWildcardState.Rule r0=new SmartWildcardState.Rule(0,true,"auditIngot*",2,"auditPlate*",true,7);
        SmartWildcardState.Rule r1=new SmartWildcardState.Rule(1,true,"auditDust*",3,"auditSheet*",true,9);
        r0.excludes.add("Other"); state.rules.add(r0); state.rules.add(r1);
        NBTTagCompound fixedIn=slot(fixed,300); fixedIn.setString("extra","keep");
        NBTTagCompound fixedOut=slot(fixed,513); fixedOut.setString("extra","keep");
        ItemStack template=pattern(pattern,list(slot(a,1),slot(da,1),fixedIn),list(slot(pa,1),slot(sa,1),fixedOut),state);
        SmartWildcardExpander.Result result=expand(template,state);
        check(result.patterns.size()==2,"two materials intersect");
        ItemStack beta=find(result,b);
        check(itemAt(beta,"in",1)==db,"second rule uses its own ore type");
        check(at(beta,"in",0).getInteger("Count")==2 && at(beta,"in",1).getInteger("Count")==3,"per-rule input amounts");
        check(itemAt(beta,"out",0)==pb,"explicit output row zero");
        check(itemAt(beta,"out",1)==sb,"explicit output row one");
        check(at(beta,"out",0).getInteger("Count")==7 && at(beta,"out",1).getInteger("Count")==9,"explicit output amounts");
        check(at(beta,"in",2).equals(fixedIn),"fixed input NBT preserved");
        check(at(beta,"out",2).equals(fixedOut),"fixed output NBT and Count 513 preserved");
        check(r0.copy().excludes.equals(r0.excludes),"rule copy preserves exclusions");
        r0.copy().excludes.add("New"); check(r0.excludes.size()==1,"rule copy does not alias excludes");
        check(ItemStack.loadItemStackFromNBT(at(template,"in",0)).getItem()==a,"template unchanged");
        state.blacklist.add("auditDustBeta");
        check(expand(template,state).patterns.size()==1,"blacklist checks second input ore");
        state.blacklist.clear();
        state.blacklist.add("auditSheetBeta");
        check(expand(template,state).patterns.size()==1,"blacklist checks second output ore");
        state.blacklist.clear();
        r1.excludes.add("Beta");
        check(expand(template,state).patterns.size()==1,"per-rule exclusion intersects");
        r1.excludes.clear();
        String originalMatcher=r1.outMatcher;
        ore("singleOutput","singleOutputAlpha");
        r1.outMatcher="singleOutput*";
        check(expand(template,state).patterns.size()==1,"missing explicit output never falls back to original template");
        r1.outMatcher=originalMatcher;
        r0.amount=(long)Integer.MAX_VALUE+1;
        check("invalid-rule".equals(expand(template,state).reason),"oversized input rejected");
        r0.amount=2;
        r1.outAmount=(long)Integer.MAX_VALUE+1;
        check("invalid-rule".equals(expand(template,state).reason),"oversized output rejected");
        r1.outAmount=9;
        state.rules.add(r0.copy());
        check("invalid-rule".equals(expand(template,state).reason),"duplicate input rule rejected");
        state.rules.remove(state.rules.size()-1);
        state.rules.add(new SmartWildcardState.Rule(99,true,"auditIngot*",1));
        check("invalid-rule".equals(expand(template,state).reason),"out of range rule rejected");
        state.rules.remove(state.rules.size()-1);

        // Default implicit rule, with an explicit quantity but an inferred material-specific output.
        Item iron=ore("iron","ingotAlpha"), copper=ore("copper","ingotBeta");
        Item ironPlate=ore("ironPlate","plateAlpha"), copperPlate=ore("copperPlate","plateBeta");
        SmartWildcardState implicit=new SmartWildcardState();
        implicit.rules.add(new SmartWildcardState.Rule(0,true,"INGOT*",5,"",true,512));
        ItemStack single=pattern(pattern,list(slot(iron,1),new NBTTagCompound()),list(slot(ironPlate,2),fixedOut),implicit);
        SmartWildcardExpander.Result implicitResult=expand(single,implicit);
        check(implicitResult.patterns.size()==2,"case insensitive input and implicit output");
        ItemStack implicitBeta=find(implicitResult,copper);
        check(itemAt(implicitBeta,"out",0)==copperPlate,"implicit output follows candidate material");
        check(at(implicitBeta,"out",0).getInteger("Count")==512,"quantity-only rule retains material substitution");
        check(implicitBeta.getTagCompound().getTagList("in",10).tagCount()==2 && at(implicitBeta,"in",1).hasNoTags(),"empty slot retained");
        check(at(implicitBeta,"out",1).equals(fixedOut),"implicit byproduct untouched");

        // Public entry point: cached results are snapshots, and item identity participates in cache key.
        SmartWildcardExpander.clearCache();
        com.wztwzt.ae2_qof.Config.smartWildcardExpandCap=64;
        state.write(template);
        SmartWildcardExpander.Result first=SmartWildcardExpander.expand(template,null);
        check(first.patterns.size()==2,"public expansion");
        ItemStack mutated=first.patterns.get(0);
        mutated.getTagCompound().setString("auditMutation","caller");
        SmartWildcardExpander.Result second=SmartWildcardExpander.expand(template,null);
        check(!second.patterns.get(0).getTagCompound().hasKey("auditMutation"),"cache isolated from first caller");
        second.patterns.get(0).getTagCompound().setString("auditMutation","cached caller");
        check(!SmartWildcardExpander.expand(template,null).patterns.get(0).getTagCompound().hasKey("auditMutation"),"cache hit is independent copy");
        Item otherPattern=item("pattern2");
        ItemStack other=new ItemStack(otherPattern);
        other.setTagCompound((NBTTagCompound)template.getTagCompound().copy());
        check(SmartWildcardExpander.expand(other,null).patterns.get(0).getItem()==otherPattern,"cache discriminates pattern item");
        SmartWildcardExpander.clearCache();
        System.out.println("Wildcard checks: "+checks+", failures: "+failures);
        if(failures!=0) throw new AssertionError(failures+" checks failed");
    }
}
