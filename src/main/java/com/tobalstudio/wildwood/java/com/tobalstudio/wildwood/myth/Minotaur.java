package com.tobalstudio.wildwood.myth;

import java.util.EnumSet;
import net.minecraft.network.syncher.EntityDataAccessor;
import net.minecraft.network.syncher.EntityDataSerializers;
import net.minecraft.network.syncher.SynchedEntityData;
import net.minecraft.sounds.SoundEvent;
import net.minecraft.world.damagesource.DamageSource;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.ai.attributes.AttributeSupplier;
import net.minecraft.world.entity.ai.attributes.Attributes;
import net.minecraft.world.entity.ai.goal.FloatGoal;
import net.minecraft.world.entity.ai.goal.Goal;
import net.minecraft.world.entity.ai.goal.LookAtPlayerGoal;
import net.minecraft.world.entity.ai.goal.MeleeAttackGoal;
import net.minecraft.world.entity.ai.goal.WaterAvoidingRandomStrollGoal;
import net.minecraft.world.entity.ai.goal.target.HurtByTargetGoal;
import net.minecraft.world.entity.ai.goal.target.NearestAttackableTargetGoal;
import net.minecraft.world.entity.monster.Monster;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.level.Level;

/** Territorial guardian of the labyrinth: stays near home and charges with its horns. */
public class Minotaur extends Monster {
    private static final EntityDataAccessor<Boolean> CHARGING =
            SynchedEntityData.defineId(Minotaur.class, EntityDataSerializers.BOOLEAN);

    public Minotaur(EntityType<? extends Minotaur> type, Level level) {
        super(type, level);
        this.xpReward = 30;
        this.setMaxUpStep(1.0F);
    }

    public static AttributeSupplier.Builder createAttributes() {
        return Monster.createMonsterAttributes()
                .add(Attributes.MAX_HEALTH, 80.0D)
                .add(Attributes.ATTACK_DAMAGE, 9.0D)
                .add(Attributes.ATTACK_KNOCKBACK, 1.5D)
                .add(Attributes.KNOCKBACK_RESISTANCE, 0.8D)
                .add(Attributes.MOVEMENT_SPEED, 0.27D)
                .add(Attributes.ARMOR, 6.0D)
                .add(Attributes.FOLLOW_RANGE, 24.0D);
    }

    @Override
    protected void defineSynchedData() {
        super.defineSynchedData();
        this.entityData.define(CHARGING, false);
    }

    public boolean isCharging() {
        return this.entityData.get(CHARGING);
    }

    @Override
    protected void registerGoals() {
        this.goalSelector.addGoal(0, new FloatGoal(this));
        this.goalSelector.addGoal(1, new ChargeGoal());
        this.goalSelector.addGoal(2, new MeleeAttackGoal(this, 1.1D, true));
        this.goalSelector.addGoal(6, new WaterAvoidingRandomStrollGoal(this, 0.7D));
        this.goalSelector.addGoal(7, new LookAtPlayerGoal(this, Player.class, 10.0F));
        this.targetSelector.addGoal(1, new HurtByTargetGoal(this));
        this.targetSelector.addGoal(2, new NearestAttackableTargetGoal<>(this, Player.class, true));
    }

    @Override
    public boolean removeWhenFarAway(double distance) {
        return false;
    }

    @Override
    protected SoundEvent getAmbientSound() {
        return MythContent.IDLE.get();
    }

    @Override
    protected SoundEvent getHurtSound(DamageSource source) {
        return MythContent.HURT.get();
    }

    @Override
    protected SoundEvent getDeathSound() {
        return MythContent.DEATH.get();
    }

    /** Bellows and paws the ground for a second, then runs in a straight line that can be dodged. */
    private class ChargeGoal extends Goal {
        private int time;
        private int cooldown;
        private double dirX;
        private double dirZ;

        ChargeGoal() {
            this.setFlags(EnumSet.of(Goal.Flag.MOVE, Goal.Flag.LOOK));
        }

        @Override
        public boolean canUse() {
            LivingEntity target = getTarget();
            if (cooldown > 0) {
                cooldown--;
                return false;
            }
            return target != null && onGround() && distanceToSqr(target) > 16.0D
                    && distanceToSqr(target) < 196.0D && getSensing().hasLineOfSight(target);
        }

        @Override
        public void start() {
            time = 0;
            getNavigation().stop();
            entityData.set(CHARGING, true);
            playSound(MythContent.CHARGE.get(), 1.5F, 1.0F);
        }

        @Override
        public boolean canContinueToUse() {
            return time < 45 && !horizontalCollision && getTarget() != null && getTarget().isAlive();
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
            if (++time <= 20) {
                getLookControl().setLookAt(target, 30.0F, 30.0F);
                double x = target.getX() - getX();
                double z = target.getZ() - getZ();
                double length = Math.max(0.001D, Math.sqrt(x * x + z * z));
                dirX = x / length;
                dirZ = z / length;
                float yaw = (float) (Math.atan2(dirZ, dirX) * 180.0D / Math.PI) - 90.0F;
                setYRot(yaw);
                yBodyRot = yaw;
            } else {
                setDeltaMovement(dirX * 0.6D, getDeltaMovement().y, dirZ * 0.6D);
                if (getBoundingBox().inflate(0.3D).intersects(target.getBoundingBox()) && doHurtTarget(target)) {
                    target.knockback(1.5D, -dirX, -dirZ);
                    time = 45;
                }
            }
        }

        @Override
        public void stop() {
            entityData.set(CHARGING, false);
            cooldown = 100;
        }
    }
}
