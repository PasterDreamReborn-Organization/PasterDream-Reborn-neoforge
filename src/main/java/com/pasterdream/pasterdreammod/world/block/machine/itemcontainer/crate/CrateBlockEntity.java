package com.pasterdream.pasterdreammod.world.block.machine.itemcontainer.crate;

import com.pasterdream.pasterdreammod.compat.lootr.LootrCrateCompat;
import com.pasterdream.pasterdreammod.world.block.machine.itemcontainer.ItemContainerBlockEntity;
import net.minecraft.core.BlockPos;
import net.minecraft.core.HolderLookup;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.network.Connection;
import net.minecraft.network.protocol.game.ClientboundBlockEntityDataPacket;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.Container;
import net.minecraft.world.entity.player.Inventory;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.inventory.AbstractContainerMenu;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.ChunkPos;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.entity.BlockEntityType;
import net.minecraft.world.level.block.state.BlockState;
import net.neoforged.fml.ModList;
import net.neoforged.neoforge.items.IItemHandler;
import net.neoforged.neoforge.items.wrapper.InvWrapper;
import org.jetbrains.annotations.Nullable;

import java.util.UUID;

public abstract class CrateBlockEntity extends ItemContainerBlockEntity implements Container
{
    public CrateBlockEntity(BlockEntityType<?> type, BlockPos blockPosition, BlockState state, String nameKey)
    {
        super(type, blockPosition, state, nameKey);
    }

    @Override
    public int setItemStackHandlerSize()
    {
        return 15;
    }

    private static final String LOOTR_ID = "PasterDreamLootrId";
    private UUID lootId;
    private boolean personal;
    private boolean opened;

    public boolean isPersonal()
    {
        if (level == null || level.isClientSide) return personal;
        return lootTable != null && ModList.get().isLoaded("lootr")
                && (lootId != null || LootrCrateCompat.eligible(level, lootTable));
    }

    public boolean isOpened()
    {
        return opened;
    }

    public void setOpened(boolean opened)
    {
        this.opened = opened;
    }

    public UUID getLootrId()
    {
        return lootId;
    }

    public ResourceLocation getLootTableLocation()
    {
        return lootTable;
    }

    public long getLootTableSeed()
    {
        return lootTableSeed;
    }

    public static void tick(Level level, BlockPos pos, BlockState state, CrateBlockEntity crate)
    {
        if (!level.isClientSide && ModList.get().isLoaded("lootr"))
        {
            LootrCrateCompat.tick(crate);
        }
    }

    @Override
    public void unpackLootTable(Player player)
    {
        if (!isPersonal()) super.unpackLootTable(player);
    }

    @Override
    public final AbstractContainerMenu createMenu(int id, Inventory inventory, Player player)
    {
        if (!isPersonal()) return createCrateMenu(id, inventory, getItemHandler());
        if (!(player instanceof ServerPlayer serverPlayer) || player.isSpectator()) return null;
        if (lootId == null)
        {
            lootId = UUID.randomUUID();
            setChanged();
        }
        Container contents = LootrCrateCompat.open(this, serverPlayer, lootId, lootTable, lootTableSeed);
        return contents == null ? null : createCrateMenu(id, inventory, new InvWrapper(contents));
    }

    protected abstract AbstractContainerMenu createCrateMenu(int id, Inventory inventory, IItemHandler handler);

    @Override
    protected void loadAdditional(CompoundTag tag, HolderLookup.Provider registries)
    {
        super.loadAdditional(tag, registries);
        lootId = tag.hasUUID(LOOTR_ID) ? tag.getUUID(LOOTR_ID) : null;
    }

    @Override
    protected void saveAdditional(CompoundTag tag, HolderLookup.Provider registries)
    {
        super.saveAdditional(tag, registries);
        if (lootId != null && lootTable != null && (!ModList.get().isLoaded("lootr") || !LootrCrateCompat.savingStructure()))
        {
            tag.putUUID(LOOTR_ID, lootId);
        }
    }

    @Override
    public void setLootTable(ResourceLocation table, long seed)
    {
        lootId = null;
        super.setLootTable(table, seed);
    }

    // 区块同步只发送外观标记，个人开启状态在追踪区块和开箱时单独发送。
    @Override
    public CompoundTag getUpdateTag(HolderLookup.Provider registries)
    {
        CompoundTag tag = new CompoundTag();
        if (isPersonal()) tag.putBoolean("Personal", true);
        return tag;
    }

    @Override
    public void handleUpdateTag(CompoundTag tag, HolderLookup.Provider registries)
    {
        personal = tag.getBoolean("Personal");
        opened = tag.getBoolean("Opened");
    }

    @Override
    public ClientboundBlockEntityDataPacket getUpdatePacket()
    {
        return lootId == null && isPersonal() ? ClientboundBlockEntityDataPacket.create(this) : null;
    }

    @Override
    public void onDataPacket(Connection connection, ClientboundBlockEntityDataPacket packet, HolderLookup.Provider registries)
    {
        CompoundTag tag = packet.getTag();
        if (tag != null) handleUpdateTag(tag, registries);
    }

    public void syncAppearance(ServerPlayer player)
    {
        if (lootId == null || !isPersonal()) return;
        CompoundTag tag = getUpdateTag(player.serverLevel().registryAccess());
        tag.putBoolean("Opened", LootrCrateCompat.hasInventory(this, player, lootId));
        player.connection.send(ClientboundBlockEntityDataPacket.create(this, (blockEntity, registries) -> tag));
    }

    public void syncAppearanceToTracking()
    {
        if (!(level instanceof ServerLevel serverLevel) || lootId == null || !isPersonal()) return;
        for (ServerPlayer player : serverLevel.getChunkSource().chunkMap.getPlayers(new ChunkPos(worldPosition), false))
        {
            syncAppearance(player);
        }
    }

    @Nullable
    public IItemHandler getAutomationHandler()
    {
        return isPersonal() ? null : getItemHandler();
    }

    @Override
    public int getContainerSize()
    {
        return setItemStackHandlerSize();
    }

    @Override
    public boolean isEmpty()
    {
        for (int i = 0; i < getContainerSize(); i++)
        {
            if (!getItem(i).isEmpty()) return false;
        }
        return true;
    }

    @Override
    public ItemStack getItem(int index)
    {
        return isPersonal() ? ItemStack.EMPTY : getItemHandler().getStackInSlot(index);
    }

    @Override
    public ItemStack removeItem(int index, int count)
    {
        if (isPersonal()) return ItemStack.EMPTY;
        ItemStack stack = getItemHandler().extractItem(index, count, false);
        if (!stack.isEmpty()) setChanged();
        return stack;
    }

    @Override
    public ItemStack removeItemNoUpdate(int index)
    {
        ItemStack stack = getItem(index);
        if (!stack.isEmpty()) getItemHandler().setStackInSlot(index, ItemStack.EMPTY);
        return stack;
    }

    @Override
    public boolean canPlaceItem(int index, ItemStack stack)
    {
        return !isPersonal();
    }

    @Override
    public void setItem(int index, ItemStack stack)
    {
        if (isPersonal()) return;
        getItemHandler().setStackInSlot(index, stack);
        setChanged();
    }

    @Override
    public void clearContent()
    {
        for (int i = 0; i < getContainerSize(); i++) setItem(i, ItemStack.EMPTY);
    }

    @Override
    public boolean stillValid(Player player)
    {
        return Container.stillValidBlockEntity(this, player);
    }
}
