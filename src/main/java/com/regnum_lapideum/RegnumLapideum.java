package com.regnum_lapideum;

import com.regnum_lapideum.block.ModBlocks;
import com.regnum_lapideum.item.ModItems;
import net.fabricmc.api.ModInitializer;

import net.minecraft.core.Registry;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.resources.Identifier;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import static com.regnum_lapideum.item.ModItems.CUSTOM_CREATIVE_TAB;
import static com.regnum_lapideum.item.ModItems.CUSTOM_CREATIVE_TAB_KEY;

public class RegnumLapideum implements ModInitializer {
	public static final String MOD_ID = "regnum_lapideum";

	// This logger is used to write text to the console and the log file.
	// It is considered best practice to use your mod id as the logger's name.
	// That way, it's clear which mod wrote info, warnings, and errors.
	public static final Logger LOGGER = LoggerFactory.getLogger(MOD_ID);

	@Override
	public void onInitialize() {

		ModItems.initialize();
		ModBlocks.initialize();
		// Register the group.
		Registry.register(BuiltInRegistries.CREATIVE_MODE_TAB, CUSTOM_CREATIVE_TAB_KEY, CUSTOM_CREATIVE_TAB);

		// This code runs as soon as Minecraft is in a mod-load-rea	dy state.
		// However, some things (like resources) may still be uninitialized.
		// Proceed with mild caution.

		LOGGER.info("Hello Fabric world!");
	}

	public static Identifier id(String path) {
		return Identifier.fromNamespaceAndPath(MOD_ID, path);
	}
}
