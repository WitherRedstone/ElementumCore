package com.chinaex123.elementum_core.client;

import com.chinaex123.elementum_core.init.ECDataComponents;
import com.mojang.blaze3d.platform.NativeImage;
import net.minecraft.client.multiplayer.ClientLevel;
import net.minecraft.client.renderer.RenderType;
import net.minecraft.client.renderer.block.model.BakedQuad;
import net.minecraft.client.renderer.block.model.ItemOverrides;
import net.minecraft.client.renderer.block.model.ItemTransforms;
import net.minecraft.client.renderer.texture.SpriteContents;
import net.minecraft.client.renderer.texture.TextureAtlasSprite;
import net.minecraft.client.resources.model.BakedModel;
import net.minecraft.client.resources.model.ModelResourceLocation;
import net.minecraft.core.Direction;
import net.minecraft.util.RandomSource;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.block.state.BlockState;
import net.neoforged.neoforge.client.event.ModelEvent;
import org.jetbrains.annotations.Nullable;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class FrozenItemModels {

    private static final int MAX_CELLS = 512;

    @Nullable
    private static BakedModel iceModel;

    @Nullable
    private static TextureAtlasSprite iceSprite;

    public static void onModifyBakingResult(ModelEvent.ModifyBakingResult event) {
        Map<ModelResourceLocation, BakedModel> models = event.getModels();

        iceModel = models.entrySet().stream()
                .filter(entry -> ModelResourceLocation.INVENTORY_VARIANT.equals(entry.getKey().getVariant()))
                .filter(entry -> "packed_ice".equals(entry.getKey().id().getPath()))
                .map(Map.Entry::getValue)
                .findFirst()
                .orElse(null);

        if (iceModel != null) {
            iceSprite = iceModel.getParticleIcon();
        }

        models.replaceAll((key, model) -> ModelResourceLocation.INVENTORY_VARIANT.equals(key.getVariant())
                ? new FrozenItemModel(model) : model);
    }

    private static List<BakedQuad> freezeShape(BakedQuad quad, TextureAtlasSprite ice) {
        TextureAtlasSprite from = quad.getSprite();
        if (from == null || from == ice) {
            return List.of(quad);
        }
        float[] nu = new float[4];
        float[] nv = new float[4];
        float fromU0 = from.getU0();
        float fromV0 = from.getV0();
        float du = from.getU1() - fromU0;
        float dv = from.getV1() - fromV0;
        if (du == 0.0F || dv == 0.0F) {
            return List.of(quad);
        }
        int[] src = quad.getVertices();
        for (int vertex = 0; vertex < 4; vertex++) {
            int base = vertex * 8;
            nu[vertex] = clamp01((Float.intBitsToFloat(src[base + 4]) - fromU0) / du);
            nv[vertex] = clamp01((Float.intBitsToFloat(src[base + 5]) - fromV0) / dv);
        }
        SpriteContents contents = from.contents();
        NativeImage pixels = contents.getOriginalImage();
        int width = contents.width();
        int height = contents.height();
        if (width <= 0 || height <= 0 || width * height > MAX_CELLS) {
            return List.of(retexture(quad, ice));
        }

        float[][] grid = new float[4][3];
        boolean[] seen = new boolean[4];
        int[] slots = new int[4];
        for (int vertex = 0; vertex < 4; vertex++) {
            int base = vertex * 8;
            int slot = (nu[vertex] >= 0.5F ? 1 : 0) | (nv[vertex] >= 0.5F ? 2 : 0);
            if (seen[slot]) {
                return List.of(retexture(quad, ice));
            }
            seen[slot] = true;
            slots[vertex] = slot;
            grid[slot][0] = Float.intBitsToFloat(src[base]);
            grid[slot][1] = Float.intBitsToFloat(src[base + 1]);
            grid[slot][2] = Float.intBitsToFloat(src[base + 2]);
        }

        float[] axisX = sub(grid[1], grid[0]);
        float[] axisY = sub(grid[2], grid[0]);

        List<BakedQuad> out = new ArrayList<>();
        for (int row = 0; row < height; row++) {
            for (int col = 0; col < width; col++) {
                if (((pixels.getPixelRGBA(col, row) >>> 24) & 0xFF) < 8) {
                    continue;
                }
                int[] cell = src.clone();
                for (int vertex = 0; vertex < 4; vertex++) {
                    int slot = slots[vertex];
                    float gx = (slot & 1) == 0 ? 0.0F : 1.0F;
                    float gy = (slot & 2) == 0 ? 0.0F : 1.0F;
                    float s = (col + gx) / width;
                    float t = (row + gy) / height;
                    writeCell(cell, vertex, grid[0], axisX, axisY, ice, s, t);
                }
                out.add(new BakedQuad(cell, quad.getTintIndex(), quad.getDirection(), ice,
                        quad.isShade(), quad.hasAmbientOcclusion()));
            }
        }
        return out.isEmpty() ? List.of(quad) : out;
    }

    private static float[] sub(float[] a, float[] b) {
        return new float[]{a[0] - b[0], a[1] - b[1], a[2] - b[2]};
    }

    private static float clamp01(float value) {
        return value < 0.0F ? 0.0F : (value > 1.0F ? 1.0F : value);
    }

    private static boolean withinBounds(List<BakedQuad> cells, BakedQuad original) {
        float[] base = bounds(original);
        for (BakedQuad cell : cells) {
            float[] current = bounds(cell);
            for (int axis = 0; axis < 3; axis++) {
                if (current[axis] < base[axis] - 0.001F
                        || current[axis + 3] > base[axis + 3] + 0.001F) {
                    return false;
                }
            }
        }
        return true;
    }

    private static float[] bounds(BakedQuad quad) {
        float[] out = {Float.MAX_VALUE, Float.MAX_VALUE, Float.MAX_VALUE,
                -Float.MAX_VALUE, -Float.MAX_VALUE, -Float.MAX_VALUE};
        int[] vertices = quad.getVertices();
        for (int vertex = 0; vertex < 4; vertex++) {
            int base = vertex * 8;
            for (int axis = 0; axis < 3; axis++) {
                float value = Float.intBitsToFloat(vertices[base + axis]);
                out[axis] = Math.min(out[axis], value);
                out[axis + 3] = Math.max(out[axis + 3], value);
            }
        }
        return out;
    }

    private static void writeCell(int[] cell, int vertex, float[] origin, float[] axisX, float[] axisY,
                                  TextureAtlasSprite ice, float s, float t) {
        int base = vertex * 8;
        for (int axis = 0; axis < 3; axis++) {
            float value = origin[axis] + axisX[axis] * s + axisY[axis] * t;
            cell[base + axis] = Float.floatToRawIntBits(value);
        }
        cell[base + 4] = Float.floatToRawIntBits(ice.getU(s));
        cell[base + 5] = Float.floatToRawIntBits(ice.getV(t));
    }

    private static BakedQuad retexture(BakedQuad quad, TextureAtlasSprite target) {
        TextureAtlasSprite from = quad.getSprite();
        if (from == null || from == target) {
            return quad;
        }
        float fromU0 = from.getU0();
        float fromU1 = from.getU1();
        float fromV0 = from.getV0();
        float fromV1 = from.getV1();
        float du = fromU1 - fromU0;
        float dv = fromV1 - fromV0;
        if (du == 0.0F || dv == 0.0F) {
            return quad;
        }
        float toU0 = target.getU0();
        float toV0 = target.getV0();
        float kU = (target.getU1() - toU0) / du;
        float kV = (target.getV1() - toV0) / dv;

        int[] src = quad.getVertices();
        int[] dst = src.clone();
        for (int vertex = 0; vertex < 4; vertex++) {
            int base = vertex * 8;
            float u = Float.intBitsToFloat(src[base + 4]);
            float v = Float.intBitsToFloat(src[base + 5]);
            dst[base + 4] = Float.floatToRawIntBits(toU0 + (u - fromU0) * kU);
            dst[base + 5] = Float.floatToRawIntBits(toV0 + (v - fromV0) * kV);
        }
        return new BakedQuad(dst, quad.getTintIndex(), quad.getDirection(), target,
                quad.isShade(), quad.hasAmbientOcclusion());
    }

    private static final class FrozenItemModel implements BakedModel {

        private final BakedModel base;
        private final ItemOverrides overrides;
        @Nullable
        private volatile BakedModel iceVariant;

        private FrozenItemModel(BakedModel base) {
            this.base = base;
            this.overrides = new ItemOverrides() {
                @Override
                public BakedModel resolve(BakedModel originalModel, ItemStack stack, @Nullable ClientLevel level,
                                          @Nullable LivingEntity entity, int seed) {
                    if (level != null && iceSprite != null && ECDataComponents.isFrozen(stack)) {
                        ItemTransforms transforms = originalModel.getTransforms();
                        if (transforms != ItemTransforms.NO_TRANSFORMS) {
                            return iceVariant(transforms);
                        }
                    }
                    return base.getOverrides().resolve(originalModel, stack, level, entity, seed);
                }
            };
        }

        private BakedModel iceVariant(ItemTransforms transforms) {
            BakedModel variant = this.iceVariant;
            if (variant == null) {
                variant = new IceTexturedModel(base, iceSprite, transforms);
                this.iceVariant = variant;
            }
            return variant;
        }

        @Override
        public List<BakedQuad> getQuads(@Nullable BlockState state, @Nullable Direction direction, RandomSource random) {
            return base.getQuads(state, direction, random);
        }

        @Override
        public boolean useAmbientOcclusion() {
            return base.useAmbientOcclusion();
        }

        @Override
        public boolean isGui3d() {
            return base.isGui3d();
        }

        @Override
        public boolean usesBlockLight() {
            return base.usesBlockLight();
        }

        @Override
        public boolean isCustomRenderer() {
            return base.isCustomRenderer();
        }

        @Override
        @SuppressWarnings("deprecation")
        public TextureAtlasSprite getParticleIcon() {
            return base.getParticleIcon();
        }

        @Override
        public ItemOverrides getOverrides() {
            return overrides;
        }

        @Override
        public ItemTransforms getTransforms() {
            return base.getTransforms();
        }

        @Override
        public List<RenderType> getRenderTypes(ItemStack stack, boolean fabulous) {
            return base.getRenderTypes(stack, fabulous);
        }
    }

    private static final class IceTexturedModel implements BakedModel {

        private final BakedModel base;
        private final TextureAtlasSprite sprite;
        private final ItemTransforms transforms;
        private final Map<Direction, List<BakedQuad>> cache = new HashMap<>();
        @Nullable
        private List<BakedQuad> allQuads;

        private IceTexturedModel(BakedModel base, TextureAtlasSprite sprite, ItemTransforms transforms) {
            this.base = base;
            this.sprite = sprite;
            this.transforms = transforms;
        }

        @Override
        public List<BakedQuad> getQuads(@Nullable BlockState state, @Nullable Direction direction, RandomSource random) {
            if (direction == null) {
                if (allQuads == null) {
                    allQuads = retint(base.getQuads(state, null, random));
                }
                return allQuads;
            }
            return cache.computeIfAbsent(direction, key -> retint(base.getQuads(state, key, random)));
        }

        private List<BakedQuad> retint(List<BakedQuad> quads) {
            if (quads.isEmpty()) {
                return quads;
            }
            List<BakedQuad> out = new ArrayList<>(quads.size());
            for (BakedQuad quad : quads) {
                List<BakedQuad> cells = freezeShape(quad, sprite);
                if (cells.size() > 1 && !withinBounds(cells, quad)) {
                    out.add(quad);
                } else {
                    out.addAll(cells);
                }
            }
            return out;
        }

        @Override
        public boolean useAmbientOcclusion() {
            return base.useAmbientOcclusion();
        }

        @Override
        public boolean isGui3d() {
            return base.isGui3d();
        }

        @Override
        public boolean usesBlockLight() {
            return base.usesBlockLight();
        }

        @Override
        public boolean isCustomRenderer() {
            return base.isCustomRenderer();
        }

        @Override
        public TextureAtlasSprite getParticleIcon() {
            return sprite;
        }

        @Override
        public ItemOverrides getOverrides() {
            return ItemOverrides.EMPTY;
        }

        @Override
        public ItemTransforms getTransforms() {
            return transforms;
        }

        @Override
        public List<RenderType> getRenderTypes(ItemStack stack, boolean fabulous) {
            return base.getRenderTypes(stack, fabulous);
        }
    }
}
