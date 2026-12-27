package com.tobalstudio.wildwood.entity.ai;

import com.tobalstudio.wildwood.entity.WildwoodAnimal;
import java.util.EnumSet;
import net.minecraft.tags.BlockTags;
import net.minecraft.world.entity.ai.goal.Goal;

public class GrazeGoal extends Goal {
    private final WildwoodAnimal animal;
    private int ticks;

    public GrazeGoal(WildwoodAnimal animal) {
        this.animal = animal;
        setFlags(EnumSet.of(Goal.Flag.MOVE, Goal.Flag.LOOK));
    }

    private boolean calm() {
        return animal.onGround() && !animal.isInWater() && animal.hurtTime == 0;
    }

    @Override
    public boolean canUse() {
        return calm() && animal.getRandom().nextInt(reducedTickDelay(300)) == 0
                && animal.level().getBlockState(animal.blockPosition().below()).is(BlockTags.DIRT);
    }

    @Override
    public boolean canContinueToUse() {
        return ticks > 0 && calm();
    }

    @Override
    public boolean requiresUpdateEveryTick() {
        return true;
    }

    @Override
    public void start() {
        ticks = 60 + animal.getRandom().nextInt(60);
        animal.getNavigation().stop();
        animal.setAction(WildwoodAnimal.Action.GRAZE);
    }

    @Override
    public void tick() {
        ticks--;
    }

    @Override
    public void stop() {
        animal.setAction(WildwoodAnimal.Action.NONE);
    }
}
