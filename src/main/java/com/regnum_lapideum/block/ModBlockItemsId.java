package com.regnum_lapideum.block;

import com.regnum_lapideum.RegnumLapideum;
import net.minecraft.references.BlockItemId;
import net.minecraft.resources.Identifier;

public class ModBlockItemsId {

    private static BlockItemId create(String name) {
        Identifier id = Identifier.fromNamespaceAndPath(
                RegnumLapideum.MOD_ID,
                name
        );

        return BlockItemId.create(id, id);
    }
    // FUEGO, NUEVO
    public static final BlockItemId SULFUR_FIRE =
            create("sulfur_fire");

    // ROJO = ya regsitrado (huh)
     // mismo q items ids, registras aqui los bloques, SIEMPRE RECUERDA AÑADIRLOS A LA TAB DE CREATIVO
    public static final BlockItemId CHRYSOCOLLAORE =
            create("chrysocolla_ore");

    // OH
    public static final BlockItemId BAUXITE =
        create("bauxite");

    //azufre
    public static final BlockItemId PYRITE_ORE =
            create("pyrite_ore");

    public static final BlockItemId SULFUR_PYRITE_ORE =
            create("sulfur_pyrite_ore");

    public static final BlockItemId GALENA_ORE =
            create("galena_ore");
    public static final BlockItemId DEEPSLATE_GALENA =
            create("deepslate_galena_ore");

    public static final BlockItemId STIBNITE =
            create("stibnite");

    //sales
    public static final BlockItemId ROCK_SALT =
            create("halite_ore");
    public static final BlockItemId SALT_BLOCK =
            create("halite_block");

    // metales q aun no sé donde clasificar
//    public static final BlockItemId  WOLFRAMITE = create("wolframite");

    // silicatos
    public static final BlockItemId CITRINE =
            create("citrine");
    public static final BlockItemId CITRINE_CLUSTER =
            create("citrine_cluster");
    public static final BlockItemId BUDDING_CITRINE =
            create("budding_citrine");


    public static final BlockItemId ROSE_QUARTZ_CLUSTER =
            create("rose_quartz_cluster");
    public static final BlockItemId ROSE_QUARTZ =
            create("rose_quartz");
    public static final BlockItemId BUDDING_ROSE =
            create("budding_rose_quartz");


    public static final BlockItemId MINI_GEODE =
            create("mini_geode");
    public static final BlockItemId MINI_GEODE_C =
            create("mini_geode_citrine");
    public static final BlockItemId MINI_GEODE_R =
            create("mini_geode_rose");

    // construccion de silicatos:

    public static final  BlockItemId AMETHYST_PILLAR =
            create("amethyst_pillar");
    public static final  BlockItemId CITRINE_PILLAR =
            create("citrine_pillar");
    public static final  BlockItemId ROSE_QUARTZ_PILLAR =
            create("rose_pillar");

    public static final  BlockItemId AMETHYST_BRICKS =
            create("amethyst_bricks");
    public static final  BlockItemId AMETHYST_BRICKS_SLAB =
            create("amethyst_bricks_slab");
    public static final  BlockItemId AMETHYST_BRICKS_STAIRS =
            create("amethyst_bricks_stairs");

    public static final  BlockItemId CITRINE_BRICKS =
            create("citrine_bricks");
    public static final BlockItemId CITRINE_BRICKS_STAIRS =
            create("citrine_bricks_stairs");
    public static final BlockItemId CITRINE_BRICKS_SLAB =
            create("citrine_bricks_slab");

    public static final  BlockItemId ROSE_QUARTZ_BRICKS =
            create("rose_bricks");
    public static final BlockItemId ROSE_QUARTZ_BRICKS_STAIRS =
            create("rose_bricks_stairs");
    public static final BlockItemId ROSE_QUARTZ_BRICKS_SLAB =
            create("rose_bricks_slab");

    public static final  BlockItemId CHISELED_AMETHYST_BRICKS =
            create("chiseled_amethyst_bricks");
    public static final  BlockItemId CHISELED_CITRINE_BRICKS =
            create("chiseled_citrine_bricks");
    public static final  BlockItemId CHISELED_ROSE_BRICKS =
            create("chiseled_rose_bricks");

    // mas quartz

    public static final BlockItemId ROSE_QUARTZ_BLOCK =
            create("rose_quartz_block");
    public static final BlockItemId ROSE_QUARTZ_BLOCK_STAIRS =
            create("rose_quartz_bricks_stairs");
    public static final BlockItemId ROSE_QUARTZ_BLOCK_SLAB =
            create("rose_quartz_bricks_slab");

    public static final BlockItemId SMOOTH_ROSE_QUARTZ_BLOCK =
            create("smooth_rose_quartz_block");
    public static final BlockItemId SMOOTH_ROSE_QUARTZ_BLOCK_STAIRS =
            create("smooth_rose_quartz_bricks_stairs");
    public static final BlockItemId SMOOTH_ROSE_QUARTZ_BLOCK_SLAB =
            create("smooth_rose_quartz_bricks_slab");

    public static final BlockItemId R_QUARTZ_PILLAR =
            create("rose_quartz_pillar");
    public static final BlockItemId R_QUARTZ_BRICKS =
            create("rose_quartz_bricks");
    public static final BlockItemId CHISELED_ROSE_QUARTZ_BLOCK =
            create("chiseled_rose_quartz_block");

    // Buds y variaciones
    public static final BlockItemId SMALL_CITRINE_BUD =
            create("small_citrine_bud");
    public static final BlockItemId MEDIUM_CITRINE_BUD =
            create("medium_citrine_bud");
    public static final BlockItemId LARGE_CITRINE_BUD =
            create("large_citrine_bud");
    public static final BlockItemId SMALL_ROSE_BUD =
            create("small_rose_bud");
    public static final BlockItemId MEDIUM_ROSE_BUD =
            create("medium_rose_bud");
    public static final BlockItemId LARGE_ROSE_BUD =
            create("large_rose_bud");

    // ahora solo nuevos/futuros

    public static final BlockItemId OPAL_BLOCK =
            create("opal_block");

    public static final BlockItemId PYRITE_BLOCK =
            create("pyrite_block");

    public static final BlockItemId RAW_LEAD_BLOCK =
            create("raw_lead_block");

    public static final BlockItemId LEAD_BLOCK =
            create("lead_block");


    public static final BlockItemId SULFUR_CAMPFIRE =
            create("sulfur_campfire");

    public static final BlockItemId SULFUR_TORCH =
            create("sulfur_torch");

    public static final BlockItemId SULFUR_LANTERN =
            create("sulfur_lantern");
}