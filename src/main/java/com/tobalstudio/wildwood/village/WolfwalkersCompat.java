package com.tobalstudio.wildwood.village;

import com.tobalstudio.wildwood.WildwoodMod;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.entity.npc.Villager;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import net.minecraftforge.event.entity.living.LivingEvent;
import net.minecraftforge.event.entity.player.PlayerInteractEvent;
import net.minecraftforge.eventbus.api.EventPriority;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.fml.ModList;
import net.minecraftforge.fml.common.Mod;

/**
 * Keeps criollo villagers out of the Wolfwalkers villager systems without touching that mod.
 * The "Ww..." keys are the ones Wolfwalkers 1.19.0 reads from a villager's persistent data:
 * check them again if that mod changes.
 */
@Mod.EventBusSubscriber(modid = WildwoodMod.MOD_ID)
public final class WolfwalkersCompat {
    private WolfwalkersCompat() {}

    private static boolean applies(Object entity) {
        return entity instanceof Villager villager && !villager.level().isClientSide
                && (villager instanceof com.tobalstudio.wildwood.culture.CultureVillager
                || villager.getTags().contains(CriolloEvents.TAG)) && ModList.get().isLoaded("wolfwalkers");
    }

    /** Neutral, never a preacher and "has just spoken": no comments, accusations or fleeing from Wolfwalkers code. */
    @SubscribeEvent
    public static void onTick(LivingEvent.LivingTickEvent event) {
        if (event.getEntity().tickCount % 20 != 1 || !applies(event.getEntity())) {
            return;
        }
        Villager villager = (Villager) event.getEntity();
        CompoundTag data = villager.getPersistentData();
        data.putInt("WwOpinion", 0);
        data.putInt("WwPreacher", 0);
        data.putLong("WwSpoke", villager.level().getGameTime());
    }

    /** A right-click does what it would in vanilla (trading), before Wolfwalkers can open its conversation. */
    @SubscribeEvent(priority = EventPriority.HIGHEST)
    public static void onInteract(PlayerInteractEvent.EntityInteract event) {
        if (!applies(event.getTarget())) {
            return;
        }
        Villager villager = (Villager) event.getTarget();
        Player player = event.getEntity();
        InteractionHand hand = event.getHand();
        event.setCanceled(true);
        InteractionResult result = villager.interact(player, hand);
        ItemStack held = player.getItemInHand(hand);
        if (!result.consumesAction() && !held.isEmpty()) {
            result = held.interactLivingEntity(player, villager, hand);
        }
        event.setCancellationResult(result);
    }
}
