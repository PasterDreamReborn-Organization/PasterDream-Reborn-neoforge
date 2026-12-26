package com.pasterdream.pasterdreammod.compat.jei.weaponworkshopcraftingtablerecipe;

import com.pasterdream.pasterdreammod.helper.pasterdreamingredient.ItemIngredient;
import com.pasterdream.pasterdreammod.world.block.machine.weaponworkshop.craftingtable.WeaponWorkshopCraftingTableRecipe;
import net.minecraft.resources.ResourceLocation;

import java.util.List;

public class WeaponWorkshopCraftingTableJEIRecipe
{
    private final ResourceLocation recipeId;
    private final List<ItemIngredient> inputItemIngredients;
    private final ItemIngredient enhanceStoneItemIngredient;
    private final ItemIngredient outputItemIngredient;

    public WeaponWorkshopCraftingTableJEIRecipe(ResourceLocation recipeId, WeaponWorkshopCraftingTableRecipe recipe)
    {
        this.recipeId = recipeId;
        this.inputItemIngredients = recipe.getInputItemIngredients() != null ? recipe.getInputItemIngredients() : List.of();
        this.enhanceStoneItemIngredient = recipe.getEnhanceStone() != null ? recipe.getEnhanceStone() : ItemIngredient.empty();
        this.outputItemIngredient = recipe.getOutputItemIngredients();
    }

    public ResourceLocation getRecipeId()
    {
        return recipeId;
    }

    public List<ItemIngredient> getInputItemIngredients()
    {
        return inputItemIngredients;
    }

    public ItemIngredient getEnhanceStoneItemIngredients()
    {
        return enhanceStoneItemIngredient;
    }

    public ItemIngredient getOutputItemIngredients()
    {
        return outputItemIngredient;
    }
}
