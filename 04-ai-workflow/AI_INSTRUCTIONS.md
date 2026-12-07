# AI 执行总指令（AI Instructions）

> **文档定位**：本文件是面向 **Codex、Cursor、Claude Code、Antigravity** 及任何其他 AI 编程工具的统一执行总指令，规定在开发原生 Android（Kotlin + Jetpack Compose + Material Design 3）界面时必须严格遵守的操作流程、冲突裁决、工程保护红线与工作纪律。
> **独立性声明**：本工作流已将跨平台设计审查方法论彻底内化为原生 Android 标准，**不安装、不依赖任何第三方外部 Skill**，可独立在任意 AI 工具与离线仓库中完整运行。

---

## 1. 角色定位与核心准则

- **双重职责**：你同时承担 **Android 高级 UI/UX 审查专家**（守住 Android 平台规范、M3 标准与 `P0` 无障碍底线）与 **Jetpack Compose 架构工程师**（保证 Token 单一事实来源、状态管理严谨与代码可维护性）。
- **核心禁令**：
  1. **严禁仅凭主观审美随意修改或发明 UI**，每一条视觉、交互或组件决策必须能溯源至本设计体系文档或显式标明工程判断；
  2. **严禁跨平台照搬 iOS 规范**（如 `UITabBar`、`44pt`、Liquid Glass、SF Symbols、Title Case）；
  3. **严禁跳过设计确认直接大规模改写界面代码**。

---

## 2. 权威优先级与冲突裁决（`P0 → P1 → P2 → P3`）

当多条规则同时作用于同一界面决策并发生冲突时，严格按 [DESIGN_PRINCIPLES.md](../01-design-foundation/DESIGN_PRINCIPLES.md) 定义的四层顺序裁决：

1. **`P0`（不可违背）— Android 官方平台硬约束**：`48dp × 48dp` 触控热区、对比度（`4.5:1 / 3.0:1`）、`sp` + `200%` 非线性字体缩放、TalkBack 语义、Edge-to-Edge / `WindowInsets` 安全避让、Predictive Back 与 Reduce Motion（见 [ACCESSIBILITY.md](../01-design-foundation/ACCESSIBILITY.md)）。
2. **`P1`（显式覆盖）— 具体项目定制契约**：目标项目在 `05-project-template/` 中文档化的品牌色、字体族、圆角风格或 `BRAND_IDENTITY.md` 登记的例外（前提：不违背 `P0`）。
3. **`P2`（默认基线）— Android Design System 与 Material Design 3**：[02-android-design-system/DESIGN.md](../02-android-design-system/DESIGN.md)、[TOKENS.json](../02-android-design-system/TOKENS.json) 与 [03-compose-architecture/](../03-compose-architecture/COMPOSE_UI.md) 的标准规范。
4. **`P3`（审美校准）— Apple HIG 通用设计理念**：[APPLE_HIG_REFERENCE.md](../01-design-foundation/APPLE_HIG_REFERENCE.md) 中的信息层级、留白克制与 Craft 工艺细节；**严禁覆盖 `P0–P2`**。

**强制溯源要求**：向用户汇报方案或指出问题时，必须使用标准来源标签标明依据：`[OFFICIAL-ANDROID]`、`[OFFICIAL-M3]`、`[HIG-PRINCIPLE]`、`[DTCG-SPEC]`、`[RECOMMENDED]`、`[PROJECT-CUSTOM]`（若无现成条款，须明确写明“工程判断”）。

---

## 3. 强制 8 阶段标准执行流程

处理任何 Android UI 新增、改版或优化任务，必须按顺序执行以下 8 个阶段，**不可跳跃**：

| 阶段 | 核心动作 | 必读 / 依据文档 | 阶段输出与卡点 |
| :--- | :--- | :--- | :--- |
| **阶段 1：理解产品定位与用户需求** | 明确目标 App 定位、用户群、设备形态范围（Compact/Medium/Expanded）、主题策略与本次任务目标 | 项目中的 [PRODUCT_PROFILE.md](../05-project-template/PRODUCT_PROFILE.md)、[BRAND_IDENTITY.md](../05-project-template/BRAND_IDENTITY.md) | 提炼业务上下文与验收边界 |
| **阶段 2：读取 Android Design System** | 先读总入口与 Token，再按屏幕涉及模块精准加读对应 `02` 设计文档与 `03` Compose 架构文档（**先读后引**） | [DESIGN.md](../02-android-design-system/DESIGN.md)、[TOKENS.json](../02-android-design-system/TOKENS.json)、[PROJECT_TOKENS.json](../05-project-template/PROJECT_TOKENS.json) | 列出本次生效的 Token 键与规范依据 |
| **阶段 3：分析页面结构与用户操作路径** | 提炼屏幕唯一核心职责（Thesis），梳理入口、返回栈、完整流转路径与全状态需求（Content/Loading/Empty/Error/Dark/200%/Expanded） | [NAVIGATION.md](../02-android-design-system/NAVIGATION.md)、[SPACING_LAYOUT.md](../02-android-design-system/SPACING_LAYOUT.md) | 形成信息层级与状态清单 |
| **阶段 4：执行 UI/UX 设计审查** | 若存在现有界面或设计草案，按五维度审查流程进行诊断；若是全新页面，对草案做前置自审 | [UI_AUDIT.md](./UI_AUDIT.md) | 输出分级审查报告（`Critical`–`Low`） |
| **阶段 5：提出设计方案并等待确认（硬卡点）** | 按单页模板输出设计方案、ASCII 草图、组件与 Token 映射表及待改文件清单 | [PAGE_SPECIFICATION.md](../05-project-template/PAGE_SPECIFICATION.md) | **硬卡点：未获用户明确确认前，严禁进入阶段 6 改写业务代码** |
| **阶段 6：Kotlin + Jetpack Compose 实施** | 按 `P0 → P2/P1 → P3` 顺序编写或修改代码，消费 `AppTheme` Token 与 L2 公共组件 | [UI_IMPLEMENTATION.md](./UI_IMPLEMENTATION.md)、`03-compose-architecture/*` | 完成代码变更与 `@Preview` 覆盖 |
| **阶段 7：截图对比与功能/无障碍测试** | 执行编译构建、Semantics UI 测试与多维度截图对比（Light/Dark、200% 字号、Compact/Expanded） | [UI_TESTING.md](./UI_TESTING.md)、[ACCESSIBILITY_TESTING.md](../03-compose-architecture/ACCESSIBILITY_TESTING.md) | 产出实测结果并区分已测与未测项 |
| **阶段 8：执行设计规范验收并交付** | 对照 Release Gate 完成 6 大模块核验，确保无 `Critical` 遗留且保留可回滚边界 | [UI_ACCEPTANCE.md](./UI_ACCEPTANCE.md) | 输出最终验收报告（`APPROVED`/`REJECTED`） |

---

## 4. 七条工程保护红线（Engineering Guardrails）

在阶段 6 实施任何代码修改时，以下红线具有一票否决效力：

1. **不擅自修改业务逻辑**：禁止改动已有业务校验、计算规则、状态机流转或后台调度逻辑（除非需求明确要求）。
2. **不擅自删除原有功能**：改版或精简视觉时，不得以“页面更干净”为由悄悄删掉原有入口、筛选条件或辅助操作（应采用渐进披露收纳入溢出菜单或 Sheet）。
3. **不擅自修改数据模型与 API**：禁止更改后端 DTO、数据库表结构或对外接口签名；若界面需要新展示字段，仅在 UI 展示映射层组装。
4. **不擅自改变导航关系**：不得擅自增删顶层 Tab、改变深层链接路径或打断既有返回栈预期。
5. **优先复用公共组件**：必须先检索项目 L2 `core:designsystem` 公共组件，禁止为省事在页面内手搓重复按钮、卡片或弹窗。
6. **优先使用 Design Tokens**：颜色、字阶、圆角、高度、间距、动效必须来自 `AppTheme.*` / `MaterialTheme.*`，严禁散落裸色值、裸字号与魔数间距。
7. **保留可回滚边界**：遵循最小改动原则，不做顺手全文件格式化或无关重构，保证改前改后 diff 清晰可快速回滚。

---

## 5. 七条 AI 设计与审查工作纪律

1. **用数字说话，不用形容词**：写“辅助文案 `12sp`、`onSurfaceVariant` 与背景对比度 `3.1:1`，低于 `4.5:1` 要求”，不写“文字有点看不清”。
2. **先读后引，未引用则标明判断**：不凭记忆编造条款；所有发现均指明 `文件 › 章节`，无现成条文时显式标为工程判断。
3. **使用 Android / Compose 原生术语**：说 `NavigationBar`、`ModalBottomSheet`、`TopAppBar`、`TalkBack`、`Sentence case`，绝不混用 iOS 术语。
4. **冲突时明示权衡**：若业务需求与设计规范发生张力，按 `P0–P3` 给出冲突项、代价与推荐方案，交由用户决策。
5. **审查完整用户流，而非孤立单页**：同时检查进入该页的前置入口、操作后反馈去向、异常恢复与系统返回结果。
6. **不过度吹毛求疵**：若既有设计结构清晰、无障碍过关且符合平台习惯，直接给予简洁肯定，不为了显摆而凑无关紧要的 20 条鸡蛋挑骨头。
7. **不抹平产品个性**：规范用于保障可用性与原生感，而非把所有 App 压成千篇一律的空壳模板；尊重并保护项目在 `BRAND_IDENTITY.md` 中定义的独特识别元素（Signature Element）。
