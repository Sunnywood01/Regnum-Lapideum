package com.regnum_lapideum.block;


import com.mojang.serialization.MapCodec;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.util.RandomSource;
import net.minecraft.world.level.block.AmethystBlock;
import net.minecraft.world.level.block.AmethystClusterBlock;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.state.BlockBehaviour;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.material.Fluids;

public class BuddingRoseBlock extends AmethystBlock {

    public static final MapCodec<BuddingRoseBlock> CODEC =
            simpleCodec(BuddingRoseBlock::new);

    public static final int GROWTH_CHANCE = 5;
    private static final Direction[] DIRECTIONS = Direction.values();

    @Override
    public MapCodec<BuddingRoseBlock> codec() {
        return CODEC;
    }
    public BuddingRoseBlock(final BlockBehaviour.Properties properties) {
        super(properties);
    }

    protected void randomTick(final BlockState state, final ServerLevel level, final BlockPos pos, final RandomSource random) {
        if (random.nextInt(5) == 0) {
            Direction growDirection = DIRECTIONS[random.nextInt(DIRECTIONS.length)];
            BlockPos growPos = pos.relative(growDirection);
            BlockState relativeState = level.getBlockState(growPos);
            Block nextStage = null;
            if (canClusterGrowAtState(relativeState)) {
                nextStage = ModBlocks.SMALL_ROSE_BUD;
            } else if (relativeState.is(ModBlocks.SMALL_ROSE_BUD) && relativeState.getValue(AmethystClusterBlock.FACING) == growDirection) {
                nextStage = ModBlocks.MEDIUM_ROSE_BUD;
            } else if (relativeState.is(ModBlocks.MEDIUM_ROSE_BUD) && relativeState.getValue(AmethystClusterBlock.FACING) == growDirection) {
                nextStage = ModBlocks.LARGE_ROSE_BUD;
            } else if (relativeState.is(ModBlocks.LARGE_ROSE_BUD) && relativeState.getValue(AmethystClusterBlock.FACING) == growDirection) {
                nextStage = ModBlocks.ROSE_QUARTZ_CLUSTER;
            }

            if (nextStage != null) {
                BlockState targetState = (BlockState)((BlockState)nextStage.defaultBlockState().setValue(AmethystClusterBlock.FACING, growDirection)).setValue(AmethystClusterBlock.WATERLOGGED, relativeState.getFluidState().is(Fluids.WATER));
                level.setBlockAndUpdate(growPos, targetState);
            }

        }
    }

    public static boolean canClusterGrowAtState(final BlockState state) {
        return state.isAir() || state.is(Blocks.WATER) && state.getFluidState().isFull();
    }
}


