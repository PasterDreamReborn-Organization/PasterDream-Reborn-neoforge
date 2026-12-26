package com.pasterdream.pasterdreammod.gametest;

import com.mojang.authlib.GameProfile;
import com.pasterdream.pasterdreammod.PasterDreamMod;
import com.pasterdream.pasterdreammod.capability.meltdreamenergy.MeltDreamEnergyHelper;
import com.pasterdream.pasterdreammod.helper.potionhelper.GenericMobEffect;
import com.pasterdream.pasterdreammod.helper.potionhelper.PotionHelper;
import com.pasterdream.pasterdreammod.init.ModAttributes;
import com.pasterdream.pasterdreammod.init.ModFluids;
import com.pasterdream.pasterdreammod.init.ModItems;
import com.pasterdream.pasterdreammod.world.item.fluidcontainer.elixirbottle.ElixirBottleItem;
import com.pasterdream.pasterdreammod.world.item.fluidcontainer.elixirbottle.ElixirBottleWithFluidNBTBuilder;
import net.minecraft.gametest.framework.GameTest;
import net.minecraft.gametest.framework.GameTestHelper;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.effect.MobEffects;
import net.minecraft.world.entity.ai.attributes.Attributes;
import net.minecraft.world.item.ItemStack;
import net.neoforged.neoforge.capabilities.Capabilities;
import net.neoforged.neoforge.common.util.FakePlayer;
import net.neoforged.neoforge.fluids.FluidStack;
import net.neoforged.neoforge.fluids.capability.IFluidHandler.FluidAction;
import net.neoforged.neoforge.gametest.GameTestHolder;
import net.neoforged.neoforge.gametest.PrefixGameTestTemplate;

import java.util.List;
import java.util.UUID;

@GameTestHolder(PasterDreamMod.MOD_ID)
@PrefixGameTestTemplate(false)
public class ElixirBottleGameTests
{
    @GameTest(template = "empty")
    public static void bottleStoresAndDrinksFluid(GameTestHelper helper)
    {
        ItemStack bottle = ModItems.ELIXIR_BOTTLE.toStack();
        var handler = bottle.getCapability(Capabilities.FluidHandler.ITEM);
        helper.assertTrue(handler != null && handler.getTankCapacity(0) == 1000, "灵药瓶容量应为 1000 mB");
        helper.assertTrue(handler.fill(new FluidStack(ModFluids.MELT_DREAM_LIQUID.get(), 1200), FluidAction.EXECUTE) == 1000,
                "灵药瓶应限制填充量");
        helper.assertTrue(ElixirBottleItem.getElixirBottleFluidStack(bottle).getAmount() == 1000,
                "瓶内流体应写入物品组件");
        helper.assertTrue(handler.drain(250, FluidAction.EXECUTE).getAmount() == 250,
                "灵药瓶应支持部分排液");
        helper.assertTrue(ElixirBottleWithFluidNBTBuilder.builder(new FluidStack(ModFluids.RAGE_ELIXIR.get(), 500))
                .getCapability(Capabilities.FluidHandler.ITEM).getFluidInTank(0).getAmount() == 500,
                "瓶内流体构建器应保留数量");

        FakePlayer player = new FakePlayer(helper.getLevel(), new GameProfile(UUID.randomUUID(), "elixir-fluid"));
        MeltDreamEnergyHelper.setPlayerMaxMeltDreamEnergyAndSync(player, 100);
        MeltDreamEnergyHelper.setPlayerMeltDreamEnergyAndSync(player, 0);
        ModItems.ELIXIR_BOTTLE.get().finishUsingItem(bottle, helper.getLevel(), player);
        helper.assertTrue(Math.abs(MeltDreamEnergyHelper.getPlayerMeltDreamEnergy(player) - 18.75) < 0.001,
                "750 mB 应按比例恢复融梦能量");
        helper.assertTrue(ElixirBottleItem.getElixirBottleFluidStack(bottle).isEmpty(), "饮用后应清空流体并保留灵药瓶");
        helper.succeed();
    }

    @GameTest(template = "empty")
    public static void potionBottleAppliesPotionEffects(GameTestHelper helper)
    {
        ItemStack bottle = ElixirBottleWithFluidNBTBuilder.builder(PotionHelper.createNBTPotion(
                List.of(new GenericMobEffect(MobEffects.MOVEMENT_SPEED, 0, 600)), 500));
        FakePlayer player = new FakePlayer(helper.getLevel(), new GameProfile(UUID.randomUUID(), "elixir-potion"));
        player.setItemInHand(InteractionHand.MAIN_HAND, bottle);
        player.startUsingItem(InteractionHand.MAIN_HAND);

        ModItems.ELIXIR_BOTTLE.get().finishUsingItem(bottle, helper.getLevel(), player);

        helper.assertTrue(player.hasEffect(MobEffects.MOVEMENT_SPEED), "灵药瓶饮用普通药水应施加对应效果");
        helper.assertTrue(ElixirBottleItem.getElixirBottleFluidStack(bottle).getAmount() == 250,
                "饮用 250 mB 后应剩余 250 mB");
        helper.succeed();
    }

    @GameTest(template = "empty")
    public static void elixirFluidsApplyEffectsAndBottlePersists(GameTestHelper helper)
    {
        FakePlayer player = new FakePlayer(helper.getLevel(), new GameProfile(UUID.randomUUID(), "elixir-fluids"));
        MeltDreamEnergyHelper.setPlayerMaxMeltDreamEnergyAndSync(player, 100);
        MeltDreamEnergyHelper.setPlayerMeltDreamEnergyAndSync(player, 0);
        ItemStack meltBottle = ElixirBottleWithFluidNBTBuilder.builder(new FluidStack(ModFluids.MELT_DREAM_LIQUID.get(), 1000))
                .finishUsingItem(helper.getLevel(), player);
        helper.assertTrue(meltBottle.is(ModItems.ELIXIR_BOTTLE.get()), "饮用融梦之液后应保留灵药瓶");
        helper.assertTrue(ElixirBottleItem.getElixirBottleFluidStack(meltBottle).isEmpty(), "饮用后灵药瓶应清空");
        helper.assertTrue(Math.abs(MeltDreamEnergyHelper.getPlayerMeltDreamEnergy(player) - 25) < 0.001,
                "1000 mB 融梦之液应恢复 25 融梦能量");

        ItemStack rageBottle = ElixirBottleWithFluidNBTBuilder.builder(new FluidStack(ModFluids.RAGE_ELIXIR.get(), 1000))
                .finishUsingItem(helper.getLevel(), player);
        helper.assertTrue(rageBottle.is(ModItems.ELIXIR_BOTTLE.get()), "饮用狂暴战意灵药后应保留灵药瓶");
        helper.assertTrue(ElixirBottleItem.getElixirBottleFluidStack(rageBottle).isEmpty(), "饮用后灵药瓶应清空");
        helper.assertTrue(player.getAttribute(ModAttributes.SKILL_COOLDOWN_REDUCTION).getModifier(
                ModAttributes.SKILL_CD_ID) != null, "狂暴战意灵药应施加技能冷却修饰符");
        helper.assertTrue(player.getAttribute(Attributes.ATTACK_DAMAGE).getModifier(
                ModAttributes.ATTACK_DAMAGE_ID) != null, "狂暴战意灵药应施加攻击力修饰符");

        helper.assertTrue(helper.getLevel().getRecipeManager().byKey(ResourceLocation.fromNamespaceAndPath(PasterDreamMod.MOD_ID,
                "elixir_bottle")).isPresent(), "缺少灵药瓶配方");
        helper.assertTrue(helper.getLevel().getRecipeManager().byKey(ResourceLocation.fromNamespaceAndPath(PasterDreamMod.MOD_ID,
                "elixir_bottle_of_melt_dream")).isEmpty(), "融梦灵药配方应已移除");
        helper.succeed();
    }
}
