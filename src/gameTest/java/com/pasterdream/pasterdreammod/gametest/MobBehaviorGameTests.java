package com.pasterdream.pasterdreammod.gametest;

import com.pasterdream.pasterdreammod.PasterDreamMod;
import com.pasterdream.pasterdreammod.init.ModBlocks;
import com.pasterdream.pasterdreammod.init.ModEffects;
import com.pasterdream.pasterdreammod.init.ModEntities;
import com.pasterdream.pasterdreammod.init.ModItems;
import com.pasterdream.pasterdreammod.world.item.functionitem.prophecycard.ProphecyCardItem;
import net.minecraft.core.BlockPos;
import net.minecraft.gametest.framework.GameTest;
import net.minecraft.gametest.framework.GameTestHelper;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.ai.goal.EatBlockGoal;
import net.minecraft.world.level.GameType;
import net.minecraft.world.level.block.Block;
import net.neoforged.neoforge.gametest.GameTestHolder;
import net.neoforged.neoforge.gametest.PrefixGameTestTemplate;

@GameTestHolder(PasterDreamMod.MOD_ID)
@PrefixGameTestTemplate(false)
public class MobBehaviorGameTests {
    @GameTest(template = "empty", batch = "mobBehavior")
    public static void conflictMarkGlowsAndDiscardedTargetsAreCleared(GameTestHelper helper) {
        var target = helper.spawn(EntityType.PIG, 1, 2, 1);
        var skeleton = helper.spawn(EntityType.SKELETON, 2, 2, 1);
        target.addEffect(new MobEffectInstance(ModEffects.CONFLICT_MARK, 40));
        helper.assertTrue(target.isCurrentlyGlowing(), "纷争标记应让目标发光");
        skeleton.setTarget(target);
        target.removeEffect(ModEffects.CONFLICT_MARK);
        helper.assertTrue(!target.isCurrentlyGlowing(), "纷争标记移除后应停止发光");
        helper.assertTrue(skeleton.getTarget() == null, "主动移除纷争标记应立即清空仇恨");

        skeleton.setTarget(target);
        helper.assertTrue(skeleton.getTarget() == target, "骷髅应能获取仍存活的目标");
        target.discard();
        skeleton.tick();
        helper.assertTrue(skeleton.getTarget() == null, "目标移除后应清空引用");
        helper.succeed();
    }

    @GameTest(template = "empty", batch = "mobBehavior")
    public static void conflictMarkExpiryClearsOnlyMarkedTarget(GameTestHelper helper) {
        var marked = helper.spawn(EntityType.PIG, 1, 2, 1);
        var skeleton = helper.spawn(EntityType.SKELETON, 2, 2, 1);
        var other = helper.spawn(EntityType.SKELETON, 1, 2, 2);
        marked.addEffect(new MobEffectInstance(ModEffects.CONFLICT_MARK, 5));
        marked.tick();
        helper.assertTrue(skeleton.getTarget() == marked, "纷争标记应吸引骷髅");
        other.setTarget(skeleton);
        for (int i = 0; i < 4; i++) {
            marked.tick();
        }
        helper.assertFalse(marked.hasEffect(ModEffects.CONFLICT_MARK), "纷争标记应自然到期");
        helper.assertTrue(skeleton.getTarget() == null, "纷争标记到期应清空对存活目标的仇恨");
        helper.assertTrue(other.getTarget() == skeleton, "已经转移的仇恨应保留");
        helper.succeed();
    }

    @GameTest(template = "empty", batch = "mobBehavior")
    public static void conflictCardSkipsNameless(GameTestHelper helper) {
        var nameless = helper.spawn(ModEntities.NAMELESS.get(), 1, 2, 1);
        var target = helper.spawn(EntityType.VILLAGER, 1, 2, 2);
        var player = helper.makeMockPlayer(GameType.SURVIVAL);
        player.moveTo(nameless.getX(), nameless.getY(), nameless.getZ() - 1, 0, 0);
        var card = ModItems.PROPHECY_CARD.get().getDefaultInstance();
        ProphecyCardItem.setType(card, ProphecyCardItem.TYPE_CONFLICT);
        player.setItemInHand(InteractionHand.MAIN_HAND, card);
        card.use(helper.getLevel(), player, InteractionHand.MAIN_HAND);
        helper.assertFalse(nameless.hasEffect(ModEffects.CONFLICT_MARK), "纷争预言卡不能标记无名");
        helper.assertTrue(target.hasEffect(ModEffects.CONFLICT_MARK), "应选中无名身后的有效目标");
        helper.assertTrue(card.isEmpty(), "成功标记后应消耗预言卡");
        helper.succeed();
    }

    @GameTest(template = "empty", batch = "mobBehavior")
    public static void dyedreamPerfumeBlocksPhantomTargeting(GameTestHelper helper) {
        var phantom = helper.spawn(EntityType.PHANTOM, 1, 2, 1);
        var player = helper.makeMockPlayer(GameType.SURVIVAL);
        player.addEffect(new MobEffectInstance(ModEffects.DYEDREAM_PERFUME, 40));
        phantom.setTarget(player);
        helper.assertTrue(phantom.getTarget() == null, "幻翼应跳过带有染梦香水效果的玩家");
        player.removeEffect(ModEffects.DYEDREAM_PERFUME);
        phantom.setTarget(player);
        helper.assertTrue(phantom.getTarget() == player, "香水结束后幻翼应恢复正常索敌");
        helper.succeed();
    }

    @GameTest(template = "empty", batch = "mobBehavior")
    public static void sheepEatsStemGrassAndDyedreamGrassBlock(GameTestHelper helper) {
        var sheep = helper.spawn(EntityType.SHEEP, 1, 2, 1);
        var pos = sheep.blockPosition();
        helper.getLevel().setBlock(pos.below(), ModBlocks.DYEDREAM_GRASS_BLOCK.get().defaultBlockState(), Block.UPDATE_ALL);
        helper.getLevel().setBlock(pos, ModBlocks.STEM_GRASS.get().defaultBlockState(), Block.UPDATE_ALL);
        var goal = new EatBlockGoal(sheep);
        eat(goal);
        helper.assertTrue(helper.getLevel().getBlockState(pos).isAir()
                        && helper.getLevel().getBlockState(pos.below()).is(ModBlocks.DYEDREAM_GRASS_BLOCK.get()),
                "羊应先吃掉茎草");
        eat(goal);
        helper.assertBlockPresent(ModBlocks.DYEDREAM_DIRT.get(), new BlockPos(1, 1, 1));
        helper.succeed();
    }

    private static void eat(EatBlockGoal goal) {
        goal.start();
        while (goal.canContinueToUse()) {
            goal.tick();
        }
        goal.stop();
    }
}
