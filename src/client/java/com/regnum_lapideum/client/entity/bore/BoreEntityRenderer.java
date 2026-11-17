package com.regnum_lapideum.client.entity.bore;

import com.regnum_lapideum.RegnumLapideum;
import com.regnum_lapideum.client.entity.ModEntityModelLayers;
import com.regnum_lapideum.entity.BoreEntity;
import net.minecraft.client.renderer.entity.EntityRendererProvider;
import net.minecraft.client.renderer.entity.MobRenderer;
import net.minecraft.resources.Identifier;

public class BoreEntityRenderer extends MobRenderer<BoreEntity, BoreEntityRenderState, BoreEntityModel> {
    private static final Identifier TEXTURE = RegnumLapideum.id("textures/entity/bore.png");

    public BoreEntityRenderer(EntityRendererProvider.Context context) {
        super(context, new BoreEntityModel(context.bakeLayer(ModEntityModelLayers.BORE)), 0.6f);
    }

    @Override
    public BoreEntityRenderState createRenderState() {
        return new BoreEntityRenderState();
    }

    @Override
    public void extractRenderState(BoreEntity entity, BoreEntityRenderState state, float partialTick) {
        super.extractRenderState(entity, state, partialTick);
        state.idleAnimationState.copyFrom(entity.idleAnimationState);
        state.burrowAnimationState.copyFrom(entity.burrowAnimationState);
    }

    @Override
    public Identifier getTextureLocation(BoreEntityRenderState state) {
        return TEXTURE;
    }
}
