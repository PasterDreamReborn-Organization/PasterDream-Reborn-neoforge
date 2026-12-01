package com.pasterdream.pasterdreammod.gametest;

import com.mojang.authlib.GameProfile;
import com.pasterdream.pasterdreammod.PasterDreamMod;
import com.pasterdream.pasterdreammod.init.ModBlocks;
import com.pasterdream.pasterdreammod.init.ModItems;
import net.minecraft.core.BlockPos;
import net.minecraft.gametest.framework.GameTest;
import net.minecraft.gametest.framework.GameTestHelper;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.entity.item.ItemEntity;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraft.world.phys.AABB;
import net.neoforged.neoforge.common.util.FakePlayer;
import net.neoforged.neoforge.gametest.GameTestHolder;
import net.neoforged.neoforge.gametest.PrefixGameTestTemplate;

import java.util.List;
import java.util.UUID;

@GameTestHolder(PasterDreamMod.MOD_ID)
@PrefixGameTestTemplate(false)
public class FadedBlessingGameTests {
    /**
     * 满背包时 1.21 的 Player#addItem 只返回失败且不掉落，产物会凭空消失；
     * 应与 1.20.1 的 ItemHandlerHelper.giveItemToPlayer 一致，改为掉落在世界中。
     */
    @GameTest(template = "empty")
    public static void fullInventoryDropsProductInsteadOfVoiding(GameTestHelper helper) {
        BlockPos spring = new BlockPos(2, 1, 2);
        helper.setBlock(spring, ModBlocks.MELTDREAM_LIQUID.get());
        FakePlayer player = aimingPlayer(helper, spring);
        player.getAbilities().instabuild = false;
        for (int i = 0; i < player.getInventory().items.size(); i++) {
            player.getInventory().items.set(i, new ItemStack(Items.STONE, 64));
        }
        ItemStack faded = ModItems.FADED_BLESSING_OF_CECILIA.toStack();
        player.setItemInHand(InteractionHand.MAIN_HAND, faded);

        var result = faded.getItem().use(helper.getLevel(), player, InteractionHand.MAIN_HAND);

        // 服务端侧 sidedSuccess 返回 CONSUME
        helper.assertTrue(result.getResult() == InteractionResult.CONSUME, "服务端使用应返回已处理");
        helper.assertTrue(helper.getBlockState(spring).isAir(), "满背包时融梦涌泉也应被消耗");
        helper.assertTrue(player.getMainHandItem().isEmpty(), "失色塞西莉亚的加护应被消耗");
        helper.assertTrue(countBlessings(player) == 0, "满背包时产物不应进入背包");

        // 掉落实体当 tick 尚未进入可见实体列表，等 2 tick 再断言
        helper.runAfterDelay(2, () -> {
            List<ItemEntity> drops = blessingsNear(helper, spring);
            helper.assertTrue(drops.size() == 1,
                    "满背包时产物应掉落在世界中而不是消失: " + drops.size());
            helper.succeed();
        });
    }

    @GameTest(template = "empty")
    public static void productDeliveryAndCreativeBehavior(GameTestHelper helper) {
        BlockPos spring = new BlockPos(2, 1, 2);
        helper.setBlock(spring, ModBlocks.MELTDREAM_LIQUID.get());
        FakePlayer player = aimingPlayer(helper, spring);
        player.getAbilities().instabuild = false;
        ItemStack faded = ModItems.FADED_BLESSING_OF_CECILIA.toStack();
        player.setItemInHand(InteractionHand.MAIN_HAND, faded);

        faded.getItem().use(helper.getLevel(), player, InteractionHand.MAIN_HAND);

        helper.assertTrue(player.getMainHandItem().isEmpty(), "生存模式应消耗失色塞西莉亚的加护");
        helper.assertTrue(countBlessings(player) == 1, "背包有空间时产物应进入背包");
        helper.assertTrue(helper.getBlockState(spring).isAir(), "融梦涌泉应被消耗");

        BlockPos creativeSpring = new BlockPos(0, 1, 0);
        helper.setBlock(creativeSpring, ModBlocks.MELTDREAM_LIQUID.get());
        FakePlayer creative = aimingPlayer(helper, creativeSpring);
        creative.getAbilities().instabuild = true;
        creative.setItemInHand(InteractionHand.MAIN_HAND, ModItems.FADED_BLESSING_OF_CECILIA.toStack());
        creative.getMainHandItem().getItem().use(helper.getLevel(), creative, InteractionHand.MAIN_HAND);

        helper.assertTrue(creative.getMainHandItem().is(ModItems.FADED_BLESSING_OF_CECILIA.get()),
                "创造模式不应消耗失色塞西莉亚的加护");
        helper.assertTrue(countBlessings(creative) == 1, "创造模式仍应获得产物");
        helper.assertTrue(helper.getBlockState(creativeSpring).isAir(), "创造模式也应消耗融梦涌泉");

        // 掉落实体当 tick 尚未进入可见实体列表，等 2 tick 再断言
        helper.runAfterDelay(2, () -> {
            helper.assertTrue(blessingsNear(helper, spring).isEmpty(), "背包有空间时不应掉落产物");
            helper.succeed();
        });
    }

    private static FakePlayer aimingPlayer(GameTestHelper helper, BlockPos spring) {
        FakePlayer player = new FakePlayer(helper.getLevel(),
                new GameProfile(UUID.randomUUID(), "faded-blessing-test"));
        BlockPos feet = helper.absolutePos(spring.above());
        // 站在涌泉正上方并垂直向下看，保证 POV 射线命中流体方块
        player.moveTo(feet.getX() + 0.5, feet.getY(), feet.getZ() + 0.5, 0.0F, 90.0F);
        return player;
    }

    private static List<ItemEntity> blessingsNear(GameTestHelper helper, BlockPos pos) {
        return helper.getLevel().getEntitiesOfClass(ItemEntity.class,
                new AABB(helper.absolutePos(pos)).inflate(8.0),
                entity -> entity.getItem().is(ModItems.BLESSING_OF_CECILIA.get()));
    }

    private static int countBlessings(FakePlayer player) {
        return player.getInventory().items.stream()
                .mapToInt(stack -> stack.is(ModItems.BLESSING_OF_CECILIA.get()) ? stack.getCount() : 0)
                .sum();
    }
}
