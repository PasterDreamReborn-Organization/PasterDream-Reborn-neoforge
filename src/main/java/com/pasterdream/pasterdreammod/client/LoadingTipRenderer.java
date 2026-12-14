package com.pasterdream.pasterdreammod.client;

import com.pasterdream.pasterdreammod.PasterDreamMod;
import com.pasterdream.pasterdreammod.PasterDreamTipsManager;
import com.pasterdream.pasterdreammod.config.PasterDreamClientConfig;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.Font;
import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.client.gui.screens.ConnectScreen;
import net.minecraft.client.gui.screens.GenericMessageScreen;
import net.minecraft.client.gui.screens.LevelLoadingScreen;
import net.minecraft.client.gui.screens.ProgressScreen;
import net.minecraft.client.gui.screens.ReceivingLevelScreen;
import net.minecraft.client.gui.screens.Screen;
import net.minecraft.locale.Language;
import net.minecraft.network.chat.contents.TranslatableContents;
import net.neoforged.api.distmarker.Dist;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.neoforge.client.event.ScreenEvent;

import java.util.Random;
import java.util.Set;

@EventBusSubscriber(modid = PasterDreamMod.MOD_ID, value = Dist.CLIENT)
public class LoadingTipRenderer {

    private static String currentTip = "";
    private static final Random RANDOM = new Random();

    private static final Set<Class<? extends Screen>> LOADING_SCREENS = Set.of(
            ConnectScreen.class,
            LevelLoadingScreen.class,
            ProgressScreen.class,
            ReceivingLevelScreen.class
    );
    private static final Set<String> WORLD_MESSAGE_KEYS = Set.of(
            "selectWorld.data_read",
            "menu.savingLevel"
    );

    @SubscribeEvent
    public static void onScreenRenderPost(ScreenEvent.Render.Post event) {
        if (!PasterDreamClientConfig.LOADING_GUI_TIPS.get()) {
            currentTip = "";
            return;
        }
        Screen screen = event.getScreen();
        if (!isLoadingScreen(screen)) {
            currentTip = "";
            return;
        }

        if (currentTip.isEmpty()) {
            currentTip = PasterDreamTipsManager.INSTANCE.getRandomTip(RANDOM);
        }

        GuiGraphics graphics = event.getGuiGraphics();
        Font font = Minecraft.getInstance().font;
        int height = screen.height - 20;

        Language language = Language.getInstance();
        graphics.drawString(font, language.getOrDefault(currentTip), 10, height, 0xFFFFFFFF);
        graphics.drawString(font, language.getOrDefault("tip.pasterdream.title"), 10, height - 10, 0xFFFFFF00);
    }

    private static boolean isLoadingScreen(Screen screen) {
        return LOADING_SCREENS.contains(screen.getClass())
                || (screen instanceof GenericMessageScreen
                && screen.getTitle().getContents() instanceof TranslatableContents title
                && WORLD_MESSAGE_KEYS.contains(title.getKey()));
    }
}
