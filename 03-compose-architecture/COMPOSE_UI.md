# Jetpack Compose UI 编码规范（Compose UI）

> **文档定位**：本文件是 `03-compose-architecture/` 的声明式 UI 编码总规范，规定如何使用 Kotlin + Jetpack Compose 正确实现 [02-android-design-system](../02-android-design-system/DESIGN.md) 所定义的设计契约。
> **职责边界**：本文件只规范技术实现方式，不重新发明任何颜色、字号、圆角或间距数值；所有设计变量必须消费自 [THEME_ARCHITECTURE.md](./THEME_ARCHITECTURE.md) 提供的 `AppTheme` 与 `MaterialTheme`。

---

## 1. Composable 命名与纯函数心智模型

- **设计目的**：使代码可读性、重组行为与 Compose 编译器优化预期保持一致，避免副作用引发的隐蔽 Bug。
- **具体规则**：
  1. **命名约定**：返回 `Unit`、向 UI 树发射节点的 `@Composable` 函数使用 **PascalCase 名词或名词短语**（如 `PrimaryActionButton`、`TaskSummaryCard`）；返回值的工厂或状态构造 `@Composable` 函数使用 **camelCase**（如 `rememberSearchState()`）。
  2. **幂等与无直接副作用**：Composable 函数可能按任意顺序、并行或高频重执行，因此**严禁**在函数体顶层直接发起网络请求、写数据库、修改外部可变单例或依赖执行顺序共享可变变量。
- **设计依据**：`[OFFICIAL-ANDROID]` *Thinking in Compose & Compose API guidelines*。
- **推荐值 / 适用范围**：全项目所有 `@Composable` 函数。
- **例外情况**：仅在明确位于 `LaunchedEffect` / `DisposableEffect` / `SideEffect` 或事件回调 Lambda 内执行副作用（见 [STATE_MANAGEMENT.md](./STATE_MANAGEMENT.md)）。

---

## 2. `Modifier` 契约与顺序红线

- **设计目的**：保证可复用组件具备良好的外部布局组合能力，防止因 `Modifier` 顺序错误导致水波纹裁切异常或点击热区缩小。
- **具体规则**：
  1. **标准参数位**：所有可复用 UI 组件的**第一个可选参数**必须为 `modifier: Modifier = Modifier`。
  2. **单一根节点应用**：传入的 `modifier` 仅能传递给该组件最外层的**唯一根容器**，禁止同时传给多个子组件，也禁止不透传吞掉调用方约束。
  3. **严禁忽略顺序影响**：`Modifier` 按从外到内依次包裹执行，必须明确：
     - **先 `clip` / `background` 再 `padding`**：外边距在背景之外（外部留白）；先 `padding` 再 `background` 则形成内部背景。
     - **先 `clickable` 再 `padding` vs 先 `padding` 再 `clickable`**：若希望水波纹填满且扩大有效热区（落实 `48dp` 底线），`clickable` 应包在目标外层或与 `sizeIn(minWidth = AppTheme.dimensions.minTouchTarget, minHeight = AppTheme.dimensions.minTouchTarget)` 配合；同时注意在 `clickable` **之前**调用 `clip(shape)` 以防止矩形水波纹溢出圆角边界。
- **设计依据**：`[OFFICIAL-ANDROID]` *Compose modifiers & Modifier order*；`[OFFICIAL-ANDROID]` *Touch target size (P0)*。
- **推荐值 / 适用范围**：全量 `core:designsystem` 与 `feature:*` UI 组件。
- **例外情况**：全屏级 `*Screen` 根函数如已由内部 `Scaffold` 接管全屏，也仍应保留 `modifier: Modifier = Modifier` 以便嵌套于双栏自适应容器（如 `ListDetailPaneScaffold`）。

### 标准参考写法

```kotlin
@Composable
fun AppActionCard(
    title: String,
    onClick: () -> Unit,
    modifier: Modifier = Modifier,
) {
    Surface(
        onClick = onClick,
        shape = MaterialTheme.shapes.medium, // 12.dp
        color = MaterialTheme.colorScheme.surfaceContainerHighest,
        modifier = modifier
            .fillMaxWidth()
            .sizeIn(minHeight = AppTheme.dimensions.minTouchTarget),
    ) {
        Text(
            text = title,
            style = MaterialTheme.typography.titleMedium,
            modifier = Modifier.padding(AppTheme.spacing.cardPadding),
        )
    }
}
```

---

## 3. Slot API 与参数克制

- **设计目的**：避免组件因需求增加而演变成拥有十几个布尔标志位和裸字符串参数的“上帝函数”。
- **具体规则**：
  1. 当组件允许调用方灵活填充内容（如图标、徽章、卡片体、空状态引导区）时，优先提供 **Slot API**（`content: @Composable () -> Unit`、`leadingIcon: (@Composable () -> Unit)? = null`、`actions: @Composable RowScope.() -> Unit = {}`）。
  2. 避免用一长串 `showIcon: Boolean`、`isSubtitleVisible: Boolean` 开关控制局部元素，可空 Slot（`= null`）既更清晰又避免无谓依赖。
  3. 组件对内部 Slot 提供的字体/颜色样式，通过 `ProvideTextStyle` 与 `CompositionLocalProvider(LocalContentColor provides ...)` 隐式注入默认值。
- **设计依据**：`[OFFICIAL-ANDROID]` *Slot-based layouts*；`[RECOMMENDED]` *Compose component API design*。
- **推荐值 / 适用范围**：所有 L2 公共容器、卡片、顶栏、列表项与空状态/错误态模板。
- **例外情况**：强约束标准化小控件（如标准纯文字按钮）为保证严格视觉一致性，可仅暴露有限明确槽位。

---

## 4. 重组性能与列表优化

- **设计目的**：保证滚动 `LazyColumn` / `LazyVerticalGrid` 与高频动画过程中稳定达到平台刷新率，避免掉帧（Jank）。
- **具体规则**：
  1. **延迟状态读取（Defer Reads）**：随滚动偏移或动画高频变化的状态，优先使用 Lambda 版修饰符（如 `Modifier.offset { IntOffset(x, y) }`、`Modifier.graphicsLayer { alpha = ... }`、`Modifier.drawBehind { ... }`），跳过组合阶段直接进入布局或绘制阶段。
  2. **衍生状态防抖**：当状态依赖高频变化值（如 `listState.firstVisibleItemIndex > 0` 控制“回到顶部”按钮显隐）时，必须包裹 `remember { derivedStateOf { ... } }`，避免每帧无意义重组。
  3. **Lazy 列表稳定键值与类型**：`LazyColumn` / `LazyRow` / `LazyVerticalGrid` 中每个 `items(...)` 必须指定稳定且唯一的 `key = { it.id }`；存在多种卡片模板时必须指定 `contentType = { it.type }` 提升节点复用率。
  4. **不可变模型**：传递给 Composable 的 `UiState` 与列表集合尽量使用不可变类型或标注 `@Immutable` / `@Stable`，严禁传递 `ArrayList` 或带 `var` 字段的实体直接参与高频重组比对。
- **设计依据**：`[OFFICIAL-ANDROID]` *Compose performance best practices*。
- **推荐值 / 适用范围**：所有长列表、信息流、折叠顶部栏联动及高频交互动画页。
- **例外情况**：确定不超过 5 项且永不动态变更的静态极短列表可省略 `contentType`，但仍推荐提供稳定 `key`。

---

## 5. 动效实现与 Reduce Motion 落地 (`P0`)

- **设计目的**：将 [MOTION.md](../02-android-design-system/MOTION.md) 的物理弹簧原则与无障碍降级要求落到具体 Compose API。
- **具体规则**：
  1. 位置与尺寸变换优先使用 `spring(dampingRatio = Spring.DampingRatioNoBouncy, stiffness = Spring.StiffnessMediumLow)` 等物理弹簧，确保手势打断自然顺滑。
  2. 时间轴渐变/淡入淡出使用 `tween(durationMillis = AppTheme.motion.componentTransitionDuration, easing = AppTheme.motion.standardEasing)`，严禁写死随意毫秒数。
  3. **落实 `P0` Reduce Motion**：检测系统动画缩放比例（或通过主题层提供统一 `areAnimationsEnabled` 判定）；当动画被关闭时将动画规格降级为 `snap()`，且**严禁**依赖 `AnimatedVisibility` 或 `Animatable` 的结束状态去触发核心业务逻辑或导航。
- **设计依据**：`[OFFICIAL-M3]` *Motion physics*；`[OFFICIAL-ANDROID]` *Accessibility › Reduce motion (P0)*。
- **推荐值 / 适用范围**：所有 `animate*AsState`、`AnimatedContent`、`AnimatedVisibility` 与页面路由转场。
- **例外情况**：无（`P0` 不可违背）。

---

## 6. `@Preview` 工程规范

- **设计目的**：无需每次完整运行真机即可在 Android Studio 与截图测试中验证多主题、多字号与多尺寸表现。
- **具体规则**：
  1. 所有公共组件与无状态 `*Screen` 必须配套 `@Preview`，且内容**必须**包裹在 `AppTheme { Surface { ... } }` 中，禁止裸预览无主题控件。
  2. 对关键页面与卡片组合使用多维度预览注解覆盖核心验收矩阵：
     - `@PreviewLightDark`（同时检验浅色/深色模式）
     - `@PreviewFontScale`（同时检验大字号至 `200%` 缩放不重叠不截断）
     - `@PreviewScreenSizes`（针对自适应页面检验手机/平板/折叠屏断点）
  3. 多状态（`Content / Loading / Empty / Error`）统一通过 `PreviewParameterProvider<T>` 注入样本数据，避免复制粘贴 4 个几乎相同的 Preview 函数。
- **设计依据**：`[OFFICIAL-ANDROID]` *Compose previews & PreviewParameterProvider*。
- **推荐值 / 适用范围**：所有 L2 公共组件与全部 `*Screen`。
- **例外情况**：包含复杂地图/相机底层 `AndroidView` 的容器，可在 Preview 中通过 `LocalInspectionMode.current` 展示清晰占位容器。
