package ca.towerpulse.ui.menu

import androidx.compose.animation.core.animateDpAsState
import androidx.compose.foundation.background
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.itemsIndexed
import androidx.compose.foundation.lazy.rememberLazyListState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.derivedStateOf
import androidx.compose.runtime.getValue
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import ca.towerpulse.R

private data class HowToStep(
    val titleRes: Int,
    val bodyRes: Int,
    val glyph: String,
    val accent: Color,
)

@Composable
fun HowToPlayScreen(
    onBack: () -> Unit,
) {
    val steps = listOf(
        HowToStep(R.string.howto_1_title, R.string.howto_1_body, "▶", TowerPulseTheme.Cyan),
        HowToStep(R.string.howto_2_title, R.string.howto_2_body, "◎", TowerPulseTheme.Violet),
        HowToStep(R.string.howto_3_title, R.string.howto_3_body, "＋", TowerPulseTheme.Cyan),
        HowToStep(R.string.howto_4_title, R.string.howto_4_body, "⬢", TowerPulseTheme.Amber),
        HowToStep(R.string.howto_5_title, R.string.howto_5_body, "❚❚", TowerPulseTheme.Violet),
        HowToStep(R.string.howto_6_title, R.string.howto_6_body, "★", TowerPulseTheme.Amber),
    )
    val listState = rememberLazyListState()
    val current by remember { derivedStateOf { listState.firstVisibleItemIndex } }

    MenuShell {
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(horizontal = 24.dp, vertical = 14.dp),
        ) {
            ScreenHeader(
                eyebrow = stringResource(R.string.howto_subtitle),
                title = stringResource(R.string.menu_how_to).lowercase()
                    .replaceFirstChar { it.uppercase() },
                onBack = onBack,
                modifier = Modifier.enterRise(0),
            )
            Spacer(Modifier.height(14.dp))
            LazyRow(
                state = listState,
                horizontalArrangement = Arrangement.spacedBy(14.dp),
                contentPadding = PaddingValues(horizontal = 2.dp, vertical = 2.dp),
                modifier = Modifier
                    .fillMaxWidth()
                    .weight(1f),
            ) {
                itemsIndexed(steps) { index, step ->
                    StepCard(
                        number = index + 1,
                        step = step,
                        modifier = Modifier
                            .fillMaxHeight()
                            .width(236.dp)
                            .enterRise(index + 1, distance = 22.dp),
                    )
                }
            }
            Row(
                modifier = Modifier
                    .align(Alignment.CenterHorizontally)
                    .padding(top = 12.dp, bottom = 2.dp),
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.spacedBy(6.dp),
            ) {
                steps.indices.forEach { i ->
                    val w by animateDpAsState(if (i == current) 22.dp else 6.dp, label = "dot")
                    Box(
                        Modifier
                            .height(6.dp)
                            .width(w)
                            .clip(CircleShape)
                            .background(
                                if (i == current) TowerPulseTheme.Accent
                                else Brush.linearGradient(listOf(Color(0x33FFFFFF), Color(0x33FFFFFF))),
                            ),
                    )
                }
                Spacer(Modifier.width(10.dp))
                Text(
                    text = stringResource(R.string.howto_swipe_hint),
                    color = TowerPulseTheme.MistDim,
                    style = TowerPulseTheme.Type.Eyebrow,
                    fontSize = 10.sp,
                )
            }
        }
    }
}

@Composable
private fun StepCard(
    number: Int,
    step: HowToStep,
    modifier: Modifier = Modifier,
) {
    val shape = RoundedCornerShape(24.dp)
    Column(
        modifier = modifier
            .glass(
                shape,
                fill = Brush.verticalGradient(listOf(step.accent.copy(alpha = 0.12f), Color(0x06FFFFFF))),
            )
            .verticalScroll(rememberScrollState())
            .padding(horizontal = 18.dp, vertical = 16.dp),
    ) {
        Row(verticalAlignment = Alignment.CenterVertically) {
            Box(
                modifier = Modifier
                    .size(34.dp)
                    .clip(RoundedCornerShape(11.dp))
                    .background(
                        Brush.linearGradient(listOf(step.accent, step.accent.copy(alpha = 0.55f))),
                    ),
                contentAlignment = Alignment.Center,
            ) {
                Text(
                    text = step.glyph,
                    color = TowerPulseTheme.Ink,
                    fontWeight = FontWeight.Bold,
                    fontSize = 14.sp,
                )
            }
            Spacer(Modifier.weight(1f))
            Text(
                text = number.toString().padStart(2, '0'),
                color = Color.White.copy(alpha = 0.14f),
                fontWeight = FontWeight.Black,
                fontSize = 26.sp,
                letterSpacing = (-1.5).sp,
            )
        }
        Spacer(Modifier.height(10.dp))
        Text(
            text = stringResource(R.string.howto_step_label, number),
            color = step.accent,
            style = TowerPulseTheme.Type.Eyebrow,
            fontSize = 10.sp,
        )
        Spacer(Modifier.height(4.dp))
        Text(
            text = stringResource(step.titleRes),
            color = TowerPulseTheme.TextHigh,
            style = TowerPulseTheme.Type.CardTitle,
            fontSize = 16.sp,
            fontWeight = FontWeight.Bold,
        )
        Spacer(Modifier.height(6.dp))
        Text(
            text = stringResource(step.bodyRes),
            color = TowerPulseTheme.Mist,
            style = TowerPulseTheme.Type.Body,
            fontSize = 12.5.sp,
            lineHeight = 17.sp,
        )
    }
}
