package com.tobalstudio.wildwood.culture;

import net.minecraft.core.BlockPos;
import net.minecraft.world.level.BlockGetter;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.phys.shapes.CollisionContext;
import net.minecraft.world.phys.shapes.VoxelShape;

/** A block thinner than a full cube: columns, amphorae and baskets. */
public class DecorBlock extends Block {
    private final VoxelShape shape;

    public DecorBlock(Properties properties, double inset, double height) {
        super(properties);
        this.shape = Block.box(inset, 0.0D, inset, 16.0D - inset, height, 16.0D - inset);
    }

    @Override
    public VoxelShape getShape(BlockState state, BlockGetter level, BlockPos pos, CollisionContext context) {
        return shape;
    }
}
