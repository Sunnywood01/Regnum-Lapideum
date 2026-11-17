package com.regnum_lapideum.sounds;

import net.minecraft.core.Registry;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.resources.Identifier;
import net.minecraft.sounds.SoundEvent;

public class ModSounds {
    // lo q sirve para añador los sonidos
    public static final SoundEvent SILICATE_LOOP = register("music.silicate.silicon");
    public static final SoundEvent SILICATE_MOOD = register("ambient.silicate.mood");
    public static final SoundEvent SILICATE_ADDITIONS = register("ambient.silicate.additions");

    public static final SoundEvent SILICATO_AMBIENT = register("entity.sili_cato.ambient");
    public static final SoundEvent SILICATO_HURT = register("entity.sili_cato.hurt");
    public static final SoundEvent SILICATO_DEATH = register("entity.sili_cato.death");

    public static final SoundEvent BORE_HURT = register("entity.bore.borehurt");

    // los ids de mod
    private static SoundEvent register(String name) {
        Identifier id = Identifier.fromNamespaceAndPath("regnum_lapideum", name);
        return Registry.register(BuiltInRegistries.SOUND_EVENT, id, SoundEvent.createVariableRangeEvent(id));
    }


    public static void register() {} // lo q sirve para forzar la carga de la clase

}