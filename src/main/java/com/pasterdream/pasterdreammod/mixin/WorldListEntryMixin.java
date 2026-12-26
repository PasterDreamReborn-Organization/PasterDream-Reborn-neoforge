package com.pasterdream.pasterdreammod.mixin;

import com.pasterdream.pasterdreammod.client.LoadingTipRenderer;
import net.minecraft.client.gui.screens.worldselection.WorldSelectionList;
import net.minecraft.world.level.storage.LevelSummary;
import org.spongepowered.asm.mixin.Final;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(WorldSelectionList.WorldListEntry.class)
public abstract class WorldListEntryMixin {
    @Shadow @Final private LevelSummary summary;

    // 屏幕事件拿不到存档 ID。仅在进入世界时预读；1.21.1 中 loadWorld 已改为 joinWorld，编辑和重建不走这里。
    @Inject(method = "joinWorld", at = @At("HEAD"))
    private void pasterdream$prepareLoadingScreen(CallbackInfo ci) {
        LoadingTipRenderer.prepareWorldLoad(summary.getLevelId());
    }
}