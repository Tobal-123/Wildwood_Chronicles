package com.tobalstudio.wildwood.entity;

import com.tobalstudio.wildwood.entity.ai.GrazeGoal;
import com.tobalstudio.wildwood.entity.ai.RestGoal;
import com.tobalstudio.wildwood.entity.ai.SeekShelterGoal;
import javax.annotation.Nullable;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.network.syncher.EntityDataAccessor;
import net.minecraft.network.syncher.EntityDataSerializers;
import net.minecraft.network.syncher.SynchedEntityData;
import net.minecraft.util.Mth;
import net.minecraft.world.DifficultyInstance;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.MobSpawnType;
import net.minecraft.world.entity.SpawnGroupData;
import net.minecraft.world.entity.ai.goal.*;
import net.minecraft.world.entity.animal.Animal;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.crafting.Ingredient;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.ServerLevelAccessor;

/** Shared behaviour: food, sex, grazing and resting. */
public abstract class WildwoodAnimal extends Animal {
    public enum Action { NONE, GRAZE, REST }

    private static final EntityDataAccessor<Byte> ACTION =
            SynchedEntityData.defineId(WildwoodAnimal.class, EntityDataSerializers.BYTE);
    private static final EntityDataAccessor<Boolean> MALE =
            SynchedEntityData.defineId(WildwoodAnimal.class, EntityDataSerializers.BOOLEAN);

    private float graze, grazeOld, rest, restOld; // client-side animation blend

    protected WildwoodAnimal(EntityType<? extends WildwoodAnimal> type, Level level) {
        super(type, level);
    }

    protected abstract Ingredient food();

    protected abstract double panicSpeed();

    /** Species-specific goals, such as fleeing from players. */
    protected void registerSpeciesGoals() {}

    protected Goal wanderGoal() {
        return new WaterAvoidingRandomStrollGoal(this, 0.8D);
    }

    @Override
    protected void registerGoals() {
        goalSelector.addGoal(0, new FloatGoal(this));
        goalSelector.addGoal(1, new PanicGoal(this, panicSpeed()));
        goalSelector.addGoal(2, new BreedGoal(this, 1.0D));
        goalSelector.addGoal(3, new TemptGoal(this, 1.1D, food(), false));
        goalSelector.addGoal(5, new SeekShelterGoal(this));
        goalSelector.addGoal(6, new FollowParentGoal(this, 1.1D));
        goalSelector.addGoal(8, new GrazeGoal(this));
        goalSelector.addGoal(9, new RestGoal(this));
        goalSelector.addGoal(10, wanderGoal());
        goalSelector.addGoal(11, new LookAtPlayerGoal(this, Player.class, 8.0F));
        goalSelector.addGoal(12, new RandomLookAroundGoal(this));
        registerSpeciesGoals();
    }

    @Override
    public boolean isFood(ItemStack stack) {
        return food().test(stack);
    }

    @Override
    protected void defineSynchedData() {
        super.defineSynchedData();
        entityData.define(ACTION, (byte) 0);
        entityData.define(MALE, false);
    }

    public Action getAction() {
        return Action.values()[entityData.get(ACTION)];
    }

    public void setAction(Action action) {
        entityData.set(ACTION, (byte) action.ordinal());
    }

    public boolean isMale() {
        return entityData.get(MALE);
    }

    public void setMale(boolean male) {
        entityData.set(MALE, male);
    }

    @Override
    public void tick() {
        super.tick();
        if (level().isClientSide) {
            grazeOld = graze;
            restOld = rest;
            graze = Mth.clamp(graze + (getAction() == Action.GRAZE ? 0.1F : -0.15F), 0.0F, 1.0F);
            rest = Mth.clamp(rest + (getAction() == Action.REST ? 0.05F : -0.1F), 0.0F, 1.0F);
        }
    }

    public float getGrazeAmount(float partial) {
        return Mth.lerp(partial, grazeOld, graze);
    }

    public float getRestAmount(float partial) {
        return Mth.lerp(partial, restOld, rest);
    }

    @Override
    public SpawnGroupData finalizeSpawn(ServerLevelAccessor level, DifficultyInstance difficulty,
            MobSpawnType reason, @Nullable SpawnGroupData data, @Nullable CompoundTag tag) {
        setMale(random.nextBoolean());
        return super.finalizeSpawn(level, difficulty, reason, data, tag);
    }

    @Override
    public void addAdditionalSaveData(CompoundTag tag) {
        super.addAdditionalSaveData(tag);
        tag.putBoolean("Male", isMale());
    }

    @Override
    public void readAdditionalSaveData(CompoundTag tag) {
        super.readAdditionalSaveData(tag);
        setMale(tag.getBoolean("Male"));
    }
}
