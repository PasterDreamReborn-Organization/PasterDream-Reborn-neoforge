package com.pasterdream.pasterdreammod.world.effect;

import net.minecraft.world.effect.MobEffectCategory;

/** 风雷之佑套装的状态标记；具体数值由护甲处理器结算。 */
public class WindThunderBoonEffect extends ProtectedRemovalEffect {
    public WindThunderBoonEffect() {
        super(MobEffectCategory.BENEFICIAL, 0x9BE0FF);
    }
}
