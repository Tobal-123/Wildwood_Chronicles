package com.tobalstudio.wildwood.myth;

import net.minecraft.network.syncher.EntityDataAccessor;
import net.minecraft.network.syncher.EntityDataSerializers;
import net.minecraft.network.syncher.SynchedEntityData;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.sounds.SoundEvent;
import net.minecraft.util.RandomSource;
import net.minecraft.world.Difficulty;
import net.minecraft.world.damagesource.DamageSource;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.Mob;
import net.minecraft.world.entity.MobSpawnType;
import net.minecraft.world.entity.ai.goal.FloatGoal;
import net.minecraft.world.entity.ai.goal.LookAtPlayerGoal;
import net.minecraft.world.entity.ai.goal.MeleeAttackGoal;
import net.minecraft.world.entity.ai.goal.WaterAvoidingRandomStrollGoal;
import net.minecraft.world.entity.ai.goal.target.HurtByTargetGoal;
import net.minecraft.world.entity.monster.Monster;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.ServerLevelAccessor;
import net.minecraft.core.BlockPos;
import net.minecraftforge.registries.ForgeRegistries;

/** Shared behaviour of the four-legged mythical beasts. "Special" drives their attack animation. */
public abstract class MythBeast extends Monster {
    private static final EntityDataAccessor<Boolean> SPECIAL =
            SynchedEntityData.defineId(MythBeast.class, EntityDataSerializers.BOOLEAN);

    protected MythBeast(EntityType<? extends MythBeast> type, Level level) {
        super(type, level);
        this.xpReward = 25;
        this.setMaxUpStep(1.0F);
    }

    /** Daylight is allowed, but they are rare, lonely and only under open sky. */
    public static boolean canSpawn(EntityType<? extends MythBeast> type, ServerLevelAccessor level,
                                   MobSpawnType reason, BlockPos pos, RandomSource random) {
        if (level.getDifficulty() == Difficulty.PEACEFUL || !Mob.checkMobSpawnRules(type, level, reason, pos, random)) {
            return false;
        }
        return reason != MobSpawnType.NATURAL || (random.nextInt(12) == 0 && level.canSeeSky(pos)
                && level.getEntitiesOfClass(MythBeast.class,
                        new net.minecraft.world.phys.AABB(pos).inflate(64.0D)).isEmpty());
    }

    @Override
    protected void defineSynchedData() {
        super.defineSynchedData();
        this.entityData.define(SPECIAL, false);
    }

    public boolean isSpecial() {
        return this.entityData.get(SPECIAL);
    }

    protected void setSpecial(boolean value) {
        this.entityData.set(SPECIAL, value);
    }

    @Override
    protected void registerGoals() {
        this.goalSelector.addGoal(0, new FloatGoal(this));
        this.goalSelector.addGoal(3, new MeleeAttackGoal(this, 1.15D, true));
        this.goalSelector.addGoal(6, new WaterAvoidingRandomStrollGoal(this, 0.7D));
        this.goalSelector.addGoal(7, new LookAtPlayerGoal(this, Player.class, 12.0F));
        this.targetSelector.addGoal(1, new HurtByTargetGoal(this));
    }

    protected SoundEvent sound(String kind) {
        String name = ForgeRegistries.ENTITY_TYPES.getKey(this.getType()).getPath();
        return ForgeRegistries.SOUND_EVENTS.getValue(
                new ResourceLocation("wildwood", "entity." + name + "." + kind));
    }

    @Override
    protected SoundEvent getAmbientSound() {
        return sound("idle");
    }

    @Override
    protected SoundEvent getHurtSound(DamageSource source) {
        return sound("hurt");
    }

    @Override
    protected SoundEvent getDeathSound() {
        return sound("death");
    }
}
