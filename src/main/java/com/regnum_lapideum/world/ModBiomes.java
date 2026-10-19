package com.regnum_lapideum.world;

import net.minecraft.core.registries.Registries;
import net.minecraft.resources.ResourceKey;
import net.minecraft.resources.Identifier;
import net.minecraft.world.level.biome.Biome;

public class ModBiomes { public static final ResourceKey<Biome> SILICATE_SUBTERRANEAN =
            ResourceKey.create(Registries.BIOME, Identifier.fromNamespaceAndPath
                    ("regnum_lapideum", "silicate_subterranean"));}