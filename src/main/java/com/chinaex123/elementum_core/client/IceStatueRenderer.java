package com.chinaex123.elementum_core.client;

import com.chinaex123.elementum_core.entity.IceStatueEntity;
import com.chinaex123.elementum_core.util.freezing.IceMesh;
import com.mojang.blaze3d.systems.RenderSystem;
import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.blaze3d.vertex.VertexConsumer;
import com.mojang.renderpearl.api.textures.FilterMode;
import net.minecraft.client.renderer.RenderPipelines;
import net.minecraft.client.renderer.SubmitNodeCollector;
import net.minecraft.client.renderer.entity.EntityRenderer;
import net.minecraft.client.renderer.entity.EntityRendererProvider;
import net.minecraft.client.renderer.entity.state.EntityRenderState;
import net.minecraft.client.renderer.rendertype.LayeringTransform;
import net.minecraft.client.renderer.rendertype.RenderSetup;
import net.minecraft.client.renderer.rendertype.RenderType;
import net.minecraft.client.renderer.state.level.CameraRenderState;
import net.minecraft.client.renderer.texture.OverlayTexture;
import net.minecraft.resources.Identifier;
import org.joml.Vector3f;

public class IceStatueRenderer extends EntityRenderer<IceStatueEntity, IceStatueRenderer.IceStatueRenderState> {

    private static final float UV_SCALE = 4.0F;

    private static final Identifier ICE = Identifier.withDefaultNamespace("textures/block/packed_ice.png");

    private static final RenderType MATERIAL = RenderType.create("ice_statue",
            RenderSetup.builder(RenderPipelines.ENTITY_TRANSLUCENT)
                    .setOitPipelines(RenderPipelines.OIT_ENTITY)
                    .withTexture("Sampler0", ICE,
                            () -> RenderSystem.getSamplerCache().getRepeat(FilterMode.NEAREST))
                    .useLightmap()
                    .useOverlay()
                    .sortOnUpload()
                    .setLayeringTransform(LayeringTransform.VIEW_OFFSET_Z_LAYERING)
                    .createRenderSetup());

    public IceStatueRenderer(EntityRendererProvider.Context context) {
        super(context);
        this.shadowRadius = 0.0F;
        this.shadowStrength = 0.0F;
    }

    @Override
    public IceStatueRenderState createRenderState() {
        return new IceStatueRenderState();
    }

    @Override
    public void extractRenderState(IceStatueEntity entity, IceStatueRenderState state, float partialTick) {
        super.extractRenderState(entity, state, partialTick);
        state.width = entity.getBbWidth();
        state.height = entity.getBbHeight();
        state.mesh = entity.getDisplayMesh();
    }

    @Override
    public void submit(IceStatueRenderState state, PoseStack poseStack,
                       SubmitNodeCollector collector, CameraRenderState cameraState) {
        if (state.mesh != null && !state.mesh.isEmpty()) {
            collector.submitCustomGeometry(poseStack, MATERIAL,
                    (pose, buffer) -> drawMesh(pose, buffer, state.mesh, state.lightCoords));
            return;
        }
        collector.submitCustomGeometry(poseStack, MATERIAL, (pose, buffer) -> drawBox(pose, buffer, state));
    }

    private static void drawMesh(PoseStack.Pose pose, VertexConsumer buffer, IceMesh mesh, int light) {
        Vector3f edge = new Vector3f();
        Vector3f normal = new Vector3f();
        for (int first = 0; first + 3 < mesh.vertexCount(); first += 4) {
            edge.set(mesh.coordinate(first + 1, 0) - mesh.coordinate(first, 0),
                    mesh.coordinate(first + 1, 1) - mesh.coordinate(first, 1),
                    mesh.coordinate(first + 1, 2) - mesh.coordinate(first, 2));
            normal.set(mesh.coordinate(first + 2, 0) - mesh.coordinate(first, 0),
                    mesh.coordinate(first + 2, 1) - mesh.coordinate(first, 1),
                    mesh.coordinate(first + 2, 2) - mesh.coordinate(first, 2));
            edge.cross(normal, normal);
            if (normal.lengthSquared() < 1.0E-12F) {
                continue;
            }
            normal.normalize();
            for (int i = 0; i < 4; i++) {
                int vertex = first + i;
                buffer.addVertex(pose, mesh.coordinate(vertex, 0), mesh.coordinate(vertex, 1), mesh.coordinate(vertex, 2))
                        .setColor(-1)
                        .setUv(mesh.u(vertex) * UV_SCALE, mesh.v(vertex) * UV_SCALE)
                        .setOverlay(OverlayTexture.NO_OVERLAY)
                        .setLight(light)
                        .setNormal(pose, normal.x, normal.y, normal.z);
            }
        }
    }

    private static void drawBox(PoseStack.Pose pose, VertexConsumer buffer, IceStatueRenderState state) {
        float h = state.width * 0.5F;
        float top = state.height;

        // 北（z = -h）
        quad(pose, buffer, -h, 0, -h, h, 0, -h, h, top, -h, -h, top, -h, 0, 0, -1);
        // 南（z = +h）
        quad(pose, buffer, h, 0, h, -h, 0, h, -h, top, h, h, top, h, 0, 0, 1);
        // 西（x = -h）
        quad(pose, buffer, -h, 0, h, -h, 0, -h, -h, top, -h, -h, top, h, -1, 0, 0);
        // 东（x = +h）
        quad(pose, buffer, h, 0, -h, h, 0, h, h, top, h, h, top, -h, 1, 0, 0);
        // 顶（y = top）
        quad(pose, buffer, -h, top, h, h, top, h, h, top, -h, -h, top, -h, 0, 1, 0);
        // 底（y = 0）
        quad(pose, buffer, -h, 0, -h, h, 0, -h, h, 0, h, -h, 0, h, 0, -1, 0);
    }

    private static void quad(PoseStack.Pose pose, VertexConsumer buffer,
                             float x0, float y0, float z0,
                             float x1, float y1, float z1,
                             float x2, float y2, float z2,
                             float x3, float y3, float z3,
                             float nx, float ny, float nz) {
        vertex(pose, buffer, x0, y0, z0, 0.0F, 1.0F, nx, ny, nz);
        vertex(pose, buffer, x1, y1, z1, 1.0F, 1.0F, nx, ny, nz);
        vertex(pose, buffer, x2, y2, z2, 1.0F, 0.0F, nx, ny, nz);
        vertex(pose, buffer, x3, y3, z3, 0.0F, 0.0F, nx, ny, nz);
    }

    private static void vertex(PoseStack.Pose pose, VertexConsumer buffer,
                               float x, float y, float z, float u, float v,
                               float nx, float ny, float nz) {
        buffer.addVertex(pose, x, y, z)
                .setColor(-1)
                .setUv(u, v)
                .setOverlay(OverlayTexture.NO_OVERLAY)
                .setLight(0xF000F0)
                .setNormal(pose, nx, ny, nz);
    }

    public static class IceStatueRenderState extends EntityRenderState {
        public float width = 1.0F;
        public float height = 1.0F;
        public IceMesh mesh = IceMesh.EMPTY;
    }
}
