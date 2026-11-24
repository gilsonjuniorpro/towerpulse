package ca.towerpulse.ui.menu

import androidx.compose.animation.core.LinearEasing
import androidx.compose.animation.core.RepeatMode
import androidx.compose.animation.core.animateFloat
import androidx.compose.animation.core.infiniteRepeatable
import androidx.compose.animation.core.rememberInfiniteTransition
import androidx.compose.animation.core.tween
import androidx.compose.foundation.Canvas
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.layout.widthIn
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.alpha
import androidx.compose.ui.draw.clip
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.StrokeCap
import androidx.compose.ui.graphics.drawscope.Stroke
import androidx.compose.ui.graphics.drawscope.rotate
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.unit.dp
import ca.towerpulse.R

@Composable
fun StartScreen(
    credits: Int = 0,
    onPlay: () -> Unit,
    onHowTo: () -> Unit = {},
) {
    MenuShell {
        CreditsBadge(
            text = stringResource(R.string.menu_credits, credits),
            modifier = Modifier
                .align(Alignment.TopEnd)
                .padding(20.dp)
                .enterRise(4),
        )
        Row(
            modifier = Modifier
                .fillMaxSize()
                .padding(horizontal = 40.dp, vertical = 24.dp),
            verticalAlignment = Alignment.CenterVertically,
        ) {
            Column(
                modifier = Modifier
                    .weight(1.2f)
                    .fillMaxHeight(),
                verticalArrangement = Arrangement.Center,
            ) {
                StatusEyebrow(
                    text = stringResource(R.string.menu_ops_label),
                    modifier = Modifier.enterRise(0),
                )
                Spacer(Modifier.height(14.dp))
                Text(
                    text = stringResource(R.string.app_name),
                    style = TowerPulseTheme.Type.Display.copy(brush = TowerPulseTheme.AccentText),
                    modifier = Modifier.enterRise(1),
                )
                Spacer(Modifier.height(12.dp))
                Text(
                    text = stringResource(R.string.bootstrap_tagline),
                    color = TowerPulseTheme.TextHigh.copy(alpha = 0.86f),
                    style = TowerPulseTheme.Type.CardTitle,
                    modifier = Modifier
                        .widthIn(max = 380.dp)
                        .enterRise(2),
                )
                Spacer(Modifier.height(8.dp))
                Text(
                    text = stringResource(R.string.menu_start_blurb),
                    color = TowerPulseTheme.Mist,
                    style = TowerPulseTheme.Type.Body,
                    modifier = Modifier
                        .widthIn(max = 380.dp)
                        .enterRise(3),
                )
            }
            Spacer(Modifier.width(24.dp))
            Box(
                modifier = Modifier
                    .weight(0.9f)
                    .fillMaxHeight(),
                contentAlignment = Alignment.Center,
            ) {
                CoreEmblem(
                    Modifier
                        .size(300.dp)
                        .alpha(0.9f),
                )
                PanelFrame(
                    modifier = Modifier
                        .widthIn(max = 300.dp)
                        .fillMaxWidth()
                        .enterRise(3, distance = 28.dp),
                    contentPadding = 22.dp,
                ) {
                    Column(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalAlignment = Alignment.CenterHorizontally,
                        verticalArrangement = Arrangement.spacedBy(14.dp),
                    ) {
                        Text(
                            text = stringResource(R.string.menu_ready_label),
                            color = TowerPulseTheme.Mist,
                            style = TowerPulseTheme.Type.Eyebrow,
                        )
                        PrimaryCta(
                            text = stringResource(R.string.menu_play),
                            onClick = onPlay,
                            modifier = Modifier.fillMaxWidth(),
                        )
                        GhostCta(
                            text = stringResource(R.string.menu_how_to),
                            onClick = onHowTo,
                            color = TowerPulseTheme.TextHigh,
                            modifier = Modifier.fillMaxWidth(),
                        )
                    }
                }
            }
        }
    }
}

/** Eyebrow with a live "online" dot that pulses. */
@Composable
private fun StatusEyebrow(text: String, modifier: Modifier = Modifier) {
    val pulse by rememberInfiniteTransition(label = "status").animateFloat(
        initialValue = 0.35f,
        targetValue = 1f,
        animationSpec = infiniteRepeatable(tween(900), RepeatMode.Reverse),
        label = "status-a",
    )
    Row(
        modifier = modifier
            .glass(CircleShape)
            .padding(horizontal = 12.dp, vertical = 6.dp),
        verticalAlignment = Alignment.CenterVertically,
    ) {
        Box(
            Modifier
                .size(7.dp)
                .alpha(pulse)
                .clip(CircleShape)
                .background(TowerPulseTheme.Success),
        )
        Spacer(Modifier.width(8.dp))
        Text(text, color = TowerPulseTheme.TextHigh.copy(alpha = 0.9f), style = TowerPulseTheme.Type.Eyebrow)
    }
}

/** Slowly rotating orbital rings behind the deploy panel — echoes the in-match core. */
@Composable
private fun CoreEmblem(modifier: Modifier = Modifier) {
    val spin by rememberInfiniteTransition(label = "emblem").animateFloat(
        initialValue = 0f,
        targetValue = 360f,
        animationSpec = infiniteRepeatable(tween(40_000, easing = LinearEasing)),
        label = "emblem-spin",
    )
    Canvas(modifier) {
        val c = Offset(size.width / 2f, size.height / 2f)
        val r = size.minDimension / 2f
        drawCircle(
            brush = Brush.radialGradient(
                listOf(TowerPulseTheme.Cyan.copy(alpha = 0.18f), Color.Transparent),
                center = c,
                radius = r,
            ),
            radius = r,
            center = c,
        )
        rotate(spin, c) {
            drawArc(
                brush = Brush.sweepGradient(listOf(Color.Transparent, TowerPulseTheme.Cyan.copy(alpha = 0.55f), Color.Transparent), c),
                startAngle = 0f,
                sweepAngle = 300f,
                useCenter = false,
                topLeft = Offset(c.x - r * 0.92f, c.y - r * 0.92f),
                size = androidx.compose.ui.geometry.Size(r * 1.84f, r * 1.84f),
                style = Stroke(width = 1.5.dp.toPx(), cap = StrokeCap.Round),
            )
        }
        rotate(-spin * 1.6f, c) {
            drawArc(
                color = TowerPulseTheme.Violet.copy(alpha = 0.35f),
                startAngle = 0f,
                sweepAngle = 110f,
                useCenter = false,
                topLeft = Offset(c.x - r * 0.75f, c.y - r * 0.75f),
                size = androidx.compose.ui.geometry.Size(r * 1.5f, r * 1.5f),
                style = Stroke(width = 2.dp.toPx(), cap = StrokeCap.Round),
            )
            drawArc(
                color = TowerPulseTheme.Violet.copy(alpha = 0.35f),
                startAngle = 180f,
                sweepAngle = 110f,
                useCenter = false,
                topLeft = Offset(c.x - r * 0.75f, c.y - r * 0.75f),
                size = androidx.compose.ui.geometry.Size(r * 1.5f, r * 1.5f),
                style = Stroke(width = 2.dp.toPx(), cap = StrokeCap.Round),
            )
        }
    }
}
