package com.regnum_lapideum.block;

import com.regnum_lapideum.RegnumLapideum;
import com.regnum_lapideum.item.ModItems;
import com.regnum_lapideum.particle.ModParticles;
import net.fabricmc.api.ModInitializer;
import net.minecraft.core.Direction;
import net.minecraft.core.Registry;
import net.minecraft.core.particles.ParticleType;
import net.minecraft.core.particles.ParticleTypes;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.core.registries.Registries;
import net.minecraft.data.BlockFamily;
import net.minecraft.references.BlockItemId;
import net.minecraft.references.BlockItemIds;
import net.minecraft.resources.Identifier;
import net.minecraft.resources.ResourceKey;
import net.minecraft.world.item.BlockItem;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.StandingAndWallBlockItem;
import net.minecraft.world.level.block.*;
import net.minecraft.world.level.block.state.BlockBehaviour;
import net.minecraft.world.level.material.MapColor;
import net.minecraft.world.level.material.PushReaction;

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

    public static final Block SULFUR_FIRE = register(
            ModBlockItemsId.SULFUR_FIRE.block(),
            SulfurFireBlock::new,
            BlockBehaviour.Properties.of()
                    .noCollision()
                    .instabreak()
                    .lightLevel(state -> 10)
                    .noOcclusion()
    );

    public static final Block CHRYSOCOLLAORE = register(
            ModBlockItemsId.CHRYSOCOLLAORE,
            Block::new,
            BlockBehaviour.Properties.of().
                    sound(SoundType.DRIPSTONE_BLOCK).
                    requiresCorrectToolForDrops()
                    .strength(3.0f) // Hrd = 2 a 4
    );

    public static final Block BAUXITE = register(
            ModBlockItemsId.BAUXITE,
            Block::new,
            BlockBehaviour.Properties.of().
                    sound(SoundType.DRIPSTONE_BLOCK).
                    requiresCorrectToolForDrops()
                    .strength(2.8f) // Hrd = 1 a 3
    );
    // eStos 2  DE ARRIBA ya tienen block model hecho a mano y chaqueta

    public static final Block PYRITE_ORE = register(
            ModBlockItemsId.PYRITE_ORE,
            Block::new,
            BlockBehaviour.Properties.of()
                    .sound(SoundType.DRIPSTONE_BLOCK)
                    .requiresCorrectToolForDrops()
                    .strength(3.4f) // Hrd = 6
    );
    public static final Block SULFUR_PYRITE_ORE = register(
            ModBlockItemsId.SULFUR_PYRITE_ORE,
            Block::new,
            BlockBehaviour.Properties.of()
                    .sound(SoundType.CINNABAR)
                    .requiresCorrectToolForDrops()
                    .strength(3.0f) // Hrd = 6 == 3.4 PERO azufre resta puntos
    );

    public static final Block ROCK_SALT = register(
            ModBlockItemsId.ROCK_SALT,
            Block::new,
            BlockBehaviour.Properties.of()
                    .sound(SoundType.STONE)
                    .requiresCorrectToolForDrops()
                    .strength(2.0f) // Hrd = 2 1/2
    );
    public static final Block SALT_BLOCK = register(
            ModBlockItemsId.SALT_BLOCK,
            Block::new,
            BlockBehaviour.Properties.of()
                    .sound(SoundType.SAND)
                    .strength(1.0f)
    );

    // Usa escala de Mohs
    // Wood = 2 a 3
    // Gold = 2 a 3
    // Copper = 3
    // Stone = 4 a 5 (Como si fuera Slate)
    // Iron = 5 a 7 (Como si fuera Steel)
    // Diamond = 10

    // ===================================== BATCH 2 =?=======================================

    public static final Block GALENA_ORE = register(
            ModBlockItemsId.GALENA_ORE,
            Block::new,
            BlockBehaviour.Properties.of().
                    sound(SoundType.STONE).
                    requiresCorrectToolForDrops()
                    .strength(3.0f) // Hrd = 2 a 4
    );

    public static final Block DEEPSLATE_GALENA = register(
            ModBlockItemsId.DEEPSLATE_GALENA,
            Block::new,
            BlockBehaviour.Properties.of().
                    sound(SoundType.DEEPSLATE).
                    requiresCorrectToolForDrops()
                    .strength(4.5f) // Hrd = 2 a 4
    );


    public static final Block STIBNITE = register(
            ModBlockItemsId.STIBNITE,
            p -> new AmethystClusterBlock(10.0F, 7.0F, p),
            BlockBehaviour.Properties.of()
                    .mapColor(MapColor.COLOR_BLACK)
                    .forceSolidOn()
                    .noOcclusion()
                    .sound(SoundType.SMALL_AMETHYST_BUD)
                    .requiresCorrectToolForDrops()
                    .strength(2.0F)
                    .lightLevel(statex -> 1)
                    .pushReaction(PushReaction.DESTROY)
    );


    // RECUERDA CREAR EL RESTO DE BUDDINGS Y EL GENERADOR
    public static final Block CITRINE = register(
            ModBlockItemsId.CITRINE,
            Block::new,
            BlockBehaviour.Properties.of()
                    .mapColor(MapColor.COLOR_ORANGE)
                    .sound(SoundType.AMETHYST)
                    .requiresCorrectToolForDrops().lightLevel(statex -> 1)
                    .strength(1.5f)
    );

    public static final Block CITRINE_CLUSTER = register(
            ModBlockItemsId.CITRINE_CLUSTER,
            p -> new AmethystClusterBlock(7.0F, 10.0F, p),
            BlockBehaviour.Properties.of()
                    .mapColor(MapColor.COLOR_ORANGE)
                    .forceSolidOn()
                    .noOcclusion()
                    .sound(SoundType.AMETHYST_CLUSTER)
                    .strength(1.5F)
                    .lightLevel(statex -> 6)
                    .pushReaction(PushReaction.DESTROY)
    );
    public static final Block SMALL_CITRINE_BUD = register(
            ModBlockItemsId.SMALL_CITRINE_BUD,
            p -> new AmethystClusterBlock(3.0F, 8.0F, p),
            BlockBehaviour.Properties.of()
                    .mapColor(MapColor.COLOR_ORANGE)
                    .forceSolidOn()
                    .noOcclusion()
                    .sound(SoundType.SMALL_AMETHYST_BUD)
                    .	strength(0.5F, 1.5F)
                    .lightLevel(statex -> 1)
                    .pushReaction(PushReaction.DESTROY)
    );
    public static final Block MEDIUM_CITRINE_BUD = register(
            ModBlockItemsId.MEDIUM_CITRINE_BUD,
            p -> new AmethystClusterBlock(4.0F, 10.0F, p),
            BlockBehaviour.Properties.of()
                    .mapColor(MapColor.COLOR_ORANGE)
                    .forceSolidOn()
                    .noOcclusion()
                    .sound(SoundType.MEDIUM_AMETHYST_BUD)
                    .strength(0.8F, 1.5F)
                    .lightLevel(statex -> 3)
                    .pushReaction(PushReaction.DESTROY)
    );
    public static final Block LARGE_CITRINE_BUD = register(
            ModBlockItemsId.LARGE_CITRINE_BUD,
            p -> new AmethystClusterBlock(5.0F, 10.0F, p),
            BlockBehaviour.Properties.of()
                    .mapColor(MapColor.COLOR_ORANGE)
                    .forceSolidOn()
                    .noOcclusion()
                    .sound(SoundType.LARGE_AMETHYST_BUD)
                    .strength(1.1F, 1.5F)
                    .lightLevel(statex -> 5)
                    .pushReaction(PushReaction.DESTROY)
    );
    public static final Block BUDDING_CITRINE = register(
            ModBlockItemsId.BUDDING_CITRINE,
            BuddingCitrineBlock::new,
            BlockBehaviour.Properties.of()
                    .mapColor(MapColor.COLOR_ORANGE)
                    .randomTicks().lightLevel(statex -> 2)
                    .sound(SoundType.AMETHYST)
                    .requiresCorrectToolForDrops()
                    .strength(1.5f));
    //=================================================================0
    // MISMO PARA R.QUARTZ
    public static final Block ROSE_QUARTZ_CLUSTER = register(
            ModBlockItemsId.ROSE_QUARTZ_CLUSTER,
            p -> new AmethystClusterBlock(7.0F, 10.0F, p),
            BlockBehaviour.Properties.of()
                    .mapColor(MapColor.COLOR_PINK)
                    .forceSolidOn()
                    .noOcclusion()
                    .sound(SoundType.AMETHYST_CLUSTER)
                    .strength(1.5F)
                    .lightLevel(statex -> 7)
                    .pushReaction(PushReaction.DESTROY)
    );
    public static final Block SMALL_ROSE_BUD = register(
            ModBlockItemsId.SMALL_ROSE_BUD,
            p -> new AmethystClusterBlock(3.0F, 8.0F, p),
            BlockBehaviour.Properties.of()
                    .mapColor(MapColor.COLOR_PINK)
                    .forceSolidOn()
                    .noOcclusion()
                    .sound(SoundType.SMALL_AMETHYST_BUD)
                    .	strength(0.5F, 1.5F)
                    .lightLevel(statex -> 1)
                    .pushReaction(PushReaction.DESTROY)
    );
    public static final Block MEDIUM_ROSE_BUD = register(
            ModBlockItemsId.MEDIUM_ROSE_BUD,
            p -> new AmethystClusterBlock(4.0F, 10.0F, p),
            BlockBehaviour.Properties.of()
                    .mapColor(MapColor.COLOR_PINK)
                    .forceSolidOn()
                    .noOcclusion()
                    .sound(SoundType.MEDIUM_AMETHYST_BUD)
                    .strength(0.8F, 1.5F)
                    .lightLevel(statex -> 3)
                    .pushReaction(PushReaction.DESTROY)
    );
    public static final Block LARGE_ROSE_BUD = register(
            ModBlockItemsId.LARGE_ROSE_BUD,
            p -> new AmethystClusterBlock(5.0F, 10.0F, p),
            BlockBehaviour.Properties.of()
                    .mapColor(MapColor.COLOR_PINK)
                    .forceSolidOn()
                    .noOcclusion()
                    .sound(SoundType.LARGE_AMETHYST_BUD)
                    .strength(1.1F, 1.5F)
                    .lightLevel(state -> 5)
                    .pushReaction(PushReaction.DESTROY)
    );
    public static final Block ROSE_QUARTZ = register(
            ModBlockItemsId.ROSE_QUARTZ,
            Block::new,
            BlockBehaviour.Properties.of().mapColor(MapColor.COLOR_PINK)
                    .sound(SoundType.AMETHYST)
                    .requiresCorrectToolForDrops().lightLevel(state -> 3)
                    .strength(1.5f)
    );
    public static final Block BUDDING_ROSE = register(
            ModBlockItemsId.BUDDING_ROSE,
            BuddingRoseBlock::new,
            BlockBehaviour.Properties.of()
                    .mapColor(MapColor.COLOR_PINK)
                    .randomTicks()
                    .sound(SoundType.AMETHYST).lightLevel(state -> 4)
                    .requiresCorrectToolForDrops()
                    .strength(1.5f)
    );
    // =============== parte de luego ======================

//    public static final Block WOLFRAMITE = register(
//            ModBlockItemsId.WOLFRAMITE,
//            Block::new,
//            BlockBehaviour.Properties.of()
//                    .mapColor(MapColor.COLOR_LIGHT_GRAY)
//                    .sound(SoundType.LANTERN)
//                    .requiresCorrectToolForDrops()
//                    .strength(3f)
//    );

    public static final Block MINI_GEODE = register(
            ModBlockItemsId.MINI_GEODE,
            MiniGeodeBlock:: new,
            BlockBehaviour.Properties.of()
                    .strength(1.5f)
                    .sound(SoundType.SMALL_AMETHYST_BUD)
                    .noOcclusion()
                    .lightLevel(state -> 4)
    );
    public static final Block MINI_GEODE_C = register(
            ModBlockItemsId.MINI_GEODE_C,
            MiniGeodeBlock:: new,
            BlockBehaviour.Properties.of()
                    .strength(1.5f)
                    .sound(SoundType.SMALL_AMETHYST_BUD)
                    .noOcclusion()
                    .lightLevel(state -> 5)
    );
    public static final Block MINI_GEODE_R = register(
            ModBlockItemsId.MINI_GEODE_R,
            MiniGeodeBlock:: new,
            BlockBehaviour.Properties.of()
                    .strength(1.5f)
                    .sound(SoundType.SMALL_AMETHYST_BUD)
                    .noOcclusion()
                    .lightLevel(state -> 6)
    );
    // =============== bloques de construccion de silicatos ======================

    public static final Block AMETHYST_PILLAR = register(
            ModBlockItemsId.AMETHYST_PILLAR,
            RotatedPillarBlock::new,
            BlockBehaviour.Properties.of()
                    .sound(SoundType.AMETHYST).requiresCorrectToolForDrops()
                    .strength(1.5F, 1.5F)
                    .lightLevel(state -> 1)
    );
    public static final Block CITRINE_PILLAR = register(
            ModBlockItemsId.CITRINE_PILLAR,
            RotatedPillarBlock::new,
            BlockBehaviour.Properties.of()
                    .sound(SoundType.AMETHYST).requiresCorrectToolForDrops()
                    .strength(1.5F, 1.5F)
                    .lightLevel(state -> 1)
    );
    public static final Block ROSE_QUARTZ_PILLAR = register(
            ModBlockItemsId.ROSE_QUARTZ_PILLAR,
            RotatedPillarBlock::new,
            BlockBehaviour.Properties.of().requiresCorrectToolForDrops()
                    .sound(SoundType.AMETHYST)
                    .strength(1.5F, 1.5F)
                    .lightLevel(state -> 1)
    );

    public static final Block AMETHYST_BRICKS = register(
            ModBlockItemsId.AMETHYST_BRICKS,
            Block::new,
            BlockBehaviour.Properties.of().requiresCorrectToolForDrops()
                    .sound(SoundType.AMETHYST)
                    .strength(1.5F, 1.5F)
                    .lightLevel(state -> 1)
    );
    public static final Block AMETHYST_BRICKS_STAIRS = register(
            ModBlockItemsId.AMETHYST_BRICKS_STAIRS,
            settings -> new StairBlock(AMETHYST_BRICKS.defaultBlockState(), settings), BlockBehaviour.Properties.of()
    .sound(SoundType.AMETHYST
    ).strength(1.5F, 1.5F).requiresCorrectToolForDrops());

    public static final Block AMETHYST_BRICKS_SLAB = register(
            ModBlockItemsId.AMETHYST_BRICKS_SLAB,
            SlabBlock::new,
            BlockBehaviour.Properties.of().requiresCorrectToolForDrops()
                    .sound(SoundType.AMETHYST)
                    .strength(1.5F, 1.5F)
                    .lightLevel(state -> 1)
    );

    public static final BlockFamily AMETHYST_BRICKS_FAMILY =
            new BlockFamily.Builder(ModBlocks.AMETHYST_BRICKS)
                    .stairs(ModBlocks.AMETHYST_BRICKS_STAIRS)
                    .slab(ModBlocks.AMETHYST_BRICKS_SLAB)
                    .getFamily();

    public static final Block CITRINE_BRICKS = register(
            ModBlockItemsId.CITRINE_BRICKS,
            Block::new,
            BlockBehaviour.Properties.of().requiresCorrectToolForDrops()
                    .sound(SoundType.AMETHYST)
                    .strength(1.5F, 1.5F)
                    .lightLevel(state -> 1)
    );
    public static final Block CITRINE_BRICKS_STAIRS = register(
            ModBlockItemsId.CITRINE_BRICKS_STAIRS,
            settings -> new StairBlock(
                    CITRINE_BRICKS.defaultBlockState(),
                    settings
            ),
            BlockBehaviour.Properties.of()
                    .sound(SoundType.AMETHYST).requiresCorrectToolForDrops()
                    .strength(1.5F, 1.5F)
                    .lightLevel(state -> 1)
    );

    public static final Block CITRINE_BRICKS_SLAB = register(
            ModBlockItemsId.CITRINE_BRICKS_SLAB,
            SlabBlock::new,
            BlockBehaviour.Properties.of()
                    .sound(SoundType.AMETHYST).requiresCorrectToolForDrops()
                    .strength(1.5F, 1.5F)
                    .lightLevel(state -> 1)
    );

    public static final BlockFamily CITRINE_BRICKS_FAMILY =
            new BlockFamily.Builder(ModBlocks.CITRINE_BRICKS)
                    .stairs(ModBlocks.CITRINE_BRICKS_STAIRS)
                    .slab(ModBlocks.CITRINE_BRICKS_SLAB)
                    .getFamily();

    public static final Block ROSE_QUARTZ_BRICKS = register(
            ModBlockItemsId.ROSE_QUARTZ_BRICKS,
            Block::new,
            BlockBehaviour.Properties.of()
                    .sound(SoundType.AMETHYST).requiresCorrectToolForDrops()
                    .strength(1.5F, 1.5F)
                    .lightLevel(state -> 1)
    );

    public static final Block ROSE_QUARTZ_BRICKS_STAIRS = register(
            ModBlockItemsId.ROSE_QUARTZ_BRICKS_STAIRS,
            settings -> new StairBlock(
                    ROSE_QUARTZ_BRICKS.defaultBlockState(),
                    settings
            ),
            BlockBehaviour.Properties.of()
                    .sound(SoundType.AMETHYST).requiresCorrectToolForDrops()
                    .strength(1.5F, 1.5F)
                    .lightLevel(state -> 1)
    );

    public static final Block ROSE_QUARTZ_BRICKS_SLAB = register(
            ModBlockItemsId.ROSE_QUARTZ_BRICKS_SLAB,
            SlabBlock::new,
            BlockBehaviour.Properties.of()
                    .sound(SoundType.AMETHYST).requiresCorrectToolForDrops()
                    .strength(1.5F, 1.5F)
                    .lightLevel(state -> 1)
    );

    public static final BlockFamily ROSE_QUARTZ_BRICKS_FAMILY =
            new BlockFamily.Builder(ModBlocks.ROSE_QUARTZ_BRICKS)
                    .stairs(ModBlocks.ROSE_QUARTZ_BRICKS_STAIRS)
                    .slab(ModBlocks.ROSE_QUARTZ_BRICKS_SLAB)
                    .getFamily();

    public static final Block CHISELED_AMETHYST_BRICKS = register(
            ModBlockItemsId.CHISELED_AMETHYST_BRICKS,
            Block::new,
            BlockBehaviour.Properties.of()
                    .sound(SoundType.AMETHYST).requiresCorrectToolForDrops()
                    .strength(1.5F, 1.5F)
                    .lightLevel(state -> 1)
    );
    public static final Block CHISELED_CITRINE_BRICKS = register(
            ModBlockItemsId.CHISELED_CITRINE_BRICKS,
            Block::new,
            BlockBehaviour.Properties.of()
                    .sound(SoundType.AMETHYST).requiresCorrectToolForDrops()
                    .strength(1.5F, 1.5F)
                    .lightLevel(state -> 1)
    );
    public static final Block CHISELED_ROSE_BRICKS = register(
            ModBlockItemsId.CHISELED_ROSE_BRICKS,
            Block::new,
            BlockBehaviour.Properties.of()
                    .sound(SoundType.AMETHYST).requiresCorrectToolForDrops()
                    .strength(1.5F, 1.5F)
                    .lightLevel(state -> 1)
    );


    // xd mas quartz pero rosadito

    public static final Block ROSE_QUARTZ_BLOCK = register(
            ModBlockItemsId.ROSE_QUARTZ_BLOCK,
            Block::new,
            BlockBehaviour.Properties.of()
                    .sound(SoundType.STONE).requiresCorrectToolForDrops()
                    .strength(.8F, 1.5F)
    );

    public static final Block ROSE_QUARTZ_BLOCK_STAIRS = register(
            ModBlockItemsId.ROSE_QUARTZ_BLOCK_STAIRS,
            settings -> new StairBlock(
                    ROSE_QUARTZ_BRICKS.defaultBlockState(),
                    settings
            ),
            BlockBehaviour.Properties.of().requiresCorrectToolForDrops()
                    .sound(SoundType.STONE)
                    .strength(.8F, 1.5F)
    );

    public static final Block ROSE_QUARTZ_BLOCK_SLAB = register(
            ModBlockItemsId.ROSE_QUARTZ_BLOCK_SLAB,
            SlabBlock::new,
            BlockBehaviour.Properties.of().requiresCorrectToolForDrops()
                    .sound(SoundType.STONE)
                    .strength(.8F, 1.5F)
    );

    public static final Block SMOOTH_ROSE_QUARTZ_BLOCK = register(
            ModBlockItemsId.SMOOTH_ROSE_QUARTZ_BLOCK,
            Block::new,
            BlockBehaviour.Properties.of().requiresCorrectToolForDrops()
                    .sound(SoundType.STONE)
                    .strength(2F, 1.5F)
    );

    public static final Block SMOOTH_ROSE_QUARTZ_BLOCK_STAIRS = register(
            ModBlockItemsId.SMOOTH_ROSE_QUARTZ_BLOCK_STAIRS,
            settings -> new StairBlock(
                    ROSE_QUARTZ_BRICKS.defaultBlockState(),
                    settings
            ),
            BlockBehaviour.Properties.of().requiresCorrectToolForDrops()
                    .sound(SoundType.STONE)
                    .strength(2F, 1.5F)
    );

    public static final Block SMOOTH_ROSE_QUARTZ_BLOCK_SLAB = register(
            ModBlockItemsId.SMOOTH_ROSE_QUARTZ_BLOCK_SLAB,
            SlabBlock::new,
            BlockBehaviour.Properties.of()
                    .sound(SoundType.STONE).requiresCorrectToolForDrops()
                    .strength(2F, 1.5F)
    );

    public static final Block R_QUARTZ_BRICKS = register(
            ModBlockItemsId.R_QUARTZ_BRICKS,
            Block::new,
            BlockBehaviour.Properties.of()
                    .sound(SoundType.STONE).requiresCorrectToolForDrops()
                    .strength(.8F, 1.5F)
    );


    public static final Block R_QUARTZ_PILLAR = register(
            ModBlockItemsId.R_QUARTZ_PILLAR,
            RotatedPillarBlock::new,
            BlockBehaviour.Properties.of()
                    .sound(SoundType.STONE).requiresCorrectToolForDrops()
                    .strength(.8F, 1.5F)
    );

    public static final Block CHISELED_ROSE_QUARTZ_BLOCK = register(
            ModBlockItemsId.CHISELED_ROSE_QUARTZ_BLOCK,
            Block::new,
            BlockBehaviour.Properties.of()
                    .sound(SoundType.STONE).requiresCorrectToolForDrops()
                    .strength(.8F, 1.5F)
    );

    public static final Block OPAL_BLOCK = register(
            ModBlockItemsId.OPAL_BLOCK,
            Block::new,
            BlockBehaviour.Properties.of()
                    .sound(SoundType.AMETHYST).requiresCorrectToolForDrops()
                    .strength(1.2F, 1.5F)
                    .lightLevel(state -> 1)
    );

    public static final Block PYRITE_BLOCK = register(
            ModBlockItemsId.PYRITE_BLOCK,
            Block::new,
            BlockBehaviour.Properties.of()
                    .sound(SoundType.METAL).requiresCorrectToolForDrops()
                    .strength(5.2F, 6F)
    );

    public static final Block RAW_LEAD_BLOCK = register(
            ModBlockItemsId.RAW_LEAD_BLOCK,
            Block::new,
            BlockBehaviour.Properties.of()
                    .sound(SoundType.METAL).requiresCorrectToolForDrops()
                    .strength(5.5F, 6F)
    );

    public static final Block LEAD_BLOCK = register(
            ModBlockItemsId.LEAD_BLOCK,
            Block::new,
            BlockBehaviour.Properties.of()
                    .sound(SoundType.METAL).requiresCorrectToolForDrops()
                    .strength(6F, 7F)
    );

    // ==================== cosas de azufre ====================

    public static final Block SULFUR_CAMPFIRE = register(
            ModBlockItemsId.SULFUR_CAMPFIRE,
            SulfurCampfireBlock::new,
            BlockBehaviour.Properties.of()
                    .mapColor(MapColor.COLOR_YELLOW)
                    .strength(2.0F)
                    .lightLevel(state -> 15)
                    .noOcclusion()
                    .sound(SoundType.WOOD)
    );


    public static final Block SULFUR_TORCH = register(
            ModBlockItemsId.SULFUR_TORCH.block(),
            properties -> new TorchBlock(ModParticles.SULFUR_FLAME, properties),
            BlockBehaviour.Properties.of()
                    .noCollision()
                    .instabreak()
                    .lightLevel(state -> 14)
                    .noOcclusion()
                    .sound(SoundType.WOOD)
                    .pushReaction(PushReaction.DESTROY)
    );
    public static final Block SULFUR_WALL_TORCH = register(
            ResourceKey.create(Registries.BLOCK, Identifier.fromNamespaceAndPath
                    (RegnumLapideum.MOD_ID, "sulfur_wall_torch"))
            ,properties -> new WallTorchBlock(ModParticles.SULFUR_FLAME, properties
            ),
            BlockBehaviour.Properties.of()
                    .noCollision()
                    .instabreak()
                    .lightLevel(state -> 14)
                    .noOcclusion()
                    .pushReaction(PushReaction.DESTROY)
    );
    public static final Item SULFUR_TORCH_ITEM = Registry.register(
            BuiltInRegistries.ITEM,
            ModBlockItemsId.SULFUR_TORCH.item(),
            new StandingAndWallBlockItem(
                    SULFUR_TORCH,
                    SULFUR_WALL_TORCH,
                    Direction.DOWN,
                    new Item.Properties()
                            .useBlockDescriptionPrefix()
                            .setId(ModBlockItemsId.SULFUR_TORCH.item())
            )
    );



    public static final Block SULFUR_LANTERN = register(
            ModBlockItemsId.SULFUR_LANTERN,
            SulfurLanternBlock::new,
            BlockBehaviour.Properties.of()
                    .mapColor(MapColor.COLOR_YELLOW)
                    .strength(3.5F)
                    .lightLevel(state -> 15)
                    .noOcclusion()
                    .sound(SoundType.LANTERN)
                    .pushReaction(PushReaction.DESTROY)
    );



    public static void initialize() {
    }
}
