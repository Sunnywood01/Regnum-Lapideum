package com.regnum_lapideum.client;

import com.regnum_lapideum.RegnumLapideum;
import com.regnum_lapideum.client.entity.ModEntityModelLayers;
import com.regnum_lapideum.client.entity.bore.BoreEntityModel;
import com.regnum_lapideum.client.entity.bore.BoreEntityRenderer;
import com.regnum_lapideum.client.entity.silicato.SiliCatoEntityRenderer;
import com.regnum_lapideum.entity.ModEntityTypes;
import com.regnum_lapideum.client.entity.silicato.SiliCatoEntityModel;
import com.regnum_lapideum.particle.ModParticles;
import net.fabricmc.api.ClientModInitializer;
import net.fabricmc.fabric.api.client.particle.v1.ParticleProviderRegistry;
import net.fabricmc.fabric.api.client.rendering.v1.EntityRendererRegistry;
import net.fabricmc.fabric.api.client.rendering.v1.ModelLayerRegistry;
import net.minecraft.client.particle.EndRodParticle;
import net.minecraft.client.particle.FlameParticle;
import net.minecraft.client.renderer.entity.EntityRenderers;
import net.minecraft.client.renderer.entity.ThrownItemRenderer;

public class RegnumLapideumClient implements ClientModInitializer {
	@Override
	public void onInitializeClient() {
		// This entrypoint is suitable for setting up client-specific logic, such as rendering.
		EntityRenderers.register(
				ModEntityTypes.IRON_BALL,context -> new ThrownItemRenderer<>(context, 0.5F, false)
		);
		EntityRenderers.register(ModEntityTypes.ROCK, ThrownItemRenderer::new);

		ModelLayerRegistry.registerModelLayer(ModEntityModelLayers.SILI_CATO, SiliCatoEntityModel::createBodyLayer);
		EntityRenderers.register(ModEntityTypes.SILI_CATO, SiliCatoEntityRenderer::new);
		MineralTooltips.register();

		ModelLayerRegistry.registerModelLayer(ModEntityModelLayers.BORE, BoreEntityModel::createBodyLayer);
		EntityRenderers.register(ModEntityTypes.BORE, BoreEntityRenderer::new);

		// PARTICULAS
		// For this example, we will use the flame particle behaviour.
		ParticleProviderRegistry.getInstance().register(ModParticles.SULFUR_FLAME, FlameParticle.Provider::new);
		ParticleProviderRegistry.getInstance().register(ModParticles.AMETHYST_RESONANCE, EndRodParticle.Provider::new);
		ParticleProviderRegistry.getInstance().register(ModParticles.CITRINE_STUN, EndRodParticle.Provider::new);
		ParticleProviderRegistry.getInstance().register(ModParticles.ROSE_HEAL, EndRodParticle.Provider::new);
		ParticleProviderRegistry.getInstance().register(ModParticles.SULFUR_FUMES, EndRodParticle.Provider::new);

	}
}