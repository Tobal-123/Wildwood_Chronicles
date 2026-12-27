package com.tobalstudio.wildwood.entity.ai;

import com.tobalstudio.wildwood.entity.SpeciesAnimal;
import net.minecraft.core.BlockPos;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.entity.ai.goal.MoveToBlockGoal;
import net.minecraft.world.level.LevelReader;
import net.minecraft.world.level.block.Block;
import net.minecraftforge.registries.ForgeRegistries;

/** Goes to its burrow, crevice or cavity when it rains or it is time to sleep, and hides inside. */
public class RefugeGoal extends MoveToBlockGoal {
    private final SpeciesAnimal animal;
    private final Block refuge;
    private final boolean cavity;

    public RefugeGoal(SpeciesAnimal animal, String block) {
        super(animal, 1.2D, 16, 6);
        this.animal = animal;
        this.refuge = ForgeRegistries.BLOCKS.getValue(new ResourceLocation("wildwood", block));
        this.cavity = block.equals("hollow_log");
    }

    private boolean needed() {
        return animal.level().isRaining() || animal.level().isDay() == animal.species().is("night");
    }

    @Override
    protected boolean isValidTarget(LevelReader level, BlockPos pos) {
        return level.getBlockState(pos).is(refuge);
    }

    @Override
    public boolean canUse() {
        return needed() && super.canUse();
    }

    @Override
    public boolean canContinueToUse() {
        return needed() && animal.hurtTime == 0 && isValidTarget(animal.level(), blockPos)
                && (isReachedTarget() || super.canContinueToUse());
    }

    @Override
    public double acceptedDistance() {
        return cavity ? 2.5D : 1.0D;
    }

    @Override
    protected BlockPos getMoveToTarget() {
        return cavity ? blockPos : blockPos.above();
    }

    @Override
    public void tick() {
        super.tick();
        boolean inside = isReachedTarget();
        if (inside) {
            animal.getNavigation().stop();
        }
        animal.setInvisible(inside);
    }

    @Override
    public void stop() {
        animal.setInvisible(false);
    }
}
