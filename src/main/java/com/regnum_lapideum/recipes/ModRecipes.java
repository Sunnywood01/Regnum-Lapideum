package com.regnum_lapideum.recipes;

import net.minecraft.core.Registry;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.resources.Identifier;
import net.minecraft.world.item.crafting.RecipeSerializer;

public class ModRecipes {

    public static final RecipeSerializer<MineralAdditionsRecipe> MINERAL_ADDITION = Registry.register(
            BuiltInRegistries.RECIPE_SERIALIZER,
            Identifier.fromNamespaceAndPath("regnum_lapideum", "mineral_addition"),
            MineralAdditionsRecipe.SERIALIZER
    );

    public static final RecipeSerializer<MineralRemovalRecipe> MINERAL_REMOVAL = Registry.register(
            BuiltInRegistries.RECIPE_SERIALIZER,
            Identifier.fromNamespaceAndPath("regnum_lapideum", "mineral_removal"),
            MineralRemovalRecipe.SERIALIZER
    );

    // cosa para forzar la carga
    public static void initialize() {}
}
