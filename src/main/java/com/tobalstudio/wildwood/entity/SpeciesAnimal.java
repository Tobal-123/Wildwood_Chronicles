package com.tobalstudio.wildwood.entity;

import com.tobalstudio.wildwood.entity.ai.CacheSeedGoal;
import com.tobalstudio.wildwood.entity.ai.HerdGoal;
import com.tobalstudio.wildwood.entity.ai.PeckTrunkGoal;
import com.tobalstudio.wildwood.entity.ai.RefugeGoal;
import com.tobalstudio.wildwood.registry.ModSounds;
import net.minecraft.world.entity.LivingEntity;
import javax.annotation.Nullable;
import net.minecraft.core.BlockPos;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.sounds.SoundEvent;
import net.minecraft.tags.TagKey;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.damagesource.DamageSource;
import net.minecraft.world.entity.AgeableMob;
import net.minecraft.world.entity.EntitySelector;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.ai.control.FlyingMoveControl;
import net.minecraft.world.entity.ai.goal.*;
import net.minecraft.world.entity.ai.goal.target.NearestAttackableTargetGoal;
import net.minecraft.world.entity.ai.navigation.FlyingPathNavigation;
import net.minecraft.world.entity.ai.navigation.PathNavigation;
import net.minecraft.world.entity.animal.Animal;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.crafting.Ingredient;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.pathfinder.BlockPathTypes;

public class SpeciesAnimal extends WildwoodAnimal {
    private static final TagKey<EntityType<?>> PREY =
            TagKey.create(Registries.ENTITY_TYPE, new ResourceLocation("wildwood", "prey"));

    public SpeciesAnimal(EntityType<? extends SpeciesAnimal> type, Level level) {
        super(type, level);
        if (species().is("fly")) {
            moveControl = new FlyingMoveControl(this, 10, false);
        }
        if (species().is("water")) {
            setPathfindingMalus(BlockPathTypes.WATER, 0.0F);
        }
    }

    public Species species() {
        return Species.of(getType());
    }

    @Override
    protected Ingredient food() {
        return Ingredient.of(species().food);
    }

    @Override
    protected double panicSpeed() {
        return species().is("fly") ? 1.25D : 1.6D;
    }

    @Override
    protected Goal wanderGoal() {
        return species().is("fly") ? new WaterAvoidingRandomFlyingGoal(this, 1.0D) : super.wanderGoal();
    }

    @Override
    protected PathNavigation createNavigation(Level level) {
        if (species().is("fly")) {
            FlyingPathNavigation navigation = new FlyingPathNavigation(this, level);
            navigation.setCanFloat(true);
            return navigation;
        }
        return super.createNavigation(level);
    }

    @Override
    protected void registerSpeciesGoals() {
        Species species = species();
        if (species.is("shy")) {
            goalSelector.addGoal(4, new AvoidEntityGoal<>(this, Player.class, 8.0F, 1.0D, 1.4D,
                    player -> EntitySelector.NO_CREATIVE_OR_SPECTATOR.test(player) && !player.isShiftKeyDown()));
        }
        if (species == Species.WOODPECKER || species == Species.MAGELLANIC_WOODPECKER) {
            goalSelector.addGoal(7, new PeckTrunkGoal(this));
        }
        if (species == Species.RED_SQUIRREL) {
            goalSelector.addGoal(7, new CacheSeedGoal(this));
        }
        if (!species.is("hunt")) {
            // small prey keep away from hunting species
            goalSelector.addGoal(3, new AvoidEntityGoal<>(this, SpeciesAnimal.class, 7.0F, 1.2D, 1.5D,
                    other -> getType().is(PREY) && ((SpeciesAnimal) other).species().is("hunt")));
        }
        if (species.is("burrow")) {
            goalSelector.addGoal(4, new RefugeGoal(this, "burrow"));
        }
        if (species.is("rock")) {
            goalSelector.addGoal(4, new RefugeGoal(this, "rock_crevice"));
        }
        if (species.is("hollow")) {
            goalSelector.addGoal(4, new RefugeGoal(this, "hollow_log"));
        }
        if (species.is("herd")) {
            goalSelector.addGoal(7, new HerdGoal(this));
        }
        if (species.is("hunt")) {
            goalSelector.addGoal(4, new MeleeAttackGoal(this, 1.3D, true));
            targetSelector.addGoal(1, new NearestAttackableTargetGoal<>(this, Animal.class, 400, true, false,
                    prey -> prey.getType().is(PREY) && prey.getType() != getType()));
        }
    }

    @Override
    public boolean hurt(DamageSource source, float amount) {
        // a curled hedgehog is protected by its spines
        if (species() == Species.HEDGEHOG && getAction() == Action.REST) {
            amount *= 0.25F;
        }
        boolean damaged = super.hurt(source, amount);
        if (damaged && !level().isClientSide && species().is("herd")
                && source.getEntity() instanceof LivingEntity attacker) {
            for (SpeciesAnimal other : level().getEntitiesOfClass(SpeciesAnimal.class,
                    getBoundingBox().inflate(16.0D, 6.0D, 16.0D), o -> o != this && o.getType() == getType())) {
                other.setLastHurtByMob(attacker);
            }
        }
        return damaged;
    }

    @Override
    public boolean onClimbable() {
        return species().is("climb") ? horizontalCollision : super.onClimbable();
    }

    @Override
    public boolean causeFallDamage(float distance, float multiplier, DamageSource source) {
        if (species().is("fly") || species().is("climb")) {
            return false;
        }
        return super.causeFallDamage(distance, multiplier, source);
    }

    @Override
    protected void checkFallDamage(double y, boolean onGround, BlockState state, BlockPos pos) {
        if (!species().is("fly")) {
            super.checkFallDamage(y, onGround, state, pos);
        }
    }

    @Override
    public void aiStep() {
        super.aiStep();
        if (!level().isClientSide) {
            // hedgehogs curl up when someone gets close
            if (species() == Species.HEDGEHOG && tickCount % 10 == 0) {
                boolean threatened = level().getNearestPlayer(getX(), getY(), getZ(), 3.0D,
                        EntitySelector.NO_CREATIVE_OR_SPECTATOR) != null;
                if (threatened) {
                    getNavigation().stop();
                    setAction(Action.REST);
                } else if (getAction() == Action.REST && !level().isDay()) {
                    setAction(Action.NONE);
                }
            }
            if (species().id().endsWith("frog") && onGround() && !getNavigation().isDone()
                    && random.nextInt(12) == 0) {
                getJumpControl().jump();
            }
        }
        // birds glide down instead of dropping
        if (species().is("fly") && !onGround() && getDeltaMovement().y < 0.0D) {
            setDeltaMovement(getDeltaMovement().multiply(1.0D, 0.6D, 1.0D));
        }
    }

    @Override
    public boolean canBreatheUnderwater() {
        return species().is("water");
    }

    @Nullable
    @Override
    protected SoundEvent getAmbientSound() {
        if (species().is("night") && level().isDay()) {
            return null;
        }
        if (species() == Species.CHUCAO) {
            return ModSounds.CHUCAO.get();
        }
        if (species().id().endsWith("frog")) {
            return ModSounds.FROGS.get();
        }
        if (species() == Species.ROBIN || species() == Species.WREN || species() == Species.BLACKBIRD) {
            return ModSounds.SONGBIRD.get();
        }
        return species().sound;
    }

    @Override
    public int getAmbientSoundInterval() {
        boolean rainyFrog = species().id().endsWith("frog") && level().isRaining();
        return rainyFrog ? 100 : species().is("fly") ? 240 : 400;
    }

    @Override
    public float getVoicePitch() {
        return species().is("fly") && species() != Species.CONDOR ? 1.3F : 1.0F;
    }

    @Override
    public AgeableMob getBreedOffspring(ServerLevel level, AgeableMob other) {
        SpeciesAnimal child = (SpeciesAnimal) getType().create(level);
        if (child != null) {
            child.setMale(random.nextBoolean());
        }
        return child;
    }
}
