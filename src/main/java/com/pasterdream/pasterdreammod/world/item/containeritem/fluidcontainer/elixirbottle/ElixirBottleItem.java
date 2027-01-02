package com.pasterdream.pasterdreammod.world.item.containeritem.fluidcontainer.elixirbottle;

import com.pasterdream.pasterdreammod.capability.meltdreamenergy.MeltDreamEnergyHelper;
import com.pasterdream.pasterdreammod.capability.san.SanHelper;
import com.pasterdream.pasterdreammod.helper.drinkandfoodproperties.FoodValueTooltips;
import com.pasterdream.pasterdreammod.helper.stringhelper.FormatEffect;
import com.pasterdream.pasterdreammod.world.fluid.drinkablefluid.IDrinkableFluid;
import net.minecraft.ChatFormatting;
import net.minecraft.client.renderer.BlockEntityWithoutLevelRenderer;
import net.minecraft.network.chat.Component;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.InteractionResultHolder;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.food.FoodProperties;
import net.minecraft.world.item.*;
import net.minecraft.world.level.Level;
import net.neoforged.neoforge.capabilities.Capabilities;
import net.neoforged.neoforge.client.extensions.common.IClientItemExtensions;
import net.neoforged.neoforge.fluids.FluidStack;
import net.neoforged.neoforge.fluids.capability.IFluidHandler;
import org.jetbrains.annotations.Nullable;

import java.util.List;
import java.util.function.Consumer;

public class ElixirBottleItem extends Item
{
    public ElixirBottleItem(Properties properties)
    {
        super(properties);
    }

    @Override
    public Component getName(ItemStack itemStack)
    {
        // 装液后不再在名称中拼接流体信息，统一显示紫色「灵药瓶」；流体名称/容量改在 tooltip 展示
        if (!getElixirBottleFluidStack(itemStack).isEmpty())
        {
            return Component.translatable("item.pasterdream.elixir_bottle").withStyle(ChatFormatting.LIGHT_PURPLE);
        }
        return Component.translatable("item.pasterdream.elixir_bottle");
    }

    @Override
    public void appendHoverText(ItemStack itemStack, Item.TooltipContext context, List<Component> tooltip, TooltipFlag flag)
    {
        super.appendHoverText(itemStack, context, tooltip, flag);

        FluidStack fluidStack = getElixirBottleFluidStack(itemStack);

        if(fluidStack.isEmpty())
        {
            tooltip.add(Component.translatable("tooltip.pasterdream.空").withStyle(ChatFormatting.GRAY));
            tooltip.add(Component.translatable("tooltip.pasterdream.总容量:").append("1000 mB").withStyle(ChatFormatting.GRAY));
            return;
        }

        tooltip.add(Component.translatable("pasterdream.tooltip.elixir_capacity").append(fluidStack.getAmount() + "mB").withStyle(ChatFormatting.GRAY));

        if(fluidStack.getFluid() instanceof IDrinkableFluid iDrinkableFluid)
        {
            if(iDrinkableFluid.isShowFluidName())
            {
                tooltip.add(fluidStack.getDisplayName());
            }
            iDrinkableFluid.addonTooltip(itemStack, null, tooltip, flag);
            tooltip.add(Component.translatable("tooltip.pasterdream.每次饮用:").append(" " + iDrinkableFluid.getSingleDrinkAmount() + "mB").withStyle(ChatFormatting.BLUE));
            tooltip.add(Component.translatable("tooltip.pasterdream.饮用时长:").append(" " + iDrinkableFluid.getSingleDrinkTicks() + "ticks").withStyle(ChatFormatting.BLUE));
            FoodValueTooltips.appendSanTooltip(tooltip, iDrinkableFluid.sanAdd());
            FoodValueTooltips.appendMeltDreamEnergyTooltip(tooltip, iDrinkableFluid.meltDreamEnergyAdd());
            if(iDrinkableFluid.getFoodProperties() != null)
            {
                FoodValueTooltips.appendFoodNutritionTooltip(tooltip, iDrinkableFluid.getFoodProperties().nutrition());
                FoodValueTooltips.appendFoodSaturationTooltip(tooltip, iDrinkableFluid.getFoodProperties().saturation());
                for (FoodProperties.PossibleEffect effectPair : iDrinkableFluid.getFoodProperties().effects())
                {
                    tooltip.add(FormatEffect.formate(effectPair.effect()));
                }
            }
        }
        else
        {
            tooltip.add(fluidStack.getDisplayName());
            tooltip.add(Component.translatable("tooltip.pasterdream.不可饮用").withStyle(ChatFormatting.RED));
        }
    }

    @Override
    public InteractionResultHolder<ItemStack> use(Level level, Player player, InteractionHand interactionHand)
    {
        ItemStack itemStack = player.getItemInHand(interactionHand);
        FluidStack fluidStack = getElixirBottleFluidStack(itemStack);

        if (!fluidStack.isEmpty() && fluidStack.getFluid() instanceof IDrinkableFluid iDrinkableFluid)
        {
            if(iDrinkableFluid.isCanDrink(player, fluidStack))
            {
                player.startUsingItem(interactionHand);
                return InteractionResultHolder.consume(itemStack);
            }
            else
            {
                iDrinkableFluid.onDrinkFail(itemStack, player, level);
                return InteractionResultHolder.fail(itemStack);
            }
        }
        else
        {
            return InteractionResultHolder.fail(itemStack);
        }
    }

    @Override
    public int getUseDuration(ItemStack itemStack, LivingEntity livingEntity)
    {
        FluidStack fluidStack = getElixirBottleFluidStack(itemStack);
        if (!fluidStack.isEmpty() && fluidStack.getFluid() instanceof IDrinkableFluid iDrinkableFluid)
        {
            int time = iDrinkableFluid.getSingleDrinkTicks();
            int drinkAmount = iDrinkableFluid.getSingleDrinkAmount();
            return fluidStack.getAmount() >= drinkAmount ? time : (time * fluidStack.getAmount() / drinkAmount);
        }
        else
        {
            return 32;
        }
    }

    @Override
    public UseAnim getUseAnimation(ItemStack itemStack)
    {
        return UseAnim.DRINK;
    }

    @Override
    public ItemStack finishUsingItem(ItemStack itemStack, Level level, LivingEntity livingEntity)
    {
        if (!level.isClientSide)
        {
            FluidStack fluidStack = getElixirBottleFluidStack(itemStack);
            if (!fluidStack.isEmpty() && fluidStack.getFluid() instanceof IDrinkableFluid iDrinkableFluid)
            {
                int fluidAmountInElixirBottle = fluidStack.getAmount();
                int drinkAmount = iDrinkableFluid.getSingleDrinkAmount();
                FoodProperties foodProperties = iDrinkableFluid.getFoodProperties();
                boolean needConsume = true;
                double magnification = fluidAmountInElixirBottle >= drinkAmount ? 1 : (double)fluidAmountInElixirBottle / drinkAmount;

                if(livingEntity instanceof Player player)
                {
                    if (foodProperties != null)
                    {
                        player.getFoodData().eat((int)(foodProperties.nutrition() * magnification), (float)(foodSaturationModifier(foodProperties) * magnification));
                    }

                    if (player instanceof ServerPlayer serverPlayer)
                    {
                        if (iDrinkableFluid.sanAdd() != 0)
                        {
                            SanHelper.addPlayerSanAndSync(serverPlayer, iDrinkableFluid.sanAdd() * magnification);
                        }

                        if (iDrinkableFluid.meltDreamEnergyAdd() != 0)
                        {
                            MeltDreamEnergyHelper.addPlayerMeltDreamEnergyAndSync(serverPlayer, iDrinkableFluid.meltDreamEnergyAdd() * magnification);
                        }
                    }

                    if(player.isCreative())
                    {
                        needConsume = false;
                    }
                }

                if (foodProperties != null)
                {
                    for (FoodProperties.PossibleEffect possibleEffect : foodProperties.effects())
                    {
                        MobEffectInstance mobEffectInstance = possibleEffect.effect();
                        float probability = possibleEffect.probability();

                        if (livingEntity.getRandom().nextFloat() < probability)
                        {
                            if (mobEffectInstance.getEffect().value().isInstantenous())
                            {
                                mobEffectInstance.getEffect().value().applyInstantenousEffect(livingEntity, livingEntity, livingEntity, mobEffectInstance.getAmplifier(), 1.0D);
                            }
                            else
                            {
                                livingEntity.addEffect(new MobEffectInstance(mobEffectInstance.getEffect(), (int)(mobEffectInstance.getDuration() * magnification), mobEffectInstance.getAmplifier()));
                            }
                        }
                    }
                }

                if (needConsume)
                {
                    int drainAmount = Math.min(fluidAmountInElixirBottle, drinkAmount);
                    if (drainAmount > 0)
                    {
                        IFluidHandler handler = itemStack.getCapability(Capabilities.FluidHandler.ITEM);
                        if (handler != null)
                        {
                            handler.drain(drainAmount, IFluidHandler.FluidAction.EXECUTE);
                        }
                    }
                }

                iDrinkableFluid.onDrinkSuccess(itemStack, livingEntity, level);
            }
        }
        return itemStack;
    }

    @Override
    public FoodProperties getFoodProperties(ItemStack itemStack, @Nullable LivingEntity livingEntity)
    {
        FluidStack fluidStack = getElixirBottleFluidStack(itemStack);
        if (!fluidStack.isEmpty() && fluidStack.getFluid() instanceof IDrinkableFluid drinkableFluid)
        {
            return drinkableFluid.getFoodProperties();
        }
        return null;
    }

    @Override
    public void initializeClient(Consumer<IClientItemExtensions> consumer)
    {
        consumer.accept(new IClientItemExtensions()
        {
            @Override
            public BlockEntityWithoutLevelRenderer getCustomRenderer()
            {
                return ElixirBottleRenderer.getInstance();
            }
        });
    }

    public static FluidStack getElixirBottleFluidStack(ItemStack itemStack)
    {
        IFluidHandler handler = itemStack.getCapability(Capabilities.FluidHandler.ITEM);
        return handler != null ? handler.getFluidInTank(0) : FluidStack.EMPTY;
    }

    static float foodSaturationModifier(FoodProperties foodProperties)
    {
        return foodProperties.nutrition() > 0 ? foodProperties.saturation() / (foodProperties.nutrition() * 2.0F) : 0;
    }
}