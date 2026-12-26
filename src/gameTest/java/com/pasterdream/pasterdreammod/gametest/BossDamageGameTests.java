package com.pasterdream.pasterdreammod.gametest;

import com.pasterdream.pasterdreammod.Config;
import com.pasterdream.pasterdreammod.PasterDreamMod;
import com.pasterdream.pasterdreammod.helper.BossLimitProfile;
import com.pasterdream.pasterdreammod.init.ModEntities;
import com.pasterdream.pasterdreammod.world.entity.aaroncos.AbstractAaroncosEntity;
import net.minecraft.gametest.framework.GameTest;
import net.minecraft.gametest.framework.GameTestHelper;
import net.minecraft.world.entity.ai.attributes.Attributes;
import net.neoforged.neoforge.gametest.GameTestHolder;
import net.neoforged.neoforge.gametest.PrefixGameTestTemplate;

@GameTestHolder(PasterDreamMod.MOD_ID)
@PrefixGameTestTemplate(false)
public class BossDamageGameTests {
    @GameTest(template = "empty")
    public static void handsShareDataKeysButNotDamageBudget(GameTestHelper helper) {
        var level = helper.getLevel();
        var left = ModEntities.AARONCOS_LEFT_HAND.get().create(level);
        var right = ModEntities.AARONCOS_RIGHT_HAND.get().create(level);
        left.getEntityData().set(AbstractAaroncosEntity.ANIMATION, "skill_sword");
        right.getEntityData().set(AbstractAaroncosEntity.ANIMATION, "skill_tunetotem");
        helper.assertTrue("skill_sword".equals(left.animationprocedure)
                && "skill_tunetotem".equals(right.animationprocedure), "双手动画同步回调应使用父类的键");
        helper.assertTrue("aaroncos_left_hand".equals(left.getTexture())
                && "aaroncos_right_hand".equals(right.getTexture()), "双手应各自初始化纹理");

        var source = level.damageSources().generic();
        helper.assertTrue(!left.hurt(source, 100), "入场无敌应拒绝伤害");
        left.switchState = right.switchState = 1;
        float health = left.getHealth();
        left.hurt(source, 20);
        left.hurt(source, 40);
        helper.assertTrue(left.getHealth() == health - 40, "无敌帧内应先取差额再应用软上限");

        // 默认爆发额度还剩 15。吸收的 10 点不能挤占额度。
        left.invulnerableTime = 0;
        left.getAttribute(Attributes.MAX_ABSORPTION).setBaseValue(10);
        left.setAbsorptionAmount(10);
        left.hurt(source, 50);
        helper.assertTrue(left.getAbsorptionAmount() == 0 && left.getHealth() == health - 55,
                "仅实际扣血消耗爆发额度");
        left.invulnerableTime = 0;
        helper.assertTrue(!left.hurt(source, 1), "耗尽额度后不应再受伤");

        // 兼容保留了旧版硬上限的测试运行目录。
        float expected = Config.getBossLimitValues(BossLimitProfile.AARONCOS).beforeArmor(50, 1, 1);
        float before = right.getHealth();
        right.hurt(source, 50);
        helper.assertTrue(right.getHealth() == before - expected, "右手应使用独立额度和单次软上限");
        helper.succeed();
    }

    @GameTest(template = "empty")
    public static void windKnightUsesResolvedProfile(GameTestHelper helper) {
        var knight = ModEntities.WIND_KNIGHT.get().create(helper.getLevel());
        var limits = Config.getBossLimitValues(BossLimitProfile.WIND_KNIGHT);
        helper.assertTrue(!limits.shadowDifficultyAffectsDamageCap(), "破风骑士不受暗影难度倍率影响");
        float before = knight.getHealth();
        knight.hurt(knight.damageSources().generic(), 100);
        helper.assertTrue(knight.getHealth() == before - limits.beforeArmor(100, 1, 1), "破风骑士应使用配置档位");
        helper.succeed();
    }
}
