package com.regnum_lapideum.item;

import com.regnum_lapideum.entity.IronBallEntity;
import com.regnum_lapideum.entity.ModEntityTypes;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.projectile.Projectile;
import net.minecraft.world.item.CrossbowItem;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.Level;

import java.util.function.Predicate;

// Recuerda luego checar buscar como hacer q sea un arco por su cuenta, o sea no un arco pero si algo q dispare
// q fncione como un Croswbow, esta cosa se encarga de spawnear la bola de hierro q ya puse en IronBallEntity, ahi ocure
// la logica d movimiento, daño y esas weas.

public class PyriteGunItem extends CrossbowItem {

    public PyriteGunItem(Properties props) {
        super(props);
    }
    @Override
    public Predicate<ItemStack> getAllSupportedProjectiles() {
        return stack -> stack.is(ModItems.IRON_BALL);
    }
    @Override
    protected Projectile createProjectile(Level level, LivingEntity shooter, ItemStack heldItem, ItemStack projectile, boolean isCrit)
    {if (projectile.is(ModItems.IRON_BALL)) {return new IronBallEntity(ModEntityTypes.IRON_BALL, shooter, level);}
        return super.createProjectile(level, shooter, heldItem, projectile, isCrit);
    } //Aqui cambia las balas que acepta, recuerdalo para cuando meta variación  de las bolas
    // Checa la libreta d apuntes de ideas, en la nota 5 creo
    public static void initialize() {}
}