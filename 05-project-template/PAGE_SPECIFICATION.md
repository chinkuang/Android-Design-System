# 单页设计说明模板（Page Specification Template）

> **模板使用说明**：在 AI 进入 Kotlin + Jetpack Compose 编码实施之前，必须先按本模板输出该页面的设计方案并等待确认（对应流程第四、五阶段）。确保结构清晰、组件有据可依、全状态无遗漏。

---

## 1. 页面核心定位（Screen Thesis）

- **页面名称 / 路由 ID**：`[例如：HomeScreen / home]`
- **页面唯一核心职责（Thesis）**：`[用一句话说清用户在这里完成什么核心任务]`
- **入口来源**：`[从哪个导航 Tab 或上一级页面进入]`
- **退出与返回路径**：`[系统返回 / TopAppBar 返回去向；是否有未保存拦截]`
- **顶层导航展示策略**：`[Compact 下是否显示 Bottom Navigation Bar；Medium/Expanded 下对应布局]`

---

## 2. 信息层级与区块结构（Layout & Hierarchy）

按视觉扫描优先级列出页面分组（遵循 `SPACING_LAYOUT.md`）：

1. **顶部栏区域（Top App Bar）**：`[Small / Center-aligned / Medium / Large，标题文案，右侧最多 2-3 个高频动作]`
2. **一级视觉焦点（Primary Focus）**：`[本屏最重要的数据/卡片/主操作，使用何种字阶与表面容器]`
3. **二级内容分组（Secondary Sections）**：`[列表/网格结构、分组间距 semantic.spacing.sectionGap (24dp)]`
4. **辅助操作 / FAB（如需要）**：`[是否需要单个正向 FAB，或主操作置于底部固定安全区]`

### 响应式结构草图（ASCII Wireframe）

```text
[Compact (< 600dp)]                [Medium / Expanded (>= 600dp)]
+---------------------------+      +-----+---------------------------+
| TopAppBar                 |      | Rail| TopAppBar                 |
+---------------------------+      |     +-------------+-------------+
| [Primary Focus Area]      |      |     | List Pane   | Detail /    |
|                           |      |     |             | Supporting  |
| [Content List / Cards]    |      |     |             | Pane        |
|                           |      |     |             |             |
+---------------------------+      +-----+-------------+-------------+
| Bottom Navigation Bar     |
+---------------------------+
```

---

## 3. 组件选用与 Token 映射表

| 页面元素 | 选用 M3 组件 / 模式 | 关键 Token 引用（来自 `TOKENS.json`） | 依据文档 |
| :--- | :--- | :--- | :--- |
| **顶部导航栏** | `[例如：Small TopAppBar]` | `component.topAppBar.heightCompact`、`semantic.typography.titleLarge` | `NAVIGATION.md` |
| **内容卡片** | `[例如：Filled Card]` | `component.card.shape`、`component.card.contentPadding`、`surfaceContainerHighest` | `COMPONENTS.md`、`COLOR_SYSTEM.md` |
| **主操作按钮** | `[例如：Filled Button]` | `component.button.minHeight`、`component.button.shape`、`primary / onPrimary` | `COMPONENTS.md` |
| **辅助反馈** | `[例如：Snackbar + Undo]` | `component.snackbar.shape`、`inverseSurface / inverseOnSurface` | `COMPONENTS.md` |

---

## 4. 全场景状态矩阵（必须逐项覆盖）

| 状态维度 | 界面具体表现设计 |
| :--- | :--- |
| **Content（正常数据态）** | `[说明正常内容排布与交互反馈]` |
| **Loading（加载态）** | `[说明骨架屏 / 确定性进度条 / 局部加载方式，避免整屏死锁]` |
| **Empty（空状态）** | `[说明空态图标、清晰说明文案与下一步引导 CTA]` |
| **Error / Offline（错误与断网态）** | `[说明错误原因提示、恢复重试按钮与缓存降级策略]` |
| **Light & Dark Mode** | `[确认表面阶梯与状态色在深浅色下均无纯黑/炫光问题]` |
| **`200%` Font Scale（超大字号）** | `[说明长文本折行与容器撑开策略，确认核心按钮不被挤出]` |
| **WindowInsets / Edge-to-Edge** | `[说明顶部状态栏、底部手势条与软键盘避让策略]` |

---

## 5. `P0` 无障碍与 Craft 工艺自检

- [ ] **触控热区**：页面内所有可点击图标/按钮均满足 `>= 48dp × 48dp`（`reference.touchTarget.minimum`）。
- [ ] **对比度**：文字与图标在当前选择的语义角色配对下满足 `4.5:1 / 3.0:1`。
- [ ] **TalkBack 语义**：复杂卡片已合并语义节点，所有纯图标操作均已定义简洁动作描述（不含“按钮/图标”冗余词）。
- [ ] **文案风格**：英文遵守 Sentence case，操作标签为清晰动词且全流程一致。
- [ ] **Craft 工艺**：无多余装饰分割线或无意义编号，主视觉焦点清晰且只有一个“Signature”强调位置。

---

## 6. 待人工确认的设计决策点

1. `[列出实施前需产品/用户确认的交互取舍或 P1 例外项]`
2. `[无特殊争议则写“全部遵循标准规范，无额外待决项”]`
