package com.pasterdream.pasterdreammod.world.block.machine.itemcontainer.crate;

import com.pasterdream.pasterdreammod.PasterDreamMod;
import com.pasterdream.pasterdreammod.world.block.machine.itemcontainer.ItemContainerBlock;
import net.minecraft.core.BlockPos;
import net.minecraft.world.level.BlockGetter;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.entity.BlockEntity;
import net.minecraft.world.level.block.entity.BlockEntityTicker;
import net.minecraft.world.level.block.entity.BlockEntityType;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.phys.shapes.CollisionContext;
import net.minecraft.world.phys.shapes.VoxelShape;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.ModList;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.neoforge.event.level.ChunkWatchEvent;

@EventBusSubscriber(modid = PasterDreamMod.MOD_ID)
public abstract class CrateBlock extends ItemContainerBlock
{
    @SubscribeEvent
    public static void onWatch(ChunkWatchEvent.Sent event)
    {
        if (!ModList.get().isLoaded("lootr")) return;
        for (BlockEntity entity : event.getChunk().getBlockEntities().values())
        {
            if (entity instanceof CrateBlockEntity crate) crate.syncAppearance(event.getPlayer());
        }
    }

    public CrateBlock(Properties properties)
    {
        super(properties);
    }

    @Override
    public <T extends BlockEntity> BlockEntityTicker<T> getTicker(Level level, BlockState state, BlockEntityType<T> type)
    {
        if (level.isClientSide()) return null;
        return (lvl, pos, st, blockEntity) ->
        {
            if (blockEntity instanceof CrateBlockEntity crate) CrateBlockEntity.tick(lvl, pos, st, crate);
        };
    }

    public abstract VoxelShape getShape(BlockState state, BlockGetter world, BlockPos pos, CollisionContext context);
}
