package com.tobalstudio.wildwood.client;

import com.tobalstudio.wildwood.WildwoodMod;
import com.tobalstudio.wildwood.entity.Species;
import com.tobalstudio.wildwood.entity.SpeciesAnimal;
import com.tobalstudio.wildwood.registry.ModEntities;
import com.tobalstudio.wildwood.registry.ModParticles;
import net.minecraftforge.client.event.RegisterParticleProvidersEvent;
import net.minecraft.client.model.geom.ModelLayerLocation;
import net.minecraft.resources.ResourceLocation;
import net.minecraftforge.api.distmarker.Dist;
import net.minecraftforge.client.event.EntityRenderersEvent;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.fml.common.Mod;

@Mod.EventBusSubscriber(modid = WildwoodMod.MOD_ID, bus = Mod.EventBusSubscriber.Bus.MOD, value = Dist.CLIENT)
public final class ClientEvents {
    private static final ModelLayerLocation RED_DEER = layer("red_deer");
    private static final ModelLayerLocation PUDU = layer("pudu");

    private static ModelLayerLocation layer(String name) {
        return new ModelLayerLocation(new ResourceLocation(WildwoodMod.MOD_ID, name), "main");
    }

    @SubscribeEvent
    public static void registerLayers(EntityRenderersEvent.RegisterLayerDefinitions event) {
        event.registerLayerDefinition(RED_DEER, CervidModel::createRedDeer);
        event.registerLayerDefinition(PUDU, CervidModel::createPudu);
        for (Species species : Species.values()) {
            event.registerLayerDefinition(layer(species.id()), () -> SpeciesLayers.create(species));
        }
    }

    @SubscribeEvent
    public static void registerRenderers(EntityRenderersEvent.RegisterRenderers event) {
        event.registerEntityRenderer(ModEntities.RED_DEER.get(), context -> new CervidRenderer<>(context,
                new CervidModel<>(context.bakeLayer(RED_DEER), 12.000F, 2.550F), "red_deer", 1.100F));
        event.registerEntityRenderer(ModEntities.PUDU.get(), context -> new CervidRenderer<>(context,
                new CervidModel<>(context.bakeLayer(PUDU), 5.000F, 2.300F), "pudu", 0.800F));
    }

    @SubscribeEvent
    public static void registerSpecies(EntityRenderersEvent.RegisterRenderers event) {
        quadruped(event, Species.MARTEN, 0.800F, 3.000F, 2.300F);
        quadruped(event, Species.BADGER, 0.900F, 3.000F, 2.300F);
        quadruped(event, Species.RED_SQUIRREL, 0.700F, 2.000F, 2.300F);
        quadruped(event, Species.IRISH_STOAT, 0.700F, 2.000F, 2.300F);
        quadruped(event, Species.OTTER, 0.850F, 2.000F, 2.300F);
        quadruped(event, Species.HEDGEHOG, 0.650F, 1.000F, 2.300F);
        quadruped(event, Species.CULPEO, 1.000F, 7.000F, 2.300F);
        quadruped(event, Species.CHILLA, 0.950F, 6.000F, 2.300F);
        quadruped(event, Species.DARWINS_FOX, 0.850F, 3.000F, 2.300F);
        quadruped(event, Species.HUEMUL, 1.000F, 9.000F, 2.300F);
        quadruped(event, Species.GUIGNA, 0.750F, 3.000F, 2.300F);
        quadruped(event, Species.MONITO_DEL_MONTE, 0.600F, 1.000F, 2.300F);
        quadruped(event, Species.GUANACO, 1.000F, 12.000F, 2.300F);
        quadruped(event, Species.VICUNA, 0.950F, 11.000F, 2.300F);
        quadruped(event, Species.VISCACHA, 0.750F, 2.000F, 2.300F);
        quadruped(event, Species.DEGU, 0.650F, 1.000F, 2.300F);
        quadruped(event, Species.CHUNGUNGO, 0.750F, 2.000F, 2.300F);
        quadruped(event, Species.DARWINS_FROG, 0.450F, 1.000F, 2.300F);
        quadruped(event, Species.EMERALD_FROG, 0.500F, 2.000F, 2.300F);
        quadruped(event, Species.FOUR_EYED_FROG, 0.500F, 1.000F, 2.300F);
        bird(event, Species.ROBIN, 0.550F);
        bird(event, Species.WREN, 0.500F);
        bird(event, Species.BLACKBIRD, 0.650F);
        bird(event, Species.EURASIAN_JAY, 0.700F);
        bird(event, Species.BARN_OWL, 0.800F);
        bird(event, Species.WOODPECKER, 0.650F);
        bird(event, Species.CHUCAO, 0.650F);
        bird(event, Species.HUET_HUET, 0.700F);
        bird(event, Species.MAGELLANIC_WOODPECKER, 0.850F);
        bird(event, Species.IBIS, 0.900F);
        bird(event, Species.QUELTEHUE, 0.750F);
        bird(event, Species.CACHANA, 0.650F);
        bird(event, Species.CONDOR, 1.300F);
    }

    private static void quadruped(EntityRenderersEvent.RegisterRenderers event, Species species, float size,
            float leg, float graze) {
        event.registerEntityRenderer(ModEntities.SPECIES.get(species).get(), context -> new SimpleRenderer<>(context,
                new CervidModel<SpeciesAnimal>(context.bakeLayer(layer(species.id())), leg, graze), species.id(), size));
    }

    private static void bird(EntityRenderersEvent.RegisterRenderers event, Species species, float size) {
        event.registerEntityRenderer(ModEntities.SPECIES.get(species).get(), context -> new SimpleRenderer<>(context,
                new BirdModel(context.bakeLayer(layer(species.id()))), species.id(), size));
    }

    @SubscribeEvent
    public static void registerParticles(RegisterParticleProvidersEvent event) {
        event.registerSpriteSet(ModParticles.BUTTERFLY.get(), s -> NatureParticle.provider(s, 0.04F, 0.0F, false));
        event.registerSpriteSet(ModParticles.BEETLE.get(), s -> NatureParticle.provider(s, 0.003F, 0.0F, false));
        event.registerSpriteSet(ModParticles.FIREFLY.get(), s -> NatureParticle.provider(s, 0.02F, 0.0F, true));
        event.registerSpriteSet(ModParticles.DRAGONFLY.get(), s -> NatureParticle.provider(s, 0.09F, 0.0F, false));
        event.registerSpriteSet(ModParticles.FALLING_LEAF.get(), s -> NatureParticle.provider(s, 0.015F, 0.02F, false));
    }

    private ClientEvents() {}
}
