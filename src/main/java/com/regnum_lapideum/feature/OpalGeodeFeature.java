package com.regnum_lapideum.feature;

import com.regnum_lapideum.block.ModBlocks;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.util.RandomSource;
import net.minecraft.world.level.WorldGenLevel;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.levelgen.feature.Feature;
import net.minecraft.world.level.levelgen.feature.FeaturePlaceContext;
import net.minecraft.world.level.levelgen.feature.configurations.NoneFeatureConfiguration;

// jeje like muy duro elcopy paste
public class OpalGeodeFeature extends Feature<NoneFeatureConfiguration> {

    private static final BlockState OUTER = Blocks.SMOOTH_BASALT.defaultBlockState();
    private static final BlockState CALCITE = Blocks.CALCITE.defaultBlockState();
    private static final BlockState INNER = ModBlocks.OPAL_BLOCK.defaultBlockState();
    private static final BlockState AIR = Blocks.AIR.defaultBlockState();

    // distancias al cuadrado desde el centro y cada una marca hasta dónde llega una capa
    private static final int AIR_MAX = 1; // interior hueco
    private static final int INNER_MAX = 4; // el opal
    private static final int CALCITE_MAX = 10;
    private static final int OUTER_MAX = 18;
    private static final int R = 4; // mitad del cubo que se recorre siendo
    // la raíz de OUTER_MAX, hacia arriba

    public OpalGeodeFeature() {
        super(NoneFeatureConfiguration.CODEC);
    }

    @Override
    public boolean place(FeaturePlaceContext<NoneFeatureConfiguration> context) {
        WorldGenLevel level = context.level(); BlockPos origin = context.origin(); RandomSource random = context.random(); if (!level.isEmptyBlock(origin)) return false;
        // busca una superficie (suelo techo o pared) en una dirección al azar
        Direction toward = Direction.getRandom(random);
        BlockPos pos = origin; int steps = 0;
        while (level.isEmptyBlock(pos.relative(toward)) && steps < 16) {pos = pos.relative(toward); steps++;}
        if (level.isEmptyBlock(pos.relative(toward))) return false; // si no hay superficie cerca
         // el centro queda 2 bloques dentro de la superficie y asi la geoda sobresale como un montículo
        BlockPos center = pos.relative(toward, 2);

        for (int dx = -R; dx <= R; dx++) { for (int dy = -R; dy <= R; dy++) { for (int dz = -R; dz <= R; dz++) { int dist = dx * dx + dy * dy + dz * dz; if (dist > OUTER_MAX) continue;BlockState state;
                    if (dist > CALCITE_MAX) state = OUTER; else if (dist > INNER_MAX) state = CALCITE; else if (dist > AIR_MAX) state = INNER; else state = AIR;
                    level.setBlock(center.offset(dx, dy, dz), state, Block.UPDATE_CLIENTS);
        }}} return true;
    }
}