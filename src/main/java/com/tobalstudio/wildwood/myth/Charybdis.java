package com.tobalstudio.wildwood.myth;

import net.minecraft.core.particles.ParticleTypes;
import net.minecraft.tags.DamageTypeTags;
import net.minecraft.world.damagesource.DamageSource;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.EntitySelector;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.ai.attributes.AttributeSupplier;
import net.minecraft.world.entity.ai.attributes.Attributes;
import net.minecraft.world.entity.monster.Monster;
import net.minecraft.world.entity.vehicle.Boat;
import net.minecraft.world.level.Level;
import net.minecraft.world.phys.Vec3;

/**
 * A living whirlpool. It swallows for twelve seconds, when nothing can wound it, then spits the sea back
 * and lies open for five.
 */
public class Charybdis extends SeaMonster {
    private static final double RANGE = 16.0D;
    private static final int SWALLOW = 240;
    private static final int CYCLE = 340;

    public Charybdis(EntityType<? extends Charybdis> type, Level level) {
        super(type, level);
    }

    public static AttributeSupplier.Builder createAttributes() {
        return Monster.createMonsterAttributes().add(Attributes.MAX_HEALTH, 200.0D)
                .add(Attributes.KNOCKBACK_RESISTANCE, 1.0D);
    }

    @Override
    protected double depth() {
        return 1.5D;
    }

    @Override
    public void aiStep() {
        super.aiStep();
        if (!isAlive()) {
            return;
        }
        boolean swallowing = isSpecial();
        boolean spit = false;
        if (!level().isClientSide) {
            boolean next = tickCount % CYCLE < SWALLOW;
            spit = swallowing && !next;
            if (next != swallowing) {
                setSpecial(next);
                playSound(sound(next ? "attack" : "idle"), 3.0F, 1.0F);
            }
            swallowing = next;
        }
        if (level().isClientSide && swallowing) {
            spiral();
        }
        if (!swallowing && !spit) {
            return;
        }
        for (Entity entity : level().getEntities(this, getBoundingBox().inflate(RANGE, 6.0D, RANGE), this::affects)) {
            Vec3 in = new Vec3(getX() - entity.getX(), 0.0D, getZ() - entity.getZ());
            double distance = in.length();
            if (distance > RANGE || distance < 0.01D || !(entity.isInWater() || entity instanceof Boat)) {
                continue;
            }
            Vec3 pull = in.normalize();
            // whoever steers (the client for players and their boats) has to apply the current
            if (entity.isControlledByLocalInstance()) {
                if (spit) {
                    entity.setDeltaMovement(pull.scale(-1.2D).add(0.0D, 0.6D, 0.0D));
                } else {
                    double force = 0.02D + 0.06D * (1.0D - distance / RANGE);
                    Vec3 turn = new Vec3(-pull.z, 0.0D, pull.x);
                    entity.setDeltaMovement(entity.getDeltaMovement().add(pull.scale(force))
                            .add(turn.scale(force * 0.7D))
                            .add(0.0D, distance < 4.0D ? -0.04D : 0.0D, 0.0D));
                }
            }
            if (!level().isClientSide && swallowing && distance < 3.5D && tickCount % 20 == 0) {
                entity.hurt(damageSources().mobAttack(this), entity instanceof Boat ? 12.0F : 4.0F);
            }
        }
    }

    private void spiral() {
        for (int arm = 0; arm < 4; arm++) {
            for (double radius = 2.0D; radius < 12.0D; radius += 1.5D) {
                double angle = tickCount * 0.15D + arm * Math.PI / 2.0D + radius * 0.35D;
                double x = getX() + Math.cos(angle) * radius;
                double z = getZ() + Math.sin(angle) * radius;
                level().addParticle(arm % 2 == 0 ? ParticleTypes.SPLASH : ParticleTypes.BUBBLE,
                        x, getY() + depth(), z, 0.0D, 0.0D, 0.0D);
            }
        }
    }

    private boolean affects(Entity entity) {
        return !(entity instanceof SeaMonster) && EntitySelector.NO_CREATIVE_OR_SPECTATOR.test(entity)
                && (entity instanceof LivingEntity || entity instanceof Boat
                || entity instanceof net.minecraft.world.entity.item.ItemEntity);
    }

    @Override
    public boolean hurt(DamageSource source, float amount) {
        if (isSpecial() && !source.is(DamageTypeTags.BYPASSES_INVULNERABILITY)) {
            return false;
        }
        return super.hurt(source, amount);
    }
}
