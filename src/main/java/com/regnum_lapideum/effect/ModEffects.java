package com.regnum_lapideum.effect;

import com.regnum_lapideum.RegnumLapideum;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Holder;
import net.minecraft.core.Registry;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.effect.MobEffect;
import net.minecraft.world.effect.MobEffectCategory;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.ai.attributes.AttributeModifier;
import net.minecraft.world.entity.ai.attributes.Attributes;
import net.minecraft.world.level.block.state.BlockState;

// Aqui regstras los efectos q iré añadiendo, crea una public static class y el nombre y extiendes a mobeffect
public class ModEffects {

    // registro del efecto d reducir cantidad total de hp

    public static final Holder<MobEffect> DIMINISH = Registry.registerForHolder(BuiltInRegistries.MOB_EFFECT,RegnumLapideum.
            id("diminishing"), new DiminishEffect());

    public static final Holder<MobEffect> DENSITY = Registry.registerForHolder(BuiltInRegistries.MOB_EFFECT,RegnumLapideum.
            id("density"), new DensityEffect());

    public static final Holder<MobEffect> CONSERVATION = Registry.registerForHolder(BuiltInRegistries.MOB_EFFECT,RegnumLapideum.
            id("conservation"), new ConservationEffect());

    public static final  Holder<MobEffect> BURROWING = Registry.registerForHolder(BuiltInRegistries.MOB_EFFECT,RegnumLapideum.
            id("burrowing"), new BurrowingEffect());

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

    public static class DensityEffect extends MobEffect {
        public DensityEffect() {
            super(MobEffectCategory.HARMFUL, 0xEDF8FF);
            addAttributeModifier(Attributes.FALL_DAMAGE_MULTIPLIER, RegnumLapideum.id("density"), 1,
                    AttributeModifier.Operation.ADD_MULTIPLIED_TOTAL);
        }
    }

    public static class ConservationEffect extends MobEffect {
        public ConservationEffect() {super(MobEffectCategory.NEUTRAL, 0xC0C0C0);}
    }

    public static class BurrowingEffect extends MobEffect {
        public BurrowingEffect() {super(MobEffectCategory.BENEFICIAL, 0x7A5C3A);}

        @Override  public boolean shouldApplyEffectTickThisTick(int duration, int amplifier) {return
                duration % 20 == 0; // 20 ticks = 1 segundom
        }

        @Override public boolean applyEffectTick(ServerLevel level, LivingEntity entity, int amplifier) {
            if (!entity.isShiftKeyDown()) {
                return true; // si no está agachado no hace nada para evitar accidentes DX
            }
            BlockPos base = entity.blockPosition();
            float pitch = entity.getXRot(); // positivo = mira abajo, negativo = mira arriba
            if (pitch > 45) {breakBlock(level, entity, base.below());}  // el 45 son los grados para pues que este
            // viendo arriba o hacia abajo (-45 y 45)
            else if (pitch < -45) {breakBlock(level, entity, base.above(2));}
            else {BlockPos front = base.relative(entity.getDirection());breakBlock(level, entity, front);breakBlock(level, entity, front.above());}
            return true;
        }

        private void breakBlock(ServerLevel level, LivingEntity entity, BlockPos pos) {
            BlockState state = level.getBlockState(pos); float hardness = state.getDestroySpeed(level, pos);
            if (!state.isAir() && hardness >= 0 && hardness <= 4.5) {level.destroyBlock(pos, false, entity);}
        } // lo de 0 es para no romper bloques irrompibles y lo de hardness de 4-5 es para los más "duros"
    } // tambn puse false lo de resource spara q no sea op o haya mucho lag jeje like

        public static void initialize() {}
}