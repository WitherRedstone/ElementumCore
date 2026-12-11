package com.chinaex123.elementum_core.network;

import com.chinaex123.elementum_core.ElementumCore;
import com.chinaex123.elementum_core.client.IceStatueClientHandler;
import com.chinaex123.elementum_core.client.particle.RadiationParticles;
import com.chinaex123.elementum_core.network.entityfreezing.IceCapturePayload;
import com.chinaex123.elementum_core.network.entityfreezing.IceMeshPayload;
import com.chinaex123.elementum_core.network.entityfreezing.IceMeshUploadPayload;
import com.chinaex123.elementum_core.network.radiation.RadiationSourcePayload;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.neoforge.network.event.RegisterPayloadHandlersEvent;
import net.neoforged.neoforge.network.registration.PayloadRegistrar;

@EventBusSubscriber(modid = ElementumCore.MODID)
public final class ECNetwork {

    private static final String PROTOCOL = "1";

    private ECNetwork() {
    }

    @SubscribeEvent
    public static void registerPayloads(RegisterPayloadHandlersEvent event) {
        PayloadRegistrar registrar = event.registrar(PROTOCOL);

        // 服务端 → 客户端：请求抓取某个实体的几何
        registrar.playToClient(IceCapturePayload.TYPE, IceCapturePayload.STREAM_CODEC,
                (payload, context) -> context.enqueueWork(() -> IceStatueClientHandler.capture(payload)));

        // 客户端 → 服务端：回传抓到的网格
        registrar.playToServer(IceMeshUploadPayload.TYPE, IceMeshUploadPayload.STREAM_CODEC,
                (payload, context) -> context.enqueueWork(() -> IceStatueClientHandler.acceptUpload(payload, context)));

        // 服务端 → 客户端：把保存好的网格同步给其他玩家
        registrar.playToClient(IceMeshPayload.TYPE, IceMeshPayload.STREAM_CODEC,
                (payload, context) -> context.enqueueWork(() -> IceStatueClientHandler.receive(payload)));

        // 服务端 → 客户端：同步辐射泄漏源（mSvH <= 0 表示清空）
        registrar.playToClient(RadiationSourcePayload.TYPE, RadiationSourcePayload.STREAM_CODEC,
                (payload, context) -> context.enqueueWork(
                        () -> RadiationParticles.onSourceSync(payload.pos(), payload.mSvH(), payload.ticks())));
    }
}
