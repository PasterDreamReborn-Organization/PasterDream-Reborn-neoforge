package com.pasterdream.pasterdreammod.world.item.curio;

import com.pasterdream.pasterdreammod.Config;
import com.pasterdream.pasterdreammod.PasterDreamMod;
import com.pasterdream.pasterdreammod.init.ModItems;
import com.pasterdream.pasterdreammod.world.effect.CeciliaBlessingEffect;
import net.minecraft.core.particles.ParticleTypes;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.sounds.SoundSource;
import net.minecraft.world.damagesource.DamageSource;
import net.minecraft.world.damagesource.DamageTypes;
import net.minecraft.world.item.CrossbowItem;
import net.minecraft.world.item.ItemStack;
import net.minecraft.core.component.DataComponents;
import net.minecraft.world.item.component.ChargedProjectiles;
import java.util.List;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.neoforge.event.entity.living.LivingIncomingDamageEvent;
import top.theillusivec4.curios.api.CuriosApi;

/** 折翼天使雕像的防护与瞬身术联动。 */
@EventBusSubscriber(modid = PasterDreamMod.MOD_ID)
public class FracturedAngelStatueHandler {

    /** 检查玩家是否在饰品栏装备了折翼天使雕像 */
    public static boolean isWearing(ServerPlayer player) {
        return CuriosApi.getCuriosInventory(player)
                .map(h -> h.findFirstCurio(ModItems.FRACTURED_ANGEL_STATUE.get()).isPresent())
                .orElse(false);
    }

    public static void onBlink(ServerPlayer player) {
        if (!isWearing(player)) return;
        ItemStack crossbow = player.getMainHandItem();
        if (!(crossbow.getItem() instanceof CrossbowItem)) return;
        if (CrossbowItem.isCharged(crossbow)) return;
        List<ItemStack> projectiles = CrossbowLoader.load(crossbow, player);
        if (!projectiles.isEmpty()) {
            crossbow.set(DataComponents.CHARGED_PROJECTILES, ChargedProjectiles.of(projectiles));
            player.level().playSound(null, player.getX(), player.getY(), player.getZ(),
                    SoundEvents.CROSSBOW_LOADING_END, SoundSource.PLAYERS, 1.0F,
                    1.0F / (player.getRandom().nextFloat() * 0.5F + 1.0F) + 0.2F);
        }
    }

    /** 1.21 的 CrossbowItem.tryLoadProjectiles 为私有；复用其父类的原版弹药处理。 */
    private static final class CrossbowLoader extends CrossbowItem {
        private CrossbowLoader() {
            super(new Properties());
        }

        private static List<ItemStack> load(ItemStack crossbow, ServerPlayer player) {
            return draw(crossbow, player.getProjectile(crossbow), player);
        }
    }

    /** 摔落免疫只取决于是否佩戴，与加护无关。 */
    @SubscribeEvent
    public static void onIncomingDamage(LivingIncomingDamageEvent event) {
        if (event.getSource().is(DamageTypes.FALL) && event.getEntity() instanceof ServerPlayer player
                && isWearing(player)) {
            event.setCanceled(true);
        }
    }

    /** 由 CeciliaPlayerMixin 在受击结算后调用，仅给予短暂加护。 */
    public static void afterDamage(ServerPlayer player, DamageSource source) {
        if (source.is(DamageTypes.FALL) || source.is(DamageTypes.FLY_INTO_WALL)) return;
        if (!isWearing(player) || player.getRandom().nextFloat() >= Config.FRACTURED_ANGEL_STATUE_INVULNERABLE_CHANCE.get()) return;

        CeciliaBlessingEffect.grant(player, Config.FRACTURED_ANGEL_STATUE_INVULNERABLE_TICKS.get());
        player.serverLevel().sendParticles(ParticleTypes.SCRAPE, player.getX(),
                player.getY() + player.getBbHeight() * 0.6, player.getZ(),
                24, 1.2, 1.0, 1.2, 0.1);
    }
}
