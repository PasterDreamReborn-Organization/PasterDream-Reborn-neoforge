package com.pasterdream.pasterdreammod.compat.jei.brewingrecipe;

import com.pasterdream.pasterdreammod.PasterDreamMod;
import mezz.jei.api.recipe.vanilla.IJeiBrewingRecipe;
import net.minecraft.core.component.DataComponents;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.alchemy.PotionContents;

import java.util.List;

public class FortuneJellyJeiBrewingRecipe implements IJeiBrewingRecipe {
    private final List<ItemStack> inputs;
    private final List<ItemStack> ingredients;
    private final ItemStack output;
    private final int brewingSteps;

    public FortuneJellyJeiBrewingRecipe(List<ItemStack> inputs, List<ItemStack> ingredients, ItemStack output, int brewingSteps) {
        this.inputs = inputs;
        this.ingredients = ingredients;
        this.output = output;
        this.brewingSteps = brewingSteps;
    }

    @Override
    public List<ItemStack> getPotionInputs() {
        return inputs;
    }

    @Override
    public List<ItemStack> getIngredients() {
        return ingredients;
    }

    @Override
    public ItemStack getPotionOutput() {
        return output;
    }

    @Override
    public int getBrewingSteps() {
        return brewingSteps;
    }

    @Override
    public ResourceLocation getUid()
    {
        ResourceLocation itemId = BuiltInRegistries.ITEM.getKey(output.getItem());
        PotionContents contents = output.getOrDefault(DataComponents.POTION_CONTENTS, PotionContents.EMPTY);
        ResourceLocation potionId = contents.potion()
                .map(holder -> BuiltInRegistries.POTION.getKey(holder.value()))
                .orElse(null);
        String path = "fortune_jelly_brewing/" + itemId.getPath() + "/"
                + (potionId == null ? "unknown" : potionId.getNamespace() + "_" + potionId.getPath());
        return ResourceLocation.fromNamespaceAndPath(PasterDreamMod.MOD_ID, path);
    }
}
