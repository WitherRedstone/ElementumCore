package com.chinaex123.elementum_core.network.radiation;

import com.chinaex123.elementum_core.ElementumCore;
import net.minecraft.core.BlockPos;
import net.minecraft.network.RegistryFriendlyByteBuf;
import net.minecraft.network.codec.ByteBufCodecs;
import net.minecraft.network.codec.StreamCodec;
import net.minecraft.network.protocol.common.custom.CustomPacketPayload;

public record RadiationSourcePayload(BlockPos pos, double mSvH, int ticks) implements CustomPacketPayload {

    public static final CustomPacketPayload.Type<RadiationSourcePayload> TYPE =
            new CustomPacketPayload.Type<>(ElementumCore.id("radiation_source"));

    public static final StreamCodec<RegistryFriendlyByteBuf, RadiationSourcePayload> STREAM_CODEC =
            StreamCodec.composite(
                    BlockPos.STREAM_CODEC, RadiationSourcePayload::pos,
                    ByteBufCodecs.DOUBLE, RadiationSourcePayload::mSvH,
                    ByteBufCodecs.VAR_INT, RadiationSourcePayload::ticks,
                    RadiationSourcePayload::new);

    @Override
    public CustomPacketPayload.Type<? extends CustomPacketPayload> type() {
        return TYPE;
    }
}
