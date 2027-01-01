package com.tobalstudio.wildwood.client;

import com.tobalstudio.wildwood.myth.Minotaur;
import net.minecraft.client.model.HierarchicalModel;
import net.minecraft.client.model.geom.ModelPart;
import net.minecraft.client.model.geom.PartPose;
import net.minecraft.client.model.geom.builders.CubeDeformation;
import net.minecraft.client.model.geom.builders.CubeListBuilder;
import net.minecraft.client.model.geom.builders.LayerDefinition;
import net.minecraft.client.model.geom.builders.MeshDefinition;
import net.minecraft.client.model.geom.builders.PartDefinition;
import net.minecraft.util.Mth;

/** Broad-shouldered man with a bull's head, horns and hooves. */
public class MinotaurModel extends HierarchicalModel<Minotaur> {
    private final ModelPart root;
    private final ModelPart head;
    private final ModelPart body;
    private final ModelPart rightArm;
    private final ModelPart leftArm;
    private final ModelPart rightLeg;
    private final ModelPart leftLeg;

    public MinotaurModel(ModelPart root) {
        this.root = root;
        this.head = root.getChild("head");
        this.body = root.getChild("body");
        this.rightArm = root.getChild("right_arm");
        this.leftArm = root.getChild("left_arm");
        this.rightLeg = root.getChild("right_leg");
        this.leftLeg = root.getChild("left_leg");
    }

    public static LayerDefinition createLayer() {
		MeshDefinition meshdefinition = new MeshDefinition();
		PartDefinition partdefinition = meshdefinition.getRoot();

		PartDefinition head = partdefinition.addOrReplaceChild("head", CubeListBuilder.create().texOffs(0, 0).addBox(-5.0F, -9.0F, -7.0F, 10.0F, 10.0F, 9.0F, new CubeDeformation(0.0F))
		.texOffs(38, 0).addBox(-3.0F, -3.0F, -11.0F, 6.0F, 3.0F, 4.0F, new CubeDeformation(0.0F)), PartPose.offset(0.0F, -8.0F, -2.0F));

		PartDefinition horns = head.addOrReplaceChild("horns", CubeListBuilder.create().texOffs(58, 0).addBox(-11.0F, -8.0F, -4.0F, 6.0F, 2.0F, 2.0F, new CubeDeformation(0.0F))
		.texOffs(58, 0).addBox(-11.0F, -12.0F, -4.0F, 2.0F, 4.0F, 2.0F, new CubeDeformation(0.0F))
		.texOffs(58, 0).addBox(5.0F, -8.0F, -4.0F, 6.0F, 2.0F, 2.0F, new CubeDeformation(0.0F))
		.texOffs(58, 0).addBox(9.0F, -12.0F, -4.0F, 2.0F, 4.0F, 2.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, 0.0F, 2.0F, 0.3054F, 0.0F, 0.0F));

		PartDefinition body = partdefinition.addOrReplaceChild("body", CubeListBuilder.create().texOffs(0, 20).addBox(-8.0F, 0.0F, -5.0F, 16.0F, 12.0F, 9.0F, new CubeDeformation(0.0F))
		.texOffs(0, 42).addBox(-5.0F, 12.0F, -3.0F, 10.0F, 5.0F, 6.0F, new CubeDeformation(0.0F)), PartPose.offset(0.0F, -8.0F, 0.0F));

		PartDefinition right_arm = partdefinition.addOrReplaceChild("right_arm", CubeListBuilder.create().texOffs(52, 20).addBox(-5.0F, -2.0F, -3.0F, 5.0F, 20.0F, 6.0F, new CubeDeformation(0.0F)), PartPose.offset(-8.0F, -6.0F, 0.0F));

		PartDefinition left_arm = partdefinition.addOrReplaceChild("left_arm", CubeListBuilder.create().texOffs(52, 20).mirror().addBox(0.0F, -2.0F, -3.0F, 5.0F, 20.0F, 6.0F, new CubeDeformation(0.0F)).mirror(false), PartPose.offset(8.0F, -6.0F, 0.0F));

		PartDefinition right_leg = partdefinition.addOrReplaceChild("right_leg", CubeListBuilder.create().texOffs(32, 46).addBox(-3.0F, 0.0F, -3.0F, 6.0F, 15.0F, 6.0F, new CubeDeformation(0.0F)), PartPose.offset(-4.0F, 9.0F, 0.0F));

		PartDefinition left_leg = partdefinition.addOrReplaceChild("left_leg", CubeListBuilder.create().texOffs(32, 46).mirror().addBox(-3.0F, 0.0F, -3.0F, 6.0F, 15.0F, 6.0F, new CubeDeformation(0.0F)).mirror(false), PartPose.offset(4.0F, 9.0F, 0.0F));

		PartDefinition Tail = partdefinition.addOrReplaceChild("Tail", CubeListBuilder.create(), PartPose.offset(0.0F, -8.0F, 0.0F));

		PartDefinition cube_r1 = Tail.addOrReplaceChild("cube_r1", CubeListBuilder.create().texOffs(92, 28).addBox(-2.0F, -3.0F, -2.0F, 4.0F, 4.0F, 4.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, 20.0F, 9.0F, -0.6981F, 0.0F, 0.0F));

		PartDefinition Tail_r1 = Tail.addOrReplaceChild("Tail_r1", CubeListBuilder.create().texOffs(77, 6).addBox(-1.0F, -2.0F, -1.0F, 2.0F, 2.0F, 8.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, 16.0F, 3.0F, -0.48F, 0.0F, 0.0F));

		return LayerDefinition.create(meshdefinition, 128, 128);
    }

    @Override
    public ModelPart root() {
        return root;
    }

    @Override
    public void setupAnim(Minotaur entity, float limbSwing, float limbSwingAmount, float age,
                          float headYaw, float headPitch) {
        float charge = entity.isCharging() ? 1.0F : 0.0F;
        head.yRot = headYaw * Mth.DEG_TO_RAD;
        head.xRot = headPitch * Mth.DEG_TO_RAD + charge * 0.6F;
        body.xRot = charge * 0.2F + Mth.sin(age * 0.08F) * 0.02F;
        rightLeg.xRot = Mth.cos(limbSwing * 0.6662F) * limbSwingAmount;
        leftLeg.xRot = Mth.cos(limbSwing * 0.6662F + Mth.PI) * limbSwingAmount;
        rightArm.xRot = leftLeg.xRot * 0.8F + charge * 0.5F;
        leftArm.xRot = rightLeg.xRot * 0.8F + charge * 0.5F;
        rightArm.zRot = 0.08F;
        leftArm.zRot = -0.08F;
        if (attackTime > 0.0F) {
            float swing = Mth.sin(attackTime * Mth.PI) * 2.0F;
            rightArm.xRot -= swing;
            leftArm.xRot -= swing;
        }
    }
}
