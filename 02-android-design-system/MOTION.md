# 动效体系规范（Motion）

> **文档定位**：规定原生 Android 界面中的物理弹簧优先原则、M3 Duration 与 Easing 标尺、四大经典转场模式选用规则，以及 `P0` 级 Reduce Motion 无障碍降级方案。

---

## 1. Spring 物理弹簧优先与克制原则

- **设计目的**：使界面元素响应手势与状态变化时呈现自然物理惯性与空间连续性，避免僵硬机械感或过度炫技。
- **具体规则**：
  1. **Spring Physics 优先**：位移动画、容器形变、按压回弹与可打断的手势跟随（如拖拽关闭 BottomSheet、下拉刷新）优先采用物理弹簧模型（自然刚度与无过冲/微过冲阻尼），使其随时可响应用户的中途反向操作。
  2. **高频操作必须干脆**：开关切换、按钮水波纹、复选框等高频微交互不得添加冗长装饰动画（推荐 `<= 200ms`），杜绝拖慢操作效率。
  3. **绝不把花哨装饰当愉悦感**：每个非零动画必须回答它解决的三个问题之一——① 建立空间去向关系、② 给出即时操作反馈、③ 平滑掩盖异步状态切换；否则删去该动画。
- **设计依据**：`[OFFICIAL-M3]` *Motion › Physics & Expressive motion*；`[HIG-PRINCIPLE]` *Delight vs Decoration & Motion*。
- **推荐值 / 适用范围**：全应用组件微交互、列表增删与页面路由转场。
- **例外情况**：品牌启动欢迎动效或一次性空状态插画微动效可适度增加表现力，但不得阻塞用户主操作或强制等待动画播完才可点击。

---

## 2. Duration 时长与 Easing 缓动标尺

- **设计目的**：为不适用弹簧的透明渐变、颜色过渡与时间轴动画提供统一、可跨工具交换的精确参数。
- **具体规则**：所有时间型动画参数必须引用 [TOKENS.json](./TOKENS.json) 中 `reference.motion.*` 或 `semantic.motion.*`，禁止写死随意毫秒数（如 `230ms`、`380ms`）。
- **设计依据**：`[OFFICIAL-M3]` *Motion › Easing and duration tokens*；`[DTCG-SPEC]` *Duration & cubicBezier tokens*。
- **推荐值 / 适用范围**：

### 2.1 Duration 时长分段

| 分段 | Token 范围 (`reference.motion.duration.*`) | 数值范围 | 典型适用场景 |
| :--- | :--- | :--- | :--- |
| **Short** | `short1` – `short4` | `50ms / 100ms / 150ms / 200ms` | 微小状态切换（如 Switch、Checkbox、图标淡变、Tooltip 出现）；默认微交互用 `microInteractionDuration (150ms)` |
| **Medium** | `medium1` – `medium4` | `250ms / 300ms / 350ms / 400ms` | 局部组件展开、Modal Bottom Sheet 进出、Dialog 出现；默认组件过渡用 `componentTransitionDuration (300ms)` |
| **Long** | `long1` – `long4` | `450ms / 500ms / 550ms / 600ms` | 跨较大屏幕面积的容器形变展开（如卡片展开至全屏详情）；默认页面级用 `screenTransitionDuration (400ms–500ms)` |
| **Extra Long** | `extraLong1` – `extraLong4` | `700ms / 800ms / 900ms / 1000ms` | 极少数环境氛围级或大型沉浸转场（常规交互中禁止滥用） |

### 2.2 Easing 缓动曲线

| 曲线 Token (`reference.motion.easing.*`) | 贝塞尔控制点 | 物理与视觉语义 |
| :--- | :--- | :--- |
| `emphasizedDecelerate` (`enterEasing`) | `[0.05, 0.7, 0.1, 1]` | **入场专用**：元素快速冲入视野后优雅长缓停，吸引注意力落在终态 |
| `emphasizedAccelerate` (`exitEasing`) | `[0.3, 0, 0.8, 0.15]` | **退场专用**：元素迅速加速离开屏幕，干脆不拖沓 |
| `emphasized` | `[0.2, 0, 0, 1]`（近似） | 屏幕内位置或尺寸大幅变换（完整 M3 Emphasized 呈两段曲线语义） |
| `standard` (`standardEasing`) | `[0.2, 0, 0, 1]` | 功能性、小幅度屏幕内状态或尺寸平滑改变 |
| `standardDecelerate` | `[0, 0, 0, 1]` | 轻量元素入场 |
| `standardAccelerate` | `[0.3, 0, 1, 1]` | 轻量元素退场 |

- **例外情况**：循环加载指示器（Progress Indicator）内部持续旋转由平台标准线性或循环周期曲线控制。

---

## 3. M3 四大经典转场模式选用指南

- **设计目的**：依据页面间的结构亲缘关系选择恰当转场，帮助用户自然理解导航结构。
- **具体规则**：

| 转场模式 | 结构关系 | 选用场景 |
| :--- | :--- | :--- |
| **Container Transform（容器变换）** | **视觉包含/展开关系** | 列表卡片展开为详情页、FAB 展开为新建全屏面板、Search Bar 展开为搜索视图 |
| **Shared Axis（共享轴）** | **同级步进/平行并列关系** | 向导步骤“上一步/下一步”（X 轴）、底部 Tab 内部子页签左右切换、日期翻页 |
| **Fade Through（淡出再淡入）** | **无强空间关联切换** | 点击底部 `Navigation Bar` 在不同一级模块间跳转、筛选条件彻底刷新视图内容 |
| **Fade（纯淡入淡出）** | **原地浮现与消失** | `AlertDialog`、下拉菜单（Menu）、Tooltip、Snackbar 的原地出现与退去 |

- **设计依据**：`[OFFICIAL-M3]` *Transitions*。
- **推荐值 / 适用范围**：全应用页面导航、弹窗与展开折叠交互。
- **例外情况**：当系统触发 Predictive Back（预测性返回）时，退回动画由系统级过渡手势接管，不应再叠加冲突的自定义退场动画。

---

## 4. `P0` Reduce Motion 无障碍降级规范

- **设计目的**：保护前庭功能敏感、易晕动或主动在 Android 系统无障碍设置中开启“移除动画”的用户。
- **具体规则**：
  1. **系统设置优先响应**：当系统“动画时长缩放”为 `0` 或开启减弱动效时，必须关闭大位移滑入滑出、缩放弹跳与视差滚动动画，降级为直接状态切换或极短瞬时淡入淡出。
  2. **业务状态禁止绑定动画完成回调**：任何导航跳转、表单提交或弹窗销毁的业务逻辑，**严禁等待动画播放结束才推进状态**，防止在减弱动效或动画被打断时页面卡死。
  3. **禁止纯动效传递语义**：校验报错、状态改变除动效外必须有清晰静态图标与文本。
- **设计依据**：`[OFFICIAL-ANDROID]` *Accessibility › Reduce motion (P0)*；`[OFFICIAL-M3]` *Motion accessibility*。
- **推荐值 / 适用范围**：全局所有动画、转场与手势反馈（无任何豁免）。
- **例外情况**：**无例外**。
