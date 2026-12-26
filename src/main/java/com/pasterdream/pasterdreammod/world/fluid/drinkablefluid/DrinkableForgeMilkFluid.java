package com.pasterdream.pasterdreammod.world.fluid.drinkablefluid;

import net.minecraft.world.food.FoodProperties;
import net.neoforged.neoforge.fluids.BaseFlowingFluid;

public class DrinkableForgeMilkFluid extends BaseFlowingFluid.Source implements IDrinkableFluid
{
    public DrinkableForgeMilkFluid(BaseFlowingFluid.Properties properties)
    {
        super(properties);
    }

    @Override
    public int getSingleDrinkAmount()
    {
        return 125;
    }

    @Override
    public int getSingleDrinkTicks()
    {
        return 24;
    }

    @Override
    public FoodProperties getFoodProperties()
    {
        return new FoodProperties.Builder().alwaysEdible().build();
    }
}