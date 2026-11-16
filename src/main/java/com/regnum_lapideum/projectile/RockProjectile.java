package com.regnum_lapideum.projectile;

import com.regnum_lapideum.entity.ModEntityTypes;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.projectile.throwableitemprojectile.ThrowableItemProjectile;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraft.world.level.Level;
import net.minecraft.world.phys.EntityHitResult;
import net.minecraft.world.phys.HitResult;

public class RockProjectile extends ThrowableItemProjectile {

    public RockProjectile(EntityType<? extends RockProjectile> type, Level level) {
        super(type, level);
    }

    public RockProjectile(Level level, LivingEntity owner, ItemStack stack) {
        super(ModEntityTypes.ROCK, owner, level, stack);
    }

    @Override
    protected Item getDefaultItem() {return Items.DRIPSTONE_BLOCK;}

    @Override
    protected void onHitEntity(EntityHitResult result) {
        super.onHitEntity(result);if (this.level() instanceof ServerLevel serverLevel) {result.getEntity().hurtServer(serverLevel, this.damageSources()
                    .thrown(this, this.getOwner()), 5.0F);
        }
    }

    @Override
    protected void onHit(HitResult result) {super.onHit(result);if (!this.level().isClientSide()) {this.discard();}
    }
}
