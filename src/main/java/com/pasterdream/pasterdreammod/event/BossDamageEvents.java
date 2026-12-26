package com.pasterdream.pasterdreammod.event;

import com.pasterdream.pasterdreammod.Config;
import com.pasterdream.pasterdreammod.PasterDreamMod;
import com.pasterdream.pasterdreammod.helper.BossDamageLimiter;
import com.pasterdream.pasterdreammod.helper.BossLimitValues;
import com.pasterdream.pasterdreammod.helper.ShadowDifficultyHelper;
import com.pasterdream.pasterdreammod.world.entity.IBossDamageLimited;
import net.minecraft.tags.DamageTypeTags;
import net.minecraft.world.damagesource.DamageSource;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.LivingEntity;
import net.neoforged.neoforge.event.entity.living.LivingDamageEvent;
import net.neoforged.neoforge.common.damagesource.DamageContainer;
import net.neoforged.bus.api.EventPriority;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;

@EventBusSubscriber(modid = PasterDreamMod.MOD_ID)
public final class BossDamageEvents {
    private BossDamageEvents() {}

    @FunctionalInterface
    public interface HurtHandler {
        boolean hurt(DamageSource source, float amount);
    }

    /** 保留原版 hurt 的返回语义，受击技能另按实际扣血判定。 */
    public static <T extends LivingEntity & IBossDamageLimited> boolean hurt(
            T boss, DamageSource source, float amount, HurtHandler vanillaHurt) {
        if (boss.level().isClientSide() || source.is(DamageTypeTags.BYPASSES_INVULNERABILITY)) {
            return vanillaHurt.hurt(source, amount);
        }
        if (!(amount > 0)) return false;

        BossDamageLimiter limiter = boss.getBossDamageLimiter();
        BossLimitValues values = Config.getBossLimitValues(limiter.profile());
        Entity attacker = source.getEntity();
        float range = values.rangeCapEnabled() && attacker != null
                ? values.rangeFactor(boss.distanceToSqr(attacker)) : 1;
        float scale = 1;
        if (values.damageCapEnabled() && values.shadowDifficultyAffectsDamageCap()) {
            scale = ShadowDifficultyHelper.getBossDamageCapMultiplier(boss);
        }
        if (!limiter.begin(values, boss.level().getGameTime(), scale, range)) return false;

        boolean result;
        boolean damaged;
        try {
            result = vanillaHurt.hurt(source, amount);
        } finally {
            damaged = limiter.finish(boss.getHealth());
        }
        if (damaged && boss.isAlive()) boss.onBossDamageTaken();
        return result;
    }

    // NeoForge 的入伤事件早于无敌帧判定。在 actuallyHurt 入口处理差额，护甲结算以容器为准。
    public static void beforeArmor(IBossDamageLimited boss, DamageContainer damage) {
        if (!damage.getSource().is(DamageTypeTags.BYPASSES_INVULNERABILITY)) {
            damage.setNewDamage(boss.getBossDamageLimiter().beforeArmor(damage.getNewDamage()));
        }
    }

    @SubscribeEvent(priority = EventPriority.LOWEST)
    public static void onLivingDamage(LivingDamageEvent.Pre event) {
        if (event.getEntity() instanceof IBossDamageLimited boss && !event.getEntity().level().isClientSide()
                && !event.getSource().is(DamageTypeTags.BYPASSES_INVULNERABILITY)) {
            // 1.21.1 在 Pre 之后才扣吸收值。只对穿透吸收的部分预留额度，吸收仍交给原版。
            float incoming = Math.max(0, event.getNewDamage());
            float absorbed = Math.min(event.getEntity().getAbsorptionAmount(), incoming);
            float limited = boss.getBossDamageLimiter().limitFinal(incoming - absorbed, event.getEntity().getHealth());
            event.setNewDamage(absorbed + limited);
        }
    }
}
