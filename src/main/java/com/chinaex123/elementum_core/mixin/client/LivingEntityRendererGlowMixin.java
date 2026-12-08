package com.chinaex123.elementum_core.mixin.client;

import com.chinaex123.elementum_core.client.RadiationGlowLayer;
import net.minecraft.client.model.EntityModel;
import net.minecraft.client.renderer.entity.EntityRendererProvider;
import net.minecraft.client.renderer.entity.LivingEntityRenderer;
import net.minecraft.client.renderer.entity.RenderLayerParent;
import net.minecraft.client.renderer.entity.layers.RenderLayer;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(LivingEntityRenderer.class)
public abstract class LivingEntityRendererGlowMixin {

    @SuppressWarnings("rawtypes")
    @Shadow
    public abstract boolean addLayer(RenderLayer renderLayer);

    @SuppressWarnings({"unchecked", "rawtypes"})
    @Inject(method = "<init>", at = @At("TAIL"))
    private void elementum$addRadiationGlowLayer(EntityRendererProvider.Context context, EntityModel model,
                                                 float shadowRadius, CallbackInfo ci) {
        this.addLayer(new RadiationGlowLayer((RenderLayerParent) this));
    }
}
