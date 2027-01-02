package com.pasterdream.pasterdreammod.gametest;

import com.mojang.authlib.GameProfile;
import com.pasterdream.pasterdreammod.Config;
import com.pasterdream.pasterdreammod.PasterDreamMod;
import com.pasterdream.pasterdreammod.capability.san.SanDisabledHealthCost;
import com.pasterdream.pasterdreammod.helper.PlayerHealthCost;
import com.pasterdream.pasterdreammod.init.ModEffects;
import com.pasterdream.pasterdreammod.init.ModItems;
import net.minecraft.gametest.framework.GameTest;
import net.minecraft.gametest.framework.GameTestHelper;
import net.minecraft.network.Connection;
import net.minecraft.network.protocol.PacketFlow;
import net.minecraft.server.level.ClientInformation;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.server.network.CommonListenerCookie;
import net.minecraft.server.network.ServerGamePacketListenerImpl;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.effect.MobEffects;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraft.world.level.GameType;
import net.neoforged.neoforge.common.EffectCures;
import net.neoforged.neoforge.common.util.FakePlayer;
import net.neoforged.neoforge.gametest.GameTestHolder;
import net.neoforged.neoforge.gametest.PrefixGameTestTemplate;
import top.theillusivec4.curios.api.CuriosApi;

import java.util.UUID;

@GameTestHolder(PasterDreamMod.MOD_ID)
@PrefixGameTestTemplate(false)
public class CeciliaBlessingGameTests {
    private static Player equippedPlayer(GameTestHelper helper) {
        Player player = helper.makeMockPlayer(GameType.SURVIVAL);
        CuriosApi.getCuriosInventory(player).orElseThrow()
                .setEquippedCurio("charm", 0, ModItems.BLESSING_OF_CECILIA.toStack());
        return player;
    }

    @GameTest(template = "empty")
    public static void ceciliaWaitsForResistanceAndAbsorption(GameTestHelper helper) {
        Player player = equippedPlayer(helper);
        player.addEffect(new MobEffectInstance(MobEffects.DAMAGE_RESISTANCE, 200));
        player.hurt(player.damageSources().generic(), 25.0F);
        helper.assertTrue(player.getHealth() == 4.0F && !player.hasEffect(ModEffects.CECILIA_BLESSING),
                "25 点伤害经常驻减伤和抗性 I 后应只扣 16 点");

        Player shielded = equippedPlayer(helper);
        shielded.addEffect(new MobEffectInstance(MobEffects.ABSORPTION, 200));
        shielded.hurt(shielded.damageSources().generic(), 25.0F);
        helper.assertTrue(shielded.getHealth() == 4.0F && shielded.getAbsorptionAmount() == 0.0F
                        && CuriosApi.getCuriosInventory(shielded).orElseThrow()
                        .findFirstCurio(ModItems.BLESSING_OF_CECILIA.get()).isPresent(),
                "吸收 4 点后应保留加护饰品");
        helper.succeed();
    }

    @GameTest(template = "empty")
    public static void ceciliaTriggersAtExactLethalDamageAfterTotem(GameTestHelper helper) {
        Player player = equippedPlayer(helper);
        player.setItemInHand(InteractionHand.OFF_HAND, Items.TOTEM_OF_UNDYING.getDefaultInstance());
        player.hurt(player.damageSources().generic(), 25.0F);
        helper.assertTrue(player.getOffhandItem().isEmpty() && player.getHealth() == 1.0F
                        && !player.hasEffect(ModEffects.CECILIA_BLESSING),
                "可生效的副手图腾应优先消耗");
        player.removeAllEffects();
        player.invulnerableTime = 0;
        player.setHealth(20.0F);
        player.addEffect(new MobEffectInstance(MobEffects.ABSORPTION, 200));
        player.hurt(player.damageSources().generic(), 30.0F);
        var blessing = player.getEffect(ModEffects.CECILIA_BLESSING);
        helper.assertTrue(player.getHealth() == 1.0F && blessing != null && blessing.getDuration() == 100
                        && CuriosApi.getCuriosInventory(player).orElseThrow()
                        .findFirstCurio(ModItems.FADED_BLESSING_OF_CECILIA.get()).isPresent(),
                "吸收结算后恰好致死时应留下 1 点生命，替换饰品并提供 100 tick 加护");
        helper.succeed();
    }

    private static ServerPlayer statuePlayer(GameTestHelper helper) {
        var level = helper.getLevel();
        var profile = new GameProfile(UUID.randomUUID(), "angel-statue");
        var player = new ServerPlayer(level.getServer(), level, profile, ClientInformation.createDefault());
        new ServerGamePacketListenerImpl(level.getServer(), new Connection(PacketFlow.SERVERBOUND),
                player, CommonListenerCookie.createInitial(profile, false));
        // FakePlayer 始终免伤，普通服务端玩家需先走完出生保护。
        for (int i = 0; i < 60; i++) player.tick();
        CuriosApi.getCuriosInventory(player).orElseThrow()
                .setEquippedCurio("curio", 0, ModItems.FRACTURED_ANGEL_STATUE.toStack());
        player.onAddedToLevel();
        return player;
    }

    @GameTest(template = "empty")
    public static void statueProtectsOnlyAfterDamage(GameTestHelper helper) {
        var player = statuePlayer(helper);
        var chance = Config.FRACTURED_ANGEL_STATUE_INVULNERABLE_CHANCE;
        double previous = chance.get();
        try {
            chance.set(1.0);
            player.hurt(player.damageSources().fall(), 4.0F);
            helper.assertTrue(player.getHealth() == 20.0F && !player.hasEffect(ModEffects.CECILIA_BLESSING),
                    "佩戴雕像免疫摔落，且不触发加护");
            player.hurt(player.damageSources().flyIntoWall(), 2.0F);
            helper.assertTrue(player.getHealth() == 18.0F && !player.hasEffect(ModEffects.CECILIA_BLESSING),
                    "撞墙照常扣血，且不触发加护");
            player.invulnerableTime = 0;
            player.hurt(player.damageSources().generic(), 4.0F);
            var blessing = player.getEffect(ModEffects.CECILIA_BLESSING);
            helper.assertTrue(player.getHealth() == 14.0F && blessing != null
                            && blessing.getDuration() == Config.FRACTURED_ANGEL_STATUE_INVULNERABLE_TICKS.get(),
                    "触发雕像的伤害应先扣血，再按配置时长获得加护");
            CuriosApi.getCuriosInventory(player).orElseThrow().setEquippedCurio("curio", 0, ItemStack.EMPTY);
            player.invulnerableTime = 0;
            player.hurt(player.damageSources().generic(), 5.0F);
            helper.assertTrue(player.getHealth() == 14.0F, "摘下雕像不应提前结束加护");
        } finally {
            chance.set(previous);
            player.onRemovedFromLevel();
        }
        helper.succeed();
    }

    @GameTest(template = "empty")
    public static void statueDefersBlessingDuringPoisonTick(GameTestHelper helper) {
        var player = statuePlayer(helper);
        var chance = Config.FRACTURED_ANGEL_STATUE_INVULNERABLE_CHANCE;
        double previous = chance.get();
        try {
            chance.set(1.0);
            player.addEffect(new MobEffectInstance(MobEffects.POISON, 25));
            player.addEffect(new MobEffectInstance(MobEffects.MOVEMENT_SPEED, 10));
            player.baseTick();
            var blessing = player.getEffect(ModEffects.CECILIA_BLESSING);
            helper.assertTrue(player.getHealth() == 19.0F && blessing != null
                            && blessing.getDuration() == Config.FRACTURED_ANGEL_STATUE_INVULNERABLE_TICKS.get()
                            && player.getEffect(MobEffects.MOVEMENT_SPEED).getDuration() == 9,
                    "中毒应照常扣血，其他效果正常计时，遍历结束后写入完整时长的加护");
        } finally {
            chance.set(previous);
            player.onRemovedFromLevel();
        }
        helper.succeed();
    }

    @GameTest(template = "empty")
    public static void ceciliaProtectsUntilNaturalExpiry(GameTestHelper helper) {
        Player player = helper.makeMockPlayer(GameType.SURVIVAL);
        player.addEffect(new MobEffectInstance(ModEffects.CECILIA_BLESSING, 2));
        player.removeEffectsCuredBy(EffectCures.MILK);
        player.removeAllEffects();
        helper.assertTrue(!player.removeEffect(ModEffects.CECILIA_BLESSING)
                        && player.removeEffectNoUpdate(ModEffects.CECILIA_BLESSING) == null
                        && player.hasEffect(ModEffects.CECILIA_BLESSING),
                "无装备来源的加护也应阻止牛奶和主动移除");
        player.kill();
        player.knockback(1.0, 1.0, 0.0);
        helper.assertTrue(player.isInvulnerableTo(player.damageSources().fellOutOfWorld())
                        && player.getHealth() == 20.0F && player.getDeltaMovement().lengthSqr() == 0.0,
                "加护期间应免疫虚空、击杀指令和击退");
        player.baseTick();
        player.baseTick();
        player.hurt(player.damageSources().generic(), 3.0F);
        helper.assertTrue(!player.hasEffect(ModEffects.CECILIA_BLESSING) && player.getHealth() == 17.0F,
                "加护应自然到期，随后恢复扣血");
        helper.succeed();
    }

    @GameTest(template = "empty")
    public static void ceciliaAllowsLoadingAndHealingButWaivesHealthCosts(GameTestHelper helper) {
        var player = new FakePlayer(helper.getLevel(), new GameProfile(UUID.randomUUID(), "cecilia-cost"));
        player.addEffect(new MobEffectInstance(ModEffects.CECILIA_BLESSING, 1));
        player.setHealth(6.0F);
        PlayerHealthCost.pay(player, 5.0F, 1.0F);
        SanDisabledHealthCost.drain(player, 7.0F);
        helper.assertTrue(player.getHealth() == 6.0F, "入世前允许恢复存档生命值，加护期间免除技能与修补代价");
        player.onAddedToLevel();
        try {
            player.setHealth(0.0F);
            player.heal(2.0F);
            helper.assertTrue(player.getHealth() == 8.0F, "入世后应阻止直接扣血并允许治疗");
            player.baseTick();
            SanDisabledHealthCost.drain(player, 2.0F);
            helper.assertTrue(player.getHealth() == 6.0F, "加护到期后应正常扣血且不补扣");
        } finally {
            player.onRemovedFromLevel();
        }
        helper.succeed();
    }
}
