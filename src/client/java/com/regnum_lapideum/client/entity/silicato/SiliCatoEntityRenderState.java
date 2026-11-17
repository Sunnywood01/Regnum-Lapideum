package com.regnum_lapideum.client.entity.silicato;

import net.minecraft.client.renderer.entity.state.LivingEntityRenderState;
import net.minecraft.world.entity.AnimationState;

public class SiliCatoEntityRenderState extends LivingEntityRenderState {
        public final AnimationState idleAnimationState = new AnimationState();
        public int variant;
        public final AnimationState sitAnimationState = new AnimationState();
}