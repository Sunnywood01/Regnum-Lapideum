package com.regnum_lapideum.client;

import com.regnum_lapideum.entity.ModEntityTypes;
import net.fabricmc.api.ClientModInitializer;
import net.minecraft.client.renderer.entity.EntityRenderers;
import net.minecraft.client.renderer.entity.ThrownItemRenderer;

public class RegnumLapideumClient implements ClientModInitializer {
	@Override
	public void onInitializeClient() {
		// This entrypoint is suitable for setting up client-specific logic, such as rendering.
		EntityRenderers.register(
				ModEntityTypes.IRON_BALL,
				context -> new ThrownItemRenderer<>(context, 0.5F, false)
		);
	}
}