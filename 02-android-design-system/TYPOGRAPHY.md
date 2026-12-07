# 字体排印体系规范（Typography）

> **文档定位**：规定原生 Android 界面中的字体角色、15 项基准字阶、字重与字体族策略、大小写与中文混排规则，以及 `sp` 单位下的 `200%` 字体缩放存活标准。

---

## 1. M3 Type Scale 基准标尺

- **设计目的**：建立跨应用一致的视觉层级与阅读节奏，用清晰且克制的字阶区分“展示—标题—正文—功能标签”。
- **具体规则**：所有文本样式必须映射自 [TOKENS.json](./TOKENS.json) 中 `semantic.typography.*` 的 15 项 M3 Baseline 样式，禁止随意使用未入库的字号（如 `13sp`、`15sp`、`17sp`）。
- **设计依据**：`[OFFICIAL-M3]` *Typography › Type scale*；`[DTCG-SPEC]` *Composite typography tokens*。
- **推荐值 / 适用范围**：

| Token 键名 (`semantic.typography.*`) | 字号 | 行高 | 字重 | 字距 | 适用场景 |
| :--- | :--- | :--- | :--- | :--- | :--- |
| `displayLarge` | `57sp` | `64sp` | `400` | `-0.25sp` | 首屏超大型核心数值或极简展示标题 |
| `displayMedium` | `45sp` | `52sp` | `400` | `0sp` | 大屏展示主标题 |
| `displaySmall` | `36sp` | `44sp` | `400` | `0sp` | 紧凑屏展示标题或关键指标卡主数字 |
| `headlineLarge` | `32sp` | `40sp` | `400` | `0sp` | 大型顶部栏展开态主标题 |
| `headlineMedium` | `28sp` | `36sp` | `400` | `0sp` | 页面二级核心引导标题 |
| `headlineSmall` | `24sp` | `32sp` | `400` | `0sp` | 对话框主标题、重要内容区标题 |
| `titleLarge` | `22sp` | `28sp` | `400` | `0sp` | 标准 TopAppBar 收起态标题、重要弹窗头 |
| `titleMedium` | `16sp` | `24sp` | `500` | `0.15sp` | 卡片主标题、列表分组小标题 |
| `titleSmall` | `14sp` | `20sp` | `500` | `0.1sp` | 次级分组头、紧凑卡片标题 |
| `bodyLarge` | `16sp` | `24sp` | `400` | `0.5sp` | 标准阅读正文、列表主条目文案 |
| `bodyMedium` | `14sp` | `20sp` | `400` | `0.25sp` | 次级正文、卡片说明、Snackbar 与 Dialog 正文 |
| `bodySmall` | `12sp` | `16sp` | `400` | `0.4sp` | 辅助说明、表单帮助文本、时间戳 |
| `labelLarge` | `14sp` | `20sp` | `500` | `0.1sp` | 按钮文字、Tab 标签、重要操作触发器 |
| `labelMedium` | `12sp` | `16sp` | `500` | `0.5sp` | 底部导航栏标签、Chip 文本 |
| `labelSmall` | `11sp` | `16sp` | `500` | `0.5sp` | 极短角标或辅助状态徽章 |

- **例外情况**：如需启用 M3 Expressive 强视觉表现力，可在具体项目 `P1` 阶段基于上述 15 项扩展 **Emphasized（加粗）** 变体，但不得破坏层级顺序。

---

## 2. 层级克制与字阶选用原则

- **设计目的**：避免单个页面出现过多字号导致视觉散乱，或主次字号差距过小导致层级粘连。
- **具体规则**：
  1. 单个常规页面（一屏内）建议最多使用 **3–4 档**不同字阶（例如：页面标题 `headlineSmall` 或 `titleLarge` + 区块标题 `titleMedium` + 正文 `bodyMedium/Large` + 辅助 `bodySmall`）。
  2. 同一张卡片内避免同时出现超过 3 种字体样式；主标题与副标题之间必须有明显的字号或字重落差。
- **设计依据**：`[HIG-PRINCIPLE]` *Visual Hierarchy & Simplicity*；`[OFFICIAL-M3]` *Applying type*。
- **推荐值 / 适用范围**：全应用页面及可复用组件卡片。
- **例外情况**：复杂数据仪表盘可额外使用一个等宽数字样式用于指标表格对齐。

---

## 3. 字体家族与字重安全规则

- **设计目的**：保持排版统一且个性清晰，同时保证低端屏与强光环境下的清晰可读性。
- **具体规则**：
  1. 每个项目最多使用 **1–2 个字体家族**：`reference.fontFamily.brand` 仅用于 Display/Headline/Title Large 等品牌标题（可选），`reference.fontFamily.plain`（Android 默认系统字体 `Roboto` / 系统中文黑体）承担正文与全部交互控件，保证界面稳定感。
  2. **严禁对 `< 18sp` 的文本使用 Thin (`100`) 或 ExtraLight (`200`) 字重**。
- **设计依据**：`[HIG-PRINCIPLE]` *Typography & Craft*；`[OFFICIAL-M3]` *Font weights*。
- **推荐值 / 适用范围**：正文字重 `400`，功能标签与次级小标题字重 `500`。
- **例外情况**：金融、统计、倒计时或编号对齐场景须启用等宽数字特性（Tabular Figures）或 `reference.fontFamily.monospace`，防止数字跳动错位 `[RECOMMENDED]`。

---

## 4. 英文大小写、中文混排与行宽控制

- **设计目的**：消除跨平台文案风格分裂，提升中英文混排及大屏阅读舒适度。
- **具体规则**：
  1. **英文统一使用 Sentence case（句首大写）**：所有按钮、导航标签、TopAppBar 标题、列表标题与提示语，仅句首单词首字母及专有名词大写；**严禁混入 Apple 风格的 Title Case**（如每词首字母大写）。
  2. **中文与中英混排**：保留系统或字体自带合理的行高（上述 M3 行高约在字号的 `1.33×–1.5×` 之间，已能较好覆盖汉字上下间距）；段落间留白优先大于行距。
  3. **最大阅读行宽限制**：平板与桌面宽屏下的长篇正文禁止横跨全屏拉成超长单行，应约束合理阅读栏宽。
- **设计依据**：`[OFFICIAL-M3]` *Writing & Sentence case*；`[RECOMMENDED]` *Readable line length*；`[HIG-PRINCIPLE]` *Writing consistency*。
- **推荐值 / 适用范围**：英文行宽推荐 **40–65 字符**（中文等效约 **22–34 个汉字**）[RECOMMENDED]。
- **例外情况**：官方品牌专有名词（如 "Material Design"、"Android"）保留原始大小写。

---

## 5. `sp` 单位与 `200%` 动态字体缩放存活

- **设计目的**：落实 `P0` 无障碍底线，保证开启大字体模式的用户不丢信息、不断功能。
- **具体规则**：
  1. 所有文字字号、行高一律采用 **`sp`**，禁止使用 `dp` 固定文本大小。
  2. 在系统字体缩放调至 **`200%`**（含 Android 14+ 非线性缩放）时，正文、按钮、列表项与标题允许自然换行与纵向撑开；禁止对单行文字容器强行写死固定高度或对关键内容粗暴 `...` 截断而无查看途径。
- **设计依据**：`[OFFICIAL-ANDROID]` *Nonlinear font scaling & Support scalable text (P0)*。
- **推荐值 / 适用范围**：全应用所有文本节点。
- **例外情况**：`Navigation Bar` 等定高系统级导航容器的短标签限单行显示（必须保持精简 1–2 个中文词，且支持长按/Tooltip 或读屏完整播报）。
