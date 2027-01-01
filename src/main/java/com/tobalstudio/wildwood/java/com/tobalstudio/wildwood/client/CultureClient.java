package com.tobalstudio.wildwood.client;

import com.mojang.blaze3d.vertex.PoseStack;
import com.tobalstudio.wildwood.WildwoodMod;
import com.tobalstudio.wildwood.culture.CultureVillager;
import com.tobalstudio.wildwood.culture.CultureZombieVillager;
import com.tobalstudio.wildwood.culture.Cultured;
import net.minecraft.client.model.AnimationUtils;
import net.minecraft.world.entity.Mob;
import com.tobalstudio.wildwood.culture.MythCultures;
import net.minecraft.client.model.geom.ModelLayerLocation;
import net.minecraft.client.renderer.MultiBufferSource;
import net.minecraft.client.renderer.entity.MobRenderer;
import net.minecraft.client.renderer.entity.RenderLayerParent;
import net.minecraft.client.renderer.entity.layers.ItemInHandLayer;
import net.minecraft.client.renderer.entity.layers.RenderLayer;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.resources.ResourceLocation;
import net.minecraftforge.api.distmarker.Dist;
import net.minecraftforge.client.event.EntityRenderersEvent;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.fml.common.Mod;

@Mod.EventBusSubscriber(modid = WildwoodMod.MOD_ID, bus = Mod.EventBusSubscriber.Bus.MOD, value = Dist.CLIENT)
public final class CultureClient {
    private static final ModelLayerLocation LAYER =
            new ModelLayerLocation(new ResourceLocation(WildwoodMod.MOD_ID, "culture_villager"), "main");

    private CultureClient() {}

    private static ResourceLocation texture(String path) {
        return new ResourceLocation(WildwoodMod.MOD_ID, "textures/entity/culture/" + path + ".png");
    }

    @SubscribeEvent
    public static void layers(EntityRenderersEvent.RegisterLayerDefinitions event) {
        event.registerLayerDefinition(LAYER, CultureModel::createLayer);
    }

    @SubscribeEvent
    public static void renderers(EntityRenderersEvent.RegisterRenderers event) {
        event.registerEntityRenderer(MythCultures.VILLAGER.get(), context -> {
            MobRenderer<CultureVillager, CultureModel<CultureVillager>> renderer =
                    new MobRenderer<CultureVillager, CultureModel<CultureVillager>>(
                            context, new CultureModel<>(context.bakeLayer(LAYER)), 0.5F) {
                        @Override
                        public ResourceLocation getTextureLocation(CultureVillager villager) {
                            return texture(villager.region() + "_" + villager.variant());
                        }
                    };
            renderer.addLayer(new ProfessionLayer<>(renderer));
            renderer.addLayer(new ItemInHandLayer<>(renderer, context.getItemInHandRenderer()));
            return renderer;
        });
        event.registerEntityRenderer(MythCultures.ZOMBIE.get(), context -> {
            CultureModel<CultureZombieVillager> model =
                    new CultureModel<CultureZombieVillager>(context.bakeLayer(LAYER)) {
                        @Override
                        public void setupAnim(CultureZombieVillager zombie, float limbSwing, float limbSwingAmount,
                                              float age, float headYaw, float headPitch) {
                            super.setupAnim(zombie, limbSwing, limbSwingAmount, age, headYaw, headPitch);
                            AnimationUtils.animateZombieArms(leftArm, rightArm, zombie.isAggressive(),
                                    attackTime, age);
                        }
                    };
            MobRenderer<CultureZombieVillager, CultureModel<CultureZombieVillager>> renderer =
                    new MobRenderer<CultureZombieVillager, CultureModel<CultureZombieVillager>>(context, model, 0.5F) {
                        @Override
                        public ResourceLocation getTextureLocation(CultureZombieVillager zombie) {
                            return texture("zombie_" + zombie.region() + "_" + zombie.variant());
                        }

                        @Override
                        protected boolean isShaking(CultureZombieVillager zombie) {
                            return super.isShaking(zombie) || zombie.isConverting();
                        }
                    };
            renderer.addLayer(new ProfessionLayer<>(renderer));
            renderer.addLayer(new ItemInHandLayer<>(renderer, context.getItemInHandRenderer()));
            return renderer;
        });
    }

    /** Apron, bag, collar or tool belt of the trade, drawn over the regional outfit. */
    private static final class ProfessionLayer<T extends Mob & Cultured> extends RenderLayer<T, CultureModel<T>> {
        ProfessionLayer(RenderLayerParent<T, CultureModel<T>> parent) {
            super(parent);
        }

        @Override
        public void render(PoseStack pose, MultiBufferSource buffer, int light, T villager,
                           float limbSwing, float limbSwingAmount, float partialTick, float age,
                           float headYaw, float headPitch) {
            String job = BuiltInRegistries.VILLAGER_PROFESSION
                    .getKey(villager.getVillagerData().getProfession()).getPath();
            // professions added by other mods keep just the regional outfit
            if (villager.isInvisible() || villager.isBaby() || job.equals("none")
                    || !BuiltInRegistries.VILLAGER_PROFESSION.getKey(villager.getVillagerData().getProfession())
                    .getNamespace().equals("minecraft")) {
                return;
            }
            renderColoredCutoutModel(getParentModel(), texture(villager.culture() + "_job_" + job),
                    pose, buffer, light, villager, 1.0F, 1.0F, 1.0F);
        }
    }
}
