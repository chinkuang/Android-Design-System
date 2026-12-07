# 官方设计依据权威索引（Official Sources）

> **文档定位**：本文件是 `Android-Design-System` 在 **Phase 1** 建立的官方权威来源索引库与客观基准速查表，确保后续所有设计规范、Compose 架构规范与 AI 审查规则均“先读后引、有据可查”。

---

## 1. 体系权威来源矩阵

本体系严格区分四大官方权威来源与一项辅助研究资料，各司其职，互不越界：

| 来源类别 | 权威来源 | 官方入口 / 地址 | 在本体系中的职责 | 版本 / 口径基准 |
| :--- | :--- | :--- | :--- | :--- |
| **Android 平台规范** | **Android Developers** | `https://developer.android.com/design`<br>`https://developer.android.com/develop/ui/compose` | 负责 Android 平台原生适配、无障碍底线、Edge-to-Edge / `WindowInsets`、响应式断点、`Predictive Back`、Jetpack Compose 声明式实现与 App Quality 标准 | Android 14+ 非线性字体缩放（至 200%）、Edge-to-Edge、Jetpack Compose Material 3 & Adaptive |
| **Android 视觉与组件标准** | **Google Material Design 3 (M3)** | `https://m3.material.io/` | 作为 Android UI 的核心视觉与组件标准：Color Roles、Type Scale、Shape Scale、Elevation、Motion、Components、Navigation、Adaptive Layout | M3 Baseline + Surface Container 体系（含 M3 Expressive 演进定位说明） |
| **通用设计理念参考** | **Apple Human Interface Guidelines (HIG)** | `https://developer.apple.com/design/human-interface-guidelines/` | **仅提取通用设计原则与体验工艺**：Visual Hierarchy、Typography、Color and Contrast、Layout and Spacing、Accessibility、Interaction Feedback、Design Craft | Apple HIG Foundations & Design Principles（2026 年 8 项核心原则口径） |
| **设计变量格式标准** | **Design Tokens Community Group (DTCG)** | `https://www.designtokens.org/` | 定义跨工具、与实现解耦的 Design Token 标准 JSON Schema（`$value`、`$type`、`$description`、`$extensions`、`{alias}` 引用） | DTCG Format Module 2025.10 稳定版 |
| **辅助方法论研究（非运行时依赖）** | **`dickwu/apple-design-skill`** | `https://github.com/dickwu/apple-design-skill`<br>（核心研究文件：`SKILL.md`） | **仅限 Phase 1 辅助研究资料**：提炼 AI 审查流程、五维度框架、问题严重程度分级与报告模板，内化至本体系独立工作流；**不安装、不运行时依赖** | 见 [APPLE_SKILL_MAPPING.md](./APPLE_SKILL_MAPPING.md) |

---

## 2. 来源标签与冲突裁决速查

### 2.1 来源标签规范（全局统一）

后续所有规范条目均须显式标注来源标签，禁止无依据编造：

- `[OFFICIAL-ANDROID]`：Android Developers 官方平台、无障碍与 App Quality 标准
- `[OFFICIAL-M3]`：Google Material Design 3 官方设计规范
- `[HIG-PRINCIPLE]`：经 Android 适配过滤后的 Apple HIG 通用设计原则
- `[DTCG-SPEC]`：Design Tokens Community Group 2025.10 稳定版格式规范
- `[RECOMMENDED]`：Android / Jetpack Compose 成熟工程实践或经本地化改造的审查方法论
- `[PROJECT-CUSTOM]`：留给具体 App 项目在后续 `05-project-template/` 中显式覆盖的定制槽位

### 2.2 冲突裁决优先级（全局统一）

当不同来源的规则在同一界面决策中发生冲突时，按以下顺序裁决：

1. **`P0`（不可违背）— Android 官方平台硬约束**：最小触控热区 `48dp × 48dp`、WCAG AA 对比度、TalkBack 语义、Edge-to-Edge / `WindowInsets`、200% 动态字体缩放、预测性返回、性能与生命周期安全。
2. **`P1`（显式覆盖）— 项目显式定制契约**：具体项目在未来 `05-project-template/` 中通过文档化方式覆盖的品牌色、字体族、圆角风格或组件变体（前提：严禁违背 `P0`）。
3. **`P2`（默认基线）— Material Design 3 与 Android Design System 基线**：未来 `02-android-design-system/` 定义的色彩角色、字号标尺、间距网格、标准组件、导航模式与动效。
4. **`P3`（审美校准）— Apple HIG 通用设计理念**：`01-design-foundation/` 提炼的信息层级、留白节奏、视觉克制与细节工艺；**严禁覆盖 `P0–P2`**。

---

## 3. 分模块官方章节精准索引表

| 规范模块 | 主要权威来源 | 官方文档主题 / 章节检索关键词 | 核心查阅重点 |
| :--- | :--- | :--- | :--- |
| **色彩与表面层级** | Material Design 3 (`[OFFICIAL-M3]`) | `Styles › Color › Color system / Color roles` | HCT 色彩空间、Tonal Palette、29+ 语义色彩角色、`surface / surfaceDim / surfaceBright` 与 `surfaceContainerLowest..Highest` 5 级容器阶梯、Light/Dark 与 Dynamic Color |
| **字体排版** | Material Design 3 (`[OFFICIAL-M3]`)<br>Android Developers (`[OFFICIAL-ANDROID]`) | `Styles › Typography › Type scale & tokens`<br>`Compose › Text & Typography` | 5 角色 × 3 尺寸 15 项 Baseline + 15 项 Emphasized；`sp` 单位、Android 14+ 非线性字体缩放（最高 200%）、Sentence case 规范 |
| **圆角与高度** | Material Design 3 (`[OFFICIAL-M3]`) | `Styles › Shape › Shape scale`<br>`Styles › Elevation › Applying elevation` | Shape Scale（None 到 Full）、Elevation Level 0–5（`0dp` 到 `12dp`）、Tonal Color 替代旧版 Surface Tint 叠层 |
| **动效系统** | Material Design 3 (`[OFFICIAL-M3]`) | `Styles › Motion › Overview / Easing and duration` | Spring 物理弹簧动效、Standard/Emphasized 缓动曲线、短/中/长时长 token、Reduce Motion 降级 |
| **图标体系** | Material Design 3 (`[OFFICIAL-M3]`) | `Styles › Icons › Material Symbols` | Material Symbols（Outlined / Rounded / Sharp）、`24dp` 标准图标画布、Optical Size 与 Weight 统一 |
| **组件与导航** | Material Design 3 (`[OFFICIAL-M3]`)<br>Android Developers (`[OFFICIAL-ANDROID]`) | `Components › Navigation bar / Navigation rail / Navigation drawer / Top app bar / Sheets / Dialogs` | 组件状态矩阵（Enabled/Disabled/Hovered/Focused/Pressed/Dragged）、按窗口宽度切换导航模式 |
| **自适应与大屏** | Android Developers (`[OFFICIAL-ANDROID]`)<br>Material Design 3 (`[OFFICIAL-M3]`) | `Develop › UI › Layouts › Support different screen sizes`<br>`Foundations › Layout › Applying layout` | `WindowSizeClass` 断点、Canonical Layouts（List-Detail、Supporting Pane、Feed）、折叠屏适配 |
| **沉浸式与系统栏** | Android Developers (`[OFFICIAL-ANDROID]`) | `Develop › UI › Compose › Layouts › Insets / Edge-to-edge` | Edge-to-Edge 全屏绘制、`WindowInsets.safeDrawing` / `navigationBars` / `ime`、`Scaffold` `innerPadding` 传递 |
| **无障碍与 App 质量** | Android Developers (`[OFFICIAL-ANDROID]`) | `Develop › UI › Compose › Accessibility`<br>`Quality › Core app quality` | Compose Semantics 树、`48dp × 48dp` 触控热区、对比度、TalkBack 遍历、Predictive Back、配置变更与性能 |
| **Design Token 标准** | DTCG (`[DTCG-SPEC]`) | `Design Tokens Format Module (2025.10)` | `$value`、`$type`、`$description`、`$extensions`、Group 嵌套继承、`{group.token}` 引用语法与标准类型 |
| **通用设计理念** | Apple HIG (`[HIG-PRINCIPLE]`) | `Getting started › Design principles`<br>`Foundations › Accessibility / Color / Layout / Typography / Feedback / Writing` | 8 项通用设计原则（2026 口径）、视觉层级、留白分组、渐进披露、克制与 Craft 工艺 |

---

## 4. 官方规范核实基线速查表

> 以下数值均核实自 Material Design 3 与 Android Developers 官方公开标准，作为后续 Phase 2 制定 `TOKENS.json` 与子规范的唯一客观基准，**不包含任何预设品牌色或主观数值**。

### 4.1 M3 Baseline Type Scale（15 项标准字号标尺）

> 说明：在 Android 平台实现中，Font Size 与 Line Height 对应可缩放像素 `sp`（在 Web/设计稿参考中常写作 `px` 逻辑像素，1:1 映射至 Android `sp`），Tracking 为 `sp`（或 `em`）。

| 角色与尺寸 | Font Size | Line Height | Font Weight | Tracking (Letter Spacing) | 典型设计用途 (`[OFFICIAL-M3]`) |
| :--- | :--- | :--- | :--- | :--- | :--- |
| **Display Large** | `57sp` | `64sp` | Regular (`400`) | `-0.25sp` | 屏幕最大视觉焦点、关键核心数字或短标语 |
| **Display Medium** | `45sp` | `52sp` | Regular (`400`) | `0sp` | 次级视觉展示标题、大屏展示页主标题 |
| **Display Small** | `36sp` | `44sp` | Regular (`400`) | `0sp` | 紧凑视口中的展示级标题或大号 KPI |
| **Headline Large** | `32sp` | `40sp` | Regular (`400`) | `0sp` | 高强调一级页面标题（如大型 Top App Bar 展开态） |
| **Headline Medium** | `28sp` | `36sp` | Regular (`400`) | `0sp` | 页面二级强标题、关键分组引导标题 |
| **Headline Small** | `24sp` | `32sp` | Regular (`400`) | `0sp` | 对话框主标题、紧凑空间的高强调区块标题 |
| **Title Large** | `22sp` | `28sp` | Regular (`400`) | `0sp` | Top App Bar 收起态标题、重要模块标题 |
| **Title Medium** | `16sp` | `24sp` | Medium (`500`) | `0.15sp` | 卡片主标题、列表主要分组头 |
| **Title Small** | `14sp` | `20sp` | Medium (`500`) | `0.1sp` | 子分区标题、紧凑卡片标题 |
| **Body Large** | `16sp` | `24sp` | Regular (`400`) | `0.5sp` | 标准长篇正文、列表项主文案 |
| **Body Medium** | `14sp` | `20sp` | Regular (`400`) | `0.25sp` | 次级正文、卡片描述、默认正文兜底 |
| **Body Small** | `12sp` | `16sp` | Regular (`400`) | `0.4sp` | 辅助说明、时间戳、脚注（谨慎用于大段阅读） |
| **Label Large** | `14sp` | `20sp` | Medium (`500`) | `0.1sp` | 按钮文本、Tab 标签、重要操作标签 |
| **Label Medium** | `12sp` | `16sp` | Medium (`500`) | `0.5sp` | 导航栏标签、Chip 文本、次级功能标签 |
| **Label Small** | `11sp` | `16sp` | Medium (`500`) | `0.5sp` | 极小角标或辅助状态提示（禁止用于长文） |

*(注：M3 Expressive 另提供 15 项 **Emphasized** 变体，通过提升字重强化层级对比；是否启用由具体阶段与项目规范明确。默认系统回退字体族为 Android 系统 `Roboto` / 中日韩系统无衬线字体。)*

### 4.2 M3 Shape Scale（圆角尺度）

| Shape Token | 官方基准值 (`[OFFICIAL-M3]`) | 典型对应组件 |
| :--- | :--- | :--- |
| **None** | `0dp` | 全屏容器、通栏分隔条、直角区域 |
| **Extra Small** | `4dp` | 文本框（Filled TextField 顶部）、菜单项、Tooltip |
| **Small** | `8dp` | Chip、Outlined TextField、Snackbar、Rich Tooltip |
| **Medium** | `12dp` | Card（标准卡片）、Small FAB（部分形态） |
| **Large** | `16dp` | Standard FAB、Navigation Drawer 选中指示器、中型弹窗容器 |
| **Extra Large** | `28dp` | AlertDialog、Bottom Sheet 顶部圆角、Large FAB、Search Bar |
| **Full** | `50%`（完全胶囊 / 圆形） | Pill Button、Switch、Badge、圆形头像、Navigation Bar 激活胶囊 |

*(注：M3 Expressive 在特定表现性组件中扩展了 `20dp`、`32dp`、`48dp` 等较大圆角层级；基础 `02` 规范优先以经典 Baseline 7 档为默认骨架，必要时标注扩展槽位。)*

### 4.3 M3 Elevation Levels（高度与层级）

| Elevation Level | Z 轴高度 (`[OFFICIAL-M3]`) | 典型组件与状态语义 |
| :--- | :--- | :--- |
| **Level 0** | `0dp` | 扁平表面、Filled/Outlined Card、Filled/Outlined Button、静止 Top App Bar、Divider |
| **Level 1** | `1dp` | Elevated Card、Elevated Button、Elevated Chip、Modal Bottom Sheet、Modal Navigation Drawer |
| **Level 2** | `3dp` | 滚动吸顶/带滚动状态的 App Bar、Menu、Navigation Bar、Rich Tooltip |
| **Level 3** | `6dp` | AlertDialog、Date/Time Picker、FAB、Extended FAB、Search View |
| **Level 4** | `8dp` | 预留交互态（如部分组件悬停/拖拽态） |
| **Level 5** | `12dp` | 最高标准高度，仅用于特殊强调或拖拽浮起态 |

### 4.4 Android `WindowSizeClass` 宽度断点

| 宽度等级 | 宽度范围 (`[OFFICIAL-ANDROID]` / `[OFFICIAL-M3]`) | 典型设备形态 | 推荐顶层导航形态 |
| :--- | :--- | :--- | :--- |
| **Compact** | `< 600dp` | 竖屏手机、折叠屏外屏 | Bottom `NavigationBar` |
| **Medium** | `600dp <= width < 840dp` | 竖屏平板、大屏手机横屏、折叠屏展开竖屏 | `NavigationRail` |
| **Expanded** | `840dp <= width < 1200dp` | 横屏平板、展开态折叠屏横屏、桌面窗口 | `NavigationRail` 或 `NavigationDrawer` |
| **Large** *(M3 扩展)* | `1200dp <= width < 1600dp` | 大尺寸平板、桌面端常规窗口 | 常驻 `NavigationDrawer` + 多栏规范布局 |
| **Extra-large** *(M3 扩展)* | `>= 1600dp` | 超宽桌面显示器 | 常驻 `NavigationDrawer` + 多栏扩展布局 |

### 4.5 无障碍与交互硬底线

| 指标项 | 硬性要求 (`[OFFICIAL-ANDROID]`) | 说明 |
| :--- | :--- | :--- |
| **最小触控目标** | `48dp × 48dp` | 适用于所有可点击控件；视觉图标可小于 `48dp`（如 `24dp`），但热区必须补足 |
| **正文对比度** | `>= 4.5:1` | WCAG AA 标准（常规正文与小于 `18sp` 常规 / `14sp` 粗体的文字） |
| **大字与非文本图形对比度** | `>= 3.0:1` | `>= 18sp` 常规文本、`>= 14sp` 粗体文本、图标、输入框边框与状态指示器 |
| **动态字体缩放** | 支持最高 `200%` | 必须使用 `sp`，适应 Android 14+ 非线性缩放，不得截断或遮挡交互操作 |

---

## 5. 文献引用与维护纪律

1. **先读后引原则**：编写任何设计规范或进行 UI 审查时，必须先查阅对应官方文档或本体系内的基础文档，禁止凭印象编造数字或条款。
2. **明确区分依据与判断**：凡引用本表及官方文档的条款，必须加注对应来源标签；若当前无官方明确条款支持（例如特定业务密度取舍），必须显式标注为 `[RECOMMENDED]` 或“工程设计判断”。
3. **跨阶段引用规则**：本文件仅索引权威外部来源及 Phase 1 已落盘文件；后续 Phase 2–4 文档建立后，由相应索引文件双向链接。
