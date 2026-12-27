package com.pasterdream.pasterdreammod.gametest;

import com.mojang.authlib.GameProfile;
import com.pasterdream.pasterdreammod.PasterDreamMod;
import com.pasterdream.pasterdreammod.capability.san.SanDisabledHealthCost;
import com.pasterdream.pasterdreammod.helper.PlayerHealthCost;
import com.pasterdream.pasterdreammod.init.ModEffects;
import com.pasterdream.pasterdreammod.init.ModItems;
import net.minecraft.gametest.framework.GameTest;
import net.minecraft.gametest.framework.GameTestHelper;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.effect.MobEffects;
import net.minecraft.world.entity.player.Player;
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
