# 色彩体系规范（Color System）

> **文档定位**：规定原生 Android 界面中的语义色彩角色、表面容器阶梯、深浅色与 Dynamic Color 策略、交互状态叠层以及品牌色克制准则。
> **无预设声明**：本文件与 [TOKENS.json](./TOKENS.json) 均**不预设具体品牌色值（Hex）**；具体项目通过 [PROJECT_TOKENS.json](../05-project-template/PROJECT_TOKENS.json) 注入种子色或色板。

---

## 1. 语义角色契约与配对规则

- **设计目的**：使同一界面无需更改业务结构即可适配 Light/Dark 模式、系统动态取色与多品牌换肤，并保障前景色与背景色的可读性。
- **具体规则**：
  1. 严格使用语义角色（`primary`、`secondary`、`tertiary`、`error`、`surface`、`outline` 等）指定颜色，**严禁在规范或页面设计中按“浅灰/蓝色”等物理色相直接取色**。
  2. 所有背景色与前景色必须**成对使用**（如 `primary` 配 `onPrimary`、`primaryContainer` 配 `onPrimaryContainer`、`surface` 配 `onSurface` / `onSurfaceVariant`），**禁止跨组混搭**（例如把 `onSecondaryContainer` 放到 `primaryContainer` 上）。
- **设计依据**：`[OFFICIAL-M3]` *Color roles & Color system*；`[DTCG-SPEC]` *Semantic color tokens*。
- **推荐值 / 适用范围**：对应 `TOKENS.json` 中 `semantic.color.light.*` 与 `semantic.color.dark.*` 全量 32 个核心 M3 角色；配对对比度须满足 `P0` 基线（正文 `>= 4.5:1`，边框与大字/图标 `>= 3.0:1`，见 [ACCESSIBILITY.md](../01-design-foundation/ACCESSIBILITY.md)）。
- **例外情况**：媒体封面或全彩摄影图上的叠字不受静态语义配对限制，但必须通过渐变暗角（Scrim）保证文字对比度达标。

---

## 2. Surface 与 Surface Container 容器阶梯

- **设计目的**：在不滥用重阴影的前提下，通过微弱的明度递进清晰表达“页面底板—内容卡片—浮起面板”的空间层次。
- **具体规则**：
  1. 以 `surface` 作为页面主画布底色；利用 `surfaceContainerLowest` 至 `surfaceContainerHighest` 共 5 级容器角色承载分组区块、卡片、导航栏与弹窗。
  2. **淘汰旧版 Surface Tint 半透明叠层做法**：优先直接使用对应层级的 `surfaceContainer*` 角色，而非手动在背景上叠加半透明 `primary`。
- **设计依据**：`[OFFICIAL-M3]` *Surface color roles*。
- **推荐值 / 适用范围**：
  - `surfaceContainerLowest`：最高对比隔离区块或内嵌高亮度卡片；
  - `surfaceContainerLow`：低强调内容区、侧边导航抽屉底色；
  - `surfaceContainer`：标准默认容器、底部 `Navigation Bar` 背景；
  - `surfaceContainerHigh`：搜索栏、对话框等强聚焦容器；
  - `surfaceContainerHighest`：Filled Card 默认背景、开关轨道等高强调中性底色。
- **例外情况**：高对比度辅助模式下可配合 `outlineVariant` 或 `outline` 描边增强容器边界清晰度。

---

## 3. Light / Dark 模式与 Dynamic Color 策略

- **设计目的**：同时尊重用户对浅色、深色外观与系统个性化壁纸取色的偏好，并防止深色模式出现炫光或对比度崩塌。
- **具体规则**：
  1. **Light 与 Dark 必须对等设计**：禁止只做浅色主题，也禁止把深色主题简单设为纯黑底配纯白字（`surface` 在深色模式下保留适度灰阶层次以维持 `surfaceContainer` 阶梯）。
  2. **Dynamic Color 策略**：Android 12+ 设备默认支持接入系统壁纸取色，同时在 `05-project-template/` 中显式声明项目采用 **动态取色优先** 还是 **品牌静态色锁定**。
  3. 当启用 Dynamic Color 时，涉及强品牌识别或固定状态语义的颜色仍须保留明确边界，防止壁纸偏红/偏绿导致状态误解。
- **设计依据**：`[OFFICIAL-M3]` *Dynamic color & Dark theme*；`[OFFICIAL-ANDROID]` *Support dark theme*。
- **推荐值 / 适用范围**：全量页面与全量组件均须同时覆盖 `semantic.color.light` 与 `semantic.color.dark`。
- **例外情况**：以深色作为唯一核心沉浸体验的特定工具（如暗房修图/影院播放器）可在 `BRAND_IDENTITY.md` 登记 `P1` 例外，但仍须保证可读性与系统栏协调。

---

## 4. 扩展业务状态色契约（Status Colors）

- **设计目的**：补足 M3 原生体系中未直接提供的“成功（Success）、警告（Warning）、信息（Info）”三类通用业务状态语义。
- **具体规则**：
  1. 错误与危险操作使用 M3 原生 `error` 组；成功、警告、一般提示使用 `TOKENS.json` 中 `semantic.color.status.*` 槽位，由具体项目按整体色调协调生成。
  2. **严格遵守 `P0` 非纯色原则**：任何状态色出现时，必须同时配齐对应的语义图标或文字说明，绝不能仅靠红/绿/黄圆点或边框表达状态。
- **设计依据**：`[RECOMMENDED]` *Semantic status tokens*；`[OFFICIAL-ANDROID]` *Visual cues (P0)*。
- **推荐值 / 适用范围**：`semantic.color.status.{success, warning, info}` 及其 `on*`、`*Container` 配对，均须满足 `>= 4.5:1` 文本对比度与 `>= 3.0:1` 图标对比度。
- **例外情况**：无（禁止省略文字或图标辅佐）。

---

## 5. State Layer 交互叠层与 Disabled 禁用态

- **设计目的**：为用户提供一致、即时的按压/悬停/焦点视觉反馈，同时保证控件在禁用态下依然可辨识但不产生可点击错觉。
- **具体规则**：
  1. 交互状态反馈通过在组件容器与内容之间叠加半透明 **State Layer** 实现（着色来源为该组件的前景色 `on-color`），不得在每个状态里生造一套新颜色。
  2. 禁用态不响应 Hover/Focus/Pressed/Dragged，并统一基于 `onSurface` 降低内容与填充透明度。
- **设计依据**：`[OFFICIAL-M3]` *Interaction states & State layers*。
- **推荐值 / 适用范围**（对应 `TOKENS.json` `reference.opacity`）：
  - `stateLayer.hover`：`0.08` (`8%`)
  - `stateLayer.focus`：`0.10` (`10%`)
  - `stateLayer.pressed`：`0.10` (`10%`)
  - `stateLayer.dragged`：`0.16` (`16%`)
  - `disabled.content`：`0.38` (`38%` of `onSurface`)
  - `disabled.container`：`0.12` (`12%` of `onSurface`)
- **例外情况**：纯文字链接或自定义图形开关在无法叠加标准矩形水波纹时，须保持等价清晰的焦点环与按压透明度反馈。

---

## 6. 品牌色克制与一色一义原则

- **设计目的**：吸收 Apple HIG 的视觉降噪思想，避免页面大面积充斥高饱和品牌色导致视觉疲劳与主次失焦。
- **具体规则**：
  1. **一色一义**：同一页面中，`primary` 只用于主要行动号召（Primary CTA）、当前激活导航与最高优先级状态；不得同时用于装饰性插画背景、普通分割线与次要标签。
  2. **中性底板为主**：页面 `80%` 以上面积应由 `surface` 与 `surfaceContainer*` 中性表面承担，让内容（文字、照片、数据）成为视觉主角。
- **设计依据**：`[HIG-PRINCIPLE]` *Color & Branding restraint*；`[OFFICIAL-M3]` *Color hierarchy*。
- **推荐值 / 适用范围**：所有内容型、效率型与电商/社交型首屏。
- **例外情况**：品牌强情绪首屏（如营销活动卡片或 Onboarding 欢迎插画区）可局部使用 `primaryContainer` 或品牌主色背景，但不得影响主体操作的可读性。
