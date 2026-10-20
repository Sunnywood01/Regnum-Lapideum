package com.regnum_lapideum.worldgen;

import com.regnum_lapideum.RegnumLapideum;
import com.regnum_lapideum.block.ModBlocks;
import com.regnum_lapideum.feature.ModFeatures;
import com.regnum_lapideum.tag.ModBlockTags;
import net.minecraft.core.registries.Registries;
import net.minecraft.data.worldgen.BootstrapContext;
import net.minecraft.resources.Identifier;
import net.minecraft.resources.ResourceKey;
import net.minecraft.tags.BlockTags;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.levelgen.feature.ConfiguredFeature;
import net.minecraft.world.level.levelgen.feature.Feature;
import net.minecraft.world.level.levelgen.feature.OreFeature;
import net.minecraft.world.level.levelgen.feature.configurations.NoneFeatureConfiguration;
import net.minecraft.world.level.levelgen.feature.configurations.OreConfiguration;
import net.minecraft.world.level.levelgen.structure.templatesystem.BlockMatchTest;
import net.minecraft.world.level.levelgen.structure.templatesystem.TagMatchTest;

import java.util.List;

public class RegnumLapideumWorldConfiguredFeatures {

    public static final ResourceKey<ConfiguredFeature<?, ?>> PYRITE_ORE_VEIN_CONFIGURED_KEY =
            ResourceKey.create(
                    Registries.CONFIGURED_FEATURE,
                    Identifier.fromNamespaceAndPath(RegnumLapideum.MOD_ID, "pyrite_ore_vein")
            ); // Testea en 7801357209111031676
    // aqui arriba creas las congiguraciones y las tags que se les asignan

    public static final ResourceKey<ConfiguredFeature<?,?>> GROWIN_CRYSTALS_CONFIGURED_KEY = ResourceKey.create(
            Registries.CONFIGURED_FEATURE, Identifier.fromNamespaceAndPath(RegnumLapideum.MOD_ID, "growin_crystals")
    ); // testea cristales en -8085584393507901471 coords: 1000, 50, -500

    public static final ResourceKey<ConfiguredFeature<?,?>> CITRINE_FORMATION_CONFIGURED_KEY = ResourceKey.create
            (Registries.CONFIGURED_FEATURE,Identifier.fromNamespaceAndPath(RegnumLapideum.
                    MOD_ID,"citrine_formation"));
    public static final ResourceKey<ConfiguredFeature<?,?>> ROSE_QUARTZ_FORMATION_CONFIGURED_KEY = ResourceKey.create
            (Registries.CONFIGURED_FEATURE,Identifier.fromNamespaceAndPath(RegnumLapideum
                    .MOD_ID,"rose_quartz_formation"));
    public static final ResourceKey<ConfiguredFeature<?,?>> AMETHYST_FORMATION_CONFIGURED_KEY = ResourceKey.create
            (Registries.CONFIGURED_FEATURE,Identifier.fromNamespaceAndPath(RegnumLapideum
                    .MOD_ID,"amethyst_formation"));

    public static void configure(BootstrapContext<ConfiguredFeature<?, ?>> context) {
        List<OreConfiguration.TargetBlockState> pyriteOreConfig =
                List.of(
                        OreConfiguration.target(
                                new TagMatchTest(ModBlockTags.gold_ore_replaceable),
                                ModBlocks.PYRITE_ORE.defaultBlockState()
                        ),
                        OreConfiguration.target(
                                new TagMatchTest(BlockTags.STONE_ORE_REPLACEABLES),
                                ModBlocks.PYRITE_ORE.defaultBlockState()
                        )
                ); // Aqui se añaden las tags a las configs hechas maás arriBA

        context.register(
                PYRITE_ORE_VEIN_CONFIGURED_KEY,
                new ConfiguredFeature<>(
                        Feature.ORE,
                        new OreConfiguration(pyriteOreConfig, 6)) // x is the MAX blocks per vein
        );

        context.register(GROWIN_CRYSTALS_CONFIGURED_KEY, new ConfiguredFeature<>(ModFeatures.GROWIN_CRYSTALS, NoneFeatureConfiguration.INSTANCE)
        );

        List<OreConfiguration.TargetBlockState> citrineFormationConfig = List.of(OreConfiguration.target(new
                BlockMatchTest(Blocks.STONE), ModBlocks.CITRINE.defaultBlockState()),
                OreConfiguration.target(new BlockMatchTest(Blocks.SMOOTH_BASALT),
                        ModBlocks.CITRINE.defaultBlockState())
        ); context.register(CITRINE_FORMATION_CONFIGURED_KEY, new ConfiguredFeature<>(Feature
                .ORE, new OreConfiguration(citrineFormationConfig, 18))
        );

        List<OreConfiguration.TargetBlockState> roseQuartzFormationConfig = List.of
                (OreConfiguration.target(new BlockMatchTest(Blocks.STONE),
                        ModBlocks.ROSE_QUARTZ.defaultBlockState()), OreConfiguration.target(new BlockMatchTest
                        (Blocks.SMOOTH_BASALT), ModBlocks.ROSE_QUARTZ.defaultBlockState())
        ); context.register(ROSE_QUARTZ_FORMATION_CONFIGURED_KEY, new ConfiguredFeature<>(
                Feature.ORE, new OreConfiguration(roseQuartzFormationConfig, 18))
        );

        List<OreConfiguration.TargetBlockState> amethystFormationConfig = List.of
                (OreConfiguration.target(new BlockMatchTest(Blocks.STONE),
                        Blocks.AMETHYST_BLOCK.defaultBlockState()), OreConfiguration.target(new BlockMatchTest
                        (Blocks.SMOOTH_BASALT), Blocks.AMETHYST_BLOCK.defaultBlockState())
                ); context.register(AMETHYST_FORMATION_CONFIGURED_KEY, new ConfiguredFeature<>(
                Feature.ORE, new OreConfiguration(amethystFormationConfig, 18))
        );
    }
}
