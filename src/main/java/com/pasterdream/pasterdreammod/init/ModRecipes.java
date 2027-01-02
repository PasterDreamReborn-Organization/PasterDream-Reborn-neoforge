package com.pasterdream.pasterdreammod.init;

import com.mojang.serialization.MapCodec;
import com.pasterdream.pasterdreammod.PasterDreamMod;
import com.pasterdream.pasterdreammod.recipe.EmptyElixirBottleIngredient;
import com.pasterdream.pasterdreammod.recipe.NbtPreservingShapedRecipe;
import com.pasterdream.pasterdreammod.recipe.NbtPreservingShapelessRecipe;
import com.pasterdream.pasterdreammod.world.block.machine.weaponworkshop.craftingtable.WeaponWorkshopCraftingTableRecipe;
import com.pasterdream.pasterdreammod.world.block.machine.weaponworkshop.craftingtable.WeaponWorkshopCraftingTableRecipeSerializer;
import com.pasterdream.pasterdreammod.world.item.functionitem.mortar.MortarCraftingRecipe;
import com.pasterdream.pasterdreammod.world.item.functionitem.mortar.MortarRecipe;
import com.pasterdream.pasterdreammod.world.item.functionitem.mortar.MortarRecipeSerializer;
import com.pasterdream.pasterdreammod.world.block.machine.claypan.ClaypanRecipe;
import com.pasterdream.pasterdreammod.world.block.machine.claypan.ClaypanRecipeSerializer;
import com.pasterdream.pasterdreammod.world.block.machine.researchtable.ResearchTableCopyRecipe;
import com.pasterdream.pasterdreammod.world.block.machine.researchtable.ResearchTableCopyRecipeSerializer;
import com.pasterdream.pasterdreammod.world.block.machine.researchtable.ResearchTableResearchRecipe;
import com.pasterdream.pasterdreammod.world.block.machine.researchtable.ResearchTableResearchRecipeSerializer;
import com.pasterdream.pasterdreammod.world.block.machine.dreamcauldron.DreamCauldronRecipe;
import com.pasterdream.pasterdreammod.world.block.machine.dreamcauldron.DreamCauldronRecipeSerializer;
import com.pasterdream.pasterdreammod.world.block.machine.dreamaccumulator.DreamAccumulatorRecipe;
import com.pasterdream.pasterdreammod.world.block.machine.dreamaccumulator.DreamAccumulatorRecipeSerializer;
import com.pasterdream.pasterdreammod.world.block.machine.shadowblastfurnace.ShadowBlastFurnaceRecipe;
import com.pasterdream.pasterdreammod.world.block.machine.shadowblastfurnace.ShadowBlastFurnaceRecipeSerializer;
import com.pasterdream.pasterdreammod.world.block.functionblock.portal.dyedreamcrack.DyedreamContaminationRecipe;
import com.pasterdream.pasterdreammod.world.block.functionblock.portal.dyedreamcrack.DyedreamContaminationRecipeSerializer;
import com.pasterdream.pasterdreammod.recipe.GoldenFoxTradeRecipe;
import com.pasterdream.pasterdreammod.recipe.GoldenFoxTradeRecipeSerializer;
import net.minecraft.core.registries.Registries;
import net.minecraft.world.item.crafting.RecipeSerializer;
import net.minecraft.world.item.crafting.RecipeType;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.neoforge.common.crafting.IngredientType;
import net.neoforged.neoforge.registries.NeoForgeRegistries;
import net.neoforged.neoforge.registries.DeferredHolder;
import net.neoforged.neoforge.registries.DeferredRegister;

/**
 * 配方类型与序列化器注册中心。
 *
 * <p>对应 Forge 1.20.1 源仓库的 {@code init/ModRecipes.java}。
 */
public class ModRecipes {
    private static final DeferredRegister<IngredientType<?>> INGREDIENT_TYPES =
            DeferredRegister.create(NeoForgeRegistries.Keys.INGREDIENT_TYPES, PasterDreamMod.MOD_ID);

    public static final DeferredHolder<IngredientType<?>, IngredientType<EmptyElixirBottleIngredient>> EMPTY_ELIXIR_BOTTLE =
            INGREDIENT_TYPES.register("empty_elixir_bottle", () -> new IngredientType<>(MapCodec.unit(EmptyElixirBottleIngredient.INSTANCE)));

    public static final DeferredRegister<RecipeSerializer<?>> RECIPE_SERIALIZERS =
            DeferredRegister.create(Registries.RECIPE_SERIALIZER, PasterDreamMod.MOD_ID);

    public static final DeferredRegister<RecipeType<?>> RECIPE_TYPES =
            DeferredRegister.create(Registries.RECIPE_TYPE, PasterDreamMod.MOD_ID);

    public static final DeferredHolder<RecipeSerializer<?>, NbtPreservingShapelessRecipe.Serializer> NBT_PRESERVING_SHAPELESS_SERIALIZER =
            RECIPE_SERIALIZERS.register("nbt_preserving_shapeless", NbtPreservingShapelessRecipe.Serializer::new);

    public static final DeferredHolder<RecipeSerializer<?>, NbtPreservingShapedRecipe.Serializer> NBT_PRESERVING_SHAPED_SERIALIZER =
            RECIPE_SERIALIZERS.register("nbt_preserving_shaped", NbtPreservingShapedRecipe.Serializer::new);

    public static final DeferredHolder<RecipeType<?>, RecipeType<WeaponWorkshopCraftingTableRecipe>> WEAPON_WORKSHOP_CRAFTING_TABLE =
            RECIPE_TYPES.register("weapon_workshop_crafting_table", () -> new RecipeType<>() {});

    public static final DeferredHolder<RecipeSerializer<?>, WeaponWorkshopCraftingTableRecipeSerializer> WEAPON_WORKSHOP_CRAFTING_TABLE_SERIALIZER =
            RECIPE_SERIALIZERS.register("weapon_workshop_crafting_table", WeaponWorkshopCraftingTableRecipeSerializer::new);

    public static final DeferredHolder<RecipeType<?>, RecipeType<MortarRecipe>> MORTAR =
            RECIPE_TYPES.register("mortar", () -> new RecipeType<>() {});

    public static final DeferredHolder<RecipeSerializer<?>, MortarRecipeSerializer> MORTAR_SERIALIZER =
            RECIPE_SERIALIZERS.register("mortar", MortarRecipeSerializer::new);

    public static final DeferredHolder<RecipeSerializer<?>, MortarCraftingRecipe.Serializer> MORTAR_CRAFTING_SERIALIZER =
            RECIPE_SERIALIZERS.register("mortar_crafting", MortarCraftingRecipe.Serializer::new);

    public static final DeferredHolder<RecipeType<?>, RecipeType<ClaypanRecipe>> CLAYPAN =
            RECIPE_TYPES.register("claypan", () -> new RecipeType<>() {});

    public static final DeferredHolder<RecipeSerializer<?>, ClaypanRecipeSerializer> CLAYPAN_SERIALIZER =
            RECIPE_SERIALIZERS.register("claypan", ClaypanRecipeSerializer::new);

    public static final DeferredHolder<RecipeType<?>, RecipeType<ResearchTableCopyRecipe>> RESEARCH_TABLE_COPY =
            RECIPE_TYPES.register("research_table_copy", () -> new RecipeType<>() {});

    public static final DeferredHolder<RecipeType<?>, RecipeType<ResearchTableResearchRecipe>> RESEARCH_TABLE_RESEARCH =
            RECIPE_TYPES.register("research_table_research", () -> new RecipeType<>() {});

    public static final DeferredHolder<RecipeSerializer<?>, ResearchTableCopyRecipeSerializer> RESEARCH_TABLE_COPY_SERIALIZER =
            RECIPE_SERIALIZERS.register("research_table_copy", ResearchTableCopyRecipeSerializer::new);

    public static final DeferredHolder<RecipeSerializer<?>, ResearchTableResearchRecipeSerializer> RESEARCH_TABLE_RESEARCH_SERIALIZER =
            RECIPE_SERIALIZERS.register("research_table_research", ResearchTableResearchRecipeSerializer::new);

    public static final DeferredHolder<RecipeType<?>, RecipeType<DreamCauldronRecipe>> DREAM_CAULDRON =
            RECIPE_TYPES.register("dream_cauldron", () -> new RecipeType<>() {});

    public static final DeferredHolder<RecipeSerializer<?>, DreamCauldronRecipeSerializer> DREAM_CAULDRON_SERIALIZER =
            RECIPE_SERIALIZERS.register("dream_cauldron", DreamCauldronRecipeSerializer::new);

    public static final DeferredHolder<RecipeType<?>, RecipeType<DreamAccumulatorRecipe>> DREAM_ACCUMULATOR =
            RECIPE_TYPES.register("dream_accumulator", () -> new RecipeType<>() {});

    public static final DeferredHolder<RecipeSerializer<?>, DreamAccumulatorRecipeSerializer> DREAM_ACCUMULATOR_SERIALIZER =
            RECIPE_SERIALIZERS.register("dream_accumulator", DreamAccumulatorRecipeSerializer::new);

    public static final DeferredHolder<RecipeType<?>, RecipeType<ShadowBlastFurnaceRecipe>> SHADOW_BLAST_FURNACE =
            RECIPE_TYPES.register("shadow_blast_furnace", () -> new RecipeType<>() {});

    public static final DeferredHolder<RecipeSerializer<?>, ShadowBlastFurnaceRecipeSerializer> SHADOW_BLAST_FURNACE_SERIALIZER =
            RECIPE_SERIALIZERS.register("shadow_blast_furnace", ShadowBlastFurnaceRecipeSerializer::new);

    public static final DeferredHolder<RecipeType<?>, RecipeType<DyedreamContaminationRecipe>> DYEDREAM_CONTAMINATION =
            RECIPE_TYPES.register("dyedream_contamination", () -> new RecipeType<>() {});

    public static final DeferredHolder<RecipeSerializer<?>, DyedreamContaminationRecipeSerializer> DYEDREAM_CONTAMINATION_SERIALIZER =
            RECIPE_SERIALIZERS.register("dyedream_contamination", DyedreamContaminationRecipeSerializer::new);

    public static final DeferredHolder<RecipeType<?>, RecipeType<GoldenFoxTradeRecipe>> GOLDEN_FOX_TRADE =
            RECIPE_TYPES.register("golden_fox_trade", () -> new RecipeType<>() {});

    public static final DeferredHolder<RecipeSerializer<?>, GoldenFoxTradeRecipeSerializer> GOLDEN_FOX_TRADE_SERIALIZER =
            RECIPE_SERIALIZERS.register("golden_fox_trade", GoldenFoxTradeRecipeSerializer::new);

    public static void register(IEventBus eventBus) {
        INGREDIENT_TYPES.register(eventBus);
        RECIPE_SERIALIZERS.register(eventBus);
        RECIPE_TYPES.register(eventBus);
    }

    private ModRecipes() {
    }
}
