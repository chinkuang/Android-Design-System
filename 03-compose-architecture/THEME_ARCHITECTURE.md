# Theme 架构与 Token 映射规范（Theme Architecture）

> **文档定位**：规定如何将 [TOKENS.json](../02-android-design-system/TOKENS.json)（以及项目覆写文件 [PROJECT_TOKENS.json](../05-project-template/PROJECT_TOKENS.json)）精确映射为 Jetpack Compose 的 `MaterialTheme` 与扩展 `CompositionLocal` 系统，保障 Design Token 在代码中成为**单一事实来源（SSOT）**。

---

## 1. Design Tokens → Compose 完整映射总表

所有在 `02-android-design-system/` 定义的 DTCG Token，均通过下表固定映射到 Kotlin Compose API，禁止私自改名或绕过映射：

| DTCG Token 分组 (`TOKENS.json`) | Compose 映射目标 | 统一访问入口 | 说明 |
| :--- | :--- | :--- | :--- |
| `semantic.color.light / dark` | `androidx.compose.material3.ColorScheme` | `AppTheme.colorScheme` / `MaterialTheme.colorScheme` | 含 32 个 M3 核心角色（含 5 级 `surfaceContainer*`） |
| `semantic.color.status` | `AppStatusColors` (`@Immutable`) | `AppTheme.statusColors` (`LocalAppStatusColors`) | 扩展 `success / warning / info` 及 `on*` / `*Container` |
| `semantic.typography.*` (15 项) | `androidx.compose.material3.Typography` | `AppTheme.typography` / `MaterialTheme.typography` | `displayLarge`..`labelSmall` 精确字号/行高/字重/字距 |
| `reference.shape.*` | `androidx.compose.material3.Shapes` | `AppTheme.shapes` / `MaterialTheme.shapes` | `extraSmall=4.dp`, `small=8.dp`, `medium=12.dp`, `large=16.dp`, `extraLarge=28.dp` |
| `semantic.shape.{sheetTop, pill}` | `AppExtendedShapes` (`@Immutable`) | `AppTheme.extendedShapes` (`LocalAppExtendedShapes`) | 补充 M3 `Shapes` 未覆盖的 `none`、`sheetTop (顶部28dp)`、`pill (CircleShape)` |
| `reference.spacing.*` & `semantic.spacing.*` | `AppSpacing` (`@Immutable`) | `AppTheme.spacing` (`LocalAppSpacing`) | `space1 (4.dp)`..`space20 (80.dp)` 及 `screenMargin*`、`sectionGap`、`cardPadding` 等 |
| `reference.elevation.*` & `semantic.elevation.*` | `AppElevation` (`@Immutable`) | `AppTheme.elevation` (`LocalAppElevation`) | `level0 (0.dp)`..`level5 (12.dp)` 及语义别名 |
| `reference.iconSize.*`、`touchTarget.*`、`breakpoint.*` & 组件尺寸 | `AppDimensions` (`@Immutable`) | `AppTheme.dimensions` (`LocalAppDimensions`) | `minTouchTarget (48.dp)`、`navigationBarHeight (80.dp)`、`topAppBarHeightCompact (64.dp)` 等 |
| `reference.opacity.*` | `AppOpacity` (`@Immutable`) | `AppTheme.opacity` (`LocalAppOpacity`) | State Layer (`0.08/0.10/0.10/0.16`) 与 Disabled (`0.38/0.12`) |
| `reference.motion.*` & `semantic.motion.*` | `AppMotion` (`@Immutable`) | `AppTheme.motion` (`LocalAppMotion`) | `short1 (50)`..`extraLong4 (1000)` 毫秒及 `CubicBezierEasing` |

> 可直接参考骨架代码：[DesignTokens.kt](./examples/DesignTokens.kt) 与 [AppTheme.kt](./examples/AppTheme.kt)。

---

## 2. `staticCompositionLocalOf` 与 `AppTheme` 入口设计

- **设计目的**：避免大量组件读取主题 Token 时产生昂贵的逐节点依赖追踪开销，并提供比裸写多个 `LocalXxx.current` 更优雅的一致访问接口。
- **具体规则**：
  1. **全部扩展 Token 必须使用 `staticCompositionLocalOf`**：颜色、间距、尺寸、圆角、高度与动效在运行时极少高频变更（仅在深浅色或系统配置切换时改变），使用 `staticCompositionLocalOf` 可显著提升重组效率。
  2. **统一 `object AppTheme` 外观门面**：通过带 `@Composable @ReadOnlyComposable` 属性的 `object AppTheme` 暴露全部标准 M3 属性与扩展 Token，调用方无需记住内部 `LocalAppSpacing` 命名，统一写作 `AppTheme.spacing.cardPadding`、`AppTheme.colorScheme.primary`。
  3. **不可变注解**：所有 Token 数据类均标注 `@Immutable`，确保 Compose 编译器将其视为完全稳定类型。
- **设计依据**：`[OFFICIAL-ANDROID]` *Custom design systems in Compose & CompositionLocal*。
- **推荐值 / 适用范围**：`core:designsystem` 主题模块。
- **例外情况**：若极少数应用支持用户在页面内拖拽实时连续调色板预览，该局部动态调色预览状态应放在局部 State 中，不应污染全局 `staticCompositionLocalOf`。

---

## 3. Dynamic Color 与项目静态主题注入模式

- **设计目的**：使通用设计系统库**不预设任何品牌色**，同时支持 Android 12+ 动态取色与具体项目静态品牌色切换。
- **具体规则**：
  1. `AppTheme` Composable 自身**不写死**具体品牌十六进制颜色值，而是通过参数 `lightColors: ColorScheme`、`darkColors: ColorScheme` 与 `statusColors: AppStatusColors` 接收具体项目色板。
  2. 当 `dynamicColor == true` 且设备系统版本 `Build.VERSION.SDK_INT >= Build.VERSION_CODES.S`（Android 12+）时，通过 `dynamicDarkColorScheme(LocalContext.current)` / `dynamicLightColorScheme(LocalContext.current)` 动态构建主题色板；否则回退至项目传入的静态 `ColorScheme`。
  3. 具体项目接入时，依据 [PROJECT_TOKENS.json](../05-project-template/PROJECT_TOKENS.json) 的已验证色值生成项目的 `LightColorScheme`、`DarkColorScheme` 与 `StatusColors` 传入 `AppTheme`。
- **设计依据**：`[OFFICIAL-M3]` *Dynamic color*；`[OFFICIAL-ANDROID]` *Material 3 in Compose*。
- **推荐值 / 适用范围**：应用根部 `MainActivity` 及所有 `@Preview` 包装器。
- **例外情况**：品牌强管控且在 `BRAND_IDENTITY.md` 中明确关闭 Dynamic Color 的项目，可将 `dynamicColor` 默认参数覆写为 `false`。

---

## 4. 禁止散落硬编码的静态红线

- **设计目的**：防止 AI 或开发者在页面代码中随手写死视觉常量，导致换肤失效、暗黑模式文字隐身或间距失控。
- **具体规则**：在 `feature:*` 业务模块及 L2/L3 组合组件中，**严禁**出现以下散落硬编码：

| 禁止的硬编码写法 | 正确的 Token 替换写法 |
| :--- | :--- |
| 硬编码裸颜色值（如直接写十六进制颜色构造） | `AppTheme.colorScheme.surfaceContainer`、`AppTheme.statusColors.success` |
| `TextStyle(fontSize = 15.sp, ...)` | `AppTheme.typography.bodyLarge` / `.copy(...)`（仅微调必要属性） |
| `Modifier.padding(13.dp)` / `18.dp` | `AppTheme.spacing.cardPadding` / `AppTheme.spacing.sectionGap` |
| `RoundedCornerShape(10.dp)` | `AppTheme.shapes.medium` / `AppTheme.extendedShapes.sheetTop` |
| `Modifier.height(40.dp)`（用于可点击控件） | `Modifier.sizeIn(minHeight = AppTheme.dimensions.minTouchTarget)` |
| `tween(durationMillis = 280)` | `tween(AppTheme.motion.componentTransitionDuration, easing = AppTheme.motion.standardEasing)` |

- **设计依据**：`[RECOMMENDED]` *Design Token SSOT*；`[OFFICIAL-ANDROID]` *Compose theming*。
- **推荐值 / 适用范围**：全代码仓库（除 `DesignTokens.kt`、`AppTheme.kt` 与项目生成的 `Color.kt` 映射层外，其余所有 UI 文件均受此红线约束）。
- **例外情况**：1px/1.dp 细边框或高度定制的图形 `Canvas` 绘制局部坐标可根据几何比例计算，但颜色仍必须取自 `AppTheme.colorScheme`。
