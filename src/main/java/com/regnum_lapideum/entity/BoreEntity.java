package com.regnum_lapideum.entity;

import com.regnum_lapideum.entity.ai.BoreBurrowGoal;
import com.regnum_lapideum.entity.ai.BoreRockThrowGoal;
import com.regnum_lapideum.sounds.ModSounds;
import net.minecraft.sounds.SoundEvent;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.world.damagesource.DamageSource;
import net.minecraft.world.entity.AnimationState;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.PathfinderMob;

import net.minecraft.world.entity.ai.Brain;
import net.minecraft.world.entity.ai.attributes.AttributeSupplier;
import net.minecraft.world.entity.ai.attributes.Attributes;
import net.minecraft.world.entity.ai.behavior.RandomStroll;
import net.minecraft.world.entity.ai.goal.*;
import net.minecraft.world.entity.ai.goal.target.NearestAttackableTargetGoal;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.level.Level;

public class BoreEntity extends PathfinderMob {
    public BoreEntity(Level world) {
        this(ModEntityTypes.BORE, world);
    }
    public final AnimationState idleAnimationState = new AnimationState();
    public final AnimationState burrowAnimationState = new AnimationState();

    @Override public void tick() {super.tick();
        if (this.level().isClientSide()) {if (this.burrowAnimationState.isStarted()) {
                this.idleAnimationState.stop();}
        else {this.idleAnimationState.startIfStopped(this.tickCount);}}
    }
    @Override public void handleEntityEvent(byte id) {
        if (id == 4) {this.burrowAnimationState.start(this.tickCount);} // empieza a excavar
        else if (id == 5) {this.burrowAnimationState.stop(); } // y aqui termina waza
        else {super.handleEntityEvent(id);}
    }
    @Override
    protected void registerGoals() {
        this.goalSelector.addGoal(0, new FloatGoal(this));
        this.goalSelector.addGoal(1, new BoreBurrowGoal(this));
        this.goalSelector.addGoal(2, new BoreRockThrowGoal(this));
        this.goalSelector.addGoal(3, new MeleeAttackGoal(this, 1.0D, false));
        this.goalSelector.addGoal(4, new RandomStrollGoal(this, 1.0D));
        this.goalSelector.addGoal(5, new LookAtPlayerGoal(this, Player.class, 8.0F));
        this.goalSelector.addGoal(5, new RandomLookAroundGoal(this));

        this.targetSelector.addGoal(1, new NearestAttackableTargetGoal<>(this, Player.class, true));
    }
    public BoreEntity(EntityType<? extends BoreEntity> entityType, Level world) {super(entityType, world);}

    @Override
    public boolean isPickable() {
        return !this.isInvisible() && super.isPickable(); // no golpeable bajo tierra
    }

    @Override
    public Brain<? extends LivingEntity> getBrain() {
        return super.getBrain();
    }

    public static AttributeSupplier.Builder createBoreAttributes() {
        return PathfinderMob.createMobAttributes()
                .add(Attributes.MAX_HEALTH, 40)
                .add(Attributes.ATTACK_KNOCKBACK, 1.2)
                .add(Attributes.KNOCKBACK_RESISTANCE, 1)
                .add(Attributes.ATTACK_DAMAGE, 8)
                .add(Attributes.MOVEMENT_SPEED, 0.25);
    }

   @Override protected SoundEvent getHurtSound(DamageSource damageSource) {
        return ModSounds.BORE_HURT;
    }
}
