package com.tobalstudio.wildwood.myth;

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
import net.minecraft.world.entity.projectile.AbstractArrow;
import net.minecraft.world.entity.projectile.Arrow;
import net.minecraft.world.level.Level;

/** Hunts from a distance with volleys of poisoned tail spines and stings up close. */
public class Manticore extends MythBeast {
    public Manticore(EntityType<? extends Manticore> type, Level level) {
        super(type, level);
    }

    public static AttributeSupplier.Builder createAttributes() {
        return Monster.createMonsterAttributes().add(Attributes.MAX_HEALTH, 55.0D)
                .add(Attributes.ATTACK_DAMAGE, 6.0D).add(Attributes.MOVEMENT_SPEED, 0.31D)
                .add(Attributes.FOLLOW_RANGE, 28.0D);
    }

    @Override
    protected void registerGoals() {
        super.registerGoals();
        this.goalSelector.addGoal(2, new SpineGoal());
        this.targetSelector.addGoal(2, new NearestAttackableTargetGoal<>(this, Player.class, true));
    }

    @Override
    public boolean doHurtTarget(Entity target) {
        boolean hit = super.doHurtTarget(target);
        if (hit && target instanceof LivingEntity living) {
            living.addEffect(new MobEffectInstance(MobEffects.POISON, 80), this);
        }
        return hit;
    }

    private class SpineGoal extends Goal {
        private int time;
        private int cooldown;

        @Override
        public boolean canUse() {
            LivingEntity target = getTarget();
            if (cooldown > 0) {
                cooldown--;
                return false;
            }
            return target != null && distanceToSqr(target) > 36.0D && getSensing().hasLineOfSight(target);
        }

        @Override
        public void start() {
            time = 0;
            getNavigation().stop();
            setSpecial(true);
            playSound(sound("attack"), 1.2F, 1.0F);
        }

        @Override
        public boolean canContinueToUse() {
            return time < 35 && getTarget() != null && getTarget().isAlive();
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
            getLookControl().setLookAt(target, 30.0F, 30.0F);
            if (++time >= 15 && time % 8 == 0) {
                Arrow spine = new Arrow(level(), Manticore.this);
                spine.addEffect(new MobEffectInstance(MobEffects.POISON, 60));
                spine.pickup = AbstractArrow.Pickup.DISALLOWED;
                double x = target.getX() - getX();
                double z = target.getZ() - getZ();
                double y = target.getY(0.33D) - spine.getY();
                spine.shoot(x, y + Math.sqrt(x * x + z * z) * 0.2D, z, 1.5F, 6.0F);
                level().addFreshEntity(spine);
            }
        }

        @Override
        public void stop() {
            setSpecial(false);
            cooldown = 120;
        }
    }
}
