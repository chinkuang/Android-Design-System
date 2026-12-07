# 自适应布局与 Edge-to-Edge 规范（Responsive UI）

> **文档定位**：规定如何将 [SPACING_LAYOUT.md](../02-android-design-system/SPACING_LAYOUT.md) 与 [NAVIGATION.md](../02-android-design-system/NAVIGATION.md) 的多屏布局及安全区契约，通过 Material 3 Adaptive、WindowInsets 与 Predictive Back API 在 Jetpack Compose 中正确落地。

---

## 1. 窗口尺寸与折叠屏姿态获取

- **设计目的**：使同一套 Compose 代码无缝响应手机竖屏、分屏小窗、折叠屏展开态与平板桌面窗口变化。
- **具体规则**：
  1. 统一通过 Material 3 Adaptive 提供的 `currentWindowAdaptiveInfo()` 获取当前 `windowSizeClass` 与 `windowPosture`（含折叠屏物理铰链位置及半折 Tabletop / Book 姿态）。
  2. **禁止**在业务组件中散落 `LocalConfiguration.current.screenWidthDp` 自行判断屏幕大小，更禁止通过检测设备类型（“是否为平板”）来锁死竖屏方向。
- **设计依据**：`[OFFICIAL-ANDROID]` *Support different screen sizes & WindowSizeClass*；`[OFFICIAL-M3]` *Adaptive layouts*。
- **推荐值 / 适用范围**：根导航壳层及所有多栏自适应页面；断点阈值对应 `TOKENS.json` `reference.breakpoint`（`600dp / 840dp`）。
- **例外情况**：底层图形测量必须读取精确像素约束的场景，使用 `BoxWithConstraints` 局部获取 `maxWidth`，但布局结构大类仍由 `WindowSizeClass` 驱动。

---

## 2. 自适应顶层导航实现（`NavigationSuiteScaffold`）

- **设计目的**：依据可用窗口宽度自动在底部 `NavigationBar`、侧边 `NavigationRail` 与 `NavigationDrawer` 之间平滑切换，无需手写重复的分支壳层。
- **具体规则**：
  1. 顶层多 Tab 应用壳层优先采用 `androidx.compose.material3:material3-adaptive-navigation-suite` 中的 **`NavigationSuiteScaffold`**。
  2. 导航项内容与选中逻辑只定义一次（`navigationSuiteItems`），由脚手架自动按窗口断点切换形态（Compact → `NavigationBar`；Medium → `NavigationRail`；Expanded → `NavigationRail` 或 `NavigationDrawer`）。
  3. 当进入不需要显示全局顶层导航的二级全屏详情页时，通过 `NavigationSuiteType.None` 或将二级路由置于壳层外部进行切换，释放阅读空间。
- **设计依据**：`[OFFICIAL-M3]` *NavigationSuiteScaffold*；`[OFFICIAL-ANDROID]` *Build adaptive navigation*。
- **推荐值 / 适用范围**：拥有 3–5 个顶级目的地的全应用主框架。
- **例外情况**：若项目在 `BRAND_IDENTITY.md` 登记了高度定制化的特殊侧边栏交互，可基于 `currentWindowAdaptiveInfo()` 显式组合 `NavigationRail` / `PermanentNavigationDrawer`。

---

## 3. Canonical Layouts 规范布局落地

- **设计目的**：将宽屏冗余空间转化为高效信息并列视图，消除大屏拉伸尴尬。
- **具体规则**：依据业务模型选用以下对应官方自适应脚手架：

| 设计模式 (`02` 规范) | Compose 官方实现组件 | 适配要点 |
| :--- | :--- | :--- |
| **List-Detail（列表-详情）** | `ListDetailPaneScaffold` + `rememberListDetailPaneScaffoldNavigator()` | Compact 单窗格逐级跳转并支持返回；Expanded+ 自动左右双栏并排（间隔 `AppTheme.spacing.paneSpacing = 24.dp`） |
| **Supporting Pane（主区+辅助面板）** | `SupportingPaneScaffold` | 主视区专注编辑/阅读，辅助栏承载大纲、属性或批注 |
| **Feed（卡片信息流）** | `LazyVerticalGrid(columns = GridCells.Adaptive(minSize = ...))` | 随窗口宽度自动增加列数，保持内容左右外边距对齐 `screenMargin*` |
| **单任务聚焦页（登录/向导）** | `Box(contentAlignment = Alignment.TopCenter)` + `Modifier.widthIn(max = 600.dp)` | 宽屏下**禁止横向无限拉满**，居中限宽保留呼吸留白 |

- **设计依据**：`[OFFICIAL-M3]` *Canonical layouts*；`[OFFICIAL-ANDROID]` *Large screen app quality*。
- **推荐值 / 适用范围**：全部需要同时验收手机与平板/折叠屏的核心界面。
- **例外情况**：无。

---

## 4. `P0` Edge-to-Edge 与 `WindowInsets` 实施红线

- **设计目的**：确保应用全屏沉浸绘制的同时，任何状态栏、手势条、摄像头挖孔与软键盘都绝不遮挡内容和按钮。
- **具体规则**：
  1. **开启系统级 Edge-to-Edge**：在宿主 Activity `onCreate` 中（`setContent` 之前）调用 `enableEdgeToEdge()`。
  2. **严禁丢弃或重复消费 `Scaffold` 的 `innerPadding`**：
     - 当页面使用 `Scaffold` 时，内容区必须应用 `innerPadding`（例如传给根容器 `Modifier.padding(innerPadding)`，或对滚动列表传给 `contentPadding`）；
     - **严禁**在同一侧同时消费 `innerPadding` 与 `Modifier.systemBarsPadding()`，否则会产生双倍空白。
  3. **滚动列表穿透效果**：当页面存在顶部 `TopAppBar` 或底部透出导航栏时，将 `innerPadding` 传给 `LazyColumn(contentPadding = ...)` 而不是外层 `padding`，使列表内容能够平滑滚动经过系统栏后方且最后一条不被遮挡。
  4. **软键盘避让**：带底部输入栏或表单提交按钮的页面，须正确组合 `Modifier.imePadding()`（通常在底部锚定容器上配合 `navigationBarsPadding()` 或 `WindowInsets.ime.union(WindowInsets.navigationBars)`），防止软键盘弹出遮挡操作按钮。
  5. **脱离 `Scaffold` 的全屏容器**：必须显式附加 `Modifier.safeDrawingPadding()` 保护所有可交互文本与控件。
- **设计依据**：`[OFFICIAL-ANDROID]` *Edge-to-edge & WindowInsets in Compose (P0)*。
- **推荐值 / 适用范围**：全应用所有 Activity、Screen、Dialog 与 ModalBottomSheet（不可豁免的 `P0` 约束）。
- **例外情况**：全屏视频/图片查看器在主动隐藏系统栏的沉浸模式下可切换 Insets 行为，但退出沉浸态必须立即恢复避让。

---

## 5. Predictive Back（预测性返回）兼容规范

- **设计目的**：完整支持 Android 13/14+ 原生边缘侧滑预览返回动画，不破坏系统导航连贯性。
- **具体规则**：
  1. 使用 `ListDetailPaneScaffold` 自带的 `ThreePaneScaffoldPredictiveBackHandler` 或 Jetpack Navigation 原生返回栈管理，自动获得系统预测性返回缩放过渡。
  2. `BackHandler(enabled = ...)` **仅允许**在当前确实存在拦截需求时置 `enabled = true`（例如 `hasUnsavedFormChanges == true`）；表单未修改时必须保持 `enabled = false`，让系统原生完成预测性返回动画。
- **设计依据**：`[OFFICIAL-ANDROID]` *Predictive back in Compose*。
- **推荐值 / 适用范围**：全应用所有页面与二级抽屉/弹窗拦截场景。
- **例外情况**：无。
