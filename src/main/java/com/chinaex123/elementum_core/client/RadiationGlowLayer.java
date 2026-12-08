package com.chinaex123.elementum_core.client;

import com.mojang.blaze3d.vertex.PoseStack;
import net.minecraft.client.model.EntityModel;
import net.minecraft.client.renderer.SubmitNodeCollector;
import net.minecraft.client.renderer.entity.LivingEntityRenderer;
import net.minecraft.client.renderer.entity.RenderLayerParent;
import net.minecraft.client.renderer.entity.layers.RenderLayer;
import net.minecraft.client.renderer.entity.state.LivingEntityRenderState;
import net.minecraft.client.renderer.texture.OverlayTexture;
import net.minecraft.resources.Identifier;
import net.minecraft.util.ARGB;

public class RadiationGlowLayer<S extends LivingEntityRenderState, M extends EntityModel<? super S>> extends RenderLayer<S, M> {

    private final RenderLayerParent<S, M> parent;

    public RadiationGlowLayer(RenderLayerParent<S, M> parent) {
        super(parent);
        this.parent = parent;
    }

    @Override
    @SuppressWarnings({"unchecked", "rawtypes"})
    public void submit(PoseStack poseStack, SubmitNodeCollector collector, int lightCoords, S state,
                       float yRot, float xRot) {
        int level = RadiationGlow.levelOf(state.outlineColor);
        if (level <= 0) {
            return;
        }
        Identifier texture = ((LivingEntityRenderer) this.parent).getTextureLocation(state);
        float alpha = Math.min(0.35F + (level - 1) * 0.2F, 0.75F);
        int tint = ARGB.color(alpha, RadiationGlow.GLOW_RGB);
        collector.order(1).submitModel(this.getParentModel(), state, poseStack,
                RadiationGlow.renderType(texture), lightCoords, OverlayTexture.NO_OVERLAY,
                tint, null, 0);
    }
}
