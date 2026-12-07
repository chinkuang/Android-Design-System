# Apple HIG 通用设计理念参考与边界（Apple HIG Reference）

> **文档定位**：本文件依据 [Apple Human Interface Guidelines](https://developer.apple.com/design/human-interface-guidelines/) 官方文档（2026 年 8 项设计原则与 Foundations 章节），提取**跨平台通用的设计审美、体验逻辑与细节工艺**，作为本体系 `P3` 层级的体验校准参考。
> - **核心边界**：Apple HIG 只提供“设计原则与审美判断力”，**绝不替代** Material Design 3 组件规范，**绝不覆盖** Android 官方平台规则（`P0–P2`）。

---

## 1. 引入目的与权威定位

Material Design 3 与 Android Developers 提供了完整、严谨的平台工程与组件标准；引入 Apple HIG 的价值在于吸收其在以下维度的长期积累 `[HIG-PRINCIPLE]`：
- 对**信息降噪与视觉平衡**的极致克制；
- 对**用户控制权、容错性（Forgiveness）与交互反馈**的细腻打磨；
- 对**对齐、留白、文案清晰度与“设计工艺（Craft）”**的高标准。

所有引用自本文件的准则均须标注 `[HIG-PRINCIPLE]`，在发生平台冲突时无条件让位于 `P0`（Android 平台约束）、`P1`（项目定制）与 `P2`（M3 标准）。

---

## 2. Apple 8 项通用设计原则的 Android 转化

Apple HIG 于 2026 年重申了八项核心设计原则（*Design principles*）。下表完成其内核提炼与 Android 语境转化 `[HIG-PRINCIPLE]`：

| 原则名称 | 原则内核 | 在 Android 体系中的正确落地 | 跨平台误用警示（禁止事项） |
| :--- | :--- | :--- | :--- |
| **Purpose（目标明确）** | 每一屏都服务于一个清晰、有价值的核心目的 | 在页面设计前明确唯一核心任务（Thesis），主视觉与主 CTA 围绕该目标组织 | 不要为了“看起来丰富”在一个页面塞入多个互不相关的功能入口 |
| **Agency（用户掌控）** | 让用户按自己的节奏探索、跳过与从错误中恢复 | 延迟非必要登录、提供可跳过引导、常规删除/修改使用 `Snackbar` + Undo 撤销 | 禁止用强阻断弹窗强迫用户做无关选择或阻碍系统返回 |
| **Responsibility（责任透明）** | 始终站在用户利益立场，透明对待权限与数据 | 系统权限在用户触发相关场景的上下文中请求，并诚实说明用途；敏感操作清晰提示 | 禁止启动即索取全套权限，禁止诱导式暗黑模式（Dark Patterns） |
| **Familiarity（熟悉感）** | 建立在用户对当前平台的既有认知之上 | **在 Android 上遵循 Android 与 M3 习惯**（`NavigationBar`、系统返回、M3 组件语义） | **重大误区**：不要把 iOS 的底部标签栏样式或导航手势当成 Android 用户的“熟悉感” |
| **Flexibility（灵活包容）** | 适应多样化的设备尺寸、输入方式与个人能力 | 结合 `WindowSizeClass`、`200%` 字体缩放、外接键盘与 TalkBack 实现全场景可用 | 禁止按单一手机尺寸（如 360dp 竖屏）写死宽度或固定文本容器高度 |
| **Simplicity（简洁直白）** | 清晰直接，每个元素都必须证明自己存在的价值 | 使用渐进披露收起次要选项，保持充足留白与干净的信息分组 | 不要把“简洁”曲解为隐藏必要标签或删除无障碍提示导致用户迷茫 |
| **Craft（精致工艺）** | 关注间距、对齐、措辞与动效的每一处细节 | 严格对齐 `4dp/8dp` 网格、保持图标视觉语言统一、确保文案自然准确且无截断 | 禁止用随机小数间距、混搭多套图标风格或随意的渐变阴影充当“高级感” |
| **Delight（恰当愉悦）** | 赋予体验人情味，但克制而不喧宾夺主 | 在完成关键任务、空状态或转场瞬间提供轻盈有序的反馈，体现品牌温度 | 牢记 HIG 自身警告：**切勿把装饰性花哨动画误当成愉悦感（Don't mistake delight for decoration）** |

---

## 3. 七大可借鉴维度（Android 适配版）

以下七个维度直接补充 Phase 2 的设计规则编写与 Phase 4 的设计审查 `[HIG-PRINCIPLE]`：

### 3.1 视觉层级（Visual Hierarchy）
- 按自然阅读动线（LTR 为从上到下、从左到右，且须兼容 RTL 镜像）排列信息优先级。
- 通过尺寸对比、字重对比和留白隔离，确保用户在 3 秒内看清“标题—核心内容—主要行动”。

### 3.2 排版与可读性（Typography & Legibility）
- 限制字体家族数量（通常 1–2 个），依靠预设的语义字阶而非随意字号建立层次。
- **禁止对小号正文或辅助说明使用 Thin / ExtraLight 等极细字重**，避免在低分辨率屏幕或强光下发虚不可读。

### 3.3 色彩与克制（Color & Restraint）
- **一色一义**：状态色与强调色在整个 App 中保持单一明确语义，不把强调色当背景装饰乱涂。
- 品牌表达让位于内容本身，留白与中性表面承担绝大部分画面呼吸感；任何配色必须在 Light 与 Dark 双模式下保持舒适耐看。

### 3.4 布局、分组与留白（Layout, Grouping & Whitespace）
- 优先使用**留白（空间距离）**和轻度表面容器（M3 `surfaceContainer`）表达内容分组，而非依赖沉重的边框线或大量分隔符（Divider）。
- 遵循**渐进披露（Progressive Disclosure）**：首层展示高频关键信息，低频高级参数下沉至详情页、折叠区或 `ModalBottomSheet`。

### 3.5 无障碍前置思维（Accessibility Mindset）
- 将低视力、色觉障碍、单手操作与读屏用户视为默认使用场景，而非边缘情况；任何降低可读性的视觉风格都必须被否决。

### 3.6 交互反馈与容错性（Interaction Feedback & Forgiveness）
- 反馈存在于界面原地（状态变化、进度条、内联校验），减少打断心流的模态弹窗。
- **提供选项优于要求打字**（Choices over typing）：表单尽量提供 Chips、选择器、默认值与实时动态校验，降低输入负担。

### 3.7 设计工艺与去模板化（Design Craft & Anti-Template）
- **消除 AI 模板味**：拒绝千篇一律的“大数字加小标签拼渐变”、“非序列内容强行加 01/02/03 装饰编号”、“毫无产品依据的默认套壳卡片”。
- **重点聚焦原则**：一屏只在一个真正属于本产品特征的地方投入高强度视觉设计（Signature Element），其余区域保持克制与安静。
- **减法检验**：每次完成设计后自问“能否移除一个元素或线条而不损失信息？”——能删则删。

---

## 4. 明确不采用范围（Hard Boundary）

以下 Apple HIG 专属规范**严禁**进入 `02-android-design-system/` 与 `03-compose-architecture/`：

1. **iOS 专属导航与容器**：`UITabBar` 样式与规则、iOS 顶部大标题居中导航栏、侧滑返回替代系统预测性返回、iOS `Sheet detents` / `Action Sheet` / `Popover` 范式。
2. **Apple 专属度量与字体**：`44×44 pt` 触控目标（Android 强制为 `48×48 dp`）、`17 pt` 正文基准、San Francisco / New York 字体规则、英文 **Title Case** 大小写习惯（Android M3 强制使用 **Sentence case**）。
3. **Apple 专属视觉与系统资产**：`Liquid Glass` 材质规范、`SF Symbols` 图标库、`Dynamic Island` / `Live Activities`、`VoiceOver` / `Core Haptics` 专有概念。

> 针对开源辅助资料 `dickwu/apple-design-skill` 的逐条审查机制提取与剔除对照表，详见 [APPLE_SKILL_MAPPING.md](../references/APPLE_SKILL_MAPPING.md)。
