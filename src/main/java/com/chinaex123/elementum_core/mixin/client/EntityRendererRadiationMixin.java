package com.chinaex123.elementum_core.mixin.client;

import com.chinaex123.elementum_core.client.RadiationGlow;

import com.chinaex123.elementum_core.init.ECEffects;
import net.minecraft.client.renderer.entity.EntityRenderer;
import net.minecraft.client.renderer.entity.state.EntityRenderState;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.LivingEntity;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

import java.util.Objects;

@Mixin(EntityRenderer.class)
public abstract class EntityRendererRadiationMixin {

    @Inject(method = "extractRenderState", at = @At("TAIL"))
    private void elementum$radiationOutline(Entity entity, EntityRenderState state, float partialTicks, CallbackInfo ci) {
        if (!(entity instanceof LivingEntity living)) {
            return;
        }
        if (!living.hasEffect(ECEffects.RADIATION)) {
            return;
        }
        int level = Math.min(3, Objects.requireNonNull(living.getEffect(ECEffects.RADIATION)).getAmplifier() + 1);
                state.outlineColor = (level * RadiationGlow.LEVEL_STEP) << 24 | RadiationGlow.GLOW_RGB;
    }
}
