package com.regnum_lapideum.mixin;

import com.regnum_lapideum.effect.ModEffects;
import net.minecraft.world.effect.MobEffectInstance;
import org.spongepowered.asm.mixin.Mixin;
import net.minecraft.world.entity.LivingEntity;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;


@Mixin(LivingEntity.class)
public abstract class LivingEntityMixin { @Inject(method = "canBeAffected", at = @At("HEAD"), cancellable = true)
    private void regnum$blockNewEffects(MobEffectInstance newEffect, CallbackInfoReturnable<Boolean> cir) {// aqui es oara q bloquee nuevos efectos
        LivingEntity self = (LivingEntity) (Object) this;
        if (self.hasEffect(ModEffects.CONSERVATION) && !newEffect.getEffect().equals(ModEffects.CONSERVATION)) {cir.setReturnValue(false);}
    }
}
