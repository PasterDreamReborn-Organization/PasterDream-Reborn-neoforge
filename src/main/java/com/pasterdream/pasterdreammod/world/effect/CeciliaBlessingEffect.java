package com.pasterdream.pasterdreammod.world.effect;

import com.pasterdream.pasterdreammod.PasterDreamMod;
import com.pasterdream.pasterdreammod.init.ModEffects;
import net.minecraft.world.effect.MobEffectCategory;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.player.Player;
import net.neoforged.neoforge.event.entity.living.LivingDamageEvent;
import net.neoforged.neoforge.event.entity.living.LivingDeathEvent;
import net.neoforged.neoforge.event.entity.living.LivingIncomingDamageEvent;
import net.neoforged.neoforge.event.entity.living.LivingKnockBackEvent;
import net.neoforged.bus.api.EventPriority;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;

/** 所有来源共用同一段保护期。饰品的致死判定仍由 CurioPassiveHandler 在最终伤害阶段处理。 */
@EventBusSubscriber(modid = PasterDreamMod.MOD_ID)
public class CeciliaBlessingEffect extends ProtectedRemovalEffect {
    public CeciliaBlessingEffect() {
        super(MobEffectCategory.BENEFICIAL, 0xFFD700);
    }

    /** 各来源只决定触发时机和时长，续期与生命保护统一由加护效果处理。 */
    public static void grant(Player player, int ticks) {
        player.addEffect(new MobEffectInstance(ModEffects.CECILIA_BLESSING, ticks, 0, false, false));
    }

    public static boolean isActive(LivingEntity entity) {
        return ProtectedEffects.get(entity, ModEffects.CECILIA_BLESSING) != null;
    }

    public static boolean protectsPlayer(LivingEntity entity) {
        return entity instanceof Player && entity.isAddedToLevel() && !entity.isRemoved() && isActive(entity);
    }

    public static boolean preventDeath(LivingEntity entity) {
        if (entity instanceof Player) {
            if (!protectsPlayer(entity)) return false;
            ((CeciliaHealthGuard) entity).pasterdream$restoreLife();
            return true;
        }
        if (!isActive(entity)) return false;
        if (!entity.level().isClientSide() && !(entity.getHealth() > 0)) {
            entity.setHealth(1.0F);
        }
        return true;
    }

    @SubscribeEvent(priority = EventPriority.HIGHEST)
    public static void onHurt(LivingIncomingDamageEvent event) {
        if (isActive(event.getEntity())) event.setCanceled(true);
    }

    @SubscribeEvent(priority = EventPriority.HIGHEST)
    public static void onDamage(LivingDamageEvent.Pre event) {
        if (isActive(event.getEntity())) event.setNewDamage(0.0F);
    }

    @SubscribeEvent(priority = EventPriority.HIGHEST)
    public static void onKnockBack(LivingKnockBackEvent event) {
        if (isActive(event.getEntity())) event.setCanceled(true);
    }

    @SubscribeEvent(priority = EventPriority.HIGHEST)
    public static void onDeath(LivingDeathEvent event) {
        if (preventDeath(event.getEntity())) event.setCanceled(true);
    }
}
