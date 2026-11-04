package com.regnum_lapideum.client.entity;

import net.minecraft.client.animation.KeyframeAnimation;
import net.minecraft.client.model.EntityModel;
import net.minecraft.client.model.geom.ModelPart;
import net.minecraft.client.model.geom.PartPose;
import net.minecraft.client.model.geom.builders.*;
import net.minecraft.util.Mth;

public class SiliCatoEntityModel extends EntityModel<SiliCatoEntityRenderState> {
	private final KeyframeAnimation idleAnimation;
	private final KeyframeAnimation walkAnimation;
	private final KeyframeAnimation sitAnimation;

	public SiliCatoEntityModel(ModelPart root) {
		super(root);
		this.idleAnimation = SiliCatoAnimations.IDLE.bake(root);
		this.walkAnimation = SiliCatoAnimations.WALKING.bake(root);
		this.sitAnimation = SiliCatoAnimations.SIT.bake(root);
	}

	public static LayerDefinition createBodyLayer() {
		MeshDefinition meshdefinition = new MeshDefinition();
		PartDefinition root = meshdefinition.getRoot();

		PartDefinition bone = root.addOrReplaceChild("bone",
				CubeListBuilder.create().texOffs(16, 0).addBox(-2.0F, -0.5F, -2.0F, 4.0F, 3.0F, 4.0F, new CubeDeformation(1.0F)),
				PartPose.offset(0.0F, 20.0F, 0.0F));

		PartDefinition legs = bone.addOrReplaceChild("legs", CubeListBuilder.create(),
				PartPose.offset(0.0F, 3.5F, 0.0F));

		legs.addOrReplaceChild("front_legs",
				CubeListBuilder.create()
						.texOffs(8, 16).addBox(2.0F, -1.0F, -2.0F, 1.0F, 1.0F, 1.0F, new CubeDeformation(0.5F))
						.texOffs(8, 18).addBox(-3.0F, -1.0F, -2.0F, 1.0F, 1.0F, 1.0F, new CubeDeformation(0.5F)),
				PartPose.offset(0.0F, 0.0F, -1.0F));

		legs.addOrReplaceChild("back_legs",
				CubeListBuilder.create()
						.texOffs(8, 16).addBox(2.0F, -1.0F, 1.0F, 1.0F, 1.0F, 1.0F, new CubeDeformation(0.5F))
						.texOffs(8, 18).addBox(-3.0F, -1.0F, 1.0F, 1.0F, 1.0F, 1.0F, new CubeDeformation(0.5F)),
				PartPose.offset(0.0F, 0.0F, 1.0F));

		PartDefinition back = bone.addOrReplaceChild("back", CubeListBuilder.create(),
				PartPose.offsetAndRotation(0.0F, -4.5F, 0.0F, -0.1745F, 0.0F, 0.0F));

		back.addOrReplaceChild("halfcluster1_r1",
				CubeListBuilder.create().texOffs(0, 14).mirror().addBox(0.0F, -3.0F, -2.9902F, 0.0F, 6.0F, 6.0F, new CubeDeformation(0.0F)).mirror(false),
				PartPose.offsetAndRotation(0.0F, 0.0F, 1.9602F, 0.0F, -0.7854F, 0.0F));

		back.addOrReplaceChild("halfcluster2_r1",
				CubeListBuilder.create().texOffs(0, 20).mirror().addBox(-0.2031F, -3.0F, -3.0898F, 0.0F, 6.0F, 6.0F, new CubeDeformation(0.0F)).mirror(false),
				PartPose.offsetAndRotation(0.2031F, 0.0F, 1.8898F, 0.0F, 0.7854F, 0.0F));

		return LayerDefinition.create(meshdefinition, 32, 32);
	}

	@Override
	public void setupAnim(SiliCatoEntityRenderState state) {
		super.setupAnim(state);
		this.walkAnimation.applyWalk(state.walkAnimationPos, state.walkAnimationSpeed, 2.0F, 2.5F);
		this.idleAnimation.apply(state.idleAnimationState, state.ageInTicks);
		this.sitAnimation.apply(state.sitAnimationState, state.ageInTicks);

		float walkPos = state.isBaby ? state.walkAnimationPos : state.walkAnimationPos * 3.0F;
		this.walkAnimation.applyWalk(walkPos, state.walkAnimationSpeed, 2.0F, 2.5F); // esto
		// lo modifico yo a mano pa q caminen mas rapido d lo q animé
	}
}