package com.tobalstudio.wildwood.myth;

import java.util.EnumSet;
import net.minecraft.core.particles.ParticleTypes;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.damagesource.DamageSource;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.effect.MobEffects;
import net.minecraft.world.entity.Entity;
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

/** Three attacks for three natures: lion fire, goat horns and a snake that guards its back. */
public class Chimera extends MythBeast {
    public Chimera(EntityType<? extends Chimera> type, Level level) {
        super(type, level);
    }

    public static AttributeSupplier.Builder createAttributes() {
        return Monster.createMonsterAttributes().add(Attributes.MAX_HEALTH, 70.0D)
                .add(Attributes.ATTACK_DAMAGE, 7.0D).add(Attributes.ATTACK_KNOCKBACK, 1.6D)
                .add(Attributes.MOVEMENT_SPEED, 0.28D).add(Attributes.ARMOR, 4.0D)
                .add(Attributes.FOLLOW_RANGE, 24.0D);
    }

    @Override
    public boolean fireImmune() {
        return true;
    }

    @Override
    protected void registerGoals() {
        super.registerGoals();
        this.goalSelector.addGoal(2, new BreathGoal());
        this.targetSelector.addGoal(2, new NearestAttackableTargetGoal<>(this, Player.class, true));
    }

    /** The snake bites whoever strikes from behind. */
    @Override
    public boolean hurt(DamageSource source, float amount) {
        boolean hurt = super.hurt(source, amount);
        Entity attacker = source.getDirectEntity();
        if (hurt && attacker instanceof LivingEntity living && distanceToSqr(living) < 16.0D) {
            Vec3 facing = Vec3.directionFromRotation(0.0F, yBodyRot);
            if (living.position().subtract(position()).normalize().dot(facing) < -0.3D) {
                living.addEffect(new MobEffectInstance(MobEffects.POISON, 100), this);
            }
        }
        return hurt;
    }

    private class BreathGoal extends Goal {
        private int time;
        private int cooldown;

        BreathGoal() {
            setFlags(EnumSet.of(Goal.Flag.MOVE, Goal.Flag.LOOK));
        }

        @Override
        public boolean canUse() {
            LivingEntity target = getTarget();
            if (cooldown > 0) {
                cooldown--;
                return false;
            }
            return target != null && distanceToSqr(target) > 9.0D && distanceToSqr(target) < 64.0D
                    && getSensing().hasLineOfSight(target);
        }

        @Override
        public void start() {
            time = 0;
            getNavigation().stop();
            setSpecial(true);
            playSound(sound("attack"), 1.5F, 1.0F);
        }

        @Override
        public boolean canContinueToUse() {
            return time < 40 && getTarget() != null && getTarget().isAlive();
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
            getLookControl().setLookAt(target, 15.0F, 15.0F);
            if (++time <= 10) { // wind-up: time to step aside
                return;
            }
            Vec3 look = getViewVector(1.0F);
            Vec3 mouth = getEyePosition().add(look.scale(1.4D));
            ServerLevel level = (ServerLevel) level();
            for (int i = 0; i < 12; i++) {
                Vec3 v = look.add(random.nextGaussian() * 0.15D, random.nextGaussian() * 0.1D,
                        random.nextGaussian() * 0.15D);
                level.sendParticles(ParticleTypes.FLAME, mouth.x, mouth.y, mouth.z, 0, v.x, v.y, v.z, 0.45D);
            }
            if (time % 10 == 0) {
                for (LivingEntity other : level.getEntitiesOfClass(LivingEntity.class,
                        getBoundingBox().inflate(8.0D), e -> e != Chimera.this && hasLineOfSight(e))) {
                    Vec3 to = other.getEyePosition().subtract(getEyePosition());
                    if (to.length() < 8.0D && to.normalize().dot(look) > 0.85D
                            && other.hurt(damageSources().mobAttack(Chimera.this), 4.0F)) {
                        other.setSecondsOnFire(4);
                    }
                }
            }
        }

        @Override
        public void stop() {
            setSpecial(false);
            cooldown = 140;
        }
    }
}
