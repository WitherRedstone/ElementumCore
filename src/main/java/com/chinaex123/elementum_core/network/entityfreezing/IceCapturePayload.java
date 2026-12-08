package com.chinaex123.elementum_core.network.entityfreezing;

import com.chinaex123.elementum_core.ElementumCore;
import net.minecraft.core.UUIDUtil;
import net.minecraft.network.RegistryFriendlyByteBuf;
import net.minecraft.network.codec.StreamCodec;
import net.minecraft.network.protocol.common.custom.CustomPacketPayload;
import net.minecraft.resources.Identifier;

import java.util.UUID;

public record IceCapturePayload(int sourceId, UUID sourceUuid, int statueId, UUID statueUuid, UUID request,
                                Identifier dimension, float width, float height, boolean commit) implements CustomPacketPayload {

    public static final Type<IceCapturePayload> TYPE = new Type<>(ElementumCore.id("ice_capture"));

    public static final StreamCodec<RegistryFriendlyByteBuf, IceCapturePayload> STREAM_CODEC = StreamCodec.of(
            (buf, payload) -> {
                buf.writeVarInt(payload.sourceId);
                UUIDUtil.STREAM_CODEC.encode(buf, payload.sourceUuid);
                buf.writeVarInt(payload.statueId);
                UUIDUtil.STREAM_CODEC.encode(buf, payload.statueUuid);
                UUIDUtil.STREAM_CODEC.encode(buf, payload.request);
                buf.writeIdentifier(payload.dimension);
                buf.writeFloat(payload.width);
                buf.writeFloat(payload.height);
                buf.writeBoolean(payload.commit);
            },
            buf -> new IceCapturePayload(
                    buf.readVarInt(),
                    UUIDUtil.STREAM_CODEC.decode(buf),
                    buf.readVarInt(),
                    UUIDUtil.STREAM_CODEC.decode(buf),
                    UUIDUtil.STREAM_CODEC.decode(buf),
                    buf.readIdentifier(),
                    buf.readFloat(),
                    buf.readFloat(),
                    buf.readBoolean())
    );

    @Override
    public Type<? extends CustomPacketPayload> type() {
        return TYPE;
    }
}
