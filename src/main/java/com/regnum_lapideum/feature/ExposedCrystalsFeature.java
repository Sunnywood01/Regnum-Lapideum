package com.regnum_lapideum.feature;

import com.regnum_lapideum.block.ModBlocks;
import com.regnum_lapideum.entity.SiliCatoEntity;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.tags.BlockTags;
import net.minecraft.util.RandomSource;
import net.minecraft.world.level.WorldGenLevel;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.levelgen.feature.Feature;
import net.minecraft.world.level.levelgen.feature.FeaturePlaceContext;
import net.minecraft.world.level.levelgen.feature.configurations.NoneFeatureConfiguration;

import java.util.List;

public class ExposedCrystalsFeature extends Feature<NoneFeatureConfiguration> {

    // bloques de cristal que pueden aparecer (cada uno al azar
    private static final List<BlockState> CRYSTALS = List.of(
            Blocks.AMETHYST_BLOCK.defaultBlockState(),
            ModBlocks.CITRINE.defaultBlockState(),
            ModBlocks.ROSE_QUARTZ.defaultBlockState(),
            Blocks.CALCITE.defaultBlockState()
            // recuerda añadir el resto
    );

    public ExposedCrystalsFeature() {
        super(NoneFeatureConfiguration.CODEC);
    }

    @Override
    public boolean place(FeaturePlaceContext<NoneFeatureConfiguration> context) {WorldGenLevel level = context.level();BlockPos origin = context.origin();RandomSource random = context.random();

        // un solo tipo de cristal por parche, asi se ve uniforme
        BlockState crystal = CRYSTALS.get(random.nextInt(CRYSTALS.size()));

        // busca una semilla un bloque reemplazable que toque el aire
        BlockPos seed = null; for (int i = 0; i < 30 && seed == null; i++) {BlockPos p = origin.offset(
                    random.nextInt(7) - 3,
                    random.nextInt(7) - 3,
                    random.nextInt(7) - 3);
            if (canReplace(level, p)) seed = p;}if (seed == null) return false;

        //  se rellena un parche redondo alrededor de la semilla
        int radius = 2 + random.nextInt(2);   // 2a 3
        int placed = 0;for (int dx = -radius; dx <= radius; dx++) {for (int dy = -radius; dy <= radius; dy++) {for (int dz = -radius; dz <= radius; dz++) {if (dx * dx + dy * dy + dz * dz > radius * radius) continue;
                    if (random.nextFloat() < 0.0f) continue;   // bordes irregulares cpmo siempre
                    BlockPos p = seed.offset(dx, dy, dz);if (canReplace(level, p)) {level.setBlock(p, crystal, Block.UPDATE_CLIENTS);placed++;}}}}if (placed > 0 && random.nextFloat() < 0.2F) {for (Direction dir : Direction.values()) {BlockPos airPos = seed.relative(dir);
                        if (level.isEmptyBlock(airPos)) {SiliCatoEntity.spawnNear(level, airPos, random);break;}}}return placed > 0; // aqui arriba en el random.netFloat se puede cambiar el 0.xf para la prob de q salga un sili cato, waazajjjj ya son las 2 am ayyyyyyyyyyyyyy


    }

    // roca normal o el basalto y  con aire en alguna cara
    private static boolean canReplace(WorldGenLevel level, BlockPos pos) {
        BlockState state = level.getBlockState(pos);if (!state.is(BlockTags.BASE_STONE_OVERWORLD) && !state.is(Blocks.SMOOTH_BASALT)) return false;for (Direction dir : Direction.values()) {if (level.isEmptyBlock(pos.relative(dir))) return true;}return false;
    }
}
// ajusta esto: Tamaño de los parches en radius
//Qué tan irregulares son donde el 0.xf, Con 0 el parche es un disco completo
//Cuántos parches hay en el count del placed feature
//y la mezcla dentro del parche para q un parche tenga varios minerales
// mueve la línea del crystal dentro del bucle, justo antes del setBlock.
