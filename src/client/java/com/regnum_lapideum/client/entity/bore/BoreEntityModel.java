package com.regnum_lapideum.client.entity.bore;

import net.minecraft.client.animation.KeyframeAnimation;
import net.minecraft.client.model.EntityModel;
import net.minecraft.client.model.geom.ModelPart;
import net.minecraft.client.model.geom.PartPose;
import net.minecraft.client.model.geom.builders.*;
import net.minecraft.world.entity.Entity;

public class BoreEntityModel extends EntityModel<BoreEntityRenderState> {

    private final ModelPart head;
    private final ModelPart rocks;
    private final ModelPart extra;
    private final ModelPart dripstones;
    private final KeyframeAnimation idleAnimation;
    private final KeyframeAnimation burrowAnimation;

    public BoreEntityModel(ModelPart root) {
        super(root);
        ModelPart bone = root.getChild("bone");
        this.head = bone.getChild("head");
        this.rocks = bone.getChild("rocks");
        this.extra = bone.getChild("extra");
        this.dripstones = bone.getChild("dripstones");
        this.idleAnimation = BoreAnimations.idle.bake(root);
        this.burrowAnimation = BoreAnimations.burrow.bake(root);
    }

    public static LayerDefinition createBodyLayer() {
        MeshDefinition meshdefinition = new MeshDefinition();
        PartDefinition partdefinition = meshdefinition.getRoot();

        PartDefinition bone = partdefinition.addOrReplaceChild("bone", CubeListBuilder.create(), PartPose.offset(0.0F, 0.0F, 0.0F));

        PartDefinition head = bone.addOrReplaceChild("head", CubeListBuilder.create().texOffs(0, 0).addBox(-3.8062F, -3.9898F, -3.8538F, 8.0F, 8.0F, 8.0F, new CubeDeformation(0.0F)), PartPose.offset(0.0F, 0.0F, 0.0F));

        PartDefinition crystal = head.addOrReplaceChild("crystal", CubeListBuilder.create().texOffs(44, 3).addBox(-2.5F, -2.7617F, -2.5F, 5.0F, 8.0F, 5.0F, new CubeDeformation(-0.4F)), PartPose.offsetAndRotation(0.1938F, -5.4898F, 0.1462F, 3.1416F, -0.7854F, 0.0F));

        PartDefinition bl_r1 = crystal.addOrReplaceChild("bl_r1", CubeListBuilder.create().texOffs(48, 21).addBox(-2.0F, -5.5F, -2.0F, 4.0F, 6.0F, 4.0F, new CubeDeformation(-0.4F)), PartPose.offsetAndRotation(5.0F, 1.7383F, 0.0F, 0.0F, 0.0F, -0.6109F));

        PartDefinition fl_r1 = crystal.addOrReplaceChild("fl_r1", CubeListBuilder.create().texOffs(47, 3).mirror().addBox(-2.0F, -5.5F, -2.0F, 4.0F, 6.0F, 4.0F, new CubeDeformation(-0.4F)).mirror(false), PartPose.offsetAndRotation(0.0F, 1.7383F, 5.0F, 0.6109F, 0.0F, 0.0F));

        PartDefinition br_r1 = crystal.addOrReplaceChild("br_r1", CubeListBuilder.create().texOffs(44, 5).mirror().addBox(-2.0F, -5.5F, -2.0F, 4.0F, 6.0F, 4.0F, new CubeDeformation(-0.4F)).mirror(false), PartPose.offsetAndRotation(0.0F, 1.7383F, -5.0F, -0.6109F, 0.0F, 0.0F));

        PartDefinition fr_r1 = crystal.addOrReplaceChild("fr_r1", CubeListBuilder.create().texOffs(48, 22).mirror().addBox(-2.0F, -5.5F, -2.0F, 4.0F, 6.0F, 4.0F, new CubeDeformation(-0.4F)).mirror(false), PartPose.offsetAndRotation(-5.0F, 1.7383F, 0.0F, 0.0F, 0.0F, 0.6109F));

        PartDefinition rocks = bone.addOrReplaceChild("rocks", CubeListBuilder.create(), PartPose.offset(0.0F, 6.0F, 0.0F));

        PartDefinition bl = rocks.addOrReplaceChild("bl", CubeListBuilder.create().texOffs(32, 0).addBox(-2.0F, -2.0F, -2.0F, 4.0F, 4.0F, 4.0F, new CubeDeformation(0.0F)), PartPose.offset(7.0F, 0.0F, 7.0F));

        PartDefinition crystal2 = bl.addOrReplaceChild("crystal2", CubeListBuilder.create().texOffs(44, 3).addBox(-2.5F, -2.7617F, -2.5F, 5.0F, 8.0F, 5.0F, new CubeDeformation(-1.2F)), PartPose.offsetAndRotation(0.0F, -1.5F, 0.0F, 3.1416F, 0.0F, 0.0F));

        PartDefinition bl_r2 = crystal2.addOrReplaceChild("bl_r2", CubeListBuilder.create().texOffs(48, 21).addBox(-2.0F, -5.5F, -2.0F, 4.0F, 6.0F, 4.0F, new CubeDeformation(-1.2F)), PartPose.offsetAndRotation(3.0F, 2.7383F, 0.0F, 0.0F, 0.0F, -0.6109F));

        PartDefinition fl_r2 = crystal2.addOrReplaceChild("fl_r2", CubeListBuilder.create().texOffs(47, 3).mirror().addBox(-2.0F, -5.5F, -2.0F, 4.0F, 6.0F, 4.0F, new CubeDeformation(-1.2F)).mirror(false), PartPose.offsetAndRotation(0.0F, 2.7383F, 3.0F, 0.6109F, 0.0F, 0.0F));

        PartDefinition br_r2 = crystal2.addOrReplaceChild("br_r2", CubeListBuilder.create().texOffs(44, 5).mirror().addBox(-2.0F, -5.5F, -2.0F, 4.0F, 6.0F, 4.0F, new CubeDeformation(-1.2F)).mirror(false), PartPose.offsetAndRotation(0.0F, 2.7383F, -3.0F, -0.6109F, 0.0F, 0.0F));

        PartDefinition fr_r2 = crystal2.addOrReplaceChild("fr_r2", CubeListBuilder.create().texOffs(48, 22).mirror().addBox(-2.0F, -5.5F, -2.0F, 4.0F, 6.0F, 4.0F, new CubeDeformation(-1.2F)).mirror(false), PartPose.offsetAndRotation(-3.0F, 2.7383F, 0.0F, 0.0F, 0.0F, 0.6109F));

        PartDefinition fl = rocks.addOrReplaceChild("fl", CubeListBuilder.create().texOffs(32, 0).addBox(-2.0F, -1.25F, -2.0F, 4.0F, 4.0F, 4.0F, new CubeDeformation(0.0F)), PartPose.offset(7.0F, -0.75F, -7.0F));

        PartDefinition crystal3 = fl.addOrReplaceChild("crystal3", CubeListBuilder.create().texOffs(44, 3).addBox(-2.5F, -2.7617F, -2.5F, 5.0F, 8.0F, 5.0F, new CubeDeformation(-1.2F)), PartPose.offsetAndRotation(0.0F, -0.75F, 0.0F, 3.1416F, 0.0F, 0.0F));

        PartDefinition bl_r3 = crystal3.addOrReplaceChild("bl_r3", CubeListBuilder.create().texOffs(48, 21).addBox(-2.0F, -5.5F, -2.0F, 4.0F, 6.0F, 4.0F, new CubeDeformation(-1.2F)), PartPose.offsetAndRotation(3.0F, 2.7383F, 0.0F, 0.0F, 0.0F, -0.6109F));

        PartDefinition fl_r3 = crystal3.addOrReplaceChild("fl_r3", CubeListBuilder.create().texOffs(47, 3).mirror().addBox(-2.0F, -5.5F, -2.0F, 4.0F, 6.0F, 4.0F, new CubeDeformation(-1.2F)).mirror(false), PartPose.offsetAndRotation(0.0F, 2.7383F, 3.0F, 0.6109F, 0.0F, 0.0F));

        PartDefinition br_r3 = crystal3.addOrReplaceChild("br_r3", CubeListBuilder.create().texOffs(44, 5).mirror().addBox(-2.0F, -5.5F, -2.0F, 4.0F, 6.0F, 4.0F, new CubeDeformation(-1.2F)).mirror(false), PartPose.offsetAndRotation(0.0F, 2.7383F, -3.0F, -0.6109F, 0.0F, 0.0F));

        PartDefinition fr_r3 = crystal3.addOrReplaceChild("fr_r3", CubeListBuilder.create().texOffs(48, 22).mirror().addBox(-2.0F, -5.5F, -2.0F, 4.0F, 6.0F, 4.0F, new CubeDeformation(-1.2F)).mirror(false), PartPose.offsetAndRotation(-3.0F, 2.7383F, 0.0F, 0.0F, 0.0F, 0.6109F));

        PartDefinition fr = rocks.addOrReplaceChild("fr", CubeListBuilder.create().texOffs(32, 0).addBox(-2.0F, -0.85F, -2.0F, 4.0F, 4.0F, 4.0F, new CubeDeformation(0.0F)), PartPose.offset(-7.0F, -1.15F, -7.0F));

        PartDefinition crystal4 = fr.addOrReplaceChild("crystal4", CubeListBuilder.create().texOffs(44, 3).addBox(-2.5F, -3.5617F, -2.5F, 5.0F, 8.0F, 5.0F, new CubeDeformation(-1.2F)), PartPose.offsetAndRotation(0.0F, -1.15F, 0.0F, 3.1416F, 0.0F, 0.0F));

        PartDefinition bl_r4 = crystal4.addOrReplaceChild("bl_r4", CubeListBuilder.create().texOffs(48, 21).addBox(-2.0F, -5.5F, -2.0F, 4.0F, 6.0F, 4.0F, new CubeDeformation(-1.2F)), PartPose.offsetAndRotation(3.0F, 1.9383F, 0.0F, 0.0F, 0.0F, -0.6109F));

        PartDefinition fl_r4 = crystal4.addOrReplaceChild("fl_r4", CubeListBuilder.create().texOffs(47, 3).mirror().addBox(-2.0F, -5.5F, -2.0F, 4.0F, 6.0F, 4.0F, new CubeDeformation(-1.2F)).mirror(false), PartPose.offsetAndRotation(0.0F, 1.9383F, 3.0F, 0.6109F, 0.0F, 0.0F));

        PartDefinition br_r4 = crystal4.addOrReplaceChild("br_r4", CubeListBuilder.create().texOffs(44, 5).mirror().addBox(-2.0F, -5.5F, -2.0F, 4.0F, 6.0F, 4.0F, new CubeDeformation(-1.2F)).mirror(false), PartPose.offsetAndRotation(0.0F, 1.9383F, -3.0F, -0.6109F, 0.0F, 0.0F));

        PartDefinition fr_r4 = crystal4.addOrReplaceChild("fr_r4", CubeListBuilder.create().texOffs(48, 22).mirror().addBox(-2.0F, -5.5F, -2.0F, 4.0F, 6.0F, 4.0F, new CubeDeformation(-1.2F)).mirror(false), PartPose.offsetAndRotation(-3.0F, 1.9383F, 0.0F, 0.0F, 0.0F, 0.6109F));

        PartDefinition br = rocks.addOrReplaceChild("br", CubeListBuilder.create().texOffs(32, 0).addBox(-2.0F, -1.25F, -2.0F, 4.0F, 4.0F, 4.0F, new CubeDeformation(0.0F)), PartPose.offset(-7.0F, -0.75F, 7.0F));

        PartDefinition crystal5 = br.addOrReplaceChild("crystal5", CubeListBuilder.create().texOffs(44, 3).addBox(-2.5F, -2.7617F, -2.5F, 5.0F, 8.0F, 5.0F, new CubeDeformation(-1.2F)), PartPose.offsetAndRotation(0.0F, -0.75F, 0.0F, 3.1416F, 0.0F, 0.0F));

        PartDefinition bl_r5 = crystal5.addOrReplaceChild("bl_r5", CubeListBuilder.create().texOffs(48, 21).addBox(-2.0F, -5.5F, -2.0F, 4.0F, 6.0F, 4.0F, new CubeDeformation(-1.2F)), PartPose.offsetAndRotation(3.0F, 2.7383F, 0.0F, 0.0F, 0.0F, -0.6109F));

        PartDefinition fl_r5 = crystal5.addOrReplaceChild("fl_r5", CubeListBuilder.create().texOffs(47, 3).mirror().addBox(-2.0F, -5.5F, -2.0F, 4.0F, 6.0F, 4.0F, new CubeDeformation(-1.2F)).mirror(false), PartPose.offsetAndRotation(0.0F, 2.7383F, 3.0F, 0.6109F, 0.0F, 0.0F));

        PartDefinition br_r5 = crystal5.addOrReplaceChild("br_r5", CubeListBuilder.create().texOffs(44, 5).mirror().addBox(-2.0F, -5.5F, -2.0F, 4.0F, 6.0F, 4.0F, new CubeDeformation(-1.2F)).mirror(false), PartPose.offsetAndRotation(0.0F, 2.7383F, -3.0F, -0.6109F, 0.0F, 0.0F));

        PartDefinition fr_r5 = crystal5.addOrReplaceChild("fr_r5", CubeListBuilder.create().texOffs(48, 22).mirror().addBox(-2.0F, -5.5F, -2.0F, 4.0F, 6.0F, 4.0F, new CubeDeformation(-1.2F)).mirror(false), PartPose.offsetAndRotation(-3.0F, 2.7383F, 0.0F, 0.0F, 0.0F, 0.6109F));

        PartDefinition extra = bone.addOrReplaceChild("extra", CubeListBuilder.create(), PartPose.offset(0.0F, 11.0F, 0.0F));

        PartDefinition right = extra.addOrReplaceChild("right", CubeListBuilder.create(), PartPose.offset(-9.0F, 0.0F, 0.0F));

        PartDefinition stick4_r1 = right.addOrReplaceChild("stick4_r1", CubeListBuilder.create().texOffs(0, 20).mirror().addBox(-1.0F, -6.0F, -1.0F, 2.0F, 8.0F, 2.0F, new CubeDeformation(0.0F)).mirror(false), PartPose.offsetAndRotation(6.0F, 0.0F, 0.0F, 0.0F, 0.0F, -0.1745F));

        PartDefinition stick4_r2 = right.addOrReplaceChild("stick4_r2", CubeListBuilder.create().texOffs(0, 20).addBox(-1.0F, -6.0F, -1.0F, 2.0F, 8.0F, 2.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(9.0F, 0.0F, -3.0F, -0.1745F, 3.1416F, 0.0F));

        PartDefinition left = extra.addOrReplaceChild("left", CubeListBuilder.create(), PartPose.offset(9.0F, 0.0F, 0.0F));

        PartDefinition stick3_r1 = left.addOrReplaceChild("stick3_r1", CubeListBuilder.create().texOffs(0, 20).addBox(-1.0F, -6.0F, -1.0F, 2.0F, 8.0F, 2.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-6.0F, 0.0F, 0.0F, 0.0F, -1.5708F, 0.1745F));

        PartDefinition stick5_r1 = left.addOrReplaceChild("stick5_r1", CubeListBuilder.create().texOffs(0, 20).addBox(-1.0F, -6.0F, -1.0F, 2.0F, 8.0F, 2.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-9.0F, 0.0F, 3.0F, -1.5708F, 1.3963F, -1.5708F));

        PartDefinition dripstones = bone.addOrReplaceChild("dripstones", CubeListBuilder.create(), PartPose.offset(0.0F, 14.0F, -0.3333F));

        PartDefinition dripstone_l = dripstones.addOrReplaceChild("dripstone_l", CubeListBuilder.create().texOffs(19, 17).addBox(-3.0F, 0.0F, -3.0F, 6.0F, 2.0F, 6.0F, new CubeDeformation(0.0F))
                .texOffs(16, 23).addBox(-2.0F, 2.0F, -2.0F, 4.0F, 2.0F, 4.0F, new CubeDeformation(0.0F))
                .texOffs(30, 24).addBox(-1.0F, 4.0F, -1.0F, 2.0F, 2.0F, 2.0F, new CubeDeformation(0.0F)), PartPose.offset(4.0F, 0.0F, -2.6667F));

        PartDefinition dripstone_b = dripstones.addOrReplaceChild("dripstone_b", CubeListBuilder.create().texOffs(16, 28).addBox(-1.0F, 4.0F, -1.0F, 2.0F, 2.0F, 2.0F, new CubeDeformation(0.0F))
                .texOffs(19, 17).mirror().addBox(-3.0F, 0.0F, -3.0F, 6.0F, 2.0F, 6.0F, new CubeDeformation(0.0F)).mirror(false)
                .texOffs(16, 24).mirror().addBox(-2.0F, 2.0F, -2.0F, 4.0F, 2.0F, 4.0F, new CubeDeformation(0.0F)).mirror(false), PartPose.offset(0.0F, 0.0F, 5.3333F));

        PartDefinition dripstone_r = dripstones.addOrReplaceChild("dripstone_r", CubeListBuilder.create().texOffs(16, 28).addBox(-1.0F, 4.0F, -1.0F, 2.0F, 2.0F, 2.0F, new CubeDeformation(0.0F))
                .texOffs(21, 17).mirror().addBox(-3.0F, 0.0F, -3.0F, 6.0F, 2.0F, 6.0F, new CubeDeformation(0.0F)).mirror(false)
                .texOffs(16, 23).mirror().addBox(-2.0F, 2.0F, -2.0F, 4.0F, 2.0F, 4.0F, new CubeDeformation(0.0F)).mirror(false), PartPose.offset(-4.0F, 0.0F, -2.6667F));

        return LayerDefinition.create(meshdefinition, 64, 32);
    }

    @Override
    public void setupAnim(BoreEntityRenderState state) {
        super.setupAnim(state);
        this.root.y = 4.0F;
        this.head.yRot = state.yRot * ((float) Math.PI / 180F);
        this.head.xRot = state.xRot * ((float) Math.PI / 180F);
        this.idleAnimation.apply(state.idleAnimationState, state.ageInTicks);
        this.burrowAnimation.apply(state.burrowAnimationState, state.ageInTicks, 2.0F);
    }
}