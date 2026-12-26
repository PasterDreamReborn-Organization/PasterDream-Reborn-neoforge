package com.pasterdream.pasterdreammod.world.block.machine.itemcontainer.crate.shadowchest;

import com.pasterdream.pasterdreammod.PasterDreamMod;
import com.pasterdream.pasterdreammod.init.ModBlockEntities;
import com.pasterdream.pasterdreammod.world.block.machine.itemcontainer.crate.CrateBlockEntity;
import net.minecraft.core.BlockPos;
import net.minecraft.world.entity.player.Inventory;
import net.minecraft.world.inventory.AbstractContainerMenu;
import net.minecraft.world.level.block.state.BlockState;
import net.neoforged.neoforge.items.IItemHandler;
import software.bernie.geckolib.animatable.GeoBlockEntity;
import software.bernie.geckolib.animatable.instance.AnimatableInstanceCache;
import software.bernie.geckolib.animation.AnimatableManager;
import software.bernie.geckolib.animation.AnimationController;
import software.bernie.geckolib.animation.PlayState;
import software.bernie.geckolib.util.GeckoLibUtil;

public class ShadowChestBlockEntity extends CrateBlockEntity implements GeoBlockEntity
{
    private final AnimatableInstanceCache cache = GeckoLibUtil.createInstanceCache(this);

    public ShadowChestBlockEntity(BlockPos pos, BlockState state)
    {
        super(ModBlockEntities.SHADOW_CHEST.get(), pos, state, "block." + PasterDreamMod.MOD_ID + ".shadow_chest");
    }

    @Override
    protected AbstractContainerMenu createCrateMenu(int id, Inventory inv, IItemHandler handler)
    {
        return new ShadowChestMenu(id, inv, this, handler);
    }

    @Override
    public AnimatableInstanceCache getAnimatableInstanceCache()
    {
        return this.cache;
    }

    @Override
    public void registerControllers(AnimatableManager.ControllerRegistrar controllers)
    {
        controllers.add(new AnimationController<>(this, "state", 0, event -> PlayState.STOP));
    }
}
