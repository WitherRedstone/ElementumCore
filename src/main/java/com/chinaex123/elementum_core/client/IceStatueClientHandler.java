package com.chinaex123.elementum_core.client;

import com.chinaex123.elementum_core.entity.IceStatueEntity;
import com.chinaex123.elementum_core.util.freezing.IceMesh;
import com.chinaex123.elementum_core.network.entityfreezing.IceCapturePayload;
import com.chinaex123.elementum_core.network.entityfreezing.IceMeshPayload;
import com.chinaex123.elementum_core.network.entityfreezing.IceMeshUploadPayload;
import com.mojang.blaze3d.vertex.PoseStack;
import net.minecraft.client.Minecraft;
import net.minecraft.client.renderer.entity.EntityRenderDispatcher;
import net.minecraft.client.renderer.entity.state.EntityRenderState;
import net.minecraft.client.renderer.state.level.CameraRenderState;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.level.Level;
import net.neoforged.neoforge.client.network.ClientPacketDistributor;
import net.neoforged.neoforge.network.handling.IPayloadContext;

import java.util.HashMap;
import java.util.Map;
import java.util.UUID;

public final class IceStatueClientHandler {

    private static final Map<UUID, PendingDownload> DOWNLOADS = new HashMap<>();

    private static final int MAX_DOWNLOADS = 32;

    private IceStatueClientHandler() {
    }

    public static void capture(IceCapturePayload payload) {
        Minecraft minecraft = Minecraft.getInstance();
        Level level = minecraft.level;
        if (level == null) {
            return;
        }
        Entity source = level.getEntity(payload.sourceId());
        if (source == null || !source.getUUID().equals(payload.sourceUuid())) {
            return;
        }

        EntityRenderDispatcher dispatcher = minecraft.getEntityRenderDispatcher();
        float partialTick = minecraft.getDeltaTracker().getGameTimeDeltaPartialTick(false);
        EntityRenderState state = dispatcher.extractEntity(source, partialTick);
        state.isInvisible = false;
        state.outlineColor = 0;
        state.displayFireAnimation = false;
        state.nameTag = null;
        state.scoreText = null;
        state.shadowPieces.clear();

        CameraRenderState camera = new CameraRenderState();
        camera.pos = minecraft.gameRenderer.mainCamera().position();
        camera.orientation.set(minecraft.gameRenderer.mainCamera().rotation());
        camera.initialized = true;

        IceMeshCollector collector = new IceMeshCollector();
        dispatcher.submit(state, camera, 0.0D, 0.0D, 0.0D, new PoseStack(), collector);
        IceMesh mesh = collector.finish(payload.width(), payload.height());
        if (mesh.isEmpty()) {
            return;
        }

        IceMeshUploadPayload.send(mesh, payload.statueId(), payload.statueUuid(), payload.request(), payload.dimension(),
                ClientPacketDistributor::sendToServer);
    }

    public static void acceptUpload(IceMeshUploadPayload payload, IPayloadContext context) {
        if (!(context.player() instanceof ServerPlayer player)) {
            return;
        }
        ServerLevel level = player.level();
        Entity entity = level.getEntity(payload.statueId());
        if (entity instanceof IceStatueEntity statue && statue.getUUID().equals(payload.statueUuid())) {
            statue.acceptUpload(player, payload);
        }
    }

    public static void receive(IceMeshPayload payload) {
        Minecraft minecraft = Minecraft.getInstance();
        Level level = minecraft.level;
        if (level == null) {
            return;
        }
        Entity entity = level.getEntity(payload.statueId());
        if (!(entity instanceof IceStatueEntity statue) || !statue.getUUID().equals(payload.statueUuid())) {
            return;
        }

        PendingDownload download = DOWNLOADS.get(payload.statueUuid());
        if (download == null) {
            if (DOWNLOADS.size() >= MAX_DOWNLOADS) {
                return;
            }
            download = new PendingDownload(payload.total(), level.getGameTime());
            DOWNLOADS.put(payload.statueUuid(), download);
        }
        if (!download.assembly.add(payload.index(), payload.total(), payload.data())) {
            DOWNLOADS.remove(payload.statueUuid());
            return;
        }
        if (download.assembly.complete()) {
            DOWNLOADS.remove(payload.statueUuid());
            statue.setClientMesh(IceMesh.decode(download.assembly.finish(), statue.getBbWidth(), statue.getBbHeight()));
        }
    }

    public static void tick() {
        Minecraft minecraft = Minecraft.getInstance();
        Level level = minecraft.level;
        if (level == null) {
            DOWNLOADS.clear();
            return;
        }
        long now = level.getGameTime();
        DOWNLOADS.entrySet().removeIf(entry -> now - entry.getValue().startedAt > 200L);
    }

    private static final class PendingDownload {

        private final IceMesh.Assembly assembly;
        private final long startedAt;

        private PendingDownload(int total, long startedAt) {
            this.assembly = new IceMesh.Assembly(total);
            this.startedAt = startedAt;
        }
    }
}
