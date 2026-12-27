---
name: client-rendering
description: 实现或排查客户端渲染层、渲染器、GeckoLib 模型和动画、HUD 布局、粒子、音效字幕或加载提示。仅改数值同步或生成普通物品模型时无需使用。
---

# 客户端渲染

核心规范见 `document/rule/program/架构规范.md`（客户端分离 / 粒子系统 / GeckoLib 集成规范）。

---

## 渲染层

- cutout / translucent 渲染统一在 `client/ClientSetRenderLayer.java` 注册
- **不要**在 BlockStateProvider 手动设置 `renderType`

---

## 粒子

三层：类型注册、行为实现、纹理映射。

- `init/ModParticleTypes.java` 注册 `SimpleParticleType`
- `client/particle/` 下创建行为类（继承 `TextureSheetParticle`）+ 内部 Provider
- `init/ModParticles.java` 注册 `RegisterParticleProvidersEvent`
- 纹理 JSON 手动维护 `assets/pasterdream/particles/`（**不走 datagen**）
- 群系引用：`BiomeSpecialEffects.Builder.ambientParticle(new AmbientParticleSettings(particleType, probability))`

---

## 音效

- `init/ModSounds.java` 注册 `SoundEvent`
- `assets/pasterdream/sounds.json` + `sounds/<name>.ogg` 手动维护
- 调用 `level.playSound()`，优先复用原版 `SoundEvents`
- **字幕**：翻译键**不**由 SoundEvent 注册名自动推导，必须在该条目的 `"subtitle"` 字段写明 `"subtitles.pasterdream.<name>"`，否则 `WeighedSoundEvents.getSubtitle()` 为 null，永远不显示字幕（lang 里加键也没用）。字幕显示还需：开启设置-字幕、音量不为 0、且在衰减范围内

---

## GeckoLib 动画

- 动画实体/方块用 `GeoEntity` / `GeoBlockEntity` 接口
- 渲染器继承 `GeoEntityRenderer` / `GeoBlockEntityRenderer`
- 融梦水晶箱重置合盖见 `MeltDreamCrystalChestBlock.CLOSING`、`MeltDreamCrystalChestBlockModel` 与 `melt_dream_crystal_chest.animation.json` 的动画 4，调整时同步核对 `CLOSE_TICKS`。
- 模型类继承 `GeoModel`
- `.geo.json` → `assets/pasterdream/geo/`；`.animation.json` → `assets/pasterdream/animations/`
- 显示设置 → `models/displaysettings/`；特殊模型 → `models/custom/`

---

## 加载界面提示

- `client/LoadingTipRenderer.java` 在 `ScreenEvent.Render.Pre` 分流维度专属页面，普通页面在 `Render.Post` 绘制 Tips。目标世界识别与去重见 [易犯错误记录](../../../document/rule/program/易犯错误记录.md)「原版世界过渡界面的 Tips 绘制」。
- `client/DimensionLoadingRenderer.java` 的 `THEMES` 定义各维度的英文标题、描边、阴影和背景配置。两段标题共用配色。修改标题时同步核对 `client/LoadingTitle.java` 的字形覆盖。开关 `dimension_loading_screen`、标题时长和各维度的 `*_background` 见 `config/PasterDreamClientConfig.java`。背景使用方块图集纹理 ID。
- 主题进度条与等待动画见 `client/LoadingProgressBar.java`。专用材质 `textures/gui/loading_progress.png` 按枚举中的纵向偏移选取主题，左右端饰由 `PasterDreamClientConfig.DIMENSION_LOADING_BAR_STYLE` 选择（`dimension_loading_bar_style`），中段平铺。调整标题色时同步核对对应材质。条身上方的原版状态文字见 `DimensionLoadingRenderer.loadingMessage`。进度来源和显示阶段见 [架构规范](../../../document/rule/program/架构规范.md#客户端分离)。
- 梦境回主世界的 `REALITY` 主题由 `LoadingTipRenderer.onLevelLoad` 和 `DimensionLoadingRenderer.forTransition` 选择，背景配置为 `reality_background`。不要把主世界登记为普通目标主题，详见 [架构规范](../../../document/rule/program/架构规范.md#客户端分离)。
- `loading_gui_tips` 控制普通页面提示，`loading_gui_tips_position` 指定四角位置（默认 `BOTTOM_LEFT`）。`dimension_loading_tips` 独立控制专属页面标题下的居中提示。
- 单人读档开关 `dimension_loading_screen_on_world_load` 见 `LoadingTipRenderer.useSavedWorldTheme`。首屏预读见 `mixin/WorldListEntryMixin.java` 和 `client/SavedPlayerDimension.java`，读取数据和准备资源见 `DimensionLoadingRenderer.forScreen`。准备区块、接收地形和连续地形页的交接见 `LoadingTipRenderer.onScreenOpening`、`onLevelLoad` 和 `onScreenClosing`。各阶段的维度来源见 [架构规范](../../../document/rule/program/架构规范.md#客户端分离)。
- `PasterDreamTipsManager.java` 维护默认提示的 `tip.pasterdream.*` 键。正文和标题通过两个语言 Provider 生成，由 `client/LoadingTipRenderer.java` 按客户端语言解析。
- `PasterDreamTips.add(String)` 接受翻译键或纯文本。未找到对应翻译时显示传入的字符串。`getDefaultTips()` 返回默认提示的翻译键。

---

## HUD

仅调整位置、比例或显示条件时从绘制代码入手。若 SAN 或融梦能量与服务端数值不一致，查 [capability](../capability/SKILL.md)。跨维度后状态效果图标丢失，先查 [worldgen](../worldgen/SKILL.md) 的传送补发流程。

- `client/MeltDreamEnergyTank.java`、`client/SanTank.java`、`client/LoseMind.java`
- 显示开关见 `config/PasterDreamClientConfig.java`。融梦能量条先判断旁观模式。变化后显示时长见 `meltDreamEnergyBarChangeDisplayTicks`，由 `client/MeltDreamEnergyTank.java` 按玩家 tick 计时。精神值条预设 1 的下蹲和变化显示条件见 `SanTank.shouldShowPreset1`，任一满足即显示，均关闭时常驻。SAN 通过 NeoForge 附件同步，`init/ModAttachments.java` 的同步处理器在替换附件前经 `capability/san/SanSync` 分发到 `SanTank.onSanSync`，累计变化量并使用玩家 tick 计时。

---

## 关键约束

- 客户端代码放 `client/`，`@EventBusSubscriber(value = Dist.CLIENT)`，服务端不可用的类（`Minecraft`、渲染器）**绝不**出现在通用路径

---

## 文件速查

| 用途 | 路径 |
|------|------|
| 亚伦柯斯竞技场 | `LevelRendererMixin` 跳过天空和云，`client/AaroncosRainRenderer.java` 用 `ComputeFogColor` 设置灰色背景，光影启用时由 `onArenaSky` 在 `AFTER_LEVEL` 以远平面深度测试覆盖光影天空，客户端 tick 更新黑雨，`AFTER_PARTICLES` 绘制。`AaroncosArenaDimensionEffects` 的天气回调仅屏蔽原版天气。黑雨参数（横向半径 `FANCY_RADIUS` / `FAST_RADIUS`、下落周期 `FALL_CYCLE_TICKS`、上方高度 `ABOVE_CAMERA`、密度 `STREAKS_PER_COLUMN`、渐变时长 `FADE_TICKS`），专用贴图 `textures/environment/aaroncos_black_rain.png` |
| 渲染层 | `client/ClientSetRenderLayer.java` |
| 粒子行为 | `client/particle/` |
| 粒子注册 | `init/ModParticleTypes.java` |
| 音效注册 | `init/ModSounds.java` |
| Geo 模型 | `assets/pasterdream/geo/` |
| 动画文件 | `assets/pasterdream/animations/` |
| 模型 | `client/model/` |
| 渲染器 | `client/renderer/` |
| 自定义箭矢拖尾 | `world/entity/TrailArrowEntity.java` 采样，`client/ArrowTrailRenderer.java` 绘制，开关见 `PasterDreamClientConfig.CUSTOM_ARROW_TRAILS` |
| 泰拉剑气双面加亮纹理渲染 | `client/renderer/TerraswordWaveRenderer.java` + `helper/renderhelper/CustomRenderTypes.java` + `textures/entities/terrasword_wave.png` |
| GUI 渲染辅助 | `helper/renderhelper/` |
| GUI 组件 | `component/` |
| 锁链方块与物品换色 | `assets/minecraft/atlases/blocks.json`、`assets/pasterdream/textures/color_palettes/`、`ModBlockStateProvider.chainBlock`、`ModItemModelsProvider.chainItem` |

---

## 引用文档

- 自定义储物容器的金银饰边材质见 [Lootr 自定义容器](../../../document/rule/program/架构规范.md#lootr-自定义容器)，入口为 `CrateTrimRenderer`。
- `document/rule/program/架构规范.md` — 客户端分离、粒子系统、GeckoLib 集成
- [易犯错误记录](../../../document/rule/program/易犯错误记录.md)「服务端粒子的发送距离与客户端粒子设置」— 远端战技粒子的发送与客户端设置
