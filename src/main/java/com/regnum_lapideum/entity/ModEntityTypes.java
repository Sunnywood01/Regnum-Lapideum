package com.regnum_lapideum.entity;

import com.regnum_lapideum.RegnumLapideum;
import com.regnum_lapideum.projectile.RockProjectile;
import net.fabricmc.fabric.api.object.builder.v1.entity.FabricDefaultAttributeRegistry;
import net.minecraft.core.Registry;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.resources.ResourceKey;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.MobCategory;
import net.minecraft.world.entity.ai.attributes.AttributeSupplier;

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
    public static final EntityType<RockProjectile> ROCK = register(
            ModEntityTypeIds.ROCK,
            EntityType.Builder.<RockProjectile>of(RockProjectile::new, MobCategory.MISC)
                    .sized(0.25f, 0.25f)
    );

    public static final EntityType<SiliCatoEntity> SILI_CATO = register(
            ModEntityTypeIds.SILI_CATO,
            EntityType.Builder.<SiliCatoEntity>of(SiliCatoEntity::new, MobCategory.AMBIENT)
                    .sized(0.45f, 0.8f),
            SiliCatoEntity.createSiliCatoAttributes()
    );
    public static final EntityType<BoreEntity> BORE = register(
            ModEntityTypeIds.BORE  ,
            EntityType.Builder.<BoreEntity>of(BoreEntity::new, MobCategory.MONSTER)
                    .sized(1.0f, 2.0f).notInPeaceful(),
            BoreEntity.createBoreAttributes()
    );

    private static <T extends Entity> EntityType<T> register(ResourceKey<EntityType<?>> key, EntityType.Builder<T> builder) {
        return Registry.register(BuiltInRegistries.ENTITY_TYPE, key, builder.build(key));
    }
    private static <T extends LivingEntity> EntityType<T> register(ResourceKey<EntityType<?>> key, EntityType.Builder<T> builder, AttributeSupplier.Builder attributes) {
        EntityType<T> type = register(key, builder);
        FabricDefaultAttributeRegistry.register(type, attributes);
        return type;
    }

    public static void initialize() {
        RegnumLapideum.LOGGER.info("Resigstro de tipos de entidades para " + RegnumLapideum.MOD_ID);
    } // rECUERda cambiarlo mas tarde a algo q tenga sentido, o dejalo asi xd
}