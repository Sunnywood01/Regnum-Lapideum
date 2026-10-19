package com.regnum_lapideum.client.datagen;

import com.regnum_lapideum.block.ModBlocks;
import com.regnum_lapideum.item.ModItems;
import net.fabricmc.fabric.api.client.datagen.v1.provider.FabricModelProvider;
import net.fabricmc.fabric.api.datagen.v1.FabricPackOutput;
import net.minecraft.client.data.models.BlockModelGenerators;
import net.minecraft.client.data.models.ItemModelGenerators;
import net.minecraft.client.data.models.model.ModelTemplates;
import net.minecraft.client.data.models.model.TextureMapping;
import net.minecraft.client.data.models.model.TextureSlot;
import net.minecraft.client.data.models.model.TexturedModel;
import net.minecraft.world.item.Item;

public class RegnumLapideumModModelProvider extends FabricModelProvider {
    public RegnumLapideumModModelProvider(FabricPackOutput output) {
        super(output);
    }

    @Override
    public void generateBlockStateModels(BlockModelGenerators blockStateModelGenerator) {

        // iNTENTOS DE METER CLUSTER DE CITRINE
        blockStateModelGenerator.createAmethystCluster(
                ModBlocks.CITRINE_CLUSTER
        );

        blockStateModelGenerator.createTrivialCube(ModBlocks.PYRITE_ORE);
        blockStateModelGenerator.createTrivialCube(ModBlocks.ROCK_SALT);
        blockStateModelGenerator.createTrivialCube(ModBlocks.CITRINE);
        blockStateModelGenerator.createTrivialCube(ModBlocks.GALENA_ORE);

        blockStateModelGenerator.createAmethystCluster(
                ModBlocks.STIBNITE
        );
    }

    @Override
    public void generateItemModels(ItemModelGenerators itemModelGenerator) {

        itemModelGenerator.generateFlatItem(ModItems.PYRITE_CRYSTAL, ModelTemplates.FLAT_ITEM);
        itemModelGenerator.generateFlatItem(ModItems.CINNABAR_POWDER, ModelTemplates.FLAT_ITEM);
        itemModelGenerator.generateFlatItem(ModItems.SULPHUR_CRYSTAL, ModelTemplates.FLAT_ITEM);
        itemModelGenerator.generateFlatItem(ModItems.HALITE, ModelTemplates.FLAT_ITEM);

        itemModelGenerator.generateFlatItem(ModItems.IRON_BALL, ModelTemplates.FLAT_ITEM);

        itemModelGenerator.generateFlatItem(ModItems.ROCK_HAMMER, ModelTemplates.FLAT_HANDHELD_MACE_ITEM);
        itemModelGenerator.generateFlatItem(ModItems.PYRITE_GUN, ModelTemplates.FLAT_HANDHELD_ITEM);

        itemModelGenerator.generateFlatItem(
                ModBlocks.CITRINE_CLUSTER.asItem(),
                ModelTemplates.FLAT_ITEM
        );

        itemModelGenerator.generateFlatItem(
                ModBlocks.STIBNITE.asItem(),
                ModelTemplates.FLAT_ITEM
        );
    }

    @Override
    public String getName() {
        return "RegnumLapideumModModelProvider";
    }
}