
package com.regnum_lapideum.world;

import net.minecraft.core.HolderGetter;
import net.minecraft.world.level.biome.Biome;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.levelgen.SurfaceRules;
import terrablender.api.SurfaceRuleManager;

public class ModSurfaceRules {
    public static SurfaceRuleManager.RuleBuilder makeRules() {
        return (HolderGetter<Biome> biomes) -> SurfaceRules.ifTrue(SurfaceRules.isBiome(biomes,
                                ModBiomes.SILICATE_SUBTERRANEAN),  SurfaceRules.sequence(
                        SurfaceRules.ifTrue(SurfaceRules.ON_FLOOR, SurfaceRules.state(
                                Blocks.SMOOTH_BASALT.defaultBlockState())
                        ), SurfaceRules.ifTrue(
                                SurfaceRules.ON_CEILING, SurfaceRules.state(
                                        Blocks.SMOOTH_BASALT.defaultBlockState()
                                )), SurfaceRules.ifTrue(
                        SurfaceRules.UNDER_CEILING, SurfaceRules.state(
                                Blocks.SMOOTH_BASALT.defaultBlockState()
                        )),SurfaceRules.ifTrue(
                        SurfaceRules.UNDER_FLOOR, SurfaceRules.state(
                                Blocks.SMOOTH_BASALT.defaultBlockState()
                        ))));}
}