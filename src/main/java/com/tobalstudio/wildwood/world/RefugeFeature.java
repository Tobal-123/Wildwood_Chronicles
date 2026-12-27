package com.tobalstudio.wildwood.world;

import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.tags.BlockTags;
import net.minecraft.util.RandomSource;
import net.minecraft.world.level.WorldGenLevel;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.levelgen.feature.Feature;
import net.minecraft.world.level.levelgen.feature.FeaturePlaceContext;
import net.minecraft.world.level.levelgen.feature.configurations.NoneFeatureConfiguration;
import net.minecraftforge.registries.ForgeRegistries;

/** Burrows, rock shelters, tree cavities and webs. */
public class RefugeFeature extends Feature<NoneFeatureConfiguration> {
    private enum Kind { BURROW, ROCK_SHELTER, CAVITY, WEB }

    private final Kind kind;

    private RefugeFeature(Kind kind) {
        super(NoneFeatureConfiguration.CODEC);
        this.kind = kind;
    }

    public static void init() {
        for (Kind kind : Kind.values()) {
            DeadwoodFeature.FEATURES.register(kind.name().toLowerCase(java.util.Locale.ROOT),
                    () -> new RefugeFeature(kind));
        }
    }

    private static BlockState own(String name) {
        Block block = ForgeRegistries.BLOCKS.getValue(new ResourceLocation("wildwood", name));
        return block.defaultBlockState();
    }

    @Override
    public boolean place(FeaturePlaceContext<NoneFeatureConfiguration> context) {
        WorldGenLevel level = context.level();
        RandomSource random = context.random();
        BlockPos origin = context.origin(); // first free block above the ground
        BlockPos ground = origin.below();
        switch (kind) {
            case BURROW -> {
                if (!level.isEmptyBlock(origin) || !level.getBlockState(ground).is(BlockTags.DIRT)) {
                    return false;
                }
                level.setBlock(ground, own("burrow"), 2);
                for (Direction side : Direction.Plane.HORIZONTAL) {
                    if (random.nextBoolean() && level.isEmptyBlock(origin.relative(side))
                            && level.getBlockState(ground.relative(side)).is(BlockTags.DIRT)) {
                        level.setBlock(ground.relative(side), Blocks.COARSE_DIRT.defaultBlockState(), 2);
                    }
                }
                return true;
            }
            case ROCK_SHELTER -> {
                if (!level.isEmptyBlock(origin) || !level.getBlockState(ground).isSolidRender(level, ground)) {
                    return false;
                }
                level.setBlock(ground, own("rock_crevice"), 2);
                Direction back = Direction.Plane.HORIZONTAL.getRandomDirection(random);
                Direction wing = back.getClockWise();
                // a wall of boulders with an overhang above the crevice
                for (BlockPos base : new BlockPos[] {origin.relative(back), origin.relative(back).relative(wing),
                        origin.relative(back).relative(wing.getOpposite()), origin.relative(wing)}) {
                    for (int y = 0; y < 2; y++) {
                        if (level.isEmptyBlock(base.above(y))) {
                            level.setBlock(base.above(y), (random.nextInt(3) == 0
                                    ? Blocks.MOSSY_COBBLESTONE : Blocks.STONE).defaultBlockState(), 2);
                        }
                    }
                }
                level.setBlock(origin.above(), Blocks.COBBLESTONE_SLAB.defaultBlockState(), 2);
                return true;
            }
            case CAVITY -> {
                BlockPos trunk = find(level, random, origin, 1);
                if (trunk == null) {
                    return false;
                }
                level.setBlock(trunk, own("hollow_log"), 2);
                return true;
            }
            default -> {
                boolean placed = false;
                for (int i = 0; i < 40; i++) {
                    BlockPos pos = origin.offset(random.nextInt(9) - 4, random.nextInt(5), random.nextInt(9) - 4);
                    BlockState web = own("spider_web");
                    if (level.isEmptyBlock(pos) && web.canSurvive(level, pos)) {
                        level.setBlock(pos, web, 2);
                        placed = true;
                        if (random.nextBoolean()) {
                            break;
                        }
                    }
                }
                return placed;
            }
        }
    }

    /** A trunk block with open air beside it, a little above the ground. */
    private static BlockPos find(WorldGenLevel level, RandomSource random, BlockPos origin, int height) {
        for (int i = 0; i < 60; i++) {
            BlockPos pos = origin.offset(random.nextInt(11) - 5, height + random.nextInt(2), random.nextInt(11) - 5);
            if (level.getBlockState(pos).is(BlockTags.LOGS) && level.getBlockState(pos.below()).is(BlockTags.LOGS)
                    && Direction.Plane.HORIZONTAL.stream().anyMatch(s -> level.isEmptyBlock(pos.relative(s)))) {
                return pos;
            }
        }
        return null;
    }
}
