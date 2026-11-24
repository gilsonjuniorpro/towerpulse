package ca.towerpulse.ui.menu

import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color

/** Shared sci-fi industrial palette for Compose shells. */
object TowerPulseTheme {
    val Ink = Color(0xFF0B1220)
    val Panel = Color(0xFF152033)
    val PanelEdge = Color(0xFF1E2F48)
    val Cyan = Color(0xFF3DDCFF)
    val Amber = Color(0xFFFFB020)
    val Mist = Color(0xFF9BB0C9)
    val Danger = Color(0xFFFF4D6A)

    val Backdrop: Brush =
        Brush.verticalGradient(listOf(Ink, Panel, Ink))
}
