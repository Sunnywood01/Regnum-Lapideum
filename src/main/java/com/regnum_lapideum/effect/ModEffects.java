package com.regnum_lapideum.effect;

import com.regnum_lapideum.RegnumLapideum;
import net.minecraft.core.Holder;
import net.minecraft.resources.Identifier;
import net.minecraft.world.effect.MobEffect;
import net.minecraft.world.effect.MobEffectCategory;
import net.minecraft.world.entity.ai.attributes.Attribute;
import net.minecraft.world.entity.ai.attributes.AttributeModifier;
import net.minecraft.world.entity.ai.attributes.Attributes;

import java.util.function.BiConsumer;

// Aqui regstras los efectos q iré añadiendo, crea una public static class y el nombre y extiendes a mobeffect
public class ModEffects {

    public static class DiminishingEffect extends MobEffect {
    // efecto d reducir cantidad total de hp

        private static final Identifier MODIFIER_ID =
                Identifier.fromNamespaceAndPath(RegnumLapideum.MOD_ID, "diminishing_health");
        // el tag del efecto

        protected DiminishingEffect() {
            super(MobEffectCategory.HARMFUL, 0x6A5ACD);
        }
        // si ES BIENo o malo

        @Override
        public void createModifiers(int amplifier, BiConsumer<Holder<Attribute>, AttributeModifier> consumer) {
            double heartsToRemove = (amplifier == 0) ? 2.0 : 3.0;
            double healthReduction = -heartsToRemove * 2.0;
            // la cantidad de corazones que se reducen. ahi tambn se especifican por nivel siendo 2 y 3
            consumer.accept(Attributes.MAX_HEALTH, new AttributeModifier(MODIFIER_ID, healthReduction,
                    AttributeModifier.Operation.ADD_VALUE));
        } // lo q edita la max health el atributo y se "añade" lo q se restó
    }
    public static void initialize() {}
}