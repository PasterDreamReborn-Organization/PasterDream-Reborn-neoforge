package com.pasterdream.pasterdreammod.gametest;

import com.pasterdream.pasterdreammod.PasterDreamMod;
import com.pasterdream.pasterdreammod.init.ModItems;
import com.pasterdream.pasterdreammod.tag.ModItemTags;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.gametest.framework.GameTest;
import net.minecraft.gametest.framework.GameTestHelper;
import net.neoforged.neoforge.gametest.GameTestHolder;
import net.neoforged.neoforge.gametest.PrefixGameTestTemplate;
import net.neoforged.neoforge.registries.datamaps.builtin.NeoForgeDataMaps;

@GameTestHolder(PasterDreamMod.MOD_ID)
@PrefixGameTestTemplate(false)
public class CompostablesGameTests {
    @GameTest(template = "empty")
    public static void compostableTagAppliesComposterChance(GameTestHelper helper) {
        helper.assertTrue(ModItems.GOLDENROD.toStack().is(ModItemTags.COMPOSTABLE),
                "秋麒麟应属于可堆肥物品标签");
        BuiltInRegistries.ITEM.getTagOrEmpty(ModItemTags.COMPOSTABLE).forEach(item -> {
            var compostable = item.getData(NeoForgeDataMaps.COMPOSTABLES);
            helper.assertTrue(compostable != null && compostable.chance() == 0.65F,
                    item.unwrapKey().orElseThrow().location() + " 的堆肥概率应为 65%");
        });
        helper.succeed();
    }
}
