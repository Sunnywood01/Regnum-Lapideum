package com.regnum_lapideum.client.datagen.tags;

import java.util.concurrent.CompletableFuture;

import com.regnum_lapideum.block.ModBlockItemsId;
import com.regnum_lapideum.block.ModBlocks;
import com.regnum_lapideum.tag.ModBlockTags;
import net.minecraft.core.HolderLookup;
import net.fabricmc.fabric.api.datagen.v1.FabricPackOutput;
import net.fabricmc.fabric.api.datagen.v1.provider.FabricTagsProvider;
import net.minecraft.references.BlockItemIds;
import net.minecraft.tags.BlockTags;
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
                .add(ModBlockItemsId.PYRITE_BLOCK)
                .add(ModBlockItemsId.SULFUR_PYRITE_ORE)

                .add(ModBlockItemsId.STIBNITE)

                .add(ModBlockItemsId.BAUXITE)

                .add(ModBlockItemsId.GALENA_ORE)
                .add(ModBlockItemsId.DEEPSLATE_GALENA)
                .add(ModBlockItemsId.RAW_LEAD_BLOCK)
                .add(ModBlockItemsId.LEAD_BLOCK)


                .add(ModBlockItemsId.ROCK_SALT)
                .add(ModBlockItemsId.SALT_BLOCK)

                // Todos los clusters, siligatos y etc.
                .add(ModBlockItemsId.CITRINE)
                .add(ModBlockItemsId.CITRINE_CLUSTER)
                .add(ModBlockItemsId.BUDDING_CITRINE)
                .add(ModBlockItemsId.SMALL_CITRINE_BUD) 
                .add(ModBlockItemsId.MEDIUM_CITRINE_BUD)
                .add(ModBlockItemsId.LARGE_CITRINE_BUD)
                .add(ModBlockItemsId.ROSE_QUARTZ)
                .add(ModBlockItemsId.ROSE_QUARTZ_CLUSTER)
                .add(ModBlockItemsId.BUDDING_ROSE)
                .add(ModBlockItemsId.SMALL_ROSE_BUD)
                .add(ModBlockItemsId.MEDIUM_ROSE_BUD)
                .add(ModBlockItemsId.LARGE_ROSE_BUD)


                // bloques de construccion
                .add(ModBlockItemsId.AMETHYST_PILLAR)
                .add(ModBlockItemsId.CITRINE_PILLAR)
                .add(ModBlockItemsId.ROSE_QUARTZ_PILLAR)
                .add(ModBlockItemsId.R_QUARTZ_PILLAR)

                .add(ModBlockItemsId.AMETHYST_BRICKS)
                .add(ModBlockItemsId.AMETHYST_BRICKS_SLAB)
                .add(ModBlockItemsId.AMETHYST_BRICKS_STAIRS)

                .add(ModBlockItemsId.CITRINE_BRICKS)
                .add(ModBlockItemsId.CITRINE_BRICKS_SLAB)
                .add(ModBlockItemsId.CITRINE_BRICKS_STAIRS)

                .add(ModBlockItemsId.ROSE_QUARTZ_BRICKS)
                .add(ModBlockItemsId.ROSE_QUARTZ_BRICKS_SLAB)
                .add(ModBlockItemsId.ROSE_QUARTZ_BRICKS_STAIRS)

                .add(ModBlockItemsId.CHISELED_AMETHYST_BRICKS)
                .add(ModBlockItemsId.CHISELED_CITRINE_BRICKS)
                .add(ModBlockItemsId.CHISELED_ROSE_BRICKS)

                .add(ModBlockItemsId.ROSE_QUARTZ_BLOCK)
                .add(ModBlockItemsId.ROSE_QUARTZ_BLOCK_STAIRS)
                .add(ModBlockItemsId.ROSE_QUARTZ_BLOCK_SLAB)
                .add(ModBlockItemsId.SMOOTH_ROSE_QUARTZ_BLOCK)
                .add(ModBlockItemsId.SMOOTH_ROSE_QUARTZ_BLOCK_STAIRS)
                .add(ModBlockItemsId.SMOOTH_ROSE_QUARTZ_BLOCK_SLAB)
                .add(ModBlockItemsId.CHISELED_ROSE_QUARTZ_BLOCK)
                .add(ModBlockItemsId.R_QUARTZ_BRICKS)
                .add(ModBlockItemsId.R_QUARTZ_PILLAR)



                .add(ModBlockItemsId.OPAL_BLOCK)

                .add(ModBlockItemsId.SULFUR_LANTERN);

        builder(BlockTags.MINEABLE_WITH_AXE)
                .add(ModBlockItemsId.SULFUR_CAMPFIRE);

        // Usa escala de Mohs
        // Wood = 2 a 3
        // Gold = 2 a 3
        // Copper = 3
        // Stone = 4 a 5 (Como si fuera Slate)
        // Iron = 5 a 7 (Como si fuera Steel)
        // Diamond = 10
        builder(BlockTags.NEEDS_STONE_TOOL) // cualquiero cosa mayor que 1 pero menor que 3
                .add(ModBlockItemsId.ROCK_SALT)

                // Cualquier cosa mayor que 4 pero menor que 6
                .add(ModBlockItemsId.CHRYSOCOLLAORE)
                .add(ModBlockItemsId.BAUXITE)

                .add(ModBlockItemsId.GALENA_ORE)
                .add(ModBlockItemsId.DEEPSLATE_GALENA)
                .add(ModBlockItemsId.RAW_LEAD_BLOCK)
                .add(ModBlockItemsId.LEAD_BLOCK)

                .add(ModBlockItemsId.STIBNITE)
                .add(ModBlockItemsId.SALT_BLOCK);

        builder(BlockTags.NEEDS_IRON_TOOL) // Cualquier cosa mayor que 5 pero menor que 8
                .add(ModBlockItemsId.PYRITE_ORE)
                .add(ModBlockItemsId.SULFUR_PYRITE_ORE)
                .add(ModBlockItemsId.OPAL_BLOCK);


        builder(ModBlockTags.gold_ore_replaceable)
                .add(BlockItemIds.GOLD_ORE);


        builder(ModBlockTags.buddings)
                .add(BlockItemIds.BUDDING_AMETHYST)

                .add(ModBlockItemsId.BUDDING_ROSE)
                .add(ModBlockItemsId.BUDDING_CITRINE);

        builder(ModBlockTags.hammer_breakable)
                .add(BlockItemIds.SULFUR)
                .add(BlockItemIds.CINNABAR)
                .add(BlockItemIds.AMETHYST_BLOCK)
                .add(BlockItemIds.SMOOTH_BASALT)

                .add(ModBlockItemsId.OPAL_BLOCK)
                .add(ModBlockItemsId.CITRINE)
                .add(ModBlockItemsId.ROSE_QUARTZ);

    }
}