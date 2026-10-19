package com.regnum_lapideum.block;

import com.regnum_lapideum.RegnumLapideum;
import net.minecraft.references.BlockItemId;
import net.minecraft.resources.Identifier;

public class ModBlockItemsId {

    private static BlockItemId create(String name) {
        Identifier id = Identifier.fromNamespaceAndPath(
                RegnumLapideum.MOD_ID,
                name
        );

        return BlockItemId.create(id, id);
    }
     // mismo q items ids, registras aqui los bloques, SIEMPRE RECUERDA AÑADIRLOS A LA TAB DE CREATIVO
    public static final BlockItemId CHRYSOCOLLAORE =
            create("chrysocolla_ore");

    // OH
    public static final BlockItemId BAUXITE =
        create("bauxite");

    //azufre
    public static final BlockItemId PYRITE_ORE =
            create("pyrite_ore");
    public static final BlockItemId GALENA_ORE =
            create("galena_ore");
    public static final BlockItemId STIBNITE =
            create("stibnite");

    //sales
    public static final BlockItemId ROCK_SALT =
            create("halite_ore");

    // silicatos
    public static final BlockItemId CITRINE =
            create("citrine");
    public static final BlockItemId CITRINE_CLUSTER =
            create("citrine_cluster");
}