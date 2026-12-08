package com.chinaex123.elementum_core.init.tags;

import com.chinaex123.elementum_core.ElementumCore;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.Identifier;
import net.minecraft.tags.TagKey;
import net.minecraft.world.level.material.Fluid;

public interface ECFluidTags {

    // ==================== 模组本体 ====================
    /** 进入会冻成冰雕的流体。 */
    TagKey<Fluid> FROZEN_ICE_STATUE_FLUIDS = modFluidTag("frozen_ice_statue_fluids");
    /** 进入会持续受到辐射的流体。 */
    TagKey<Fluid> RADIATION_FLUIDS = modFluidTag("radiation_fluids");
    /** 可燃液体燃料。 */
    TagKey<Fluid> LIQUID_FUEL = modFluidTag("liquid_fuel");
    /** 可燃气体燃料。 */
    TagKey<Fluid> GASEOUS_FUEL = modFluidTag("gaseous_fuel");
    /** 液态核燃料。 */
    TagKey<Fluid> LIQUID_NUCLEAR_FUEL = modFluidTag("liquid_nuclear_fuel");
    /** 气态核燃料。 */
    TagKey<Fluid> GASEOUS_NUCLEAR_FUEL = modFluidTag("gaseous_nuclear_fuel");
    /** 放射性液体。 */
    TagKey<Fluid> LIQUID_RADIOACTIVE = modFluidTag("liquid_radioactive");
    /** 放射性气体。 */
    TagKey<Fluid> GASEOUS_RADIOACTIVE = modFluidTag("gaseous_radioactive");

    // ==================== neoforge ====================
    /** 全部液体 */
    TagKey<Fluid> C_FLUIDS = neoforgeFluidTag("fluids");
    /** 全部气体 */
    TagKey<Fluid> C_GASES = neoforgeFluidTag("gases");
    /** 可燃液体燃料。 */
    TagKey<Fluid> C_LIQUID_FUEL = neoforgeFluidTag("liquid_fuel");
    /** 可燃气体燃料。 */
    TagKey<Fluid> C_GASEOUS_FUEL = neoforgeFluidTag("gaseous_fuel");
    /** 液态核燃料。 */
    TagKey<Fluid> C_LIQUID_NUCLEAR_FUEL = neoforgeFluidTag("liquid_nuclear_fuel");
    /** 气态核燃料。 */
    TagKey<Fluid> C_GASEOUS_NUCLEAR_FUEL = neoforgeFluidTag("gaseous_nuclear_fuel");
    /** 放射性液体。 */
    TagKey<Fluid> C_LIQUID_RADIOACTIVE = neoforgeFluidTag("liquid_radioactive");
    /** 放射性气体。 */
    TagKey<Fluid> C_GASEOUS_RADIOACTIVE = neoforgeFluidTag("gaseous_radioactive");

    private static TagKey<Fluid> modFluidTag(String name) {
        return TagKey.create(Registries.FLUID, ElementumCore.id(name));
    }

    static TagKey<Fluid> neoforgeFluidTag(String name) {
        return TagKey.create(Registries.FLUID, Identifier.fromNamespaceAndPath("c", name));
    }

    static TagKey<Fluid> fluidGroup(String name) {
        return TagKey.create(Registries.FLUID, Identifier.fromNamespaceAndPath("c", "fluids/" + name));
    }

    static TagKey<Fluid> gasGroup(String name) {
        return TagKey.create(Registries.FLUID, Identifier.fromNamespaceAndPath("c", "gases/" + name));
    }
}
