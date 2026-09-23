package com.regnum_lapideum.potion;

import com.regnum_lapideum.RegnumLapideum;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.Identifier;
import net.minecraft.resources.ResourceKey;
import net.minecraft.world.item.alchemy.Potion;

public class ModPotionIds {
    public static final ResourceKey<Potion> DIMINISH_POTION = create("diminish");

    private static ResourceKey<Potion> create(String name) {
        Identifier id = RegnumLapideum.id(name);
        return ResourceKey.create(Registries.POTION, id);
    }
}