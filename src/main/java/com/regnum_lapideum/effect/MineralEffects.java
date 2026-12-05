package com.regnum_lapideum.effect;

import com.regnum_lapideum.item.ModComponents;
import com.regnum_lapideum.particle.ModParticles;
import com.regnum_lapideum.tier.MineralSlots;
import net.fabricmc.fabric.api.entity.event.v1.ServerLivingEntityEvents;
import net.fabricmc.fabric.api.event.lifecycle.v1.ServerTickEvents;
import net.minecraft.core.Holder;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.effect.MobEffect;
import net.minecraft.world.effect.MobEffectCategory;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.effect.MobEffects;
import net.minecraft.world.entity.EquipmentSlot;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.Mob;
import net.minecraft.world.item.ItemStack;

import java.util.Map;

public class MineralEffects { // recuerda registrar los ids aqui para q s tomen en cuenat
    // CAMBIA estos ids por los de tus items
    public static final String ROSE_QUARTZ = "regnum_lapideum:rose_quartz_shard";
    public static final String CITRINE = "regnum_lapideum:citrine_shard";
    public static final String AMETHYST = "minecraft:amethyst_shard";
    public static final String HALITE = "regnum_lapideum:halite";
    public static final String SULFUR = "regnum_lapideum:sulfur_crystal";
    public static final String PYRITE = "regnum_lapideum:pyrite_crystal";
    public static final String OPAL = "regnum_lapideum:opal";
    public static final String DIAMOND = "minecraft:diamond";
    public static final String EMERALD = "minecraft:emerald";
    public static final String LAPIS = "minecraft:lapis_lazuli";
    public static final String REDSTONE = "minecraft:redstone";
    public static final String QUARTZ = "minecraft:quartz";

    private static final Map<String, Holder<MobEffect>> PASIVOS = Map.of(
            OPAL, MobEffects.LUCK,
            EMERALD, MobEffects.HERO_OF_THE_VILLAGE,
            LAPIS, MobEffects.NIGHT_VISION,
            REDSTONE, MobEffects.HASTE
    );

    // constantes de tiempos para los efectos waawewewwe
    private static final int INTERVALO_PURIFICAR = 600; // 600 ticks = 30 segundos
    private static final int INTERVALO_HALITA = 1200; // esto solo es el tiempo del efecto de halita

    // seguirñe usando español pq ya m canse d usar ingles
    private static final EquipmentSlot[] ARMADURA = {EquipmentSlot.HEAD, EquipmentSlot.CHEST, EquipmentSlot.LEGS, EquipmentSlot.FEET};

    // Cuenta cuántas piezas puestas tienen ese mineral 0 a 4
    private static int contar(LivingEntity entidad, String mineral) {int total = 0;
        for (EquipmentSlot slot : ARMADURA) {ItemStack pieza = entidad.getItemBySlot(slot);
            MineralSlots m = pieza.getOrDefault(ModComponents.MINERALS, MineralSlots.EMPTY);
            if (m.minerals().contains(mineral)) {total++;}}return total;


    }
    private static boolean tiene(LivingEntity e, String mineral) {return contar(e, mineral) > 0;
    } // solo se activa temrporalmente
    private static boolean setCompleto(LivingEntity e, String mineral) {return contar(e, mineral) == ARMADURA.length;
    } // cuenta si hay 4 piezas de armadura con el mismo mineral


    public static void register() { // muchas variables DX, no se te olvide la diferencia entre el perimer float y el segundo
        // el primero es el que significa el daño base del atacante y el segundo es como e total recibido

        // =============== efectos al recibir daño =============================

        ServerLivingEntityEvents.AFTER_DAMAGE.register((entidad, fuente, Base, Recibido, bloqueado) -> {
            if (!(fuente.getDirectEntity() instanceof LivingEntity atacante)) return;


            // ================== DIAMOOND =============================00000

            if (tiene(entidad, DIAMOND) && !entidad.hasEffect(MobEffects.RESISTANCE)) {
                entidad.addEffect(new MobEffectInstance(MobEffects.RESISTANCE, 40, 0));
            }


            // ================== CITRINE =============================

            if (tiene(entidad, CITRINE)) { // Aturde aplicando lentitud fuerte por 2 segundos
                atacante.addEffect(new MobEffectInstance(MobEffects.SLOWNESS, 25, 5));
                if (atacante.level() instanceof ServerLevel nivel) {nivel.sendParticles(ModParticles.CITRINE_STUN,
                        atacante.getX(), atacante.getY() + atacante.getBbHeight() + 0.3, atacante.getZ(),
                        5, 0.3, 0.1, 0.3, 0.02);}

            } // receurda q se usan ticks, 40 son 2, pq
            // 20 es 1 segundo


            // ================= PYRITE CRYSTAL =========================

            if (tiene(entidad, PYRITE)) {
                atacante.igniteForSeconds(3);
            }




            // ================== AZUFREE =============================00000

            // axufre, da nausea a jugadores y "ciega" a los mobs
            int azufre = contar(entidad, SULFUR);
            if (azufre > 0) {
                atacante.addEffect(new MobEffectInstance(MobEffects.NAUSEA, 120 * azufre, 1));
                if (atacante instanceof Mob mob) {
                    mob.setTarget(null);
                }
                if (atacante.level() instanceof ServerLevel nivel) {
                    nivel.sendParticles(ModParticles.SULFUR_FUMES,
                            atacante.getX(), atacante.getY() + atacante.getBbHeight() * 0.7, atacante.getZ(),
                            8, 0.3, 0.3, 0.3, 0.01);
                }
            }


            // ================== AMETHYST =============================

            // Repeler y empuja al atacante lejos
            int piezas = contar(entidad, AMETHYST);
            if (piezas > 0) {double dx = atacante.getX() - entidad.getX();double dz = atacante.getZ() - entidad.getZ();double largo = Math.sqrt(dx * dx + dz * dz);
                if (largo > 0) {double fuerza = 0.45 * piezas;atacante.push(dx / largo * fuerza, 0.3, dz / largo * fuerza);
                    atacante.hurtMarked = true;
                    if (entidad.level() instanceof ServerLevel nivel) {
                        nivel.sendParticles(ModParticles.AMETHYST_RESONANCE,
                                entidad.getX(), entidad.getY() + 1.0, entidad.getZ(),
                                10, 0.5, 0.5, 0.5, 0.05);
                    }
                }}




        });



        ServerTickEvents.END_SERVER_TICK.register(server -> {
            int tick = server.getTickCount();

            for (ServerPlayer jugador : server.getPlayerList().getPlayers()) {


                // ================== opal =============================

                // Opal elimina un efecto negativo cada 30 segundos
                if (tick % INTERVALO_PURIFICAR == 0 && setCompleto(jugador, OPAL)) {
                    for (MobEffectInstance efecto : jugador.getActiveEffects()) {
                        if (efecto.getEffect().value().getCategory() == MobEffectCategory.HARMFUL) {
                            jugador.removeEffect(efecto.getEffect());
                            break; // solo uno por ciclo, aunq maybe lo cambie ya q es nv 3
                        }
                    }
                }

                // ================== ROSE QUARTZ =============================
                //
                // Curación rápida haciendo q cada 2 segundos se cura 1
                if (tick % 40 == 0 && setCompleto(jugador, ROSE_QUARTZ)) {
                    jugador.heal(2.0f);
                }


                // ================== HALITE =============================

                if (tick % INTERVALO_HALITA == 0 && setCompleto(jugador, HALITE)
                        && jugador.getFoodData().needsFood()) {
                    jugador.getFoodData().eat(1, 0.0f); // medio muslo
                }

                if (tick % 100 == 0) { // esto e spara el tiempo de efectos pasivos de los q ya hice en la lista anterior
                    for (Map.Entry<String, Holder<MobEffect>> p : PASIVOS.entrySet()) {
                        if (setCompleto(jugador, p.getKey())) {
                            jugador.addEffect(new MobEffectInstance(p.getValue(), 320, 0, true, false));
                        }
                    }


                    // Cuarzo solo se da si no la tiene, para que no rellene el escudo cada ciclo
                    if (setCompleto(jugador, QUARTZ) && !jugador.hasEffect(MobEffects.ABSORPTION)) {
                        jugador.addEffect(new MobEffectInstance(MobEffects.ABSORPTION, 320, 0, true, false));
                    }
                }
            }
        });




    }
} // siento q se me olvida algo DX, pero bño