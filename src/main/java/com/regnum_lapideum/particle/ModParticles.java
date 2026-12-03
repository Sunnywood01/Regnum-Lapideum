package com.regnum_lapideum.particle;

import com.regnum_lapideum.RegnumLapideum;
import net.fabricmc.fabric.api.particle.v1.FabricParticleTypes;
import net.minecraft.core.Registry;
import net.minecraft.core.particles.SimpleParticleType;
import net.minecraft.core.registries.BuiltInRegistries;

public class ModParticles {

    public static final SimpleParticleType SULFUR_FLAME = Registry.register(
            BuiltInRegistries.PARTICLE_TYPE, RegnumLapideum.id("sulfur_flame"),
            FabricParticleTypes.simple()
    );

    public static final SimpleParticleType AMETHYST_RESONANCE = Registry.register(
            BuiltInRegistries.PARTICLE_TYPE, RegnumLapideum.id("resonance"),
            FabricParticleTypes.simple()
    );

    public static final SimpleParticleType CITRINE_STUN = Registry.register(
            BuiltInRegistries.PARTICLE_TYPE, RegnumLapideum.id("stun"),
            FabricParticleTypes.simple()
    );

    public static final SimpleParticleType ROSE_HEAL = Registry.register(
            BuiltInRegistries.PARTICLE_TYPE, RegnumLapideum.id("heal_glint"),
            FabricParticleTypes.simple()
    );

    public static final SimpleParticleType SULFUR_FUMES = Registry.register(
            BuiltInRegistries.PARTICLE_TYPE, RegnumLapideum.id("fumes"),
            FabricParticleTypes.simple()
    );

    public static void initialize() {} // para forzar la carga, como n otras clases
}