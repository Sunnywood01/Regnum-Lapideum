package com.regnum_lapideum.hammer;

import com.regnum_lapideum.item.ModItems;
import net.fabricmc.fabric.api.loot.v3.LootTableEvents;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.storage.loot.parameters.LootContextParams;

public class HammerBreaking {
    public static void initialize() {

        LootTableEvents.MODIFY_DROPS.register
                ((holder, context, drops) -> {
                    var tool = context.getOptionalParameter(LootContextParams.TOOL);
                    if (tool == null) {return;} // TE QUEDASTE UNA HORA PARA ENTERARTE Q ERA "params" Y NO "parameters"
                    // Recierda eso waza

                    var blockState = context.getOptionalParameter(LootContextParams.BLOCK_STATE);
                    if (blockState == null) {return;}
                    if (blockState.is(Blocks.SULFUR)) {
                        drops.clear();
                        drops.add(new ItemStack(ModItems.SULPHUR_CRYSTAL));return;}
                    // registro de sulfur, RECUERDA SIEMPRE LLAMARLO SULFUR PQ FOKIN MOJANG CREE Q ES MEJOR SULFUR
                    // QUE SULPHUR, MALDITOZ, pero aja luego busca meter GAMBLING AYSHI, probabilidades and such

                    if (blockState.is(Blocks.CINNABAR)) {
                        drops.clear();
                        drops.add(new ItemStack(ModItems.CINNABAR_POWDER));}
                    // Misma wea con el cinabrio

                    if (!tool.is(ModItems.ROCK_HAMMER)) {return;}
                    // Aquí pondré la detección de bloques.
                }
        );
    }
}
