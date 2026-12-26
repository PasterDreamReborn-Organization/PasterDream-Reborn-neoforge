package com.pasterdream.pasterdreammod.client;

import com.mojang.blaze3d.systems.RenderSystem;
import com.pasterdream.pasterdreammod.capability.san.ISan;
import com.pasterdream.pasterdreammod.capability.san.San;
import com.pasterdream.pasterdreammod.init.ModAttachments;
import com.pasterdream.pasterdreammod.config.PasterDreamClientConfig;
import com.pasterdream.pasterdreammod.helper.renderhelper.GUIBackGroundRender;
import com.pasterdream.pasterdreammod.init.ModAttributes;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.client.DeltaTracker;
import net.minecraft.world.entity.player.Player;

public class SanTank
{
    private static final int BAR_WIDTH = 28;
    private static final int BAR_HEIGHT = 26;
    /** 总变化率低于该值（每 tick，等价原作 SAN_VARIABILITY 的 5）时箭头缩小显示。 */
    private static final double SAN_ARROW_SMALL_RATE = 5.0 / 1200.0;

    private static ISan trackedSan;
    private static double accumulatedChange;
    private static Integer lastTriggerTick;

    /** 在客户端写入新值前统计每次同步的变化。登录或重生后的首次同步只建立基准。 */
    public static void onSanSync(Player player, ISan previousSan, ISan currentSan)
    {
        double newValue = currentSan.getSanValue();
        if (previousSan == null || trackedSan != previousSan || player.isSpectator() || !currentSan.getIsSanEnabled()
                || PasterDreamClientConfig.SAN_BAR_PRESET.get() != 1
                || !PasterDreamClientConfig.SAN_BAR_PRESET1_SHOW_ON_CHANGE.get()) {
            trackedSan = currentSan;
            accumulatedChange = 0;
            lastTriggerTick = null;
            return;
        }

        accumulatedChange += Math.abs(newValue - previousSan.getSanValue());
        trackedSan = currentSan;
        double threshold = PasterDreamClientConfig.SAN_BAR_PRESET1_CHANGE_THRESHOLD.get();
        if (accumulatedChange >= threshold) {
            accumulatedChange %= threshold;
            lastTriggerTick = player.tickCount;
        }
    }

    private static boolean shouldShowPreset1(Player player, ISan san)
    {
        boolean onSneak = PasterDreamClientConfig.SAN_BAR_PRESET1_SNEAK_SHOW_BAR.get();
        boolean onChange = PasterDreamClientConfig.SAN_BAR_PRESET1_SHOW_ON_CHANGE.get();
        return (!onSneak && !onChange)
                || (onSneak && player.isShiftKeyDown())
                || (onChange && trackedSan == san && lastTriggerTick != null
                    && player.tickCount - lastTriggerTick < PasterDreamClientConfig.SAN_BAR_PRESET1_CHANGE_DISPLAY_TICKS.get());
    }

    public static void render(GuiGraphics guiGraphics, DeltaTracker deltaTracker)
    {
        var player = Minecraft.getInstance().player;
        if (player == null || Minecraft.getInstance().options.hideGui) return;
        if (player.isSpectator()) return;

        int width = guiGraphics.guiWidth();
        int height = guiGraphics.guiHeight();
        var capability = player.getData(ModAttachments.SAN);
        if (!capability.getIsSanEnabled()) return;

        double sanValue = capability.getSanValue();
        double maxSanValue = capability.getMaxSanValue();
        double sanRate = capability.getSanRate();
        var attr = player.getAttribute(ModAttributes.MAX_SAN_EXTRA);
        if (attr != null) {
            maxSanValue += attr.getValue();
        }

        if (maxSanValue != 0)
        {
            if (PasterDreamClientConfig.SAN_BAR_PRESET.get() == 2) {
                renderPreset2(guiGraphics, width, height, sanValue, maxSanValue);
            } else if (shouldShowPreset1(player, capability)) {
                renderPreset1(guiGraphics, width, height, sanValue, maxSanValue, sanRate, player.isShiftKeyDown());
            }
        }
    }

    /** 预设1：默认右下角，数值可单独限制为仅下蹲时显示。 */
    private static void renderPreset1(GuiGraphics guiGraphics, int width, int height, double sanValue, double maxSanValue, double sanRate, boolean sneaking)
    {
        RenderSystem.enableBlend();
        int barX = width - PasterDreamClientConfig.SAN_BAR_X_FROM_RIGHT.get();
        int barY = height - PasterDreamClientConfig.SAN_BAR_Y_FROM_BOTTOM.get();
        GUIBackGroundRender.rendSanBar(guiGraphics, barX, barY);
        GUIBackGroundRender.rendSanAmountBar(guiGraphics, barX, barY, sanValue / maxSanValue);

        if (PasterDreamClientConfig.SAN_BAR_PRESET1_SHOW_CHANGE_ARROW.get() && sanRate != 0)
        {
            boolean small = Math.abs(sanRate) < SAN_ARROW_SMALL_RATE;
            int arrowX = barX + 14 + (small ? 3 : 0);
            int arrowY = barY + 10 + (small ? 8 : 0);
            GUIBackGroundRender.rendSanChangeArrow(guiGraphics, arrowX, arrowY, sanRate > 0, small);
        }

        if (PasterDreamClientConfig.SAN_BAR_PRESET1_SNEAK_PRECISE.get() && !sneaking) {
            RenderSystem.disableBlend();
            return;
        }

        String sanString = String.format("%." + PasterDreamClientConfig.SAN_BAR_PRESET1_DECIMAL_PLACES.get() + "f", sanValue)
                + "/" + String.format("%.0f", maxSanValue);
        if (Minecraft.getInstance().font.width(sanString) <= 38)
        {
            guiGraphics.drawCenteredString(Minecraft.getInstance().font, sanString, barX + 14, barY - 8, 0xFFFFFFFF);
        }
        else
        {
            guiGraphics.pose().pushPose();
            guiGraphics.pose().scale(0.5f, 0.5f, 1f);
            guiGraphics.drawCenteredString(Minecraft.getInstance().font, sanString, (barX + 14) * 2, (barY - 4) * 2, 0xFFFFFF);
            guiGraphics.pose().popPose();
        }
        RenderSystem.disableBlend();
    }

    /** 预设2：紧凑模式，居中于血量与饥饿值之间，缩小比例，仅显示整数。低SAN时数字变红、bar抖动（数字可随bar抖动） */
    private static void renderPreset2(GuiGraphics guiGraphics, int width, int height, double sanValue, double maxSanValue)
    {
        var player = Minecraft.getInstance().player;
        if (player == null) return;
        if (PasterDreamClientConfig.SAN_BAR_PRESET2_SNEAK_SHOW_IN_CREATIVE.get() && player.isCreative() && !player.isShiftKeyDown()) return;

        RenderSystem.enableBlend();
        float scale = PasterDreamClientConfig.SAN_BAR_PRESET2_SCALE.get().floatValue();
        int scaledWidth = (int) (BAR_WIDTH * scale);
        int barX = width / 2 - scaledWidth / 2;
        int barY = height - 48 - (player.isCreative() ? 14 : 0);
        double ratio = sanValue / maxSanValue;
        boolean lowSan = ratio < PasterDreamClientConfig.SAN_BAR_PRESET2_LOW_THRESHOLD.get();

        int sx = (int) (barX / scale);
        int syBase = (int) (barY / scale);
        int sy = syBase;
        if (lowSan) {
            sy += (int) ((Math.random() - 0.5) * 4);
        }

        guiGraphics.pose().pushPose();
        guiGraphics.pose().translate(0, 0, 200);
        guiGraphics.pose().scale(scale, scale, 1f);
        GUIBackGroundRender.rendSanBar(guiGraphics, sx, sy);
        GUIBackGroundRender.rendSanAmountBar(guiGraphics, sx, sy, ratio);

        String sanString = String.format("%.0f%%", ratio * 100);
        int textX = sx + BAR_WIDTH / 2;
        int textBarY = PasterDreamClientConfig.SAN_BAR_PRESET2_TEXT_SHAKE.get() ? sy : syBase;
        int textY = textBarY + BAR_HEIGHT / 2 - 4;
        int color = lowSan ? 0xFFFF5555 : 0xFFFFFFFF;
        guiGraphics.drawCenteredString(Minecraft.getInstance().font, sanString, textX + 1, textY, color);
        guiGraphics.drawCenteredString(Minecraft.getInstance().font, sanString, textX, textY, color);
        guiGraphics.pose().popPose();
        RenderSystem.disableBlend();
    }
}
