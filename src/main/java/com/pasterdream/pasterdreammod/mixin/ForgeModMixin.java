package com.pasterdream.pasterdreammod.mixin;

import com.pasterdream.pasterdreammod.world.fluid.drinkablefluid.DrinkableForgeMilkFluid;
import net.neoforged.neoforge.common.NeoForgeMod;
import net.neoforged.neoforge.fluids.BaseFlowingFluid;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Redirect;

@Mixin(NeoForgeMod.class)
public class ForgeModMixin
{
    @Redirect(method = "lambda$registerFluids$76(Lnet/neoforged/neoforge/registries/RegisterEvent$RegisterHelper;)V",
            at = @At(value = "NEW", target = "net/neoforged/neoforge/fluids/BaseFlowingFluid$Source"),
            remap = false)
    private static BaseFlowingFluid.Source pasterdream$createDrinkableMilk(BaseFlowingFluid.Properties properties)
    {
        return new DrinkableForgeMilkFluid(properties);
    }
}