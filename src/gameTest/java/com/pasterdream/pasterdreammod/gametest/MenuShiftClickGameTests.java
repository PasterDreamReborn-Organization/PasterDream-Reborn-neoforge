package com.pasterdream.pasterdreammod.gametest;

import com.mojang.authlib.GameProfile;
import com.pasterdream.pasterdreammod.PasterDreamMod;
import com.pasterdream.pasterdreammod.init.ModBlocks;
import com.pasterdream.pasterdreammod.world.block.machine.claypan.ClaypanBlockEntity;
import com.pasterdream.pasterdreammod.world.block.machine.claypan.ClaypanMenu;
import com.pasterdream.pasterdreammod.world.block.machine.dreamaccumulator.DreamAccumulatorBlockEntity;
import com.pasterdream.pasterdreammod.world.block.machine.dreamaccumulator.DreamAccumulatorMenu;
import com.pasterdream.pasterdreammod.world.block.machine.dreamcauldron.DreamCauldronBlockEntity;
import com.pasterdream.pasterdreammod.world.block.machine.dreamcauldron.DreamCauldronMenu;
import com.pasterdream.pasterdreammod.world.block.machine.researchtable.ResearchTableBlockEntity;
import com.pasterdream.pasterdreammod.world.block.machine.researchtable.ResearchTableMenu;
import com.pasterdream.pasterdreammod.world.block.machine.shadowblastfurnace.ShadowBlastFurnaceBlockEntity;
import com.pasterdream.pasterdreammod.world.block.machine.shadowblastfurnace.ShadowBlastFurnaceMenu;
import com.pasterdream.pasterdreammod.world.block.machine.weaponworkshop.blastfurnace.WeaponWorkshopBlastFurnaceBlockEntity;
import com.pasterdream.pasterdreammod.world.block.machine.weaponworkshop.blastfurnace.WeaponWorkshopBlastFurnaceMenu;
import com.pasterdream.pasterdreammod.world.block.machine.weaponworkshop.coolerpot.WeaponWorkshopCoolerPotBlockEntity;
import com.pasterdream.pasterdreammod.world.block.machine.weaponworkshop.coolerpot.WeaponWorkshopCoolerPotMenu;
import net.minecraft.core.BlockPos;
import net.minecraft.gametest.framework.GameTest;
import net.minecraft.gametest.framework.GameTestHelper;
import net.minecraft.world.inventory.AbstractContainerMenu;
import net.minecraft.world.inventory.Slot;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.neoforged.neoforge.common.util.FakePlayer;
import net.neoforged.neoforge.gametest.GameTestHolder;
import net.neoforged.neoforge.gametest.PrefixGameTestTemplate;

import java.util.UUID;

/**
 * 带流体槽的菜单在 1.21.1 中不再为流体槽额外占用物品槽位索引，
 * 快捷移动的硬编码索引必须整体前移，否则 Shift+左键会因越界崩溃客户端。
 */
@GameTestHolder(PasterDreamMod.MOD_ID)
@PrefixGameTestTemplate(false)
public class MenuShiftClickGameTests
{
    @GameTest(template = "empty")
    public static void fluidSlotMenusShiftClickRanges(GameTestHelper helper)
    {
        FakePlayer player = new FakePlayer(helper.getLevel(), new GameProfile(UUID.randomUUID(), "shift-click-test"));

        BlockPos cauldronPos = new BlockPos(0, 1, 0);
        helper.setBlock(cauldronPos, ModBlocks.DREAM_CAULDRON.get());
        DreamCauldronBlockEntity cauldron = helper.getBlockEntity(cauldronPos);
        DreamCauldronMenu cauldronMenu = new DreamCauldronMenu(1, player.getInventory(), cauldron);
        helper.assertTrue(cauldronMenu.slots.size() == 40,
                "梦之釜菜单应有 40 个物品槽位，实际 " + cauldronMenu.slots.size());
        assertEverySlotShiftClickIsInBounds(cauldronMenu, player);
        clearSlots(cauldronMenu);
        cauldronMenu.getSlot(3).set(new ItemStack(Items.BLAZE_POWDER, 2));
        cauldronMenu.quickMoveStack(player, 3);
        helper.assertTrue(cauldronMenu.getSlot(3).getItem().isEmpty()
                        && countInSlots(cauldronMenu, Items.BLAZE_POWDER) == 2,
                "梦之釜输出槽 Shift 点击应移入玩家背包");

        BlockPos claypanPos = new BlockPos(1, 1, 0);
        helper.setBlock(claypanPos, ModBlocks.CLAYPAN.get());
        ClaypanBlockEntity claypan = helper.getBlockEntity(claypanPos);
        ClaypanMenu claypanMenu = new ClaypanMenu(1, player.getInventory(), claypan);
        helper.assertTrue(claypanMenu.slots.size() == 37,
                "陶锅菜单应有 37 个物品槽位，实际 " + claypanMenu.slots.size());
        assertEverySlotShiftClickIsInBounds(claypanMenu, player);

        BlockPos coolerPotPos = new BlockPos(2, 1, 0);
        helper.setBlock(coolerPotPos, ModBlocks.WEAPON_WORKSHOP_COOLER_POT.get());
        WeaponWorkshopCoolerPotBlockEntity coolerPot = helper.getBlockEntity(coolerPotPos);
        WeaponWorkshopCoolerPotMenu coolerPotMenu = new WeaponWorkshopCoolerPotMenu(1, player.getInventory(), coolerPot);
        helper.assertTrue(coolerPotMenu.slots.size() == 38,
                "冷却盆菜单应有 38 个物品槽位，实际 " + coolerPotMenu.slots.size());
        assertEverySlotShiftClickIsInBounds(coolerPotMenu, player);
        clearSlots(coolerPotMenu);
        coolerPotMenu.getSlot(9).set(new ItemStack(Items.APPLE, 2));
        coolerPotMenu.quickMoveStack(player, 9);
        helper.assertTrue(coolerPotMenu.getSlot(0).getItem().is(Items.APPLE)
                        && coolerPotMenu.getSlot(0).getItem().getCount() == 2,
                "冷却盆 Shift 点击背包物品应移入输入槽 0");

        BlockPos blastFurnacePos = new BlockPos(0, 1, 1);
        helper.setBlock(blastFurnacePos, ModBlocks.WEAPON_WORKSHOP_BLAST_FURNACE.get());
        WeaponWorkshopBlastFurnaceBlockEntity blastFurnace = helper.getBlockEntity(blastFurnacePos);
        WeaponWorkshopBlastFurnaceMenu blastFurnaceMenu =
                new WeaponWorkshopBlastFurnaceMenu(1, player.getInventory(), blastFurnace);
        helper.assertTrue(blastFurnaceMenu.slots.size() == 39,
                "工坊高炉菜单应有 39 个物品槽位，实际 " + blastFurnaceMenu.slots.size());
        assertEverySlotShiftClickIsInBounds(blastFurnaceMenu, player);
        clearSlots(blastFurnaceMenu);
        blastFurnaceMenu.getSlot(9).set(new ItemStack(Items.APPLE, 2));
        blastFurnaceMenu.quickMoveStack(player, 9);
        helper.assertTrue(blastFurnaceMenu.getSlot(0).getItem().is(Items.APPLE)
                        && blastFurnaceMenu.getSlot(0).getItem().getCount() == 2,
                "工坊高炉 Shift 点击背包物品应移入输入槽 0");

        BlockPos researchTablePos = new BlockPos(1, 1, 1);
        helper.setBlock(researchTablePos, ModBlocks.RESEARCH_TABLE.get());
        ResearchTableBlockEntity researchTable = helper.getBlockEntity(researchTablePos);
        ResearchTableMenu researchTableMenu = new ResearchTableMenu(1, player.getInventory(), researchTable);
        helper.assertTrue(researchTableMenu.slots.size() == 42,
                "研究台菜单应有 42 个物品槽位，实际 " + researchTableMenu.slots.size());
        assertEverySlotShiftClickIsInBounds(researchTableMenu, player);
        clearSlots(researchTableMenu);
        researchTableMenu.getSlot(9).set(new ItemStack(Items.APPLE, 2));
        researchTableMenu.quickMoveStack(player, 9);
        helper.assertTrue(researchTableMenu.getSlot(0).getItem().is(Items.APPLE)
                        && researchTableMenu.getSlot(0).getItem().getCount() == 2,
                "研究台 Shift 点击背包物品应移入 0 号输入槽");

        BlockPos accumulatorPos = new BlockPos(2, 1, 1);
        helper.setBlock(accumulatorPos, ModBlocks.DREAM_ACCUMULATOR.get());
        DreamAccumulatorBlockEntity accumulator = helper.getBlockEntity(accumulatorPos);
        DreamAccumulatorMenu accumulatorMenu = new DreamAccumulatorMenu(1, player.getInventory(), accumulator);
        helper.assertTrue(accumulatorMenu.slots.size() == 38,
                "梦境蓄能器菜单应有 38 个物品槽位，实际 " + accumulatorMenu.slots.size());
        assertEverySlotShiftClickIsInBounds(accumulatorMenu, player);

        BlockPos shadowFurnacePos = new BlockPos(0, 1, 2);
        helper.setBlock(shadowFurnacePos, ModBlocks.SHADOW_BLAST_FURNACE.get());
        ShadowBlastFurnaceBlockEntity shadowFurnace = helper.getBlockEntity(shadowFurnacePos);
        ShadowBlastFurnaceMenu shadowFurnaceMenu = new ShadowBlastFurnaceMenu(1, player.getInventory(), shadowFurnace);
        helper.assertTrue(shadowFurnaceMenu.slots.size() == 40,
                "暗影高炉菜单应有 40 个物品槽位，实际 " + shadowFurnaceMenu.slots.size());
        assertEverySlotShiftClickIsInBounds(shadowFurnaceMenu, player);

        helper.succeed();
    }

    /** 对每个槽位执行一次快捷移动；索引越界会抛出异常并让测试失败。 */
    private static void assertEverySlotShiftClickIsInBounds(AbstractContainerMenu menu, FakePlayer player)
    {
        int slotCount = menu.slots.size();
        for (int index = 0; index < slotCount; index++)
        {
            clearSlots(menu);
            menu.getSlot(index).set(new ItemStack(Items.STICK, 2));
            menu.quickMoveStack(player, index);
            clearSlots(menu);
        }
    }

    private static void clearSlots(AbstractContainerMenu menu)
    {
        for (Slot slot : menu.slots)
        {
            slot.set(ItemStack.EMPTY);
        }
    }

    private static int countInSlots(AbstractContainerMenu menu, net.minecraft.world.item.Item item)    {
        int count = 0;
        for (Slot slot : menu.slots)
        {
            if (slot.getItem().is(item))
            {
                count += slot.getItem().getCount();
            }
        }
        return count;
    }
}
