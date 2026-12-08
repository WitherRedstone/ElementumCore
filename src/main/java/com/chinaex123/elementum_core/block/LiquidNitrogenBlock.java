package com.chinaex123.elementum_core.block;

import net.minecraft.core.BlockPos;
import net.minecraft.core.particles.ParticleTypes;
import net.minecraft.util.RandomSource;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.LiquidBlock;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.material.FlowingFluid;

public class LiquidNitrogenBlock extends LiquidBlock {

    public LiquidNitrogenBlock(FlowingFluid fluid, Properties properties) {
        super(fluid, properties);
    }

    @Override
    public void animateTick(BlockState state, Level level, BlockPos pos, RandomSource random) {
        double surface = pos.getY() + state.getFluidState().getOwnHeight();
        if (surface <= pos.getY() + 0.05D) {
            return;
        }
        if (random.nextInt(6) != 0) {
            return;
        }
        double x = pos.getX() + 0.2D + random.nextDouble() * 0.6D;
        double y = surface + 0.02D;
        double z = pos.getZ() + 0.2D + random.nextDouble() * 0.6D;
        level.addParticle(ParticleTypes.CLOUD, x, y, z,
                (random.nextDouble() - 0.5D) * 0.01D, 0.012D + random.nextDouble() * 0.01D,
                (random.nextDouble() - 0.5D) * 0.01D);
        if (random.nextInt(4) == 0) {
            level.addParticle(ParticleTypes.SNOWFLAKE, x, y, z, 0.0D, 0.01D, 0.0D);
        }
    }
}
