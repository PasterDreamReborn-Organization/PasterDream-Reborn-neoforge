---
name: entity
description: 新增或排查生物、弹射物、自定义箭矢等实体，处理 EntityType 注册、AI、属性、命中、掉落、刷怪蛋和自然生成。纯模型或动画问题用 client-rendering，方块实体 BlockEntity 不属此范围。
---

# 实体系统

核心规范见 `document/rule/program/架构规范.md` 与 `document/rule/program/目录结构组织.md`。

---

## 关键约束

- 实体类放 `world/entity/`，模型放 `client/model/`，渲染器放 `client/renderer/`
- 实体类型在 `init/ModEntities.java` 注册（`DeferredRegister<EntityType<?>>`）
- **渲染器统一在 `init/ModEntityRenderer.java` 注册**（参照 `ModBlockEntityRenderer` 模式），不要在主类零散注册
- 实体属性在 `ModEntities.registerAttributes()` 注册
- GeckoLib 实体：模型 `GeoModel`、渲染器 `GeoEntityRenderer`；非 GeckoLib 可用原版模型（如 `ChickenModel`）
- 实体纹理放在 `textures/entities/`，核对模型或渲染器返回的资源路径（含 GeckoLib）
- `init()` 方法中注册 `SpawnPlacements`

---

## 强化弹射物与光灵箭

- 武器强化箭（当前为 `FluffyWindArrowEntity`）在能量充足时必须统一创建自定义箭实体，**不能因弹药是光灵箭（`Items.SPECTRAL_ARROW`）而退回原版实体**，否则会出现能量已扣但强化未生效
- 自定义箭实体通过同步的弹药栈识别光灵箭：命中施加 200 tick `GLOWING`，渲染器按弹药选用原版 `spectral_arrow.png` 贴图，并保留光灵箭拾取物
- 弹药同步使用 `SynchedEntityData`，客户端渲染不能只读 `getPickupItemStackOrigin()`（该字段不参与实体同步）

---

## 刷怪蛋

- `init/ModItems.java` 注册刷怪蛋（NeoForge 用原版 `net.minecraft.world.item.SpawnEggItem`，构造 `(EntityType, 底色, 斑点色, Properties)`，以 1.21 API 为准；不再有 `ForgeSpawnEggItem`）
- 模型用 `spawnEggItem()` 辅助方法（父模型 `minecraft:item/template_spawn_egg`），在 `ModItemModelsProvider` 调用
- 放入 `PASTERDREAM_DREAM_DEBUG_TAB`（调试物品栏）
- 颜色：第一参底色，第二参斑点色

---

## 战利品表

- `datagen/common/ModEntityLootTablesProvider.java`（`LootTableSubProvider`，上下文 `ENTITY`）
- 在 `ModDataGenerator` 的 `LootTableProvider` 加 `SubProviderEntry`
- **不要**用 `ApplyBonusCount` / 时运函数——`ENTITY` 上下文缺 `tool` 参数会导致 datagen 失败

---

## 自然生成（群系修饰符）

- `worldgen/biome/ModBiomeModifierProvider.java` 用 `addSpawns()`，标签 `neoforge:add_spawns`（原 `forge:add_spawns`）
- 生成条件方块**必须**在 `BlockTags.ANIMALS_SPAWNABLE_ON` 标签（`ModBlockTagsProvider` 维护）
- 原版 `customSpawners`（流浪商人、幻翼、巡逻队、猫、村庄袭击）只在主世界注入；其他维度要复用这些生成器，可在 `LevelTickEvent.Post` 里按维度手动 `tick`，参考 `event/DyedreamWanderingTraderSpawner.java`

---

## 暗影生物

- 实现 `IShadowMob` 标记接口
- 加入 `#pasterdream:shadow_mob` 实体标签（`ModEntityTypeTags`）
- 难度相关逻辑见 [shadow-difficulty](../shadow-difficulty/SKILL.md)
- 远离营火：`TerrorbeakEntity` / `ShadowHandEntity` 复用 `world/entity/goal/AvoidLitCampfireGoal`（节流方块扫描 + `MoveControl` 直线逃离，不触发寻路）

---

## 文件速查

| 用途 | 路径 |
|------|------|
| BOSS 受击 | `world/entity/IBossDamageLimited.java`、`event/BossDamageEvents.java`，见[限伤顺序与接入](../../../document/rule/program/架构规范.md#boss-限伤) |
| 父子类共享同步字段 | `world/entity/aaroncos/AbstractAaroncosEntity.java`，见[同名静态字段问题](../../../document/rule/program/易犯错误记录.md#实体父类与子类的同名静态同步字段) |
| 亚伦柯斯黑雨 | `world/entity/aaroncos/AbstractAaroncosEntity.java` 的低血量判定与 `world/dimension/AaroncosArenaWorldDimension.java` 的双手同步 |
| 实体实现 | `world/entity/` |
| 实体类型注册 | `init/ModEntities.java` |
| 渲染器注册 | `init/ModEntityRenderer.java` |
| 模型 | `client/model/` |
| 渲染器 | `client/renderer/` |
| 实体战利品表 | `datagen/common/ModEntityLootTablesProvider.java` |
| 实体标签 | `datagen/common/ModEntityTypeTagsProvider.java` |
| 生成修饰符 | `worldgen/biome/ModBiomeModifierProvider.java` |
| 生成事件 | `event/ModMobSpawnEvents.java` |
| 掉落修改 | `event/ModMobDrops.java` |

---

## 引用文档

- `document/rule/program/架构规范.md` — entity 模块职责
- [易犯错误记录](../../../document/rule/program/易犯错误记录.md) — 高速定向弹射物的命中判定与客户端插值
- [client-rendering](../client-rendering/SKILL.md) — 渲染器与模型细节
- [shadow-difficulty](../shadow-difficulty/SKILL.md) — 暗影生物难度
