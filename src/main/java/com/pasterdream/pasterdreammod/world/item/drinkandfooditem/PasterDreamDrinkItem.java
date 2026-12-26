package com.pasterdream.pasterdreammod.world.item.drinkandfooditem;

import com.pasterdream.pasterdreammod.capability.meltdreamenergy.MeltDreamEnergyHelper;
import com.pasterdream.pasterdreammod.capability.san.SanHelper;
import com.pasterdream.pasterdreammod.helper.drinkandfoodproperties.FoodValueTooltips;
import com.pasterdream.pasterdreammod.helper.fluidcontainercapability.FluidContainerRegistry;
import com.pasterdream.pasterdreammod.helper.stringhelper.FormatEffect;
import com.pasterdream.pasterdreammod.world.fluid.drinkablefluid.IDrinkableFluid;
import net.minecraft.network.chat.Component;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.InteractionResultHolder;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.food.FoodProperties;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.TooltipFlag;
import net.minecraft.world.item.UseAnim;
import net.minecraft.world.level.Level;
import net.neoforged.neoforge.capabilities.Capabilities;
import net.neoforged.neoforge.fluids.FluidStack;
import net.neoforged.neoforge.items.IItemHandler;
import net.neoforged.neoforge.items.ItemHandlerHelper;
import org.jetbrains.annotations.Nullable;

import java.util.List;

public class PasterDreamDrinkItem extends Item
{
    public PasterDreamDrinkItem(Item.Properties properties)
    {
        super(properties);
    }

    @Override
    public void appendHoverText(ItemStack itemStack, Item.TooltipContext context, List<Component> tooltip, TooltipFlag flag)
    {
        super.appendHoverText(itemStack, context, tooltip, flag);

        if(getFluidStack(itemStack).getFluid() instanceof IDrinkableFluid iDrinkableFluid)
        {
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
            iDrinkableFluid.addonTooltip(itemStack, null, tooltip, flag);
        }
    }

    @Override
    public InteractionResultHolder<ItemStack> use(Level level, Player player, InteractionHand interactionHand)
    {
        ItemStack itemStack = player.getItemInHand(interactionHand);
        FluidStack fluidStack = getFluidStack(itemStack);

        if (!fluidStack.isEmpty() && fluidStack.getFluid() instanceof IDrinkableFluid iDrinkableFluid)
        {
            if (iDrinkableFluid.isCanDrink(player, fluidStack))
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
            //未绑定可饮用流体（或仍是旧的静态食物属性物品）时保留原版行为
            return super.use(level, player, interactionHand);
        }
    }

    @Override
    public int getUseDuration(ItemStack itemStack, LivingEntity livingEntity)
    {
        FluidStack fluidStack = getFluidStack(itemStack);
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
    public UseAnim getUseAnimation(ItemStack stack)
    {
        return UseAnim.DRINK;
    }

    @Override
    public ItemStack finishUsingItem(ItemStack itemStack, Level level, LivingEntity livingEntity)
    {
        if (getFluidStack(itemStack).getFluid() instanceof IDrinkableFluid)
        {
            if (!level.isClientSide)
            {
                FluidStack fluidStack = getFluidStack(itemStack);
                IDrinkableFluid iDrinkableFluid = (IDrinkableFluid) fluidStack.getFluid();
                int fluidAmountInDrink = fluidStack.getAmount();
                int drinkAmount = iDrinkableFluid.getSingleDrinkAmount();
                FoodProperties foodProperties = iDrinkableFluid.getFoodProperties();
                boolean needConsume = true;
                double magnification = fluidAmountInDrink >= drinkAmount ? 1 : (double)fluidAmountInDrink / drinkAmount;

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

                        if (livingEntity.getRandom().nextFloat() < possibleEffect.probability())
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
                    Item emptyContainer = null;
                    FluidContainerRegistry.ContainerEntry entry = FluidContainerRegistry.getEntryForFillToEmpty(new ItemStack(this));
                    if (entry != null)
                    {
                        emptyContainer = entry.emptyContainerItemStack.getItem();
                    }
                    else
                    {
                        ItemStack remainder = itemStack.getItem().getCraftingRemainingItem(itemStack);
                        if (!remainder.isEmpty())
                        {
                            emptyContainer = remainder.getItem();
                        }
                    }
                    itemStack.shrink(1);

                    if (itemStack.isEmpty())
                    {
                        if (emptyContainer != null)
                        {
                            itemStack = new ItemStack(emptyContainer);
                        }
                        else
                        {
                            itemStack = ItemStack.EMPTY;
                        }
                    }
                    else if (emptyContainer != null)
                    {
                        ItemStack containerStack = new ItemStack(emptyContainer);
                        if (livingEntity instanceof Player player)
                        {
                            if (!player.getInventory().add(containerStack))
                            {
                                player.drop(containerStack, false);
                            }
                        }
                        else
                        {
                            IItemHandler handler = livingEntity.getCapability(Capabilities.ItemHandler.ENTITY);
                            if (handler != null)
                            {
                                ItemStack remainder = ItemHandlerHelper.insertItemStacked(handler, containerStack, false);
                                if (!remainder.isEmpty())
                                {
                                    livingEntity.spawnAtLocation(remainder);
                                }
                            }
                            else
                            {
                                livingEntity.spawnAtLocation(containerStack);
                            }
                        }
                    }
                }

                iDrinkableFluid.onDrinkSuccess(itemStack, livingEntity, level);
            }
            return itemStack;
        }
        return super.finishUsingItem(itemStack, level, livingEntity);
    }

    @Override
    public FoodProperties getFoodProperties(ItemStack itemStack, @Nullable LivingEntity livingEntity)
    {
        FluidStack fluidStack = getFluidStack(itemStack);
        if (!fluidStack.isEmpty() && fluidStack.getFluid() instanceof IDrinkableFluid drinkableFluid)
        {
            return drinkableFluid.getFoodProperties();
        }
        return super.getFoodProperties(itemStack, livingEntity);
    }

    public double getSanAdd()
    {
        double san = 0;
        if(getFluidStack(new ItemStack(this)).getFluid() instanceof IDrinkableFluid iDrinkableFluid)
        {
            san = iDrinkableFluid.sanAdd();
        }
        return san;
    }

    public double getMeltDreamEnergyAdd()
    {
        double meltDreamEnergy = 0;
        if(getFluidStack(new ItemStack(this)).getFluid() instanceof IDrinkableFluid iDrinkableFluid)
        {
            meltDreamEnergy = iDrinkableFluid.meltDreamEnergyAdd();
        }
        return meltDreamEnergy;
    }

    static float foodSaturationModifier(FoodProperties foodProperties)
    {
        return foodProperties.nutrition() > 0 ? foodProperties.saturation() / (foodProperties.nutrition() * 2.0F) : 0;
    }

    public static FluidStack getFluidStack(ItemStack itemStack)
    {
        var handler = itemStack.getCapability(Capabilities.FluidHandler.ITEM);
        return handler != null ? handler.getFluidInTank(0) : FluidStack.EMPTY;
    }
}