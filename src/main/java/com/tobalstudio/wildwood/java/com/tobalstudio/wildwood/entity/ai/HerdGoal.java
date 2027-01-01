package com.tobalstudio.wildwood.entity.ai;

import com.tobalstudio.wildwood.entity.WildwoodAnimal;
import java.util.Comparator;
import java.util.EnumSet;
import net.minecraft.world.entity.ai.goal.Goal;

/** Keeps a group together around the adult with the lowest entity id. */
public class HerdGoal extends Goal {
    private final WildwoodAnimal animal;
    private WildwoodAnimal leader;
    private int repath;

    public HerdGoal(WildwoodAnimal animal) {
        this.animal = animal;
        setFlags(EnumSet.of(Goal.Flag.MOVE));
    }

    @Override
    public boolean canUse() {
        // searching neighbours is costly, so only do it now and then
        if (animal.getRandom().nextInt(reducedTickDelay(60)) != 0) {
            return false;
        }
        leader = animal.level().getEntitiesOfClass(animal.getClass(),
                        animal.getBoundingBox().inflate(24.0D, 8.0D, 24.0D), other -> !other.isBaby() && other.getType() == animal.getType())
                .stream()
                .min(Comparator.comparingInt(WildwoodAnimal::getId))
                .orElse(null);
        return leader != null && leader.getId() < animal.getId() && animal.distanceToSqr(leader) > 64.0D;
    }

    @Override
    public boolean canContinueToUse() {
        if (leader == null || !leader.isAlive()) {
            return false;
        }
        double distance = animal.distanceToSqr(leader);
        return distance > 25.0D && distance < 1024.0D;
    }

    @Override
    public void start() {
        repath = 0;
    }

    @Override
    public void tick() {
        if (--repath <= 0) {
            repath = adjustedTickDelay(20);
            animal.getNavigation().moveTo(leader, 1.0D);
        }
    }

    @Override
    public void stop() {
        leader = null;
        animal.getNavigation().stop();
    }
}
