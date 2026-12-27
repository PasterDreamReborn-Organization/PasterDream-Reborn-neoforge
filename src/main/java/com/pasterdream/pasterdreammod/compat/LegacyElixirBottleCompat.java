package com.pasterdream.pasterdreammod.compat;

import com.mojang.datafixers.util.Pair;
import com.mojang.serialization.Codec;
import com.mojang.serialization.DataResult;
import com.mojang.serialization.Decoder;
import com.mojang.serialization.Dynamic;
import com.mojang.serialization.DynamicOps;
import net.minecraft.SharedConstants;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.nbt.NbtOps;
import net.minecraft.nbt.Tag;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.util.datafix.DataFixers;
import net.minecraft.util.datafix.fixes.References;
import net.minecraft.world.item.ItemStack;

import java.util.Map;
import java.util.function.Consumer;

/** 原模组和重置版 #1413 前的独立灵药瓶。旧物品 ID 同时标识了瓶内流体。 */
public final class LegacyElixirBottleCompat {

    private static final int DATA_VERSION_1_20_1 = 3465;
    private static final String FLUID_COMPONENT = "pasterdream:elixir_bottle_fluid";
    private static final Map<String, String> FLUIDS = Map.of(
            "pasterdream:meltdream_elixir_bottle", "pasterdream:melt_dream_liquid",
            "pasterdream:elixir_bottle_of_melt_dream", "pasterdream:melt_dream_liquid",
            "pasterdream:rage_elixir_0", "pasterdream:rage_elixir",
            "pasterdream:elixir_bottle_of_rage_elixir", "pasterdream:rage_elixir");

    private LegacyElixirBottleCompat() {
    }

    static boolean isLegacyBottle(ResourceLocation id) {
        return FLUIDS.containsKey(id.toString());
    }

    public static void forEachLegacyId(Consumer<ResourceLocation> consumer) {
        FLUIDS.keySet().forEach(id -> consumer.accept(ResourceLocation.parse(id)));
    }

    // 同时覆盖背包的 ItemStack.parse 和嵌套容器直接使用的物品栈 Codec。
    public static Codec<ItemStack> withMigration(Codec<ItemStack> codec) {
        return Codec.of(codec, new Decoder<>() {
            @Override
            @SuppressWarnings("unchecked")
            public <T> DataResult<Pair<ItemStack, T>> decode(DynamicOps<T> ops, T input) {
                return codec.decode(ops, input instanceof CompoundTag stack ? (T) migrate(stack) : input);
            }
        }, "LegacyElixirBottle");
    }

    /** 仅复制命中的旧栈，保留数量、自定义名和已有流体数据。 */
    public static CompoundTag migrate(CompoundTag stack) {
        String fluidName = FLUIDS.get(stack.getString("id"));
        if (fluidName == null) {
            return stack;
        }

        CompoundTag migrated = stack.copy();
        // 未经世界升级的 1.20.1 物品栈仍使用 Count 和 tag，由原版转换为组件。
        if (migrated.contains("Count", Tag.TAG_ANY_NUMERIC) && !migrated.contains("components")) {
            migrated = (CompoundTag) DataFixers.getDataFixer().update(References.ITEM_STACK,
                    new Dynamic<Tag>(NbtOps.INSTANCE, migrated), DATA_VERSION_1_20_1,
                    SharedConstants.getCurrentVersion().getDataVersion().getVersion()).getValue();
        }
        migrated.putString("id", "pasterdream:elixir_bottle");
        CompoundTag components = migrated.getCompound("components");
        if (!components.contains(FLUID_COMPONENT)) {
            CompoundTag oldFluid = components.getCompound("minecraft:custom_data").getCompound("Fluid");
            CompoundTag fluid = new CompoundTag();
            fluid.putString("id", oldFluid.contains("FluidName", Tag.TAG_STRING) ? oldFluid.getString("FluidName") : fluidName);
            fluid.putInt("amount", oldFluid.contains("Amount", Tag.TAG_ANY_NUMERIC) ? oldFluid.getInt("Amount") : 1000);
            components.put(FLUID_COMPONENT, fluid);
            migrated.put("components", components);
        }
        return migrated;
    }
}
