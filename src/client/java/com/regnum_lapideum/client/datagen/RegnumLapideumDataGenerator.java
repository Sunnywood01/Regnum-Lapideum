package com.regnum_lapideum.client.datagen;

import com.regnum_lapideum.client.datagen.lang.RegnumLapideumEnglishLangProvider;
import com.regnum_lapideum.client.datagen.lang.RegnumLapideumSpanishLangProvider;
import com.regnum_lapideum.client.datagen.loottable.RegnumLapideumEntityLootTableProvider;
import com.regnum_lapideum.client.datagen.loottable.RegnumLapideumBlockLootTableProvider;
import com.regnum_lapideum.client.datagen.recipe.RegnumLapideumRecipeProvider;
import com.regnum_lapideum.client.datagen.tags.RegnumLapideumBlockTagProvider;
import com.regnum_lapideum.client.datagen.tags.RegnumLapideumItemTagProvider;
import com.regnum_lapideum.worldgen.RegnumLapideumWorldConfiguredFeatures;
import com.regnum_lapideum.worldgen.RegnumLapideumWorldPlacedFeatures;
import com.regnum_lapideum.client.datagen.worldgen.RegnumLapideumWorldgenProvider;
import net.fabricmc.fabric.api.datagen.v1.DataGeneratorEntrypoint;
import net.fabricmc.fabric.api.datagen.v1.FabricDataGenerator;
import net.minecraft.core.RegistrySetBuilder;
import net.minecraft.core.registries.Registries;

public class RegnumLapideumDataGenerator implements DataGeneratorEntrypoint {
	@Override
	public void onInitializeDataGenerator(FabricDataGenerator fabricDataGenerator) {

		FabricDataGenerator.Pack pack = fabricDataGenerator.createPack();

		pack.addProvider(RegnumLapideumEnglishLangProvider::new);
		pack.addProvider(RegnumLapideumSpanishLangProvider::new);
		pack.addProvider(RegnumLapideumModModelProvider::new);
		pack.addProvider(RegnumLapideumBlockLootTableProvider::new);
		pack.addProvider(RegnumLapideumAdvancementProvider::new);
		pack.addProvider(RegnumLapideumItemTagProvider::new);
		pack.addProvider(RegnumLapideumBlockTagProvider::new);
		pack.addProvider(RegnumLapideumWorldgenProvider::new);
		pack.addProvider(RegnumLapideumRecipeProvider::new);
		pack.addProvider(RegnumLapideumEntityLootTableProvider::new);


	}

	@Override

	public void buildRegistry(RegistrySetBuilder registryBuilder) {

		registryBuilder.add(Registries.CONFIGURED_FEATURE, RegnumLapideumWorldConfiguredFeatures::configure);
		registryBuilder.add(Registries.PLACED_FEATURE, RegnumLapideumWorldPlacedFeatures::configure);
	}
}
