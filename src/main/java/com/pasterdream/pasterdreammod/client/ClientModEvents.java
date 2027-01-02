package com.pasterdream.pasterdreammod.client;

import com.pasterdream.pasterdreammod.PasterDreamMod;
import com.pasterdream.pasterdreammod.client.model.KusanagiVenomStingerModel;
import com.pasterdream.pasterdreammod.client.model.FireballProjectileModel;
import com.pasterdream.pasterdreammod.client.model.Modelslime;
import com.pasterdream.pasterdreammod.client.renderer.AngelWingRenderer;
import com.pasterdream.pasterdreammod.client.renderer.ForsakensWingRenderer;
import com.pasterdream.pasterdreammod.client.renderer.MachineLightWingRenderer;
import com.pasterdream.pasterdreammod.init.ModBlockEntityRenderer;
import com.pasterdream.pasterdreammod.init.ModBlocks;
import com.pasterdream.pasterdreammod.init.ModEntityRenderer;
import com.pasterdream.pasterdreammod.init.ModItems;
import com.pasterdream.pasterdreammod.world.item.functionitem.potionbottle.PotionBottleItem;
import com.pasterdream.pasterdreammod.world.item.functionitem.prophecycard.ProphecyCardItem;
import com.pasterdream.pasterdreammod.world.item.curio.RedDewRingItem;
import com.pasterdream.pasterdreammod.world.item.curio.StrikeRingItem;
import net.minecraft.client.renderer.item.ItemProperties;
import net.minecraft.client.renderer.Sheets;
import net.minecraft.core.component.DataComponents;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.item.CrossbowItem;
import net.minecraft.world.item.Items;
import net.minecraft.world.item.component.ChargedProjectiles;
import net.neoforged.fml.event.lifecycle.FMLClientSetupEvent;
import net.neoforged.api.distmarker.Dist;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.neoforge.client.event.EntityRenderersEvent;
import net.neoforged.neoforge.client.event.RegisterDimensionSpecialEffectsEvent;
import net.neoforged.neoforge.client.event.RegisterGuiLayersEvent;
import net.neoforged.neoforge.client.gui.VanillaGuiLayers;

/**
 * 客户端注册入口（MOD 总线）。
 *
 * <p>对应 Forge 1.20.1 源仓库的 {@code client/ClientModEvents.java}。
 * 持有客户端类引用的监听器必须放在这里，避免专用服务器加载主类时触发客户端类加载。
 *
 * <p>1.21.1 的 GUI 层注册事件为 {@link RegisterGuiLayersEvent}（旧名 {@code RegisterGuiOverlaysEvent}）。
 */
@EventBusSubscriber(modid = PasterDreamMod.MOD_ID, value = Dist.CLIENT)
public final class ClientModEvents {
    private ClientModEvents() {
    }

    @SubscribeEvent
    public static void clientSetup(FMLClientSetupEvent event) {
        event.enqueueWork(() -> {
            com.pasterdream.pasterdreammod.capability.san.SanSync.addListener(SanTank::onSanSync);
            Sheets.addWoodType(ModBlocks.DYEDREAM_WOOD_TYPE);
            // 星者祈愿钓竿出杆切换模型（原版 cast predicate 仅注册在 Items.FISHING_ROD 上）
            ItemProperties.register(ModItems.STAR_WISH_ROD.get(),
                    ResourceLocation.withDefaultNamespace("cast"),
                    (stack, level, entity, seed) -> {
                        if (entity == null) return 0.0F;
                        boolean held = entity.getMainHandItem() == stack || entity.getOffhandItem() == stack;
                        if (entity instanceof net.minecraft.world.entity.player.Player player) {
                            return held && player.fishing != null ? 1.0F : 0.0F;
                        }
                        return 0.0F;
                    });
            ItemProperties.register(ModItems.FLUFFY_WIND_BOW.get(), ResourceLocation.withDefaultNamespace("pulling"),
                    (stack, level, entity, seed) -> entity != null && entity.isUsingItem()
                            && entity.getUseItem() == stack ? 1.0F : 0.0F);
            ItemProperties.register(ModItems.FLUFFY_WIND_BOW.get(), ResourceLocation.withDefaultNamespace("pull"),
                    (stack, level, entity, seed) -> entity == null || entity.getUseItem() != stack ? 0.0F
                            : (float) (stack.getUseDuration(entity) - entity.getUseItemRemainingTicks()) / 20.0F);
            ItemProperties.register(ModItems.MELT_DREAM_BOW.get(), ResourceLocation.withDefaultNamespace("pulling"),
                    (stack, level, entity, seed) -> entity != null && entity.isUsingItem()
                            && entity.getUseItem() == stack ? 1.0F : 0.0F);
            ItemProperties.register(ModItems.MELT_DREAM_BOW.get(), ResourceLocation.withDefaultNamespace("pull"),
                    (stack, level, entity, seed) -> entity == null || entity.getUseItem() != stack ? 0.0F
                            : (float) (stack.getUseDuration(entity) - entity.getUseItemRemainingTicks()) / 20.0F);
            ItemProperties.register(ModItems.RED_DEW_RING.get(),
                    ResourceLocation.fromNamespaceAndPath(PasterDreamMod.MOD_ID, "lv"),
                    (stack, level, entity, seed) -> RedDewRingItem.getPredicateValue(RedDewRingItem.getLv(stack)));
            ItemProperties.register(ModItems.STRIKE_RING.get(),
                    ResourceLocation.fromNamespaceAndPath(PasterDreamMod.MOD_ID, "lv"),
                    (stack, level, entity, seed) -> StrikeRingItem.getPredicateValue(StrikeRingItem.getLv(stack)));
            // 药剂瓶按自定义数据 PotionType 切换模型
            ItemProperties.register(ModItems.POTION_BOTTLE.get(),
                    ResourceLocation.fromNamespaceAndPath(PasterDreamMod.MOD_ID, "type"),
                    (stack, level, entity, seed) -> PotionBottleItem.getPredicateValue(stack));
            // 预言卡按自定义数据 Type 切换模型
            ItemProperties.register(ModItems.PROPHECY_CARD.get(),
                    ResourceLocation.fromNamespaceAndPath(PasterDreamMod.MOD_ID, "type"),
                    (stack, level, entity, seed) -> ProphecyCardItem.getPredicateValue(stack));
            // 暗影合金弩拉弦/装填模型切换（原版 pull/pulling/charged/firework 谓词仅注册在 Items.CROSSBOW 上）
            ItemProperties.register(ModItems.SHADOW_ALLOY_CROSSBOW.get(),
                    ResourceLocation.withDefaultNamespace("pull"),
                    (stack, level, entity, seed) -> {
                        if (entity == null || CrossbowItem.isCharged(stack)) {
                            return 0.0F;
                        }
                        return (float) (stack.getUseDuration(entity) - entity.getUseItemRemainingTicks())
                                / CrossbowItem.getChargeDuration(stack, entity);
                    });
            ItemProperties.register(ModItems.SHADOW_ALLOY_CROSSBOW.get(),
                    ResourceLocation.withDefaultNamespace("pulling"),
                    (stack, level, entity, seed) -> entity != null && entity.isUsingItem()
                            && entity.getUseItem() == stack && !CrossbowItem.isCharged(stack) ? 1.0F : 0.0F);
            ItemProperties.register(ModItems.SHADOW_ALLOY_CROSSBOW.get(),
                    ResourceLocation.withDefaultNamespace("charged"),
                    (stack, level, entity, seed) -> CrossbowItem.isCharged(stack) ? 1.0F : 0.0F);
            ItemProperties.register(ModItems.SHADOW_ALLOY_CROSSBOW.get(),
                    ResourceLocation.withDefaultNamespace("firework"),
                    (stack, level, entity, seed) -> {
                        ChargedProjectiles charged = stack.get(DataComponents.CHARGED_PROJECTILES);
                        return CrossbowItem.isCharged(stack) && charged != null
                                && charged.contains(Items.FIREWORK_ROCKET) ? 1.0F : 0.0F;
                    });
            top.theillusivec4.curios.api.client.CuriosRendererRegistry.register(
                    ModItems.ANGEL_WING.get(), AngelWingRenderer::new);
            top.theillusivec4.curios.api.client.CuriosRendererRegistry.register(
                    ModItems.FORSAKENS_WING.get(), ForsakensWingRenderer::new);
            top.theillusivec4.curios.api.client.CuriosRendererRegistry.register(
                    ModItems.MACHINE_LIGHT_WING.get(), MachineLightWingRenderer::new);
        });
    }

    /** 实体渲染器 + 方块实体渲染器。 */
    @SubscribeEvent
    public static void registerEntityRenderers(EntityRenderersEvent.RegisterRenderers event) {
        ModEntityRenderer.registerRenderers(event);
        ModBlockEntityRenderer.registerRenderers(event);
    }

    @SubscribeEvent
    public static void registerDimensionSpecialEffects(RegisterDimensionSpecialEffectsEvent event) {
        AaroncosArenaDimensionEffects.registerDimensionSpecialEffects(event);
        WindJourneyDimensionEffects.registerDimensionSpecialEffects(event);
        LampShadowDimensionEffects.registerDimensionSpecialEffects(event);
    }

    /** 实体模型层定义。 */
    @SubscribeEvent
    public static void registerLayerDefinitions(EntityRenderersEvent.RegisterLayerDefinitions event) {
        event.registerLayerDefinition(KusanagiVenomStingerModel.LAYER_LOCATION, KusanagiVenomStingerModel::createBodyLayer);
        event.registerLayerDefinition(FireballProjectileModel.LAYER_LOCATION, FireballProjectileModel::createBodyLayer);
        event.registerLayerDefinition(Modelslime.LAYER_LOCATION, Modelslime::createBodyLayer);
    }

    /** HUD 层（融梦能量 / SAN / 失智 / BOSS 血条 等）。 */
    @SubscribeEvent
    public static void registerGuiLayers(RegisterGuiLayersEvent event) {
        event.registerAboveAll(ResourceLocation.fromNamespaceAndPath(PasterDreamMod.MOD_ID, "melt_dream_energy"), MeltDreamEnergyTank::render);
        event.registerAboveAll(ResourceLocation.fromNamespaceAndPath(PasterDreamMod.MOD_ID, "san"), SanTank::render);
        event.registerAboveAll(ResourceLocation.fromNamespaceAndPath(PasterDreamMod.MOD_ID, "aaroncos_hand_boss_bar"), AaroncosHandBossBar::render);
        event.registerAboveAll(ResourceLocation.fromNamespaceAndPath(PasterDreamMod.MOD_ID, "wind_knight_boss_bar"), WindKnightBossBar::render);
        event.registerBelowAll(ResourceLocation.fromNamespaceAndPath(PasterDreamMod.MOD_ID, "lose_mind"), LoseMind::render);
        event.registerBelowAll(ResourceLocation.fromNamespaceAndPath(PasterDreamMod.MOD_ID, "cloud_mist_hud"), CloudMistHud::render);
        event.registerAbove(VanillaGuiLayers.PLAYER_HEALTH,
                ResourceLocation.fromNamespaceAndPath(PasterDreamMod.MOD_ID, "player_health"), PlayerHealthHud::render);
    }
}
