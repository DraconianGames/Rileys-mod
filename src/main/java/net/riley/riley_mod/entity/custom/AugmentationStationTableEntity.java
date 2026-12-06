package net.riley.riley_mod.entity.custom;

import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.util.Mth;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.entity.AnimationState;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.Pose;
import net.minecraft.world.entity.ai.attributes.AttributeSupplier;
import net.minecraft.world.entity.ai.attributes.Attributes;
import net.minecraft.world.entity.Mob;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.level.Level;
import net.minecraft.world.phys.Vec3;

public class AugmentationStationTableEntity extends BaseVehicleEntity {


    private static final double PIXELS_TO_BLOCKS = 1.0D / 16.0D;
    private static final double STANDING_PLAYER_EYE_HEIGHT = 1.62D;
    private static final int ARM_TRANSITION_ANIMATION_TICKS = 55;
    private static final int SCAN_ANIMATION_TICKS = 40;
    private static final int STAB_ANIMATION_TICKS = 40;
    private static final int MIN_RANDOM_SCAN_DELAY_TICKS = 160;
    private static final int SCAN_INTERVAL_TICKS = 20 * 60 * 2;

    private static final Vec3 CAMERA_LOCAL_OFFSET = new Vec3(
            0.0D,
            21.0D * PIXELS_TO_BLOCKS,
            -14.0D * PIXELS_TO_BLOCKS
    );
    //Head position for camera

    public AugmentationStationTableEntity(EntityType<? extends AugmentationStationTableEntity> entityType, Level level) {
        super(entityType, level);
    }

    private BlockPos anchorPos;
    private Direction facing;
    private boolean wasOccupied = false;
    private int currentAnimationEndTick = 0;
    private int nextScanTick = 0;
    private StationAnimation currentStationAnimation = StationAnimation.NONE;

    private enum StationAnimation {
        NONE,
        UNFOLDING,
        SCANNING,
        STABBING,
        FOLDING
    }

    public final AnimationState foldedIdleAnimationState = new AnimationState();
    public final AnimationState unfoldArmAnimationState = new AnimationState();
    public final AnimationState occupiedIdleAnimationState = new AnimationState();
    public final AnimationState scanAnimationState = new AnimationState();
    public final AnimationState stabAnimationState = new AnimationState();
    public final AnimationState foldArmAnimationState = new AnimationState();

    public static AttributeSupplier.Builder createAttributes() {
        return Mob.createMobAttributes()
                .add(Attributes.MAX_HEALTH, 20.0D)
                .add(Attributes.MOVEMENT_SPEED, 0.0D)
                .add(Attributes.KNOCKBACK_RESISTANCE, 1.0D);
    }

    @Override
    protected void defineSynchedData() {
        super.defineSynchedData();
    }

    @Override
    protected InteractionResult mobInteract(Player player, InteractionHand hand) {
        if (this.level().isClientSide) {
            return InteractionResult.SUCCESS;
        }

        if (!this.isVehicle() && !player.isPassenger()) {
            boolean mounted = player.startRiding(this, true);
            return mounted ? InteractionResult.CONSUME : InteractionResult.PASS;
        }

        return InteractionResult.PASS;
    }

    @Override
    protected void positionRider(Entity passenger, MoveFunction moveFunction) {
        Vec3 riderPositionOffset = new Vec3(
                CAMERA_LOCAL_OFFSET.x,
                CAMERA_LOCAL_OFFSET.y - passenger.getEyeHeight(),
                CAMERA_LOCAL_OFFSET.z
        );

        Vec3 rotatedOffset = riderPositionOffset.yRot(-this.getYRot() * Mth.DEG_TO_RAD);

        moveFunction.accept(
                passenger,
                this.getX() + rotatedOffset.x,
                this.getY() + rotatedOffset.y,
                this.getZ() + rotatedOffset.z
        );

        passenger.setPose(Pose.STANDING);
        passenger.setInvisible(true);
        passenger.noPhysics = true;
        passenger.setInvulnerable(true);

        if (passenger instanceof LivingEntity livingPassenger) {
            livingPassenger.fallDistance = 0.0F;
        }
    }

    @Override
    protected void removePassenger(Entity passenger) {
        super.removePassenger(passenger);

        passenger.setPose(Pose.STANDING);
        passenger.setInvisible(false);
        passenger.noPhysics = false;
        passenger.setInvulnerable(false);
    }



    @Override
    protected boolean canPassengerRide(Player player) {
        return true;
    }

    @Override
    protected int getMaxPassengers() {
        return 1;
    }

    @Override
    protected Vec3 getSeatOffset(int passengerIndex) {
        return CAMERA_LOCAL_OFFSET;
    }

    @Override
    protected float getPassengerYawChange() {
        return 0.0F;
    }

    @Override
    public boolean canBeControlledByRider() {
        return false;
    }

    @Override
    public LivingEntity getControllingPassenger() {
        return null;
    }

    @Override
    public boolean shouldRiderSit() {
        return false;
    }

    @Override
    public boolean isPickable() {
        return true;
    }

    @Override
    protected boolean canAddPassenger(Entity passenger) {
        return this.getPassengers().isEmpty() && passenger instanceof Player;
    }

    private static Vec3 rotateOffsetByYaw(Vec3 offset, float yawDegrees) {
        float yawRadians = yawDegrees * Mth.DEG_TO_RAD;
        double sin = Mth.sin(yawRadians);
        double cos = Mth.cos(yawRadians);

        double x = offset.x * cos - offset.z * sin;
        double z = offset.z * cos + offset.x * sin;

        return new Vec3(x, offset.y, z);
    }

    @Override
    public void tick() {
        super.tick();

        this.setNoGravity(true);
        this.setDeltaMovement(0.0D, 0.0D, 0.0D);

        // Snap back to fixed spot.
        if (this.anchorPos != null) {
            this.setPos(
                    this.anchorPos.getX() + 0.5D,
                    this.anchorPos.getY(),
                    this.anchorPos.getZ() + 0.5D
            );
        }

        // Keep orientation fixed.
        this.setYRot(yawFromFacing(this.facing));

        for (Entity passenger : this.getPassengers()) {
            passenger.setPose(Pose.STANDING);
            passenger.setInvisible(true);
            passenger.noPhysics = true;
            passenger.setInvulnerable(true);

            if (passenger instanceof LivingEntity livingEntity) {
                livingEntity.fallDistance = 0.0F;
            }
        }

        if (this.level().isClientSide) {
            this.updateAnimationStates();
        }
    }

    private static float yawFromFacing(Direction facing) {
        if (facing == null) {
            return 0.0F;
        }

        return switch (facing) {
            case NORTH -> 180.0F;
            case SOUTH -> 0.0F;
            case WEST -> 90.0F;
            case EAST -> -90.0F;
            default -> 0.0F;
        };
    }

    @Override
    protected void updateAnimationStates() {
        boolean occupied = this.isVehicle();
        boolean occupationChanged = occupied != this.wasOccupied;

        if (occupationChanged) {
            this.wasOccupied = occupied;

            if (occupied) {
                this.startUnfoldAnimation();
            } else {
                this.startFoldAnimation();
            }

            return;
        }

        if (this.currentStationAnimation != StationAnimation.NONE) {
            if (this.tickCount >= this.currentAnimationEndTick) {
                this.handleTimedAnimationFinished();
            }

            return;
        }

        if (occupied) {
            if (this.nextScanTick > 0 && this.tickCount >= this.nextScanTick) {
                this.startScanAnimation();
                return;
            }

            this.startOccupiedIdleAnimation();
        } else {
            this.startFoldedIdleAnimation();
        }
    }

    private void handleTimedAnimationFinished() {
        StationAnimation finishedAnimation = this.currentStationAnimation;
        this.currentStationAnimation = StationAnimation.NONE;

        if (finishedAnimation == StationAnimation.UNFOLDING) {
            if (this.isVehicle()) {
                this.startScanAnimation();
            } else {
                this.startFoldAnimation();
            }

            return;
        }

        if (finishedAnimation == StationAnimation.SCANNING) {
            if (this.isVehicle()) {
                this.scheduleNextScan();
                this.startOccupiedIdleAnimation();
            } else {
                this.startFoldAnimation();
            }

            return;
        }

        if (finishedAnimation == StationAnimation.STABBING) {
            if (this.isVehicle()) {
                this.scheduleNextScan();
                this.startOccupiedIdleAnimation();
            } else {
                this.startFoldAnimation();
            }

            return;
        }

        if (finishedAnimation == StationAnimation.FOLDING) {
            if (this.isVehicle()) {
                this.startUnfoldAnimation();
            } else {
                this.startFoldedIdleAnimation();
            }

            return;
        }

        if (this.isVehicle()) {
            this.startOccupiedIdleAnimation();
        } else {
            this.startFoldedIdleAnimation();
        }
    }

    private void startUnfoldAnimation() {
        this.currentStationAnimation = StationAnimation.UNFOLDING;
        this.currentAnimationEndTick = this.tickCount + ARM_TRANSITION_ANIMATION_TICKS;
        this.nextScanTick = 0;
        this.stopAllAnimationsExcept(this.unfoldArmAnimationState);
        this.unfoldArmAnimationState.start(this.tickCount);
    }

    private void startFoldAnimation() {
        this.currentStationAnimation = StationAnimation.FOLDING;
        this.currentAnimationEndTick = this.tickCount + ARM_TRANSITION_ANIMATION_TICKS;
        this.nextScanTick = 0;
        this.stopAllAnimationsExcept(this.foldArmAnimationState);
        this.foldArmAnimationState.start(this.tickCount);
    }

    private void startScanAnimation() {
        if (!this.isVehicle()) {
            return;
        }

        this.currentStationAnimation = StationAnimation.SCANNING;
        this.currentAnimationEndTick = this.tickCount + SCAN_ANIMATION_TICKS;
        this.nextScanTick = 0;
        this.stopAllAnimationsExcept(this.scanAnimationState);
        this.scanAnimationState.start(this.tickCount);
    }

    private void startOccupiedIdleAnimation() {
        this.stopAllAnimationsExcept(this.occupiedIdleAnimationState);
        this.occupiedIdleAnimationState.startIfStopped(this.tickCount);
    }

    private void startFoldedIdleAnimation() {
        this.currentStationAnimation = StationAnimation.NONE;
        this.currentAnimationEndTick = 0;
        this.nextScanTick = 0;

        this.foldArmAnimationState.stop();
        this.unfoldArmAnimationState.stop();
        this.occupiedIdleAnimationState.stop();
        this.scanAnimationState.stop();
        this.stabAnimationState.stop();

        this.foldedIdleAnimationState.stop();
        this.foldedIdleAnimationState.start(this.tickCount);
    }

    public boolean canPlayStabAnimation() {
        return this.isVehicle()
                && this.currentStationAnimation != StationAnimation.UNFOLDING
                && this.currentStationAnimation != StationAnimation.SCANNING
                && this.currentStationAnimation != StationAnimation.FOLDING;
    }

    public boolean playStabAnimation() {
        if (!this.canPlayStabAnimation()) {
            return false;
        }

        this.currentStationAnimation = StationAnimation.STABBING;
        this.currentAnimationEndTick = this.tickCount + STAB_ANIMATION_TICKS;
        this.nextScanTick = 0;
        this.stopAllAnimationsExcept(this.stabAnimationState);
        this.stabAnimationState.start(this.tickCount);
        return true;
    }

    private void scheduleNextScan() {
        this.nextScanTick = this.tickCount + SCAN_INTERVAL_TICKS;
    }

    private void stopAllAnimationsExcept(AnimationState animationState) {
        if (this.foldedIdleAnimationState != animationState) {
            this.foldedIdleAnimationState.stop();
        }
    }
    @Override
    public void travel(Vec3 travelVector) {
        this.setDeltaMovement(Vec3.ZERO);
    }

    @Override
    public void readAdditionalSaveData(CompoundTag pCompound) {
        super.readAdditionalSaveData(pCompound);
    }

    @Override
    public void addAdditionalSaveData(CompoundTag pCompound) {
        super.addAdditionalSaveData(pCompound);
    }
}