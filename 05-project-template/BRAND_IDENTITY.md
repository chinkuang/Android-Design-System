# 品牌设计规范（Brand Identity Template）

> **模板使用说明**：本文件用于承接具体 App 的 **`P1` 显式定制契约**（参见 [DESIGN_PRINCIPLES.md](../01-design-foundation/DESIGN_PRINCIPLES.md)）。凡在本文件中显式声明且通过 `P0` 无障碍检查的品牌定制，优先于 `02-android-design-system/` 默认样式生效；未在本文件登记的样式，一律遵循 `02` 默认规范。

---

## 1. 品牌调性与唯一视觉记忆点（Signature Element）

- **品牌调性关键词（3 个以内）**：`[例如：冷静、高效、克制]`
- **内容风格定位**：`[例如：高密度工具风 / 留白编辑风 / 温暖生活记录风]`
- **唯一视觉记忆点（Signature Element）**：
  - `[描述本产品区别于通用 AI 模板的唯一特征，例如：极具辨识度的标题字体排版、特定卡片结构或某一个核心交互瞬间]`
  - **为什么它属于这个产品**：`[说明该视觉特征如何服务产品主题，而非无根装饰]`

---

## 2. 色彩系统配置决策

> **说明**：实际色值必须写入同目录的 [PROJECT_TOKENS.json](./PROJECT_TOKENS.json)，禁止仅在文档中写死色值而不更新 Token 文件。

- **取色来源模式**：
  - `[ ] 基于品牌 Seed Color 通过 Material Theme Builder 生成 Light / Dark 完整 Tonal Palette`
  - `[ ] Android 12+ 开启 Dynamic Color，仅在不支持设备或特定品牌区使用静态色板`
- **主色 / 辅色 / 第三色种子登记（未决定前留空，禁止随手编造）**：
  - Primary Seed：`[__待项目填写__]`（用途说明：`[仅用于主 CTA 与当前激活态]`）
  - Secondary Seed：`[__待项目填写__]`
  - Tertiary Seed：`[__待项目填写__]`
- **对比度核验记录**：
  - `onPrimary` on `primary`（Light / Dark）：`[填写实测对比度，须 >= 4.5:1]`
  - `onSurface` on `surface`（Light / Dark）：`[填写实测对比度，须 >= 4.5:1]`
  - `onSurfaceVariant` on `surface`（Light / Dark）：`[填写实测对比度，须 >= 4.5:1]`

---

## 3. 字体、圆角与图标风格选型

| 维度 | 继承基线 | 本项目选型登记 |
| :--- | :--- | :--- |
| **品牌展示字体（`reference.fontFamily.brand`）** | 系统无衬线回退 | `[填写自定义字体名称，或写“沿用系统 Roboto / 思源黑体”]` |
| **正文字体（`reference.fontFamily.plain`）** | `Roboto, sans-serif` | `[建议保持系统默认字体以保障可读性与包体积]` |
| **圆角基调（`semantic.shape.*`）** | M3 Baseline (`4/8/12/16/28dp`) | `[例如：沿用 M3 Baseline / 调整 cardDefault 为 16dp]` |
| **Material Symbols 图标风格** | 三选一统一 | `[ ] Outlined` / `[ ] Rounded` / `[ ] Sharp`（仅勾选一项） |

---

## 4. `P1` 显式例外登记表（Explicit Exceptions）

凡与 `02-android-design-system/` 默认规范不一致的决定，**必须**登记于此表，AI 才允许执行；任何例外均**不得**突破 `01-design-foundation/ACCESSIBILITY.md` 的 `P0` 红线：

| 例外编号 | 偏离的原规范条款 | 项目定制方案 | 业务 / 品牌理由 | `P0` 无障碍影响核验 |
| :--- | :--- | :--- | :--- | :--- |
| `EX-01` | `[例如：NAVIGATION.md › 默认隐藏底部导航的场景]` | `[具体做法]` | `[为什么必须偏离]` | `[已核验 48dp / 对比度 / TalkBack 无影响]` |
| `EX-02` | `—` | `—` | `—` | `—` |
