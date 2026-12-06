package com.chinaex123.elementum_core.client;

import com.chinaex123.elementum_core.ElementumCore;
import com.chinaex123.elementum_core.init.ECEffects;
import com.mojang.blaze3d.systems.RenderSystem;
import net.minecraft.Util;
import net.minecraft.client.DeltaTracker;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.client.gui.LayeredDraw;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.util.Mth;
import net.minecraft.world.effect.MobEffectInstance;

public final class RadiationOverlay implements LayeredDraw.Layer {

    private static final ResourceLocation VIGNETTE = ElementumCore.id("textures/misc/radiation_vignette.png");
    private static final int TEX_SIZE = 256;

    @Override
    public void render(GuiGraphics graphics, DeltaTracker deltaTracker) {
        Minecraft minecraft = Minecraft.getInstance();
        if (minecraft.player == null || minecraft.options.hideGui) {
            return;
        }
        MobEffectInstance effect = minecraft.player.getEffect(ECEffects.RADIATION);
        if (effect == null) {
            return;
        }

        int level = Mth.clamp(effect.getAmplifier(), 0, 2);
        float pulse = 0.88F + 0.12F * Mth.sin((Util.getMillis() % 3600L) / 3600.0F * Mth.TWO_PI);
        float alpha = (0.42F + level * 0.26F) * pulse;

        int width = graphics.guiWidth();
        int height = graphics.guiHeight();

        RenderSystem.enableBlend();
        RenderSystem.defaultBlendFunc();
        graphics.setColor(1.0F, 1.0F, 1.0F, alpha);
        graphics.blit(VIGNETTE, 0, 0, width, height, 0.0F, 0.0F, TEX_SIZE, TEX_SIZE, TEX_SIZE, TEX_SIZE);
        graphics.setColor(1.0F, 1.0F, 1.0F, 1.0F);
        RenderSystem.disableBlend();
    }
}
