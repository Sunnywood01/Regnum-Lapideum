package com.regnum_lapideum.client;

import com.regnum_lapideum.effect.MineralEffects;
import com.regnum_lapideum.item.ModComponents;
import com.regnum_lapideum.tier.MineralSlots;
import net.fabricmc.fabric.api.client.item.v1.ItemTooltipCallback;
import net.minecraft.ChatFormatting;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.Identifier;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;

public class MineralTooltips {

    // Devuelve el texto del efecto de un mineral (o null si no tiene)
    private static Component efecto(String mineral) {
        // colorsitos wuuuuu y ps el registro de cada componente y su efecto en el tooltip
        if (mineral.equals(MineralEffects.ROSE_QUARTZ)) {return Component.literal("Faster Healing").withStyle(ChatFormatting.LIGHT_PURPLE);}
        if (mineral.equals(MineralEffects.CITRINE)) {return Component.literal("Stuns Attackers").withStyle(ChatFormatting.GOLD);}
        if (mineral.equals(MineralEffects.AMETHYST)) {return Component.literal("Repels Attackers").withStyle(ChatFormatting.DARK_PURPLE);}
        if (mineral.equals(MineralEffects.HALITE)) {return Component.literal("Restores Hunger").withStyle(ChatFormatting.RED);}
        if (mineral.equals(MineralEffects.SULFUR)) {return Component.literal("Confuses Attackers").withStyle(ChatFormatting.DARK_GREEN);}

        return null;
    }

    public static void register() {
        ItemTooltipCallback.EVENT.register((stack, context, tipo, lineas) -> {
            MineralSlots m = stack.getOrDefault(ModComponents.MINERALS, MineralSlots.EMPTY);if (m.minerals().isEmpty()) return;
            lineas.add(Component.empty());lineas.add(Component.literal("Minerals:").withStyle(ChatFormatting.GRAY));
            for (String mineral : m.minerals()) {
                // "minecraft:amethyst_shard" a "item.minecraft.amethyst_shard"
                Item item = BuiltInRegistries.ITEM.getValue(Identifier.parse(mineral));Component nombre = new ItemStack(item).getStyledHoverName();
                lineas.add(Component.literal(" ").append(nombre));
                Component desc = efecto(mineral);if (desc != null) {lineas.add(Component.literal("  ").append(desc));}
            }
        });
    }
}