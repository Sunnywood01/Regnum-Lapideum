package com.regnum_lapideum.client.datagen;

import net.fabricmc.fabric.api.datagen.v1.DataGeneratorEntrypoint;
import net.fabricmc.fabric.api.datagen.v1.FabricDataGenerator;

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

	}
}
