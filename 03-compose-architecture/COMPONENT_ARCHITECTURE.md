# 组件架构规范（Component Architecture）

> **文档定位**：规定原生 Android 工程中设计系统与业务功能模块的依赖边界、组件三层分级、公共组件 API 设计原则，以及 `*Route` 与无状态 `*Screen` 的分离规范。

---

## 1. 模块边界与单向依赖铁律

- **设计目的**：确保设计系统是一套纯粹、可跨项目复用的基础设施，彻底隔离业务数据模型与导航耦合。
- **具体规则**：
  1. 严格维持单向依赖：`feature:*` → `core:designsystem`（仅单向依赖，反向严禁）。
  2. **`core:designsystem` 模块内严禁出现以下内容**：
     - 任何 `ViewModel`、Repository、UseCase 或网络/数据库依赖；
     - 任何业务领域模型（如 `Order`、`UserProfile`、`ProductDto`）；
     - 任何页面路由或 `NavController` / `NavHostController` 引用；
     - 业务特定硬编码文案（通用按钮仅由调用方传入 `text: String` 或 `content` Slot）。
- **设计依据**：`[OFFICIAL-ANDROID]` *Guide to app architecture & Modularization*；`[RECOMMENDED]` *Design system isolation*。
- **推荐值 / 适用范围**：单模块项目可通过包路径（`com.xxx.core.designsystem.*`）执行同样严格的边界隔离。
- **例外情况**：无。

---

## 2. 组件三层分级模型

| 层级 | 归属位置 | 职责说明 | 允许依赖 |
| :--- | :--- | :--- | :--- |
| **L1：Foundation / Theme** | `core:designsystem:theme` / `tokens` | Token 定义、`MaterialTheme` 封装、`AppTheme` 门面与 `CompositionLocal` | Compose Runtime / UI / Material 3 |
| **L2：Design System Primitives** | `core:designsystem:component` | 对 M3 标准组件的**薄封装**与通用模式组件（如 `AppPrimaryButton`、`AppOutlinedTextField`、`AppTopAppBar`、`AppCard`、`AppEmptyState`、`AppErrorState`、`AppLoadingIndicator`） | L1 + Material 3 + Material Icons/Symbols |
| **L3：Feature Components** | `feature:<name>:ui` | 业务强相关的组合卡片与业务面板（如商品摘要卡片、账单明细行） | L1 + L2 + 对应 Feature 的轻量 UI 展示模型 |

---

## 3. L2 公共组件 API 设计 5 条准则

- **设计目的**：防止重复造轮子或设计出难用、死板、不兼容无障碍的公共控件。
- **具体规则**：
  1. **薄封装优先于从零重写**：优先组合和封装 Material 3 原生组件（`Button`、`FilledTonalButton`、`Card`、`NavigationBar`、`ModalBottomSheet`），自动继承 M3 的水波纹、焦点环、语义角色与触控热区扩充能力；**禁止**用裸 `Box + Modifier.clickable` 从头手搓标准按钮或开关。
  2. **默认无状态（Stateless）**：公共组件不私自持有业务真相，而是接收 `value` / `checked` / `selected` 与 `onValueChange` / `onClick` 回调。
  3. **提供 `*Defaults` 配置对象**：当组件需要暴露多种尺寸或默认内边距/颜色配置时，提供类似 `AppCardDefaults` 的 `@Composable` 默认值工厂，而不是写死不可覆写的内部常量。
  4. **最小必要参数 + Slot 扩展**：必填业务核心放前面，带默认值的可选配置与 `modifier: Modifier = Modifier` 规范排列，复杂子内容交由 Slot 参数。
  5. **默认兜底 `P0` 无障碍**：所有纯图标型公共组件必须将 `contentDescription: String?` 设为**无默认值的必填参数**（强迫调用方显式给出语义文本或明确传入 `null` 声明装饰性）。
- **设计依据**：`[OFFICIAL-ANDROID]` *Compose API guidelines & Accessibility (P0)*；`[OFFICIAL-M3]` *Components*。
- **推荐值 / 适用范围**：所有 `core:designsystem:component` 下的共享组件。
- **例外情况**：内部纯视觉装饰性小组件（如 `AppDragHandle`）可内部固定 `contentDescription = null`。

---

## 4. `*Route` 与无状态 `*Screen` 严格拆分模式

- **设计目的**：使所有界面层核心 UI 脱离 `ViewModel`、Hilt/Koin 与数据库即可独立预览、编写 UI 单测及跑截图回归测试。
- **具体规则**：每个完整页面必须拆分为两个函数（可放在同一文件内）：
  1. **有状态入口 `*Route`**：负责接收 `ViewModel`（或状态容器）、使用 `collectAsStateWithLifecycle()` 订阅 `UiState`、处理导航跳转回调与 Snackbar 宿主持有。
  2. **无状态视图 `*Screen`**：**严禁传入 `ViewModel` 或 `NavController`**；仅接收不可变 `uiState: XxxUiState`、动作回调（或统一的 `onAction: (XxxAction) -> Unit`）与 `modifier: Modifier = Modifier`。

```kotlin
// 1. Route：连接 ViewModel 与导航
@Composable
fun HomeRoute(
    onNavigateToDetail: (String) -> Unit,
    modifier: Modifier = Modifier,
    viewModel: HomeViewModel = hiltViewModel(),
) {
    val uiState by viewModel.uiState.collectAsStateWithLifecycle()
    HomeScreen(
        uiState = uiState,
        onItemClick = onNavigateToDetail,
        onRefresh = viewModel::refresh,
        modifier = modifier,
    )
}

// 2. Screen：纯无状态 UI，可直接用于 @Preview 与 createComposeRule 测试
@Composable
internal fun HomeScreen(
    uiState: HomeUiState,
    onItemClick: (String) -> Unit,
    onRefresh: () -> Unit,
    modifier: Modifier = Modifier,
) {
    // 消费 AppTheme Token 与 L2 组件渲染界面
}
```

- **设计依据**：`[OFFICIAL-ANDROID]` *State hoisting & Testing in Compose*；`[RECOMMENDED]` *Route / Screen separation*。
- **推荐值 / 适用范围**：所有 Feature 页面与自适应多窗格容器。
- **例外情况**：极简纯静态展示弹窗（如“关于我们”纯版本信息）若无任何业务逻辑，可仅保留无状态 `*Screen`。
