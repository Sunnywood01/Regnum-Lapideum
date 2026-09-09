package com.regnum_lapideum.client.datagen;

import com.regnum_lapideum.block.ModBlocks;
import com.regnum_lapideum.item.ModItems;
import net.fabricmc.fabric.api.datagen.v1.FabricPackOutput;
import net.fabricmc.fabric.api.datagen.v1.provider.FabricLanguageProvider;
import net.minecraft.core.HolderLookup;

import java.util.concurrent.CompletableFuture;

public class RegnumLapideumEnglishLangProvider extends FabricLanguageProvider {
    protected RegnumLapideumEnglishLangProvider (FabricPackOutput dataOutput,
                                                 CompletableFuture<HolderLookup.Provider> registryLookup) {
        // Specifying en_us is optional, as it's the default language code
        super(dataOutput, "en_us", registryLookup);
    }

    @Override
    public void generateTranslations(HolderLookup.Provider holderLookup, FabricLanguageProvider.
            TranslationBuilder translationBuilder) {

        translationBuilder.add(ModItems.PYRITE_CRYSTAL, "Pyrite Crystal");
        translationBuilder.add(ModItems.CHRYSOCOLLA, "Chrysocolla");

        translationBuilder.add(ModBlocks.PYRITE_ORE, "Pyrite Ore");
        translationBuilder.add(ModBlocks.CHRYSOCOLLAORE, "Chrysocolla Ore");
        translationBuilder.add(ModBlocks.BAUXITE, "Bauxite");

        translationBuilder.add(ModItems.CUSTOM_CREATIVE_TAB_KEY, "Minerals");

    }
}
