package com.tobalstudio.wildwood.entity.ai;

import com.tobalstudio.wildwood.entity.SpeciesAnimal;
import com.tobalstudio.wildwood.entity.WildwoodAnimal;
import java.util.EnumSet;
import net.minecraft.core.BlockPos;
import net.minecraft.world.entity.ai.goal.Goal;

/** During thunderstorms, goes under cover (trees count) and stays there. */
public class SeekShelterGoal extends Goal {
    private final WildwoodAnimal animal;
    private BlockPos shelter;

    public SeekShelterGoal(WildwoodAnimal animal) {
        this.animal = animal;
        setFlags(EnumSet.of(Goal.Flag.MOVE));
    }

    private boolean needsCover() {
        boolean nocturnal = animal instanceof SpeciesAnimal other && other.species().is("night");
        return animal.level().isThundering() || nocturnal && animal.level().isDay();
    }

    private boolean exposed(BlockPos pos) {
        return animal.level().canSeeSky(pos);
    }

    @Override
    public boolean canUse() {
        if (!needsCover() || animal.getRandom().nextInt(reducedTickDelay(20)) != 0) {
            return false;
        }
        if (!exposed(animal.blockPosition())) {
            shelter = animal.blockPosition();
            return true;
        }
        for (int i = 0; i < 20; i++) {
            BlockPos pos = animal.blockPosition().offset(animal.getRandom().nextInt(25) - 12,
                    animal.getRandom().nextInt(7) - 3, animal.getRandom().nextInt(25) - 12);
            if (!exposed(pos) && animal.level().getBlockState(pos).isAir()
                    && animal.level().getBlockState(pos.below()).isSolidRender(animal.level(), pos.below())) {
                shelter = pos;
                return true;
            }
        }
        return false;
    }

    @Override
    public boolean canContinueToUse() {
        // give up if the path ended and the animal is still in the open
        return needsCover()
                && (!animal.getNavigation().isDone() || !exposed(animal.blockPosition()));
    }

    @Override
    public void start() {
        if (exposed(animal.blockPosition())) {
            animal.getNavigation().moveTo(shelter.getX() + 0.5D, shelter.getY(), shelter.getZ() + 0.5D, 1.2D);
        } else {
            animal.getNavigation().stop();
        }
    }

    @Override
    public void stop() {
        animal.getNavigation().stop();
    }
}
