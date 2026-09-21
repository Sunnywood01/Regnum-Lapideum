package com.regnum_lapideum.client.datagen.lang;

import com.regnum_lapideum.block.ModBlocks;
import com.regnum_lapideum.item.ModItems;
import net.fabricmc.fabric.api.datagen.v1.FabricPackOutput;
import net.fabricmc.fabric.api.datagen.v1.provider.FabricLanguageProvider;
import net.minecraft.core.HolderLookup;

import java.util.concurrent.CompletableFuture;

public class RegnumLapideumSpanishLangProvider extends FabricLanguageProvider {
    public RegnumLapideumSpanishLangProvider(FabricPackOutput dataOutput,
                                                CompletableFuture<HolderLookup.Provider> registryLookup) {
            super(dataOutput, "es_mx", registryLookup);
    }

    @Override
    public void generateTranslations(HolderLookup.Provider holderLookup,
                                     TranslationBuilder translationBuilder) {

        translationBuilder.add(ModItems.PYRITE_CRYSTAL, "Cristal de Pirita");
        translationBuilder.add(ModItems.CHRYSOCOLLA, "Chrysocolla");

        translationBuilder.add(ModBlocks.PYRITE_ORE, "Mena de Pirita");
        translationBuilder.add(ModBlocks.CHRYSOCOLLAORE, "Mena de Chrysocolla");
        translationBuilder.add(ModBlocks.BAUXITE, "Bauxita");

        translationBuilder.add(ModItems.CUSTOM_CREATIVE_TAB_KEY, "Minerales");

    }
}
