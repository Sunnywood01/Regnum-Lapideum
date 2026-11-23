package com.regnum_lapideum.tag;

import com.regnum_lapideum.RegnumLapideum;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.Identifier;
import net.minecraft.tags.TagKey;
import net.minecraft.world.level.block.Block;

public class ModBlockTags {
    public static final TagKey<Block> gold_ore_replaceable= TagKey.create(Registries.BLOCK,
            Identifier.fromNamespaceAndPath(RegnumLapideum.MOD_ID, "gold_ore_replaceable"));
    public static final TagKey<Block> buddings = TagKey.create(Registries.BLOCK,
            Identifier.fromNamespaceAndPath(RegnumLapideum.MOD_ID, "buddings"));
    public static final TagKey<Block> hammer_breakable = TagKey.create(Registries.BLOCK,
            Identifier.fromNamespaceAndPath(RegnumLapideum.MOD_ID, "hammer_breakable"));

}
