package com.tobalstudio.wildwood.world;

import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.tags.BlockTags;
import net.minecraft.util.RandomSource;
import net.minecraft.world.level.WorldGenLevel;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.RotatedPillarBlock;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.levelgen.feature.Feature;
import net.minecraft.world.level.levelgen.feature.FeaturePlaceContext;
import net.minecraft.world.level.levelgen.feature.configurations.NoneFeatureConfiguration;
import net.minecraftforge.registries.DeferredRegister;
import net.minecraftforge.registries.ForgeRegistries;
import net.minecraftforge.registries.RegistryObject;

/** Fallen logs, stumps with exposed roots and dead trunks with a hollow branch gap. */
public class DeadwoodFeature extends Feature<NoneFeatureConfiguration> {
    public static final DeferredRegister<Feature<?>> FEATURES =
            DeferredRegister.create(ForgeRegistries.FEATURES, "wildwood");
    public static final RegistryObject<DeadwoodFeature> DEADWOOD = FEATURES.register("deadwood", DeadwoodFeature::new);

    private DeadwoodFeature() {
        super(NoneFeatureConfiguration.CODEC);
    }

    private static boolean free(WorldGenLevel level, BlockPos pos) {
        return level.isEmptyBlock(pos) && level.getBlockState(pos.below()).isSolidRender(level, pos.below());
    }

    @Override
    public boolean place(FeaturePlaceContext<NoneFeatureConfiguration> context) {
        WorldGenLevel level = context.level();
        RandomSource random = context.random();
        BlockPos origin = context.origin();
        if (!free(level, origin) || !level.getBlockState(origin.below()).is(BlockTags.DIRT)) {
            return false;
        }
        BlockState log = (random.nextBoolean() ? Blocks.OAK_LOG : Blocks.SPRUCE_LOG).defaultBlockState();
        Direction direction = Direction.Plane.HORIZONTAL.getRandomDirection(random);
        int kind = random.nextInt(3);
        if (kind == 0) { // fallen log, mossy in places
            BlockState lying = log.setValue(RotatedPillarBlock.AXIS, direction.getAxis());
            for (int i = 0; i < 3 + random.nextInt(4); i++) {
                BlockPos pos = origin.relative(direction, i);
                if (!free(level, pos)) {
                    break;
                }
                level.setBlock(pos, lying, 2);
                if (random.nextInt(3) == 0 && level.isEmptyBlock(pos.above())) {
                    level.setBlock(pos.above(), (random.nextInt(4) == 0 ? Blocks.BROWN_MUSHROOM : Blocks.MOSS_CARPET)
                            .defaultBlockState(), 2);
                }
            }
        } else { // stump or dead trunk
            int height = kind == 1 ? 1 : 3 + random.nextInt(3);
            for (int i = 0; i < height && level.isEmptyBlock(origin.above(i)); i++) {
                level.setBlock(origin.above(i), log, 2);
            }
            for (Direction side : Direction.Plane.HORIZONTAL) {
                BlockPos root = origin.relative(side);
                if (random.nextBoolean() && free(level, root)) {
                    level.setBlock(root, Blocks.MANGROVE_ROOTS.defaultBlockState(), 2);
                }
            }
        }
        return true;
    }
}
