package com.chinaex123.elementum_core.client;

import com.chinaex123.elementum_core.block.GlassBarBlock;
import com.chinaex123.elementum_core.block.GlassBarBlockEntity;
import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.blaze3d.vertex.VertexConsumer;
import net.minecraft.client.Minecraft;
import net.minecraft.client.renderer.SubmitNodeCollector;
import net.minecraft.client.renderer.block.FluidModel;
import net.minecraft.client.renderer.blockentity.BlockEntityRenderer;
import net.minecraft.client.renderer.blockentity.BlockEntityRendererProvider;
import net.minecraft.client.renderer.blockentity.state.BlockEntityRenderState;
import net.minecraft.client.renderer.feature.ModelFeatureRenderer;
import net.minecraft.client.renderer.rendertype.RenderTypes;
import net.minecraft.client.renderer.state.level.CameraRenderState;
import net.minecraft.client.renderer.texture.OverlayTexture;
import net.minecraft.client.renderer.texture.TextureAtlasSprite;
import net.minecraft.core.Direction;
import net.minecraft.world.level.material.FluidState;
import net.minecraft.world.phys.AABB;
import net.minecraft.world.phys.Vec3;
import net.neoforged.neoforge.client.fluid.FluidTintSource;
import net.neoforged.neoforge.fluids.FluidStack;
import org.jspecify.annotations.Nullable;

public class GlassBarRenderer implements BlockEntityRenderer<GlassBarBlockEntity, GlassBarRenderer.State> {

    public GlassBarRenderer(BlockEntityRendererProvider.Context context) {
    }

    @Override
    public State createRenderState() {
        return new State();
    }

    @Override
    public void extractRenderState(GlassBarBlockEntity glassBar, State state, float partialTick, Vec3 cameraPos,
                                   ModelFeatureRenderer.@Nullable CrumblingOverlay crumblingOverlay) {
        BlockEntityRenderer.super.extractRenderState(glassBar, state, partialTick, cameraPos, crumblingOverlay);
        state.fluid = glassBar.getFluid();
        if (glassBar.getBlockState().getBlock() instanceof GlassBarBlock block) {
            state.box = block.getFluidBox();
            state.capacity = block.getCapacity();
        }
    }

    @Override
    public void submit(State state, PoseStack pose, SubmitNodeCollector collector, CameraRenderState camera) {
        if (state.fluid.isEmpty() || state.capacity <= 0) {
            return;
        }
        FluidStack fluid = state.fluid;
        FluidState fluidState = fluid.getFluid().defaultFluidState();
        FluidModel model = Minecraft.getInstance().getModelManager().getFluidStateModelSet().get(fluidState);
        TextureAtlasSprite sprite = model.stillMaterial().sprite();
        int color = model.tintSource() instanceof FluidTintSource tint
                ? tint.colorAsStack(fluid)
                : model.tintSource() != null ? model.tintSource().color(fluidState.createLegacyBlock()) : -1;
        int fluidLight = state.lightCoords & ~0xF0
                | Math.max((state.lightCoords >> 4) & 15, fluid.getFluidType().getLightLevel(fluid)) << 4;

        AABB box = state.box != null ? state.box : new AABB(2.0 / 16, 2.0 / 16, 2.0 / 16, 14.0 / 16, 14.0 / 16, 14.0 / 16);
        float x0 = (float) box.minX;
        float x1 = (float) box.maxX;
        float z0 = (float) box.minZ;
        float z1 = (float) box.maxZ;
        float y0 = (float) box.minY;
        float y1 = (float) box.maxY;
        float ratio = Math.min(1.0F, (float) fluid.getAmount() / (float) state.capacity);
        float filled = (y1 - y0) * ratio;
        boolean gas = fluid.getFluidType().isLighterThanAir();
        float bottom = gas ? y1 - filled : y0;
        float top = gas ? y1 : y0 + filled;
        if (top - bottom <= 0.0F) {
            return;
        }
        float u0 = sprite.getU(0.0F);
        float u1 = sprite.getU(1.0F);
        float v0 = sprite.getV(0.0F);
        float v1 = sprite.getV(1.0F);
        float heightSpan = Math.max(1.0E-4F, y1 - y0);
        float vBottom = sprite.getV(1.0F - (bottom - y0) / heightSpan);
        float vTop = sprite.getV(1.0F - (top - y0) / heightSpan);

        collector.submitCustomGeometry(pose, RenderTypes.entityTranslucent(sprite.atlasLocation()),
                (matrix, vertices) -> {
                    float su0 = sprite.getU(0.0F);
                    float su1 = sprite.getU(1.0F);
                    float sv0 = sprite.getV(0.0F);
                    float sv1 = sprite.getV(1.0F);
                    float[][] sideUv = {{su0, vBottom}, {su0, vTop}, {su1, vTop}, {su1, vBottom}};
                    quad(vertices, matrix, color, fluidLight, sideUv, Direction.NORTH,
                            new float[][]{
                                    {x1, bottom, z0}, {x1, top, z0}, {x0, top, z0}, {x0, bottom, z0}});
                    quad(vertices, matrix, color, fluidLight, sideUv, Direction.SOUTH,
                            new float[][]{
                                    {x0, bottom, z1}, {x0, top, z1}, {x1, top, z1}, {x1, bottom, z1}});
                    quad(vertices, matrix, color, fluidLight, sideUv, Direction.WEST,
                            new float[][]{
                                    {x0, bottom, z0}, {x0, top, z0}, {x0, top, z1}, {x0, bottom, z1}});
                    quad(vertices, matrix, color, fluidLight, sideUv, Direction.EAST,
                            new float[][]{
                                    {x1, bottom, z1}, {x1, top, z1}, {x1, top, z0}, {x1, bottom, z0}});
                    float surface = gas ? bottom : top;
                    Direction surfaceFace = gas ? Direction.DOWN : Direction.UP;
                    Direction oppositeFace = gas ? Direction.UP : Direction.DOWN;
                    float[][] topUv = {{su0, sv0}, {su0, sv1}, {su1, sv1}, {su1, sv0}};
                    quad(vertices, matrix, color, fluidLight, topUv, surfaceFace,
                            new float[][]{
                                    {x0, surface, z0}, {x0, surface, z1}, {x1, surface, z1}, {x1, surface, z0}});
                    quad(vertices, matrix, color, fluidLight, topUv, oppositeFace,
                            new float[][]{
                                    {x1, surface, z1}, {x1, surface, z0}, {x0, surface, z0}, {x0, surface, z1}});
                });
    }

    private static void quad(VertexConsumer vertices, PoseStack.Pose pose, int color, int light,
                             float[][] uvs, Direction normal, float[][] points) {
        for (int index = 0; index < 4; index++) {
            float[] point = points[index];
            float[] uv = uvs[index];
            vertices.addVertex(pose, point[0], point[1], point[2])
                    .setColor(color)
                    .setUv(uv[0], uv[1])
                    .setOverlay(OverlayTexture.NO_OVERLAY)
                    .setLight(light)
                    .setNormal(pose, normal.getStepX(), normal.getStepY(), normal.getStepZ());
        }
    }

    public static class State extends BlockEntityRenderState {

        public FluidStack fluid = FluidStack.EMPTY;
        public int capacity;
        public @Nullable AABB box;
    }
}
