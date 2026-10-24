package com.regnum_lapideum.feature;

import com.regnum_lapideum.RegnumLapideum;
import net.minecraft.core.Registry;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.resources.Identifier;
import net.minecraft.world.level.levelgen.feature.Feature;
import net.minecraft.world.level.levelgen.feature.configurations.NoneFeatureConfiguration;

public class ModFeatures {
    public static final Feature<NoneFeatureConfiguration> GROWIN_CRYSTALS = Registry.register(BuiltInRegistries.FEATURE,
            Identifier.fromNamespaceAndPath(RegnumLapideum.MOD_ID, "growin_crystals"),
            new GrowingCrystalsFeature()
            );

    public static final Feature<NoneFeatureConfiguration> SILICATE_SPIKES = Registry.register(BuiltInRegistries.FEATURE,
            Identifier.fromNamespaceAndPath(RegnumLapideum.MOD_ID, "silicate_spikes"),
            new SilicateColumnFeature()
    );

    public static void initialize() {} // lo de inicializar regustros y etc ennnn RegnumLapideum el initializer
}
