package com.pasterdream.pasterdreammod.world.fluid.drinkablefluid._250mb;

import com.pasterdream.pasterdreammod.init.ModFluids;
import net.minecraft.network.chat.Component;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.food.FoodProperties;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.TooltipFlag;
import net.minecraft.world.level.Level;
import net.neoforged.neoforge.fluids.FluidStack;
import net.neoforged.neoforge.fluids.FluidType;
import org.jetbrains.annotations.Nullable;

import java.util.List;

public class HoneyJuiceFluid extends _250mbFluid
{
    @Override
    public FluidType getFluidType()
    {
        return ModFluids.HONEY_JUICE_TYPE.get();
    }

    @Override
    public boolean isCanDrink(LivingEntity livingEntity, FluidStack fluidStack)
    {
        return fluidStack.getAmount() >= 250;
    }

    @Override
    public FoodProperties getFoodProperties()
    {
        return new FoodProperties.Builder().nutrition(6).saturationModifier(0.5f).alwaysEdible().build();
    }

    public void onDrinkSuccess(ItemStack itemStack, LivingEntity livingEntity, Level level)
    {
        if (!level.isClientSide())
        {
            livingEntity.getActiveEffects().stream().map(MobEffectInstance::getEffect).filter(effect -> !effect.value().isBeneficial()).toList().forEach(livingEntity::removeEffect);
        }
    }

    @Override
    public void onDrinkFail(ItemStack itemStack, LivingEntity livingEntity, Level level)
    {
        if (!level.isClientSide() && livingEntity instanceof Player player)
        {
            player.displayClientMessage(Component.translatable("fluid.pasterdream.流体不足，需要").append("250mB"), false);
        }
    }

    public void addonTooltip(ItemStack itemStack, @Nullable Level level, List<Component> tooltip, TooltipFlag flag)
    {
        tooltip.add(Component.translatable("tooltip.pasterdreammod.glass_cup_of_honey_juice"));
    }
}