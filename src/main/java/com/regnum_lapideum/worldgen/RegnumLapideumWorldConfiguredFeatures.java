package com.regnum_lapideum.worldgen;

import com.regnum_lapideum.RegnumLapideum;
import com.regnum_lapideum.block.ModBlocks;
import com.regnum_lapideum.tag.ModBlockTags;
import net.minecraft.core.registries.Registries;
import net.minecraft.data.worldgen.BootstrapContext;
import net.minecraft.resources.Identifier;
import net.minecraft.resources.ResourceKey;
import net.minecraft.tags.BlockTags;
import net.minecraft.world.level.levelgen.feature.ConfiguredFeature;
import net.minecraft.world.level.levelgen.feature.Feature;
import net.minecraft.world.level.levelgen.feature.configurations.OreConfiguration;
import net.minecraft.world.level.levelgen.structure.templatesystem.TagMatchTest;

import java.util.List;

public class RegnumLapideumWorldConfiguredFeatures {

    public static final ResourceKey<ConfiguredFeature<?, ?>> PYRITE_ORE_VEIN_CONFIGURED_KEY =
            ResourceKey.create(
                    Registries.CONFIGURED_FEATURE,
                    Identifier.fromNamespaceAndPath(RegnumLapideum.MOD_ID, "pyrite_ore_vein")
            ); // Testea en 7801357209111031676
    // aqui arriba creas las congiguraciones y las tags que se les asignan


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
    }
}
