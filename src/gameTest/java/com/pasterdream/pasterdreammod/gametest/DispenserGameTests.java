package com.pasterdream.pasterdreammod.gametest;

import com.pasterdream.pasterdreammod.PasterDreamMod;
import com.pasterdream.pasterdreammod.init.ModItems;
import com.pasterdream.pasterdreammod.world.entity.PebbleProjectile;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.gametest.framework.GameTest;
import net.minecraft.gametest.framework.GameTestHelper;
import net.minecraft.world.entity.projectile.Projectile;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.ProjectileItem;
import net.minecraft.world.phys.Vec3;
import net.neoforged.neoforge.gametest.GameTestHolder;
import net.neoforged.neoforge.gametest.PrefixGameTestTemplate;

@GameTestHolder(PasterDreamMod.MOD_ID)
@PrefixGameTestTemplate(false)
public class DispenserGameTests
{
    @GameTest(template = "empty")
    public static void pebblesDispenseAsProjectiles(GameTestHelper helper)
    {
        assertDispenseProjectile(helper, ModItems.PEBBLE.toStack(), "小石子");
        assertDispenseProjectile(helper, ModItems.SNOWBALL_PEBBLE.toStack(), "雪球（塞了石头）");
        helper.succeed();
    }

    private static void assertDispenseProjectile(GameTestHelper helper, ItemStack stack, String name)
    {
        if (!(stack.getItem() instanceof ProjectileItem projectileItem))
        {
            helper.fail(name + "应实现 ProjectileItem，否则发射器不会发射");
            return;
        }

        BlockPos pos = helper.absolutePos(new BlockPos(1, 1, 1));
        Projectile projectile = projectileItem.asProjectile(helper.getLevel(), Vec3.atCenterOf(pos), stack, Direction.UP);
        helper.assertTrue(projectile instanceof PebbleProjectile, name + "的发射器投射物应为小石子投射物");
        helper.assertTrue(projectile.level() == helper.getLevel(), name + "的投射物应生成在发射器所在世界");
        helper.assertTrue(projectile.getX() == pos.getX() + 0.5 && projectile.getZ() == pos.getZ() + 0.5,
                name + "的投射物应从发射器位置射出");
    }
}
