package com.pasterdream.pasterdreammod.world.block.machine.weaponworkshop.blastfurnace;

import com.mojang.serialization.MapCodec;
import com.pasterdream.pasterdreammod.helper.multiblockproperties.MultiBlockProperties;
import com.pasterdream.pasterdreammod.helper.multiblockproperties._2x4x2Part;
import com.pasterdream.pasterdreammod.helper.multiblockproperties.calculatemainposition._2x4x2_CalculatePartPosition;
import com.pasterdream.pasterdreammod.helper.multiblockproperties.voxelshapecalculator.SingleFloorVoxelShapeCalculator;
import com.pasterdream.pasterdreammod.world.block.blockhelper.horizontaldirectionalblock.blockentity.HorizontalDirectionalBlockBenchBaseEntityBlock;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.ItemInteractionResult;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.BlockGetter;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.entity.BlockEntity;
import net.minecraft.world.level.block.entity.BlockEntityTicker;
import net.minecraft.world.level.block.entity.BlockEntityType;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.block.state.StateDefinition;
import net.minecraft.world.level.block.state.properties.EnumProperty;
import net.minecraft.world.phys.BlockHitResult;
import net.minecraft.world.phys.shapes.CollisionContext;
import net.minecraft.world.phys.shapes.VoxelShape;
import org.jetbrains.annotations.Nullable;

import java.util.List;

import static net.minecraft.world.Containers.dropItemStack;

public class WeaponWorkshopBlastFurnaceBlock extends HorizontalDirectionalBlockBenchBaseEntityBlock
{
    public static final EnumProperty<_2x4x2Part> PART = MultiBlockProperties._2x4x2PART;
    public static List<List<List<VoxelShape>>> Floor0ListListListVoxelShape = SingleFloorVoxelShapeCalculator.calculateAllDirectionSingleFloorVoxelShapeFromEastVoxelShape(1 / 16.0 ,0, 1 / 16.0, 32 / 16.0, 16 / 16.0, 31 / 16.0);
    public static List<List<List<VoxelShape>>> Floor1ListListListVoxelShape = SingleFloorVoxelShapeCalculator.calculateAllDirectionSingleFloorVoxelShapeFromEastVoxelShape(3 / 16.0 ,0, 2 / 16.0, 22 / 16.0, 16 / 16.0, 30 / 16.0);
    public static List<List<List<VoxelShape>>> Floor2ListListListVoxelShape = SingleFloorVoxelShapeCalculator.calculateAllDirectionSingleFloorVoxelShapeFromEastVoxelShape(6 / 16.0 ,0, 9 / 16.0, 18 / 16.0, 16 / 16.0, 23 / 16.0);
    public static List<List<List<VoxelShape>>> Floor3ListListListVoxelShape = SingleFloorVoxelShapeCalculator.calculateAllDirectionSingleFloorVoxelShapeFromEastVoxelShape(4 / 16.0 ,0, 8 / 16.0, 20 / 16.0, 7 / 16.0, 24 / 16.0);

    public WeaponWorkshopBlastFurnaceBlock(Properties properties)
    {
        super(properties);
        this.registerDefaultState(this.stateDefinition.any().setValue(FACING, Direction.NORTH).setValue(PART, _2x4x2Part.MAIN));
    }

    @Override
    protected MapCodec<WeaponWorkshopBlastFurnaceBlock> codec()
    {
        return simpleCodec(WeaponWorkshopBlastFurnaceBlock::new);
    }

    @Nullable
    @Override
    public BlockEntity newBlockEntity(BlockPos blockPosition, BlockState blockState)
    {
        if(blockState.getValue(PART) == _2x4x2Part.MAIN)
        {
            return new WeaponWorkshopBlastFurnaceBlockEntity(blockPosition, blockState);
        }
            else
            {
                return new WeaponWorkshopBlastFurnaceAddonBlockEntity(blockPosition, blockState);
            }
    }

    @Override
    public VoxelShape getShape(BlockState blockState, BlockGetter world, BlockPos pos, CollisionContext context)
    {
        Direction facing = blockState.getValue(FACING);
        VoxelShape shape = null;

        switch (blockState.getValue(PART))
        {
            case MAIN ->
            {
                switch (facing)
                {
                    case EAST  -> shape = Floor0ListListListVoxelShape.get(1).get(1).get(0);
                    case SOUTH -> shape = Floor0ListListListVoxelShape.get(1).get(1).get(1);
                    case WEST  -> shape = Floor0ListListListVoxelShape.get(1).get(1).get(2);
                    case NORTH -> shape = Floor0ListListListVoxelShape.get(1).get(1).get(3);
                    default    -> shape = box(0, 0, 0, 16, 16, 16);
                }
            }
            case ADDON_0_0_1 ->
            {
                switch (facing)
                {
                    case EAST  -> shape = Floor0ListListListVoxelShape.get(0).get(1).get(0);
                    case SOUTH -> shape = Floor0ListListListVoxelShape.get(0).get(1).get(1);
                    case WEST  -> shape = Floor0ListListListVoxelShape.get(0).get(1).get(2);
                    case NORTH -> shape = Floor0ListListListVoxelShape.get(0).get(1).get(3);
                    default    -> shape = box(0, 0, 0, 16, 16, 16);
                }
            }
            case ADDON_1_0_0 ->
            {
                switch (facing)
                {
                    case EAST  -> shape = Floor0ListListListVoxelShape.get(1).get(0).get(0);
                    case SOUTH -> shape = Floor0ListListListVoxelShape.get(1).get(0).get(1);
                    case WEST  -> shape = Floor0ListListListVoxelShape.get(1).get(0).get(2);
                    case NORTH -> shape = Floor0ListListListVoxelShape.get(1).get(0).get(3);
                    default    -> shape = box(0, 0, 0, 16, 16, 16);
                }
            }
            case ADDON_1_0_1 ->
            {
                switch (facing)
                {
                    case EAST  -> shape = Floor0ListListListVoxelShape.get(0).get(0).get(0);
                    case SOUTH -> shape = Floor0ListListListVoxelShape.get(0).get(0).get(1);
                    case WEST  -> shape = Floor0ListListListVoxelShape.get(0).get(0).get(2);
                    case NORTH -> shape = Floor0ListListListVoxelShape.get(0).get(0).get(3);
                    default    -> shape = box(0, 0, 0, 16, 16, 16);
                }
            }
            case ADDON_0_1_0 ->
            {
                switch (facing)
                {
                    case EAST  -> shape = Floor1ListListListVoxelShape.get(1).get(1).get(0);
                    case SOUTH -> shape = Floor1ListListListVoxelShape.get(1).get(1).get(1);
                    case WEST  -> shape = Floor1ListListListVoxelShape.get(1).get(1).get(2);
                    case NORTH -> shape = Floor1ListListListVoxelShape.get(1).get(1).get(3);
                    default    -> shape = box(0, 0, 0, 16, 16, 16);
                }
            }
            case ADDON_0_1_1 ->
            {
                switch (facing)
                {
                    case EAST  -> shape = Floor1ListListListVoxelShape.get(0).get(1).get(0);
                    case SOUTH -> shape = Floor1ListListListVoxelShape.get(0).get(1).get(1);
                    case WEST  -> shape = Floor1ListListListVoxelShape.get(0).get(1).get(2);
                    case NORTH -> shape = Floor1ListListListVoxelShape.get(0).get(1).get(3);
                    default    -> shape = box(0, 0, 0, 16, 16, 16);
                }
            }
            case ADDON_1_1_0 ->
            {
                switch (facing)
                {
                    case EAST  -> shape = Floor1ListListListVoxelShape.get(1).get(0).get(0);
                    case SOUTH -> shape = Floor1ListListListVoxelShape.get(1).get(0).get(1);
                    case WEST  -> shape = Floor1ListListListVoxelShape.get(1).get(0).get(2);
                    case NORTH -> shape = Floor1ListListListVoxelShape.get(1).get(0).get(3);
                    default    -> shape = box(0, 0, 0, 16, 16, 16);
                }
            }
            case ADDON_1_1_1 ->
            {
                switch (facing)
                {
                    case EAST  -> shape = Floor1ListListListVoxelShape.get(0).get(0).get(0);
                    case SOUTH -> shape = Floor1ListListListVoxelShape.get(0).get(0).get(1);
                    case WEST  -> shape = Floor1ListListListVoxelShape.get(0).get(0).get(2);
                    case NORTH -> shape = Floor1ListListListVoxelShape.get(0).get(0).get(3);
                    default    -> shape = box(0, 0, 0, 16, 16, 16);
                }
            }
            case ADDON_0_2_0 ->
            {
                switch (facing)
                {
                    case EAST  -> shape = Floor2ListListListVoxelShape.get(1).get(1).get(0);
                    case SOUTH -> shape = Floor2ListListListVoxelShape.get(1).get(1).get(1);
                    case WEST  -> shape = Floor2ListListListVoxelShape.get(1).get(1).get(2);
                    case NORTH -> shape = Floor2ListListListVoxelShape.get(1).get(1).get(3);
                    default    -> shape = box(0, 0, 0, 16, 16, 16);
                }
            }
            case ADDON_0_2_1 ->
            {
                switch (facing)
                {
                    case EAST  -> shape = Floor2ListListListVoxelShape.get(0).get(1).get(0);
                    case SOUTH -> shape = Floor2ListListListVoxelShape.get(0).get(1).get(1);
                    case WEST  -> shape = Floor2ListListListVoxelShape.get(0).get(1).get(2);
                    case NORTH -> shape = Floor2ListListListVoxelShape.get(0).get(1).get(3);
                    default    -> shape = box(0, 0, 0, 16, 16, 16);
                }
            }
            case ADDON_1_2_0 ->
            {
                switch (facing)
                {
                    case EAST  -> shape = Floor2ListListListVoxelShape.get(1).get(0).get(0);
                    case SOUTH -> shape = Floor2ListListListVoxelShape.get(1).get(0).get(1);
                    case WEST  -> shape = Floor2ListListListVoxelShape.get(1).get(0).get(2);
                    case NORTH -> shape = Floor2ListListListVoxelShape.get(1).get(0).get(3);
                    default    -> shape = box(0, 0, 0, 16, 16, 16);
                }
            }
            case ADDON_1_2_1 ->
            {
                switch (facing)
                {
                    case EAST  -> shape = Floor2ListListListVoxelShape.get(0).get(0).get(0);
                    case SOUTH -> shape = Floor2ListListListVoxelShape.get(0).get(0).get(1);
                    case WEST  -> shape = Floor2ListListListVoxelShape.get(0).get(0).get(2);
                    case NORTH -> shape = Floor2ListListListVoxelShape.get(0).get(0).get(3);
                    default    -> shape = box(0, 0, 0, 16, 16, 16);
                }
            }
            case ADDON_0_3_0 ->
            {
                switch (facing)
                {
                    case EAST  -> shape = Floor3ListListListVoxelShape.get(1).get(1).get(0);
                    case SOUTH -> shape = Floor3ListListListVoxelShape.get(1).get(1).get(1);
                    case WEST  -> shape = Floor3ListListListVoxelShape.get(1).get(1).get(2);
                    case NORTH -> shape = Floor3ListListListVoxelShape.get(1).get(1).get(3);
                    default    -> shape = box(0, 0, 0, 16, 16, 16);
                }
            }
            case ADDON_0_3_1 ->
            {
                switch (facing)
                {
                    case EAST  -> shape = Floor3ListListListVoxelShape.get(0).get(1).get(0);
                    case SOUTH -> shape = Floor3ListListListVoxelShape.get(0).get(1).get(1);
                    case WEST  -> shape = Floor3ListListListVoxelShape.get(0).get(1).get(2);
                    case NORTH -> shape = Floor3ListListListVoxelShape.get(0).get(1).get(3);
                    default    -> shape = box(0, 0, 0, 16, 16, 16);
                }
            }
            case ADDON_1_3_0 ->
            {
                switch (facing)
                {
                    case EAST  -> shape = Floor3ListListListVoxelShape.get(1).get(0).get(0);
                    case SOUTH -> shape = Floor3ListListListVoxelShape.get(1).get(0).get(1);
                    case WEST  -> shape = Floor3ListListListVoxelShape.get(1).get(0).get(2);
                    case NORTH -> shape = Floor3ListListListVoxelShape.get(1).get(0).get(3);
                    default    -> shape = box(0, 0, 0, 16, 16, 16);
                }
            }
            case ADDON_1_3_1 ->
            {
                switch (facing)
                {
                    case EAST  -> shape = Floor3ListListListVoxelShape.get(0).get(0).get(0);
                    case SOUTH -> shape = Floor3ListListListVoxelShape.get(0).get(0).get(1);
                    case WEST  -> shape = Floor3ListListListVoxelShape.get(0).get(0).get(2);
                    case NORTH -> shape = Floor3ListListListVoxelShape.get(0).get(0).get(3);
                    default    -> shape = box(0, 0, 0, 16, 16, 16);
                }
            }
        }

        return shape;
    }

    @Nullable
    @Override
    public <T extends BlockEntity> BlockEntityTicker<T> getTicker(Level level, BlockState blockState, BlockEntityType<T> type)
    {
        return null;
    }

    @Override
    protected void createBlockStateDefinition(StateDefinition.Builder<Block, BlockState> builder)
    {
        super.createBlockStateDefinition(builder);
        builder.add(PART);
    }

    @Override
    protected InteractionResult useWithoutItem(BlockState blockState, Level level, BlockPos blockPosition, Player player, BlockHitResult blockHitResult)
    {
        openMenu(level, blockPosition, blockState, player);
        return InteractionResult.SUCCESS;
    }

    @Override
    protected ItemInteractionResult useItemOn(ItemStack stack, BlockState blockState, Level level, BlockPos blockPosition, Player player, InteractionHand interactionHand, BlockHitResult blockHitResult)
    {
        openMenu(level, blockPosition, blockState, player);
        return ItemInteractionResult.SUCCESS;
    }

    private static void openMenu(Level level, BlockPos blockPosition, BlockState blockState, Player player)
    {
        if (!level.isClientSide)
        {
            _2x4x2Part part = blockState.getValue(PART);
            BlockPos targetPosition = blockPosition;

            if(part != _2x4x2Part.MAIN)
            {
                targetPosition = _2x4x2_CalculatePartPosition.getMainPosFromAddon(blockPosition, blockState.getValue(WeaponWorkshopBlastFurnaceBlock.FACING), blockState.getValue(WeaponWorkshopBlastFurnaceBlock.PART));
            }

            BlockEntity blockEntity = level.getBlockEntity(targetPosition);
            if (blockEntity instanceof WeaponWorkshopBlastFurnaceBlockEntity weaponWorkshopBlastFurnace)
            {
                final BlockPos finalTargetPosition = targetPosition;
                ((ServerPlayer) player).openMenu(weaponWorkshopBlastFurnace, buf -> buf.writeBlockPos(finalTargetPosition));
            }

        }
    }

    @Override
    public void onRemove(BlockState blockState, Level level, BlockPos blockPosition, BlockState newState, boolean movedByPiston)
    {
        if (!blockState.is(newState.getBlock()))
        {
            Direction facing = blockState.getValue(FACING);
            _2x4x2Part part = blockState.getValue(PART);

            if (part == _2x4x2Part.MAIN)
            {
                BlockEntity blockEntity = level.getBlockEntity(blockPosition);
                if(blockEntity instanceof WeaponWorkshopBlastFurnaceBlockEntity weaponWorkshopBlastFurnace)
                {
                    for (int i = 0; i < 3; i++)
                    {
                        dropItemStack(level, blockPosition.getX() + 0.5, blockPosition.getY() + 0.5, blockPosition.getZ() + 0.5, weaponWorkshopBlastFurnace.getItemHandler().getStackInSlot(i));
                    }
                    level.removeBlockEntity(blockPosition);
                    level.updateNeighbourForOutputSignal(blockPosition, this);
                }

                for (_2x4x2Part eachPart : _2x4x2Part.values())
                {
                    if (eachPart != _2x4x2Part.MAIN)
                    {
                        BlockPos partPosition = _2x4x2_CalculatePartPosition.getPartPos(blockPosition, facing, eachPart);
                        BlockState partState = level.getBlockState(partPosition);
                        if (partState.is(this) && partState.getValue(PART) == eachPart && partState.getValue(FACING) == facing)
                        {
                            level.destroyBlock(partPosition, false);
                            level.removeBlockEntity(partPosition);
                        }
                    }
                }
            }
            else
            {
                level.removeBlockEntity(blockPosition);
                BlockPos mainPosition = _2x4x2_CalculatePartPosition.getMainPosFromAddon(blockPosition, facing, blockState.getValue(WeaponWorkshopBlastFurnaceBlock.PART));
                BlockState mainState = level.getBlockState(mainPosition);
                if (mainState.is(this) && mainState.getValue(PART) == _2x4x2Part.MAIN && mainState.getValue(FACING) == facing)
                {
                    level.destroyBlock(mainPosition, false);
                }
            }
            super.onRemove(blockState, level, blockPosition, newState, movedByPiston);
        }
    }

    @Override
    public void setPlacedBy(Level level, BlockPos BlockPosition, BlockState blockState, @Nullable LivingEntity placer, ItemStack itemStack)
    {
        Direction facing = blockState.getValue(FACING);

        if (!level.isClientSide)
        {
            super.setPlacedBy(level, BlockPosition, blockState, placer, itemStack);
            for (_2x4x2Part part : _2x4x2Part.values())
            {
                if (part != _2x4x2Part.MAIN)
                {
                    BlockPos partPosition = _2x4x2_CalculatePartPosition.getPartPos(BlockPosition, facing, part);
                    level.setBlock(partPosition, this.defaultBlockState().setValue(PART, part).setValue(FACING, facing), 3);
                    level.updateNeighborsAt(partPosition, this);
                }
            }
        }
    }
}
