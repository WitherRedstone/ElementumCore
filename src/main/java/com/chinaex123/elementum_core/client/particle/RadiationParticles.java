package com.chinaex123.elementum_core.client.particle;

import com.chinaex123.elementum_core.init.ECEffects;
import com.chinaex123.elementum_core.init.ECParticles;
import net.minecraft.client.Minecraft;
import net.minecraft.util.RandomSource;

public final class RadiationParticles {

    private RadiationParticles() {
    }

    public static void tick() {
        Minecraft minecraft = Minecraft.getInstance();
        if (minecraft.level == null || minecraft.player == null) {
            return;
        }
        if (minecraft.player.getEffect(ECEffects.RADIATION) == null) {
            return;
        }
        if (minecraft.level.getGameTime() % 4L != 0L) {
            return;
        }
        RandomSource random = minecraft.level.getRandom();
        for (int i = 0; i < 2; i++) {
            double x = minecraft.player.getX() + (random.nextDouble() - 0.5) * 20.0;
            double y = minecraft.player.getY() + random.nextDouble() * 4.0 - 1.0;
            double z = minecraft.player.getZ() + (random.nextDouble() - 0.5) * 20.0;
            minecraft.level.addParticle(ECParticles.RADIATION.get(), x, y, z, 0.0, 0.02, 0.0);
        }
    }
}
