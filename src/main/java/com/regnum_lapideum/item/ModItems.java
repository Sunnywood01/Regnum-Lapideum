package com.regnum_lapideum.item;

import com.regnum_lapideum.RegnumLapideum;
import com.regnum_lapideum.block.ModBlocks;
import net.fabricmc.fabric.api.creativetab.v1.CreativeModeTabEvents;
import net.fabricmc.fabric.api.creativetab.v1.FabricCreativeModeTab;
import net.minecraft.core.Registry;
import net.minecraft.core.component.DataComponents;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.Identifier;
import net.minecraft.resources.ResourceKey;
import net.minecraft.world.item.*;
import net.minecraft.world.item.component.ItemLore;

import java.util.List;
import java.util.function.Function;

public class ModItems {
    public static Item register(ResourceKey<Item> itemKey, Function<Item.Properties, Item> itemFactory, Item.Properties
            settings) {

        Item item = itemFactory.apply(settings.setId(itemKey));

        Registry.register(BuiltInRegistries.ITEM, itemKey, item);

        return item;
    }

    public static final Item CHRYSOCOLLA = register(com.regnum_lapideum.item.ModItemsId.CHRYSOCOLLA,
            Item::new, new Item.Properties());


    public static final Item PYRITE_CRYSTAL = register(ModItemsId.PYRITE_CRYSTAL,
            Item::new, new Item.Properties());


    public static final Item CINNABAR_POWDER = register(ModItemsId.CINNABAR_POWDER,
            Item::new, new Item.Properties());

    public static final Item ROCK_SALT = register(ModItemsId.ROCK_SALT,
            Item::new, new Item.Properties());

    public static void initialize() {
        // Get the event for modifying entries in the ingredients group.
        // And register an event handler that adds our suspicious item to the ingredients group.
        // (lo cambié a natural blocks)

        CreativeModeTabEvents.modifyOutputEvent(CreativeModeTabs.NATURAL_BLOCKS).
                register((creativeTab)->creativeTab.accept(ModItems.CHRYSOCOLLA));
    }
    public static final ResourceKey<CreativeModeTab> CUSTOM_CREATIVE_TAB_KEY = ResourceKey.create(
		BuiltInRegistries.CREATIVE_MODE_TAB.key(), Identifier.fromNamespaceAndPath(RegnumLapideum.MOD_ID, "minerals_tab"));

    public static final CreativeModeTab CUSTOM_CREATIVE_TAB = FabricCreativeModeTab.builder()
		.icon(() -> new ItemStack(ModItems.PYRITE_CRYSTAL))
		.title(Component.translatable("mineralsTab.regnum_lapideum"))
		.displayItems((params, output) -> {

            // Items
			output.accept(ModItems.CHRYSOCOLLA);
            output.accept(ModItems.PYRITE_CRYSTAL);

			// Blocks
			output.accept(ModBlocks.CHRYSOCOLLAORE);
            output.accept(ModBlocks.BAUXITE);
            output.accept(ModBlocks.PYRITE_ORE);
		})

            .build();
}