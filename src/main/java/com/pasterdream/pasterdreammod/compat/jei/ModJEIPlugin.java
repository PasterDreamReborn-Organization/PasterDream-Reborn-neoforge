package com.pasterdream.pasterdreammod.compat.jei;

import com.pasterdream.pasterdreammod.PasterDreamMod;
import com.pasterdream.pasterdreammod.compat.jei.researchtablecopy.ResearchTableCopyJEIRecipe;
import com.pasterdream.pasterdreammod.compat.jei.researchtablecopy.ResearchTableCopyRecipeCategory;
import com.pasterdream.pasterdreammod.compat.jei.researchtableresearch.ResearchTableResearchJEIRecipe;
import com.pasterdream.pasterdreammod.compat.jei.researchtableresearch.ResearchTableResearchRecipeCategory;
import com.pasterdream.pasterdreammod.config.PasterDreamClientConfig;
import com.pasterdream.pasterdreammod.compat.jei.weaponworkshopcraftingtablerecipe.WeaponWorkshopCraftingTableJEIRecipe;
import com.pasterdream.pasterdreammod.compat.jei.mortarrecipe.MortarJEIRecipe;
import com.pasterdream.pasterdreammod.compat.jei.mortarrecipe.MortarRecipeCategory;
import com.pasterdream.pasterdreammod.compat.jei.claypanrecipe.ClaypanJEIRecipe;
import com.pasterdream.pasterdreammod.compat.jei.claypanrecipe.ClaypanRecipeCategory;
import com.pasterdream.pasterdreammod.compat.jei.dreamcauldronrecipe.DreamCauldronRecipeCategory;
import com.pasterdream.pasterdreammod.compat.jei.dreamcauldronrecipe.DreamCauldronJEIRecipe;
import com.pasterdream.pasterdreammod.compat.jei.dreamaccumulatorrecipe.DreamAccumulatorRecipeCategory;
import com.pasterdream.pasterdreammod.compat.jei.dreamaccumulatorrecipe.DreamAccumulatorJEIRecipe;
import com.pasterdream.pasterdreammod.compat.jei.dyedreamcontamination.DyedreamContaminationJEIRecipe;
import com.pasterdream.pasterdreammod.compat.jei.dyedreamcontamination.DyedreamContaminationRecipeCategory;
import com.pasterdream.pasterdreammod.compat.jei.fluidcontainerrelation.FluidContainerRecipeCategory;
import com.pasterdream.pasterdreammod.compat.jei.info.ModJEIInfoRegistry;
import com.pasterdream.pasterdreammod.helper.fluidcontainercapability.FluidContainerRelation;
import com.pasterdream.pasterdreammod.helper.fluidcontainercapability.GetAllFluidContainerCapability;
import com.pasterdream.pasterdreammod.helper.potionhelper.GenericMobEffect;
import com.pasterdream.pasterdreammod.helper.potionhelper.PotionHelper;
import com.pasterdream.pasterdreammod.world.block.machine.dreamaccumulator.DreamAccumulatorRecipe;
import com.pasterdream.pasterdreammod.world.block.machine.dreamaccumulator.DreamAccumulatorScreen;
import com.pasterdream.pasterdreammod.world.block.functionblock.portal.dyedreamcrack.DyedreamContaminationRecipe;
import com.pasterdream.pasterdreammod.compat.jei.dreamcauldronrecipe.ElixirBottleSubtypeInterpreter;
import com.pasterdream.pasterdreammod.compat.jei.dreamcauldronrecipe.CauldronBrewRecipeCatalog;
import com.pasterdream.pasterdreammod.compat.jei.brewingrecipe.FortuneJellyJeiBrewingRecipe;
import com.pasterdream.pasterdreammod.compat.jei.weaponworkshopcraftingtablerecipe.WeaponWorkshopCraftingTableRecipeCategory;
import com.pasterdream.pasterdreammod.compat.jei.shadowblastfurnacerecipe.ShadowBlastFurnaceJEIRecipe;
import com.pasterdream.pasterdreammod.compat.jei.shadowblastfurnacerecipe.ShadowBlastFurnaceRecipeCategory;
import com.pasterdream.pasterdreammod.init.ModBlocks;
import com.pasterdream.pasterdreammod.init.ModFluids;
import com.pasterdream.pasterdreammod.init.ModItems;
import com.pasterdream.pasterdreammod.init.ModPotions;
import com.pasterdream.pasterdreammod.init.ModRecipes;
import com.pasterdream.pasterdreammod.world.block.machine.researchtable.ResearchTableCopyRecipe;
import com.pasterdream.pasterdreammod.world.block.machine.researchtable.ResearchTableResearchRecipe;
import com.pasterdream.pasterdreammod.world.item.curio.RedDewRingItem;
import com.pasterdream.pasterdreammod.world.item.curio.StrikeRingItem;
import com.pasterdream.pasterdreammod.world.item.functionitem.potionbottle.PotionBottleItem;
import com.pasterdream.pasterdreammod.world.item.containeritem.fluidcontainer.elixirbottle.ElixirBottleItem;
import com.pasterdream.pasterdreammod.world.item.functionitem.prophecycard.ProphecyCardItem;
import com.pasterdream.pasterdreammod.world.block.machine.weaponworkshop.craftingtable.WeaponWorkshopCraftingTableRecipe;
import com.pasterdream.pasterdreammod.world.item.functionitem.mortar.MortarRecipe;
import com.pasterdream.pasterdreammod.world.block.machine.claypan.ClaypanRecipe;
import com.pasterdream.pasterdreammod.world.block.machine.claypan.ClaypanScreen;
import com.pasterdream.pasterdreammod.world.block.machine.dreamcauldron.DreamCauldronRecipe;
import com.pasterdream.pasterdreammod.world.block.machine.dreamcauldron.potion.PotionEffectCodec;
import com.pasterdream.pasterdreammod.world.block.machine.shadowblastfurnace.ShadowBlastFurnaceRecipe;
import com.pasterdream.pasterdreammod.world.block.machine.shadowblastfurnace.ShadowBlastFurnaceScreen;
import mezz.jei.api.IModPlugin;
import mezz.jei.api.JeiPlugin;
import mezz.jei.api.registration.IRecipeCatalystRegistration;
import mezz.jei.api.registration.IRecipeCategoryRegistration;
import mezz.jei.api.registration.IGuiHandlerRegistration;
import mezz.jei.api.registration.IRecipeRegistration;
import mezz.jei.api.constants.RecipeTypes;
import mezz.jei.api.constants.VanillaTypes;
import mezz.jei.api.ingredients.subtypes.IIngredientSubtypeInterpreter;
import mezz.jei.api.neoforge.NeoForgeTypes;
import mezz.jei.api.registration.IExtraIngredientRegistration;
import mezz.jei.api.registration.ISubtypeRegistration;
import mezz.jei.api.recipe.vanilla.IJeiBrewingRecipe;
import mezz.jei.api.runtime.IEditModeConfig;
import mezz.jei.api.runtime.IJeiRuntime;
import mezz.jei.api.runtime.IIngredientManager;
import net.minecraft.client.Minecraft;
import net.minecraft.client.multiplayer.ClientLevel;
import net.minecraft.core.Holder;
import net.minecraft.core.component.DataComponents;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.nbt.ListTag;
import net.minecraft.nbt.Tag;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.effect.MobEffect;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraft.world.item.alchemy.PotionContents;
import net.minecraft.world.item.alchemy.Potions;
import net.minecraft.world.item.component.CustomData;
import net.minecraft.world.item.crafting.RecipeHolder;
import net.neoforged.neoforge.fluids.FluidStack;

import java.util.ArrayList;
import java.util.List;

@JeiPlugin
public class ModJEIPlugin implements IModPlugin
{
    @Override
    public ResourceLocation getPluginUid()
    {
        return ResourceLocation.fromNamespaceAndPath(PasterDreamMod.MOD_ID, "jei_plugin");
    }

    @Override
    public void registerCategories(IRecipeCategoryRegistration registration)
    {
        registration.addRecipeCategories(new WeaponWorkshopCraftingTableRecipeCategory(registration.getJeiHelpers().getGuiHelper()));
        registration.addRecipeCategories(new MortarRecipeCategory(registration.getJeiHelpers().getGuiHelper()));
        registration.addRecipeCategories(new ClaypanRecipeCategory(registration.getJeiHelpers().getGuiHelper()));
        registration.addRecipeCategories(new DreamCauldronRecipeCategory(registration.getJeiHelpers().getGuiHelper()));
        registration.addRecipeCategories(new DreamAccumulatorRecipeCategory(registration.getJeiHelpers().getGuiHelper()));
        registration.addRecipeCategories(new ShadowBlastFurnaceRecipeCategory(registration.getJeiHelpers().getGuiHelper()));
        registration.addRecipeCategories(new DyedreamContaminationRecipeCategory(registration.getJeiHelpers().getGuiHelper()));
        registration.addRecipeCategories(new FluidContainerRecipeCategory(registration.getJeiHelpers().getGuiHelper()));
        registration.addRecipeCategories(new ResearchTableCopyRecipeCategory(registration.getJeiHelpers().getGuiHelper()));
        registration.addRecipeCategories(new ResearchTableResearchRecipeCategory(registration.getJeiHelpers().getGuiHelper()));
    }

    @Override
    public void registerItemSubtypes(ISubtypeRegistration registration)
    {
        registration.registerSubtypeInterpreter(ModItems.ELIXIR_BOTTLE.get(), ElixirBottleSubtypeInterpreter.INSTANCE);
        registration.registerSubtypeInterpreter(
                ModItems.RED_DEW_RING.get(),
                (stack, context) -> String.valueOf(RedDewRingItem.getLv(stack)));

        registration.registerSubtypeInterpreter(
                ModItems.STRIKE_RING.get(),
                (stack, context) -> String.valueOf(StrikeRingItem.getLv(stack)));

        registration.registerSubtypeInterpreter(
                ModItems.POTION_BOTTLE.get(),
                (stack, context) -> PotionBottleItem.getPotionType(stack));

        registration.registerSubtypeInterpreter(
                ModItems.PROPHECY_CARD.get(),
                (stack, context) -> ProphecyCardItem.getType(stack));

        registration.registerSubtypeInterpreter(
                ModItems.BLUE_PRINT.get(),
                (stack, context) -> {
                    String content = stack.get(com.pasterdream.pasterdreammod.init.ModDataComponents.BLUEPRINT_CONTENT.get());
                    return content != null ? content : IIngredientSubtypeInterpreter.NONE;
                });

        for (Item item : List.of(ModItems.MELT_DREAM_CRYSTAL_CHEST.get(),
                ModItems.MELT_DREAM_CRYSTAL_CHEST_RESET_TOOL.get())) {
            registration.registerSubtypeInterpreter(item, (stack, context) -> {
                CompoundTag tag = stack.getOrDefault(DataComponents.CUSTOM_DATA, CustomData.EMPTY).copyTag();
                if (!tag.contains("LootTables", Tag.TAG_LIST)) {
                    return IIngredientSubtypeInterpreter.NONE;
                }
                ListTag lootTables = tag.getList("LootTables", Tag.TAG_COMPOUND);
                StringBuilder key = new StringBuilder();
                for (int i = 0; i < lootTables.size(); i++) {
                    if (i > 0) key.append(',');
                    key.append(lootTables.getCompound(i).getString("LootTable"));
                }
                return key.toString();
            });
        }
    }

    @Override
    public void registerGuiHandlers(IGuiHandlerRegistration registration)
    {
        registration.addRecipeClickArea(ClaypanScreen.class, 74, 7, 22, 15, ClaypanRecipeCategory.CLAYPAN_RECIPE_TYPE);
        registration.addRecipeClickArea(DreamAccumulatorScreen.class, 75, 27, 14, 29, DreamAccumulatorRecipeCategory.DREAM_ACCUMULATOR_RECIPE_TYPE);
        registration.addRecipeClickArea(ShadowBlastFurnaceScreen.class, 65, 51, 40, 36, ShadowBlastFurnaceRecipeCategory.SHADOW_BLAST_FURNACE_RECIPE_TYPE);
    }

    @Override
    public void registerRecipes(IRecipeRegistration registration)
    {
        ClientLevel level = Minecraft.getInstance().level;
        if (level != null)
        {
            List<RecipeHolder<WeaponWorkshopCraftingTableRecipe>> weaponWorkshopRecipes = level.getRecipeManager()
                    .getAllRecipesFor(ModRecipes.WEAPON_WORKSHOP_CRAFTING_TABLE.get());
            registration.addRecipes(WeaponWorkshopCraftingTableRecipeCategory.WEAPON_WORKSHOP_CRAFTING_TABLE_RECIPE_TYPE, weaponWorkshopRecipes.stream().map(holder -> new WeaponWorkshopCraftingTableJEIRecipe(holder.id(), holder.value())).toList());
            List<RecipeHolder<MortarRecipe>> mortarRecipes = level.getRecipeManager().getAllRecipesFor(ModRecipes.MORTAR.get());
            registration.addRecipes(MortarRecipeCategory.MORTAR_RECIPE_TYPE, mortarRecipes.stream().map(holder -> new MortarJEIRecipe(holder.id(), holder.value())).toList());
            List<RecipeHolder<ClaypanRecipe>> claypanRecipes = level.getRecipeManager().getAllRecipesFor(ModRecipes.CLAYPAN.get());
            registration.addRecipes(ClaypanRecipeCategory.CLAYPAN_RECIPE_TYPE, claypanRecipes.stream().map(holder -> new ClaypanJEIRecipe(holder.id(), holder.value())).toList());
            List<RecipeHolder<DreamCauldronRecipe>> cauldronRecipes = level.getRecipeManager().getAllRecipesFor(ModRecipes.DREAM_CAULDRON.get());
            registration.addRecipes(DreamCauldronRecipeCategory.DREAM_CAULDRON_RECIPE_TYPE, java.util.stream.Stream.concat(cauldronRecipes.stream().map(holder -> new DreamCauldronJEIRecipe(holder.id(), holder.value())), CauldronBrewRecipeCatalog.createAll(level).stream()).toList());
            List<RecipeHolder<DreamAccumulatorRecipe>> dreamAccumulatorRecipes = level.getRecipeManager().getAllRecipesFor(ModRecipes.DREAM_ACCUMULATOR.get());
            registration.addRecipes(DreamAccumulatorRecipeCategory.DREAM_ACCUMULATOR_RECIPE_TYPE, dreamAccumulatorRecipes.stream().map(holder -> new DreamAccumulatorJEIRecipe(holder.id(), holder.value())).toList());
            List<RecipeHolder<ShadowBlastFurnaceRecipe>> shadowBlastFurnaceRecipes = level.getRecipeManager().getAllRecipesFor(ModRecipes.SHADOW_BLAST_FURNACE.get());
            registration.addRecipes(ShadowBlastFurnaceRecipeCategory.SHADOW_BLAST_FURNACE_RECIPE_TYPE, shadowBlastFurnaceRecipes.stream().map(holder -> new ShadowBlastFurnaceJEIRecipe(holder.id(), holder.value())).toList());
            List<RecipeHolder<DyedreamContaminationRecipe>> dyedreamContaminationRecipes = level.getRecipeManager().getAllRecipesFor(ModRecipes.DYEDREAM_CONTAMINATION.get());
            registration.addRecipes(DyedreamContaminationRecipeCategory.RECIPE_TYPE, dyedreamContaminationRecipes.stream().map(holder -> new DyedreamContaminationJEIRecipe(holder.id(), holder.value())).toList());
            List<FluidContainerRelation> fluidContainerRelations = GetAllFluidContainerCapability.getAllContainer();
            registration.addRecipes(FluidContainerRecipeCategory.FLUID_CONTAINER_RELATION, fluidContainerRelations);
            List<RecipeHolder<ResearchTableCopyRecipe>> researchTableCopyJEIRecipes = level.getRecipeManager().getAllRecipesFor(ModRecipes.RESEARCH_TABLE_COPY.get());
            registration.addRecipes(ResearchTableCopyRecipeCategory.RESEARCH_TABLE_COPY_RECIPE_TYPE, researchTableCopyJEIRecipes.stream().map(holder -> new ResearchTableCopyJEIRecipe(holder.id(), holder.value())).toList());
            List<RecipeHolder<ResearchTableResearchRecipe>> researchTableResearchJEIRecipes = level.getRecipeManager().getAllRecipesFor(ModRecipes.RESEARCH_TABLE_RESEARCH.get());
            registration.addRecipes(ResearchTableResearchRecipeCategory.RESEARCH_TABLE_RESEARCH_RECIPE_TYPE, researchTableResearchJEIRecipes.stream().map(holder -> new ResearchTableResearchJEIRecipe(holder.id(), holder.value())).toList());

            // ===== 幸运药水酿造配方（原版样式，每步独立注册）=====
            Item[] potionTypes = {Items.POTION, Items.SPLASH_POTION, Items.LINGERING_POTION};
            List<IJeiBrewingRecipe> brewingRecipes = new ArrayList<>();
            for (Item type : potionTypes) {
                // 福灵果冻：粗制药水 → 幸运药水
                brewingRecipes.add(new FortuneJellyJeiBrewingRecipe(
                        List.of(PotionContents.createItemStack(type, Potions.AWKWARD)),
                        List.of(new ItemStack(ModItems.FORTUNE_JELLY.get())),
                        PotionContents.createItemStack(type, ModPotions.LUCK),
                        1
                ));
                // 荧石粉：幸运药水 → 幸运药水 II
                brewingRecipes.add(new FortuneJellyJeiBrewingRecipe(
                        List.of(PotionContents.createItemStack(type, ModPotions.LUCK)),
                        List.of(new ItemStack(Items.GLOWSTONE_DUST)),
                        PotionContents.createItemStack(type, ModPotions.STRONG_LUCK),
                        1
                ));
                // 红石粉：幸运药水 → 长效幸运药水
                brewingRecipes.add(new FortuneJellyJeiBrewingRecipe(
                        List.of(PotionContents.createItemStack(type, ModPotions.LUCK)),
                        List.of(new ItemStack(Items.REDSTONE)),
                        PotionContents.createItemStack(type, ModPotions.LONG_LUCK),
                        1
                ));
            }
            registration.addRecipes(RecipeTypes.BREWING, brewingRecipes);
        }

        // ===== 物品信息页（JEI 中按 R/U 查看）=====
        ModJEIInfoRegistry.register(registration);
    }

    @Override
    public void registerRecipeCatalysts(IRecipeCatalystRegistration registration)
    {
        registration.addRecipeCatalyst(new ItemStack(ModBlocks.WEAPON_WORKSHOP_CRAFTING_TABLE.get()),
                WeaponWorkshopCraftingTableRecipeCategory.WEAPON_WORKSHOP_CRAFTING_TABLE_RECIPE_TYPE);
        registration.addRecipeCatalyst(new ItemStack(ModItems.MORTAR.get()), MortarRecipeCategory.MORTAR_RECIPE_TYPE);
        registration.addRecipeCatalyst(new ItemStack(ModBlocks.CLAYPAN.get()), ClaypanRecipeCategory.CLAYPAN_RECIPE_TYPE);
        registration.addRecipeCatalyst(new ItemStack(ModItems.DREAM_CAULDRON.get()),
                DreamCauldronRecipeCategory.DREAM_CAULDRON_RECIPE_TYPE);
        registration.addRecipeCatalyst(new ItemStack(ModItems.DREAM_ACCUMULATOR.get()),
                DreamAccumulatorRecipeCategory.DREAM_ACCUMULATOR_RECIPE_TYPE);
        registration.addRecipeCatalyst(new ItemStack(ModBlocks.SHADOW_BLAST_FURNACE.get()),
                ShadowBlastFurnaceRecipeCategory.SHADOW_BLAST_FURNACE_RECIPE_TYPE);
        registration.addRecipeCatalyst(new ItemStack(ModBlocks.DYEDREAM_WORLD_LEAPSTONE.get()),
                DyedreamContaminationRecipeCategory.RECIPE_TYPE);
        registration.addRecipeCatalyst(new ItemStack(ModBlocks.DYEDREAM_CRACK.get()),
                DyedreamContaminationRecipeCategory.RECIPE_TYPE);

        registration.addRecipeCatalyst(new ItemStack(ModItems.RESEARCH_TABLE.get()), ResearchTableCopyRecipeCategory.RESEARCH_TABLE_COPY_RECIPE_TYPE);
        registration.addRecipeCatalyst(new ItemStack(ModItems.RESEARCH_TABLE.get()), ResearchTableResearchRecipeCategory.RESEARCH_TABLE_RESEARCH_RECIPE_TYPE);
    }

    //将流体添加至JEI物品列表
    @Override
    public void registerExtraIngredients(IExtraIngredientRegistration registration)
    {
        List<FluidStack> fluidStacks = new ArrayList<>();

        fluidStacks.add(new FluidStack(ModFluids.FLOWING_MELT_DREAM_LIQUID.get(), 1000));
        fluidStacks.add(new FluidStack(ModFluids.FLOWING_SHADOW_LIQUID.get(), 1000));

        fluidStacks.add(new FluidStack(ModFluids.APPLE_JUICE.get(), 1000));
        fluidStacks.add(new FluidStack(ModFluids.DREAM_JUICE.get(),1000));
        fluidStacks.add(new FluidStack(ModFluids.DYEDREAM_FLOWER_TEA.get(), 1000));
        fluidStacks.add(new FluidStack(ModFluids.DYEDREAM_JUICE.get(),1000));
        // 金盏花茶（goldenrod_tea）与染梦香水（dyedream_perfume）流体尚未迁入本仓库，暂不加入 JEI 原料列表
        fluidStacks.add(new FluidStack(ModFluids.GUIDING_DRUG.get(),1000));
        fluidStacks.add(new FluidStack(ModFluids.HONEY_JUICE.get(),1000));
        fluidStacks.add(new FluidStack(ModFluids.RAGE_ELIXIR.get(),1000));
        fluidStacks.add(new FluidStack(ModFluids.UNCOOKED_DYEDREAM_FLOWER_TEA.get(),1000));
        fluidStacks.add(new FluidStack(ModFluids.WATERMELON_JUICE.get(),1000));
        fluidStacks.add(new FluidStack(ModFluids.WIND_PLANT_EXTRACT.get(),1000));
        fluidStacks.add(new FluidStack(ModFluids.YEAST.get(),1000));
        fluidStacks.add(new FluidStack(ModFluids.INK.get(), 1000));
        fluidStacks.add(new FluidStack(ModFluids.SEA_SALT_SLUMBER_PALM_BEVERAGE.get(), 1000));
        fluidStacks.add(new FluidStack(ModFluids.SLUMBER_PALM_JUICE.get(), 1000));
        fluidStacks.add(new FluidStack(ModFluids.SLUMBER_PALM_CLUB_SODA.get(), 1000));

        for (Holder<MobEffect> effect : BuiltInRegistries.MOB_EFFECT.holders().toList())
        {
            List<GenericMobEffect> effectList = new ArrayList<>();
            effectList.add(new GenericMobEffect(effect, 2, 18000)); //3级15分钟（实际等级是level+1,例如level=2的实际上是3级）
            fluidStacks.add(PotionHelper.createNBTPotion(effectList, 1000));
        }

        registration.addExtraIngredients(NeoForgeTypes.FLUID_STACK, fluidStacks);
    }

    //按配置控制本模组流体是否出现在 JEI 原料列表中（配方显示不受影响）
    @Override
    public void onRuntimeAvailable(IJeiRuntime runtime)
    {
        IIngredientManager ingredientManager = runtime.getIngredientManager();
        IEditModeConfig editModeConfig = runtime.getEditModeConfig();

        boolean showFluids = PasterDreamClientConfig.SHOW_FLUIDS_IN_JEI.get();

        for (FluidStack fluidStack : ingredientManager.getAllIngredients(NeoForgeTypes.FLUID_STACK))
        {
            ResourceLocation key = BuiltInRegistries.FLUID.getKey(fluidStack.getFluid());
            if (key == null || !PasterDreamMod.MOD_ID.equals(key.getNamespace()))
            {
                continue;
            }

            ingredientManager.createTypedIngredient(NeoForgeTypes.FLUID_STACK, fluidStack).ifPresent(typed ->
            {
                if (showFluids)
                {
                    editModeConfig.showIngredientUsingConfigFile(typed, IEditModeConfig.HideMode.WILDCARD);
                }
                else
                {
                    editModeConfig.hideIngredientUsingConfigFile(typed, IEditModeConfig.HideMode.WILDCARD);
                }
            });
        }

        // 按配置控制装满药水的灵药瓶是否出现在 JEI 原料列表（仅隐藏药水变体，空灵药瓶保留）
        boolean showPotionElixir = PasterDreamClientConfig.SHOW_POTION_ELIXIR_BOTTLES_IN_JEI.get();

        for (ItemStack stack : ingredientManager.getAllIngredients(VanillaTypes.ITEM_STACK))
        {
            if (!isPotionElixirBottle(stack))
            {
                continue;
            }

            ingredientManager.createTypedIngredient(VanillaTypes.ITEM_STACK, stack).ifPresent(typed ->
            {
                if (showPotionElixir)
                {
                    editModeConfig.showIngredientUsingConfigFile(typed, IEditModeConfig.HideMode.SINGLE);
                }
                else
                {
                    editModeConfig.hideIngredientUsingConfigFile(typed, IEditModeConfig.HideMode.SINGLE);
                }
            });
        }
    }

    /** 是否为装满药水的灵药瓶（灵药瓶物品且瓶内为成品药水流体） */
    private static boolean isPotionElixirBottle(ItemStack stack)
    {
        if (!stack.is(ModItems.ELIXIR_BOTTLE.get()))
        {
            return false;
        }
        return PotionEffectCodec.isPotionFluid(ElixirBottleItem.getElixirBottleFluidStack(stack));
    }
}
