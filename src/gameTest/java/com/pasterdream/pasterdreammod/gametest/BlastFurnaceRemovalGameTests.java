package com.pasterdream.pasterdreammod.gametest;

import com.pasterdream.pasterdreammod.PasterDreamMod;
import com.pasterdream.pasterdreammod.helper.multiblockproperties._2x4x2Part;
import com.pasterdream.pasterdreammod.helper.multiblockproperties._3x3x3Part;
import com.pasterdream.pasterdreammod.helper.multiblockproperties.calculatemainposition._2x4x2_CalculatePartPosition;
import com.pasterdream.pasterdreammod.helper.multiblockproperties.calculatemainposition._3x3x3_CalculatePartPosition;
import com.pasterdream.pasterdreammod.init.ModBlocks;
import com.pasterdream.pasterdreammod.world.block.machine.shadowblastfurnace.ShadowBlastFurnaceBlock;
import com.pasterdream.pasterdreammod.world.block.machine.shadowblastfurnace.ShadowBlastFurnaceBlockEntity;
import com.pasterdream.pasterdreammod.world.block.machine.weaponworkshop.blastfurnace.WeaponWorkshopBlastFurnaceBlock;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.gametest.framework.GameTest;
import net.minecraft.gametest.framework.GameTestHelper;
import net.minecraft.world.entity.item.ItemEntity;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.phys.AABB;
import net.neoforged.neoforge.gametest.GameTestHolder;
import net.neoforged.neoforge.gametest.PrefixGameTestTemplate;

@GameTestHolder(PasterDreamMod.MOD_ID)
@PrefixGameTestTemplate(false)
public class BlastFurnaceRemovalGameTests
{
    @GameTest(template = "empty")
    public static void shadowFurnaceAddonBreakDropsOneFurnaceAndContents(GameTestHelper helper)
    {
        var level = helper.getLevel();
        var block = ModBlocks.SHADOW_BLAST_FURNACE.get();
        BlockPos main = helper.absolutePos(new BlockPos(1, 1, 1));
        Direction facing = Direction.EAST;
        var state = block.defaultBlockState().setValue(ShadowBlastFurnaceBlock.FACING, facing);
        level.setBlockAndUpdate(main, state);
        block.setPlacedBy(level, main, state, null, new ItemStack(block));
        var furnace = (ShadowBlastFurnaceBlockEntity) level.getBlockEntity(main);
        furnace.getItemHandler().setStackInSlot(0, new ItemStack(Items.STONE, 3));

        BlockPos addon = _3x3x3_CalculatePartPosition.getPartPos(main, facing, _3x3x3Part.ADDON_2_2_2);
        helper.assertTrue(level.getBlockState(addon).is(block), "暗影高炉应生成顶层副部件");
        level.destroyBlock(addon, true);
        helper.assertTrue(level.isEmptyBlock(main) && level.getBlockEntity(main) == null, "拆除副部件应清理主方块及其实体");
        for (var part : _3x3x3Part.values())
        {
            if (part != _3x3x3Part.MAIN)
            {
                helper.assertTrue(level.isEmptyBlock(_3x3x3_CalculatePartPosition.getPartPos(main, facing, part)),
                        "暗影高炉残留部件 " + part);
            }
        }
        var drops = level.getEntitiesOfClass(ItemEntity.class, new AABB(main).inflate(3));
        helper.assertTrue(drops.stream().filter(e -> e.getItem().is(block.asItem())).mapToInt(e -> e.getItem().getCount()).sum() == 1,
                "拆除副部件应只掉落一个暗影高炉");
        helper.assertTrue(drops.stream().filter(e -> e.getItem().is(Items.STONE)).mapToInt(e -> e.getItem().getCount()).sum() == 3,
                "主方块库存应完整掉落一次");
        helper.succeed();
    }

    @GameTest(template = "empty")
    public static void workshopFurnaceReplacementPreservesNewBlock(GameTestHelper helper)
    {
        var level = helper.getLevel();
        var block = ModBlocks.WEAPON_WORKSHOP_BLAST_FURNACE.get();
        BlockPos main = helper.absolutePos(new BlockPos(1, 1, 1));
        Direction facing = Direction.WEST;
        var state = block.defaultBlockState().setValue(WeaponWorkshopBlastFurnaceBlock.FACING, facing);
        level.setBlockAndUpdate(main, state);
        block.setPlacedBy(level, main, state, null, new ItemStack(block));
        BlockPos addon = _2x4x2_CalculatePartPosition.getPartPos(main, facing, _2x4x2Part.ADDON_1_3_1);
        helper.assertTrue(level.getBlockState(addon).is(block), "工坊高炉应生成顶层副部件");
        level.setBlockAndUpdate(addon, Blocks.STONE.defaultBlockState());
        helper.assertTrue(level.getBlockState(addon).is(Blocks.STONE), "替换副部件的新方块应保留");
        helper.assertTrue(level.isEmptyBlock(main) && level.getBlockEntity(main) == null, "替换副部件应清理主方块及其实体");
        for (var part : _2x4x2Part.values())
        {
            if (part != _2x4x2Part.MAIN && part != _2x4x2Part.ADDON_1_3_1)
            {
                helper.assertTrue(level.isEmptyBlock(_2x4x2_CalculatePartPosition.getPartPos(main, facing, part)),
                        "工坊高炉残留部件 " + part);
            }
        }

        level.setBlockAndUpdate(main, state);
        block.setPlacedBy(level, main, state, null, new ItemStack(block));
        level.setBlockAndUpdate(main, Blocks.STONE.defaultBlockState());
        helper.assertTrue(level.getBlockState(main).is(Blocks.STONE) && level.isEmptyBlock(addon),
                "清理副部件时不应反向拆除主位置的新方块");
        helper.succeed();
    }
}
