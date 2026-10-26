package com.regnum_lapideum.feature;

import com.regnum_lapideum.block.ModBlocks;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.references.BlockItemId;
import net.minecraft.util.RandomSource;
import net.minecraft.world.level.WorldGenLevel;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.block.state.properties.BlockStateProperties;
import net.minecraft.world.level.levelgen.feature.Feature;
import net.minecraft.world.level.levelgen.feature.FeaturePlaceContext;
import net.minecraft.world.level.levelgen.feature.configurations.NoneFeatureConfiguration;

import java.util.Arrays;
import java.util.List;

// receurda usar este como copy paste par a otras features
public class GrowingCrystalsFeature extends Feature<NoneFeatureConfiguration>
{

    private static final List<Block> CRYSTALS = List.of(
            ModBlocks.SMALL_CITRINE_BUD,
            ModBlocks.MEDIUM_CITRINE_BUD,
            ModBlocks.LARGE_CITRINE_BUD,
            ModBlocks.CITRINE_CLUSTER,
            ModBlocks.SMALL_ROSE_BUD,
            ModBlocks.MEDIUM_ROSE_BUD,
            ModBlocks.LARGE_ROSE_BUD,
            ModBlocks.ROSE_QUARTZ_CLUSTER,
            Blocks.AMETHYST_CLUSTER,
            Blocks.SMALL_AMETHYST_BUD,
            Blocks.MEDIUM_AMETHYST_BUD,
            Blocks.LARGE_AMETHYST_BUD
    ); // registro de q vbloques son elegibles para ser generados como "cristales", recuerda SOLO SILICATOS PQ ES UNA CUEVAA DE SILICATOS WAEEE

    public GrowingCrystalsFeature() {
        super(NoneFeatureConfiguration.CODEC);
    }
        // el rergistro de la config en codec etcetc
    @Override
    public boolean place(
            FeaturePlaceContext<NoneFeatureConfiguration> context
    ){
        WorldGenLevel world = context.level(); BlockPos pos = context.origin(); RandomSource random = context.random();
        int placed = 0;
        int attempts = 44; // estos son los intentos maximos de intentar generare
        for (int i=0;i<attempts&&placed<8; i++) {BlockPos supportPos = pos.offset( // vro, aqui se cambia la cantidad de
                // cristales, cambia el ⬆️ para cambiar cuantos cristales se egneran
                random.nextInt(9)-4,
                random.nextInt(7)-3,
                random.nextInt(9)-4
        ); // fokin intentos al azar para placear los q ya catalogué como cristales, recuerda mover esto x si esta insaño
            BlockState supportState = world.getBlockState(supportPos);

            // aqui es para q solo intente en caras solidas
            for (Direction direction : Direction.values()) { if (placed>=3){break;}
            // aca otra vez evitar la generacion d cristales insaña
                if (random.nextFloat()>0.40f){continue;} // esto si se aumenta puede buscar más caras
                if (!supportState.isFaceSturdy(world,supportPos,direction)){continue;}
                BlockPos crytalPos = supportPos.relative(direction);
                if (!world.isEmptyBlock(crytalPos)){continue;}
                Block crystal = CRYSTALS.get(random.nextInt(CRYSTALS.size()));
                BlockState crystalState = crystal.defaultBlockState();
                // otra config para hacer q el cristal siempre vea hacia el "aire2 d la cueva
                crystalState = crystalState.setValue(BlockStateProperties.FACING, direction);

                if (!crystalState.canSurvive(world, pos)){continue;}
                if (world.setBlock(crytalPos,crystalState, Block.UPDATE_CLIENTS)){placed++;}

            }
        } return placed>0;
    }
}
