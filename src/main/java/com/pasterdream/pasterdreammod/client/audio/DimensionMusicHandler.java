package com.pasterdream.pasterdreammod.client.audio;

import com.pasterdream.pasterdreammod.PasterDreamMod;
import com.pasterdream.pasterdreammod.helper.DreamDimensionHelper;
import com.pasterdream.pasterdreammod.init.ModSounds;
import com.pasterdream.pasterdreammod.world.dimension.LampShadowDimension;
import com.pasterdream.pasterdreammod.world.dimension.WindJourneyDimension;
import net.minecraft.client.Minecraft;
import net.minecraft.client.resources.sounds.SoundInstance;
import net.minecraft.client.sounds.SoundManager;
import net.minecraft.resources.ResourceKey;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.sounds.SoundSource;
import net.minecraft.world.level.Level;
import net.neoforged.api.distmarker.Dist;
import net.neoforged.bus.api.EventPriority;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.neoforge.client.event.SelectMusicEvent;
import net.neoforged.neoforge.client.event.sound.PlaySoundEvent;
import net.neoforged.neoforge.client.event.sound.PlaySoundSourceEvent;
import net.neoforged.neoforge.client.event.sound.PlayStreamingSourceEvent;
import net.neoforged.neoforge.event.level.LevelEvent;
import org.jetbrains.annotations.Nullable;

import java.util.Map;

@EventBusSubscriber(modid = PasterDreamMod.MOD_ID, value = Dist.CLIENT)
public final class DimensionMusicHandler {
    private static final Map<ResourceLocation, ResourceKey<Level>> MUSIC = Map.of(
            ModSounds.SWEET_DREAM_MUSIC.getId(), DreamDimensionHelper.DYEDREAM_WORLD,
            ModSounds.SNOWFALL_DREAM_MUSIC.getId(), DreamDimensionHelper.DYEDREAM_WORLD,
            ModSounds.SHADOW_BIOME.getId(), LampShadowDimension.LAMP_SHADOW_WORLD,
            ModSounds.WIND_JOURNEY.getId(), WindJourneyDimension.WIND_JOURNEY_WORLD);
    private static final Map<ResourceLocation, ResourceKey<Level>> AMBIENT = Map.of(
            ModSounds.SHADOW_BIOME.getId(), LampShadowDimension.LAMP_SHADOW_WORLD,
            ModSounds.BREEZE_WIND.getId(), WindJourneyDimension.WIND_JOURNEY_WORLD);

    @SubscribeEvent
    public static void onLevelUnload(LevelEvent.Unload event) {
        if (!(event.getLevel() instanceof Level level) || !level.isClientSide()) return;

        // 调试命令和群系附加音不经过 MusicManager，按音源和事件清理，保留同名唱片。
        SoundManager sounds = Minecraft.getInstance().getSoundManager();
        MUSIC.forEach((id, dimension) -> {
            if (dimension == level.dimension()) sounds.stop(id, SoundSource.MUSIC);
        });
        AMBIENT.forEach((id, dimension) -> {
            if (dimension == level.dimension()) sounds.stop(id, SoundSource.AMBIENT);
        });
    }

    @SubscribeEvent(priority = EventPriority.LOWEST, receiveCanceled = true)
    public static void onSelectMusic(SelectMusicEvent event) {
        SoundInstance playing = event.getPlayingMusic();
        if (playing != null && outsideDimension(playing)) {
            // 让 MusicManager 清掉旧实例，下一刻再按目的地选曲。
            event.setMusic(null);
        }
    }

    @SubscribeEvent(priority = EventPriority.LOWEST)
    public static void onPlaySound(PlaySoundEvent event) {
        SoundInstance sound = event.getSound();
        // 拒绝传送后才到达的旧维度播放请求。
        if (sound != null && outsideDimension(sound)) event.setSound(null);
    }

    @SubscribeEvent
    public static void onStreamingSource(PlayStreamingSourceEvent event) {
        checkStartedSound(event.getSound());
    }

    @SubscribeEvent
    public static void onSoundSource(PlaySoundSourceEvent event) {
        checkStartedSound(event.getSound());
    }

    private static void checkStartedSound(SoundInstance sound) {
        if (owner(sound) == null) return;
        // 音频线程可能在传送后才加载完音频。回到客户端线程核对，只停止这一条旧实例。
        Minecraft mc = Minecraft.getInstance();
        mc.execute(() -> {
            if (outsideDimension(sound)) mc.getSoundManager().stop(sound);
        });
    }

    @Nullable
    private static ResourceKey<Level> owner(SoundInstance sound) {
        return switch (sound.getSource()) {
            case MUSIC -> MUSIC.get(sound.getLocation());
            case AMBIENT -> AMBIENT.get(sound.getLocation());
            default -> null;
        };
    }

    private static boolean outsideDimension(SoundInstance sound) {
        ResourceKey<Level> dimension = owner(sound);
        if (dimension == null) return false;
        Level level = Minecraft.getInstance().level;
        return level == null || level.dimension() != dimension;
    }
}
