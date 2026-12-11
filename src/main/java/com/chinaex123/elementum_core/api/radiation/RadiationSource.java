package com.chinaex123.elementum_core.api.radiation;

import net.minecraft.core.BlockPos;

public record RadiationSource(BlockPos pos, double mSvH, int ticksLeft) {

    public RadiationSource tick() {
        return new RadiationSource(this.pos, this.mSvH, this.ticksLeft - 1);
    }

    public boolean alive() {
        return this.ticksLeft > 0;
    }
}
