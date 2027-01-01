package com.tobalstudio.wildwood.client;

import com.tobalstudio.wildwood.WildwoodMod;
import com.tobalstudio.wildwood.myth.Minotaur;
import com.tobalstudio.wildwood.myth.MythContent;
import com.tobalstudio.wildwood.myth.MythBeast;
import com.tobalstudio.wildwood.myth.SeaMonster;
import net.minecraft.world.entity.EntityType;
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

    private static <T extends SeaMonster> void sea(EntityRenderersEvent.RegisterRenderers event,
                                                   EntityType<T> type, String kind) {
        ResourceLocation texture = new ResourceLocation(WildwoodMod.MOD_ID, "textures/entity/" + kind + ".png");
        event.registerEntityRenderer(type, context -> new MobRenderer<T, SeaModel<T>>(context,
                new SeaModel<>(context.bakeLayer(beastLayer(kind)), kind.equals("scylla")), 0.0F) {
            @Override
            public ResourceLocation getTextureLocation(T entity) {
                return texture;
            }
        });
    }

    @SubscribeEvent
    public static void layers(EntityRenderersEvent.RegisterLayerDefinitions event) {
        event.registerLayerDefinition(LAYER, MinotaurModel::createLayer);
        event.registerLayerDefinition(beastLayer("scylla"), SeaModel::createScylla);
        event.registerLayerDefinition(beastLayer("charybdis"), SeaModel::createCharybdis);
        for (String kind : new String[] {"chimera", "manticore", "griffin"}) {
            event.registerLayerDefinition(beastLayer(kind), () -> BeastModel.create(kind));
        }
    }

    private static ModelLayerLocation beastLayer(String kind) {
        return new ModelLayerLocation(new ResourceLocation(WildwoodMod.MOD_ID, kind), "main");
    }

    private static <T extends MythBeast> void beast(EntityRenderersEvent.RegisterRenderers event,
                                                    EntityType<T> type, String kind) {
        ResourceLocation texture = new ResourceLocation(WildwoodMod.MOD_ID, "textures/entity/" + kind + ".png");
        event.registerEntityRenderer(type, context -> new MobRenderer<T, BeastModel<T>>(context,
                new BeastModel<>(context.bakeLayer(beastLayer(kind)), kind), 0.8F) {
            @Override
            public ResourceLocation getTextureLocation(T entity) {
                return texture;
            }
        });
    }

    @SubscribeEvent
    public static void renderers(EntityRenderersEvent.RegisterRenderers event) {
        sea(event, MythContent.SCYLLA.get(), "scylla");
        sea(event, MythContent.CHARYBDIS.get(), "charybdis");
        beast(event, MythContent.CHIMERA.get(), "chimera");
        beast(event, MythContent.MANTICORE.get(), "manticore");
        beast(event, MythContent.GRIFFIN.get(), "griffin");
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
