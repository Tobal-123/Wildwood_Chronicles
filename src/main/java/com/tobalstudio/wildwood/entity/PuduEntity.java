package com.tobalstudio.wildwood.entity;

import com.tobalstudio.wildwood.registry.ModEntities;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.entity.AgeableMob;
import net.minecraft.world.entity.EntitySelector;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.Mob;
import net.minecraft.world.entity.ai.goal.AvoidEntityGoal;
import net.minecraft.world.entity.ai.attributes.AttributeSupplier;
import net.minecraft.world.entity.ai.attributes.Attributes;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.Items;
import net.minecraft.world.item.crafting.Ingredient;
import net.minecraft.world.level.Level;

public class PuduEntity extends WildwoodAnimal {
    public PuduEntity(EntityType<? extends PuduEntity> type, Level level) {
        super(type, level);
    }

    public static AttributeSupplier.Builder createAttributes() {
        return Mob.createMobAttributes()
                .add(Attributes.MAX_HEALTH, 8.0D)
                .add(Attributes.MOVEMENT_SPEED, 0.28D);
    }

    @Override
    protected Ingredient food() {
        return Ingredient.of(Items.SWEET_BERRIES, Items.APPLE);
    }

    @Override
    protected double panicSpeed() {
        return 1.6D;
    }

    @Override
    protected void registerSpeciesGoals() {
        // Shy: flees from players; sneaking lets them get within 3 blocks
        goalSelector.addGoal(4, new AvoidEntityGoal<>(this, Player.class, 10.0F, 1.0D, 1.5D,
                player -> EntitySelector.NO_CREATIVE_OR_SPECTATOR.test(player)
                        && (!player.isShiftKeyDown() || distanceToSqr(player) < 9.0D)));
    }

    @Override
    public AgeableMob getBreedOffspring(ServerLevel level, AgeableMob other) {
        PuduEntity child = ModEntities.PUDU.get().create(level);
        if (child != null) {
            child.setMale(random.nextBoolean());
        }
        return child;
    }
}
