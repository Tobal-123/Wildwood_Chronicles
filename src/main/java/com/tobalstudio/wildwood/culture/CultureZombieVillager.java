package com.tobalstudio.wildwood.culture;

import net.minecraft.nbt.CompoundTag;
import net.minecraft.network.syncher.EntityDataAccessor;
import net.minecraft.network.syncher.EntityDataSerializers;
import net.minecraft.network.syncher.SynchedEntityData;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.monster.ZombieVillager;
import net.minecraft.world.level.Level;

/** A zombified cultural villager: same clothes, and curable like any zombie villager. */
public class CultureZombieVillager extends ZombieVillager implements Cultured {
    private static final EntityDataAccessor<String> REGION =
            SynchedEntityData.defineId(CultureZombieVillager.class, EntityDataSerializers.STRING);
    private static final EntityDataAccessor<Integer> VARIANT =
            SynchedEntityData.defineId(CultureZombieVillager.class, EntityDataSerializers.INT);

    public CultureZombieVillager(EntityType<? extends ZombieVillager> type, Level level) {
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
        this.entityData.set(VARIANT, Math.floorMod(tag.getInt("Variant"), CultureVillager.VARIANTS));
    }
}
