package com.regnum_lapideum.item;

import net.minecraft.world.item.Item;
import net.minecraft.world.item.ToolMaterial;

public class RockHammerItem extends Item {
// recuerda cambiarle la logica para q no sea solo como un pico de hierro pq si no pierde el chiste xd
    public RockHammerItem(ToolMaterial material, Properties props) {
        super(props.pickaxe(material, 1.0F, -2.8F));
    } public static void initialize() {}
}