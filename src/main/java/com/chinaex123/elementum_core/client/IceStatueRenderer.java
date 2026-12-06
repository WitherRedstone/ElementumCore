package com.chinaex123.elementum_core.client;

import com.chinaex123.elementum_core.ElementumCore;
import com.chinaex123.elementum_core.entity.IceStatueEntity;
import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.blaze3d.vertex.VertexConsumer;
import net.minecraft.client.Minecraft;
import net.minecraft.client.renderer.MultiBufferSource;
import net.minecraft.client.renderer.RenderType;
import net.minecraft.client.renderer.entity.EntityRenderer;
import net.minecraft.client.renderer.entity.EntityRendererProvider;
import net.minecraft.client.renderer.texture.OverlayTexture;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.EntityType;
import org.joml.Matrix4f;

public class IceStatueRenderer extends EntityRenderer<IceStatueEntity> {

    private static final ResourceLocation ICE_TEXTURE = ElementumCore.id("textures/entity/frozen_ice_64.png");
    private static final RenderType ICE_MODEL_BLOCK = RenderType.entityCutoutNoCull(ResourceLocation.withDefaultNamespace("textures/block/packed_ice.png"));
    private static final RenderType ICE_MODEL = RenderType.entityCutoutNoCull(ICE_TEXTURE);

    public IceStatueRenderer(EntityRendererProvider.Context context) {
        super(context);
    }

    @Override
    public void render(IceStatueEntity statue, float entityYaw, float partialTick, PoseStack poseStack,
                       MultiBufferSource buffer, int packedLight) {
        if (statue.getCapturedType() == EntityType.PLAYER) {
            renderPlayerSilhouette(poseStack, buffer, packedLight);
            return;
        }

        Entity model = statue.getOrCreateClientModel();
        if (model == null) {
            return;
        }
        EntityRenderer<? super Entity> renderer = Minecraft.getInstance().getEntityRenderDispatcher().getRenderer(model);
        if (renderer == null) {
            return;
        }
        MultiBufferSource iceBuffer = type -> buffer.getBuffer(ICE_MODEL);
        renderer.render(model, entityYaw, partialTick, poseStack, iceBuffer, packedLight);
    }

    private void renderPlayerSilhouette(PoseStack poseStack, MultiBufferSource buffer, int packedLight) {
        VertexConsumer consumer = buffer.getBuffer(ICE_MODEL_BLOCK);
        Matrix4f pose = poseStack.last().pose();
        float u0 = 0.0F;
        float u1 = 1.0F;
        float v0 = 0.0F;
        float v1 = 1.0F;
        float r = 0.94F;
        float g = 0.98F;
        float b = 1.0F;
        float a = 1.0F;

        // 头
        box(consumer, pose, -0.25F, 1.40F, -0.25F, 0.25F, 1.80F, 0.25F, u0, u1, v0, v1, r, g, b, a, packedLight);
        // 躯干
        box(consumer, pose, -0.25F, 0.75F, -0.125F, 0.25F, 1.40F, 0.125F, u0, u1, v0, v1, r, g, b, a, packedLight);
        // 双臂
        box(consumer, pose, -0.375F, 0.75F, -0.125F, -0.25F, 1.40F, 0.125F, u0, u1, v0, v1, r, g, b, a, packedLight);
        box(consumer, pose, 0.25F, 0.75F, -0.125F, 0.375F, 1.40F, 0.125F, u0, u1, v0, v1, r, g, b, a, packedLight);
        // 双腿
        box(consumer, pose, -0.235F, 0.0F, -0.125F, -0.015F, 0.75F, 0.125F, u0, u1, v0, v1, r, g, b, a, packedLight);
        box(consumer, pose, 0.015F, 0.0F, -0.125F, 0.235F, 0.75F, 0.125F, u0, u1, v0, v1, r, g, b, a, packedLight);
    }

    private static void box(VertexConsumer consumer, Matrix4f pose,
                            float x0, float y0, float z0, float x1, float y1, float z1,
                            float u0, float u1, float v0, float v1,
                            float r, float g, float b, float a, int light) {
        quad(consumer, pose, x0, y0, z0, x1, y0, z0, x1, y1, z0, x0, y1, z0, u0, u1, v0, v1, r, g, b, a, light, 0F, 0F, -1F);
        quad(consumer, pose, x1, y0, z1, x0, y0, z1, x0, y1, z1, x1, y1, z1, u0, u1, v0, v1, r, g, b, a, light, 0F, 0F, 1F);
        quad(consumer, pose, x0, y0, z1, x0, y0, z0, x0, y1, z0, x0, y1, z1, u0, u1, v0, v1, r, g, b, a, light, -1F, 0F, 0F);
        quad(consumer, pose, x1, y0, z0, x1, y0, z1, x1, y1, z1, x1, y1, z0, u0, u1, v0, v1, r, g, b, a, light, 1F, 0F, 0F);
        quad(consumer, pose, x0, y1, z0, x1, y1, z0, x1, y1, z1, x0, y1, z1, u0, u1, v0, v1, r, g, b, a, light, 0F, 1F, 0F);
        quad(consumer, pose, x0, y0, z1, x1, y0, z1, x1, y0, z0, x0, y0, z0, u0, u1, v0, v1, r, g, b, a, light, 0F, -1F, 0F);
    }

    private static void quad(VertexConsumer consumer, Matrix4f pose,
                             float x1, float y1, float z1, float x2, float y2, float z2,
                             float x3, float y3, float z3, float x4, float y4, float z4,
                             float u0, float u1, float v0, float v1,
                             float r, float g, float b, float a,
                             int light, float nx, float ny, float nz) {
        vertex(consumer, pose, x1, y1, z1, u0, v0, r, g, b, a, light, nx, ny, nz);
        vertex(consumer, pose, x2, y2, z2, u1, v0, r, g, b, a, light, nx, ny, nz);
        vertex(consumer, pose, x3, y3, z3, u1, v1, r, g, b, a, light, nx, ny, nz);
        vertex(consumer, pose, x4, y4, z4, u0, v1, r, g, b, a, light, nx, ny, nz);
    }

    private static void vertex(VertexConsumer consumer, Matrix4f pose,
                               float x, float y, float z, float u, float v,
                               float r, float g, float b, float a, int light,
                               float nx, float ny, float nz) {
        consumer.addVertex(pose, x, y, z)
                .setColor(r, g, b, a)
                .setUv(u, v)
                .setOverlay(OverlayTexture.NO_OVERLAY)
                .setLight(light)
                .setNormal(nx, ny, nz);
    }

    @Override
    public ResourceLocation getTextureLocation(IceStatueEntity entity) {
        return ICE_TEXTURE;
    }
}
