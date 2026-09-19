package com.regnum_lapideum.client.datagen;

import java.util.concurrent.CompletableFuture;

import com.regnum_lapideum.RegnumLapideum;
import com.regnum_lapideum.block.ModBlockItemsId;
import com.regnum_lapideum.tag.ModBlockTags;
import net.minecraft.core.HolderLookup;
import net.fabricmc.fabric.api.datagen.v1.FabricPackOutput;
import net.fabricmc.fabric.api.datagen.v1.provider.FabricTagsProvider;
import net.minecraft.core.registries.Registries;
import net.minecraft.references.BlockItemIds;
import net.minecraft.resources.Identifier;
import net.minecraft.resources.ResourceKey;
import net.minecraft.tags.BlockTags;
import net.minecraft.tags.TagKey;
import net.minecraft.world.item.Item;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.Blocks;

public class RegnumLapideumBlockTagProvider extends FabricTagsProvider.BlockTagsProvider {
    public RegnumLapideumBlockTagProvider(
            FabricPackOutput output,
            CompletableFuture<HolderLookup.Provider> registriesFuture) {
        super(output, registriesFuture);
    }

    @Override
    protected void addTags(HolderLookup.Provider wrapperLookup) {

        builder(BlockTags.MINEABLE_WITH_PICKAXE)
                .add(ModBlockItemsId.CHRYSOCOLLAORE)
                .add(ModBlockItemsId.PYRITE_ORE)
                .add(ModBlockItemsId.BAUXITE);

        // Usa escala de Mohs
        // Wood = 2 a 3
        // Gold = 2 a 3
        // Copper = 3
        // Stone = 4 a 5 (Como si fuera Slate)
        // Iron = 5 a 7 (Como si fuera Steel)
        // Diamond = 10

        builder(BlockTags.NEEDS_STONE_TOOL) // Cualquier cosa mayor que 4 pero menor que 6
                .add(ModBlockItemsId.CHRYSOCOLLAORE)
                .add(ModBlockItemsId.BAUXITE);

        builder(BlockTags.NEEDS_IRON_TOOL) // Cualquier cosa mayor que 5 pero menor que 8
                .add(ModBlockItemsId.PYRITE_ORE);

        builder(ModBlockTags.gold_ore_replaceable)
                .add(BlockItemIds.GOLD_ORE);
    }
}