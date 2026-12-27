package com.tobalstudio.wildwood.client;

import com.tobalstudio.wildwood.WildwoodMod;
import com.tobalstudio.wildwood.registry.ModEntities;
import net.minecraftforge.api.distmarker.Dist;
import net.minecraftforge.client.event.EntityRenderersEvent;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.fml.common.Mod;

@Mod.EventBusSubscriber(modid = WildwoodMod.MOD_ID, bus = Mod.EventBusSubscriber.Bus.MOD, value = Dist.CLIENT)
public final class ClientEvents {
    @SubscribeEvent
    public static void registerRenderers(EntityRenderersEvent.RegisterRenderers event) {
        event.registerEntityRenderer(ModEntities.RED_DEER.get(),
                context -> new PlaceholderRenderer<>(context, "red_deer", 1.1F));
        event.registerEntityRenderer(ModEntities.PUDU.get(),
                context -> new PlaceholderRenderer<>(context, "pudu", 0.45F));
    }

    private ClientEvents() {}
}
