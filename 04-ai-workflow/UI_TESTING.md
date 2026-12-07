# UI 测试与截图对比规范（UI Testing）

> **文档定位**：本文件规定流程 **阶段 7（运行截图对比与功能/无障碍测试）** 的验证闭环、多维视觉截图矩阵、AI 截图自查机制以及实事求是的测试汇报规范。

---

## 1. 三层测试验证闭环

每次完成界面实施后，必须尽可能完整运行以下三层验证（技术架构依据见 [ACCESSIBILITY_TESTING.md](../03-compose-architecture/ACCESSIBILITY_TESTING.md)）：

### Layer 1：静态检查与编译构建
- 运行项目 Gradle 编译与 Android Lint（例如 `./gradlew assembleDebug lintDebug`）。
- 静态扫描新增或改动代码：确认无散落裸色值、裸字号、未对齐网格的魔数间距以及任何 iOS 遗留术语。

### Layer 2：Compose Semantics 自动化 UI 与无障碍测试
- 针对无状态 `*Screen` 与 L2 `core:designsystem` 组件运行 `createComposeRule()`（本地 JVM Robolectric 或 Instrumented Test）。
- 重点断言：
  1. **状态渲染全覆盖**：`Content` / `Loading` / `Empty` / `Error` 各自关键节点可见且符合预期；
  2. **交互回调正确**：点击、输入、切换触发正确回调；
  3. **无障碍硬指标断言**：交互元素满足 `assertHasClickAction()`、`assertHeightIsAtLeast(48.dp)` / `assertWidthIsAtLeast(48.dp)`、精确 `contentDescription` 与推荐开启 `enableAccessibilityChecks()`。

### Layer 3：视觉截图渲染与对比验证
- 通过 Compose Preview Screenshot Testing、Roborazzi / Paparazzi 或真机/模拟器多形态截屏，对比改前基线或核验新建页面渲染效果。

---

## 2. 标准视觉验证矩阵

对核心页面与关键 L2 组件，按以下矩阵组合采样验证：

| 检验维度 | 必测组合 | 重点观察目标 |
| :--- | :--- | :--- |
| **主题外观** | `Light Mode` vs `Dark Mode` | 浅色不刺眼、深色不纯黑糊死、`surfaceContainer` 层级可辨、图标与文本对比清晰 |
| **字体缩放 (`P0`)** | `1.0f (标准)` vs `2.0f (200% 超大字号)` | 文本自然换行无互相重叠、关键内容不被硬截断、底部按钮不被挤出可视区 |
| **窗口断点** | `Compact (<600dp)` vs `Expanded (>=840dp)` | Compact 使用 `NavigationBar`、Expanded 自动切换 `NavigationRail/Drawer` 或双栏，不出现手机单栏拉宽 |
| **全周期状态** | `Content` / `Loading` / `Empty` / `Error` | 加载占位自然、空状态有清晰说明与下一步按钮、错误态提供明确原因与重试按钮 |

---

## 3. AI 基于截图自我发现设计问题清单（Self-Critique）

拿到渲染截图后，AI 必须主动执行 **双面自审**：

### 3.1 截图可直接判定的 7 类设计问题
1. **视觉主次失焦**：第一眼分不清本屏最核心信息或存在多个同级强高光按钮竞争。
2. **系统栏 / 异形屏 / 键盘遮挡**：状态栏图标叠在文字上、底部手势导航条盖住按钮或列表末项被挡一半。
3. **文本溢出与截断**：长标题或 `200%` 大字号下出现文字被腰斩、按钮文字折成竖排单字或组件彼此撞车。
4. **网格与对齐失调**：卡片左右边距忽宽忽窄、同一行图标与标题基线不齐。
5. **AI 模板味与冗余装饰**：无意义的分割线横贯全屏、重复卡片嵌套、空洞渐变大数字装饰。
6. **英文大小写与文案失范**：同一屏混用 Title Case 与 Sentence case，或按钮出现“提交/确定”等模糊词。
7. **深浅色表面塌陷**：深色模式下卡片与底板融成一片失去分组边界，或亮色下分割线过重。
8. **第三方 ROM 强制暗色反色异常**：国产定制系统（如 Flyme、MIUI）开启系统夜间模式后，是否将亮色滑块指示器、图标或状态胶囊误反转为黑块/低对比不可读状态（防护方案见 [LEGACY_MIGRATION_AND_OEM_PLAYBOOK.md](../03-compose-architecture/LEGACY_MIGRATION_AND_OEM_PLAYBOOK.md)）。

### 3.2 截图**不能**单独替代代码验证的 4 类硬指标（防虚假通过红线）
1. **精确触控热区（`48dp × 48dp`）**：图标看着小不代表热区小，看着够大也不代表点击边界没写歪——必须通过代码 `Modifier` 或 Semantics 测试 `assertHeightIsAtLeast(48.dp)` 核实。
2. **精确对比度（`4.5:1 / 3.0:1`）**：JPEG/PNG 压缩与屏幕色彩管理会影响像素采样，真实对比度必须依据 Token Hex 值数学计算确认。
3. **TalkBack 语义树与节点合并**：视觉再漂亮，截图也看不出是否漏写 `contentDescription` 或节点未合并导致读屏碎裂，必须检查代码与 Semantics 测试。
4. **Reduce Motion 与 Predictive Back 行为**：静态截图无法验证动态降级与侧滑手势，必须核查代码分支或动态测试。

> **严厉禁令**：仅凭静态截图**绝不允许**对外宣称“已全面验证 `P0` 无障碍通过”，必须诚实注明需配合代码/Semantics 测试核实的项目。

---

## 4. 测试结果汇报模板（严格区分实测与未测）

```markdown
## UI Testing Report: <页面 / 任务名称>

### 1. 已实测通过（Verified）
- **构建与静态检查**：`<实际执行的命令，如 ./gradlew :feature:home:testDebugUnitTest>` → 通过（0 error）
- **Semantics / 功能单测**：`<执行的测试类与用例数>` → 全部通过
- **视觉截图核验**：已检查 `<Light/Dark/200%/Expanded>` 截图，发现并修复了 `<列出自查发现并已修正的问题，或写“未发现视觉缺陷”>`

### 2. 未验证 / 受环境限制（Not Verified）
- `<例如：当前无真机连接，TalkBack 真机手势遍历与 Predictive Back 动画尚未在物理设备运行>`
- `<例如：截图仅为 Compact 1.0f 预览，200% 字号与 Expanded 需在后续阶段补跑>`

### 3. 待修复问题（如有）
- <列出尚未闭环的失败项，未全部修复前禁止进入阶段 8 通过验收>
```
