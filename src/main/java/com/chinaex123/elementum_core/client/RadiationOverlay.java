package com.chinaex123.elementum_core.client;

import com.chinaex123.elementum_core.ElementumCore;
import com.chinaex123.elementum_core.init.ECEffects;
import net.minecraft.client.DeltaTracker;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.GuiGraphicsExtractor;
import net.minecraft.client.renderer.RenderPipelines;
import net.minecraft.resources.Identifier;
import net.minecraft.util.ARGB;
import net.minecraft.util.Mth;
import net.minecraft.world.effect.MobEffectInstance;
import net.neoforged.neoforge.client.gui.GuiLayer;

public final class RadiationOverlay implements GuiLayer {

    public static final RadiationOverlay INSTANCE = new RadiationOverlay();
    private static final Identifier VIGNETTE = ElementumCore.id("textures/misc/radiation_vignette.png");
    private static final float MAX_ALPHA = 0.75F;

    private RadiationOverlay() {
    }

    @Override
    public void render(GuiGraphicsExtractor graphics, DeltaTracker deltaTracker) {
        Minecraft minecraft = Minecraft.getInstance();
        if (minecraft.player == null) {
            return;
        }
        MobEffectInstance effect = minecraft.player.getEffect(ECEffects.RADIATION);
        if (effect == null) {
            return;
        }

        float level = Mth.clamp(effect.getAmplifier() + 1, 1, 3);
        float pulse = 0.9F + 0.1F * Mth.sin((minecraft.player.tickCount + deltaTracker.getGameTimeDeltaPartialTick(false)) * 0.15F);
        float alpha = Mth.clamp((0.2F + 0.18F * level) * pulse, 0.0F, MAX_ALPHA);

        int width = graphics.guiWidth();
        int height = graphics.guiHeight();
        graphics.blit(RenderPipelines.GUI_TEXTURED, VIGNETTE,
                0, 0, 0.0F, 0.0F,
                width, height,
                width, height,
                ARGB.white(alpha));
    }
}
