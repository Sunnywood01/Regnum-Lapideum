package com.regnum_lapideum.client.datagen.loottable;

import com.regnum_lapideum.block.ModBlocks;
import com.regnum_lapideum.item.ModItems;
import net.fabricmc.fabric.api.datagen.v1.FabricPackOutput;
import net.fabricmc.fabric.api.datagen.v1.provider.FabricBlockLootSubProvider;
import net.minecraft.core.HolderLookup;
import net.minecraft.world.item.Items;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.storage.loot.LootPool;
import net.minecraft.world.level.storage.loot.LootTable;
import net.minecraft.world.level.storage.loot.entries.LootItem;
import net.minecraft.world.level.storage.loot.functions.SetItemCountFunction;
import net.minecraft.world.level.storage.loot.predicates.LootItemRandomChanceCondition;
import net.minecraft.world.level.storage.loot.providers.number.ConstantValue;
import net.minecraft.world.level.storage.loot.providers.number.UniformGenerator;

import java.util.concurrent.CompletableFuture;

public class RegnumLapideumBlockLootTableProvider extends FabricBlockLootSubProvider {
    public RegnumLapideumBlockLootTableProvider(FabricPackOutput dataOutput,
                                                   CompletableFuture<HolderLookup.Provider> registryLookup) {

        super(dataOutput, registryLookup);

        // Make condensed dirt drop its block item.
        // Also adds the condition that it survives the explosion that broke it, if applicable
        // Recuerda cambiar esto para bloques que lo necesitan, los Ores NOOOO
        dropSelf(ModBlocks.BAUXITE);

        dropSelf(ModBlocks.STIBNITE);

        dropSelf(ModBlocks.CITRINE);
        dropSelf(ModBlocks.ROSE_QUARTZ);

        dropSelf(ModBlocks.SALT_BLOCK);

        dropSelf(ModBlocks.MINI_GEODE);
        dropSelf(ModBlocks.MINI_GEODE_C);
        dropSelf(ModBlocks.MINI_GEODE_R);

        dropSelf(ModBlocks.OPAL_BLOCK);

        dropSelf(ModBlocks.PYRITE_BLOCK);

        dropSelf(ModBlocks.RAW_LEAD_BLOCK);
        dropSelf(ModBlocks.LEAD_BLOCK);

        dropSelf(ModBlocks.AMETHYST_PILLAR);
        dropSelf(ModBlocks.CITRINE_PILLAR);
        dropSelf(ModBlocks.ROSE_QUARTZ_PILLAR);
        dropSelf(ModBlocks.R_QUARTZ_PILLAR);

        dropSelf(ModBlocks.AMETHYST_BRICKS);
        dropSelf(ModBlocks.AMETHYST_BRICKS_STAIRS);
        add(ModBlocks.AMETHYST_BRICKS_SLAB, createSlabItemTable(ModBlocks.AMETHYST_BRICKS_SLAB));

        dropSelf(ModBlocks.CITRINE_BRICKS);
        dropSelf(ModBlocks.CITRINE_BRICKS_STAIRS);
        add(ModBlocks.CITRINE_BRICKS_SLAB, createSlabItemTable(ModBlocks.CITRINE_BRICKS_SLAB));

        dropSelf(ModBlocks.ROSE_QUARTZ_BRICKS);
        dropSelf(ModBlocks.ROSE_QUARTZ_BRICKS_STAIRS);
        add(ModBlocks.ROSE_QUARTZ_BRICKS_SLAB, createSlabItemTable(ModBlocks.ROSE_QUARTZ_BRICKS_SLAB));

        dropSelf(ModBlocks.CHISELED_AMETHYST_BRICKS);
        dropSelf(ModBlocks.CHISELED_CITRINE_BRICKS);
        dropSelf(ModBlocks.CHISELED_ROSE_BRICKS);

        dropSelf(ModBlocks.ROSE_QUARTZ_BLOCK);
        dropSelf(ModBlocks.ROSE_QUARTZ_BLOCK_STAIRS);
        add(ModBlocks.ROSE_QUARTZ_BLOCK_SLAB, createSlabItemTable(ModBlocks.ROSE_QUARTZ_BLOCK_SLAB));

        dropSelf(ModBlocks.SMOOTH_ROSE_QUARTZ_BLOCK);
        dropSelf(ModBlocks.SMOOTH_ROSE_QUARTZ_BLOCK_STAIRS);
        add(ModBlocks.SMOOTH_ROSE_QUARTZ_BLOCK_SLAB, createSlabItemTable(ModBlocks.SMOOTH_ROSE_QUARTZ_BLOCK_SLAB));

        dropSelf(ModBlocks.R_QUARTZ_BRICKS);
        dropSelf(ModBlocks.CHISELED_ROSE_QUARTZ_BLOCK);





        // Make Chrysocolla Ore drop themselves with silk touch only

        dropWhenSilkTouch(ModBlocks.SMALL_CITRINE_BUD);
        dropWhenSilkTouch(ModBlocks.SMALL_ROSE_BUD);
        dropWhenSilkTouch(ModBlocks.MEDIUM_CITRINE_BUD);
        dropWhenSilkTouch(ModBlocks.MEDIUM_ROSE_BUD);
        dropWhenSilkTouch(ModBlocks.LARGE_CITRINE_BUD);
        dropWhenSilkTouch(ModBlocks.LARGE_ROSE_BUD);
        dropWhenSilkTouch(ModBlocks.CITRINE_CLUSTER);
        dropWhenSilkTouch(ModBlocks.ROSE_QUARTZ_CLUSTER);

        LootPool.Builder Pyrite = LootPool.lootPool()  // nuevo metodo para permitir q un bloque tenga un pool
                //pero tenga la posibilidad de sssssssssssssssssssssssssssilk tocuh m estoy durmiedoº
                .setRolls(ConstantValue.exactly(1.0f))
                // chance de rolls, 1 para todos los items, si hay más tiene chances de droppear
                // muchas más veces
                // Es como -> Primero rolls de pool, cuantas veces va a droppear -> Luego chance de droppear
                // el item en el .add(LootItem... -> Cuántos items de este droppeará
                .add(LootItem.lootTableItem(Items.RAW_IRON)
                        .when(LootItemRandomChanceCondition.randomChance(0.1f))
                        .apply(SetItemCountFunction.setCount(UniformGenerator.between(0.0f, 1.0f))))
                .add(LootItem.lootTableItem(ModItems.PYRITE_CRYSTAL)
                        .when(LootItemRandomChanceCondition.randomChance(0.9f))
                        // CHANCES DE DROP, o sea hay 90% de prob de soltar el item, y luego la cantidad
                        // aleatoria de drop de 1 a 2
                        .apply(SetItemCountFunction.setCount(UniformGenerator.between(1.0f, 2.0f))));

        add(ModBlocks.PYRITE_ORE, hasSilkTouch(ModBlocks.PYRITE_ORE, applyExplosionCondition(ModItems.PYRITE_CRYSTAL, Pyrite)));


        add(ModBlocks.SULFUR_PYRITE_ORE, hasSilkTouch(ModBlocks.SULFUR_PYRITE_ORE,
                (applyExplosionCondition(ModItems.PYRITE_CRYSTAL, LootPool.lootPool()
                        .setRolls(ConstantValue.exactly(1.0f))
                        // chance de rolls, 1 de 1 para todos los items, si hay más tiene chances de droppear
                        // muchas más veces
                        // Es como -> Primero rolls de pool, cuantas veces va a droppear -> Luego chance de droppear
                        // el item en el .add(LootItem... -> Cuántos items de este droppeará
                        .add(LootItem.lootTableItem(ModItems.SULPHUR_POWDER)
                                .when(LootItemRandomChanceCondition.randomChance(0.3f))
                                .apply(SetItemCountFunction.setCount(new UniformGenerator(
                                        new ConstantValue(1),
                                        new ConstantValue(1))))))
                        .add(LootItem.lootTableItem(ModItems.PYRITE_CRYSTAL)
                                .when(LootItemRandomChanceCondition.randomChance(0.9f))
                                // CHANCES DE DROP, o sea hay 90% de prob de soltar el item, y luego la cantidad
                                // aleatoria de drop de 1 a 2
                                .apply(SetItemCountFunction.setCount(new UniformGenerator(
                                        new ConstantValue(1),
                                        new ConstantValue(2))))))// Make Pyrite Ore drop between 1 and2 Crystals
        ));

        LootPool.Builder Chrysocolla = LootPool.lootPool()  // nuevo metodo para permitir q un bloque tenga un pool
                //pero tenga la posibilidad de sssssssssssssssssssssssssssilk tocuh m estoy durmiedoº
                .setRolls(ConstantValue.exactly(.9f))
                // chance de rolls, 1 para todos los items, si hay más tiene chances de droppear
                // muchas más veces
                // Es como -> Primero rolls de pool, cuantas veces va a droppear -> Luego chance de droppear
                // el item en el .add(LootItem... -> Cuántos items de este droppeará
                .add(LootItem.lootTableItem(ModItems.CHRYSOCOLLA)
                        .when(LootItemRandomChanceCondition.randomChance(.9f))
                        .apply(SetItemCountFunction.setCount(UniformGenerator.between(1f, 2f))));

        add(ModBlocks.CHRYSOCOLLAORE, hasSilkTouch(ModBlocks.CHRYSOCOLLAORE, applyExplosionCondition(ModItems.CHRYSOCOLLA, Chrysocolla)));



        LootPool.Builder Halite = LootPool.lootPool()  // nuevo metodo para permitir q un bloque tenga un pool
                //pero tenga la posibilidad de sssssssssssssssssssssssssssilk tocuh m estoy durmiedoº
                .setRolls(ConstantValue.exactly(1.0f))
                // chance de rolls, 1 para todos los items, si hay más tiene chances de droppear
                // muchas más veces
                // Es como -> Primero rolls de pool, cuantas veces va a droppear -> Luego chance de droppear
                // el item en el .add(LootItem... -> Cuántos items de este droppeará
                .add(LootItem.lootTableItem(ModItems.HALITE)
                        .when(LootItemRandomChanceCondition.randomChance(1f))
                        .apply(SetItemCountFunction.setCount(UniformGenerator.between(1f, 2f))));

        add(ModBlocks.ROCK_SALT, hasSilkTouch(ModBlocks.ROCK_SALT, applyExplosionCondition(ModItems.HALITE, Halite)));



        add(ModBlocks.CITRINE_CLUSTER, hasSilkTouch(ModBlocks.CITRINE_CLUSTER,
                (applyExplosionCondition(ModItems.CITRINE_SHARD, LootPool.lootPool()
                        .setRolls(ConstantValue.exactly(1.0f))
                        .add(LootItem.lootTableItem(ModItems.CITRINE_SHARD)
                                .when(LootItemRandomChanceCondition.randomChance(1.0f))
                                .apply(SetItemCountFunction.setCount(new UniformGenerator(
                                        new ConstantValue(4),
                                        new ConstantValue(4)))))))
        ));
        add(ModBlocks.ROSE_QUARTZ_CLUSTER, hasSilkTouch(ModBlocks.ROSE_QUARTZ_CLUSTER,
                (applyExplosionCondition(ModItems.ROSE_SHARD, LootPool.lootPool()
                        .setRolls(ConstantValue.exactly(1.0f))
                        .add(LootItem.lootTableItem(ModItems.ROSE_SHARD)
                                .when(LootItemRandomChanceCondition.randomChance(1.0f))
                                .apply(SetItemCountFunction.setCount(new UniformGenerator(
                                        new ConstantValue(2),
                                        new ConstantValue(4)))))))
        ));


        add(ModBlocks.SULFUR_CAMPFIRE, hasSilkTouch(ModBlocks.SULFUR_CAMPFIRE,
                (applyExplosionCondition(ModItems.SULPHUR_POWDER, LootPool.lootPool()
                        .setRolls(ConstantValue.exactly(1.0f))
                        .add(LootItem.lootTableItem(ModItems.SULPHUR_POWDER)
                                .when(LootItemRandomChanceCondition.randomChance(1.0f))
                                .apply(SetItemCountFunction.setCount(new UniformGenerator(
                                        new ConstantValue(1),
                                        new ConstantValue(1)))))))
        ));

        dropOther(ModBlocks.SULFUR_WALL_TORCH, ModBlocks.SULFUR_TORCH);
        dropSelf(ModBlocks.SULFUR_TORCH);
        dropSelf(ModBlocks.SULFUR_LANTERN);

        add(ModBlocks.GALENA_ORE, createOreDrop(ModBlocks.GALENA_ORE, ModItems.RAW_LEAD));
        add(ModBlocks.DEEPSLATE_GALENA, createOreDrop(ModBlocks.DEEPSLATE_GALENA, ModItems.RAW_LEAD));


    }

    private LootTable.Builder hasSilkTouch(Block bloque, LootPool.Builder poolNormal) {
        return LootTable.lootTable()
                .withPool(LootPool.lootPool()
                        .setRolls(ConstantValue.exactly(1.0f))
                        .when(hasSilkTouch()) // con silk touch suelta el bloque
                        .add(LootItem.lootTableItem(bloque)))
                .withPool(poolNormal.when(doesNotHaveSilkTouch())); // sn silktouch hace q suelte lo del add, para asi
        // mantener la aleatoriedad pero tener el silc touch del bloque
    }



    @Override
    public void generate() {
    }
}