package com.regnum_lapideum.client.datagen.lang;

import com.regnum_lapideum.block.ModBlocks;
import com.regnum_lapideum.effect.ModEffects;
import com.regnum_lapideum.entity.ModEntityTypes;
import com.regnum_lapideum.item.ModItems;
import com.regnum_lapideum.potion.ModPotions;
import net.fabricmc.fabric.api.datagen.v1.FabricPackOutput;
import net.fabricmc.fabric.api.datagen.v1.provider.FabricLanguageProvider;
import net.minecraft.core.HolderLookup;
import net.minecraft.world.item.Items;
import net.minecraft.world.level.block.Blocks;

import java.util.concurrent.CompletableFuture;

public class RegnumLapideumEnglishLangProvider extends FabricLanguageProvider {
    public RegnumLapideumEnglishLangProvider (FabricPackOutput dataOutput,
                                                 CompletableFuture<HolderLookup.Provider> registryLookup) {
        // Specifying en_us is optional, as it's the default language code
        super(dataOutput, "en_us", registryLookup);
    }

    @Override
    public void generateTranslations(HolderLookup.Provider holderLookup, FabricLanguageProvider.
            TranslationBuilder translationBuilder) {

        translationBuilder.add(ModItems.ALUMINUM_INGOT, "Aluminum Ingot");

        translationBuilder.add(ModItems.BORE_SPAWN_EGG, "Bore Spawn Egg");

        translationBuilder.add(ModItems.CHRYSOCOLLA, "Chrysocolla");
        translationBuilder.add(ModItems.CINNABAR_POWDER, "Cinnabar Powder");
        translationBuilder.add(ModItems.CITRINE_SHARD, "Citrine Shard");

        translationBuilder.add(ModItems.HALITE, "Halite");

        translationBuilder.add(ModItems.IRON_BALL, "Iron balls");

        translationBuilder.add(ModItems.MINERAL_ADDON_TEMPLATE, "Mineral Addition Template");

        translationBuilder.add(ModItems.PYRITE_CRYSTAL, "Pyrite Crystal");
        translationBuilder.add(ModItems.PYRITE_GUN, "Pyrite Wheel-Lock");


        translationBuilder.add(Items.RAW_IRON, "Raw Hematite");
        translationBuilder.add(ModItems.ROCK_HAMMER, "Rock Hammer");
        translationBuilder.add(ModItems.ROSE_SHARD, "Rose Quartz Shard");

        translationBuilder.add(ModItems.SILI_CATO_SPAWN_EGG, "Sili Cate Spawn Egg");
        translationBuilder.add(ModItems.SULPHUR_CRYSTAL, "Sulfur Crystal");
        translationBuilder.add(ModItems.SULPHUR_POWDER, "Sulfur Powder");


        translationBuilder.add(
                "effect.regnum_lapideum.diminishing",
                "Diminishing"
        ); // Aqui los efectos

        translationBuilder.add(
                "item.minecraft.potion.effect.diminish",
                "Potion of Diminishing"
        ); // Aqui las pociones de los efectos
        translationBuilder.add(
                "item.minecraft.lingering_potion.effect.diminish",
                "Potion of Diminishing"
        );translationBuilder.add(
                "item.minecraft.splash_potion.effect.diminish",
                "Potion of Diminishing"
        );

        translationBuilder.add(
                "effect.regnum_lapideum.conservation",
                "Conservation"
        ); // Aqui los efectos

        translationBuilder.add(
                "item.minecraft.potion.effect.conservation",
                "Potion of Conservation"
        ); // Aqui las pociones de los efectos
        translationBuilder.add(
                "item.minecraft.lingering_potion.effect.conservation",
                "Potion of Conservation"
        );
        translationBuilder.add(
                "item.minecraft.splash_potion.effect.conservation",
                "Potion of Conservation"
        );

        translationBuilder.add(
                "effect.regnum_lapideum.burrowing",
                "Burrowing"
        ); // Aqui los efectos

        translationBuilder.add(
                "item.minecraft.potion.effect.burrowing",
                "Potion of Burrowing"
        ); // Aqui las pociones de los efectos
        translationBuilder.add(
                "item.minecraft.lingering_potion.effect.burrowing",
                "Potion of Burrowing"
        ); translationBuilder.add(
                "item.minecraft.splash_potion.effect.burrowing",
                "Potion of Burrowing"
        );

        translationBuilder.add(
                "effect.regnum_lapideum.density",
                "Density"
        ); // Aqui los efectos

        translationBuilder.add(
                "item.minecraft.potion.effect.density",
                "Potion of Density"
        ); // Aqui las pociones de los efectos
        translationBuilder.add(
                "item.minecraft.lingering_potion.effect.density",
                "Potion of Density"
        );translationBuilder.add(
                "item.minecraft.splash_potion.effect.density",
                "Potion of Density"
        );

        translationBuilder.add(ModBlocks.BAUXITE, "Bauxite");
        translationBuilder.add(ModBlocks.BUDDING_CITRINE, "Budding Citrine");
        translationBuilder.add(ModBlocks.BUDDING_ROSE, "Budding Rose Quartz");

        translationBuilder.add(ModBlocks.CHRYSOCOLLAORE, "Chrysocolla Ore");
        translationBuilder.add(ModBlocks.CITRINE_CLUSTER, "Citrine Cluster");
        translationBuilder.add(ModBlocks.CITRINE, "Block of Citrine");

        translationBuilder.add(Blocks.DEEPSLATE_IRON_ORE, "Deepslate Hematite Ore");

        translationBuilder.add(ModBlocks.GALENA_ORE, "Galena Ore");

        translationBuilder.add(Blocks.IRON_ORE, "Hematite Ore");

        translationBuilder.add(ModBlocks.LARGE_CITRINE_BUD, "Large Citrine Bud");
        translationBuilder.add(ModBlocks.LARGE_ROSE_BUD, "Large Rose Bud");

        translationBuilder.add(ModBlocks.MEDIUM_CITRINE_BUD, "Medium Citrine Bud");
        translationBuilder.add(ModBlocks.MEDIUM_ROSE_BUD, "Medium Rose Bud");
        translationBuilder.add(ModBlocks.MINI_GEODE, "Small Amethyst Geode");
        translationBuilder.add(ModBlocks.MINI_GEODE_C, "Small Citrine Geode");
        translationBuilder.add(ModBlocks.MINI_GEODE_R, "Small Rose Quartz Geode");

        translationBuilder.add(ModBlocks.PYRITE_BLOCK, "Block of Pyrite");
        translationBuilder.add(ModBlocks.PYRITE_ORE, "Pyrite Ore");

        translationBuilder.add(Blocks.RAW_IRON_BLOCK, "Raw Hematite Block");
        translationBuilder.add(ModBlocks.ROCK_SALT, "Rock Salt");
        translationBuilder.add(ModBlocks.ROSE_QUARTZ_CLUSTER, "Rose Quartz Cluster");
        translationBuilder.add(ModBlocks.ROSE_QUARTZ, "Block of Rose Quartz");

        translationBuilder.add(ModBlocks.SALT_BLOCK, "Salt Block");
        translationBuilder.add(ModBlocks.SMALL_CITRINE_BUD, "Small Citrine Bud");
        translationBuilder.add(ModBlocks.SMALL_ROSE_BUD, "Small Rose Bud");
        translationBuilder.add(ModBlocks.STIBNITE, "Stibnite");
        translationBuilder.add(ModBlocks.SULFUR_PYRITE_ORE, "Sulfur Pyrite Ore");


        translationBuilder.add(ModEntityTypes.BORE, "Bore");

        translationBuilder.add(ModEntityTypes.IRON_BALL, "Iron Ball");

        translationBuilder.add(ModEntityTypes.ROCK, "Rock");

        translationBuilder.add(ModEntityTypes.SILI_CATO, "Sili Cato");


        translationBuilder.add(ModItems.CUSTOM_CREATIVE_TAB_KEY, "Kingdom of Minerals");

    }
}
