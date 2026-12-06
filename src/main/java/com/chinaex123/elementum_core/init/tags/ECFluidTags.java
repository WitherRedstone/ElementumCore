package com.chinaex123.elementum_core.init.tags;

import com.chinaex123.elementum_core.ElementumCore;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.tags.TagKey;
import net.minecraft.world.level.material.Fluid;

public interface ECFluidTags {

    // ==================== 模组本体 ====================
    /** 进入会冻成冰雕的流体。 */
    TagKey<Fluid> FROZEN_ICE_STATUE_FLUIDS = modFluidTag("frozen_ice_statue_fluids");

    /** 进入会持续受到辐射的流体。 */
    TagKey<Fluid> RADIATION_FLUIDS = modFluidTag("radiation_fluids");

    // ==================== neoforge ====================
    /** 全部液体 */
    TagKey<Fluid> FLUIDS = neoforgeFluidTag("fluids");
    /** 全部气体 */
    TagKey<Fluid> GASES = neoforgeFluidTag("gases");

    private static TagKey<Fluid> modFluidTag(String name) {
        return TagKey.create(Registries.FLUID, ElementumCore.id(name));
    }

    private static TagKey<Fluid> neoforgeFluidTag(String name) {
        return TagKey.create(Registries.FLUID, ResourceLocation.fromNamespaceAndPath("c", name));
    }

    /** 某一分组的液体 */
    static TagKey<Fluid> fluidGroup(String name) {
        return neoforgeFluidTag("fluids/" + name);
    }

    /** 某一分组的气体 */
    static TagKey<Fluid> gasGroup(String name) {
        return neoforgeFluidTag("gases/" + name);
    }

    /** 某一分组的液体 */
    static TagKey<Fluid> direct(String name) {
        return neoforgeFluidTag(name);
    }
}
