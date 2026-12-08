package com.chinaex123.elementum_core.client;

import net.minecraft.client.renderer.RenderPipelines;
import net.minecraft.client.renderer.rendertype.RenderSetup;
import net.minecraft.client.renderer.rendertype.RenderType;
import net.minecraft.resources.Identifier;

import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

public final class RadiationGlow {

    public static final int GLOW_RGB = 0x8BFF8B;
    public static final int LEVEL_STEP = 64;

    private static final String RENDER_TYPE_NAME = "elementum_radiation_glow";

    private static final Map<Identifier, RenderType> CACHE = new ConcurrentHashMap<>();

    private RadiationGlow() {
    }

    public static RenderType renderType(Identifier texture) {
        return CACHE.computeIfAbsent(texture, id -> RenderType.create(RENDER_TYPE_NAME,
                RenderSetup.builder(RenderPipelines.ENTITY_TRANSLUCENT_EMISSIVE)
                        .withTexture("Sampler0", id)
                        .useLightmap()
                        .useOverlay()
                        .createRenderSetup()));
    }

    public static int levelOf(int outlineColor) {
        int level = (outlineColor >>> 24) / LEVEL_STEP;
        return Math.clamp(level, 0, 3);
    }
}
