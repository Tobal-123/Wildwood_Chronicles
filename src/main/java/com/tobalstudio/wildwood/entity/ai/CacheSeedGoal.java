package com.tobalstudio.wildwood.entity.ai;

import com.tobalstudio.wildwood.entity.WildwoodAnimal;
import java.util.EnumSet;
import net.minecraft.core.BlockPos;
import net.minecraft.world.entity.ai.goal.Goal;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.GameRules;

/** Squirrels bury seeds; a forgotten one occasionally sprouts. */
public class CacheSeedGoal extends Goal {
    private final WildwoodAnimal animal;
    private int ticks;

    public CacheSeedGoal(WildwoodAnimal animal) {
        this.animal = animal;
        setFlags(EnumSet.of(Goal.Flag.MOVE, Goal.Flag.LOOK));
    }

    @Override
    public boolean canUse() {
        return animal.onGround() && animal.getRandom().nextInt(reducedTickDelay(600)) == 0;
    }

    @Override
    public boolean canContinueToUse() {
        return ticks > 0 && animal.hurtTime == 0;
    }

    @Override
    public boolean requiresUpdateEveryTick() {
        return true;
    }

    @Override
    public void start() {
        ticks = 60;
        animal.getNavigation().stop();
        animal.setAction(WildwoodAnimal.Action.GRAZE);
    }

    @Override
    public void tick() {
        if (--ticks == 0 && animal.getRandom().nextInt(20) == 0
                && animal.level().getGameRules().getBoolean(GameRules.RULE_MOBGRIEFING)) {
            BlockPos pos = animal.blockPosition();
            BlockState sapling = Blocks.OAK_SAPLING.defaultBlockState();
            if (animal.level().isEmptyBlock(pos) && sapling.canSurvive(animal.level(), pos)) {
                animal.level().setBlockAndUpdate(pos, sapling);
            }
        }
    }

    @Override
    public void stop() {
        animal.setAction(WildwoodAnimal.Action.NONE);
    }
}
