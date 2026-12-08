package com.chinaex123.elementum_core.util;

import net.minecraft.client.Camera;
import net.minecraft.client.multiplayer.ClientLevel;
import net.minecraft.client.renderer.fog.FogData;
import net.minecraft.client.renderer.fog.environment.FogEnvironment;
import net.minecraft.resources.Identifier;
import net.neoforged.neoforge.client.extensions.common.IClientFluidTypeExtensions;
import org.joml.Vector4f;

public class SimpleFluidExtension implements IClientFluidTypeExtensions {

    private final Identifier stillTexture;
    private final Identifier flowingTexture;
    private final int tintColor;
    private final int fogColor;
    private final float fogDistance;
    private final boolean noFog;

    public SimpleFluidExtension(
            Identifier stillTexture,
            Identifier flowingTexture,
            int tintColor,
            int fogColor,
            float fogDistance,
            boolean noFog
    ) {
        this.stillTexture = stillTexture;
        this.flowingTexture = flowingTexture;
        this.tintColor = tintColor;
        this.fogColor = fogColor;
        this.fogDistance = fogDistance;
        this.noFog = noFog;
    }

    public SimpleFluidExtension(
            Identifier stillTexture,
            Identifier flowingTexture,
            int fogColor,
            float fogDistance
    ) {
        this(
                stillTexture,
                flowingTexture,
                0xFF000000 | (fogColor & 0xFFFFFF),
                fogColor,
                fogDistance,
                false
        );
    }

    public SimpleFluidExtension(
            Identifier stillTexture,
            Identifier flowingTexture
    ) {
        this(
                stillTexture,
                flowingTexture,
                0xFFFFFFFF,
                0xFFFFFF,
                96.0f,
                true
        );
    }

    @Override
    public void modifyFogColor(
            Camera camera,
            float partialTick,
            ClientLevel level,
            int renderDistance,
            float darkenWorldAmount,
            Vector4f fluidFogColor
    ) {
        if (this.noFog) {
            return;
        }
        float r = ((this.fogColor >> 16) & 0xFF) / 255.0F;
        float g = ((this.fogColor >> 8) & 0xFF) / 255.0F;
        float b = (this.fogColor & 0xFF) / 255.0F;
        fluidFogColor.set(r, g, b, fluidFogColor.w);
    }

    @Override
    public void modifyFogRender(Camera camera, FogEnvironment environment, float renderDistance,
                                float partialTick, FogData fogData) {
        if (this.noFog) {
            return;
        }
        if (camera.entity().isSpectator()) {
            return;
        }
        fogData.environmentalStart = 0.0f;
        fogData.environmentalEnd = this.fogDistance;
    }
}