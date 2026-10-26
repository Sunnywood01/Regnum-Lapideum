package com.regnum_lapideum.feature;

import com.regnum_lapideum.block.ModBlocks;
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

    // bloques de cristal que pueden aparecer (cada uno al azar)
    private static final List<BlockState> CRYSTALS = List.of(
            Blocks.AMETHYST_BLOCK.defaultBlockState(),
            ModBlocks.CITRINE.defaultBlockState(),
            ModBlocks.ROSE_QUARTZ.defaultBlockState()
            // recuerda añadir el resto
    );

    public ExposedCrystalsFeature() {
        super(NoneFeatureConfiguration.CODEC);
    }

    @Override
    public boolean place(FeaturePlaceContext<NoneFeatureConfiguration> context) {
        WorldGenLevel level = context.level();
        BlockPos origin = context.origin();
        RandomSource random = context.random();

        int placed = 0;
        for (int i = 0; i < 20 && placed < 8; i++) {   // 20 intentos, máximo 3 bloques (placed < 3; )
            BlockPos pos = origin.offset(
                    random.nextInt(5) - 2,
                    random.nextInt(5) - 2,
                    random.nextInt(5) - 2);

            // solo reemplaza roca normal o el basalto
            BlockState state = level.getBlockState(pos);
            if (!state.is(BlockTags.BASE_STONE_OVERWORLD) && !state.is(Blocks.SMOOTH_BASALT)) continue;

            // busca si tiene aire en alguna de suscaras
            boolean exposed = false; for (Direction dir : Direction.values()) {
                if (level.isEmptyBlock(pos.relative(dir))) {exposed = true;break;}}
                if (!exposed) continue;

            BlockState crystal = CRYSTALS.get(random.nextInt(CRYSTALS.size()));level.setBlock(pos, crystal, Block.UPDATE_CLIENTS);placed++;
        }
        return placed > 0;
    }
}
