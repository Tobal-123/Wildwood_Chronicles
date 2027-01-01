package com.tobalstudio.wildwood.world;

import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.tags.BlockTags;
import net.minecraft.util.RandomSource;
import net.minecraft.world.level.WorldGenLevel;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.HorizontalDirectionalBlock;
import net.minecraft.world.level.levelgen.feature.Feature;
import net.minecraft.world.level.levelgen.feature.FeaturePlaceContext;
import net.minecraft.world.level.levelgen.feature.configurations.NoneFeatureConfiguration;
import net.minecraftforge.registries.ForgeRegistries;

/** Scatters moss, shelf fungi and twigs over nearby trunks. Runs after the trees. */
public class TrunkGrowthFeature extends Feature<NoneFeatureConfiguration> {
    private TrunkGrowthFeature() {
        super(NoneFeatureConfiguration.CODEC);
    }

    public static void init() {
        DeadwoodFeature.FEATURES.register("trunk_growth", TrunkGrowthFeature::new);
    }

    @Override
    public boolean place(FeaturePlaceContext<NoneFeatureConfiguration> context) {
        WorldGenLevel level = context.level();
        RandomSource random = context.random();
        boolean placed = false;
        for (int i = 0; i < 160; i++) {
            BlockPos pos = context.origin().offset(random.nextInt(13) - 6, random.nextInt(9), random.nextInt(13) - 6);
            Direction facing = Direction.Plane.HORIZONTAL.getRandomDirection(random);
            if (!level.isEmptyBlock(pos) || !level.getBlockState(pos.relative(facing.getOpposite())).is(BlockTags.LOGS)) {
                continue;
            }
            int roll = random.nextInt(10);
            String name = roll < 6 ? "trunk_moss" : roll < 8 ? "shelf_fungus" : "small_branch";
            Block block = ForgeRegistries.BLOCKS.getValue(new ResourceLocation("wildwood", name));
            level.setBlock(pos, block.defaultBlockState().setValue(HorizontalDirectionalBlock.FACING, facing), 2);
            placed = true;
        }
        return placed;
    }
}
