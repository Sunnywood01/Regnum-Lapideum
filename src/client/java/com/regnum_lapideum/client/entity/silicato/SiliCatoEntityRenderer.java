package com.regnum_lapideum.client.entity.silicato;

import com.mojang.blaze3d.vertex.PoseStack;
import com.regnum_lapideum.RegnumLapideum;
import com.regnum_lapideum.client.entity.ModEntityModelLayers;
import com.regnum_lapideum.entity.SiliCatoEntity;
import net.minecraft.client.renderer.entity.EntityRendererProvider;
import net.minecraft.client.renderer.entity.MobRenderer;
import net.minecraft.resources.Identifier;

public class SiliCatoEntityRenderer extends MobRenderer<SiliCatoEntity, SiliCatoEntityRenderState, SiliCatoEntityModel> {
    private static final Identifier[] TEXTURES = {
            RegnumLapideum.id("textures/entity/sili_cato_0.png"),
            RegnumLapideum.id("textures/entity/sili_cato_1.png"),
            RegnumLapideum.id("textures/entity/sili_cato_2.png")
    };

    public SiliCatoEntityRenderer(EntityRendererProvider.Context context) {
        super(context, new SiliCatoEntityModel(context.bakeLayer(ModEntityModelLayers.SILI_CATO)), 0.25f); // 0.375 shadow radius
    }

    @Override
    protected void scale(SiliCatoEntityRenderState state, PoseStack poseStack) {
        poseStack.scale(1.5F, 1.5F, 1.5F);
        super.scale(state, poseStack);
        if (state.isBaby) {
            poseStack.scale(1.0F, 1.0F, 1.0F);
        }
    }

    @Override
    public SiliCatoEntityRenderState createRenderState() {
        return new SiliCatoEntityRenderState();
    }

    @Override
    public Identifier getTextureLocation(SiliCatoEntityRenderState state) {
        return TEXTURES[state.variant];
    }



    @Override
    public void extractRenderState(SiliCatoEntity entity, SiliCatoEntityRenderState state, float partialTick) {
        super.extractRenderState(entity, state, partialTick);
        state.idleAnimationState.copyFrom(entity.idleAnimationState);
        state.variant = entity.getVariant();
        state.sitAnimationState.copyFrom(entity.sitAnimationState);
    }
}