package com.regnum_lapideum.effect;

import com.regnum_lapideum.item.ModComponents;
import com.regnum_lapideum.particle.ModParticles;
import com.regnum_lapideum.tier.MineralSlots;
import net.fabricmc.fabric.api.entity.event.v1.ServerLivingEntityEvents;
import net.fabricmc.fabric.api.event.lifecycle.v1.ServerTickEvents;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.effect.MobEffects;
import net.minecraft.world.entity.EquipmentSlot;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.Mob;
import net.minecraft.world.item.ItemStack;

public class MineralEffects { // recuerda registrar los ids aqui para q s tomen en cuenat
    // CAMBIA estos ids por los de tus items
    public static final String ROSE_QUARTZ = "regnum_lapideum:rose_quartz_shard";
    public static final String CITRINE = "regnum_lapideum:citrine_shard";
    public static final String AMETHYST = "minecraft:amethyst_shard";
    public static final String HALITE = "regnum_lapideum:halite";
    public static final String SULFUR = "regnum_lapideum:sulfur_crystal";


    private static final int INTERVALO_HALITA = 1200; // esto solo es el tiempo del efecto de halita

    // seguirñe usando español pq ya m canse d usar ingles
    private static final EquipmentSlot[] ARMADURA = {EquipmentSlot.HEAD, EquipmentSlot.CHEST, EquipmentSlot.LEGS, EquipmentSlot.FEET};

    // Cuenta cuántas piezas puestas tienen ese mineral 0 a 4
    private static int contar(LivingEntity entidad, String mineral) {int total = 0;
        for (EquipmentSlot slot : ARMADURA) {ItemStack pieza = entidad.getItemBySlot(slot);
            MineralSlots m = pieza.getOrDefault(ModComponents.MINERALS, MineralSlots.EMPTY);
            if (m.minerals().contains(mineral)) {total++;}}return total;
    }

    public static void register() { // muchas variables DX, no se te olvide la diferencia entre el perimer float y el segundo
        // el primero es el que significa el daño base del atacante y el segundo es como e total recibido
        // efectos al recibir daño
        ServerLivingEntityEvents.AFTER_DAMAGE.register((entidad, fuente, Base, Recibido, bloqueado) -> {
            if (!(fuente.getDirectEntity() instanceof LivingEntity atacante)) return;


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

            // Aturde aplicando lentitud fuerte por 2 segundos
            if (contar(entidad, CITRINE) > 0) {
                atacante.addEffect(new MobEffectInstance(MobEffects.SLOWNESS, 25, 5));
                if (atacante.level() instanceof ServerLevel nivel) {nivel.sendParticles(ModParticles.CITRINE_STUN,
                            atacante.getX(), atacante.getY() + atacante.getBbHeight() + 0.3, atacante.getZ(),
                            5, 0.3, 0.1, 0.3, 0.02);}
            }// receurda q se usan ticks, 40 son 2, pq
            // 20 es 1 segundo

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

        // Curación rápida haciendo q cada 2 segundos se cura 1 punto por pieza
        ServerTickEvents.END_SERVER_TICK.register(server -> {
            if (server.getTickCount() % 40 != 0) return;
            for (ServerPlayer jugador : server.getPlayerList().getPlayers()) {
                int piezas = contar(jugador, ROSE_QUARTZ);if (piezas > 0) {jugador.heal(1.0f * piezas);
                        if (jugador.level() instanceof ServerLevel nivel) {
                            nivel.sendParticles(ModParticles.ROSE_HEAL,
                                    jugador.getX(), jugador.getY() + 1.0, jugador.getZ(),
                                    3, 0.4, 0.5, 0.4, 0.02);
                        }
                    }
            }
        });

        ServerTickEvents.END_SERVER_TICK.register(server -> {
            if (server.getTickCount() % INTERVALO_HALITA != 0) return;
            for (ServerPlayer jugador : server.getPlayerList().getPlayers()) {
                int piezas = contar(jugador, HALITE);
                if (piezas > 0 && jugador.getFoodData().needsFood()) {
                    jugador.getFoodData().eat(piezas, 0.0f);
                }
            }
        });
    }
} // siento q se me olvida algo DX, pero bño