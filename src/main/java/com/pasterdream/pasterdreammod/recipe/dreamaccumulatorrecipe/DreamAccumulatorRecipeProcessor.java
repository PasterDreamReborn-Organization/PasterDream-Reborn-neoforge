package com.pasterdream.pasterdreammod.recipe.dreamaccumulatorrecipe;

import net.minecraft.world.item.ItemStack;

public class DreamAccumulatorRecipeProcessor
{
    public static ItemStack processor(ItemStack recipeOutput, ItemStack inventoryOutput)
    {
        if(recipeOutput.isEmpty())
        {
            return null;
        }

        if(ItemStack.isSameItemSameComponents(recipeOutput, inventoryOutput) && recipeOutput.getCount() + inventoryOutput.getCount() <= recipeOutput.getMaxStackSize())
        {
            ItemStack output = inventoryOutput.copy();
            output.grow(recipeOutput.getCount());
            return output;
        }
            else
            {
                if(inventoryOutput.isEmpty())
                {
                    return recipeOutput.copy();
                }
                    else
                    {
                        return null;
                    }
            }
    }
}
