package com.pasterdream.pasterdreammod.gametest;

import com.mojang.authlib.GameProfile;
import com.pasterdream.pasterdreammod.PasterDreamMod;
import com.pasterdream.pasterdreammod.capability.meltdreamenergy.MeltDreamEnergyHelper;
import com.pasterdream.pasterdreammod.compat.LegacyIdRemapper;
import com.pasterdream.pasterdreammod.helper.potionhelper.GenericMobEffect;
import com.pasterdream.pasterdreammod.helper.potionhelper.PotionHelper;
import com.pasterdream.pasterdreammod.init.ModAttributes;
import com.pasterdream.pasterdreammod.init.ModFluids;
import com.pasterdream.pasterdreammod.init.ModItems;
import com.pasterdream.pasterdreammod.world.item.containeritem.fluidcontainer.elixirbottle.ElixirBottleItem;
import com.pasterdream.pasterdreammod.world.item.containeritem.fluidcontainer.elixirbottle.ElixirBottleWithFluidNBTBuilder;
import net.minecraft.core.component.DataComponents;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.gametest.framework.GameTest;
import net.minecraft.gametest.framework.GameTestHelper;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.nbt.NbtOps;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.effect.MobEffects;
import net.minecraft.world.entity.ai.attributes.Attributes;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraft.world.item.crafting.CraftingInput;
import net.minecraft.world.item.crafting.RecipeType;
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

    @GameTest(template = "empty")
    public static void legacyElixirBottlesRestoreFluidBeforeAliasResolution(GameTestHelper helper)
    {
        var registries = helper.getLevel().registryAccess();
        for (String path : List.of("meltdream_elixir_bottle", "elixir_bottle_of_melt_dream",
                "rage_elixir_0", "elixir_bottle_of_rage_elixir")) {
            ResourceLocation id = ResourceLocation.fromNamespaceAndPath(PasterDreamMod.MOD_ID, path);
            helper.assertTrue(LegacyIdRemapper.item(id).equals(ModItems.ELIXIR_BOTTLE.getId())
                    && BuiltInRegistries.ITEM.get(id) == ModItems.ELIXIR_BOTTLE.get(), "旧瓶配置和注册表应指向通用瓶 " + path);
            ItemStack named = ModItems.ELIXIR_BOTTLE.toStack();
            named.set(DataComponents.CUSTOM_NAME, Component.literal(path));
            CompoundTag data = (CompoundTag) named.save(registries);
            data.putString("id", id.toString());
            data.putInt("count", 2);
            ItemStack restored = ItemStack.parse(registries, data).orElseThrow();
            var fluid = ElixirBottleItem.getElixirBottleFluidStack(restored);
            helper.assertTrue(restored.is(ModItems.ELIXIR_BOTTLE.get()) && restored.getCount() == 2
                    && restored.getHoverName().getString().equals(path), "旧瓶数量或名称丢失 " + path);
            helper.assertTrue(fluid.getAmount() == 1000 && fluid.getFluid() == (path.contains("rage")
                    ? ModFluids.RAGE_ELIXIR.get() : ModFluids.MELT_DREAM_LIQUID.get()), "旧瓶流体错误 " + path);
            helper.assertTrue(data.getString("id").equals(id.toString()), "迁移不应修改输入");
        }

        ItemStack partial = ElixirBottleWithFluidNBTBuilder.builder(new FluidStack(ModFluids.RAGE_ELIXIR.get(), 250));
        CompoundTag data = (CompoundTag) partial.save(registries);
        data.putString("id", "pasterdream:meltdream_elixir_bottle");
        ItemStack restored = ItemStack.parseOptional(registries, data);
        helper.assertTrue(ItemStack.matches(restored, partial), "已有流体组件不应被旧 ID 覆盖");
        helper.assertTrue(ItemStack.matches(restored, ItemStack.parse(registries, restored.save(registries)).orElseThrow()),
                "再次读档不应重置余量");
        helper.succeed();
    }

    @GameTest(template = "empty")
    public static void legacyElixirTagKeepsExistingFluid(GameTestHelper helper)
    {
        CompoundTag data = new CompoundTag();
        data.putString("id", "pasterdream:rage_elixir_0");
        data.putByte("Count", (byte) 2);
        CompoundTag tag = new CompoundTag();
        CompoundTag display = new CompoundTag();
        display.putString("Name", "\"旧瓶\"");
        tag.put("display", display);
        CompoundTag fluid = new CompoundTag();
        fluid.putString("FluidName", "pasterdream:melt_dream_liquid");
        fluid.putInt("Amount", 500);
        tag.put("Fluid", fluid);
        data.put("tag", tag);
        var ops = helper.getLevel().registryAccess().createSerializationContext(NbtOps.INSTANCE);
        ItemStack stack = ItemStack.CODEC.parse(ops, data).getOrThrow();
        helper.assertTrue(stack.getCount() == 2 && stack.getHoverName().getString().equals("旧瓶"),
                "原版升级应保留 Count 和 tag.display.Name");
        ItemStack bottle = ItemStack.SINGLE_ITEM_CODEC.parse(ops, data).getOrThrow();
        var result = ElixirBottleItem.getElixirBottleFluidStack(bottle);
        helper.assertTrue(result.getFluid() == ModFluids.MELT_DREAM_LIQUID.get() && result.getAmount() == 500,
                "旧 tag.Fluid 应优先于旧瓶 ID");
        helper.succeed();
    }

    @GameTest(template = "empty")
    public static void meltDreamFillsOnlyEmptyElixirBottles(GameTestHelper helper)
    {
        var level = helper.getLevel();
        ItemStack bucket = ModItems.MELT_DREAM_LIQUID_BUCKET.toStack();
        ItemStack empty = ModItems.ELIXIR_BOTTLE.toStack();
        empty.set(DataComponents.CUSTOM_NAME, Component.literal("空瓶"));
        var input = CraftingInput.of(2, 1, List.of(empty, bucket));
        var recipe = level.getRecipeManager().getRecipeFor(RecipeType.CRAFTING, input, level).orElseThrow();
        helper.assertTrue(recipe.id().equals(ResourceLocation.fromNamespaceAndPath(PasterDreamMod.MOD_ID,
                "fill_elixir_bottle_with_melt_dream_liquid")), "装瓶配方 ID 错误");
        ItemStack output = recipe.value().assemble(input, level.registryAccess());
        var fluid = ElixirBottleItem.getElixirBottleFluidStack(output);
        helper.assertTrue(output.is(ModItems.ELIXIR_BOTTLE.get()) && output.getCount() == 1
                && fluid.getFluid() == ModFluids.MELT_DREAM_LIQUID.get() && fluid.getAmount() == 1000,
                "应装入 1000 mB 融梦涌泉");
        var remainder = recipe.value().getRemainingItems(input);
        helper.assertTrue(remainder.get(0).isEmpty() && remainder.get(1).is(Items.BUCKET)
                && remainder.get(1).getCount() == 1, "装瓶应只返还一个空桶");
        ItemStack partial = ElixirBottleWithFluidNBTBuilder.builder(new FluidStack(ModFluids.RAGE_ELIXIR.get(), 250));
        for (ItemStack filled : List.of(partial, output)) {
            helper.assertTrue(!recipe.value().matches(CraftingInput.of(1, 2, List.of(bucket, filled)), level),
                    "不得覆盖瓶内已有液体");
        }
        output.getCapability(Capabilities.FluidHandler.ITEM).drain(1000, FluidAction.EXECUTE);
        helper.assertTrue(recipe.value().matches(CraftingInput.of(1, 2, List.of(bucket, output)), level),
                "排空后应能再次装瓶");
        helper.succeed();
    }
}
