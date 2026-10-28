package com.regnum_lapideum.feature;

import com.regnum_lapideum.block.ModBlocks;
import com.regnum_lapideum.entity.SiliCatoEntity;
import net.minecraft.commands.arguments.blocks.BlockStateArgument;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.util.RandomSource;
import net.minecraft.world.level.WorldGenLevel;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.PumpkinBlock;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.levelgen.feature.Feature;
import net.minecraft.world.level.levelgen.feature.FeaturePlaceContext;
import net.minecraft.world.level.levelgen.feature.configurations.NoneFeatureConfiguration;

import java.util.List;
import java.util.Set;

public class SilicateColumnFeature extends Feature<NoneFeatureConfiguration> {

        // bloques posibles (cada pico usa uno al azar)
        private static final List<BlockState> BLOCKS = List.of(
                Blocks.AMETHYST_BLOCK.defaultBlockState(),
                Blocks.SMOOTH_BASALT.defaultBlockState(),
                ModBlocks.CITRINE.defaultBlockState(),
                ModBlocks.ROSE_QUARTZ.defaultBlockState()
        );

        public SilicateColumnFeature() {super(NoneFeatureConfiguration.CODEC);}

        @Override
        public boolean place(FeaturePlaceContext<NoneFeatureConfiguration> context) {
            WorldGenLevel level = context.level();BlockPos origin = context.origin();RandomSource random = context.random();
            if (!level.isEmptyBlock(origin)) return false;
            // techo arriba = cuelgabajo, suelo abajo = crece pa arriba
            Direction dir;
            if (!level.isEmptyBlock(origin.above())) {dir = Direction.DOWN;}
            else if (!level.isEmptyBlock(origin.below())) {dir = Direction.UP;}
            else {return false;}Direction back = dir.getOpposite();

            BlockState block = BLOCKS.get(random.nextInt(BLOCKS.size()));
            int height = 5 + random.nextInt(8);      // altura 5 a 12
            int baseRadius = 2 + random.nextInt(3);  // radio de la base 2 a 4
            // tood esto al azar waza

            for (int k = 0; k < height; k++) {float radius = baseRadius * (height - k) / (float) height; // baja hasta casi 0
                BlockPos center = origin.relative(dir, k);

                for (int dx = -baseRadius; dx <= baseRadius; dx++) {for (int dz = -baseRadius; dz <= baseRadius; dz++) {
                        int dist = dx * dx + dz * dz; if (dist > radius * radius) continue;// fuera del círculo
                        if (dist>(radius-1)*(radius-1) && random.nextFloat() < 0.25f) continue;// borde irregular

                        BlockPos pos = center.offset(dx, 0, dz);if (level.isEmptyBlock(pos) && !level.isEmptyBlock(pos.relative(back))) {level.setBlock
                                (pos, block, Block.UPDATE_CLIENTS);
                        }
                    }
                }
            }if (random.nextFloat() < 0.3F) {
                SiliCatoEntity.spawnNear(level, origin, random);}
            return true;
        }
    }
