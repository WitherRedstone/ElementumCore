package com.chinaex123.elementum_core.init;

import com.chinaex123.elementum_core.ElementumCore;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.ResourceKey;
import net.minecraft.util.RandomSource;
import net.minecraft.world.damagesource.DamageSource;
import net.minecraft.world.damagesource.DamageType;
import net.minecraft.world.level.Level;

import java.util.List;

public final class ECDamageTypes {

    public static final List<ResourceKey<DamageType>> RADIATION = List.of(
            key("radiation"),
            key("radiation_1"),
            key("radiation_2"),
            key("radiation_3"),
            key("radiation_4"));

    private static ResourceKey<DamageType> key(String name) {
        return ResourceKey.create(Registries.DAMAGE_TYPE, ElementumCore.id(name));
    }

    public static DamageSource radiation(Level level, RandomSource random) {
        ResourceKey<DamageType> key = RADIATION.get(random.nextInt(RADIATION.size()));
        return new DamageSource(level.registryAccess().registryOrThrow(Registries.DAMAGE_TYPE).getHolderOrThrow(key));
    }
}
