package com.regnum_lapideum.feature;

import com.regnum_lapideum.block.ModBlocks;
import com.regnum_lapideum.entity.SiliCatoEntity;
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

public class HalfGeodeCitrineFeature extends Feature<NoneFeatureConfiguration> {

    private static final BlockState OUTER = Blocks.SMOOTH_BASALT.defaultBlockState();
    private static final BlockState CALCITE = Blocks.CALCITE.defaultBlockState();
    private static final BlockState BUDDING = ModBlocks.BUDDING_CITRINE.defaultBlockState();
    private static final BlockState AIR = Blocks.AIR.defaultBlockState();

    // capa de cristal (uno al azar por bloque)
    private static final List<BlockState> CRYSTALS = List.of(
            ModBlocks.CITRINE.defaultBlockState()
    );

    public HalfGeodeCitrineFeature() {super(NoneFeatureConfiguration.CODEC);}

    @Override
    public boolean place(FeaturePlaceContext<NoneFeatureConfiguration> context) {
        WorldGenLevel level = context.level();
        BlockPos origin = context.origin();
        RandomSource random = context.random();

        if (!level.isEmptyBlock(origin)) return false;

        // elige suelo o techo y busca esa superficie en el aire
        Direction toward = random.nextBoolean() ? Direction.DOWN : Direction.UP;
        BlockPos pos = origin;int steps = 0;while (level.isEmptyBlock(pos.relative(toward)) && steps < 16) {pos = pos.relative(toward);steps++;}
        if (level.isEmptyBlock(pos.relative(toward))) return false;   // no hay superficie cerca

        int radius = 5 + random.nextInt(3);   // 5 a 8
        int s = toward.getStepY();            // -1 suelo, +1 techo
        // esto hace q el centro queda un poco hundido, para q la geoda esté incrustada en la superficie
        int sink = 1;   // 1 = borde a ras de la superficie, 0 = borde un bloque por encima, negativo = más sobresaliente
        BlockPos center = pos.relative(toward, sink);

        for (int dx = -radius; dx <= radius; dx++) {
            for (int dy = -radius; dy <= radius; dy++) {
                if (dy * s < 0) continue;   // descarta la mitad de la esfera que da al aire
                for (int dz = -radius; dz <= radius; dz++) {
                    int dist = dx * dx + dy * dy + dz * dz;
                    if (dist > radius * radius) continue;

                    BlockPos p = center.offset(dx, dy, dz);
                    if (dist >= (radius - 1) * (radius - 1)) {
                        level.setBlock(p, OUTER, Block.UPDATE_CLIENTS);                  // basalto
                    } else if (dist >= (radius - 2) * (radius - 2)) {
                        level.setBlock(p, CALCITE, Block.UPDATE_CLIENTS);                // calcita
                    } else if (dist >= (radius - 3) * (radius - 3)) {
                        BlockState crystal = random.nextFloat() < 0.15f
                                ? BUDDING
                                : CRYSTALS.get(random.nextInt(CRYSTALS.size()));
                        level.setBlock(p, crystal, Block.UPDATE_CLIENTS);                // cristal
                    } else {
                        level.setBlock(p, AIR, Block.UPDATE_CLIENTS);                    // interior hueco
                    }
                }
            }
        }
        if (random.nextFloat() < 0.3F) {SiliCatoEntity.spawnNear(level, origin, random);}
        return true;
    }
}