package com.regnum_lapideum.block;

import com.regnum_lapideum.particle.ModParticles;
import net.minecraft.core.BlockPos;
import net.minecraft.util.RandomSource;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.CampfireBlock;
import net.minecraft.world.level.block.state.BlockBehaviour;
import net.minecraft.world.level.block.state.BlockState;

public class SulfurCampfireBlock extends CampfireBlock {

    public SulfurCampfireBlock(BlockBehaviour.Properties properties) {
        super(false, 1, properties);
    }

    @Override  public void animateTick(BlockState state, Level level, BlockPos pos, RandomSource random) {
        if (random.nextInt(5) == 0) { // este es el tiempo d cada vez q sale particula
            double x = pos.getX() + 0.5; double y = pos.getY() + 0.7; double z = pos.getZ() + 0.5;
            level.addParticle(ModParticles.SULFUR_FLAME, x, y, z, 0.0, 0.0, 0.0);
        }
    }
}