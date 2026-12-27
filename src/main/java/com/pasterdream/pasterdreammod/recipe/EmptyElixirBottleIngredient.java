package com.pasterdream.pasterdreammod.recipe;

import com.pasterdream.pasterdreammod.init.ModDataComponents;
import com.pasterdream.pasterdreammod.init.ModItems;
import com.pasterdream.pasterdreammod.init.ModRecipes;
import net.minecraft.world.item.ItemStack;
import net.neoforged.neoforge.common.crafting.ICustomIngredient;
import net.neoforged.neoforge.common.crafting.IngredientType;
import net.neoforged.neoforge.fluids.SimpleFluidContent;

import java.util.stream.Stream;

/** 空瓶允许自定义名称等无关组件，不能用严格的整栈组件匹配。 */
public enum EmptyElixirBottleIngredient implements ICustomIngredient {
    INSTANCE;

    @Override
    public boolean test(ItemStack stack) {
        return stack.is(ModItems.ELIXIR_BOTTLE.get())
                && stack.getOrDefault(ModDataComponents.ELIXIR_BOTTLE_FLUID, SimpleFluidContent.EMPTY).isEmpty();
    }

    @Override
    public Stream<ItemStack> getItems() {
        return Stream.of(ModItems.ELIXIR_BOTTLE.toStack());
    }

    @Override
    public boolean isSimple() {
        return false;
    }

    @Override
    public IngredientType<?> getType() {
        return ModRecipes.EMPTY_ELIXIR_BOTTLE.get();
    }
}
