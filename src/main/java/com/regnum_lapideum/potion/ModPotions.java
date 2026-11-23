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
                                    ModEffects.DIMINISH,1200, 0)));// la duracion del efecto (ticks)

        public static final Holder<Potion> DENSITY_POTION =
                Registry.registerForHolder(
                        BuiltInRegistries.POTION, ModPotionIds.DENSITY_POTION, // potion id igual q item ids
                        new Potion("density", new MobEffectInstance( // el registro de la pocion
                                ModEffects.DENSITY,1500, 0)));

        public static final Holder<Potion> CONSERVATION_POTION =
                Registry.registerForHolder(
                        BuiltInRegistries.POTION, ModPotionIds.CONSERVATION_POTION, // potion id igual q item ids
                        new Potion("conservation", new MobEffectInstance( // el registro de la pocion
                                ModEffects.CONSERVATION,1200, 0)));

        public static final Holder<Potion> BURROWING_POTION =
                Registry.registerForHolder(
                        BuiltInRegistries.POTION, ModPotionIds.BURROWING_POTION, // potion id igual q item ids
                        new Potion("burrowing", new MobEffectInstance( // el registro de la pocion
                                ModEffects.BURROWING,1800, 0)));// la duracion del efecto (ticks)

            public static void initialize() {}
    }
