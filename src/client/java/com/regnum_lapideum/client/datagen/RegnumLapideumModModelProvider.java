package com.regnum_lapideum.client.datagen;

import com.regnum_lapideum.block.ModBlocks;
import com.regnum_lapideum.item.ModItems;
import net.fabricmc.fabric.api.client.datagen.v1.provider.FabricModelProvider;
import net.fabricmc.fabric.api.datagen.v1.FabricPackOutput;
import net.minecraft.client.data.models.BlockModelGenerators;
import net.minecraft.client.data.models.ItemModelGenerators;
import net.minecraft.client.data.models.model.*;
import net.minecraft.data.BlockFamily;
import net.minecraft.world.item.Item;
import net.minecraft.world.level.block.Blocks;

public class RegnumLapideumModModelProvider extends FabricModelProvider {
    public RegnumLapideumModModelProvider(FabricPackOutput output) {
        super(output);
    }

    @Override // AQUI LOS BLOQUES GUASAAAAAAAAA
    public void generateBlockStateModels(BlockModelGenerators blockStateModelGenerator) {


        blockStateModelGenerator.createAxisAlignedPillarBlock(ModBlocks.AMETHYST_PILLAR, TexturedModel.COLUMN_ALT);
        blockStateModelGenerator.createAxisAlignedPillarBlock(ModBlocks.CITRINE_PILLAR, TexturedModel.COLUMN_ALT);
        blockStateModelGenerator.createAxisAlignedPillarBlock(ModBlocks.ROSE_QUARTZ_PILLAR, TexturedModel.COLUMN_ALT);

        blockStateModelGenerator.family(ModBlocks.AMETHYST_BRICKS)
                .stairs(ModBlocks.AMETHYST_BRICKS_STAIRS)
                .slab(ModBlocks.AMETHYST_BRICKS_SLAB);

        blockStateModelGenerator.family(ModBlocks.CITRINE_BRICKS)
                .stairs(ModBlocks.CITRINE_BRICKS_STAIRS)
                .slab(ModBlocks.CITRINE_BRICKS_SLAB);

        blockStateModelGenerator.family(ModBlocks.ROSE_QUARTZ_BRICKS)
                .stairs(ModBlocks.ROSE_QUARTZ_BRICKS_STAIRS)
                .slab(ModBlocks.ROSE_QUARTZ_BRICKS_SLAB);

        blockStateModelGenerator.createTrivialCube(ModBlocks.CHISELED_AMETHYST_BRICKS);
        blockStateModelGenerator.createTrivialCube(ModBlocks.CHISELED_CITRINE_BRICKS);
        blockStateModelGenerator.createTrivialCube(ModBlocks.CHISELED_ROSE_BRICKS);

        // ROSE QUARTZ: el normalito o sea como quartz aja
        blockStateModelGenerator.family(ModBlocks.ROSE_QUARTZ_BLOCK)
                .stairs(ModBlocks.ROSE_QUARTZ_BLOCK_STAIRS)
                .slab(ModBlocks.ROSE_QUARTZ_BLOCK_SLAB);
        blockStateModelGenerator.family(ModBlocks.SMOOTH_ROSE_QUARTZ_BLOCK)
                .stairs(ModBlocks.SMOOTH_ROSE_QUARTZ_BLOCK_STAIRS)
                .slab(ModBlocks.SMOOTH_ROSE_QUARTZ_BLOCK_SLAB);

        blockStateModelGenerator.createTrivialCube(ModBlocks.R_QUARTZ_BRICKS);
        blockStateModelGenerator.createTrivialBlock(
                ModBlocks.CHISELED_ROSE_QUARTZ_BLOCK, TexturedModel.COLUMN_ALT
        );
        blockStateModelGenerator.createAxisAlignedPillarBlock(ModBlocks.R_QUARTZ_PILLAR, TexturedModel.COLUMN_ALT);
// aqui termina waawewe


        blockStateModelGenerator.createTrivialCube(ModBlocks.PYRITE_ORE);
        blockStateModelGenerator.createTrivialCube(ModBlocks.SULFUR_PYRITE_ORE);
        blockStateModelGenerator.createTrivialCube(ModBlocks.ROCK_SALT);
        blockStateModelGenerator.createTrivialCube(ModBlocks.SALT_BLOCK);
        blockStateModelGenerator.createTrivialCube(ModBlocks.GALENA_ORE);
        blockStateModelGenerator.createTrivialCube(ModBlocks.DEEPSLATE_GALENA);
        blockStateModelGenerator.createTrivialCube(ModBlocks.BAUXITE);
        blockStateModelGenerator.createTrivialCube(ModBlocks.CHRYSOCOLLAORE);

        blockStateModelGenerator.createAmethystCluster(
                ModBlocks.STIBNITE
        );

        blockStateModelGenerator.createTrivialCube(ModBlocks.CITRINE);
        blockStateModelGenerator.createTrivialCube(ModBlocks.BUDDING_CITRINE);

        blockStateModelGenerator.createTrivialCube(ModBlocks.ROSE_QUARTZ);
        blockStateModelGenerator.createTrivialCube(ModBlocks.BUDDING_ROSE);


        blockStateModelGenerator.createAmethystCluster(
                ModBlocks.CITRINE_CLUSTER
        );
        blockStateModelGenerator.createAmethystCluster(
                ModBlocks.SMALL_CITRINE_BUD
        );
        blockStateModelGenerator.createAmethystCluster(
                ModBlocks.MEDIUM_CITRINE_BUD
        );
        blockStateModelGenerator.createAmethystCluster(
                ModBlocks.LARGE_CITRINE_BUD
        );

        blockStateModelGenerator.createAmethystCluster(
                ModBlocks.SMALL_ROSE_BUD
        );
        blockStateModelGenerator.createAmethystCluster(
                ModBlocks.MEDIUM_ROSE_BUD
        );
        blockStateModelGenerator.createAmethystCluster(
                ModBlocks.LARGE_ROSE_BUD
        );
        blockStateModelGenerator.createAmethystCluster(
                ModBlocks.ROSE_QUARTZ_CLUSTER
        );

        blockStateModelGenerator.createTrivialCube(ModBlocks.OPAL_BLOCK);

        blockStateModelGenerator.createTrivialCube(ModBlocks.PYRITE_BLOCK);

        blockStateModelGenerator.createTrivialCube(ModBlocks.RAW_LEAD_BLOCK);

        blockStateModelGenerator.createTrivialCube(ModBlocks.LEAD_BLOCK);

        // ==================== azufreeee wazaaaaaaaaa ====================

        // Fogata de azufre
        blockStateModelGenerator.createCampfires(ModBlocks.SULFUR_CAMPFIRE);

        // Antorcha de azufre
        blockStateModelGenerator.createNormalTorch(ModBlocks.SULFUR_TORCH, ModBlocks.SULFUR_WALL_TORCH);

        // Farol de azufre
        blockStateModelGenerator.createLantern(ModBlocks.SULFUR_LANTERN);

    }

    @Override // AQUI LOS ITEMS WAZAAAAAAA
    public void generateItemModels(ItemModelGenerators itemModelGenerator) {

        itemModelGenerator.generateFlatItem(ModItems.PYRITE_CRYSTAL, ModelTemplates.FLAT_ITEM);
        itemModelGenerator.generateFlatItem(ModItems.CINNABAR_POWDER, ModelTemplates.FLAT_ITEM);
        itemModelGenerator.generateFlatItem(ModItems.SULPHUR_CRYSTAL, ModelTemplates.FLAT_ITEM);
        itemModelGenerator.generateFlatItem(ModItems.SULPHUR_POWDER, ModelTemplates.FLAT_ITEM);

        itemModelGenerator.generateFlatItem(ModItems.HALITE, ModelTemplates.FLAT_ITEM);
        itemModelGenerator.generateFlatItem(ModItems.ALUMINUM_INGOT, ModelTemplates.FLAT_ITEM);

        itemModelGenerator.generateFlatItem(ModItems.CITRINE_SHARD, ModelTemplates.FLAT_ITEM);
        itemModelGenerator.generateFlatItem(ModItems.ROSE_SHARD, ModelTemplates.FLAT_ITEM);
        itemModelGenerator.generateFlatItem(ModItems.ROSE_QUARTZ, ModelTemplates.FLAT_ITEM);

        itemModelGenerator.generateFlatItem(ModItems.OPAL, ModelTemplates.FLAT_ITEM);


        itemModelGenerator.generateFlatItem(Item.byBlock(ModBlocks.MINI_GEODE), ModelTemplates.FLAT_ITEM);
        itemModelGenerator.generateFlatItem(Item.byBlock(ModBlocks.MINI_GEODE_R), ModelTemplates.FLAT_ITEM);
        itemModelGenerator.generateFlatItem(Item.byBlock(ModBlocks.MINI_GEODE_C), ModelTemplates.FLAT_ITEM);

        itemModelGenerator.generateFlatItem(ModItems.IRON_BALL, ModelTemplates.FLAT_ITEM);

        itemModelGenerator.generateFlatItem(ModItems.ROCK_HAMMER, ModelTemplates.FLAT_HANDHELD_MACE_ITEM);

        itemModelGenerator.generateFlatItem(ModItems.PYRITE_GUN, ModelTemplates.FLAT_HANDHELD_ITEM);

        itemModelGenerator.generateFlatItem(
                ModBlocks.CITRINE_CLUSTER.asItem(),
                ModelTemplates.FLAT_ITEM
        );
        itemModelGenerator.generateFlatItem(
                ModBlocks.SMALL_CITRINE_BUD.asItem(),
                ModelTemplates.FLAT_ITEM
        );
        itemModelGenerator.generateFlatItem(
                ModBlocks.MEDIUM_CITRINE_BUD.asItem(),
                ModelTemplates.FLAT_ITEM
        );
        itemModelGenerator.generateFlatItem(
                ModBlocks.LARGE_CITRINE_BUD.asItem(),
                ModelTemplates.FLAT_ITEM
        );

        itemModelGenerator.generateFlatItem(
                ModBlocks.ROSE_QUARTZ_CLUSTER.asItem(),
                ModelTemplates.FLAT_ITEM
        );
        itemModelGenerator.generateFlatItem(
                ModBlocks.SMALL_ROSE_BUD.asItem(),
                ModelTemplates.FLAT_ITEM
        );
        itemModelGenerator.generateFlatItem(
                ModBlocks.MEDIUM_ROSE_BUD.asItem(),
                ModelTemplates.FLAT_ITEM
        );
        itemModelGenerator.generateFlatItem(
                ModBlocks.LARGE_ROSE_BUD.asItem(),
                ModelTemplates.FLAT_ITEM
        );

        itemModelGenerator.generateFlatItem(
                ModBlocks.STIBNITE.asItem(),
                ModelTemplates.FLAT_ITEM
        );

        itemModelGenerator.generateFlatItem(ModItems.SILI_CATO_SPAWN_EGG, ModelTemplates.FLAT_ITEM);
        itemModelGenerator.generateFlatItem(ModItems.BORE_SPAWN_EGG, ModelTemplates.FLAT_ITEM);

        itemModelGenerator.generateFlatItem(ModItems.MINERAL_ADDON_TEMPLATE, ModelTemplates.FLAT_ITEM);

        itemModelGenerator.generateFlatItem(ModItems.BORE_ROD, ModelTemplates.FLAT_ITEM);
        itemModelGenerator.generateFlatItem(ModItems.MINERAL_SHARD, ModelTemplates.FLAT_ITEM);

        itemModelGenerator.generateFlatItem(ModItems.LEAD_INGOT, ModelTemplates.FLAT_ITEM);
        itemModelGenerator.generateFlatItem(ModItems.LEAD_NUGGET, ModelTemplates.FLAT_ITEM);
        itemModelGenerator.generateFlatItem(ModItems.RAW_LEAD, ModelTemplates.FLAT_ITEM);
    }

    @Override
    public String getName() {
        return "RegnumLapideumModModelProvider";
    }
}