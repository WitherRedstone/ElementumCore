package com.chinaex123.elementum_core.api.gas.attribute;

import com.mojang.serialization.Codec;
import com.mojang.serialization.codecs.RecordCodecBuilder;

public record GasFuel(int burnTicks, long energyPerTick) {

    public static final Codec<GasFuel> CODEC = RecordCodecBuilder.create(instance -> instance.group(
            Codec.INT.fieldOf("burn_time").forGetter(GasFuel::burnTicks),
            Codec.LONG.fieldOf("energy").forGetter(GasFuel::energyPerTick)
    ).apply(instance, GasFuel::new));

    public long energyPerMb() {
        return this.burnTicks * this.energyPerTick;
    }
}
