package com.regnum_lapideum.recipes;

import com.mojang.serialization.MapCodec;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import com.regnum_lapideum.item.ModComponents;
import com.regnum_lapideum.tier.MineralSlots;
import net.minecraft.network.RegistryFriendlyByteBuf;
import net.minecraft.network.codec.StreamCodec;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraft.world.item.crafting.*;
import net.minecraft.world.item.crafting.display.RecipeDisplay;
import net.minecraft.world.item.crafting.display.SlotDisplay;
import net.minecraft.world.item.crafting.display.SmithingRecipeDisplay;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

public class MineralRemovalRecipe extends SimpleSmithingRecipe {

    public static final MapCodec<MineralRemovalRecipe> MAP_CODEC = RecordCodecBuilder.mapCodec((i) -> i.group(
            Recipe.CommonInfo.MAP_CODEC.forGetter((o) -> o.info),
            Ingredient.CODEC.fieldOf("template").forGetter((o) -> o.template),
            Ingredient.CODEC.fieldOf("base").forGetter((o) -> o.base),
            Ingredient.CODEC.fieldOf("addition").forGetter((o) -> o.addition)
    ).apply(i, MineralRemovalRecipe::new));

    public static final StreamCodec<RegistryFriendlyByteBuf, MineralRemovalRecipe> STREAM_CODEC = StreamCodec.composite(
            Recipe.CommonInfo.STREAM_CODEC, (o) -> o.info,
            Ingredient.CONTENTS_STREAM_CODEC, (o) -> o.template,
            Ingredient.CONTENTS_STREAM_CODEC, (o) -> o.base,
            Ingredient.CONTENTS_STREAM_CODEC, (o) -> o.addition,
            MineralRemovalRecipe::new
    );

    public static final RecipeSerializer<MineralRemovalRecipe> SERIALIZER = new RecipeSerializer<>(MAP_CODEC, STREAM_CODEC);

    private final Recipe.CommonInfo info;
    private final Ingredient template;
    private final Ingredient base;
    private final Ingredient addition;

    public MineralRemovalRecipe(Recipe.CommonInfo info, Ingredient template, Ingredient base, Ingredient addition) {
        super(info); this.info = info; this.template = template; this.base = base;  this.addition = addition;
    }

    @Override // aqui cambia pq hace q se remuevan los minerales en lugar de añadir
    public ItemStack assemble(final SmithingRecipeInput input) {ItemStack pieza = input.base();
        MineralSlots actuales = pieza.getOrDefault(ModComponents.MINERALS, MineralSlots.EMPTY);

        // si la pieza no tiene minerales no hay nada que quitar
        if (actuales.minerals().isEmpty()) {return ItemStack.EMPTY;}

        // quita el último mineral que se añadió
        List<String> nueva = new ArrayList<>(actuales.minerals());
        nueva.remove(nueva.size() - 1);

        ItemStack resultado = pieza.copyWithCount(1);
        if (nueva.isEmpty()) {resultado.remove(ModComponents.MINERALS);} else {resultado.set(ModComponents.MINERALS, new MineralSlots(nueva));}return resultado;
    }

    @Override
    public Optional<Ingredient> templateIngredient() {return Optional.of(this.template);}

    @Override
    public Ingredient baseIngredient() {return this.base;}

    @Override
    public Optional<Ingredient> additionIngredient() {return Optional.of(this.addition);}

    @Override
    public RecipeSerializer<MineralRemovalRecipe> getSerializer() {return SERIALIZER;}

    @Override
    protected PlacementInfo createPlacementInfo() {return PlacementInfo.create(List.of(this.template, this.base, this.addition));}

    @Override
    public List<RecipeDisplay> display() {SlotDisplay base = this.base.display(); SlotDisplay material = this.addition.display(); SlotDisplay template = this.template.display();
        // y como resultado se muestra la pieza base (en vanilla es una demo del trim
        return List.of(new SmithingRecipeDisplay(template, base, material, base, new SlotDisplay.ItemSlotDisplay(Items.SMITHING_TABLE)));
    }
}

// RAHHHHHHHHHH LA COPIA MAS DURA DEL SIGLO WAZAAAAAAAA, solo tuve q cambiar el assemble

//public class MineralAdditionsRecipe extends SimpleSmithingRecipe {
//
//
//    public static final MapCodec<MineralAdditionsRecipe> MAP_CODEC = RecordCodecBuilder.mapCodec((i) -> i.group(
//            Recipe.CommonInfo.MAP_CODEC.forGetter((o) -> o.info),
//            Ingredient.CODEC.fieldOf("template").forGetter((o) -> o.template),
//            Ingredient.CODEC.fieldOf("base").forGetter((o) -> o.base),
//            Ingredient.CODEC.fieldOf("addition").forGetter((o) -> o.addition)).apply(i, MineralAdditionsRecipe::new));
//
//    public static final StreamCodec<RegistryFriendlyByteBuf, MineralAdditionsRecipe> STREAM_CODEC = StreamCodec.composite(
//            Recipe.CommonInfo.STREAM_CODEC, (o) -> o.info,
//            Ingredient.CONTENTS_STREAM_CODEC, (o) -> o.template,
//            Ingredient.CONTENTS_STREAM_CODEC, (o) -> o.base,
//            Ingredient.CONTENTS_STREAM_CODEC, (o) -> o.addition, MineralAdditionsRecipe::new);
//
//    public static final RecipeSerializer<MineralAdditionsRecipe> SERIALIZER = new RecipeSerializer<>(MAP_CODEC, STREAM_CODEC);
//
//    private final Recipe.CommonInfo info;
//    private final Ingredient template;
//    private final Ingredient base;
//    private final Ingredient addition;
//


//    public MineralAdditionsRecipe(Recipe.CommonInfo info, Ingredient template, Ingredient base, Ingredient addition) {
//        super(info);this.info = info;this.template = template;this.base = base;this.addition = addition;}
//
//    @Override
//    public ItemStack assemble(final SmithingRecipeInput input) {ItemStack pieza = input.base();ItemStack mineral = input.addition();
//        String id = BuiltInRegistries.ITEM.getKey(mineral.getItem()).toString();
//        MineralSlots actuales = pieza.getOrDefault(ModComponents.MINERALS, MineralSlots.EMPTY);
//
//        // No se permite el mismo mineral dos veces pq asi evito cosas de balance
//        if (actuales.minerals().contains(id)) {return ItemStack.EMPTY;}
//
//        // aqui suma los slots que ya están usados
//        int usados = 0;
//        for (String existente : actuales.minerals()) {usados += MineralSlots.cost(existente); }
//        // y si no cabe el nuevo mineral, no hay resultado
//        if (usados + MineralSlots.cost(id) > MAX_SLOTS) { return ItemStack.EMPTY;}
//
//        // Copia la pieza y le agrega el mineral
//        List<String> nueva = new ArrayList<>(actuales.minerals());nueva.add(id);
//        ItemStack resultado = pieza.copyWithCount(1);resultado.set(ModComponents.MINERALS, new MineralSlots(nueva));return resultado;
//    }
//
//    @Override public Optional<Ingredient> templateIngredient() {
//        return Optional.of(this.template);
//    }
//    @Override public Ingredient baseIngredient() {
//        return this.base;
//    }
//    @Override public Optional<Ingredient> additionIngredient() {
//        return Optional.of(this.addition);
//    }
//    @Override public RecipeSerializer<MineralAdditionsRecipe> getSerializer() {
//        return SERIALIZER;
//    }
//    @Override protected PlacementInfo createPlacementInfo() {return PlacementInfo.create(List.of(this.template, this.base, this.addition));}
//
//    @Override
//    public List<RecipeDisplay> display() {SlotDisplay base = this.base.display();SlotDisplay material = this.addition.display();SlotDisplay template = this.template.display();
//        // y como resultado se muestra la pieza base (en vanilla es una demo del trim
//        return List.of(new SmithingRecipeDisplay(template, base, material, base, new SlotDisplay.ItemSlotDisplay(Items.SMITHING_TABLE)));}
//}