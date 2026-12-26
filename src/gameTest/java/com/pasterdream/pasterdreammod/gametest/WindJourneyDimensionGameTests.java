package com.pasterdream.pasterdreammod.gametest;

import com.pasterdream.pasterdreammod.PasterDreamMod;
import com.pasterdream.pasterdreammod.init.ModBlocks;
import com.pasterdream.pasterdreammod.init.ModEffects;
import com.pasterdream.pasterdreammod.init.ModFeatures;
import com.pasterdream.pasterdreammod.init.ModGameRules;
import com.pasterdream.pasterdreammod.init.ModItems;
import com.pasterdream.pasterdreammod.init.ModLootTables;
import com.pasterdream.pasterdreammod.tag.ModBiomeTags;
import com.pasterdream.pasterdreammod.world.block.functionblock.meltdreamcrystalchest.MeltDreamCrystalChestLootTableNBT;
import com.pasterdream.pasterdreammod.worldgen.ModConfiguredFeatures;
import com.pasterdream.pasterdreammod.worldgen.ModPlacedFeatures;
import com.pasterdream.pasterdreammod.worldgen.biome.ModBiomes;
import com.pasterdream.pasterdreammod.worldgen.dimension.ModDimensionTypes;
import com.pasterdream.pasterdreammod.worldgen.dimension.ModNoiseSettings;
import com.pasterdream.pasterdreammod.worldgen.feature.WindJourneyWaterPoolConfiguration;
import net.minecraft.core.Holder;
import net.minecraft.core.component.DataComponents;
import net.minecraft.core.registries.Registries;
import net.minecraft.gametest.framework.GameTest;
import net.minecraft.gametest.framework.GameTestHelper;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.nbt.Tag;
import net.minecraft.resources.ResourceKey;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.component.CustomData;
import net.minecraft.world.level.biome.Biome;
import net.minecraft.world.level.storage.loot.LootTable;
import net.minecraft.world.level.levelgen.GenerationStep;
import net.minecraft.world.level.levelgen.placement.PlacedFeature;
import net.neoforged.neoforge.gametest.GameTestHolder;
import net.neoforged.neoforge.gametest.PrefixGameTestTemplate;

import java.util.List;

@GameTestHolder(PasterDreamMod.MOD_ID)
@PrefixGameTestTemplate(false)
public class WindJourneyDimensionGameTests {
    @GameTest(template = "empty")
    public static void dimensionRegistriesLoad(GameTestHelper helper) {
        var access = helper.getLevel().registryAccess();
        access.lookupOrThrow(Registries.DIMENSION_TYPE).getOrThrow(ModDimensionTypes.WIND_JOURNEY_WORLD);
        var noise = access.lookupOrThrow(Registries.NOISE_SETTINGS)
                .getOrThrow(ModNoiseSettings.WIND_JOURNEY_WORLD).value();
        helper.assertTrue(noise.defaultBlock().is(ModBlocks.THICK_CLOUD.get()), "风之旅途默认方块应为厚云");
        helper.assertTrue(noise.defaultFluid().is(net.minecraft.world.level.block.Blocks.WATER), "风之旅途默认流体应为水");
        helper.assertTrue(noise.seaLevel() == 0, "风之旅途海平面应为 0");

        var biomeLookup = access.lookupOrThrow(Registries.BIOME);
        for (ResourceKey<Biome> biome : List.of(ModBiomes.WIND_MOOR_ARCHIPELAGO,
                ModBiomes.MISTY_DREAM_CLOUD_LAYER)) {
            helper.assertTrue(biomeLookup.get(biome).isPresent(), "风之旅途群系应已注册: " + biome.location());
        }
        helper.assertTrue(biomeLookup.get(ModBiomeTags.WIND_JOURNEY_WORLD_BIOME).isPresent(),
                "风之旅途群系标签应已注册");
        helper.succeed();
    }

    @GameTest(template = "empty")
    public static void windFeaturesInjected(GameTestHelper helper) {
        var access = helper.getLevel().registryAccess();
        var configured = access.lookupOrThrow(Registries.CONFIGURED_FEATURE);
        var placed = access.lookupOrThrow(Registries.PLACED_FEATURE);

        helper.assertTrue(configured.get(ModConfiguredFeatures.CONGEAL_WIND_ORE).isPresent(), "凝风矿 configured feature 应已注册");
        helper.assertTrue(configured.get(ModConfiguredFeatures.WIND_JOURNEY_CLOUD_PATCH).isPresent(), "风之旅途云团 configured feature 应已注册");
        helper.assertTrue(configured.get(ModConfiguredFeatures.WIND_JOURNEY_FIREFLY_NEST).isPresent(), "风之旅途萤火虫巢 configured feature 应已注册");
        var waterPool = configured.getOrThrow(ModConfiguredFeatures.WIND_JOURNEY_WATER_POOL).value();
        helper.assertTrue(waterPool.feature() == ModFeatures.WIND_JOURNEY_WATER_POOL.get()
                        && waterPool.config() instanceof WindJourneyWaterPoolConfiguration pool
                        && pool.treeChance() == 0.2F && pool.treeCount().getMinValue() == 1 && pool.treeCount().getMaxValue() == 2,
                "风之旅途水池应保留 20% 概率与 1–2 棵岸边眠椰树的参数");
        helper.assertTrue(placed.getOrThrow(ModPlacedFeatures.SLUMBER_PALM_TREE).value().feature()
                        .is(ModConfiguredFeatures.SLUMBER_PALM_TREE),
                "眠椰树的 placed feature 应引用眠椰 configured feature");
        helper.assertTrue(placed.get(ModPlacedFeatures.WIND_RUNNER_CRYSTAL_ORE).isPresent(), "破风骑士水晶矿 placed feature 应已注册");
        helper.assertTrue(placed.get(ModPlacedFeatures.WIND_JOURNEY_REED_PATCH).isPresent(), "风岛芦苇 placed feature 应已注册");

        var moor = access.lookupOrThrow(Registries.BIOME).getOrThrow(ModBiomes.WIND_MOOR_ARCHIPELAGO).value();
        var moorSurfaceStructures = moor.getGenerationSettings().features()
                .get(GenerationStep.Decoration.SURFACE_STRUCTURES.ordinal());
        helper.assertTrue(moorSurfaceStructures.contains(placed.getOrThrow(ModPlacedFeatures.WIND_JOURNEY_WATER_POOL)),
                "风泊群岛应在地表结构阶段生成带有眠椰树的水池");
        var moorOres = moor.getGenerationSettings().features()
                .get(GenerationStep.Decoration.UNDERGROUND_ORES.ordinal());
        helper.assertTrue(moorOres.contains(placed.getOrThrow(ModPlacedFeatures.CONGEAL_WIND_ORE)),
                "风泊群岛应注入凝风矿");
        helper.assertTrue(moorOres.contains(placed.getOrThrow(ModPlacedFeatures.WIND_RUNNER_CRYSTAL_ORE)),
                "风泊群岛应注入破风骑士水晶矿");
        List<Holder<PlacedFeature>> moorVegetation = moor.getGenerationSettings().features()
                .get(GenerationStep.Decoration.VEGETAL_DECORATION.ordinal()).stream().toList();
        helper.assertTrue(moorVegetation.contains(placed.getOrThrow(ModPlacedFeatures.WIND_JOURNEY_FIREFLY_NEST)),
                "风泊群岛应注入萤火虫巢");
        helper.assertTrue(moorVegetation.contains(placed.getOrThrow(ModPlacedFeatures.WIND_JOURNEY_REED_PATCH)),
                "风泊群岛应注入风岛芦苇");

        var cloudLayer = access.lookupOrThrow(Registries.BIOME)
                .getOrThrow(ModBiomes.MISTY_DREAM_CLOUD_LAYER).value();
        var cloudStructures = cloudLayer.getGenerationSettings().features()
                .get(GenerationStep.Decoration.SURFACE_STRUCTURES.ordinal());
        helper.assertTrue(cloudStructures.contains(placed.getOrThrow(ModPlacedFeatures.WIND_JOURNEY_CLOUD_PATCH_LOW)),
                "迷梦云层应注入低位云团");
        helper.succeed();
    }

    @GameTest(template = "empty")
    public static void windMechanicsRegistriesLoad(GameTestHelper helper) {
        helper.getLevel().getGameRules().getRule(ModGameRules.WIND_DIRECTION);
        helper.assertTrue(ModEffects.TAILWIND.isBound(), "顺风效果应已注册");
        helper.assertTrue(ModEffects.DEADWIND.isBound(), "逆风效果应已注册");
        helper.assertTrue(ModEffects.CLOUD_MIST.isBound(), "云雾效果应已注册");
        helper.assertTrue(ModItems.WIND_KNIGHT_FLAG.isBound(), "风骑士旗帜应已注册");
        helper.succeed();
    }

    @GameTest(template = "empty")
    public static void windJourneyLootTablesLoad(GameTestHelper helper) {
        var server = helper.getLevel().getServer();
        List<ResourceKey<LootTable>> keys = List.of(
                ModLootTables.WIND_JOURNEY_CHEST_LOOT,
                ModLootTables.WIND_JOURNEY_CHEST_RARE_LOOT,
                ModLootTables.CHRISTMAS_TREE_CHEST_LOOT,
                ModLootTables.MELT_DREAM_CRYSTAL_CHEST_WIND_JOURNEY_NORMAL_LOOT,
                ModLootTables.MELT_DREAM_CRYSTAL_CHEST_WIND_JOURNEY_RARE_LOOT,
                ModLootTables.MELT_DREAM_CRYSTAL_CHEST_WIND_JOURNEY_LEGEND_LOOT);
        for (ResourceKey<LootTable> key : keys) {
            helper.assertTrue(server.reloadableRegistries().getLootTable(key) != LootTable.EMPTY,
                    "风之旅途战利品表应可加载: " + key.location());
        }
        ItemStack configured = MeltDreamCrystalChestLootTableNBT.meltDreamCrystalChestWindJourneyWorldNBT(
                ModItems.MELT_DREAM_CRYSTAL_CHEST.get());
        CompoundTag data = configured.getOrDefault(DataComponents.CUSTOM_DATA, CustomData.EMPTY).copyTag();
        helper.assertTrue(data.getList("LootTables", Tag.TAG_COMPOUND).size() == 3,
                "风之旅途水晶箱应配置普通、稀有、传奇三张战利品表");
        helper.succeed();
    }

    @GameTest(template = "empty")
    public static void windJourneyStructuresLoad(GameTestHelper helper) {
        var access = helper.getLevel().registryAccess();
        var structures = access.lookupOrThrow(Registries.STRUCTURE);
        var pools = access.lookupOrThrow(Registries.TEMPLATE_POOL);
        var sets = access.lookupOrThrow(Registries.STRUCTURE_SET);
        List<String> names = List.of(
                "wind_island", "windmill_lodge", "break_wind_knight_altar", "windmoor_tree",
                "wind_infested_stone_0", "wind_infested_stone_1", "wind_pond",
                "big_bubbles_6", "big_bubbles_7", "bocchi_0", "bocchi_1", "break_wind_curtain",
                "hakurei_reimu", "hot_air_balloon_0", "hot_air_balloon_1", "hot_air_balloon_2",
                "hot_air_balloon_3", "hot_air_balloon_4", "hot_air_balloon_5", "hot_air_balloon_6",
                "hot_air_balloon_7", "small_ballon_0", "small_ballon_1", "small_ballon_2",
                "small_ballon_3", "small_ballon_4", "small_ballon_5", "small_ballon_6",
                "small_ballon_7", "small_ballon_8", "small_ballon_9", "small_ballon_10",
                "christmas_tree_island", "windbell_cage");
        for (String name : names) {
            ResourceLocation id = ResourceLocation.fromNamespaceAndPath(PasterDreamMod.MOD_ID, name);
            helper.assertTrue(structures.get(ResourceKey.create(Registries.STRUCTURE, id)).isPresent(),
                    "风之旅途结构应已注册: " + id);
            helper.assertTrue(pools.get(ResourceKey.create(Registries.TEMPLATE_POOL, id)).isPresent(),
                    "风之旅途模板池应已注册: " + id);
        }

        List<String> templates = names.stream().filter(name -> !name.startsWith("big_bubbles_")).toList();
        for (String name : templates) {
            helper.assertTrue(helper.getLevel().getStructureManager()
                            .get(ResourceLocation.fromNamespaceAndPath(PasterDreamMod.MOD_ID, name)).isPresent(),
                    "风之旅途结构模板应可加载: " + name);
        }

        var windJourneySet = sets.getOrThrow(ResourceKey.create(Registries.STRUCTURE_SET,
                ResourceLocation.fromNamespaceAndPath(PasterDreamMod.MOD_ID, "wind_journey_structures"))).value();
        helper.assertTrue(windJourneySet.structures().size() == 2,
                "风之旅途稀有结构集应包含圣诞树岛与风铃笼");
        helper.succeed();
    }
}
