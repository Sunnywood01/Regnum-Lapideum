package com.regnum_lapideum.client.datagen.tags;

import com.regnum_lapideum.RegnumLapideum;
import com.regnum_lapideum.block.ModBlockItemsId;
import com.regnum_lapideum.item.ModItemsId;
import com.regnum_lapideum.tag.ModBlockTags;
import net.fabricmc.fabric.api.datagen.v1.FabricPackOutput;
import net.fabricmc.fabric.api.datagen.v1.provider.FabricTagsProvider;
import net.minecraft.core.HolderLookup;
import net.minecraft.core.registries.Registries;
import net.minecraft.references.BlockItemIds;
import net.minecraft.references.ItemIds;
import net.minecraft.resources.Identifier;
import net.minecraft.tags.ItemTags;
import net.minecraft.tags.TagKey;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.Items;

import java.util.concurrent.CompletableFuture;

public class RegnumLapideumItemTagProvider extends FabricTagsProvider.ItemTagsProvider {
    public RegnumLapideumItemTagProvider (FabricPackOutput output, CompletableFuture<HolderLookup.Provider> registriesFuture) {
        super(output, registriesFuture);
    }

    public static final TagKey<Item>collected_minerals= TagKey.create(Registries.ITEM, Identifier.
            fromNamespaceAndPath(RegnumLapideum.MOD_ID,"collected_minerals"));

    public static final TagKey<Item>minerals= TagKey.create(Registries.ITEM, Identifier.
            fromNamespaceAndPath(RegnumLapideum.MOD_ID,"minerals"));
    public static final TagKey<Item>mineral_equipment= TagKey.create(Registries.ITEM, Identifier.
            fromNamespaceAndPath(RegnumLapideum.MOD_ID,"mineral_equipment"));

    public static final TagKey<Item>buddings= TagKey.create(Registries.ITEM, Identifier.
            fromNamespaceAndPath(RegnumLapideum.MOD_ID,"buddings"));

    public static final TagKey<Item>refined_metal= TagKey.create(Registries.ITEM, Identifier.
            fromNamespaceAndPath(RegnumLapideum.MOD_ID,"refined_metal"));
    @Override
    protected void addTags(HolderLookup.Provider wrapperLookup) {
        builder(collected_minerals)

                .add(ItemIds.RAW_COPPER)
                .add(ItemIds.RAW_GOLD)
                .add(ItemIds.RAW_IRON)

                .add(BlockItemIds.ICE)
                .add(BlockItemIds.PACKED_ICE)
                .add(BlockItemIds.BLUE_ICE)

                .add(ModItemsId.CHRYSOCOLLA)
                .add(ModItemsId.PYRITE_CRYSTAL)
                .add(ModItemsId.CITRINE_SHARD)
                .add(ModItemsId.ROSE_SHARD)
                .add(ModItemsId.CINNABAR_POWDER)
                .add(ModItemsId.HALITE)
                .add(ModItemsId.SULPHUR_CRYSTAL)

                .addOptionalTag(ItemTags.IRON_ORES)

                .add(ModBlockItemsId.PYRITE_ORE)
                .add(ModBlockItemsId.CHRYSOCOLLAORE)
                .add(ModBlockItemsId.BAUXITE)

                .forceAddTag(ItemTags.TRIM_MATERIALS)
                .setReplace(true);

        builder(buddings)
                .add(BlockItemIds.BUDDING_AMETHYST)
                .add(ModBlockItemsId.BUDDING_ROSE)
                .add(ModBlockItemsId.BUDDING_CITRINE);

        builder(minerals)
                .add(ModItemsId.CITRINE_SHARD)
                .add(ModItemsId.ROSE_SHARD)
                .add(ItemIds.AMETHYST_SHARD)
                .add(ModItemsId.HALITE)
                .add(ModItemsId.SULPHUR_CRYSTAL)
                .add(ModItemsId.PYRITE_CRYSTAL)
                .add(ModItemsId.OPAL)
                .add(ItemIds.DIAMOND)
                .add(ItemIds.EMERALD)
                .add(ItemIds.LAPIS_LAZULI)
                .add(BlockItemIds.REDSTONE_DUST)
                .add(ItemIds.QUARTZ);

        builder(mineral_equipment)
                .forceAddTag(ItemTags.HEAD_ARMOR)
                .forceAddTag(ItemTags.CHEST_ARMOR)
                .forceAddTag(ItemTags.LEG_ARMOR)
                .forceAddTag(ItemTags.FOOT_ARMOR);

        builder(refined_metal)
                .add(ItemIds.IRON_INGOT)
                .add(ItemIds.GOLD_INGOT)
                .add(ItemIds.COPPER_INGOT)
                .add(ModItemsId.ALUMINUM_INGOT);

    }
}