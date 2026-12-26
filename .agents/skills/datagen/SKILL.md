---
name: datagen
description: 运行或排查 runData，新增或修改数据生成 Provider，处理生成的方块状态、模型、标签、战利品表、配方、进度、世界生成或中英文翻译。手写的 Curios 槽位、粒子和音效 JSON 由对应领域处理。
---

# 数据生成器（Datagen）

所有 Provider 位于 `datagen/`，入口 `datagen/ModDataGenerator.java`。数据输出到 `src/generated/resources/`（不纳入版本控制，**不可手动编辑**）。完整目录见 `document/rule/program/目录结构组织.md`。

---

## 常用 Provider

先查 `ModDataGenerator` 中的注册和输出端。只修改配方规则、进度条件或地物配置时，先看 [recipe-container](../recipe-container/SKILL.md)、[advancement-notes](../advancement-notes/SKILL.md) 或 [worldgen](../worldgen/SKILL.md) 中对应的实现。

下表是目标职责；实际实现见 `datagen/` 下的 Provider 源码。

| Provider | 职责 |
|----------|------|
| `ModBlockStateProvider` | 方块状态与模型 |
| `ModBlockLootTablesProvider` | 方块战利品表 |
| `ModEntityLootTablesProvider` | 实体战利品表（`LootTableSubProvider`，上下文 `ENTITY`，**不用** `ApplyBonusCount`） |
| `ModBlockTagsProvider` | **必须**补全标签（挖掘工具 + 材质类型 + 功能标签 + `ANIMALS_SPAWNABLE_ON`） |
| `ModItemModelsProvider` | 物品模型（工具 `handheldItem()`、普通 `basicItem()`、刷怪蛋 `spawnEggItem()`） |
| `ModItemTagsProvider` | 物品标签（`copy()` 从方块标签同步，工具 `ItemTags.SWORDS` 等） |
| `ModEntityTypeTagsProvider` | 实体类型标签（走 datagen，**不手写 JSON**） |
| `ModBiomeTagsProvider` | 群系标签 |
| `ModFluidTagsProvider` | 流体标签 |
| `ModCompostablesProvider` | 以 `pasterdream:compostable` 物品标签生成 NeoForge 堆肥数据映射 |
| `ModRecipesProvider` | 配方 |
| `ModAdvancementProvider` | 进度 |
| `ModWorldGenProvider` | 世界生成、画作与自定义附魔定义（`DatapackBuiltinEntriesProvider`） |
| `ModEnchantmentTagsProvider` | 自定义附魔的交易、战利品、附魔台与诅咒标签 |
| `GenerateBucketItem` | 流体桶物品模型 |

语言文件：`datagen/lang/ModEnUsLangProvider.java` / `ModZhCnLangProvider.java`。加载界面提示键 `tip.pasterdream.*` 参见 [client-rendering](../client-rendering/SKILL.md)。

---

## 关键约束

- **入口事件**：NeoForge 用 `net.neoforged.neoforge.data.event.GatherDataEvent`（实现 `IModBusEvent`，用 `@EventBusSubscriber(modid = MOD_ID)` 注册，不写 `bus`）
- **1.21 目录名**多为单数：`advancement/`、`recipe/`、`loot_table/`、`structure_set/`、`template_pool/`；以 `runData` 实际输出为准
- 所有数据生成类以 `Provider` 结尾
- 标签常量定义在 `tag/`（`ModBlockTags`、`ModItemTags`、`ModEntityTypeTags`），Provider 引用常量
- 配方工具 `datagen/util/RecipeHelpers.java`（`plankFamilyRecipes` / `storageCompress` / `storageDecompress`）
- 战利品工具 `datagen/util/LootHelpers.java`
- 容器配方平衡见 [recipe-container](../recipe-container/SKILL.md)
- 粒子纹理、音效、饰品槽位标签、Curios 标签**不走 datagen**，手动维护
- 翻译值不用格式化代码控制颜色，用 `.rarity()`

---

## 运行

```
./gradlew runData
```

生成后核对 `src/generated/` 下目标 JSON 的命名空间、ID 和内容。语言或配方变更分别运行 `python tools/check_lang.py` 或 `python tools/check_item_ids.py`。

---

## 文件速查

| 用途 | 路径 |
|------|------|
| 入口 | `datagen/ModDataGenerator.java` |
| 各 Provider | `datagen/common/` |
| 语言 | `datagen/lang/` |
| 工具 | `datagen/util/` |
| 标签常量 | `tag/` |

---

## 引用文档

- `document/rule/program/目录结构组织.md` — 数据生成器输出目录、Provider 全列表
- `document/rule/program/容器配方平衡系统.md` — 配方容器平衡 datagen 写法

## 当前实现补充

- 当前仅启用已迁入内容所需 Provider；上游同步游标见 `document/reference/上游同步记录.md`。
- 先建立 `ModWorldGenProvider`，其 `getRegistryProvider()` 传递给标签、配方与战利品 Provider。
- 语言只由 `LanguageProvider` 生成；不要在 main/resources 留下同路径语言文件造成重复资源。
- 运行目录为 `build/run-data`；生成资源仍写入 `src/generated/resources`。缓存不得入包。
- `runData` 后运行 `build` 与适用的 `runGameTestServer`；源码与 JSON 可编译不能替代实际数据包加载检查。
- 批次 004 的 `ModRecipesProvider.saveNbtPreserving` 使用 `RecipeOutput` 包装原版无序 Builder 的配方对象，替换为 `NbtPreservingShapelessRecipe` 并转发 advancement / conditions；不能沿用 1.20 `FinishedRecipe` 或后处理生成 JSON。
- 当前 `nbt_preserving_shapeless` 用于无容器钛金工具和护甲的钻石装备工作台升级；新增容器配方前先迁移配平链路。有序保留配方尚未实现。
