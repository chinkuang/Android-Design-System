# UI 设计规范验收标准（UI Acceptance）

> **文档定位**：本文件规定流程 **阶段 8（最终设计规范验收与交付）** 的 Pass / Fail 阻断硬门槛、六大模块验收清单以及最终交付报告模板。

---

## 1. Release Gate 阻断硬门槛（Pass / Fail）

只有当以下 **4 项硬门槛全部满足** 时，才可判定为 **`APPROVED`（通过）**；任意一项失败即判定为 **`REJECTED`（不通过）**或 **`CONDITIONAL`（有条件退回整改）**：

| 硬门槛项 | 必须满足的条件 | 失败处理 |
| :--- | :--- | :--- |
| **Gate 1：零 `Critical` 缺陷** | 按 [UI_AUDIT.md](./UI_AUDIT.md) 审查，`Critical` 级缺陷数量必须等于 **`0`**（即所有 `P0` 无障碍与 Edge-to-Edge 底线全过） | **一票否决（`REJECTED`）** |
| **Gate 2：无未决 `High` 缺陷** | `High` 级缺陷数量原则上为 **`0`**；若因特殊业务限制保留 `1–2` 项，必须已在 `BRAND_IDENTITY.md` 登记 `P1` 例外或获用户书面确认 | 退回继续修复或补齐确认记录 |
| **Gate 3：工程保护红线 100% 遵守** | 全部 7 条工程保护红线（不擅自改业务逻辑、不删功能、不改模型/API、不乱改导航、复用组件、消费 Token、可回滚）无一违反 | **一票否决（`REJECTED`）** |
| **Gate 4：验证证据真实完整** | 所有声称通过的构建、Semantics 测试与视觉截图均在**最终代码改动后**真实执行并观测到结果；未运行项显式列入“未验证”清单，绝不虚报 | 补跑对应验证或降级为 `CONDITIONAL` |

---

## 2. 六大模块验收检查表

验收官或 AI 在交付前必须逐项核对以下 6 个模块（每项标注 `[Pass]` / `[Fail]` / `[N/A - 需注明原因]`）：

### 模块 A：`P0` 无障碍与 Edge-to-Edge 验收
- [ ] 全屏所有交互控件触控热区 `>= 48dp × 48dp`（无 iOS `44pt` 遗留）。
- [ ] 常规文本对比度 `>= 4.5:1`，大号文本、边框与关键图标 `>= 3.0:1`（Light & Dark）。
- [ ] 无任何“仅凭颜色传达错误或状态”的设计。
- [ ] 全量文本使用 `sp`，且 `200%` 字体缩放下无截断、无重叠、核心操作仍可点击。
- [ ] TalkBack 语义标签简洁准确（无“按钮/图标”后缀），装饰图已忽略，复合卡片已合并。
- [ ] 已开启 Edge-to-Edge 且正确消费 `WindowInsets`（无系统栏、手势条、挖孔或 IME 键盘遮挡，无双重留白）。
- [ ] 动效响应系统 Reduce Motion，且无依赖动画回调推进的业务逻辑。

### 模块 B：Design Token 与 Theme 单一事实来源
- [ ] 颜色全量来自 `AppTheme.colorScheme` / `AppTheme.statusColors`（支持动态取色或项目 Token 注入）。
- [ ] 字体、间距、圆角、高度与动效全量映射自 `TOKENS.json` / `AppTheme.*`。
- [ ] Feature 层零硬编码裸色值、零裸字号、零 `4dp/8dp` 网格外魔数。

### 模块 C：Material 3 组件、导航与自适应布局
- [ ] 优先使用标准 Material 3 组件（TopAppBar、NavigationBar/Rail/Drawer、ModalBottomSheet、AlertDialog、Snackbar），无 iOS 专属控件或 Liquid Glass/SF Symbols 照搬。
- [ ] 自适应布局基于 `currentWindowAdaptiveInfo()` / `WindowSizeClass`，宽屏下未出现手机单栏强行拉宽。
- [ ] 顶层导航仅承担目的地切换，FAB 每屏至多 1 个且仅用于正向核心动作，Predictive Back 未被异常破坏。

### 模块 D：Compose 架构、状态与工程保护
- [ ] `core:designsystem` 未反向依赖 `ViewModel`、领域模型或导航控制器。
- [ ] 严格执行 `*Route` 与无状态 `*Screen` 分离；全量使用 `collectAsStateWithLifecycle()`。
- [ ] 可复用组件以 `modifier: Modifier = Modifier` 为首个可选参数且仅传至唯一根容器。
- [ ] `Lazy` 列表具备稳定 `key` 与 `contentType`；遵守全部 7 条工程保护红线且 diff 可安全回滚。

### 模块 E：Visual Craft 视觉工艺与文案
- [ ] 画面具备清晰 2–3 层视觉层级与留白分组，无多余装饰分割线与千篇一律 AI 模板感。
- [ ] Material Symbols 风格统一，方向图标已适配 RTL 镜像。
- [ ] 英文遵守 Material Sentence case，操作标签动词明确、错误/空状态清晰可行动。

### 模块 F：测试与视觉回归证据
- [ ] 编译与静态检查通过（记录具体命令与输出）。
- [ ] Semantics 自动化 UI 测试通过（记录用例范围）。
- [ ] 已检查 Light/Dark、200% 字号、Compact/Expanded 及 Content/Empty/Error 视觉渲染或截图。

---

## 3. 最终交付验收报告模板

```markdown
## UI Acceptance Report: <项目 / 页面名称>

### 1. 最终验收结论
- **Verdict**: `<APPROVED / CONDITIONAL / REJECTED>`
- **Critical 缺陷数**: `0`
- **High 缺陷数**: `<0 或说明已确认的 P1 例外>`

### 2. 修改与新增文件清单
- `path/to/File1.kt`（说明职责）
- `path/to/File2.kt`（说明职责）

### 3. 六大模块检查摘要
- 模块 A（P0 无障碍与 Insets）：`<Pass / Fail>`
- 模块 B（Design Tokens SSOT）：`<Pass / Fail>`
- 模块 C（M3 组件与自适应）：`<Pass / Fail>`
- 模块 D（Compose 架构与工程保护）：`<Pass / Fail>`
- 模块 E（Craft 工艺与文案）：`<Pass / Fail>`
- 模块 F（构建与测试验证）：`<Pass / Fail>`

### 4. 已实测验证 vs 未验证项
- **已实测通过**：`<仅列本次实际运行并观察到通过的检查命令、测试与截图结果>`
- **未验证项**：`<诚实列出因环境/设备条件尚未实际运行的项>`

### 5. 遗留风险与后续建议
- `<如有条件放行或建议后续补测真机 TalkBack，在此明确说明>`
```
