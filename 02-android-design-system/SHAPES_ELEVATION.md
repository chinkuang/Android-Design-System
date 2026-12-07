# 圆角与层级规范（Shapes & Elevation）

> **文档定位**：规定原生 Android 界面中的圆角尺度家族、嵌套同心协调规律、M3 Elevation 0–5 高度层级以及“表面容器色阶优先于阴影”的层次决策准则。

---

## 1. M3 Shape Scale 圆角尺度家族

- **设计目的**：通过系统化的圆角半径建立统一的组件家族识别度，区分扁平背景容器、轻交互卡片与高优先级浮层。
- **具体规则**：所有容器与控件圆角必须引用 [TOKENS.json](./TOKENS.json) 中 `reference.shape.*` 或 `semantic.shape.*` 的 7 档尺度，禁止使用未定义圆角（如 `6dp`、`10dp`、`14dp`）。
- **设计依据**：`[OFFICIAL-M3]` *Shape › Shape scale*；`[DTCG-SPEC]` *Dimension tokens*。
- **推荐值 / 适用范围**：

| Shape Token | 圆角值 | 语义别名 (`semantic.shape.*`) | 典型应用组件 |
| :--- | :--- | :--- | :--- |
| `none` | `0dp` | — | 全屏底板、通栏列表容器、Divider、弹窗底部贴边角 |
| `extraSmall` | `4dp` | — | Filled TextField 顶部两角、下拉菜单、Snackbar、基础 Tooltip |
| `small` | `8dp` | `controlSmall` | Outlined TextField、Filter/Assist Chip、Rich Tooltip |
| `medium` | `12dp` | `cardDefault` | 标准卡片（Filled / Elevated / Outlined Card） |
| `large` | `16dp` | `fabDefault` | Standard FAB、Navigation Drawer 选中指示条、大型面板 |
| `extraLarge` | `28dp` | `dialogDefault` / `sheetTop` | AlertDialog、BottomSheet 顶部、SearchBar、Large FAB |
| `full` | `50%` (胶囊/圆) | `pill` | Pill Button、Switch、圆形头像、Navigation Bar 激活胶囊 |

- **例外情况**：具体项目可在 `05-project-template/` 中以 `P1` 覆盖 `cardDefault` 或 `controlSmall`（例如整体偏硬朗的 `4dp`/`8dp` 或更柔和的 `16dp`/`20dp`），但必须在同一项目内全量统一。

---

## 2. 非对称圆角与同心嵌套规则

- **设计目的**：避免屏幕边缘硬拼圆角产生尴尬缝隙，同时消除多层容器嵌套时的角部视觉碰撞。
- **具体规则**：
  1. **贴边容器采用非对称圆角**：贴合屏幕底边或侧边的容器（如 `Modal Bottom Sheet`、`Navigation Drawer` 贴边侧）只在自由面向内侧应用圆角，贴合屏幕边缘的一侧保持 `0dp`。
  2. **同心圆角协调公式**：当外层卡片内嵌套带圆角的内层子容器（如封面图、标签按钮）时，内层圆角应当**小于**外层圆角，推荐近似满足：$R_{inner} \approx \max(0, R_{outer} - padding)$（并向下对齐到最近的标准 Shape Scale 档位）。
- **设计依据**：`[OFFICIAL-M3]` *Asymmetric shapes*；`[HIG-PRINCIPLE]` *Craft*；`[RECOMMENDED]` *Concentric border radius*。
- **推荐值 / 适用范围**：例如 `16dp` 内边距的 `extraLarge (28dp)` 大容器内嵌卡片取 `medium (12dp)`；`12dp` 卡片内嵌图片取 `small (8dp)` 或 `extraSmall (4dp)`。
- **例外情况**：内层组件为胶囊形按钮或圆形头像（`full`）时，保持其独立语义形态，无需套用同心公式。

---

## 3. Elevation 高度体系（Level 0–5）

- **设计目的**：用克制、有限的 Z 轴层级表达界面元素的物理遮挡关系与浮起状态，避免深度混乱。
- **具体规则**：Z 轴高度严格限定在 M3 规范的 **Level 0 至 Level 5** 六个离散档位，禁止随意设置 `2dp`、`4dp`、`10dp`、`24dp` 等自定义阴影高度。
- **设计依据**：`[OFFICIAL-M3]` *Elevation › Levels*。
- **推荐值 / 适用范围**（对应 `TOKENS.json` `reference.elevation.*`）：

| 层级 | Z 轴高度 | 语义别名 (`semantic.elevation.*`) | 典型组件与状态 |
| :--- | :--- | :--- | :--- |
| **Level 0** | `0dp` | `flat` | 静止页面底板、Filled/Outlined Card、Filled/Outlined Button、静止 TopAppBar |
| **Level 1** | `1dp` | `cardElevated` | Elevated Card、Elevated Button、Elevated Chip、Modal Bottom Sheet、Modal Drawer |
| **Level 2** | `3dp` | `barScrolled` | 发生滚动后的 TopAppBar、下拉菜单 Menu、Navigation Bar、Rich Tooltip |
| **Level 3** | `6dp` | `floatingAction` / `dialog` | FAB、Extended FAB、AlertDialog、Date/Time Picker、Snackbar |
| **Level 4** | `8dp` | `dragged` | 拖拽态或特定交互悬停提升状态（静止组件一般不预设） |
| **Level 5** | `12dp` | — | 最高标准高度，仅用于极少数高优先级拖拽浮起状态 |

- **例外情况**：在平板或桌面大窗体多任务环境下，系统窗口装饰或跨应用拖拽阴影由 Android 系统统一接管。

---

## 4. 表面容器优先于阴影决策原则

- **设计目的**：解决深色模式下阴影几乎不可见以及浅色模式下重阴影导致的界面“脏乱感”。
- **具体规则**：
  1. **内容区优先用色阶不用阴影**：同平面上的卡片分组与容器区分，优先通过 `surfaceContainerLow → surfaceContainer → surfaceContainerHighest` 明度变化或 `1dp` `outlineVariant` 边框表达，保持 `Level 0`。
  2. **阴影仅留给真正的浮层与反馈**：只有处于内容流之上、会遮挡下方内容的元素（FAB、Dialog、Menu、BottomSheet、滚动吸顶 AppBar）或拖拽/Elevated 强调交互才启用非零阴影高度。
- **设计依据**：`[OFFICIAL-M3]` *Applying elevation & Tonal surface hierarchy*；`[HIG-PRINCIPLE]` *Simplicity & Visual cleanliness*。
- **推荐值 / 适用范围**：全应用卡片列表、信息流与仪表盘布局。
- **例外情况**：无。
