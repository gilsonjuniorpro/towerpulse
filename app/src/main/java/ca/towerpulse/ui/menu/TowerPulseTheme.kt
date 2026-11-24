package ca.towerpulse.ui.menu

import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color

/** Shared sci-fi industrial palette for Compose shells. */
object TowerPulseTheme {
    val Ink = Color(0xFF070B14)
    val InkLift = Color(0xFF101A2C)
    val Panel = Color(0xFF162338)
    val PanelLift = Color(0xFF1C2D46)
    val PanelEdge = Color(0xFF2A3F5E)
    val Cyan = Color(0xFF3DDCFF)
    val CyanDim = Color(0xFF1A6F86)
    val Amber = Color(0xFFFFB020)
    val Mist = Color(0xFF9BB0C9)
    val MistDim = Color(0xFF6E8199)
    val Danger = Color(0xFFFF4D6A)
    val Success = Color(0xFF4ADE80)

    val Backdrop: Brush =
        Brush.linearGradient(
            colors = listOf(
                Color(0xFF05080F),
                Color(0xFF0C1628),
                Color(0xFF132038),
                Color(0xFF0A1220),
            ),
        )

    val BrandGlow: Brush =
        Brush.radialGradient(
            colors = listOf(Cyan.copy(alpha = 0.22f), Color.Transparent),
        )

    val AmberGlow: Brush =
        Brush.radialGradient(
            colors = listOf(Amber.copy(alpha = 0.14f), Color.Transparent),
        )

    val PanelFill: Brush =
        Brush.verticalGradient(listOf(PanelLift, Panel))
}
