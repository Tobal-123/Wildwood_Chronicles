package com.tobalstudio.wildwood.myth;

import java.util.EnumSet;
import net.minecraft.world.damagesource.DamageSource;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.ai.attributes.AttributeSupplier;
import net.minecraft.world.entity.ai.attributes.Attributes;
import net.minecraft.world.entity.ai.goal.Goal;
import net.minecraft.world.entity.ai.goal.target.NearestAttackableTargetGoal;
import net.minecraft.world.entity.monster.Monster;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.level.Level;
import net.minecraft.world.phys.Vec3;

/** Treasure guardian: leaves people alone until they come close or touch a chest, then takes off and dives. */
public class Griffin extends MythBeast {
    public Griffin(EntityType<? extends Griffin> type, Level level) {
        super(type, level);
    }

    public static AttributeSupplier.Builder createAttributes() {
        return Monster.createMonsterAttributes().add(Attributes.MAX_HEALTH, 60.0D)
                .add(Attributes.ATTACK_DAMAGE, 8.0D).add(Attributes.MOVEMENT_SPEED, 0.26D)
                .add(Attributes.FOLLOW_RANGE, 32.0D);
    }

    @Override
    protected void registerGoals() {
        super.registerGoals();
        this.goalSelector.addGoal(2, new DiveGoal());
        this.targetSelector.addGoal(2, new NearestAttackableTargetGoal<>(this, Player.class, 10, true, false,
                player -> player.distanceToSqr(this) < 64.0D));
    }

    @Override
    public boolean causeFallDamage(float distance, float multiplier, DamageSource source) {
        return false;
    }

    @Override
    public boolean removeWhenFarAway(double distance) {
        return false;
    }

    @Override
    public void aiStep() {
        super.aiStep();
        Vec3 motion = getDeltaMovement(); // wings slow every fall
        if (!onGround() && motion.y < -0.1D && !isSpecial()) {
            setDeltaMovement(motion.x, -0.1D, motion.z);
        }
    }

    private class DiveGoal extends Goal {
        private int time;
        private int cooldown;

        DiveGoal() {
            setFlags(EnumSet.of(Goal.Flag.MOVE, Goal.Flag.LOOK, Goal.Flag.JUMP));
        }

        @Override
        public boolean canUse() {
            LivingEntity target = getTarget();
            if (cooldown > 0) {
                cooldown--;
                return false;
            }
            return target != null && distanceToSqr(target) > 16.0D && getSensing().hasLineOfSight(target);
        }

        @Override
        public void start() {
            time = 0;
            getNavigation().stop();
            setNoGravity(true);
            setSpecial(true);
            playSound(sound("attack"), 2.0F, 1.0F);
        }

        @Override
        public boolean canContinueToUse() {
            return time < 80 && getTarget() != null && getTarget().isAlive();
        }

        @Override
        public boolean requiresUpdateEveryTick() {
            return true;
        }

        @Override
        public void tick() {
            LivingEntity target = getTarget();
            if (target == null) {
                return;
            }
            boolean climbing = ++time <= 30;
            Vec3 goal = target.position().add(0.0D, climbing ? 7.0D : 0.5D, 0.0D);
            Vec3 way = goal.subtract(position());
            if (way.lengthSqr() > 0.01D) {
                setDeltaMovement(way.normalize().scale(climbing ? 0.35D : 0.75D));
            }
            getLookControl().setLookAt(target, 30.0F, 30.0F);
            float yaw = (float) (Math.atan2(way.z, way.x) * 180.0D / Math.PI) - 90.0F;
            setYRot(yaw);
            yBodyRot = yaw;
            if (!climbing && getBoundingBox().inflate(0.5D).intersects(target.getBoundingBox())) {
                doHurtTarget(target);
                time = 80;
            }
        }

        @Override
        public void stop() {
            setNoGravity(false);
            setSpecial(false);
            cooldown = 100;
        }
    }
}
