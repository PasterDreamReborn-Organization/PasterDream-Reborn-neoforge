package com.pasterdream.pasterdreammod.gametest;

import com.mojang.authlib.GameProfile;
import com.mojang.brigadier.exceptions.CommandSyntaxException;
import com.pasterdream.pasterdreammod.PasterDreamMod;
import com.pasterdream.pasterdreammod.init.ModEffects;
import com.pasterdream.pasterdreammod.world.effect.ProtectedEffects;
import net.minecraft.gametest.framework.GameTest;
import net.minecraft.gametest.framework.GameTestHelper;
import net.minecraft.network.syncher.EntityDataSerializers;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.effect.MobEffects;
import net.minecraft.world.level.GameType;
import net.neoforged.neoforge.common.EffectCures;
import net.neoforged.neoforge.common.util.FakePlayer;
import net.neoforged.neoforge.event.entity.living.MobEffectEvent;
import net.neoforged.neoforge.gametest.GameTestHolder;
import net.neoforged.neoforge.gametest.PrefixGameTestTemplate;

import java.util.UUID;

@GameTestHolder(PasterDreamMod.MOD_ID)
@PrefixGameTestTemplate(false)
public class ProtectedEffectsGameTests {
    @GameTest(template = "empty")
    public static void ceciliaGuardsSyncedHealthAndResetsOnExpiry(GameTestHelper helper) {
        var player = new FakePlayer(helper.getLevel(), new GameProfile(UUID.randomUUID(), "health-guard"));
        player.setHealth(7.5F);
        var data = player.getEntityData();
        var health = EntityDataSerializers.FLOAT.createAccessor(data.getNonDefaultValues().stream()
                .filter(value -> Float.valueOf(7.5F).equals(value.value())).findFirst().orElseThrow().id());
        player.onAddedToLevel();
        try {
            player.addEffect(new MobEffectInstance(ModEffects.CECILIA_BLESSING, 1));
            data.set(health, 12.0F);
            data.set(health, 0.0F, true);
            player.deathTime = 5;
            player.baseTick();
            helper.assertTrue(data.get(health) == 12.0F && player.deathTime == 0 && player.isAlive(),
                    "同步写入的治疗应提高加护下限，强制同步不得降血");
            data.set(health, 4.0F);
            player.addEffect(new MobEffectInstance(ModEffects.CECILIA_BLESSING, 2));
            player.setHealth(Float.NaN);
            helper.assertTrue(player.getHealth() == 4.0F, "新一段加护应使用到期后实际血量");
        } finally {
            player.onRemovedFromLevel();
        }
        helper.succeed();
    }

    @GameTest(template = "empty")
    public static void protectedEffectsSurviveCuresAndRepairBeforeTick(GameTestHelper helper) {
        var player = helper.makeMockPlayer(GameType.SURVIVAL);
        // baseTick 不推进 tickCount，避开染梦护甲每 600 tick 添加吸收效果的时点，单独验证快照恢复。
        player.tickCount = 1;
        var evasion = new MobEffectInstance(ModEffects.EVASION, 3, 1);
        var event = new MobEffectEvent.Applicable(player, evasion, null);
        event.setResult(MobEffectEvent.Applicable.Result.DO_NOT_APPLY);
        helper.assertTrue(event.getApplicationResult(), "回避应强制允许施加");
        player.addEffect(evasion);
        var armor = new MobEffectInstance(ModEffects.DYEDREAM_ARMOR, 3);
        armor.getCures().add(EffectCures.MILK);
        player.addEffect(armor);
        player.addEffect(new MobEffectInstance(MobEffects.MOVEMENT_SPEED, 20));
        player.removeEffectsCuredBy(EffectCures.MILK);
        helper.assertTrue(player.hasEffect(ModEffects.DYEDREAM_ARMOR) && !player.hasEffect(MobEffects.MOVEMENT_SPEED),
                "即使旧实例带有牛奶治愈标记，也只应清除普通效果");
        player.removeAllEffects();
        helper.assertTrue(player.hasEffect(ModEffects.DYEDREAM_ARMOR) && player.hasEffect(ModEffects.EVASION),
                "批量移除应保留套装与回避");
        player.getActiveEffectsMap().remove(ModEffects.EVASION);
        helper.assertTrue(ProtectedEffects.get(player, ModEffects.EVASION) == evasion, "效果丢失时仍应可读取");
        player.baseTick();
        helper.assertTrue(player.getEffect(ModEffects.EVASION).getDuration() == 2, "恢复后应按原计时扣减");
        helper.assertTrue(ProtectedEffects.consumeEvasion(player) == 2 && ProtectedEffects.consumeEvasion(player) == 1,
                "回避应逐层消耗");
        player.baseTick();
        player.baseTick();
        helper.assertTrue(!player.hasEffect(ModEffects.EVASION) && !player.hasEffect(ModEffects.DYEDREAM_ARMOR),
                "已消耗或到期的效果不能复原");
        helper.succeed();
    }

    @GameTest(template = "empty")
    public static void effectCleanPreservesTimedLayers(GameTestHelper helper) throws CommandSyntaxException {
        var player = new FakePlayer(helper.getLevel(), new GameProfile(UUID.randomUUID(), "effect-clean"));
        var dispatcher = helper.getLevel().getServer().getCommands().getDispatcher();
        var source = player.createCommandSourceStack().withPermission(2).withSuppressedOutput();
        player.addEffect(new MobEffectInstance(ModEffects.EVASION, -1));
        player.addEffect(new MobEffectInstance(ModEffects.EVASION, 2, 1));
        player.addEffect(new MobEffectInstance(ModEffects.DYEDREAM_UP, -1));
        player.addEffect(new MobEffectInstance(MobEffects.MOVEMENT_SPEED, -1));
        helper.assertTrue(dispatcher.execute("pasterdreamdebug effectclean pasterdream:evasion", source) == 1
                        && player.getEffect(ModEffects.EVASION).getDuration() == 2 && player.hasEffect(ModEffects.DYEDREAM_UP),
                "指定 ID 时只清除其隐藏的永久层");
        helper.assertTrue(dispatcher.execute("pasterdreamdebug effectclean all", source) == 1,
                "all 应只计入仍有永久层的保护效果");
        player.baseTick();
        player.baseTick();
        helper.assertTrue(!player.hasEffect(ModEffects.EVASION) && !player.hasEffect(ModEffects.DYEDREAM_UP)
                        && player.hasEffect(MobEffects.MOVEMENT_SPEED),
                "限时回避结束后永久层不得恢复，普通无限效果应保留");
        helper.succeed();
    }
}
