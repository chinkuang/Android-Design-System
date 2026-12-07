# `dickwu/apple-design-skill` 研究与过滤映射记录

> **研究定位声明**：本文件记录 Phase 1 对开源项目 [dickwu/apple-design-skill](https://github.com/dickwu/apple-design-skill) 核心文件 `SKILL.md` 的实地调研结果。
> - **辅助研究资料，而非设计依据**：Apple HIG 官方文档负责回答“界面应该遵循什么通用原则”；该 Skill 仅用于研究“AI 应如何组织设计审查、分级问题并给出可执行修改建议”。
> - **零外部依赖原则**：本体系**不安装、不引入、不运行时依赖**该 Skill，而是将其中通用的审查工程方法论提取并完全 Android 化，计划在 **Phase 4** 内化为独立的 `04-ai-workflow/`（`UI_AUDIT.md`、`UI_IMPLEMENTATION.md`、`UI_ACCEPTANCE.md`）。

---

## 1. 对 `SKILL.md` 适用边界的核实结论

通过拉取并阅读 `https://raw.githubusercontent.com/dickwu/apple-design-skill/main/SKILL.md` 原文，确认其明确声明了跨平台与纯 Android 应用的边界：

> *"A web app or an Android-only app gets the principles and the foundations (accessibility, color, typography, layout, writing) but not Apple's platform conventions. Say which parts apply."*

该原话与本体系的架构完全吻合：
1. **通用设计基础与原则**（无障碍、色彩对比度、排版层级、布局逻辑、文案规范、设计工艺）具有跨平台共通性，可经 Android 化翻译后借鉴。
2. **Apple 平台交互与组件规范**（iOS/macOS 导航、手势、控件样式、尺寸单位、专属视觉语言）**完全不适用于 Android 原生应用**，必须彻底剔除并替换为 Material Design 3 与 Android Developers 官方规范。

---

## 2. 四类可复用审查机制提炼（Android 化重构）

遵循本体系约束，仅从 `SKILL.md` 提取以下 **四类** 工程方法论，作为 Phase 4 编写工作流文档的直接蓝本：

### 2.1 设计审查流程（4 步法 → 计划映射至 Phase 4 `UI_AUDIT.md`）

| 原 Skill 步骤 | 原机制要点 | Android 体系重构方案 |
| :--- | :--- | :--- |
| **Step 1: Establish context** | 先确认平台/框架、应用定位、审查材料（截图/代码/线框图）的**可验证边界**（如对比度须由 Hex 值计算，不可凭 JPEG 肉眼估算），并提炼屏幕唯一核心定位（Thesis） | 审查前强制核对：目标 Android 形态（Compact/Medium/Expanded）、材料边界声明（截图可审层级与对齐，精确 dp/sp/Contrast 需查 Token 或 Compose 代码）、页面单一职责（Thesis）与 `05` 项目契约 |
| **Step 2: Load references** | **先读后引（Read before you cite）**：按屏幕内容按需加载 8–12 份相关规范，禁止凭记忆审查，禁止无脑一次全量塞入无关规则 | Phase 4 中规定 AI 先读 `DESIGN.md` 总入口与 `TOKENS.json`，再按屏幕含有的模块按需读取 `COLOR_SYSTEM`、`NAVIGATION`、`COMPOSE_UI` 等对应章节，每条问题必须标注来源文件与章节 |
| **Step 3: Audit through five lenses** | 按固定优先级顺序依次穿透五个维度检查，防止被表面装饰带偏而漏掉致命的无障碍和平台规范问题 | 严格固定审查顺序：**Lens 1 Accessibility → Lens 2 Android/M3 Platform Conventions → Lens 3 Visual Design & Craft → Lens 4 Interaction → Lens 5 Content & Writing** |
| **Step 4: Write the report** | 按严重程度聚合输出，只写有实质发现的章节；若设计本身很强，不硬凑 20 条缺陷 | 固化为标准审查报告模板，包含量化数据、来源引用、Compose/Token 具体修改方案与明确总评 |

### 2.2 五个审查维度（Android / Material 3 重构对照表）

| 审查顺序 | 维度名称 | 原 Skill 默认级别 | Android 体系重构后的核查内容（`P0–P3` 对齐） |
| :--- | :--- | :--- | :--- |
| **Lens 1** | **Accessibility（无障碍与可访问性）** | 失败即 **Critical** | **全量替换为 Android `P0` 基线**：最小触控热区 `48dp × 48dp`（非 Apple 44pt）；正文对比度 `>= 4.5:1`、大字/图形 `>= 3:1`；`sp` 单位支持 200% 非线性字体缩放且不截断；禁止纯靠颜色区分状态；TalkBack 语义完整（`contentDescription` / 节点合并）；外接键盘焦点可达；尊重系统 Reduce Motion（减弱动画） |
| **Lens 2** | **Platform Conventions（平台交互规范）** | 违背通常为 **High** | **全量替换为 Material Design 3 + Android Developers 规范（剔除全部 Apple 规则）**：`WindowSizeClass` 响应式切换（Compact 用 `NavigationBar`、Medium/Expanded 用 `NavigationRail`/`Drawer`）；Edge-to-Edge 与 `WindowInsets` 正确避让；标准 M3 TopAppBar / ModalBottomSheet / AlertDialog / FAB 职责清晰；支持 Predictive Back 预测性返回；Light/Dark 主题通过 `MaterialTheme` 语义映射且支持 Dynamic Color 契约；不得照搬 iOS Tab Bar / 底部常驻假搜索框 / iOS 风格弹窗 |
| **Lens 3** | **Visual Design & Craft（视觉设计与设计工艺）** | **High** 或 **Medium** | **M3 视觉体系 + HIG 工艺自检**：<br>1. 视觉一致性：语义色彩一色一义、M3 Type Scale 层级清晰、4dp/8dp 间距网格整齐、Material Symbols 风格与粗细统一、Surface Container 阶梯替代硬编码阴影。<br>2. **Craft 工艺 6 问**（来自原 Skill 精华）：① 这页是否有明确的设计观点（Point of View）？② 是否落入无灵魂的 AI 常见模板套路？③ 字体排版是否体现层级与信息权重？④ 编号/分割线/标签是否真实表达了结构关系？⑤ 视觉强调是否只花在最关键的一处？⑥ 能否拿掉一个多余的装饰元素而毫无损失？ |
| **Lens 4** | **Interaction（交互反馈与行为）** | 通常为 **Medium** | 加载过程提供即时占位/进度反馈（区分确定性与不确定性）；轻量反馈优先使用界面内联提示或 `Snackbar`（含可撤销 Undo），避免动辄弹出阻断式 `AlertDialog`；不可逆破坏性操作必须显式警告与二次确认；表单提供合理输入类型、即时校验与可选项优先于纯键盘录入 |
| **Lens 5** | **Content & Writing（界面文案与信息表达）** | 通常为 **Medium** | 按钮与操作标签使用清晰动词且全流程一致（如“保存更改”而非笼统“提交”）；**英文文案严格遵循 Material Design 的 Sentence case（句首大写）**，禁止与 Apple Title Case 混用；错误提示明确说明原因与解决路径，不堆砌系统内部错误码或推诿术语；空状态明确引导用户的下一步操作 |

### 2.3 问题严重程度分级与总评规则（计划映射至 `UI_AUDIT.md` & `UI_ACCEPTANCE.md`）

| 严重程度 | 定义标准（Android 化） | 典型示例 | 验收影响 |
| :--- | :--- | :--- | :--- |
| **Critical** | 违背 `P0` 无障碍硬底线、特定屏幕尺寸（如大字号/折叠屏/横屏）功能不可用、或严重破坏平台导航导致用户迷失 | 按钮热区仅 `32dp`；正文对比度 `2.4:1`；`200%` 字号下确认按钮被裁切不可点；状态栏遮挡顶部核心操作 | **一票否决（Must Fix）**，禁止进入下一阶段或交付 |
| **High** | 明显使用摩擦、可读性受损、直接违背 M3/Android 核心组件习惯、硬编码脱离 Token 系统、或纯模板化无信息层级 | 在 Feature 层硬编码十六进制颜色；在 Android 中强行仿写 iOS Tab Bar 与底部返回手势冲突；表单无错误提示 | **原则上必须修复（Should Fix）**，除非存在经过记录的业务例外 |
| **Medium** | 次优交互模式、手写自定义控件替代现成标准 M3 组件、局部间距/字号不一致、Sentence case 混用 | 手搓卡片与圆角未对齐 `Shape Scale`；本该用 `Snackbar` Undo 却弹确认框 | 建议在本轮实施中收敛修复 |
| **Low** | 视觉微调、边缘状态文案润色、非关键动效打磨 | 辅助说明文案略冗余、次要图标视觉对齐微偏 `2dp` | 可列入后续优化项 |

**审查总评计算规则**：
- **Critical issues**：存在任意 `1` 项及以上 `Critical`。
- **Needs work**：无 `Critical`，但存在多项 `High`（通常 `>= 3` 项或影响核心路径）。
- **Good**：无 `Critical`，且至多残留 `1–2` 项已明确原因的 `High`。
- **Excellent**：无 `Critical` 与 `High`，且通过 Craft 工艺审查（有清晰层级与产品特征，而非千篇一律的默认模板）。

### 2.4 报告骨架、修复顺序与 AI 工作纪律

1. **标准报告结构**：
   - `Summary`（2–3 句定性总结 + 总评等级 + 页面核心定位 Thesis）
   - `Critical`（仅当存在时输出）
   - `Improvements`（按 `High` / `Medium` / `Low` 标记）
   - `Craft notes`（工艺亮点或模板化警示）
   - `What works`（明确指出做得好的设计模式，防止下一轮迭代误改）
   - `Platform notes`（Android 特有项：`WindowSizeClass`、Edge-to-Edge、Dynamic Color、Compose 架构边界）
2. **单条缺陷三要素**：
   - **What**：用可量化事实描述问题（如 *“辅助文本 `12sp`、#999999 置于纯白背景，对比度 `2.85:1`，低于 `4.5:1` 要求”*，禁止写“看不清”）。
   - **Why**：引用具体规范文件与章节（如 `01-design-foundation/ACCESSIBILITY.md › 2. 视觉与色彩无障碍`），无对应条款则标为“工程判断”。
   - **Fix**：直接给出基于本体系 Token 或 Compose/M3 组件的可执行方案。
3. **修复执行顺序（Sequence the work）**：
   `Accessibility (P0) → Platform Conventions (P0/P2) → Craft & Visual Token Alignment (P1/P2/P3) → Polish (P3)`。
4. **7 条 AI 工作纪律（将直接写入 Phase 4 `AI_INSTRUCTIONS.md`）**：
   - **用数字说话，不用形容词**（Numbers, not adjectives）。
   - **先读后引，未引用则标明判断**（Cite it or label it as judgment）。
   - **使用 Android / Compose 原生词汇**（Speak the framework：`NavigationBar`，而非 `UITabBar`）。
   - **规则冲突时明示权衡与优先级**（Name the trade-off）。
   - **审查完整用户流，而非孤立单页**（Review the flow, not just the screen）。
   - **不过度吹毛求疵**（Don't over-critique：好设计应得到简洁肯定的短评）。
   - **不抹平产品个性**（Don't flatten the personality：规范保障可用性，不是把所有 App 变成同一张脸）。

---

## 3. 严格剔除清单（Android 禁止照搬项）

以下内容来自原 `SKILL.md` 的 Apple 平台专属体系，在本 Android Design System 中**明确禁用**，并给出对应 Android 替代方案：

| Apple Skill 原项 | 剔除原因 | Android / M3 正确替代 |
| :--- | :--- | :--- |
| `Tab Bar` / `UITabBarController` / `tab-bars.md` | iOS 底部标签栏结构、图标/选中规则与 Android 不同 | M3 `NavigationBar`（Compact）、`NavigationRail`（Medium/Expanded）、`NavigationDrawer`（Expanded+） |
| `Sheet detents` / `Action Sheet` / `Popover` / `Toolbar` | 属于 UIKit/SwiftUI 模态与工具栏范式 | M3 `ModalBottomSheet`、`TopAppBar` / `BottomAppBar`、`AlertDialog`、`ExposedDropdownMenu` |
| `44×44 pt` 触控目标、`17 pt` 正文、`11 pt` 最小字号 | Apple 点（pt）度量与 SF 字体光学标准不同于 Android | Android `48×48 dp` 最小触控热区、M3 `16sp/14sp` 正文及 `sp` 标尺 |
| `Liquid Glass`（`liquid-glass.md`）与毛玻璃强制规则 | Apple 专属材质语言，在 Android 易引发性能与可读性/平台割裂问题 | M3 Surface Container 5 级色阶与 Tonal Elevation，按 Android 规范呈现层次 |
| `SF Symbols` | Apple 专有符号系统与授权限制 | `Material Symbols` 向量图标体系 |
| `VoiceOver` / `Core Haptics` | Apple 无障碍与触觉引擎 API 术语 | `TalkBack`（Compose Semantics）、Android `HapticFeedback` / `VibrationEffect` |
| `Dynamic Island` / `Live Activities` / `iPhone Duo` / `Apple Pay` | Apple 专有硬件形态与生态能力 | Android `WindowSizeClass`、折叠屏 Hinge/Posture 规范、Android 通知与小组件规范 |
| `Title Case`（标题式大小写） | Apple 按钮与导航标题常用英文大小写习惯 | Material Design 3 统一使用的 **Sentence case**（句首字母大写，专有名词除外） |
