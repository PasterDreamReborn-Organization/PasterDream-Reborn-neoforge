package com.pasterdream.pasterdreammod.gametest;

import com.pasterdream.pasterdreammod.PasterDreamMod;
import com.pasterdream.pasterdreammod.init.ModItems;
import com.pasterdream.pasterdreammod.recipe.dreamaccumulatorrecipe.DreamAccumulatorRecipeProcessor;
import com.pasterdream.pasterdreammod.world.block.machine.dreamaccumulator.DreamAccumulatorRecipe;
import com.pasterdream.pasterdreammod.world.block.machine.dreamaccumulator.DreamAccumulatorRecipeSerializer;
import io.netty.buffer.Unpooled;
import net.minecraft.gametest.framework.GameTest;
import net.minecraft.gametest.framework.GameTestHelper;
import net.minecraft.network.RegistryFriendlyByteBuf;
import net.minecraft.network.codec.StreamCodec;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.item.ItemStack;
import net.neoforged.neoforge.gametest.GameTestHolder;
import net.neoforged.neoforge.gametest.PrefixGameTestTemplate;

@GameTestHolder(PasterDreamMod.MOD_ID)
@PrefixGameTestTemplate(false)
public class DreamAccumulatorCodecGameTests
{
    @GameTest(template = "empty")
    public static void processorDoesNotLeakRecipeOutput(GameTestHelper helper)
    {
        ItemStack recipeOutput = new ItemStack(ModItems.DYEDREAM_DUST_PIECE.get(), 1);
        ItemStack result = DreamAccumulatorRecipeProcessor.processor(recipeOutput, ItemStack.EMPTY);
        helper.assertTrue(result != null && !result.isEmpty(), "产物槽位为空时应返回可放入的产物");
        helper.assertTrue(result != recipeOutput, "处理器不得把配方内的产物实例直接交给容器");
        result.shrink(1);
        helper.assertTrue(!recipeOutput.isEmpty(), "收缩产物副本不得清空配方产物");
        helper.assertTrue(DreamAccumulatorRecipeProcessor.processor(ItemStack.EMPTY, ItemStack.EMPTY) == null,
                "产物为空的配方不得开始蓄梦");
        helper.succeed();
    }

    @GameTest(template = "empty")
    public static void recipeStreamCodecAcceptsEmptyOutput(GameTestHelper helper)
    {
        DreamAccumulatorRecipe recipe = (DreamAccumulatorRecipe) helper.getLevel().getRecipeManager().byKey(
                ResourceLocation.fromNamespaceAndPath(PasterDreamMod.MOD_ID, "dream_accumulator/dyedream_dust_piece"))
                .orElseThrow().value();
        DreamAccumulatorRecipeSerializer serializer = (DreamAccumulatorRecipeSerializer) recipe.getSerializer();
        StreamCodec<RegistryFriendlyByteBuf, DreamAccumulatorRecipe> codec = serializer.streamCodec();

        RegistryFriendlyByteBuf buffer = new RegistryFriendlyByteBuf(Unpooled.buffer(), helper.getLevel().registryAccess());
        codec.encode(buffer, recipe);
        DreamAccumulatorRecipe decoded = codec.decode(buffer);
        helper.assertTrue(decoded.getTime() == recipe.getTime()
                && decoded.getOutput().is(ModItems.DYEDREAM_DUST_PIECE.get())
                && decoded.getOutput().getCount() == 1, "蓄梦池配方应能通过网络编解码原样往返");

        DreamAccumulatorRecipe emptyOutput = new DreamAccumulatorRecipe(recipe.getBiomeTags(), recipe.getTime(),
                recipe.getCatalyst(), recipe.getCatalystMultiplier(), ItemStack.EMPTY);
        RegistryFriendlyByteBuf emptyBuffer = new RegistryFriendlyByteBuf(Unpooled.buffer(), helper.getLevel().registryAccess());
        codec.encode(emptyBuffer, emptyOutput);
        helper.assertTrue(codec.decode(emptyBuffer).getOutput().isEmpty(),
                "产物为空时配方同步包编码不得抛异常");
        helper.succeed();
    }
}
