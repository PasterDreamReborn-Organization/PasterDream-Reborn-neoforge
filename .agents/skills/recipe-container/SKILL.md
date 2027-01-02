---
name: recipe-container
description: 新增、调整或排查合成与加工配方、工艺方块、容器返还与平衡、NBT 保留、酿造、金狐交易或 JEI 展示。仅改普通储物界面或通用数据生成流程时无需使用。
---

# 配方与容器系统

核心规范，详细设计见 `document/rule/program/容器配方平衡系统.md` 与 `document/rule/program/架构规范.md`。

---

## 关键约束

- 所有配方类型集中在 `recipe/` 包，序列化器统一在 `init/ModRecipes.java` 注册
- 复杂容器方块独占子包，固定含 Block + BlockEntity + Menu + Screen + Renderer + Recipe
- 带 `craftRemainder` 的填充容器配方**必须**走容器平衡（见下）
- JEI 兼容放 `compat/jei/`，在 `ModJEIPlugin.java` 注册类别
- 通用配方框架（`recipe/genericrecipe/`）提供接口、抽象基类、Serializer 基类、MatchResult、匹配与处理工具，自定义配方优先复用

---

## 容器配方平衡

填充容器物品（如 `GLASS_JAR_OF_WATER` → 空容器 `GLASS_JAR`）作为原料时会返还空容器，产物也是容器时导致数量失衡。

- **E** = 原料中空容器数，**F** = 原料中填充容器数，**O** = 产物中填充容器数
- 平衡公式：`cancelCount = min(F, max(0, O - E))`
- `O > E + F` → 无法配平，datagen 报错；`O = E` → 天然平衡；`O < E` → 正常返还

[饮品与灵药瓶](../../../document/rule/program/架构规范.md#饮品与灵药瓶)说明了固定饮品和自带流体能力的灵药瓶如何区分。装瓶配方使用 `EmptyElixirBottleIngredient` 检查余量。

**新建有独立成品 ID 的固定填充容器**
1. 设 `craftRemainder`，饮用效果由 `IDrinkableFluid` 提供
2. 在 `ModFluidContainerRelation.java` 用 `FluidContainerRegistry.register(空容器, 流体, 量, 填充容器)` 注册关系

**datagen 写法：** 产物是填充容器的配方用 `saveContainerBalancedShapeless` / `saveContainerBalancedShaped`，校验参数 `(产物, 产物数量, 原料1, 数量1, ...)`，无需手动补空罐子。

---

## 容器工艺方块清单

| 方块 | 包 | 模式 |
|------|-----|------|
| 陶盆 | `world/block/machine/claypan/` | 独立工艺方块 |
| 梦之釜 | `world/block/machine/dreamcauldron/` | GeckoLib 渲染 |
| 梦蓄器 | `world/block/machine/dreamaccumulator/` | 按群系条件产出 |
| 研究台 | `world/block/machine/researchtable/` | Copy + Research 双模式 |
| 研钵（物品容器） | `world/item/functionitem/mortar/` | 物品/流体槽已用组件存储并接通共享框架。批次 136 由 `ModRecipesProvider.mortarRecipes` 生成全部 19 条来源 GUI 配方 |
| 金狐交易 | `recipe/GoldenFoxTradeRecipe.java` | 交易配方 |
| 精铸工坊工作台 | `world/block/machine/weaponworkshop/craftingtable/` | 数据驱动配方，强化石追加主手属性与附魔 |

---

## 新增配方类型

沿用现有类型时，从 `ModRecipesProvider` 和对应的配方辅助方法入手。涉及生成器注册或输出异常时查 [datagen](../datagen/SKILL.md)。

1. 定义配方类（无特殊逻辑复用 `genericrecipe` 基类，有特殊逻辑新建）
2. 序列化器在 `init/ModRecipes.java` 注册
3. datagen 在 `datagen/common/ModRecipesProvider.java` 生成
4. 容器配方若需保留数据，用 `saveNbtPreserving()` / `saveNbtPreservingShaped()` 包装（**1.21 注意**：`NbtPreserving*` 的实现要改为复制/迁移 DataComponents，而非旧 `CompoundTag`）。精铸工坊在消耗前复制输入快照，因为 1.21 数量归零后 `getComponents()` 返回空；强化石加成写入 `ATTRIBUTE_MODIFIERS`，附魔写入 `ENCHANTMENTS`
5. JEI 兼容：新建 `compat/jei/<recipe>/`，在 `ModJEIPlugin.java` 注册
6. `runData` 生成 JSON，检查 `src/generated/`

---

## 文件速查

| 用途 | 路径 |
|------|------|
| JEED 效果来源配方 | `src/main/resources/data/jeed/recipe/`，见[可选模组的加载条件](../../../document/rule/program/易犯错误记录.md#可选模组的配方类型未注册) |
| 通用配方框架 | `recipe/genericrecipe/` |
| 精铸工坊配方/匹配/处理 | `recipe/weaponworkshopcraftingtable/` |
| 强化石属性关系 | `helper/enhancestoneattributerelation/` |
| 配方序列化器注册 | `init/ModRecipes.java` |
| 酿造台药水与混合配方 | `init/ModPotions.java`（`RegisterBrewingRecipesEvent`） |
| 容器平衡核心 | `helper/ContainerBalanceHelper.java` |
| NBT 保留配方 | `recipe/NbtPreservingShapelessRecipe.java` / `NbtPreservingShapedRecipe.java` |
| 研钵配方 | `world/item/functionitem/mortar/MortarRecipe.java`（研磨）/ `MortarCraftingRecipe.java`（工作台） |
| 自定义原料 | `helper/pasterdreamingredient/` |
| 带流体槽容器基类 | `helper/abstractcontainermenuwithfluidslot/` |
| 调试工具的物品和流体子菜单 | `world/item/debugitem/debugtool/menu/`，复用共享流体槽同步 |
| 流体容器能力 | `helper/fluidcontainercapability/` |
| 配方 datagen | `datagen/common/ModRecipesProvider.java` |
| 配方工具 | `datagen/util/RecipeHelpers.java` |
| JEI 插件 | `compat/jei/ModJEIPlugin.java` |

---

## 引用文档

- `document/rule/program/容器配方平衡系统.md` — 平衡公式、使用、常见问题
- `document/rule/program/架构规范.md` — 各容器方块包职责、JEI 集成规范
