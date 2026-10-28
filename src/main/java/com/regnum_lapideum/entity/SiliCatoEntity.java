package com.regnum_lapideum.entity;

import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.network.syncher.EntityDataAccessor;
import net.minecraft.network.syncher.EntityDataSerializers;
import net.minecraft.network.syncher.SynchedEntityData;
import net.minecraft.util.RandomSource;
import net.minecraft.world.DifficultyInstance;
import net.minecraft.world.entity.*;
import net.minecraft.world.entity.ai.attributes.AttributeSupplier;
import net.minecraft.world.entity.ai.attributes.Attributes;
import net.minecraft.world.entity.ai.goal.LookAtPlayerGoal;
import net.minecraft.world.entity.ai.goal.RandomLookAroundGoal;
import net.minecraft.world.entity.ai.goal.RandomStrollGoal;
import net.minecraft.world.entity.ai.goal.TemptGoal;
import net.minecraft.world.entity.animal.cow.Cow;
import net.minecraft.world.item.Items;
import net.minecraft.world.item.crafting.Ingredient;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.ServerLevelAccessor;
import net.minecraft.world.level.WorldGenLevel;
import net.minecraft.world.level.storage.ValueInput;
import net.minecraft.world.level.storage.ValueOutput;
import org.jetbrains.annotations.Nullable;

public class SiliCatoEntity extends PathfinderMob {
    public SiliCatoEntity(Level world) {
        this(ModEntityTypes.SILI_CATO, world);
    }

    public SiliCatoEntity(EntityType<? extends SiliCatoEntity> entityType, Level world) {
        super(entityType, world);
    }

    public static AttributeSupplier.Builder createSiliCatoAttributes() {
        return PathfinderMob.createMobAttributes()
                .add(Attributes.MAX_HEALTH, 5)
                .add(Attributes.TEMPT_RANGE, 10)
                .add(Attributes.MOVEMENT_SPEED, 0.3);
    }

    @Override
    protected void registerGoals() {
        this.goalSelector.addGoal(0, new TemptGoal(this, 1, Ingredient.of(Items.CALCITE), false));
        this.goalSelector.addGoal(1, new RandomStrollGoal(this, 1.0, 40));
        this.goalSelector.addGoal(2, new LookAtPlayerGoal(this, Cow.class, 4));
        this.goalSelector.addGoal(3, new RandomLookAroundGoal(this));
    }

    public final AnimationState idleAnimationState = new AnimationState();

    @Override
    public void tick() {super.tick();if (this.level().isClientSide()) {
            if (this.getDeltaMovement().horizontalDistanceSqr() > 1.0E-6) {this.idleAnimationState.stop();}
            else {this.idleAnimationState.startIfStopped(this.tickCount);}}
    }

    // tdo esto es para lo de variantes como los cerdos o vacas y variantes, pero sin ehhh calor frio neutral
    // y eso
    private static final EntityDataAccessor<Integer> DATA_VARIANT =
            SynchedEntityData.defineId(SiliCatoEntity.class, EntityDataSerializers.INT);

    @Override
    protected void defineSynchedData(SynchedEntityData.Builder builder) {
        super.defineSynchedData(builder);
        builder.define(DATA_VARIANT, 0);
    }

    public int getVariant() {
        return this.entityData.get(DATA_VARIANT);
    }

    public void setVariant(int variant) {
        this.entityData.set(DATA_VARIANT, variant);
    }

    // guarda y carga la variante
    @Override
    public void addAdditionalSaveData(ValueOutput output) {
        super.addAdditionalSaveData(output);
        output.putInt("Variant", getVariant());
    }

    @Override
    public void readAdditionalSaveData(ValueInput input) {
        super.readAdditionalSaveData(input);
        setVariant(input.getIntOr("Variant", 0));
    }

    // Variante al azar al aparecer
    @Override
    public SpawnGroupData finalizeSpawn(ServerLevelAccessor level, DifficultyInstance difficulty,
                                        EntitySpawnReason reason, @Nullable SpawnGroupData groupData) {
        setVariant(this.random.nextInt(3));   // textura 0, 1 o 2
        return super.finalizeSpawn(level, difficulty, reason, groupData);

    }

    // estoy cansado jefe, aqui es para hacer q puedan aparecer en half geodes y otra features
    public static void spawnNear(WorldGenLevel level, BlockPos center, RandomSource random) {
        int count = 1 + random.nextInt(3); for (int i = 0; i < count; i++) {
            BlockPos p = center.offset(random.nextInt(5) - 2, 0, random.nextInt(5) - 2);
            boolean airAbove = level.isEmptyBlock(p) && level.isEmptyBlock(p.above());boolean solidFloor = level.getBlockState(p.below()).isFaceSturdy(level, p.below(), Direction.UP);
            if (airAbove && solidFloor) {SiliCatoEntity cato = ModEntityTypes.SILI_CATO.create(level.getLevel(), EntitySpawnReason.CHUNK_GENERATION);if (cato == null) {continue;}
                cato.snapTo(p.getX() + 0.5, p.getY(), p.getZ() + 0.5, random.nextFloat() * 360.0F, 0.0F);
                cato.finalizeSpawn(level, level.getCurrentDifficultyAt(p), EntitySpawnReason.CHUNK_GENERATION, null);
                cato.setPersistenceRequired();
                level.addFreshEntity(cato);
            }
        }
    }
}