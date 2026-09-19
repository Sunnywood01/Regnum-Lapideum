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

    public static final ResourceKey<Item> CHRYSOCOLLA = create("chrysocolla");


    public static final ResourceKey<Item> PYRITE_CRYSTAL = create("pyrite_crystal");

    public static final ResourceKey<Item> CINNABAR_POWDER = create("cinnabar_powder");

    public static final ResourceKey<Item> ROCK_SALT = create("rock_salt");
}