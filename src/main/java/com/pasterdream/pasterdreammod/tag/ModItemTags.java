package com.pasterdream.pasterdreammod.tag;

import net.minecraft.core.registries.Registries;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.tags.TagKey;
import net.minecraft.world.item.Item;

/** 跨模组材料分类使用 NeoForge 的 c 命名空间。 */
public final class ModItemTags {
    public static final TagKey<Item> SKILL_COOLDOWN = TagKey.create(Registries.ITEM,
            ResourceLocation.fromNamespaceAndPath("pasterdream", "skill_cooldown"));
    public static final TagKey<Item> ENHANCE_STONE = TagKey.create(Registries.ITEM,
            ResourceLocation.fromNamespaceAndPath("pasterdream", "enhance_stone"));
    public static final TagKey<Item> CHANNELING_ENCHANTABLE = TagKey.create(Registries.ITEM,
            ResourceLocation.fromNamespaceAndPath("pasterdream", "channeling_enchantable"));
    public static final TagKey<Item> SWIFT_STRIKE_ENCHANTABLE = TagKey.create(Registries.ITEM,
            ResourceLocation.fromNamespaceAndPath("pasterdream", "enchantable/swift_strike"));
    public static final TagKey<Item> REPAIR_ENCHANTABLE = TagKey.create(Registries.ITEM,
            ResourceLocation.fromNamespaceAndPath("pasterdream", "enchantable/repair"));
    public static final TagKey<Item> STAR_FISHING_RODS = TagKey.create(Registries.ITEM,
            ResourceLocation.fromNamespaceAndPath("pasterdream", "star_fishing_rods"));
    public static final TagKey<Item> COMPOSTABLE = TagKey.create(Registries.ITEM,
            ResourceLocation.fromNamespaceAndPath("pasterdream", "compostable"));
    public static final TagKey<Item> GLASS = TagKey.create(Registries.ITEM,
            ResourceLocation.fromNamespaceAndPath("pasterdream", "glass"));
    public static final TagKey<Item> GLASS_PANES = TagKey.create(Registries.ITEM,
            ResourceLocation.fromNamespaceAndPath("pasterdream", "glass_panes"));
    public static final TagKey<Item> WHITE_COROLLA_CAN_PLACE_ON = TagKey.create(Registries.ITEM,
            ResourceLocation.fromNamespaceAndPath("pasterdream", "white_corolla_can_place_on"));
    public static final TagKey<Item> ORES_DYEDREAM_QUARTZ = common("ores/dyedream_quartz");
    public static final TagKey<Item> ORES_DYEDREAM_DUST = common("ores/dyedream_dust");
    public static final TagKey<Item> ORES_AMBER_CANDY = common("ores/amber_candy");
    public static final TagKey<Item> ORES_IN_GROUND_CALCITE = common("ores_in_ground/calcite");
    public static final TagKey<Item> ORE_RATES_SINGULAR = common("ore_rates/singular");
    public static final TagKey<Item> ORE_RATES_DENSE = common("ore_rates/dense");
    public static final TagKey<Item> ORES_TITANIUM = common("ores/titanium");
    public static final TagKey<Item> STORAGE_BLOCKS_TITANIUM = common("storage_blocks/titanium");
    public static final TagKey<Item> STORAGE_BLOCKS_RAW_TITANIUM = common("storage_blocks/raw_titanium");
    public static final TagKey<Item> INGOTS_BLACK_METAL = common("ingots/black_metal");
    public static final TagKey<Item> INGOTS_SHADOW_ALLOY = common("ingots/shadow_alloy");
    public static final TagKey<Item> NUGGETS_BLACK_METAL = common("nuggets/black_metal");
    public static final TagKey<Item> LAMP_SHADOW_WEAPON = TagKey.create(Registries.ITEM,
            ResourceLocation.fromNamespaceAndPath("pasterdream", "lamp_shadow_weapon"));
    public static final TagKey<Item> PURE_HORROR_SOURCES = TagKey.create(Registries.ITEM,
            ResourceLocation.fromNamespaceAndPath("pasterdream", "pure_horror_sources"));
    /**
     * 猪灵交易货币标签 —— 持有此标签的物品都能与猪灵交易，每种货币对应一张战利品表。
     * 该标签同时嵌套进 {@code minecraft:piglin_loved}，掉落在地上的货币也会被猪灵捡起检视。
     */
    public static final TagKey<Item> PIGLIN_BARTERING_CURRENCY = TagKey.create(Registries.ITEM,
            ResourceLocation.fromNamespaceAndPath("pasterdream", "piglin_bartering_currency"));
    public static final TagKey<Item> DREAM_NOTES = TagKey.create(Registries.ITEM,
            ResourceLocation.fromNamespaceAndPath("pasterdream", "dream_notes"));
    public static final TagKey<Item> INGOTS_TITANIUM = common("ingots/titanium");
    public static final TagKey<Item> NUGGETS_TITANIUM = common("nuggets/titanium");
    public static final TagKey<Item> RAW_MATERIALS_TITANIUM = common("raw_materials/titanium");
    public static final TagKey<Item> INGOTS_RAW_DYEDREAM_ALLOY = common("ingots/raw_dyedream_alloy");
    public static final TagKey<Item> INGOTS_DYEDREAM_ALLOY = common("ingots/dyedream_alloy");
    public static final TagKey<Item> NUGGETS_DYEDREAM_ALLOY = common("nuggets/dyedream_alloy");
    public static final TagKey<Item> NUGGETS_DYEDREAM_BUD = common("nuggets/dyedream_bud");
    public static final TagKey<Item> ORES_SOUL_DUST = common("ores/soul_dust");
    public static final TagKey<Item> ORES_IN_GROUND_SOUL_SOIL = common("ores_in_ground/soul_soil");
    public static final TagKey<Item> ORES_MOLTEN_GOLD = common("ores/molten_gold");
    public static final TagKey<Item> STORAGE_BLOCKS_MOLTEN_GOLD = common("storage_blocks/molten_gold");
    public static final TagKey<Item> INGOTS_MOLTEN_GOLD = common("ingots/molten_gold");
    public static final TagKey<Item> NUGGETS_MOLTEN_GOLD = common("nuggets/molten_gold");
    public static final TagKey<Item> RAW_MATERIALS_MOLTEN_GOLD = common("raw_materials/molten_gold");
    public static final TagKey<Item> INGOTS_CONGEAL_WIND_IRON = common("ingots/congeal_wind_iron");
    public static final TagKey<Item> NUGGETS_CONGEAL_WIND_IRON = common("nuggets/congeal_wind_iron");
    public static final TagKey<Item> INGOTS_FLUFFY_WIND_ALLOY = common("ingots/fluffy_wind_alloy");
    public static final TagKey<Item> INGOTS_MELT_DREAM_AURORIAN_STEEL = common("ingots/melt_dream_aurorian_steel");
    public static final TagKey<Item> PEN = common("pen");
    public static final TagKey<Item> STORAGE_BLOCKS_DYEDREAM_ALLOY = common("storage_blocks/dyedream_alloy");
    public static final TagKey<Item> STORAGE_BLOCKS_DYEDREAM_BUD = common("storage_blocks/dyedream_bud");
    public static final TagKey<Item> STORAGE_BLOCKS_CHARGED_AMETHYST = common("storage_blocks/charged_amethyst");
    public static final TagKey<Item> STORAGE_BLOCKS_SALT = common("storage_blocks/salt");
    public static final TagKey<Item> SALT = common("salt");
    public static final TagKey<Item> FLOUR = common("flour");
    public static final TagKey<Item> FLOUR_WHEAT = common("flour/wheat");
    public static final TagKey<Item> DOUGH_WHEAT = common("dough/wheat");
    public static final TagKey<Item> COOKED_EGGS = common("cooked_eggs");
    public static final TagKey<Item> GALAXY_JELLY_BOOST = TagKey.create(Registries.ITEM,
            ResourceLocation.fromNamespaceAndPath("pasterdream", "galaxy_jelly_boost"));
    public static final TagKey<Item> DYEDREAM_DIRT = TagKey.create(Registries.ITEM, ResourceLocation.fromNamespaceAndPath("pasterdream", "dyedream_dirt"));
    public static final TagKey<Item> CYAN_STONE = TagKey.create(Registries.ITEM, ModBlockTags.CYAN_STONE.location());
    public static final TagKey<Item> SHADOW_STONES = common("shadow_stones");
    public static final TagKey<Item> SHADOW_STEMS = common("shadow_stems");
    public static final TagKey<Item> STORAGE_BLOCKS_BLACK_METAL = common("storage_blocks/black_metal");
    public static final TagKey<Item> FRUITS_FIG = common("fruits/fig");
    public static final TagKey<Item> ORES_CONGEAL_WIND = common("ores/congeal_wind");
    public static final TagKey<Item> ORES_WIND_RUNNER_CRYSTAL = common("ores/wind_runner_crystal");
    public static final TagKey<Item> ORES_IN_GROUND_CYAN_STONE = common("ores_in_ground/cyan_stone");
    public static final TagKey<Item> ORES_IN_GROUND_THICK_CLOUD = common("ores_in_ground/thick_cloud");
    public static final TagKey<Item> STORAGE_BLOCKS_CONGEAL_WIND_IRON = common("storage_blocks/congeal_wind_iron");
    public static final TagKey<Item> STORAGE_BLOCKS_FLUFFY_WIND_ALLOY = common("storage_blocks/fluffy_wind_alloy");
    public static final TagKey<Item> STORAGE_BLOCKS_CONGEAL_WIND = common("storage_blocks/congeal_wind");
    public static final TagKey<Item> STORAGE_BLOCKS_WIND_RUNNER_CRYSTAL = common("storage_blocks/wind_runner_crystal");

    private static TagKey<Item> common(String path) {
        return TagKey.create(Registries.ITEM, ResourceLocation.fromNamespaceAndPath("c", path));
    }

    private ModItemTags() {
    }
}
