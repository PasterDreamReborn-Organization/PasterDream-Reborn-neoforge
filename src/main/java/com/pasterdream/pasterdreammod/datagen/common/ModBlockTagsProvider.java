package com.pasterdream.pasterdreammod.datagen.common;

import com.pasterdream.pasterdreammod.PasterDreamMod;
import com.pasterdream.pasterdreammod.init.ModBlocks;
import com.pasterdream.pasterdreammod.tag.ModBlockTags;
import net.minecraft.core.HolderLookup;
import net.minecraft.data.PackOutput;
import net.minecraft.tags.BlockTags;
import net.minecraft.world.level.block.Blocks;
import net.neoforged.neoforge.common.Tags;
import net.neoforged.neoforge.common.data.BlockTagsProvider;
import net.neoforged.neoforge.common.data.ExistingFileHelper;

import java.util.concurrent.CompletableFuture;

public class ModBlockTagsProvider extends BlockTagsProvider {
    public ModBlockTagsProvider(PackOutput output, CompletableFuture<HolderLookup.Provider> lookupProvider, ExistingFileHelper existingFileHelper) {
        super(output, lookupProvider, PasterDreamMod.MOD_ID, existingFileHelper);
    }

    @Override
    protected void addTags(HolderLookup.Provider pProvider) {
        var flowerPots = tag(BlockTags.FLOWER_POTS);
        for (var potted : ModBlocks.POTTED_PLANTS.values()) {
            flowerPots.add(potted.get());
        }
        tag(ModBlockTags.PLIER_PLANTS)
                .add(ModBlocks.STEM_GRASS.get())
                .add(ModBlocks.TALL_STEM_GRASS.get())
                .add(ModBlocks.DYEDREAM_MOSS.get())
                .add(ModBlocks.SINGULARITY_FERN.get())
                .add(ModBlocks.DYEDREAM_LILY_PAD.get())
                .add(ModBlocks.DYEDREAM_SEAGRASS.get())
                .add(ModBlocks.DYEDREAM_VINE.get())
                .add(ModBlocks.DYEDREAM_LOTUS.get())
                .add(ModBlocks.DREAMING_LOTUS.get())
                .add(ModBlocks.MISTY_DREAMING_LOTUS.get())
                .add(ModBlocks.GOLDENROD.get())
                .add(ModBlocks.FERRARIA_CRISPA.get())
                .add(ModBlocks.EUSTOMA.get())
                .add(ModBlocks.MALVA_SINENSIS_CAVAN.get())
                .add(ModBlocks.LINHT_FLOWER.get())
                .add(ModBlocks.DYEDREAM_LILY_OF_THE_VALLEY.get())
                .add(ModBlocks.GOLDEN_LEAF_LILY_OF_THE_VALLEY.get())
                .add(ModBlocks.BLAZE_FLOWER.get())
                .add(ModBlocks.WHITE_ORCHID_FLOWER.get())
                .add(ModBlocks.EDELWEISS.get())
                .add(ModBlocks.NIPPY_EDELWEISS.get())
                .add(ModBlocks.CRIMSON_THORNS.get())
                .add(ModBlocks.REED.get())
                .add(ModBlocks.OATS.get())
                .add(ModBlocks.RYE.get())
                .add(ModBlocks.JUNGLE_SPORANGIUM.get())
                .add(ModBlocks.PINK_MUSHROOM.get())
                .add(ModBlocks.TALL_PINK_MUSHROOM.get())
                .add(ModBlocks.SHADOW_SHORT_ROOTS.get())
                .add(ModBlocks.SHADOW_ROOTS.get())
                .add(ModBlocks.SHADOW_STEM_FERN.get())
                .add(ModBlocks.SHADOW_SPROUTS.get())
                .add(ModBlocks.SHADOW_FERN.get())
                .add(ModBlocks.SHADOW_FUNGUS.get());
        tag(BlockTags.FLOWERS)
                .add(ModBlocks.GOLDENROD.get())
                .add(ModBlocks.FERRARIA_CRISPA.get())
                .add(ModBlocks.EUSTOMA.get())
                .add(ModBlocks.MALVA_SINENSIS_CAVAN.get())
                .add(ModBlocks.BLAZE_FLOWER.get())
                .add(ModBlocks.WHITE_ORCHID_FLOWER.get())
                .add(ModBlocks.EDELWEISS.get())
                .add(ModBlocks.NIPPY_EDELWEISS.get())
                .add(ModBlocks.DYEDREAM_LILY_OF_THE_VALLEY.get())
                .add(ModBlocks.GOLDEN_LEAF_LILY_OF_THE_VALLEY.get())
                .add(ModBlocks.LINHT_FLOWER.get())
                .add(ModBlocks.MISTY_DREAMING_LOTUS.get())
                .add(ModBlocks.DREAMING_LOTUS.get());

        tag(BlockTags.SMALL_FLOWERS)
                .add(ModBlocks.GOLDENROD.get())
                .add(ModBlocks.FERRARIA_CRISPA.get())
                .add(ModBlocks.EUSTOMA.get())
                .add(ModBlocks.MALVA_SINENSIS_CAVAN.get())
                .add(ModBlocks.BLAZE_FLOWER.get())
                .add(ModBlocks.WHITE_ORCHID_FLOWER.get())
                .add(ModBlocks.EDELWEISS.get())
                .add(ModBlocks.NIPPY_EDELWEISS.get())
                .add(ModBlocks.DYEDREAM_LILY_OF_THE_VALLEY.get())
                .add(ModBlocks.GOLDEN_LEAF_LILY_OF_THE_VALLEY.get())
                .add(ModBlocks.LINHT_FLOWER.get())
                .add(ModBlocks.DYEDREAM_LILY_PAD.get())
                .add(ModBlocks.DYEDREAM_LOTUS.get());

        tag(BlockTags.SAPLINGS)
                .add(ModBlocks.DYEDREAM_SAPLING.get())
                .add(ModBlocks.SLUMBER_PALM_SAPLING.get())
                .add(ModBlocks.WIND_MOOR_SAPLING.get());

        tag(ModBlockTags.DYEDREAM_GROUND_PLANTS_CAN_SPAWN_ON)
                .add(ModBlocks.DYEDREAM_DIRT.get())
                .add(ModBlocks.DYEDREAM_GRASS_BLOCK.get());

        // 可攀爬方块（藤蔓、梯子等）
        tag(BlockTags.CLIMBABLE)
                .add(ModBlocks.DYEDREAM_VINE.get());
        tag(ModBlockTags.WHITE_COROLLA_CAN_PLACE_ON).add(Blocks.SNOW_BLOCK).addTag(BlockTags.DIRT);
        tag(ModBlockTags.CRIMSON_THORNS_CAN_PLACE_ON).add(Blocks.CRIMSON_NYLIUM, Blocks.NETHERRACK, Blocks.MAGMA_BLOCK);
        tag(ModBlockTags.BLAZE_FLOWER_CAN_PLACE_ON).add(Blocks.CRIMSON_NYLIUM, Blocks.NETHERRACK, Blocks.MAGMA_BLOCK);
        tag(ModBlockTags.SHADOW_PLANTS_CAN_PLACE_ON)
                .add(Blocks.CRIMSON_NYLIUM, Blocks.WARPED_NYLIUM, Blocks.MYCELIUM)
                .add(ModBlocks.SHADOW_NYLIUM.get());
        // ===== 染梦地形方块 =====
        tag(BlockTags.DIRT)
                .add(ModBlocks.DYEDREAM_DIRT.get())
                .add(ModBlocks.DYEDREAM_GRASS_BLOCK.get())
                .add(ModBlocks.CYAN_MOSS_STONE.get());

        tag(BlockTags.ANIMALS_SPAWNABLE_ON)
                .add(ModBlocks.DYEDREAM_GRASS_BLOCK.get());

        tag(BlockTags.FOXES_SPAWNABLE_ON)
                .add(ModBlocks.DYEDREAM_GRASS_BLOCK.get());

        tag(BlockTags.MINEABLE_WITH_SHOVEL)
                .add(ModBlocks.DYEDREAM_DIRT.get())
                .add(ModBlocks.DYEDREAM_GRASS_BLOCK.get())
                .add(ModBlocks.DYEDREAM_FARMLAND.get())
                .add(ModBlocks.DYEDREAM_SAND.get())
                .add(ModBlocks.SOUL_ORE.get())
                .add(ModBlocks.SALT_BLOCK.get())
                .add(ModBlocks.WHITE_SAND.get())
                .add(ModBlocks.CONGEAL_WIND_ORE.get());

        tag(BlockTags.SAND)
                .add(ModBlocks.DYEDREAM_SAND.get())
                .add(ModBlocks.WHITE_SAND.get());

        tag(BlockTags.MINEABLE_WITH_HOE)
                .add(ModBlocks.DYEDREAM_LEAVES.get())
                .add(ModBlocks.DYEDREAM_WORLDTREE_LEAVES.get())
                .add(ModBlocks.PINK_MUSHROOM_BLOCK.get())
                .add(ModBlocks.PINK_MUSHROOM_STEM.get())
                .add(ModBlocks.PINK_SHROOMLIGHT.get())
                .add(ModBlocks.SHADOW_SHROOMLIGHT.get())
                .add(ModBlocks.SHADOW_WART_BLOCK.get())
                .add(ModBlocks.SHADOW_HAND_TRAP.get())
                .add(ModBlocks.SLUMBER_PALM_LEAVES.get())
                .add(ModBlocks.WIND_MOOR_LEAVES_0.get())
                .add(ModBlocks.WIND_MOOR_LEAVES_1.get());

        tag(BlockTags.MINEABLE_WITH_AXE)
                .add(ModBlocks.LUMEN_TORCH.get(), ModBlocks.LUMEN_WALL_TORCH.get())
                .add(ModBlocks.DYEDREAM_LOG.get())
                .add(ModBlocks.DYEDREAM_WOOD.get())
                .add(ModBlocks.DYEDREAM_PLANKS.get())
                .add(ModBlocks.DYEDREAM_SIGN.get(), ModBlocks.DYEDREAM_WALL_SIGN.get())
                .add(ModBlocks.DYEDREAM_HANGING_SIGN.get(), ModBlocks.DYEDREAM_WALL_HANGING_SIGN.get())
                .add(ModBlocks.DYEDREAM_BOOKSHELF.get(), ModBlocks.DYEDREAM_CHISELED_BOOKSHELF.get())
                .add(ModBlocks.DYEDREAM_CHEST.get())                .add(ModBlocks.DYEDREAM_STAIRS.get())
                .add(ModBlocks.DYEDREAM_SLAB.get())
                .add(ModBlocks.DYEDREAM_FENCE.get())
                .add(ModBlocks.DYEDREAM_FENCE_GATE.get())
                .add(ModBlocks.DYEDREAM_PANE.get())
                .add(ModBlocks.DYEDREAM_DOOR.get())
                .add(ModBlocks.DYEDREAM_TRAPDOOR.get())
                .add(ModBlocks.DYEDREAM_PRESSURE_PLATE.get())
                .add(ModBlocks.DYEDREAM_BUTTON.get())
                .add(ModBlocks.DYEDREAM_DESK.get())
                .add(ModBlocks.PINK_MUSHROOM_BLOCK.get())
                .add(ModBlocks.PINK_MUSHROOM_STEM.get())
                .add(ModBlocks.PINK_SHROOMLIGHT.get())
                .add(ModBlocks.SHADOW_DESK.get())
                .add(ModBlocks.WIND_MOOR_DESK.get())
                .add(ModBlocks.PICNIC_BASKET.get())
                .add(ModBlocks.WIND_MOOR_CRATE.get())
                .add(ModBlocks.DREAM_ACCUMULATOR.get())
                // 灯影之下
                .add(ModBlocks.SHADOW_STEM.get())
                .add(ModBlocks.SHADOW_HYPHAE.get())
                .add(ModBlocks.STRIPPED_SHADOW_STEM.get())
                .add(ModBlocks.STRIPPED_SHADOW_HYPHAE.get())
                .add(ModBlocks.SHADOW_PLANKS.get())
                .add(ModBlocks.SHADOW_STAIRS.get())
                .add(ModBlocks.SHADOW_SLAB.get())
                .add(ModBlocks.SHADOW_FENCE.get())
                .add(ModBlocks.SHADOW_FENCE_GATE.get())
                .add(ModBlocks.SHADOW_PANE.get())
                .add(ModBlocks.SHADOW_DOOR.get())
                .add(ModBlocks.SHADOW_TRAPDOOR.get())
                .add(ModBlocks.SHADOW_PRESSURE_PLATE.get())
                .add(ModBlocks.SHADOW_BUTTON.get())
                .add(ModBlocks.SHADOW_BOOKSHELF.get())
                .add(ModBlocks.WORN_SHADOW_BOOKSHELF.get())
                .add(ModBlocks.COBWEB_SHADOW_BOOKSHELF.get())
                .add(ModBlocks.KEY_SHADOW_BOOKSHELF.get())
                // 眠椰树系列
                .add(ModBlocks.SLUMBER_PALM_LOG.get())
                .add(ModBlocks.SLUMBER_PALM_WOOD.get())
                .add(ModBlocks.STRIPPED_SLUMBER_PALM_LOG.get())
                .add(ModBlocks.STRIPPED_SLUMBER_PALM_WOOD.get())
                .add(ModBlocks.SLUMBER_PALM_PLANKS.get())
                .add(ModBlocks.SLUMBER_PALM_BLOCK.get())
                .add(ModBlocks.SLUMBER_PALM_WALL_BLOCK.get())
                // 风之旅途
                .add(ModBlocks.WIND_MOOR_LOG.get())
                .add(ModBlocks.WIND_MOOR_WOOD.get())
                .add(ModBlocks.STRIPPED_WIND_MOOR_LOG.get())
                .add(ModBlocks.STRIPPED_WIND_MOOR_WOOD.get())
                .add(ModBlocks.WIND_MOOR_PLANKS.get())
                .add(ModBlocks.WIND_MOOR_STAIRS.get())
                .add(ModBlocks.WIND_MOOR_SLAB.get())
                .add(ModBlocks.WIND_MOOR_FENCE.get())
                .add(ModBlocks.WIND_MOOR_FENCE_GATE.get())
                .add(ModBlocks.WIND_MOOR_PANE.get())
                .add(ModBlocks.WIND_MOOR_DOOR.get())
                .add(ModBlocks.WIND_MOOR_TRAPDOOR.get())
                .add(ModBlocks.WIND_MOOR_PRESSURE_PLATE.get())
                .add(ModBlocks.WIND_MOOR_BUTTON.get())
                .add(ModBlocks.BIRDS_NEST.get())
                .add(ModBlocks.RESEARCH_TABLE.get());

        tag(BlockTags.PLANKS)
                .add(ModBlocks.DYEDREAM_PLANKS.get())
                .add(ModBlocks.SHADOW_PLANKS.get())
                .add(ModBlocks.SLUMBER_PALM_PLANKS.get())
                .add(ModBlocks.WIND_MOOR_PLANKS.get());

        tag(BlockTags.WOODEN_STAIRS)
                .add(ModBlocks.DYEDREAM_STAIRS.get())
                .add(ModBlocks.SHADOW_STAIRS.get())
                .add(ModBlocks.WIND_MOOR_STAIRS.get());

        tag(BlockTags.WOODEN_SLABS)
                .add(ModBlocks.DYEDREAM_SLAB.get())
                .add(ModBlocks.SHADOW_SLAB.get())
                .add(ModBlocks.WIND_MOOR_SLAB.get());

        tag(BlockTags.WOODEN_FENCES)
                .add(ModBlocks.DYEDREAM_FENCE.get())
                .add(ModBlocks.SHADOW_FENCE.get())
                .add(ModBlocks.WIND_MOOR_FENCE.get());

        tag(BlockTags.FENCE_GATES)
                .add(ModBlocks.DYEDREAM_FENCE_GATE.get())
                .add(ModBlocks.SHADOW_FENCE_GATE.get())
                .add(ModBlocks.WIND_MOOR_FENCE_GATE.get());

        tag(BlockTags.WOODEN_DOORS)
                .add(ModBlocks.DYEDREAM_DOOR.get())
                .add(ModBlocks.SHADOW_DOOR.get())
                .add(ModBlocks.WIND_MOOR_DOOR.get());

        tag(BlockTags.WOODEN_TRAPDOORS)
                .add(ModBlocks.DYEDREAM_TRAPDOOR.get())
                .add(ModBlocks.SHADOW_TRAPDOOR.get())
                .add(ModBlocks.WIND_MOOR_TRAPDOOR.get());

        tag(BlockTags.WOODEN_PRESSURE_PLATES)
                .add(ModBlocks.DYEDREAM_PRESSURE_PLATE.get())
                .add(ModBlocks.SHADOW_PRESSURE_PLATE.get())
                .add(ModBlocks.WIND_MOOR_PRESSURE_PLATE.get());

        tag(BlockTags.WOODEN_BUTTONS)
                .add(ModBlocks.DYEDREAM_BUTTON.get())
                .add(ModBlocks.SHADOW_BUTTON.get())
                .add(ModBlocks.WIND_MOOR_BUTTON.get());

        tag(BlockTags.COMPLETES_FIND_TREE_TUTORIAL)
                .add(ModBlocks.DYEDREAM_LOG.get())
                .add(ModBlocks.DYEDREAM_WOOD.get())
                .add(ModBlocks.LIGHT_BALL.get())
                .add(ModBlocks.SHADOW_STEM.get())
                .add(ModBlocks.SHADOW_HYPHAE.get())
                .add(ModBlocks.STRIPPED_SHADOW_STEM.get())
                .add(ModBlocks.STRIPPED_SHADOW_HYPHAE.get())
                .add(ModBlocks.SLUMBER_PALM_LOG.get())
                .add(ModBlocks.SLUMBER_PALM_WOOD.get())
                .add(ModBlocks.STRIPPED_SLUMBER_PALM_LOG.get())
                .add(ModBlocks.STRIPPED_SLUMBER_PALM_WOOD.get())
                .add(ModBlocks.WIND_MOOR_LOG.get())
                .add(ModBlocks.WIND_MOOR_WOOD.get())
                .add(ModBlocks.STRIPPED_WIND_MOOR_LOG.get())
                .add(ModBlocks.STRIPPED_WIND_MOOR_WOOD.get());

        tag(BlockTags.LOGS_THAT_BURN)
                .add(ModBlocks.DYEDREAM_LOG.get())
                .add(ModBlocks.DYEDREAM_WOOD.get())
                .add(ModBlocks.SLUMBER_PALM_LOG.get())
                .add(ModBlocks.SLUMBER_PALM_WOOD.get())
                .add(ModBlocks.STRIPPED_SLUMBER_PALM_LOG.get())
                .add(ModBlocks.STRIPPED_SLUMBER_PALM_WOOD.get())
                .add(ModBlocks.WIND_MOOR_LOG.get())
                .add(ModBlocks.WIND_MOOR_WOOD.get())
                .add(ModBlocks.STRIPPED_WIND_MOOR_LOG.get())
                .add(ModBlocks.STRIPPED_WIND_MOOR_WOOD.get());

        tag(BlockTags.LOGS)
                .add(ModBlocks.DYEDREAM_LOG.get())
                .add(ModBlocks.DYEDREAM_WOOD.get())
                .add(ModBlocks.SHADOW_STEM.get())
                .add(ModBlocks.SHADOW_HYPHAE.get())
                .add(ModBlocks.STRIPPED_SHADOW_STEM.get())
                .add(ModBlocks.STRIPPED_SHADOW_HYPHAE.get())
                .add(ModBlocks.SLUMBER_PALM_LOG.get())
                .add(ModBlocks.SLUMBER_PALM_WOOD.get())
                .add(ModBlocks.STRIPPED_SLUMBER_PALM_LOG.get())
                .add(ModBlocks.STRIPPED_SLUMBER_PALM_WOOD.get())
                .add(ModBlocks.WIND_MOOR_LOG.get())
                .add(ModBlocks.WIND_MOOR_WOOD.get())
                .add(ModBlocks.STRIPPED_WIND_MOOR_LOG.get())
                .add(ModBlocks.STRIPPED_WIND_MOOR_WOOD.get());

        tag(BlockTags.LEAVES)
                .add(ModBlocks.DYEDREAM_LEAVES.get())
                .add(ModBlocks.DYEDREAM_WORLDTREE_LEAVES.get())
                .add(ModBlocks.SLUMBER_PALM_LEAVES.get())
                .add(ModBlocks.WIND_MOOR_LEAVES_0.get())
                .add(ModBlocks.WIND_MOOR_LEAVES_1.get());

        tag(ModBlockTags.DYEDREAM_DIRT)
                .add(ModBlocks.DYEDREAM_DIRT.get())
                .add(ModBlocks.DYEDREAM_GRASS_BLOCK.get());

        // 源对原版方解石的额外标签：可作为染梦晶芽生成基底
        tag(ModBlockTags.DYEDREAM_BUD_CAN_SPAWN_ON)
                .add(ModBlocks.DYEDREAM_DIRT.get())
                .add(ModBlocks.DYEDREAM_GRASS_BLOCK.get())
                .add(Blocks.CALCITE)
                .add(ModBlocks.DYEDREAM_BUDDING_BLOCK.get());

        tag(ModBlockTags.SHADOW_EROSION_TOOL_CAN_BOOST)
                .add(ModBlocks.SHADOW.get())
                .add(ModBlocks.THICK_SHADOW.get())
                .add(Blocks.DEEPSLATE)
                .add(Blocks.COBBLED_DEEPSLATE)
                .add(Blocks.COBBLED_DEEPSLATE_STAIRS)
                .add(Blocks.COBBLED_DEEPSLATE_SLAB)
                .add(Blocks.COBBLED_DEEPSLATE_WALL)
                .add(Blocks.POLISHED_DEEPSLATE)
                .add(Blocks.POLISHED_DEEPSLATE_STAIRS)
                .add(Blocks.POLISHED_DEEPSLATE_SLAB)
                .add(Blocks.POLISHED_DEEPSLATE_WALL)
                .add(Blocks.DEEPSLATE_BRICKS)
                .add(Blocks.DEEPSLATE_BRICK_STAIRS)
                .add(Blocks.DEEPSLATE_BRICK_SLAB)
                .add(Blocks.DEEPSLATE_BRICK_WALL)
                .add(Blocks.DEEPSLATE_TILES)
                .add(Blocks.DEEPSLATE_TILE_STAIRS)
                .add(Blocks.DEEPSLATE_TILE_SLAB)
                .add(Blocks.DEEPSLATE_TILE_WALL)
                .add(Blocks.CHISELED_DEEPSLATE)
                .add(Blocks.CRACKED_DEEPSLATE_BRICKS)
                .add(Blocks.CRACKED_DEEPSLATE_TILES)
                .addTag(Tags.Blocks.ORES_IN_GROUND_DEEPSLATE)
                .add(Blocks.SCULK)
                .add(Blocks.SCULK_SENSOR)
                .add(Blocks.CALIBRATED_SCULK_SENSOR)
                .add(Blocks.SCULK_SHRIEKER)
                .add(Blocks.SCULK_CATALYST)
                .add(Blocks.SCULK_VEIN)
                .add(ModBlocks.SHADOW_HAND_TRAP.get())
                .add(ModBlocks.SHADOW_STONE.get())
                .add(ModBlocks.SHADOW_STONE_BRICK.get())
                .add(ModBlocks.SHADOW_STONE_BRICK_STAIRS.get())
                .add(ModBlocks.SHADOW_STONE_BRICK_SLAB.get())
                .add(ModBlocks.SHADOW_STONE_BRICK_WALL.get())
                .add(ModBlocks.NARROW_SHADOW_STONE_BRICK.get())
                .add(ModBlocks.NARROW_SHADOW_STONE_BRICK_STAIRS.get())
                .add(ModBlocks.NARROW_SHADOW_STONE_BRICK_SLAB.get())
                .add(ModBlocks.NARROW_SHADOW_STONE_BRICK_WALL.get())
                .add(ModBlocks.SHADOW_STONE_TILES.get())
                .add(ModBlocks.SHADOW_STONE_TILES_STAIRS.get())
                .add(ModBlocks.SHADOW_STONE_TILES_SLAB.get())
                .add(ModBlocks.SHADOW_STONE_TILES_WALL.get())
                .add(ModBlocks.CRACKED_SHADOW_STONE_BRICK.get())
                .add(ModBlocks.CHISELED_SHADOW_STONE_BRICK.get())
                .add(ModBlocks.SHATTERED_SHADOW_DUNGEON_BRICKS.get())
                .add(ModBlocks.SHADOW_NYLIUM.get())
                .add(ModBlocks.SHADOW_WART_BLOCK.get())
                .add(ModBlocks.SHADOW_STEM.get())
                .add(ModBlocks.SHADOW_HYPHAE.get())
                .add(ModBlocks.STRIPPED_SHADOW_STEM.get())
                .add(ModBlocks.STRIPPED_SHADOW_HYPHAE.get())
                .add(ModBlocks.SHADOW_SHROOMLIGHT.get())
                .add(ModBlocks.SHADOW_LIGHT.get())
                .add(ModBlocks.SHADOW_CANDLE.get())
                .add(ModBlocks.SHADOW_PLANKS.get())
                .add(ModBlocks.SHADOW_STAIRS.get())
                .add(ModBlocks.SHADOW_SLAB.get())
                .add(ModBlocks.SHADOW_FENCE.get())
                .add(ModBlocks.SHADOW_FENCE_GATE.get())
                .add(ModBlocks.SHADOW_PANE.get())
                .add(ModBlocks.SHADOW_DOOR.get())
                .add(ModBlocks.SHADOW_TRAPDOOR.get())
                .add(ModBlocks.SHADOW_PRESSURE_PLATE.get())
                .add(ModBlocks.SHADOW_BUTTON.get())
                .add(ModBlocks.SHADOW_BOOKSHELF.get())
                .add(ModBlocks.WORN_SHADOW_BOOKSHELF.get())
                .add(ModBlocks.COBWEB_SHADOW_BOOKSHELF.get())
                .add(ModBlocks.KEY_SHADOW_BOOKSHELF.get())
                .add(ModBlocks.BLACK_METAL_BLOCK.get())
                .add(ModBlocks.RUST_BLACK_METAL_BLOCK.get())
                .add(ModBlocks.RUST_BLACK_METAL_WALL.get())
                .add(ModBlocks.RUST_BLACK_METAL_BARS.get())
                .add(ModBlocks.CLAY_POT.get())
                .add(ModBlocks.SHADOW_CLAY_POT.get())
                .add(ModBlocks.SHADOW_DESK.get())
                .add(ModBlocks.SHADOW_CHEST.get())
                .add(ModBlocks.SHADOW_BLAST_FURNACE_CORE.get());
        // 可以用镐来挖掘
        tag(BlockTags.MINEABLE_WITH_PICKAXE)
                .add(ModBlocks.DYEDREAM_QUARTZ_ORE.get())
                .add(ModBlocks.DYEDREAM_DUST_ORE.get())
                .add(ModBlocks.AMBER_CANDY_ORE.get())
                .add(ModBlocks.CALCITE_COAL_ORE.get())
                .add(ModBlocks.CALCITE_IRON_ORE.get())
                .add(ModBlocks.CALCITE_COPPER_ORE.get())
                .add(ModBlocks.CALCITE_GOLD_ORE.get())
                .add(ModBlocks.CALCITE_REDSTONE_ORE.get())
                .add(ModBlocks.CALCITE_LAPIS_ORE.get())
                .add(ModBlocks.CALCITE_DIAMOND_ORE.get())
                .add(ModBlocks.CALCITE_EMERALD_ORE.get())
                .add(ModBlocks.DYEDREAM_QUARTZ_BLOCK.get())
                .add(ModBlocks.SMOOTH_DYEDREAM_QUARTZ_BLOCK.get())
                .add(ModBlocks.BRICKS_DYEDREAM_QUARTZ_BLOCK.get())
                .add(ModBlocks.PILLAR_DYEDREAM_QUARTZ_BLOCK.get())
                .add(ModBlocks.CHISELED_DYEDREAM_QUARTZ_BLOCK.get())
                .add(ModBlocks.DYEDREAM_QUARTZ_BLOCK_STAIRS.get())
                .add(ModBlocks.DYEDREAM_QUARTZ_BLOCK_SLAB.get())
                .add(ModBlocks.DYEDREAM_QUARTZ_BLOCK_WALL.get())
                .add(ModBlocks.DYEDREAM_BUDDING_BLOCK.get())
                .add(ModBlocks.DYEDREAM_BUD_BLOCK.get())
                .add(ModBlocks.DYEDREAM_WORLD_LEAPSTONE.get())
                .add(ModBlocks.SMALL_DYEDREAM_BUD.get())
                .add(ModBlocks.MEDIUM_DYEDREAM_BUD.get())
                .add(ModBlocks.LARGE_DYEDREAM_BUD.get())
                .add(ModBlocks.DYEDREAM_ALLOY_BLOCK.get())
                .add(ModBlocks.TITANIUM_ORE.get())
                .add(ModBlocks.DEEPSLATE_TITANIUM_ORE.get())
                .add(ModBlocks.RAW_TITANIUM_BLOCK.get())
                .add(ModBlocks.TITANIUM_BLOCK.get())
                .add(ModBlocks.MOLTEN_GOLD_ORE.get())
                .add(ModBlocks.MOLTEN_GOLD_BLOCK.get())
                .add(ModBlocks.LOST_SWORD_TOMB.get())
                .add(ModBlocks.PEBBLE.get())
                .add(ModBlocks.BREAK_WIND_CURTAIN.get())
                // 生命水晶、狐狸雕像与武器工坊
                .add(ModBlocks.LIFE_CRYSTAL.get())
                .add(ModBlocks.GOLDEN_FOX_SCULPTURE.get())
                .add(ModBlocks.FOX_SCULPTURE.get())
                .add(ModBlocks.WEAPON_WORKSHOP_CRAFTING_TABLE.get())
                .add(ModBlocks.WEAPON_WORKSHOP_ANVIL.get())
                .add(ModBlocks.WEAPON_WORKSHOP_COOLER_POT.get())
                .add(ModBlocks.WEAPON_WORKSHOP_HAMMER.get())
                .add(ModBlocks.WEAPON_WORKSHOP_GRIND_STONE.get())
                .add(ModBlocks.WEAPON_WORKSHOP_BLAST_FURNACE.get())
                .add(ModBlocks.DREAM_CAULDRON.get())
                .add(ModBlocks.DREAM_ACCUMULATOR.get())
                .add(ModBlocks.SHADOW_BLAST_FURNACE.get())
                .add(ModBlocks.CLAYPAN.get())
                .add(ModBlocks.SHADOW_CHEST.get())
                .add(ModBlocks.OPENED_MELT_DREAM_CRYSTAL_CHEST.get())
                .add(ModBlocks.POLISHED_CALCITE.get())
                .add(ModBlocks.POLISHED_CALCITE_STAIRS.get())
                .add(ModBlocks.POLISHED_CALCITE_SLAB.get())
                .add(ModBlocks.POLISHED_CALCITE_WALL.get())
                .add(ModBlocks.CALCITE_TILES.get())
                .add(ModBlocks.CALCITE_TILES_STAIRS.get())
                .add(ModBlocks.CALCITE_TILES_SLAB.get())
                .add(ModBlocks.CALCITE_TILES_WALL.get())
                .add(ModBlocks.CALCITE_CONE.get())
                .add(ModBlocks.DYEDREAM_SANDSTONE.get())
                .add(ModBlocks.DYEDREAM_SANDSTONE_STAIRS.get())
                .add(ModBlocks.DYEDREAM_SANDSTONE_SLAB.get())
                .add(ModBlocks.DYEDREAM_SANDSTONE_WALL.get())
                .add(ModBlocks.CUT_DYEDREAM_SANDSTONE.get())
                .add(ModBlocks.CUT_DYEDREAM_SANDSTONE_STAIRS.get())
                .add(ModBlocks.CUT_DYEDREAM_SANDSTONE_SLAB.get())
                .add(ModBlocks.CUT_DYEDREAM_SANDSTONE_WALL.get())
                .add(ModBlocks.CHISELED_DYEDREAM_SANDSTONE.get())
                .add(ModBlocks.SMOOTH_DYEDREAM_SANDSTONE.get())
                .add(ModBlocks.SMOOTH_DYEDREAM_SANDSTONE_STAIRS.get())
                .add(ModBlocks.SMOOTH_DYEDREAM_SANDSTONE_SLAB.get())
                .add(ModBlocks.SMOOTH_DYEDREAM_SANDSTONE_WALL.get())
                .add(ModBlocks.DYEDREAM_BUD_BRICKS.get())
                .add(ModBlocks.DYEDREAM_BUD_STAIRS.get())
                .add(ModBlocks.DYEDREAM_BUD_SLAB.get())
                .add(ModBlocks.DYEDREAM_BUD_WALL.get())
                .add(ModBlocks.DYEDREAM_ICE.get())
                .add(ModBlocks.DYEDREAM_PACKED_ICE.get())
                .add(ModBlocks.DYEDREAM_CRYSTAL_LANTERN.get())
                .add(ModBlocks.DYEDREAM_LANTERN.get())
                .add(ModBlocks.ICE_STONE.get())
                .add(ModBlocks.ICE_BUD.get())
                .add(ModBlocks.CHARGED_AMETHYST_BLOCK.get())
                // 灯影之下
                .add(ModBlocks.SHADOW_STONE.get())
                .add(ModBlocks.SHADOW_STONE_BRICK.get())
                .add(ModBlocks.SHADOW_STONE_BRICK_STAIRS.get())
                .add(ModBlocks.SHADOW_STONE_BRICK_SLAB.get())
                .add(ModBlocks.SHADOW_STONE_BRICK_WALL.get())
                .add(ModBlocks.NARROW_SHADOW_STONE_BRICK.get())
                .add(ModBlocks.NARROW_SHADOW_STONE_BRICK_STAIRS.get())
                .add(ModBlocks.NARROW_SHADOW_STONE_BRICK_SLAB.get())
                .add(ModBlocks.NARROW_SHADOW_STONE_BRICK_WALL.get())
                .add(ModBlocks.SHADOW_STONE_TILES.get())
                .add(ModBlocks.SHADOW_STONE_TILES_STAIRS.get())
                .add(ModBlocks.SHADOW_STONE_TILES_SLAB.get())
                .add(ModBlocks.SHADOW_STONE_TILES_WALL.get())
                .add(ModBlocks.CRACKED_SHADOW_STONE_BRICK.get())
                .add(ModBlocks.CHISELED_SHADOW_STONE_BRICK.get())
                .add(ModBlocks.SHADOW_STONE_CAGE_RUNE.get())
                .add(ModBlocks.SHADOW_STONE_HOLY_GRAIL_RUNE.get())
                .add(ModBlocks.SHADOW_STONE_OBLATION_RUNE.get())
                .add(ModBlocks.SHADOW_STONE_TRIPOD_CAULDRON_RUNE.get())
                .add(ModBlocks.SHADOW_DUNGEON_STONE.get())
                .add(ModBlocks.CHISELED_SHADOW_DUNGEON_BRICKS.get())
                .add(ModBlocks.SHADOW_DUNGEON_BRICKS.get())
                .add(ModBlocks.CRACKED_SHADOW_DUNGEON_BRICKS.get())
                .add(ModBlocks.FRACTURED_SHADOW_DUNGEON_BRICKS.get())
                .add(ModBlocks.SHADOW_DUNGEON_BRICK_STAIRS.get())
                .add(ModBlocks.SHADOW_DUNGEON_BRICK_SLAB.get())
                .add(ModBlocks.SHATTERED_SHADOW_DUNGEON_BRICKS.get())
                .add(ModBlocks.SHADOW_ARENA_BLOCK.get())
                .add(ModBlocks.SHADOW_FISSURE_0.get())
                .add(ModBlocks.SHADOW_FISSURE_1.get())
                .add(ModBlocks.SHADOW_FISSURE_2.get())
                .add(ModBlocks.SHADOW_FISSURE_3.get())
                .add(ModBlocks.SHADOW_FISSURE_4.get())
                .add(ModBlocks.SHADOW_FISSURE_5.get())
                .add(ModBlocks.SHADOW_NYLIUM.get())
                .add(ModBlocks.SHADOW_LIGHT.get())
                .add(ModBlocks.SHADOW_CANDLE.get())
                .add(ModBlocks.RUST_BLACK_METAL_BLOCK.get())
                .add(ModBlocks.RUST_BLACK_METAL_WALL.get())
                .add(ModBlocks.RUST_BLACK_METAL_BARS.get())
                .add(ModBlocks.BLACK_METAL_BLOCK.get())
                .add(ModBlocks.CLAY_POT.get())
                .add(ModBlocks.SHADOW_CLAY_POT.get())
                .add(ModBlocks.SHADOW_BRAZIER.get())
                .add(ModBlocks.WIND_RUNNER_CRYSTAL_ORE.get())
                .add(ModBlocks.CONGEAL_WIND_ORE.get())
                // 风之旅途
                .add(ModBlocks.WIND_RUNNER_CRYSTAL_BLOCK.get())
                .add(ModBlocks.CONGEAL_WIND_IRON_BLOCK.get())
                .add(ModBlocks.FLUFFY_WIND_ALLOY_BLOCK.get())
                .add(ModBlocks.EJECTION_PRESSURE_PLATE.get())
                .add(ModBlocks.EJECTION_PRESSURE_BLOCK.get())
                .add(ModBlocks.CONGEAL_WIND_IRON_BARS.get())
                .add(ModBlocks.CONGEAL_WIND_IRON_LANTERN.get())
                .add(ModBlocks.CONGEAL_WIND_IRON_CHAIN.get())
                .add(ModBlocks.TITANIUM_CHAIN.get())
                .add(ModBlocks.CONGEAL_WIND_IRON_TRAPDOOR.get())
                .add(ModBlocks.CONGEAL_WIND_IRON_PRESSURE_PLATE.get())
                .add(ModBlocks.CONGEAL_WIND_BLOCK.get())
                .add(ModBlocks.CYAN_STONE.get())
                .add(ModBlocks.CYAN_MOSS_STONE.get())
                .add(ModBlocks.CYAN_STONE_BRICKS.get())
                .add(ModBlocks.CYAN_STONE_BRICK_STAIRS.get())
                .add(ModBlocks.CYAN_STONE_BRICK_SLAB.get())
                .add(ModBlocks.CYAN_STONE_BRICK_WALL.get())
                .add(ModBlocks.CYAN_STONE_PRESSURE_PLATE.get())
                .add(ModBlocks.CYAN_STONE_BUTTON.get())
                .add(ModBlocks.MOSSY_CYAN_STONE_BRICKS.get())
                .add(ModBlocks.MOSSY_CYAN_STONE_BRICK_STAIRS.get())
                .add(ModBlocks.MOSSY_CYAN_STONE_BRICK_SLAB.get())
                .add(ModBlocks.MOSSY_CYAN_STONE_BRICK_WALL.get())
                .add(ModBlocks.CHISELED_CYAN_STONE_BRICKS.get())
                .add(ModBlocks.CYAN_STONE_PILLAR.get())
                .add(ModBlocks.POLISHED_CYAN_STONE.get())
                .add(ModBlocks.POLISHED_CYAN_STONE_STAIRS.get())
                .add(ModBlocks.POLISHED_CYAN_STONE_SLAB.get())
                .add(ModBlocks.POLISHED_CYAN_STONE_WALL.get())
                .add(ModBlocks.WHITE_SANDSTONE.get())
                .add(ModBlocks.WHITE_SANDSTONE_STAIRS.get())
                .add(ModBlocks.WHITE_SANDSTONE_SLAB.get())
                .add(ModBlocks.WHITE_SANDSTONE_WALL.get())
                .add(ModBlocks.CUT_WHITE_SANDSTONE.get())
                .add(ModBlocks.CUT_WHITE_SANDSTONE_STAIRS.get())
                .add(ModBlocks.CUT_WHITE_SANDSTONE_SLAB.get())
                .add(ModBlocks.CUT_WHITE_SANDSTONE_WALL.get())
                .add(ModBlocks.CHISELED_WHITE_SANDSTONE.get())
                .add(ModBlocks.SMOOTH_WHITE_SANDSTONE.get())
                .add(ModBlocks.SMOOTH_WHITE_SANDSTONE_STAIRS.get())
                .add(ModBlocks.SMOOTH_WHITE_SANDSTONE_SLAB.get())
                .add(ModBlocks.SMOOTH_WHITE_SANDSTONE_WALL.get())
                // 生态方块、暗影地牢钥匙与暗影高炉核心
                .add(ModBlocks.SMALL_STONE_SPIRIT_BLOCK.get())
                .add(ModBlocks.SHADOW_DUNGEON_WALL_KEY.get())
                .add(ModBlocks.SHADOW_DUNGEON_FLOOR_KEY.get())
                .add(ModBlocks.CHRISTMAS_LIGHTS.get())
                .add(ModBlocks.SHADOW_BLAST_FURNACE_CORE.get());

        tag(BlockTags.NEEDS_STONE_TOOL)
                .add(ModBlocks.CALCITE_COAL_ORE.get())
                .add(ModBlocks.CALCITE_IRON_ORE.get())
                .add(ModBlocks.CALCITE_COPPER_ORE.get())
                .add(ModBlocks.CALCITE_LAPIS_ORE.get())
                .add(ModBlocks.ICE_BUD.get())
                .add(ModBlocks.CHARGED_AMETHYST_BLOCK.get())
                .add(ModBlocks.SHADOW_NYLIUM.get())
                .add(ModBlocks.SHADOW_LIGHT.get());

        // 需要铁工具挖掘
        tag(BlockTags.NEEDS_IRON_TOOL)
                .add(ModBlocks.DYEDREAM_DUST_ORE.get())
                .add(ModBlocks.DYEDREAM_BUDDING_BLOCK.get())
                .add(ModBlocks.DYEDREAM_BUD_BLOCK.get())
                .add(ModBlocks.SMALL_DYEDREAM_BUD.get())
                .add(ModBlocks.MEDIUM_DYEDREAM_BUD.get())
                .add(ModBlocks.LARGE_DYEDREAM_BUD.get())
                .add(ModBlocks.TITANIUM_ORE.get())
                .add(ModBlocks.MOLTEN_GOLD_ORE.get())
                .add(ModBlocks.MOLTEN_GOLD_BLOCK.get())
                .add(ModBlocks.CALCITE_GOLD_ORE.get())
                .add(ModBlocks.CALCITE_REDSTONE_ORE.get())
                .add(ModBlocks.CALCITE_DIAMOND_ORE.get())
                .add(ModBlocks.CALCITE_EMERALD_ORE.get())
                .add(ModBlocks.DYEDREAM_BUD_BRICKS.get())
                .add(ModBlocks.DYEDREAM_BUD_STAIRS.get())
                .add(ModBlocks.DYEDREAM_BUD_SLAB.get())
                .add(ModBlocks.DYEDREAM_BUD_WALL.get())
                .add(ModBlocks.RUST_BLACK_METAL_BLOCK.get())
                .add(ModBlocks.RUST_BLACK_METAL_WALL.get())
                .add(ModBlocks.RUST_BLACK_METAL_BARS.get())
                .add(ModBlocks.WIND_RUNNER_CRYSTAL_BLOCK.get())
                .add(ModBlocks.CONGEAL_WIND_IRON_BLOCK.get())
                .add(ModBlocks.FLUFFY_WIND_ALLOY_BLOCK.get())
                .add(ModBlocks.EJECTION_PRESSURE_PLATE.get())
                .add(ModBlocks.EJECTION_PRESSURE_BLOCK.get())
                .add(ModBlocks.CONGEAL_WIND_IRON_BARS.get())
                .add(ModBlocks.SHADOW_BLAST_FURNACE_CORE.get());

        // 需要钻石工具挖掘
        tag(BlockTags.NEEDS_DIAMOND_TOOL)
                .add(ModBlocks.DYEDREAM_WORLD_LEAPSTONE.get())
                .add(ModBlocks.DYEDREAM_ALLOY_BLOCK.get())
                .add(ModBlocks.DEEPSLATE_TITANIUM_ORE.get())
                .add(ModBlocks.RAW_TITANIUM_BLOCK.get())
                .add(ModBlocks.TITANIUM_BLOCK.get())
                .add(ModBlocks.BLACK_METAL_BLOCK.get());

        // 可作为信标基座
        tag(BlockTags.BEACON_BASE_BLOCKS)
                .add(ModBlocks.DYEDREAM_ALLOY_BLOCK.get())
                .add(ModBlocks.TITANIUM_BLOCK.get())
                .add(ModBlocks.MOLTEN_GOLD_BLOCK.get())
                .add(ModBlocks.BLACK_METAL_BLOCK.get())
                .add(ModBlocks.CONGEAL_WIND_IRON_BLOCK.get())
                .add(ModBlocks.FLUFFY_WIND_ALLOY_BLOCK.get());

        tag(Tags.Blocks.STORAGE_BLOCKS)
                .addTag(ModBlockTags.STORAGE_BLOCKS_TITANIUM)
                .addTag(ModBlockTags.STORAGE_BLOCKS_RAW_TITANIUM)
                .addTag(ModBlockTags.STORAGE_BLOCKS_MOLTEN_GOLD)
                .addTag(ModBlockTags.STORAGE_BLOCKS_DYEDREAM_ALLOY)
                .addTag(ModBlockTags.STORAGE_BLOCKS_DYEDREAM_BUD)
                .addTag(ModBlockTags.STORAGE_BLOCKS_CHARGED_AMETHYST)
                .addTag(ModBlockTags.STORAGE_BLOCKS_SALT)
                .addTag(ModBlockTags.STORAGE_BLOCKS_BLACK_METAL)
                .addTag(ModBlockTags.STORAGE_BLOCKS_CONGEAL_WIND_IRON)
                .addTag(ModBlockTags.STORAGE_BLOCKS_FLUFFY_WIND_ALLOY)
                .addTag(ModBlockTags.STORAGE_BLOCKS_CONGEAL_WIND)
                .addTag(ModBlockTags.STORAGE_BLOCKS_WIND_RUNNER_CRYSTAL);

        tag(ModBlockTags.STORAGE_BLOCKS_TITANIUM)
                .add(ModBlocks.TITANIUM_BLOCK.get());

        tag(ModBlockTags.STORAGE_BLOCKS_RAW_TITANIUM)
                .add(ModBlocks.RAW_TITANIUM_BLOCK.get());

        tag(ModBlockTags.STORAGE_BLOCKS_MOLTEN_GOLD)
                .add(ModBlocks.MOLTEN_GOLD_BLOCK.get());

        tag(ModBlockTags.STORAGE_BLOCKS_DYEDREAM_ALLOY)
                .add(ModBlocks.DYEDREAM_ALLOY_BLOCK.get());

        tag(ModBlockTags.STORAGE_BLOCKS_DYEDREAM_BUD)
                .add(ModBlocks.DYEDREAM_BUD_BLOCK.get());

        tag(Tags.Blocks.ORES)
                .addTag(ModBlockTags.ORES_DYEDREAM_QUARTZ)
                .addTag(ModBlockTags.ORES_DYEDREAM_DUST)
                .addTag(ModBlockTags.ORES_TITANIUM)
                .addTag(ModBlockTags.ORES_MOLTEN_GOLD)
                .addTag(ModBlockTags.ORES_SOUL_DUST)
                .add(ModBlocks.CALCITE_COAL_ORE.get())
                .add(ModBlocks.CALCITE_IRON_ORE.get())
                .add(ModBlocks.CALCITE_COPPER_ORE.get())
                .add(ModBlocks.CALCITE_GOLD_ORE.get())
                .add(ModBlocks.CALCITE_REDSTONE_ORE.get())
                .add(ModBlocks.CALCITE_LAPIS_ORE.get())
                .add(ModBlocks.CALCITE_DIAMOND_ORE.get())
                .add(ModBlocks.CALCITE_EMERALD_ORE.get())
                .add(ModBlocks.AMBER_CANDY_ORE.get())
                .add(ModBlocks.WIND_RUNNER_CRYSTAL_ORE.get())
                .add(ModBlocks.CONGEAL_WIND_ORE.get());

        tag(ModBlockTags.ORES_IN_GROUND_CALCITE)
                .add(ModBlocks.TITANIUM_ORE.get())
                .add(ModBlocks.DYEDREAM_QUARTZ_ORE.get())
                .add(ModBlocks.DYEDREAM_DUST_ORE.get())
                .add(ModBlocks.CALCITE_COAL_ORE.get())
                .add(ModBlocks.CALCITE_IRON_ORE.get())
                .add(ModBlocks.CALCITE_COPPER_ORE.get())
                .add(ModBlocks.CALCITE_GOLD_ORE.get())
                .add(ModBlocks.CALCITE_REDSTONE_ORE.get())
                .add(ModBlocks.CALCITE_LAPIS_ORE.get())
                .add(ModBlocks.CALCITE_DIAMOND_ORE.get())
                .add(ModBlocks.CALCITE_EMERALD_ORE.get())
                .add(ModBlocks.AMBER_CANDY_ORE.get());

        tag(Tags.Blocks.ORES_IN_GROUND_DEEPSLATE).add(ModBlocks.DEEPSLATE_TITANIUM_ORE.get());
        tag(Tags.Blocks.ORES_IN_GROUND_NETHERRACK).add(ModBlocks.MOLTEN_GOLD_ORE.get());
        tag(ModBlockTags.ORES_IN_GROUND_SOUL_SOIL).add(ModBlocks.SOUL_ORE.get());

        tag(ModBlockTags.ORE_RATES_SINGULAR)
                .add(ModBlocks.DEEPSLATE_TITANIUM_ORE.get())
                .add(ModBlocks.TITANIUM_ORE.get())
                .add(ModBlocks.MOLTEN_GOLD_ORE.get())
                .add(ModBlocks.CALCITE_COAL_ORE.get())
                .add(ModBlocks.CALCITE_IRON_ORE.get())
                .add(ModBlocks.CALCITE_GOLD_ORE.get())
                .add(ModBlocks.CALCITE_DIAMOND_ORE.get())
                .add(ModBlocks.CALCITE_EMERALD_ORE.get())
                .add(ModBlocks.WIND_RUNNER_CRYSTAL_ORE.get());

        tag(ModBlockTags.ORE_RATES_DENSE)
                .add(ModBlocks.SOUL_ORE.get())
                .add(ModBlocks.DYEDREAM_QUARTZ_ORE.get())
                .add(ModBlocks.DYEDREAM_DUST_ORE.get())
                .add(ModBlocks.CALCITE_COPPER_ORE.get())
                .add(ModBlocks.CALCITE_REDSTONE_ORE.get())
                .add(ModBlocks.CALCITE_LAPIS_ORE.get())
                .add(ModBlocks.AMBER_CANDY_ORE.get())
                .add(ModBlocks.CONGEAL_WIND_ORE.get());

        tag(Tags.Blocks.ORES_COAL).add(ModBlocks.CALCITE_COAL_ORE.get());
        tag(Tags.Blocks.ORES_IRON).add(ModBlocks.CALCITE_IRON_ORE.get());
        tag(Tags.Blocks.ORES_COPPER).add(ModBlocks.CALCITE_COPPER_ORE.get());
        tag(Tags.Blocks.ORES_GOLD).add(ModBlocks.CALCITE_GOLD_ORE.get());
        tag(Tags.Blocks.ORES_REDSTONE).add(ModBlocks.CALCITE_REDSTONE_ORE.get());
        tag(Tags.Blocks.ORES_LAPIS).add(ModBlocks.CALCITE_LAPIS_ORE.get());
        tag(Tags.Blocks.ORES_DIAMOND).add(ModBlocks.CALCITE_DIAMOND_ORE.get());
        tag(Tags.Blocks.ORES_EMERALD).add(ModBlocks.CALCITE_EMERALD_ORE.get());

        tag(ModBlockTags.ORES_TITANIUM)
                .add(ModBlocks.TITANIUM_ORE.get())
                .add(ModBlocks.DEEPSLATE_TITANIUM_ORE.get());

        tag(ModBlockTags.ORES_MOLTEN_GOLD)
                .add(ModBlocks.MOLTEN_GOLD_ORE.get());

        tag(ModBlockTags.ORES_SOUL_DUST).add(ModBlocks.SOUL_ORE.get());

        tag(ModBlockTags.ORES_DYEDREAM_QUARTZ)
                .add(ModBlocks.DYEDREAM_QUARTZ_ORE.get());

        tag(ModBlockTags.ORES_DYEDREAM_DUST)
                .add(ModBlocks.DYEDREAM_DUST_ORE.get());

        tag(BlockTags.STAIRS)
                .add(ModBlocks.DYEDREAM_QUARTZ_BLOCK_STAIRS.get())
                .add(ModBlocks.POLISHED_CALCITE_STAIRS.get())
                .add(ModBlocks.CALCITE_TILES_STAIRS.get())
                .add(ModBlocks.DYEDREAM_SANDSTONE_STAIRS.get())
                .add(ModBlocks.CUT_DYEDREAM_SANDSTONE_STAIRS.get())
                .add(ModBlocks.SMOOTH_DYEDREAM_SANDSTONE_STAIRS.get())
                .add(ModBlocks.DYEDREAM_BUD_STAIRS.get())
                .add(ModBlocks.SHADOW_STONE_BRICK_STAIRS.get())
                .add(ModBlocks.NARROW_SHADOW_STONE_BRICK_STAIRS.get())
                .add(ModBlocks.SHADOW_STONE_TILES_STAIRS.get())
                .add(ModBlocks.SHADOW_DUNGEON_BRICK_STAIRS.get())
                .add(ModBlocks.SHADOW_STAIRS.get())
                .add(ModBlocks.WHITE_SANDSTONE_STAIRS.get())
                .add(ModBlocks.CUT_WHITE_SANDSTONE_STAIRS.get())
                .add(ModBlocks.SMOOTH_WHITE_SANDSTONE_STAIRS.get())
                .add(ModBlocks.CYAN_STONE_BRICK_STAIRS.get())
                .add(ModBlocks.MOSSY_CYAN_STONE_BRICK_STAIRS.get())
                .add(ModBlocks.POLISHED_CYAN_STONE_STAIRS.get())
                .add(ModBlocks.WIND_MOOR_STAIRS.get());

        tag(BlockTags.SLABS)
                .add(ModBlocks.DYEDREAM_QUARTZ_BLOCK_SLAB.get())
                .add(ModBlocks.POLISHED_CALCITE_SLAB.get())
                .add(ModBlocks.CALCITE_TILES_SLAB.get())
                .add(ModBlocks.DYEDREAM_SANDSTONE_SLAB.get())
                .add(ModBlocks.CUT_DYEDREAM_SANDSTONE_SLAB.get())
                .add(ModBlocks.SMOOTH_DYEDREAM_SANDSTONE_SLAB.get())
                .add(ModBlocks.DYEDREAM_BUD_SLAB.get())
                .add(ModBlocks.SHADOW_STONE_BRICK_SLAB.get())
                .add(ModBlocks.NARROW_SHADOW_STONE_BRICK_SLAB.get())
                .add(ModBlocks.SHADOW_STONE_TILES_SLAB.get())
                .add(ModBlocks.SHADOW_DUNGEON_BRICK_SLAB.get())
                .add(ModBlocks.SHADOW_SLAB.get())
                .add(ModBlocks.WHITE_SANDSTONE_SLAB.get())
                .add(ModBlocks.CUT_WHITE_SANDSTONE_SLAB.get())
                .add(ModBlocks.SMOOTH_WHITE_SANDSTONE_SLAB.get())
                .add(ModBlocks.CYAN_STONE_BRICK_SLAB.get())
                .add(ModBlocks.MOSSY_CYAN_STONE_BRICK_SLAB.get())
                .add(ModBlocks.POLISHED_CYAN_STONE_SLAB.get())
                .add(ModBlocks.WIND_MOOR_SLAB.get());

        tag(BlockTags.WALLS)
                .add(ModBlocks.DYEDREAM_QUARTZ_BLOCK_WALL.get())
                .add(ModBlocks.POLISHED_CALCITE_WALL.get())
                .add(ModBlocks.CALCITE_TILES_WALL.get())
                .add(ModBlocks.DYEDREAM_SANDSTONE_WALL.get())
                .add(ModBlocks.CUT_DYEDREAM_SANDSTONE_WALL.get())
                .add(ModBlocks.SMOOTH_DYEDREAM_SANDSTONE_WALL.get())
                .add(ModBlocks.DYEDREAM_BUD_WALL.get())
                .add(ModBlocks.SHADOW_STONE_BRICK_WALL.get())
                .add(ModBlocks.NARROW_SHADOW_STONE_BRICK_WALL.get())
                .add(ModBlocks.SHADOW_STONE_TILES_WALL.get())
                .add(ModBlocks.RUST_BLACK_METAL_WALL.get())
                .add(ModBlocks.WHITE_SANDSTONE_WALL.get())
                .add(ModBlocks.CUT_WHITE_SANDSTONE_WALL.get())
                .add(ModBlocks.SMOOTH_WHITE_SANDSTONE_WALL.get())
                .add(ModBlocks.CYAN_STONE_BRICK_WALL.get())
                .add(ModBlocks.MOSSY_CYAN_STONE_BRICK_WALL.get())
                .add(ModBlocks.POLISHED_CYAN_STONE_WALL.get());

        // ===== 玻璃标签 =====
        tag(Tags.Blocks.GLASS_BLOCKS).addTag(ModBlockTags.GLASS);
        tag(ModBlockTags.GLASS)
                .add(ModBlocks.DYEDREAM_GLASS.get())
                .add(ModBlocks.CARVE_DYEDREAM_GLASS.get())
                .add(ModBlocks.GOLD_CARVE_DYEDREAM_GLASS.get())
                .add(ModBlocks.CLARITY_GLASS.get())
                .add(ModBlocks.CARVE_CLARITY_GLASS.get())
                .add(ModBlocks.FRAME_CLARITY_GLASS.get());
        tag(Tags.Blocks.GLASS_PANES).addTag(ModBlockTags.GLASS_PANES);
        tag(ModBlockTags.GLASS_PANES)
                .add(ModBlocks.DYEDREAM_GLASS_PANE.get())
                .add(ModBlocks.CARVE_DYEDREAM_GLASS_PANE.get())
                .add(ModBlocks.GOLD_CARVE_DYEDREAM_GLASS_PANE.get())
                .add(ModBlocks.CLARITY_GLASS_PANE.get())
                .add(ModBlocks.CARVE_CLARITY_GLASS_PANE.get())
                .add(ModBlocks.FRAME_CLARITY_GLASS_PANE.get());

        // ===== 琥珀糖矿石与储块标签 =====
        tag(ModBlockTags.ORES_AMBER_CANDY).add(ModBlocks.AMBER_CANDY_ORE.get());
        tag(ModBlockTags.STORAGE_BLOCKS_CHARGED_AMETHYST).add(ModBlocks.CHARGED_AMETHYST_BLOCK.get());
        tag(ModBlockTags.STORAGE_BLOCKS_SALT).add(ModBlocks.SALT_BLOCK.get());

        // ===== 灯影之下 =====

        tag(ModBlockTags.STORAGE_BLOCKS_BLACK_METAL)
                .add(ModBlocks.BLACK_METAL_BLOCK.get());

        tag(BlockTags.STANDING_SIGNS).add(ModBlocks.DYEDREAM_SIGN.get());
        tag(BlockTags.WALL_SIGNS).add(ModBlocks.DYEDREAM_WALL_SIGN.get());
        tag(ModBlockTags.WOODEN_TORCHES).add(ModBlocks.LUMEN_TORCH.get(), ModBlocks.LUMEN_WALL_TORCH.get());
        tag(BlockTags.CEILING_HANGING_SIGNS).add(ModBlocks.DYEDREAM_HANGING_SIGN.get());
        tag(BlockTags.WALL_HANGING_SIGNS).add(ModBlocks.DYEDREAM_WALL_HANGING_SIGN.get());
        tag(Tags.Blocks.CHESTS_WOODEN).add(ModBlocks.DYEDREAM_CHEST.get());

        tag(Tags.Blocks.BOOKSHELVES)
                .add(ModBlocks.DYEDREAM_BOOKSHELF.get())
                .add(ModBlocks.SHADOW_BOOKSHELF.get())                .add(ModBlocks.WORN_SHADOW_BOOKSHELF.get())
                .add(ModBlocks.COBWEB_SHADOW_BOOKSHELF.get())
                .add(ModBlocks.KEY_SHADOW_BOOKSHELF.get());
        tag(BlockTags.ENCHANTMENT_POWER_PROVIDER)
                .add(ModBlocks.DYEDREAM_BOOKSHELF.get())
                .add(ModBlocks.SHADOW_BOOKSHELF.get());

        tag(BlockTags.VALID_SPAWN)
                .add(ModBlocks.SHADOW_NYLIUM.get())
                .add(ModBlocks.SHADOW_WART_BLOCK.get())
                .add(ModBlocks.SHADOW_STONE.get());

        // ===== 风之旅途 =====
        tag(BlockTags.STONE_PRESSURE_PLATES)
                .add(ModBlocks.CYAN_STONE_PRESSURE_PLATE.get())
                .add(ModBlocks.EJECTION_PRESSURE_PLATE.get());
        tag(BlockTags.STONE_BUTTONS).add(ModBlocks.CYAN_STONE_BUTTON.get());

        tag(ModBlockTags.ORES_CONGEAL_WIND).add(ModBlocks.CONGEAL_WIND_ORE.get());
        tag(ModBlockTags.ORES_WIND_RUNNER_CRYSTAL).add(ModBlocks.WIND_RUNNER_CRYSTAL_ORE.get());
        tag(ModBlockTags.ORES_IN_GROUND_CYAN_STONE).add(ModBlocks.WIND_RUNNER_CRYSTAL_ORE.get());
        tag(ModBlockTags.ORES_IN_GROUND_THICK_CLOUD).add(ModBlocks.CONGEAL_WIND_ORE.get());

        tag(ModBlockTags.STORAGE_BLOCKS_CONGEAL_WIND_IRON).add(ModBlocks.CONGEAL_WIND_IRON_BLOCK.get());
        tag(ModBlockTags.STORAGE_BLOCKS_FLUFFY_WIND_ALLOY).add(ModBlocks.FLUFFY_WIND_ALLOY_BLOCK.get());
        tag(ModBlockTags.STORAGE_BLOCKS_CONGEAL_WIND).add(ModBlocks.CONGEAL_WIND_BLOCK.get());
        tag(ModBlockTags.STORAGE_BLOCKS_WIND_RUNNER_CRYSTAL).add(ModBlocks.WIND_RUNNER_CRYSTAL_BLOCK.get());

        // ===== 染梦污染来源方块 → 染梦方块 =====
        tag(ModBlockTags.DYEDREAM_CONTAMINATION_TO_DIRT)
                .add(Blocks.DIRT)
                .add(Blocks.COARSE_DIRT)
                .add(Blocks.ROOTED_DIRT)
                .add(Blocks.NETHERRACK)
                .add(Blocks.END_STONE);

        tag(ModBlockTags.DYEDREAM_CONTAMINATION_TO_GRASS_BLOCK)
                .add(Blocks.GRASS_BLOCK)
                .add(Blocks.PODZOL)
                .add(Blocks.MYCELIUM)
                .add(Blocks.CRIMSON_NYLIUM)
                .add(Blocks.WARPED_NYLIUM);

        tag(ModBlockTags.DYEDREAM_CONTAMINATION_TO_SAND)
                .add(Blocks.SAND)
                .add(Blocks.RED_SAND)
                .add(Blocks.GRAVEL);

        tag(ModBlockTags.DYEDREAM_CONTAMINATION_TO_LOG)
                .addTag(BlockTags.LOGS);

        tag(ModBlockTags.DYEDREAM_CONTAMINATION_TO_LEAVES)
                .addTag(BlockTags.LEAVES);

        tag(ModBlockTags.DYEDREAM_CONTAMINATION_TO_PACKED_ICE)
                .add(Blocks.PACKED_ICE)
                .add(Blocks.BLUE_ICE);

        tag(ModBlockTags.DYEDREAM_CONTAMINATION_BLACKLIST)
                .add(ModBlocks.DYEDREAM_WORLDTREE_LEAVES.get())
                .add(ModBlocks.DYEDREAM_CRACK.get())
                .add(ModBlocks.DYEDREAM_WORLD_LEAPSTONE.get())
                .add(ModBlocks.DYEDREAM_WORLD_PORTAL.get());

        // 不可被流体破坏的无碰撞箱方块。
        tag(ModBlockTags.FLUID_CAN_NOT_BRUSH_NOCOLLISSION_BLOCK)
                .add(ModBlocks.DYEDREAM_CRACK.get())
                .add(ModBlocks.DYEDREAM_WORLD_PORTAL.get())
                .add(ModBlocks.THE_ENDLESS_BOOK_OF_DREAM_SEEKERS.get())
                .add(ModBlocks.BIG_BUBBLE.get())
                .add(ModBlocks.SHADOW_VORTEX.get());

        tag(BlockTags.DAMPENS_VIBRATIONS)
                .add(ModBlocks.CLOUD.get())
                .add(ModBlocks.THICK_CLOUD.get())
                .add(ModBlocks.DARK_CLOUD.get())
                .add(ModBlocks.CONGEAL_WIND_ORE.get())
                .add(ModBlocks.SHADOW.get())
                .add(ModBlocks.THICK_SHADOW.get());

        tag(BlockTags.OCCLUDES_VIBRATION_SIGNALS)
                .add(ModBlocks.CLOUD.get())
                .add(ModBlocks.THICK_CLOUD.get())
                .add(ModBlocks.DARK_CLOUD.get())
                .add(ModBlocks.CONGEAL_WIND_ORE.get())
                .add(ModBlocks.SHADOW.get())
                .add(ModBlocks.THICK_SHADOW.get());

        //去皮木
        tag(ModBlockTags.STRIPPED_LOGS)
                .add(ModBlocks.STRIPPED_SLUMBER_PALM_LOG.get())
                .add(ModBlocks.DYEDREAM_LOG.get())
                .add(ModBlocks.STRIPPED_SHADOW_STEM.get())
                .add(ModBlocks.STRIPPED_WIND_MOOR_LOG.get());

        tag(ModBlockTags.STRIPPED_WOODS)
                .add(ModBlocks.STRIPPED_SLUMBER_PALM_WOOD.get())
                .add(ModBlocks.DYEDREAM_WOOD.get())
                .add(ModBlocks.STRIPPED_SHADOW_HYPHAE.get())
                .add(ModBlocks.STRIPPED_WIND_MOOR_WOOD.get());

        //苍青岩
        tag(ModBlockTags.CYAN_STONE)
            .add(ModBlocks.CYAN_STONE.get())
            .add(ModBlocks.CYAN_MOSS_STONE.get());

        // 矿石/深层方块不在对属性敏感的地表替代链中，未加入 ANIMALS_SPAWNABLE_ON。
    }
}
