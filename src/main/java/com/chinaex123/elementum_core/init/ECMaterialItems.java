package com.chinaex123.elementum_core.init;

import com.chinaex123.elementum_core.ElementumCore;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.Rarity;
import net.neoforged.neoforge.registries.DeferredItem;
import net.neoforged.neoforge.registries.DeferredRegister;

/** 材料 */
public interface ECMaterialItems {
    DeferredRegister.Items ITEMS = DeferredRegister.createItems(ElementumCore.MODID);

    // ==================== 气瓶 ====================
    /** 气瓶 */
    DeferredItem<Item> GAS_CYLINDER = ITEMS.register("gas_cylinder", () -> new Item(new Item.Properties().rarity(Rarity.RARE)));
    /** 氢气瓶 */
    DeferredItem<Item> HYDROGEN_CYLINDER = ITEMS.register("hydrogen_cylinder", () -> new Item(new Item.Properties().rarity(Rarity.RARE)));
    /** 氦气瓶 */
    DeferredItem<Item> HELIUM_CYLINDER = ITEMS.register("helium_cylinder", () -> new Item(new Item.Properties().rarity(Rarity.RARE)));
    /** 氮气瓶 */
    DeferredItem<Item> NITROGEN_CYLINDER = ITEMS.register("nitrogen_cylinder", () -> new Item(new Item.Properties().rarity(Rarity.RARE)));
    /** 氧气瓶 */
    DeferredItem<Item> OXYGEN_CYLINDER = ITEMS.register("oxygen_cylinder", () -> new Item(new Item.Properties().rarity(Rarity.RARE)));
    /** 氟气瓶 */
    DeferredItem<Item> FLUORINE_CYLINDER = ITEMS.register("fluorine_cylinder", () -> new Item(new Item.Properties().rarity(Rarity.RARE)));
    /** 氖气瓶 */
    DeferredItem<Item> NEON_CYLINDER = ITEMS.register("neon_cylinder", () -> new Item(new Item.Properties().rarity(Rarity.RARE)));
    /** 氯气瓶 */
    DeferredItem<Item> CHLORINE_CYLINDER = ITEMS.register("chlorine_cylinder", () -> new Item(new Item.Properties().rarity(Rarity.RARE)));
    /** 氩气瓶 */
    DeferredItem<Item> ARGON_CYLINDER = ITEMS.register("argon_cylinder", () -> new Item(new Item.Properties().rarity(Rarity.RARE)));
    /** 氪气瓶 */
    DeferredItem<Item> KRYPTON_CYLINDER = ITEMS.register("krypton_cylinder", () -> new Item(new Item.Properties().rarity(Rarity.RARE)));
    /** 氙气瓶 */
    DeferredItem<Item> XENON_CYLINDER = ITEMS.register("xenon_cylinder", () -> new Item(new Item.Properties().rarity(Rarity.RARE)));
    /** 氡气瓶 */
    DeferredItem<Item> RADON_CYLINDER = ITEMS.register("radon_cylinder", () -> new Item(new Item.Properties().rarity(Rarity.RARE)));
    /** 鿫气瓶 */
    DeferredItem<Item> OGANESSON_CYLINDER = ITEMS.register("oganesson_cylinder", () -> new Item(new Item.Properties().rarity(Rarity.RARE)));

    // ==================== 核素 ====================
    /** 氦核 */
    DeferredItem<Item> HELIUM_NUCLEI = ITEMS.register("helium_nuclei", () -> new Item(new Item.Properties().rarity(Rarity.RARE)));
    /** 氘核 */
    DeferredItem<Item> DEUTERON = ITEMS.register("deuteron", () -> new Item(new Item.Properties().rarity(Rarity.RARE)));
    /** 氚核 */
    DeferredItem<Item> TRITON = ITEMS.register("triton", () -> new Item(new Item.Properties().rarity(Rarity.RARE)));
    /** 质子束 */
    DeferredItem<Item> PROTON_BEAM = ITEMS.register("proton_beam", () -> new Item(new Item.Properties().rarity(Rarity.RARE)));
    /** 氚核(β) */
    DeferredItem<Item> TRITIUM_NUCLEUS = ITEMS.register("tritium_nucleus", () -> new Item(new Item.Properties().rarity(Rarity.RARE)));
    /** 氦-4核(α) */
    DeferredItem<Item> HELIUM_4_NUCLEUS = ITEMS.register("helium-4_nucleus", () -> new Item(new Item.Properties().rarity(Rarity.RARE)));
    /** D-T中子源 */
    DeferredItem<Item> D_T_NEUTRON_SOURCE = ITEMS.register("d-t_neutron_source", () -> new Item(new Item.Properties().rarity(Rarity.RARE)));

    // ==================== 精矿 ====================
    /** 镍精矿 */
    DeferredItem<Item> NICKEL_CONCENTRATE = ITEMS.register("nickel_concentrate", () -> new Item(new Item.Properties().rarity(Rarity.RARE)));
    /** 铜精矿 */
    DeferredItem<Item> COPPER_CONCENTRATE = ITEMS.register("copper_concentrate", () -> new Item(new Item.Properties().rarity(Rarity.RARE)));
    /** 锌精矿 */
    DeferredItem<Item> ZINC_CONCENTRATE = ITEMS.register("zinc_concentrate", () -> new Item(new Item.Properties().rarity(Rarity.RARE)));
    /** 银精矿 */
    DeferredItem<Item> SILVER_CONCENTRATE = ITEMS.register("silver_concentrate", () -> new Item(new Item.Properties().rarity(Rarity.RARE)));
    /** 锑精矿 */
    DeferredItem<Item> ANTIMONY_CONCENTRATE = ITEMS.register("antimony_concentrate", () -> new Item(new Item.Properties().rarity(Rarity.RARE)));
    /** 铂精矿 */
    DeferredItem<Item> PLATINUM_CONCENTRATE = ITEMS.register("platinum_concentrate", () -> new Item(new Item.Properties().rarity(Rarity.RARE)));

    // ==================== 靶材 ====================
    /** 靶材(锂-7) */
    DeferredItem<Item> TARGET_MATERIAL_LITHIUM_7 = ITEMS.register("target_material-lithium-7", () -> new Item(new Item.Properties().rarity(Rarity.RARE)));
    /** 靶材(钙粉) */
    DeferredItem<Item> TARGET_MATERIAL_CALCIUM_DUST = ITEMS.register("target_material-calcium_dust", () -> new Item(new Item.Properties().rarity(Rarity.RARE)));
    /** 靶材(铬粉) */
    DeferredItem<Item> TARGET_MATERIAL_CHROMIUM_DUST = ITEMS.register("target_material-chromium_dust", () -> new Item(new Item.Properties().rarity(Rarity.RARE)));
    /** 靶材(锰粉) */
    DeferredItem<Item> TARGET_MATERIAL_MANGANESE_DUST = ITEMS.register("target_material-manganese_dust", () -> new Item(new Item.Properties().rarity(Rarity.RARE)));
    /** 靶材(铁粉) */
    DeferredItem<Item> TARGET_MATERIAL_IRON_DUST = ITEMS.register("target_material-iron_dust", () -> new Item(new Item.Properties().rarity(Rarity.RARE)));
    /** 靶材(锶-88) */
    DeferredItem<Item> TARGET_MATERIAL_STRONTIUM_88 = ITEMS.register("target_material-strontium-88", () -> new Item(new Item.Properties().rarity(Rarity.RARE)));
    /** 靶材(钼-98) */
    DeferredItem<Item> TARGET_MATERIAL_MOLYBDENUM_98 = ITEMS.register("target_material-molybdenum-98", () -> new Item(new Item.Properties().rarity(Rarity.RARE)));
    /** 靶材(碲-129) */
    DeferredItem<Item> TARGET_MATERIAL_TELLURIUM_129 = ITEMS.register("target_material-tellurium-129", () -> new Item(new Item.Properties().rarity(Rarity.RARE)));
    /** 靶材(砷粉) */
    DeferredItem<Item> TARGET_MATERIAL_ARSENIC_DUST = ITEMS.register("target_material-arsenic_dust", () -> new Item(new Item.Properties().rarity(Rarity.RARE)));
    /** 靶材(锆粉) */
    DeferredItem<Item> TARGET_MATERIAL_ZIRCONIUM_DUST = ITEMS.register("target_material-zirconium_dust", () -> new Item(new Item.Properties().rarity(Rarity.RARE)));
    /** 靶材(金-197) */
    DeferredItem<Item> TARGET_MATERIAL_GOLD_197 = ITEMS.register("target_material-gold-197", () -> new Item(new Item.Properties().rarity(Rarity.RARE)));
    /** 靶材(汞-198) */
    DeferredItem<Item> TARGET_MATERIAL_MERCURY_198 = ITEMS.register("target_material-mercury-198", () -> new Item(new Item.Properties().rarity(Rarity.RARE)));
    /** 靶材(汞粉) */
    DeferredItem<Item> TARGET_MATERIAL_MERCURY_DUST = ITEMS.register("target_material-mercury_dust", () -> new Item(new Item.Properties().rarity(Rarity.RARE)));
    /** 靶材(铅-208) */
    DeferredItem<Item> TARGET_MATERIAL_LEAD_208 = ITEMS.register("target_material-lead-208", () -> new Item(new Item.Properties().rarity(Rarity.RARE)));
    /** 靶材(铋-209) */
    DeferredItem<Item> TARGET_MATERIAL_BISMUTH_209 = ITEMS.register("target_material-bismuth-209", () -> new Item(new Item.Properties().rarity(Rarity.RARE)));
    /** 靶材(铋粉) */
    DeferredItem<Item> TARGET_MATERIAL_BISMUTH_DUST = ITEMS.register("target_material-bismuth_dust", () -> new Item(new Item.Properties().rarity(Rarity.RARE)));
    /** 靶材(镭-226) */
    DeferredItem<Item> TARGET_MATERIAL_RADIUM_226 = ITEMS.register("target_material-radium-226", () -> new Item(new Item.Properties().rarity(Rarity.RARE)));
    /** 靶材(钍-230) */
    DeferredItem<Item> TARGET_MATERIAL_THORIUM_230 = ITEMS.register("target_material-thorium-230", () -> new Item(new Item.Properties().rarity(Rarity.RARE)));
    /** 靶材(铀-235) */
    DeferredItem<Item> TARGET_MATERIAL_URANIUM_235 = ITEMS.register("target_material-uranium-235", () -> new Item(new Item.Properties().rarity(Rarity.RARE)));
    /** 靶材(铀-238) */
    DeferredItem<Item> TARGET_MATERIAL_URANIUM_238 = ITEMS.register("target_material-uranium-238", () -> new Item(new Item.Properties().rarity(Rarity.RARE)));
    /** 靶材(钚-239) */
    DeferredItem<Item> TARGET_MATERIAL_PLUTONIUM_239 = ITEMS.register("target_material-plutonium-239", () -> new Item(new Item.Properties().rarity(Rarity.RARE)));
    /** 靶材(钚-244) */
    DeferredItem<Item> TARGET_MATERIAL_PLUTONIUM_244 = ITEMS.register("target_material-plutonium-244", () -> new Item(new Item.Properties().rarity(Rarity.RARE)));
    /** 靶材(镅-243) */
    DeferredItem<Item> TARGET_MATERIAL_AMERICIUM_243 = ITEMS.register("target_material-americium-243", () -> new Item(new Item.Properties().rarity(Rarity.RARE)));
    /** 靶材(锔-244) */
    DeferredItem<Item> TARGET_MATERIAL_CURIUM_244 = ITEMS.register("target_material-curium-244", () -> new Item(new Item.Properties().rarity(Rarity.RARE)));
    /** 靶材(锔-248) */
    DeferredItem<Item> TARGET_MATERIAL_CURIUM_248 = ITEMS.register("target_material-curium-248", () -> new Item(new Item.Properties().rarity(Rarity.RARE)));
    /** 靶材(锫-249) */
    DeferredItem<Item> TARGET_MATERIAL_BERKELIUM_249 = ITEMS.register("target_material-berkelium-249", () -> new Item(new Item.Properties().rarity(Rarity.RARE)));
    /** 靶材(锎-249) */
    DeferredItem<Item> TARGET_MATERIAL_CALIFORNIUM_249 = ITEMS.register("target_material-californium-249", () -> new Item(new Item.Properties().rarity(Rarity.RARE)));
    /** 靶材(锎-252) */
    DeferredItem<Item> TARGET_MATERIAL_CALIFORNIUM_252 = ITEMS.register("target_material-californium-252", () -> new Item(new Item.Properties().rarity(Rarity.RARE)));
    /** 靶材(锿-253) */
    DeferredItem<Item> TARGET_MATERIAL_EINSTEINIUM_253 = ITEMS.register("target_material-einsteinium-253", () -> new Item(new Item.Properties().rarity(Rarity.RARE)));
    /** 靶材(锿-254) */
    DeferredItem<Item> TARGET_MATERIAL_EINSTEINIUM_254 = ITEMS.register("target_material-einsteinium-254", () -> new Item(new Item.Properties().rarity(Rarity.RARE)));
    /** 靶材(氚核(β)) */
    DeferredItem<Item> TARGET_MATERIAL_TRITIUM_NUCLEUS = ITEMS.register("target_material-tritium_nucleus", () -> new Item(new Item.Properties().rarity(Rarity.RARE)));

}
