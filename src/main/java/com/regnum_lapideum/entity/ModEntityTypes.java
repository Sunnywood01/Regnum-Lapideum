package com.regnum_lapideum.entity;

import com.regnum_lapideum.RegnumLapideum;
import net.minecraft.core.Registry;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.MobCategory;

public class ModEntityTypes {
    public static final EntityType<IronBallEntity> IRON_BALL = Registry.register(
            BuiltInRegistries.ENTITY_TYPE,
            ModEntityTypeIds.IRON_BALL,
            EntityType.Builder.<IronBallEntity>of(
                            (type, level) -> new IronBallEntity(type, level),
                            MobCategory.MISC).sized(0.25F, 0.25F)
                    .clientTrackingRange(4).updateInterval(10).noLootTable().
                    build(ModEntityTypeIds.IRON_BALL));
    //Ariiba se hace la cosa de las carecteristicas de la entidad, de q e tamaño, la categoria,
    // el rango q trackea, los intervalos en los q se actualiza y si tiene loot tabe, pero no quier q tenga pq si no siento q se vuelve op
    public static void initialize() {
        RegnumLapideum.LOGGER.info("Resigstro de tipos de entidades para " + RegnumLapideum.MOD_ID);
    } // rECUERda cambiarlo mas tarde a algo q tenga sentido, o dejalo asi xd
}