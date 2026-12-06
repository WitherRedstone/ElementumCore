package com.chinaex123.elementum_core.block;

import com.chinaex123.elementum_core.event.freezing.FreezingLogic;
import com.mojang.serialization.MapCodec;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.core.particles.ParticleTypes;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.tags.FluidTags;
import net.minecraft.util.RandomSource;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.material.FluidState;
import net.minecraft.world.phys.Vec3;

import java.util.ArrayList;
import java.util.List;

public class DryIceBlock extends Block {

    public static final MapCodec<DryIceBlock> CODEC = simpleCodec(DryIceBlock::new);

    private static final int VAPOR_PER_BURST = 16;
    private static final int VAPOR_INTERVAL = 4;

    public DryIceBlock(Properties properties) {
        super(properties);
    }

    @Override
    protected MapCodec<? extends Block> codec() {
        return CODEC;
    }

    @Override
    protected void onPlace(BlockState state, Level level, BlockPos pos, BlockState oldState, boolean movedByPiston) {
        if (oldState.is(this) || !(level instanceof ServerLevel server)) {
            return;
        }
        if (level.dimension() == Level.NETHER) {
            if (level.removeBlock(pos, false)) {
                FreezingLogic.releaseSublimation(server, Vec3.atCenterOf(pos));
            }
            return;
        }
        level.scheduleTick(pos, this, VAPOR_INTERVAL);
    }

    @Override
    protected void neighborChanged(BlockState state, Level level, BlockPos pos, Block block, BlockPos fromPos,
                                   boolean movedByPiston) {
        if (level instanceof ServerLevel && hasAdjacentWater(level, pos)) {
            level.scheduleTick(pos, this, VAPOR_INTERVAL);
        }
    }

    @Override
    protected void tick(BlockState state, ServerLevel level, BlockPos pos, RandomSource random) {
        List<Direction> wetSides = new ArrayList<>(6);
        for (Direction direction : Direction.values()) {
            if (isWaterSource(level, pos.relative(direction))) {
                wetSides.add(direction);
            }
        }
        if (wetSides.isEmpty()) {
            return;
        }
        int offset = random.nextInt(wetSides.size());
        for (int i = 0; i < VAPOR_PER_BURST; i++) {
            spoutFrom(level, pos, wetSides.get((offset + i) % wetSides.size()), random);
        }
        level.scheduleTick(pos, this, VAPOR_INTERVAL);
    }

    private static boolean hasAdjacentWater(Level level, BlockPos pos) {
        for (Direction direction : Direction.values()) {
            if (isWaterSource(level, pos.relative(direction))) {
                return true;
            }
        }
        return false;
    }

    private static boolean isWaterSource(Level level, BlockPos pos) {
        if (!level.hasChunkAt(pos)) {
            return false;
        }
        FluidState fluid = level.getFluidState(pos);
        return fluid.is(FluidTags.WATER) && fluid.isSource();
    }

    private static void spoutFrom(ServerLevel level, BlockPos pos, Direction face, RandomSource random) {
        double x = pos.getX() + 0.5D;
        double y = pos.getY() + 0.5D;
        double z = pos.getZ() + 0.5D;
        double vx;
        double vz;
        if (face.getStepY() != 0) {
            x += (random.nextDouble() - 0.5D) * 0.8D;
            y += face.getStepY() * 0.55D;
            z += (random.nextDouble() - 0.5D) * 0.8D;
            double angle = random.nextDouble() * Math.PI * 2.0D;
            vx = Math.cos(angle) * 0.045D;
            vz = Math.sin(angle) * 0.045D;
        } else {
            double tangent = (random.nextDouble() - 0.5D) * 0.8D;
            x += face.getStepX() * 0.55D + face.getStepZ() * tangent;
            y = pos.getY() + 0.65D + random.nextDouble() * 0.3D;
            z += face.getStepZ() * 0.55D + face.getStepX() * tangent;
            double speed = 0.035D + random.nextDouble() * 0.02D;
            double sideways = (random.nextDouble() - 0.5D) * 0.04D;
            vx = face.getStepX() * speed + face.getStepZ() * sideways;
            vz = face.getStepZ() * speed + face.getStepX() * sideways;
        }
        level.sendParticles(ParticleTypes.CLOUD, x, y, z, 0, vx, face == Direction.DOWN ? -0.008D : 0.008D, vz, 1.0D);
    }
}
