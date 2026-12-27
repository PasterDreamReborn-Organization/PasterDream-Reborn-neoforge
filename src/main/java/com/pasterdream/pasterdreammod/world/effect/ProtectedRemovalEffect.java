package com.pasterdream.pasterdreammod.world.effect;

import com.pasterdream.pasterdreammod.PasterDreamMod;
import net.minecraft.world.effect.MobEffect;
import net.minecraft.world.effect.MobEffectCategory;
import net.minecraft.world.effect.MobEffectInstance;
import net.neoforged.neoforge.common.EffectCure;
import net.neoforged.neoforge.event.entity.living.MobEffectEvent;
import net.neoforged.bus.api.EventPriority;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;

import java.util.Set;

/** 强制施加、免疫外部清除，保留原版计时和隐藏效果。 */
public abstract class ProtectedRemovalEffect extends MobEffect {
    protected ProtectedRemovalEffect(MobEffectCategory category, int color) {
        super(category, color);
    }

    @Override
    public final void fillEffectCures(Set<EffectCure> cures, MobEffectInstance instance) {
        // 不添加牛奶和不死图腾等默认治愈方式。
    }

    // NeoForge 不允许订阅事件的子类继承带 @SubscribeEvent 的父类。
    @EventBusSubscriber(modid = PasterDreamMod.MOD_ID)
    public static final class Events {
        // 旧存档或其他模组可能直接给实例设置治愈方式，NeoForge 会通过迭代器移除。
        @SubscribeEvent(priority = EventPriority.HIGHEST)
        public static void onRemove(MobEffectEvent.Remove event) {
            if (event.getEffect().value() instanceof ProtectedRemovalEffect && !event.getEntity().level().isClientSide()) {
                event.setCanceled(true);
            }
        }
    }
}
