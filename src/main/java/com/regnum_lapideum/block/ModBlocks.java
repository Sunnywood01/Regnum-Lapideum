package com.regnum_lapideum.block;

import com.regnum_lapideum.item.ModItems;
import net.fabricmc.api.ModInitializer;
import net.minecraft.core.Registry;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.references.BlockItemId;
import net.minecraft.resources.ResourceKey;
import net.minecraft.world.item.BlockItem;
import net.minecraft.world.item.Item;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.SoundType;
import net.minecraft.world.level.block.state.BlockBehaviour;

import java.util.function.Function;

public class ModBlocks {

    private static Block register(BlockItemId id, Function<BlockBehaviour.Properties,
            Block> blockFactory, BlockBehaviour.Properties properties) {

    // Create the block instance
    Block block = register(id.block(), blockFactory, properties);

    // Create the block item instance
    BlockItem blockItem = new BlockItem(block, new Item.Properties().useBlockDescriptionPrefix().setId(id.item()));
    Registry.register(BuiltInRegistries.ITEM, id.item(), blockItem);

    return block;
    }

    private static Block register(ResourceKey<Block> id, Function<BlockBehaviour.Properties, Block> blockFactory,
                                  BlockBehaviour.Properties properties) {
        // Create the block instance
        Block block = blockFactory.apply(properties.setId(id));

        return Registry.register(BuiltInRegistries.BLOCK, id, block);
    }

    public static final Block CHRYSOCOLLAORE = register(
            ModBlockItemsId.CHRYSOCOLLAORE,
            Block::new,
            BlockBehaviour.Properties.of().
                    sound(SoundType.DRIPSTONE_BLOCK).
                    requiresCorrectToolForDrops()
                    .destroyTime(3.0f) // Hrd = 2 a 4
    );

    public static final Block BAUXITE = register(
            ModBlockItemsId.BAUXITE,
            Block::new,
            BlockBehaviour.Properties.of().
                    sound(SoundType.DRIPSTONE_BLOCK).
                    requiresCorrectToolForDrops()
                    .destroyTime(2.8f) // Hrd = 1 a 3
    );


    public static final Block PYRITE_ORE = register(
            ModBlockItemsId.PYRITE_ORE,
            Block::new,
            BlockBehaviour.Properties.of()
                    .sound(SoundType.DRIPSTONE_BLOCK)
                    .requiresCorrectToolForDrops()
                    .destroyTime(3.4f) // Hrd = 6
    );

    public static final Block ROCK_SALT = register(
            ModBlockItemsId.ROCK_SALT,
            Block::new,
            BlockBehaviour.Properties.of()
                    .sound(SoundType.DRIPSTONE_BLOCK)
                    .requiresCorrectToolForDrops()
                    .destroyTime(3.4f) // Hrd = 6
    );

    public static void initialize() {
    }
}
