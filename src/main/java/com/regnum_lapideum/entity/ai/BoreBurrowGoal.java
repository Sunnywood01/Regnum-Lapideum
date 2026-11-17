package com.regnum_lapideum.entity.ai;

import com.regnum_lapideum.entity.BoreEntity;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.core.particles.BlockParticleOption;
import net.minecraft.core.particles.ParticleTypes;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.util.RandomSource;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.Mob;
import net.minecraft.world.entity.ai.goal.Goal;
import net.minecraft.world.item.Item;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.phys.AABB;

import java.util.EnumSet;

public class BoreBurrowGoal extends Goal {
    private final BoreEntity bore;
    private int phase; // 0 = cavando, 1 = bajo tierra, 2 = terminado
    private int timer;
    private int nextBurrowTick;
    private BlockPos emergePos;

    public BoreBurrowGoal(BoreEntity bore) {
        this.bore = bore;
        this.setFlags(EnumSet.of(Goal.Flag.MOVE, Goal.Flag.LOOK));
    }

    @Override
    public void start() {
        bore.level().broadcastEntityEvent(bore, (byte) 4); // avisa al cliente
        phase = 0;
        timer = 20;
        bore.getNavigation().stop();
    }

    @Override public boolean canUse() {
        LivingEntity target = bore.getTarget(); if (target == null || !target.isAlive() || !bore.onGround()) return false;
        if (bore.tickCount < nextBurrowTick || bore.getRandom().nextInt(15) != 0) return false;
        emergePos = findEmergePos(target); return emergePos != null;
    }

    @Override public boolean canContinueToUse() {return phase != 2;
    }

    @Override public boolean requiresUpdateEveryTick() {return true;
    }

    @Override
    public void tick() {
        if (!(bore.level() instanceof ServerLevel level)) return;
        if (phase == 0) {
            dust(level, bore.blockPosition(), 6);
            if (timer % 5 == 0) bore.playSound(SoundEvents.STONE_BREAK, 1.0F, 0.7F);
            if (--timer <= 0) {
                bore.setInvisible(true);
                bore.setInvulnerable(true); // para q no reciba hits en mitad de AJSDAA
                phase = 1;
                timer = 20;
            }
        } else if (phase == 1) {
            dust(level, emergePos, 3); // avisa dnde va a salir
            if (--timer <= 0) {
                bore.snapTo(emergePos.getX() + 0.5, emergePos.getY(), emergePos.getZ() + 0.5, bore.getYRot(), 0.0F);
                bore.setInvisible(false); bore.level().broadcastEntityEvent(bore, (byte) 5);
                bore.setInvulnerable(false);
                burst(level);
                nextBurrowTick = bore.tickCount + 100;
                phase = 2;
            }
        }
    }

    @Override
    public void stop() {// x seguridad para q si la meta se interrumpe nunca quede invisible
        bore.setInvisible(false);bore.setInvulnerable(false);phase = 2;
        bore.level().broadcastEntityEvent(bore, (byte) 5);
    }

    private void burst(ServerLevel level) { // aqui es lo de la explosion para cuando salga de el estado de burrowed
        // ya vi como solo replicar la del creeper lol
        dust(level, emergePos, 30);
        level.explode(bore,
                emergePos.getX() + 0.5, emergePos.getY() + 0.5, emergePos.getZ() + 0.5,
                2.0F, Level.ExplosionInteraction.NONE);
    }

    private void dust(ServerLevel level, BlockPos pos, int count) { // el polvo solo seran particulas random
        BlockState state = level.getBlockState(pos.below());if (state.isAir()) return;
        level.sendParticles(new BlockParticleOption(ParticleTypes.BLOCK, state),
                pos.getX() + 0.5, pos.getY() + 0.1, pos.getZ() + 0.5, count, 0.4, 0.1, 0.4, 0.05);
    }

    private BlockPos findEmergePos(LivingEntity target) { // odio esto lalalallalalal ESONENFANFNKA AKML AIJ QJ0Q 9Q J0E QEJ
        Level level = bore.level();RandomSource random = bore.getRandom();
        for (int i = 0; i < 12; i++) {double angle = random.nextDouble() * Math.PI * 2;double r = 3 + random.nextInt(4);BlockPos base = BlockPos.containing(
                    target.getX()+ Math.cos(angle)* r, target.getY(), target.getZ() + Math.sin(angle) * r);
            for (int dy = 3; dy >= -3; dy--) {BlockPos p = base.above(dy);if (level.isEmptyBlock(p) && level.isEmptyBlock(p.above())
                        && level.getBlockState(p.below()).isFaceSturdy(level, p.below(), Direction.UP)) {return p;
            }}}return null; //mejor esto a hacer block varaitons adawoienwodqmod 3d edw
    }
}
