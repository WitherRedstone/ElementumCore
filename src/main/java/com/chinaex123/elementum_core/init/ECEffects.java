package com.chinaex123.elementum_core.init;

import com.chinaex123.elementum_core.ElementumCore;
import com.chinaex123.elementum_core.effect.RadiationEffect;
import net.minecraft.core.registries.Registries;
import net.minecraft.world.effect.MobEffect;
import net.minecraft.world.effect.MobEffectCategory;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.neoforge.registries.DeferredHolder;
import net.neoforged.neoforge.registries.DeferredRegister;

public interface ECEffects {

    DeferredRegister<MobEffect> EFFECTS = DeferredRegister.create(Registries.MOB_EFFECT, ElementumCore.MODID);

    /** 辐射：持续受伤，并加快饱食度消耗。 */
    DeferredHolder<MobEffect, MobEffect> RADIATION = EFFECTS.register("radiation", () -> new RadiationEffect(MobEffectCategory.HARMFUL, 0x9ACD32));

    static void register(IEventBus bus) {
        EFFECTS.register(bus);
    }
}
