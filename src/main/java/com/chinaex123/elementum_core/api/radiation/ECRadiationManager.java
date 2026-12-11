package com.chinaex123.elementum_core.api.radiation;

import com.chinaex123.elementum_core.api.gas.GasStack;
import com.chinaex123.elementum_core.init.ECEffects;
import com.chinaex123.elementum_core.init.ECGasAttributes;
import com.chinaex123.elementum_core.network.radiation.RadiationSourcePayload;
import net.minecraft.core.BlockPos;
import net.minecraft.resources.ResourceKey;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.level.ChunkPos;
import net.minecraft.world.level.Level;
import net.neoforged.neoforge.network.PacketDistributor;

import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

public final class ECRadiationManager {

    public static final int CHUNK_RADIUS = 8;
    public static final int REFRESH_INTERVAL = 20;
    public static final int EFFECT_DURATION = 200;

    private static final Map<ResourceKey<Level>, List<RadiationSource>> SOURCES = new ConcurrentHashMap<>();

    private ECRadiationManager() {
    }

    public static void leak(ServerLevel level, BlockPos pos, double mSvH, int durationTicks) {
        if (mSvH <= 0.0 || durationTicks <= 0) {
            return;
        }
        SOURCES.computeIfAbsent(level.dimension(), l -> new java.util.concurrent.CopyOnWriteArrayList<>())
                .add(new RadiationSource(pos.immutable(), mSvH, durationTicks));
        RadiationSourcePayload payload = new RadiationSourcePayload(pos.immutable(), mSvH, durationTicks);
        for (ServerPlayer player : level.players()) {
            PacketDistributor.sendToPlayer(player, payload);
        }
    }

    public static void leakGas(ServerLevel level, BlockPos pos, GasStack gas, int durationTicks) {
        if (gas == null || gas.isEmpty()) {
            return;
        }
        var radioactivity = ECGasAttributes.radioactivity(level.registryAccess(), gas.gas());
        if (radioactivity == null || radioactivity.radioactivity() <= 0.0) {
            return;
        }
        leak(level, pos, radioactivity.radioactivity(), durationTicks);
    }

    public static void tick(ServerLevel level) {
        List<RadiationSource> sources = SOURCES.get(level.dimension());
        if (sources == null || sources.isEmpty()) {
            return;
        }
        sources.removeIf(source -> !source.alive());
        if (sources.isEmpty()) {
            SOURCES.remove(level.dimension());
            return;
        }
        sources.replaceAll(RadiationSource::tick);
        if (level.getGameTime() % REFRESH_INTERVAL != 0) {
            return;
        }
        for (RadiationSource source : sources) {
            ChunkPos center = new ChunkPos(source.pos().getX() >> 4, source.pos().getZ() >> 4);
            for (ServerPlayer player : level.players()) {
                if (!player.isAlive() || player.isSpectator() || player.isCreative()) {
                    continue;
                }
                ChunkPos playerChunk = player.chunkPosition();
                int dx = Math.abs(playerChunk.x() - center.x());
                int dz = Math.abs(playerChunk.z() - center.z());
                int distance = Math.max(dx, dz);
                if (distance > CHUNK_RADIUS) {
                    continue;
                }
                int amplifier = Math.clamp((int) (source.mSvH() / 10.0) - distance / 3, 0, 2);
                player.addEffect(new MobEffectInstance(ECEffects.RADIATION, EFFECT_DURATION, amplifier, false, true, true));
            }
        }
    }

    public static void clear(ServerLevel level) {
        SOURCES.remove(level.dimension());
        RadiationSourcePayload clear = new RadiationSourcePayload(BlockPos.ZERO, 0.0, 0);
        for (ServerPlayer player : level.players()) {
            PacketDistributor.sendToPlayer(player, clear);
        }
    }
}
