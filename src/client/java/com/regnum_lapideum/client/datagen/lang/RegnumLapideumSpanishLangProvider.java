package com.regnum_lapideum.client.datagen.lang;

import com.regnum_lapideum.block.ModBlocks;
import com.regnum_lapideum.entity.ModEntityTypes;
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

        translationBuilder.add(ModItems.BORE_ROD, "Vara de Bore");
        translationBuilder.add(ModItems.BORE_SPAWN_EGG, "Generar Bore");

        translationBuilder.add(ModItems.CHRYSOCOLLA, "Crisocola");
        translationBuilder.add(ModItems.CINNABAR_POWDER, "Polvo de cinabrio");
        translationBuilder.add(ModItems.CITRINE_SHARD, "Fragmento de citrino");

        translationBuilder.add(ModItems.IRON_BALL, "Bola de hierro");

        translationBuilder.add(ModItems.HALITE, "Halita");

        translationBuilder.add(ModItems.LEAD_INGOT, "Lingote de plomo");

        translationBuilder.add(ModItems.MINERAL_SHARD, "Fragmento mineral");
        translationBuilder.add(ModItems.MINERAL_ADDON_TEMPLATE, "Plantilla de adición mineral");

        translationBuilder.add(ModItems.OPAL, "Ópalo");


        translationBuilder.add(ModItems.PYRITE_CRYSTAL, "Cristal de pirita");
        translationBuilder.add(ModItems.PYRITE_GUN, "Pistola de chispa de pirita");

        translationBuilder.add(ModItems.RAW_LEAD, "Galena bruta");
        translationBuilder.add(Items.RAW_IRON, "Hematita bruta");
        translationBuilder.add(ModItems.ROCK_HAMMER, "Martillo de roca");
        translationBuilder.add(ModItems.ROSE_SHARD, "Fragmento de cuarzo rosa");
        translationBuilder.add(ModItems.ROSE_QUARTZ, "Cristal de cuarzo rosa");

        translationBuilder.add(ModItems.SILI_CATO_SPAWN_EGG, "Generar Sili Cato");
        translationBuilder.add(ModItems.SULPHUR_CRYSTAL, "Cristal de azufre");
        translationBuilder.add(ModItems.SULPHUR_POWDER, "Polvo de azufre");

        // Efectos
        translationBuilder.add(
                "effect.regnum_lapideum.diminishing",
                "Disminución"
        );

        translationBuilder.add("effect.regnum_lapideum.conservation", "Conservación");

        translationBuilder.add("effect.regnum_lapideum.burrowing", "Excavación");



        translationBuilder.add("effect.regnum_lapideum.density", "Densidad");


        // Pociones
        translationBuilder.add(
                "item.minecraft.potion.effect.diminish",
                "Poción de disminución"
        );

        translationBuilder.add("item.minecraft.potion.effect.conservation", "Poción de conservación");

        translationBuilder.add("item.minecraft.potion.effect.burrowing", "Poción de excavación");

        translationBuilder.add("item.minecraft.potion.effect.density", "Poción de densidad");

        // persistentes

        translationBuilder.add("item.minecraft.lingering_potion.effect.diminish", "Poción persistente de disminución");

        translationBuilder.add("item.minecraft.lingering_potion.effect.conservation", "Poción persistente de conservación");

        translationBuilder.add("item.minecraft.lingering_potion.effect.burrowing", "Poción persistente de excavación");

        translationBuilder.add("item.minecraft.lingering_potion.effect.density", "Poción persistente de densidad");

        // arrojadizas

        translationBuilder.add("item.minecraft.splash_potion.effect.diminish", "Poción arrojadiza de disminución");

        translationBuilder.add("item.minecraft.splash_potion.effect.conservation", "Poción arrojadiza de conservación");

        translationBuilder.add("item.minecraft.splash_potion.effect.burrowing", "Poción arrojadiza de excavación");

        translationBuilder.add("item.minecraft.splash_potion.effect.density", "Poción arrojadiza de densidad");






        // Bloques

        translationBuilder.add(ModBlocks.AMETHYST_BRICKS, "Ladrillos de amatista");
        translationBuilder.add(ModBlocks.AMETHYST_BRICKS_SLAB, "Losa de ladrillos de amatista");
        translationBuilder.add(ModBlocks.AMETHYST_BRICKS_STAIRS, "Escaleras de ladrillos de amatista");
        translationBuilder.add(ModBlocks.AMETHYST_PILLAR, "Pilar de amatista");

        translationBuilder.add(ModBlocks.BAUXITE, "Bauxita");
        translationBuilder.add(ModBlocks.BUDDING_CITRINE, "Citrino en crecimiento");
        translationBuilder.add(ModBlocks.BUDDING_ROSE, "Cuarzo rosa en crecimiento");

        translationBuilder.add(ModBlocks.CHRYSOCOLLAORE, "Mena de crisocola");
        translationBuilder.add(ModBlocks.CHISELED_AMETHYST_BRICKS, "Ladrillos de amatista cincelados");
        translationBuilder.add(ModBlocks.CHISELED_CITRINE_BRICKS, "Ladrillos de citrino cincelados");
        translationBuilder.add(ModBlocks.CHISELED_ROSE_BRICKS, "Ladrillos de cuarzo rosa cincelados");
        translationBuilder.add(ModBlocks.CHISELED_ROSE_QUARTZ_BLOCK, "Bloque de cuarzo rosa cincelado");
        // son los mismos (C)
        translationBuilder.add(ModBlocks.CITRINE_CLUSTER, "Racimo de citrino");
        translationBuilder.add(ModBlocks.CITRINE, "Bloque de citrino");
        translationBuilder.add(ModBlocks.CITRINE_BRICKS, "Ladrillos de citrino");
        translationBuilder.add(ModBlocks.CITRINE_BRICKS_SLAB, "Losa de ladrillos de citrino");
        translationBuilder.add(ModBlocks.CITRINE_BRICKS_STAIRS, "Escaleras de ladrillos de citrino");
        translationBuilder.add(ModBlocks.CITRINE_PILLAR, "Pilar de citrino");

        translationBuilder.add(ModBlocks.DEEPSLATE_GALENA, "Mena de galena de pizarra profunda");
        translationBuilder.add(Blocks.DEEPSLATE_IRON_ORE, "Mena de hematita de pizarra profunda");

        translationBuilder.add(ModBlocks.GALENA_ORE, "Mena de galena");

        translationBuilder.add(Blocks.IRON_ORE, "Mena de hematita");

        translationBuilder.add(ModBlocks.LARGE_CITRINE_BUD, "Brote grande de citrino");
        translationBuilder.add(ModBlocks.LARGE_ROSE_BUD, "Brote grande de cuarzo rosa");

        translationBuilder.add(ModBlocks.MEDIUM_CITRINE_BUD, "Brote mediano de citrino");
        translationBuilder.add(ModBlocks.MEDIUM_ROSE_BUD, "Brote mediano de cuarzo rosa");
        translationBuilder.add(ModBlocks.MINI_GEODE, "Geoda pequeña de amatista");
        translationBuilder.add(ModBlocks.MINI_GEODE_C, "Geoda pequeña de citrino");
        translationBuilder.add(ModBlocks.MINI_GEODE_R, "Geoda pequeña de cuarzo rosa");

        translationBuilder.add(ModBlocks.OPAL_BLOCK, "Bloque de ópalo");

        translationBuilder.add(ModBlocks.PYRITE_BLOCK, "Bloque de pirita");
        translationBuilder.add(ModBlocks.PYRITE_ORE, "Mena de pirita");

        translationBuilder.add(Blocks.RAW_IRON_BLOCK, "Bloque de hematita bruta");
        translationBuilder.add(ModBlocks.ROCK_SALT, "Sal de roca");
        translationBuilder.add(ModBlocks.ROSE_QUARTZ_CLUSTER, "Racimo de cuarzo rosa");
        translationBuilder.add(ModBlocks.ROSE_QUARTZ, "Bloque de cuarzo rosa");
        translationBuilder.add(ModBlocks.R_QUARTZ_BRICKS, "Ladrillos de cuarzo rosa");
        translationBuilder.add(ModBlocks.R_QUARTZ_PILLAR, "Pilar de cuarzo rosa");
        translationBuilder.add(ModBlocks.ROSE_QUARTZ_BLOCK_SLAB, "Losa de cuarzo rosa");
        translationBuilder.add(ModBlocks.ROSE_QUARTZ_BLOCK_STAIRS, "Escaleras de cuarzo rosa");
        translationBuilder.add(ModBlocks.ROSE_QUARTZ_BRICKS, "Ladrillos de cuarzo rosa");
        translationBuilder.add(ModBlocks.ROSE_QUARTZ_BRICKS_SLAB, "Losa de ladrillos de cuarzo rosa");
        translationBuilder.add(ModBlocks.ROSE_QUARTZ_BRICKS_STAIRS, "Escaleras de ladrillos de cuarzo rosa");
        translationBuilder.add(ModBlocks.ROSE_QUARTZ_PILLAR, "Pilar de cuarzo rosa");

        translationBuilder.add(ModBlocks.SALT_BLOCK, "Bloque de sal");
        translationBuilder.add(ModBlocks.SMALL_CITRINE_BUD, "Brote pequeño de citrino");
        translationBuilder.add(ModBlocks.SMALL_ROSE_BUD, "Brote pequeño de cuarzo rosa");
        translationBuilder.add(ModBlocks.SMOOTH_ROSE_QUARTZ_BLOCK, "Bloque de cuarzo rosa liso");
        translationBuilder.add(ModBlocks.SMOOTH_ROSE_QUARTZ_BLOCK_SLAB, "Losa de cuarzo rosa liso");
        translationBuilder.add(ModBlocks.SMOOTH_ROSE_QUARTZ_BLOCK_STAIRS, "Escaleras de cuarzo rosa liso");
        translationBuilder.add(ModBlocks.STIBNITE, "Estibina");
        translationBuilder.add(ModBlocks.SULFUR_PYRITE_ORE, "Mena de pirita sulfurada");
        translationBuilder.add(ModBlocks.SULFUR_CAMPFIRE, "Fogata de azufre");
        translationBuilder.add(ModBlocks.SULFUR_FIRE, "Fuego de azufre");
        translationBuilder.add(ModBlocks.SULFUR_LANTERN, "Farol de azufre");
        translationBuilder.add(ModBlocks.SULFUR_TORCH, "Antorcha de azufre");

        // entidades

        translationBuilder.add(ModEntityTypes.BORE, "Bore");

        translationBuilder.add(ModEntityTypes.IRON_BALL, "Bola de hierro");

        translationBuilder.add(ModEntityTypes.ROCK, "Roca");

        translationBuilder.add(ModEntityTypes.SILI_CATO, "Sili Cato");

        // Pestaña d creativo
        translationBuilder.add(ModItems.CUSTOM_CREATIVE_TAB_KEY, "Reino de los Minerales");
    }
}
