package com.pasterdream.pasterdreammod.tag;

import net.minecraft.core.registries.Registries;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.tags.TagKey;
import net.minecraft.world.level.block.Block;

import com.pasterdream.pasterdreammod.PasterDreamMod;

/** 跨模组材料分类使用 NeoForge 的 c 命名空间。 */
public final class ModBlockTags {
    public static final TagKey<Block> ORES_DYEDREAM_QUARTZ = common("ores/dyedream_quartz");
    public static final TagKey<Block> ORES_DYEDREAM_DUST = common("ores/dyedream_dust");
    public static final TagKey<Block> ORES_AMBER_CANDY = common("ores/amber_candy");
    public static final TagKey<Block> ORES_IN_GROUND_CALCITE = common("ores_in_ground/calcite");
    public static final TagKey<Block> ORE_RATES_SINGULAR = common("ore_rates/singular");
    public static final TagKey<Block> ORE_RATES_DENSE = common("ore_rates/dense");
    public static final TagKey<Block> ORES_TITANIUM = common("ores/titanium");
    public static final TagKey<Block> STORAGE_BLOCKS_TITANIUM = common("storage_blocks/titanium");
    public static final TagKey<Block> STORAGE_BLOCKS_RAW_TITANIUM = common("storage_blocks/raw_titanium");
    public static final TagKey<Block> ORES_MOLTEN_GOLD = common("ores/molten_gold");
    public static final TagKey<Block> ORES_SOUL_DUST = common("ores/soul_dust");
    public static final TagKey<Block> ORES_IN_GROUND_SOUL_SOIL = common("ores_in_ground/soul_soil");
    public static final TagKey<Block> STORAGE_BLOCKS_MOLTEN_GOLD = common("storage_blocks/molten_gold");
    public static final TagKey<Block> STORAGE_BLOCKS_DYEDREAM_ALLOY = common("storage_blocks/dyedream_alloy");
    public static final TagKey<Block> STORAGE_BLOCKS_DYEDREAM_BUD = common("storage_blocks/dyedream_bud");
    public static final TagKey<Block> STORAGE_BLOCKS_CHARGED_AMETHYST = common("storage_blocks/charged_amethyst");
    public static final TagKey<Block> STORAGE_BLOCKS_SALT = common("storage_blocks/salt");
    public static final TagKey<Block> STORAGE_BLOCKS_BLACK_METAL = common("storage_blocks/black_metal");
    public static final TagKey<Block> ORES_CONGEAL_WIND = common("ores/congeal_wind");
    public static final TagKey<Block> ORES_WIND_RUNNER_CRYSTAL = common("ores/wind_runner_crystal");
    public static final TagKey<Block> ORES_IN_GROUND_CYAN_STONE = common("ores_in_ground/cyan_stone");
    public static final TagKey<Block> ORES_IN_GROUND_THICK_CLOUD = common("ores_in_ground/thick_cloud");
    public static final TagKey<Block> STORAGE_BLOCKS_CONGEAL_WIND_IRON = common("storage_blocks/congeal_wind_iron");
    public static final TagKey<Block> STORAGE_BLOCKS_FLUFFY_WIND_ALLOY = common("storage_blocks/fluffy_wind_alloy");
    public static final TagKey<Block> STORAGE_BLOCKS_CONGEAL_WIND = common("storage_blocks/congeal_wind");
    public static final TagKey<Block> STORAGE_BLOCKS_WIND_RUNNER_CRYSTAL = common("storage_blocks/wind_runner_crystal");
    public static final TagKey<Block> STRIPPED_LOGS = common("stripped_logs");
    public static final TagKey<Block> STRIPPED_WOODS = common("stripped_woods");

    public static final TagKey<Block> SHADOW_EROSION_TOOL_CAN_BOOST = TagKey.create(Registries.BLOCK, ResourceLocation.parse("pasterdream:shadow_erosion_tool_can_boost"));
    public static final TagKey<Block> DYEDREAM_DIRT = TagKey.create(Registries.BLOCK, ResourceLocation.fromNamespaceAndPath("pasterdream", "dyedream_dirt"));
    public static final TagKey<Block> DYEDREAM_BUD_CAN_SPAWN_ON = TagKey.create(Registries.BLOCK, ResourceLocation.parse("pasterdream:dyedream_bud_can_spawn_on"));
    public static final TagKey<Block> GLASS = create("glass");
    public static final TagKey<Block> GLASS_PANES = create("glass_panes");
    public static final TagKey<Block> WOODEN_TORCHES = create("wooden_torches");
    public static final TagKey<Block> DYEDREAM_GROUND_PLANTS_CAN_SPAWN_ON = create("dyedream_ground_plants_can_spawn_on");
    public static final TagKey<Block> WHITE_COROLLA_CAN_PLACE_ON = TagKey.create(Registries.BLOCK, ResourceLocation.parse("pasterdream:white_corolla_can_place_on"));
    public static final TagKey<Block> CRIMSON_THORNS_CAN_PLACE_ON = TagKey.create(Registries.BLOCK, ResourceLocation.parse("pasterdream:crimson_thorns_can_place_on"));
    public static final TagKey<Block> BLAZE_FLOWER_CAN_PLACE_ON = TagKey.create(Registries.BLOCK, ResourceLocation.parse("pasterdream:blaze_flower_can_place_on"));
    public static final TagKey<Block> SHADOW_PLANTS_CAN_PLACE_ON = TagKey.create(Registries.BLOCK, ResourceLocation.parse("pasterdream:shadow_plants_can_place_on"));
    public static final TagKey<Block> PLIER_PLANTS = TagKey.create(Registries.BLOCK, ResourceLocation.parse("pasterdream:plier_plants"));
    public static final TagKey<Block> CYAN_STONE = TagKey.create(Registries.BLOCK, ResourceLocation.fromNamespaceAndPath("pasterdream", "cyan_stone"));

    /** 染梦污染：匹配此标签的方块会被转换为染梦泥土。 */
    public static final TagKey<Block> DYEDREAM_CONTAMINATION_TO_DIRT = create("dyedream_contamination_to_dirt");
    /** 染梦污染：匹配此标签的方块会被转换为染梦草方块。 */
    public static final TagKey<Block> DYEDREAM_CONTAMINATION_TO_GRASS_BLOCK = create("dyedream_contamination_to_grass_block");
    /** 染梦污染：匹配此标签的方块会被转换为染梦沙子。 */
    public static final TagKey<Block> DYEDREAM_CONTAMINATION_TO_SAND = create("dyedream_contamination_to_sand");
    /** 染梦污染：匹配此标签的方块会被转换为染梦原木。 */
    public static final TagKey<Block> DYEDREAM_CONTAMINATION_TO_LOG = create("dyedream_contamination_to_log");
    /** 染梦污染：匹配此标签的方块会被转换为染梦树叶。 */
    public static final TagKey<Block> DYEDREAM_CONTAMINATION_TO_LEAVES = create("dyedream_contamination_to_leaves");
    /** 染梦污染：匹配此标签的方块会被转换为染梦浮冰。 */
    public static final TagKey<Block> DYEDREAM_CONTAMINATION_TO_PACKED_ICE = create("dyedream_contamination_to_packed_ice");
    /** 染梦污染：匹配此标签的方块永远不会被转换。 */
    public static final TagKey<Block> DYEDREAM_CONTAMINATION_BLACKLIST = create("dyedream_contamination_blacklist");
    public static final TagKey<Block> FLUID_CAN_NOT_BRUSH_NOCOLLISSION_BLOCK = create("fluid_can_not_brush_nocollission_block");

    /** 跨模组作物标签，NeoForge 使用 c 命名空间。 */
    public static final TagKey<Block> FORGE_CROPS = common("crops");

    public static TagKey<Block> create(String pName) {
        return TagKey.create(Registries.BLOCK, ResourceLocation.fromNamespaceAndPath(PasterDreamMod.MOD_ID, pName));
    }

    public static TagKey<Block> common(String path) {
        return TagKey.create(Registries.BLOCK, ResourceLocation.fromNamespaceAndPath("c", path));
    }

    private ModBlockTags() {
    }
}
