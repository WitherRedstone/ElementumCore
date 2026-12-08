package com.chinaex123.elementum_core.network.entityfreezing;

import com.chinaex123.elementum_core.ElementumCore;
import com.chinaex123.elementum_core.util.freezing.IceMesh;
import net.minecraft.core.UUIDUtil;
import net.minecraft.network.RegistryFriendlyByteBuf;
import net.minecraft.network.codec.StreamCodec;
import net.minecraft.network.protocol.common.custom.CustomPacketPayload;
import net.minecraft.resources.Identifier;

import java.util.UUID;
import java.util.function.Consumer;

public record IceMeshUploadPayload(int statueId, UUID statueUuid, UUID request, Identifier dimension,
                                   int index, int total, byte[] data) implements CustomPacketPayload {

    public static final Type<IceMeshUploadPayload> TYPE = new Type<>(ElementumCore.id("ice_mesh_upload"));

    public static final StreamCodec<RegistryFriendlyByteBuf, IceMeshUploadPayload> STREAM_CODEC = StreamCodec.of(
            (buf, payload) -> {
                buf.writeVarInt(payload.statueId);
                UUIDUtil.STREAM_CODEC.encode(buf, payload.statueUuid);
                UUIDUtil.STREAM_CODEC.encode(buf, payload.request);
                buf.writeIdentifier(payload.dimension);
                buf.writeVarInt(payload.index);
                buf.writeVarInt(payload.total);
                buf.writeByteArray(payload.data);
            },
            buf -> new IceMeshUploadPayload(
                    buf.readVarInt(),
                    UUIDUtil.STREAM_CODEC.decode(buf),
                    UUIDUtil.STREAM_CODEC.decode(buf),
                    buf.readIdentifier(),
                    buf.readVarInt(),
                    buf.readVarInt(),
                    buf.readByteArray())
    );

    public static void send(IceMesh mesh, int statueId, UUID statueUuid, UUID request, Identifier dimension,
                            Consumer<IceMeshUploadPayload> sender) {
        byte[] encoded = mesh.encode();
        if (encoded.length == 0) {
            return;
        }
        int total = Math.max(1, (encoded.length + IceMesh.CHUNK_BYTES - 1) / IceMesh.CHUNK_BYTES);
        for (int index = 0; index < total; index++) {
            int offset = index * IceMesh.CHUNK_BYTES;
            int length = Math.min(IceMesh.CHUNK_BYTES, encoded.length - offset);
            byte[] chunk = new byte[length];
            System.arraycopy(encoded, offset, chunk, 0, length);
            sender.accept(new IceMeshUploadPayload(statueId, statueUuid, request, dimension, index, total, chunk));
        }
    }

    @Override
    public Type<? extends CustomPacketPayload> type() {
        return TYPE;
    }
}
