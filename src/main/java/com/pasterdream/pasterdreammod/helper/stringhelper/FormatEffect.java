package com.pasterdream.pasterdreammod.helper.stringhelper;

import net.minecraft.ChatFormatting;
import net.minecraft.network.chat.Component;
import net.minecraft.network.chat.MutableComponent;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.effect.MobEffectUtil;

public class FormatEffect
{
    public static Component formate(MobEffectInstance instance)
    {
        MutableComponent mutableComponent = Component.empty()
                .append(Component.literal("· "))
                .append(Component.translatable(instance.getEffect().value().getDescriptionId()))
                .withStyle(instance.getEffect().value().getCategory().getTooltipFormatting());

        int amplifier = instance.getAmplifier();
        if (amplifier > 0)
        {
            mutableComponent.append(" ").append(Component.translatable("enchantment.level." + (amplifier + 1)));
        }

        int duration = instance.getDuration();
        if (duration == -1)
        {
            mutableComponent.append(" (∞)");
        }
        else if (duration >= 20)
        {
            mutableComponent.append(" (").append(MobEffectUtil.formatDuration(instance, 1.0F, 20.0F)).append(")");
        }
        else if (duration > 1)
        {
            mutableComponent.append(" (" + duration + "ticks)");
        }

        mutableComponent.withStyle(ChatFormatting.GRAY);
        return mutableComponent;
    }
}