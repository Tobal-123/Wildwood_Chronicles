package com.tobalstudio.wildwood.client;

import com.tobalstudio.wildwood.myth.SeaMonster;
import net.minecraft.client.model.HierarchicalModel;
import net.minecraft.client.model.geom.ModelPart;
import net.minecraft.client.model.geom.PartPose;
import net.minecraft.client.model.geom.builders.CubeDeformation;
import net.minecraft.client.model.geom.builders.CubeListBuilder;
import net.minecraft.client.model.geom.builders.LayerDefinition;
import net.minecraft.client.model.geom.builders.MeshDefinition;
import net.minecraft.client.model.geom.builders.PartDefinition;
import net.minecraft.util.Mth;

/** Scylla: a mound with six necks. Charybdis: a toothed maw inside a turning ring. */
public class SeaModel<T extends SeaMonster> extends HierarchicalModel<T> {
    private final ModelPart root;
    private final boolean scylla;

    public SeaModel(ModelPart root, boolean scylla) {
        this.root = root;
        this.scylla = scylla;
    }

    public static LayerDefinition createScylla() {
        MeshDefinition mesh = new MeshDefinition();
        PartDefinition root = mesh.getRoot();
        root.addOrReplaceChild("body", CubeListBuilder.create().texOffs(0, 0)
                .addBox(-12.0F, -16.0F, -12.0F, 24.0F, 16.0F, 24.0F), PartPose.offset(0.0F, 24.0F, 0.0F));
        for (int i = 0; i < 6; i++) {
            float angle = i * Mth.TWO_PI / 6.0F;
            PartDefinition neck = root.addOrReplaceChild("neck" + i, CubeListBuilder.create().texOffs(0, 40)
                    .addBox(-2.5F, -16.0F, -2.5F, 5.0F, 16.0F, 5.0F),
                    PartPose.offsetAndRotation(Mth.sin(angle) * 8.0F, 10.0F, Mth.cos(angle) * 8.0F,
                            0.0F, angle + Mth.PI, 0.0F));
            PartDefinition upper = neck.addOrReplaceChild("upper", CubeListBuilder.create().texOffs(20, 40)
                    .addBox(-2.0F, -15.0F, -2.0F, 4.0F, 15.0F, 4.0F), PartPose.offset(0.0F, -15.0F, 0.0F));
            upper.addOrReplaceChild("head", CubeListBuilder.create()
                    .texOffs(36, 40).addBox(-4.0F, -5.0F, -8.0F, 8.0F, 6.0F, 10.0F)
                    .texOffs(72, 40).addBox(-3.5F, 1.0F, -8.0F, 7.0F, 2.0F, 8.0F), PartPose.offset(0.0F, -14.0F, 0.0F));
        }

        PartDefinition mujer = root.addOrReplaceChild("mujer", CubeListBuilder.create().texOffs(0, 62).addBox(-4.0F, -24.0F, -2.5F, 8.0F, 24.0F, 5.0F, new CubeDeformation(0.0F))
		.texOffs(27, 62).addBox(-3.0F, -32.0F, -2.0F, 6.0F, 8.0F, 4.0F, new CubeDeformation(0.0F)), PartPose.offset(0.0F, 8.0F, 0.0F));

		PartDefinition dorso = mujer.addOrReplaceChild("dorso", CubeListBuilder.create().texOffs(48, 62).addBox(-4.0F, -20.0F, -2.0F, 8.0F, 12.0F, 4.0F, new CubeDeformation(0.0F)), PartPose.offset(0.0F, -24.0F, 0.0F));

		PartDefinition cabeza_mujer = dorso.addOrReplaceChild("cabeza_mujer", CubeListBuilder.create().texOffs(73, 62).addBox(-1.5F, -1.0F, -1.5F, 3.0F, 2.0F, 3.0F, new CubeDeformation(0.0F))
		.texOffs(86, 62).addBox(-4.0F, -9.0F, -4.0F, 8.0F, 8.0F, 8.0F, new CubeDeformation(0.0F))
		.texOffs(0, 92).addBox(-4.5F, -10.0F, -4.5F, 9.0F, 2.0F, 9.0F, new CubeDeformation(0.0F))
		.texOffs(37, 92).addBox(-4.5F, -8.0F, 3.0F, 9.0F, 14.0F, 2.0F, new CubeDeformation(0.0F))
		.texOffs(60, 92).addBox(3.5F, -8.0F, -1.0F, 1.0F, 9.0F, 4.0F, new CubeDeformation(0.0F))
		.texOffs(71, 92).addBox(-4.5F, -8.0F, -1.0F, 1.0F, 9.0F, 4.0F, new CubeDeformation(0.0F)), PartPose.offset(0.0F, -21.0F, 0.0F));

		PartDefinition brazo_izq = dorso.addOrReplaceChild("brazo_izq", CubeListBuilder.create().texOffs(82, 92).addBox(-2.0F, -1.0F, -1.5F, 3.0F, 14.0F, 3.0F, new CubeDeformation(0.0F)), PartPose.offset(-5.0F, -18.0F, 0.0F));

		PartDefinition brazo_der = dorso.addOrReplaceChild("brazo_der", CubeListBuilder.create().texOffs(95, 92).addBox(-1.0F, -1.0F, -1.5F, 3.0F, 14.0F, 3.0F, new CubeDeformation(0.0F)), PartPose.offset(5.0F, -18.0F, 0.0F));

        return LayerDefinition.create(mesh, 128, 128);
    }

    public static LayerDefinition createCharybdis() {
        MeshDefinition mesh = new MeshDefinition();
        PartDefinition root = mesh.getRoot();
        root.addOrReplaceChild("body", CubeListBuilder.create().texOffs(0, 0)
                .addBox(-12.0F, -8.0F, -12.0F, 24.0F, 8.0F, 24.0F), PartPose.offset(0.0F, 24.0F, 0.0F));
        PartDefinition ring = root.addOrReplaceChild("ring", CubeListBuilder.create(), PartPose.offset(0.0F, 16.0F, 0.0F));
        for (int i = 0; i < 12; i++) {
            float angle = i * Mth.TWO_PI / 12.0F;
            ring.addOrReplaceChild("tooth" + i, CubeListBuilder.create()
                    .texOffs(0, 64).addBox(-2.0F, -12.0F, -2.0F, 4.0F, 12.0F, 4.0F),
                    PartPose.offsetAndRotation(Mth.sin(angle) * 11.0F, 0.0F, Mth.cos(angle) * 11.0F,
                            0.45F, angle, 0.0F));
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
        if (!scylla) {
            ModelPart ring = root.getChild("ring");
            ring.yRot = age * (entity.isSpecial() ? 0.25F : 0.03F);
            ring.y += entity.isSpecial() ? 0.0F : -6.0F; // the maw rises when it is open to attack
            root.getChild("body").y += entity.isSpecial() ? 0.0F : -6.0F;
            return;
        }
        for (int i = 0; i < 6; i++) {
            ModelPart neck = root.getChild("neck" + i);
            ModelPart upper = neck.getChild("upper");
            boolean strikes = entity.isSpecial() && i % 2 == 0;
            neck.xRot = strikes ? 1.1F : 0.45F + Mth.sin(age * 0.05F + i) * 0.15F;
            upper.xRot = strikes ? 0.5F : -0.6F + Mth.sin(age * 0.08F + i * 2) * 0.2F;
            upper.getChild("head").xRot = strikes ? -0.5F : 0.2F;
        }
    }
}
