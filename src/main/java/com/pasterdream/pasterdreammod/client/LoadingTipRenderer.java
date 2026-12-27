package com.pasterdream.pasterdreammod.client;

import com.pasterdream.pasterdreammod.PasterDreamMod;
import com.pasterdream.pasterdreammod.PasterDreamTipsManager;
import com.pasterdream.pasterdreammod.config.PasterDreamClientConfig;
import com.pasterdream.pasterdreammod.config.PasterDreamClientConfig.LoadingTipPosition;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.Font;
import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.client.gui.screens.ConnectScreen;
import net.minecraft.client.gui.screens.GenericMessageScreen;
import net.minecraft.client.gui.screens.LevelLoadingScreen;
import net.minecraft.client.gui.screens.ProgressScreen;
import net.minecraft.client.gui.screens.ReceivingLevelScreen;
import net.minecraft.client.gui.screens.Screen;
import net.minecraft.client.multiplayer.ClientLevel;
import net.minecraft.client.server.IntegratedServer;
import net.minecraft.locale.Language;
import net.minecraft.network.chat.Component;
import net.minecraft.network.chat.contents.TranslatableContents;
import net.minecraft.util.FormattedCharSequence;
import net.neoforged.api.distmarker.Dist;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.neoforge.client.event.ScreenEvent;
import net.neoforged.neoforge.event.level.LevelEvent;

import java.util.List;
import java.util.Random;
import java.util.Set;

@EventBusSubscriber(modid = PasterDreamMod.MOD_ID, value = Dist.CLIENT)
public class LoadingTipRenderer {

    private static final int MARGIN = 10;
    private static final int LINE_HEIGHT = 10;
    private static String currentTip = "";
    private static DimensionLoadingRenderer dimensionRenderer;
    private static boolean loadingNewLevel;
    private static boolean replacingTerrainScreen;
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

    private static boolean useSavedWorldTheme() {
        return PasterDreamClientConfig.DIMENSION_LOADING_SCREEN.get()
                && PasterDreamClientConfig.DIMENSION_LOADING_SCREEN_ON_WORLD_LOAD.get();
    }

    public static void prepareWorldLoad(String levelId) {
        currentTip = "";
        dimensionRenderer = null;
        if (!useSavedWorldTheme()) return;
        var directory = Minecraft.getInstance().getLevelSource().getBaseDir().resolve(levelId);
        dimensionRenderer = DimensionLoadingRenderer.forDimension(SavedPlayerDimension.read(directory), null);
    }

    @SubscribeEvent
    public static void onLevelLoad(LevelEvent.Load event) {
        if (!(event.getLevel() instanceof ClientLevel target)) return;
        // setLevel 强制绘制第一帧时，Minecraft.level 仍是旧世界，首次加入时甚至没有玩家连接。
        Minecraft minecraft = Minecraft.getInstance();
        loadingNewLevel = true;
        boolean worldLoad = minecraft.level == null && minecraft.hasSingleplayerServer();
        dimensionRenderer = worldLoad && !useSavedWorldTheme() ? null
                : DimensionLoadingRenderer.forTransition(minecraft.level, target, dimensionRenderer);
    }

    @SubscribeEvent
    public static void onScreenOpening(ScreenEvent.Opening event) {
        // Opening 先于旧屏幕的 Closing。setLevel 的首帧和随后等待地形的页面共用一次过渡。
        if (event.getNewScreen() instanceof ReceivingLevelScreen) {
            replacingTerrainScreen = event.getCurrentScreen() instanceof ReceivingLevelScreen;
            // 同维度重生不创建 ClientLevel，沿用当前世界的主题。
            ClientLevel level = Minecraft.getInstance().level;
            if (!loadingNewLevel && level != null) {
                dimensionRenderer = DimensionLoadingRenderer.forTransition(null, level, dimensionRenderer);
            }
            return;
        }
        replacingTerrainScreen = false;
        loadingNewLevel = false;
        if (!(event.getNewScreen() instanceof LevelLoadingScreen)) return;
        // 此时原版已读取并升级存档。重新核对实际玩家数据，也覆盖快速启动、备份恢复等入口。
        IntegratedServer server = Minecraft.getInstance().getSingleplayerServer();
        if (server == null || !useSavedWorldTheme()) {
            dimensionRenderer = null;
            return;
        }
        var saved = SavedPlayerDimension.fromPlayer(server.getWorldData().getLoadedPlayerTag());
        dimensionRenderer = DimensionLoadingRenderer.forDimension(saved, dimensionRenderer);
    }

    @SubscribeEvent
    public static void onScreenRenderPre(ScreenEvent.Render.Pre event) {
        Screen screen = event.getScreen();
        dimensionRenderer = DimensionLoadingRenderer.forScreen(screen, dimensionRenderer);
        if (dimensionRenderer != null) {
            event.setCanceled(true);
            List<FormattedCharSequence> tips = PasterDreamClientConfig.DIMENSION_LOADING_TIPS.get()
                    ? tipLines(screen) : List.of();
            dimensionRenderer.render(event.getGuiGraphics(), screen, tips);
        }
    }

    @SubscribeEvent
    public static void onScreenClosing(ScreenEvent.Closing event) {
        if (event.getScreen() instanceof ReceivingLevelScreen) {
            if (replacingTerrainScreen) {
                replacingTerrainScreen = false;
                return;
            }
            loadingNewLevel = false;
            dimensionRenderer = null;
            currentTip = "";
        }
    }

    @SubscribeEvent
    public static void onScreenRenderPost(ScreenEvent.Render.Post event) {
        // Forge 在取消 Pre 后仍会发 Post，专属页面即使关闭提示也要跳过普通提示。
        if (dimensionRenderer != null) return;
        Screen screen = event.getScreen();
        if (!isLoadingScreen(screen) || !PasterDreamClientConfig.LOADING_GUI_TIPS.get()) {
            currentTip = "";
            return;
        }

        GuiGraphics graphics = event.getGuiGraphics();
        Font font = Minecraft.getInstance().font;
        String title = Language.getInstance().getOrDefault("tip.pasterdream.title");
        List<FormattedCharSequence> lines = tipLines(screen);

        LoadingTipPosition position = PasterDreamClientConfig.LOADING_GUI_TIPS_POSITION.get();
        int right = screen.width - MARGIN;
        int y = position.isBottom() ? screen.height - MARGIN - (lines.size() + 1) * LINE_HEIGHT : MARGIN;
        graphics.drawString(font, title, position.isRight() ? right - font.width(title) : MARGIN, y, 0xFFFFFF00);
        for (FormattedCharSequence line : lines) {
            y += LINE_HEIGHT;
            graphics.drawString(font, line, position.isRight() ? right - font.width(line) : MARGIN, y, 0xFFFFFFFF);
        }
    }

    private static List<FormattedCharSequence> tipLines(Screen screen) {
        if (currentTip.isEmpty()) {
            currentTip = PasterDreamTipsManager.INSTANCE.getRandomTip(RANDOM);
        }
        return Minecraft.getInstance().font.split(Component.literal(Language.getInstance().getOrDefault(currentTip)),
                Math.max(1, screen.width - 2 * MARGIN));
    }

    private static boolean isLoadingScreen(Screen screen) {
        return LOADING_SCREENS.contains(screen.getClass())
                || (screen instanceof GenericMessageScreen
                && screen.getTitle().getContents() instanceof TranslatableContents title
                && WORLD_MESSAGE_KEYS.contains(title.getKey()));
    }
}
