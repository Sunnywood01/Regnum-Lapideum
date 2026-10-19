package com.regnum_lapideum.world;

import net.minecraft.core.HolderGetter;
import net.minecraft.resources.Identifier;
import net.minecraft.world.level.biome.Biome;
import net.minecraft.world.level.levelgen.SurfaceRules;
import terrablender.api.Regions;
import terrablender.api.SurfaceRuleManager;
import terrablender.api.TerraBlenderApi;

public class ModTerraBlenderApi implements TerraBlenderApi {

    @Override
    public void onTerraBlenderInitialized() {
        Regions.register(new SilicateSubterraneanRegion(
                Identifier.fromNamespaceAndPath(
                        "regnum_lapideum", "overworld"), 2));SurfaceRuleManager.addSurfaceRules(
                SurfaceRuleManager.RuleCategory.OVERWORLD,
                "regnum_lapideum", ModSurfaceRules.makeRules());}
}