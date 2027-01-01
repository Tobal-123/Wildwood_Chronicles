package com.tobalstudio.wildwood.entity.ai;

import com.tobalstudio.wildwood.entity.WildwoodAnimal;
import com.tobalstudio.wildwood.registry.ModSounds;
import net.minecraft.core.BlockPos;
import net.minecraft.tags.BlockTags;
import net.minecraft.world.entity.ai.goal.MoveToBlockGoal;
import net.minecraft.world.level.LevelReader;

/** Woodpeckers fly to a trunk and drum on it. */
public class PeckTrunkGoal extends MoveToBlockGoal {
    private final WildwoodAnimal bird;
    private int pecking;

    public PeckTrunkGoal(WildwoodAnimal bird) {
        super(bird, 1.0D, 10, 6);
        this.bird = bird;
    }

    @Override
    protected boolean isValidTarget(LevelReader level, BlockPos pos) {
        return level.getBlockState(pos).is(BlockTags.LOGS) && level.isEmptyBlock(pos.above());
    }

    @Override
    public void start() {
        super.start();
        pecking = 0;
    }

    @Override
    public boolean canContinueToUse() {
        return pecking < 80 && super.canContinueToUse();
    }

    @Override
    public void tick() {
        super.tick();
        if (isReachedTarget()) {
            bird.setAction(WildwoodAnimal.Action.GRAZE);
            if (pecking++ % 40 == 0) {
                bird.playSound(ModSounds.DRUMMING.get(), 1.0F, 1.0F);
            }
        }
    }

    @Override
    public void stop() {
        bird.setAction(WildwoodAnimal.Action.NONE);
    }
}
