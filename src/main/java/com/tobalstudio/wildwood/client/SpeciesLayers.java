package com.tobalstudio.wildwood.client;

import com.tobalstudio.wildwood.entity.Species;
import net.minecraft.client.model.geom.PartPose;
import net.minecraft.client.model.geom.builders.*;

/** Generated geometry, one method per species. */
final class SpeciesLayers {
    static LayerDefinition create(Species species) {
        return switch (species) {
            case MARTEN -> createMarten();
            case BADGER -> createBadger();
            case RED_SQUIRREL -> createRedSquirrel();
            case IRISH_STOAT -> createIrishStoat();
            case OTTER -> createOtter();
            case HEDGEHOG -> createHedgehog();
            case CULPEO -> createCulpeo();
            case CHILLA -> createChilla();
            case DARWINS_FOX -> createDarwinsFox();
            case HUEMUL -> createHuemul();
            case GUIGNA -> createGuigna();
            case MONITO_DEL_MONTE -> createMonitoDelMonte();
            case GUANACO -> createGuanaco();
            case VICUNA -> createVicuna();
            case VISCACHA -> createViscacha();
            case DEGU -> createDegu();
            case CHUNGUNGO -> createChungungo();
            case DARWINS_FROG -> createDarwinsFrog();
            case EMERALD_FROG -> createEmeraldFrog();
            case FOUR_EYED_FROG -> createFourEyedFrog();
            case ROBIN -> createRobin();
            case WREN -> createWren();
            case BLACKBIRD -> createBlackbird();
            case EURASIAN_JAY -> createEurasianJay();
            case BARN_OWL -> createBarnOwl();
            case WOODPECKER -> createWoodpecker();
            case CHUCAO -> createChucao();
            case HUET_HUET -> createHuetHuet();
            case MAGELLANIC_WOODPECKER -> createMagellanicWoodpecker();
            case IBIS -> createIbis();
            case QUELTEHUE -> createQueltehue();
            case CACHANA -> createCachana();
            case CONDOR -> createCondor();
        };
    }

    public static LayerDefinition createMarten() {
        MeshDefinition mesh = new MeshDefinition();
        PartDefinition root = mesh.getRoot();
        PartDefinition body = root.addOrReplaceChild("body", CubeListBuilder.create()
                        .texOffs(0, 0).addBox(-2.000F, 0.000F, -5.000F, 4.000F, 4.000F, 10.000F),
                PartPose.offsetAndRotation(0.000F, 17.000F, 0.000F, 0.000F, 0.000F, 0.000F));
        PartDefinition neck = root.addOrReplaceChild("neck", CubeListBuilder.create()
                        .texOffs(28, 0).addBox(-1.500F, -2.000F, -1.500F, 3.000F, 4.000F, 3.000F),
                PartPose.offsetAndRotation(0.000F, 20.000F, -3.000F, 0.550F, 0.000F, 0.000F));
        PartDefinition head = neck.addOrReplaceChild("head", CubeListBuilder.create()
                        .texOffs(40, 0).addBox(-2.000F, -3.000F, -2.000F, 4.000F, 4.000F, 4.000F)
                        .texOffs(56, 0).addBox(-1.500F, 0.000F, -4.000F, 3.000F, 1.000F, 2.000F),
                PartPose.offsetAndRotation(0.000F, -2.000F, 0.000F, -0.550F, 0.000F, 0.000F));
        PartDefinition ear_right = head.addOrReplaceChild("ear_right", CubeListBuilder.create()
                        .texOffs(66, 0).addBox(-1.000F, -2.000F, -0.500F, 2.000F, 2.000F, 1.000F),
                PartPose.offsetAndRotation(-1.500F, -2.500F, 0.000F, 0.000F, 0.000F, -0.960F));
        PartDefinition ear_left = head.addOrReplaceChild("ear_left", CubeListBuilder.create()
                        .texOffs(72, 0).addBox(-1.000F, -2.000F, -0.500F, 2.000F, 2.000F, 1.000F),
                PartPose.offsetAndRotation(1.500F, -2.500F, 0.000F, 0.000F, 0.000F, 0.960F));
        PartDefinition antlers = head.addOrReplaceChild("antlers", CubeListBuilder.create(),
                PartPose.offsetAndRotation(0.000F, -3.000F, 0.000F, 0.000F, 0.000F, 0.000F));
        PartDefinition leg_fr = root.addOrReplaceChild("leg_fr", CubeListBuilder.create()
                        .texOffs(78, 0).addBox(-1.000F, 0.000F, -1.000F, 2.000F, 3.000F, 2.000F),
                PartPose.offsetAndRotation(-1.000F, 21.000F, -3.500F, 0.000F, 0.000F, 0.000F));
        PartDefinition leg_fl = root.addOrReplaceChild("leg_fl", CubeListBuilder.create()
                        .texOffs(86, 0).addBox(-1.000F, 0.000F, -1.000F, 2.000F, 3.000F, 2.000F),
                PartPose.offsetAndRotation(1.000F, 21.000F, -3.500F, 0.000F, 0.000F, 0.000F));
        PartDefinition leg_br = root.addOrReplaceChild("leg_br", CubeListBuilder.create()
                        .texOffs(94, 0).addBox(-1.000F, 0.000F, -1.000F, 2.000F, 3.000F, 2.000F),
                PartPose.offsetAndRotation(-1.000F, 21.000F, 3.500F, 0.000F, 0.000F, 0.000F));
        PartDefinition leg_bl = root.addOrReplaceChild("leg_bl", CubeListBuilder.create()
                        .texOffs(102, 0).addBox(-1.000F, 0.000F, -1.000F, 2.000F, 3.000F, 2.000F),
                PartPose.offsetAndRotation(1.000F, 21.000F, 3.500F, 0.000F, 0.000F, 0.000F));
        PartDefinition tail = root.addOrReplaceChild("tail", CubeListBuilder.create()
                        .texOffs(110, 0).addBox(-1.500F, 0.000F, -0.500F, 3.000F, 8.000F, 2.000F),
                PartPose.offsetAndRotation(0.000F, 18.000F, 5.000F, 1.047F, 0.000F, 0.000F));
        return LayerDefinition.create(mesh, 128, 32);
    }

    public static LayerDefinition createBadger() {
        MeshDefinition mesh = new MeshDefinition();
        PartDefinition root = mesh.getRoot();
        PartDefinition body = root.addOrReplaceChild("body", CubeListBuilder.create()
                        .texOffs(0, 0).addBox(-3.500F, 0.000F, -5.500F, 7.000F, 6.000F, 11.000F),
                PartPose.offsetAndRotation(0.000F, 15.000F, 0.000F, 0.000F, 0.000F, 0.000F));
        PartDefinition neck = root.addOrReplaceChild("neck", CubeListBuilder.create()
                        .texOffs(36, 0).addBox(-2.500F, -2.000F, -2.500F, 5.000F, 4.000F, 5.000F),
                PartPose.offsetAndRotation(0.000F, 18.000F, -3.500F, 0.550F, 0.000F, 0.000F));
        PartDefinition head = neck.addOrReplaceChild("head", CubeListBuilder.create()
                        .texOffs(56, 0).addBox(-2.500F, -4.000F, -3.000F, 5.000F, 5.000F, 5.000F)
                        .texOffs(76, 0).addBox(-1.500F, -1.000F, -6.000F, 3.000F, 2.000F, 3.000F),
                PartPose.offsetAndRotation(0.000F, -2.000F, 0.000F, -0.550F, 0.000F, 0.000F));
        PartDefinition ear_right = head.addOrReplaceChild("ear_right", CubeListBuilder.create()
                        .texOffs(88, 0).addBox(-1.000F, -2.000F, -0.500F, 2.000F, 2.000F, 1.000F),
                PartPose.offsetAndRotation(-2.000F, -3.500F, 0.000F, 0.000F, 0.000F, -0.960F));
        PartDefinition ear_left = head.addOrReplaceChild("ear_left", CubeListBuilder.create()
                        .texOffs(94, 0).addBox(-1.000F, -2.000F, -0.500F, 2.000F, 2.000F, 1.000F),
                PartPose.offsetAndRotation(2.000F, -3.500F, 0.000F, 0.000F, 0.000F, 0.960F));
        PartDefinition antlers = head.addOrReplaceChild("antlers", CubeListBuilder.create(),
                PartPose.offsetAndRotation(0.000F, -4.000F, 0.000F, 0.000F, 0.000F, 0.000F));
        PartDefinition leg_fr = root.addOrReplaceChild("leg_fr", CubeListBuilder.create()
                        .texOffs(100, 0).addBox(-1.000F, 0.000F, -1.000F, 2.000F, 3.000F, 2.000F),
                PartPose.offsetAndRotation(-2.500F, 21.000F, -4.000F, 0.000F, 0.000F, 0.000F));
        PartDefinition leg_fl = root.addOrReplaceChild("leg_fl", CubeListBuilder.create()
                        .texOffs(108, 0).addBox(-1.000F, 0.000F, -1.000F, 2.000F, 3.000F, 2.000F),
                PartPose.offsetAndRotation(2.500F, 21.000F, -4.000F, 0.000F, 0.000F, 0.000F));
        PartDefinition leg_br = root.addOrReplaceChild("leg_br", CubeListBuilder.create()
                        .texOffs(116, 0).addBox(-1.000F, 0.000F, -1.000F, 2.000F, 3.000F, 2.000F),
                PartPose.offsetAndRotation(-2.500F, 21.000F, 4.000F, 0.000F, 0.000F, 0.000F));
        PartDefinition leg_bl = root.addOrReplaceChild("leg_bl", CubeListBuilder.create()
                        .texOffs(0, 17).addBox(-1.000F, 0.000F, -1.000F, 2.000F, 3.000F, 2.000F),
                PartPose.offsetAndRotation(2.500F, 21.000F, 4.000F, 0.000F, 0.000F, 0.000F));
        PartDefinition tail = root.addOrReplaceChild("tail", CubeListBuilder.create()
                        .texOffs(8, 17).addBox(-1.500F, 0.000F, -0.500F, 3.000F, 4.000F, 2.000F),
                PartPose.offsetAndRotation(0.000F, 16.000F, 5.500F, 0.873F, 0.000F, 0.000F));
        return LayerDefinition.create(mesh, 128, 32);
    }

    public static LayerDefinition createRedSquirrel() {
        MeshDefinition mesh = new MeshDefinition();
        PartDefinition root = mesh.getRoot();
        PartDefinition body = root.addOrReplaceChild("body", CubeListBuilder.create()
                        .texOffs(0, 0).addBox(-1.500F, 0.000F, -2.500F, 3.000F, 3.000F, 5.000F),
                PartPose.offsetAndRotation(0.000F, 19.000F, 0.000F, 0.000F, 0.000F, 0.000F));
        PartDefinition neck = root.addOrReplaceChild("neck", CubeListBuilder.create()
                        .texOffs(16, 0).addBox(-1.000F, -1.000F, -1.000F, 2.000F, 3.000F, 2.000F),
                PartPose.offsetAndRotation(0.000F, 22.000F, -0.500F, 0.550F, 0.000F, 0.000F));
        PartDefinition head = neck.addOrReplaceChild("head", CubeListBuilder.create()
                        .texOffs(24, 0).addBox(-2.000F, -3.000F, -2.000F, 4.000F, 4.000F, 4.000F)
                        .texOffs(40, 0).addBox(-1.500F, 0.000F, -3.000F, 3.000F, 1.000F, 1.000F),
                PartPose.offsetAndRotation(0.000F, -1.000F, 0.000F, -0.550F, 0.000F, 0.000F));
        PartDefinition ear_right = head.addOrReplaceChild("ear_right", CubeListBuilder.create()
                        .texOffs(48, 0).addBox(-1.000F, -3.000F, -0.500F, 2.000F, 3.000F, 1.000F),
                PartPose.offsetAndRotation(-1.500F, -2.500F, 0.000F, 0.000F, 0.000F, -0.960F));
        PartDefinition ear_left = head.addOrReplaceChild("ear_left", CubeListBuilder.create()
                        .texOffs(54, 0).addBox(-1.000F, -3.000F, -0.500F, 2.000F, 3.000F, 1.000F),
                PartPose.offsetAndRotation(1.500F, -2.500F, 0.000F, 0.000F, 0.000F, 0.960F));
        PartDefinition antlers = head.addOrReplaceChild("antlers", CubeListBuilder.create(),
                PartPose.offsetAndRotation(0.000F, -3.000F, 0.000F, 0.000F, 0.000F, 0.000F));
        PartDefinition leg_fr = root.addOrReplaceChild("leg_fr", CubeListBuilder.create()
                        .texOffs(60, 0).addBox(-0.500F, 0.000F, -0.500F, 1.000F, 2.000F, 1.000F),
                PartPose.offsetAndRotation(-1.000F, 22.000F, -1.500F, 0.000F, 0.000F, 0.000F));
        PartDefinition leg_fl = root.addOrReplaceChild("leg_fl", CubeListBuilder.create()
                        .texOffs(64, 0).addBox(-0.500F, 0.000F, -0.500F, 1.000F, 2.000F, 1.000F),
                PartPose.offsetAndRotation(1.000F, 22.000F, -1.500F, 0.000F, 0.000F, 0.000F));
        PartDefinition leg_br = root.addOrReplaceChild("leg_br", CubeListBuilder.create()
                        .texOffs(68, 0).addBox(-0.500F, 0.000F, -0.500F, 1.000F, 2.000F, 1.000F),
                PartPose.offsetAndRotation(-1.000F, 22.000F, 1.500F, 0.000F, 0.000F, 0.000F));
        PartDefinition leg_bl = root.addOrReplaceChild("leg_bl", CubeListBuilder.create()
                        .texOffs(72, 0).addBox(-0.500F, 0.000F, -0.500F, 1.000F, 2.000F, 1.000F),
                PartPose.offsetAndRotation(1.000F, 22.000F, 1.500F, 0.000F, 0.000F, 0.000F));
        PartDefinition tail = root.addOrReplaceChild("tail", CubeListBuilder.create()
                        .texOffs(76, 0).addBox(-2.000F, 0.000F, -0.500F, 4.000F, 9.000F, 2.000F),
                PartPose.offsetAndRotation(0.000F, 20.000F, 2.500F, 2.618F, 0.000F, 0.000F));
        return LayerDefinition.create(mesh, 128, 32);
    }

    public static LayerDefinition createIrishStoat() {
        MeshDefinition mesh = new MeshDefinition();
        PartDefinition root = mesh.getRoot();
        PartDefinition body = root.addOrReplaceChild("body", CubeListBuilder.create()
                        .texOffs(0, 0).addBox(-1.500F, 0.000F, -4.500F, 3.000F, 3.000F, 9.000F),
                PartPose.offsetAndRotation(0.000F, 19.000F, 0.000F, 0.000F, 0.000F, 0.000F));
        PartDefinition neck = root.addOrReplaceChild("neck", CubeListBuilder.create()
                        .texOffs(24, 0).addBox(-1.000F, -2.000F, -1.000F, 2.000F, 4.000F, 2.000F),
                PartPose.offsetAndRotation(0.000F, 22.000F, -2.500F, 0.550F, 0.000F, 0.000F));
        PartDefinition head = neck.addOrReplaceChild("head", CubeListBuilder.create()
                        .texOffs(32, 0).addBox(-1.500F, -2.000F, -1.000F, 3.000F, 3.000F, 3.000F),
                PartPose.offsetAndRotation(0.000F, -2.000F, 0.000F, -0.550F, 0.000F, 0.000F));
        PartDefinition ear_right = head.addOrReplaceChild("ear_right", CubeListBuilder.create()
                        .texOffs(44, 0).addBox(-1.000F, -2.000F, -0.500F, 2.000F, 2.000F, 1.000F),
                PartPose.offsetAndRotation(-1.000F, -1.500F, 0.000F, 0.000F, 0.000F, -0.960F));
        PartDefinition ear_left = head.addOrReplaceChild("ear_left", CubeListBuilder.create()
                        .texOffs(50, 0).addBox(-1.000F, -2.000F, -0.500F, 2.000F, 2.000F, 1.000F),
                PartPose.offsetAndRotation(1.000F, -1.500F, 0.000F, 0.000F, 0.000F, 0.960F));
        PartDefinition antlers = head.addOrReplaceChild("antlers", CubeListBuilder.create(),
                PartPose.offsetAndRotation(0.000F, -2.000F, 0.000F, 0.000F, 0.000F, 0.000F));
        PartDefinition leg_fr = root.addOrReplaceChild("leg_fr", CubeListBuilder.create()
                        .texOffs(56, 0).addBox(-0.500F, 0.000F, -0.500F, 1.000F, 2.000F, 1.000F),
                PartPose.offsetAndRotation(-1.000F, 22.000F, -3.500F, 0.000F, 0.000F, 0.000F));
        PartDefinition leg_fl = root.addOrReplaceChild("leg_fl", CubeListBuilder.create()
                        .texOffs(60, 0).addBox(-0.500F, 0.000F, -0.500F, 1.000F, 2.000F, 1.000F),
                PartPose.offsetAndRotation(1.000F, 22.000F, -3.500F, 0.000F, 0.000F, 0.000F));
        PartDefinition leg_br = root.addOrReplaceChild("leg_br", CubeListBuilder.create()
                        .texOffs(64, 0).addBox(-0.500F, 0.000F, -0.500F, 1.000F, 2.000F, 1.000F),
                PartPose.offsetAndRotation(-1.000F, 22.000F, 3.500F, 0.000F, 0.000F, 0.000F));
        PartDefinition leg_bl = root.addOrReplaceChild("leg_bl", CubeListBuilder.create()
                        .texOffs(68, 0).addBox(-0.500F, 0.000F, -0.500F, 1.000F, 2.000F, 1.000F),
                PartPose.offsetAndRotation(1.000F, 22.000F, 3.500F, 0.000F, 0.000F, 0.000F));
        PartDefinition tail = root.addOrReplaceChild("tail", CubeListBuilder.create()
                        .texOffs(72, 0).addBox(-1.000F, 0.000F, -0.500F, 2.000F, 7.000F, 2.000F),
                PartPose.offsetAndRotation(0.000F, 20.000F, 4.500F, 1.222F, 0.000F, 0.000F));
        return LayerDefinition.create(mesh, 128, 32);
    }

    public static LayerDefinition createOtter() {
        MeshDefinition mesh = new MeshDefinition();
        PartDefinition root = mesh.getRoot();
        PartDefinition body = root.addOrReplaceChild("body", CubeListBuilder.create()
                        .texOffs(0, 0).addBox(-2.500F, 0.000F, -6.000F, 5.000F, 4.000F, 12.000F),
                PartPose.offsetAndRotation(0.000F, 18.000F, 0.000F, 0.000F, 0.000F, 0.000F));
        PartDefinition neck = root.addOrReplaceChild("neck", CubeListBuilder.create()
                        .texOffs(34, 0).addBox(-2.000F, -2.000F, -2.000F, 4.000F, 4.000F, 4.000F),
                PartPose.offsetAndRotation(0.000F, 21.000F, -4.000F, 0.550F, 0.000F, 0.000F));
        PartDefinition head = neck.addOrReplaceChild("head", CubeListBuilder.create()
                        .texOffs(50, 0).addBox(-2.500F, -3.000F, -2.000F, 5.000F, 4.000F, 4.000F)
                        .texOffs(68, 0).addBox(-1.500F, 0.000F, -4.000F, 3.000F, 1.000F, 2.000F),
                PartPose.offsetAndRotation(0.000F, -2.000F, 0.000F, -0.550F, 0.000F, 0.000F));
        PartDefinition ear_right = head.addOrReplaceChild("ear_right", CubeListBuilder.create()
                        .texOffs(78, 0).addBox(-1.000F, -1.000F, -0.500F, 2.000F, 1.000F, 1.000F),
                PartPose.offsetAndRotation(-2.000F, -2.500F, 0.000F, 0.000F, 0.000F, -0.960F));
        PartDefinition ear_left = head.addOrReplaceChild("ear_left", CubeListBuilder.create()
                        .texOffs(84, 0).addBox(-1.000F, -1.000F, -0.500F, 2.000F, 1.000F, 1.000F),
                PartPose.offsetAndRotation(2.000F, -2.500F, 0.000F, 0.000F, 0.000F, 0.960F));
        PartDefinition antlers = head.addOrReplaceChild("antlers", CubeListBuilder.create(),
                PartPose.offsetAndRotation(0.000F, -3.000F, 0.000F, 0.000F, 0.000F, 0.000F));
        PartDefinition leg_fr = root.addOrReplaceChild("leg_fr", CubeListBuilder.create()
                        .texOffs(90, 0).addBox(-1.000F, 0.000F, -1.000F, 2.000F, 2.000F, 2.000F),
                PartPose.offsetAndRotation(-1.500F, 22.000F, -4.500F, 0.000F, 0.000F, 0.000F));
        PartDefinition leg_fl = root.addOrReplaceChild("leg_fl", CubeListBuilder.create()
                        .texOffs(98, 0).addBox(-1.000F, 0.000F, -1.000F, 2.000F, 2.000F, 2.000F),
                PartPose.offsetAndRotation(1.500F, 22.000F, -4.500F, 0.000F, 0.000F, 0.000F));
        PartDefinition leg_br = root.addOrReplaceChild("leg_br", CubeListBuilder.create()
                        .texOffs(106, 0).addBox(-1.000F, 0.000F, -1.000F, 2.000F, 2.000F, 2.000F),
                PartPose.offsetAndRotation(-1.500F, 22.000F, 4.500F, 0.000F, 0.000F, 0.000F));
        PartDefinition leg_bl = root.addOrReplaceChild("leg_bl", CubeListBuilder.create()
                        .texOffs(114, 0).addBox(-1.000F, 0.000F, -1.000F, 2.000F, 2.000F, 2.000F),
                PartPose.offsetAndRotation(1.500F, 22.000F, 4.500F, 0.000F, 0.000F, 0.000F));
        PartDefinition tail = root.addOrReplaceChild("tail", CubeListBuilder.create()
                        .texOffs(0, 16).addBox(-1.500F, 0.000F, -0.500F, 3.000F, 9.000F, 2.000F),
                PartPose.offsetAndRotation(0.000F, 19.000F, 6.000F, 1.309F, 0.000F, 0.000F));
        return LayerDefinition.create(mesh, 128, 32);
    }

    public static LayerDefinition createHedgehog() {
        MeshDefinition mesh = new MeshDefinition();
        PartDefinition root = mesh.getRoot();
        PartDefinition body = root.addOrReplaceChild("body", CubeListBuilder.create()
                        .texOffs(0, 0).addBox(-3.000F, 0.000F, -4.000F, 6.000F, 5.000F, 8.000F),
                PartPose.offsetAndRotation(0.000F, 18.000F, 0.000F, 0.000F, 0.000F, 0.000F));
        PartDefinition neck = root.addOrReplaceChild("neck", CubeListBuilder.create()
                        .texOffs(28, 0).addBox(-2.000F, 0.000F, -2.000F, 4.000F, 2.000F, 4.000F),
                PartPose.offsetAndRotation(0.000F, 21.000F, -2.000F, 0.550F, 0.000F, 0.000F));
        PartDefinition head = neck.addOrReplaceChild("head", CubeListBuilder.create()
                        .texOffs(44, 0).addBox(-2.000F, -3.000F, -2.000F, 4.000F, 4.000F, 4.000F)
                        .texOffs(60, 0).addBox(-1.500F, 0.000F, -5.000F, 3.000F, 1.000F, 3.000F),
                PartPose.offsetAndRotation(0.000F, 0.000F, 0.000F, -0.550F, 0.000F, 0.000F));
        PartDefinition ear_right = head.addOrReplaceChild("ear_right", CubeListBuilder.create()
                        .texOffs(72, 0).addBox(-1.000F, -1.000F, -0.500F, 2.000F, 1.000F, 1.000F),
                PartPose.offsetAndRotation(-1.500F, -2.500F, 0.000F, 0.000F, 0.000F, -0.960F));
        PartDefinition ear_left = head.addOrReplaceChild("ear_left", CubeListBuilder.create()
                        .texOffs(78, 0).addBox(-1.000F, -1.000F, -0.500F, 2.000F, 1.000F, 1.000F),
                PartPose.offsetAndRotation(1.500F, -2.500F, 0.000F, 0.000F, 0.000F, 0.960F));
        PartDefinition antlers = head.addOrReplaceChild("antlers", CubeListBuilder.create(),
                PartPose.offsetAndRotation(0.000F, -3.000F, 0.000F, 0.000F, 0.000F, 0.000F));
        PartDefinition leg_fr = root.addOrReplaceChild("leg_fr", CubeListBuilder.create()
                        .texOffs(84, 0).addBox(-1.000F, 0.000F, -1.000F, 2.000F, 1.000F, 2.000F),
                PartPose.offsetAndRotation(-2.000F, 23.000F, -2.500F, 0.000F, 0.000F, 0.000F));
        PartDefinition leg_fl = root.addOrReplaceChild("leg_fl", CubeListBuilder.create()
                        .texOffs(92, 0).addBox(-1.000F, 0.000F, -1.000F, 2.000F, 1.000F, 2.000F),
                PartPose.offsetAndRotation(2.000F, 23.000F, -2.500F, 0.000F, 0.000F, 0.000F));
        PartDefinition leg_br = root.addOrReplaceChild("leg_br", CubeListBuilder.create()
                        .texOffs(100, 0).addBox(-1.000F, 0.000F, -1.000F, 2.000F, 1.000F, 2.000F),
                PartPose.offsetAndRotation(-2.000F, 23.000F, 2.500F, 0.000F, 0.000F, 0.000F));
        PartDefinition leg_bl = root.addOrReplaceChild("leg_bl", CubeListBuilder.create()
                        .texOffs(108, 0).addBox(-1.000F, 0.000F, -1.000F, 2.000F, 1.000F, 2.000F),
                PartPose.offsetAndRotation(2.000F, 23.000F, 2.500F, 0.000F, 0.000F, 0.000F));
        PartDefinition tail = root.addOrReplaceChild("tail", CubeListBuilder.create()
                        .texOffs(116, 0).addBox(-1.000F, 0.000F, -0.500F, 2.000F, 1.000F, 2.000F),
                PartPose.offsetAndRotation(0.000F, 19.000F, 4.000F, 0.524F, 0.000F, 0.000F));
        return LayerDefinition.create(mesh, 128, 32);
    }

    public static LayerDefinition createCulpeo() {
        MeshDefinition mesh = new MeshDefinition();
        PartDefinition root = mesh.getRoot();
        PartDefinition body = root.addOrReplaceChild("body", CubeListBuilder.create()
                        .texOffs(0, 0).addBox(-2.500F, 0.000F, -5.500F, 5.000F, 5.000F, 11.000F),
                PartPose.offsetAndRotation(0.000F, 12.000F, 0.000F, 0.000F, 0.000F, 0.000F));
        PartDefinition neck = root.addOrReplaceChild("neck", CubeListBuilder.create()
                        .texOffs(32, 0).addBox(-1.500F, -4.000F, -1.500F, 3.000F, 6.000F, 3.000F),
                PartPose.offsetAndRotation(0.000F, 15.000F, -3.500F, 0.550F, 0.000F, 0.000F));
        PartDefinition head = neck.addOrReplaceChild("head", CubeListBuilder.create()
                        .texOffs(44, 0).addBox(-2.500F, -4.000F, -3.000F, 5.000F, 5.000F, 5.000F)
                        .texOffs(64, 0).addBox(-1.500F, -1.000F, -6.000F, 3.000F, 2.000F, 3.000F),
                PartPose.offsetAndRotation(0.000F, -4.000F, 0.000F, -0.550F, 0.000F, 0.000F));
        PartDefinition ear_right = head.addOrReplaceChild("ear_right", CubeListBuilder.create()
                        .texOffs(76, 0).addBox(-1.000F, -4.000F, -0.500F, 2.000F, 4.000F, 1.000F),
                PartPose.offsetAndRotation(-2.000F, -3.500F, 0.000F, 0.000F, 0.000F, -0.960F));
        PartDefinition ear_left = head.addOrReplaceChild("ear_left", CubeListBuilder.create()
                        .texOffs(82, 0).addBox(-1.000F, -4.000F, -0.500F, 2.000F, 4.000F, 1.000F),
                PartPose.offsetAndRotation(2.000F, -3.500F, 0.000F, 0.000F, 0.000F, 0.960F));
        PartDefinition antlers = head.addOrReplaceChild("antlers", CubeListBuilder.create(),
                PartPose.offsetAndRotation(0.000F, -4.000F, 0.000F, 0.000F, 0.000F, 0.000F));
        PartDefinition leg_fr = root.addOrReplaceChild("leg_fr", CubeListBuilder.create()
                        .texOffs(88, 0).addBox(-1.000F, 0.000F, -1.000F, 2.000F, 7.000F, 2.000F),
                PartPose.offsetAndRotation(-1.500F, 17.000F, -4.000F, 0.000F, 0.000F, 0.000F));
        PartDefinition leg_fl = root.addOrReplaceChild("leg_fl", CubeListBuilder.create()
                        .texOffs(96, 0).addBox(-1.000F, 0.000F, -1.000F, 2.000F, 7.000F, 2.000F),
                PartPose.offsetAndRotation(1.500F, 17.000F, -4.000F, 0.000F, 0.000F, 0.000F));
        PartDefinition leg_br = root.addOrReplaceChild("leg_br", CubeListBuilder.create()
                        .texOffs(104, 0).addBox(-1.000F, 0.000F, -1.000F, 2.000F, 7.000F, 2.000F),
                PartPose.offsetAndRotation(-1.500F, 17.000F, 4.000F, 0.000F, 0.000F, 0.000F));
        PartDefinition leg_bl = root.addOrReplaceChild("leg_bl", CubeListBuilder.create()
                        .texOffs(112, 0).addBox(-1.000F, 0.000F, -1.000F, 2.000F, 7.000F, 2.000F),
                PartPose.offsetAndRotation(1.500F, 17.000F, 4.000F, 0.000F, 0.000F, 0.000F));
        PartDefinition tail = root.addOrReplaceChild("tail", CubeListBuilder.create()
                        .texOffs(0, 16).addBox(-2.000F, 0.000F, -0.500F, 4.000F, 9.000F, 2.000F),
                PartPose.offsetAndRotation(0.000F, 13.000F, 5.500F, 0.785F, 0.000F, 0.000F));
        return LayerDefinition.create(mesh, 128, 32);
    }

    public static LayerDefinition createChilla() {
        MeshDefinition mesh = new MeshDefinition();
        PartDefinition root = mesh.getRoot();
        PartDefinition body = root.addOrReplaceChild("body", CubeListBuilder.create()
                        .texOffs(0, 0).addBox(-2.000F, 0.000F, -5.000F, 4.000F, 4.000F, 10.000F),
                PartPose.offsetAndRotation(0.000F, 14.000F, 0.000F, 0.000F, 0.000F, 0.000F));
        PartDefinition neck = root.addOrReplaceChild("neck", CubeListBuilder.create()
                        .texOffs(28, 0).addBox(-1.500F, -3.000F, -1.500F, 3.000F, 5.000F, 3.000F),
                PartPose.offsetAndRotation(0.000F, 17.000F, -3.000F, 0.550F, 0.000F, 0.000F));
        PartDefinition head = neck.addOrReplaceChild("head", CubeListBuilder.create()
                        .texOffs(40, 0).addBox(-2.000F, -3.000F, -2.000F, 4.000F, 4.000F, 4.000F)
                        .texOffs(56, 0).addBox(-1.500F, 0.000F, -5.000F, 3.000F, 1.000F, 3.000F),
                PartPose.offsetAndRotation(0.000F, -3.000F, 0.000F, -0.550F, 0.000F, 0.000F));
        PartDefinition ear_right = head.addOrReplaceChild("ear_right", CubeListBuilder.create()
                        .texOffs(68, 0).addBox(-1.000F, -4.000F, -0.500F, 2.000F, 4.000F, 1.000F),
                PartPose.offsetAndRotation(-1.500F, -2.500F, 0.000F, 0.000F, 0.000F, -0.960F));
        PartDefinition ear_left = head.addOrReplaceChild("ear_left", CubeListBuilder.create()
                        .texOffs(74, 0).addBox(-1.000F, -4.000F, -0.500F, 2.000F, 4.000F, 1.000F),
                PartPose.offsetAndRotation(1.500F, -2.500F, 0.000F, 0.000F, 0.000F, 0.960F));
        PartDefinition antlers = head.addOrReplaceChild("antlers", CubeListBuilder.create(),
                PartPose.offsetAndRotation(0.000F, -3.000F, 0.000F, 0.000F, 0.000F, 0.000F));
        PartDefinition leg_fr = root.addOrReplaceChild("leg_fr", CubeListBuilder.create()
                        .texOffs(80, 0).addBox(-1.000F, 0.000F, -1.000F, 2.000F, 6.000F, 2.000F),
                PartPose.offsetAndRotation(-1.000F, 18.000F, -3.500F, 0.000F, 0.000F, 0.000F));
        PartDefinition leg_fl = root.addOrReplaceChild("leg_fl", CubeListBuilder.create()
                        .texOffs(88, 0).addBox(-1.000F, 0.000F, -1.000F, 2.000F, 6.000F, 2.000F),
                PartPose.offsetAndRotation(1.000F, 18.000F, -3.500F, 0.000F, 0.000F, 0.000F));
        PartDefinition leg_br = root.addOrReplaceChild("leg_br", CubeListBuilder.create()
                        .texOffs(96, 0).addBox(-1.000F, 0.000F, -1.000F, 2.000F, 6.000F, 2.000F),
                PartPose.offsetAndRotation(-1.000F, 18.000F, 3.500F, 0.000F, 0.000F, 0.000F));
        PartDefinition leg_bl = root.addOrReplaceChild("leg_bl", CubeListBuilder.create()
                        .texOffs(104, 0).addBox(-1.000F, 0.000F, -1.000F, 2.000F, 6.000F, 2.000F),
                PartPose.offsetAndRotation(1.000F, 18.000F, 3.500F, 0.000F, 0.000F, 0.000F));
        PartDefinition tail = root.addOrReplaceChild("tail", CubeListBuilder.create()
                        .texOffs(112, 0).addBox(-1.500F, 0.000F, -0.500F, 3.000F, 8.000F, 2.000F),
                PartPose.offsetAndRotation(0.000F, 15.000F, 5.000F, 0.785F, 0.000F, 0.000F));
        return LayerDefinition.create(mesh, 128, 32);
    }

    public static LayerDefinition createDarwinsFox() {
        MeshDefinition mesh = new MeshDefinition();
        PartDefinition root = mesh.getRoot();
        PartDefinition body = root.addOrReplaceChild("body", CubeListBuilder.create()
                        .texOffs(0, 0).addBox(-2.500F, 0.000F, -5.000F, 5.000F, 4.000F, 10.000F),
                PartPose.offsetAndRotation(0.000F, 17.000F, 0.000F, 0.000F, 0.000F, 0.000F));
        PartDefinition neck = root.addOrReplaceChild("neck", CubeListBuilder.create()
                        .texOffs(30, 0).addBox(-1.500F, -2.000F, -1.500F, 3.000F, 4.000F, 3.000F),
                PartPose.offsetAndRotation(0.000F, 20.000F, -3.000F, 0.550F, 0.000F, 0.000F));
        PartDefinition head = neck.addOrReplaceChild("head", CubeListBuilder.create()
                        .texOffs(42, 0).addBox(-2.500F, -3.000F, -2.000F, 5.000F, 4.000F, 4.000F)
                        .texOffs(60, 0).addBox(-1.500F, 0.000F, -4.000F, 3.000F, 1.000F, 2.000F),
                PartPose.offsetAndRotation(0.000F, -2.000F, 0.000F, -0.550F, 0.000F, 0.000F));
        PartDefinition ear_right = head.addOrReplaceChild("ear_right", CubeListBuilder.create()
                        .texOffs(70, 0).addBox(-1.000F, -3.000F, -0.500F, 2.000F, 3.000F, 1.000F),
                PartPose.offsetAndRotation(-2.000F, -2.500F, 0.000F, 0.000F, 0.000F, -0.960F));
        PartDefinition ear_left = head.addOrReplaceChild("ear_left", CubeListBuilder.create()
                        .texOffs(76, 0).addBox(-1.000F, -3.000F, -0.500F, 2.000F, 3.000F, 1.000F),
                PartPose.offsetAndRotation(2.000F, -2.500F, 0.000F, 0.000F, 0.000F, 0.960F));
        PartDefinition antlers = head.addOrReplaceChild("antlers", CubeListBuilder.create(),
                PartPose.offsetAndRotation(0.000F, -3.000F, 0.000F, 0.000F, 0.000F, 0.000F));
        PartDefinition leg_fr = root.addOrReplaceChild("leg_fr", CubeListBuilder.create()
                        .texOffs(82, 0).addBox(-1.000F, 0.000F, -1.000F, 2.000F, 3.000F, 2.000F),
                PartPose.offsetAndRotation(-1.500F, 21.000F, -3.500F, 0.000F, 0.000F, 0.000F));
        PartDefinition leg_fl = root.addOrReplaceChild("leg_fl", CubeListBuilder.create()
                        .texOffs(90, 0).addBox(-1.000F, 0.000F, -1.000F, 2.000F, 3.000F, 2.000F),
                PartPose.offsetAndRotation(1.500F, 21.000F, -3.500F, 0.000F, 0.000F, 0.000F));
        PartDefinition leg_br = root.addOrReplaceChild("leg_br", CubeListBuilder.create()
                        .texOffs(98, 0).addBox(-1.000F, 0.000F, -1.000F, 2.000F, 3.000F, 2.000F),
                PartPose.offsetAndRotation(-1.500F, 21.000F, 3.500F, 0.000F, 0.000F, 0.000F));
        PartDefinition leg_bl = root.addOrReplaceChild("leg_bl", CubeListBuilder.create()
                        .texOffs(106, 0).addBox(-1.000F, 0.000F, -1.000F, 2.000F, 3.000F, 2.000F),
                PartPose.offsetAndRotation(1.500F, 21.000F, 3.500F, 0.000F, 0.000F, 0.000F));
        PartDefinition tail = root.addOrReplaceChild("tail", CubeListBuilder.create()
                        .texOffs(114, 0).addBox(-1.500F, 0.000F, -0.500F, 3.000F, 7.000F, 2.000F),
                PartPose.offsetAndRotation(0.000F, 18.000F, 5.000F, 0.785F, 0.000F, 0.000F));
        return LayerDefinition.create(mesh, 128, 32);
    }

    public static LayerDefinition createHuemul() {
        MeshDefinition mesh = new MeshDefinition();
        PartDefinition root = mesh.getRoot();
        PartDefinition body = root.addOrReplaceChild("body", CubeListBuilder.create()
                        .texOffs(0, 0).addBox(-3.500F, 0.000F, -7.000F, 7.000F, 7.000F, 14.000F),
                PartPose.offsetAndRotation(0.000F, 8.000F, 0.000F, 0.000F, 0.000F, 0.000F));
        PartDefinition neck = root.addOrReplaceChild("neck", CubeListBuilder.create()
                        .texOffs(42, 0).addBox(-2.000F, -6.000F, -2.000F, 4.000F, 8.000F, 4.000F),
                PartPose.offsetAndRotation(0.000F, 11.000F, -5.000F, 0.550F, 0.000F, 0.000F));
        PartDefinition head = neck.addOrReplaceChild("head", CubeListBuilder.create()
                        .texOffs(58, 0).addBox(-2.500F, -5.000F, -4.000F, 5.000F, 6.000F, 6.000F)
                        .texOffs(80, 0).addBox(-1.500F, -2.000F, -7.000F, 3.000F, 3.000F, 3.000F),
                PartPose.offsetAndRotation(0.000F, -6.000F, 0.000F, -0.550F, 0.000F, 0.000F));
        PartDefinition ear_right = head.addOrReplaceChild("ear_right", CubeListBuilder.create()
                        .texOffs(92, 0).addBox(-1.000F, -5.000F, -0.500F, 2.000F, 5.000F, 1.000F),
                PartPose.offsetAndRotation(-2.000F, -4.500F, 0.000F, 0.000F, 0.000F, -0.960F));
        PartDefinition ear_left = head.addOrReplaceChild("ear_left", CubeListBuilder.create()
                        .texOffs(98, 0).addBox(-1.000F, -5.000F, -0.500F, 2.000F, 5.000F, 1.000F),
                PartPose.offsetAndRotation(2.000F, -4.500F, 0.000F, 0.000F, 0.000F, 0.960F));
        PartDefinition antlers = head.addOrReplaceChild("antlers", CubeListBuilder.create()
                        .texOffs(104, 0).addBox(-1.500F, -2.500F, 0.000F, 1.000F, 3.000F, 1.000F)
                        .texOffs(108, 0).addBox(0.500F, -2.500F, 0.000F, 1.000F, 3.000F, 1.000F),
                PartPose.offsetAndRotation(0.000F, -5.000F, 0.000F, 0.000F, 0.000F, 0.000F));
        PartDefinition leg_fr = root.addOrReplaceChild("leg_fr", CubeListBuilder.create()
                        .texOffs(112, 0).addBox(-1.000F, 0.000F, -1.000F, 2.000F, 9.000F, 2.000F),
                PartPose.offsetAndRotation(-2.500F, 15.000F, -5.500F, 0.000F, 0.000F, 0.000F));
        PartDefinition leg_fl = root.addOrReplaceChild("leg_fl", CubeListBuilder.create()
                        .texOffs(120, 0).addBox(-1.000F, 0.000F, -1.000F, 2.000F, 9.000F, 2.000F),
                PartPose.offsetAndRotation(2.500F, 15.000F, -5.500F, 0.000F, 0.000F, 0.000F));
        PartDefinition leg_br = root.addOrReplaceChild("leg_br", CubeListBuilder.create()
                        .texOffs(0, 21).addBox(-1.000F, 0.000F, -1.000F, 2.000F, 9.000F, 2.000F),
                PartPose.offsetAndRotation(-2.500F, 15.000F, 5.500F, 0.000F, 0.000F, 0.000F));
        PartDefinition leg_bl = root.addOrReplaceChild("leg_bl", CubeListBuilder.create()
                        .texOffs(8, 21).addBox(-1.000F, 0.000F, -1.000F, 2.000F, 9.000F, 2.000F),
                PartPose.offsetAndRotation(2.500F, 15.000F, 5.500F, 0.000F, 0.000F, 0.000F));
        PartDefinition tail = root.addOrReplaceChild("tail", CubeListBuilder.create()
                        .texOffs(16, 21).addBox(-1.500F, 0.000F, -0.500F, 3.000F, 3.000F, 2.000F),
                PartPose.offsetAndRotation(0.000F, 9.000F, 7.000F, 0.524F, 0.000F, 0.000F));
        return LayerDefinition.create(mesh, 128, 32);
    }

    public static LayerDefinition createGuigna() {
        MeshDefinition mesh = new MeshDefinition();
        PartDefinition root = mesh.getRoot();
        PartDefinition body = root.addOrReplaceChild("body", CubeListBuilder.create()
                        .texOffs(0, 0).addBox(-2.000F, 0.000F, -4.000F, 4.000F, 4.000F, 8.000F),
                PartPose.offsetAndRotation(0.000F, 17.000F, 0.000F, 0.000F, 0.000F, 0.000F));
        PartDefinition neck = root.addOrReplaceChild("neck", CubeListBuilder.create()
                        .texOffs(24, 0).addBox(-1.500F, -2.000F, -1.500F, 3.000F, 4.000F, 3.000F),
                PartPose.offsetAndRotation(0.000F, 20.000F, -2.000F, 0.550F, 0.000F, 0.000F));
        PartDefinition head = neck.addOrReplaceChild("head", CubeListBuilder.create()
                        .texOffs(36, 0).addBox(-2.500F, -3.000F, -2.000F, 5.000F, 4.000F, 4.000F)
                        .texOffs(54, 0).addBox(-1.500F, 0.000F, -3.000F, 3.000F, 1.000F, 1.000F),
                PartPose.offsetAndRotation(0.000F, -2.000F, 0.000F, -0.550F, 0.000F, 0.000F));
        PartDefinition ear_right = head.addOrReplaceChild("ear_right", CubeListBuilder.create()
                        .texOffs(62, 0).addBox(-1.000F, -2.000F, -0.500F, 2.000F, 2.000F, 1.000F),
                PartPose.offsetAndRotation(-2.000F, -2.500F, 0.000F, 0.000F, 0.000F, -0.960F));
        PartDefinition ear_left = head.addOrReplaceChild("ear_left", CubeListBuilder.create()
                        .texOffs(68, 0).addBox(-1.000F, -2.000F, -0.500F, 2.000F, 2.000F, 1.000F),
                PartPose.offsetAndRotation(2.000F, -2.500F, 0.000F, 0.000F, 0.000F, 0.960F));
        PartDefinition antlers = head.addOrReplaceChild("antlers", CubeListBuilder.create(),
                PartPose.offsetAndRotation(0.000F, -3.000F, 0.000F, 0.000F, 0.000F, 0.000F));
        PartDefinition leg_fr = root.addOrReplaceChild("leg_fr", CubeListBuilder.create()
                        .texOffs(74, 0).addBox(-1.000F, 0.000F, -1.000F, 2.000F, 3.000F, 2.000F),
                PartPose.offsetAndRotation(-1.000F, 21.000F, -2.500F, 0.000F, 0.000F, 0.000F));
        PartDefinition leg_fl = root.addOrReplaceChild("leg_fl", CubeListBuilder.create()
                        .texOffs(82, 0).addBox(-1.000F, 0.000F, -1.000F, 2.000F, 3.000F, 2.000F),
                PartPose.offsetAndRotation(1.000F, 21.000F, -2.500F, 0.000F, 0.000F, 0.000F));
        PartDefinition leg_br = root.addOrReplaceChild("leg_br", CubeListBuilder.create()
                        .texOffs(90, 0).addBox(-1.000F, 0.000F, -1.000F, 2.000F, 3.000F, 2.000F),
                PartPose.offsetAndRotation(-1.000F, 21.000F, 2.500F, 0.000F, 0.000F, 0.000F));
        PartDefinition leg_bl = root.addOrReplaceChild("leg_bl", CubeListBuilder.create()
                        .texOffs(98, 0).addBox(-1.000F, 0.000F, -1.000F, 2.000F, 3.000F, 2.000F),
                PartPose.offsetAndRotation(1.000F, 21.000F, 2.500F, 0.000F, 0.000F, 0.000F));
        PartDefinition tail = root.addOrReplaceChild("tail", CubeListBuilder.create()
                        .texOffs(106, 0).addBox(-1.000F, 0.000F, -0.500F, 2.000F, 8.000F, 2.000F),
                PartPose.offsetAndRotation(0.000F, 18.000F, 4.000F, 1.396F, 0.000F, 0.000F));
        return LayerDefinition.create(mesh, 128, 32);
    }

    public static LayerDefinition createMonitoDelMonte() {
        MeshDefinition mesh = new MeshDefinition();
        PartDefinition root = mesh.getRoot();
        PartDefinition body = root.addOrReplaceChild("body", CubeListBuilder.create()
                        .texOffs(0, 0).addBox(-1.500F, 0.000F, -2.500F, 3.000F, 3.000F, 5.000F),
                PartPose.offsetAndRotation(0.000F, 20.000F, 0.000F, 0.000F, 0.000F, 0.000F));
        PartDefinition neck = root.addOrReplaceChild("neck", CubeListBuilder.create()
                        .texOffs(16, 0).addBox(-1.000F, 0.000F, -1.000F, 2.000F, 2.000F, 2.000F),
                PartPose.offsetAndRotation(0.000F, 23.000F, -0.500F, 0.550F, 0.000F, 0.000F));
        PartDefinition head = neck.addOrReplaceChild("head", CubeListBuilder.create()
                        .texOffs(24, 0).addBox(-2.000F, -2.000F, -1.000F, 4.000F, 3.000F, 3.000F),
                PartPose.offsetAndRotation(0.000F, 0.000F, 0.000F, -0.550F, 0.000F, 0.000F));
        PartDefinition ear_right = head.addOrReplaceChild("ear_right", CubeListBuilder.create()
                        .texOffs(38, 0).addBox(-1.000F, -2.000F, -0.500F, 2.000F, 2.000F, 1.000F),
                PartPose.offsetAndRotation(-1.500F, -1.500F, 0.000F, 0.000F, 0.000F, -0.960F));
        PartDefinition ear_left = head.addOrReplaceChild("ear_left", CubeListBuilder.create()
                        .texOffs(44, 0).addBox(-1.000F, -2.000F, -0.500F, 2.000F, 2.000F, 1.000F),
                PartPose.offsetAndRotation(1.500F, -1.500F, 0.000F, 0.000F, 0.000F, 0.960F));
        PartDefinition antlers = head.addOrReplaceChild("antlers", CubeListBuilder.create(),
                PartPose.offsetAndRotation(0.000F, -2.000F, 0.000F, 0.000F, 0.000F, 0.000F));
        PartDefinition leg_fr = root.addOrReplaceChild("leg_fr", CubeListBuilder.create()
                        .texOffs(50, 0).addBox(-0.500F, 0.000F, -0.500F, 1.000F, 1.000F, 1.000F),
                PartPose.offsetAndRotation(-1.000F, 23.000F, -1.500F, 0.000F, 0.000F, 0.000F));
        PartDefinition leg_fl = root.addOrReplaceChild("leg_fl", CubeListBuilder.create()
                        .texOffs(54, 0).addBox(-0.500F, 0.000F, -0.500F, 1.000F, 1.000F, 1.000F),
                PartPose.offsetAndRotation(1.000F, 23.000F, -1.500F, 0.000F, 0.000F, 0.000F));
        PartDefinition leg_br = root.addOrReplaceChild("leg_br", CubeListBuilder.create()
                        .texOffs(58, 0).addBox(-0.500F, 0.000F, -0.500F, 1.000F, 1.000F, 1.000F),
                PartPose.offsetAndRotation(-1.000F, 23.000F, 1.500F, 0.000F, 0.000F, 0.000F));
        PartDefinition leg_bl = root.addOrReplaceChild("leg_bl", CubeListBuilder.create()
                        .texOffs(62, 0).addBox(-0.500F, 0.000F, -0.500F, 1.000F, 1.000F, 1.000F),
                PartPose.offsetAndRotation(1.000F, 23.000F, 1.500F, 0.000F, 0.000F, 0.000F));
        PartDefinition tail = root.addOrReplaceChild("tail", CubeListBuilder.create()
                        .texOffs(66, 0).addBox(-1.000F, 0.000F, -0.500F, 2.000F, 7.000F, 2.000F),
                PartPose.offsetAndRotation(0.000F, 21.000F, 2.500F, 1.745F, 0.000F, 0.000F));
        return LayerDefinition.create(mesh, 128, 32);
    }

    public static LayerDefinition createGuanaco() {
        MeshDefinition mesh = new MeshDefinition();
        PartDefinition root = mesh.getRoot();
        PartDefinition body = root.addOrReplaceChild("body", CubeListBuilder.create()
                        .texOffs(0, 0).addBox(-3.500F, 0.000F, -7.000F, 7.000F, 8.000F, 14.000F),
                PartPose.offsetAndRotation(0.000F, 4.000F, 0.000F, 0.000F, 0.000F, 0.000F));
        PartDefinition neck = root.addOrReplaceChild("neck", CubeListBuilder.create()
                        .texOffs(42, 0).addBox(-1.500F, -12.000F, -1.500F, 3.000F, 14.000F, 3.000F),
                PartPose.offsetAndRotation(0.000F, 7.000F, -5.000F, 0.550F, 0.000F, 0.000F));
        PartDefinition head = neck.addOrReplaceChild("head", CubeListBuilder.create()
                        .texOffs(54, 0).addBox(-2.000F, -4.000F, -3.000F, 4.000F, 5.000F, 5.000F)
                        .texOffs(72, 0).addBox(-1.500F, -1.000F, -6.000F, 3.000F, 2.000F, 3.000F),
                PartPose.offsetAndRotation(0.000F, -12.000F, 0.000F, -0.550F, 0.000F, 0.000F));
        PartDefinition ear_right = head.addOrReplaceChild("ear_right", CubeListBuilder.create()
                        .texOffs(84, 0).addBox(-1.000F, -5.000F, -0.500F, 2.000F, 5.000F, 1.000F),
                PartPose.offsetAndRotation(-1.500F, -3.500F, 0.000F, 0.000F, 0.000F, -0.960F));
        PartDefinition ear_left = head.addOrReplaceChild("ear_left", CubeListBuilder.create()
                        .texOffs(90, 0).addBox(-1.000F, -5.000F, -0.500F, 2.000F, 5.000F, 1.000F),
                PartPose.offsetAndRotation(1.500F, -3.500F, 0.000F, 0.000F, 0.000F, 0.960F));
        PartDefinition antlers = head.addOrReplaceChild("antlers", CubeListBuilder.create(),
                PartPose.offsetAndRotation(0.000F, -4.000F, 0.000F, 0.000F, 0.000F, 0.000F));
        PartDefinition leg_fr = root.addOrReplaceChild("leg_fr", CubeListBuilder.create()
                        .texOffs(96, 0).addBox(-1.000F, 0.000F, -1.000F, 2.000F, 12.000F, 2.000F),
                PartPose.offsetAndRotation(-2.500F, 12.000F, -5.500F, 0.000F, 0.000F, 0.000F));
        PartDefinition leg_fl = root.addOrReplaceChild("leg_fl", CubeListBuilder.create()
                        .texOffs(104, 0).addBox(-1.000F, 0.000F, -1.000F, 2.000F, 12.000F, 2.000F),
                PartPose.offsetAndRotation(2.500F, 12.000F, -5.500F, 0.000F, 0.000F, 0.000F));
        PartDefinition leg_br = root.addOrReplaceChild("leg_br", CubeListBuilder.create()
                        .texOffs(112, 0).addBox(-1.000F, 0.000F, -1.000F, 2.000F, 12.000F, 2.000F),
                PartPose.offsetAndRotation(-2.500F, 12.000F, 5.500F, 0.000F, 0.000F, 0.000F));
        PartDefinition leg_bl = root.addOrReplaceChild("leg_bl", CubeListBuilder.create()
                        .texOffs(120, 0).addBox(-1.000F, 0.000F, -1.000F, 2.000F, 12.000F, 2.000F),
                PartPose.offsetAndRotation(2.500F, 12.000F, 5.500F, 0.000F, 0.000F, 0.000F));
        PartDefinition tail = root.addOrReplaceChild("tail", CubeListBuilder.create()
                        .texOffs(0, 22).addBox(-1.500F, 0.000F, -0.500F, 3.000F, 4.000F, 2.000F),
                PartPose.offsetAndRotation(0.000F, 5.000F, 7.000F, 0.524F, 0.000F, 0.000F));
        return LayerDefinition.create(mesh, 128, 32);
    }

    public static LayerDefinition createVicuna() {
        MeshDefinition mesh = new MeshDefinition();
        PartDefinition root = mesh.getRoot();
        PartDefinition body = root.addOrReplaceChild("body", CubeListBuilder.create()
                        .texOffs(0, 0).addBox(-2.500F, 0.000F, -5.500F, 5.000F, 6.000F, 11.000F),
                PartPose.offsetAndRotation(0.000F, 7.000F, 0.000F, 0.000F, 0.000F, 0.000F));
        PartDefinition neck = root.addOrReplaceChild("neck", CubeListBuilder.create()
                        .texOffs(32, 0).addBox(-1.000F, -10.000F, -1.000F, 2.000F, 12.000F, 2.000F),
                PartPose.offsetAndRotation(0.000F, 10.000F, -3.500F, 0.550F, 0.000F, 0.000F));
        PartDefinition head = neck.addOrReplaceChild("head", CubeListBuilder.create()
                        .texOffs(40, 0).addBox(-2.000F, -3.000F, -2.000F, 4.000F, 4.000F, 4.000F)
                        .texOffs(56, 0).addBox(-1.500F, 0.000F, -4.000F, 3.000F, 1.000F, 2.000F),
                PartPose.offsetAndRotation(0.000F, -10.000F, 0.000F, -0.550F, 0.000F, 0.000F));
        PartDefinition ear_right = head.addOrReplaceChild("ear_right", CubeListBuilder.create()
                        .texOffs(66, 0).addBox(-1.000F, -4.000F, -0.500F, 2.000F, 4.000F, 1.000F),
                PartPose.offsetAndRotation(-1.500F, -2.500F, 0.000F, 0.000F, 0.000F, -0.960F));
        PartDefinition ear_left = head.addOrReplaceChild("ear_left", CubeListBuilder.create()
                        .texOffs(72, 0).addBox(-1.000F, -4.000F, -0.500F, 2.000F, 4.000F, 1.000F),
                PartPose.offsetAndRotation(1.500F, -2.500F, 0.000F, 0.000F, 0.000F, 0.960F));
        PartDefinition antlers = head.addOrReplaceChild("antlers", CubeListBuilder.create(),
                PartPose.offsetAndRotation(0.000F, -3.000F, 0.000F, 0.000F, 0.000F, 0.000F));
        PartDefinition leg_fr = root.addOrReplaceChild("leg_fr", CubeListBuilder.create()
                        .texOffs(78, 0).addBox(-1.000F, 0.000F, -1.000F, 2.000F, 11.000F, 2.000F),
                PartPose.offsetAndRotation(-1.500F, 13.000F, -4.000F, 0.000F, 0.000F, 0.000F));
        PartDefinition leg_fl = root.addOrReplaceChild("leg_fl", CubeListBuilder.create()
                        .texOffs(86, 0).addBox(-1.000F, 0.000F, -1.000F, 2.000F, 11.000F, 2.000F),
                PartPose.offsetAndRotation(1.500F, 13.000F, -4.000F, 0.000F, 0.000F, 0.000F));
        PartDefinition leg_br = root.addOrReplaceChild("leg_br", CubeListBuilder.create()
                        .texOffs(94, 0).addBox(-1.000F, 0.000F, -1.000F, 2.000F, 11.000F, 2.000F),
                PartPose.offsetAndRotation(-1.500F, 13.000F, 4.000F, 0.000F, 0.000F, 0.000F));
        PartDefinition leg_bl = root.addOrReplaceChild("leg_bl", CubeListBuilder.create()
                        .texOffs(102, 0).addBox(-1.000F, 0.000F, -1.000F, 2.000F, 11.000F, 2.000F),
                PartPose.offsetAndRotation(1.500F, 13.000F, 4.000F, 0.000F, 0.000F, 0.000F));
        PartDefinition tail = root.addOrReplaceChild("tail", CubeListBuilder.create()
                        .texOffs(110, 0).addBox(-1.500F, 0.000F, -0.500F, 3.000F, 4.000F, 2.000F),
                PartPose.offsetAndRotation(0.000F, 8.000F, 5.500F, 0.524F, 0.000F, 0.000F));
        return LayerDefinition.create(mesh, 128, 32);
    }

    public static LayerDefinition createViscacha() {
        MeshDefinition mesh = new MeshDefinition();
        PartDefinition root = mesh.getRoot();
        PartDefinition body = root.addOrReplaceChild("body", CubeListBuilder.create()
                        .texOffs(0, 0).addBox(-2.500F, 0.000F, -3.500F, 5.000F, 5.000F, 7.000F),
                PartPose.offsetAndRotation(0.000F, 17.000F, 0.000F, 0.000F, 0.000F, 0.000F));
        PartDefinition neck = root.addOrReplaceChild("neck", CubeListBuilder.create()
                        .texOffs(24, 0).addBox(-2.000F, 0.000F, -2.000F, 4.000F, 2.000F, 4.000F),
                PartPose.offsetAndRotation(0.000F, 20.000F, -1.500F, 0.550F, 0.000F, 0.000F));
        PartDefinition head = neck.addOrReplaceChild("head", CubeListBuilder.create()
                        .texOffs(40, 0).addBox(-2.000F, -3.000F, -2.000F, 4.000F, 4.000F, 4.000F)
                        .texOffs(56, 0).addBox(-1.500F, 0.000F, -4.000F, 3.000F, 1.000F, 2.000F),
                PartPose.offsetAndRotation(0.000F, 0.000F, 0.000F, -0.550F, 0.000F, 0.000F));
        PartDefinition ear_right = head.addOrReplaceChild("ear_right", CubeListBuilder.create()
                        .texOffs(66, 0).addBox(-1.000F, -7.000F, -0.500F, 2.000F, 7.000F, 1.000F),
                PartPose.offsetAndRotation(-1.500F, -2.500F, 0.000F, 0.000F, 0.000F, -0.960F));
        PartDefinition ear_left = head.addOrReplaceChild("ear_left", CubeListBuilder.create()
                        .texOffs(72, 0).addBox(-1.000F, -7.000F, -0.500F, 2.000F, 7.000F, 1.000F),
                PartPose.offsetAndRotation(1.500F, -2.500F, 0.000F, 0.000F, 0.000F, 0.960F));
        PartDefinition antlers = head.addOrReplaceChild("antlers", CubeListBuilder.create(),
                PartPose.offsetAndRotation(0.000F, -3.000F, 0.000F, 0.000F, 0.000F, 0.000F));
        PartDefinition leg_fr = root.addOrReplaceChild("leg_fr", CubeListBuilder.create()
                        .texOffs(78, 0).addBox(-1.000F, 0.000F, -1.000F, 2.000F, 2.000F, 2.000F),
                PartPose.offsetAndRotation(-1.500F, 22.000F, -2.000F, 0.000F, 0.000F, 0.000F));
        PartDefinition leg_fl = root.addOrReplaceChild("leg_fl", CubeListBuilder.create()
                        .texOffs(86, 0).addBox(-1.000F, 0.000F, -1.000F, 2.000F, 2.000F, 2.000F),
                PartPose.offsetAndRotation(1.500F, 22.000F, -2.000F, 0.000F, 0.000F, 0.000F));
        PartDefinition leg_br = root.addOrReplaceChild("leg_br", CubeListBuilder.create()
                        .texOffs(94, 0).addBox(-1.000F, 0.000F, -1.000F, 2.000F, 2.000F, 2.000F),
                PartPose.offsetAndRotation(-1.500F, 22.000F, 2.000F, 0.000F, 0.000F, 0.000F));
        PartDefinition leg_bl = root.addOrReplaceChild("leg_bl", CubeListBuilder.create()
                        .texOffs(102, 0).addBox(-1.000F, 0.000F, -1.000F, 2.000F, 2.000F, 2.000F),
                PartPose.offsetAndRotation(1.500F, 22.000F, 2.000F, 0.000F, 0.000F, 0.000F));
        PartDefinition tail = root.addOrReplaceChild("tail", CubeListBuilder.create()
                        .texOffs(110, 0).addBox(-1.500F, 0.000F, -0.500F, 3.000F, 9.000F, 2.000F),
                PartPose.offsetAndRotation(0.000F, 18.000F, 3.500F, 2.269F, 0.000F, 0.000F));
        return LayerDefinition.create(mesh, 128, 32);
    }

    public static LayerDefinition createDegu() {
        MeshDefinition mesh = new MeshDefinition();
        PartDefinition root = mesh.getRoot();
        PartDefinition body = root.addOrReplaceChild("body", CubeListBuilder.create()
                        .texOffs(0, 0).addBox(-1.500F, 0.000F, -2.500F, 3.000F, 3.000F, 5.000F),
                PartPose.offsetAndRotation(0.000F, 20.000F, 0.000F, 0.000F, 0.000F, 0.000F));
        PartDefinition neck = root.addOrReplaceChild("neck", CubeListBuilder.create()
                        .texOffs(16, 0).addBox(-1.000F, 0.000F, -1.000F, 2.000F, 2.000F, 2.000F),
                PartPose.offsetAndRotation(0.000F, 23.000F, -0.500F, 0.550F, 0.000F, 0.000F));
        PartDefinition head = neck.addOrReplaceChild("head", CubeListBuilder.create()
                        .texOffs(24, 0).addBox(-2.000F, -3.000F, -1.000F, 4.000F, 4.000F, 3.000F)
                        .texOffs(38, 0).addBox(-1.500F, 0.000F, -2.000F, 3.000F, 1.000F, 1.000F),
                PartPose.offsetAndRotation(0.000F, 0.000F, 0.000F, -0.550F, 0.000F, 0.000F));
        PartDefinition ear_right = head.addOrReplaceChild("ear_right", CubeListBuilder.create()
                        .texOffs(46, 0).addBox(-1.000F, -3.000F, -0.500F, 2.000F, 3.000F, 1.000F),
                PartPose.offsetAndRotation(-1.500F, -2.500F, 0.000F, 0.000F, 0.000F, -0.960F));
        PartDefinition ear_left = head.addOrReplaceChild("ear_left", CubeListBuilder.create()
                        .texOffs(52, 0).addBox(-1.000F, -3.000F, -0.500F, 2.000F, 3.000F, 1.000F),
                PartPose.offsetAndRotation(1.500F, -2.500F, 0.000F, 0.000F, 0.000F, 0.960F));
        PartDefinition antlers = head.addOrReplaceChild("antlers", CubeListBuilder.create(),
                PartPose.offsetAndRotation(0.000F, -3.000F, 0.000F, 0.000F, 0.000F, 0.000F));
        PartDefinition leg_fr = root.addOrReplaceChild("leg_fr", CubeListBuilder.create()
                        .texOffs(58, 0).addBox(-0.500F, 0.000F, -0.500F, 1.000F, 1.000F, 1.000F),
                PartPose.offsetAndRotation(-1.000F, 23.000F, -1.500F, 0.000F, 0.000F, 0.000F));
        PartDefinition leg_fl = root.addOrReplaceChild("leg_fl", CubeListBuilder.create()
                        .texOffs(62, 0).addBox(-0.500F, 0.000F, -0.500F, 1.000F, 1.000F, 1.000F),
                PartPose.offsetAndRotation(1.000F, 23.000F, -1.500F, 0.000F, 0.000F, 0.000F));
        PartDefinition leg_br = root.addOrReplaceChild("leg_br", CubeListBuilder.create()
                        .texOffs(66, 0).addBox(-0.500F, 0.000F, -0.500F, 1.000F, 1.000F, 1.000F),
                PartPose.offsetAndRotation(-1.000F, 23.000F, 1.500F, 0.000F, 0.000F, 0.000F));
        PartDefinition leg_bl = root.addOrReplaceChild("leg_bl", CubeListBuilder.create()
                        .texOffs(70, 0).addBox(-0.500F, 0.000F, -0.500F, 1.000F, 1.000F, 1.000F),
                PartPose.offsetAndRotation(1.000F, 23.000F, 1.500F, 0.000F, 0.000F, 0.000F));
        PartDefinition tail = root.addOrReplaceChild("tail", CubeListBuilder.create()
                        .texOffs(74, 0).addBox(-0.500F, 0.000F, -0.500F, 1.000F, 6.000F, 2.000F),
                PartPose.offsetAndRotation(0.000F, 21.000F, 2.500F, 1.396F, 0.000F, 0.000F));
        return LayerDefinition.create(mesh, 128, 32);
    }

    public static LayerDefinition createChungungo() {
        MeshDefinition mesh = new MeshDefinition();
        PartDefinition root = mesh.getRoot();
        PartDefinition body = root.addOrReplaceChild("body", CubeListBuilder.create()
                        .texOffs(0, 0).addBox(-2.500F, 0.000F, -5.000F, 5.000F, 4.000F, 10.000F),
                PartPose.offsetAndRotation(0.000F, 18.000F, 0.000F, 0.000F, 0.000F, 0.000F));
        PartDefinition neck = root.addOrReplaceChild("neck", CubeListBuilder.create()
                        .texOffs(30, 0).addBox(-2.000F, -2.000F, -2.000F, 4.000F, 4.000F, 4.000F),
                PartPose.offsetAndRotation(0.000F, 21.000F, -3.000F, 0.550F, 0.000F, 0.000F));
        PartDefinition head = neck.addOrReplaceChild("head", CubeListBuilder.create()
                        .texOffs(46, 0).addBox(-2.500F, -3.000F, -2.000F, 5.000F, 4.000F, 4.000F)
                        .texOffs(64, 0).addBox(-1.500F, 0.000F, -4.000F, 3.000F, 1.000F, 2.000F),
                PartPose.offsetAndRotation(0.000F, -2.000F, 0.000F, -0.550F, 0.000F, 0.000F));
        PartDefinition ear_right = head.addOrReplaceChild("ear_right", CubeListBuilder.create()
                        .texOffs(74, 0).addBox(-1.000F, -1.000F, -0.500F, 2.000F, 1.000F, 1.000F),
                PartPose.offsetAndRotation(-2.000F, -2.500F, 0.000F, 0.000F, 0.000F, -0.960F));
        PartDefinition ear_left = head.addOrReplaceChild("ear_left", CubeListBuilder.create()
                        .texOffs(80, 0).addBox(-1.000F, -1.000F, -0.500F, 2.000F, 1.000F, 1.000F),
                PartPose.offsetAndRotation(2.000F, -2.500F, 0.000F, 0.000F, 0.000F, 0.960F));
        PartDefinition antlers = head.addOrReplaceChild("antlers", CubeListBuilder.create(),
                PartPose.offsetAndRotation(0.000F, -3.000F, 0.000F, 0.000F, 0.000F, 0.000F));
        PartDefinition leg_fr = root.addOrReplaceChild("leg_fr", CubeListBuilder.create()
                        .texOffs(86, 0).addBox(-1.000F, 0.000F, -1.000F, 2.000F, 2.000F, 2.000F),
                PartPose.offsetAndRotation(-1.500F, 22.000F, -3.500F, 0.000F, 0.000F, 0.000F));
        PartDefinition leg_fl = root.addOrReplaceChild("leg_fl", CubeListBuilder.create()
                        .texOffs(94, 0).addBox(-1.000F, 0.000F, -1.000F, 2.000F, 2.000F, 2.000F),
                PartPose.offsetAndRotation(1.500F, 22.000F, -3.500F, 0.000F, 0.000F, 0.000F));
        PartDefinition leg_br = root.addOrReplaceChild("leg_br", CubeListBuilder.create()
                        .texOffs(102, 0).addBox(-1.000F, 0.000F, -1.000F, 2.000F, 2.000F, 2.000F),
                PartPose.offsetAndRotation(-1.500F, 22.000F, 3.500F, 0.000F, 0.000F, 0.000F));
        PartDefinition leg_bl = root.addOrReplaceChild("leg_bl", CubeListBuilder.create()
                        .texOffs(110, 0).addBox(-1.000F, 0.000F, -1.000F, 2.000F, 2.000F, 2.000F),
                PartPose.offsetAndRotation(1.500F, 22.000F, 3.500F, 0.000F, 0.000F, 0.000F));
        PartDefinition tail = root.addOrReplaceChild("tail", CubeListBuilder.create()
                        .texOffs(118, 0).addBox(-1.500F, 0.000F, -0.500F, 3.000F, 7.000F, 2.000F),
                PartPose.offsetAndRotation(0.000F, 19.000F, 5.000F, 1.309F, 0.000F, 0.000F));
        return LayerDefinition.create(mesh, 128, 32);
    }

    public static LayerDefinition createDarwinsFrog() {
        MeshDefinition mesh = new MeshDefinition();
        PartDefinition root = mesh.getRoot();
        PartDefinition body = root.addOrReplaceChild("body", CubeListBuilder.create()
                        .texOffs(0, 0).addBox(-2.000F, 0.000F, -2.000F, 4.000F, 3.000F, 4.000F),
                PartPose.offsetAndRotation(0.000F, 20.000F, 0.000F, 0.000F, 0.000F, 0.000F));
        PartDefinition neck = root.addOrReplaceChild("neck", CubeListBuilder.create()
                        .texOffs(16, 0).addBox(-2.000F, 0.000F, -2.000F, 4.000F, 2.000F, 4.000F),
                PartPose.offsetAndRotation(0.000F, 23.000F, 0.000F, 0.550F, 0.000F, 0.000F));
        PartDefinition head = neck.addOrReplaceChild("head", CubeListBuilder.create()
                        .texOffs(32, 0).addBox(-2.000F, -2.000F, -1.000F, 4.000F, 3.000F, 3.000F),
                PartPose.offsetAndRotation(0.000F, 0.000F, 0.000F, -0.550F, 0.000F, 0.000F));
        PartDefinition ear_right = head.addOrReplaceChild("ear_right", CubeListBuilder.create(),
                PartPose.offsetAndRotation(-1.500F, -1.500F, 0.000F, 0.000F, 0.000F, -0.960F));
        PartDefinition ear_left = head.addOrReplaceChild("ear_left", CubeListBuilder.create(),
                PartPose.offsetAndRotation(1.500F, -1.500F, 0.000F, 0.000F, 0.000F, 0.960F));
        PartDefinition antlers = head.addOrReplaceChild("antlers", CubeListBuilder.create(),
                PartPose.offsetAndRotation(0.000F, -2.000F, 0.000F, 0.000F, 0.000F, 0.000F));
        PartDefinition leg_fr = root.addOrReplaceChild("leg_fr", CubeListBuilder.create()
                        .texOffs(46, 0).addBox(-1.000F, 0.000F, -1.000F, 2.000F, 1.000F, 2.000F),
                PartPose.offsetAndRotation(-1.000F, 23.000F, -0.500F, 0.000F, 0.000F, 0.000F));
        PartDefinition leg_fl = root.addOrReplaceChild("leg_fl", CubeListBuilder.create()
                        .texOffs(54, 0).addBox(-1.000F, 0.000F, -1.000F, 2.000F, 1.000F, 2.000F),
                PartPose.offsetAndRotation(1.000F, 23.000F, -0.500F, 0.000F, 0.000F, 0.000F));
        PartDefinition leg_br = root.addOrReplaceChild("leg_br", CubeListBuilder.create()
                        .texOffs(62, 0).addBox(-1.000F, 0.000F, -1.000F, 2.000F, 1.000F, 2.000F),
                PartPose.offsetAndRotation(-1.000F, 23.000F, 0.500F, 0.000F, 0.000F, 0.000F));
        PartDefinition leg_bl = root.addOrReplaceChild("leg_bl", CubeListBuilder.create()
                        .texOffs(70, 0).addBox(-1.000F, 0.000F, -1.000F, 2.000F, 1.000F, 2.000F),
                PartPose.offsetAndRotation(1.000F, 23.000F, 0.500F, 0.000F, 0.000F, 0.000F));
        PartDefinition tail = root.addOrReplaceChild("tail", CubeListBuilder.create(),
                PartPose.offsetAndRotation(0.000F, 21.000F, 2.000F, 0.000F, 0.000F, 0.000F));
        return LayerDefinition.create(mesh, 128, 32);
    }

    public static LayerDefinition createEmeraldFrog() {
        MeshDefinition mesh = new MeshDefinition();
        PartDefinition root = mesh.getRoot();
        PartDefinition body = root.addOrReplaceChild("body", CubeListBuilder.create()
                        .texOffs(0, 0).addBox(-2.000F, 0.000F, -2.500F, 4.000F, 3.000F, 5.000F),
                PartPose.offsetAndRotation(0.000F, 19.000F, 0.000F, 0.000F, 0.000F, 0.000F));
        PartDefinition neck = root.addOrReplaceChild("neck", CubeListBuilder.create()
                        .texOffs(18, 0).addBox(-2.000F, 0.000F, -2.000F, 4.000F, 2.000F, 4.000F),
                PartPose.offsetAndRotation(0.000F, 22.000F, -0.500F, 0.550F, 0.000F, 0.000F));
        PartDefinition head = neck.addOrReplaceChild("head", CubeListBuilder.create()
                        .texOffs(34, 0).addBox(-2.000F, -2.000F, -1.000F, 4.000F, 3.000F, 3.000F),
                PartPose.offsetAndRotation(0.000F, 0.000F, 0.000F, -0.550F, 0.000F, 0.000F));
        PartDefinition ear_right = head.addOrReplaceChild("ear_right", CubeListBuilder.create(),
                PartPose.offsetAndRotation(-1.500F, -1.500F, 0.000F, 0.000F, 0.000F, -0.960F));
        PartDefinition ear_left = head.addOrReplaceChild("ear_left", CubeListBuilder.create(),
                PartPose.offsetAndRotation(1.500F, -1.500F, 0.000F, 0.000F, 0.000F, 0.960F));
        PartDefinition antlers = head.addOrReplaceChild("antlers", CubeListBuilder.create(),
                PartPose.offsetAndRotation(0.000F, -2.000F, 0.000F, 0.000F, 0.000F, 0.000F));
        PartDefinition leg_fr = root.addOrReplaceChild("leg_fr", CubeListBuilder.create()
                        .texOffs(48, 0).addBox(-1.000F, 0.000F, -1.000F, 2.000F, 2.000F, 2.000F),
                PartPose.offsetAndRotation(-1.000F, 22.000F, -1.000F, 0.000F, 0.000F, 0.000F));
        PartDefinition leg_fl = root.addOrReplaceChild("leg_fl", CubeListBuilder.create()
                        .texOffs(56, 0).addBox(-1.000F, 0.000F, -1.000F, 2.000F, 2.000F, 2.000F),
                PartPose.offsetAndRotation(1.000F, 22.000F, -1.000F, 0.000F, 0.000F, 0.000F));
        PartDefinition leg_br = root.addOrReplaceChild("leg_br", CubeListBuilder.create()
                        .texOffs(64, 0).addBox(-1.000F, 0.000F, -1.000F, 2.000F, 2.000F, 2.000F),
                PartPose.offsetAndRotation(-1.000F, 22.000F, 1.000F, 0.000F, 0.000F, 0.000F));
        PartDefinition leg_bl = root.addOrReplaceChild("leg_bl", CubeListBuilder.create()
                        .texOffs(72, 0).addBox(-1.000F, 0.000F, -1.000F, 2.000F, 2.000F, 2.000F),
                PartPose.offsetAndRotation(1.000F, 22.000F, 1.000F, 0.000F, 0.000F, 0.000F));
        PartDefinition tail = root.addOrReplaceChild("tail", CubeListBuilder.create(),
                PartPose.offsetAndRotation(0.000F, 20.000F, 2.500F, 0.000F, 0.000F, 0.000F));
        return LayerDefinition.create(mesh, 128, 32);
    }

    public static LayerDefinition createFourEyedFrog() {
        MeshDefinition mesh = new MeshDefinition();
        PartDefinition root = mesh.getRoot();
        PartDefinition body = root.addOrReplaceChild("body", CubeListBuilder.create()
                        .texOffs(0, 0).addBox(-2.500F, 0.000F, -2.500F, 5.000F, 3.000F, 5.000F),
                PartPose.offsetAndRotation(0.000F, 20.000F, 0.000F, 0.000F, 0.000F, 0.000F));
        PartDefinition neck = root.addOrReplaceChild("neck", CubeListBuilder.create()
                        .texOffs(20, 0).addBox(-2.500F, 0.000F, -2.500F, 5.000F, 2.000F, 5.000F),
                PartPose.offsetAndRotation(0.000F, 23.000F, -0.500F, 0.550F, 0.000F, 0.000F));
        PartDefinition head = neck.addOrReplaceChild("head", CubeListBuilder.create()
                        .texOffs(40, 0).addBox(-2.500F, -2.000F, -1.000F, 5.000F, 3.000F, 3.000F),
                PartPose.offsetAndRotation(0.000F, 0.000F, 0.000F, -0.550F, 0.000F, 0.000F));
        PartDefinition ear_right = head.addOrReplaceChild("ear_right", CubeListBuilder.create(),
                PartPose.offsetAndRotation(-2.000F, -1.500F, 0.000F, 0.000F, 0.000F, -0.960F));
        PartDefinition ear_left = head.addOrReplaceChild("ear_left", CubeListBuilder.create(),
                PartPose.offsetAndRotation(2.000F, -1.500F, 0.000F, 0.000F, 0.000F, 0.960F));
        PartDefinition antlers = head.addOrReplaceChild("antlers", CubeListBuilder.create(),
                PartPose.offsetAndRotation(0.000F, -2.000F, 0.000F, 0.000F, 0.000F, 0.000F));
        PartDefinition leg_fr = root.addOrReplaceChild("leg_fr", CubeListBuilder.create()
                        .texOffs(56, 0).addBox(-1.000F, 0.000F, -1.000F, 2.000F, 1.000F, 2.000F),
                PartPose.offsetAndRotation(-1.500F, 23.000F, -1.000F, 0.000F, 0.000F, 0.000F));
        PartDefinition leg_fl = root.addOrReplaceChild("leg_fl", CubeListBuilder.create()
                        .texOffs(64, 0).addBox(-1.000F, 0.000F, -1.000F, 2.000F, 1.000F, 2.000F),
                PartPose.offsetAndRotation(1.500F, 23.000F, -1.000F, 0.000F, 0.000F, 0.000F));
        PartDefinition leg_br = root.addOrReplaceChild("leg_br", CubeListBuilder.create()
                        .texOffs(72, 0).addBox(-1.000F, 0.000F, -1.000F, 2.000F, 1.000F, 2.000F),
                PartPose.offsetAndRotation(-1.500F, 23.000F, 1.000F, 0.000F, 0.000F, 0.000F));
        PartDefinition leg_bl = root.addOrReplaceChild("leg_bl", CubeListBuilder.create()
                        .texOffs(80, 0).addBox(-1.000F, 0.000F, -1.000F, 2.000F, 1.000F, 2.000F),
                PartPose.offsetAndRotation(1.500F, 23.000F, 1.000F, 0.000F, 0.000F, 0.000F));
        PartDefinition tail = root.addOrReplaceChild("tail", CubeListBuilder.create(),
                PartPose.offsetAndRotation(0.000F, 21.000F, 2.500F, 0.000F, 0.000F, 0.000F));
        return LayerDefinition.create(mesh, 128, 32);
    }

    public static LayerDefinition createRobin() {
        MeshDefinition mesh = new MeshDefinition();
        PartDefinition root = mesh.getRoot();
        PartDefinition body = root.addOrReplaceChild("body", CubeListBuilder.create()
                        .texOffs(0, 0).addBox(-2.000F, 0.000F, -2.500F, 4.000F, 4.000F, 5.000F),
                PartPose.offsetAndRotation(0.000F, 18.000F, 0.000F, 0.000F, 0.000F, 0.000F));
        PartDefinition head = root.addOrReplaceChild("head", CubeListBuilder.create()
                        .texOffs(18, 0).addBox(-1.500F, -2.000F, -2.000F, 3.000F, 3.000F, 3.000F)
                        .texOffs(30, 0).addBox(-0.500F, -0.500F, -3.000F, 1.000F, 1.000F, 1.000F),
                PartPose.offsetAndRotation(0.000F, 19.000F, -1.500F, 0.000F, 0.000F, 0.000F));
        PartDefinition wing_right = root.addOrReplaceChild("wing_right", CubeListBuilder.create()
                        .texOffs(34, 0).addBox(-1.000F, 0.000F, 0.000F, 1.000F, 3.000F, 5.000F),
                PartPose.offsetAndRotation(-2.000F, 18.500F, -1.500F, 0.000F, 0.000F, 0.000F));
        PartDefinition wing_left = root.addOrReplaceChild("wing_left", CubeListBuilder.create()
                        .texOffs(46, 0).addBox(0.000F, 0.000F, 0.000F, 1.000F, 3.000F, 5.000F),
                PartPose.offsetAndRotation(2.000F, 18.500F, -1.500F, 0.000F, 0.000F, 0.000F));
        PartDefinition tail = root.addOrReplaceChild("tail", CubeListBuilder.create()
                        .texOffs(58, 0).addBox(-1.500F, 0.000F, 0.000F, 2.000F, 1.000F, 3.000F),
                PartPose.offsetAndRotation(0.000F, 19.000F, 2.500F, 0.350F, 0.000F, 0.000F));
        PartDefinition leg_right = root.addOrReplaceChild("leg_right", CubeListBuilder.create()
                        .texOffs(68, 0).addBox(-0.500F, 0.000F, -0.500F, 1.000F, 2.000F, 1.000F),
                PartPose.offsetAndRotation(-1.000F, 22.000F, 0.000F, 0.000F, 0.000F, 0.000F));
        PartDefinition leg_left = root.addOrReplaceChild("leg_left", CubeListBuilder.create()
                        .texOffs(72, 0).addBox(-0.500F, 0.000F, -0.500F, 1.000F, 2.000F, 1.000F),
                PartPose.offsetAndRotation(1.000F, 22.000F, 0.000F, 0.000F, 0.000F, 0.000F));
        return LayerDefinition.create(mesh, 128, 32);
    }

    public static LayerDefinition createWren() {
        MeshDefinition mesh = new MeshDefinition();
        PartDefinition root = mesh.getRoot();
        PartDefinition body = root.addOrReplaceChild("body", CubeListBuilder.create()
                        .texOffs(0, 0).addBox(-1.500F, 0.000F, -2.000F, 3.000F, 3.000F, 4.000F),
                PartPose.offsetAndRotation(0.000F, 20.000F, 0.000F, 0.000F, 0.000F, 0.000F));
        PartDefinition head = root.addOrReplaceChild("head", CubeListBuilder.create()
                        .texOffs(14, 0).addBox(-1.500F, -2.000F, -2.000F, 3.000F, 3.000F, 3.000F)
                        .texOffs(26, 0).addBox(-0.500F, -0.500F, -3.000F, 1.000F, 1.000F, 1.000F),
                PartPose.offsetAndRotation(0.000F, 21.000F, -1.000F, 0.000F, 0.000F, 0.000F));
        PartDefinition wing_right = root.addOrReplaceChild("wing_right", CubeListBuilder.create()
                        .texOffs(30, 0).addBox(-1.000F, 0.000F, 0.000F, 1.000F, 2.000F, 4.000F),
                PartPose.offsetAndRotation(-1.500F, 20.500F, -1.000F, 0.000F, 0.000F, 0.000F));
        PartDefinition wing_left = root.addOrReplaceChild("wing_left", CubeListBuilder.create()
                        .texOffs(40, 0).addBox(0.000F, 0.000F, 0.000F, 1.000F, 2.000F, 4.000F),
                PartPose.offsetAndRotation(1.500F, 20.500F, -1.000F, 0.000F, 0.000F, 0.000F));
        PartDefinition tail = root.addOrReplaceChild("tail", CubeListBuilder.create()
                        .texOffs(50, 0).addBox(-1.250F, 0.000F, 0.000F, 2.000F, 1.000F, 3.000F),
                PartPose.offsetAndRotation(0.000F, 21.000F, 2.000F, 0.350F, 0.000F, 0.000F));
        PartDefinition leg_right = root.addOrReplaceChild("leg_right", CubeListBuilder.create()
                        .texOffs(60, 0).addBox(-0.500F, 0.000F, -0.500F, 1.000F, 1.000F, 1.000F),
                PartPose.offsetAndRotation(-0.750F, 23.000F, 0.000F, 0.000F, 0.000F, 0.000F));
        PartDefinition leg_left = root.addOrReplaceChild("leg_left", CubeListBuilder.create()
                        .texOffs(64, 0).addBox(-0.500F, 0.000F, -0.500F, 1.000F, 1.000F, 1.000F),
                PartPose.offsetAndRotation(0.750F, 23.000F, 0.000F, 0.000F, 0.000F, 0.000F));
        return LayerDefinition.create(mesh, 128, 32);
    }

    public static LayerDefinition createBlackbird() {
        MeshDefinition mesh = new MeshDefinition();
        PartDefinition root = mesh.getRoot();
        PartDefinition body = root.addOrReplaceChild("body", CubeListBuilder.create()
                        .texOffs(0, 0).addBox(-2.000F, 0.000F, -3.000F, 4.000F, 4.000F, 6.000F),
                PartPose.offsetAndRotation(0.000F, 18.000F, 0.000F, 0.000F, 0.000F, 0.000F));
        PartDefinition head = root.addOrReplaceChild("head", CubeListBuilder.create()
                        .texOffs(20, 0).addBox(-2.000F, -3.000F, -3.000F, 4.000F, 4.000F, 4.000F)
                        .texOffs(36, 0).addBox(-0.500F, -1.000F, -5.000F, 1.000F, 1.000F, 2.000F),
                PartPose.offsetAndRotation(0.000F, 19.000F, -2.000F, 0.000F, 0.000F, 0.000F));
        PartDefinition wing_right = root.addOrReplaceChild("wing_right", CubeListBuilder.create()
                        .texOffs(42, 0).addBox(-1.000F, 0.000F, 0.000F, 1.000F, 3.000F, 6.000F),
                PartPose.offsetAndRotation(-2.000F, 18.500F, -2.000F, 0.000F, 0.000F, 0.000F));
        PartDefinition wing_left = root.addOrReplaceChild("wing_left", CubeListBuilder.create()
                        .texOffs(56, 0).addBox(0.000F, 0.000F, 0.000F, 1.000F, 3.000F, 6.000F),
                PartPose.offsetAndRotation(2.000F, 18.500F, -2.000F, 0.000F, 0.000F, 0.000F));
        PartDefinition tail = root.addOrReplaceChild("tail", CubeListBuilder.create()
                        .texOffs(70, 0).addBox(-1.500F, 0.000F, 0.000F, 2.000F, 1.000F, 5.000F),
                PartPose.offsetAndRotation(0.000F, 19.000F, 3.000F, 0.350F, 0.000F, 0.000F));
        PartDefinition leg_right = root.addOrReplaceChild("leg_right", CubeListBuilder.create()
                        .texOffs(84, 0).addBox(-0.500F, 0.000F, -0.500F, 1.000F, 2.000F, 1.000F),
                PartPose.offsetAndRotation(-1.000F, 22.000F, 0.000F, 0.000F, 0.000F, 0.000F));
        PartDefinition leg_left = root.addOrReplaceChild("leg_left", CubeListBuilder.create()
                        .texOffs(88, 0).addBox(-0.500F, 0.000F, -0.500F, 1.000F, 2.000F, 1.000F),
                PartPose.offsetAndRotation(1.000F, 22.000F, 0.000F, 0.000F, 0.000F, 0.000F));
        return LayerDefinition.create(mesh, 128, 32);
    }

    public static LayerDefinition createEurasianJay() {
        MeshDefinition mesh = new MeshDefinition();
        PartDefinition root = mesh.getRoot();
        PartDefinition body = root.addOrReplaceChild("body", CubeListBuilder.create()
                        .texOffs(0, 0).addBox(-2.500F, 0.000F, -3.500F, 5.000F, 5.000F, 7.000F),
                PartPose.offsetAndRotation(0.000F, 17.000F, 0.000F, 0.000F, 0.000F, 0.000F));
        PartDefinition head = root.addOrReplaceChild("head", CubeListBuilder.create()
                        .texOffs(24, 0).addBox(-2.000F, -3.000F, -3.000F, 4.000F, 4.000F, 4.000F)
                        .texOffs(40, 0).addBox(-0.500F, -1.000F, -5.000F, 1.000F, 1.000F, 2.000F),
                PartPose.offsetAndRotation(0.000F, 18.000F, -2.500F, 0.000F, 0.000F, 0.000F));
        PartDefinition wing_right = root.addOrReplaceChild("wing_right", CubeListBuilder.create()
                        .texOffs(46, 0).addBox(-1.000F, 0.000F, 0.000F, 1.000F, 4.000F, 7.000F),
                PartPose.offsetAndRotation(-2.500F, 17.500F, -2.500F, 0.000F, 0.000F, 0.000F));
        PartDefinition wing_left = root.addOrReplaceChild("wing_left", CubeListBuilder.create()
                        .texOffs(62, 0).addBox(0.000F, 0.000F, 0.000F, 1.000F, 4.000F, 7.000F),
                PartPose.offsetAndRotation(2.500F, 17.500F, -2.500F, 0.000F, 0.000F, 0.000F));
        PartDefinition tail = root.addOrReplaceChild("tail", CubeListBuilder.create()
                        .texOffs(78, 0).addBox(-1.750F, 0.000F, 0.000F, 2.000F, 1.000F, 5.000F),
                PartPose.offsetAndRotation(0.000F, 18.000F, 3.500F, 0.350F, 0.000F, 0.000F));
        PartDefinition leg_right = root.addOrReplaceChild("leg_right", CubeListBuilder.create()
                        .texOffs(92, 0).addBox(-0.500F, 0.000F, -0.500F, 1.000F, 2.000F, 1.000F),
                PartPose.offsetAndRotation(-1.250F, 22.000F, 0.000F, 0.000F, 0.000F, 0.000F));
        PartDefinition leg_left = root.addOrReplaceChild("leg_left", CubeListBuilder.create()
                        .texOffs(96, 0).addBox(-0.500F, 0.000F, -0.500F, 1.000F, 2.000F, 1.000F),
                PartPose.offsetAndRotation(1.250F, 22.000F, 0.000F, 0.000F, 0.000F, 0.000F));
        return LayerDefinition.create(mesh, 128, 32);
    }

    public static LayerDefinition createBarnOwl() {
        MeshDefinition mesh = new MeshDefinition();
        PartDefinition root = mesh.getRoot();
        PartDefinition body = root.addOrReplaceChild("body", CubeListBuilder.create()
                        .texOffs(0, 0).addBox(-3.000F, 0.000F, -2.500F, 6.000F, 8.000F, 5.000F),
                PartPose.offsetAndRotation(0.000F, 13.000F, 0.000F, 0.000F, 0.000F, 0.000F));
        PartDefinition head = root.addOrReplaceChild("head", CubeListBuilder.create()
                        .texOffs(22, 0).addBox(-3.500F, -6.000F, -6.000F, 7.000F, 7.000F, 7.000F)
                        .texOffs(50, 0).addBox(-0.500F, -2.500F, -7.000F, 1.000F, 1.000F, 1.000F),
                PartPose.offsetAndRotation(0.000F, 14.000F, -1.500F, 0.000F, 0.000F, 0.000F));
        PartDefinition wing_right = root.addOrReplaceChild("wing_right", CubeListBuilder.create()
                        .texOffs(54, 0).addBox(-1.000F, 0.000F, 0.000F, 1.000F, 7.000F, 5.000F),
                PartPose.offsetAndRotation(-3.000F, 13.500F, -1.500F, 0.000F, 0.000F, 0.000F));
        PartDefinition wing_left = root.addOrReplaceChild("wing_left", CubeListBuilder.create()
                        .texOffs(66, 0).addBox(0.000F, 0.000F, 0.000F, 1.000F, 7.000F, 5.000F),
                PartPose.offsetAndRotation(3.000F, 13.500F, -1.500F, 0.000F, 0.000F, 0.000F));
        PartDefinition tail = root.addOrReplaceChild("tail", CubeListBuilder.create()
                        .texOffs(78, 0).addBox(-2.000F, 0.000F, 0.000F, 3.000F, 1.000F, 3.000F),
                PartPose.offsetAndRotation(0.000F, 14.000F, 2.500F, 0.350F, 0.000F, 0.000F));
        PartDefinition leg_right = root.addOrReplaceChild("leg_right", CubeListBuilder.create()
                        .texOffs(90, 0).addBox(-0.500F, 0.000F, -0.500F, 1.000F, 3.000F, 1.000F),
                PartPose.offsetAndRotation(-1.500F, 21.000F, 0.000F, 0.000F, 0.000F, 0.000F));
        PartDefinition leg_left = root.addOrReplaceChild("leg_left", CubeListBuilder.create()
                        .texOffs(94, 0).addBox(-0.500F, 0.000F, -0.500F, 1.000F, 3.000F, 1.000F),
                PartPose.offsetAndRotation(1.500F, 21.000F, 0.000F, 0.000F, 0.000F, 0.000F));
        return LayerDefinition.create(mesh, 128, 32);
    }

    public static LayerDefinition createWoodpecker() {
        MeshDefinition mesh = new MeshDefinition();
        PartDefinition root = mesh.getRoot();
        PartDefinition body = root.addOrReplaceChild("body", CubeListBuilder.create()
                        .texOffs(0, 0).addBox(-2.000F, 0.000F, -3.000F, 4.000F, 4.000F, 6.000F),
                PartPose.offsetAndRotation(0.000F, 18.000F, 0.000F, 0.000F, 0.000F, 0.000F));
        PartDefinition head = root.addOrReplaceChild("head", CubeListBuilder.create()
                        .texOffs(20, 0).addBox(-1.500F, -2.000F, -2.000F, 3.000F, 3.000F, 3.000F)
                        .texOffs(32, 0).addBox(-0.500F, -0.500F, -5.000F, 1.000F, 1.000F, 3.000F),
                PartPose.offsetAndRotation(0.000F, 19.000F, -2.000F, 0.000F, 0.000F, 0.000F));
        PartDefinition wing_right = root.addOrReplaceChild("wing_right", CubeListBuilder.create()
                        .texOffs(40, 0).addBox(-1.000F, 0.000F, 0.000F, 1.000F, 3.000F, 6.000F),
                PartPose.offsetAndRotation(-2.000F, 18.500F, -2.000F, 0.000F, 0.000F, 0.000F));
        PartDefinition wing_left = root.addOrReplaceChild("wing_left", CubeListBuilder.create()
                        .texOffs(54, 0).addBox(0.000F, 0.000F, 0.000F, 1.000F, 3.000F, 6.000F),
                PartPose.offsetAndRotation(2.000F, 18.500F, -2.000F, 0.000F, 0.000F, 0.000F));
        PartDefinition tail = root.addOrReplaceChild("tail", CubeListBuilder.create()
                        .texOffs(68, 0).addBox(-1.500F, 0.000F, 0.000F, 2.000F, 1.000F, 4.000F),
                PartPose.offsetAndRotation(0.000F, 19.000F, 3.000F, 0.350F, 0.000F, 0.000F));
        PartDefinition leg_right = root.addOrReplaceChild("leg_right", CubeListBuilder.create()
                        .texOffs(80, 0).addBox(-0.500F, 0.000F, -0.500F, 1.000F, 2.000F, 1.000F),
                PartPose.offsetAndRotation(-1.000F, 22.000F, 0.000F, 0.000F, 0.000F, 0.000F));
        PartDefinition leg_left = root.addOrReplaceChild("leg_left", CubeListBuilder.create()
                        .texOffs(84, 0).addBox(-0.500F, 0.000F, -0.500F, 1.000F, 2.000F, 1.000F),
                PartPose.offsetAndRotation(1.000F, 22.000F, 0.000F, 0.000F, 0.000F, 0.000F));
        return LayerDefinition.create(mesh, 128, 32);
    }

    public static LayerDefinition createChucao() {
        MeshDefinition mesh = new MeshDefinition();
        PartDefinition root = mesh.getRoot();
        PartDefinition body = root.addOrReplaceChild("body", CubeListBuilder.create()
                        .texOffs(0, 0).addBox(-2.500F, 0.000F, -2.500F, 5.000F, 4.000F, 5.000F),
                PartPose.offsetAndRotation(0.000F, 17.000F, 0.000F, 0.000F, 0.000F, 0.000F));
        PartDefinition head = root.addOrReplaceChild("head", CubeListBuilder.create()
                        .texOffs(20, 0).addBox(-2.000F, -3.000F, -3.000F, 4.000F, 4.000F, 4.000F)
                        .texOffs(36, 0).addBox(-0.500F, -1.000F, -5.000F, 1.000F, 1.000F, 2.000F),
                PartPose.offsetAndRotation(0.000F, 18.000F, -1.500F, 0.000F, 0.000F, 0.000F));
        PartDefinition wing_right = root.addOrReplaceChild("wing_right", CubeListBuilder.create()
                        .texOffs(42, 0).addBox(-1.000F, 0.000F, 0.000F, 1.000F, 3.000F, 5.000F),
                PartPose.offsetAndRotation(-2.500F, 17.500F, -1.500F, 0.000F, 0.000F, 0.000F));
        PartDefinition wing_left = root.addOrReplaceChild("wing_left", CubeListBuilder.create()
                        .texOffs(54, 0).addBox(0.000F, 0.000F, 0.000F, 1.000F, 3.000F, 5.000F),
                PartPose.offsetAndRotation(2.500F, 17.500F, -1.500F, 0.000F, 0.000F, 0.000F));
        PartDefinition tail = root.addOrReplaceChild("tail", CubeListBuilder.create()
                        .texOffs(66, 0).addBox(-1.750F, 0.000F, 0.000F, 2.000F, 1.000F, 4.000F),
                PartPose.offsetAndRotation(0.000F, 18.000F, 2.500F, 0.350F, 0.000F, 0.000F));
        PartDefinition leg_right = root.addOrReplaceChild("leg_right", CubeListBuilder.create()
                        .texOffs(78, 0).addBox(-0.500F, 0.000F, -0.500F, 1.000F, 3.000F, 1.000F),
                PartPose.offsetAndRotation(-1.250F, 21.000F, 0.000F, 0.000F, 0.000F, 0.000F));
        PartDefinition leg_left = root.addOrReplaceChild("leg_left", CubeListBuilder.create()
                        .texOffs(82, 0).addBox(-0.500F, 0.000F, -0.500F, 1.000F, 3.000F, 1.000F),
                PartPose.offsetAndRotation(1.250F, 21.000F, 0.000F, 0.000F, 0.000F, 0.000F));
        return LayerDefinition.create(mesh, 128, 32);
    }

    public static LayerDefinition createHuetHuet() {
        MeshDefinition mesh = new MeshDefinition();
        PartDefinition root = mesh.getRoot();
        PartDefinition body = root.addOrReplaceChild("body", CubeListBuilder.create()
                        .texOffs(0, 0).addBox(-3.000F, 0.000F, -3.000F, 6.000F, 5.000F, 6.000F),
                PartPose.offsetAndRotation(0.000F, 16.000F, 0.000F, 0.000F, 0.000F, 0.000F));
        PartDefinition head = root.addOrReplaceChild("head", CubeListBuilder.create()
                        .texOffs(24, 0).addBox(-2.000F, -3.000F, -3.000F, 4.000F, 4.000F, 4.000F)
                        .texOffs(40, 0).addBox(-0.500F, -1.000F, -5.000F, 1.000F, 1.000F, 2.000F),
                PartPose.offsetAndRotation(0.000F, 17.000F, -2.000F, 0.000F, 0.000F, 0.000F));
        PartDefinition wing_right = root.addOrReplaceChild("wing_right", CubeListBuilder.create()
                        .texOffs(46, 0).addBox(-1.000F, 0.000F, 0.000F, 1.000F, 4.000F, 6.000F),
                PartPose.offsetAndRotation(-3.000F, 16.500F, -2.000F, 0.000F, 0.000F, 0.000F));
        PartDefinition wing_left = root.addOrReplaceChild("wing_left", CubeListBuilder.create()
                        .texOffs(60, 0).addBox(0.000F, 0.000F, 0.000F, 1.000F, 4.000F, 6.000F),
                PartPose.offsetAndRotation(3.000F, 16.500F, -2.000F, 0.000F, 0.000F, 0.000F));
        PartDefinition tail = root.addOrReplaceChild("tail", CubeListBuilder.create()
                        .texOffs(74, 0).addBox(-2.000F, 0.000F, 0.000F, 3.000F, 1.000F, 5.000F),
                PartPose.offsetAndRotation(0.000F, 17.000F, 3.000F, 0.350F, 0.000F, 0.000F));
        PartDefinition leg_right = root.addOrReplaceChild("leg_right", CubeListBuilder.create()
                        .texOffs(90, 0).addBox(-0.500F, 0.000F, -0.500F, 1.000F, 3.000F, 1.000F),
                PartPose.offsetAndRotation(-1.500F, 21.000F, 0.000F, 0.000F, 0.000F, 0.000F));
        PartDefinition leg_left = root.addOrReplaceChild("leg_left", CubeListBuilder.create()
                        .texOffs(94, 0).addBox(-0.500F, 0.000F, -0.500F, 1.000F, 3.000F, 1.000F),
                PartPose.offsetAndRotation(1.500F, 21.000F, 0.000F, 0.000F, 0.000F, 0.000F));
        return LayerDefinition.create(mesh, 128, 32);
    }

    public static LayerDefinition createMagellanicWoodpecker() {
        MeshDefinition mesh = new MeshDefinition();
        PartDefinition root = mesh.getRoot();
        PartDefinition body = root.addOrReplaceChild("body", CubeListBuilder.create()
                        .texOffs(0, 0).addBox(-2.500F, 0.000F, -4.000F, 5.000F, 5.000F, 8.000F),
                PartPose.offsetAndRotation(0.000F, 17.000F, 0.000F, 0.000F, 0.000F, 0.000F));
        PartDefinition head = root.addOrReplaceChild("head", CubeListBuilder.create()
                        .texOffs(26, 0).addBox(-2.000F, -3.000F, -3.000F, 4.000F, 4.000F, 4.000F)
                        .texOffs(42, 0).addBox(-0.500F, -1.000F, -7.000F, 1.000F, 1.000F, 4.000F),
                PartPose.offsetAndRotation(0.000F, 18.000F, -3.000F, 0.000F, 0.000F, 0.000F));
        PartDefinition wing_right = root.addOrReplaceChild("wing_right", CubeListBuilder.create()
                        .texOffs(52, 0).addBox(-1.000F, 0.000F, 0.000F, 1.000F, 4.000F, 8.000F),
                PartPose.offsetAndRotation(-2.500F, 17.500F, -3.000F, 0.000F, 0.000F, 0.000F));
        PartDefinition wing_left = root.addOrReplaceChild("wing_left", CubeListBuilder.create()
                        .texOffs(70, 0).addBox(0.000F, 0.000F, 0.000F, 1.000F, 4.000F, 8.000F),
                PartPose.offsetAndRotation(2.500F, 17.500F, -3.000F, 0.000F, 0.000F, 0.000F));
        PartDefinition tail = root.addOrReplaceChild("tail", CubeListBuilder.create()
                        .texOffs(88, 0).addBox(-1.750F, 0.000F, 0.000F, 2.000F, 1.000F, 6.000F),
                PartPose.offsetAndRotation(0.000F, 18.000F, 4.000F, 0.350F, 0.000F, 0.000F));
        PartDefinition leg_right = root.addOrReplaceChild("leg_right", CubeListBuilder.create()
                        .texOffs(104, 0).addBox(-0.500F, 0.000F, -0.500F, 1.000F, 2.000F, 1.000F),
                PartPose.offsetAndRotation(-1.250F, 22.000F, 0.000F, 0.000F, 0.000F, 0.000F));
        PartDefinition leg_left = root.addOrReplaceChild("leg_left", CubeListBuilder.create()
                        .texOffs(108, 0).addBox(-0.500F, 0.000F, -0.500F, 1.000F, 2.000F, 1.000F),
                PartPose.offsetAndRotation(1.250F, 22.000F, 0.000F, 0.000F, 0.000F, 0.000F));
        return LayerDefinition.create(mesh, 128, 32);
    }

    public static LayerDefinition createIbis() {
        MeshDefinition mesh = new MeshDefinition();
        PartDefinition root = mesh.getRoot();
        PartDefinition body = root.addOrReplaceChild("body", CubeListBuilder.create()
                        .texOffs(0, 0).addBox(-3.000F, 0.000F, -5.000F, 6.000F, 6.000F, 10.000F),
                PartPose.offsetAndRotation(0.000F, 11.000F, 0.000F, 0.000F, 0.000F, 0.000F));
        PartDefinition head = root.addOrReplaceChild("head", CubeListBuilder.create()
                        .texOffs(32, 0).addBox(-1.500F, -2.000F, -2.000F, 3.000F, 3.000F, 3.000F)
                        .texOffs(44, 0).addBox(-0.500F, -0.500F, -8.000F, 1.000F, 1.000F, 6.000F),
                PartPose.offsetAndRotation(0.000F, 12.000F, -4.000F, 0.000F, 0.000F, 0.000F));
        PartDefinition wing_right = root.addOrReplaceChild("wing_right", CubeListBuilder.create()
                        .texOffs(58, 0).addBox(-1.000F, 0.000F, 0.000F, 1.000F, 5.000F, 10.000F),
                PartPose.offsetAndRotation(-3.000F, 11.500F, -4.000F, 0.000F, 0.000F, 0.000F));
        PartDefinition wing_left = root.addOrReplaceChild("wing_left", CubeListBuilder.create()
                        .texOffs(80, 0).addBox(0.000F, 0.000F, 0.000F, 1.000F, 5.000F, 10.000F),
                PartPose.offsetAndRotation(3.000F, 11.500F, -4.000F, 0.000F, 0.000F, 0.000F));
        PartDefinition tail = root.addOrReplaceChild("tail", CubeListBuilder.create()
                        .texOffs(102, 0).addBox(-2.000F, 0.000F, 0.000F, 3.000F, 1.000F, 4.000F),
                PartPose.offsetAndRotation(0.000F, 12.000F, 5.000F, 0.350F, 0.000F, 0.000F));
        PartDefinition leg_right = root.addOrReplaceChild("leg_right", CubeListBuilder.create()
                        .texOffs(116, 0).addBox(-0.500F, 0.000F, -0.500F, 1.000F, 7.000F, 1.000F),
                PartPose.offsetAndRotation(-1.500F, 17.000F, 0.000F, 0.000F, 0.000F, 0.000F));
        PartDefinition leg_left = root.addOrReplaceChild("leg_left", CubeListBuilder.create()
                        .texOffs(120, 0).addBox(-0.500F, 0.000F, -0.500F, 1.000F, 7.000F, 1.000F),
                PartPose.offsetAndRotation(1.500F, 17.000F, 0.000F, 0.000F, 0.000F, 0.000F));
        return LayerDefinition.create(mesh, 128, 32);
    }

    public static LayerDefinition createQueltehue() {
        MeshDefinition mesh = new MeshDefinition();
        PartDefinition root = mesh.getRoot();
        PartDefinition body = root.addOrReplaceChild("body", CubeListBuilder.create()
                        .texOffs(0, 0).addBox(-2.500F, 0.000F, -3.500F, 5.000F, 5.000F, 7.000F),
                PartPose.offsetAndRotation(0.000F, 13.000F, 0.000F, 0.000F, 0.000F, 0.000F));
        PartDefinition head = root.addOrReplaceChild("head", CubeListBuilder.create()
                        .texOffs(24, 0).addBox(-2.000F, -3.000F, -3.000F, 4.000F, 4.000F, 4.000F)
                        .texOffs(40, 0).addBox(-0.500F, -1.000F, -5.000F, 1.000F, 1.000F, 2.000F),
                PartPose.offsetAndRotation(0.000F, 14.000F, -2.500F, 0.000F, 0.000F, 0.000F));
        PartDefinition wing_right = root.addOrReplaceChild("wing_right", CubeListBuilder.create()
                        .texOffs(46, 0).addBox(-1.000F, 0.000F, 0.000F, 1.000F, 4.000F, 7.000F),
                PartPose.offsetAndRotation(-2.500F, 13.500F, -2.500F, 0.000F, 0.000F, 0.000F));
        PartDefinition wing_left = root.addOrReplaceChild("wing_left", CubeListBuilder.create()
                        .texOffs(62, 0).addBox(0.000F, 0.000F, 0.000F, 1.000F, 4.000F, 7.000F),
                PartPose.offsetAndRotation(2.500F, 13.500F, -2.500F, 0.000F, 0.000F, 0.000F));
        PartDefinition tail = root.addOrReplaceChild("tail", CubeListBuilder.create()
                        .texOffs(78, 0).addBox(-1.750F, 0.000F, 0.000F, 2.000F, 1.000F, 4.000F),
                PartPose.offsetAndRotation(0.000F, 14.000F, 3.500F, 0.350F, 0.000F, 0.000F));
        PartDefinition leg_right = root.addOrReplaceChild("leg_right", CubeListBuilder.create()
                        .texOffs(90, 0).addBox(-0.500F, 0.000F, -0.500F, 1.000F, 6.000F, 1.000F),
                PartPose.offsetAndRotation(-1.250F, 18.000F, 0.000F, 0.000F, 0.000F, 0.000F));
        PartDefinition leg_left = root.addOrReplaceChild("leg_left", CubeListBuilder.create()
                        .texOffs(94, 0).addBox(-0.500F, 0.000F, -0.500F, 1.000F, 6.000F, 1.000F),
                PartPose.offsetAndRotation(1.250F, 18.000F, 0.000F, 0.000F, 0.000F, 0.000F));
        return LayerDefinition.create(mesh, 128, 32);
    }

    public static LayerDefinition createCachana() {
        MeshDefinition mesh = new MeshDefinition();
        PartDefinition root = mesh.getRoot();
        PartDefinition body = root.addOrReplaceChild("body", CubeListBuilder.create()
                        .texOffs(0, 0).addBox(-2.000F, 0.000F, -3.000F, 4.000F, 4.000F, 6.000F),
                PartPose.offsetAndRotation(0.000F, 18.000F, 0.000F, 0.000F, 0.000F, 0.000F));
        PartDefinition head = root.addOrReplaceChild("head", CubeListBuilder.create()
                        .texOffs(20, 0).addBox(-2.000F, -3.000F, -3.000F, 4.000F, 4.000F, 4.000F)
                        .texOffs(36, 0).addBox(-0.500F, -1.000F, -4.000F, 1.000F, 1.000F, 1.000F),
                PartPose.offsetAndRotation(0.000F, 19.000F, -2.000F, 0.000F, 0.000F, 0.000F));
        PartDefinition wing_right = root.addOrReplaceChild("wing_right", CubeListBuilder.create()
                        .texOffs(40, 0).addBox(-1.000F, 0.000F, 0.000F, 1.000F, 3.000F, 6.000F),
                PartPose.offsetAndRotation(-2.000F, 18.500F, -2.000F, 0.000F, 0.000F, 0.000F));
        PartDefinition wing_left = root.addOrReplaceChild("wing_left", CubeListBuilder.create()
                        .texOffs(54, 0).addBox(0.000F, 0.000F, 0.000F, 1.000F, 3.000F, 6.000F),
                PartPose.offsetAndRotation(2.000F, 18.500F, -2.000F, 0.000F, 0.000F, 0.000F));
        PartDefinition tail = root.addOrReplaceChild("tail", CubeListBuilder.create()
                        .texOffs(68, 0).addBox(-1.500F, 0.000F, 0.000F, 2.000F, 1.000F, 8.000F),
                PartPose.offsetAndRotation(0.000F, 19.000F, 3.000F, 0.350F, 0.000F, 0.000F));
        PartDefinition leg_right = root.addOrReplaceChild("leg_right", CubeListBuilder.create()
                        .texOffs(88, 0).addBox(-0.500F, 0.000F, -0.500F, 1.000F, 2.000F, 1.000F),
                PartPose.offsetAndRotation(-1.000F, 22.000F, 0.000F, 0.000F, 0.000F, 0.000F));
        PartDefinition leg_left = root.addOrReplaceChild("leg_left", CubeListBuilder.create()
                        .texOffs(92, 0).addBox(-0.500F, 0.000F, -0.500F, 1.000F, 2.000F, 1.000F),
                PartPose.offsetAndRotation(1.000F, 22.000F, 0.000F, 0.000F, 0.000F, 0.000F));
        return LayerDefinition.create(mesh, 128, 32);
    }

    public static LayerDefinition createCondor() {
        MeshDefinition mesh = new MeshDefinition();
        PartDefinition root = mesh.getRoot();
        PartDefinition body = root.addOrReplaceChild("body", CubeListBuilder.create()
                        .texOffs(0, 0).addBox(-4.500F, 0.000F, -7.000F, 9.000F, 9.000F, 14.000F),
                PartPose.offsetAndRotation(0.000F, 10.000F, 0.000F, 0.000F, 0.000F, 0.000F));
        PartDefinition head = root.addOrReplaceChild("head", CubeListBuilder.create()
                        .texOffs(46, 0).addBox(-2.500F, -4.000F, -4.000F, 5.000F, 5.000F, 5.000F)
                        .texOffs(66, 0).addBox(-0.500F, -1.500F, -7.000F, 1.000F, 1.000F, 3.000F),
                PartPose.offsetAndRotation(0.000F, 11.000F, -6.000F, 0.000F, 0.000F, 0.000F));
        PartDefinition wing_right = root.addOrReplaceChild("wing_right", CubeListBuilder.create()
                        .texOffs(74, 0).addBox(-1.000F, 0.000F, 0.000F, 1.000F, 8.000F, 14.000F),
                PartPose.offsetAndRotation(-4.500F, 10.500F, -6.000F, 0.000F, 0.000F, 0.000F));
        PartDefinition wing_left = root.addOrReplaceChild("wing_left", CubeListBuilder.create()
                        .texOffs(0, 23).addBox(0.000F, 0.000F, 0.000F, 1.000F, 8.000F, 14.000F),
                PartPose.offsetAndRotation(4.500F, 10.500F, -6.000F, 0.000F, 0.000F, 0.000F));
        PartDefinition tail = root.addOrReplaceChild("tail", CubeListBuilder.create()
                        .texOffs(30, 23).addBox(-2.750F, 0.000F, 0.000F, 4.000F, 1.000F, 7.000F),
                PartPose.offsetAndRotation(0.000F, 11.000F, 7.000F, 0.350F, 0.000F, 0.000F));
        PartDefinition leg_right = root.addOrReplaceChild("leg_right", CubeListBuilder.create()
                        .texOffs(52, 23).addBox(-0.500F, 0.000F, -0.500F, 1.000F, 5.000F, 1.000F),
                PartPose.offsetAndRotation(-2.250F, 19.000F, 0.000F, 0.000F, 0.000F, 0.000F));
        PartDefinition leg_left = root.addOrReplaceChild("leg_left", CubeListBuilder.create()
                        .texOffs(56, 23).addBox(-0.500F, 0.000F, -0.500F, 1.000F, 5.000F, 1.000F),
                PartPose.offsetAndRotation(2.250F, 19.000F, 0.000F, 0.000F, 0.000F, 0.000F));
        return LayerDefinition.create(mesh, 128, 64);
    }

    private SpeciesLayers() {}
}
