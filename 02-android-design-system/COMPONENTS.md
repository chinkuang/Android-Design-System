# UI 组件选用与状态规范（Components）

> **文档定位**：规定原生 Android 常用组件（按钮、卡片、表单输入、选择控件、反馈与浮层、加载指示器）的选用决策矩阵与全状态交互契约。组件尺寸、圆角与字阶全部引用 [TOKENS.json](./TOKENS.json)。

---

## 1. 按钮强调层级矩阵（Button Hierarchy）

- **设计目的**：明确页面中主操作、次操作与辅助操作的视觉权重，防止多个高强调按钮并排竞争注意力。
- **具体规则**：
  1. 严格按 M3 五档强调层级选用按钮；**同一视觉区域或弹窗内最多只允许 1 个最高强调主操作按钮（Filled Button）**。
  2. 按钮文案必须使用明确动词（如“保存更改”、“创建任务”），避免使用模糊的“确定”、“提交”，并遵守英文 Sentence case。
  3. 按钮高度不得小于 `component.button.minHeight`（`48dp`），内文字阶固定 `component.button.labelTypography`（`labelLarge`），外形 `component.button.shape`（`pill`）。
- **设计依据**：`[OFFICIAL-M3]` *Buttons › Choosing a button*；`[HIG-PRINCIPLE]` *Writing & Visual hierarchy*。
- **推荐值 / 适用范围**：

| 强调等级 | M3 按钮类型 | 视觉特征 | 适用场景 |
| :--- | :--- | :--- | :--- |
| **1（最高）** | **Filled Button** | 实心 `primary` 容器 + `onPrimary` 文字 | 当前页面或流程的唯一核心完成动作（如“提交订单”、“下一步”） |
| **2（中高）** | **Filled Tonal Button** | 柔调 `secondaryContainer` 容器 + `onSecondaryContainer` | 重要但次于主 CTA 的引导操作（如“保存草稿”、“加入收藏”） |
| **3（中+阴影）** | **Elevated Button** | 浅色表面容器 + `Level 1 (1dp)` 高度 | 需要从复杂图片或带色背景上轻度脱离的中等强调操作 |
| **4（中低）** | **Outlined Button** | 透明底 + `outline` 描边 | 并列的次要安全操作（如“导出记录”、“重置筛选”） |
| **5（最低）** | **Text Button** | 无背景无边框，纯 `primary` 文字 | 对话框“取消”、卡片内辅助跳转、“跳过”等低干扰动作 |

- **例外情况**：破坏性主确认操作（如对话框确认删除）可使用 `error` 配色容器作为警示主按钮，且必须远离或明显区分于安全的默认焦点选项。

---

## 2. 卡片规范（Cards）

- **设计目的**：将同一主题的内容聚合为独立可扫描的单元，避免信息散落或过度嵌套。
- **具体规则**：
  1. 卡片默认圆角 `component.card.shape`（`12dp`）、内容内边距 `component.card.contentPadding`（`16dp`）。
  2. 优先使用 **Filled Card**（`surfaceContainerHighest`、`0dp` 高度）或 **Outlined Card**（`surface` + `outlineVariant` 描边、`0dp` 高度）；仅在需要明显脱离底板时使用 **Elevated Card**（`1dp`）。
  3. **禁止“卡片套卡片”的多层重度嵌套**（卡片内部如需局部高亮区块，改用轻量内嵌色块或留白分组）。
  4. 若整张卡片可点击，确保点击水波纹覆盖整张卡片且 TalkBack 将核心信息合并播报。
- **设计依据**：`[OFFICIAL-M3]` *Cards*；`[HIG-PRINCIPLE]` *Grouping & Simplicity*。
- **推荐值 / 适用范围**：信息流条目、仪表盘摘要、设置分组容器。
- **例外情况**：可拖拽排序的卡片在拖拽瞬间提升至 `Level 4 (8dp)`（`semantic.elevation.dragged`）。

---

## 3. 表单输入与选择控件

- **设计目的**：降低移动端输入摩擦，通过标准控件与即时验证减少用户出错率。
- **具体规则**：
  1. **选项优先于打字**：当可选值有限时，优先使用 **Filter Chips / Radio Buttons / Switch / Date Picker / Exposed Dropdown Menu**，而非要求用户纯手工输入文本。
  2. **Text Field 规范**：容器最小高度 `component.textField.minHeight`（`56dp`）；标签（Label）必须始终可见（聚焦上浮），禁止仅靠输入后即消失的 Placeholder 充当唯一字段名；校验错误时同时变红描边（`error`）、显示错误图标与底部的 `supportingText` 明确告知**错在哪及如何修改**。
  3. **Switch vs Checkbox**：立即生效的二元系统或功能开关使用 **Switch**；需要点击“保存/应用”才生效的多选条目或同意条款勾选使用 **Checkbox**；互斥单选（2–5 项）使用 **Radio Button** 或 **Segmented Button**。
- **设计依据**：`[OFFICIAL-M3]` *Text fields / Chips / Selection controls*；`[HIG-PRINCIPLE]` *Choices over typing & Dynamic validation*。
- **推荐值 / 适用范围**：所有登录、注册、搜索筛选、个人资料与设置表单；复选框/开关自身热区须扩展至 `48dp × 48dp`（或整行列表项可点击）。
- **例外情况**：搜索框（`Search Bar`）允许使用胶囊或 `extraLarge (28dp)` 形态代替标准矩形输入框。

---

## 4. 反馈与浮层决策矩阵（Inline / Snackbar / BottomSheet / Dialog）

- **设计目的**：消除动辄打断用户心流的弹窗滥用，为不同紧急程度的反馈和任务匹配恰当的容器。
- **具体规则**：严格按打断强度由低到高选择反馈与浮层模式：

| 模式 | 打断程度 | 适用场景 | 约束规则 (`TOKENS.json`) |
| :--- | :--- | :--- | :--- |
| **内联反馈（Inline）** | 无打断 | 表单即时校验、局部加载态、卡片内成功/告警条 | 紧邻触发源原地展示，不遮挡页面其他操作 |
| **Snackbar** | 极低（非模态） | 操作结果确认（如“已归档”）、可撤销动作（Undo）、轻度网络提示 | 形状 `component.snackbar.shape` (`4dp`)、高度 `>= 48dp`、反色 `inverseSurface`；**至多 1 个动作按钮**，禁止与 FAB 重叠遮挡 |
| **Modal Bottom Sheet** | 中度（局部模态） | 上下文更多操作菜单、筛选面板、半屏选择或短辅助任务 | 仅顶部 `28dp` 圆角（`sheetTop`）、顶部带 `32dp × 4dp` 拖动手柄、支持下滑关闭与点击遮罩关闭 |
| **Alert Dialog** | 高度（强阻断） | **稀缺使用**：仅用于不可逆破坏性操作二次确认、或必须立即决定才能继续的阻塞错误 | 圆角 `28dp`（`dialogDefault`）、内边距 `24dp`、高度 `6dp`；**严禁用于常规成功提示、广告弹窗或可 Undo 的普通操作** |

- **设计依据**：`[OFFICIAL-M3]` *Dialogs / Bottom sheets / Snackbar*；`[HIG-PRINCIPLE]` *Modality & Feedback in interface*。
- **推荐值 / 适用范围**：全应用所有用户操作反馈与二级任务承载。
- **例外情况**：平板/桌面宽屏（Expanded+）下，传统 Bottom Sheet 可按 M3 规范适配为居中 Dialog 或 Side Sheet 以避免贴底过宽难读 `[OFFICIAL-M3]`。

---

## 5. 加载状态与全组件状态矩阵

- **设计目的**：保证用户随时获知系统当前状态，消除“点完没反应”或盲等黑屏。
- **具体规则**：
  1. **即时加载反馈**：触发异步加载时立即给出反馈；可预知进度（如文件上传/下载）使用 **Determinate（确定性）** 进度条，未知耗时（如首屏拉取）使用 **Indeterminate** 指示器或贴合版式的骨架屏，尽量不锁死页面其余可独立操作区域。
  2. **空状态（Empty State）**：空列表不能只留白或写“暂无数据”，必须说明原因并给出明确的下一步行动引导按钮（含 `48dp` 热区）。
  3. **完整状态矩阵**：任何交互组件设计时必须覆盖并核对以下状态：
     - `Enabled`（默认可交互）
     - `Disabled`（`0.38` 内容 / `0.12` 容器，不触发 State Layer）
     - `Hovered`（`0.08` 叠层，适配鼠标/触控板）
     - `Focused`（`0.10` 叠层 + 清晰键盘焦点指示）
     - `Pressed`（`0.10` 水波纹叠层）
     - `Dragged`（`0.16` 叠层，适用于可拖动卡片/滑块）
     - `Selected`（激活色容器或图标填充切换）
     - `Error`（`error` 色彩角色 + 图标 + 说明文案）
- **设计依据**：`[OFFICIAL-M3]` *Progress indicators & Interaction states*；`[HIG-PRINCIPLE]` *Loading & Empty states*。
- **推荐值 / 适用范围**：全应用所有列表、表单与交互控件。
- **例外情况**：极短（`< 300ms`）可预期本地计算无需展示加载指示器，以免闪烁干扰视线 `[RECOMMENDED]`。
