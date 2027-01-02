package com.pasterdream.pasterdreammod;

import com.pasterdream.pasterdreammod.world.effect.ProtectedEffects;
import com.pasterdream.pasterdreammod.event.PlayerEvents;
import com.pasterdream.pasterdreammod.init.ModLootTables;
import com.pasterdream.pasterdreammod.event.ModMobSpawnEvents;
import com.pasterdream.pasterdreammod.event.ModResourcePacks;
import com.pasterdream.pasterdreammod.event.CookOverflowHandler;
import com.pasterdream.pasterdreammod.event.VanillaFoodSanHandler;
import com.pasterdream.pasterdreammod.event.ModWorldGenEvents;
import com.pasterdream.pasterdreammod.helper.sanbiomeratemanager.SanBiomeRateManager;
import net.neoforged.neoforge.event.AddReloadListenerEvent;
import com.mojang.logging.LogUtils;
import com.pasterdream.pasterdreammod.config.PasterDreamClientConfig;
import com.pasterdream.pasterdreammod.event.ModVillagerTrades;
import com.pasterdream.pasterdreammod.event.ModWandererTrades;
import com.pasterdream.pasterdreammod.event.DyedreamWanderingTraderSpawner;
import com.pasterdream.pasterdreammod.event.ModRaidRewardsProvider;
import com.pasterdream.pasterdreammod.event.RecipeUnlockHandler;
import com.pasterdream.pasterdreammod.event.NetherChestLootInjection;
import com.pasterdream.pasterdreammod.event.ModMobDrops;
import com.pasterdream.pasterdreammod.helper.tooltipadder.AddToolTip;
import com.pasterdream.pasterdreammod.world.item.functionitem.DyedreamBoatItem;
import com.pasterdream.pasterdreammod.init.ModAttachments;
import com.pasterdream.pasterdreammod.init.ModAttributes;
import com.pasterdream.pasterdreammod.init.ModBlockEntities;
import com.pasterdream.pasterdreammod.init.ModBlocks;
import com.pasterdream.pasterdreammod.init.ModBluePrintsContentRelation;
import com.pasterdream.pasterdreammod.init.ModCreativeModeTabs;
import com.pasterdream.pasterdreammod.init.ModCommands;
import com.pasterdream.pasterdreammod.init.ModCriteriaTriggers;
import com.pasterdream.pasterdreammod.init.ModStats;
import com.pasterdream.pasterdreammod.init.ModCropRelation;
import com.pasterdream.pasterdreammod.init.ModDataComponents;
import com.pasterdream.pasterdreammod.init.ModDreamNotesBookContentRelation;
import com.pasterdream.pasterdreammod.init.ModDreamNotesBookProgressRelation;
import com.pasterdream.pasterdreammod.init.ModDreamNotesContentRelation;
import com.pasterdream.pasterdreammod.init.ModEffects;
import com.pasterdream.pasterdreammod.init.ModEnhanceStoneAttributeRelation;
import com.pasterdream.pasterdreammod.init.ModEntities;
import com.pasterdream.pasterdreammod.init.ModFeatures;
import com.pasterdream.pasterdreammod.init.ModFluidContainerRelation;
import com.pasterdream.pasterdreammod.init.ModFluids;
import com.pasterdream.pasterdreammod.init.ModFoliagePlacerTypes;
import com.pasterdream.pasterdreammod.init.ModGameRules;
import com.pasterdream.pasterdreammod.init.ModItems;
import com.pasterdream.pasterdreammod.init.ModMenus;
import com.pasterdream.pasterdreammod.init.ModParticleTypes;
import com.pasterdream.pasterdreammod.init.ModPotions;
import com.pasterdream.pasterdreammod.init.ModRecipes;
import com.pasterdream.pasterdreammod.init.ModShadowDungeonStructureSet;
import com.pasterdream.pasterdreammod.init.ModSounds;
import com.pasterdream.pasterdreammod.init.ModStructurePlacementTypes;
import com.pasterdream.pasterdreammod.init.ModTreeDecoratorTypes;
import com.pasterdream.pasterdreammod.world.dimension.AaroncosArenaTeleporter;
import com.pasterdream.pasterdreammod.world.dimension.AaroncosArenaWorldDimension;
import com.pasterdream.pasterdreammod.world.wind.WindDirectionHandler;
import com.pasterdream.pasterdreammod.world.item.itemhelper.ModArmorMaterials;
import com.pasterdream.pasterdreammod.world.item.itemhelper.ModToolTiers;
import com.pasterdream.pasterdreammod.world.item.functionitem.PebbleItem;
import com.pasterdream.pasterdreammod.world.item.functionitem.potionbottle.PotionBottleRegistry;
import com.pasterdream.pasterdreammod.world.item.functionitem.SnowballPebbleItem;
import com.pasterdream.pasterdreammod.world.item.functionitem.prophecycard.ProphecyCardItem;
import com.pasterdream.pasterdreammod.world.item.itemhelper.armoritem.MeltDreamCrystalArmorHandler;
import com.pasterdream.pasterdreammod.capability.meltdreamenergy.MeltDreamAuraHandler;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.entity.Mob;
import net.minecraft.world.entity.ai.attributes.Attributes;
import net.minecraft.world.damagesource.CombatRules;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.TieredItem;
import net.minecraft.world.level.block.Block;
import net.neoforged.neoforge.event.entity.living.MobEffectEvent;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.ModContainer;
import net.neoforged.fml.common.Mod;
import net.neoforged.fml.config.ModConfig;
import net.neoforged.fml.event.lifecycle.FMLCommonSetupEvent;
import net.neoforged.neoforge.common.NeoForge;
import net.neoforged.neoforge.common.ItemAbilities;
import net.neoforged.neoforge.event.entity.living.LivingIncomingDamageEvent;
import net.neoforged.neoforge.event.entity.living.LivingFallEvent;
import net.neoforged.neoforge.event.level.BlockEvent;
import net.neoforged.neoforge.event.server.ServerStartingEvent;
import net.neoforged.neoforge.event.RegisterCommandsEvent;
import org.slf4j.Logger;

/**
 * PasterDream: Reborn — NeoForge 1.21.1 主类。
 *
 * <p>构造参数 {@link IEventBus} 与 {@link ModContainer} 由 FML 注入，是唯一的注册入口。
 * 注册顺序与 Forge 1.20.1 源仓库保持一致，API 差异见 {@code document/reference/移植总纲.md}。
 */
@Mod(PasterDreamMod.MOD_ID)
public class PasterDreamMod {
    public static final String MOD_ID = "pasterdream";
    public static final Logger LOGGER = LogUtils.getLogger();

    public PasterDreamMod(IEventBus modEventBus, ModContainer modContainer) {
        // ---- 注册中心 ----
        ModLootTables.LOOT_FUNCTION_TYPES.register(modEventBus);
        ModLootTables.LOOT_CONDITION_TYPES.register(modEventBus);
        ModBlocks.register(modEventBus);           // 方块
        ModItems.register(modEventBus);            // 物品
        ModArmorMaterials.register(modEventBus);    // 护甲材质
        ModCreativeModeTabs.register(modEventBus); // 创造模式物品栏
        ModBlockEntities.register(modEventBus);    // 方块实体
        ModEntities.register(modEventBus);         // 实体
        ModFluids.register(modEventBus);           // 流体 + 流体类型
        ModMenus.register(modEventBus);            // 菜单
        ModRecipes.register(modEventBus);          // 配方类型 / 序列化器
        ModSounds.register(modEventBus);           // 音效
        ModEffects.register(modEventBus);          // 药水效果
        ModPotions.register(modEventBus);          // 药水
        ModAttributes.register(modEventBus);       // 自定义属性
        ModParticleTypes.register(modEventBus);    // 粒子类型
        ModFeatures.register(modEventBus);         // 自定义 Feature
        ModFoliagePlacerTypes.register(modEventBus); // 树叶放置器类型
        ModTreeDecoratorTypes.register(modEventBus); // 树木装饰器类型
        ModStructurePlacementTypes.register(modEventBus); // 结构放置类型
        ModDataComponents.register(modEventBus);   // DataComponents
        ModAttachments.register(modEventBus);      // AttachmentType（取代 Forge Capability）
        ModCriteriaTriggers.register(modEventBus); // 自定义进度触发器
        ModStats.register(modEventBus);            // 自定义统计
        com.pasterdream.pasterdreammod.world.conditions.DyedreamWorldLeapstoneEnabledCondition.register(modEventBus); // 配方条件

        // ---- 启动阶段监听 ----
        modEventBus.addListener(this::commonSetup);
        modEventBus.addListener(ModEntities::registerAttributes);
        modEventBus.addListener(ModResourcePacks::onAddPackFinders); // 注册内置资源包

        // ---- 游戏总线监听（本类自己订阅的事件）----
        NeoForge.EVENT_BUS.register(this);
        NeoForge.EVENT_BUS.addListener((AddReloadListenerEvent event) -> event.addListener(SanBiomeRateManager.INSTANCE));
        NeoForge.EVENT_BUS.addListener(CookOverflowHandler::onPlayerTick);
        NeoForge.EVENT_BUS.addListener(CookOverflowHandler::onPlayerLogout);
        NeoForge.EVENT_BUS.addListener(CookOverflowHandler::onItemUseStart);
        NeoForge.EVENT_BUS.addListener(CookOverflowHandler::onItemUseStop);
        NeoForge.EVENT_BUS.addListener(CookOverflowHandler::onItemUseFinish);
        NeoForge.EVENT_BUS.addListener(VanillaFoodSanHandler::onFoodEaten);
        NeoForge.EVENT_BUS.addListener(VanillaFoodSanHandler::onItemTooltip);
        NeoForge.EVENT_BUS.addListener(AddToolTip::addTooltip);
        NeoForge.EVENT_BUS.addListener(ModMobDrops::onLivingDrops);
        NeoForge.EVENT_BUS.addListener(ModVillagerTrades::onVillagerTrades);
        NeoForge.EVENT_BUS.addListener(ModWandererTrades::onWandererTrades);
        NeoForge.EVENT_BUS.addListener(NetherChestLootInjection::onLootTableLoad);
        NeoForge.EVENT_BUS.addListener(ModRaidRewardsProvider::onLootTableLoad);
        NeoForge.EVENT_BUS.addListener(ModPotions::registerBrewingRecipes);
        NeoForge.EVENT_BUS.addListener(RecipeUnlockHandler::onBlockBreak);
        NeoForge.EVENT_BUS.addListener(DyedreamWanderingTraderSpawner::onLevelTick);
        NeoForge.EVENT_BUS.addListener(DyedreamWanderingTraderSpawner::onLevelUnload);
        NeoForge.EVENT_BUS.addListener(ModMobSpawnEvents::onEntityJoinLevel);
        NeoForge.EVENT_BUS.addListener(ModWorldGenEvents::onLevelLoad);
        NeoForge.EVENT_BUS.addListener(ModWorldGenEvents::onServerTick);
        NeoForge.EVENT_BUS.addListener(ModWorldGenEvents::onCheckSpawn);
        NeoForge.EVENT_BUS.addListener(PlayerEvents::onPlayerSleepInBed);
        NeoForge.EVENT_BUS.addListener(PlayerEvents::onPlayerLogin);
        NeoForge.EVENT_BUS.addListener(PlayerEvents::onPlayerChangedDimension);
        NeoForge.EVENT_BUS.addListener(AaroncosArenaWorldDimension::onArenaLevelTick);
        NeoForge.EVENT_BUS.addListener(WindDirectionHandler::onLevelTick);
        NeoForge.EVENT_BUS.addListener(WindDirectionHandler::onPlayerTick);
        NeoForge.EVENT_BUS.addListener(AaroncosArenaWorldDimension::onPlayerChangedDimension);
        NeoForge.EVENT_BUS.addListener(AaroncosArenaWorldDimension::onPlayerRespawn);
        NeoForge.EVENT_BUS.addListener(AaroncosArenaWorldDimension::onPlayerClone);
        NeoForge.EVENT_BUS.addListener((net.neoforged.neoforge.event.tick.ServerTickEvent.Post event) ->
                AaroncosArenaTeleporter.tickEntryCooldowns());
        NeoForge.EVENT_BUS.addListener(PlayerEvents::onPlayerTick);
        NeoForge.EVENT_BUS.addListener(PlayerEvents::onAdvancementEarned);
        NeoForge.EVENT_BUS.addListener(PlayerEvents::onLivingHurt);
        NeoForge.EVENT_BUS.addListener(PlayerEvents::onLivingDamage);
        NeoForge.EVENT_BUS.addListener(PasterDreamMod::onLivingHurt);
        NeoForge.EVENT_BUS.addListener(PasterDreamMod::onVulnerabilityHurt);
        NeoForge.EVENT_BUS.addListener(PasterDreamMod::onGuardLivingHurt);
        NeoForge.EVENT_BUS.addListener(PasterDreamMod::onRapidReactionFall);
        NeoForge.EVENT_BUS.addListener(PasterDreamMod::onHoeTill);
        NeoForge.EVENT_BUS.addListener(PasterDreamMod::onFrozenEffectExpired);
        NeoForge.EVENT_BUS.addListener(MeltDreamAuraHandler::onPlayerTick);
        NeoForge.EVENT_BUS.addListener(MeltDreamCrystalArmorHandler::onPlayerTick);
        NeoForge.EVENT_BUS.addListener((RegisterCommandsEvent event) -> ModCommands.register(event.getDispatcher()));

        // ---- 静态初始化（不走 DeferredRegister）----
        ModGameRules.init();        // gamerule
        // 网络框架由 ModNetwork 的 @EventBusSubscriber 自行注册（RegisterPayloadHandlersEvent）

        // ---- 配置文件 ----
        modEventBus.addListener(Config::loadBossLimits);
        modContainer.registerConfig(ModConfig.Type.COMMON, Config.SPEC);
        modContainer.registerConfig(ModConfig.Type.CLIENT, PasterDreamClientConfig.SPEC, "PasterDream-Client.toml");
    }

    private void commonSetup(FMLCommonSetupEvent event) {
        event.enqueueWork(() -> {
            DyedreamBoatItem.registerDispenserBehaviors();
            ModFluidContainerRelation.registerFluidContainerRelation();
            ModDreamNotesContentRelation.registerDreamNotesContentRelation();
            ModDreamNotesBookContentRelation.registerDreamNotesBookContentRelation();
            ModDreamNotesBookProgressRelation.registerDreamNotesBookProgressRelation();
            ModBluePrintsContentRelation.registerBluePrintsContentRelation();
            ModCropRelation.registerCropRelation();
            ModEnhanceStoneAttributeRelation.registerModEnhanceStoneAttributeRelation();
            ModShadowDungeonStructureSet.register();
            ModStats.init();
            PotionBottleRegistry.registerDispenserBehavior();
            PotionBottleRegistry.registerAllEffects();
            com.pasterdream.pasterdreammod.world.item.weaponandtoolitem.arrows.ArrowDispenserBehaviors.register();

            // 雪球（塞了石头）：发射器行为
            SnowballPebbleItem.registerDispenserBehavior();

            // 小石子：发射器行为
            PebbleItem.registerDispenserBehavior();
            ProphecyCardItem.registerAllCardEffects();
        });
    }

    // 染梦工具增强：穿戴染梦(染梦合金或融梦水晶)套装时伤害 +50%
    public static void onLivingHurt(LivingIncomingDamageEvent event) {
        if (event.getSource().getEntity() instanceof Player player
                && ProtectedEffects.get(player, ModEffects.DYEDREAM_UP) != null) {
            ItemStack weapon = player.getMainHandItem();
            if (weapon.getItem() instanceof TieredItem tiered
                    && (tiered.getTier() == ModToolTiers.DYEDREAM
                    || tiered.getTier() == ModToolTiers.MELT_DREAM)) {
                event.setAmount(event.getAmount() * 1.5f);
            }
        }
    }

    // 易伤 debuff：每级 +10% 所受伤害
    public static void onVulnerabilityHurt(LivingIncomingDamageEvent event) {
        var effect = ModEffects.VULNERABILITY;
        var instance = event.getEntity().getEffect(effect);
        if (instance != null) {
            int amplifier = instance.getAmplifier();
            event.setAmount(event.getAmount() * (1.0f + 0.1f * (amplifier + 1)));
        }
    }

    // 守护：若受到超过最大生命 30%的伤害，超出部分减少60%（在护甲减伤之前应用）
    public static void onGuardLivingHurt(LivingIncomingDamageEvent event) {
        if (!(event.getEntity() instanceof Player player)) return;
        if (!player.hasEffect(ModEffects.GUARD)) return;

        float maxHealth = player.getMaxHealth();
        float threshold = (float) (maxHealth * Config.HEALTH_PERCENT.get());
        float postDamage = event.getAmount();
        float armor = (float) player.getArmorValue();
        float toughness = (float) player.getAttributeValue(Attributes.ARMOR_TOUGHNESS);

        // 迭代反推护甲减伤前的原始伤害
        float rawDamage = postDamage;
        for (int i = 0; i < 3; i++) {
            float afterArmor = CombatRules.getDamageAfterAbsorb(player, rawDamage, event.getSource(), armor, toughness);
            float armorRatio = rawDamage > 0.001f ? afterArmor / rawDamage : 1.0f;
            if (armorRatio < 0.01f) armorRatio = 0.01f;
            rawDamage = postDamage / armorRatio;
        }

        // 计算护甲之后的其他减伤系数（附魔保护、抗性提升等）
        float postArmorOfRaw = CombatRules.getDamageAfterAbsorb(player, rawDamage, event.getSource(), armor, toughness);
        float otherFactor = postArmorOfRaw > 0.001f ? postDamage / postArmorOfRaw : 1.0f;

        // 对原始伤害应用守护减伤
        if (rawDamage > threshold) {
            float excess = rawDamage - threshold;
            float guardedRaw = (float) (threshold + excess * (1.0 - Config.RESIST_DAMAGE.get()));
            // 重新应用护甲减伤
            float newAfterArmor = CombatRules.getDamageAfterAbsorb(player, guardedRaw, event.getSource(), armor, toughness);
            // 重新应用其他减伤
            float newDamage = newAfterArmor * otherFactor;
            event.setAmount(Math.max(0.0f, newDamage));
        }
    }

    // 高速反射：免疫摔落伤害
    public static void onRapidReactionFall(LivingFallEvent event) {
        if (event.getEntity().hasEffect(ModEffects.RAPID_REACTION)) {
            event.setDistance(0);
            event.setDamageMultiplier(0);
        }
    }

    // 冰冻效果到期后恢复生物 AI
    public static void onFrozenEffectExpired(MobEffectEvent.Expired event) {
        if (event.getEffectInstance() != null
                && event.getEffectInstance().getEffect().value() == ModEffects.FROZEN.get()
                && event.getEntity() instanceof Mob mob
                && !event.getEntity().level().isClientSide) {
            mob.setNoAi(false);
        }
    }

    // 纷争标记被移除（到期/死亡/清除）时，清空所有被强制指定的仇恨，
    // 让怪物立即停止追击与射击，而不是继续朝消失目标的方向攻击。
    @SubscribeEvent
    public void onConflictMarkRemoved(MobEffectEvent.Remove event) {
        clearConflictTargets(event.getEntity(), event.getEffectInstance());
    }
    @SubscribeEvent
    public void onConflictMarkExpired(MobEffectEvent.Expired event) {
        clearConflictTargets(event.getEntity(), event.getEffectInstance());
    }

    private void clearConflictTargets(LivingEntity marked, MobEffectInstance effect) {
        if (effect == null || effect.getEffect().value() != ModEffects.CONFLICT_MARK.get()) return;
        if (marked.level().isClientSide()) return;

        double range = Config.CONFLICT_MARK_RANGE.get() + 32.0;
        for (Mob mob : marked.level().getEntitiesOfClass(Mob.class, marked.getBoundingBox().inflate(range))) {
            if (mob.getTarget() == marked) {
                mob.setTarget(null);
            }
        }
    }

    // 染梦耕地相关
    public static void onHoeTill(BlockEvent.BlockToolModificationEvent event) {
        if (event.getItemAbility() != ItemAbilities.HOE_TILL) return;
        Block block = event.getState().getBlock();
        if (block == ModBlocks.DYEDREAM_GRASS_BLOCK.get() || block == ModBlocks.DYEDREAM_DIRT.get()) {
            event.setFinalState(ModBlocks.DYEDREAM_FARMLAND.get().defaultBlockState());
        }
    }

    @SubscribeEvent
    public void onServerStarting(ServerStartingEvent event) {
        LOGGER.info("PasterDream: Reborn (NeoForge) server starting");
    }
}
