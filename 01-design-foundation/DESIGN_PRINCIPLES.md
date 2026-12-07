# 核心设计原则（Design Principles）

> **文档定位**：本文件是 `Android-Design-System` 的最高设计宪法，确立核心设计哲学、四层依据分工、规则冲突裁决优先级，以及“设计契约与代码实现解耦”的架构原则。

---

## 1. 体系定位与适用边界

- **目标平台与技术栈**：专门面向 **Kotlin + Jetpack Compose + Material Design 3** 的原生 Android 应用开发，暂不涵盖 iOS、Flutter、React Native 或 Web。
- **基础设施属性**：本体系不是某个具体 App 的 UI 开发任务，而是面向未来所有原生 Android 项目的长期可复用设计标准与 AI 执行基准。
- **不预设内容原则**：在设计体系层面**不预设品牌色**、**不预设具体业务页面**、**不编造无官方依据的设计数值**；具体产品的品牌色与专属定制通过后续 `05-project-template/` 注入。

---

## 2. 四层依据职责分工

本体系不混合不同平台的组件规则，而是按职责划分四个独立层次：

| 层次 | 依据来源 | 核心职责 | 严禁越界行为 |
| :--- | :--- | :--- | :--- |
| **通用体验与设计工艺层** | **Apple Human Interface Guidelines** | 提供信息层级、视觉平衡、留白克制、交互反馈与设计细节工艺的通用原则 | **严禁**引入 iOS 专属控件、导航栏、手势、单位或平台视觉特效 |
| **Android 视觉与组件层** | **Google Material Design 3** | 作为 Android UI 的主要设计依据：Color Scheme、Typography、Shape、Elevation、Components、Navigation、Motion、Adaptive Design | 不得脱离具体组件语义随意发明无法在 M3 体系中落地的交互范式 |
| **Android 平台与实现层** | **Android Developers + Jetpack Compose** | 负责平台硬约束（Window Insets、Accessibility、Responsive UI、Predictive Back、Performance、Lifecycle）及声明式 UI 与状态管理实现 | 不得将业务状态、API 模型耦合进通用设计系统组件 |
| **设计变量数据层** | **Design Tokens Community Group (DTCG)** | 以标准 JSON 格式统一管理颜色、字体、间距、圆角、高度与动效变量，实现跨工具交换与单一事实来源（SSOT） | 不得在业务 UI 代码中绕过 Token 硬编码颜色、字号或魔数间距 |

---

## 3. 冲突裁决优先级（P0 → P1 → P2 → P3）

当多条规则同时作用于同一界面决策并产生冲突时，必须严格按以下优先级自上而下裁决：

| 优先级 | 层级名称 | 依据来源 | 裁决效力 |
| :--- | :--- | :--- | :--- |
| **`P0`（不可违背）** | **Android 平台硬约束** | Android Developers 官方开发与无障碍规范 | 任何情况下不可妥协；违反即构成阻断级（`Critical`）缺陷 |
| **`P1`（显式覆盖）** | **项目定制契约** | 具体项目的 `05-project-template/` 文档化配置（如 `PROJECT_TOKENS.json`） | 在不违背 `P0` 的前提下，允许覆盖默认品牌色、字体族、圆角风格或经记录的组件变体 |
| **`P2`（默认基线）** | **Android Design System 与 Material Design 3** | [DESIGN.md](../02-android-design-system/DESIGN.md)（`02-android-design-system/`）与 M3 官方标准 | 未被 `P1` 显式覆盖时，全部界面结构、组件选用、字号与间距一律遵循本层规范 |
| **`P3`（审美校准）** | **Apple HIG 通用设计理念** | `01-design-foundation/APPLE_HIG_REFERENCE.md` | 用于校准视觉降噪、留白节奏、信息主次与工艺细节；**严禁覆盖 `P0–P2`** |

### 典型冲突裁决示范

1. **品牌审美 vs 可读性对比度**：项目品牌浅灰文字仅达 `2.8:1` 对比度，但品牌规范要求保持该灰色 → **`P0` 胜出**，必须调整色阶以满足正文 `>= 4.5:1` 对比度底线。
2. **Apple 习惯 vs Android 导航**：设计参考了 iOS 居中大标题或带返回文字的左上角标签按钮，且把 5 个复杂操作塞进底部栏 → **`P2` 胜出**，采用 Android M3 `TopAppBar` 与标准返回图标，遵循 Android 导航与操作归属规范。
3. **项目圆角定制 vs M3 默认圆角**：某项目在品牌规范中显式约定卡片统一采用 `16dp` 大圆角以匹配品牌调性（未影响触控与可读性） → **`P1` 胜出**，通过项目 Token 覆盖 `medium` 圆角，且必须记录在案。

---

## 4. 六大核心设计原则

以下六项原则均采用本体系标准的 **五段式结构** 编写：

### 原则 1：清晰的信息层级与单一页面焦点（Clarity & Hierarchy）
- **设计目的**：让用户在进入屏幕的瞬间就能识别“当前页面唯一核心任务（Thesis）”、内容主次以及下一步可执行操作。
- **具体规则**：每个页面必须有明确的一级视觉焦点；通过字号/字重对比、表面容器色阶（`surfaceContainer`）与分组留白建立 2–3 个清晰层级，避免把次要信息与核心 CTA 置于同等视觉权重。
- **设计依据**：`[HIG-PRINCIPLE]` *Purpose & Simplicity*；`[OFFICIAL-M3]` *Typography & Color Roles*。
- **适用范围**：所有信息展示页、表单页、仪表盘与详情页。
- **例外情况**：高密度专业工具类界面（如实时监控台）可在明确标注 `[PROJECT-CUSTOM]` 后提升信息密度，但仍须保留清晰分组边界。

### 原则 2：平台原生感与一致性（Android Familiarity & Consistency）
- **设计目的**：降低用户跨应用学习成本，确保交互行为与 Android 系统手势、系统栏和用户心智模型完全一致。
- **具体规则**：顶层导航、应用栏、弹窗、返回手势、系统权限引导与深浅色响应必须符合 Android 与 M3 规范；同一产品内相同语义的组件、文案和反馈机制必须保持跨页面一致。
- **设计依据**：`[OFFICIAL-ANDROID]` *Core App Quality & Predictive Back*；`[OFFICIAL-M3]` *Navigation & Components*；`[HIG-PRINCIPLE]` *Familiarity*（含义为遵循目标平台而非强行移植他平台习惯）。
- **适用范围**：全局导航架构、系统栏适配、标准交互控件及跨设备形态（手机/平板/折叠屏）。
- **例外情况**：仅当品牌专属核心组件能提供明确不可替代的功能价值且保留无障碍与手势兼容性时，允许在 `P1` 登记自定义组件。

### 原则 3：克制、留白与去冗余（Simplicity & Restraint）
- **设计目的**：消除装饰性噪音与模板化堆砌，让品牌表达服务于内容而非淹没内容。
- **具体规则**：遵循“减法优先”与渐进披露原则（Progressive Disclosure）；一屏只在一个最核心的位置释放强视觉强调，品牌主色留给关键行动号召与激活状态；删除不传递真实结构信息的装饰编号、多余分割线与无意义渐变。
- **设计依据**：`[HIG-PRINCIPLE]` *Simplicity & Craft*；`[OFFICIAL-M3]` *Layout & Color Accent Restraint*。
- **适用范围**：所有首屏、卡片列表、引导页与弹窗内容排布。
- **例外情况**：品牌宣传/Onboarding 欢迎页可适度增加展示性视觉元素，但不得遮挡关键引导操作。

### 原则 4：默认无障碍与全场景包容（Accessibility by Default）
- **设计目的**：确保不同视力、听力、运动能力、设备尺寸与环境光照下的用户均能完整、尊严地使用应用。
- **具体规则**：将 `48dp × 48dp` 最小触控热区、WCAG AA 对比度（`4.5:1` / `3:1`）、`200%` 字体缩放存活能力、TalkBack 语义描述、非纯色状态传达与减弱动效降级作为前置硬指标，而非上线前补丁。
- **设计依据**：`[OFFICIAL-ANDROID]` *Accessibility in Jetpack Compose*；`[OFFICIAL-M3]` *Accessibility*；`[HIG-PRINCIPLE]` *Flexibility*。
- **适用范围**：全量页面、自定义组件、主题配色与动效设计（不可豁免的 `P0` 约束）。
- **例外情况**：**无例外**。

### 原则 5：即时、可预期且可恢复的交互反馈（Responsive & Forgiving Feedback）
- **设计目的**：让用户的每次操作都有明确回应，并减少误操作带来的焦虑与数据损失。
- **具体规则**：触发操作后立即给出状态反馈（按压水波纹、加载占位/进度指示）；常规可逆操作优先采用界面内联反馈或 `Snackbar` + 撤销（Undo），仅在不可逆、高风险操作时使用 `AlertDialog` 确认。
- **设计依据**：`[OFFICIAL-M3]` *Interaction States & Snackbar/Dialog*；`[HIG-PRINCIPLE]` *Agency & Feedback*。
- **适用范围**：所有表单提交、列表删改、异步请求与权限触发路径。
- **例外情况**：涉及资金交易、账号注销或法律合规确认的操作必须保留显式阻断确认，不可仅靠 Undo 替代。

### 原则 6：规范与实现解耦、Token 单一事实来源（Decoupled SSOT Architecture）
- **设计目的**：防止设计规则与 Compose 代码纠缠，保证未来 Compose SDK 升级或品牌换肤时设计体系长期可演进。
- **具体规则**：设计契约层（[02-android-design-system/](../02-android-design-system/DESIGN.md)）只规定视觉与交互语义“应该是什么”（含 DTCG `TOKENS.json`）；代码架构层（[03-compose-architecture/](../03-compose-architecture/COMPOSE_UI.md)）负责将 Token 映射至 `MaterialTheme` 与组件 API。禁止在业务页面散落裸色值、裸字号或未对齐网格的间距常量。
- **设计依据**：`[DTCG-SPEC]` *Format Module 2025.10*；`[OFFICIAL-ANDROID]` *Compose Architecture & Theming*；`[RECOMMENDED]` *Single Source of Truth*。
- **适用范围**：Design Token 管理、主题封装、公共组件库与页面实施。
- **例外情况**：一次性动画微调或极其特殊的局部视觉偏移若无法抽象为通用 Token，必须以显式注释说明原因。

---

## 5. 规范文档编写与溯源约定

从 Phase 2 起，所有规范文档与 AI 审查输出必须严格遵守以下工程契约：

1. **五段式规则模板**：`02` 与 `03` 目录中的每项核心规则必须明确：**设计目的**、**具体规则**、**设计依据（含来源标签）**、**推荐值或适用范围**、**例外情况**。
2. **强制来源标签**：必须使用 [OFFICIAL_SOURCES.md](../references/OFFICIAL_SOURCES.md) 定义的标准标签（`[OFFICIAL-ANDROID]`、`[OFFICIAL-M3]`、`[HIG-PRINCIPLE]`、`[DTCG-SPEC]`、`[RECOMMENDED]`、`[PROJECT-CUSTOM]`）。
3. **绝对职责边界**：
   - 设计契约层（`02-android-design-system/`）**不得出现** `RoundedCornerShape`、`LazyColumn`、`Modifier` 等 Jetpack Compose 代码标识符；
   - 技术实现层（`03-compose-architecture/`）**不得重新发明**脱离 Token 的主观视觉数值，必须逐项消费 Token 契约。
