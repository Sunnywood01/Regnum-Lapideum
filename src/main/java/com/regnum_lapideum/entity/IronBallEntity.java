package com.regnum_lapideum.entity;

import com.regnum_lapideum.item.ModItems;
import net.minecraft.network.syncher.SynchedEntityData;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.projectile.ItemSupplier;
import net.minecraft.world.entity.projectile.Projectile;
import net.minecraft.world.entity.projectile.ProjectileUtil;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.Level;
import net.minecraft.world.phys.BlockHitResult;
import net.minecraft.world.phys.HitResult;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.phys.EntityHitResult;
import net.minecraft.world.phys.Vec3;

// Recuerda checar las clases: Projectile, AbstractArrow, CrossbowItem, ProjectileUtil, HitResult yyyyy ya creo
// Esta madre va en conjunto con la pistola d pirita, ahi se hace la logica
// Si m da mucha hueva luego pidele ayuda a una IA, pero ps aprende w

public class IronBallEntity extends Projectile implements ItemSupplier {

    private static final double GRAVITY = 0.05;
    // Aqui cambia la gravedad de la bola d hierro
    public IronBallEntity(EntityType<IronBallEntity> type, Level level) {super(type, level);}
    public IronBallEntity(EntityType<IronBallEntity> type, LivingEntity owner, Level level) {
        this(type, level);this.setOwner(owner);this.setPos(owner.getX(), owner.getEyeY() - 0.1F, owner.getZ());}

    @Override
    protected void onHitEntity(EntityHitResult hitResult) {
        super.onHitEntity(hitResult);Entity target = hitResult.getEntity();
        if (this.getOwner() instanceof LivingEntity owner) {target.hurt(this.damageSources().mobProjectile
                (this, owner), 16.0F);}
        else {target.hurt(this.damageSources().generic(), 16.0F);}
        // Esto controa el daño, recuerda q 2 = 1 cora
        this.discard();
    }
    @Override
    protected void onHitBlock(BlockHitResult hitResult) {
        super.onHitBlock(hitResult);
        if (!this.level().isClientSide()) {
            this.discard(); // esto hace q la bola desaparezac al chocar con un bloque
        }
    }

    @Override
    protected void defineSynchedData(SynchedEntityData.Builder builder) {}
    @Override
    public ItemStack getItem() {
        return new ItemStack(ModItems.IRON_BALL);} //Este es el q clasifica d q item proviene la entidad
    @Override
    public void tick() {
        super.tick();
        if (!this.isAlive()) {return;}
        Vec3 movement = this.getDeltaMovement();
        HitResult hitResult = ProjectileUtil.getHitResultOnMoveVector(this, this::canHitEntity);
        if (hitResult.getType() != HitResult.Type.MISS) {this.onHit(hitResult);if (!this.isAlive()) {return;}}
        this.setPos(this.position().add(movement));
        this.setDeltaMovement(movement.x, movement.y - GRAVITY, movement.z);
        //el movimiento de la entidad golpeada se calcula aca, es el knockback basicamente, detecta si esta viva lo
        // q holpee y ya aplica el moviemiento, busca guias para cambiar cómo moverlo más o menos, para la idea de
        // Bolas d amatista q aplican knockback extra
    }
}