package com.chinaex123.elementum_core.init;

import com.chinaex123.elementum_core.ElementumCore;
import com.chinaex123.elementum_core.util.ContentRefs;
import net.minecraft.world.item.*;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.neoforge.registries.DeferredHolder;
import net.neoforged.neoforge.registries.DeferredItem;
import net.neoforged.neoforge.registries.DeferredRegister;
import org.jetbrains.annotations.Nullable;

import java.util.ArrayList;
import java.util.List;
import java.util.function.Consumer;

/** 120个元素物品 */
public class ECElementItems {
    public static final DeferredRegister.Items ITEMS = DeferredRegister.createItems(ElementumCore.MODID);
    public static Item.Properties bucketProps() {
        return new Item.Properties().stacksTo(1).craftRemainder(Items.BUCKET);
    }

    // ==================== 120个元素，对应锭/粒/齿轮/板/粉/棍/线/粉碎矿/粗矿 ====================
    /** 氢 */
    public static final OreItems HYDROGEN = new OreItems("hydrogen", Rarity.EPIC);
    /** 氦 */
    public static final OreItems HELIUM = new OreItems("helium", Rarity.EPIC);
    /** 锂 */
    public static final OreItems LITHIUM = new OreItems("lithium", Rarity.EPIC);
    /** 铍 */
    public static final OreItems BERYLLIUM = new OreItems("beryllium", Rarity.EPIC);
    /** 硼 */
    public static final OreItems BORON = new OreItems("boron", Rarity.EPIC);
    /** 碳 */
    public static final OreItems CARBON = new OreItems("carbon", Rarity.EPIC);
    /** 氮 */
    public static final OreItems NITROGEN = new OreItems("nitrogen", Rarity.EPIC);
    /** 氧 */
    public static final OreItems OXYGEN = new OreItems("oxygen", Rarity.EPIC);
    /** 氟 */
    public static final OreItems FLUORINE = new OreItems("fluorine", Rarity.EPIC);
    /** 氖 */
    public static final OreItems NEON = new OreItems("neon", Rarity.EPIC);
    /** 钠 */
    public static final OreItems SODIUM = new OreItems("sodium", Rarity.EPIC);
    /** 镁 */
    public static final OreItems MAGNESIUM = new OreItems("magnesium", Rarity.EPIC);
    /** 铝 */
    public static final OreItems ALUMINUM = new OreItems("aluminum", Rarity.EPIC);
    /** 硅 */
    public static final OreItems SILICON = new OreItems("silicon", Rarity.EPIC);
    /** 磷 */
    public static final OreItems PHOSPHORUS = new OreItems("phosphorus", Rarity.EPIC);
    /** 硫 */
    public static final OreItems SULFUR = new OreItems("sulfur", Rarity.EPIC);
    /** 氯 */
    public static final OreItems CHLORINE = new OreItems("chlorine", Rarity.EPIC);
    /** 氩 */
    public static final OreItems ARGON = new OreItems("argon", Rarity.EPIC);
    /** 钾 */
    public static final OreItems POTASSIUM = new OreItems("potassium", Rarity.EPIC);
    /** 钙 */
    public static final OreItems CALCIUM = new OreItems("calcium", Rarity.EPIC);
    /** 钪 */
    public static final OreItems SCANDIUM = new OreItems("scandium", Rarity.EPIC);
    /** 钛 */
    public static final OreItems TITANIUM = new OreItems("titanium", Rarity.EPIC);
    /** 钒 */
    public static final OreItems VANADIUM = new OreItems("vanadium", Rarity.EPIC);
    /** 铬 */
    public static final OreItems CHROMIUM = new OreItems("chromium", Rarity.EPIC);
    /** 锰 */
    public static final OreItems MANGANESE = new OreItems("manganese", Rarity.EPIC);
    /** 铁 */
    public static final OreItems IRON = new OreItems("iron", Rarity.EPIC, Items.IRON_INGOT, Items.IRON_NUGGET, Items.RAW_IRON);
    /** 钴 */
    public static final OreItems COBALT = new OreItems("cobalt", Rarity.EPIC);
    /** 镍 */
    public static final OreItems NICKEL = new OreItems("nickel", Rarity.EPIC);
    /** 铜 */
    public static final OreItems COPPER = new OreItems("copper", Rarity.EPIC);
    /** 锌 */
    public static final OreItems ZINC = new OreItems("zinc", Rarity.EPIC);
    /** 镓 */
    public static final OreItems GALLIUM = new OreItems("gallium", Rarity.EPIC);
    /** 锗 */
    public static final OreItems GERMANIUM = new OreItems("germanium", Rarity.EPIC);
    /** 砷 */
    public static final OreItems ARSENIC = new OreItems("arsenic", Rarity.EPIC);
    /** 硒 */
    public static final OreItems SELENIUM = new OreItems("selenium", Rarity.EPIC);
    /** 溴 */
    public static final OreItems BROMINE = new OreItems("bromine", Rarity.EPIC);
    /** 氪 */
    public static final OreItems KRYPTON = new OreItems("krypton", Rarity.EPIC);
    /** 铷 */
    public static final OreItems RUBIDIUM = new OreItems("rubidium", Rarity.EPIC);
    /** 锶 */
    public static final OreItems STRONTIUM = new OreItems("strontium", Rarity.EPIC);
    /** 钇 */
    public static final OreItems YTTRIUM = new OreItems("yttrium", Rarity.EPIC);
    /** 锆 */
    public static final OreItems ZIRCONIUM = new OreItems("zirconium", Rarity.EPIC);
    /** 铌 */
    public static final OreItems NIOBIUM = new OreItems("niobium", Rarity.EPIC);
    /** 钼 */
    public static final OreItems MOLYBDENUM = new OreItems("molybdenum", Rarity.EPIC);
    /** 锝 */
    public static final OreItems TECHNETIUM = new OreItems("technetium", Rarity.EPIC);
    /** 钌 */
    public static final OreItems RUTHENIUM = new OreItems("ruthenium", Rarity.EPIC);
    /** 铑 */
    public static final OreItems RHODIUM = new OreItems("rhodium", Rarity.EPIC);
    /** 钯 */
    public static final OreItems PALLADIUM = new OreItems("palladium", Rarity.EPIC);
    /** 银 */
    public static final OreItems SILVER = new OreItems("silver", Rarity.EPIC);
    /** 镉 */
    public static final OreItems CADMIUM = new OreItems("cadmium", Rarity.EPIC);
    /** 铟 */
    public static final OreItems INDIUM = new OreItems("indium", Rarity.EPIC);
    /** 锡 */
    public static final OreItems TIN = new OreItems("tin", Rarity.EPIC);
    /** 锑 */
    public static final OreItems ANTIMONY = new OreItems("antimony", Rarity.EPIC);
    /** 碲 */
    public static final OreItems TELLURIUM = new OreItems("tellurium", Rarity.EPIC);
    /** 碘 */
    public static final OreItems IODINE = new OreItems("iodine", Rarity.EPIC);
    /** 氙 */
    public static final OreItems XENON = new OreItems("xenon", Rarity.EPIC);
    /** 铯 */
    public static final OreItems CESIUM = new OreItems("cesium", Rarity.EPIC);
    /** 钡 */
    public static final OreItems BARIUM = new OreItems("barium", Rarity.EPIC);
    /** 镧 */
    public static final OreItems LANTHANUM = new OreItems("lanthanum", Rarity.EPIC);
    /** 铈 */
    public static final OreItems CERIUM = new OreItems("cerium", Rarity.EPIC);
    /** 镨 */
    public static final OreItems PRASEODYMIUM = new OreItems("praseodymium", Rarity.EPIC);
    /** 钕 */
    public static final OreItems NEODYMIUM = new OreItems("neodymium", Rarity.EPIC);
    /** 钷 */
    public static final OreItems PROMETHIUM = new OreItems("promethium", Rarity.EPIC);
    /** 钐 */
    public static final OreItems SAMARIUM = new OreItems("samarium", Rarity.EPIC);
    /** 铕 */
    public static final OreItems EUROPIUM = new OreItems("europium", Rarity.EPIC);
    /** 钆 */
    public static final OreItems GADOLINIUM = new OreItems("gadolinium", Rarity.EPIC);
    /** 铽 */
    public static final OreItems TERBIUM = new OreItems("terbium", Rarity.EPIC);
    /** 镝 */
    public static final OreItems DYSPROSIUM = new OreItems("dysprosium", Rarity.EPIC);
    /** 钬 */
    public static final OreItems HOLMIUM = new OreItems("holmium", Rarity.EPIC);
    /** 铒 */
    public static final OreItems ERBIUM = new OreItems("erbium", Rarity.EPIC);
    /** 铥 */
    public static final OreItems THULIUM = new OreItems("thulium", Rarity.EPIC);
    /** 镱 */
    public static final OreItems YTTERBIUM = new OreItems("ytterbium", Rarity.EPIC);
    /** 镥 */
    public static final OreItems LUTETIUM = new OreItems("lutetium", Rarity.EPIC);
    /** 铪 */
    public static final OreItems HAFNIUM = new OreItems("hafnium", Rarity.EPIC);
    /** 钽 */
    public static final OreItems TANTALUM = new OreItems("tantalum", Rarity.EPIC);
    /** 钨 */
    public static final OreItems TUNGSTEN = new OreItems("tungsten", Rarity.EPIC);
    /** 铼 */
    public static final OreItems RHENIUM = new OreItems("rhenium", Rarity.EPIC);
    /** 锇 */
    public static final OreItems OSMIUM = new OreItems("osmium", Rarity.EPIC);
    /** 铱 */
    public static final OreItems IRIDIUM = new OreItems("iridium", Rarity.EPIC);
    /** 铂 */
    public static final OreItems PLATINUM = new OreItems("platinum", Rarity.EPIC);
    /** 金 */
    public static final OreItems GOLD = new OreItems("gold", Rarity.EPIC, Items.GOLD_INGOT, Items.GOLD_NUGGET, Items.RAW_GOLD);
    /** 汞 */
    public static final OreItems MERCURY = new OreItems("mercury", Rarity.EPIC);
    /** 铊 */
    public static final OreItems THALLIUM = new OreItems("thallium", Rarity.EPIC);
    /** 铅 */
    public static final OreItems LEAD = new OreItems("lead", Rarity.EPIC);
    /** 铋 */
    public static final OreItems BISMUTH = new OreItems("bismuth", Rarity.EPIC);
    /** 钋 */
    public static final OreItems POLONIUM = new OreItems("polonium", Rarity.EPIC);
    /** 砹 */
    public static final OreItems ASTATINE = new OreItems("astatine", Rarity.EPIC);
    /** 氡 */
    public static final OreItems RADON = new OreItems("radon", Rarity.EPIC);
    /** 钫 */
    public static final OreItems FRANCIUM = new OreItems("francium", Rarity.EPIC);
    /** 镭 */
    public static final OreItems RADIUM = new OreItems("radium", Rarity.EPIC);
    /** 锕 */
    public static final OreItems ACTINIUM = new OreItems("actinium", Rarity.EPIC);
    /** 钍 */
    public static final OreItems THORIUM = new OreItems("thorium", Rarity.EPIC);
    /** 镤 */
    public static final OreItems PROTACTINIUM = new OreItems("protactinium", Rarity.EPIC);
    /** 铀 */
    public static final OreItems URANIUM = new OreItems("uranium", Rarity.EPIC);
    /** 镎 */
    public static final OreItems NEPTUNIUM = new OreItems("neptunium", Rarity.EPIC);
    /** 钚 */
    public static final OreItems PLUTONIUM = new OreItems("plutonium", Rarity.EPIC);
    /** 镅 */
    public static final OreItems AMERICIUM = new OreItems("americium", Rarity.EPIC);
    /** 锔 */
    public static final OreItems CURIUM = new OreItems("curium", Rarity.EPIC);
    /** 锫 */
    public static final OreItems BERKELIUM = new OreItems("berkelium", Rarity.EPIC);
    /** 锎 */
    public static final OreItems CALIFORNIUM = new OreItems("californium", Rarity.EPIC);
    /** 锿 */
    public static final OreItems EINSTEINIUM = new OreItems("einsteinium", Rarity.EPIC);
    /** 镄 */
    public static final OreItems FERMIUM = new OreItems("fermium", Rarity.EPIC);
    /** 钔 */
    public static final OreItems MENDELEVIUM = new OreItems("mendelevium", Rarity.EPIC);
    /** 锘 */
    public static final OreItems NOBELIUM = new OreItems("nobelium", Rarity.EPIC);
    /** 铹 */
    public static final OreItems LAWRENCIUM = new OreItems("lawrencium", Rarity.EPIC);
    /** 𬬻 */
    public static final OreItems RUTHERFORDIUM = new OreItems("rutherfordium", Rarity.EPIC);
    /** 𬭊 */
    public static final OreItems DUBNIUM = new OreItems("dubnium", Rarity.EPIC);
    /** 𬭳 */
    public static final OreItems SEABORGIUM = new OreItems("seaborgium", Rarity.EPIC);
    /** 𬭛 */
    public static final OreItems BOHRIUM = new OreItems("bohrium", Rarity.EPIC);
    /** 𬭶 */
    public static final OreItems HASSIUM = new OreItems("hassium", Rarity.EPIC);
    /** 鿏 */
    public static final OreItems MEITNERIUM = new OreItems("meitnerium", Rarity.EPIC);
    /** 𫟼 */
    public static final OreItems DARMSTADTIUM = new OreItems("darmstadtium", Rarity.EPIC);
    /** 𬬭 */
    public static final OreItems ROENTGENIUM = new OreItems("roentgenium", Rarity.EPIC);
    /** 鿔 */
    public static final OreItems COPERNICIUM = new OreItems("copernicium", Rarity.EPIC);
    /** 鿭 */
    public static final OreItems NIHONIUM = new OreItems("nihonium", Rarity.EPIC);
    /** 𫓧 */
    public static final OreItems FLEROVIUM = new OreItems("flerovium", Rarity.EPIC);
    /** 镆 */
    public static final OreItems MOSCOVIUM = new OreItems("moscovium", Rarity.EPIC);
    /** 𫟷 */
    public static final OreItems LIVERMORIUM = new OreItems("livermorium", Rarity.EPIC);
    /** 鿬 */
    public static final OreItems TENNESSINE = new OreItems("tennessine", Rarity.EPIC);
    /** 鿫 */
    public static final OreItems OGANESSON = new OreItems("oganesson", Rarity.EPIC);
    /** 鑨 */
    public static final OreItems LONGIUM = new OreItems("longium", Rarity.EPIC);
    /** 镾 */
    public static final OreItems MYSTERIUM = new OreItems("mysterium", Rarity.EPIC);

    // ==================== 120个元素的流体桶 ====================
    /** 氢桶 */
    public static final DeferredItem<BucketItem> LIQUID_HYDROGEN_BUCKET = ITEMS.registerItem("liquid_hydrogen_bucket", props -> new BucketItem(ECElementFluids.LIQUID_HYDROGEN.source.get(),props), ECElementItems::bucketProps);
    /** 氦桶 */
    public static final DeferredItem<BucketItem> LIQUID_HELIUM_BUCKET = ITEMS.registerItem("liquid_helium_bucket", props -> new BucketItem(ECElementFluids.LIQUID_HELIUM.source.get(),props), ECElementItems::bucketProps);
    /** 锂桶 */
    public static final DeferredItem<BucketItem> LIQUID_LITHIUM_BUCKET = ITEMS.registerItem("liquid_lithium_bucket", props -> new BucketItem(ECElementFluids.LIQUID_LITHIUM.source.get(),props), ECElementItems::bucketProps);
    /** 铍桶 */
    public static final DeferredItem<BucketItem> LIQUID_BERYLLIUM_BUCKET = ITEMS.registerItem("liquid_beryllium_bucket", props -> new BucketItem(ECElementFluids.LIQUID_BERYLLIUM.source.get(),props), ECElementItems::bucketProps);
    /** 硼桶 */
    public static final DeferredItem<BucketItem> LIQUID_BORON_BUCKET = ITEMS.registerItem("liquid_boron_bucket", props -> new BucketItem(ECElementFluids.LIQUID_BORON.source.get(),props), ECElementItems::bucketProps);
    /** 碳桶 */
    public static final DeferredItem<BucketItem> LIQUID_CARBON_BUCKET = ITEMS.registerItem("liquid_carbon_bucket", props -> new BucketItem(ECElementFluids.LIQUID_CARBON.source.get(),props), ECElementItems::bucketProps);
    /** 氮桶 */
    public static final DeferredItem<BucketItem> LIQUID_NITROGEN_BUCKET = ITEMS.registerItem("liquid_nitrogen_bucket", props -> new BucketItem(ECElementFluids.LIQUID_NITROGEN.source.get(),props), ECElementItems::bucketProps);
    /** 氧桶 */
    public static final DeferredItem<BucketItem> LIQUID_OXYGEN_BUCKET = ITEMS.registerItem("liquid_oxygen_bucket", props -> new BucketItem(ECElementFluids.LIQUID_OXYGEN.source.get(),props), ECElementItems::bucketProps);
    /** 氟桶 */
    public static final DeferredItem<BucketItem> LIQUID_FLUORINE_BUCKET = ITEMS.registerItem("liquid_fluorine_bucket", props -> new BucketItem(ECElementFluids.LIQUID_FLUORINE.source.get(),props), ECElementItems::bucketProps);
    /** 氖桶 */
    public static final DeferredItem<BucketItem> LIQUID_NEON_BUCKET = ITEMS.registerItem("liquid_neon_bucket", props -> new BucketItem(ECElementFluids.LIQUID_NEON.source.get(),props), ECElementItems::bucketProps);
    /** 钠桶 */
    public static final DeferredItem<BucketItem> LIQUID_SODIUM_BUCKET = ITEMS.registerItem("liquid_sodium_bucket", props -> new BucketItem(ECElementFluids.LIQUID_SODIUM.source.get(),props), ECElementItems::bucketProps);
    /** 镁桶 */
    public static final DeferredItem<BucketItem> LIQUID_MAGNESIUM_BUCKET = ITEMS.registerItem("liquid_magnesium_bucket", props -> new BucketItem(ECElementFluids.LIQUID_MAGNESIUM.source.get(),props), ECElementItems::bucketProps);
    /** 铝桶 */
    public static final DeferredItem<BucketItem> LIQUID_ALUMINUM_BUCKET = ITEMS.registerItem("liquid_aluminum_bucket", props -> new BucketItem(ECElementFluids.LIQUID_ALUMINUM.source.get(),props), ECElementItems::bucketProps);
    /** 硅桶 */
    public static final DeferredItem<BucketItem> LIQUID_SILICON_BUCKET = ITEMS.registerItem("liquid_silicon_bucket", props -> new BucketItem(ECElementFluids.LIQUID_SILICON.source.get(),props), ECElementItems::bucketProps);
    /** 磷桶 */
    public static final DeferredItem<BucketItem> LIQUID_PHOSPHORUS_BUCKET = ITEMS.registerItem("liquid_phosphorus_bucket", props -> new BucketItem(ECElementFluids.LIQUID_PHOSPHORUS.source.get(),props), ECElementItems::bucketProps);
    /** 硫桶 */
    public static final DeferredItem<BucketItem> LIQUID_SULFUR_BUCKET = ITEMS.registerItem("liquid_sulfur_bucket", props -> new BucketItem(ECElementFluids.LIQUID_SULFUR.source.get(),props), ECElementItems::bucketProps);
    /** 氯桶 */
    public static final DeferredItem<BucketItem> LIQUID_CHLORINE_BUCKET = ITEMS.registerItem("liquid_chlorine_bucket", props -> new BucketItem(ECElementFluids.LIQUID_CHLORINE.source.get(),props), ECElementItems::bucketProps);
    /** 氩桶 */
    public static final DeferredItem<BucketItem> LIQUID_ARGON_BUCKET = ITEMS.registerItem("liquid_argon_bucket", props -> new BucketItem(ECElementFluids.LIQUID_ARGON.source.get(),props), ECElementItems::bucketProps);
    /** 钾桶 */
    public static final DeferredItem<BucketItem> LIQUID_POTASSIUM_BUCKET = ITEMS.registerItem("liquid_potassium_bucket", props -> new BucketItem(ECElementFluids.LIQUID_POTASSIUM.source.get(),props), ECElementItems::bucketProps);
    /** 钙桶 */
    public static final DeferredItem<BucketItem> LIQUID_CALCIUM_BUCKET = ITEMS.registerItem("liquid_calcium_bucket", props -> new BucketItem(ECElementFluids.LIQUID_CALCIUM.source.get(),props), ECElementItems::bucketProps);
    /** 钪桶 */
    public static final DeferredItem<BucketItem> LIQUID_SCANDIUM_BUCKET = ITEMS.registerItem("liquid_scandium_bucket", props -> new BucketItem(ECElementFluids.LIQUID_SCANDIUM.source.get(),props), ECElementItems::bucketProps);
    /** 钛桶 */
    public static final DeferredItem<BucketItem> LIQUID_TITANIUM_BUCKET = ITEMS.registerItem("liquid_titanium_bucket", props -> new BucketItem(ECElementFluids.LIQUID_TITANIUM.source.get(),props), ECElementItems::bucketProps);
    /** 钒桶 */
    public static final DeferredItem<BucketItem> LIQUID_VANADIUM_BUCKET = ITEMS.registerItem("liquid_vanadium_bucket", props -> new BucketItem(ECElementFluids.LIQUID_VANADIUM.source.get(),props), ECElementItems::bucketProps);
    /** 铬桶 */
    public static final DeferredItem<BucketItem> LIQUID_CHROMIUM_BUCKET = ITEMS.registerItem("liquid_chromium_bucket", props -> new BucketItem(ECElementFluids.LIQUID_CHROMIUM.source.get(),props), ECElementItems::bucketProps);
    /** 锰桶 */
    public static final DeferredItem<BucketItem> LIQUID_MANGANESE_BUCKET = ITEMS.registerItem("liquid_manganese_bucket", props -> new BucketItem(ECElementFluids.LIQUID_MANGANESE.source.get(),props), ECElementItems::bucketProps);
    /** 铁桶 */
    public static final DeferredItem<BucketItem> LIQUID_IRON_BUCKET = ITEMS.registerItem("liquid_iron_bucket", props -> new BucketItem(ECElementFluids.LIQUID_IRON.source.get(),props), ECElementItems::bucketProps);
    /** 钴桶 */
    public static final DeferredItem<BucketItem> LIQUID_COBALT_BUCKET = ITEMS.registerItem("liquid_cobalt_bucket", props -> new BucketItem(ECElementFluids.LIQUID_COBALT.source.get(),props), ECElementItems::bucketProps);
    /** 镍桶 */
    public static final DeferredItem<BucketItem> LIQUID_NICKEL_BUCKET = ITEMS.registerItem("liquid_nickel_bucket", props -> new BucketItem(ECElementFluids.LIQUID_NICKEL.source.get(),props), ECElementItems::bucketProps);
    /** 铜桶 */
    public static final DeferredItem<BucketItem> LIQUID_COPPER_BUCKET = ITEMS.registerItem("liquid_copper_bucket", props -> new BucketItem(ECElementFluids.LIQUID_COPPER.source.get(),props), ECElementItems::bucketProps);
    /** 锌桶 */
    public static final DeferredItem<BucketItem> LIQUID_ZINC_BUCKET = ITEMS.registerItem("liquid_zinc_bucket", props -> new BucketItem(ECElementFluids.LIQUID_ZINC.source.get(),props), ECElementItems::bucketProps);
    /** 镓桶 */
    public static final DeferredItem<BucketItem> LIQUID_GALLIUM_BUCKET = ITEMS.registerItem("liquid_gallium_bucket", props -> new BucketItem(ECElementFluids.LIQUID_GALLIUM.source.get(),props), ECElementItems::bucketProps);
    /** 锗桶 */
    public static final DeferredItem<BucketItem> LIQUID_GERMANIUM_BUCKET = ITEMS.registerItem("liquid_germanium_bucket", props -> new BucketItem(ECElementFluids.LIQUID_GERMANIUM.source.get(),props), ECElementItems::bucketProps);
    /** 砷桶 */
    public static final DeferredItem<BucketItem> LIQUID_ARSENIC_BUCKET = ITEMS.registerItem("liquid_arsenic_bucket", props -> new BucketItem(ECElementFluids.LIQUID_ARSENIC.source.get(),props), ECElementItems::bucketProps);
    /** 硒桶 */
    public static final DeferredItem<BucketItem> LIQUID_SELENIUM_BUCKET = ITEMS.registerItem("liquid_selenium_bucket", props -> new BucketItem(ECElementFluids.LIQUID_SELENIUM.source.get(),props), ECElementItems::bucketProps);
    /** 溴桶 */
    public static final DeferredItem<BucketItem> BROMINE_BUCKET = ITEMS.registerItem("bromine_bucket", props -> new BucketItem(ECElementFluids.BROMINE.source.get(),props), ECElementItems::bucketProps);
    /** 氪桶 */
    public static final DeferredItem<BucketItem> LIQUID_KRYPTON_BUCKET = ITEMS.registerItem("liquid_krypton_bucket", props -> new BucketItem(ECElementFluids.LIQUID_KRYPTON.source.get(),props), ECElementItems::bucketProps);
    /** 铷桶 */
    public static final DeferredItem<BucketItem> LIQUID_RUBIDIUM_BUCKET = ITEMS.registerItem("liquid_rubidium_bucket", props -> new BucketItem(ECElementFluids.LIQUID_RUBIDIUM.source.get(),props), ECElementItems::bucketProps);
    /** 锶桶 */
    public static final DeferredItem<BucketItem> LIQUID_STRONTIUM_BUCKET = ITEMS.registerItem("liquid_strontium_bucket", props -> new BucketItem(ECElementFluids.LIQUID_STRONTIUM.source.get(),props), ECElementItems::bucketProps);
    /** 钇桶 */
    public static final DeferredItem<BucketItem> LIQUID_YTTRIUM_BUCKET = ITEMS.registerItem("liquid_yttrium_bucket", props -> new BucketItem(ECElementFluids.LIQUID_YTTRIUM.source.get(),props), ECElementItems::bucketProps);
    /** 锆桶 */
    public static final DeferredItem<BucketItem> LIQUID_ZIRCONIUM_BUCKET = ITEMS.registerItem("liquid_zirconium_bucket", props -> new BucketItem(ECElementFluids.LIQUID_ZIRCONIUM.source.get(),props), ECElementItems::bucketProps);
    /** 铌桶 */
    public static final DeferredItem<BucketItem> LIQUID_NIOBIUM_BUCKET = ITEMS.registerItem("liquid_niobium_bucket", props -> new BucketItem(ECElementFluids.LIQUID_NIOBIUM.source.get(),props), ECElementItems::bucketProps);
    /** 钼桶 */
    public static final DeferredItem<BucketItem> LIQUID_MOLYBDENUM_BUCKET = ITEMS.registerItem("liquid_molybdenum_bucket", props -> new BucketItem(ECElementFluids.LIQUID_MOLYBDENUM.source.get(),props), ECElementItems::bucketProps);
    /** 锝桶 */
    public static final DeferredItem<BucketItem> LIQUID_TECHNETIUM_BUCKET = ITEMS.registerItem("liquid_technetium_bucket", props -> new BucketItem(ECElementFluids.LIQUID_TECHNETIUM.source.get(),props), ECElementItems::bucketProps);
    /** 钌桶 */
    public static final DeferredItem<BucketItem> LIQUID_RUTHENIUM_BUCKET = ITEMS.registerItem("liquid_ruthenium_bucket", props -> new BucketItem(ECElementFluids.LIQUID_RUTHENIUM.source.get(),props), ECElementItems::bucketProps);
    /** 铑桶 */
    public static final DeferredItem<BucketItem> LIQUID_RHODIUM_BUCKET = ITEMS.registerItem("liquid_rhodium_bucket", props -> new BucketItem(ECElementFluids.LIQUID_RHODIUM.source.get(),props), ECElementItems::bucketProps);
    /** 钯桶 */
    public static final DeferredItem<BucketItem> LIQUID_PALLADIUM_BUCKET = ITEMS.registerItem("liquid_palladium_bucket", props -> new BucketItem(ECElementFluids.LIQUID_PALLADIUM.source.get(),props), ECElementItems::bucketProps);
    /** 银桶 */
    public static final DeferredItem<BucketItem> LIQUID_SILVER_BUCKET = ITEMS.registerItem("liquid_silver_bucket", props -> new BucketItem(ECElementFluids.LIQUID_SILVER.source.get(),props), ECElementItems::bucketProps);
    /** 镉桶 */
    public static final DeferredItem<BucketItem> LIQUID_CADMIUM_BUCKET = ITEMS.registerItem("liquid_cadmium_bucket", props -> new BucketItem(ECElementFluids.LIQUID_CADMIUM.source.get(),props), ECElementItems::bucketProps);
    /** 铟桶 */
    public static final DeferredItem<BucketItem> LIQUID_INDIUM_BUCKET = ITEMS.registerItem("liquid_indium_bucket", props -> new BucketItem(ECElementFluids.LIQUID_INDIUM.source.get(),props), ECElementItems::bucketProps);
    /** 锡桶 */
    public static final DeferredItem<BucketItem> LIQUID_TIN_BUCKET = ITEMS.registerItem("liquid_tin_bucket", props -> new BucketItem(ECElementFluids.LIQUID_TIN.source.get(),props), ECElementItems::bucketProps);
    /** 锑桶 */
    public static final DeferredItem<BucketItem> LIQUID_ANTIMONY_BUCKET = ITEMS.registerItem("liquid_antimony_bucket", props -> new BucketItem(ECElementFluids.LIQUID_ANTIMONY.source.get(),props), ECElementItems::bucketProps);
    /** 碲桶 */
    public static final DeferredItem<BucketItem> LIQUID_TELLURIUM_BUCKET = ITEMS.registerItem("liquid_tellurium_bucket", props -> new BucketItem(ECElementFluids.LIQUID_TELLURIUM.source.get(),props), ECElementItems::bucketProps);
    /** 碘桶 */
    public static final DeferredItem<BucketItem> LIQUID_IODINE_BUCKET = ITEMS.registerItem("liquid_iodine_bucket", props -> new BucketItem(ECElementFluids.LIQUID_IODINE.source.get(),props), ECElementItems::bucketProps);
    /** 氙桶 */
    public static final DeferredItem<BucketItem> LIQUID_XENON_BUCKET = ITEMS.registerItem("liquid_xenon_bucket", props -> new BucketItem(ECElementFluids.LIQUID_XENON.source.get(),props), ECElementItems::bucketProps);
    /** 铯桶 */
    public static final DeferredItem<BucketItem> LIQUID_CESIUM_BUCKET = ITEMS.registerItem("liquid_cesium_bucket", props -> new BucketItem(ECElementFluids.LIQUID_CESIUM.source.get(),props), ECElementItems::bucketProps);
    /** 钡桶 */
    public static final DeferredItem<BucketItem> LIQUID_BARIUM_BUCKET = ITEMS.registerItem("liquid_barium_bucket", props -> new BucketItem(ECElementFluids.LIQUID_BARIUM.source.get(),props), ECElementItems::bucketProps);
    /** 镧桶 */
    public static final DeferredItem<BucketItem> LIQUID_LANTHANUM_BUCKET = ITEMS.registerItem("liquid_lanthanum_bucket", props -> new BucketItem(ECElementFluids.LIQUID_LANTHANUM.source.get(),props), ECElementItems::bucketProps);
    /** 铈桶 */
    public static final DeferredItem<BucketItem> LIQUID_CERIUM_BUCKET = ITEMS.registerItem("liquid_cerium_bucket", props -> new BucketItem(ECElementFluids.LIQUID_CERIUM.source.get(),props), ECElementItems::bucketProps);
    /** 镨桶 */
    public static final DeferredItem<BucketItem> LIQUID_PRASEODYMIUM_BUCKET = ITEMS.registerItem("liquid_praseodymium_bucket", props -> new BucketItem(ECElementFluids.LIQUID_PRASEODYMIUM.source.get(),props), ECElementItems::bucketProps);
    /** 钕桶 */
    public static final DeferredItem<BucketItem> LIQUID_NEODYMIUM_BUCKET = ITEMS.registerItem("liquid_neodymium_bucket", props -> new BucketItem(ECElementFluids.LIQUID_NEODYMIUM.source.get(),props), ECElementItems::bucketProps);
    /** 钷桶 */
    public static final DeferredItem<BucketItem> LIQUID_PROMETHIUM_BUCKET = ITEMS.registerItem("liquid_promethium_bucket", props -> new BucketItem(ECElementFluids.LIQUID_PROMETHIUM.source.get(),props), ECElementItems::bucketProps);
    /** 钐桶 */
    public static final DeferredItem<BucketItem> LIQUID_SAMARIUM_BUCKET = ITEMS.registerItem("liquid_samarium_bucket", props -> new BucketItem(ECElementFluids.LIQUID_SAMARIUM.source.get(),props), ECElementItems::bucketProps);
    /** 铕桶 */
    public static final DeferredItem<BucketItem> LIQUID_EUROPIUM_BUCKET = ITEMS.registerItem("liquid_europium_bucket", props -> new BucketItem(ECElementFluids.LIQUID_EUROPIUM.source.get(),props), ECElementItems::bucketProps);
    /** 钆桶 */
    public static final DeferredItem<BucketItem> LIQUID_GADOLINIUM_BUCKET = ITEMS.registerItem("liquid_gadolinium_bucket", props -> new BucketItem(ECElementFluids.LIQUID_GADOLINIUM.source.get(),props), ECElementItems::bucketProps);
    /** 铽桶 */
    public static final DeferredItem<BucketItem> LIQUID_TERBIUM_BUCKET = ITEMS.registerItem("liquid_terbium_bucket", props -> new BucketItem(ECElementFluids.LIQUID_TERBIUM.source.get(),props), ECElementItems::bucketProps);
    /** 镝桶 */
    public static final DeferredItem<BucketItem> LIQUID_DYSPROSIUM_BUCKET = ITEMS.registerItem("liquid_dysprosium_bucket", props -> new BucketItem(ECElementFluids.LIQUID_DYSPROSIUM.source.get(),props), ECElementItems::bucketProps);
    /** 钬桶 */
    public static final DeferredItem<BucketItem> LIQUID_HOLMIUM_BUCKET = ITEMS.registerItem("liquid_holmium_bucket", props -> new BucketItem(ECElementFluids.LIQUID_HOLMIUM.source.get(),props), ECElementItems::bucketProps);
    /** 铒桶 */
    public static final DeferredItem<BucketItem> LIQUID_ERBIUM_BUCKET = ITEMS.registerItem("liquid_erbium_bucket", props -> new BucketItem(ECElementFluids.LIQUID_ERBIUM.source.get(),props), ECElementItems::bucketProps);
    /** 铥桶 */
    public static final DeferredItem<BucketItem> LIQUID_THULIUM_BUCKET = ITEMS.registerItem("liquid_thulium_bucket", props -> new BucketItem(ECElementFluids.LIQUID_THULIUM.source.get(),props), ECElementItems::bucketProps);
    /** 镱桶 */
    public static final DeferredItem<BucketItem> LIQUID_YTTERBIUM_BUCKET = ITEMS.registerItem("liquid_ytterbium_bucket", props -> new BucketItem(ECElementFluids.LIQUID_YTTERBIUM.source.get(),props), ECElementItems::bucketProps);
    /** 镥桶 */
    public static final DeferredItem<BucketItem> LIQUID_LUTETIUM_BUCKET = ITEMS.registerItem("liquid_lutetium_bucket", props -> new BucketItem(ECElementFluids.LIQUID_LUTETIUM.source.get(),props), ECElementItems::bucketProps);
    /** 铪桶 */
    public static final DeferredItem<BucketItem> LIQUID_HAFNIUM_BUCKET = ITEMS.registerItem("liquid_hafnium_bucket", props -> new BucketItem(ECElementFluids.LIQUID_HAFNIUM.source.get(),props), ECElementItems::bucketProps);
    /** 钽桶 */
    public static final DeferredItem<BucketItem> LIQUID_TANTALUM_BUCKET = ITEMS.registerItem("liquid_tantalum_bucket", props -> new BucketItem(ECElementFluids.LIQUID_TANTALUM.source.get(),props), ECElementItems::bucketProps);
    /** 钨桶 */
    public static final DeferredItem<BucketItem> LIQUID_TUNGSTEN_BUCKET = ITEMS.registerItem("liquid_tungsten_bucket", props -> new BucketItem(ECElementFluids.LIQUID_TUNGSTEN.source.get(),props), ECElementItems::bucketProps);
    /** 铼桶 */
    public static final DeferredItem<BucketItem> LIQUID_RHENIUM_BUCKET = ITEMS.registerItem("liquid_rhenium_bucket", props -> new BucketItem(ECElementFluids.LIQUID_RHENIUM.source.get(),props), ECElementItems::bucketProps);
    /** 锇桶 */
    public static final DeferredItem<BucketItem> LIQUID_OSMIUM_BUCKET = ITEMS.registerItem("liquid_osmium_bucket", props -> new BucketItem(ECElementFluids.LIQUID_OSMIUM.source.get(),props), ECElementItems::bucketProps);
    /** 铱桶 */
    public static final DeferredItem<BucketItem> LIQUID_IRIDIUM_BUCKET = ITEMS.registerItem("liquid_iridium_bucket", props -> new BucketItem(ECElementFluids.LIQUID_IRIDIUM.source.get(),props), ECElementItems::bucketProps);
    /** 铂桶 */
    public static final DeferredItem<BucketItem> LIQUID_PLATINUM_BUCKET = ITEMS.registerItem("liquid_platinum_bucket", props -> new BucketItem(ECElementFluids.LIQUID_PLATINUM.source.get(),props), ECElementItems::bucketProps);
    /** 金桶 */
    public static final DeferredItem<BucketItem> LIQUID_GOLD_BUCKET = ITEMS.registerItem("liquid_gold_bucket", props -> new BucketItem(ECElementFluids.LIQUID_GOLD.source.get(),props), ECElementItems::bucketProps);
    /** 汞桶 */
    public static final DeferredItem<BucketItem> MERCURY_BUCKET = ITEMS.registerItem("mercury_bucket", props -> new BucketItem(ECElementFluids.MERCURY.source.get(),props), ECElementItems::bucketProps);
    /** 铊桶 */
    public static final DeferredItem<BucketItem> LIQUID_THALLIUM_BUCKET = ITEMS.registerItem("liquid_thallium_bucket", props -> new BucketItem(ECElementFluids.LIQUID_THALLIUM.source.get(),props), ECElementItems::bucketProps);
    /** 铅桶 */
    public static final DeferredItem<BucketItem> LIQUID_LEAD_BUCKET = ITEMS.registerItem("liquid_lead_bucket", props -> new BucketItem(ECElementFluids.LIQUID_LEAD.source.get(),props), ECElementItems::bucketProps);
    /** 铋桶 */
    public static final DeferredItem<BucketItem> LIQUID_BISMUTH_BUCKET = ITEMS.registerItem("liquid_bismuth_bucket", props -> new BucketItem(ECElementFluids.LIQUID_BISMUTH.source.get(),props), ECElementItems::bucketProps);
    /** 钋桶 */
    public static final DeferredItem<BucketItem> LIQUID_POLONIUM_BUCKET = ITEMS.registerItem("liquid_polonium_bucket", props -> new BucketItem(ECElementFluids.LIQUID_POLONIUM.source.get(),props), ECElementItems::bucketProps);
    /** 砹桶 */
    public static final DeferredItem<BucketItem> LIQUID_ASTATINE_BUCKET = ITEMS.registerItem("liquid_astatine_bucket", props -> new BucketItem(ECElementFluids.LIQUID_ASTATINE.source.get(),props), ECElementItems::bucketProps);
    /** 氡桶 */
    public static final DeferredItem<BucketItem> LIQUID_RADON_BUCKET = ITEMS.registerItem("liquid_radon_bucket", props -> new BucketItem(ECElementFluids.LIQUID_RADON.source.get(),props), ECElementItems::bucketProps);
    /** 钫桶 */
    public static final DeferredItem<BucketItem> LIQUID_FRANCIUM_BUCKET = ITEMS.registerItem("liquid_francium_bucket", props -> new BucketItem(ECElementFluids.LIQUID_FRANCIUM.source.get(),props), ECElementItems::bucketProps);
    /** 镭桶 */
    public static final DeferredItem<BucketItem> LIQUID_RADIUM_BUCKET = ITEMS.registerItem("liquid_radium_bucket", props -> new BucketItem(ECElementFluids.LIQUID_RADIUM.source.get(),props), ECElementItems::bucketProps);
    /** 锕桶 */
    public static final DeferredItem<BucketItem> LIQUID_ACTINIUM_BUCKET = ITEMS.registerItem("liquid_actinium_bucket", props -> new BucketItem(ECElementFluids.LIQUID_ACTINIUM.source.get(),props), ECElementItems::bucketProps);
    /** 钍桶 */
    public static final DeferredItem<BucketItem> LIQUID_THORIUM_BUCKET = ITEMS.registerItem("liquid_thorium_bucket", props -> new BucketItem(ECElementFluids.LIQUID_THORIUM.source.get(),props), ECElementItems::bucketProps);
    /** 镤桶 */
    public static final DeferredItem<BucketItem> LIQUID_PROTACTINIUM_BUCKET = ITEMS.registerItem("liquid_protactinium_bucket", props -> new BucketItem(ECElementFluids.LIQUID_PROTACTINIUM.source.get(),props), ECElementItems::bucketProps);
    /** 铀桶 */
    public static final DeferredItem<BucketItem> LIQUID_URANIUM_BUCKET = ITEMS.registerItem("liquid_uranium_bucket", props -> new BucketItem(ECElementFluids.LIQUID_URANIUM.source.get(),props), ECElementItems::bucketProps);
    /** 镎桶 */
    public static final DeferredItem<BucketItem> LIQUID_NEPTUNIUM_BUCKET = ITEMS.registerItem("liquid_neptunium_bucket", props -> new BucketItem(ECElementFluids.LIQUID_NEPTUNIUM.source.get(),props), ECElementItems::bucketProps);
    /** 钚桶 */
    public static final DeferredItem<BucketItem> LIQUID_PLUTONIUM_BUCKET = ITEMS.registerItem("liquid_plutonium_bucket", props -> new BucketItem(ECElementFluids.LIQUID_PLUTONIUM.source.get(),props), ECElementItems::bucketProps);
    /** 镅桶 */
    public static final DeferredItem<BucketItem> LIQUID_AMERICIUM_BUCKET = ITEMS.registerItem("liquid_americium_bucket", props -> new BucketItem(ECElementFluids.LIQUID_AMERICIUM.source.get(),props), ECElementItems::bucketProps);
    /** 锔桶 */
    public static final DeferredItem<BucketItem> LIQUID_CURIUM_BUCKET = ITEMS.registerItem("liquid_curium_bucket", props -> new BucketItem(ECElementFluids.LIQUID_CURIUM.source.get(),props), ECElementItems::bucketProps);
    /** 锫桶 */
    public static final DeferredItem<BucketItem> LIQUID_BERKELIUM_BUCKET = ITEMS.registerItem("liquid_berkelium_bucket", props -> new BucketItem(ECElementFluids.LIQUID_BERKELIUM.source.get(),props), ECElementItems::bucketProps);
    /** 锎桶 */
    public static final DeferredItem<BucketItem> LIQUID_CALIFORNIUM_BUCKET = ITEMS.registerItem("liquid_californium_bucket", props -> new BucketItem(ECElementFluids.LIQUID_CALIFORNIUM.source.get(),props), ECElementItems::bucketProps);
    /** 锿桶 */
    public static final DeferredItem<BucketItem> LIQUID_EINSTEINIUM_BUCKET = ITEMS.registerItem("liquid_einsteinium_bucket", props -> new BucketItem(ECElementFluids.LIQUID_EINSTEINIUM.source.get(),props), ECElementItems::bucketProps);
    /** 镄桶 */
    public static final DeferredItem<BucketItem> LIQUID_FERMIUM_BUCKET = ITEMS.registerItem("liquid_fermium_bucket", props -> new BucketItem(ECElementFluids.LIQUID_FERMIUM.source.get(),props), ECElementItems::bucketProps);
    /** 钔桶 */
    public static final DeferredItem<BucketItem> LIQUID_MENDELEVIUM_BUCKET = ITEMS.registerItem("liquid_mendelevium_bucket", props -> new BucketItem(ECElementFluids.LIQUID_MENDELEVIUM.source.get(),props), ECElementItems::bucketProps);
    /** 锘桶 */
    public static final DeferredItem<BucketItem> LIQUID_NOBELIUM_BUCKET = ITEMS.registerItem("liquid_nobelium_bucket", props -> new BucketItem(ECElementFluids.LIQUID_NOBELIUM.source.get(),props), ECElementItems::bucketProps);
    /** 铹桶 */
    public static final DeferredItem<BucketItem> LIQUID_LAWRENCIUM_BUCKET = ITEMS.registerItem("liquid_lawrencium_bucket", props -> new BucketItem(ECElementFluids.LIQUID_LAWRENCIUM.source.get(),props), ECElementItems::bucketProps);
    /** 𬬻桶 */
    public static final DeferredItem<BucketItem> LIQUID_RUTHERFORDIUM_BUCKET = ITEMS.registerItem("liquid_rutherfordium_bucket", props -> new BucketItem(ECElementFluids.LIQUID_RUTHERFORDIUM.source.get(),props), ECElementItems::bucketProps);
    /** 𬭊桶 */
    public static final DeferredItem<BucketItem> LIQUID_DUBNIUM_BUCKET = ITEMS.registerItem("liquid_dubnium_bucket", props -> new BucketItem(ECElementFluids.LIQUID_DUBNIUM.source.get(),props), ECElementItems::bucketProps);
    /** 𬭳桶 */
    public static final DeferredItem<BucketItem> LIQUID_SEABORGIUM_BUCKET = ITEMS.registerItem("liquid_seaborgium_bucket", props -> new BucketItem(ECElementFluids.LIQUID_SEABORGIUM.source.get(),props), ECElementItems::bucketProps);
    /** 𬭛桶 */
    public static final DeferredItem<BucketItem> LIQUID_BOHRIUM_BUCKET = ITEMS.registerItem("liquid_bohrium_bucket", props -> new BucketItem(ECElementFluids.LIQUID_BOHRIUM.source.get(),props), ECElementItems::bucketProps);
    /** 𬭶桶 */
    public static final DeferredItem<BucketItem> LIQUID_HASSIUM_BUCKET = ITEMS.registerItem("liquid_hassium_bucket", props -> new BucketItem(ECElementFluids.LIQUID_HASSIUM.source.get(),props), ECElementItems::bucketProps);
    /** 鿏桶 */
    public static final DeferredItem<BucketItem> LIQUID_MEITNERIUM_BUCKET = ITEMS.registerItem("liquid_meitnerium_bucket", props -> new BucketItem(ECElementFluids.LIQUID_MEITNERIUM.source.get(),props), ECElementItems::bucketProps);
    /** 𫟼桶 */
    public static final DeferredItem<BucketItem> LIQUID_DARMSTADTIUM_BUCKET = ITEMS.registerItem("liquid_darmstadtium_bucket", props -> new BucketItem(ECElementFluids.LIQUID_DARMSTADTIUM.source.get(),props), ECElementItems::bucketProps);
    /** 𬬭桶 */
    public static final DeferredItem<BucketItem> LIQUID_ROENTGENIUM_BUCKET = ITEMS.registerItem("liquid_roentgenium_bucket", props -> new BucketItem(ECElementFluids.LIQUID_ROENTGENIUM.source.get(),props), ECElementItems::bucketProps);
    /** 鿔桶 */
    public static final DeferredItem<BucketItem> LIQUID_COPERNICIUM_BUCKET = ITEMS.registerItem("liquid_copernicium_bucket", props -> new BucketItem(ECElementFluids.LIQUID_COPERNICIUM.source.get(),props), ECElementItems::bucketProps);
    /** 鿭桶 */
    public static final DeferredItem<BucketItem> LIQUID_NIHONIUM_BUCKET = ITEMS.registerItem("liquid_nihonium_bucket", props -> new BucketItem(ECElementFluids.LIQUID_NIHONIUM.source.get(),props), ECElementItems::bucketProps);
    /** 𫓧桶 */
    public static final DeferredItem<BucketItem> LIQUID_FLEROVIUM_BUCKET = ITEMS.registerItem("liquid_flerovium_bucket", props -> new BucketItem(ECElementFluids.LIQUID_FLEROVIUM.source.get(),props), ECElementItems::bucketProps);
    /** 镆桶 */
    public static final DeferredItem<BucketItem> LIQUID_MOSCOVIUM_BUCKET = ITEMS.registerItem("liquid_moscovium_bucket", props -> new BucketItem(ECElementFluids.LIQUID_MOSCOVIUM.source.get(),props), ECElementItems::bucketProps);
    /** 𫟷桶 */
    public static final DeferredItem<BucketItem> LIQUID_LIVERMORIUM_BUCKET = ITEMS.registerItem("liquid_livermorium_bucket", props -> new BucketItem(ECElementFluids.LIQUID_LIVERMORIUM.source.get(),props), ECElementItems::bucketProps);
    /** 鿬桶 */
    public static final DeferredItem<BucketItem> LIQUID_TENNESSINE_BUCKET = ITEMS.registerItem("liquid_tennessine_bucket", props -> new BucketItem(ECElementFluids.LIQUID_TENNESSINE.source.get(),props), ECElementItems::bucketProps);
    /** 鿫桶 */
    public static final DeferredItem<BucketItem> LIQUID_OGANESSON_BUCKET = ITEMS.registerItem("liquid_oganesson_bucket", props -> new BucketItem(ECElementFluids.LIQUID_OGANESSON.source.get(),props), ECElementItems::bucketProps);
    /** 鑨桶 */
    public static final DeferredItem<BucketItem> LIQUID_LONGIUM_BUCKET = ITEMS.registerItem("liquid_longium_bucket", props -> new BucketItem(ECElementFluids.LIQUID_LONGIUM.source.get(),props), ECElementItems::bucketProps);
    /** 镾桶 */
    public static final DeferredItem<BucketItem> LIQUID_MYSTERIUM_BUCKET = ITEMS.registerItem("liquid_mysterium_bucket", props -> new BucketItem(ECElementFluids.LIQUID_MYSTERIUM.source.get(),props), ECElementItems::bucketProps);

    // ==================== 批量注册 矿锭/粒/齿轮/板/粉/棍/线/粉碎粗矿/粗矿 ====================
    public static final class OreItems {
        public static final List<DeferredItem<?>> ALL_ITEMS = new ArrayList<>();
        public static final List<ECElementItems.OreItems> ALL_ORE_ITEMS = new ArrayList<>();

        public final DeferredHolder<Item, Item> INGOT;
        public final DeferredHolder<Item, Item> NUGGET;
        public final DeferredHolder<Item, Item> GEAR;
        public final DeferredHolder<Item, Item> DUST;
        public final DeferredHolder<Item, Item> PLATE;
        public final DeferredHolder<Item, Item> ROD;
        public final DeferredHolder<Item, Item> WIRE;
        public final DeferredHolder<Item, Item> CRUSHED_RAW;
        public final DeferredHolder<Item, Item> RAW;

        public OreItems(String materialName, Rarity rarity) {
            this(materialName, rarity, null, null, null);
        }

        /**
         * @param vanillaIngot  原版已有的锭；传 null 表示由本模组注册
         * @param vanillaNugget 原版已有的粒；传 null 表示由本模组注册
         * @param vanillaRaw    原版已有的粗矿；传 null 表示由本模组注册
         */
        public OreItems(String materialName, Rarity rarity,
                        @Nullable Item vanillaIngot, @Nullable Item vanillaNugget, @Nullable Item vanillaRaw) {
            INGOT = registerOrLink(materialName + "_ingot", rarity, vanillaIngot);
            NUGGET = registerOrLink(materialName + "_nugget", rarity, vanillaNugget);
            GEAR = registerAndAdd(materialName + "_gear", rarity);
            DUST = registerAndAdd(materialName + "_dust", rarity);
            PLATE = registerAndAdd(materialName + "_plate", rarity);
            ROD = registerAndAdd(materialName + "_rod", rarity);
            WIRE = registerAndAdd(materialName + "_wire", rarity);
            CRUSHED_RAW = registerAndAdd("crushed_raw_" + materialName, rarity);
            RAW = registerOrLink("raw_" + materialName, rarity, vanillaRaw);
            ALL_ORE_ITEMS.add(this);
        }

        private DeferredHolder<Item, Item> registerOrLink(String name, Rarity rarity, @Nullable Item vanilla) {
            return vanilla == null ? registerAndAdd(name, rarity) : ContentRefs.vanillaItem(vanilla);
        }

        private DeferredHolder<Item, Item> registerAndAdd(String name, Rarity rarity) {
            DeferredItem<Item> item = ITEMS.registerItem(name, Item::new, () -> new Item.Properties().rarity(rarity));
            ALL_ITEMS.add(item);
            return item;
        }

        public static @Nullable OreItems byName(String materialName) {
            for (OreItems ore : ALL_ORE_ITEMS) {
                if (ore.INGOT.getId().getPath().equals(materialName + "_ingot")) {
                    return ore;
                }
            }
            return null;
        }

        public void addToCreativeTab(Consumer<ItemStack> output) {
            output.accept(new ItemStack(INGOT.get()));
            output.accept(new ItemStack(NUGGET.get()));
            output.accept(new ItemStack(GEAR.get()));
            output.accept(new ItemStack(DUST.get()));
            output.accept(new ItemStack(PLATE.get()));
            output.accept(new ItemStack(ROD.get()));
            output.accept(new ItemStack(WIRE.get()));
            output.accept(new ItemStack(CRUSHED_RAW.get()));
            output.accept(new ItemStack(RAW.get()));
        }
    }

    // ==================== 批量注册 合金锭/粒/齿轮/板/粉/棍/线 ====================
    public static final class NoOreItems {
        public static final List<DeferredItem<?>> ALL_ITEMS = new ArrayList<>();
        public static final List<ECElementItems.NoOreItems> ALL_NOE_ORE_ITEMS = new ArrayList<>();

        public final DeferredItem<Item> INGOT;
        public final DeferredItem<Item> NUGGET;
        public final DeferredItem<Item> GEAR;
        public final DeferredItem<Item> DUST;
        public final DeferredItem<Item> PLATE;
        public final DeferredItem<Item> ROD;
        public final DeferredItem<Item> WIRE;

        public NoOreItems(String materialName, Rarity rarity) {
            INGOT = registerAndAdd(materialName + "_ingot", rarity);
            NUGGET = registerAndAdd(materialName + "_nugget", rarity);
            GEAR = registerAndAdd(materialName + "_gear", rarity);
            DUST = registerAndAdd(materialName + "_dust", rarity);
            PLATE = registerAndAdd(materialName + "_plate", rarity);
            ROD = registerAndAdd(materialName + "_rod", rarity);
            WIRE = registerAndAdd(materialName + "_wire", rarity);
            ALL_NOE_ORE_ITEMS.add(this);
        }

        private DeferredItem<Item> registerAndAdd(String name, Rarity rarity) {
            DeferredItem<Item> item = ITEMS.registerItem(name, Item::new, () -> new Item.Properties().rarity(rarity));
            ALL_ITEMS.add(item);
            return item;
        }

        public void addToCreativeTab(Consumer<ItemStack> output) {
            output.accept(new ItemStack(INGOT.get()));
            output.accept(new ItemStack(NUGGET.get()));
            output.accept(new ItemStack(GEAR.get()));
            output.accept(new ItemStack(DUST.get()));
            output.accept(new ItemStack(PLATE.get()));
            output.accept(new ItemStack(ROD.get()));
            output.accept(new ItemStack(WIRE.get()));
        }
    }

    public static void register(IEventBus eventBus) {
        ITEMS.register(eventBus);
        ECMaterialItems.ITEMS.register(eventBus);
        ECIsotopeItems.ITEMS.register(eventBus);
        ECCompoundItems.ITEMS.register(eventBus);
    }
}
