package com.regnum_lapideum.effect;

import com.regnum_lapideum.RegnumLapideum;
import net.minecraft.core.Holder;
import net.minecraft.core.Registry;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.world.effect.MobEffect;
import net.minecraft.world.effect.MobEffectCategory;
import net.minecraft.world.entity.ai.attributes.AttributeModifier;
import net.minecraft.world.entity.ai.attributes.Attributes;

// Aqui regstras los efectos q iré añadiendo, crea una public static class y el nombre y extiendes a mobeffect
public class ModEffects {

    public static final Holder<MobEffect> DIMINISH_II = Registry.registerForHolder(BuiltInRegistries.MOB_EFFECT,RegnumLapideum.id
            ("diminishing_ii"), new DiminishEffectII());
    // registro del efecto d reducir cantidad total de hp

    public static final Holder<MobEffect> DIMINISH = Registry.registerForHolder(BuiltInRegistries.MOB_EFFECT,RegnumLapideum.
            id("diminishing"), new DiminishEffect());

    public static final Holder<MobEffect> DENSITY = Registry.registerForHolder(BuiltInRegistries.MOB_EFFECT,RegnumLapideum.
            id("density"), new DensityEffect());
    public static final Holder<MobEffect> CONSERVATION = Registry.registerForHolder(BuiltInRegistries.MOB_EFFECT,RegnumLapideum.
            id("conservation"), new ConservationEffect());

    public static class DiminishEffect extends MobEffect { // el efecto rancio

        public DiminishEffect( ) { super(MobEffectCategory.HARMFUL,0x7B8C8F);
            addAttributeModifier(Attributes.MAX_HEALTH, RegnumLapideum.id("diminishing_health"), -4.0
            ,AttributeModifier.Operation.ADD_VALUE); // ño puedo añadir el amplifier </3
        }
//        @Override
//        public void createModifiers(int amplifier, BiConsumer<Holder<Attribute>, AttributeModifier> consumer) {
//            double reduction = (amplifier == 0) ? 20.0 : 20.0;
//            // la cantidad de corazones que se reducen. ahi tambn se especifican por nivel siendo 2 y 3
//            consumer.accept(Attributes.MAX_HEALTH, new AttributeModifier(RegnumLapideum.id("diminishing_health"),reduction
//                    ,AttributeModifier.Operation.ADD_VALUE));
//        } // lo q edita la max health el atributo y se "añade" lo q se restó
    }

    public static class DiminishEffectII extends MobEffect { // el efecto rancio

        public DiminishEffectII() {
            super(MobEffectCategory.HARMFUL, 0x7B8C8F);
            addAttributeModifier(Attributes.MAX_HEALTH, RegnumLapideum.id("diminishing_health_ii"),
                    -6.0
                    , AttributeModifier.Operation.ADD_VALUE);
        }
    }

    public static class DensityEffect extends MobEffect {
        public DensityEffect() {
            super(MobEffectCategory.HARMFUL, 0xEDF8FF);
            addAttributeModifier(Attributes.FALL_DAMAGE_MULTIPLIER, RegnumLapideum.id("density"), 1,
                    AttributeModifier.Operation.ADD_MULTIPLIED_TOTAL);
        }
    }

    public static class ConservationEffect extends MobEffect {
        public ConservationEffect() {
            super(MobEffectCategory.NEUTRAL, 0xC0C0C0);
        }
    }

        public static void initialize() {}
}