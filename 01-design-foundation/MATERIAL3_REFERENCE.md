# Material Design 3 与 Android 官方设计依据（Material 3 Reference）

> **文档定位**：本文件汇总 **Material Design 3 (`[OFFICIAL-M3]`)** 与 **Android Developers (`[OFFICIAL-ANDROID]`)** 以及 **DTCG (`[DTCG-SPEC]`)** 的核心技术设计依据，作为 Phase 2 制定 `02-android-design-system/` 设计规范与 `TOKENS.json` 的直接理论基础。

---

## 1. Material Design 3 核心理念

Material Design 3（Material You）建立在三大核心支柱之上 `[OFFICIAL-M3]`：

1. **个性化（Personalization）**：通过系统级 Dynamic Color（动态取色）与语义化色彩角色，使应用自然融入用户的设备壁纸与系统主题，同时保留品牌专属定制通道。
2. **自适应（Adaptiveness）**：设计不再绑定固定手机屏幕，而是以窗口尺寸分类（`WindowSizeClass`）驱动布局、导航形态与多窗格展开，平滑覆盖手机、折叠屏、平板与桌面窗口。
3. **表现力（Expressiveness）**：在功能清晰和无障碍可控的前提下，通过色彩对比、排版层级、圆角比例与基于物理弹簧的动效传递产品气质（含 M3 Expressive 对 Emphasized 字体与灵动形变能力的演进扩展）。

---

## 2. M3 核心设计子系统依据总览

> 说明：以下内容仅确立官方机制与客观基准骨架；本阶段**不预设**任何具体品牌色或主观数值。

### 2.1 Color System（色彩与表面容器体系）

- **HCT 色彩空间与 Tonal Palette**：M3 基于感知均匀的 **HCT（Hue, Chroma, Tone）** 模型构建色板，确保不同色相在相同 Tone（明度阶梯）下具备可预测的视觉亮度与对比度配对关系 `[OFFICIAL-M3]`。
- **语义色彩角色（Color Roles）**：色彩不按“蓝色/灰色”命名，而按功能语义划分：
  - **Accent 组**：`primary` / `onPrimary` / `primaryContainer` / `onPrimaryContainer`（以及 `secondary`、`tertiary` 同构组），承担核心行动号召、选中态与辅助强调。
  - **Error 组**：`error` / `onError` / `errorContainer` / `onErrorContainer`，专用于错误与破坏性警示。
  - **Surface 与容器阶梯（替代旧版 Surface Tint 叠层）**：M3 现行规范采用 `surface`、`surfaceDim`、`surfaceBright` 搭配 5 级容器角色——`surfaceContainerLowest`、`surfaceContainerLow`、`surfaceContainer`（默认标准容器）、`surfaceContainerHigh`、`surfaceContainerHighest`——通过明度微差建立视觉分组与层级，已弃用早期版本中靠半透明主色叠加来区分高度的做法 `[OFFICIAL-M3]`。
  - **Outline 与 Inverse 组**：`outline`（控件边框）、`outlineVariant`（分割线与弱边界）、`inverseSurface` / `inverseOnSurface` / `inversePrimary`（用于 Snackbar 等反色浮层）。
- **Light / Dark 与 Dynamic Color 策略**：所有界面必须同时支持浅色与深色主题；在 Android 12+ 上可支持系统 Dynamic Color 映射，同时允许项目在品牌一致性优先时通过 `05` 模板锁定品牌静态色板 `[OFFICIAL-ANDROID]` `[OFFICIAL-M3]`。

### 2.2 Typography System（字体排印体系）

- **5 角色 × 3 尺寸结构**：M3 Baseline Type Scale 由 **Display、Headline、Title、Body、Label** 五大功能角色，各配 **Large、Medium、Small** 三个尺寸共 15 项基础样式构成（详见 [OFFICIAL_SOURCES.md](../references/OFFICIAL_SOURCES.md#41-m3-baseline-type-scale15-项标准字号标尺)） `[OFFICIAL-M3]`。
- **Emphasized 扩展定位**：M3 Expressive 提供 15 项加粗强调（Emphasized）样式用于强标题与选中态表达，Phase 2 将保留语义扩展位，默认以 15 项 Baseline 为主干 `[OFFICIAL-M3]`。
- **Android 字体单位与缩放**：所有文本字号与行高必须使用 **`sp`**（可缩放像素），以适配 Android 14+ 引入的**非线性字体缩放**（最高 `200%` 时小字放大、大字适度收敛以防版面崩溃） `[OFFICIAL-ANDROID]`。
- **英文大小写规范**：Material Design 3 官方统一采用 **Sentence case（句首字母大写，其余小写，专有名词除外）** 应用于按钮、Tab、TopAppBar 与列表标题，确保自然、克制的阅读体验 `[OFFICIAL-M3]`。
- **中文与多语言适配提醒**：中文字体无大小写区分且笔画密度高于拉丁字母，在 Phase 2 制定 `TYPOGRAPHY.md` 时须结合 M3 行高标尺验证中文混排呼吸感与不截断性 `[RECOMMENDED]`。

### 2.3 Shape & Elevation System（圆角与高度层级）

- **Shape Scale（7 档基础圆角）**：`None (0dp)`、`Extra Small (4dp)`、`Small (8dp)`、`Medium (12dp)`、`Large (16dp)`、`Extra Large (28dp)`、`Full (50%)`。圆角用于表达组件家族归属与可交互层级（M3 Expressive 另提供更丰富的形变库供按需扩展） `[OFFICIAL-M3]`。
- **Elevation（Level 0–5）**：限定为 6 个精确高度层级：`Level 0 (0dp)`、`Level 1 (1dp)`、`Level 2 (3dp)`、`Level 3 (6dp)`、`Level 4 (8dp)`、`Level 5 (12dp)` `[OFFICIAL-M3]`。
- **层级表达原则**：M3 倡导**优先利用 `surfaceContainer` 明度阶梯区分内容区块**，阴影仅用于确实脱离基准平面的浮层或交互态（如 `AlertDialog`、FAB、拖拽态、`ModalBottomSheet`），避免满屏重阴影造成的视觉浑浊 `[OFFICIAL-M3]`。

### 2.4 Motion System（动效体系）

- **物理弹簧优先（Spring Physics）**：M3（尤其 M3 Expressive）强调基于刚度（Stiffness）与阻尼（Damping）的弹簧物理动效，使中断与手势衔接自然连贯，而非机械的固定时间线性补间 `[OFFICIAL-M3]`。
- **Duration 与 Easing 兜底 Token**：针对非物理位移类过渡（如透明度淡入淡出、颜色渐变），M3 定义了 Short / Medium / Long / Extra Long 时长分级以及 Standard / Emphasized 缓动曲线 `[OFFICIAL-M3]`。
- **克制与可关闭**：动效必须服务于空间连续性、状态反馈与注意力引导，并强制响应系统减弱动画设置 `[OFFICIAL-ANDROID]` `[OFFICIAL-M3]`。

### 2.5 Components & Navigation System（组件与导航体系）

- **按窗口宽度自适应切换顶层导航**：
  - **Compact (`< 600dp`)**：底部 `NavigationBar`（推荐 3–5 个一级目的地，严禁塞入超过 5 项或纯功能按钮）。
  - **Medium (`600dp–839dp`)**：侧边 `NavigationRail`（可配合 FAB）。
  - **Expanded (`>= 840dp`)**：`NavigationRail` 或常驻 `NavigationDrawer` `[OFFICIAL-M3]` `[OFFICIAL-ANDROID]`。
- **组件状态完整性**：每个交互组件必须明确定义完整的状态反馈契约——`Enabled`、`Disabled`、`Hovered`、`Focused`、`Pressed`、`Dragged`（以及选中/错误态），依靠 State Layer 透明度变化而非随意替换色值 `[OFFICIAL-M3]`。

---

## 3. Android 平台官方质量与适配依据 (`[OFFICIAL-ANDROID]`)

除 M3 视觉体系外，Android 原生应用必须满足以下平台级工程设计依据：

1. **Edge-to-Edge 全屏绘制与 `WindowInsets` 避让**：
   - 应用内容默认延伸至系统状态栏与导航栏后方，提供沉浸式无边界体验。
   - 所有可交互控件与关键文本必须避让系统安全区（`safeDrawing`：状态栏、导航栏/手势条、摄像头挖孔 `displayCutout` 与软键盘 `ime`），滚动列表应让内容平滑滚过透明/半透系统栏下方并保留底部内边距。
2. **大屏与折叠屏规范布局（Canonical Layouts）**：
   - 基于 `WindowSizeClass` 构建响应结构，而非判断“手机/平板”设备型号。
   - 在 Medium/Expanded 宽度下优先采用 M3 规范布局：**List-Detail（列表-详情双栏）**、**Supporting Pane（主区+辅助面板）** 与 **Feed（自适应网格流）**，避免将手机单栏简单拉宽成“大号拉伸屏”。
3. **预测性返回（Predictive Back）**：
   - 遵循 Android 系统级返回栈一致性，支持横向边缘滑动触发的系统预测性返回过渡，禁止用非标拦截逻辑破坏应用内与退回桌面的连续性。
4. **Core App Quality（核心应用质量）**：
   - 支持配置变更（屏幕旋转、折叠展开、分屏、深浅色切换、系统语言与字号改变）后界面不崩溃、关键输入状态不丢失。

---

## 4. DTCG 设计变量组织依据 (`[DTCG-SPEC]`)

为确保未来 Phase 2 的 `TOKENS.json` 与 Phase 3 的 Compose 实现彻底解耦，采用 **DTCG Format Module 2025.10** 标准组织设计变量：

1. **保留关键字规范**：每个 Token 节点通过 `$value` 存值、`$type` 声明类型（如 `color`、`dimension`、`fontFamily`、`fontWeight`、`duration`、`cubicBezier`、`shadow`）、`$description` 说明用途，必要时用 `$extensions` 记录 Android/M3 专属元数据（如 `sp` 与 `dp` 语义区分）。
2. **三层继承架构（通过 `{group.token}` 引用实现）**：
   - **Reference / Primitive Tokens（基础标尺层）**：存放客观标尺（如 `4dp` 间距阶梯、M3 Shape 尺寸、Duration 毫秒数、M3 Type Scale 数值）。
   - **Semantic / System Tokens（语义角色层）**：通过别名引用基础层或定义语义角色（如 `color.semantic.primary`、`spacing.semantic.screenPadding`），实现 Light/Dark 及多项目切换。
   - **Component Tokens（组件契约层，按需）**：将高频组件的约定（如按钮最小高度 `48dp`、卡片默认圆角 `{shape.medium}`）显式固化。
3. **“无预设品牌色”的落地机制**：
   - 在通用设计体系层中，色彩语义角色保留完整结构与规范说明，使用占位标记或明确标注 `[PROJECT_OVERRIDE_REQUIRED]`，待具体项目复制 `05-project-template/` 后，由项目专属 Token 注入种子色生成完整色板或开启 Dynamic Color。
