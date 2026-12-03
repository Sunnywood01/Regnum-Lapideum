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
import net.minecraft.world.level.block.Blocks;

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

                shapeless(RecipeCategory.MISC, ModItems.MINERAL_SHARD)
                        .requires(ModItems.BORE_ROD)
                        .unlockedBy(getHasName(ModItems.BORE_ROD), has(ModItems.BORE_ROD))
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

                shaped(RecipeCategory.BUILDING_BLOCKS, ModBlocks.CITRINE, 1)
                        .pattern("cc")
                        .pattern("cc")

                        .define('c', ModItems.CITRINE_SHARD)

                        .group("multi_bench") // Put it in a group called "multi_bench"
                        // - groups are shown in one slot in the recipe book
                        .unlockedBy(getHasName(ModItems.CITRINE_SHARD), has(ModItems.CITRINE_SHARD))
                        .save(output);
                shaped(RecipeCategory.BUILDING_BLOCKS, ModBlocks.ROSE_QUARTZ, 1)
                        .pattern("rr")
                        .pattern("rr")

                        .define('r', ModItems.ROSE_SHARD)

                          .group("multi_bench") // Put it in a group called "multi_bench"
                        // - groups are shown in one slot in the recipe book
                        .unlockedBy(getHasName(ModItems.ROSE_SHARD), has(ModItems.ROSE_SHARD))
                        .save(output);


                // ====== CONSTRUCCIÓN AMATISTA ======

                // Ladrillos de amatista
                shaped(RecipeCategory.BUILDING_BLOCKS, ModBlocks.AMETHYST_BRICKS, 4)
                        .pattern("aa")
                        .pattern("aa")
                        .define('a', Blocks.AMETHYST_BLOCK)
                        .group("multi_bench") // Put it in a group called "multi_bench"
                        // - groups are shown in one slot in the recipe book
                        .unlockedBy(getHasName(Blocks.AMETHYST_BLOCK), has(Blocks.AMETHYST_BLOCK))
                        .save(output);

                // Escaleras
                stairBuilder(ModBlocks.AMETHYST_BRICKS_STAIRS, Ingredient.of(ModBlocks.AMETHYST_BRICKS))
                        .unlockedBy(getHasName(ModBlocks.AMETHYST_BRICKS), has(ModBlocks.AMETHYST_BRICKS))
                        .save(output);

                // Losas
                slabBuilder(RecipeCategory.BUILDING_BLOCKS, ModBlocks.AMETHYST_BRICKS_SLAB,
                        Ingredient.of(ModBlocks.AMETHYST_BRICKS))
                        .unlockedBy(getHasName(ModBlocks.AMETHYST_BRICKS), has(ModBlocks.AMETHYST_BRICKS))
                        .save(output);

                // Ladrillos cincelados
                shaped(RecipeCategory.BUILDING_BLOCKS, ModBlocks.CHISELED_AMETHYST_BRICKS)
                        .pattern("s")
                        .pattern("s")
                        .define('s', ModBlocks.AMETHYST_BRICKS_SLAB)
                        .group("multi_bench") // Put it in a group called "multi_bench"
                        // - groups are shown in one slot in the recipe book
                        .unlockedBy(getHasName(ModBlocks.AMETHYST_BRICKS_SLAB),
                                has(ModBlocks.AMETHYST_BRICKS_SLAB))
                        .save(output);

                // Pilar
                shaped(RecipeCategory.BUILDING_BLOCKS, ModBlocks.AMETHYST_PILLAR, 2)
                        .pattern("a")
                        .pattern("a")
                        .define('a', Blocks.AMETHYST_BLOCK)
                        .group("multi_bench") // Put it in a group called "multi_bench"
                        // - groups are shown in one slot in the recipe book
                        .unlockedBy(getHasName(Blocks.AMETHYST_BLOCK), has(Blocks.AMETHYST_BLOCK))
                        .save(output);


                // ====== CONSTRUCCIÓN CITRINA ======

                shaped(RecipeCategory.BUILDING_BLOCKS, ModBlocks.CITRINE_BRICKS, 4)
                        .pattern("cc")
                        .pattern("cc")
                        .define('c', ModBlocks.CITRINE)
                        .group("multi_bench") // Put it in a group called "multi_bench"
                        // - groups are shown in one slot in the recipe book
                        .unlockedBy(getHasName(ModBlocks.CITRINE), has(ModBlocks.CITRINE))
                        .save(output);

                stairBuilder(ModBlocks.CITRINE_BRICKS_STAIRS, Ingredient.of(ModBlocks.CITRINE_BRICKS))
                        .unlockedBy(getHasName(ModBlocks.CITRINE_BRICKS), has(ModBlocks.CITRINE_BRICKS))
                        .save(output);

                slabBuilder(RecipeCategory.BUILDING_BLOCKS, ModBlocks.CITRINE_BRICKS_SLAB,
                        Ingredient.of(ModBlocks.CITRINE_BRICKS))
                        .unlockedBy(getHasName(ModBlocks.CITRINE_BRICKS), has(ModBlocks.CITRINE_BRICKS))
                        .save(output);

                shaped(RecipeCategory.BUILDING_BLOCKS, ModBlocks.CHISELED_CITRINE_BRICKS)
                        .pattern("s")
                        .pattern("s")
                        .define('s', ModBlocks.CITRINE_BRICKS_SLAB)
                        .group("multi_bench") // Put it in a group called "multi_bench"
                        // - groups are shown in one slot in the recipe book
                        .unlockedBy(getHasName(ModBlocks.CITRINE_BRICKS_SLAB),
                                has(ModBlocks.CITRINE_BRICKS_SLAB))
                        .save(output);

                shaped(RecipeCategory.BUILDING_BLOCKS, ModBlocks.CITRINE_PILLAR, 2)
                        .pattern("c")
                        .pattern("c")
                        .define('c', ModBlocks.CITRINE)
                        .group("multi_bench") // Put it in a group called "multi_bench"
                        // - groups are shown in one slot in the recipe book
                        .unlockedBy(getHasName(ModBlocks.CITRINE), has(ModBlocks.CITRINE))
                        .save(output);


                // ====== CONSTRUCCIÓN CUARZO ROSA ======

                shaped(RecipeCategory.BUILDING_BLOCKS, ModBlocks.ROSE_QUARTZ_BRICKS, 4)
                        .pattern("rr")
                        .pattern("rr")
                        .define('r', ModBlocks.ROSE_QUARTZ)
                        .group("multi_bench") // Put it in a group called "multi_bench"
                        // - groups are shown in one slot in the recipe book
                        .unlockedBy(getHasName(ModBlocks.ROSE_QUARTZ), has(ModBlocks.ROSE_QUARTZ))
                        .save(output);

                stairBuilder(ModBlocks.ROSE_QUARTZ_BRICKS_STAIRS,
                        Ingredient.of(ModBlocks.ROSE_QUARTZ_BRICKS))
                        .unlockedBy(getHasName(ModBlocks.ROSE_QUARTZ_BRICKS),
                                has(ModBlocks.ROSE_QUARTZ_BRICKS))
                        .save(output);

                slabBuilder(RecipeCategory.BUILDING_BLOCKS, ModBlocks.ROSE_QUARTZ_BRICKS_SLAB,
                         Ingredient.of(ModBlocks.ROSE_QUARTZ_BRICKS))
                        .unlockedBy(getHasName(ModBlocks.ROSE_QUARTZ_BRICKS),
                                has(ModBlocks.ROSE_QUARTZ_BRICKS))
                        .save(output);

                shaped(RecipeCategory.BUILDING_BLOCKS, ModBlocks.CHISELED_ROSE_BRICKS)
                        .pattern("s")
                        .pattern("s")
                        .define('s', ModBlocks.ROSE_QUARTZ_BRICKS_SLAB)

                        .group("multi_bench") // Put it in a group called "multi_bench"
                        // - groups are shown in one slot in the recipe book
                        .unlockedBy(getHasName(ModBlocks.ROSE_QUARTZ_BRICKS_SLAB),
                                has(ModBlocks.ROSE_QUARTZ_BRICKS_SLAB))
                        .save(output);

                shaped(RecipeCategory.BUILDING_BLOCKS, ModBlocks.ROSE_QUARTZ_PILLAR, 2)
                        .pattern("r")
                        .pattern("r")
                        .define('r', ModBlocks.ROSE_QUARTZ)
                        .group("multi_bench") // Put it in a group called "multi_bench"
                        // - groups are shown in one slot in the recipe book
                        .unlockedBy(getHasName(ModBlocks.ROSE_QUARTZ), has(ModBlocks.ROSE_QUARTZ))
                        .save(output);
                



                // termina lo de silciatos

                shaped(RecipeCategory.MISC, Items.GUNPOWDER, 4)
                        .pattern("sc")
                        .pattern("bb")

                        .define('s', ModItems.SULPHUR_POWDER)
                        .define('c', Items.CHARCOAL)
                        .define('b', Items.BONE_MEAL)

                        .group("multi_bench") // Put it in a group called "multi_bench"
                        // - groups are shown in one slot in the recipe book
                        .unlockedBy(getHasName(ModItems.SULPHUR_POWDER), has(ModItems.SULPHUR_POWDER))
                        .save(output);

                shaped(RecipeCategory.TOOLS, ModItems.IRON_BALL, 4)
                        .pattern("gn")
                        .pattern("ng")

                        .define('n', Items.IRON_NUGGET)
                        .define('g', Items.GUNPOWDER)


                        .group("multi_bench") // Put it in a group called "multi_bench"
                        // - groups are shown in one slot in the recipe book
                        .unlockedBy(getHasName(ModItems.PYRITE_GUN), has(Items.GUNPOWDER))
                        .save(output);

                shaped(RecipeCategory.TOOLS, ModItems.MINERAL_ADDON_TEMPLATE, 2)
                        .pattern("bmb")
                        .pattern("bpb")
                        .pattern("bbb")

                        .define('b', Blocks.SMOOTH_BASALT)
                        .define('p', ModItems.MINERAL_SHARD)
                        .define('m', ModItems.MINERAL_ADDON_TEMPLATE)


                        .group("multi_bench") // Put it in a group called "multi_bench"
                        // - groups are shown in one slot in the recipe book
                        .unlockedBy(getHasName(ModItems.MINERAL_ADDON_TEMPLATE), has(ModItems.MINERAL_ADDON_TEMPLATE))
                        .save(output);

                shaped(RecipeCategory.BUILDING_BLOCKS, Blocks.SULFUR, 1)
                        .pattern("bbb")
                        .pattern("bbb")
                        .pattern("bbb")

                        .define('b', ModItems.SULPHUR_POWDER)

                        .group("multi_bench") // Put it in a group called "multi_bench"
                        // - groups are shown in one slot in the recipe book
                        .unlockedBy(getHasName(ModItems.SULPHUR_POWDER), has(ModItems.SULPHUR_POWDER))
                        .save(output);


                shaped(RecipeCategory.BUILDING_BLOCKS, ModBlocks.OPAL_BLOCK, 4)
                        .pattern("oo")
                        .pattern("oo")

                        .define('o', ModItems.OPAL)

                        .group("multi_bench") // Put it in a group called "multi_bench"
                        // - groups are shown in one slot in the recipe book
                        .unlockedBy(getHasName(ModItems.OPAL), has(ModItems.OPAL))
                        .save(output);


                // rose quartz

                shaped(RecipeCategory.MISC, ModItems.ROSE_QUARTZ, 4)
                        .pattern("rq")
                        .pattern("qr")

                        .define('r', ModItems.ROSE_SHARD)
                        .define('q', Items.QUARTZ)

                        .group("multi_bench") // Put it in a group called "multi_bench"
                        // - groups are shown in one slot in the recipe book
                        .unlockedBy(getHasName(ModItems.ROSE_SHARD), has(Items.QUARTZ))
                        .save(output);


                shaped(RecipeCategory.BUILDING_BLOCKS, ModBlocks.ROSE_QUARTZ_BLOCK, 1)
                        .pattern("rr")
                        .pattern("rr")

                        .define('r', ModItems.ROSE_QUARTZ)

                        .group("multi_bench") // Put it in a group called "multi_bench"
                        // - groups are shown in one slot in the recipe book
                        .unlockedBy(getHasName(ModItems.ROSE_SHARD), has(Items.QUARTZ))
                        .save(output);

                stairBuilder(ModBlocks.ROSE_QUARTZ_BLOCK_STAIRS, Ingredient.of(ModBlocks.ROSE_QUARTZ_BLOCK))
                        .unlockedBy(getHasName(ModBlocks.ROSE_QUARTZ_BLOCK), has(ModBlocks.ROSE_QUARTZ_BLOCK))
                        .save(output);

                slabBuilder(RecipeCategory.BUILDING_BLOCKS, ModBlocks.ROSE_QUARTZ_BLOCK_SLAB, Ingredient.of(ModBlocks.ROSE_QUARTZ_BLOCK))
                        .unlockedBy(getHasName(ModBlocks.ROSE_QUARTZ_BLOCK), has(ModBlocks.ROSE_QUARTZ_BLOCK))
                        .save(output);

                oreSmelting(
                        List.of(ModBlocks.ROSE_QUARTZ_BLOCK),
                        RecipeCategory.BUILDING_BLOCKS,
                        CookingBookCategory.BLOCKS,
                        ModBlocks.SMOOTH_ROSE_QUARTZ_BLOCK,
                        0.1F,
                        200,
                        "smooth_rose_quartz"
                );

                stairBuilder(ModBlocks.SMOOTH_ROSE_QUARTZ_BLOCK_STAIRS, Ingredient.of(ModBlocks.SMOOTH_ROSE_QUARTZ_BLOCK))
                        .unlockedBy(getHasName(ModBlocks.SMOOTH_ROSE_QUARTZ_BLOCK), has(ModBlocks.SMOOTH_ROSE_QUARTZ_BLOCK))
                        .save(output);

                slabBuilder(RecipeCategory.BUILDING_BLOCKS, ModBlocks.SMOOTH_ROSE_QUARTZ_BLOCK_SLAB, Ingredient.of(ModBlocks.SMOOTH_ROSE_QUARTZ_BLOCK))
                        .unlockedBy(getHasName(ModBlocks.SMOOTH_ROSE_QUARTZ_BLOCK), has(ModBlocks.SMOOTH_ROSE_QUARTZ_BLOCK))
                        .save(output);

                shaped(RecipeCategory.BUILDING_BLOCKS, ModBlocks.R_QUARTZ_PILLAR, 2)
                        .pattern("r")
                        .pattern("r")

                        .define('r', ModBlocks.ROSE_QUARTZ_BLOCK)

                        .group("multi_bench") // Put it in a group called "multi_bench"
                        // - groups are shown in one slot in the recipe book
                        .unlockedBy(getHasName(ModBlocks.ROSE_QUARTZ_BLOCK), has(ModBlocks.ROSE_QUARTZ_BLOCK))
                        .save(output);

                shaped(RecipeCategory.BUILDING_BLOCKS, ModBlocks.R_QUARTZ_BRICKS, 4)
                        .pattern("rr")
                        .pattern("rr")

                        .define('r', ModBlocks.ROSE_QUARTZ_BLOCK)

                        .group("multi_bench")// Put it in a group called "multi_bench"
                        // - groups are shown in one slot in the recipe book
                        .unlockedBy(getHasName(ModBlocks.ROSE_QUARTZ_BLOCK), has(ModBlocks.ROSE_QUARTZ_BLOCK))
                        .save(output);

                shaped(RecipeCategory.BUILDING_BLOCKS, ModBlocks.CHISELED_ROSE_QUARTZ_BLOCK, 1)
                        .pattern("r")
                        .pattern("r")

                        .define('r', ModBlocks.ROSE_QUARTZ_BLOCK_SLAB)

                        .group("multi_bench")// Put it in a group called "multi_bench"
                        // - groups are shown in one slot in the recipe book
                        .unlockedBy(getHasName(ModBlocks.ROSE_QUARTZ_BLOCK_SLAB), has(ModBlocks.ROSE_QUARTZ_BLOCK_SLAB))
                        .save(output);

                // stonecutting

                // Bloque normal
                stonecutterResultFromBase(RecipeCategory.BUILDING_BLOCKS, ModBlocks.ROSE_QUARTZ_BLOCK_STAIRS, ModBlocks.ROSE_QUARTZ_BLOCK, 1);
                stonecutterResultFromBase(RecipeCategory.BUILDING_BLOCKS, ModBlocks.ROSE_QUARTZ_BLOCK_SLAB, ModBlocks.ROSE_QUARTZ_BLOCK, 2);
                stonecutterResultFromBase(RecipeCategory.BUILDING_BLOCKS, ModBlocks.SMOOTH_ROSE_QUARTZ_BLOCK, ModBlocks.ROSE_QUARTZ_BLOCK, 1);
                stonecutterResultFromBase(RecipeCategory.BUILDING_BLOCKS, ModBlocks.R_QUARTZ_PILLAR, ModBlocks.ROSE_QUARTZ_BLOCK, 1);
                stonecutterResultFromBase(RecipeCategory.BUILDING_BLOCKS, ModBlocks.R_QUARTZ_BRICKS, ModBlocks.ROSE_QUARTZ_BLOCK, 1);
                stonecutterResultFromBase(RecipeCategory.BUILDING_BLOCKS, ModBlocks.CHISELED_ROSE_QUARTZ_BLOCK, ModBlocks.ROSE_QUARTZ_BLOCK, 1);

                // Bloque liso
                stonecutterResultFromBase(RecipeCategory.BUILDING_BLOCKS, ModBlocks.SMOOTH_ROSE_QUARTZ_BLOCK_STAIRS, ModBlocks.SMOOTH_ROSE_QUARTZ_BLOCK, 1);
                stonecutterResultFromBase(RecipeCategory.BUILDING_BLOCKS, ModBlocks.SMOOTH_ROSE_QUARTZ_BLOCK_SLAB, ModBlocks.SMOOTH_ROSE_QUARTZ_BLOCK, 2);

                // ===== AMETHYST =====
                stonecutterResultFromBase(RecipeCategory.BUILDING_BLOCKS, ModBlocks.AMETHYST_PILLAR, Blocks.AMETHYST_BLOCK, 1);
                stonecutterResultFromBase(RecipeCategory.BUILDING_BLOCKS, ModBlocks.AMETHYST_BRICKS, Blocks.AMETHYST_BLOCK, 1);
                stonecutterResultFromBase(RecipeCategory.BUILDING_BLOCKS, ModBlocks.AMETHYST_BRICKS_STAIRS, Blocks.AMETHYST_BLOCK, 1);
                stonecutterResultFromBase(RecipeCategory.BUILDING_BLOCKS, ModBlocks.AMETHYST_BRICKS_SLAB, Blocks.AMETHYST_BLOCK, 2);
                stonecutterResultFromBase(RecipeCategory.BUILDING_BLOCKS, ModBlocks.CHISELED_AMETHYST_BRICKS, Blocks.AMETHYST_BLOCK, 1);

                // ===== CITRINE =====
                stonecutterResultFromBase(RecipeCategory.BUILDING_BLOCKS, ModBlocks.CITRINE_PILLAR, ModBlocks.CITRINE, 1);
                stonecutterResultFromBase(RecipeCategory.BUILDING_BLOCKS, ModBlocks.CITRINE_BRICKS, ModBlocks.CITRINE, 1);
                stonecutterResultFromBase(RecipeCategory.BUILDING_BLOCKS, ModBlocks.CITRINE_BRICKS_STAIRS, ModBlocks.CITRINE, 1);
                stonecutterResultFromBase(RecipeCategory.BUILDING_BLOCKS, ModBlocks.CITRINE_BRICKS_SLAB, ModBlocks.CITRINE, 2);
                stonecutterResultFromBase(RecipeCategory.BUILDING_BLOCKS, ModBlocks.CHISELED_CITRINE_BRICKS, ModBlocks.CITRINE, 1);

                // ===== ROSE QUARTZ =====
                stonecutterResultFromBase(RecipeCategory.BUILDING_BLOCKS, ModBlocks.ROSE_QUARTZ_PILLAR, ModBlocks.ROSE_QUARTZ, 1);
                stonecutterResultFromBase(RecipeCategory.BUILDING_BLOCKS, ModBlocks.ROSE_QUARTZ_BRICKS, ModBlocks.ROSE_QUARTZ, 1);
                stonecutterResultFromBase(RecipeCategory.BUILDING_BLOCKS, ModBlocks.ROSE_QUARTZ_BRICKS_STAIRS, ModBlocks.ROSE_QUARTZ, 1);
                stonecutterResultFromBase(RecipeCategory.BUILDING_BLOCKS, ModBlocks.ROSE_QUARTZ_BRICKS_SLAB, ModBlocks.ROSE_QUARTZ, 2);
                stonecutterResultFromBase(RecipeCategory.BUILDING_BLOCKS, ModBlocks.CHISELED_ROSE_BRICKS, ModBlocks.ROSE_QUARTZ, 1);



                nineBlockStorageRecipes(RecipeCategory.BUILDING_BLOCKS, ModItems.HALITE,
                        RecipeCategory.BUILDING_BLOCKS, ModBlocks.SALT_BLOCK);

                nineBlockStorageRecipes(RecipeCategory.BUILDING_BLOCKS, ModItems.PYRITE_CRYSTAL,
                        RecipeCategory.BUILDING_BLOCKS, ModBlocks.PYRITE_BLOCK);

                shaped(RecipeCategory.BUILDING_BLOCKS, ModBlocks.SULFUR_CAMPFIRE, 1)
                        .pattern(" s ")
                        .pattern("sps")
                        .pattern("lll")

                        .define('l', ItemTags.LOGS)
                        .define('s', Items.STICK)
                        .define('p', ModItems.SULPHUR_POWDER)

                        .group("multi_bench") // Put it in a group called "multi_bench"
                        // - groups are shown in one slot in the recipe book
                        .unlockedBy(getHasName(ModItems.SULPHUR_POWDER), has(ModItems.SULPHUR_POWDER))
                        .save(output);
                shaped(RecipeCategory.BUILDING_BLOCKS, ModBlocks.SULFUR_TORCH, 4)
                        .pattern("p")
                        .pattern("s")

                        .define('s', Items.STICK)
                        .define('p', ModItems.SULPHUR_POWDER)

                        .group("multi_bench") // Put it in a group called "multi_bench"
                        // - groups are shown in one slot in the recipe book
                        .unlockedBy(getHasName(ModItems.SULPHUR_POWDER), has(ModItems.SULPHUR_POWDER))
                        .save(output);
                shaped(RecipeCategory.BUILDING_BLOCKS, ModBlocks.SULFUR_LANTERN, 1)
                        .pattern("ggg")
                        .pattern("gsg")
                        .pattern("ggg")

                        .define('g', Items.GOLD_NUGGET)
                        .define('s', ModBlocks.SULFUR_TORCH)

                        .group("multi_bench") // Put it in a group called "multi_bench"
                        // - groups are shown in one slot in the recipe book
                        .unlockedBy(getHasName(ModBlocks.SULFUR_TORCH), has(ModBlocks.SULFUR_TORCH))
                        .save(output);



                oreSmelting(
                        List.of(ModBlocks.BAUXITE),
                        RecipeCategory.TOOLS,
                        CookingBookCategory.BLOCKS,
                        ModItems.ALUMINUM_INGOT,
                        0.5F,
                        150,
                        "bauxite_to_aluminum"
                );
                oreSmelting(
                        List.of(ModItems.RAW_LEAD),
                        RecipeCategory.TOOLS,
                        CookingBookCategory.BLOCKS,
                        ModItems.LEAD_INGOT,
                        0.8F,
                        240,
                        "raw_lead_smelting"
                );
            }
        };
    }

    @Override
    public String getName() {
        return "RegnumLapideumRecipeProvider";
    }
}