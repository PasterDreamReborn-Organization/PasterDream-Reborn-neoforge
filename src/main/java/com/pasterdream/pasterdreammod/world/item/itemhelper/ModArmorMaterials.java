package com.pasterdream.pasterdreammod.world.item.itemhelper;

import com.pasterdream.pasterdreammod.PasterDreamMod;
import com.pasterdream.pasterdreammod.init.ModItems;
import net.minecraft.core.Holder;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.world.item.ArmorItem;
import net.minecraft.world.item.ArmorMaterial;
import net.minecraft.world.item.crafting.Ingredient;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.neoforge.registries.DeferredHolder;
import net.neoforged.neoforge.registries.DeferredRegister;

import java.util.List;
import java.util.Map;

public class ModArmorMaterials {
    public static final DeferredRegister<ArmorMaterial> ARMOR_MATERIALS =
            DeferredRegister.create(Registries.ARMOR_MATERIAL, PasterDreamMod.MOD_ID);

    // 铜：来源防御 2/5/3/1、耐久系数 14、附魔值 8、铜锭修复。
    public static final DeferredHolder<ArmorMaterial, ArmorMaterial> COPPER = ARMOR_MATERIALS.register("copper",
            () -> new ArmorMaterial(Map.of(
                    ArmorItem.Type.HELMET, 2,
                    ArmorItem.Type.CHESTPLATE, 5,
                    ArmorItem.Type.LEGGINGS, 3,
                    ArmorItem.Type.BOOTS, 1),
                    8, SoundEvents.ARMOR_EQUIP_IRON,
                    () -> Ingredient.of(net.minecraft.world.item.Items.COPPER_INGOT),
                    List.of(new ArmorMaterial.Layer(ResourceLocation.fromNamespaceAndPath(PasterDreamMod.MOD_ID, "copper"))),
                    0.0F, 0.0F));

    // 融梦水晶：来源防御 4/9/7/4、耐久系数 45、附魔值 18、碎片修复。
    public static final DeferredHolder<ArmorMaterial, ArmorMaterial> MELT_DREAM = ARMOR_MATERIALS.register("melt_dream",
            () -> new ArmorMaterial(Map.of(
                    ArmorItem.Type.HELMET, 4,
                    ArmorItem.Type.CHESTPLATE, 9,
                    ArmorItem.Type.LEGGINGS, 7,
                    ArmorItem.Type.BOOTS, 4),
                    18, SoundEvents.ARMOR_EQUIP_DIAMOND,
                    () -> Ingredient.of(ModItems.MELT_DREAM_CRYSTAL_FRAGMENT.get()),
                    List.of(new ArmorMaterial.Layer(ResourceLocation.fromNamespaceAndPath(PasterDreamMod.MOD_ID, "melt_dream"))),
                    4.0F, 0.15F));

    // 钛金：保留来源的防护、附魔、修复、韧性和击退抗性；1.21 耐久由物品属性设置。
    public static final DeferredHolder<ArmorMaterial, ArmorMaterial> TITANIUM = ARMOR_MATERIALS.register("titanium",
            () -> new ArmorMaterial(Map.of(
                    ArmorItem.Type.HELMET, 3,
                    ArmorItem.Type.CHESTPLATE, 8,
                    ArmorItem.Type.LEGGINGS, 6,
                    ArmorItem.Type.BOOTS, 3),
                    17, SoundEvents.ARMOR_EQUIP_DIAMOND,
                    () -> Ingredient.of(ModItems.TITANIUM_INGOT.get()),
                    List.of(new ArmorMaterial.Layer(ResourceLocation.fromNamespaceAndPath(PasterDreamMod.MOD_ID, "titanium"))),
                    3.0F, 0.1F));

    // 染梦合金：保留来源的防御、耐久倍率、附魔值、韧性、击退抗性与合金锭修复。
    public static final DeferredHolder<ArmorMaterial, ArmorMaterial> DYEDREAM = ARMOR_MATERIALS.register("dyedream",
            () -> new ArmorMaterial(Map.of(
                    ArmorItem.Type.HELMET, 3,
                    ArmorItem.Type.CHESTPLATE, 8,
                    ArmorItem.Type.LEGGINGS, 6,
                    ArmorItem.Type.BOOTS, 3),
                    22, SoundEvents.ARMOR_EQUIP_DIAMOND,
                    () -> Ingredient.of(ModItems.DYEDREAM_ALLOY_INGOT.get()),
                    List.of(new ArmorMaterial.Layer(ResourceLocation.fromNamespaceAndPath(PasterDreamMod.MOD_ID, "dyedream"))),
                    3.0F, 0.1F));

    // 回响：来源防御 3/8/6/3、耐久系数 42、附魔值 9、韧性 3.5、击退抗性 0.15，回响之心修复。
    public static final DeferredHolder<ArmorMaterial, ArmorMaterial> SCULK = ARMOR_MATERIALS.register("sculk",
            () -> new ArmorMaterial(Map.of(
                    ArmorItem.Type.HELMET, 3,
                    ArmorItem.Type.CHESTPLATE, 8,
                    ArmorItem.Type.LEGGINGS, 6,
                    ArmorItem.Type.BOOTS, 3),
                    9, Holder.direct(SoundEvents.EMPTY),
                    () -> Ingredient.of(ModItems.SCULK_HEART.get()),
                    List.of(new ArmorMaterial.Layer(ResourceLocation.fromNamespaceAndPath(PasterDreamMod.MOD_ID, "sculk"))),
                    3.5F, 0.15F));

    // 琴雨梦：来源防御 2/10/10/10、附魔值 99、韧性 10、击退抗性 1.0；耐久 0（不可损坏）
    public static final DeferredHolder<ArmorMaterial, ArmorMaterial> QYM = ARMOR_MATERIALS.register("qym",
            () -> new ArmorMaterial(Map.of(
                    ArmorItem.Type.HELMET, 2,
                    ArmorItem.Type.CHESTPLATE, 10,
                    ArmorItem.Type.LEGGINGS, 10,
                    ArmorItem.Type.BOOTS, 10),
                    99, Holder.direct(SoundEvents.EMPTY),
                    () -> Ingredient.of(ModItems.MEMORY_GEM.get()),
                    List.of(new ArmorMaterial.Layer(ResourceLocation.fromNamespaceAndPath(PasterDreamMod.MOD_ID, "qym"))),
                    10.0F, 1.0F));

    // 暗影合金：来源防御 4/10/8/4、附魔值 20、韧性 4、击退抗性 0.15，合金锭修复
    public static final DeferredHolder<ArmorMaterial, ArmorMaterial> SHADOW_ALLOY = ARMOR_MATERIALS.register("shadow_alloy",
            () -> new ArmorMaterial(Map.of(
                    ArmorItem.Type.HELMET, 4,
                    ArmorItem.Type.CHESTPLATE, 10,
                    ArmorItem.Type.LEGGINGS, 8,
                    ArmorItem.Type.BOOTS, 4),
                    20, SoundEvents.ARMOR_EQUIP_NETHERITE,
                    () -> Ingredient.of(ModItems.SHADOW_ALLOY_INGOT.get()),
                    List.of(new ArmorMaterial.Layer(ResourceLocation.fromNamespaceAndPath(PasterDreamMod.MOD_ID, "shadow_alloy"))),
                    4.0F, 0.15F));

    public static final DeferredHolder<ArmorMaterial, ArmorMaterial> FLUFFY_WIND_ALLOY = ARMOR_MATERIALS.register("fluffy_wind_alloy",
            () -> new ArmorMaterial(Map.of(
                    ArmorItem.Type.HELMET, 4,
                    ArmorItem.Type.CHESTPLATE, 10,
                    ArmorItem.Type.LEGGINGS, 8,
                    ArmorItem.Type.BOOTS, 4),
                    22, SoundEvents.ARMOR_EQUIP_DIAMOND,
                    () -> Ingredient.of(ModItems.FLUFFY_WIND_ALLOY_INGOT.get()),
                    List.of(new ArmorMaterial.Layer(ResourceLocation.fromNamespaceAndPath(PasterDreamMod.MOD_ID, "fluffy_wind_alloy"))),
                    4.0F, 0.15F));

    public static final DeferredHolder<ArmorMaterial, ArmorMaterial> WIND_RUNNER_CLOAK = ARMOR_MATERIALS.register("wind_runner_cloak",
            () -> new ArmorMaterial(Map.of(
                    ArmorItem.Type.HELMET, 2,
                    ArmorItem.Type.CHESTPLATE, 5,
                    ArmorItem.Type.LEGGINGS, 4,
                    ArmorItem.Type.BOOTS, 2),
                    15, SoundEvents.ARMOR_EQUIP_LEATHER,
                    () -> Ingredient.of(ModItems.FLUFFY_WIND_ALLOY_INGOT.get()),
                    List.of(new ArmorMaterial.Layer(ResourceLocation.fromNamespaceAndPath(PasterDreamMod.MOD_ID, "wind_runner_cloak"))),
                    0.0F, 0.0F));

    public static void register(IEventBus eventBus) {
        ARMOR_MATERIALS.register(eventBus);
    }
}
