# 老项目 Compose 渐进迁移、第三方 ROM 适配与材质实战指南

> **文档定位**：沉淀真实业务工程（Java View 存量架构 + 硬件遥测 + 自定义手势图表）引入本设计体系后验证出来的跨项目通用实战规范，作为 [COMPOSE_UI.md](./COMPOSE_UI.md)、[STATE_MANAGEMENT.md](./STATE_MANAGEMENT.md) 与 [ACCESSIBILITY_TESTING.md](./ACCESSIBILITY_TESTING.md) 的工程补充手册。

---

## 1. 老 Java View 项目渐进式迁移至 Compose

对于已有成熟网络协议、硬件通信与复杂表单校验的存量 Android Java 工程，禁止推倒重写业务逻辑，推荐按以下方式渐进演进：

1. **沙盒隔离 + Debug 双开包名先行**：
   - 在 `playground/` 沙盒目录或独立分支完成架构试跑，测试阶段可在 `app/build.gradle` 的 `debug` 构建类型配置临时 `applicationIdSuffix`（如 `.compose`）及 `src/debug/res/values/strings.xml` 独立应用名，与原正式版同机共存对比；验收定版并合回正式工程前再恢复原正式包名与桌面名称。
2. **拆分高/低频状态流（防止高频传感器触发整页重组）**：
   - 使用单一 `StateHolder` 暴露主体不可变 UI 状态流（`StateFlow<ShellUiState>`），同时将高频变更的信号（如重力感应光源方向 `Offset`、底部滚动折射失效脉冲 `tick`）拆分为独立 `StateFlow`，仅在需要读取的底层绘制层或悬浮栏读取，避免引起页面表单与列表频繁重组。
3. **桥接老视图文本更新（`TextWatcher` + 防抖合并）**：
   - 存量 Java Activity 常有上百处分散更新卡片标题、版本状态或日志框的 `setText(...)`。可对关键只读状态控件统一挂载轻量化 `TextWatcher`，并经由 `Handler.post` 防抖调度一次全量状态快照同步 `syncComposeShellState()`，既实现零漏刷同步，又避免逐处硬改业务回调。

---

## 2. 高复杂度原生自定义 View 融合规范

对于工程内已验证的复杂自定义绘制控件（如双轴手势缩放曲线图、多日柱状统计图）：

1. **优先透明托管而非强行重绘**：通过 `AndroidView` 直接复用成熟自定义 `View`，100% 保留原有坐标映射、精度与双指手势。
2. **防止父容器冲突崩溃**：由于渐进迁移期间页面控件可能仍曾被挂在旧布局容器下，`AndroidView` 的 `factory` 挂载前**必须**先执行：
   ```kotlin
   (view.parent as? ViewGroup)?.removeView(view)
   view.layoutParams = ViewGroup.LayoutParams(
       ViewGroup.LayoutParams.MATCH_PARENT,
       ViewGroup.LayoutParams.MATCH_PARENT,
   )
   ```
   否则切换 Tab 或配置变更重建时极易抛出 `IllegalStateException: The specified child already has a parent`。
3. **版本号驱动刷新与主题联动**：在状态模型中维护单调递增 `chartVersion: Long`（数据变化或深浅色主题色板更新时自增），在 `AndroidView` 的 `update` 块中读取 `chartVersion` 与 `darkTheme` 并触发 `view.invalidate()`。
4. **手势不抢占**：放在 `LazyColumn` 等 Compose 垂直滚动容器内时，确保原生 `View.onTouchEvent` 在识别横向拖拽或双指捏合后调用 `parent.requestDisallowInterceptTouchEvent(true)`。

---

## 3. 国产第三方 ROM 系统 Force Dark 反色防护

部分国产 Android 定制系统（如 Flyme、MIUI 等）在系统夜间模式下会对未显式声明屏蔽的第三方应用启用局部强制暗色反转，导致亮色文字/图标/滑块指示器被自动反黑。

1. **三重显式屏蔽**：
   - 在 `res/values-v29/styles.xml`、`res/values-night/styles.xml`、`res/values-night-v29/styles.xml` 中显式设置 `<item name="android:forceDarkAllowed">false</item>`；
   - 在 Activity 的根 `DecorView`（`Build.VERSION_CODES.Q+`）与各桥接 `ComposeView` 上设置 `isForceDarkAllowed = false`。
2. **高亮指示器避坑**：
   - 若系统深色反色策略仍把原生单色高亮度指示器（例如浅色实心圆形 `Slider` thumb）压暗，改用自定义 `thumb` 搭配 `Canvas` 垂直渐变填充（非纯单色）及细外轮廓描边（约 `0.8dp–0.9dp`），既能免疫局部反色块，又能在白色/亮色渐变轨道上保持清晰边界。

---

## 4. `P1` 显式液态玻璃材质收敛参数基线

> 本节仅适用于已在项目 `BRAND_IDENTITY.md` 显式登记 `P1` 液态玻璃视觉例外的应用；默认普通应用仍遵循 [SHAPES_ELEVATION.md](../02-android-design-system/SHAPES_ELEVATION.md) 的纯净 M3 表面阶梯。

1. **杜绝双层叠加粗白边**：
   - 若同时使用了着色器菲涅尔（Fresnel）边缘高光与 Compose 外层描边，**必须**同步收敛两者：外层 `Stroke` 控制在 `0.5dp–0.65dp` 的低不透明度渐变（浅色峰值不超过约 `45%–50%`，深色峰值约 `18%–25%`），同时将着色器内缘切边高光与折射饱和度增幅下调，避免边缘出现刺眼的生硬粗白线。
2. **提高磨砂底釉确保可读性**：
   - 悬浮顶/底栏底釉不透明度建议设置在 **`40%–45%`**，正文与数据卡片主底釉建议设置在 **`46%–56%`**；让底层内容呈柔和动态透出而非混杂抢眼，保证数字与文本具备近似温润毛玻璃的扎实可读性。
3. **低饱和背景与系统栏边缘护盾**：
   - 底层氛围画布推荐采用低对比度的极简微渐变（深色深海蓝灰 / 浅色浅冰灰蓝），避免高饱和大色块在玻璃折射下造成画面发花；
   - 使用 Edge-to-Edge 悬浮顶/底栏时，在状态栏与导航栏边缘添加与背景同色的渐隐遮罩（scrim），防止列表上滚时文字或卡片直接穿透到系统时间、电量图标下方形成视觉撞车。

---

## 5. 嵌套滚动单测与真机截屏实操要点

1. **多滚动容器与超高展开项单测定位**：
   - 当页面外层为 `LazyColumn`，内部又嵌入了 `horizontalScroll` 标签条或双轴滚动日志框时，直接调用 `onNode(hasScrollAction())` 会因匹配多个可滚动节点失败；测试应显式定位外层容器（如 `onAllNodes(hasScrollAction()).onFirst()`）。
   - 对于可折叠的高长列表项，展开后若调用外层 `performScrollToNode(...)`，一旦该大 `item` 部分已在视口内即可能提前停止滚动；对具体深处按钮请直接调用 `onNodeWithText(...).performScrollTo()` 确保该子元素精准滚入视口。
2. **Windows PowerShell 5.1 ADB 真机截屏规范**：
   - 在 Windows PowerShell 5.1 中禁止使用 `adb exec-out screencap -p > out.png`（文本流管道会破坏 PNG 二进制换行导致图片损坏），必须改为设备落盘后再拉取：
     `adb shell screencap -p /sdcard/shot.png; adb pull /sdcard/shot.png <local_path>`。
