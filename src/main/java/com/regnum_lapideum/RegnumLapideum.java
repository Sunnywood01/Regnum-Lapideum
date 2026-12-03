package com.regnum_lapideum;

import com.regnum_lapideum.block.ModBlocks;
import com.regnum_lapideum.effect.MineralEffects;
import com.regnum_lapideum.effect.ModEffects;
import com.regnum_lapideum.entity.ModEntityTypes;
import com.regnum_lapideum.entity.SiliCatoEntity;
import com.regnum_lapideum.feature.ModFeatures;
import com.regnum_lapideum.hammer.HammerBreaking;
import com.regnum_lapideum.item.*;
import com.regnum_lapideum.particle.ModParticles;
import com.regnum_lapideum.potion.ModPotions;
import com.regnum_lapideum.recipes.ModRecipes;
import com.regnum_lapideum.sounds.ModSounds;
import com.regnum_lapideum.world.ModBiomes;
import com.regnum_lapideum.worldgen.RegnumLapideumWorldPlacedFeatures;
import net.fabricmc.api.ModInitializer;

import net.fabricmc.fabric.api.biome.v1.BiomeModifications;
import net.fabricmc.fabric.api.biome.v1.BiomeSelectors;
import net.fabricmc.fabric.api.object.builder.v1.entity.FabricDefaultAttributeRegistry;
import net.fabricmc.fabric.api.particle.v1.FabricParticleTypes;
import net.fabricmc.fabric.api.registry.FabricPotionBrewingBuilder;
import net.minecraft.core.Registry;
import net.minecraft.core.particles.SimpleParticleType;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.resources.Identifier;

import net.minecraft.tags.BiomeTags;
import net.minecraft.world.entity.MobCategory;
import net.minecraft.world.entity.SpawnPlacementTypes;
import net.minecraft.world.entity.SpawnPlacements;
import net.minecraft.world.item.Items;
import net.minecraft.world.item.alchemy.Potions;
import net.minecraft.world.level.biome.Biomes;
import net.minecraft.world.level.block.entity.BlockEntityType;
import net.minecraft.world.level.block.entity.BlockEntityTypes;
import net.minecraft.world.level.levelgen.GenerationStep;
import net.minecraft.world.level.levelgen.Heightmap;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.util.HashSet;
import java.util.Set;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.entity.BlockEntityTypes;
import com.regnum_lapideum.mixin.BlockEntityTypeAccessor;

import static com.regnum_lapideum.item.ModItems.CUSTOM_CREATIVE_TAB;
import static com.regnum_lapideum.item.ModItems.CUSTOM_CREATIVE_TAB_KEY;
import static com.regnum_lapideum.potion.ModPotions.*;
import static net.fabricmc.fabric.api.biome.v1.BiomeSelectors.includeByKey;

public class RegnumLapideum implements ModInitializer {
	public static final String MOD_ID = "regnum_lapideum";

	// This logger is used to write text to the console and the log file.
	// It is considered best practice to use your mod id as the logger's name.
	// That way, it's clear which mod wrote info, warnings, and errors.
	public static final Logger LOGGER = LoggerFactory.getLogger(MOD_ID);

//	// ============== PARTICULAAAAS ============================
//
//	// This DefaultParticleType gets called when you want to use your particle in code.
//	public static final SimpleParticleType SULFUR_FLAME = FabricParticleTypes.simple();


	@Override
	public void onInitialize() {

		ModSounds.register();
		ModFeatures.initialize();
		ModItems.initialize();
		ModBlocks.initialize();
		BlockEntityTypeAccessor accessor = (BlockEntityTypeAccessor) BlockEntityTypes.CAMPFIRE;
		Set<Block> bloques = new HashSet<>(accessor.getValidBlocks()); // copia editable
		bloques.add(ModBlocks.SULFUR_CAMPFIRE);
		accessor.setValidBlocks(bloques); // tdo lo q permite q sulfur ampfire exista dx

		ModParticles.initialize();
		ModEffects.initialize();
		ModEntityTypes.initialize();
		HammerBreaking.initialize();
		RockHammerItem.initialize();
		PyriteGunItem.initialize();
		IronBallsItem.initialize();
		ModRecipes.initialize();
		ModComponents.initialize();
		MineralEffects.register();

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
					Potions.THICK,
					// Ingredient
					ModItems.LEAD_INGOT,
					// Output potion.
					DENSITY_POTION
			);
		});

		FabricPotionBrewingBuilder.BUILD.register(builder -> {
			builder.addMix(
					// Input potion.
					Potions.AWKWARD,
					// Ingredient
					ModItems.HALITE,
					// Output potion.
					CONSERVATION_POTION
			);
		});

		FabricPotionBrewingBuilder.BUILD.register(builder -> {
			builder.addMix(
					// Input potion.
					Potions.AWKWARD,
					// Ingredient
					ModItems.MINERAL_SHARD,
					// Output potion.
					BURROWING_POTION
			);
		});

		// Spawns everywhere in the overworld
		BiomeModifications.addFeature(
				BiomeSelectors.tag(BiomeTags.IS_MOUNTAIN)
						.or(BiomeSelectors.tag(BiomeTags.IS_BADLANDS)),
				GenerationStep.Decoration.UNDERGROUND_ORES,
				RegnumLapideumWorldPlacedFeatures.PYRITE_ORE_VEIN_PLACED_KEY
		);
		BiomeModifications.addFeature(
				BiomeSelectors.foundInOverworld(),
				GenerationStep.Decoration.UNDERGROUND_ORES,
				RegnumLapideumWorldPlacedFeatures.SULFUR_PYRITE_ORE_PLACED
		);
		// Spawns en badlands y en desierto
		BiomeModifications.addFeature(
				BiomeSelectors.tag(BiomeTags.IS_BADLANDS)
						.or(BiomeSelectors.includeByKey(Biomes.DESERT)),
				GenerationStep.Decoration.UNDERGROUND_ORES,
				RegnumLapideumWorldPlacedFeatures.ROCK_SALT_PLACED
		);
		// Spawns en junglas sabanas y mesetas pq vida real asi es
		BiomeModifications.addFeature(
				BiomeSelectors.tag(BiomeTags.IS_JUNGLE)
						.or(BiomeSelectors.tag(BiomeTags.IS_SAVANNA))
						.or(BiomeSelectors.tag(BiomeTags.IS_BADLANDS)),
				GenerationStep.Decoration.UNDERGROUND_ORES,
				RegnumLapideumWorldPlacedFeatures.BAUXITE_VEIN_PLACED_KEY
		);
		BiomeModifications.addFeature(
				BiomeSelectors.foundInOverworld(),
				GenerationStep.Decoration.UNDERGROUND_DECORATION,
				RegnumLapideumWorldPlacedFeatures.STIBNITE_PLACED
		);
		BiomeModifications.addFeature(
				BiomeSelectors.foundInOverworld(),
				GenerationStep.Decoration.UNDERGROUND_ORES,
				RegnumLapideumWorldPlacedFeatures.GALENA_PLACED
		);
		BiomeModifications.addFeature(
				BiomeSelectors.foundInOverworld(),
				GenerationStep.Decoration.UNDERGROUND_ORES,
				RegnumLapideumWorldPlacedFeatures.DEEPSLATE_GALENA
		);



		// todolo de silicatos: 1. el registro del SILI_CATO
		// 2. el spawn en silicate cosa y
		// 3. checar q pueda spawnear en el suelo
		FabricDefaultAttributeRegistry.register(ModEntityTypes.SILI_CATO, SiliCatoEntity.createSiliCatoAttributes());
		SpawnPlacements.register(ModEntityTypes.SILI_CATO,
				SpawnPlacementTypes.ON_GROUND,
				Heightmap.Types.MOTION_BLOCKING_NO_LEAVES,
				(type, level, reason, pos, random) -> true);
		BiomeModifications.addSpawn(
				includeByKey(ModBiomes.SILICATE_SUBTERRANEAN),
				MobCategory.AMBIENT,
				ModEntityTypes.SILI_CATO,
				100,
				20,
				40
		);


		// Register our custom particle type in the mod initializer.
//		Registry.register(BuiltInRegistries.PARTICLE_TYPE, RegnumLapideum.id("sulfur_flame"), SULFUR_FLAME);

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
