package com.tobalstudio.wildwood.world;

import com.mojang.serialization.Codec;
import com.tobalstudio.wildwood.Config;
import com.tobalstudio.wildwood.WildwoodMod;
import net.minecraft.core.BlockPos;
import net.minecraft.core.registries.Registries;
import net.minecraft.util.RandomSource;
import net.minecraft.world.level.levelgen.placement.PlacementContext;
import net.minecraft.world.level.levelgen.placement.PlacementFilter;
import net.minecraft.world.level.levelgen.placement.PlacementModifierType;
import net.minecraftforge.registries.DeferredRegister;
import net.minecraftforge.registries.RegistryObject;

public class DensityFilter extends PlacementFilter {
    public static final DensityFilter INSTANCE = new DensityFilter();
    public static final Codec<DensityFilter> CODEC = Codec.unit(() -> INSTANCE);

    public static final DeferredRegister<PlacementModifierType<?>> TYPES =
            DeferredRegister.create(Registries.PLACEMENT_MODIFIER_TYPE, WildwoodMod.MOD_ID);
    public static final RegistryObject<PlacementModifierType<DensityFilter>> TYPE =
            TYPES.register("density", () -> () -> CODEC);

    @Override
    protected boolean shouldPlace(PlacementContext context, RandomSource random, BlockPos pos) {
        return random.nextDouble() < Config.VEGETATION_DENSITY.get();
    }

    @Override
    public PlacementModifierType<?> type() {
        return TYPE.get();
    }
}
