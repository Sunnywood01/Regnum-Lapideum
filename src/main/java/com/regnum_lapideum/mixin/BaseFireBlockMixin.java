package com.regnum_lapideum.mixin;

import com.regnum_lapideum.block.ModBlocks;
import com.regnum_lapideum.block.SulfurFireBlock;
import net.minecraft.core.BlockPos;
import net.minecraft.world.level.BlockGetter;
import net.minecraft.world.level.block.BaseFireBlock;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.state.BlockState;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(BaseFireBlock.class)
public class BaseFireBlockMixin {

    @Inject(method = "getState", at = @At("HEAD"), cancellable = true)
    private static void sulfurFire(
            BlockGetter level,
            BlockPos pos,
            CallbackInfoReturnable<BlockState> cir
    ) {
        if (level.getBlockState(pos.below()).is(Blocks.SULFUR)) {
            SulfurFireBlock fire = (SulfurFireBlock) ModBlocks.SULFUR_FIRE;
            cir.setReturnValue(fire.getSulfurState(level, pos));
        }
    }
}