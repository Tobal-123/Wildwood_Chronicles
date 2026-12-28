package com.tobalstudio.wildwood.client;

import com.tobalstudio.wildwood.myth.MythBeast;
import net.minecraft.client.model.HierarchicalModel;
import net.minecraft.client.model.geom.ModelPart;
import net.minecraft.client.model.geom.PartPose;
import net.minecraft.client.model.geom.builders.CubeListBuilder;
import net.minecraft.client.model.geom.builders.LayerDefinition;
import net.minecraft.client.model.geom.builders.MeshDefinition;
import net.minecraft.client.model.geom.builders.PartDefinition;
import net.minecraft.util.Mth;

/** Lion-bodied base: the chimera adds a goat head and snake, the griffin a beak and wings. */
public class BeastModel<T extends MythBeast> extends HierarchicalModel<T> {
    private final ModelPart root;

    private final String kind;

    public BeastModel(ModelPart root, String kind) {
        this.root = root;
        this.kind = kind;
    }

    public static LayerDefinition create(String kind) {
        boolean chimera = kind.equals("chimera");
        boolean griffin = kind.equals("griffin");
        MeshDefinition mesh = new MeshDefinition();
        PartDefinition root = mesh.getRoot();
        root.addOrReplaceChild("body", CubeListBuilder.create().texOffs(0, 0)
                .addBox(-6.0F, -5.0F, -10.0F, 12.0F, 11.0F, 20.0F), PartPose.offset(0.0F, 8.0F, 0.0F));
        CubeListBuilder face = CubeListBuilder.create().texOffs(64, 0).addBox(-4.5F, -6.0F, -9.0F, 9.0F, 9.0F, 9.0F);
        if (!kind.equals("manticore")) { // the manticore has a flat human face
            face.texOffs(100, 0).addBox(-2.5F, -1.0F, -13.0F, 5.0F, 4.0F, 4.0F);
        }
        PartDefinition head = root.addOrReplaceChild("head", face, PartPose.offset(0.0F, 4.0F, -10.0F));
        head.addOrReplaceChild("mane", CubeListBuilder.create().texOffs(0, 32)
                .addBox(-6.5F, -8.0F, -4.0F, 13.0F, 13.0F, 5.0F), PartPose.ZERO);
        float[][] legs = {{-4.0F, -7.0F}, {4.0F, -7.0F}, {-4.0F, 7.0F}, {4.0F, 7.0F}};
        for (int i = 0; i < 4; i++) {
            root.addOrReplaceChild("leg" + i, CubeListBuilder.create().texOffs(36, 32)
                    .addBox(-2.0F, 0.0F, -2.0F, 4.0F, 11.0F, 4.0F), PartPose.offset(legs[i][0], 13.0F, legs[i][1]));
        }
        PartDefinition tail = root.addOrReplaceChild("tail", CubeListBuilder.create().texOffs(0, 52)
                .addBox(-1.5F, -1.5F, 0.0F, 3.0F, 3.0F, 14.0F),
                PartPose.offsetAndRotation(0.0F, 6.0F, 10.0F, 0.5F, 0.0F, 0.0F));
        tail.addOrReplaceChild("tip", CubeListBuilder.create().texOffs(34, 52)
                .addBox(-2.5F, -2.5F, 0.0F, 5.0F, 5.0F, 5.0F), PartPose.offset(0.0F, 0.0F, 14.0F));
        if (chimera) {
            PartDefinition goat = root.addOrReplaceChild("goat", CubeListBuilder.create().texOffs(54, 52)
                    .addBox(-3.0F, -9.0F, -5.0F, 6.0F, 7.0F, 7.0F), PartPose.offset(0.0F, 3.0F, 0.0F));
            goat.addOrReplaceChild("horns", CubeListBuilder.create()
                    .texOffs(80, 52).addBox(-3.0F, -15.0F, -1.0F, 2.0F, 6.0F, 2.0F)
                    .texOffs(80, 52).addBox(1.0F, -15.0F, -1.0F, 2.0F, 6.0F, 2.0F), PartPose.ZERO);
        }
        if (griffin) {
            root.addOrReplaceChild("right_wing", CubeListBuilder.create().texOffs(52, 32)
                    .addBox(-18.0F, 0.0F, -4.0F, 18.0F, 1.0F, 10.0F), PartPose.offset(-6.0F, 4.0F, -3.0F));
            root.addOrReplaceChild("left_wing", CubeListBuilder.create().texOffs(52, 32).mirror()
                    .addBox(0.0F, 0.0F, -4.0F, 18.0F, 1.0F, 10.0F), PartPose.offset(6.0F, 4.0F, -3.0F));
        }
        return LayerDefinition.create(mesh, 128, 128);
    }

    @Override
    public ModelPart root() {
        return root;
    }

    @Override
    public void setupAnim(T entity, float swing, float amount, float age, float headYaw, float headPitch) {
        root.getAllParts().forEach(ModelPart::resetPose);
        boolean special = entity.isSpecial();
        ModelPart head = root.getChild("head");
        head.yRot = headYaw * Mth.DEG_TO_RAD;
        head.xRot = headPitch * Mth.DEG_TO_RAD - (special ? 0.25F : 0.0F);
        for (int i = 0; i < 4; i++) {
            float phase = i == 0 || i == 3 ? 0.0F : Mth.PI;
            root.getChild("leg" + i).xRot = Mth.cos(swing * 0.6662F + phase) * amount;
        }
        if (attackTime > 0.0F) {
            root.getChild("leg0").xRot -= Mth.sin(attackTime * Mth.PI) * 1.4F;
        }
        ModelPart tail = root.getChild("tail");
        tail.yRot = Mth.sin(age * 0.12F) * 0.35F;
        if (special) {
            tail.xRot = 1.2F; // raised over the back
        }
        if (kind.equals("chimera")) {
            root.getChild("goat").yRot = Mth.sin(age * 0.07F) * 0.4F;
        }
        if (kind.equals("griffin")) {
            boolean flying = special || !entity.onGround();
            float flap = flying ? Mth.sin(age * 0.7F) * 0.8F : 1.2F; // folded down on the ground
            root.getChild("right_wing").zRot = flying ? flap : -flap;
            root.getChild("left_wing").zRot = flying ? -flap : flap;
        }
    }
}
