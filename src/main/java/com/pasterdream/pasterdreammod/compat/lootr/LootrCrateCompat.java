package com.pasterdream.pasterdreammod.compat.lootr;

import com.pasterdream.pasterdreammod.world.block.machine.itemcontainer.crate.CrateBlockEntity;
import com.pasterdream.pasterdreammod.world.block.machine.itemcontainer.crate.CrateMenu;
import net.minecraft.core.BlockPos;
import net.minecraft.core.NonNullList;
import net.minecraft.core.registries.Registries;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.ResourceKey;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.Container;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.entity.BlockEntity;
import net.minecraft.world.level.storage.loot.LootTable;
import noobanidus.mods.lootr.common.api.BuiltInLootrTypes;
import noobanidus.mods.lootr.common.api.ILootrType;
import noobanidus.mods.lootr.common.api.LootrAPI;
import noobanidus.mods.lootr.common.api.data.ILootrInfo;
import noobanidus.mods.lootr.common.api.data.ILootrSavedData;
import noobanidus.mods.lootr.common.api.data.LootrBlockType;
import noobanidus.mods.lootr.common.api.data.blockentity.ILootrBlockEntity;
import noobanidus.mods.lootr.common.api.data.inventory.ILootrInventory;
import org.jetbrains.annotations.Nullable;

import java.util.Set;
import java.util.UUID;

/** 仅在检测到 Lootr 后加载，负责在重置版箱子与 Lootr 1.11 之间做适配。 */
public final class LootrCrateCompat
{
    private LootrCrateCompat() {}

    public static boolean eligible(Level level, ResourceLocation table)
    {
        return LootrAPI.isReady()
                && !LootrAPI.isDisabled()
                && !LootrAPI.isDimensionBlocked(level.dimension())
                && !LootrAPI.isLootTableBlacklisted(ResourceKey.create(Registries.LOOT_TABLE, table));
    }

    public static boolean savingStructure()
    {
        return LootrAPI.isReady() && LootrAPI.shouldDiscard();
    }

    public static boolean hasInventory(CrateBlockEntity crate, ServerPlayer player, UUID id)
    {
        CrateAdapter adapter = createAdapter(crate, id);
        if (adapter == null) return false;
        ILootrSavedData data = LootrAPI.getData(adapter);
        return data != null && data.getInventory(player) != null;
    }

    public static Container open(CrateBlockEntity crate, ServerPlayer player, UUID id, ResourceLocation table, long seed)
    {
        if (LootrAPI.isFakePlayer(player) || crate.getLevel() == null) return null;
        CrateAdapter adapter = new CrateAdapter(crate, id, table, seed);
        LootrAPI.INSTANCE.handleProviderOpen(adapter, player, null, true);
        if (player.serverLevel().getBlockEntity(crate.getBlockPos()) != crate) return null;
        ILootrInventory inventory = LootrAPI.getInventory(adapter, player);
        if (inventory != null) crate.syncAppearance(player);
        return inventory;
    }

    public static void tick(CrateBlockEntity crate)
    {
        CrateAdapter adapter = createAdapter(crate);
        if (adapter != null) LootrAPI.handleProviderTick(adapter);
    }

    @Nullable
    private static CrateAdapter createAdapter(CrateBlockEntity crate)
    {
        UUID id = crate.getLootrId();
        ResourceLocation table = crate.getLootTableLocation();
        if (id == null || table == null) return null;
        return new CrateAdapter(crate, id, table, crate.getLootTableSeed());
    }

    private static CrateAdapter createAdapter(CrateBlockEntity crate, UUID id)
    {
        ResourceLocation table = crate.getLootTableLocation();
        if (table == null) return null;
        return new CrateAdapter(crate, id, table, crate.getLootTableSeed());
    }

    private static class CrateAdapter implements ILootrBlockEntity
    {
        private final CrateBlockEntity crate;
        private final UUID id;
        private final ResourceLocation table;
        private final long seed;

        private CrateAdapter(CrateBlockEntity crate, UUID id, ResourceLocation table, long seed)
        {
            this.crate = crate;
            this.id = id;
            this.table = table;
            this.seed = seed;
        }

        @Deprecated
        @Override
        public LootrBlockType getInfoBlockType()
        {
            return null;
        }

        @Override
        public ILootrType getInfoNewType()
        {
            return BuiltInLootrTypes.SIMPLE;
        }

        @Override
        public UUID getInfoUUID()
        {
            return id;
        }

        @Override
        public String getInfoKey()
        {
            return ILootrInfo.generateInfoKey(id);
        }

        @Override
        public boolean hasBeenOpened()
        {
            if (crate.getLevel() instanceof ServerLevel)
            {
                ILootrSavedData data = LootrAPI.getData(this);
                return data != null && data.hasBeenOpened();
            }
            return crate.isOpened();
        }

        @Override
        public boolean isPhysicallyOpen()
        {
            return false;
        }

        @Override
        public BlockPos getInfoPos()
        {
            return crate.getBlockPos();
        }

        @Override
        public Component getInfoDisplayName()
        {
            return crate.getDisplayName();
        }

        @Override
        public ResourceKey<Level> getInfoDimension()
        {
            return crate.getLevel() == null ? Level.OVERWORLD : crate.getLevel().dimension();
        }

        @Override
        public int getInfoContainerSize()
        {
            return crate.getContainerSize();
        }

        @Override
        public NonNullList<ItemStack> getInfoReferenceInventory()
        {
            return null;
        }

        @Override
        public boolean isInfoReferenceInventory()
        {
            return false;
        }

        @Override
        public ResourceKey<LootTable> getInfoLootTable()
        {
            return ResourceKey.create(Registries.LOOT_TABLE, table);
        }

        @Override
        public long getInfoLootSeed()
        {
            return seed;
        }

        @Override
        public Level getInfoLevel()
        {
            return crate.getLevel();
        }

        @Override
        public Set<UUID> getClientOpeners()
        {
            return Set.of();
        }

        @Override
        public boolean isClientOpened()
        {
            return crate.isOpened();
        }

        @Override
        public void setClientOpened(boolean opened)
        {
            crate.setOpened(opened);
        }

        @Override
        public void markChanged()
        {
            crate.setChanged();
        }

        @Override
        public void performUpdate()
        {
            crate.setChanged();
            crate.syncAppearanceToTracking();
        }

        @Override
        public void performUpdate(ServerPlayer player)
        {
            crate.setChanged();
            crate.syncAppearance(player);
        }

        @Override
        public void performRefresh()
        {
            if (crate.getLevel() instanceof ServerLevel serverLevel)
            {
                for (ServerPlayer viewer : serverLevel.players())
                {
                    if (viewer.containerMenu instanceof CrateMenu<?> menu && menu.getBlockEntity() == crate)
                    {
                        viewer.closeContainer();
                    }
                }
            }
            ILootrBlockEntity.super.performRefresh();
            crate.syncAppearanceToTracking();
        }

        @Override
        public boolean canPlayerOpen(ServerPlayer player)
        {
            return crate.getLevel() != null && crate.getLevel().getBlockEntity(crate.getBlockPos()) == crate;
        }

        @Override
        public BlockEntity asBlockEntity()
        {
            return crate;
        }
    }
}
