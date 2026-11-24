package ca.towerpulse.ui.menu

import androidx.compose.animation.core.FastOutSlowInEasing
import androidx.compose.animation.core.LinearEasing
import androidx.compose.animation.core.RepeatMode
import androidx.compose.animation.core.animateFloat
import androidx.compose.animation.core.animateFloatAsState
import androidx.compose.animation.core.infiniteRepeatable
import androidx.compose.animation.core.rememberInfiniteTransition
import androidx.compose.animation.core.spring
import androidx.compose.animation.core.tween
import androidx.compose.foundation.Canvas
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.interaction.MutableInteractionSource
import androidx.compose.foundation.interaction.collectIsPressedAsState
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.BoxScope
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.safeDrawingPadding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.drawBehind
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.graphicsLayer
import androidx.compose.ui.graphics.Shape
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import kotlin.math.cos
import kotlin.math.sin

/** Full-screen shell: deep gradient, drifting aurora blobs, dotted grid, star motes. */
@Composable
fun MenuShell(
    modifier: Modifier = Modifier,
    content: @Composable BoxScope.() -> Unit,
) {
    Box(
        modifier = modifier
            .fillMaxSize()
            .background(TowerPulseTheme.Backdrop),
    ) {
        AuroraBackdrop(Modifier.fillMaxSize())
        Box(Modifier.fillMaxSize().safeDrawingPadding(), content = content)
    }
}

@Composable
fun AuroraBackdrop(modifier: Modifier = Modifier) {
    val transition = rememberInfiniteTransition(label = "aurora")
    val t by transition.animateFloat(
        initialValue = 0f,
        targetValue = (2 * Math.PI).toFloat(),
        animationSpec = infiniteRepeatable(tween(26_000, easing = LinearEasing)),
        label = "aurora-t",
    )
    Canvas(modifier = modifier) {
        val w = size.width
        val h = size.height
        fun blob(cx: Float, cy: Float, r: Float, color: Color) {
            drawCircle(
                brush = Brush.radialGradient(
                    colors = listOf(color, Color.Transparent),
                    center = Offset(cx, cy),
                    radius = r,
                ),
                radius = r,
                center = Offset(cx, cy),
            )
        }
        blob(w * (0.18f + 0.06f * sin(t)), h * (0.25f + 0.08f * cos(t)), w * 0.42f, TowerPulseTheme.Violet.copy(alpha = 0.20f))
        blob(w * (0.82f + 0.05f * cos(t * 1.3f)), h * (0.78f + 0.06f * sin(t)), w * 0.45f, TowerPulseTheme.Cyan.copy(alpha = 0.16f))
        blob(w * (0.55f + 0.08f * sin(t * 0.7f)), h * (0.05f), w * 0.30f, TowerPulseTheme.Cyan.copy(alpha = 0.08f))

        // Dotted grid with radial fade.
        val step = 28.dp.toPx()
        val center = Offset(w / 2f, h / 2f)
        val maxD = w * 0.7f
        var x = step / 2f
        while (x < w) {
            var y = step / 2f
            while (y < h) {
                val d = (Offset(x, y) - center).getDistance()
                val a = (1f - d / maxD).coerceIn(0f, 1f) * 0.10f
                if (a > 0.005f) drawCircle(Color.White.copy(alpha = a), radius = 1.1f, center = Offset(x, y))
                y += step
            }
            x += step
        }

        // Twinkling motes.
        for (i in 0 until 22) {
            val seed = i * 137.5f
            val px = (seed * 7.1f) % w
            val py = (seed * 3.3f + t * 18f * (1 + i % 3)) % h
            val a = 0.15f + 0.25f * (0.5f + 0.5f * sin(t * 4f + i))
            drawCircle(
                (if (i % 3 == 0) TowerPulseTheme.Violet else TowerPulseTheme.Cyan).copy(alpha = a),
                radius = 1.2f + (i % 3) * 0.6f,
                center = Offset(px, py),
            )
        }
    }
}

/** Kept for compatibility with older screens. */
@Composable
fun AtmosphereGrid(modifier: Modifier = Modifier) = AuroraBackdrop(modifier)

/** Frosted glass surface with a top-lit hairline border. */
fun Modifier.glass(
    shape: Shape = RoundedCornerShape(20.dp),
    fill: Brush = TowerPulseTheme.GlassFill,
    stroke: Brush = TowerPulseTheme.GlassStroke,
): Modifier =
    this
        .clip(shape)
        .background(fill, shape)
        .border(1.dp, stroke, shape)

/** Springy scale on press. */
@Composable
fun Modifier.pressScale(interaction: MutableInteractionSource, pressed: Float = 0.95f): Modifier {
    val isPressed by interaction.collectIsPressedAsState()
    val scale by animateFloatAsState(
        targetValue = if (isPressed) pressed else 1f,
        animationSpec = spring(dampingRatio = 0.45f, stiffness = 600f),
        label = "press",
    )
    return this.graphicsLayer {
        scaleX = scale
        scaleY = scale
    }
}

/** Fade + rise entrance, staggered by [index]. */
@Composable
fun Modifier.enterRise(index: Int = 0, distance: Dp = 18.dp): Modifier {
    var shown by remember { mutableStateOf(false) }
    LaunchedEffect(Unit) { shown = true }
    val progress by animateFloatAsState(
        targetValue = if (shown) 1f else 0f,
        animationSpec = tween(520, delayMillis = 70 * index, easing = FastOutSlowInEasing),
        label = "enter",
    )
    return this.graphicsLayer {
        alpha = progress
        translationY = (1f - progress) * distance.toPx()
    }
}

@Composable
fun CreditsBadge(
    text: String,
    modifier: Modifier = Modifier,
) {
    Row(
        modifier = modifier
            .glass(RoundedCornerShape(50))
            .padding(start = 6.dp, end = 14.dp, top = 6.dp, bottom = 6.dp),
        verticalAlignment = Alignment.CenterVertically,
    ) {
        Box(
            Modifier
                .size(22.dp)
                .clip(CircleShape)
                .background(TowerPulseTheme.Amber.copy(alpha = 0.18f)),
            contentAlignment = Alignment.Center,
        ) {
            Text("◆", color = TowerPulseTheme.Amber, fontSize = 11.sp)
        }
        Spacer(Modifier.width(8.dp))
        Text(
            text = text,
            color = TowerPulseTheme.TextHigh,
            style = TowerPulseTheme.Type.Caption,
            fontWeight = FontWeight.SemiBold,
            letterSpacing = 0.6.sp,
        )
    }
}

/** Gradient pill with a breathing glow and press spring. */
@Composable
fun PrimaryCta(
    text: String,
    onClick: () -> Unit,
    modifier: Modifier = Modifier,
) {
    val interaction = remember { MutableInteractionSource() }
    val glow by rememberInfiniteTransition(label = "cta").animateFloat(
        initialValue = 0.35f,
        targetValue = 0.7f,
        animationSpec = infiniteRepeatable(tween(1600, easing = FastOutSlowInEasing), RepeatMode.Reverse),
        label = "cta-glow",
    )
    Box(
        modifier = modifier
            .pressScale(interaction)
            .drawBehind {
                val r = size.height / 2f
                for (i in 1..4) {
                    val spread = i * 5.dp.toPx()
                    drawRoundRect(
                        color = TowerPulseTheme.Cyan.copy(alpha = glow * 0.10f / i),
                        topLeft = Offset(-spread, -spread + 4.dp.toPx()),
                        size = androidx.compose.ui.geometry.Size(size.width + spread * 2, size.height + spread * 2),
                        cornerRadius = androidx.compose.ui.geometry.CornerRadius(r + spread),
                    )
                }
            }
            .clip(RoundedCornerShape(50))
            .background(TowerPulseTheme.Accent)
            .clickable(interactionSource = interaction, indication = null, onClick = onClick)
            .padding(horizontal = 28.dp, vertical = 15.dp),
        contentAlignment = Alignment.Center,
    ) {
        Row(verticalAlignment = Alignment.CenterVertically) {
            Text(
                text = text,
                color = TowerPulseTheme.Ink,
                fontWeight = FontWeight.ExtraBold,
                fontSize = 16.sp,
                letterSpacing = 1.6.sp,
            )
            Spacer(Modifier.width(10.dp))
            Text("→", color = TowerPulseTheme.Ink, fontWeight = FontWeight.Bold, fontSize = 17.sp)
        }
    }
}

/** Quiet glass pill for secondary actions. */
@Composable
fun GhostCta(
    text: String,
    onClick: () -> Unit,
    modifier: Modifier = Modifier,
    color: Color = TowerPulseTheme.Mist,
) {
    val interaction = remember { MutableInteractionSource() }
    Box(
        modifier = modifier
            .pressScale(interaction)
            .glass(RoundedCornerShape(50))
            .clickable(interactionSource = interaction, indication = null, onClick = onClick)
            .padding(horizontal = 18.dp, vertical = 11.dp),
        contentAlignment = Alignment.Center,
    ) {
        Text(
            text = text,
            color = color,
            fontWeight = FontWeight.SemiBold,
            fontSize = 13.sp,
            letterSpacing = 1.sp,
        )
    }
}

/** Round glass back button. */
@Composable
fun BackButton(onClick: () -> Unit, modifier: Modifier = Modifier) {
    val interaction = remember { MutableInteractionSource() }
    Box(
        modifier = modifier
            .size(42.dp)
            .pressScale(interaction, 0.9f)
            .glass(CircleShape)
            .clickable(interactionSource = interaction, indication = null, onClick = onClick),
        contentAlignment = Alignment.Center,
    ) {
        Text("←", color = TowerPulseTheme.TextHigh, fontSize = 18.sp, fontWeight = FontWeight.SemiBold)
    }
}

/** Screen header: back button, eyebrow + title, trailing slot. */
@Composable
fun ScreenHeader(
    eyebrow: String,
    title: String,
    onBack: () -> Unit,
    modifier: Modifier = Modifier,
    trailing: @Composable () -> Unit = {},
) {
    Row(
        modifier = modifier,
        verticalAlignment = Alignment.CenterVertically,
        horizontalArrangement = Arrangement.spacedBy(14.dp),
    ) {
        BackButton(onClick = onBack)
        androidx.compose.foundation.layout.Column(Modifier.weight(1f)) {
            Text(eyebrow.uppercase(), color = TowerPulseTheme.Cyan, style = TowerPulseTheme.Type.Eyebrow)
            Text(title, color = TowerPulseTheme.TextHigh, style = TowerPulseTheme.Type.Title)
        }
        trailing()
    }
}

@Composable
fun PanelFrame(
    modifier: Modifier = Modifier,
    corner: Dp = 24.dp,
    contentPadding: Dp = 16.dp,
    content: @Composable BoxScope.() -> Unit,
) {
    Box(
        modifier = modifier
            .glass(RoundedCornerShape(corner))
            .padding(contentPadding),
        content = content,
    )
}
