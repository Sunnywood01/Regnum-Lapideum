package com.regnum_lapideum.client.entity.bore;

import net.minecraft.client.renderer.entity.state.LivingEntityRenderState;
import net.minecraft.world.entity.AnimationState;

public class BoreEntityRenderState extends LivingEntityRenderState {

    public final AnimationState burrowAnimationState = new AnimationState();
    public final AnimationState idleAnimationState = new AnimationState();

}