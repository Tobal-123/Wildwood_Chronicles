package com.tobalstudio.wildwood.client;

import com.tobalstudio.wildwood.entity.SpeciesAnimal;
import net.minecraft.client.model.HierarchicalModel;
import net.minecraft.client.model.geom.ModelPart;
import net.minecraft.util.Mth;

public class BirdModel extends HierarchicalModel<SpeciesAnimal> {
    private final ModelPart root, head, wingLeft, wingRight, legLeft, legRight, tail;

    public BirdModel(ModelPart root) {
        this.root = root;
        head = root.getChild("head");
        wingLeft = root.getChild("wing_left");
        wingRight = root.getChild("wing_right");
        legLeft = root.getChild("leg_left");
        legRight = root.getChild("leg_right");
        tail = root.getChild("tail");
    }

    @Override
    public ModelPart root() {
        return root;
    }

    @Override
    public void setupAnim(SpeciesAnimal bird, float limbSwing, float limbSwingAmount, float age, float headYaw, float headPitch) {
        root.getAllParts().forEach(ModelPart::resetPose);
        head.yRot = headYaw * Mth.DEG_TO_RAD * 0.7F;
        head.xRot = headPitch * Mth.DEG_TO_RAD;
        tail.xRot += Mth.sin(age * 0.15F) * 0.08F;
        if (!bird.onGround()) {
            float flap = 1.3F + Mth.sin(age * 1.4F) * 0.9F;
            wingLeft.zRot = -flap;
            wingRight.zRot = flap;
            legLeft.xRot = legRight.xRot = 0.9F;
        } else {
            float peck = bird.getGrazeAmount(age - bird.tickCount);
            head.xRot += peck * (0.8F + Mth.sin(age * 0.9F) * 0.5F);
            legLeft.xRot = Mth.cos(limbSwing * 1.2F) * limbSwingAmount;
            legRight.xRot = -legLeft.xRot;
        }
    }
}
