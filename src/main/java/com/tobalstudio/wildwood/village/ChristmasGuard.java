package com.tobalstudio.wildwood.village;

import com.tobalstudio.wildwood.WildwoodMod;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.util.List;
import java.util.Map;
import net.minecraft.core.BlockPos;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.server.MinecraftServer;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.tags.TagKey;
import net.minecraft.world.entity.ai.village.poi.PoiManager;
import net.minecraft.world.entity.ai.village.poi.PoiTypes;
import net.minecraft.world.level.levelgen.structure.Structure;
import net.minecraft.world.level.saveddata.SavedData;
import net.minecraftforge.event.TickEvent;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.fml.ModList;
import net.minecraftforge.fml.common.Mod;

/**
 * Criollo, Greek and Egyptian towns keep their bell but never get the Irish Christmas of Wolfwalkers.
 * Their bells are recorded in that mod's list of already decorated villages, with a hearth that is never
 * loaded, so it neither decorates nor celebrates there. Written against Wolfwalkers 1.19.0.
 */
@Mod.EventBusSubscriber(modid = WildwoodMod.MOD_ID)
public final class ChristmasGuard {
    private static final long NOWHERE = new BlockPos(29_000_000, 0, 29_000_000).asLong();
    private static final TagKey<Structure> CIVILIZATIONS = TagKey.create(Registries.STRUCTURE,
            new ResourceLocation(WildwoodMod.MOD_ID, "civilizations"));
    private static boolean broken;

    private ChristmasGuard() {}

    /** At the start of the tick, so it always runs before Wolfwalkers looks for bells. */
    @SubscribeEvent
    public static void onServerTick(TickEvent.ServerTickEvent event) {
        MinecraftServer server = event.getServer();
        if (event.phase != TickEvent.Phase.START || broken || server.getTickCount() % 20 > 1
                || !ModList.get().isLoaded("wolfwalkers")) {
            return;
        }
        ServerLevel level = server.overworld();
        for (ServerPlayer player : level.players()) {
            List<BlockPos> bells = level.getPoiManager().findAll(poi -> poi.is(PoiTypes.MEETING),
                            pos -> isCivilization(level, pos), player.blockPosition(), 96, PoiManager.Occupancy.ANY)
                    .toList();
            if (!bells.isEmpty()) {
                markAsDecorated(server, bells);
            }
        }
    }

    private static boolean isCivilization(ServerLevel level, BlockPos pos) {
        for (var holder : level.registryAccess().registryOrThrow(Registries.STRUCTURE).getTagOrEmpty(CIVILIZATIONS)) {
            if (level.structureManager().getStructureAt(pos, holder.value()).isValid()) {
                return true;
            }
        }
        return false;
    }

    @SuppressWarnings("unchecked")
    private static void markAsDecorated(MinecraftServer server, List<BlockPos> bells) {
        try {
            Class<?> type = Class.forName("com.example.wolfwalkers.christmas.ChristmasVillages");
            Method get = type.getDeclaredMethod("get", MinecraftServer.class);
            get.setAccessible(true);
            Field field = type.getDeclaredField("villages");
            field.setAccessible(true);
            SavedData data = (SavedData) get.invoke(null, server);
            Map<Long, Long> villages = (Map<Long, Long>) field.get(data);
            for (BlockPos bell : bells) {
                if (villages.putIfAbsent(bell.asLong(), NOWHERE) == null) {
                    data.setDirty();
                }
            }
        } catch (ReflectiveOperationException | ClassCastException e) {
            broken = true; // a different Wolfwalkers version: say so once instead of failing every second
            com.mojang.logging.LogUtils.getLogger()
                    .warn("Wildwood cannot keep Wolfwalkers Christmas out of its towns", e);
        }
    }
}
