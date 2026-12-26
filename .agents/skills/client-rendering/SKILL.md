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
- 模型类继承 `GeoModel`
- `.geo.json` → `assets/pasterdream/geo/`；`.animation.json` → `assets/pasterdream/animations/`
- 显示设置 → `models/displaysettings/`；特殊模型 → `models/custom/`

---

## 加载界面提示

- `client/LoadingTipRenderer.java` 通过 `ScreenEvent.Render.Post` 绘制 Tips。世界读取、保存和接收地形的界面识别见 [易犯错误记录](../../../document/rule/program/易犯错误记录.md)「原版世界过渡界面的 Tips 绘制」。
- `PasterDreamTipsManager.java` 维护默认提示的 `tip.pasterdream.*` 键。正文和标题通过两个语言 Provider 生成，由 `client/LoadingTipRenderer.java` 按客户端语言解析。
- `PasterDreamTips.add(String)` 接受翻译键或纯文本。未找到对应翻译时显示传入的字符串。`getDefaultTips()` 返回默认提示的翻译键。

---

## HUD

仅调整位置、比例或显示条件时从绘制代码入手。若 SAN 或融梦能量与服务端数值不一致，查 [capability](../capability/SKILL.md)。跨维度后状态效果图标丢失，先查 [worldgen](../worldgen/SKILL.md) 的传送补发流程。

- `client/MeltDreamEnergyTank.java`、`client/SanTank.java`、`client/LoseMind.java`

---

## 关键约束

- 客户端代码放 `client/`，`@EventBusSubscriber(value = Dist.CLIENT)`，服务端不可用的类（`Minecraft`、渲染器）**绝不**出现在通用路径

---

## 文件速查

| 用途 | 路径 |
|------|------|
| 渲染层 | `client/ClientSetRenderLayer.java` |
| 粒子行为 | `client/particle/` |
| 粒子注册 | `init/ModParticleTypes.java` |
| 音效注册 | `init/ModSounds.java` |
| Geo 模型 | `assets/pasterdream/geo/` |
| 动画文件 | `assets/pasterdream/animations/` |
| 模型 | `client/model/` |
| 渲染器 | `client/renderer/` |
| 泰拉剑气双面加亮纹理渲染 | `client/renderer/TerraswordWaveRenderer.java` + `helper/renderhelper/CustomRenderTypes.java` + `textures/entities/terrasword_wave.png` |
| GUI 渲染辅助 | `helper/renderhelper/` |
| GUI 组件 | `component/` |

---

## 引用文档

- `document/rule/program/架构规范.md` — 客户端分离、粒子系统、GeckoLib 集成
- [易犯错误记录](../../../document/rule/program/易犯错误记录.md)「服务端粒子的发送距离与客户端粒子设置」— 远端战技粒子的发送与客户端设置
