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
            create("chrysocollaore");

    public static final BlockItemId BAUXITE =
        create("bauxite");

    public static final BlockItemId PYRITE_ORE =
            create("pyrite_ore");

    public static final BlockItemId ROCK_SALT =
            create("salt_ore");
}