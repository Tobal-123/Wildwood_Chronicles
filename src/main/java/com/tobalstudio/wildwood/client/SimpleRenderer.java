package com.tobalstudio.wildwood.client;

import com.mojang.blaze3d.vertex.PoseStack;
import net.minecraft.client.model.EntityModel;
import net.minecraft.client.renderer.entity.EntityRendererProvider;
import net.minecraft.client.renderer.entity.MobRenderer;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.entity.Mob;

public class SimpleRenderer<T extends Mob, M extends EntityModel<T>> extends MobRenderer<T, M> {
    private final ResourceLocation texture;
    private final float size;

    public SimpleRenderer(EntityRendererProvider.Context context, M model, String name, float size) {
        super(context, model, 0.35F * size);
        this.texture = new ResourceLocation("wildwood", "textures/entity/" + name + ".png");
        this.size = size;
    }

    @Override
    protected void scale(T entity, PoseStack pose, float partialTick) {
        float scale = entity.isBaby() ? size * 0.55F : size;
        pose.scale(scale, scale, scale);
    }

    @Override
    public ResourceLocation getTextureLocation(T entity) {
        return texture;
    }
}
