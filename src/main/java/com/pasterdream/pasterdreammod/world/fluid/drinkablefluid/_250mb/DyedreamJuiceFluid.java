package com.pasterdream.pasterdreammod.world.fluid.drinkablefluid._250mb;

import com.pasterdream.pasterdreammod.init.ModFluids;
import net.minecraft.world.food.FoodProperties;
import net.neoforged.neoforge.fluids.FluidType;

public class DyedreamJuiceFluid extends _250mbFluid
{
    @Override
    public FluidType getFluidType()
    {
        return ModFluids.DYEDREAM_JUICE_TYPE.get();
    }

    @Override
    public FoodProperties getFoodProperties()
    {
        return new FoodProperties.Builder().nutrition(1).saturationModifier(0.5f).alwaysEdible().build();
    }

    @Override
    public double meltDreamEnergyAdd()
    {
        return 0.2;
    }
}