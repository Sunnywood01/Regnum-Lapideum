package com.regnum_lapideum.client.datagen.lang;

import com.regnum_lapideum.block.ModBlocks;
import com.regnum_lapideum.item.ModItems;
import net.fabricmc.fabric.api.datagen.v1.FabricPackOutput;
import net.fabricmc.fabric.api.datagen.v1.provider.FabricLanguageProvider;
import net.minecraft.core.HolderLookup;
import net.minecraft.world.item.Items;
import net.minecraft.world.level.block.Blocks;

import java.util.concurrent.CompletableFuture;

public class RegnumLapideumSpanishLangProvider extends FabricLanguageProvider {
    public RegnumLapideumSpanishLangProvider(FabricPackOutput dataOutput,
                                                CompletableFuture<HolderLookup.Provider> registryLookup) {
            super(dataOutput, "es_mx", registryLookup);
    }

    @Override
    public void generateTranslations(HolderLookup.Provider holderLookup, TranslationBuilder translationBuilder) {

        translationBuilder.add(ModItems.ALUMINUM_INGOT, "Lingote de aluminio");

        translationBuilder.add(ModItems.CHRYSOCOLLA, "Crisocola");
        translationBuilder.add(ModItems.CINNABAR_POWDER, "Polvo de cinabrio");
        translationBuilder.add(ModItems.CITRINE_SHARD, "Fragmento de citrino");

        translationBuilder.add(ModItems.IRON_BALL, "Bola de hierro");
        translationBuilder.add(Items.RAW_IRON, "Hematita bruta");

        translationBuilder.add(ModItems.HALITE, "Halita");

        translationBuilder.add(ModItems.MINERAL_ADDON_TEMPLATE, "Plantilla de adición mineral");

        translationBuilder.add(ModItems.PYRITE_CRYSTAL, "Cristal de pirita");
        translationBuilder.add(ModItems.PYRITE_GUN, "Pistola de chispa de pirita");

        translationBuilder.add(ModItems.ROCK_HAMMER, "Martillo de roca");
        translationBuilder.add(ModItems.ROSE_SHARD, "Fragmento de cuarzo rosa");

        translationBuilder.add(ModItems.SILI_CATO_SPAWN_EGG, "Generar Sili Cato");
        translationBuilder.add(ModItems.SULPHUR_CRYSTAL, "Cristal de azufre");
        translationBuilder.add(ModItems.SULPHUR_POWDER, "Polvo de azufre");

        // Efectos
        translationBuilder.add(
                "effect.regnum_lapideum.diminishing",
                "Disminución"
        );

        translationBuilder.add(
                "effect.regnum_lapideum.diminishing_ii",
                "Disminución II"
        );

        // Pociones
        translationBuilder.add(
                "item.minecraft.potion.effect.diminish",
                "Poción de disminución"
        );

        translationBuilder.add(
                "item.minecraft.potion.effect.diminish_ii",
                "Poción de disminución II"
        );

        // Bloques
        translationBuilder.add(ModBlocks.BAUXITE, "Bauxita");
        translationBuilder.add(ModBlocks.BUDDING_CITRINE, "Citrino en crecimiento");
        translationBuilder.add(ModBlocks.BUDDING_ROSE, "Cuarzo rosa en crecimiento");

        translationBuilder.add(ModBlocks.CHRYSOCOLLAORE, "Mena de crisocola");
        translationBuilder.add(ModBlocks.CITRINE_CLUSTER, "Racimo de citrino");
        translationBuilder.add(ModBlocks.CITRINE, "Bloque de citrino");

        translationBuilder.add(Blocks.DEEPSLATE_IRON_ORE, "Mena de hematita de pizarra profunda");

        translationBuilder.add(ModBlocks.GALENA_ORE, "Mena de galena");

        translationBuilder.add(Blocks.IRON_ORE, "Mena de hematita");

        translationBuilder.add(ModBlocks.LARGE_CITRINE_BUD, "Brote grande de citrino");
        translationBuilder.add(ModBlocks.LARGE_ROSE_BUD, "Brote grande de cuarzo rosa");

        translationBuilder.add(ModBlocks.MEDIUM_CITRINE_BUD, "Brote mediano de citrino");
        translationBuilder.add(ModBlocks.MEDIUM_ROSE_BUD, "Brote mediano de cuarzo rosa");

        translationBuilder.add(ModBlocks.PYRITE_ORE, "Mena de pirita");

        translationBuilder.add(Blocks.RAW_IRON_BLOCK, "Bloque de hematita bruta");
        translationBuilder.add(ModBlocks.ROCK_SALT, "Sal de roca");
        translationBuilder.add(ModBlocks.ROSE_QUARTZ_CLUSTER, "Racimo de cuarzo rosa");
        translationBuilder.add(ModBlocks.ROSE_QUARTZ, "Bloque de cuarzo rosa");

        translationBuilder.add(ModBlocks.SALT_BLOCK, "Bloque de sal");
        translationBuilder.add(ModBlocks.SMALL_CITRINE_BUD, "Brote pequeño de citrino");
        translationBuilder.add(ModBlocks.SMALL_ROSE_BUD, "Brote pequeño de cuarzo rosa");
        translationBuilder.add(ModBlocks.STIBNITE, "Estibina");
        translationBuilder.add(ModBlocks.SULFUR_PYRITE_ORE, "Mena de pirita sulfurada");

        // Pestaña d creativo
        translationBuilder.add(ModItems.CUSTOM_CREATIVE_TAB_KEY, "Reino de los Minerales");
    }
}
