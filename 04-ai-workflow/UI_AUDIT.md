# UI/UX 设计审查流程与标准模板（UI Audit）

> **文档定位**：本文件规定流程 **阶段 4（UI/UX 设计审查）** 的完整执行方法论，完全独立运行、不依赖任何外部 Skill。体系综合了 Android 官方质量标准、Material Design 3 规范以及经过 Android 化重构的五维度审查机制。

---

## 1. 四步审查流程

### Step 1：建立上下文与材料可验证边界
在给出任何评判前，先声明本次审查的上下文与输入材料的**可验证上限**：
1. **目标上下文**：明确应用类型、目标平台形态（Compact 手机 / Medium 平板折叠屏 / Expanded 桌面窗口）及所属项目定制契约（`PRODUCT_PROFILE.md` / `BRAND_IDENTITY.md`）。
2. **材料可验证边界**：
   - **仅看截图 / 线框图**：可审查信息层级、留白分组、对齐、文案风格、明显组件误用与遮挡；**不可**凭有损截图肉眼宣称“对比度精确达标”或“热区精确 48dp”，必须注明“需核查 Token/代码值”。
   - **持有 Compose 代码与 Token**：可精确核对色值对比度、`minWidth/minHeight` 触控约束、Semantics 属性、Modifier 顺序与 `WindowInsets` 消费。
3. **页面核心定位（Screen Thesis）**：用一句话归纳“这一屏唯一的使命是什么，它靠什么特征让人记住（或它是否只是无特点的默认模板）”。

### Step 2：按需定向加载规范（Read Before You Cite）
- 先读取 [DESIGN.md](../02-android-design-system/DESIGN.md) 与 [TOKENS.json](../02-android-design-system/TOKENS.json)；
- 再根据页面实际包含的元素按需读取相关子规范（如涉及表单读 `COMPONENTS.md` + `ACCESSIBILITY.md`，涉及多端适配读 `SPACING_LAYOUT.md` + `RESPONSIVE_UI.md`）；
- **严禁凭模糊记忆直接审查**，只引用本次实际查阅过的文档章节。

### Step 3：按固定顺序穿透五个审查维度（Five Lenses）
为防止被局部视觉美化掩盖致命的可用性与平台规范缺陷，必须严格按以下先后顺序审查：

#### Lens 1：Accessibility（无障碍与可访问性 — 失败即 `Critical`）
依据 [ACCESSIBILITY.md](../01-design-foundation/ACCESSIBILITY.md) 与 [ACCESSIBILITY_TESTING.md](../03-compose-architecture/ACCESSIBILITY_TESTING.md) 逐项核查：
- 所有可点击控件有效热区是否 `>= 48dp × 48dp`（严禁出现 iOS `44pt` 或缩小热区）？
- 常规文本对比度 `>= 4.5:1`，大字（`>= 18sp` 常规 / `>= 14sp` 粗体）及图标/边框 `>= 3.0:1`（Light & Dark 双模式）？
- 是否存在仅凭颜色区分状态/报错而缺少图标或文字？
- 是否全部使用 `sp`，且 `200%` 非线性字体缩放下不重叠、关键信息不截断、核心按钮不被挤出？
- 非装饰图标/复合卡片的 TalkBack 语义描述与节点合并是否正确，装饰图是否隐藏？
- 外接键盘 Tab 焦点顺序与高亮环、以及 Reduce Motion 减弱动画降级是否完善？

#### Lens 2：Android / M3 Platform Conventions（平台交互规范 — 失败通常为 `High`）
依据 `02-android-design-system/` 与 `03-compose-architecture/` 逐项核查（**此维度已全量替换为 Android/M3 规则**）：
- 顶层导航是否按 `WindowSizeClass` 正确采用 `NavigationBar` / `NavigationRail` / `NavigationDrawer`？是否出现“把功能按钮塞进底部 Tab”或“超过 5 项硬塞 更多 Tab”？
- Edge-to-Edge 与 `WindowInsets` 是否正确处理（无状态栏/手势条/挖孔/软键盘遮挡，且未双重叠加留白）？
- `TopAppBar`、FAB（每屏至多 1 个正向主动作）、`ModalBottomSheet`（顶部 28dp 圆角 + 手柄）、`AlertDialog` 是否符合 M3 职责？
- 是否支持 Android Predictive Back，无异常拦截？
- Light/Dark 语义角色与 Dynamic Color 是否通过 `AppTheme` / `MaterialTheme` 映射？
- **跨平台异味扫描**：是否混入了 iOS Tab Bar、底部常驻假搜索框、Action Sheet、Liquid Glass 毛玻璃滥用或 SF Symbols？

#### Lens 3：Visual Design & Craft（视觉设计与设计工艺 — `High` 或 `Medium`）
先查 M3 规范一致性，再执行 **Craft 工艺 6 问**：
1. **规范一致性**：一色一义与 `surfaceContainer` 阶梯是否正确使用；字阶是否限制在 3–4 档内；间距是否对齐 `4dp/8dp` 网格；Material Symbols 风格与粗细是否统一；阴影是否谨慎收敛于浮层？
2. **Craft 工艺自检 6 问** `[HIG-PRINCIPLE]`：
   - ① **有明确观点吗？** 说出本界面将被记住的唯一设计特征（Signature Element）；若毫无特点仅像默认脚手架，记录在 `Craft notes`。
   - ② **落入 AI 模板套路了吗？** 是否出现无产品依据的通用拼接（如“大数字配小标签加渐变背景”、“非顺序内容强加 01/02/03 装饰编号”、满屏千篇一律白底圆角卡）？
   - ③ **排版承载了性格与层级吗？** 字阶与字重是否清晰拉开主次，而不只是平铺直叙传递文字？
   - ④ **结构真正编码了信息吗？** 分割线、标签、眉题（Eyebrow）与数字是否真实帮助理解内容，而非多余装饰？
   - ⑤ **视觉强调只花在一处吗？** 品牌主色与最强样式是否只留给最关键的行动号召或状态，其余区域保持安静？
   - ⑥ **能否做一次减法？** 能否在不损失任何信息与功能的前提下移除至少一个装饰边框、多余标签或线条？

#### Lens 4：Interaction（交互反馈与行为 — 通常为 `Medium`）
- 加载态是否即时出现占位/进度指示（区分确定性与不确定性），且不无故锁死全屏？
- 轻量反馈是否留在页面原地或 `Snackbar`（优先支持 Undo），而不是滥用 `AlertDialog` 打断用户？
- 不可逆破坏性操作是否有明确警示与二次确认？模态底部表单/弹窗是否任务单一且有明显退出路径？
- 表单录入是否提供选项优先于打字、键盘类型匹配、即时动态校验？

#### Lens 5：Content & Writing（界面文案与信息表达 — 通常为 `Medium`）
- 按钮与操作标签是否采用明确动词（如“保存更改”而非“提交”），且操作前后的状态文案一致（如点击“发布”→ 状态变为“已发布”）？
- **英文文案是否统一采用 Material Design Sentence case（句首大写）**？同一界面是否出现与 Title Case 混用？
- 错误提示是否明确说明“出了什么问题 + 如何解决”，而不使用甩锅或内部系统错误码？空状态是否积极引导下一步？
- 界面命名是否符合用户心智，而非暴露后端表名/系统术语？

### Step 4：输出分级审查报告
按下方标准模板输出。无问题的页面简短肯定其优点并收尾，禁止硬凑冗余缺陷。

---

## 2. 问题严重程度分级与总评映射

| 严重程度 | 判定标准 | 典型示例 | 验收影响 |
| :--- | :--- | :--- | :--- |
| **Critical** | 违背 `P0` 无障碍底线、在部分屏幕尺寸或大字号下功能不可用、或严重破坏平台导航导致迷失 | 图标热区 `32dp`；正文对比度低于 `4.5:1`；`200%` 字号下按钮被截断；手势条遮挡提交按钮 | **必须修复（Must Fix）**，直接阻断验收 |
| **High** | 明显使用摩擦、可读性受损、直接违背 M3/Android 规范、代码硬编码脱离 Token、或无灵魂纯模板化 | Feature 层写死颜色或魔数间距；Android 上仿写 iOS Tab Bar；表单提交失败无明确指引 | **应当修复（Should Fix）**，原则上不允许带病上线 |
| **Medium** | 次优交互模式、应复用标准 M3 组件却手写重复控件、局部间距/字阶微偏、Sentence case 混用 | 卡片圆角未用 `cardDefault`；可撤销删除却弹出模态确认框 | 建议本轮实施中顺带收敛 |
| **Low** | 细节打磨、非关键边缘场景与文案微调 | 辅助说明略啰嗦、次要空态图标可更贴切 | 列入可选 polish 项 |

**总体评级（Summary Rating）计算规则**：
- **`Critical issues`**：存在 `>= 1` 项 `Critical` 问题。
- **`Needs work`**：无 `Critical`，但存在多项 `High` 问题（通常 `>= 3` 项或影响主路径）。
- **`Good`**：无 `Critical`，且至多残留 `1–2` 项已说明权衡的 `High` 问题。
- **`Excellent`**：无 `Critical` 与 `High`，且通过 Craft 工艺检验（有清晰视觉层次与产品特征）。

---

## 3. 标准审查报告模板（复制使用）

```markdown
## Design review: <页面或组件名称>

### Summary
<2–3 句定性总结：说明页面核心定位（Thesis）、唯一记忆点（或指出其缺乏特征）以及审查材料边界。>
**Overall rating**: <Excellent / Good / Needs work / Critical issues>

### Critical
<!-- 仅在存在 Critical 发现时保留本节 -->
- **What**: <量化事实，如“顶部删除按钮点击区域仅 32dp × 32dp，小于 48dp 最小要求”>
- **Why**: `<文件名> › <章节名>` `[来源标签]`（短引用或条款说明）
- **Fix**: <具体到 Token 键名或 Compose/M3 组件与修饰符的可执行修改方案>

### Improvements
<!-- 按 High -> Medium -> Low 排序 -->
- **[High] <问题简述>**
  - **What**: <具体数值、组件名或代码位置>
  - **Why**: `<文件名> › <章节名>` `[来源标签]`
  - **Fix**: <具体 Token / M3 组件 / Compose 改造方案>

### Craft notes
<从视觉观点、去模板化、排版与减法角度给出评价；若设计本身已非常克制精良，用简短段落肯定即可。>

### What works
<具体列出应保留的优秀设计模式与 Token 使用，避免下一轮改版误删。>

### Platform notes
<针对 Android WindowSizeClass、Edge-to-Edge WindowInsets、Dynamic Color 及 Route/Screen 架构边界的专项补充。>
```
