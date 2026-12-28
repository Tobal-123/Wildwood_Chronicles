package com.tobalstudio.wildwood.client;

import com.tobalstudio.wildwood.WildwoodMod;
import com.tobalstudio.wildwood.myth.Minotaur;
import com.tobalstudio.wildwood.myth.MythContent;
import net.minecraft.client.model.geom.ModelLayerLocation;
import net.minecraft.client.renderer.entity.MobRenderer;
import net.minecraft.resources.ResourceLocation;
import net.minecraftforge.api.distmarker.Dist;
import net.minecraftforge.client.event.EntityRenderersEvent;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.fml.common.Mod;

@Mod.EventBusSubscriber(modid = WildwoodMod.MOD_ID, bus = Mod.EventBusSubscriber.Bus.MOD, value = Dist.CLIENT)
public final class MythClient {
    private static final ModelLayerLocation LAYER =
            new ModelLayerLocation(new ResourceLocation(WildwoodMod.MOD_ID, "minotaur"), "main");
    private static final ResourceLocation TEXTURE =
            new ResourceLocation(WildwoodMod.MOD_ID, "textures/entity/minotaur.png");

    private MythClient() {}

    @SubscribeEvent
    public static void layers(EntityRenderersEvent.RegisterLayerDefinitions event) {
        event.registerLayerDefinition(LAYER, MinotaurModel::createLayer);
    }

    @SubscribeEvent
    public static void renderers(EntityRenderersEvent.RegisterRenderers event) {
        event.registerEntityRenderer(MythContent.MINOTAUR.get(),
                context -> new MobRenderer<Minotaur, MinotaurModel>(context,
                        new MinotaurModel(context.bakeLayer(LAYER)), 0.9F) {
                    @Override
                    public ResourceLocation getTextureLocation(Minotaur entity) {
                        return TEXTURE;
                    }
                });
    }
}
