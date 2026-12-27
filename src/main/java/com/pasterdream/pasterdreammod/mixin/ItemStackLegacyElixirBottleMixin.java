package com.pasterdream.pasterdreammod.mixin;

import com.llamalad7.mixinextras.injector.ModifyExpressionValue;
import com.mojang.serialization.Codec;
import com.pasterdream.pasterdreammod.compat.LegacyElixirBottleCompat;
import net.minecraft.world.item.ItemStack;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;

/** 注册表别名解析后两种旧瓶都指向同一物品，在 CODEC 和 SINGLE_ITEM_CODEC 解码前按原 ID 恢复流体。 */
@Mixin(ItemStack.class)
public abstract class ItemStackLegacyElixirBottleMixin {

    @ModifyExpressionValue(method = "<clinit>", at = @At(value = "INVOKE",
            target = "Lcom/mojang/serialization/Codec;lazyInitialized(Ljava/util/function/Supplier;)Lcom/mojang/serialization/Codec;"),
            require = 2, allow = 2)
    private static Codec<ItemStack> pasterdream$migrateElixirBottle(Codec<ItemStack> codec) {
        return LegacyElixirBottleCompat.withMigration(codec);
    }
}
