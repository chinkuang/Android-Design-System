# Compose 无障碍实施与测试规范（Accessibility & Testing）

> **文档定位**：规定如何在 Jetpack Compose 中代码级落地 [ACCESSIBILITY.md](../01-design-foundation/ACCESSIBILITY.md) 的 `P0` 无障碍底线，并建立面向无状态 `*Screen` 与公共组件的 Semantics UI 测试及截图回归测试标准（与 [UI_TESTING.md](../04-ai-workflow/UI_TESTING.md) 对接）。

---

## 1. Compose 无障碍编码落地 (`P0`)

### 1.1 最小触控热区 `48dp × 48dp`
- **具体规则**：
  1. 标准 Material 3 交互组件（`Button`、`IconButton`、`Checkbox`、`Switch`、`RadioButton`）默认自带扩展点击热区，优先直接选用。
  2. 任何自定义可点击容器或行内图标操作，必须在 `Modifier.clickable` **之前或同时**确保最小尺寸不低于 `48dp × 48dp`：
     - 使用 `Modifier.minimumInteractiveComponentSize()`（M3 提供的自动扩展至 48dp 修饰符），或显式约束 `Modifier.sizeIn(minWidth = AppTheme.dimensions.minTouchTarget, minHeight = AppTheme.dimensions.minTouchTarget)`。
  3. **禁止**在自定义 `IconButton` 外层强行传入 `Modifier.size(24.dp)` 把点击热区压缩至小于 `48dp`（若需视觉图标为 `24dp`，应把视觉大小设在内层 `Icon` 上，而不是压扁外层容器）。
- **设计依据**：`[OFFICIAL-ANDROID]` *Touch targets in Compose (P0)*。

### 1.2 Semantics 语义树与 TalkBack 优化
- **具体规则**：
  1. **图标与图片描述**：有独立功能或语义的 `Icon` / `Image` 必须设置清晰的 `contentDescription`（动作或状态名，**禁加“按钮/图标”后缀**）；纯装饰性或已有相邻完整文本描述的图标，必须显式传入 `contentDescription = null`。
  2. **节点合并（Merge）**：包含标题、副标题、图标的整体可点击列表项或卡片，外层使用 `Modifier.clickable` 或 `Surface(onClick = ...)` 时 Compose 会自动合并子节点；若是只读复合信息卡，显式使用 `Modifier.semantics(mergeDescendants = true) {}` 避免 TalkBack 分碎播报。
  3. **自定义控件语义声明**：自绘组件或非标准开关必须通过 `Modifier.semantics` 或 `Modifier.clearAndSetSemantics` 正确暴露 `role`、`stateDescription`（如“已开启/未读 3 条”）、`heading()`（区块大标题，方便读屏用户快速跳转）与 `liveRegion`（即时动态更新通知如搜索结果数变化）。
  4. **提供自定义无障碍操作**：滑动删除等手势操作必须同时通过 `customActions` 向读屏用户提供等价点击菜单动作。
- **设计依据**：`[OFFICIAL-ANDROID]` *Semantics in Compose (P0)*。

### 1.3 `200%` 字体缩放与键盘焦点支持
- **具体规则**：
  1. 文本字号一律消费 `AppTheme.typography`（`.sp`）；文本容器禁止使用固定 `Modifier.height(...)`，应使用 `Modifier.heightIn(min = ...)` 随大字号折行自然撑开。
  2. 重要横向并列区域（如左右标题+按钮）在大字号或窄屏下可结合 `FlowRow` 或自适应切换纵向排列，防止文字挤压成一列单字。
  3. 所有自定义可交互元素支持外接键盘 `Modifier.focusable()` 与清晰的焦点视觉态，禁止遮挡系统焦点高亮环。
- **设计依据**：`[OFFICIAL-ANDROID]` *Scalable text & Keyboard focus (P0)*。

---

## 2. Compose UI 自动化测试规范 (`createComposeRule`)

- **设计目的**：验证状态流转、点击响应、无障碍树完整性与边界状态，不依赖脆弱的像素坐标或真实后端。
- **具体规则**：
  1. **测试目标**：优先针对无状态 `*Screen` 与 L2 `core:designsystem` 公共组件编写自动化测试（JVM Robolectric 或 Android Instrumented Test）。
  2. **标准规则初始化**：使用 `createComposeRule()`（或需访问 Activity 上下文时使用 `createAndroidComposeRule<ComponentActivity>()`），并包裹真实 `AppTheme` 渲染待测组件。
  3. **节点定位优先级（语义驱动）**：
     - **首选**：`onNodeWithText(...)`、`onNodeWithContentDescription(...)`、`onNode(hasClickAction() and ...)`——这同时强迫代码具备良好的可访问性语义。
     - **末选兜底**：仅当节点确实无唯一可见文本（如复杂纯图形骨架屏或同页多动态列表区）时才使用 `Modifier.testTag("...")`，且 `testTag` 不可替代 `contentDescription`。
  4. **必须包含的测试断言维度**：
     - **交互路径**：验证点击/输入后回调被正确触发及 `UiState` 变化后的视觉节点存在性（`assertIsDisplayed()`、`assertIsEnabled()` / `assertIsNotEnabled()`）。
     - **无障碍专项断言**：验证关键按钮 `assertHasClickAction()`、`assertContentDescriptionEquals(...)`、触控尺寸不小于 `48.dp`（`assertHeightIsAtLeast(48.dp)` / `assertWidthIsAtLeast(48.dp)`），并建议启用 Jetpack Compose `enableAccessibilityChecks()`（ATF 无障碍检查）。
     - **状态覆盖**：至少覆盖 `Content`、`Empty`、`Error` 与 `Loading` 四种状态下的核心节点可见性与可交互性。
- **设计依据**：`[OFFICIAL-ANDROID]` *Testing your Compose layout & Accessibility checks*。
- **推荐值 / 适用范围**：所有 L2 公共组件与核心业务 `*Screen`。
- **例外情况**：纯视觉动画微调测试可在集成端通过 `mainClock.advanceTimeBy(...)` 精确控制虚拟时钟验证中间帧。

### 标准测试骨架示例

```kotlin
class TaskCardTest {
    @get:Rule
    val composeRule = createComposeRule()

    @Test
    fun taskCard_meetsTouchTarget_andInvokesClick() {
        var clicked = false
        composeRule.setContent {
            AppTheme(dynamicColor = false) {
                Surface {
                    AppActionCard(
                        title = "Review design tokens",
                        onClick = { clicked = true },
                    )
                }
            }
        }

        val cardNode = composeRule.onNodeWithText("Review design tokens")
        cardNode.assertIsDisplayed()
        cardNode.assertHasClickAction()
        cardNode.assertHeightIsAtLeast(48.dp)
        cardNode.performClick()
        assertTrue(clicked)
    }
}
```

---

## 3. 视觉截图回归测试矩阵

- **设计目的**：捕获单纯 Semantics 断言无法发现的排版重叠、颜色对比失衡、圆角裁切异常或 `200%` 字号溢出问题。
- **具体规则**：
  1. 推荐采用官方 **Compose Preview Screenshot Testing**（基于 `@Preview` 自动生成基准与对比差异）或 JVM 级 **Roborazzi / Paparazzi** 跑在本地快速验证循环中（具体测试执行步骤见 [UI_TESTING.md](../04-ai-workflow/UI_TESTING.md)）。
  2. 核心页面与 L2 组件截图回归矩阵至少覆盖以下组合：
     - **主题模式**：`Light` vs `Dark`
     - **字体缩放**：`1.0f` (标准) vs `2.0f` (`P0` 超大字号生存检测)
     - **窗口尺寸**：`Compact (<600dp)` vs `Expanded (>=840dp)`
     - **页面状态**：`Content` / `Empty` / `Error`
- **设计依据**：`[OFFICIAL-ANDROID]` *Compose Preview Screenshot Testing*；`[RECOMMENDED]` *Visual regression matrix*。
- **推荐值 / 适用范围**：所有发布前变更的 L2 公共组件及核心产品页面。
- **例外情况**：含随机动态时间戳或实时动画的截图用例，须注入固定伪造时间与冻结帧以保证截图确定性。
