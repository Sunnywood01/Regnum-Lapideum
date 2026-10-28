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
    public RegnumLapideumEntityLootTableProvider(FabricPackOutput output, CompletableFuture<HolderLookup.Provider> registryLookup) {
        super(output,registryLookup, LootContextParamSets.ENTITY);
    }
    @Override
    public void generate(BiConsumer<ResourceKey<LootTable>,LootTable.Builder> consumer) {
        consumer.accept(SILI_CATO_LOOT, LootTable.lootTable()
                .withPool(LootPool.lootPool().setRolls(ConstantValue.exactly(1.0F))
                        .add(LootItem.lootTableItem(Items.AMETHYST_SHARD)
                                .when(LootItemRandomChanceCondition.randomChance(0.7f))
                                .apply(SetItemCountFunction.setCount(new UniformGenerator(
                                        new ConstantValue(2),
                                        new ConstantValue(3)))))
                        .add(LootItem.lootTableItem(ModItems.CITRINE_SHARD)
                        .when(LootItemRandomChanceCondition.randomChance(0.7f))
                        // CHANCES DE DROP, o sea hay 90% de prob de soltar el item, y luego la cantidad
                        // aleatoria de drop de 1 a 2
                        .apply(SetItemCountFunction.setCount(new UniformGenerator(
                                new ConstantValue(1),
                                new ConstantValue(2)))))
                        .add(LootItem.lootTableItem(ModItems.ROSE_SHARD)
                        .when(LootItemRandomChanceCondition.randomChance(0.5f))
                        // CHANCES DE DROP, o sea hay 90% de prob de soltar el item, y luego la cantidad
                        // aleatoria de drop de 1 a 2
                        .apply(SetItemCountFunction.setCount(new UniformGenerator(
                                new ConstantValue(1),
                                new ConstantValue(2)))))));
    }
}
