package com.chinaex123.elementum_core.init;

import com.chinaex123.elementum_core.ElementumCore;
import com.chinaex123.elementum_core.fluid.GasFluid;
import com.chinaex123.elementum_core.util.ECColors;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.world.level.material.Fluid;
import net.neoforged.neoforge.client.extensions.common.RegisterClientExtensionsEvent;
import net.neoforged.neoforge.registries.DeferredHolder;
import net.neoforged.neoforge.registries.DeferredRegister;

import static com.chinaex123.elementum_core.init.ECElementGases.registerGas;

/** 同位素气体 */
public interface ECIsotopeGases {
    DeferredRegister<Fluid> GASID = DeferredRegister.create(BuiltInRegistries.FLUID, ElementumCore.MODID);

    /** 氘（氢-2） */
    DeferredHolder<Fluid, GasFluid> HYDROGEN_2_GAS = GASID.register("hydrogen-2_gas", () -> new GasFluid(ECElementGasTypes.HYDROGEN_2_TYPE, ECIsotopeItems.HYDROGEN_2_GAS_BUCKET));
    /** 氚（氢-3） */
    DeferredHolder<Fluid, GasFluid> HYDROGEN_3_GAS = GASID.register("hydrogen-3_gas", () -> new GasFluid(ECElementGasTypes.HYDROGEN_3_TYPE, ECIsotopeItems.HYDROGEN_3_GAS_BUCKET));
    /** 氦-4 */
    DeferredHolder<Fluid, GasFluid> HELIUM_4_GAS = GASID.register("helium-4_gas", () -> new GasFluid(ECElementGasTypes.HELIUM_4_TYPE, ECIsotopeItems.HELIUM_4_GAS_BUCKET));
    /** 氮-14 */
    DeferredHolder<Fluid, GasFluid> NITROGEN_14_GAS = GASID.register("nitrogen-14_gas", () -> new GasFluid(ECElementGasTypes.NITROGEN_14_TYPE, ECIsotopeItems.NITROGEN_14_GAS_BUCKET));
    /** 氮-15 */
    DeferredHolder<Fluid, GasFluid> NITROGEN_15_GAS = GASID.register("nitrogen-15_gas", () -> new GasFluid(ECElementGasTypes.NITROGEN_15_TYPE, ECIsotopeItems.NITROGEN_15_GAS_BUCKET));
    /** 氧-18（重氧） */
    DeferredHolder<Fluid, GasFluid> OXYGEN_18_GAS = GASID.register("oxygen-18_gas", () -> new GasFluid(ECElementGasTypes.OXYGEN_18_TYPE, ECIsotopeItems.OXYGEN_18_GAS_BUCKET));
    /** 氖-20 */
    DeferredHolder<Fluid, GasFluid> NEON_20_GAS = GASID.register("neon-20_gas", () -> new GasFluid(ECElementGasTypes.NEON_20_TYPE, ECIsotopeItems.NEON_20_GAS_BUCKET));
    /** 氩-40 */
    DeferredHolder<Fluid, GasFluid> ARGON_40_GAS = GASID.register("argon-40_gas", () -> new GasFluid(ECElementGasTypes.ARGON_40_TYPE, ECIsotopeItems.ARGON_40_GAS_BUCKET));
    /** 气态钛-48(四氟化钛) */
    DeferredHolder<Fluid, GasFluid> TITANIUM_48_GAS = GASID.register("titanium-48_gas", () -> new GasFluid(ECElementGasTypes.TITANIUM_48_GAS_TYPE, ECIsotopeItems.TITANIUM_48_GAS_BUCKET));
    /** 气态钛-50(四氟化钛) */
    DeferredHolder<Fluid, GasFluid> TITANIUM_50_GAS = GASID.register("titanium-50_gas", () -> new GasFluid(ECElementGasTypes.TITANIUM_50_GAS_TYPE, ECIsotopeItems.TITANIUM_50_GAS_BUCKET));
    /** 氪-84 */
    DeferredHolder<Fluid, GasFluid> KRYPTON_84_GAS = GASID.register("krypton-84_gas", () -> new GasFluid(ECElementGasTypes.KRYPTON_84_TYPE, ECIsotopeItems.KRYPTON_84_GAS_BUCKET));
    /** 氙-132 */
    DeferredHolder<Fluid, GasFluid> XENON_132_GAS = GASID.register("xenon-132_gas", () -> new GasFluid(ECElementGasTypes.XENON_132_TYPE, ECIsotopeItems.XENON_132_GAS_BUCKET));
    /** 氡-222 */
    DeferredHolder<Fluid, GasFluid> RADON_222_GAS = GASID.register("radon-222_gas", () -> new GasFluid(ECElementGasTypes.RADON_222_TYPE, ECIsotopeItems.RADON_222_GAS_BUCKET));
    /** 鿔-285 */
    DeferredHolder<Fluid, GasFluid> COPERNICIUM_285_GAS = GASID.register("copernicium-285_gas", () -> new GasFluid(ECElementGasTypes.COPERNICIUM_285_GAS_TYPE, ECIsotopeItems.COPERNICIUM_285_GAS_BUCKET));
    /** 鿫-294 */
    DeferredHolder<Fluid, GasFluid> OGANESSON_294_GAS = GASID.register("oganesson-294_gas", () -> new GasFluid(ECElementGasTypes.OGANESSON_294_TYPE, ECIsotopeItems.OGANESSON_294_BUCKET));


    static void onRegisterGasType(RegisterClientExtensionsEvent e) {
        registerGas(e, ECElementGasTypes.HYDROGEN_2_TYPE, ECColors.HYDROGEN_2_FOG);
        registerGas(e, ECElementGasTypes.HYDROGEN_3_TYPE, ECColors.HYDROGEN_3_FOG);
        registerGas(e, ECElementGasTypes.HELIUM_4_TYPE, ECColors.HELIUM_4_FOG);
        registerGas(e, ECElementGasTypes.NITROGEN_14_TYPE, ECColors.NITROGEN_14_FOG);
        registerGas(e, ECElementGasTypes.NITROGEN_15_TYPE, ECColors.NITROGEN_15_FOG);
        registerGas(e, ECElementGasTypes.OXYGEN_18_TYPE, ECColors.OXYGEN_18_FOG);
        registerGas(e, ECElementGasTypes.NEON_20_TYPE, ECColors.NEON_20_FOG);
        registerGas(e, ECElementGasTypes.ARGON_40_TYPE, ECColors.ARGON_40_FOG);
        registerGas(e, ECElementGasTypes.TITANIUM_48_GAS_TYPE, ECColors.TITANIUM_48_GAS_FOG);
        registerGas(e, ECElementGasTypes.TITANIUM_50_GAS_TYPE, ECColors.TITANIUM_50_GAS_FOG);
        registerGas(e, ECElementGasTypes.KRYPTON_84_TYPE, ECColors.KRYPTON_84_FOG);
        registerGas(e, ECElementGasTypes.XENON_132_TYPE, ECColors.XENON_132_FOG);
        registerGas(e, ECElementGasTypes.RADON_222_TYPE, ECColors.RADON_222_FOG);
        registerGas(e, ECElementGasTypes.COPERNICIUM_285_GAS_TYPE, ECColors.COPERNICIUM_285_GAS_FOG);
        registerGas(e, ECElementGasTypes.OGANESSON_294_TYPE, ECColors.OGANESSON_294_FOG);
    }
}
