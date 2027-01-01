package com.tobalstudio.wildwood.myth;

import net.minecraft.core.BlockPos;
import net.minecraft.tags.FluidTags;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.level.Level;
import net.minecraft.world.phys.Vec3;

/** A monster moored to its stretch of sea: it floats just under the surface and never wanders. */
public abstract class SeaMonster extends MythBeast {
    protected SeaMonster(EntityType<? extends SeaMonster> type, Level level) {
        super(type, level);
        this.xpReward = 80;
        this.setNoGravity(true);
    }

    /** How far below the surface the feet of the model stay. */
    protected abstract double depth();

    @Override
    protected void registerGoals() {
        // no walking or chasing: each monster acts from where it is
    }

    @Override
    public void travel(Vec3 input) {
        setDeltaMovement(Vec3.ZERO);
    }

    @Override
    public void aiStep() {
        super.aiStep();
        if (level().isClientSide) {
            return;
        }
        BlockPos.MutableBlockPos pos = blockPosition().mutable();
        if (!level().getFluidState(pos).is(FluidTags.WATER)) {
            pos.move(0, -1, 0);
            if (!level().getFluidState(pos).is(FluidTags.WATER)) {
                return;
            }
        }
        for (int i = 0; i < 64 && level().getFluidState(pos.above()).is(FluidTags.WATER); i++) {
            pos.move(0, 1, 0);
        }
        double target = pos.getY() + 1.0D - depth();
        double step = Math.max(-0.2D, Math.min(0.2D, target - getY()));
        if (Math.abs(step) > 0.02D) {
            setPos(getX(), getY() + step, getZ());
        }
    }

    @Override
    public boolean canBreatheUnderwater() {
        return true;
    }

    @Override
    public boolean isPushedByFluid() {
        return false;
    }

    @Override
    public boolean isPushable() {
        return false;
    }

    @Override
    protected void doPush(Entity entity) {
    }

    @Override
    public boolean isInWall() {
        return false;
    }

    @Override
    public boolean removeWhenFarAway(double distance) {
        return false;
    }
}
