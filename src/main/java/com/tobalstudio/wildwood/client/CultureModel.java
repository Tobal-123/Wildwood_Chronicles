package com.tobalstudio.wildwood.client;

import net.minecraft.client.model.HumanoidModel;
import net.minecraft.client.model.geom.ModelPart;
import net.minecraft.client.model.geom.PartPose;
import net.minecraft.client.model.geom.builders.CubeDeformation;
import net.minecraft.client.model.geom.builders.CubeListBuilder;
import net.minecraft.client.model.geom.builders.LayerDefinition;
import net.minecraft.client.model.geom.builders.MeshDefinition;
import net.minecraft.client.model.geom.builders.PartDefinition;
import net.minecraft.world.entity.LivingEntity;

/** Human proportions plus hat brim, crown, poncho, cape and skirt; a texture leaves unused pieces transparent. */
public class CultureModel<T extends LivingEntity> extends HumanoidModel<T> {
    public CultureModel(ModelPart root) {
        super(root);
    }

    public static LayerDefinition createLayer() {
        MeshDefinition mesh = HumanoidModel.createMesh(CubeDeformation.NONE, 0.0F);
        PartDefinition head = mesh.getRoot().getChild("head");
        head.addOrReplaceChild("brim", CubeListBuilder.create().texOffs(64, 0)
                .addBox(-6.0F, -7.5F, -6.0F, 12.0F, 1.0F, 12.0F), PartPose.ZERO);
        head.addOrReplaceChild("crown", CubeListBuilder.create().texOffs(64, 50)
                .addBox(-3.0F, -11.5F, -3.0F, 6.0F, 4.0F, 6.0F), PartPose.ZERO);
        PartDefinition body = mesh.getRoot().getChild("body");
        body.addOrReplaceChild("poncho", CubeListBuilder.create().texOffs(64, 16)
                .addBox(-5.0F, -0.25F, -3.0F, 10.0F, 9.0F, 6.0F), PartPose.ZERO);
        body.addOrReplaceChild("cape", CubeListBuilder.create().texOffs(96, 16)
                .addBox(-5.0F, 0.0F, 3.1F, 10.0F, 16.0F, 1.0F), PartPose.ZERO);
        body.addOrReplaceChild("skirt", CubeListBuilder.create().texOffs(64, 34)
                .addBox(-4.5F, 11.0F, -2.5F, 9.0F, 9.0F, 5.0F), PartPose.ZERO);
        return LayerDefinition.create(mesh, 128, 64);
    }
}
