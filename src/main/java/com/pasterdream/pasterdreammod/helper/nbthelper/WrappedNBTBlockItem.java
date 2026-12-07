package com.pasterdream.pasterdreammod.helper.nbthelper;

import net.minecraft.core.HolderLookup;
import net.minecraft.core.component.DataComponents;
import net.minecraft.network.chat.Component;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.component.ItemLore;
import net.minecraft.world.level.block.entity.BlockEntity;

import java.util.List;

public class WrappedNBTBlockItem
{
    public static void wrapper(ItemStack stack, BlockEntity blockEntity, HolderLookup.Provider registries)
    {
        blockEntity.saveToItem(stack, registries);
        stack.set(DataComponents.LORE, new ItemLore(List.of(Component.literal("(+NBT)"))));
    }
}
