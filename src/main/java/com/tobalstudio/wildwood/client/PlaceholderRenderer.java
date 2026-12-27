package com.tobalstudio.wildwood.client;

import com.mojang.blaze3d.vertex.PoseStack;
import com.tobalstudio.wildwood.WildwoodMod;
import net.minecraft.client.model.CowModel;
import net.minecraft.client.model.geom.ModelLayers;
import net.minecraft.client.renderer.entity.EntityRendererProvider;
import net.minecraft.client.renderer.entity.MobRenderer;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.entity.Mob;

/** Temporary model (vanilla cow shape); stage 2 replaces it. */
public class PlaceholderRenderer<T extends Mob> extends MobRenderer<T, CowModel<T>> {
    private final ResourceLocation texture;
    private final float size;

    public PlaceholderRenderer(EntityRendererProvider.Context context, String name, float size) {
        super(context, new CowModel<>(context.bakeLayer(ModelLayers.COW)), 0.7F * size);
        this.texture = new ResourceLocation(WildwoodMod.MOD_ID, "textures/entity/" + name + ".png");
        this.size = size;
    }

    @Override
    protected void scale(T entity, PoseStack pose, float partialTick) {
        pose.scale(size, size, size);
    }

    @Override
    public ResourceLocation getTextureLocation(T entity) {
        return texture;
    }
}
