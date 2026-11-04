package com.regnum_lapideum.entity;

import com.regnum_lapideum.block.ModBlockItemsId;
import com.regnum_lapideum.item.ModItems;
import com.regnum_lapideum.item.ModItemsId;
import com.regnum_lapideum.sounds.ModSounds;
import com.regnum_lapideum.tag.ModBlockTags;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.nbt.Tag;
import net.minecraft.network.syncher.EntityDataAccessor;
import net.minecraft.network.syncher.EntityDataSerializers;
import net.minecraft.network.syncher.SynchedEntityData;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.sounds.SoundEvent;
import net.minecraft.tags.BlockItemTags;
import net.minecraft.tags.ItemTags;
import net.minecraft.tags.TagFile;
import net.minecraft.tags.TagKey;
import net.minecraft.util.RandomSource;
import net.minecraft.world.DifficultyInstance;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.damagesource.DamageSource;
import net.minecraft.world.entity.*;
import net.minecraft.world.entity.ai.attributes.AttributeSupplier;
import net.minecraft.world.entity.ai.attributes.Attributes;
import net.minecraft.world.entity.ai.goal.*;
import net.minecraft.world.entity.animal.cow.Cow;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraft.world.item.crafting.Ingredient;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.ServerLevelAccessor;
import net.minecraft.world.level.WorldGenLevel;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.storage.ValueInput;
import net.minecraft.world.level.storage.ValueOutput;
import org.jetbrains.annotations.Nullable;

public class SiliCatoEntity extends TamableAnimal {
    public SiliCatoEntity(Level world) {
        this(ModEntityTypes.SILI_CATO, world);
    }

    private static final Item TAME_ITEM = Items.CALCITE;

    @Override
    protected void registerGoals() {
        this.goalSelector.addGoal(0,new FloatGoal(this));
        this.goalSelector.addGoal(1,new SitWhenOrderedToGoal(this));
        this.goalSelector.addGoal(2,new BreedGoal(this, 1.0));
        this.goalSelector.addGoal(3,new FollowOwnerGoal(this, 1.0, 6.0F, 2.0F));
        this.goalSelector.addGoal(4,new TemptGoal(this, 1.0, this::isFood, false));
        this.goalSelector.addGoal(5,new RandomStrollGoal(this, 1.0, 40));
        this.goalSelector.addGoal(6,new LookAtPlayerGoal(this, Player.class, 6.0F));
        this.goalSelector.addGoal(7,new RandomLookAroundGoal(this));
    }
    @Override
    public InteractionResult mobInteract(Player player, InteractionHand hand) {ItemStack stack = player.getItemInHand(hand);
        if (!this.isTame() && this.isFood(stack)) {return InteractionResult.PASS;} // por si es salvaje y asi la comida no hace n// da
        if (this.isTame() && this.isFood(stack)) {return super.mobInteract(player, hand);} // para q haga el tres secsitos si tienes comida yyy esta tameado aunq quizas cambie esto
        // Domesticar con una amatista
        if (!this.isTame() && stack.is(Items.CALCITE)) {if (!this.level().isClientSide()) {stack.consume(1, player);if (this.random.nextInt(3) == 0) {this.tame(player);this.level().broadcastEntityEvent(this, (byte) 7);} else {this.level().broadcastEntityEvent(this, (byte) 6); }}
            return InteractionResult.SUCCESS;}
        // para q se sientr o levantar si ya es tuyo
        if (this.isTame() && this.isOwnedBy(player) && hand == InteractionHand.MAIN_HAND) {if (!this.level().isClientSide()) {this.setOrderedToSit(!this.isOrderedToSit());}return InteractionResult.SUCCESS;}return super.mobInteract(player, hand);
    }

    @Override public AgeableMob getBreedOffspring(ServerLevel level, AgeableMob partner) { //aqui es lo de q se hagan bebés
        SiliCatoEntity baby = ModEntityTypes.SILI_CATO.create(level, EntitySpawnReason.BREEDING);if (baby != null && partner instanceof SiliCatoEntity other) {
            // hereda la textura de uno de los dos padres igual q los animales ayshi
            baby.setVariant(this.random.nextBoolean() ? this.getVariant() : other.getVariant());}return baby;}
    @Override
    public boolean isFood(ItemStack stack) {
        return stack.is(Items.BUDDING_AMETHYST) || stack.is(ModBlockItemsId.BUDDING_CITRINE.item())|| stack.is(ModBlockItemsId.BUDDING_ROSE.item());
    }

    public SiliCatoEntity(EntityType<? extends SiliCatoEntity> entityType, Level world) {super(entityType, world);}

    public static AttributeSupplier.Builder createSiliCatoAttributes() {
        return PathfinderMob.createMobAttributes()
                .add(Attributes.MAX_HEALTH, 5)
                .add(Attributes.TEMPT_RANGE, 10)
                .add(Attributes.MOVEMENT_SPEED, 0.3);}

    public final AnimationState idleAnimationState = new AnimationState();
    public final AnimationState sitAnimationState = new AnimationState();

    @Override
    public void tick() {
        super.tick();if (this.level().isClientSide()) {if (this.isInSittingPose()) {
                this.sitAnimationState.startIfStopped(this.tickCount);this.idleAnimationState.stop();}else {
                this.sitAnimationState.stop();if (this.getDeltaMovement().horizontalDistanceSqr() > 1.0E-6) {
                    this.idleAnimationState.stop();} else {this.idleAnimationState.startIfStopped(this.tickCount);}}}}

    // tdo esto es para lo de variantes como los cerdos o vacas y variantes, pero sin ehhh calor frio neutral
    // y eso
    private static final EntityDataAccessor<Integer> DATA_VARIANT = SynchedEntityData.defineId(SiliCatoEntity.class, EntityDataSerializers.INT);

    @Override
    protected void defineSynchedData(SynchedEntityData.Builder builder) {super.defineSynchedData(builder);builder.define(DATA_VARIANT, 0);}
    public int getVariant() {return this.entityData.get(DATA_VARIANT);}
    public void setVariant(int variant) {this.entityData.set(DATA_VARIANT, variant);}

    // guarda y carga la variante
    @Override
    public void addAdditionalSaveData(ValueOutput output) {super.addAdditionalSaveData(output);output.putInt("Variant", getVariant());}

    @Override
    public void readAdditionalSaveData(ValueInput input) {super.readAdditionalSaveData(input);setVariant(input.getIntOr("Variant", 0));}

    // Variante al azar al aparecer
    @Override
    public SpawnGroupData finalizeSpawn(ServerLevelAccessor level, DifficultyInstance difficulty, EntitySpawnReason reason, @Nullable SpawnGroupData groupData) {
        setVariant(this.random.nextInt(3));   // textura 0, 1 o 2
        return super.finalizeSpawn(level, difficulty, reason, groupData);}

    // estoy cansado jefe, aqui es para hacer q puedan aparecer en half geodes y otra features
    public static void spawnNear(WorldGenLevel level, BlockPos center, RandomSource random) {
        int count = 1 + random.nextInt(3); for (int i = 0; i < count; i++) {BlockPos p = center.offset(random.nextInt(5) - 2, 0, random.nextInt(5) - 2);boolean airAbove = level.isEmptyBlock(p) && level.isEmptyBlock(p.above());boolean solidFloor = level.getBlockState(p.below()).isFaceSturdy(level, p.below(), Direction.UP);if (airAbove && solidFloor) {SiliCatoEntity cato = ModEntityTypes.SILI_CATO.create(level.getLevel(), EntitySpawnReason.CHUNK_GENERATION);if (cato == null) {continue;}cato.snapTo(p.getX() + 0.5, p.getY(), p.getZ() + 0.5, random.nextFloat() * 360.0F, 0.0F);cato.finalizeSpawn(level, level.getCurrentDifficultyAt(p), EntitySpawnReason.CHUNK_GENERATION, null);cato.setPersistenceRequired();level.addFreshEntity(cato);}}
    }

    // sonidos ayshi
    @Override
    protected SoundEvent getAmbientSound() {
        return ModSounds.SILICATO_AMBIENT;
    }

    @Override
    protected SoundEvent getHurtSound(DamageSource damageSource) {
        return ModSounds.SILICATO_HURT;
    }

    @Override
    protected SoundEvent getDeathSound() {
        return ModSounds.SILICATO_DEATH;
    }
}