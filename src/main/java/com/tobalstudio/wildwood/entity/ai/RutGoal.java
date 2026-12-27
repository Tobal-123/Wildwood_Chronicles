package com.tobalstudio.wildwood.entity.ai;

import com.tobalstudio.wildwood.entity.WildwoodAnimal;
import java.util.EnumSet;
import net.minecraft.world.entity.ai.goal.Goal;

/** Two days out of every eight, stags challenge each other. No damage is done. */
public class RutGoal extends Goal {
    private final WildwoodAnimal stag;
    private WildwoodAnimal rival;
    private int ticks;

    public RutGoal(WildwoodAnimal stag) {
        this.stag = stag;
        setFlags(EnumSet.of(Goal.Flag.MOVE, Goal.Flag.LOOK));
    }

    @Override
    public boolean canUse() {
        if (!stag.isMale() || stag.isBaby() || (stag.level().getDayTime() / 24000L) % 8L > 1L
                || stag.getRandom().nextInt(reducedTickDelay(400)) != 0) {
            return false;
        }
        rival = stag.level().getEntitiesOfClass(stag.getClass(), stag.getBoundingBox().inflate(12.0D),
                        o -> o != stag && o.isMale() && !o.isBaby())
                .stream().findFirst().orElse(null);
        return rival != null;
    }

    @Override
    public boolean canContinueToUse() {
        return ticks > 0 && rival != null && rival.isAlive() && stag.hurtTime == 0;
    }

    @Override
    public boolean requiresUpdateEveryTick() {
        return true;
    }

    @Override
    public void start() {
        ticks = 100;
    }

    @Override
    public void tick() {
        ticks--;
        stag.getLookControl().setLookAt(rival);
        if (stag.distanceToSqr(rival) > 4.0D) {
            stag.getNavigation().moveTo(rival, 1.3D);
        } else {
            rival.knockback(0.5D, stag.getX() - rival.getX(), stag.getZ() - rival.getZ());
            ticks = 0;
        }
    }

    @Override
    public void stop() {
        rival = null;
        stag.getNavigation().stop();
    }
}
