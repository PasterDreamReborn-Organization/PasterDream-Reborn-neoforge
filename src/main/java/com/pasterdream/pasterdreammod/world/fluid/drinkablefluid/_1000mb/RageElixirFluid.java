package com.pasterdream.pasterdreammod.world.fluid.drinkablefluid._1000mb;

import com.pasterdream.pasterdreammod.init.ModAttributes;
import com.pasterdream.pasterdreammod.init.ModFluids;
import com.pasterdream.pasterdreammod.init.ModSounds;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.network.chat.Component;
import net.minecraft.sounds.SoundSource;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.ai.attributes.AttributeInstance;
import net.minecraft.world.entity.ai.attributes.AttributeModifier;
import net.minecraft.world.entity.ai.attributes.Attributes;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.food.FoodProperties;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.TooltipFlag;
import net.minecraft.world.level.Level;
import net.neoforged.neoforge.capabilities.Capabilities;
import net.neoforged.neoforge.fluids.FluidStack;
import net.neoforged.neoforge.fluids.FluidType;
import net.neoforged.neoforge.fluids.capability.IFluidHandler;
import org.jetbrains.annotations.Nullable;

import java.util.List;

public class RageElixirFluid extends _1000mbFluid
{
    @Override
    public FluidType getFluidType()
    {
        return ModFluids.RAGE_ELIXIR_TYPE.get();
    }

    @Override
    public boolean isCanDrink(LivingEntity livingEntity, FluidStack fluidStack)
    {
        AttributeInstance skillCdAttr = livingEntity.getAttribute(ModAttributes.SKILL_COOLDOWN_REDUCTION);
        AttributeInstance attackDamageAttr = livingEntity.getAttribute(Attributes.ATTACK_DAMAGE);
        return (skillCdAttr != null && skillCdAttr.getModifier(ModAttributes.SKILL_CD_ID) == null) || (attackDamageAttr != null && attackDamageAttr.getModifier(ModAttributes.ATTACK_DAMAGE_ID) == null);
    }

    @Override
    public FoodProperties getFoodProperties()
    {
        return new FoodProperties.Builder().alwaysEdible().build();
    }

    @Override
    public void onDrinkSuccess(ItemStack itemStack, LivingEntity livingEntity, Level level)
    {
        if (!level.isClientSide)
        {
            AttributeInstance skillCdAttr = livingEntity.getAttribute(ModAttributes.SKILL_COOLDOWN_REDUCTION);
            AttributeInstance attackDamageAttr = livingEntity.getAttribute(Attributes.ATTACK_DAMAGE);

            if (skillCdAttr != null)
            {
                skillCdAttr.addPermanentModifier(new AttributeModifier(ModAttributes.SKILL_CD_ID, 0.15, AttributeModifier.Operation.ADD_VALUE));
            }

            if (attackDamageAttr != null)
            {
                attackDamageAttr.addPermanentModifier(new AttributeModifier(ModAttributes.ATTACK_DAMAGE_ID, 0.2, AttributeModifier.Operation.ADD_MULTIPLIED_TOTAL));
            }

            if (livingEntity instanceof Player player)
            {
                level.playSound(null, livingEntity.getX(), livingEntity.getY(), livingEntity.getZ(), ModSounds.AWAKE.get(), SoundSource.PLAYERS, 1.0F, 1.0F);
                player.displayClientMessage(Component.translatable("item.pasterdream.elixir_bottle_of_rage_elixir.client.success"), false);
            }
        }
    }

    @Override
    public void onDrinkFail(ItemStack itemStack, LivingEntity livingEntity, Level level)
    {
        if(!level.isClientSide() && livingEntity instanceof Player player)
        {
            IFluidHandler handler = itemStack.getCapability(Capabilities.FluidHandler.ITEM);
            FluidStack fluidStack = handler != null ? handler.getFluidInTank(0) : FluidStack.EMPTY;
            if(fluidStack.getAmount() < 1000)
            {
                player.displayClientMessage(Component.translatable("fluid.pasterdream.流体不足，需要").append("1000mB"), false);
            }
            else
            {
                player.displayClientMessage(Component.translatable("item.pasterdream.elixir_bottle_of_rage_elixir.client.fail"), false);
            }
        }
    }

    @Override
    public void addonTooltip(ItemStack itemStack, @Nullable Level level, List<Component> tooltip, TooltipFlag flag)
    {
        tooltip.add(Component.translatable("tooltip.pasterdreammod.elixir_bottle_of_rage_elixir.1"));
        tooltip.add(Component.translatable("tooltip.pasterdreammod.elixir_bottle_of_rage_elixir.2"));
    }

    public static CompoundTag getHaveThisFluidItemNBT(int amount)
    {
        CompoundTag Fluid = new CompoundTag();
        Fluid.putInt("Amount", amount);
        Fluid.putString("FluidName", "pasterdream:rage_elixir");
        return Fluid;
    }
}