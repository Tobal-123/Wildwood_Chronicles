package com.tobalstudio.wildwood.client;

import com.mojang.blaze3d.vertex.PoseStack;
import com.tobalstudio.wildwood.WildwoodMod;
import com.tobalstudio.wildwood.entity.WildwoodAnimal;
import net.minecraft.client.renderer.entity.EntityRendererProvider;
import net.minecraft.client.renderer.entity.MobRenderer;
import net.minecraft.resources.ResourceLocation;

public class CervidRenderer<T extends WildwoodAnimal> extends MobRenderer<T, CervidModel<T>> {
    private final ResourceLocation texture;
    private final float size;

    public CervidRenderer(EntityRendererProvider.Context context, CervidModel<T> model, String name, float size) {
        super(context, model, 0.5F * size);
        this.texture = new ResourceLocation(WildwoodMod.MOD_ID, "textures/entity/" + name + ".png");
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
