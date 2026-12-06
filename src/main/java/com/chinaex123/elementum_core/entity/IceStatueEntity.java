package com.chinaex123.elementum_core.entity;

import net.minecraft.core.particles.ParticleTypes;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.network.syncher.EntityDataAccessor;
import net.minecraft.network.syncher.EntityDataSerializers;
import net.minecraft.network.syncher.SynchedEntityData;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.sounds.SoundSource;
import net.minecraft.world.damagesource.DamageSource;
import net.minecraft.world.entity.*;
import net.minecraft.world.entity.projectile.Projectile;
import net.minecraft.world.level.Level;
import net.minecraft.world.phys.Vec3;
import org.jetbrains.annotations.Nullable;

public class IceStatueEntity extends Entity {

    private static final EntityDataAccessor<Integer> DATA_ENTITY_TYPE = SynchedEntityData.defineId(IceStatueEntity.class, EntityDataSerializers.INT);
    private static final EntityDataAccessor<Float> DATA_WIDTH = SynchedEntityData.defineId(IceStatueEntity.class, EntityDataSerializers.FLOAT);
    private static final EntityDataAccessor<Float> DATA_HEIGHT = SynchedEntityData.defineId(IceStatueEntity.class, EntityDataSerializers.FLOAT);

    private static final double PUSH_SPEED = 0.06D;

    @Nullable
    private Entity clientModel;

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
        this.moveTo(source.getX(), source.getY(), source.getZ(), source.getYRot(), source.getXRot());
        this.refreshDimensions();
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
    public boolean canBeCollidedWith() {
        return false;
    }

    @Override
    public void push(Entity other) {
        if (!this.level().isClientSide && this.canContact(other) && this.exceedsShatterSpeed(other)) {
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
    public boolean hurt(DamageSource source, float amount) {
        if (this.level().isClientSide) {
            return true;
        }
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

    @Nullable
    public Entity getOrCreateClientModel() {
        if (!this.level().isClientSide) {
            return null;
        }
        if (this.clientModel == null) {
            EntityType<?> type = this.getCapturedType();
            if (type == null) {
                return null;
            }
            this.clientModel = type.create(this.level());
            if (this.clientModel != null) {
                this.clientModel.setPos(this.getX(), this.getY(), this.getZ());
                this.clientModel.setYRot(this.getYRot());
                this.clientModel.setXRot(this.getXRot());
                this.clientModel.setYHeadRot(this.getYHeadRot());
                this.clientModel.setOldPosAndRot();
            }
        }
        return this.clientModel;
    }

    @Override
    protected void addAdditionalSaveData(CompoundTag tag) {
        tag.putInt("CapturedType", this.getCapturedTypeId());
        tag.putFloat("CapturedWidth", this.entityData.get(DATA_WIDTH));
        tag.putFloat("CapturedHeight", this.entityData.get(DATA_HEIGHT));
    }

    @Override
    protected void readAdditionalSaveData(CompoundTag tag) {
        this.entityData.set(DATA_ENTITY_TYPE, tag.getInt("CapturedType"));
        this.entityData.set(DATA_WIDTH, tag.getFloat("CapturedWidth"));
        this.entityData.set(DATA_HEIGHT, tag.getFloat("CapturedHeight"));
        this.refreshDimensions();
    }
}
