package com.chinaex123.elementum_core.init.tags;

import net.minecraft.core.registries.Registries;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.tags.TagKey;
import net.minecraft.world.level.material.Fluid;

public final class ECFluidTags {

    private static TagKey<Fluid> c(String path) {
        return TagKey.create(Registries.FLUID, ResourceLocation.fromNamespaceAndPath("c", path));
    }

    /** 全部液体 */
    public static final TagKey<Fluid> FLUIDS = c("fluids");

    /** 全部气体 */
    public static final TagKey<Fluid> GASES = c("gases");

    /** 某一分组的液体 */
    public static TagKey<Fluid> fluidGroup(String name) {
        return c("fluids/" + name);
    }

    /** 某一分组的气体 */
    public static TagKey<Fluid> gasGroup(String name) {
        return c("gases/" + name);
    }

    /** 某一分组的液体 */
    public static TagKey<Fluid> direct(String name) {
        return c(name);
    }
}
