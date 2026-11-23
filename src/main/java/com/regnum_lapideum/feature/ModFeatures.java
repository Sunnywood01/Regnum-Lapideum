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

    public static final Feature<NoneFeatureConfiguration> EXPOSED_CRYSTALS = Registry.register(BuiltInRegistries.FEATURE,
            Identifier.fromNamespaceAndPath(RegnumLapideum.MOD_ID, "exposed_crystals"),
            new ExposedCrystalsFeature());

    public static final Feature<NoneFeatureConfiguration> HALF_GEODE = Registry.register(BuiltInRegistries.FEATURE,
            Identifier.fromNamespaceAndPath(RegnumLapideum.MOD_ID, "half_geode"),
            new HalfGeodeFeature());
    public static final Feature<NoneFeatureConfiguration> HALF_CITRINE_GEODE = Registry.register(BuiltInRegistries.FEATURE,
            Identifier.fromNamespaceAndPath(RegnumLapideum.MOD_ID, "half_citrine_geode"),
            new HalfGeodeCitrineFeature());
    public static final Feature<NoneFeatureConfiguration> HALF_ROSE_GEODE = Registry.register(BuiltInRegistries.FEATURE,
            Identifier.fromNamespaceAndPath(RegnumLapideum.MOD_ID, "half_rose_geode"),
            new HalfGeodeRoseFeature());

    public static final Feature<NoneFeatureConfiguration> HORIZONTAL_SPIKES = Registry.register(BuiltInRegistries.FEATURE,
            Identifier.fromNamespaceAndPath(RegnumLapideum.MOD_ID, "horizontal_spike"),
            new HorizontalSpikeFeature());

    public static final Feature<NoneFeatureConfiguration> OPAL_GEODE = Registry.register(BuiltInRegistries.FEATURE,
            Identifier.fromNamespaceAndPath(RegnumLapideum.MOD_ID, "opal_geode"),
            new OpalGeodeFeature());


    public static void initialize() {} // lo de inicializar regustros y etc ennnn RegnumLapideum el initializer
}
