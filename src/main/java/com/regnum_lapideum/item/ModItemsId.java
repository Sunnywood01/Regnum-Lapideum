package com.regnum_lapideum.item;

import com.regnum_lapideum.RegnumLapideum;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.Identifier;
import net.minecraft.resources.ResourceKey;
import net.minecraft.world.item.Item;

public class ModItemsId {
    public static ResourceKey<Item> create(String name) {
        return ResourceKey.create(Registries.ITEM, Identifier.fromNamespaceAndPath(RegnumLapideum.MOD_ID, name));
    }
    // aqui registras los items, intenta ordenarlos w pq si no se t pierden cuando sean muchos
    public static final ResourceKey<Item> CHRYSOCOLLA = create("chrysocolla"); //ya tiene model no hacerlo en datagen


    public static final ResourceKey<Item> PYRITE_CRYSTAL = create("pyrite_crystal");

    public static final ResourceKey<Item> SULPHUR_CRYSTAL = create("sulfur_crystal");
    public static final ResourceKey<Item> SULPHUR_POWDER = create("sulfur_powder");

    public static final ResourceKey<Item> ROSE_SHARD = create("rose_quartz_shard");
    public static final ResourceKey<Item> ROSE_QUARTZ = create("rose_quartz_crystal");

    public static final ResourceKey<Item> CITRINE_SHARD = create("citrine_shard");

    public static final ResourceKey<Item> CINNABAR_POWDER = create("cinnabar_powder");

    public static final ResourceKey<Item> HALITE = create("halite");

    public static final ResourceKey<Item> PYRITE_GUN = create("pyrite_gun");

    public static final ResourceKey<Item> IRON_BALL = create("iron_ball");

    public static final ResourceKey<Item> ROCK_HAMMER = create("rock_hammer");

    public static final ResourceKey<Item> SILI_CATO_SPAWN_EGG = create("sili_cato_spawn_egg");

    public static final ResourceKey<Item> MINERAL_ADDON_TEMPLATE = create("mineral_addition_template");

    public static final ResourceKey<Item> ALUMINUM_INGOT = create("aluminum_ingot");
//    public static final ResourceKey<Item> TUNGSTEN = create("tungsten");

    public static final ResourceKey<Item> BORE_ROD = create("bore_rod");

    public static final ResourceKey<Item> OPAL = create("opal");

    public static final ResourceKey<Item> RAW_LEAD = create("raw_lead");

    public static final ResourceKey<Item> LEAD_INGOT = create("lead_ingot");

    public static final ResourceKey<Item> LEAD_NUGGET = create("lead_nugget");

    public static final ResourceKey<Item> MINERAL_SHARD = create("mineral_shard");

    public static final ResourceKey<Item> BORE_SPAWN_EGG = create("bore_spawn_egg");

}