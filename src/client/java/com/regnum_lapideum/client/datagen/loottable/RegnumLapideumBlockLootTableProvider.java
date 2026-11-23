package com.regnum_lapideum.client.datagen.loottable;

import com.regnum_lapideum.block.ModBlocks;
import com.regnum_lapideum.item.ModItems;
import net.fabricmc.fabric.api.datagen.v1.FabricPackOutput;
import net.fabricmc.fabric.api.datagen.v1.provider.FabricBlockLootSubProvider;
import net.minecraft.core.HolderLookup;
import net.minecraft.world.item.Items;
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

        // Make Chrysocolla Ore drop themselves with silk touch only
        dropWhenSilkTouch(ModBlocks.CHRYSOCOLLAORE);
        dropWhenSilkTouch(ModBlocks.PYRITE_ORE);
        dropWhenSilkTouch(ModBlocks.GALENA_ORE);
        dropWhenSilkTouch(ModBlocks.ROCK_SALT);
        dropWhenSilkTouch(ModBlocks.SMALL_CITRINE_BUD);
        dropWhenSilkTouch(ModBlocks.SMALL_ROSE_BUD);
        dropWhenSilkTouch(ModBlocks.MEDIUM_CITRINE_BUD);
        dropWhenSilkTouch(ModBlocks.MEDIUM_ROSE_BUD);
        dropWhenSilkTouch(ModBlocks.LARGE_CITRINE_BUD);
        dropWhenSilkTouch(ModBlocks.LARGE_ROSE_BUD);
        dropWhenSilkTouch(ModBlocks.CITRINE_CLUSTER);
        dropWhenSilkTouch(ModBlocks.ROSE_QUARTZ_CLUSTER);

        add(ModBlocks.ROCK_SALT, createOreDrop(ModBlocks.ROCK_SALT, ModItems.HALITE));

        add(ModBlocks.PYRITE_ORE, LootTable.lootTable().withPool
                (applyExplosionCondition(ModItems.PYRITE_CRYSTAL, LootPool.lootPool()
                        .setRolls(new UniformGenerator(new ConstantValue(1), new ConstantValue(1))) // primer
                        // chance de rolls, 1 de 1 para todos los items, si hay más tiene chances de droppear
                        // muchas más veces
                        // Es como -> Primero rolls de pool, cuantas veces va a droppear -> Luego chance de droppear
                        // el item en el .add(LootItem... -> Cuántos items de este droppeará
                        .add(LootItem.lootTableItem(Items.RAW_IRON)
                                .when(LootItemRandomChanceCondition.randomChance(0.1f))
                                .apply(SetItemCountFunction.setCount(new UniformGenerator(
                                new ConstantValue(0),
                                new ConstantValue(1))))))
                        .add(LootItem.lootTableItem(ModItems.PYRITE_CRYSTAL)
                                .when(LootItemRandomChanceCondition.randomChance(0.9f))
                                // CHANCES DE DROP, o sea hay 90% de prob de soltar el item, y luego la cantidad
                                // aleatoria de drop de 1 a 2
                                .apply(SetItemCountFunction.setCount(new UniformGenerator(
                                        new ConstantValue(1),
                                        new ConstantValue(2))))))
                                        // Make Pyrite Ore drop between 1 and2 Crystals

        );
        add(ModBlocks.SULFUR_PYRITE_ORE, LootTable.lootTable().withPool
                        (applyExplosionCondition(ModItems.PYRITE_CRYSTAL, LootPool.lootPool()
                                .setRolls(new UniformGenerator(new ConstantValue(1), new ConstantValue(1))) // primer
                                // chance de rolls, 1 de 1 para todos los items, si hay más tiene chances de droppear
                                // muchas más veces
                                // Es como -> Primero rolls de pool, cuantas veces va a droppear -> Luego chance de droppear
                                // el item en el .add(LootItem... -> Cuántos items de este droppeará
                                .add(LootItem.lootTableItem(Items.RAW_IRON)
                                        .when(LootItemRandomChanceCondition.randomChance(0.1f))
                                        .apply(SetItemCountFunction.setCount(new UniformGenerator(
                                                new ConstantValue(0),
                                                new ConstantValue(1))))))
                                .add(LootItem.lootTableItem(ModItems.PYRITE_CRYSTAL)
                                        .when(LootItemRandomChanceCondition.randomChance(0.9f))
                                        // CHANCES DE DROP, o sea hay 90% de prob de soltar el item, y luego la cantidad
                                        // aleatoria de drop de 1 a 2
                                        .apply(SetItemCountFunction.setCount(new UniformGenerator(
                                                new ConstantValue(1),
                                                new ConstantValue(2))))))// Make Pyrite Ore drop between 1 and2 Crystals
        );

        add(ModBlocks.CHRYSOCOLLAORE, LootTable.lootTable().withPool
                (applyExplosionCondition(ModItems.CHRYSOCOLLA, LootPool.lootPool()
                        .setRolls(new UniformGenerator(new ConstantValue(0), new ConstantValue(2)))
                        .add(LootItem.lootTableItem(ModItems.CHRYSOCOLLA)
                                .when(LootItemRandomChanceCondition.randomChance(0.9f))
                                .apply(SetItemCountFunction.setCount(new UniformGenerator(
                                        new ConstantValue(1),
                                        new ConstantValue(2)))))))
        );

        add(ModBlocks.ROCK_SALT, LootTable.lootTable().withPool
                (applyExplosionCondition(ModItems.HALITE, LootPool.lootPool()
                        .setRolls(new UniformGenerator(new ConstantValue(1), new ConstantValue(1)))
                        .add(LootItem.lootTableItem(ModItems.HALITE)
                                .when(LootItemRandomChanceCondition.randomChance(1.0f))
                                .apply(SetItemCountFunction.setCount(new UniformGenerator(
                                        new ConstantValue(1),
                                        new ConstantValue(2)))))))
        );

        add(ModBlocks.CITRINE_CLUSTER, LootTable.lootTable().withPool
                (applyExplosionCondition(ModItems.CITRINE_SHARD, LootPool.lootPool()
                        .setRolls(new UniformGenerator(new ConstantValue(1), new ConstantValue(1)))
                        .add(LootItem.lootTableItem(ModItems.CITRINE_SHARD)
                                .when(LootItemRandomChanceCondition.randomChance(1.0f))
                                .apply(SetItemCountFunction.setCount(new UniformGenerator(
                                        new ConstantValue(2),
                                        new ConstantValue(4)))))))
        );
        add(ModBlocks.ROSE_QUARTZ_CLUSTER, LootTable.lootTable().withPool
                (applyExplosionCondition(ModItems.ROSE_SHARD, LootPool.lootPool()
                        .setRolls(new UniformGenerator(new ConstantValue(1), new ConstantValue(1)))
                        .add(LootItem.lootTableItem(ModItems.ROSE_SHARD)
                                .when(LootItemRandomChanceCondition.randomChance(1.0f))
                                .apply(SetItemCountFunction.setCount(new UniformGenerator(
                                        new ConstantValue(4),
                                        new ConstantValue(4)))))))
        );

        add(ModBlocks.GALENA_ORE, LootTable.lootTable().withPool
                (applyExplosionCondition(ModItems.RAW_LEAD, LootPool.lootPool()
                        .setRolls(new ConstantValue((1.0F)))
                        .add(LootItem.lootTableItem(ModItems.RAW_LEAD)
                                .apply(SetItemCountFunction.setCount(new ConstantValue((1)))))))
        );
        add(ModBlocks.DEEPSLATE_GALENA, LootTable.lootTable().withPool
                (applyExplosionCondition(ModItems.RAW_LEAD, LootPool.lootPool()
                        .setRolls(new ConstantValue((1.0F)))
                        .add(LootItem.lootTableItem(ModItems.RAW_LEAD)
                                .apply(SetItemCountFunction.setCount(new ConstantValue((1)))))))
        );

    }

    @Override
    public void generate() {
    }
}