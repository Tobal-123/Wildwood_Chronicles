package com.tobalstudio.wildwood.world;

import com.tobalstudio.wildwood.Config;
import com.tobalstudio.wildwood.entity.Species;
import com.tobalstudio.wildwood.registry.ModEntities;
import net.minecraft.core.BlockPos;
import net.minecraft.tags.FluidTags;
import net.minecraft.util.RandomSource;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.Mob;
import net.minecraft.world.entity.MobSpawnType;
import net.minecraft.world.entity.SpawnPlacements;
import net.minecraft.world.level.ServerLevelAccessor;
import net.minecraft.world.level.levelgen.Heightmap;
import net.minecraftforge.event.entity.SpawnPlacementRegisterEvent;

public final class SpawnRules {
    public static void register(SpawnPlacementRegisterEvent event) {
        add(event, ModEntities.RED_DEER.get(), false);
        add(event, ModEntities.PUDU.get(), false);
        ModEntities.SPECIES.forEach((species, type) -> add(event, type.get(), species.is("water")));
    }

    private static <T extends Mob> void add(SpawnPlacementRegisterEvent event, EntityType<T> type, boolean needsWater) {
        SpawnPlacements.SpawnPredicate<T> rule = (entity, level, reason, pos, random) ->
                canSpawn(level, reason, pos, random, needsWater);
        event.register(type, SpawnPlacements.Type.ON_GROUND, Heightmap.Types.MOTION_BLOCKING_NO_LEAVES,
                rule, SpawnPlacementRegisterEvent.Operation.REPLACE);
    }

    private static boolean canSpawn(ServerLevelAccessor level, MobSpawnType reason, BlockPos pos,
            RandomSource random, boolean needsWater) {
        if (reason != MobSpawnType.NATURAL && reason != MobSpawnType.CHUNK_GENERATION) {
            return true;
        }
        if (random.nextDouble() >= Config.FAUNA_DENSITY.get()
                || !level.getBlockState(pos.below()).isSolidRender(level, pos.below())) {
            return false;
        }
        return !needsWater || BlockPos.betweenClosedStream(pos.offset(-6, -2, -6), pos.offset(6, 0, 6))
                // during chunk generation, never look outside the chunk being generated
                .filter(near -> reason != MobSpawnType.CHUNK_GENERATION
                        || (near.getX() >> 4 == pos.getX() >> 4 && near.getZ() >> 4 == pos.getZ() >> 4))
                .anyMatch(near -> level.getFluidState(near).is(FluidTags.WATER));
    }

    private SpawnRules() {}
}
