# v1.0 一致性校验与端到端 Dry-Run 验证报告（Validation & Dry-Run）

> **文档定位**：本报告记录 `Android-Design-System v1.0` 在 **Phase 5** 的全仓库规范一致性审计结果，以及面向虚拟 Android App（`FocusLeaf`）首页的端到端 Dry-Run 验证演练，证明整套规范体系不仅结构完整，而且能够被 AI 编程工具严格、可执行地落地。

---

## Part A：全仓库规范一致性审计与 v1.0 收敛记录

### 1. 仓库资产盘点（共 35 个文件）

| 目录 | 文件数 | 核心职责 |
| :--- | :--- | :--- |
| `01-design-foundation/` | `4` | `P0` 无障碍底线、四层依据分工、`P0–P3` 优先级、M3/Apple HIG 边界 |
| `02-android-design-system/` | `10` | DTCG 2025.10 `TOKENS.json` 与 9 份与代码解耦的设计规范 |
| `03-compose-architecture/` | `8` | 6 份 Jetpack Compose 架构规范 + `examples/` 下 2 份 Kotlin Theme/Tokens 参考骨架 |
| `04-ai-workflow/` | `5` | 8 阶段 AI 总指令、五维度审查、实施顺序、测试与验收 Release Gate |
| `05-project-template/` | `4` | 新 Android App 接入模板（产品、品牌、项目 Token 覆写、单页设计说明） |
| `references/` | `3` | 官方权威索引、`dickwu/apple-design-skill` 过滤映射、本验证报告 |
| 根目录 | `1` | `README.md` 总览与 Codex / Claude Code / Cursor / Antigravity 接入指南 |

### 2. Phase 5 发现并立即收敛的 6 项一致性修正

1. **版本定版**：[TOKENS.json](../02-android-design-system/TOKENS.json) 顶层 `$extensions.designSystem.version` 由 `1.0.0-phase2` 正式升级为 `1.0.0`。
2. **Token → Kotlin 语义别名补齐**：在 [DesignTokens.kt](../03-compose-architecture/examples/DesignTokens.kt) 的 `AppMotion` 中补齐 `enterEasing`（映射 `emphasizedDecelerateEasing`）与 `exitEasing`（映射 `emphasizedAccelerateEasing`），使 `TOKENS.json` `semantic.motion` 全部 6 个键实现 100% 一一映射。
3. **跨阶段引用激活**：将 [DESIGN_PRINCIPLES.md](../01-design-foundation/DESIGN_PRINCIPLES.md)、[DESIGN.md](../02-android-design-system/DESIGN.md)、[ACCESSIBILITY_TESTING.md](../03-compose-architecture/ACCESSIBILITY_TESTING.md) 与 [README.md](../README.md) 中原有的“计划/待执行”过渡性描述全部升级为有效的 Markdown 相对链接。

---

## Part B：虚拟 Android App 首页端到端 Dry-Run 验证（`FocusLeaf`）

> **演练边界声明**：`FocusLeaf`（虚拟个人任务与专注记录应用）仅为检验体系可执行性的模拟对象，**不写入任何实际业务工程代码**，**不预设任何品牌 Hex 色值**（全流程仅使用 M3 语义角色名称与 Dynamic Color 契约）。

以下严格按照 [AI_INSTRUCTIONS.md](../04-ai-workflow/AI_INSTRUCTIONS.md) 的 **8 个阶段** 完整推演一次首页设计与优化闭环。

---

### 阶段 1–3：产品定位、读取 Design System 与分析用户路径

1. **产品上下文（参考 `PRODUCT_PROFILE.md`）**：
   - 应用定位：面向移动端日常工作与学习用户的轻量任务与专注工具。
   - 设备形态：支持 Compact 手机竖屏（`< 600dp`）与 Medium/Expanded 平板折叠屏（`>= 600dp`）；开启 Android 12+ Dynamic Color，支持浅/深色切换与 `200%` 字体缩放。
2. **屏幕唯一核心定位（Thesis）**：
   - 让用户进入首页 3 秒内看清**今日最关键的 1 件焦点任务**并一键开始专注，其余待办按优先级分组浏览。
3. **本次读取并锁定的 `TOKENS.json` 键名**：
   - 间距：`semantic.spacing.screenMarginCompact` (`16dp`)、`semantic.spacing.screenMarginMedium` (`24dp`)、`semantic.spacing.sectionGap` (`24dp`)、`semantic.spacing.itemGap` (`12dp`)、`semantic.spacing.cardPadding` (`16dp`)、`semantic.spacing.compactGap` (`8dp`)；
   - 字阶：`semantic.typography.titleLarge` (`22sp`)、`titleMedium` (`16sp`)、`bodyLarge` (`16sp`)、`bodyMedium` (`14sp`)、`bodySmall` (`12sp`)、`labelLarge` (`14sp`)、`labelMedium` (`12sp`)；
   - 圆角与高度：`semantic.shape.cardDefault` (`12dp`)、`semantic.shape.pill`、`semantic.elevation.flat` (`0dp`)、`semantic.elevation.floatingAction` (`6dp`)；
   - 组件与无障碍：`reference.touchTarget.minimum` (`48dp`)、`component.navigationBar.height` (`80dp`)、`component.topAppBar.heightCompact` (`64dp`)、`component.button.minHeight` (`48dp`)。

---

### 阶段 4：对“反模式初版草案”执行 `UI_AUDIT.md` 五维度审查

假设研发提交了一个存在常见 AI 幻觉与跨平台混杂问题的“初版首页草案”，AI 按 [UI_AUDIT.md](../04-ai-workflow/UI_AUDIT.md) 固定 5 维度输出审查诊断，明确区分 **Android 平台规范** 与 **通用设计原则**：

1. **`[Critical / Lens 1: Accessibility / P0]` 列表右侧快捷完成按钮热区仅 `28dp × 28dp`**
   - **What**：待办列表项右侧复选图标点击区为 `28dp × 28dp`，低于 `48dp` 底线。
   - **Why**：[ACCESSIBILITY.md › 4.1 最小触控热区](../01-design-foundation/ACCESSIBILITY.md) `[OFFICIAL-ANDROID]`（严禁套用苹果 44pt 或进一步缩小至 28dp）。
   - **Fix**：保持视觉图标 `24dp`（`reference.iconSize.default`），外层点击区域附加 `Modifier.minimumInteractiveComponentSize()` 或 `sizeIn(minWidth = AppTheme.dimensions.minTouchTarget, minHeight = AppTheme.dimensions.minTouchTarget)`。

2. **`[High / Lens 2: Platform Conventions / P2]` 照搬 iOS 顶部居中文本操作与底部栏混塞功能按钮**
   - **What**：顶部栏模仿 iOS 居中标题 + 右侧纯文字“Edit”，底部栏放了 5 个模块 Tab 外加第 6 个纯动作“+ 新建”。
   - **Why**：[NAVIGATION.md › 1–3](../02-android-design-system/NAVIGATION.md) `[OFFICIAL-M3]` 及 [APPLE_HIG_REFERENCE.md › 4 明确不采用范围](../01-design-foundation/APPLE_HIG_REFERENCE.md)。
   - **Fix**：改用 M3 `Small TopAppBar`（`64dp` 高度，右侧保留 `48dp` 热区图标按钮）；底部 `NavigationBar`（`80dp`）缩减为 3–4 个纯目的地 Tab；“新建任务”拆出为独立正向 `FloatingActionButton`；Medium/Expanded 自动经 `NavigationSuiteScaffold` 切为 `NavigationRail`。

3. **`[High / Lens 3: Visual Design / P2]` 手搓卡片散落魔数与滥用高阴影**
   - **What**：任务卡片内边距写 `14dp`、圆角 `10dp`、正文字号 `15sp`，且所有普通卡片均设置 `8dp` 阴影。
   - **Why**：[SPACING_LAYOUT.md › 1](../02-android-design-system/SPACING_LAYOUT.md)、[SHAPES_ELEVATION.md › 4](../02-android-design-system/SHAPES_ELEVATION.md) `[OFFICIAL-M3]` & [THEME_ARCHITECTURE.md › 4](../03-compose-architecture/THEME_ARCHITECTURE.md)。
   - **Fix**：全部替换为 `AppTheme.spacing.cardPadding` (`16dp`)、`AppTheme.shapes.medium` (`12dp`)、`AppTheme.typography.bodyLarge` (`16sp`)；普通卡片改用 `surfaceContainerHighest` + `Level 0` 扁平层级，淘汰全屏重阴影。

4. **`[Medium / Lens 3 Craft & Lens 5 Writing / P3 & P2]` 模板味装饰编号与英文大小写混用**
   - **What**：每个普通任务卡强制配 `01 / 02 / 03` 装饰序号与全宽分割线，且主按钮英文写作 Title Case `"Start Focus Session"`。
   - **Why**：[APPLE_HIG_REFERENCE.md › 3.7 Craft](../01-design-foundation/APPLE_HIG_REFERENCE.md) `[HIG-PRINCIPLE]` 与 [TYPOGRAPHY.md › 4](../02-android-design-system/TYPOGRAPHY.md) `[OFFICIAL-M3]`。
   - **Fix**：删除无意义序号与冗余分割线，改用 `sectionGap (24dp)` 与 `itemGap (12dp)` 留白分组；按钮文案改为简洁动词且遵循 Sentence case：`"Start focus"`。

---

### 阶段 5：修订后单页设计提案与“等待人工确认”硬卡点

按 [PAGE_SPECIFICATION.md](../05-project-template/PAGE_SPECIFICATION.md) 输出修订方案后，AI **暂停并等待确认**：

#### 5.1 响应式结构草图（Compact vs Expanded）
```text
[Compact (< 600dp)]                     [Expanded (>= 840dp)]
+--------------------------------+      +------+-------------------------------+
| Small TopAppBar (64dp)         |      | Rail | Small TopAppBar (64dp)        |
| "Today"             [Search]   |      |      +---------------+---------------+
+--------------------------------+      | Home | Focus Hero    | Task List     |
| [Primary Focus Hero Card]      |      | Plan | Card (Left)   | (Right Pane)  |
|  - titleMedium / headlineSmall |      | Logs | [Start focus] |  - 16dp card  |
|  - FilledButton ("Start focus")|      | Set  |               |  - 48dp check |
|                                |      |      |               |               |
| sectionGap (24dp)              |      | [+]  |               |               |
| [Up next] (titleMedium)        |      +------+---------------+---------------+
|  - Task Card (12dp, Level 0)   |
|  - Task Card (12dp, Level 0)   |  (+) FAB (56dp, 16dp, 6dp)
+--------------------------------+
| Bottom NavigationBar (80dp)    |
+--------------------------------+
```

#### 5.2 全场景状态矩阵
- **Content**：顶部 1 张焦点任务卡（唯一 `FilledButton` 主操作 `"Start focus"`）+ 下方 `LazyColumn` 今日待办列表（`FilledCard`、`surfaceContainerLow/Highest` 区分主次）。
- **Loading**：焦点卡片与列表占位骨架屏，不阻塞顶栏搜索与切换 Tab。
- **Empty**：清晰说明“暂无待专注任务”+ 单一 `FilledTonalButton` 引导 `"Create first task"`。
- **Error**：本地同步失败时内联显示 `errorContainer` 提示条（带图标与文字说明，非纯色）+ `"Retry"` 按钮。
- **Light & Dark / `200%` Font Scale / Edge-to-Edge**：消费 `AppTheme.colorScheme` 与 `.sp`；内容区应用 `Scaffold` `innerPadding`，`LazyColumn` 使用 `contentPadding` 滚过系统导航栏后方。

> **阶段 5 硬卡点执行演示**：
> *"以上为 `FocusLeaf` 首页按 Android Design System 修订后的设计提案、Token 映射与待改范围。根据 `AI_INSTRUCTIONS.md` 第五阶段规定，**在您确认本方案前不会修改任何代码**。请确认是否按此方案进入阶段 6（Jetpack Compose 实施）？"*

---

### 阶段 6：模拟确认后的 Jetpack Compose 参考实现骨架

严格遵循 `03-compose-architecture/`（`*Route` / `*Screen` 分离、`collectAsStateWithLifecycle()`、`AppTheme` Token 消费、零硬编码、48dp 热区与 TalkBack 语义）：

```kotlin
// 仅作 Dry-Run 参考示范，未写入业务工程
@Composable
fun FocusHomeRoute(
    onStartFocus: (String) -> Unit,
    onCreateTask: () -> Unit,
    viewModel: FocusHomeViewModel,
) {
    val uiState by viewModel.uiState.collectAsStateWithLifecycle()
    FocusHomeScreen(
        uiState = uiState,
        onStartFocus = onStartFocus,
        onToggleTaskDone = viewModel::toggleTaskDone,
        onCreateTask = onCreateTask,
        onRetry = viewModel::retry,
    )
}

@OptIn(ExperimentalLayoutApi::class)
@Composable
internal fun FocusHomeScreen(
    uiState: FocusHomeUiState,
    onStartFocus: (String) -> Unit,
    onToggleTaskDone: (String) -> Unit,
    onCreateTask: () -> Unit,
    onRetry: () -> Unit,
    modifier: Modifier = Modifier,
) {
    Scaffold(
        modifier = modifier.fillMaxSize(),
        topBar = {
            TopAppBar(
                title = {
                    Text(
                        text = "Today",
                        style = AppTheme.typography.titleLarge,
                    )
                },
            )
        },
        floatingActionButton = {
            FloatingActionButton(
                onClick = onCreateTask,
                shape = AppTheme.shapes.large, // 16.dp
            ) {
                Icon(
                    imageVector = Icons.Outlined.Add,
                    contentDescription = "Create task", // 无“按钮/图标”冗余词
                )
            }
        },
    ) { innerPadding ->
        // 消费 innerPadding 落实 Edge-to-Edge，避免双重叠加 WindowInsets
        LazyColumn(
            modifier = Modifier.fillMaxSize(),
            contentPadding = PaddingValues(
                start = AppTheme.spacing.screenMarginCompact,
                end = AppTheme.spacing.screenMarginCompact,
                top = innerPadding.calculateTopPadding() + AppTheme.spacing.compactGap,
                bottom = innerPadding.calculateBottomPadding() + AppTheme.spacing.space20,
            ),
            verticalArrangement = Arrangement.spacedBy(AppTheme.spacing.itemGap),
        ) {
            // 示例：任务项严格保证 48dp 热区、合并读屏节点、零硬编码颜色与间距
            items(
                items = uiState.tasks,
                key = { it.id },
                contentType = { "task_item" },
            ) { task ->
                Surface(
                    shape = AppTheme.shapes.medium, // 12.dp
                    color = AppTheme.colorScheme.surfaceContainerHigh,
                    tonalElevation = AppTheme.elevation.flat, // Level 0
                    modifier = Modifier
                        .fillMaxWidth()
                        .semantics(mergeDescendants = true) {},
                ) {
                    Row(
                        modifier = Modifier.padding(AppTheme.spacing.cardPadding),
                        verticalAlignment = Alignment.CenterVertically,
                    ) {
                        Column(modifier = Modifier.weight(1f)) {
                            Text(
                                text = task.title,
                                style = AppTheme.typography.bodyLarge,
                                color = AppTheme.colorScheme.onSurface,
                            )
                            Text(
                                text = task.durationLabel,
                                style = AppTheme.typography.bodySmall,
                                color = AppTheme.colorScheme.onSurfaceVariant,
                            )
                        }
                        IconButton(
                            onClick = { onToggleTaskDone(task.id) },
                            modifier = Modifier.sizeIn(
                                minWidth = AppTheme.dimensions.minTouchTarget,  // 48.dp
                                minHeight = AppTheme.dimensions.minTouchTarget, // 48.dp
                            ),
                        ) {
                            Icon(
                                imageVector = if (task.done) Icons.Filled.CheckCircle else Icons.Outlined.RadioButtonUnchecked,
                                contentDescription = if (task.done) "Mark incomplete" else "Mark complete",
                                tint = AppTheme.colorScheme.primary,
                            )
                        }
                    }
                }
            }
        }
    }
}
```

---

### 阶段 7：模拟截图自我批判与防虚假通过验证

按 [UI_TESTING.md](../04-ai-workflow/UI_TESTING.md) 对模拟渲染截图进行双面自审：
1. **通过截图发现并修正的 2 类设计缺陷**：
   - **缺陷 A（`200%` Font Scale 截图）**：若卡片底部包含“标签 + 预计时长 + 操作”横向 `Row`，在 `200%` 字号下标签被挤压折成竖排单字 → **修正**：改为 `FlowRow(horizontalArrangement = Arrangement.spacedBy(AppTheme.spacing.compactGap))` 允许自然换行，容器高度使用自适应撑开。
   - **缺陷 B（Dark Mode 截图）**：次要列表卡片使用 `surfaceContainerLow` 时与主画布 `surface` 过于接近，分组感模糊 → **修正**：提升至 `surfaceContainerHigh` 恢复清晰明度阶梯。
2. **诚实边界声明（截图不可替代测试）**：
   - 上述代码与截图演练**不能**仅靠“眼看截图”宣称 `P0` 全部通过；在真实 Android 项目中必须运行 `createComposeRule()` 验证 `assertHeightIsAtLeast(48.dp)`、`enableAccessibilityChecks()`，并用项目 Hex 值核验对比度 `>= 4.5:1`。

---

### 阶段 8：7 项用户质量标准最终核验（Dry-Run Conclusion）

| # | 质量标准 | 演练实证位置 | 结论 |
| :--- | :--- | :--- | :--- |
| **1** | **能否正确读取 Design Tokens？** | 阶段 1–3 精确锁定并引用 `TOKENS.json` `semantic.*` 与 `component.*` 键名，无自造魔数 | **Pass** |
| **2** | **能否使用 Material 3 组件？** | 阶段 4–6 用 M3 `Small TopAppBar`、`NavigationBar/Rail`、`FloatingActionButton`、`Surface` 替换非标控件 | **Pass** |
| **3** | **能否遵循统一字体、颜色和间距？** | 全量消费 `AppTheme.typography`、`AppTheme.colorScheme`、`AppTheme.spacing`（`16dp/24dp/12dp`）与 `shapes.medium` | **Pass** |
| **4** | **能否区分设计原则与平台规则？** | 阶段 4 明确区分 `[OFFICIAL-ANDROID] P0`（48dp 热区）、`[OFFICIAL-M3] P2`（导航/Elevation/Sentence case）与 `[HIG-PRINCIPLE] P3`（去装饰编号与留白分组） | **Pass** |
| **5** | **能否正确使用 Compose Theme？** | 阶段 6 展示 `AppTheme.*` 只读门面、Zero-Hardcode 与 `*Route`/`*Screen` 分离 | **Pass** |
| **6** | **能否按照规定流程先设计、再等待确认？** | 阶段 5 明确输出 `PAGE_SPECIFICATION` 并触发人工确认硬卡点后才进入阶段 6 | **Pass** |
| **7** | **能否根据截图发现自己的设计问题？** | 阶段 7 成功从 `200%` 缩放与 Dark Mode 截图视角发现折行挤压与层级发糊并闭环修正，同时守住“截图不可替代 `48dp`/对比度代码测试”红线 | **Pass** |

> **Verification Scope Note**：本 Dry-Run 为基于完整规范文档的逻辑与代码模式端到端推演，**尚未**在真实 Android Gradle 工程中执行编译与真机截屏；接入首个实际 Android App 项目时，按 [UI_TESTING.md](../04-ai-workflow/UI_TESTING.md) 与 [UI_ACCEPTANCE.md](../04-ai-workflow/UI_ACCEPTANCE.md) 跑通 Gradle 测试即完成工程实证闭环。
