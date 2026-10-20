package com.regnum_lapideum;

import com.regnum_lapideum.block.ModBlocks;
import com.regnum_lapideum.effect.ModEffects;
import com.regnum_lapideum.entity.ModEntityTypes;
import com.regnum_lapideum.feature.ModFeatures;
import com.regnum_lapideum.hammer.HammerBreaking;
import com.regnum_lapideum.item.IronBallsItem;
import com.regnum_lapideum.item.ModItems;
import com.regnum_lapideum.item.PyriteGunItem;
import com.regnum_lapideum.item.RockHammerItem;
import com.regnum_lapideum.potion.ModPotions;
import com.regnum_lapideum.worldgen.RegnumLapideumWorldPlacedFeatures;
import net.fabricmc.api.ModInitializer;

import net.fabricmc.fabric.api.biome.v1.BiomeModifications;
import net.fabricmc.fabric.api.biome.v1.BiomeSelectors;
import net.fabricmc.fabric.api.registry.FabricPotionBrewingBuilder;
import net.minecraft.core.Registry;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.resources.Identifier;

import net.minecraft.world.item.Items;
import net.minecraft.world.item.alchemy.Potions;
import net.minecraft.world.level.levelgen.GenerationStep;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import static com.regnum_lapideum.effect.ModEffects.DIMINISH;
import static com.regnum_lapideum.item.ModItems.CUSTOM_CREATIVE_TAB;
import static com.regnum_lapideum.item.ModItems.CUSTOM_CREATIVE_TAB_KEY;
import static com.regnum_lapideum.potion.ModPotions.DIMINISH_POTION;
import static com.regnum_lapideum.potion.ModPotions.DIMINISH_POTION_II;

public class RegnumLapideum implements ModInitializer {
	public static final String MOD_ID = "regnum_lapideum";

	// This logger is used to write text to the console and the log file.
	// It is considered best practice to use your mod id as the logger's name.
	// That way, it's clear which mod wrote info, warnings, and errors.
	public static final Logger LOGGER = LoggerFactory.getLogger(MOD_ID);

	@Override
	public void onInitialize() {

		ModFeatures.initialize();
		ModItems.initialize();
		ModBlocks.initialize();
		ModEffects.initialize();
		ModEntityTypes.initialize();

		HammerBreaking.initialize();
		RockHammerItem.initialize();
		PyriteGunItem.initialize();
		IronBallsItem.initialize();

		ModPotions.initialize();
		// Copy
		FabricPotionBrewingBuilder.BUILD.register(builder -> {
			builder.addMix(
					// Input potion.
					Potions.THICK,
					// Ingredient
					ModItems.CINNABAR_POWDER,
					// Output potion.
					DIMINISH_POTION
			);
		});
		// Paste WAZAH
		FabricPotionBrewingBuilder.BUILD.register(builder -> {
			builder.addMix(
					// Input potion.
					DIMINISH_POTION,
					// Ingredient
					Items.GLOWSTONE_DUST,
					// Output potion.
					DIMINISH_POTION_II
			);
		});

		// Spawns everywhere in the overworld
		BiomeModifications.addFeature(
				BiomeSelectors.foundInOverworld(),
				GenerationStep.Decoration.UNDERGROUND_ORES,
				RegnumLapideumWorldPlacedFeatures.PYRITE_ORE_VEIN_PLACED_KEY
		);

		// Register the group.
		Registry.register(BuiltInRegistries.CREATIVE_MODE_TAB, CUSTOM_CREATIVE_TAB_KEY, CUSTOM_CREATIVE_TAB);

		// This code runs as soon as Minecraft is in a mod-load-ready state.
		// However, some things (like resources) may still be uninitialized.
		// Proceed with mild caution.

		LOGGER.info("HERE I GO SAN FRANDISCO");
	}

	public static Identifier id(String path) {
		return Identifier.fromNamespaceAndPath(MOD_ID, path);
	}
}
