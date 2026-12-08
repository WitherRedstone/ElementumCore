package com.chinaex123.elementum_core.client;

import com.chinaex123.elementum_core.ElementumCore;
import com.mojang.blaze3d.platform.NativeImage;
import net.minecraft.client.Minecraft;
import net.minecraft.client.renderer.RenderPipelines;
import net.minecraft.client.renderer.rendertype.RenderSetup;
import net.minecraft.client.renderer.rendertype.RenderType;
import net.minecraft.client.renderer.texture.DynamicTexture;
import net.minecraft.client.renderer.texture.TextureAtlas;
import net.minecraft.client.renderer.texture.TextureAtlasSprite;
import net.minecraft.resources.Identifier;
import org.jetbrains.annotations.Nullable;

import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

public final class FrozenItemTextures {

    public static final String RENDER_TYPE_NAME = "elementum_frozen_item";

    private static final Map<Identifier, RenderType> CACHE = new ConcurrentHashMap<>();
    private static final Map<Identifier, Boolean> FAILED = new ConcurrentHashMap<>();

    private FrozenItemTextures() {
    }

    @Nullable
    public static RenderType renderType(TextureAtlasSprite sprite) {
        Identifier name = sprite.contents().name();
        if (FAILED.containsKey(name)) {
            return null;
        }
        RenderType cached = CACHE.get(name);
        if (cached != null) {
            return cached;
        }
        try {
            NativeImage frozen = buildFrozenImage(sprite);
            if (frozen == null) {
                FAILED.put(name, Boolean.TRUE);
                return null;
            }
            Identifier textureId = ElementumCore.id(
                    "frozen_item/" + name.getNamespace() + "/" + name.getPath());
            Minecraft.getInstance().getTextureManager().register(textureId,
                    new DynamicTexture(() -> textureId.toString(), frozen));
            RenderSetup setup = RenderSetup.builder(RenderPipelines.ITEM_CUTOUT)
                    .withTexture("Sampler0", textureId)
                    .useLightmap()
                    .useOverlay()
                    .createRenderSetup();
            RenderType type = RenderType.create(RENDER_TYPE_NAME, setup);
            CACHE.put(name, type);
            return type;
        } catch (RuntimeException exception) {
            FAILED.put(name, Boolean.TRUE);
            return null;
        }
    }

    @Nullable
    private static NativeImage buildFrozenImage(TextureAtlasSprite sprite) {
        NativeImage source = sprite.contents().getOriginalImage();
        TextureAtlasSprite ice = iceSprite();
        if (source == null || ice == null) {
            return null;
        }
        NativeImage iceImage = ice.contents().getOriginalImage();
        if (iceImage == null) {
            return null;
        }
        int width = source.getWidth();
        int height = source.getHeight();
        int iceWidth = iceImage.getWidth();
        int iceHeight = iceImage.getHeight();
        if (width <= 0 || height <= 0 || iceWidth <= 0 || iceHeight <= 0) {
            return null;
        }
        NativeImage out = new NativeImage(NativeImage.Format.RGBA, width, height, false);
        for (int y = 0; y < height; y++) {
            for (int x = 0; x < width; x++) {
                int alpha = source.getPixel(x, y) >>> 24;
                int icePixel = iceImage.getPixel(x * iceWidth / width, y * iceHeight / height);
                out.setPixel(x, y, (alpha << 24) | (icePixel & 0x00FFFFFF));
            }
        }
        return out;
    }

    @Nullable
    @SuppressWarnings("unused")
    public static TextureAtlasSprite iceSprite() {
        try {
            TextureAtlas atlas = Minecraft.getInstance().getAtlasManager()
                    .getAtlasOrThrow(Identifier.withDefaultNamespace("blocks"));
            TextureAtlasSprite sprite = atlas.getSprite(
                    Identifier.withDefaultNamespace("block/packed_ice"));
            return sprite == atlas.missingSprite() ? null : sprite;
        } catch (RuntimeException exception) {
            return null;
        }
    }
}
