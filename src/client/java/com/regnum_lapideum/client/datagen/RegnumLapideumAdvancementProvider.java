package com.regnum_lapideum.client.datagen;

import com.regnum_lapideum.RegnumLapideum;
import com.regnum_lapideum.block.ModBlocks;
import com.regnum_lapideum.item.ModItems;
import net.fabricmc.fabric.api.datagen.v1.FabricPackOutput;
import net.fabricmc.fabric.api.datagen.v1.provider.FabricAdvancementProvider;
import net.minecraft.advancements.Advancement;
import net.minecraft.advancements.AdvancementHolder;
import net.minecraft.advancements.AdvancementType;
import net.minecraft.advancements.predicates.ItemPredicate;
import net.minecraft.advancements.triggers.InventoryChangeTrigger;
import net.minecraft.core.HolderGetter;
import net.minecraft.core.HolderLookup;
import net.minecraft.core.registries.Registries;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.Identifier;
import net.minecraft.world.item.Item;

import java.util.concurrent.CompletableFuture;
import java.util.function.Consumer;

import static com.regnum_lapideum.client.datagen.tags.RegnumLapideumItemTagProvider.collected_minerals;
import static com.regnum_lapideum.client.datagen.tags.RegnumLapideumItemTagProvider.refined_metal;

public class RegnumLapideumAdvancementProvider extends FabricAdvancementProvider {
    protected RegnumLapideumAdvancementProvider (FabricPackOutput output, CompletableFuture<HolderLookup.Provider>
            registryLookup) {
        super(output, registryLookup);
    }

    @Override
    public void generateAdvancement(HolderLookup.Provider wrapperLookup, Consumer<AdvancementHolder> consumer) {

        // Esto sirve para registrar tags y poder usarlo para logros y eso
        HolderGetter<Item> itemLookup = wrapperLookup.lookupOrThrow(Registries.ITEM);
        ItemPredicate.Builder.item()
                .of(itemLookup, collected_minerals)
                .of(itemLookup, refined_metal)
                .build();

        // ====== Parent logro inicia ======
        AdvancementHolder getMineral = Advancement.Builder.advancement()
                .display(
                        ModBlocks.PYRITE_ORE, // The display icon
                        Component.literal("The Kingdom of Minerals"), // The title
                        Component.literal("Get your first mineral"), // The description
                        // Background image for the tab in the advancements page, if this is a root advancement
                        // (has no parent)
                        Identifier.withDefaultNamespace("gui/advancements/backgrounds/stone"),
                        AdvancementType.TASK, // TASK, CHALLENGE, or GOAL
                        true, // Show the toast when completing it
                        true, // Announce it to chat
                        false // Hide it in the advancement tab until it's achieved
                )
                // "got_mineral" is the name referenced by other advancements when they want to have "requirements."
                .addCriterion(
                        "got_mineral",
                        InventoryChangeTrigger.TriggerInstance.hasItems(
                                ItemPredicate.Builder.item()
                                        .of(itemLookup, collected_minerals)
                                        .build()
                        )
                )
                // Give the advancement an id
                .save(consumer, Identifier.fromNamespaceAndPath(RegnumLapideum.MOD_ID, "get_mineral"));
        // ====== Parent logro termina ======

        AdvancementHolder smeltMetal = Advancement.Builder.advancement()
                .parent(getMineral)
                .display(
                        ModItems.ALUMINUM_INGOT,
                        Component.literal("The Greatest Earthbender in the World!"), // Sí, es envidia de no poder
                        //usar "That's rough buddy" para un logro </3
                        Component.literal("Smelt metal from the earth"),
                        null,
                        AdvancementType.TASK,
                        true, true, false
                )
                .addCriterion(
                        "got_refined_metal",
                        InventoryChangeTrigger.TriggerInstance.hasItems(
                                ItemPredicate.Builder.item()
                                        .of(itemLookup, refined_metal)
                                        .build()
                        )
                )
                .save(
                        consumer,
                        Identifier.fromNamespaceAndPath(
                                RegnumLapideum.MOD_ID,
                                "refine_metal"
                        )
                );
    }
}
