package com.tobalstudio.wildwood.culture;

import com.tobalstudio.wildwood.WildwoodMod;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.server.MinecraftServer;
import net.minecraft.server.TickTask;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.Mob;
import net.minecraft.world.entity.monster.ZombieVillager;
import net.minecraft.world.entity.npc.Villager;
import net.minecraftforge.event.entity.living.LivingConversionEvent;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.fml.common.Mod;

/**
 * Vanilla turns any villager into a plain zombie villager, and cures it into a plain villager.
 * One tick later the result is swapped for the cultural one, keeping trades, job, gossip and name.
 */
@Mod.EventBusSubscriber(modid = WildwoodMod.MOD_ID)
public final class CultureConversions {
    private CultureConversions() {}

    @SubscribeEvent
    public static void onConverted(LivingConversionEvent.Post event) {
        LivingEntity before = event.getEntity();
        LivingEntity after = event.getOutcome();
        if (!(before instanceof Cultured look) || !(before.level() instanceof ServerLevel level)) {
            return;
        }
        boolean infected = before instanceof CultureVillager && after.getType() == EntityType.ZOMBIE_VILLAGER;
        boolean cured = before instanceof CultureZombieVillager && after.getType() == EntityType.VILLAGER;
        if (!infected && !cured) {
            return;
        }
        String region = look.region();
        int variant = look.variant();
        MinecraftServer server = level.getServer();
        server.tell(new TickTask(server.getTickCount() + 1, () -> {
            if (!after.isAlive() || !(after.level() instanceof ServerLevel world)) {
                return;
            }
            Mob replacement = infected ? MythCultures.ZOMBIE.get().create(world)
                    : MythCultures.VILLAGER.get().create(world);
            if (replacement == null) {
                return;
            }
            CompoundTag data = after.saveWithoutId(new CompoundTag());
            data.remove("UUID");
            data.putString("Region", region);
            data.putInt("Variant", variant);
            replacement.load(data);
            after.discard();
            world.addFreshEntity(replacement);
        }));
    }
}
