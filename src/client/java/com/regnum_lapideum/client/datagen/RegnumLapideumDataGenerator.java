package com.regnum_lapideum.client.datagen;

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
		pack.addProvider(RegnumLapideumModModelProvider::new);
		pack.addProvider(RegnumLapideumBlockLootTableProvider::new);
		pack.addProvider(RegnumLapideumAdvancementProvider::new);
		pack.addProvider(RegnumLapideumItemTagProvider::new);
		pack.addProvider(RegnumLapideumBlockTagProvider::new);
		pack.addProvider(RegnumLapideumWorldgenProvider::new);


	}

	@Override

	public void buildRegistry(RegistrySetBuilder registryBuilder) {

		registryBuilder.add(Registries.CONFIGURED_FEATURE, RegnumLapideumWorldConfiguredFeatures::configure);
		registryBuilder.add(Registries.PLACED_FEATURE, RegnumLapideumWorldPlacedFeatures::configure);
	}
}
