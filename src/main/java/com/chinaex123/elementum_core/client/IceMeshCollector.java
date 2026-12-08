package com.chinaex123.elementum_core.client;

import com.chinaex123.elementum_core.util.freezing.IceMesh;
import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.blaze3d.vertex.VertexConsumer;
import com.mojang.renderpearl.api.pipeline.PrimitiveTopology;
import net.minecraft.client.gui.Font;
import net.minecraft.client.model.Model;
import net.minecraft.client.renderer.OrderedSubmitNodeCollector;
import net.minecraft.client.renderer.SubmitNodeCollector;
import net.minecraft.client.renderer.block.MovingBlockRenderState;
import net.minecraft.client.renderer.block.dispatch.BlockStateModelPart;
import net.minecraft.client.renderer.entity.state.EntityRenderState;
import net.minecraft.client.renderer.feature.ModelFeatureRenderer;
import net.minecraft.client.renderer.gizmos.DrawableGizmoPrimitives;
import net.minecraft.client.renderer.item.ItemStackRenderState;
import net.minecraft.client.renderer.rendertype.RenderType;
import net.minecraft.client.renderer.state.level.CameraRenderState;
import net.minecraft.client.renderer.state.level.QuadParticleRenderState;
import net.minecraft.client.renderer.texture.UvMapping;
import net.minecraft.client.resources.model.geometry.ItemQuads;
import net.minecraft.network.chat.Component;
import net.minecraft.util.FormattedCharSequence;
import net.minecraft.world.item.ItemDisplayContext;
import net.minecraft.world.phys.Vec3;
import net.minecraft.world.phys.shapes.VoxelShape;
import org.joml.Quaternionf;

public final class IceMeshCollector implements SubmitNodeCollector {

    private final IceMeshBuilder builder = new IceMeshBuilder();

    public IceMesh finish(float width, float height) {
        return this.builder.finish(width, height);
    }

    @Override
    public OrderedSubmitNodeCollector order(int order) {
        return this;
    }

    @Override
    public void submitShadow(PoseStack poseStack, float radius, java.util.List<EntityRenderState.ShadowPiece> pieces) {
    }

    @Override
    public void submitNameTag(PoseStack poseStack, Vec3 nameTagAttachment, int offset, Component name,
                              boolean seeThrough, int lightCoords, CameraRenderState camera) {
    }

    @Override
    public void submitText(PoseStack poseStack, float x, float y, FormattedCharSequence string, boolean dropShadow,
                           Font.DisplayMode displayMode, int lightCoords, int color, int backgroundColor,
                           int outlineColor) {
    }

    @Override
    public void submitTextBackground(PoseStack poseStack, float x0, float y0, float x1, float y1, int color,
                                     Font.DisplayMode displayMode, int lightCoords) {
    }

    @Override
    public void submitFlame(PoseStack poseStack, EntityRenderState renderState, Quaternionf rotation) {
    }

    @Override
    public void submitLeash(PoseStack poseStack, EntityRenderState.LeashState leashState) {
    }

    @Override
    public <S> void submitModel(Model<? super S> model, S state, PoseStack poseStack, RenderType renderType,
                                int lightCoords, int overlayCoords, int tintedColor, UvMapping uvMapping,
                                int outlineColor) {
        MeshVertices vertices = new MeshVertices();
        model.setupAnim(state);
        model.renderToBuffer(poseStack, uvMapping == null ? vertices : uvMapping.wrap(vertices),
                lightCoords, overlayCoords, tintedColor);
        vertices.finish();
    }

    @Override
    public <S> void submitCrumblingOverlay(Model<? super S> model, S state, PoseStack poseStack,
                                           RenderType renderType, int lightCoords, int overlayCoords,
                                           int tintedColor, ModelFeatureRenderer.CrumblingOverlay crumblingOverlay) {
    }

    @Override
    public void submitMovingBlock(PoseStack poseStack, MovingBlockRenderState movingBlockRenderState, int outlineColor) {
    }

    @Override
    public void submitBlockModel(PoseStack poseStack, RenderType renderType, java.util.List<BlockStateModelPart> parts,
                                 int[] tintLayers, int lightCoords, int overlayCoords, int outlineColor) {
    }

    @Override
    public void submitBreakingBlockModel(PoseStack poseStack, java.util.List<BlockStateModelPart> parts, int progress,
                                         boolean isBlockTranslucent) {
    }

    @Override
    public void submitShapeOutline(PoseStack poseStack, VoxelShape shape, RenderType renderType, int color,
                                   float width, boolean afterTerrain) {
    }

    @Override
    public void submitItem(PoseStack poseStack, ItemDisplayContext displayContext, int lightCoords, int overlayCoords,
                           int outlineColor, int[] tintLayers, ItemQuads quads,
                           ItemStackRenderState.FoilType foilType) {
    }

    @Override
    public void submitCustomGeometry(PoseStack poseStack, RenderType renderType,
                                     SubmitNodeCollector.CustomGeometryRenderer customGeometryRenderer) {
        if (renderType.primitiveTopology() != PrimitiveTopology.QUADS) {
            this.builder.reject();
            return;
        }
        MeshVertices vertices = new MeshVertices();
        customGeometryRenderer.render(poseStack.last(), vertices);
        vertices.finish();
    }

    @Override
    public void submitQuadParticleGroup(QuadParticleRenderState particles) {
    }

    @Override
    public void submitGizmoPrimitives(DrawableGizmoPrimitives.Group group, CameraRenderState camera, boolean onTop) {
    }

    private final class MeshVertices implements VertexConsumer {

        private final float[] data = new float[20];
        private final int[] alpha = new int[4];
        private int count;

        private void finish() {
            if (this.count == 0) {
                return;
            }
            if (this.count != 4) {
                IceMeshCollector.this.builder.reject();
                this.count = 0;
                return;
            }
            if (this.alpha[0] + this.alpha[1] + this.alpha[2] + this.alpha[3] > 0) {
                IceMeshCollector.this.builder.beginQuad();
                for (int i = 0; i < 4; i++) {
                    IceMeshCollector.this.builder.vertex(this.data[i * 5], this.data[i * 5 + 1], this.data[i * 5 + 2],
                            this.data[i * 5 + 3], this.data[i * 5 + 4]);
                }
                IceMeshCollector.this.builder.endQuad();
            }
            this.count = 0;
        }

        @Override
        public VertexConsumer addVertex(float x, float y, float z) {
            if (this.count == 4) {
                finish();
            }
            int i = this.count * 5;
            this.data[i] = x;
            this.data[i + 1] = y;
            this.data[i + 2] = z;
            this.data[i + 3] = 0.0F;
            this.data[i + 4] = 0.0F;
            this.alpha[this.count] = 255;
            this.count++;
            return this;
        }

        @Override
        public VertexConsumer setColor(int r, int g, int b, int a) {
            if (this.count > 0) {
                this.alpha[this.count - 1] = 255;
            }
            return this;
        }

        @Override
        public VertexConsumer setColor(int color) {
            return setColor(0, 0, 0, 255);
        }

        @Override
        public VertexConsumer setUv(float u, float v) {
            if (this.count > 0) {
                this.data[(this.count - 1) * 5 + 3] = u;
                this.data[(this.count - 1) * 5 + 4] = v;
            }
            return this;
        }

        @Override
        public VertexConsumer setUv1(int u, int v) {
            return this;
        }

        @Override
        public VertexConsumer setUv2(int u, int v) {
            return this;
        }

        @Override
        public VertexConsumer setUv3(float u, float v) {
            return this;
        }

        @Override
        public VertexConsumer setNormal(float x, float y, float z) {
            return this;
        }

        @Override
        public VertexConsumer setLineWidth(float width) {
            return this;
        }
    }
}
