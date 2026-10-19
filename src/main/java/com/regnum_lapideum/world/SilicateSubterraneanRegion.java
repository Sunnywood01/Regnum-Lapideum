package com.regnum_lapideum.world;

import com.mojang.datafixers.util.Pair;
import net.minecraft.core.Registry;
import net.minecraft.resources.Identifier;
import net.minecraft.resources.ResourceKey;
import net.minecraft.world.level.biome.Biome;
import net.minecraft.world.level.biome.Climate;
import terrablender.api.ParameterUtils;
import terrablender.api.Region;
import terrablender.api.RegionType;
import terrablender.api.VanillaParameterOverlayBuilder;

import java.util.function.Consumer;

public class SilicateSubterraneanRegion extends Region {
    public SilicateSubterraneanRegion(Identifier name, int weight) {super(name, RegionType.OVERWORLD, weight);}
    @Override
    public void addBiomes(Registry<Biome> registry, Consumer<Pair<Climate.ParameterPoint, ResourceKey<Biome>>> mapper
    ) {VanillaParameterOverlayBuilder builder = new VanillaParameterOverlayBuilder();new ParameterUtils.ParameterPointListBuilder()
                .temperature(ParameterUtils.Temperature.FULL_RANGE)
                .humidity(ParameterUtils.Humidity.ARID)
                .continentalness(ParameterUtils.Continentalness.MID_INLAND)
                .erosion(ParameterUtils.Erosion.FULL_RANGE)
                .depth(ParameterUtils.Depth.FLOOR)
                .weirdness(ParameterUtils.Weirdness.FULL_RANGE)
                .build()
                .forEach(point -> builder.add(
                        point,
                        ModBiomes.SILICATE_SUBTERRANEAN
                ));builder.build().forEach(mapper);}
}