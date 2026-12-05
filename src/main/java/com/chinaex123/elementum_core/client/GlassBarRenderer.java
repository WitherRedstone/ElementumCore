package com.chinaex123.elementum_core.client;

import com.chinaex123.elementum_core.block.GlassBarBlock;
import com.chinaex123.elementum_core.block.GlassBarBlockEntity;
import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.blaze3d.vertex.VertexConsumer;
import net.minecraft.client.Minecraft;
import net.minecraft.client.renderer.LevelRenderer;
import net.minecraft.client.renderer.LightTexture;
import net.minecraft.client.renderer.MultiBufferSource;
import net.minecraft.client.renderer.RenderType;
import net.minecraft.client.renderer.blockentity.BlockEntityRenderer;
import net.minecraft.client.renderer.blockentity.BlockEntityRendererProvider;
import net.minecraft.client.renderer.texture.OverlayTexture;
import net.minecraft.client.renderer.texture.TextureAtlas;
import net.minecraft.client.renderer.texture.TextureAtlasSprite;
import net.minecraft.core.Direction;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.phys.AABB;
import net.neoforged.neoforge.client.extensions.common.IClientFluidTypeExtensions;
import net.neoforged.neoforge.fluids.FluidStack;

public class GlassBarRenderer implements BlockEntityRenderer<GlassBarBlockEntity> {

    /** 液面高度取整的份数。 */
    private static final int SURFACE_STEPS = 16;

    public GlassBarRenderer(BlockEntityRendererProvider.Context context) {
    }

    @Override
    public void render(GlassBarBlockEntity blockEntity, float partialTick, PoseStack poseStack,
                       MultiBufferSource bufferSource, int packedLight, int packedOverlay) {
        FluidStack fluid = blockEntity.getTank().getFluid();
        int capacity = blockEntity.getTank().getCapacity();
        int amount = fluid.getAmount();
        Level level = blockEntity.getLevel();
        if (amount <= 0 || capacity <= 0 || level == null) {
            return;
        }
        BlockState state = blockEntity.getBlockState();
        if (!(state.getBlock() instanceof GlassBarBlock glassBar)) {
            return;
        }
        AABB box = glassBar.getFluidBox();

        IClientFluidTypeExtensions extensions = IClientFluidTypeExtensions.of(fluid.getFluid());
        TextureAtlasSprite sprite = Minecraft.getInstance()
                .getTextureAtlas(TextureAtlas.LOCATION_BLOCKS)
                .apply(extensions.getStillTexture(fluid));
        int color = extensions.getTintColor(fluid);

        int light = LevelRenderer.getLightColor(level, blockEntity.getBlockPos());
        light = LightTexture.pack(
                Math.max(LightTexture.block(light), fluid.getFluidType().getLightLevel(fluid)),
                LightTexture.sky(light));

        float x1 = (float) box.minX;
        float x2 = (float) box.maxX;
        float z1 = (float) box.minZ;
        float z2 = (float) box.maxZ;
        float yBottom = (float) box.minY;
        float yTop = (float) box.maxY;
        float innerHeight = yTop - yBottom;

        float ratio = (float) amount / (float) capacity;
        int steps = Math.clamp((int) Math.ceil(ratio * SURFACE_STEPS), 1, SURFACE_STEPS);
        float ySurface = yBottom + innerHeight * steps / SURFACE_STEPS;

        float u0 = sprite.getU(x1);
        float u1 = sprite.getU(x2);
        float vTop = sprite.getV(1.0F - (ySurface - yBottom));
        float vBottom = sprite.getV(1.0F);

        VertexConsumer consumer = bufferSource.getBuffer(RenderType.entityTranslucent(TextureAtlas.LOCATION_BLOCKS));

        quad(consumer, poseStack, color, light, u0, u1, vTop, vBottom, Direction.NORTH, new float[][]{
                {x1, yBottom, z1}, {x1, ySurface, z1}, {x2, ySurface, z1}, {x2, yBottom, z1}});
        quad(consumer, poseStack, color, light, u0, u1, vTop, vBottom, Direction.SOUTH, new float[][]{
                {x1, yBottom, z2}, {x1, ySurface, z2}, {x2, ySurface, z2}, {x2, yBottom, z2}});
        quad(consumer, poseStack, color, light, u0, u1, vTop, vBottom, Direction.WEST, new float[][]{
                {x1, yBottom, z1}, {x1, ySurface, z1}, {x1, ySurface, z2}, {x1, yBottom, z2}});
        quad(consumer, poseStack, color, light, u0, u1, vTop, vBottom, Direction.EAST, new float[][]{
                {x2, yBottom, z1}, {x2, ySurface, z1}, {x2, ySurface, z2}, {x2, yBottom, z2}});
        quad(consumer, poseStack, color, light, u0, u1, vTop, vBottom, Direction.UP, new float[][]{
                {x1, ySurface, z1}, {x1, ySurface, z2}, {x2, ySurface, z2}, {x2, ySurface, z1}});
        quad(consumer, poseStack, color, light, u0, u1, vTop, vBottom, Direction.DOWN, new float[][]{
                {x1, yBottom, z1}, {x2, yBottom, z1}, {x2, yBottom, z2}, {x1, yBottom, z2}});
    }

    private static void quad(VertexConsumer consumer, PoseStack poseStack, int color, int light,
                             float u0, float u1, float v0, float v1, Direction face, float[][] positions) {
        for (int i = 0; i < 4; i++) {
            float[] position = positions[i];
            consumer.addVertex(poseStack.last(), position[0], position[1], position[2])
                    .setColor(color)
                    .setUv(i < 2 ? u0 : u1, (i == 0 || i == 3) ? v1 : v0)
                    .setOverlay(OverlayTexture.NO_OVERLAY)
                    .setLight(light)
                    .setNormal(poseStack.last(), face.getStepX(), face.getStepY(), face.getStepZ());
        }
    }
}
