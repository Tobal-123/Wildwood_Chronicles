package com.tobalstudio.wildwood.client;

import com.tobalstudio.wildwood.entity.WildwoodAnimal;
import net.minecraft.client.model.HierarchicalModel;
import net.minecraft.client.model.geom.ModelPart;
import net.minecraft.client.model.geom.PartPose;
import net.minecraft.client.model.geom.builders.*;
import net.minecraft.util.Mth;

public class CervidModel<T extends WildwoodAnimal> extends HierarchicalModel<T> {
    private final ModelPart root, body, neck, head, tail, antlers, earLeft, earRight;
    private final ModelPart[] legs;
    private final float legLength, grazeAngle;

    public CervidModel(ModelPart root, float legLength, float grazeAngle) {
        this.root = root;
        this.legLength = legLength;
        this.grazeAngle = grazeAngle;
        body = root.getChild("body");
        neck = root.getChild("neck");
        tail = root.getChild("tail");
        head = neck.getChild("head");
        antlers = head.getChild("antlers");
        earLeft = head.getChild("ear_left");
        earRight = head.getChild("ear_right");
        // order matters for the walk cycle: diagonal pairs move together
        legs = new ModelPart[] {root.getChild("leg_fr"), root.getChild("leg_fl"),
                root.getChild("leg_br"), root.getChild("leg_bl")};
    }

    @Override
    public ModelPart root() {
        return root;
    }

    @Override
    public void setupAnim(T entity, float limbSwing, float limbSwingAmount, float age, float headYaw, float headPitch) {
        root.getAllParts().forEach(ModelPart::resetPose);
        float partial = age - entity.tickCount;
        float graze = entity.getGrazeAmount(partial);
        float rest = entity.getRestAmount(partial);
        antlers.visible = entity.isMale() && !entity.isBaby();

        float neckBase = neck.xRot;
        neck.xRot = Mth.lerp(graze, neckBase + Mth.sin(age * 0.07F) * 0.03F, grazeAngle);
        head.xRot = -neck.xRot + graze * 0.9F + headPitch * Mth.DEG_TO_RAD * (1.0F - graze);
        head.yRot = headYaw * Mth.DEG_TO_RAD * 0.6F * (1.0F - graze);
        if (graze > 0.9F) {
            head.xRot += Mth.sin(age * 0.8F) * 0.08F; // chewing
        }

        float twitch = Math.max(0.0F, Mth.sin(age * 0.11F + entity.getId()) - 0.9F) * 4.0F;
        earLeft.zRot += twitch;
        earRight.zRot -= twitch * 0.6F;
        tail.zRot = Mth.sin(age * 0.25F) * 0.12F * (1.0F - rest);

        for (int i = 0; i < 4; i++) {
            float phase = (i == 0 || i == 3) ? 0.0F : Mth.PI;
            float walk = Mth.cos(limbSwing * 0.6662F + phase) * 1.1F * limbSwingAmount;
            ModelPart leg = legs[i];
            leg.xRot = Mth.lerp(rest, walk, -Mth.HALF_PI);
            leg.yScale = 1.0F - 0.4F * rest;
            leg.y += (legLength - 2.0F) * rest;
        }
        legs[2].x -= 1.2F * rest;
        legs[3].x += 1.2F * rest;
        float drop = (legLength - 2.0F) * rest;
        body.y += drop;
        neck.y += drop;
        tail.y += drop;
    }

    public static LayerDefinition createRedDeer() {
        MeshDefinition mesh = new MeshDefinition();
        PartDefinition root = mesh.getRoot();
        PartDefinition body = root.addOrReplaceChild("body", CubeListBuilder.create()
                        .texOffs(0, 0).addBox(-4.000F, 0.000F, -8.500F, 8.000F, 8.000F, 17.000F),
                PartPose.offsetAndRotation(0.000F, 4.000F, 0.000F, 0.000F, 0.000F, 0.000F));
        PartDefinition neck = root.addOrReplaceChild("neck", CubeListBuilder.create()
                        .texOffs(50, 0).addBox(-2.000F, -9.000F, -2.000F, 4.000F, 11.000F, 4.000F),
                PartPose.offsetAndRotation(0.000F, 7.000F, -6.500F, 0.550F, 0.000F, 0.000F));
        PartDefinition head = neck.addOrReplaceChild("head", CubeListBuilder.create()
                        .texOffs(66, 0).addBox(-2.500F, -5.000F, -4.000F, 5.000F, 6.000F, 6.000F)
                        .texOffs(88, 0).addBox(-1.500F, -2.000F, -8.000F, 3.000F, 3.000F, 4.000F),
                PartPose.offsetAndRotation(0.000F, -9.000F, 0.000F, -0.550F, 0.000F, 0.000F));
        PartDefinition ear_right = head.addOrReplaceChild("ear_right", CubeListBuilder.create()
                        .texOffs(102, 0).addBox(-1.000F, -4.000F, -0.500F, 2.000F, 4.000F, 1.000F),
                PartPose.offsetAndRotation(-2.000F, -4.500F, 0.000F, 0.000F, 0.000F, -0.960F));
        PartDefinition ear_left = head.addOrReplaceChild("ear_left", CubeListBuilder.create()
                        .texOffs(108, 0).addBox(-1.000F, -4.000F, -0.500F, 2.000F, 4.000F, 1.000F),
                PartPose.offsetAndRotation(2.000F, -4.500F, 0.000F, 0.000F, 0.000F, 0.960F));
        PartDefinition antlers = head.addOrReplaceChild("antlers", CubeListBuilder.create()
                        .texOffs(114, 0).addBox(-1.500F, -10.000F, 0.000F, 1.000F, 10.000F, 1.000F)
                        .texOffs(118, 0).addBox(-4.500F, -13.000F, 0.000F, 1.000F, 6.000F, 1.000F)
                        .texOffs(0, 25).addBox(-4.500F, -8.000F, 0.000F, 4.000F, 1.000F, 1.000F)
                        .texOffs(10, 25).addBox(-1.500F, -4.000F, -3.000F, 1.000F, 1.000F, 3.000F)
                        .texOffs(18, 25).addBox(-2.500F, -11.000F, 0.000F, 1.000F, 1.000F, 1.000F)
                        .texOffs(22, 25).addBox(0.500F, -10.000F, 0.000F, 1.000F, 10.000F, 1.000F)
                        .texOffs(26, 25).addBox(3.500F, -13.000F, 0.000F, 1.000F, 6.000F, 1.000F)
                        .texOffs(30, 25).addBox(0.500F, -8.000F, 0.000F, 4.000F, 1.000F, 1.000F)
                        .texOffs(40, 25).addBox(0.500F, -4.000F, -3.000F, 1.000F, 1.000F, 3.000F)
                        .texOffs(48, 25).addBox(1.500F, -11.000F, 0.000F, 1.000F, 1.000F, 1.000F),
                PartPose.offsetAndRotation(0.000F, -5.000F, 0.000F, 0.000F, 0.000F, 0.000F));
        PartDefinition leg_fr = root.addOrReplaceChild("leg_fr", CubeListBuilder.create()
                        .texOffs(52, 25).addBox(-1.000F, 0.000F, -1.000F, 2.000F, 12.000F, 2.000F),
                PartPose.offsetAndRotation(-3.000F, 12.000F, -7.000F, 0.000F, 0.000F, 0.000F));
        PartDefinition leg_fl = root.addOrReplaceChild("leg_fl", CubeListBuilder.create()
                        .texOffs(60, 25).addBox(-1.000F, 0.000F, -1.000F, 2.000F, 12.000F, 2.000F),
                PartPose.offsetAndRotation(3.000F, 12.000F, -7.000F, 0.000F, 0.000F, 0.000F));
        PartDefinition leg_br = root.addOrReplaceChild("leg_br", CubeListBuilder.create()
                        .texOffs(68, 25).addBox(-1.000F, 0.000F, -1.000F, 2.000F, 12.000F, 2.000F),
                PartPose.offsetAndRotation(-3.000F, 12.000F, 7.000F, 0.000F, 0.000F, 0.000F));
        PartDefinition leg_bl = root.addOrReplaceChild("leg_bl", CubeListBuilder.create()
                        .texOffs(76, 25).addBox(-1.000F, 0.000F, -1.000F, 2.000F, 12.000F, 2.000F),
                PartPose.offsetAndRotation(3.000F, 12.000F, 7.000F, 0.000F, 0.000F, 0.000F));
        PartDefinition tail = root.addOrReplaceChild("tail", CubeListBuilder.create()
                        .texOffs(84, 25).addBox(-1.500F, 0.000F, -0.500F, 3.000F, 4.000F, 2.000F),
                PartPose.offsetAndRotation(0.000F, 5.000F, 8.500F, 0.524F, 0.000F, 0.000F));
        return LayerDefinition.create(mesh, 128, 64);
    }

    public static LayerDefinition createPudu() {
        MeshDefinition mesh = new MeshDefinition();
        PartDefinition root = mesh.getRoot();
        PartDefinition body = root.addOrReplaceChild("body", CubeListBuilder.create()
                        .texOffs(0, 0).addBox(-3.500F, 0.000F, -5.500F, 7.000F, 7.000F, 11.000F),
                PartPose.offsetAndRotation(0.000F, 12.000F, 0.000F, 0.000F, 0.000F, 0.000F));
        PartDefinition neck = root.addOrReplaceChild("neck", CubeListBuilder.create()
                        .texOffs(36, 0).addBox(-2.000F, -4.000F, -2.000F, 4.000F, 6.000F, 4.000F),
                PartPose.offsetAndRotation(0.000F, 15.000F, -3.500F, 0.600F, 0.000F, 0.000F));
        PartDefinition head = neck.addOrReplaceChild("head", CubeListBuilder.create()
                        .texOffs(52, 0).addBox(-3.000F, -4.000F, -3.000F, 6.000F, 5.000F, 5.000F)
                        .texOffs(74, 0).addBox(-1.500F, -1.000F, -5.000F, 3.000F, 2.000F, 2.000F),
                PartPose.offsetAndRotation(0.000F, -4.000F, 0.000F, -0.600F, 0.000F, 0.000F));
        PartDefinition ear_right = head.addOrReplaceChild("ear_right", CubeListBuilder.create()
                        .texOffs(84, 0).addBox(-1.000F, -3.000F, -0.500F, 2.000F, 3.000F, 1.000F),
                PartPose.offsetAndRotation(-2.500F, -3.500F, 0.000F, 0.000F, 0.000F, -0.960F));
        PartDefinition ear_left = head.addOrReplaceChild("ear_left", CubeListBuilder.create()
                        .texOffs(90, 0).addBox(-1.000F, -3.000F, -0.500F, 2.000F, 3.000F, 1.000F),
                PartPose.offsetAndRotation(2.500F, -3.500F, 0.000F, 0.000F, 0.000F, 0.960F));
        PartDefinition antlers = head.addOrReplaceChild("antlers", CubeListBuilder.create()
                        .texOffs(96, 0).addBox(-2.000F, -2.500F, 0.000F, 1.000F, 3.000F, 1.000F)
                        .texOffs(100, 0).addBox(1.000F, -2.500F, 0.000F, 1.000F, 3.000F, 1.000F),
                PartPose.offsetAndRotation(0.000F, -4.000F, 0.000F, 0.000F, 0.000F, 0.000F));
        PartDefinition leg_fr = root.addOrReplaceChild("leg_fr", CubeListBuilder.create()
                        .texOffs(104, 0).addBox(-1.000F, 0.000F, -1.000F, 2.000F, 5.000F, 2.000F),
                PartPose.offsetAndRotation(-2.500F, 19.000F, -4.000F, 0.000F, 0.000F, 0.000F));
        PartDefinition leg_fl = root.addOrReplaceChild("leg_fl", CubeListBuilder.create()
                        .texOffs(112, 0).addBox(-1.000F, 0.000F, -1.000F, 2.000F, 5.000F, 2.000F),
                PartPose.offsetAndRotation(2.500F, 19.000F, -4.000F, 0.000F, 0.000F, 0.000F));
        PartDefinition leg_br = root.addOrReplaceChild("leg_br", CubeListBuilder.create()
                        .texOffs(120, 0).addBox(-1.000F, 0.000F, -1.000F, 2.000F, 5.000F, 2.000F),
                PartPose.offsetAndRotation(-2.500F, 19.000F, 4.000F, 0.000F, 0.000F, 0.000F));
        PartDefinition leg_bl = root.addOrReplaceChild("leg_bl", CubeListBuilder.create()
                        .texOffs(0, 18).addBox(-1.000F, 0.000F, -1.000F, 2.000F, 5.000F, 2.000F),
                PartPose.offsetAndRotation(2.500F, 19.000F, 4.000F, 0.000F, 0.000F, 0.000F));
        PartDefinition tail = root.addOrReplaceChild("tail", CubeListBuilder.create()
                        .texOffs(8, 18).addBox(-1.500F, 0.000F, -0.500F, 3.000F, 2.000F, 2.000F),
                PartPose.offsetAndRotation(0.000F, 13.000F, 5.500F, 0.524F, 0.000F, 0.000F));
        return LayerDefinition.create(mesh, 128, 32);
    }
}
