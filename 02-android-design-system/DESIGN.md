# Android Design System 总入口（Design System Entry）

> **文档定位**：本文件是 `02-android-design-system/` 的总入口，面向所有 AI 编程工具（Codex、Cursor、Claude Code、Antigravity 等）与 Android 工程师，规定**“原生 Android 界面应该长什么样”**的完整设计契约。
> **强制边界**：本目录只负责**设计规范与 Design Token 契约**，严禁混入 Jetpack Compose / Kotlin 代码实现细节；Compose 落地映射见 [03-compose-architecture/](../03-compose-architecture/COMPOSE_UI.md)，AI 执行流程见 [04-ai-workflow/](../04-ai-workflow/AI_INSTRUCTIONS.md)。

---

## 1. 体系位置与冲突裁决摘要

本体系基于 [DESIGN_PRINCIPLES.md](../01-design-foundation/DESIGN_PRINCIPLES.md) 运作，所有设计决策严格遵守以下四层优先级：

| 优先级 | 层级 | 核心文件 | 裁决规则 |
| :--- | :--- | :--- | :--- |
| **`P0`** | **Android 平台硬约束** | [ACCESSIBILITY.md](../01-design-foundation/ACCESSIBILITY.md) | `48dp × 48dp` 触控热区、对比度 `4.5:1 / 3.0:1`、`sp` + `200%` 字体缩放、TalkBack 语义、Edge-to-Edge 安全避让、Reduce Motion；**不可违背** |
| **`P1`** | **项目显式定制契约** | [PROJECT_TOKENS.json](../05-project-template/PROJECT_TOKENS.json)、[BRAND_IDENTITY.md](../05-project-template/BRAND_IDENTITY.md) | 在不违背 `P0` 的前提下，覆盖品牌色、品牌字体、圆角风格或经登记的组件例外 |
| **`P2`** | **Android Design System 基线** | 本目录（`02-android-design-system/`）及 [TOKENS.json](./TOKENS.json) | 遵循 Google Material Design 3 与 Android 官方交互习惯的默认设计规范 |
| **`P3`** | **通用体验与工艺校准** | [APPLE_HIG_REFERENCE.md](../01-design-foundation/APPLE_HIG_REFERENCE.md) | 仅用于视觉降噪、留白分组、渐进披露与设计工艺自检；**严禁覆盖 `P0–P2`** |

---

## 2. AI 按需阅读路由表

AI 在设计、审查或实施界面前，必须先读取本文件与 [TOKENS.json](./TOKENS.json)，再根据任务类型精准读取对应规范文件（避免遗漏 `P0` 约束，也避免盲目猜测数值）：

| 当前界面任务 | 必读基础与 Token | 按需加读子规范 |
| :--- | :--- | :--- |
| **全局主题与品牌换肤** | `DESIGN.md`、[TOKENS.json](./TOKENS.json) | [COLOR_SYSTEM.md](./COLOR_SYSTEM.md)、[TYPOGRAPHY.md](./TYPOGRAPHY.md)、[SHAPES_ELEVATION.md](./SHAPES_ELEVATION.md)、[BRAND_IDENTITY.md](../05-project-template/BRAND_IDENTITY.md) |
| **首页 / 信息流 / 详情页** | `DESIGN.md`、[TOKENS.json](./TOKENS.json) | [SPACING_LAYOUT.md](./SPACING_LAYOUT.md)、[TYPOGRAPHY.md](./TYPOGRAPHY.md)、[COMPONENTS.md](./COMPONENTS.md)、[ICONOGRAPHY.md](./ICONOGRAPHY.md) |
| **顶层导航与页面跳转** | `DESIGN.md`、[TOKENS.json](./TOKENS.json) | [NAVIGATION.md](./NAVIGATION.md)、[SPACING_LAYOUT.md](./SPACING_LAYOUT.md)、[MOTION.md](./MOTION.md) |
| **表单录入、筛选与弹窗反馈** | `DESIGN.md`、[TOKENS.json](./TOKENS.json) | [COMPONENTS.md](./COMPONENTS.md)、[ACCESSIBILITY.md](../01-design-foundation/ACCESSIBILITY.md)、[COLOR_SYSTEM.md](./COLOR_SYSTEM.md) |
| **平板 / 折叠屏 / 大屏适配** | `DESIGN.md`、[TOKENS.json](./TOKENS.json) | [SPACING_LAYOUT.md](./SPACING_LAYOUT.md)、[NAVIGATION.md](./NAVIGATION.md)、[MATERIAL3_REFERENCE.md](../01-design-foundation/MATERIAL3_REFERENCE.md) |
| **新页面设计提案与记录** | `DESIGN.md`、[TOKENS.json](./TOKENS.json) | [PAGE_SPECIFICATION.md](../05-project-template/PAGE_SPECIFICATION.md)、[PRODUCT_PROFILE.md](../05-project-template/PRODUCT_PROFILE.md) |

---

## 3. 体系文件总索引

### 3.1 核心设计子规范（`02-android-design-system/`）

| 文件 | 职责范围 | 核心交付内容 |
| :--- | :--- | :--- |
| [TOKENS.json](./TOKENS.json) | Design Token 单一事实来源（SSOT） | 符合 DTCG 2025.10 的 `reference → semantic → component` 三层设计变量 |
| [COLOR_SYSTEM.md](./COLOR_SYSTEM.md) | 色彩角色、表面容器与状态叠层 | M3 Color Roles、5 级 Surface Container、Light/Dark、Dynamic Color、State Layer 与禁用态 |
| [TYPOGRAPHY.md](./TYPOGRAPHY.md) | 字阶标尺、排版层级与可读性 | 15 项 Baseline Type Scale、Emphasized 扩展位、Sentence case、中文混排与 `200%` 缩放规则 |
| [SPACING_LAYOUT.md](./SPACING_LAYOUT.md) | 间距网格、安全区与自适应布局 | `4dp/8dp` 网格、`WindowSizeClass` 五档断点、Canonical Layouts、Edge-to-Edge 安全区设计 |
| [SHAPES_ELEVATION.md](./SHAPES_ELEVATION.md) | 圆角尺度与 Z 轴层级 | 7 档 Shape Scale、非对称/同心圆角、Elevation Level 0–5 与阴影克制原则 |
| [ICONOGRAPHY.md](./ICONOGRAPHY.md) | 图标家族、尺寸与语义 | Material Symbols 风格统一、视觉尺寸与 `48dp` 热区分离、着色与 RTL 镜像规则 |
| [COMPONENTS.md](./COMPONENTS.md) | 组件选用与交互状态规范 | 按钮强调层级、卡片规范、表单控件、浮层决策矩阵（Inline / Snackbar / BottomSheet / Dialog）、状态矩阵 |
| [NAVIGATION.md](./NAVIGATION.md) | 信息架构与导航容器 | Bar / Rail / Drawer 自适应切换、TopAppBar 形态、FAB 约束、返回栈与 Predictive Back |
| [MOTION.md](./MOTION.md) | 物理弹簧、时长曲线与转场 | Spring 优先原则、Duration & Easing 标尺、四大转场模式、Reduce Motion 降级 |

### 3.2 项目接入模板（`05-project-template/`）

| 文件 | 用途 |
| :--- | :--- |
| [PRODUCT_PROFILE.md](../05-project-template/PRODUCT_PROFILE.md) | 填写具体 App 的定位、用户路径、设备形态支持与主题策略 |
| [BRAND_IDENTITY.md](../05-project-template/BRAND_IDENTITY.md) | 填写品牌调性、种子色决策、字体族、视觉记忆点与 `P1` 例外登记 |
| [PROJECT_TOKENS.json](../05-project-template/PROJECT_TOKENS.json) | 覆盖 `TOKENS.json` 中品牌色与可选样式槽位的项目专属 DTCG 变量文件 |
| [PAGE_SPECIFICATION.md](../05-project-template/PAGE_SPECIFICATION.md) | 新建或改造页面时的结构化设计提案与全状态核对表 |

### 3.3 与后续技术实现和工作流层的分工

- **[03-compose-architecture/](../03-compose-architecture/THEME_ARCHITECTURE.md)**：负责将 [TOKENS.json](./TOKENS.json) 映射为 Kotlin 主题与可复用 UI 组件架构（状态提升、UDF、`WindowInsets`、Semantics 与测试）。
- **[04-ai-workflow/](../04-ai-workflow/AI_INSTRUCTIONS.md)**：负责规定 AI 如何执行 8 阶段标准开发、UI 审查（Audit）、实施、截图对比与验收。

---

## 4. Design Token 消费总契约

1. **单一事实来源（SSOT）**：所有颜色角色、字号、间距、圆角、高度与动效参数必须可追溯至 [TOKENS.json](./TOKENS.json) 中的具体键名（或经 `P1` 覆盖后的 [PROJECT_TOKENS.json](../05-project-template/PROJECT_TOKENS.json)）。
2. **禁止无依据造值**：任何规范条款与页面设计说明不得出现脱离网格的魔数（如 `13dp`、`19dp`）或无来源的十六进制色值；通用规范层**不预设任何品牌色**。
3. **跨层解耦**：本目录文档只使用设计语义名与 DTCG Token 路径（如 `semantic.spacing.cardPadding`、`component.button.minHeight`），不绑定具体代码框架语法。

---

## 5. 五段式规则阅读说明与来源标签

本目录下所有设计子规范均采用统一的 **五段式结构**：
- **设计目的**：解释规则背后的用户体验或工程原因。
- **具体规则**：明确可检查、可执行的约束条目。
- **设计依据**：标注权威来源标签与对应章节，如 `[OFFICIAL-M3]`、`[OFFICIAL-ANDROID]`、`[HIG-PRINCIPLE]`、`[DTCG-SPEC]`、`[RECOMMENDED]`、`[PROJECT-CUSTOM]`（完整定义见 [OFFICIAL_SOURCES.md](../references/OFFICIAL_SOURCES.md)）。
- **推荐值或适用范围**：给出精确 Token 引用、客观数值与生效范围。
- **例外情况**：明确允许偏离的条件与审批边界（`P0` 规则无例外）。
