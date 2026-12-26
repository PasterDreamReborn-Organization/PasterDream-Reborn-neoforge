package com.pasterdream.pasterdreammod.capability.san;

import net.minecraft.world.entity.player.Player;
import org.jetbrains.annotations.Nullable;

import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;

/**
 * SAN 同步钩子（公共侧的轻量分发）。
 *
 * <p>Forge 1.20.1 由客户端网络包处理器在写入能力前回调 {@code SanTank.onSanSync}；
 * NeoForge 改为 Attachment 自动同步，因此由 {@code ModAttachments.SAN} 的同步处理器
 * 在客户端解码后调用本类，再由客户端注册的监听器转交 {@code SanTank}。
 */
public final class SanSync {
    @FunctionalInterface
    public interface Listener {
        void onSanSync(Player player, @Nullable San previousSan, San currentSan);
    }

    private static final List<Listener> LISTENERS = new CopyOnWriteArrayList<>();

    public static void addListener(Listener listener) {
        LISTENERS.add(listener);
    }

    public static void notifySync(Player player, @Nullable San previousSan, San currentSan) {
        for (Listener listener : LISTENERS) {
            listener.onSanSync(player, previousSan, currentSan);
        }
    }

    private SanSync() {
    }
}
