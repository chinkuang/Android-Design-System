/*
 * Android-Design-System Compose 参考骨架：AppTheme 封装与 MaterialTheme 映射
 *
 * 使用说明：
 * 1. 本文件将 02-android-design-system/TOKENS.json 映射为 Jetpack Compose MaterialTheme 与 AppTheme 扩展访问门面。
 * 2. 本文件不包含任何硬编码品牌 Hex 色值：当启用 dynamicColor 且运行于 Android 12+ 时自动取系统动态色；
 *    否则使用调用方从 05-project-template/PROJECT_TOKENS.json 生成并传入的 lightColors / darkColors。
 * 3. 实际接入工程时，请替换 package 并确认所需 Compose Material 3 依赖已导入。
 */
package com.example.designsystem.theme

import android.os.Build
import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.ColorScheme
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Shapes
import androidx.compose.material3.Typography
import androidx.compose.material3.darkColorScheme
import androidx.compose.material3.dynamicDarkColorScheme
import androidx.compose.material3.dynamicLightColorScheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.runtime.CompositionLocalProvider
import androidx.compose.runtime.ReadOnlyComposable
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.designsystem.tokens.AppDimensions
import com.example.designsystem.tokens.AppElevation
import com.example.designsystem.tokens.AppExtendedShapes
import com.example.designsystem.tokens.AppMotion
import com.example.designsystem.tokens.AppOpacity
import com.example.designsystem.tokens.AppSpacing
import com.example.designsystem.tokens.AppStatusColors
import com.example.designsystem.tokens.LocalAppDimensions
import com.example.designsystem.tokens.LocalAppElevation
import com.example.designsystem.tokens.LocalAppExtendedShapes
import com.example.designsystem.tokens.LocalAppMotion
import com.example.designsystem.tokens.LocalAppOpacity
import com.example.designsystem.tokens.LocalAppSpacing
import com.example.designsystem.tokens.LocalAppStatusColors

/**
 * 对应 TOKENS.json 中 reference.shape (extraSmall -> extraLarge) 的 M3 Shape Scale。
 */
val AppShapes = Shapes(
    extraSmall = RoundedCornerShape(4.dp),
    small = RoundedCornerShape(8.dp),
    medium = RoundedCornerShape(12.dp),
    large = RoundedCornerShape(16.dp),
    extraLarge = RoundedCornerShape(28.dp),
)

/**
 * 精确映射 TOKENS.json 中 semantic.typography 的 15 项 M3 Baseline 字阶。
 *
 * @param brandFontFamily 对应 reference.fontFamily.brand，默认回退系统无衬线字体。
 * @param plainFontFamily 对应 reference.fontFamily.plain，默认回退系统无衬线字体。
 */
fun createAppTypography(
    brandFontFamily: FontFamily = FontFamily.SansSerif,
    plainFontFamily: FontFamily = FontFamily.SansSerif,
): Typography = Typography(
    displayLarge = TextStyle(
        fontFamily = brandFontFamily,
        fontWeight = FontWeight.Normal,
        fontSize = 57.sp,
        lineHeight = 64.sp,
        letterSpacing = (-0.25).sp,
    ),
    displayMedium = TextStyle(
        fontFamily = brandFontFamily,
        fontWeight = FontWeight.Normal,
        fontSize = 45.sp,
        lineHeight = 52.sp,
        letterSpacing = 0.sp,
    ),
    displaySmall = TextStyle(
        fontFamily = brandFontFamily,
        fontWeight = FontWeight.Normal,
        fontSize = 36.sp,
        lineHeight = 44.sp,
        letterSpacing = 0.sp,
    ),
    headlineLarge = TextStyle(
        fontFamily = brandFontFamily,
        fontWeight = FontWeight.Normal,
        fontSize = 32.sp,
        lineHeight = 40.sp,
        letterSpacing = 0.sp,
    ),
    headlineMedium = TextStyle(
        fontFamily = brandFontFamily,
        fontWeight = FontWeight.Normal,
        fontSize = 28.sp,
        lineHeight = 36.sp,
        letterSpacing = 0.sp,
    ),
    headlineSmall = TextStyle(
        fontFamily = brandFontFamily,
        fontWeight = FontWeight.Normal,
        fontSize = 24.sp,
        lineHeight = 32.sp,
        letterSpacing = 0.sp,
    ),
    titleLarge = TextStyle(
        fontFamily = brandFontFamily,
        fontWeight = FontWeight.Normal,
        fontSize = 22.sp,
        lineHeight = 28.sp,
        letterSpacing = 0.sp,
    ),
    titleMedium = TextStyle(
        fontFamily = plainFontFamily,
        fontWeight = FontWeight.Medium,
        fontSize = 16.sp,
        lineHeight = 24.sp,
        letterSpacing = 0.15.sp,
    ),
    titleSmall = TextStyle(
        fontFamily = plainFontFamily,
        fontWeight = FontWeight.Medium,
        fontSize = 14.sp,
        lineHeight = 20.sp,
        letterSpacing = 0.1.sp,
    ),
    bodyLarge = TextStyle(
        fontFamily = plainFontFamily,
        fontWeight = FontWeight.Normal,
        fontSize = 16.sp,
        lineHeight = 24.sp,
        letterSpacing = 0.5.sp,
    ),
    bodyMedium = TextStyle(
        fontFamily = plainFontFamily,
        fontWeight = FontWeight.Normal,
        fontSize = 14.sp,
        lineHeight = 20.sp,
        letterSpacing = 0.25.sp,
    ),
    bodySmall = TextStyle(
        fontFamily = plainFontFamily,
        fontWeight = FontWeight.Normal,
        fontSize = 12.sp,
        lineHeight = 16.sp,
        letterSpacing = 0.4.sp,
    ),
    labelLarge = TextStyle(
        fontFamily = plainFontFamily,
        fontWeight = FontWeight.Medium,
        fontSize = 14.sp,
        lineHeight = 20.sp,
        letterSpacing = 0.1.sp,
    ),
    labelMedium = TextStyle(
        fontFamily = plainFontFamily,
        fontWeight = FontWeight.Medium,
        fontSize = 12.sp,
        lineHeight = 16.sp,
        letterSpacing = 0.5.sp,
    ),
    labelSmall = TextStyle(
        fontFamily = plainFontFamily,
        fontWeight = FontWeight.Medium,
        fontSize = 11.sp,
        lineHeight = 16.sp,
        letterSpacing = 0.5.sp,
    ),
)

/**
 * Android Design System 统一主题入口。
 *
 * 业务层应始终包裹于此主题中，并通过 [AppTheme] 属性访问全部设计变量。
 */
@Composable
fun AppTheme(
    darkTheme: Boolean = isSystemInDarkTheme(),
    dynamicColor: Boolean = true,
    lightColors: ColorScheme = lightColorScheme(),
    darkColors: ColorScheme = darkColorScheme(),
    statusColors: AppStatusColors = AppStatusColors(),
    spacing: AppSpacing = AppSpacing(),
    elevation: AppElevation = AppElevation(),
    dimensions: AppDimensions = AppDimensions(),
    opacity: AppOpacity = AppOpacity(),
    motion: AppMotion = AppMotion(),
    extendedShapes: AppExtendedShapes = AppExtendedShapes(),
    brandFontFamily: FontFamily = FontFamily.SansSerif,
    plainFontFamily: FontFamily = FontFamily.SansSerif,
    shapes: Shapes = AppShapes,
    content: @Composable () -> Unit,
) {
    val colorScheme = when {
        dynamicColor && Build.VERSION.SDK_INT >= Build.VERSION_CODES.S -> {
            val context = LocalContext.current
            if (darkTheme) dynamicDarkColorScheme(context) else dynamicLightColorScheme(context)
        }
        darkTheme -> darkColors
        else -> lightColors
    }

    val typography = createAppTypography(
        brandFontFamily = brandFontFamily,
        plainFontFamily = plainFontFamily,
    )

    CompositionLocalProvider(
        LocalAppSpacing provides spacing,
        LocalAppElevation provides elevation,
        LocalAppDimensions provides dimensions,
        LocalAppOpacity provides opacity,
        LocalAppMotion provides motion,
        LocalAppExtendedShapes provides extendedShapes,
        LocalAppStatusColors provides statusColors,
    ) {
        MaterialTheme(
            colorScheme = colorScheme,
            typography = typography,
            shapes = shapes,
            content = content,
        )
    }
}

/**
 * 统一设计变量只读访问门面，替代散落的 LocalXxx.current 调用。
 */
object AppTheme {
    val colorScheme: ColorScheme
        @Composable
        @ReadOnlyComposable
        get() = MaterialTheme.colorScheme

    val typography: Typography
        @Composable
        @ReadOnlyComposable
        get() = MaterialTheme.typography

    val shapes: Shapes
        @Composable
        @ReadOnlyComposable
        get() = MaterialTheme.shapes

    val spacing: AppSpacing
        @Composable
        @ReadOnlyComposable
        get() = LocalAppSpacing.current

    val elevation: AppElevation
        @Composable
        @ReadOnlyComposable
        get() = LocalAppElevation.current

    val dimensions: AppDimensions
        @Composable
        @ReadOnlyComposable
        get() = LocalAppDimensions.current

    val opacity: AppOpacity
        @Composable
        @ReadOnlyComposable
        get() = LocalAppOpacity.current

    val motion: AppMotion
        @Composable
        @ReadOnlyComposable
        get() = LocalAppMotion.current

    val extendedShapes: AppExtendedShapes
        @Composable
        @ReadOnlyComposable
        get() = LocalAppExtendedShapes.current

    val statusColors: AppStatusColors
        @Composable
        @ReadOnlyComposable
        get() = LocalAppStatusColors.current
}
