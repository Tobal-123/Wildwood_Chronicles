package com.tobalstudio.wildwood.myth;

import java.util.List;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.EntitySelector;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.ai.attributes.AttributeSupplier;
import net.minecraft.world.entity.ai.attributes.Attributes;
import net.minecraft.world.entity.animal.WaterAnimal;
import net.minecraft.world.entity.decoration.ArmorStand;
import net.minecraft.world.entity.monster.Monster;
import net.minecraft.world.entity.vehicle.Boat;
import net.minecraft.world.level.Level;

/** Six serpent heads that snatch whatever sails or swims too close to the rocks. */
public class Scylla extends SeaMonster {
    private static final double REACH = 9.0D;
    private int strikeTime;

    public Scylla(EntityType<? extends Scylla> type, Level level) {
        super(type, level);
    }

    public static AttributeSupplier.Builder createAttributes() {
        return Monster.createMonsterAttributes().add(Attributes.MAX_HEALTH, 160.0D)
                .add(Attributes.ATTACK_DAMAGE, 8.0D).add(Attributes.KNOCKBACK_RESISTANCE, 1.0D)
                .add(Attributes.ARMOR, 8.0D);
    }

    @Override
    protected double depth() {
        return 2.0D;
    }

    @Override
    public void aiStep() {
        super.aiStep();
        if (level().isClientSide || !isAlive()) {
            return;
        }
        if (strikeTime > 0 && --strikeTime == 0) {
            setSpecial(false);
        }
        if (tickCount % 30 != 0) {
            return;
        }
        List<Entity> prey = level().getEntities(this, getBoundingBox().inflate(REACH, 4.0D, REACH), this::isPrey);
        int heads = 0;
        for (Entity entity : prey) {
            if (entity instanceof Boat boat) {
                boat.hurt(damageSources().mobAttack(this), 12.0F);
            } else {
                entity.hurt(damageSources().mobAttack(this), (float) getAttributeValue(Attributes.ATTACK_DAMAGE));
            }
            if (++heads >= 3) {
                break;
            }
        }
        if (heads > 0) {
            strikeTime = 15;
            setSpecial(true);
            playSound(sound("attack"), 2.0F, 1.0F);
        }
    }

    private boolean isPrey(Entity entity) {
        if (entity instanceof Boat) {
            return true;
        }
        return entity instanceof LivingEntity && entity.isAlive() && EntitySelector.NO_CREATIVE_OR_SPECTATOR.test(entity)
                && !(entity instanceof SeaMonster) && !(entity instanceof WaterAnimal)
                && !(entity instanceof ArmorStand);
    }
}
