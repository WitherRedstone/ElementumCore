package com.chinaex123.elementum_core.data.lang;

import com.chinaex123.elementum_core.ElementumCore;
import com.chinaex123.elementum_core.init.ECElementBlocks;
import com.chinaex123.elementum_core.init.ECElementFluids;
import com.chinaex123.elementum_core.init.ECElementItems;
import com.chinaex123.elementum_core.init.ECIsotopeGases;
import com.chinaex123.elementum_core.init.ECIsotopeItems;
import com.chinaex123.elementum_core.util.ContentRefs;
import net.minecraft.data.PackOutput;
import net.neoforged.neoforge.common.data.LanguageProvider;
import net.neoforged.neoforge.registries.DeferredItem;

import java.util.HashMap;
import java.util.Map;

public abstract class ModLangProvider extends LanguageProvider {

    protected ModLangProvider(PackOutput output, String locale) {
        super(output, ElementumCore.MODID, locale);
    }

    // ==================== 数据表 ====================
    protected abstract String[][] elements();

    protected abstract String[][] minerals();

    // ==================== 翻译模板 ====================
    protected abstract String gasCylinder();

    protected abstract String ingot(String e);

    protected abstract String nugget(String e);

    protected abstract String dust(String e);

    protected abstract String plate(String e);

    protected abstract String rod(String e);

    protected abstract String wire(String e);

    protected abstract String gear(String e);

    protected abstract String crushedRaw(String e);

    protected abstract String raw(String e);

    protected abstract String cylinder(String e);

    protected abstract String block(String e);

    protected abstract String rawBlock(String e);

    protected abstract String ore(String e);

    protected abstract String deepslateOre(String e);

    protected abstract String netherOre(String e);

    protected abstract String endOre(String e);

    protected abstract String fluid(String e);

    protected abstract String bucket(String e);

    protected abstract String fluidBlock(String e);

    protected abstract String gas(String e);

    protected abstract String gasBucket(String e);

    protected abstract String gasBlock(String e);

    protected abstract String mineral(String m);

    protected abstract String deepslateMineral(String m);

    protected abstract String netherMineral(String m);

    protected abstract String endMineral(String m);

    protected abstract String tabMaterial();

    protected abstract String tabItems();

    protected abstract String tabBlocks();

    protected abstract String tabFluids();

    protected abstract String tabGases();

    protected abstract String tabIsotopes();

    /** 溶液的词尾（中文 "溶液" / 英文 " Solution"） */
    protected abstract String solutionSuffix();

    // ==================== 通用生成逻辑 ====================
    @Override
    protected void addTranslations() {
        add("itemGroup.elementum_core.material_item", tabMaterial());
        add("itemGroup.elementum_core.element_item", tabItems());
        add("itemGroup.elementum_core.element_block", tabBlocks());
        add("itemGroup.elementum_core.element_fluid", tabFluids());
        add("itemGroup.elementum_core.element_gas", tabGases());
        add("itemGroup.elementum_core.isotope", tabIsotopes());

        add("item.elementum_core.gas_cylinder", gasCylinder());

        for (String[] entry : elements()) {
            String id = entry[0];
            String name = entry[1];

            // 与原版重复、已改为沿用原版的内容不再生成本模组的翻译键
            ECElementItems.OreItems oreItems = ECElementItems.OreItems.byName(id);
            ECElementBlocks.OreBlocks oreBlocks = ECElementBlocks.OreBlocks.byName(id);

            if (oreItems == null || !ContentRefs.isVanilla(oreItems.INGOT)) {
                add("item.elementum_core." + id + "_ingot", ingot(name));
            }
            if (oreItems == null || !ContentRefs.isVanilla(oreItems.NUGGET)) {
                add("item.elementum_core." + id + "_nugget", nugget(name));
            }
            add("item.elementum_core." + id + "_dust", dust(name));
            add("item.elementum_core." + id + "_plate", plate(name));
            add("item.elementum_core." + id + "_rod", rod(name));
            add("item.elementum_core." + id + "_wire", wire(name));
            add("item.elementum_core." + id + "_gear", gear(name));
            add("item.elementum_core.crushed_raw_" + id, crushedRaw(name));
            if (oreItems == null || !ContentRefs.isVanilla(oreItems.RAW)) {
                add("item.elementum_core.raw_" + id, raw(name));
            }

            if (isGas(id)) {
                add("item.elementum_core." + id + "_cylinder", cylinder(name));
            }

            if (oreBlocks == null || !ContentRefs.isVanilla(oreBlocks.BLOCK)) {
                add("block.elementum_core." + id + "_block", block(name));
            }
            if (oreBlocks == null || !ContentRefs.isVanilla(oreBlocks.RAW_BLOCK)) {
                add("block.elementum_core.raw_" + id + "_block", rawBlock(name));
            }
            if (oreBlocks == null || !ContentRefs.isVanilla(oreBlocks.ORE)) {
                add("block.elementum_core." + id + "_ore", ore(name));
            }
            if (oreBlocks == null || !ContentRefs.isVanilla(oreBlocks.DEEPSLATE_ORE)) {
                add("block.elementum_core.deepslate_" + id + "_ore", deepslateOre(name));
            }
            if (oreBlocks == null || !ContentRefs.isVanilla(oreBlocks.NETHER_ORE)) {
                add("block.elementum_core.nether_" + id + "_ore", netherOre(name));
            }
            if (oreBlocks == null || !ContentRefs.isVanilla(oreBlocks.END_ORE)) {
                add("block.elementum_core.end_" + id + "_ore", endOre(name));
            }

            // --- 常温流体 / 熔化态 --- //
            String fluidLabel = fluidLabel(id, name);
            String fluidBlockLabel = fluidBlockLabel(id, name);
            String bucketLabel = bucketLabel(id, name);
            String fluidId = liquidRegistryId(id);
            add("fluid_type.elementum_core." + fluidId, fluidLabel);
            add("item.elementum_core." + fluidId + "_bucket", bucketLabel);
            add("block.elementum_core." + fluidId, fluidBlockLabel);

            // --- 气体 / 蒸气 --- //
            String gasLabel = gasLabel(id, name);
            String gasBlockLabel = gasBlockLabel(id, name);
            String gasBucketLabel = gasBucketLabel(id, name);
            String gasId = gasRegistryId(id);
            add("fluid_type.elementum_core." + gasId, gasLabel);
            add("item.elementum_core." + gasId + "_bucket", gasBucketLabel);
            add("block.elementum_core." + gasId, gasBlockLabel);
        }

        for (String[] entry : minerals()) {
            String id = entry[0];
            String name = entry[1];
            add("block.elementum_core." + id, mineral(name));
            add("block.elementum_core.deepslate_" + id, deepslateMineral(name));
            add("block.elementum_core.nether_" + id, netherMineral(name));
            add("block.elementum_core.end_" + id, endMineral(name));
        }

        addIsotopeTranslations();
    }

    /**
     * 同位素相关的翻译：单质物品、桶、流体类型、流体方块。
     * 名称统一为「元素名-质量数」，例如 Lithium-7 / 锂-7。
     */
    private void addIsotopeTranslations() {
        Map<String, String> elementNames = new HashMap<>();
        for (String[] entry : elements()) {
            elementNames.put(entry[0], entry[1]);
        }
        // 汞在元素表里是 mercury，但同位素沿用了历史 id hydrargyrum
        elementNames.put("hydrargyrum", elementNames.getOrDefault("mercury", "Mercury"));

        // 同位素单质物品
        for (var item : ECIsotopeItems.ITEMS.getEntries()) {
            String id = item.getId().getPath();
            if (id.endsWith("_bucket")) {
                continue;
            }
            add("item.elementum_core." + id, isotopeName(elementNames, id));
        }

        // 同位素液体：流体类型、流体方块、桶
        // 同位素流体与元素流体共用同一个注册表，同位素 id 一定带连字符（如 liquid_lithium-7），据此区分
        for (var fluid : ECElementFluids.FLUIDS.getEntries()) {
            String id = fluid.getId().getPath();
            if (id.startsWith("flowing_") || !id.contains("-")) {
                continue;
            }
            String name = isotopeName(elementNames, isotopeBaseId(id));
            String label;
            if (id.endsWith("_solution")) {
                label = name + solutionSuffix();
            } else if (id.startsWith("liquid_")) {
                label = liquidFluidPrefix() + name;
            } else {
                label = name;
            }
            add("fluid_type.elementum_core." + id, label);
            add("block.elementum_core." + id, fluidBlock(label));
            add("item.elementum_core." + id + "_bucket", bucket(label));
        }

        // 同位素气体：流体类型、桶
        for (var gas : ECIsotopeGases.GASID.getEntries()) {
            String id = gas.getId().getPath();
            String name = isotopeName(elementNames, isotopeBaseId(id));
            add("fluid_type.elementum_core." + id, name);
            add("item.elementum_core." + id + "_bucket", gasBucket(name));
        }
    }

    /** 从流体 id 里取出同位素 id：去掉 liquid_ 前缀与 _gas / _solution 后缀。 */
    private static String isotopeBaseId(String id) {
        String base = id;
        if (base.startsWith("liquid_")) {
            base = base.substring("liquid_".length());
        }
        if (base.endsWith("_solution")) {
            base = base.substring(0, base.length() - "_solution".length());
        }
        if (base.endsWith("_gas")) {
            base = base.substring(0, base.length() - "_gas".length());
        }
        return base;
    }

    /** 把 isotope id（如 lithium-7）转成显示名（Lithium-7 / 锂-7）。 */
    private static String isotopeName(Map<String, String> elementNames, String isotopeId) {
        int dash = isotopeId.lastIndexOf('-');
        if (dash <= 0) {
            return elementNames.getOrDefault(isotopeId, isotopeId);
        }
        String element = isotopeId.substring(0, dash);
        String mass = isotopeId.substring(dash + 1);
        return elementNames.getOrDefault(element, element) + "-" + mass;
    }

    private static boolean isGas(String id) {
        for (String gas : GAS_ELEMENTS) {
            if (gas.equals(id)) return true;
        }
        return false;
    }

    protected static final String[] GAS_ELEMENTS = {
            "hydrogen", "helium", "nitrogen", "oxygen", "fluorine", "neon",
            "chlorine", "argon", "krypton", "xenon", "radon", "oganesson"
    };

    protected static final String[] LIQUID_ELEMENTS = {
            "mercury", "bromine"
    };

    private static boolean isLiquid(String id) {
        for (String liquid : LIQUID_ELEMENTS) {
            if (liquid.equals(id)) return true;
        }
        return false;
    }

    /**
     * 常温流体注册 id：常态液体（溴/汞）不加前缀，其余加 liquid_ 前缀。
     */
    private String liquidRegistryId(String id) {
        return isLiquid(id) ? id : "liquid_" + id;
    }

    /**
     * 气态注册 id：常温气体加 _gas 后缀，其余加 _vapor 后缀。
     */
    private String gasRegistryId(String id) {
        return isGas(id) ? id + "_gas" : id + "_vapor";
    }

    protected String fluidLabel(String id, String name) {
        if (isLiquid(id)) return fluid(name);   // 常态液体 → 直接叫
        return liquidFluidPrefix() + name;  // 非常态液态 → 加前缀
    }

    protected String fluidBlockLabel(String id, String name) {
        if (isLiquid(id)) return fluidBlock(name);
        return liquidFluidPrefix() + name;
    }

    protected String bucketLabel(String id, String name) {
        if (isLiquid(id)) return bucket(name);
        return bucket(liquidFluidPrefix() + name);
    }

    protected String gasLabel(String id, String name) {
        if (isGas(id)) return name; // 常态气体 → 直接叫
        return name + vaporSuffix();    // 非常态蒸气 → 加后缀
    }

    protected String gasBlockLabel(String id, String name) {
        if (isGas(id)) return name;
        return name + vaporSuffix();
    }

    protected String gasBucketLabel(String id, String name) {
        if (isGas(id)) return gasBucket(name);
        return bucket(name + vaporSuffix());
    }

    /**
     * 非常态液态的前缀（气态元素液化 / 固态元素熔化）。中文"液态 "，英文"liquid "。
     */
    protected String liquidFluidPrefix() {
        return "液态";
    }

    /**
     * 非常态气态的后缀（液态元素蒸发 / 固态元素升华）。中文"蒸气"，英文"vapor"。
     */
    protected String vaporSuffix() {
        return "蒸气";
    }
}