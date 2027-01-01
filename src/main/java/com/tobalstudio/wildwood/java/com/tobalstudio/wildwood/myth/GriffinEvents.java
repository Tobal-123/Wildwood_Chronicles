package com.tobalstudio.wildwood.myth;

import com.tobalstudio.wildwood.WildwoodMod;
import net.minecraft.world.level.block.ChestBlock;
import net.minecraftforge.event.entity.player.PlayerInteractEvent;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.fml.common.Mod;

@Mod.EventBusSubscriber(modid = WildwoodMod.MOD_ID)
public final class GriffinEvents {
    private GriffinEvents() {}

    /** Opening a chest under a griffin's eyes is taking its treasure. */
    @SubscribeEvent
    public static void onChest(PlayerInteractEvent.RightClickBlock event) {
        if (event.getLevel().isClientSide || event.getEntity().isCreative()
                || !(event.getLevel().getBlockState(event.getPos()).getBlock() instanceof ChestBlock)) {
            return;
        }
        for (Griffin griffin : event.getLevel().getEntitiesOfClass(Griffin.class,
                event.getEntity().getBoundingBox().inflate(16.0D))) {
            griffin.setTarget(event.getEntity());
        }
    }
}
