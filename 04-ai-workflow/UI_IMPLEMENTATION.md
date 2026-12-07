# UI 实施规范与变更模板（UI Implementation）

> **文档定位**：本文件规定流程 **阶段 6（使用 Kotlin + Jetpack Compose 实施）** 的工程准入条件、修改执行顺序、代码落地约束与标准变更汇报模板。

---

## 1. 实施前准入检查（Pre-flight Gate）

在修改任何一行 Kotlin / Compose 代码前，AI 必须确认以下 4 项前提全部成立：

1. **设计提案已获人工确认**：已在阶段 5 按 [PAGE_SPECIFICATION.md](../05-project-template/PAGE_SPECIFICATION.md) 提交设计方案，且用户明确回复同意实施。
2. **Design Token 映射明确**：已核对 [TOKENS.json](../02-android-design-system/TOKENS.json) 及目标项目的 [PROJECT_TOKENS.json](../05-project-template/PROJECT_TOKENS.json)，明确新增/复用的 `AppTheme.*` 属性，未在主题层缺失所需的语义角色。
3. **可回滚基线确认**：在修改现有项目文件前，确保工作区处于清晰可追溯的 Git 状态或已明确记录改动前实现逻辑，绝不跨范围毁坏现有功能。
4. **范围锁定**：明确本次修改仅覆盖已确认清单内的页面与 L2 组件，不顺手格式化或重构无关文件。

---

## 2. 四步实施优先级顺序（Sequence the Work）

开展编码或界面重构时，严格按以下顺序逐层落地，防止“先调漂亮动效，结果无障碍和结构全塌”：

1. **Step 1 — Accessibility (`P0` 硬底线)**
   - 先落地 `48dp × 48dp` 触控热区（`minimumInteractiveComponentSize()` / `sizeIn`）、`sp` 可变容器高度（`heightIn(min = ...)`）、TalkBack `contentDescription` / 节点合并及键盘焦点支持。
2. **Step 2 — Platform Conventions, Insets & Responsive (`P0 / P2`)**
   - 接入 `enableEdgeToEdge()` 与 `Scaffold` `innerPadding` / `WindowInsets` 避让；
   - 落实 `currentWindowAdaptiveInfo()`、`NavigationSuiteScaffold` 或 Canonical Layouts；
   - 替换任何非标自定义顶栏/底栏/弹窗为标准 Material 3 组件，并保护 Predictive Back。
3. **Step 3 — Visual Tokens, Architecture & Craft (`P1 / P2 / P3`)**
   - 统一消费 `AppTheme.colorScheme`、`AppTheme.typography`、`AppTheme.shapes`、`AppTheme.spacing`、`AppTheme.elevation`；
   - 严格保持 `*Route`（接入 `ViewModel` 与 `collectAsStateWithLifecycle()`）与无状态 `*Screen` 分离；
   - 清除冗余分割线、多余装饰边框及硬编码常数，落实信息层级与 Sentence case 文案。
4. **Step 4 — Motion & Polish (`P3`)**
   - 补齐物理 `spring` 或基于 `AppTheme.motion` 的 `tween` 过渡与 Reduce Motion 降级；
   - 补齐 `@PreviewLightDark`、`@PreviewFontScale`、`@PreviewScreenSizes` 与 `PreviewParameterProvider` 预览。

---

## 3. 代码落地强制自检要点

编码完成后、进入阶段 7 测试前，AI 须对照 `03-compose-architecture/` 快速自检：

- **Token SSOT（[THEME_ARCHITECTURE.md](../03-compose-architecture/THEME_ARCHITECTURE.md)）**：Feature 代码中无裸写色值、裸字号、裸圆角和非 `4dp/8dp` 网格间距。
- **组件解耦（[COMPONENT_ARCHITECTURE.md](../03-compose-architecture/COMPONENT_ARCHITECTURE.md)）**：`core:designsystem` 未反向依赖 `ViewModel`、领域模型或路由；可复用组件均以 `modifier: Modifier = Modifier` 为首个可选参数且仅传给唯一根容器。
- **状态与性能（[STATE_MANAGEMENT.md](../03-compose-architecture/STATE_MANAGEMENT.md)、[COMPOSE_UI.md](../03-compose-architecture/COMPOSE_UI.md)）**：全量使用 `collectAsStateWithLifecycle()`；`LazyColumn/Grid` 均提供唯一稳定 `key` 与 `contentType`；无直接置于 Composable 顶层的副作用调用。
- **工程保护（[AI_INSTRUCTIONS.md](./AI_INSTRUCTIONS.md)）**：未改动原有业务逻辑、数据模型、后端 API 契约或导航关系；未删除原有核心功能。

---

## 4. 实施变更说明模板（Implementation Summary）

完成阶段 6 编码后，按以下结构记录变更详情并衔接阶段 7 验证：

```markdown
## UI Implementation Summary: <任务 / 页面名称>

### 1. 对应确认的设计提案
- 设计方案：<引用已确认的 PAGE_SPECIFICATION 或设计提案摘要>

### 2. 修改与新增文件清单
- `path/to/DesignTokensOrComponent.kt`：<改动职责简述>
- `path/to/FeatureRoute.kt`：<改动职责简述>
- `path/to/FeatureScreen.kt`：<改动职责简述>

### 3. Design Token 与 M3 组件映射核对
- 色彩与表面：使用 `AppTheme.colorScheme.<role>`，无硬编码色值
- 排版与间距：使用 `AppTheme.typography.<scale>` 与 `AppTheme.spacing.<token>`
- 复用 / 新增 L2 组件：<列出组件名，说明均含 48dp 热区与 Semantics 支持>

### 4. 工程保护红线自检
- [ ] 未擅自修改业务逻辑、数据模型与 API 契约
- [ ] 未擅自删除原有功能或破坏既有导航栈
- [ ] 最小改动且变更边界清晰可回滚

### 5. 待执行验证（转入阶段 7）
- 构建与 Lint 命令：<具体 Gradle 命令>
- Semantics 测试用例：<具体测试类名>
- 视觉预览 / 截图矩阵：<Light/Dark、200% 字号、Compact/Expanded>
```
