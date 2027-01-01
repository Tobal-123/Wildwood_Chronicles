package com.tobalstudio.wildwood.entity.ai;

import com.tobalstudio.wildwood.entity.SpeciesAnimal;
import com.tobalstudio.wildwood.entity.WildwoodAnimal;
import java.util.EnumSet;
import net.minecraft.world.entity.ai.goal.Goal;

public class RestGoal extends Goal {
    private final WildwoodAnimal animal;
    private int ticks;

    public RestGoal(WildwoodAnimal animal) {
        this.animal = animal;
        setFlags(EnumSet.of(Goal.Flag.MOVE, Goal.Flag.LOOK, Goal.Flag.JUMP));
    }

    private boolean calm() {
        return animal.onGround() && !animal.isInWater() && animal.hurtTime == 0;
    }

    private boolean sleepTime() {
        boolean nocturnal = animal instanceof SpeciesAnimal other && other.species().is("night");
        return animal.level().isDay() == nocturnal;
    }

    @Override
    public boolean canUse() {
        return calm() && animal.getRandom().nextInt(reducedTickDelay(sleepTime() ? 200 : 2400)) == 0;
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
        ticks = 200 + animal.getRandom().nextInt(200);
        animal.getNavigation().stop();
        animal.setAction(WildwoodAnimal.Action.REST);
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
