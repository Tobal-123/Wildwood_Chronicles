package com.tobalstudio.wildwood.entity;

import com.tobalstudio.wildwood.entity.ai.HerdGoal;
import com.tobalstudio.wildwood.entity.ai.RutGoal;
import com.tobalstudio.wildwood.registry.ModEntities;
import net.minecraft.world.damagesource.DamageSource;
import net.minecraft.world.entity.EntitySelector;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.ai.goal.AvoidEntityGoal;
import net.minecraft.world.entity.player.Player;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.entity.AgeableMob;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.Mob;
import net.minecraft.world.entity.ai.attributes.AttributeSupplier;
import net.minecraft.world.entity.ai.attributes.Attributes;
import net.minecraft.world.item.Items;
import net.minecraft.world.item.crafting.Ingredient;
import net.minecraft.world.level.Level;

public class RedDeerEntity extends WildwoodAnimal {
    public RedDeerEntity(EntityType<? extends RedDeerEntity> type, Level level) {
        super(type, level);
    }

    public static AttributeSupplier.Builder createAttributes() {
        return Mob.createMobAttributes()
                .add(Attributes.MAX_HEALTH, 20.0D)
                .add(Attributes.MOVEMENT_SPEED, 0.25D);
    }

    @Override
    protected Ingredient food() {
        return Ingredient.of(Items.WHEAT, Items.APPLE);
    }

    @Override
    protected double panicSpeed() {
        return 1.8D;
    }

    @Override
    protected void registerSpeciesGoals() {
        // Flees from players who run nearby; walking up calmly is fine
        goalSelector.addGoal(4, new AvoidEntityGoal<>(this, Player.class, 12.0F, 1.2D, 1.7D,
                player -> player.isSprinting() && EntitySelector.NO_CREATIVE_OR_SPECTATOR.test(player)));
        goalSelector.addGoal(7, new HerdGoal(this));
        goalSelector.addGoal(6, new RutGoal(this));
    }

    @Override
    public boolean hurt(DamageSource source, float amount) {
        boolean damaged = super.hurt(source, amount);
        if (damaged && !level().isClientSide && source.getEntity() instanceof LivingEntity attacker) {
            // Alarm: nearby deer panic too
            for (RedDeerEntity other : level().getEntitiesOfClass(RedDeerEntity.class,
                    getBoundingBox().inflate(16.0D, 6.0D, 16.0D))) {
                if (other != this) {
                    other.setLastHurtByMob(attacker);
                }
            }
        }
        return damaged;
    }

    @Override
    public AgeableMob getBreedOffspring(ServerLevel level, AgeableMob other) {
        RedDeerEntity child = ModEntities.RED_DEER.get().create(level);
        if (child != null) {
            child.setMale(random.nextBoolean());
        }
        return child;
    }
}
