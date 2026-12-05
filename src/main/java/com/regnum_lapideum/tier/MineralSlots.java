package com.regnum_lapideum.tier;

import com.mojang.serialization.Codec;
import net.minecraft.world.item.ItemStack;

import java.util.List;
import java.util.Map;


public record MineralSlots(List<String> minerals) {
    public static final MineralSlots EMPTY = new MineralSlots(List.of());

    public static final Codec<MineralSlots>CODEC=Codec.STRING.listOf().xmap(MineralSlots::new, MineralSlots::minerals);

    private static final Map<String, Integer> COSTOS = Map.of( // para no depender de las rarezas aqui metere cada mineral xd
            "regnum_lapideum:sulfur_crystal", 2,
            "minecraft:emerald", 2,
            "regnum_lapideum:opal", 3,
            "regnum_lapideum:rose_quartz_shard", 2,
            "minecraft:diamond", 3

    );
    public static int cost(String id) {return COSTOS.getOrDefault(id, 1); } // con esto hago q cualquier cosa
    // no registarada sea 1
}