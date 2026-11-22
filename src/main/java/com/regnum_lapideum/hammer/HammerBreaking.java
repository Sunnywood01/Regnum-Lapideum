package com.regnum_lapideum.hammer;

import com.regnum_lapideum.block.ModBlocks;
import com.regnum_lapideum.item.ModItems;
import net.fabricmc.fabric.api.loot.v3.LootTableEvents;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.storage.loot.parameters.LootContextParams;

public class HammerBreaking {
    public static void initialize() {

        LootTableEvents.MODIFY_DROPS.register
                ((holder, context, drops) -> {


                    var tool = context.getOptionalParameter(LootContextParams.TOOL);
                    if (tool == null) {return;} // TE QUEDASTE UNA HORA PARA ENTERARTE Q ERA "params" Y NO "parameters"
                    // Recierda eso waza

                    if (!tool.is(ModItems.ROCK_HAMMER)) {return;}
                    // Aquí pondré la detección de bloques rotos con rock hammer
                    var random = context.getRandom(); // meto estoo para q sean random o probabilidad random

                    var blockState = context.getOptionalParameter(LootContextParams.BLOCK_STATE);
                    if (blockState == null) {return;}
                    if (blockState.is(Blocks.SULFUR)) {
                        drops.clear();
                        if (random.nextFloat() < 0.90F) {
                            drops.add(new ItemStack(ModItems.SULPHUR_POWDER,
                                    random.nextIntBetweenInclusive(1, 3)));
                        }
                        if (random.nextFloat() < 0.20F) {
                            drops.add(new ItemStack(ModItems.SULPHUR_CRYSTAL, 1));
                        } // Este es la cantidad random, el primer
                        //numero es el porcentaje y este segundo es cuánto suelta
                    // registro de sulfur, RECUERDA SIEMPRE LLAMARLO SULFUR PQ FOKIN MOJANG CREE Q ES MEJOR SULFUR
                    // QUE SULPHUR, MALDITOZ, pero aja luego busca meter GAMBLING AYSHI, probabilidades and such
                    }
                    if (blockState.is(Blocks.CINNABAR)) {
                        drops.clear();
                        if (random.nextFloat() < 0.85F) {drops.add(new ItemStack(ModItems.CINNABAR_POWDER,
                                random.nextIntBetweenInclusive(1, 3)));}
                    // Misma wea con el cinabrio
                    }

                    if (blockState.is(ModBlocks.OPAL_BLOCK)) {
                        drops.clear();
                        if (random.nextFloat() < 1F) {drops.add(new ItemStack(ModItems.OPAL,
                                random.nextIntBetweenInclusive(1, 3)));}
                    }

                    if (blockState.is(Blocks.AMETHYST_BLOCK)) {
                        drops.clear();
                        if (random.nextFloat() < 1F) {drops.add(new ItemStack(Items.AMETHYST_SHARD,
                                random.nextIntBetweenInclusive(1, 4)));}
                    }

                    if (blockState.is(ModBlocks.CITRINE)) {
                        drops.clear();
                        if (random.nextFloat() < 1F) {drops.add(new ItemStack(ModItems.CITRINE_SHARD,
                                random.nextIntBetweenInclusive(1, 4)));}
                    }

                    if (blockState.is(ModBlocks.ROSE_QUARTZ)) {
                        drops.clear();
                        if (random.nextFloat() < 1F) {drops.add(new ItemStack(ModItems.ROSE_SHARD,
                                random.nextIntBetweenInclusive(1, 4)));}
                    }

                    if (blockState.is(Blocks.SMOOTH_BASALT)) {
                        drops.clear();
                        if (random.nextFloat() < 0.1F) {
                            int pick = random.nextInt(3);
                            Block geode = pick == 0 ? ModBlocks.MINI_GEODE
                                    : pick == 1 ? ModBlocks.MINI_GEODE_C
                                    : ModBlocks.MINI_GEODE_R;
                            drops.add(new ItemStack(geode));
                        }
                    }
                }
        );
    }
}