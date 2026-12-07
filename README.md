# Android App Design System (`v1.0`)

**Kotlin + Jetpack Compose · AI-Driven · Material Design 3**

> 一套专门面向 **Android 原生应用开发** 的长期可维护设计架构、UI/UX 规范与跨 AI 工具执行标准。
> 无论团队或个人使用 **Codex、Cursor、Claude Code、Antigravity** 还是其他 AI 编程助手，开发任何原生 Android App 界面之前，先读取本体系。

---

## 一、核心设计哲学与架构亮点

1. **四层权威分工与 `P0 → P1 → P2 → P3` 冲突裁决**：
   - **`P0` Android 官方硬约束**（Android Developers）：`48dp × 48dp` 触控热区、对比度 `4.5:1 / 3.0:1`、`sp` + `200%` 字体缩放、TalkBack 语义、Edge-to-Edge / `WindowInsets`、Predictive Back 与 Reduce Motion。
   - **`P1` 项目显式定制契约**（`05-project-template/`）：具体项目的品牌色、字体族、视觉记忆点与登记在案的例外（不得突破 `P0`）。
   - **`P2` Android 核心视觉与组件标准**（Material Design 3）：Color Roles、5 级 `surfaceContainer`、Type Scale、Shape/Elevation、Motion 与自适应规范。
   - **`P3` 通用设计理念与工艺参考**（Apple HIG）：仅吸收信息层级、留白克制、容错反馈与 Craft 工艺，**严禁照搬** iOS 控件、手势、Liquid Glass 或 SF Symbols。
2. **契约与实现彻底解耦（`02` vs `03`）**：
   - `02-android-design-system/` 只规定“界面应该长什么样”与 DTCG 变量，不含任何 Jetpack Compose 代码；
   - `03-compose-architecture/` 负责规定如何将 Token 映射为 Kotlin `MaterialTheme`、UDF 状态管理与无障碍测试。
3. **DTCG 2025.10 无预设品牌色单一事实来源（SSOT）**：
   - `TOKENS.json` 严格沉淀官方客观标尺与语义槽位，**不预设任何品牌色与具体业务页面**，具体项目通过 `PROJECT_TOKENS.json` 注入。
4. **独立、零外部依赖的 AI 工作流**：
   - 将设计审查流程、五维度检查框架、分级标准与报告结构完全内化到 `04-ai-workflow/`，无需安装或依赖任何第三方外部 Skill 即可跨工具独立运转。

---

## 二、完整目录导航

```text
Android-Design-System/
├── README.md                                  # 本总览与跨 AI 工具接入指南
├── AGENTS.md                                  # Codex / Antigravity / 通用 AI 仓库级指令
├── CLAUDE.md                                  # Claude Code 仓库级指令
├── scripts/verify_design_system.ps1           # v1.0 自动化一致性与合规回归校验脚本
├── 01-design-foundation/                      # 【为什么这样设计】底层原则与权威边界
├── 02-android-design-system/                  # 【界面应该长什么样】设计规范与 DTCG Tokens (SSOT)
├── 03-compose-architecture/                   # 【如何用 Compose 实现】Kotlin 架构规范与 Theme 骨架
├── 04-ai-workflow/                            # 【AI 如何按流程执行】8 阶段指令、审查、实施、测试与验收
├── 05-project-template/                       # 【具体项目接入模板】新 App 复制填写
└── references/                                # 官方索引、研究过滤记录与验证报告
```

### 1. `01-design-foundation/`（设计基础层）
- [DESIGN_PRINCIPLES.md](./01-design-foundation/DESIGN_PRINCIPLES.md) — 体系最高设计宪法、`P0–P3` 优先级、六大原则与溯源规则
- [MATERIAL3_REFERENCE.md](./01-design-foundation/MATERIAL3_REFERENCE.md) — Material Design 3、Android Developers 与 DTCG 核心依据综述
- [APPLE_HIG_REFERENCE.md](./01-design-foundation/APPLE_HIG_REFERENCE.md) — Apple HIG 八项通用原则 Android 转化与严格剔除红线
- [ACCESSIBILITY.md](./01-design-foundation/ACCESSIBILITY.md) — `P0` 级无障碍基线与 8 项底线自检清单

### 2. `02-android-design-system/`（Android 设计体系层）
- [DESIGN.md](./02-android-design-system/DESIGN.md) — 设计体系总入口与 AI 按需阅读路由表
- [TOKENS.json](./02-android-design-system/TOKENS.json) — DTCG 2025.10 三层设计变量（`reference → semantic → component`）
- [COLOR_SYSTEM.md](./02-android-design-system/COLOR_SYSTEM.md) — 语义色角色、5 级 Surface Container、Light/Dark、Dynamic Color 与 State Layer
- [TYPOGRAPHY.md](./02-android-design-system/TYPOGRAPHY.md) — 15 项 Baseline 字阶、Sentence case、中文混排与 `200%` 缩放存活
- [SPACING_LAYOUT.md](./02-android-design-system/SPACING_LAYOUT.md) — `4dp/8dp` 网格、`WindowSizeClass` 五档断点、Canonical Layouts 与安全区
- [SHAPES_ELEVATION.md](./02-android-design-system/SHAPES_ELEVATION.md) — 7 档圆角、非对称/同心圆角、Elevation `0–5` 与阴影克制
- [ICONOGRAPHY.md](./02-android-design-system/ICONOGRAPHY.md) — Material Symbols 风格统一、尺寸与 `48dp` 热区分离、RTL 镜像
- [COMPONENTS.md](./02-android-design-system/COMPONENTS.md) — 按钮强调层级、卡片、表单控件、浮层决策矩阵与 8 态组件状态
- [NAVIGATION.md](./02-android-design-system/NAVIGATION.md) — Bar / Rail / Drawer 自适应切换、TopAppBar、FAB 与 Predictive Back
- [MOTION.md](./02-android-design-system/MOTION.md) — Spring 优先、Duration & Easing 标尺、四大转场与 Reduce Motion 降级

### 3. `03-compose-architecture/`（Jetpack Compose 实现架构层）
- [COMPOSE_UI.md](./03-compose-architecture/COMPOSE_UI.md) — 命名约定、`Modifier` 顺序红线、Slot API、重组性能与 `@Preview`
- [THEME_ARCHITECTURE.md](./03-compose-architecture/THEME_ARCHITECTURE.md) — `TOKENS.json` → `MaterialTheme` 与 `AppTheme` (`staticCompositionLocalOf`) 映射
- [COMPONENT_ARCHITECTURE.md](./03-compose-architecture/COMPONENT_ARCHITECTURE.md) — `core:designsystem` 单向依赖、L1–L3 分层、`*Route` / `*Screen` 拆分
- [STATE_MANAGEMENT.md](./03-compose-architecture/STATE_MANAGEMENT.md) — UDF 单向数据流、`collectAsStateWithLifecycle()`、状态化事件与副作用治理
- [RESPONSIVE_UI.md](./03-compose-architecture/RESPONSIVE_UI.md) — `currentWindowAdaptiveInfo()`、`NavigationSuiteScaffold`、多窗格与 `WindowInsets`
- [ACCESSIBILITY_TESTING.md](./03-compose-architecture/ACCESSIBILITY_TESTING.md) — Semantics 落地、`createComposeRule` 无障碍测试与截图回归矩阵
- [LEGACY_MIGRATION_AND_OEM_PLAYBOOK.md](./03-compose-architecture/LEGACY_MIGRATION_AND_OEM_PLAYBOOK.md) — 老项目 Compose 渐进迁移、原生 View 融合、国产 ROM Force Dark 防护与材质收敛实战手册
- [examples/DesignTokens.kt](./03-compose-architecture/examples/DesignTokens.kt) & [examples/AppTheme.kt](./03-compose-architecture/examples/AppTheme.kt) — Kotlin Theme & Tokens 参考实现骨架

### 4. `04-ai-workflow/`（AI 跨工具执行工作流）
- [AI_INSTRUCTIONS.md](./04-ai-workflow/AI_INSTRUCTIONS.md) — AI 执行总指令（8 阶段流程、等待确认硬卡点、7 条工程保护红线）
- [UI_AUDIT.md](./04-ai-workflow/UI_AUDIT.md) — 4 步审查流程、5 维度审查与 Craft 6 问、分级与报告模板
- [UI_IMPLEMENTATION.md](./04-ai-workflow/UI_IMPLEMENTATION.md) — 四步实施顺序与变更汇报模板
- [UI_TESTING.md](./04-ai-workflow/UI_TESTING.md) — 三层验证闭环、截图自查清单与实测/未测区分模板
- [UI_ACCEPTANCE.md](./04-ai-workflow/UI_ACCEPTANCE.md) — Release Gate 阻断门槛、六大验收清单与交付报告模板

### 5. `05-project-template/`（新项目接入模板）
- [PRODUCT_PROFILE.md](./05-project-template/PRODUCT_PROFILE.md) — 产品定位与设备形态范围模板
- [BRAND_IDENTITY.md](./05-project-template/BRAND_IDENTITY.md) — 品牌调性、种子色决策、记忆点与 `P1` 例外登记表
- [PROJECT_TOKENS.json](./05-project-template/PROJECT_TOKENS.json) — DTCG 2025.10 项目专属覆盖变量模板
- [PAGE_SPECIFICATION.md](./05-project-template/PAGE_SPECIFICATION.md) — 单页设计提案、ASCII 草图与全状态核对表

### 6. `references/`（权威索引与研究归档）
- [OFFICIAL_SOURCES.md](./references/OFFICIAL_SOURCES.md) — 四大官方权威来源章节索引与基准数值速查
- [APPLE_SKILL_MAPPING.md](./references/APPLE_SKILL_MAPPING.md) — `dickwu/apple-design-skill` 审查机制提炼与 Apple 专属剔除归档
- [VALIDATION_DRY_RUN.md](./references/VALIDATION_DRY_RUN.md) — 全仓库规范一致性校验与虚拟 Android App 首页端到端 Dry-Run 验证报告

---

## 三、跨 AI 编程工具接入指南

当你在具体的 Android App 工程中使用不同 AI 工具时，在目标 App 仓库中放入以下轻量化入口指引（将 `<path-to-Android-Design-System>` 替换为本仓库本地路径或 Git 子模块路径）：

### 1. Codex / 通用约定（`AGENTS.md`）
```markdown
# Android UI & Compose 开发规范
开发、修改或审查任何界面时，必须优先读取并严格遵循：
- `<path-to-Android-Design-System>/04-ai-workflow/AI_INSTRUCTIONS.md`
- `<path-to-Android-Design-System>/02-android-design-system/DESIGN.md`
- `<path-to-Android-Design-System>/02-android-design-system/TOKENS.json`
- 本项目设计模板目录：`./design-system/`（复制自 `05-project-template/`）
未按第 5 阶段提交设计提案并获得确认前，禁止直接修改界面代码。
```

### 2. Claude Code（`CLAUDE.md`）
```markdown
# Claude Code Instructions - Android UI
在执行任何 Kotlin / Jetpack Compose UI 任务前：
1. 先读取 `<path-to-Android-Design-System>/04-ai-workflow/AI_INSTRUCTIONS.md` 与 `02-android-design-system/DESIGN.md`。
2. 遵循 P0 > P1 > P2 > P3 冲突裁决与 8 阶段执行流程，在阶段 5 停下等待确认后再进入阶段 6 编码。
3. 所有视觉样式必须消费项目 `AppTheme`，严禁硬编码色值、字号与非网格间距。
```

### 3. Cursor（`.cursor/rules/android-design-system.mdc`）
```markdown
---
description: Android Kotlin + Jetpack Compose + M3 UI 设计与开发规范
globs: ["**/*.kt", "**/res/**/*.xml"]
alwaysApply: false
---
修改或新增 Compose UI 前，必须阅读 `<path-to-Android-Design-System>/04-ai-workflow/AI_INSTRUCTIONS.md`、
`02-android-design-system/DESIGN.md` 与对应 `03-compose-architecture/` 规范。
严格执行 Route/Screen 分离、AppTheme Token 消费、48dp 最小热区与 WindowInsets 安全避让。
```

### 4. Antigravity
- 可直接在对话或全局/工作区规则中声明：*“涉及 Android UI 设计、审查与 Compose 编码时，先读取 `<path-to-Android-Design-System>/04-ai-workflow/AI_INSTRUCTIONS.md` 并严格按 8 阶段流程执行。”*

---

## 四、新 Android 项目 4 步接入路线

1. **复制模板**：将 `05-project-template/` 复制到你的 Android 仓库（如 `docs/design-system/`），填好 `PRODUCT_PROFILE.md`、`BRAND_IDENTITY.md` 与 `PROJECT_TOKENS.json`。
2. **搭建主题层**：参考 [DesignTokens.kt](./03-compose-architecture/examples/DesignTokens.kt) 与 [AppTheme.kt](./03-compose-architecture/examples/AppTheme.kt)，在项目 `core:designsystem` 中接入项目专属 `ColorScheme` 与 `AppStatusColors`。
3. **接入 AI 指令**：按上节配置 `AGENTS.md` / `CLAUDE.md` / `.cursor/rules/`。
4. **按 8 阶段工作**：让 AI 先审查与出方案（阶段 1–5），人工确认后再实施、跑 Semantics/截图测试并验收（阶段 6–8）。

---

## 五、当前建设里程碑与自检维护

- **Phase 1**：官方设计依据研究与 `01-design-foundation/` + `references/` — **已完成**
- **Phase 2**：`02-android-design-system/`（含 DTCG `TOKENS.json`）与 `05-project-template/` — **已完成**
- **Phase 3**：`03-compose-architecture/` 与 Kotlin Theme/Tokens 参考骨架 — **已完成**
- **Phase 4**：`04-ai-workflow/` AI 执行工作流与 `README.md` — **已完成**
- **Phase 5**：全仓库规范一致性校验 + 虚拟 Android App 首页端到端 Dry-Run 验证 — **已完成（v1.0 发布就绪）**

### 维护本仓库后运行一键回归自检
```powershell
powershell -ExecutionPolicy Bypass -File scripts/verify_design_system.ps1
```

---

## 六、参考来源、致谢与声明

本体系仅作为 Android UI/UX 规范文档与 AI 工程协作标准，严格注明以下外部权威资料与开源项目参考，以尊重原作者与版权方权益：

1. **Google Material Design 3 & Android Developers（Google LLC）**
   - 参考入口：[Material Design 3](https://m3.material.io/)、[Android Developers Design & Compose](https://developer.android.com/design)
   - 说明：本体系的核心视觉角色、排版字阶、表面容器阶梯、自适应布局、Compose 架构规范与无障碍硬约束（`P0`/`P2`）均依据上述官方文档整理，相关规范与商标权益归 Google LLC 所有。
2. **Design Tokens Community Group (DTCG)**
   - 参考入口：[Design Tokens Community Group](https://www.designtokens.org/)
   - 说明：`TOKENS.json` 与 `PROJECT_TOKENS.json` 遵循 DTCG 2025.10 稳定版格式规范与 `{alias}` 引用语义。
3. **Apple Human Interface Guidelines (Apple Inc.)**
   - 参考入口：[Apple HIG](https://developer.apple.com/design/human-interface-guidelines/)
   - 说明：仅提取跨平台通用设计理念与细节工艺（视觉层级、留白克制、容错反馈等）作为 `P3` 层审美参考，不照搬 iOS/macOS 专属控件、手势与交互规范；相关商标与版权归 Apple Inc. 所有。
4. **`dickwu/apple-design-skill`**
   - 开源仓库：[dickwu/apple-design-skill](https://github.com/dickwu/apple-design-skill)
   - 致谢与边界说明：本项目 AI 审查工作流（4 步审查法、五维度框架、问题严重程度分级、三要素报告结构与 AI 审查纪律）深受该开源项目工程方法论启发并致以诚挚感谢。本仓库已按 Android 与 Material Design 3 语境对其进行了独立重写与全量本地化适配（具体吸收与剔除清单详见 [APPLE_SKILL_MAPPING.md](./references/APPLE_SKILL_MAPPING.md)），**不包含该项目的任何原始源码，亦不构成外部运行时依赖**。
5. **`rdev/liquid-glass-react`**
   - 开源仓库：[rdev/liquid-glass-react](https://github.com/rdev/liquid-glass-react)
   - 说明：[LEGACY_MIGRATION_AND_OEM_PLAYBOOK.md](./03-compose-architecture/LEGACY_MIGRATION_AND_OEM_PLAYBOOK.md) 第 4 节关于“特定项目显式登记 `P1` 例外时玻璃材质折射边与磨砂可读性权衡”的工程总结，曾参考开源社区与该项目在光学分层对比度方面的思路，未引入任何第三方代码。
6. **独立与非隶属声明**
   - 本仓库为个人/团队整理的独立 Android 设计体系与 AI 协作工程标准，与 Google LLC、Apple Inc. 及上述开源项目作者无任何官方隶属、合作或背书关系。如任何条目存在引用标注遗漏或版权/归属异议，欢迎通过 GitHub Issue 告知，我们将在第一时间补充或修正。
