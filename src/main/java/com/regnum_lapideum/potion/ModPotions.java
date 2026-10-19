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
                            BuiltInRegistries.POTION, ModPotionIds.DIMINISH_POTION, // potion id igual q item ids
                            new Potion("diminish", new MobEffectInstance( // el registro de la pocion
                                    ModEffects.DIMINISH,1800, 0)));
                                                        // la duracion del efecto, el efecto
        public static final Holder<Potion> DIMINISH_POTION_II =
                Registry.registerForHolder(
                        BuiltInRegistries.POTION, ModPotionIds.DIMINISH_POTION_II, // potion id igual q item ids
                        new Potion("diminish_ii", new MobEffectInstance( // el registro de la pocion
                                ModEffects.DIMINISH_II,1200, 0)));
        public static void initialize() {}
    }
