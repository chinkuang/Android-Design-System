/*
 * Android-Design-System Compose 参考骨架：Design Tokens 定义与 CompositionLocal 绑定
 *
 * 使用说明：
 * 1. 本文件是 02-android-design-system/TOKENS.json 的 Kotlin 参考映射骨架。
 * 2. 实际接入 Android 项目时，请将 package 替换为项目自身的 core:designsystem 包名。
 * 3. 本文件严禁预设任何业务品牌色值；AppStatusColors 默认值为 Color.Unspecified，
 *    具体项目的静态品牌色与状态色必须由 05-project-template/PROJECT_TOKENS.json 生成后传入 AppTheme。
 */
package com.example.designsystem.tokens

import androidx.compose.animation.core.CubicBezierEasing
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.runtime.Immutable
import androidx.compose.runtime.staticCompositionLocalOf
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.RectangleShape
import androidx.compose.ui.graphics.Shape
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp

/**
 * 对应 TOKENS.json 中 reference.spacing 与 semantic.spacing 的间距契约（4dp/8dp 网格）。
 */
@Immutable
data class AppSpacing(
    val none: Dp = 0.dp,
    val space1: Dp = 4.dp,
    val space2: Dp = 8.dp,
    val space3: Dp = 12.dp,
    val space4: Dp = 16.dp,
    val space5: Dp = 20.dp,
    val space6: Dp = 24.dp,
    val space8: Dp = 32.dp,
    val space10: Dp = 40.dp,
    val space12: Dp = 48.dp,
    val space14: Dp = 56.dp,
    val space16: Dp = 64.dp,
    val space20: Dp = 80.dp,
    // 语义间距别名（semantic.spacing.*）
    val screenMarginCompact: Dp = space4,
    val screenMarginMedium: Dp = space6,
    val screenMarginExpanded: Dp = space6,
    val paneSpacing: Dp = space6,
    val sectionGap: Dp = space6,
    val itemGap: Dp = space3,
    val compactGap: Dp = space2,
    val inlineGap: Dp = space1,
    val cardPadding: Dp = space4,
)

/**
 * 对应 TOKENS.json 中 reference.elevation 与 semantic.elevation 的 Z 轴高度层级（Level 0-5）。
 */
@Immutable
data class AppElevation(
    val level0: Dp = 0.dp,
    val level1: Dp = 1.dp,
    val level2: Dp = 3.dp,
    val level3: Dp = 6.dp,
    val level4: Dp = 8.dp,
    val level5: Dp = 12.dp,
    // 语义高度别名（semantic.elevation.*）
    val flat: Dp = level0,
    val cardElevated: Dp = level1,
    val barScrolled: Dp = level2,
    val floatingAction: Dp = level3,
    val dialog: Dp = level3,
    val dragged: Dp = level4,
)

/**
 * 对应 TOKENS.json 中无障碍热区、图标尺寸、响应式断点与高频组件标准尺寸。
 */
@Immutable
data class AppDimensions(
    // 无障碍与触控（P0 硬底线）
    val minTouchTarget: Dp = 48.dp,
    val touchTargetGap: Dp = 8.dp,
    // 图标光学尺寸阶梯（reference.iconSize.*）
    val iconXs: Dp = 16.dp,
    val iconSm: Dp = 18.dp,
    val iconMd: Dp = 20.dp,
    val iconDefault: Dp = 24.dp,
    val iconLg: Dp = 32.dp,
    val iconXl: Dp = 48.dp,
    // 高频组件尺寸契约（component.*）
    val buttonMinHeight: Dp = minTouchTarget,
    val buttonHorizontalPadding: Dp = 24.dp,
    val textFieldMinHeight: Dp = 56.dp,
    val navigationBarHeight: Dp = 80.dp,
    val topAppBarHeightCompact: Dp = 64.dp,
    val fabSizeStandard: Dp = 56.dp,
    val listItemMinHeightOneLine: Dp = 56.dp,
    val snackbarMinHeight: Dp = 48.dp,
    val bottomSheetDragHandleWidth: Dp = 32.dp,
    val bottomSheetDragHandleHeight: Dp = 4.dp,
    // 窗口宽度断点（reference.breakpoint.*）
    val breakpointMediumMin: Dp = 600.dp,
    val breakpointExpandedMin: Dp = 840.dp,
    val breakpointLargeMin: Dp = 1200.dp,
    val breakpointExtraLargeMin: Dp = 1600.dp,
)

/**
 * 对应 TOKENS.json 中 reference.opacity 的交互状态叠层与禁用态透明度。
 */
@Immutable
data class AppOpacity(
    val hover: Float = 0.08f,
    val focus: Float = 0.10f,
    val pressed: Float = 0.10f,
    val dragged: Float = 0.16f,
    val disabledContent: Float = 0.38f,
    val disabledContainer: Float = 0.12f,
)

/**
 * 对应 TOKENS.json 中 reference.motion 与 semantic.motion 的时长（毫秒）与缓动曲线。
 */
@Immutable
data class AppMotion(
    // 基础时长（ms）
    val short1: Int = 50,
    val short2: Int = 100,
    val short3: Int = 150,
    val short4: Int = 200,
    val medium1: Int = 250,
    val medium2: Int = 300,
    val medium3: Int = 350,
    val medium4: Int = 400,
    val long1: Int = 450,
    val long2: Int = 500,
    val long3: Int = 550,
    val long4: Int = 600,
    val extraLong1: Int = 700,
    val extraLong2: Int = 800,
    val extraLong3: Int = 900,
    val extraLong4: Int = 1000,
    // 语义时长别名（semantic.motion.*）
    val microInteractionDuration: Int = short3,
    val componentTransitionDuration: Int = medium2,
    val screenTransitionDuration: Int = medium4,
    // 缓动曲线（reference.motion.easing.*）
    val standardEasing: CubicBezierEasing = CubicBezierEasing(0.2f, 0f, 0f, 1f),
    val standardDecelerateEasing: CubicBezierEasing = CubicBezierEasing(0f, 0f, 0f, 1f),
    val standardAccelerateEasing: CubicBezierEasing = CubicBezierEasing(0.3f, 0f, 1f, 1f),
    val emphasizedEasing: CubicBezierEasing = CubicBezierEasing(0.2f, 0f, 0f, 1f),
    val emphasizedDecelerateEasing: CubicBezierEasing = CubicBezierEasing(0.05f, 0.7f, 0.1f, 1f),
    val emphasizedAccelerateEasing: CubicBezierEasing = CubicBezierEasing(0.3f, 0f, 0.8f, 0.15f),
    // 语义缓动别名（semantic.motion.*）
    val enterEasing: CubicBezierEasing = emphasizedDecelerateEasing,
    val exitEasing: CubicBezierEasing = emphasizedAccelerateEasing,
)

/**
 * 补充 MaterialTheme.shapes 未单独命名的圆角契约（贴边直角、BottomSheet 顶部非对称圆角、胶囊全圆角）。
 */
@Immutable
data class AppExtendedShapes(
    val none: Shape = RectangleShape,
    val sheetTop: Shape = RoundedCornerShape(topStart = 28.dp, topEnd = 28.dp),
    val pill: Shape = CircleShape,
)

/**
 * 对应 TOKENS.json 中 semantic.color.status 的扩展业务状态色槽位。
 * 默认保持 Color.Unspecified（不预设任何品牌色），由项目接入时注入。
 */
@Immutable
data class AppStatusColors(
    val success: Color = Color.Unspecified,
    val onSuccess: Color = Color.Unspecified,
    val successContainer: Color = Color.Unspecified,
    val warning: Color = Color.Unspecified,
    val onWarning: Color = Color.Unspecified,
    val warningContainer: Color = Color.Unspecified,
    val info: Color = Color.Unspecified,
    val onInfo: Color = Color.Unspecified,
    val infoContainer: Color = Color.Unspecified,
)

val LocalAppSpacing = staticCompositionLocalOf { AppSpacing() }
val LocalAppElevation = staticCompositionLocalOf { AppElevation() }
val LocalAppDimensions = staticCompositionLocalOf { AppDimensions() }
val LocalAppOpacity = staticCompositionLocalOf { AppOpacity() }
val LocalAppMotion = staticCompositionLocalOf { AppMotion() }
val LocalAppExtendedShapes = staticCompositionLocalOf { AppExtendedShapes() }
val LocalAppStatusColors = staticCompositionLocalOf { AppStatusColors() }
