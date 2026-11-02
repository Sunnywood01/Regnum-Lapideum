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

import java.util.List;

public class HorizontalSpikeFeature extends Feature<NoneFeatureConfiguration> {

    // bloques posibles (cada pico usa uno al azar)
    private static final List<BlockState> BLOCKS = List.of(
            Blocks.AMETHYST_BLOCK.defaultBlockState(),
            Blocks.SMOOTH_BASALT.defaultBlockState(),
            ModBlocks.CITRINE.defaultBlockState(),
            ModBlocks.ROSE_QUARTZ.defaultBlockState()
    );

    public HorizontalSpikeFeature() {super(NoneFeatureConfiguration.CODEC);}

    @Override
    public boolean place(FeaturePlaceContext<NoneFeatureConfiguration> context) {
        WorldGenLevel level = context.level();
        BlockPos origin = context.origin();
        RandomSource random = context.random();

        if (!level.isEmptyBlock(origin)) return false;

        // elige una dirección horizontal al azar y camina por el aire hasta tocar una pared
        Direction wall = Direction.Plane.HORIZONTAL.getRandomDirection(random);
        BlockPos pos = origin;
        int steps = 0;while (level.isEmptyBlock(pos.relative(wall)) && steps < 16) {pos = pos.relative(wall);steps++;}
        if (level.isEmptyBlock(pos.relative(wall))) return false; // checa q no hay pared cerca

        // el pico crece en sentido contrario a la pared
        Direction dir = wall.getOpposite();
        Direction side = dir.getClockWise(); // el otro eje horizontal, para el ancho
        // y finalmete comprueba que la base tenga espacio las celdas de un círculo de radio 2
        // que tengan aire delante y pared detrás (el círculo de radio 2 tiene 13 celdas)
        int valid = 0;
        for (int a = -2; a <= 2; a++) {for (int dy = -2; dy <= 2; dy++) {if (a * a + dy * dy > 4) continue;BlockPos p = pos.relative(side, a).above(dy);
                if (level.isEmptyBlock(p) && !level.isEmptyBlock(p.relative(wall))) valid++;}
        }
        if (valid < 10) return false;   // base demasiado angosta, no genera
        BlockState block = BLOCKS.get(random.nextInt(BLOCKS.size()));
        int length = 5 + random.nextInt(6); // largo 5 a 10
        int baseRadius = 3 + random.nextInt(2); // radio de la base 3 a 5

        for (int k = 0; k < length; k++) {
            float radius = baseRadius * (length - k) / (float) length; // baja hasta casi 0
            BlockPos center = pos.relative(dir, k);

            for (int a = -baseRadius; a <= baseRadius; a++) {
                for (int dy = -baseRadius; dy <= baseRadius; dy++) {
                    int dist = a * a + dy * dy;
                    if (dist > radius * radius) continue; // fuera del círculo
                    if (dist > (radius - 1) * (radius - 1)
                            && random.nextFloat() < 0.25f) continue; // borde irregular

                    BlockPos p = center.relative(side, a).above(dy);
                    // solo si está vacío y tiene algo detrás (hacia la pared) que lo sostenga
                    if (level.isEmptyBlock(p) && !level.isEmptyBlock(p.relative(wall))) {
                        level.setBlock(p, block, Block.UPDATE_CLIENTS);
                    }
                }
            }
        }
        return true;
    }
}