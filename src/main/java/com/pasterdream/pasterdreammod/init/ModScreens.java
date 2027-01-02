package com.pasterdream.pasterdreammod.init;

import com.pasterdream.pasterdreammod.PasterDreamMod;
import com.pasterdream.pasterdreammod.world.item.debugitem.debugtool.screen.DebugToolItemEditorScreen;
import com.pasterdream.pasterdreammod.world.item.debugitem.debugtool.screen.DebugToolBlockEditorScreen;
import com.pasterdream.pasterdreammod.world.item.debugitem.debugtool.screen.DebugToolEntityEditorScreen;
import com.pasterdream.pasterdreammod.world.item.debugitem.debugtool.screen.ItemHandlerScreen;
import com.pasterdream.pasterdreammod.world.item.debugitem.debugtool.screen.FluidHandlerScreen;
import com.pasterdream.pasterdreammod.world.block.machine.weaponworkshop.craftingtable.WeaponWorkshopCraftingTableScreen;
import com.pasterdream.pasterdreammod.world.block.machine.weaponworkshop.anvil.WeaponWorkshopAnvilScreen;
import com.pasterdream.pasterdreammod.world.block.machine.weaponworkshop.coolerpot.WeaponWorkshopCoolerPotScreen;
import com.pasterdream.pasterdreammod.world.block.machine.weaponworkshop.grindstone.WeaponWorkshopGrindStoneScreen;
import com.pasterdream.pasterdreammod.world.block.machine.weaponworkshop.blastfurnace.WeaponWorkshopBlastFurnaceScreen;
import com.pasterdream.pasterdreammod.world.block.machine.itemcontainer.desk.dyedreamdesk.DyedreamDeskScreen;
import com.pasterdream.pasterdreammod.world.block.machine.itemcontainer.desk.shadowdesk.ShadowDeskScreen;
import com.pasterdream.pasterdreammod.world.block.machine.itemcontainer.desk.windmoordesk.WindMoorDeskScreen;
import com.pasterdream.pasterdreammod.world.block.machine.itemcontainer.crate.picnicbasket.PicnicBasketScreen;
import com.pasterdream.pasterdreammod.world.block.machine.itemcontainer.crate.shadowchest.ShadowChestScreen;
import com.pasterdream.pasterdreammod.world.block.machine.itemcontainer.openedmeltdreamcrystalchest.OpenedMeltDreamCrystalChestScreen;
import com.pasterdream.pasterdreammod.world.block.machine.itemcontainer.crate.windmoorcrate.WindMoorCrateScreen;
import com.pasterdream.pasterdreammod.world.item.containeritem.storagebagitem.LargeStorageBagScreen;
import com.pasterdream.pasterdreammod.world.item.containeritem.storagebagitem.StorageBagScreen;
import com.pasterdream.pasterdreammod.world.item.functionitem.mortar.MortarScreen;
import com.pasterdream.pasterdreammod.world.block.machine.claypan.ClaypanScreen;
import com.pasterdream.pasterdreammod.world.block.machine.researchtable.ResearchTableScreen;
import com.pasterdream.pasterdreammod.world.block.machine.dreamcauldron.DreamCauldronScreen;
import com.pasterdream.pasterdreammod.world.block.machine.dreamaccumulator.DreamAccumulatorScreen;
import com.pasterdream.pasterdreammod.world.block.machine.shadowblastfurnace.ShadowBlastFurnaceScreen;
import com.pasterdream.pasterdreammod.world.block.functionblock.twilightlantern.ShadowSelectEndScreen;
import com.pasterdream.pasterdreammod.world.item.curio.rebirthdreamcrystal.RebirthDreamCrystalScreen;
import net.neoforged.api.distmarker.Dist;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.neoforge.client.event.RegisterMenuScreensEvent;

/**
 * Screen 注册中心（客户端）。
 *
 * <p>对应 Forge 1.20.1 源仓库的 {@code init/ModScreens.java}。
 * NeoForge 用 {@link RegisterMenuScreensEvent} 取代旧版 {@code MenuScreens.register} 直调。
 */
@EventBusSubscriber(modid = PasterDreamMod.MOD_ID, value = Dist.CLIENT)
public final class ModScreens {
    private ModScreens() {
    }

    @SubscribeEvent
    public static void register(RegisterMenuScreensEvent event) {
        event.register(ModMenus.DEBUG_TOOL_ITEM_EDITOR.get(), DebugToolItemEditorScreen::new);
        event.register(ModMenus.DEBUG_TOOL_BLOCK_EDITOR.get(), DebugToolBlockEditorScreen::new);
        event.register(ModMenus.DEBUG_TOOL_ENTITY_EDITOR.get(), DebugToolEntityEditorScreen::new);
        event.register(ModMenus.ITEM_HANDLER.get(), ItemHandlerScreen::new);
        event.register(ModMenus.FLUID_HANDLER.get(), FluidHandlerScreen::new);
        event.register(ModMenus.WEAPON_WORKSHOP_CRAFTING_TABLE.get(), WeaponWorkshopCraftingTableScreen::new);
        event.register(ModMenus.WEAPON_WORKSHOP_ANVIL.get(), WeaponWorkshopAnvilScreen::new);
        event.register(ModMenus.WEAPON_WORKSHOP_COOLER_POT.get(), WeaponWorkshopCoolerPotScreen::new);
        event.register(ModMenus.WEAPON_WORKSHOP_GRIND_STONE.get(), WeaponWorkshopGrindStoneScreen::new);
        event.register(ModMenus.WEAPON_WORKSHOP_BLAST_FURNACE.get(), WeaponWorkshopBlastFurnaceScreen::new);
        event.register(ModMenus.DYEDREAM_DESK.get(), DyedreamDeskScreen::new);
        event.register(ModMenus.SHADOW_DESK.get(), ShadowDeskScreen::new);
        event.register(ModMenus.WIND_MOOR_DESK.get(), WindMoorDeskScreen::new);
        event.register(ModMenus.PICNIC_BASKET.get(), PicnicBasketScreen::new);
        event.register(ModMenus.SHADOW_CHEST.get(), ShadowChestScreen::new);
        event.register(ModMenus.OPENED_MELT_DREAM_CRYSTAL_CHEST.get(), OpenedMeltDreamCrystalChestScreen::new);
        event.register(ModMenus.WIND_MOOR_CRATE.get(), WindMoorCrateScreen::new);
        event.register(ModMenus.STORAGE_BAG.get(), StorageBagScreen::new);
        event.register(ModMenus.MORTAR.get(), MortarScreen::new);
        event.register(ModMenus.LARGE_STORAGE_BAG.get(), LargeStorageBagScreen::new);
        event.register(ModMenus.CLAYPAN.get(), ClaypanScreen::new);
        event.register(ModMenus.RESEARCH_TABLE.get(), ResearchTableScreen::new);
        event.register(ModMenus.DREAM_CAULDRON.get(), DreamCauldronScreen::new);
        event.register(ModMenus.DREAM_ACCUMULATOR.get(), DreamAccumulatorScreen::new);
        event.register(ModMenus.SHADOW_BLAST_FURNACE.get(), ShadowBlastFurnaceScreen::new);
        event.register(ModMenus.SHADOW_SELECT_END.get(), ShadowSelectEndScreen::new);
        event.register(ModMenus.REBIRTH_DREAM_CRYSTAL.get(), RebirthDreamCrystalScreen::new);
    }
}
