package com.chinaex123.elementum_core.init;

import com.chinaex123.elementum_core.ElementumCore;
import com.chinaex123.elementum_core.entity.IceStatueEntity;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.ResourceKey;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.MobCategory;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.neoforge.registries.DeferredHolder;
import net.neoforged.neoforge.registries.DeferredRegister;

public interface ECEntities {
    DeferredRegister<EntityType<?>> ENTITY_TYPES = DeferredRegister.create(Registries.ENTITY_TYPE, ElementumCore.MODID);

    /** 冰雕：被液氮冻住的生物留下的空壳 */
    DeferredHolder<EntityType<?>, EntityType<IceStatueEntity>> ICE_STATUE = ENTITY_TYPES.register("ice_statue",
            () -> EntityType.Builder.<IceStatueEntity>of(IceStatueEntity::new, MobCategory.MISC)
                    .sized(0.6F, 1.8F)
                    .clientTrackingRange(8)
                    .updateInterval(1)
                    .build(ResourceKey.create(Registries.ENTITY_TYPE, ElementumCore.id("ice_statue"))));

    static void register(IEventBus modEventBus) {
        ENTITY_TYPES.register(modEventBus);
    }
}
