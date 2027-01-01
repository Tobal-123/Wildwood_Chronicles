package com.tobalstudio.wildwood.world;

import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.tags.BlockTags;
import net.minecraft.util.RandomSource;
import net.minecraft.world.level.WorldGenLevel;
import net.minecraft.world.level.block.LeavesBlock;
import net.minecraft.world.level.block.RotatedPillarBlock;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.levelgen.feature.Feature;
import net.minecraft.world.level.levelgen.feature.FeaturePlaceContext;
import net.minecraft.world.level.levelgen.feature.configurations.NoneFeatureConfiguration;
import net.minecraftforge.registries.ForgeRegistries;

/** Araucaria araucana: a tall bare trunk with an umbrella-shaped crown of tiered branches. */
public class AraucariaFeature extends Feature<NoneFeatureConfiguration> {
    AraucariaFeature() {
        super(NoneFeatureConfiguration.CODEC);
    }

    public static void init() {
        DeadwoodFeature.FEATURES.register("araucaria_tree", AraucariaFeature::new);
    }

    private static BlockState own(String name) {
        return ForgeRegistries.BLOCKS.getValue(new ResourceLocation("wildwood", name)).defaultBlockState();
    }

    private static boolean replaceable(WorldGenLevel level, BlockPos pos) {
        BlockState state = level.getBlockState(pos);
        return state.canBeReplaced() || state.is(BlockTags.LEAVES);
    }

    @Override
    public boolean place(FeaturePlaceContext<NoneFeatureConfiguration> context) {
        WorldGenLevel level = context.level();
        RandomSource random = context.random();
        BlockPos origin = context.origin();
        int height = 13 + random.nextInt(7);
        if (!level.getBlockState(origin.below()).is(BlockTags.DIRT)
                || origin.getY() + height + 2 >= level.getMaxBuildHeight()) {
            return false;
        }
        for (int y = 0; y <= height; y++) {
            if (!replaceable(level, origin.above(y))) {
                return false;
            }
        }
        BlockState log = own("araucaria_log");
        BlockState leaves = own("araucaria_leaves").setValue(LeavesBlock.PERSISTENT, true);
        for (int y = 0; y < height; y++) {
            level.setBlock(origin.above(y), log, 2);
        }
        // three tiers of branches, wider towards the bottom of the crown
        int[][] tiers = {{height - 5, 4}, {height - 3, 3}, {height - 1, 2}};
        for (int[] tier : tiers) {
            BlockPos center = origin.above(tier[0]);
            for (Direction side : Direction.Plane.HORIZONTAL) {
                for (int i = 1; i <= tier[1]; i++) {
                    BlockPos pos = center.relative(side, i).above(i == tier[1] ? 1 : 0);
                    if (i < tier[1] && replaceable(level, pos)) {
                        level.setBlock(pos, log.setValue(RotatedPillarBlock.AXIS, side.getAxis()), 2);
                    }
                    leaf(level, pos.above(), leaves);
                    leaf(level, pos.relative(side.getClockWise()), leaves);
                    leaf(level, pos.relative(side.getCounterClockWise()), leaves);
                    if (i == tier[1]) {
                        leaf(level, pos, leaves);
                    }
                }
            }
        }
        for (int x = -1; x <= 1; x++) {
            for (int z = -1; z <= 1; z++) {
                leaf(level, origin.offset(x, height, z), leaves);
            }
        }
        leaf(level, origin.above(height + 1), leaves);
        return true;
    }

    private static void leaf(WorldGenLevel level, BlockPos pos, BlockState leaves) {
        if (level.isEmptyBlock(pos)) {
            level.setBlock(pos, leaves, 2);
        }
    }
}
