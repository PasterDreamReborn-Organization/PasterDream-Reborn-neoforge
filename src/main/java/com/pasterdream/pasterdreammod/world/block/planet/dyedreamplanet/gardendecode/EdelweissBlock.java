package com.pasterdream.pasterdreammod.world.block.planet.dyedreamplanet.gardendecode;

import com.pasterdream.pasterdreammod.Config;
import com.pasterdream.pasterdreammod.init.ModBlocks;
import com.pasterdream.pasterdreammod.init.ModSounds;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Vec3i;
import net.minecraft.core.particles.ParticleTypes;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.sounds.SoundSource;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.ItemInteractionResult;
import net.minecraft.world.effect.MobEffects;
import net.minecraft.world.entity.animal.SnowGolem;
import net.minecraft.world.entity.animal.allay.Allay;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.FlowerBlock;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.phys.AABB;
import net.minecraft.world.phys.BlockHitResult;

public class EdelweissBlock extends FlowerBlock
{
    private static final GenericPattern[] PATTERN =
    {
        new GenericPattern(+5, 0, 0, ModBlocks.SINGULARITY_FERN),
        new GenericPattern(-5, 0, 0, ModBlocks.LINHT_FLOWER),
        new GenericPattern(0, 0, +5, ModBlocks.DYEDREAM_COROLLA_CROP),
        new GenericPattern(0, 0, -5, ModBlocks.DYEDREAM_SAPLING),
    };

    private static final GenericPattern[] DESK =
    {
        new GenericPattern(0, -3, 0, ModBlocks.DYEDREAM_DESK)
    };

    public EdelweissBlock(Properties properties) {
        super(MobEffects.MOVEMENT_SPEED, 0, properties);
    }

    @Override
    protected InteractionResult useWithoutItem(BlockState blockstate, Level world, BlockPos pos, Player entity,
                                  BlockHitResult hit) {
        if (!world.isClientSide()) {
            tryConvert(world, pos);
        }
        return InteractionResult.SUCCESS;
    }

    @Override
    protected ItemInteractionResult useItemOn(ItemStack stack, BlockState blockstate, Level world, BlockPos pos, Player entity,
                                  InteractionHand hand, BlockHitResult hit) {
        if (!world.isClientSide()) {
            tryConvert(world, pos);
        }
        return ItemInteractionResult.sidedSuccess(world.isClientSide);
    }

    private static void tryConvert(Level level, BlockPos blockPosition)
    {
        if(matchesPattern(level, blockPosition))
        {
            //破坏原材料
            for (GenericPattern pattern : PATTERN)
            {
                level.destroyBlock(blockPosition.offset(new Vec3i(pattern.dx(), pattern.dy(), pattern.dz())), false);
            }

            //根据配置决定是否破坏书桌
            if (Config.DESTROY_DESK_ON_EDELWEISS_CONVERSION.get())
            {
                for(GenericPattern desk : DESK)
                {
                    level.destroyBlock(blockPosition.offset(new Vec3i(desk.dx(), desk.dy(), desk.dz())), false);
                }
            }

            //粒子效果
            if (level instanceof ServerLevel serverLevel)
            {
                serverLevel.sendParticles(ParticleTypes.SNOWFLAKE, blockPosition.getX() + 0.5, blockPosition.getY() + 0.5, blockPosition.getZ() + 0.5, 16, 0.5, 0.5, 0.5, 0.05);
                serverLevel.sendParticles(ParticleTypes.ITEM_SNOWBALL, blockPosition.getX() + 0.5, blockPosition.getY() + 0.5, blockPosition.getZ() + 0.5, 16, 0.5, 0.5, 0.5, 0.05);
                serverLevel.sendParticles(ParticleTypes.SNOWFLAKE, blockPosition.getX() + 0.5, blockPosition.getY() + 1, blockPosition.getZ() + 0.5, 64, 2, 1, 2, 0.1);
            }

            //音效
            level.playSound(null, blockPosition, ModSounds.AWAKE.get(), SoundSource.BLOCKS, 1, 1);

            //替换为凛冽雪绒花
            level.setBlock(blockPosition, ModBlocks.NIPPY_EDELWEISS.get().defaultBlockState(), 3);
        }
    }

    private static boolean matchesPattern(Level level, BlockPos blockPosition)
    {
        for (GenericPattern pattern : PATTERN)
        {
            if (!level.getBlockState(blockPosition.offset(new Vec3i(pattern.dx(), pattern.dy(), pattern.dz()))).is(pattern.block().get()))
            {
                return false;
            }
        }

        for (GenericPattern desk : DESK)
        {
            if (!level.getBlockState(blockPosition.offset(new Vec3i(desk.dx(), desk.dy(), desk.dz()))).is(desk.block().get()))
            {
                return false;
            }
        }

        AABB ritualArea = AABB.ofSize(blockPosition.getCenter(), 17, 17, 17);
        return (!level.getEntitiesOfClass(SnowGolem.class, ritualArea, snowGolem -> true).isEmpty()) && (!level.getEntitiesOfClass(Allay.class, ritualArea, allay -> true).isEmpty());
    }

    @Override
    public void neighborChanged(BlockState state, Level level, BlockPos blockPosition, Block block, BlockPos fromPosition, boolean isMoving)
    {
        super.neighborChanged(state, level, blockPosition, block, fromPosition, isMoving);

        if (!level.isClientSide && level.hasNeighborSignal(blockPosition))
        {
            tryConvert(level, blockPosition);
        }
    }
}
