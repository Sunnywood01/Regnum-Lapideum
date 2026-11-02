package com.regnum_lapideum.tag;

import net.minecraft.core.registries.Registries;
import net.minecraft.resources.Identifier;
import net.minecraft.tags.TagKey;
import net.minecraft.world.item.Item;

public class ModItemTags {
    private static TagKey<Item> create(String name) {return TagKey.create(Registries.ITEM, Identifier.fromNamespaceAndPath("regnum_lapideum", name));}

    public static final TagKey<Item> MINERALS = create("minerals");
    public static final TagKey<Item> MINERAL_EQUIPMENT = create("mineral_equipment");
}
