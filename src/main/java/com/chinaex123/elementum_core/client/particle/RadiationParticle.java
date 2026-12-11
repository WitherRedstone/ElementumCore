package com.chinaex123.elementum_core.client.particle;

import net.minecraft.client.multiplayer.ClientLevel;
import net.minecraft.client.particle.Particle;
import net.minecraft.client.particle.ParticleProvider;
import net.minecraft.client.particle.SmokeParticle;
import net.minecraft.client.particle.SpriteSet;
import net.minecraft.core.particles.SimpleParticleType;
import net.minecraft.util.RandomSource;

public class RadiationParticle extends SmokeParticle {

    private RadiationParticle(ClientLevel level, double x, double y, double z,
                              double xd, double yd, double zd, SpriteSet sprites) {
        super(level, x, y, z, xd, yd, zd, 1.0F, sprites);
        this.setColor(0.2F, 0.66F, 0.32F);
    }

    public static class Provider implements ParticleProvider<SimpleParticleType> {
        private final SpriteSet sprites;

        public Provider(SpriteSet sprites) {
            this.sprites = sprites;
        }

        @Override
        public Particle createParticle(SimpleParticleType type, ClientLevel level,
                                       double x, double y, double z,
                                       double xd, double yd, double zd, RandomSource random) {
            return new RadiationParticle(level, x, y, z, xd, yd, zd, this.sprites);
        }
    }
}
