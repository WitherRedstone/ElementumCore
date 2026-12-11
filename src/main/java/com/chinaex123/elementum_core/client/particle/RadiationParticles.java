package com.chinaex123.elementum_core.client.particle;

import com.chinaex123.elementum_core.init.ECEffects;
import com.chinaex123.elementum_core.init.ECParticles;
import net.minecraft.client.Minecraft;
import net.minecraft.core.BlockPos;
import net.minecraft.util.RandomSource;

import java.util.Iterator;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

public final class RadiationParticles {

    private static final int CHUNK_RADIUS = 8;
    private static final int PARTICLE_INTERVAL = 4;
    private static final Map<BlockPos, Source> SOURCES = new ConcurrentHashMap<>();

    private record Source(BlockPos pos, double mSvH, int ticks) {
        Source tick() {
            return new Source(this.pos, this.mSvH, this.ticks - 1);
        }
    }

    private RadiationParticles() {
    }

    public static void onSourceSync(BlockPos pos, double mSvH, int ticks) {
        if (mSvH <= 0.0 || ticks <= 0) {
            SOURCES.clear();
        } else {
            SOURCES.put(pos, new Source(pos, mSvH, ticks));
        }
    }

    public static void tick() {
        Minecraft minecraft = Minecraft.getInstance();
        if (minecraft.level == null || minecraft.player == null) {
            SOURCES.clear();
            return;
        }
        if (!SOURCES.isEmpty()) {
            Iterator<Map.Entry<BlockPos, Source>> iterator = SOURCES.entrySet().iterator();
            while (iterator.hasNext()) {
                Map.Entry<BlockPos, Source> entry = iterator.next();
                Source source = entry.getValue().tick();
                if (source.ticks() <= 0) {
                    iterator.remove();
                } else {
                    entry.setValue(source);
                }
            }
        }
        if (minecraft.level.getGameTime() % PARTICLE_INTERVAL != 0L) {
            return;
        }
        RandomSource random = minecraft.level.getRandom();
        boolean hasEffect = minecraft.player.getEffect(ECEffects.RADIATION) != null;
        if (SOURCES.isEmpty() && !hasEffect) {
            return;
        }
        double radius = CHUNK_RADIUS * 16.0;
        for (Source source : SOURCES.values()) {
            double dx = source.pos().getX() + 0.5 - minecraft.player.getX();
            double dz = source.pos().getZ() + 0.5 - minecraft.player.getZ();
            if (dx * dx + dz * dz > (radius + 16.0) * (radius + 16.0)) {
                continue;
            }
            for (int i = 0; i < 3; i++) {
                double x = source.pos().getX() + 0.5 + (random.nextDouble() - 0.5) * 2.0 * radius;
                double y = source.pos().getY() + 0.5 + (random.nextDouble() - 0.5) * 16.0;
                double z = source.pos().getZ() + 0.5 + (random.nextDouble() - 0.5) * 2.0 * radius;
                if (minecraft.player.distanceToSqr(x, y, z) > 96.0 * 96.0) {
                    continue;
                }
                minecraft.level.addParticle(ECParticles.RADIATION.get(), x, y, z, 0.0, 0.02, 0.0);
            }
        }
        if (hasEffect) {
            for (int i = 0; i < 2; i++) {
                double x = minecraft.player.getX() + (random.nextDouble() - 0.5) * 20.0;
                double y = minecraft.player.getY() + random.nextDouble() * 4.0 - 1.0;
                double z = minecraft.player.getZ() + (random.nextDouble() - 0.5) * 20.0;
                minecraft.level.addParticle(ECParticles.RADIATION.get(), x, y, z, 0.0, 0.02, 0.0);
            }
        }
    }
}
