package com.regnum_lapideum.block;

import net.minecraft.core.BlockPos;
import net.minecraft.world.level.BlockGetter;
import net.minecraft.world.level.block.FireBlock;
import net.minecraft.world.level.block.state.BlockBehaviour;
import net.minecraft.world.level.block.state.BlockState;

public class SulfurFireBlock extends FireBlock {

    public SulfurFireBlock(BlockBehaviour.Properties properties) {
        super(properties);
    }

    public BlockState getSulfurState(BlockGetter level, BlockPos pos) {
        return this.getStateForPlacement(level, pos);
    }
}