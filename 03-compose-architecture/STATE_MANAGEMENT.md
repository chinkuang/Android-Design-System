# 状态管理与单向数据流规范（State Management）

> **文档定位**：规定原生 Android Jetpack Compose 应用中的单向数据流（UDF）、三层状态归属、生命周期安全流收集、`UiState` 与一次性事件建模、状态提升以及副作用治理标准。

---

## 1. UDF 单向数据流与单一事实来源（SSOT）

- **设计目的**：消除多个组件各自维护可变副本导致的状态撕裂、数据不同步与难以复现的竞态 Bug。
- **具体规则**：
  1. **状态向下流动，事件向上冒泡**：`ViewModel` 或 State Holder 持有不可变 `UiState` 向下驱动界面；界面仅通过不可变事件回调（如 `onQueryChange`、`onSubmitClick`）上报用户意图。
  2. **单一事实来源（SSOT）**：一个字段只有唯一权威拥有者；禁止在 UI 中把父级传入的状态重新拷贝进 `remember { mutableStateOf(prop) }` 做二次独立维护（除非表单草稿明确需要“编辑后确认提交”语义且有清晰生命周期边界）。
- **设计依据**：`[OFFICIAL-ANDROID]` *State and Jetpack Compose › Unidirectional data flow*。
- **推荐值 / 适用范围**：全应用所有屏幕、弹窗及表单交互。
- **例外情况**：需要高频本地逐帧响应的纯视觉输入控件（如带防抖搜索的输入草稿）可在 UI 层或 `ViewModel` `SnapshotFlow` 中做受控分离，但须保持单一输入源。

---

## 2. 三层状态归属决策矩阵

- **设计目的**：避免把纯粹的折叠/滚动动画状态塞进 `ViewModel`，也避免把核心业务逻辑散落在 Composable 的 `remember` 里导致旋转丢失。
- **具体规则**：依据状态性质严格归入以下三层之一：

| 状态类型 | 归属位置 | 典型示例 | 持久化策略 |
| :--- | :--- | :--- | :--- |
| **屏幕业务状态（Screen UI State）** | **`ViewModel`**（`StateFlow<UiState>`） | 网络/数据库数据、表单校验结果、加载/空/错误态、提交结果 | 跨越屏幕旋转与后台存活，关键草稿配合 `SavedStateHandle` |
| **复杂纯 UI 逻辑状态** | **Plain State Holder**（`remember*State()`） | 多面板协调（`rememberListDetailPaneScaffoldNavigator()`）、复杂滚动/抽屉协调、复合表单校验器 | 纯 UI 状态，随组合生命周期存在，可配合 `rememberSaveable` |
| **简单瞬态元素状态** | **Composable 内部 `remember` / `rememberSaveable`** | 卡片展开折叠布尔值、当前 Tab 索引、局部搜索文本草稿 | 用户显式输入/选中态优先用 `rememberSaveable` 防进程重建丢失 |

- **设计依据**：`[OFFICIAL-ANDROID]` *Where to hoist state*。
- **推荐值 / 适用范围**：所有屏幕与复杂交互容器。
- **例外情况**：极简纯本地展示页（无异步/仓储依赖）可不建 `ViewModel`，直接使用 Plain State Holder。

---

## 3. 生命周期安全流收集

- **设计目的**：防止 App 退到后台或跳转其他 Activity 后，界面层依然持续订阅上游数据流浪费电量、流量或触发无意义渲染。
- **具体规则**：
  1. 在 Android 平台中收集 `StateFlow` / `Flow` 时，**必须**使用 `androidx.lifecycle:lifecycle-runtime-compose` 提供的 `collectAsStateWithLifecycle()`。
  2. **禁止**在生产屏幕中使用普通 `collectAsState()` 订阅 `ViewModel` 的流。
  3. 仅当状态明确无生命周期后台风险的纯内存静态示例时，才可在 Preview 测试辅助中直接传入静态 `UiState`。
- **设计依据**：`[OFFICIAL-ANDROID]` *Consuming flows safely in Jetpack Compose*。
- **推荐值 / 适用范围**：全量 `*Route` 文件。
- **例外情况**：非 Android 宿主环境（如纯 Compose Desktop 测试靶）按平台适配，但本体系专攻 Android 原生，一律强制使用 `collectAsStateWithLifecycle()`。

---

## 4. `UiState` 与一次性事件建模

- **设计目的**：确保界面能清晰表达“加载中 / 空状态 / 正常内容 / 错误态”全周期，且一次性提示（Snackbar、跳转）不会因配置变更丢失或重复触发。
- **具体规则**：
  1. **不可变 `UiState`**：使用 `data class` 或 `sealed interface` 建模，明确覆盖页面所有互斥状态；集合字段应使用不可变集合或经 `@Immutable` 包装，**严禁**暴露 `MutableStateFlow` 或 `MutableList` 给 UI 层。
  2. **一次性事件采用状态化（State-driven Event）**：不要用无缓冲 `Channel` 或 `SharedFlow` 直接发“弹 Toast/跳转”容易在后台或生命周期临界点丢消息；推荐在 `UiState` 中以唯一 ID 列表/可空事件对象表达，UI 消费后通过回调（如 `onMessageShown(eventId)`）通知 `ViewModel` 清除。

```kotlin
@Immutable
sealed interface FeedUiState {
    data object Loading : FeedUiState
    data object Empty : FeedUiState
    data class Error(val message: String) : FeedUiState
    data class Content(
        val items: List<FeedItemUiModel>,
        val userMessage: UserMessage? = null, // 携带唯一 id 的状态化事件
    ) : FeedUiState
}
```

- **设计依据**：`[OFFICIAL-ANDROID]` *UI Events & Architecture guidelines*。
- **推荐值 / 适用范围**：全应用 `ViewModel` 与 `*Route` 通信契约。
- **例外情况**：对底层播放器等实时高频瞬态控制指令，若经评估无需跨重建补偿，可按需结合 `Lifecycle` 安全作用域处理。

---

## 5. 状态提升与副作用（Side-Effects）治理

- **设计目的**：保证组件最大复用性，同时防止内存泄漏、重复订阅与僵尸协程。
- **具体规则**：
  1. **状态提升原则（State Hoisting）**：状态至少提升至所有“读取它”和“修改它”的最低共同父节点（Lowest Common Ancestor）。
  2. **副作用严格进专有 Effect API**：
     - **`LaunchedEffect(key1, ...)`**：在进入组合或指定 `key` 变更时执行挂起操作（如触发 Snackbar 显示、监听滚动到底部加载更多）；离开组合自动取消。若内部引用会随重组更新的回调，必须用 `rememberUpdatedState` 包装。
     - **`DisposableEffect(key1, ...)`**：用于需要显式解绑/释放的回调监听器（如 `LifecycleEventObserver`），末尾必须提供 `onDispose { ... }`。
     - **`SideEffect`**：仅用于每次**成功重组后**将 Compose 内部快照状态同步给非 Compose 外部对象（如系统栏图标亮暗同步）。
     - **严禁**在 Composable 函数体直接调用 `CoroutineScope.launch`；用户点击事件中的异步操作使用 `rememberCoroutineScope()` 仅限于纯 UI 协程（如 `sheetState.hide()` / `listState.animateScrollToItem()`），业务操作一律交由 `ViewModel`。
- **设计依据**：`[OFFICIAL-ANDROID]` *Side-effects in Compose*。
- **推荐值 / 适用范围**：全代码仓库所有使用副作用的 Composable。
- **例外情况**：无。
