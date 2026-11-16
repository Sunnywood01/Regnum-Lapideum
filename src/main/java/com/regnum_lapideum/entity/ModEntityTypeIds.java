package com.regnum_lapideum.entity;

import com.regnum_lapideum.RegnumLapideum;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.Identifier;
import net.minecraft.resources.ResourceKey;
import net.minecraft.world.entity.EntityType;

public class ModEntityTypeIds {
    public static ResourceKey<EntityType<?>> create(String name) {
        return ResourceKey.create(Registries.ENTITY_TYPE, Identifier.fromNamespaceAndPath(RegnumLapideum.MOD_ID, name));

    } // aqui se crean los tupos de entidades dependeindo del objeto q se registre, es igual q el ModItemsId, o bno funciona igual que esa clase
    public static ResourceKey<EntityType<?>> IRON_BALL = create("iron_ball"); // Aqui se registra el IRON_BALL, checa IronBallEntity

    public static ResourceKey<EntityType<?>> SILI_CATO = create("sili_cato");

    public static ResourceKey<EntityType<?>> BORE = create("bore");

    public static ResourceKey<EntityType<?>> ROCK = create("rock");
}