package com.tobalstudio.wildwood.village;

import com.tobalstudio.wildwood.WildwoodMod;
import java.util.List;
import net.minecraft.core.BlockPos;
import net.minecraft.core.registries.Registries;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.tags.TagKey;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.ai.memory.MemoryModuleType;
import net.minecraft.world.entity.ai.memory.WalkTarget;
import net.minecraft.world.entity.ai.util.DefaultRandomPos;
import net.minecraft.world.entity.npc.Villager;
import net.minecraft.world.level.levelgen.structure.Structure;
import net.minecraft.world.level.levelgen.structure.StructureStart;
import net.minecraft.world.phys.Vec3;
import net.minecraftforge.event.TickEvent;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.fml.ModList;
import net.minecraftforge.fml.common.Mod;
import net.minecraftforge.registries.ForgeRegistries;

/**
 * Criollo villages: their names, and how their people read a wolfwalker (only when that mod is installed).
 * They never learn what it is; they see spirits, witches or strange animals.
 */
@Mod.EventBusSubscriber(modid = WildwoodMod.MOD_ID)
public final class CriolloEvents {
    public static final String TAG = "wildwood_criollo";
    private static final String OTHER_MOD = "wolfwalkers";
    private static final int LINES = 4;
    private static final TagKey<Structure> VILLAGES =
            TagKey.create(Registries.STRUCTURE, new ResourceLocation(WildwoodMod.MOD_ID, "criollo"));

    private CriolloEvents() {}

    @SubscribeEvent
    public static void onPlayerTick(TickEvent.PlayerTickEvent event) {
        if (event.phase != TickEvent.Phase.END || !(event.player instanceof ServerPlayer player)
                || player.tickCount % 40 != 0 || player.isSpectator()) {
            return;
        }
        ServerLevel level = player.serverLevel();
        announceVillage(level, player);
        List<Villager> villagers = level.getEntitiesOfClass(Villager.class,
                player.getBoundingBox().inflate(24.0D, 10.0D, 24.0D), v -> v.isAlive());
        // children born in a criollo village belong to it too
        for (Villager villager : villagers) {
            if (villager.isBaby() && !villager.getTags().contains(TAG)
                    && villageAt(level, villager.blockPosition()) != null) {
                villager.addTag(TAG);
            }
        }
        if (!ModList.get().isLoaded(OTHER_MOD)) {
            return;
        }
        List<LivingEntity> strangers = level.getEntitiesOfClass(LivingEntity.class,
                player.getBoundingBox().inflate(24.0D, 10.0D, 24.0D), CriolloEvents::looksUncanny);
        boolean spoke = false;
        for (Villager villager : villagers) {
            if (!villager.getTags().contains(TAG) || villager.isSleeping() || villager.isTrading()) {
                continue;
            }
            for (LivingEntity stranger : strangers) {
                if (villager.distanceToSqr(stranger) <= 144.0D && villager.hasLineOfSight(stranger)) {
                    spoke |= react(player, villager, stranger, !spoke);
                    break;
                }
            }
        }
    }

    /** Only what can be seen: a wolf or a spirit. A wolfwalker in human shape is just a traveller. */
    private static boolean looksUncanny(LivingEntity entity) {
        if (entity.getActiveEffects().stream().anyMatch(effect -> {
            ResourceLocation id = ForgeRegistries.MOB_EFFECTS.getKey(effect.getEffect());
            return id != null && id.getNamespace().equals(OTHER_MOD) && id.getPath().equals("wolf_form");
        })) {
            return true;
        }
        ResourceLocation id = ForgeRegistries.ENTITY_TYPES.getKey(entity.getType());
        if (id == null || !id.getNamespace().equals(OTHER_MOD)) {
            return false;
        }
        if (id.getPath().equals("spirit_wolf") || id.getPath().equals("wild_wolf")) {
            return true;
        }
        if (!id.getPath().equals("wolfwalker")) {
            return false;
        }
        try { // reflection keeps wolfwalkers an optional dependency
            return (Boolean) entity.getClass().getMethod("isWolfForm").invoke(entity);
        } catch (ReflectiveOperationException e) {
            return false;
        }
    }

    private static boolean react(ServerPlayer player, Villager villager, LivingEntity stranger, boolean maySpeak) {
        int temper = Math.floorMod(villager.getUUID().hashCode(), 3); // 0 fearful, 1 curious, 2 gossip
        if (temper == 0) {
            Vec3 away = DefaultRandomPos.getPosAway(villager, 10, 4, stranger.position());
            if (away != null) {
                villager.getBrain().setMemory(MemoryModuleType.WALK_TARGET, new WalkTarget(away, 0.65F, 1));
            }
        } else {
            villager.getLookControl().setLookAt(stranger, 30.0F, 30.0F);
        }
        CompoundTag data = villager.getPersistentData();
        long now = villager.level().getGameTime();
        if (!maySpeak || now - data.getLong("WildwoodSpoke") < 1200L) {
            return false;
        }
        data.putLong("WildwoodSpoke", now);
        String mood = temper == 0 ? "fear" : temper == 1 ? "curious" : "rumor";
        player.sendSystemMessage(Component.translatable("criollo.wildwood." + mood + "."
                + villager.getRandom().nextInt(LINES)));
        return true;
    }

    private static StructureStart villageAt(ServerLevel level, BlockPos pos) {
        for (var holder : level.registryAccess().registryOrThrow(Registries.STRUCTURE).getTagOrEmpty(VILLAGES)) {
            StructureStart start = level.structureManager().getStructureAt(pos, holder.value());
            if (start.isValid()) {
                return start;
            }
        }
        return null;
    }

    private static void announceVillage(ServerLevel level, ServerPlayer player) {
        StructureStart start = villageAt(level, player.blockPosition());
        CompoundTag data = player.getPersistentData();
        long key = start == null ? Long.MIN_VALUE : start.getChunkPos().toLong();
        if (start != null && data.getLong("WildwoodVillage") != key) {
            player.displayClientMessage(Component.literal(
                    VillageNames.nameFor(level, key, level.getRandom())), true);
        }
        data.putLong("WildwoodVillage", key);
    }
}
