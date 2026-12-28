package com.tobalstudio.wildwood.culture;

import net.minecraft.nbt.CompoundTag;
import net.minecraft.network.syncher.EntityDataAccessor;
import net.minecraft.network.syncher.EntityDataSerializers;
import net.minecraft.network.syncher.SynchedEntityData;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.entity.AgeableMob;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.npc.Villager;
import net.minecraft.world.level.Level;

/**
 * A villager in everything it does (trades, jobs, beds, gossip) with the looks of its own people.
 * The region is "culture_region", for example "criollo_north"; the variant picks one of the outfits.
 */
public class CultureVillager extends Villager implements Cultured {
    public static final int VARIANTS = 3;
    private static final EntityDataAccessor<String> REGION =
            SynchedEntityData.defineId(CultureVillager.class, EntityDataSerializers.STRING);
    private static final EntityDataAccessor<Integer> VARIANT =
            SynchedEntityData.defineId(CultureVillager.class, EntityDataSerializers.INT);

    public CultureVillager(EntityType<? extends Villager> type, Level level) {
        super(type, level);
    }

    @Override
    protected void defineSynchedData() {
        super.defineSynchedData();
        this.entityData.define(REGION, "criollo_central");
        this.entityData.define(VARIANT, 0);
    }

    @Override
    public String region() {
        return this.entityData.get(REGION);
    }

    @Override
    public int variant() {
        return this.entityData.get(VARIANT);
    }

    @Override
    public void addAdditionalSaveData(CompoundTag tag) {
        super.addAdditionalSaveData(tag);
        tag.putString("Region", region());
        tag.putInt("Variant", variant());
    }

    @Override
    public void readAdditionalSaveData(CompoundTag tag) {
        super.readAdditionalSaveData(tag);
        String region = tag.getString("Region");
        if (region.indexOf('_') > 0) {
            this.entityData.set(REGION, region);
        }
        // villagers placed by structures carry no variant: derive a stable one from their identity
        int variant = tag.contains("Variant") ? tag.getInt("Variant") : getUUID().hashCode();
        this.entityData.set(VARIANT, Math.floorMod(variant, VARIANTS));
    }

    @Override
    public Villager getBreedOffspring(ServerLevel level, AgeableMob other) {
        CultureVillager child = MythCultures.VILLAGER.get().create(level);
        if (child != null) {
            child.entityData.set(REGION, region());
            child.entityData.set(VARIANT, random.nextInt(VARIANTS));
            getTags().forEach(child::addTag);
        }
        return child;
    }
}
