package com.regnum_lapideum.client.datagen.recipe;

import java.util.List;
import java.util.concurrent.CompletableFuture;

import com.regnum_lapideum.block.ModBlocks;
import com.regnum_lapideum.recipes.ModRecipes;
import com.regnum_lapideum.tag.ModItemTags;
import net.minecraft.world.item.DyeColor;
import com.regnum_lapideum.item.ModItems;
import net.minecraft.core.HolderLookup;
import net.minecraft.core.registries.Registries;
import net.minecraft.data.recipes.RecipeCategory;
import net.minecraft.data.recipes.RecipeOutput;
import net.minecraft.data.recipes.RecipeProvider;
import net.minecraft.data.recipes.SimpleCookingRecipeBuilder;
import net.minecraft.data.recipes.SpecialRecipeBuilder;
import net.minecraft.references.ItemIds;
import net.minecraft.tags.ItemTags;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStackTemplate;
import net.minecraft.world.item.Items;
import net.minecraft.world.item.crafting.CookingBookCategory;
import net.minecraft.world.item.crafting.Ingredient;
import net.minecraft.world.item.crafting.ShieldDecorationRecipe;

import net.fabricmc.fabric.api.datagen.v1.FabricPackOutput;
import net.fabricmc.fabric.api.datagen.v1.provider.FabricRecipeProvider;
import net.fabricmc.fabric.api.resource.conditions.v1.ResourceConditions;

public class RegnumLapideumRecipeProvider extends FabricRecipeProvider {
    public RegnumLapideumRecipeProvider(FabricPackOutput output, CompletableFuture<HolderLookup.Provider> registriesFuture) {
        super(output, registriesFuture);
    }

    @Override
    protected RecipeProvider createRecipeProvider(HolderLookup.Provider registryLookup, RecipeOutput exporter) {
        return new RecipeProvider(registryLookup, exporter) {
            @Override
            public void buildRecipes() {
                HolderLookup.RegistryLookup<Item> itemLookup = registries.lookupOrThrow(Registries.ITEM);


                shapeless(RecipeCategory.MISC, Items.DYE.pick(DyeColor.RED))
                        .requires(ModItems.CINNABAR_POWDER)
                        .unlockedBy(getHasName(ModItems.CINNABAR_POWDER), has(ModItems.CINNABAR_POWDER))
                        .save(output);

                // los patrones de Shaped de ahuevo ocupan los espacios de 3x3, si dejas una linea sin 3 espacios s rompe la madre
                shaped(RecipeCategory.TOOLS, ModItems.PYRITE_GUN, 1)
                        .pattern("n  ")
                        .pattern("pii")
                        .pattern("wn ")

                        .define('w', ItemTags.PLANKS) // 'w' means "any plank"
                        .define('i', Items.COPPER_INGOT)
                        .define('p', ModItems.PYRITE_CRYSTAL)
                        .define('n', Items.IRON_NUGGET)

                        .group("multi_bench") // Put it in a group called "multi_bench"
                        // - groups are shown in one slot in the recipe book
                        .unlockedBy(getHasName(ModItems.PYRITE_CRYSTAL), has(ModItems.PYRITE_CRYSTAL))
                        .save(output);

                shaped(RecipeCategory.TOOLS, ModItems.ROCK_HAMMER, 1)
                        .pattern("iin")
                        .pattern(" s ")
                        .pattern(" l ")

                        .define('i', Items.IRON_INGOT) // 'w' means "any plank"
                        .define('l', Items.LEATHER)
                        .define('n', Items.IRON_NUGGET)
                        .define('s', Items.STICK)

                        .group("multi_bench") // Put it in a group called "multi_bench"
                        // - groups are shown in one slot in the recipe book
                        .unlockedBy(getHasName(Items.IRON_INGOT), has(Items.IRON_INGOT))
                        .save(output);

                doorBuilder(Items.OAK_DOOR, Ingredient.of(Items.OAK_BUTTON)) // Using a helper method!
                        .unlockedBy(getHasName(Items.OAK_BUTTON), has(Items.OAK_BUTTON))
                        .save(output);

                nineBlockStorageRecipes(RecipeCategory.BUILDING_BLOCKS, ModItems.HALITE,
                        RecipeCategory.BUILDING_BLOCKS, ModBlocks.SALT_BLOCK);

                oreSmelting(
                        List.of(ModBlocks.BAUXITE),
                        RecipeCategory.TOOLS,
                        CookingBookCategory.BLOCKS,
                        ModItems.ALUMINUM_INGOT,
                        0.5F,
                        150,
                        "bauxite_to_aluminum"
                );
            }
        };
    }

    @Override
    public String getName() {
        return "RegnumLapideumRecipeProvider";
    }
}