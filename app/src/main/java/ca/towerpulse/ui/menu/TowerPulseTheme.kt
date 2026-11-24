package ca.towerpulse.ui.menu

import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.sp

/** Neon-glass palette and type scale shared by the Compose shells. */
object TowerPulseTheme {
    // Surfaces
    val Ink = Color(0xFF070A14)
    val InkLift = Color(0xFF0E1424)
    val Panel = Color(0xFF131B2E)
    val PanelLift = Color(0xFF1A2440)
    val PanelEdge = Color(0xFF2A3A5C)
    val Glass = Color(0x14FFFFFF)
    val GlassStrong = Color(0x1FFFFFFF)
    val GlassEdge = Color(0x24FFFFFF)

    // Accents
    val Cyan = Color(0xFF3DDCFF)
    val CyanDim = Color(0xFF1A6F86)
    val Violet = Color(0xFF9B7BFF)
    val Amber = Color(0xFFFFB020)
    val Danger = Color(0xFFFF4D6A)
    val Success = Color(0xFF4ADE80)

    // Text
    val TextHigh = Color(0xFFF3F6FC)
    val Mist = Color(0xFFA9B8CF)
    val MistDim = Color(0xFF6E8199)

    val Backdrop: Brush =
        Brush.verticalGradient(
            colors = listOf(Color(0xFF0A0F1E), Color(0xFF070A14), Color(0xFF05070E)),
        )

    /** Signature accent: cyan → violet. */
    val Accent: Brush = Brush.linearGradient(listOf(Cyan, Violet))

    val AccentText: Brush = Brush.linearGradient(listOf(Color(0xFFBFF3FF), Cyan, Violet))

    val GlassFill: Brush =
        Brush.verticalGradient(listOf(Color(0x1AFFFFFF), Color(0x08FFFFFF)))

    val GlassStroke: Brush =
        Brush.verticalGradient(listOf(Color(0x33FFFFFF), Color(0x0DFFFFFF)))

    // Kept for older call sites.
    val BrandGlow: Brush = Brush.radialGradient(listOf(Cyan.copy(alpha = 0.18f), Color.Transparent))
    val AmberGlow: Brush = Brush.radialGradient(listOf(Amber.copy(alpha = 0.14f), Color.Transparent))
    val PanelFill: Brush = GlassFill

    object Type {
        val Display = TextStyle(
            fontFamily = FontFamily.SansSerif,
            fontWeight = FontWeight.Black,
            fontSize = 54.sp,
            lineHeight = 56.sp,
            letterSpacing = (-1.5).sp,
        )
        val Title = TextStyle(
            fontFamily = FontFamily.SansSerif,
            fontWeight = FontWeight.Bold,
            fontSize = 24.sp,
            lineHeight = 28.sp,
            letterSpacing = (-0.4).sp,
        )
        val CardTitle = TextStyle(
            fontFamily = FontFamily.SansSerif,
            fontWeight = FontWeight.SemiBold,
            fontSize = 15.sp,
            lineHeight = 20.sp,
        )
        val Body = TextStyle(
            fontFamily = FontFamily.SansSerif,
            fontWeight = FontWeight.Normal,
            fontSize = 14.sp,
            lineHeight = 21.sp,
        )
        val Caption = TextStyle(
            fontFamily = FontFamily.SansSerif,
            fontWeight = FontWeight.Normal,
            fontSize = 12.sp,
            lineHeight = 16.sp,
        )
        /** Small uppercase tracking label (the only place mono-like flavor survives). */
        val Eyebrow = TextStyle(
            fontFamily = FontFamily.SansSerif,
            fontWeight = FontWeight.Bold,
            fontSize = 11.sp,
            letterSpacing = 2.2.sp,
        )
    }
}
