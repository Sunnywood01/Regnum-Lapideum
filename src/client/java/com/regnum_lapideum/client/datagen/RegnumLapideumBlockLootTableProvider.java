package com.regnum_lapideum.client.datagen;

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
    protected RegnumLapideumBlockLootTableProvider(FabricPackOutput dataOutput,
                                                   CompletableFuture<HolderLookup.Provider> registryLookup) {

        super(dataOutput, registryLookup);

        // Make condensed dirt drop its block item.
        // Also adds the condition that it survives the explosion that broke it, if applicable,
        dropSelf(ModBlocks.BAUXITE);
        dropSelf(ModBlocks.CHRYSOCOLLAORE);
        dropSelf(ModBlocks.PYRITE_ORE);

        // Make Chrysocolla Ore drop themselves with silk touch only
        dropWhenSilkTouch(ModBlocks.CHRYSOCOLLAORE);
        dropWhenSilkTouch(ModBlocks.PYRITE_ORE);

        // Make Pyrite Ore drop between 1 and 3 Crystals
        add(ModBlocks.PYRITE_ORE, LootTable.lootTable().withPool
                (applyExplosionCondition(ModItems.PYRITE_CRYSTAL, LootPool.lootPool()
                        .setRolls(new UniformGenerator(new ConstantValue(1), new ConstantValue(1)))
                        .add(LootItem.lootTableItem(Items.RAW_IRON)
                                .when(LootItemRandomChanceCondition.randomChance(0.1f))
                                .apply(SetItemCountFunction.setCount(new UniformGenerator(
                                new ConstantValue(0),
                                new ConstantValue(1))))))
                        .add(LootItem.lootTableItem(ModItems.PYRITE_CRYSTAL)
                                .when(LootItemRandomChanceCondition.randomChance(0.9f))
                                .apply(SetItemCountFunction.setCount(new UniformGenerator(
                                        new ConstantValue(1),
                                        new ConstantValue(2))))))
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
    }

    @Override
    public void generate() {
    }
}