package com.tobalstudio.wildwood.client;

import com.tobalstudio.wildwood.entity.WildwoodAnimal;
import net.minecraft.client.model.HierarchicalModel;
import net.minecraft.client.model.geom.ModelPart;
import net.minecraft.client.model.geom.PartPose;
import net.minecraft.client.model.geom.builders.*;
import net.minecraft.util.Mth;
import java.util.ArrayList;
import java.util.List;
import java.util.NoSuchElementException;

public class CervidModel<T extends WildwoodAnimal> extends HierarchicalModel<T> {
    private final ModelPart root, body, neck, head, tail, antlers, earLeft, earRight;
    private final ModelPart[] legs;
    private final List<ModelPart> costume = new ArrayList<>(); // easter egg, red deer only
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
        for (String name : new String[] {"glasses"}) {
            addCostume(head, name);
        }
        addCostume(neck, "scarf");
        addCostume(neck, "scarf_end");
        // order matters for the walk cycle: diagonal pairs move together
        legs = new ModelPart[] {root.getChild("leg_fr"), root.getChild("leg_fl"),
                root.getChild("leg_br"), root.getChild("leg_bl")};
    }

    private void addCostume(ModelPart parent, String name) {
        try {
            costume.add(parent.getChild(name));
        } catch (NoSuchElementException ignored) {
            // other species do not have these parts
        }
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

        boolean flipendo = entity.hasCustomName() && entity.getName().getString().trim().equalsIgnoreCase("Flipendo");
        costume.forEach(part -> part.visible = flipendo);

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
        head.addOrReplaceChild("glasses", CubeListBuilder.create()
                        .texOffs(0, 64).addBox(-3.050F, -4.750F, -2.800F, 0.550F, 0.500F, 1.600F)
                        .texOffs(0, 64).addBox(-3.050F, -1.750F, -2.800F, 0.550F, 0.500F, 1.600F)
                        .texOffs(0, 64).addBox(-3.050F, -3.800F, -3.750F, 0.550F, 1.600F, 0.500F)
                        .texOffs(0, 64).addBox(-3.050F, -3.800F, -0.750F, 0.550F, 1.600F, 0.500F)
                        .texOffs(0, 64).addBox(-3.050F, -4.400F, -3.400F, 0.550F, 0.650F, 0.650F)
                        .texOffs(0, 64).addBox(-3.050F, -4.400F, -1.250F, 0.550F, 0.650F, 0.650F)
                        .texOffs(0, 64).addBox(-3.050F, -2.250F, -3.400F, 0.550F, 0.650F, 0.650F)
                        .texOffs(0, 64).addBox(-3.050F, -2.250F, -1.250F, 0.550F, 0.650F, 0.650F)
                        .texOffs(0, 64).addBox(-3.050F, -3.300F, -4.550F, 0.550F, 0.400F, 0.950F)
                        .texOffs(0, 64).addBox(-3.050F, -3.300F, -0.400F, 0.550F, 0.400F, 1.600F)
                        .texOffs(0, 64).addBox(2.500F, -4.750F, -2.800F, 0.550F, 0.500F, 1.600F)
                        .texOffs(0, 64).addBox(2.500F, -1.750F, -2.800F, 0.550F, 0.500F, 1.600F)
                        .texOffs(0, 64).addBox(2.500F, -3.800F, -3.750F, 0.550F, 1.600F, 0.500F)
                        .texOffs(0, 64).addBox(2.500F, -3.800F, -0.750F, 0.550F, 1.600F, 0.500F)
                        .texOffs(0, 64).addBox(2.500F, -4.400F, -3.400F, 0.550F, 0.650F, 0.650F)
                        .texOffs(0, 64).addBox(2.500F, -4.400F, -1.250F, 0.550F, 0.650F, 0.650F)
                        .texOffs(0, 64).addBox(2.500F, -2.250F, -3.400F, 0.550F, 0.650F, 0.650F)
                        .texOffs(0, 64).addBox(2.500F, -2.250F, -1.250F, 0.550F, 0.650F, 0.650F)
                        .texOffs(0, 64).addBox(2.500F, -3.300F, -4.550F, 0.550F, 0.400F, 0.950F)
                        .texOffs(0, 64).addBox(2.500F, -3.300F, -0.400F, 0.550F, 0.400F, 1.600F)
                        .texOffs(0, 64).addBox(-3.050F, -3.300F, -4.550F, 6.100F, 0.400F, 0.500F),
                PartPose.ZERO);
        neck.addOrReplaceChild("scarf", CubeListBuilder.create()
                        .texOffs(24, 64).addBox(-3.000F, -7.000F, -3.100F, 1.000F, 2.000F, 1.100F)
                        .texOffs(48, 64).addBox(-2.080F, -7.080F, -3.180F, 1.160F, 2.160F, 1.260F)
                        .texOffs(24, 64).addBox(-1.000F, -7.000F, -3.100F, 1.000F, 2.000F, 1.100F)
                        .texOffs(24, 64).addBox(0.000F, -7.000F, -3.100F, 1.000F, 2.000F, 1.100F)
                        .texOffs(48, 64).addBox(0.920F, -7.080F, -3.180F, 1.160F, 2.160F, 1.260F)
                        .texOffs(24, 64).addBox(2.000F, -7.000F, -3.100F, 1.000F, 2.000F, 1.100F)
                        .texOffs(24, 64).addBox(-3.000F, -7.000F, 2.000F, 1.000F, 2.000F, 1.100F)
                        .texOffs(48, 64).addBox(-2.080F, -7.080F, 1.920F, 1.160F, 2.160F, 1.260F)
                        .texOffs(24, 64).addBox(-1.000F, -7.000F, 2.000F, 1.000F, 2.000F, 1.100F)
                        .texOffs(24, 64).addBox(0.000F, -7.000F, 2.000F, 1.000F, 2.000F, 1.100F)
                        .texOffs(48, 64).addBox(0.920F, -7.080F, 1.920F, 1.160F, 2.160F, 1.260F)
                        .texOffs(24, 64).addBox(2.000F, -7.000F, 2.000F, 1.000F, 2.000F, 1.100F)
                        .texOffs(24, 64).addBox(-3.100F, -7.000F, -2.000F, 1.100F, 2.000F, 1.000F)
                        .texOffs(48, 64).addBox(-3.180F, -7.080F, -1.080F, 1.260F, 2.160F, 1.160F)
                        .texOffs(24, 64).addBox(-3.100F, -7.000F, 0.000F, 1.100F, 2.000F, 1.000F)
                        .texOffs(24, 64).addBox(-3.100F, -7.000F, 1.000F, 1.100F, 2.000F, 1.000F)
                        .texOffs(24, 64).addBox(2.000F, -7.000F, -2.000F, 1.100F, 2.000F, 1.000F)
                        .texOffs(48, 64).addBox(1.920F, -7.080F, -1.080F, 1.260F, 2.160F, 1.160F)
                        .texOffs(24, 64).addBox(2.000F, -7.000F, 0.000F, 1.100F, 2.000F, 1.000F)
                        .texOffs(24, 64).addBox(2.000F, -7.000F, 1.000F, 1.100F, 2.000F, 1.000F)
                        .texOffs(24, 64).addBox(-2.700F, -5.200F, -2.800F, 0.900F, 1.000F, 0.800F)
                        .texOffs(48, 64).addBox(-1.880F, -5.280F, -2.880F, 1.060F, 1.160F, 0.960F)
                        .texOffs(24, 64).addBox(-0.900F, -5.200F, -2.800F, 0.900F, 1.000F, 0.800F)
                        .texOffs(24, 64).addBox(-0.000F, -5.200F, -2.800F, 0.900F, 1.000F, 0.800F)
                        .texOffs(48, 64).addBox(0.820F, -5.280F, -2.880F, 1.060F, 1.160F, 0.960F)
                        .texOffs(24, 64).addBox(1.800F, -5.200F, -2.800F, 0.900F, 1.000F, 0.800F)
                        .texOffs(24, 64).addBox(-0.200F, -6.400F, -3.900F, 2.200F, 2.000F, 0.900F),
                PartPose.ZERO);
        neck.addOrReplaceChild("scarf_end", CubeListBuilder.create()
                        .texOffs(24, 64).addBox(-0.400F, -4.600F, -3.900F, 1.300F, 0.900F, 0.600F)
                        .texOffs(48, 64).addBox(-0.480F, -3.780F, -3.980F, 1.460F, 1.060F, 0.760F)
                        .texOffs(24, 64).addBox(-0.400F, -2.800F, -3.900F, 1.300F, 0.900F, 0.600F)
                        .texOffs(24, 64).addBox(-0.400F, -1.900F, -3.900F, 1.300F, 0.900F, 0.600F)
                        .texOffs(48, 64).addBox(-0.480F, -1.080F, -3.980F, 1.460F, 0.560F, 0.760F)
                        .texOffs(24, 64).addBox(-0.400F, -0.600F, -3.800F, 0.300F, 0.700F, 0.400F)
                        .texOffs(48, 64).addBox(0.100F, -0.600F, -3.800F, 0.300F, 0.700F, 0.400F)
                        .texOffs(24, 64).addBox(0.600F, -0.600F, -3.800F, 0.300F, 0.700F, 0.400F)
                        .texOffs(24, 64).addBox(1.000F, -4.600F, -4.300F, 1.300F, 0.900F, 0.600F)
                        .texOffs(48, 64).addBox(0.920F, -3.780F, -4.380F, 1.460F, 1.060F, 0.760F)
                        .texOffs(24, 64).addBox(1.000F, -2.800F, -4.300F, 1.300F, 0.900F, 0.600F)
                        .texOffs(24, 64).addBox(1.000F, -1.900F, -4.300F, 1.300F, 0.900F, 0.600F)
                        .texOffs(48, 64).addBox(0.920F, -1.080F, -4.380F, 1.460F, 1.060F, 0.760F)
                        .texOffs(24, 64).addBox(1.000F, -0.100F, -4.300F, 1.300F, 0.900F, 0.600F)
                        .texOffs(24, 64).addBox(1.000F, 0.800F, -4.300F, 1.300F, 0.100F, 0.600F)
                        .texOffs(24, 64).addBox(1.000F, 0.900F, -4.200F, 0.300F, 0.700F, 0.400F)
                        .texOffs(48, 64).addBox(1.500F, 0.900F, -4.200F, 0.300F, 0.700F, 0.400F)
                        .texOffs(24, 64).addBox(2.000F, 0.900F, -4.200F, 0.300F, 0.700F, 0.400F),
                PartPose.ZERO);
        return LayerDefinition.create(mesh, 128, 128);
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
