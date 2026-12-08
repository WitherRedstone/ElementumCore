package com.chinaex123.elementum_core.entity;

import com.chinaex123.elementum_core.util.freezing.IceMesh;
import com.chinaex123.elementum_core.network.entityfreezing.IceMeshPayload;
import com.chinaex123.elementum_core.network.entityfreezing.IceMeshUploadPayload;
import net.minecraft.core.particles.ParticleTypes;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.network.syncher.EntityDataAccessor;
import net.minecraft.network.syncher.EntityDataSerializers;
import net.minecraft.network.syncher.SynchedEntityData;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.sounds.SoundSource;
import net.minecraft.world.damagesource.DamageSource;
import net.minecraft.world.entity.*;
import net.minecraft.world.entity.projectile.Projectile;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.storage.ValueInput;
import net.minecraft.world.level.storage.ValueOutput;
import net.minecraft.world.phys.Vec3;
import net.neoforged.neoforge.network.PacketDistributor;
import org.jetbrains.annotations.Nullable;

import java.util.UUID;

public class IceStatueEntity extends Entity {

    private static final EntityDataAccessor<Integer> DATA_ENTITY_TYPE = SynchedEntityData.defineId(IceStatueEntity.class, EntityDataSerializers.INT);
    private static final EntityDataAccessor<Float> DATA_WIDTH = SynchedEntityData.defineId(IceStatueEntity.class, EntityDataSerializers.FLOAT);
    private static final EntityDataAccessor<Float> DATA_HEIGHT = SynchedEntityData.defineId(IceStatueEntity.class, EntityDataSerializers.FLOAT);

    private static final double PUSH_SPEED = 0.06D;

    /** 客户端收到的冰网格，为空时渲染器回退成包围盒。 */
    @Nullable
    private IceMesh clientMesh;

    /** 服务端保存的冰网格，用于同步给其他玩家。 */
    @Nullable
    private IceMesh serverMesh;

    /** 正在被冻结的源实体 UUID，网格回来后再移除它。 */
    @Nullable
    private UUID sourceUuid;

    /** 源实体的兵役期限刻，超时就直接移除。 */
    private long captureDeadline;

    /** 等待客户端回传的分段网格。 */
    @Nullable
    private IceMesh.Assembly upload;

    public IceStatueEntity(EntityType<?> type, Level level) {
        super(type, level);
        this.blocksBuilding = false;
        this.setNoGravity(false);
    }

    @Override
    protected void defineSynchedData(SynchedEntityData.Builder builder) {
        builder.define(DATA_ENTITY_TYPE, -1);
        builder.define(DATA_WIDTH, 0.6F);
        builder.define(DATA_HEIGHT, 1.8F);
    }

    public void capture(LivingEntity source) {
        this.entityData.set(DATA_ENTITY_TYPE, BuiltInRegistries.ENTITY_TYPE.getId(source.getType()));
        this.entityData.set(DATA_WIDTH, source.getBbWidth());
        this.entityData.set(DATA_HEIGHT, source.getBbHeight());
        this.snapTo(source.getX(), source.getY(), source.getZ(), source.getYRot(), source.getXRot());
        this.refreshDimensions();
        this.sourceUuid = source.getUUID();
        this.captureDeadline = this.level().getGameTime() + 100L;
    }

    public void acceptUpload(ServerPlayer player, IceMeshUploadPayload payload) {
        if (this.isRemoved() || !this.getUUID().equals(payload.statueUuid())) {
            return;
        }
        if (!this.level().dimension().identifier().equals(payload.dimension())) {
            return;
        }
        if (this.serverMesh != null) {
            return;
        }
        if (this.upload == null) {
            this.upload = new IceMesh.Assembly(payload.total());
        }
        if (!this.upload.add(payload.index(), payload.total(), payload.data())) {
            this.upload = null;
            return;
        }
        if (!this.upload.complete()) {
            return;
        }
        this.serverMesh = IceMesh.decode(this.upload.finish(), this.getBbWidth(), this.getBbHeight());
        this.upload = null;
        this.dropSource();
        if (!this.serverMesh.isEmpty()) {
            IceMeshPayload.send(this.serverMesh, this.getId(), this.getUUID(), payload.request(),
                    this.level().dimension().identifier(),
                    part -> PacketDistributor.sendToPlayersTrackingEntity(this, part));
        }
    }

    public void sendMesh(ServerPlayer player) {
        if (this.serverMesh == null || this.serverMesh.isEmpty()) {
            return;
        }
        IceMeshPayload.send(this.serverMesh, this.getId(), this.getUUID(), UUID.randomUUID(),
                this.level().dimension().identifier(),
                part -> PacketDistributor.sendToPlayer(player, part));
    }

    @Override
    public void startSeenByPlayer(ServerPlayer player) {
        super.startSeenByPlayer(player);
        this.sendMesh(player);
    }

    private void dropSource() {
        UUID uuid = this.sourceUuid;
        this.sourceUuid = null;
        if (uuid != null && this.level() instanceof ServerLevel server) {
            Entity source = server.getEntities().get(uuid);
            if (source != null) {
                source.discard();
            }
        }
    }

    public IceMesh getDisplayMesh() {
        return this.clientMesh != null ? this.clientMesh : IceMesh.EMPTY;
    }

    public void setClientMesh(@Nullable IceMesh mesh) {
        this.clientMesh = mesh;
    }

    public int getCapturedTypeId() {
        return this.entityData.get(DATA_ENTITY_TYPE);
    }

    @Nullable
    public EntityType<?> getCapturedType() {
        return BuiltInRegistries.ENTITY_TYPE.byId(this.getCapturedTypeId());
    }

    @Override
    public EntityDimensions getDimensions(Pose pose) {
        return EntityDimensions.scalable(this.entityData.get(DATA_WIDTH), this.entityData.get(DATA_HEIGHT));
    }

    @Override
    public void tick() {
        super.tick();
        if (!(this.level() instanceof ServerLevel server)) {
            return;
        }
        if (this.sourceUuid != null && this.level().getGameTime() > this.captureDeadline) {
            this.dropSource();
        }
        this.setDeltaMovement(this.getDeltaMovement().add(0.0D, -0.04D, 0.0D));

        double pushX = 0.0D;
        double pushZ = 0.0D;
        for (Entity other : server.getEntities(this, this.getBoundingBox().inflate(0.12D), this::canContact)) {
            if (this.exceedsShatterSpeed(other)) {
                this.shatter();
                return;
            }
            Vec3 movement = other.getKnownMovement();
            double dx = other.getX() - this.getX();
            double dz = other.getZ() - this.getZ();
            if (movement.x * dx + movement.z * dz <= 1.0E-4D) {
                continue;
            }
            double length = Math.max(0.001D, Math.hypot(dx, dz));
            double speed = Math.min(1.0D, Math.hypot(movement.x, movement.z) / 0.12D);
            pushX -= dx / length * PUSH_SPEED * speed;
            pushZ -= dz / length * PUSH_SPEED * speed;
        }

        this.move(MoverType.SELF, this.getDeltaMovement());
        if (pushX != 0.0D || pushZ != 0.0D) {
            this.move(MoverType.SELF, new Vec3(pushX, 0.0D, pushZ));
        }
        this.setDeltaMovement(this.getDeltaMovement().multiply(0.98D, this.onGround() ? 0.0D : 0.98D, 0.98D));
    }

    private boolean canContact(Entity other) {
        return other != this
                && other.isAlive()
                && !(other instanceof IceStatueEntity)
                && (other instanceof LivingEntity
                    || other instanceof Projectile
                    || other.isPushable());
    }

    private boolean exceedsShatterSpeed(Entity other) {
        return other.getKnownMovement().subtract(this.getKnownMovement()).lengthSqr() > 0.0625D;
    }

    @Override
    public boolean canBeCollidedWith(Entity other) {
        return false;
    }

    @Override
    public void push(Entity other) {
        if (!this.level().isClientSide() && this.canContact(other) && this.exceedsShatterSpeed(other)) {
            this.shatter();
            return;
        }
        super.push(other);
    }

    @Override
    public boolean isPickable() {
        return true;
    }

    @Override
    public boolean isPushable() {
        return !this.isRemoved();
    }

    @Override
    public boolean hurtServer(ServerLevel serverLevel, DamageSource source, float amount) {
        if (source.getDirectEntity() == null) {
            return false;
        }
        this.shatter();
        return true;
    }

    private void shatter() {
        if (this.level() instanceof ServerLevel server) {
            server.playSound(null, this.blockPosition(), SoundEvents.GLASS_BREAK, SoundSource.BLOCKS, 1.0F, 0.85F);
            server.sendParticles(ParticleTypes.SNOWFLAKE,
                    this.getX(), this.getY() + this.getBbHeight() * 0.5D, this.getZ(),
                    24, this.getBbWidth() * 0.5D, this.getBbHeight() * 0.5D, this.getBbWidth() * 0.5D, 0.04D);
        }
        this.discard();
    }

    @Override
    protected void addAdditionalSaveData(ValueOutput output) {
        output.putInt("CapturedType", this.getCapturedTypeId());
        output.putFloat("CapturedWidth", this.entityData.get(DATA_WIDTH));
        output.putFloat("CapturedHeight", this.entityData.get(DATA_HEIGHT));
        if (this.serverMesh != null && !this.serverMesh.isEmpty()) {
            output.putIntArray("IceMesh", this.serverMesh.save());
        }
    }

    @Override
    protected void readAdditionalSaveData(ValueInput input) {
        this.entityData.set(DATA_ENTITY_TYPE, input.getIntOr("CapturedType", -1));
        this.entityData.set(DATA_WIDTH, input.getFloatOr("CapturedWidth", 0.6F));
        this.entityData.set(DATA_HEIGHT, input.getFloatOr("CapturedHeight", 1.8F));
        this.refreshDimensions();
        this.serverMesh = IceMesh.load(input.getIntArray("IceMesh").orElseGet(() -> new int[0]),
                this.getBbWidth(), this.getBbHeight());
    }
}
