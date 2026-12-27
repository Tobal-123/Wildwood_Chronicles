package com.tobalstudio.wildwood.world;

import com.mojang.datafixers.util.Pair;
import java.util.List;
import java.util.function.Consumer;
import net.minecraft.core.Registry;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.ResourceKey;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.level.biome.Biome;
import net.minecraft.world.level.biome.Biomes;
import net.minecraft.world.level.biome.Climate;
import terrablender.api.Region;
import terrablender.api.RegionType;

/** A TerraBlender region: inside it, some vanilla biomes are swapped for ours. */
public class WildwoodRegion extends Region {
    private record Swap(ResourceKey<Biome> vanilla, ResourceKey<Biome> own) {}

    private final List<Swap> swaps;

    private WildwoodRegion(String name, int weight, List<Swap> swaps) {
        super(new ResourceLocation("wildwood", name), RegionType.OVERWORLD, weight);
        this.swaps = swaps;
    }

    private static Swap swap(ResourceKey<Biome> vanilla, String own) {
        return new Swap(vanilla, ResourceKey.create(Registries.BIOME, new ResourceLocation("wildwood", own)));
    }

    public static WildwoodRegion ireland() {
        return new WildwoodRegion("emerald_isles", 3, List.of(
                swap(Biomes.FOREST, "ancient_irish_woodland"),
                swap(Biomes.BIRCH_FOREST, "ancient_irish_woodland"),
                swap(Biomes.DARK_FOREST, "irish_temperate_rainforest"),
                swap(Biomes.SWAMP, "emerald_peatlands"),
                swap(Biomes.PLAINS, "wild_coastal_heath"),
                swap(Biomes.MEADOW, "misty_highlands"),
                swap(Biomes.WINDSWEPT_HILLS, "misty_highlands")));
    }

    public static WildwoodRegion chile() {
        return new WildwoodRegion("southern_wilds", 3, List.of(
                swap(Biomes.FOREST, "valdivian_temperate_rainforest"),
                swap(Biomes.DARK_FOREST, "valdivian_temperate_rainforest"),
                swap(Biomes.TAIGA, "magellanic_forest"),
                swap(Biomes.WINDSWEPT_FOREST, "araucaria_highlands"),
                swap(Biomes.WINDSWEPT_HILLS, "araucaria_highlands"),
                swap(Biomes.PLAINS, "patagonian_steppe"),
                swap(Biomes.SAVANNA, "mediterranean_woodland"),
                swap(Biomes.BIRCH_FOREST, "mediterranean_woodland"),
                swap(Biomes.MEADOW, "andean_altiplano"),
                swap(Biomes.STONY_PEAKS, "andean_altiplano"),
                swap(Biomes.STONY_SHORE, "pacific_rocky_coast"),
                swap(Biomes.BEACH, "pacific_rocky_coast")));
    }

    @Override
    public void addBiomes(Registry<Biome> registry, Consumer<Pair<Climate.ParameterPoint, ResourceKey<Biome>>> mapper) {
        addModifiedVanillaOverworldBiomes(mapper, builder ->
                swaps.forEach(s -> builder.replaceBiome(s.vanilla(), s.own())));
    }
}
