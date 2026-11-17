package com.regnum_lapideum.client.datagen.loottable;

import com.regnum_lapideum.RegnumLapideum;
import com.regnum_lapideum.item.ModItems;
import net.fabricmc.fabric.api.datagen.v1.FabricPackOutput;
import net.fabricmc.fabric.api.datagen.v1.provider.SimpleFabricLootTableSubProvider;
import net.minecraft.core.HolderLookup;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.ResourceKey;
import net.minecraft.world.item.Items;
import net.minecraft.world.level.storage.loot.LootPool;
import net.minecraft.world.level.storage.loot.LootTable;
import net.minecraft.world.level.storage.loot.entries.LootItem;
import net.minecraft.world.level.storage.loot.functions.SetItemCountFunction;
import net.minecraft.world.level.storage.loot.parameters.LootContextParamSets;
import net.minecraft.world.level.storage.loot.predicates.LootItemRandomChanceCondition;
import net.minecraft.world.level.storage.loot.providers.number.ConstantValue;
import net.minecraft.world.level.storage.loot.providers.number.UniformGenerator;

import java.util.concurrent.CompletableFuture;
import java.util.function.BiConsumer;

public class RegnumLapideumEntityLootTableProvider extends SimpleFabricLootTableSubProvider {
    public static final ResourceKey<LootTable> SILI_CATO_LOOT = ResourceKey.create
            (Registries.LOOT_TABLE, RegnumLapideum.id("entities/sili_cato"));

    public static final ResourceKey<LootTable> BORE_LOOT = ResourceKey.create
            (Registries.LOOT_TABLE, RegnumLapideum.id("entities/bore"));

    public RegnumLapideumEntityLootTableProvider(FabricPackOutput output, CompletableFuture<HolderLookup.Provider> registryLookup) {
        super(output,registryLookup, LootContextParamSets.ENTITY);
    }
    @Override
    public void generate(BiConsumer<ResourceKey<LootTable>,LootTable.Builder> consumer) {
        consumer.accept(SILI_CATO_LOOT, LootTable.lootTable()
                .withPool(LootPool.lootPool().setRolls(ConstantValue.exactly(1.0F))
                        .when(LootItemRandomChanceCondition.randomChance(0.7f))
                        .add(LootItem.lootTableItem(Items.AMETHYST_SHARD)
                                .apply(SetItemCountFunction.setCount(UniformGenerator.between(2.0F, 3.0F)))))
                .withPool(LootPool.lootPool().setRolls(ConstantValue.exactly(1.0F))
                        .when(LootItemRandomChanceCondition.randomChance(0.7f))
                        .add(LootItem.lootTableItem(ModItems.CITRINE_SHARD)
                                .apply(SetItemCountFunction.setCount(UniformGenerator.between(1.0F, 2.0F)))))
                .withPool(LootPool.lootPool().setRolls(ConstantValue.exactly(1.0F))
                        .when(LootItemRandomChanceCondition.randomChance(0.5f))
                        .add(LootItem.lootTableItem(ModItems.ROSE_SHARD)
                                .apply(SetItemCountFunction.setCount(UniformGenerator.between(1.0F, 2.0F))))));

        consumer.accept(BORE_LOOT, LootTable.lootTable()
                .withPool(LootPool.lootPool().setRolls(ConstantValue.exactly(1.0F))
                        .add(LootItem.lootTableItem(ModItems.BORE_ROD)
                                .when(LootItemRandomChanceCondition.randomChance(1.0f))
                                .apply(SetItemCountFunction.setCount(new UniformGenerator(
                                        new ConstantValue(0),
                                        new ConstantValue(1)))))));
    }
}
