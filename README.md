# 帕斯特之梦: 重生

![访问次数](https://starry-trace-sky-moe-counter.vercel.app/get/@PasterDream-Reborn?theme=rule34)

![编程语言](https://img.shields.io/badge/编程语言-Java_21-blue.svg?style=for-the-badge)
![构建工具](https://img.shields.io/badge/构建工具-Gradle-green.svg?style=for-the-badge)
![MC版本](https://img.shields.io/badge/MC版本-1.21.1-yellow.svg?style=for-the-badge)
![Mod加载器](https://img.shields.io/badge/Mod加载器-NeoForge_21.1.249-orange.svg?style=for-the-badge)

<p align="center">
  <a href="README_EN.md">English</a> |
  <span>简体中文</span>
</p>

重写原版帕斯特之梦模组，基于 Minecraft NeoForge 1.21.1，从空 MDK 从零搭建。本仓库是 [`PasterDream-Reborn-forge1.20.1`](https://github.com/PasterDreamReborn-Organization/PasterDream-Reborn-forge1.20.1) 的 NeoForge 移植版；两仓库共用包名与目录结构，API 差异见 [移植总纲](document/reference/移植总纲.md)。

## 授权

本项目已获得原作者"异星之尘"的授权发布，沿用原模组 ID `pasterdream`。授权证明见 [PERMISSION_GRANTED.md](PERMISSION_GRANTED.md)。美术资源（纹理、模型、音效等）大部分来自原模组，采用 ARR 协议，版权归原作者及原模组美术贡献者所有；部分贴图已由重写团队重新绘制或全新创作，版权归重写团队所有。详见 [ASSETS_MANIFEST.md](src/main/resources/ASSETS_MANIFEST.md)。

## 协议

- **项目协议**: [PDR 协议](LICENSE.md) — 自定义协议（非开源），适用于源代码、文档，以及本模组的使用、分发、附属创作与相关内容发布。可游玩、整合包收录、个人学习；制作附属模组须事先获得书面许可并列入[已授权附属模组名单](https://github.com/PasterDreamReborn-Organization/PasterDream-Reborn-forge1.20.1/blob/master/AUTHORIZED_ADDONS.md)，即使仅通过公开 API 实现、未复制代码或资源也不例外；未列入则授权无效，授权文件留档可选；授权范围应明确适用版本和加载器；其他许可要求与限制详见协议
- **美术资源**: [ARR](src/main/resources/LICENSE_ASSETS.md) — 保留所有权利。原模组资产版权归原作者，重写团队资产版权归重写团队。详见 [资产清单](src/main/resources/ASSETS_MANIFEST.md)

## 安装信息

克隆仓库后，在 IDE 中打开即可。推荐使用 IntelliJ IDEA。

如果 IDE 中缺少库或遇到问题，可以运行以下命令：

```bash
./gradlew --refresh-dependencies  # 刷新本地缓存
./gradlew clean                   # 重置构建（不影响代码）
```

> **注意**：如果遇到中文注释乱码，请将 IDE 项目编码设置为 **UTF-8**（File → Settings → Editor → File Encodings → Project Encoding 和 Default encoding for properties files 均设为 UTF-8）。

## 构建

```bash
./gradlew runData     # 生成数据文件
./gradlew build       # 构建 Jar 包
./gradlew runClient   # 启动客户端
```

## 依赖

| 前置 | 版本要求 |
|------|----------|
| NeoForge | 21.1.249+ |
| Minecraft | 1.21.1 |
| Curios | 9.5.1+ |
| GeckoLib | 4.9.2+ |
| Patchouli | 1.21.1-93+ |
| JEI (可选) | 19.51.0.418+ |
| KubeJS (可选) | 2101.7.2+ |
| Iris (可选) | 1.8.0+ |

## 文档

项目文档见 [`document/`](document/) 目录：

- [`document/reference/上游同步记录.md`](document/reference/上游同步记录.md) — 上游同步游标：最新已同步 PR、合并提交与验证结论
- [`document/reference/archive/迁移批次记录.md`](document/reference/archive/迁移批次记录.md) — 迁移期批次记录（已归档，仅作历史查证）
- [`document/reference/迁移现状盘点.md`](document/reference/迁移现状盘点.md) — 初始盘点、来源基线与工期判断（历史参考）
- [`document/reference/移植总纲.md`](document/reference/移植总纲.md) — Forge 1.20.1 → NeoForge 1.21.1 搬运总纲与骨架方案
- [`document/design/`](document/design/) — 策划文档、命名规范与系统设计
- [`document/rule/program/`](document/rule/program/) — 代码架构规范、程序规范、目录结构组织、容器配方平衡系统、暗影难度系统、料理状态效果
- [`document/reference/`](document/reference/) — 迁移参考文档
- [`document/patchouli_books/`](document/patchouli_books/) — 帕斯特之梦旧梦归引指南书设计

## 致谢

- **原作**: 异星之尘 (Aerolite_Dust) — 感谢授权和支持
- **策划**: 拭柳喑雨 (ShiLiuYinYu)
- **程序**: 2884omgpy, ShiLiuYinYu, Garam
- **美术**: 煮饭婆 (GQ2529), Garam, 小吴 (Vulmoon_XwX), 石苔草
- **文案**: 绘星tsuki (Yumihoshi), -北旭- (bei_xu), 爱摸鱼的绫苒 (Akizuki Ayane), 月琴语
- **特别感谢**: 福米花_flow, pig

<a href="https://github.com/PasterDreamReborn-Organization/PasterDream-Reborn-neoforge/graphs/contributors">
  <img src="https://contrib.rocks/image?repo=PasterDreamReborn-Organization/PasterDream-Reborn-neoforge" />
</a>

## 其他资源

NeoForge 社区文档：https://docs.neoforged.net/  
NeoForged Discord：https://discord.neoforged.net/
