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

    public static final BlockItemId CHRYSOCOLLAORE =
            create("chrysocollaore");
}