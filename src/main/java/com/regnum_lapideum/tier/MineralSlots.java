package com.regnum_lapideum.tier;

import com.mojang.serialization.Codec;
import net.minecraft.world.item.ItemStack;

import java.util.List;

import static net.minecraft.world.item.Rarity.UNCOMMON;

public record MineralSlots(List<String> minerals) {
    public static final MineralSlots EMPTY = new MineralSlots(List.of());

    public static final Codec<MineralSlots>CODEC=Codec.STRING.listOf().xmap(MineralSlots::new, MineralSlots::minerals);

    // Cuántos slots ocupa un mineral según su rareza y usando la de mc par ahorrarme chamba DX
    public static int cost(ItemStack mineral) {return switch (mineral.getRarity()) {
            case COMMON -> 1;
            case UNCOMMON -> 2;
            default -> 3; // para RARO o más pero no creo usar EPIC
        };
    }
}