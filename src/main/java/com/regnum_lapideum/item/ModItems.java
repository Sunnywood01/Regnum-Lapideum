package com.regnum_lapideum.item;

import com.regnum_lapideum.RegnumLapideum;
import com.regnum_lapideum.block.ModBlocks;
import com.regnum_lapideum.entity.ModEntityTypes;
import com.regnum_lapideum.tier.ModTiers;
import net.fabricmc.fabric.api.creativetab.v1.CreativeModeTabEvents;
import net.fabricmc.fabric.api.creativetab.v1.FabricCreativeModeTab;
import net.minecraft.core.Registry;
import net.minecraft.core.component.DataComponents;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.Identifier;
import net.minecraft.resources.ResourceKey;
import net.minecraft.world.item.*;
import net.minecraft.world.item.component.ItemLore;
import net.minecraft.world.level.block.Blocks;

import java.util.List;
import java.util.function.Function;

public class ModItems {
    public static Item register(ResourceKey<Item> itemKey, Function<Item.Properties, Item> itemFactory, Item.Properties
            settings) {

        Item item = itemFactory.apply(settings.setId(itemKey));

        Registry.register(BuiltInRegistries.ITEM, itemKey, item);

        return item;
    }


    // ==================== REGISTRO DE ITEMS ============================

    public static final Item CHRYSOCOLLA = register(com.regnum_lapideum.item.ModItemsId.CHRYSOCOLLA,
            Item::new, new Item.Properties());


    public static final Item PYRITE_CRYSTAL = register(ModItemsId.PYRITE_CRYSTAL,
            Item::new, new Item.Properties());


    public static final Item SULPHUR_CRYSTAL = register(ModItemsId.SULPHUR_CRYSTAL,
            Item::new, new Item.Properties().rarity(Rarity.UNCOMMON));
    public static final Item SULPHUR_POWDER = register(ModItemsId.SULPHUR_POWDER,
            Item::new, new Item.Properties());


    public static final Item CITRINE_SHARD = register(ModItemsId.CITRINE_SHARD,
            Item::new, new Item.Properties());

    public static final Item ROSE_SHARD = register(ModItemsId.ROSE_SHARD,
            Item::new, new Item.Properties().rarity(Rarity.UNCOMMON));

    public static final Item ROSE_QUARTZ = register(ModItemsId.ROSE_QUARTZ,
            Item::new, new Item.Properties());


    public static final Item CINNABAR_POWDER = register(ModItemsId.CINNABAR_POWDER,
            Item::new, new Item.Properties());

    public static final Item HALITE = register(ModItemsId.HALITE,
            Item::new, new Item.Properties());

    public static final Item MINERAL_ADDON_TEMPLATE = register(ModItemsId.MINERAL_ADDON_TEMPLATE,
            Item::new, new Item.Properties().rarity(Rarity.UNCOMMON));

    public static final Item ROCK_HAMMER = register(ModItemsId.ROCK_HAMMER,
            props -> new RockHammerItem(ModTiers.ROCK_HAMMER, props),
            new Item.Properties()
    );

    public static final Item PYRITE_GUN = register(ModItemsId.PYRITE_GUN,
            PyriteGunItem::new, new Item.Properties().stacksTo(1)
    );

    public static final Item IRON_BALL = register(ModItemsId.IRON_BALL,
            IronBallsItem::new, new Item.Properties().stacksTo(16)
    );
    public static final Item SILI_CATO_SPAWN_EGG = register(
            ModItemsId.SILI_CATO_SPAWN_EGG, SpawnEggItem::new, new Item.Properties().spawnEgg(ModEntityTypes.SILI_CATO)
    );
    public static final Item ALUMINUM_INGOT = register(ModItemsId.ALUMINUM_INGOT,
            Item::new, new Item.Properties());

//    public static final Item TUNGSTEN = register(ModItemsId.TUNGSTEN,
//            Item::new, new Item.Properties().rarity(Rarity.UNCOMMON));

    public static final Item BORE_ROD = register(ModItemsId.BORE_ROD,
            Item::new, new Item.Properties());

    public static final Item OPAL = register(ModItemsId.OPAL,
            Item::new, new Item.Properties().rarity(Rarity.UNCOMMON));

    public static final Item RAW_LEAD = register(ModItemsId.RAW_LEAD,
            Item::new, new Item.Properties());
    public static final Item LEAD_INGOT = register(ModItemsId.LEAD_INGOT,
            Item::new, new Item.Properties());
    public static final Item LEAD_NUGGET = register(ModItemsId.LEAD_NUGGET,
            Item::new, new Item.Properties());


    public static final Item MINERAL_SHARD = register(ModItemsId.MINERAL_SHARD,
            Item::new, new Item.Properties());



    public static final Item BORE_SPAWN_EGG = register(
            ModItemsId.BORE_SPAWN_EGG, SpawnEggItem::new, new Item.Properties().spawnEgg(ModEntityTypes.BORE)
    );


    // ================= TERMINA REGISTRO DE ITEMS ======================


    public static void initialize() {
        // Get the event for modifying entries in the ingredients group.
        // And register an event handler that adds our suspicious item to the ingredients group.
        // (lo cambié a natural blocks)

        CreativeModeTabEvents.modifyOutputEvent(CreativeModeTabs.SPAWN_EGGS).register(creativeTab -> {
                    creativeTab.accept(ModItems.SILI_CATO_SPAWN_EGG);
                }
        );
        CreativeModeTabEvents.modifyOutputEvent(CreativeModeTabs.SPAWN_EGGS).register(creativeTab -> {
                    creativeTab.accept(ModItems.BORE_SPAWN_EGG);
                }
        );

        CreativeModeTabEvents.modifyOutputEvent(CreativeModeTabs.NATURAL_BLOCKS).
                register((creativeTab) -> creativeTab.accept(ModItems.CHRYSOCOLLA));
    }

    public static final ResourceKey<CreativeModeTab> CUSTOM_CREATIVE_TAB_KEY = ResourceKey.create(
            BuiltInRegistries.CREATIVE_MODE_TAB.key(), Identifier.fromNamespaceAndPath(RegnumLapideum.MOD_ID, "minerals_tab"));
    // nombre de la tab en el inventario de creativo

    // =================== AQUI AÑADES OBJETOS A LA TAB, RECUERDALO =================================
    public static final CreativeModeTab CUSTOM_CREATIVE_TAB = FabricCreativeModeTab.builder()
            .icon(() -> new ItemStack(ModItems.PYRITE_CRYSTAL))
            .title(Component.translatable("mineralsTab.regnum_lapideum")).displayItems((params, output) -> {
                        // RECUERDA ORDENAR LA LISTA


                        // ====== MENAS Y MINERALES ======

                        // Cobre y minerales metálicos
                        output.accept(ModBlocks.CHRYSOCOLLAORE);
                        output.accept(ModItems.CHRYSOCOLLA);

                        output.accept(ModBlocks.BAUXITE);

                        output.accept(ModBlocks.GALENA_ORE);
                        output.accept(ModBlocks.DEEPSLATE_GALENA);
                        output.accept(ModBlocks.STIBNITE);
//                        output.accept(ModBlocks.WOLFRAMITE);

                        output.accept(ModItems.RAW_LEAD);
                        output.accept(ModItems.LEAD_INGOT);

                        // Sulfuros
                        output.accept(ModBlocks.PYRITE_ORE);
                        output.accept(ModBlocks.SULFUR_PYRITE_ORE);

                        // ====== SALES ======

                        output.accept(ModBlocks.ROCK_SALT);
                        output.accept(ModBlocks.SALT_BLOCK);
                        output.accept(ModItems.HALITE);


                        // ====== CRISTALES Y GEODAS ======

                        output.accept(Blocks.AMETHYST_BLOCK);
                        output.accept(Blocks.BUDDING_AMETHYST);
                        output.accept(Blocks.SMALL_AMETHYST_BUD);
                        output.accept(Blocks.MEDIUM_AMETHYST_BUD);
                        output.accept(Blocks.LARGE_AMETHYST_BUD);
                        output.accept(Blocks.AMETHYST_CLUSTER);

                        // Citrino
                        output.accept(ModBlocks.CITRINE);
                        output.accept(ModBlocks.BUDDING_CITRINE);
                        output.accept(ModBlocks.SMALL_CITRINE_BUD);
                        output.accept(ModBlocks.MEDIUM_CITRINE_BUD);
                        output.accept(ModBlocks.LARGE_CITRINE_BUD);
                        output.accept(ModBlocks.CITRINE_CLUSTER);

                        // Cuarzo rosa
                        output.accept(ModBlocks.ROSE_QUARTZ);
                        output.accept(ModBlocks.BUDDING_ROSE);
                        output.accept(ModBlocks.SMALL_ROSE_BUD);
                        output.accept(ModBlocks.MEDIUM_ROSE_BUD);
                        output.accept(ModBlocks.LARGE_ROSE_BUD);
                        output.accept(ModBlocks.ROSE_QUARTZ_CLUSTER);

                        // Geodas
                        output.accept(ModBlocks.MINI_GEODE);
                        output.accept(ModBlocks.MINI_GEODE_C);
                        output.accept(ModBlocks.MINI_GEODE_R);

                        // ====== CRISTALES, FRAGMENTOS Y POLVOS ======

                        output.accept(Items.AMETHYST_SHARD);
                        output.accept(ModItems.CITRINE_SHARD);
                        output.accept(ModItems.ROSE_SHARD);
                        output.accept(ModItems.ROSE_QUARTZ);
                        output.accept(ModItems.OPAL);
                        output.accept(ModBlocks.OPAL_BLOCK);
                        output.accept(ModItems.PYRITE_CRYSTAL);
                        output.accept(ModBlocks.PYRITE_BLOCK);
                        output.accept(ModItems.SULPHUR_CRYSTAL);

                        output.accept(ModItems.SULPHUR_POWDER);
                        output.accept(ModItems.CINNABAR_POWDER);

                        // ====== METALES Y MATERIALES REFINADOS ======

                        output.accept(ModItems.ALUMINUM_INGOT);
//            output.accept(ModItems.TUNGSTEN);

                        // ====== CONSTRUCCIÓN: PILARES ======

                        output.accept(ModBlocks.AMETHYST_PILLAR);
                        output.accept(ModBlocks.CITRINE_PILLAR);
                        output.accept(ModBlocks.ROSE_QUARTZ_PILLAR);

                        // ====== CONSTRUCCIÓN: LADRILLOS =====
                        // Amatista
                        output.accept(ModBlocks.AMETHYST_BRICKS);
                        output.accept(ModBlocks.CHISELED_AMETHYST_BRICKS);
                        output.accept(ModBlocks.AMETHYST_BRICKS_STAIRS);
                        output.accept(ModBlocks.AMETHYST_BRICKS_SLAB);

                        // Citrino
                        output.accept(ModBlocks.CITRINE_BRICKS);
                        output.accept(ModBlocks.CHISELED_CITRINE_BRICKS);
                        output.accept(ModBlocks.CITRINE_BRICKS_STAIRS);
                        output.accept(ModBlocks.CITRINE_BRICKS_SLAB);

                        // Cuarzo rosa
                        output.accept(ModBlocks.ROSE_QUARTZ_BRICKS);
                        output.accept(ModBlocks.CHISELED_ROSE_BRICKS);
                        output.accept(ModBlocks.ROSE_QUARTZ_BRICKS_STAIRS);
                        output.accept(ModBlocks.ROSE_QUARTZ_BRICKS_SLAB);

                        // ====== CONSTRUCCIÓN: CUARZO ROSA ======

                        output.accept(ModBlocks.ROSE_QUARTZ_BLOCK);
                        output.accept(ModBlocks.ROSE_QUARTZ_BLOCK_STAIRS);
                        output.accept(ModBlocks.ROSE_QUARTZ_BLOCK_SLAB);

                        output.accept(ModBlocks.SMOOTH_ROSE_QUARTZ_BLOCK);
                        output.accept(ModBlocks.SMOOTH_ROSE_QUARTZ_BLOCK_STAIRS);
                        output.accept(ModBlocks.SMOOTH_ROSE_QUARTZ_BLOCK_SLAB);

                        output.accept(ModBlocks.R_QUARTZ_PILLAR);
                        output.accept(ModBlocks.R_QUARTZ_BRICKS);
                        output.accept(ModBlocks.CHISELED_ROSE_QUARTZ_BLOCK);

                        // ====== HERRAMIENTAS Y ARMAS ======

                        output.accept(ModItems.ROCK_HAMMER);
                        output.accept(ModItems.PYRITE_GUN);
                        output.accept(ModItems.IRON_BALL);

                        // ====== OBJETOS ESPECIALES ======

                        output.accept(ModItems.BORE_ROD);
                        output.accept(ModItems.MINERAL_SHARD);
                        output.accept(ModItems.MINERAL_ADDON_TEMPLATE);
                        output.accept(ModItems.SILI_CATO_SPAWN_EGG);
                        output.accept(ModItems.BORE_SPAWN_EGG);

                        // ====== cosas de azufre ======

                        output.accept(ModBlocks.SULFUR_CAMPFIRE);
                        output.accept(ModBlocks.SULFUR_TORCH);
                        output.accept(ModBlocks.SULFUR_LANTERN);

                        // output.accept(ModBlocks.);
                    }

            )
            .build(); // contruir wazzaaaaaaa
}