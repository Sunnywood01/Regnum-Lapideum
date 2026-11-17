package com.regnum_lapideum.entity.ai;

import com.regnum_lapideum.entity.BoreEntity;
import com.regnum_lapideum.projectile.RockProjectile;
import net.minecraft.sounds.SoundEvent;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.ai.goal.Goal;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;

import java.util.EnumSet;

public class BoreRockThrowGoal extends Goal {
    private final BoreEntity bore;
    private int cooldown;

    public BoreRockThrowGoal(BoreEntity bore) {
        this.bore = bore;
        this.setFlags(EnumSet.of(Goal.Flag.MOVE, Goal.Flag.LOOK));
    }

    @Override public boolean canUse() {
        LivingEntity target = this.bore.getTarget();
        if (target == null|| !target.isAlive()) return false;
        double dist=bore.distanceToSqr(target);
        return dist > 36 && dist < 256 && bore.hasLineOfSight(target); // recuerda q POR ALGUN MOTIVO ñas distancias se dividen entre 6
    }

    @Override public void start() {cooldown = 10;bore.getNavigation().stop();
    }

    @Override public boolean requiresUpdateEveryTick() {return true;
    }

    @Override public void tick() {
        LivingEntity target = this.bore.getTarget();
        if (target == null) return;
        bore.getLookControl().setLookAt(target, 30.0F, 30.0F);

        if (cooldown-- <= 0) {
            ItemStack stack = new ItemStack(bore.getRandom().nextBoolean()? Items.DRIPSTONE_BLOCK : Items.POINTED_DRIPSTONE);
            RockProjectile rock = new RockProjectile(bore.level(), bore, stack);
            double dx = target.getX() - this.bore.getX();
            double dy = target.getY(0.5) - rock.getY();
            double dz = target.getZ() - this.bore.getZ();
            double horizontal = Math.sqrt(dx * dx + dz * dz);

            rock.shoot(dx, dy + horizontal * 0.2,dz,1.3F,4F);
            bore.level().addFreshEntity(rock);
            bore.playSound(SoundEvents.DRIPSTONE_BLOCK_BREAK, 1.0F, 1.0F);
            cooldown = 30;
        }
    }
}

