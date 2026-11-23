package com.regnum_lapideum.worldgen;

import com.regnum_lapideum.RegnumLapideum;
import com.regnum_lapideum.world.ModBiomes;
import net.minecraft.core.Direction;
import net.minecraft.core.HolderGetter;
import net.minecraft.core.registries.Registries;
import net.minecraft.data.worldgen.BootstrapContext;
import net.minecraft.resources.Identifier;
import net.minecraft.resources.ResourceKey;
import net.minecraft.util.valueproviders.ConstantInt;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.levelgen.VerticalAnchor;
import net.minecraft.world.level.levelgen.blockpredicates.BlockPredicate;
import net.minecraft.world.level.levelgen.feature.ConfiguredFeature;
import net.minecraft.world.level.levelgen.heightproviders.BiasedToBottomHeight;
import net.minecraft.world.level.levelgen.heightproviders.TrapezoidHeight;
import net.minecraft.world.level.levelgen.heightproviders.UniformHeight;
import net.minecraft.world.level.levelgen.placement.*;

import java.util.List;

public class RegnumLapideumWorldPlacedFeatures {
    public static void configure(BootstrapContext<PlacedFeature> context) {
        HolderGetter<ConfiguredFeature<?, ?>> configuredFeatures = context.lookup(Registries.CONFIGURED_FEATURE);

        List<PlacementModifier> pyriteOreVeinModifiers = List.of(
                CountPlacement.of(12),
                BiomeFilter.biome(),
                InSquarePlacement.spread(),
                HeightRangePlacement.of(UniformHeight.of(
                        VerticalAnchor.absolute(30), // RECUERDA QUE ESTE PRIMERO ES EL NIVEL MÁS BAJO
                        VerticalAnchor.absolute(140)) // ESTE ES EL NIVEL MÁS ALT0
                )
        );context.register(
                PYRITE_ORE_VEIN_PLACED_KEY,
                new PlacedFeature(
                        configuredFeatures.getOrThrow(RegnumLapideumWorldConfiguredFeatures.PYRITE_ORE_VEIN_CONFIGURED_KEY),
                        pyriteOreVeinModifiers
                )
        );
        List<PlacementModifier> sulfurPyriteOreModifiers = List.of(
                CountPlacement.of(12),
                BiomeFilter.biome(),
                InSquarePlacement.spread(),
                HeightRangePlacement.of(UniformHeight.of(
                        VerticalAnchor.absolute(-50), // RECUERDA QUE ESTE PRIMERO ES EL NIVEL MÁS BAJO
                        VerticalAnchor.absolute(140)) // ESTE ES EL NIVEL MÁS ALT0
                )
        );context.register(
                SULFUR_PYRITE_ORE_PLACED,
                new PlacedFeature(
                        configuredFeatures.getOrThrow(RegnumLapideumWorldConfiguredFeatures.SULFUR_PYRITE_VEIN_CONFIGURED),
                        sulfurPyriteOreModifiers
                )
        );

        List<PlacementModifier> bauxiteVeinModifiers = List.of( // BAUXITAAAAAAAAA
                CountPlacement.of(6),
                BiomeFilter.biome(),
                InSquarePlacement.spread(),
                HeightRangePlacement.of(UniformHeight.of(
                        VerticalAnchor.absolute(50),
                        VerticalAnchor.absolute(150))
                )
        );context.register(BAUXITE_VEIN_PLACED_KEY,
                new PlacedFeature(
                        configuredFeatures.getOrThrow(RegnumLapideumWorldConfiguredFeatures.BAUXITE_VEIN_CONFIGURED_KEY),
                        bauxiteVeinModifiers
                )
        );

        List<PlacementModifier> rockSaltModifiers = List.of(
                CountPlacement.of(5),
                BiomeFilter.biome(),
                InSquarePlacement.spread(),
                HeightRangePlacement.of(UniformHeight.of(
                        VerticalAnchor.absolute(0),
                        VerticalAnchor.absolute(50))
                )
        );context.register(ROCK_SALT_PLACED,
                new PlacedFeature(
                        configuredFeatures.getOrThrow(RegnumLapideumWorldConfiguredFeatures.ROCK_SALT_CONFIGURED),
                        rockSaltModifiers
                )
        );

        List<PlacementModifier> galenaModifiers = List.of(
                CountPlacement.of(3),
                BiomeFilter.biome(),
                InSquarePlacement.spread(),
                HeightRangePlacement.of(UniformHeight.of(
                        VerticalAnchor.absolute(0),
                        VerticalAnchor.absolute(40))
                )
        );context.register(GALENA_PLACED,
                new PlacedFeature(
                        configuredFeatures.getOrThrow(RegnumLapideumWorldConfiguredFeatures.GALENA_CONFIGURED),
                        galenaModifiers
                )
        );
        List<PlacementModifier> galenaDeepslateModifiers = List.of(
                CountPlacement.of(5),
                BiomeFilter.biome(),
                InSquarePlacement.spread(),
                HeightRangePlacement.of(UniformHeight.of(
                        VerticalAnchor.absolute(-60),
                        VerticalAnchor.absolute(4))
                )
        );context.register(DEEPSLATE_GALENA,
                new PlacedFeature(
                        configuredFeatures.getOrThrow(RegnumLapideumWorldConfiguredFeatures.DEEPSLATE_GALENA_CONFIGURED),
                        galenaDeepslateModifiers
                )
        );


        List<PlacementModifier> stibniteModifiers = List.of(
                CountPlacement.of(20),
                InSquarePlacement.spread(),
                HeightRangePlacement.of(UniformHeight.of(
                        VerticalAnchor.absolute(-16),
                        VerticalAnchor.absolute(60))
                ),
                // esto busca hacia abajo atravesando solo aire hasta encontrar granito o cinabrio
                EnvironmentScanPlacement.scanningFor(
                        Direction.DOWN,
                        BlockPredicate.matchesBlocks(Blocks.GRANITE, Blocks.CINNABAR),
                        BlockPredicate.ONLY_IN_AIR_PREDICATE,
                        12
                ),
                RandomOffsetPlacement.vertical(ConstantInt.of(1)), // sube un bloque para donde el aire
                BlockPredicateFilter.forPredicate(BlockPredicate.ONLY_IN_AIR_PREDICATE),
                BiomeFilter.biome()
        );context.register(STIBNITE_PLACED,
                new PlacedFeature(
                        configuredFeatures.getOrThrow(RegnumLapideumWorldConfiguredFeatures.STIBNITE_CONFIGURED),
                        stibniteModifiers
                )
        );


        List<PlacementModifier> opalGeodeModifiers = List.of(
                CountPlacement.of(3), // más grande = más intentos
                InSquarePlacement.spread(),
                HeightRangePlacement.of(UniformHeight.of(VerticalAnchor.absolute(-56), VerticalAnchor.absolute(8))),
                BiomeFilter.biome());
        context.register(OPAL_GEODE, new PlacedFeature(
                configuredFeatures.getOrThrow(RegnumLapideumWorldConfiguredFeatures.OPAL_GEODE_CONFIGURED_KEY),
                opalGeodeModifiers));

        List<PlacementModifier> growinCrystalsModifiers = List.of(
            CountPlacement.of(200), // Más grande numero = más intentos de generarlo
                InSquarePlacement.spread(),
                HeightRangePlacement.of(UniformHeight.of(VerticalAnchor.absolute(-56),VerticalAnchor.absolute(8))
                        ),BiomeFilter.biome()
        ); context.register(GROWIN_CRYSTALS_PLACED_KEY, new PlacedFeature(configuredFeatures.getOrThrow(RegnumLapideumWorldConfiguredFeatures.GROWIN_CRYSTALS_CONFIGURED_KEY),growinCrystalsModifiers)
        );
        List<PlacementModifier> silicateSpikesModifiers = List.of(
                CountPlacement.of(67), // Más grande numero = más intentos de generarlo
                InSquarePlacement.spread(),
                HeightRangePlacement.of(UniformHeight.of(VerticalAnchor.absolute(-56),VerticalAnchor.absolute(8))
                ),BiomeFilter.biome());
        context.register(SILICATE_SPIKES_PLACED_KEY, new PlacedFeature(configuredFeatures.getOrThrow
                (RegnumLapideumWorldConfiguredFeatures.SILICATE_SPIKE_CONFIGURED_KEY),silicateSpikesModifiers)
        );

        List<PlacementModifier> exposedCrystalsModifiers = List.of(
                CountPlacement.of(40), // mas grande = mas intentos de generarlo
                InSquarePlacement.spread(),
                HeightRangePlacement.of(UniformHeight.of(VerticalAnchor.absolute(-56), VerticalAnchor.absolute(8))),
                BiomeFilter.biome());
        context.register(EXPOSED_CRYSTALS_PLACED_KEY, new PlacedFeature(
                configuredFeatures.getOrThrow(RegnumLapideumWorldConfiguredFeatures.EXPOSED_CRYSTALS_CONFIGURED_KEY),
                exposedCrystalsModifiers));

        List<PlacementModifier> citrineFormationModifiers = List.of
                (CountPlacement.of(8) // placement x chunks
                , InSquarePlacement.spread(),
                HeightRangePlacement.of(UniformHeight.of(
                                VerticalAnchor.absolute(-56),
                                VerticalAnchor.absolute(8)
                        )), BiomeFilter.biome()); context.register( CITRINE_FORMATION_PLACED_KEY,
                new PlacedFeature(configuredFeatures.getOrThrow(RegnumLapideumWorldConfiguredFeatures.
                        CITRINE_FORMATION_CONFIGURED_KEY), citrineFormationModifiers)
        );

        List<PlacementModifier> roseQuartzFormationModifiers = List.of(
                CountPlacement.of(8) // placements chunks
                , InSquarePlacement.spread(),
                HeightRangePlacement.of(UniformHeight.of(
                                VerticalAnchor.absolute(-56),
                                VerticalAnchor.absolute(8))), BiomeFilter.biome()); context.register
                (ROSE_QUARTZ_FORMATION_PLACED_KEY, new PlacedFeature(configuredFeatures.getOrThrow(RegnumLapideumWorldConfiguredFeatures
                        .ROSE_QUARTZ_FORMATION_CONFIGURED_KEY), roseQuartzFormationModifiers)
        );

        List<PlacementModifier> amethystFormationModifiers = List.of(
                CountPlacement.of(8) // placements chunks
                , InSquarePlacement.spread(),
                HeightRangePlacement.of(UniformHeight.of(
                        VerticalAnchor.absolute(-56),
                        VerticalAnchor.absolute(8))), BiomeFilter.biome()); context.register
                (AMETHYST_FORMATION_PLACED_KEY, new PlacedFeature(configuredFeatures.getOrThrow(RegnumLapideumWorldConfiguredFeatures
                        .AMETHYST_FORMATION_CONFIGURED_KEY), amethystFormationModifiers));

        List<PlacementModifier> buddingCitrineFormationModifiers = List.of
                (CountPlacement.of(10) // placement x chunks
                        , InSquarePlacement.spread(),
                        HeightRangePlacement.of(UniformHeight.of(
                                VerticalAnchor.absolute(-56),
                                VerticalAnchor.absolute(8)
                        )), BiomeFilter.biome()); context.register( BUDDING_CITRINE_PLACED_KEY,
                new PlacedFeature(configuredFeatures.getOrThrow(RegnumLapideumWorldConfiguredFeatures.
                        BUDDING_CITRINE_CONFIGURED_KEY),buddingCitrineFormationModifiers)
        );
        List<PlacementModifier> buddingAmethystFormationModifiers = List.of
                (CountPlacement.of(10) // placement x chunks
                        , InSquarePlacement.spread(),
                        HeightRangePlacement.of(UniformHeight.of(
                                VerticalAnchor.absolute(-56),
                                VerticalAnchor.absolute(8)
                        )), BiomeFilter.biome()); context.register( BUDDING_AMETHYST_PLACED_KEY,
                new PlacedFeature(configuredFeatures.getOrThrow(RegnumLapideumWorldConfiguredFeatures.
                        BUDDING_AMETHYST_CONFIGURED_KEY),buddingAmethystFormationModifiers)
        );
        List<PlacementModifier> buddingRoseFormationModifiers = List.of
                (CountPlacement.of(10) // placement x chunks
                        , InSquarePlacement.spread(),
                        HeightRangePlacement.of(UniformHeight.of(
                                VerticalAnchor.absolute(-56),
                                VerticalAnchor.absolute(8)
                        )), BiomeFilter.biome()); context.register( BUDDING_ROSE_PLACED_KEY,
                new PlacedFeature(configuredFeatures.getOrThrow(RegnumLapideumWorldConfiguredFeatures.
                        BUDDING_ROSE_CONFIGURED_KEY),buddingRoseFormationModifiers)
        );
        List<PlacementModifier> halfGeodeModifiers = List.of(
                CountPlacement.of(1), // mas grande = mas intentos
                InSquarePlacement.spread(),
                HeightRangePlacement.of(UniformHeight.of(VerticalAnchor.absolute(-56), VerticalAnchor.absolute(8))),
                BiomeFilter.biome());
        context.register(HALF_GEODE_PLACED_KEY, new PlacedFeature(
                configuredFeatures.getOrThrow(RegnumLapideumWorldConfiguredFeatures.HALF_GEODE_CONFIGURED_KEY),
                halfGeodeModifiers)
        );
        List<PlacementModifier> halfCitrineGeodeModifiers = List.of(
                CountPlacement.of(1), // mas grande = mas intentos
                InSquarePlacement.spread(),
                HeightRangePlacement.of(UniformHeight.of(VerticalAnchor.absolute(-56), VerticalAnchor.absolute(8))),
                BiomeFilter.biome());
        context.register(HALF_CITRINE_GEODE_PLACED_KEY, new PlacedFeature(
                configuredFeatures.getOrThrow(RegnumLapideumWorldConfiguredFeatures.HALF_CITRINE_GEODE_CONFIGURED_KEY),
                halfCitrineGeodeModifiers)
        )
        ;List<PlacementModifier> halfRoseGeodeModifiers = List.of(
                CountPlacement.of(1), // mas grande = mas intentos
                InSquarePlacement.spread(),
                HeightRangePlacement.of(UniformHeight.of(VerticalAnchor.absolute(-56), VerticalAnchor.absolute(8))),
                BiomeFilter.biome());
        context.register(HALF_ROSE_GEODE_PLACED_KEY, new PlacedFeature(
                configuredFeatures.getOrThrow(RegnumLapideumWorldConfiguredFeatures.HALF_ROSE_GEODE_CONFIGURED_KEY),
                halfRoseGeodeModifiers)
        );
        List<PlacementModifier> horizontalSpikesModifiers = List.of(
                CountPlacement.of(50), // más grande yada yada  más intentos
                InSquarePlacement.spread(),
                HeightRangePlacement.of(UniformHeight.of(VerticalAnchor.absolute(-56), VerticalAnchor.absolute(8))),
                BiomeFilter.biome());
        context.register(HORIZONTAL_SPIKES_PLACED_KEY, new PlacedFeature(
                configuredFeatures.getOrThrow(RegnumLapideumWorldConfiguredFeatures.HORIZONTAL_SPIKES_CONFIGURED_KEY),
                horizontalSpikesModifiers));

        // BiasedToBottomHeight.of
        // (VerticalAnchor.BOTTOM, VerticalAnchor.absolute(0), 3))
        //
        // The function of each modifier listed is as follows:
        //
        // CountPlacement: Roughly the amount of instances of this feature (in this case veins) per chunk
        //
        // BiomeFilter: Allows us to control what biomes/dimensions it spawns (we'll do more with this later)
        //
        // InSquarePlacement: Spreads the features more pseudo-randomly
        //
        // HeightRangePlacement: Specifies the range of y coordinates where a feature can spawn;
        //  v                          Trees n' surface structures should include the modifier
        //  v                          PlacedFeatures.WORLD_SURFACE_WG_HEIGHTMAP
        //  v                         instead to make sure the tree spawns on the surface.
        // it supports three main types of distributions:
        //
        // + Uniform: All Y values within the range are equally likely to contain the feature.
        //
        // If you're unsure, just use this one.
        //
        // + Trapezoid: Y values closer to the median Y value have a higher probability of containing the feature.
        //
        // + Biased-Bottom: Uses a logarithmic scale where lower Y values are more likely to get the feature.
        //
        // It receives a starting Y coordinate, below which the feature never spawns.
        // The second argument is the maximum height where the feature can spawn.
        // The third argument defines a range in blocks over which the maximum probability is extended.
    }

    public static final ResourceKey<PlacedFeature> PYRITE_ORE_VEIN_PLACED_KEY =
            ResourceKey.create(
                    Registries.PLACED_FEATURE,
                    Identifier.fromNamespaceAndPath(RegnumLapideum.MOD_ID, "pyrite_ore_vein")
            ); // el tag de la feature
    public static final ResourceKey<PlacedFeature> SULFUR_PYRITE_ORE_PLACED =
            ResourceKey.create(
                    Registries.PLACED_FEATURE,
                    Identifier.fromNamespaceAndPath(RegnumLapideum.MOD_ID, "sulfur_pyrite_vein")
            );
    public static final ResourceKey<PlacedFeature> BAUXITE_VEIN_PLACED_KEY =
            ResourceKey.create(
                    Registries.PLACED_FEATURE,
                    Identifier.fromNamespaceAndPath(RegnumLapideum.MOD_ID, "bauxite_ore_vein")
            );
    public static final ResourceKey<PlacedFeature> ROCK_SALT_PLACED = ResourceKey.create(
            Registries.PLACED_FEATURE, Identifier.fromNamespaceAndPath(RegnumLapideum.MOD_ID, "rock_salt_ore")
    );
    public static final ResourceKey<PlacedFeature> STIBNITE_PLACED = ResourceKey.create(
            Registries.PLACED_FEATURE, Identifier.fromNamespaceAndPath(RegnumLapideum.MOD_ID, "stibnite_ore")
    );

    public static final ResourceKey<PlacedFeature> GALENA_PLACED = ResourceKey.create(
            Registries.PLACED_FEATURE, Identifier.fromNamespaceAndPath(RegnumLapideum.MOD_ID, "galena_ore_vein")
    );
    public static final ResourceKey<PlacedFeature> DEEPSLATE_GALENA = ResourceKey.create(
            Registries.PLACED_FEATURE, Identifier.fromNamespaceAndPath(RegnumLapideum.MOD_ID, "deepslate_galena_ore_vein")
    );

    // =============================== ores arriba ===============================


    public static final ResourceKey<PlacedFeature> OPAL_GEODE = ResourceKey.create(
            Registries.PLACED_FEATURE,
            Identifier.fromNamespaceAndPath(RegnumLapideum.MOD_ID, "opal_geode"));

    public static final ResourceKey<PlacedFeature> GROWIN_CRYSTALS_PLACED_KEY = ResourceKey.create(
            Registries.PLACED_FEATURE, Identifier.fromNamespaceAndPath(RegnumLapideum.MOD_ID
                    , "growin_crystals"));
    public static final ResourceKey<PlacedFeature> SILICATE_SPIKES_PLACED_KEY = ResourceKey.create(
            Registries.PLACED_FEATURE, Identifier.fromNamespaceAndPath(RegnumLapideum.MOD_ID
                    , "silicate_spikes"));
    public static final ResourceKey<PlacedFeature> EXPOSED_CRYSTALS_PLACED_KEY = ResourceKey.create(
            Registries.PLACED_FEATURE, Identifier.fromNamespaceAndPath(RegnumLapideum.MOD_ID
                    , "exposed_crystals"));
    public static final ResourceKey<PlacedFeature> BUDDING_CITRINE_PLACED_KEY = ResourceKey.create(Registries.PLACED_FEATURE,
            Identifier.fromNamespaceAndPath(RegnumLapideum.MOD_ID, "budding_citrine_formation")
    );public static final ResourceKey<PlacedFeature> BUDDING_AMETHYST_PLACED_KEY = ResourceKey.create(Registries.PLACED_FEATURE,
            Identifier.fromNamespaceAndPath(RegnumLapideum.MOD_ID, "budding_amethyst_formation")
    );
    public static final ResourceKey<PlacedFeature> BUDDING_ROSE_PLACED_KEY = ResourceKey.create(Registries.PLACED_FEATURE,
            Identifier.fromNamespaceAndPath(RegnumLapideum.MOD_ID, "budding_rose_formation")
    );
    public static final ResourceKey<PlacedFeature> HALF_GEODE_PLACED_KEY = ResourceKey.create(
            Registries.PLACED_FEATURE,
            Identifier.fromNamespaceAndPath(RegnumLapideum.MOD_ID, "half_geode"));

    public static final ResourceKey<PlacedFeature> HALF_CITRINE_GEODE_PLACED_KEY = ResourceKey.create(
            Registries.PLACED_FEATURE,
            Identifier.fromNamespaceAndPath(RegnumLapideum.MOD_ID, "half_citrine_geode"));

    public static final ResourceKey<PlacedFeature> HALF_ROSE_GEODE_PLACED_KEY = ResourceKey.create(
            Registries.PLACED_FEATURE,
            Identifier.fromNamespaceAndPath(RegnumLapideum.MOD_ID, "half_rose_geode"));
    public static final ResourceKey<PlacedFeature> HORIZONTAL_SPIKES_PLACED_KEY = ResourceKey.create(
            Registries.PLACED_FEATURE,
            Identifier.fromNamespaceAndPath(RegnumLapideum.MOD_ID, "silicate_spikes_horizontal"));



    public static final ResourceKey<PlacedFeature> CITRINE_FORMATION_PLACED_KEY = ResourceKey.create(Registries.PLACED_FEATURE,
                    Identifier.fromNamespaceAndPath(RegnumLapideum.MOD_ID, "citrine_formation")
            );

    public static final ResourceKey<PlacedFeature> ROSE_QUARTZ_FORMATION_PLACED_KEY = ResourceKey.create(Registries.PLACED_FEATURE,
                    Identifier.fromNamespaceAndPath(RegnumLapideum.MOD_ID, "rose_quartz_formation")
            );
    public static final ResourceKey<PlacedFeature> AMETHYST_FORMATION_PLACED_KEY = ResourceKey.create(Registries.PLACED_FEATURE,
            Identifier.fromNamespaceAndPath(RegnumLapideum.MOD_ID, "amethyst_formation")
    );

}
