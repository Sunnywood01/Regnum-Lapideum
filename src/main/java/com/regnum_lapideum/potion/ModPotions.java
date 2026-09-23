package com.regnum_lapideum.potion;

import com.regnum_lapideum.effect.ModEffects;
import net.fabricmc.api.ModInitializer;
import net.minecraft.core.Holder;
import net.minecraft.core.Registry;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.item.alchemy.Potion;

public class ModPotions {
        // register_potion
        public static final Holder<Potion> DIMINISH_POTION =
                Registry.registerForHolder(
                        BuiltInRegistries.POTION,
                        ModPotionIds.DIMINISH_POTION,
                        new Potion("diminish",
                                new MobEffectInstance(
                                        ModEffects.DIMINISH,
                                        3600,
                                        0
                                )
                        )
                );
    public static void initialize() {}
}
