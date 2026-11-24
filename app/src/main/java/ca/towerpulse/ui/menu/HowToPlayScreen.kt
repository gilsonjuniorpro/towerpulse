package ca.towerpulse.ui.menu

import androidx.compose.foundation.background
import androidx.compose.foundation.border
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
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import ca.towerpulse.R

private data class HowToStep(
    val titleRes: Int,
    val bodyRes: Int,
)

@Composable
fun HowToPlayScreen(
    onBack: () -> Unit,
) {
    val steps = listOf(
        HowToStep(R.string.howto_1_title, R.string.howto_1_body),
        HowToStep(R.string.howto_2_title, R.string.howto_2_body),
        HowToStep(R.string.howto_3_title, R.string.howto_3_body),
        HowToStep(R.string.howto_4_title, R.string.howto_4_body),
        HowToStep(R.string.howto_5_title, R.string.howto_5_body),
        HowToStep(R.string.howto_6_title, R.string.howto_6_body),
    )

    MenuShell {
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(horizontal = 16.dp, vertical = 10.dp),
        ) {
            Row(
                modifier = Modifier.fillMaxWidth(),
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.SpaceBetween,
            ) {
                GhostCta(
                    text = "‹ ${stringResource(R.string.menu_back)}",
                    onClick = onBack,
                )
                Column(horizontalAlignment = Alignment.CenterHorizontally) {
                    Text(
                        text = stringResource(R.string.menu_how_to),
                        color = TowerPulseTheme.Cyan,
                        fontSize = 20.sp,
                        fontWeight = FontWeight.Bold,
                        fontFamily = FontFamily.Monospace,
                        letterSpacing = 1.5.sp,
                    )
                    Text(
                        text = stringResource(R.string.howto_subtitle),
                        color = TowerPulseTheme.MistDim,
                        fontSize = 12.sp,
                    )
                }
                Spacer(Modifier.width(72.dp))
            }
            Spacer(Modifier.height(10.dp))
            LazyRow(
                horizontalArrangement = Arrangement.spacedBy(12.dp),
                contentPadding = PaddingValues(horizontal = 4.dp, vertical = 4.dp),
                modifier = Modifier
                    .fillMaxWidth()
                    .weight(1f),
            ) {
                itemsIndexed(steps) { index, step ->
                    StepCard(
                        number = index + 1,
                        title = stringResource(step.titleRes),
                        body = stringResource(step.bodyRes),
                        modifier = Modifier
                            .fillMaxHeight()
                            .width(220.dp),
                    )
                }
            }
            Text(
                text = stringResource(R.string.howto_swipe_hint),
                color = TowerPulseTheme.MistDim,
                fontFamily = FontFamily.Monospace,
                fontSize = 11.sp,
                letterSpacing = 1.sp,
                modifier = Modifier
                    .align(Alignment.CenterHorizontally)
                    .padding(top = 6.dp, bottom = 4.dp),
            )
        }
    }
}

@Composable
private fun StepCard(
    number: Int,
    title: String,
    body: String,
    modifier: Modifier = Modifier,
) {
    val shape = RoundedCornerShape(10.dp)
    Column(
        modifier = modifier
            .clip(shape)
            .background(TowerPulseTheme.PanelFill, shape)
            .border(1.dp, TowerPulseTheme.Cyan.copy(alpha = 0.28f), shape)
            .padding(16.dp),
    ) {
        Row(verticalAlignment = Alignment.CenterVertically) {
            Box(
                modifier = Modifier
                    .size(36.dp)
                    .clip(RoundedCornerShape(8.dp))
                    .background(TowerPulseTheme.Cyan)
                    .border(1.dp, TowerPulseTheme.Cyan, RoundedCornerShape(8.dp)),
                contentAlignment = Alignment.Center,
            ) {
                Text(
                    text = number.toString(),
                    color = TowerPulseTheme.Ink,
                    fontFamily = FontFamily.Monospace,
                    fontWeight = FontWeight.Bold,
                    fontSize = 16.sp,
                )
            }
            Spacer(Modifier.width(10.dp))
            Text(
                text = stringResource(R.string.howto_step_label, number),
                color = TowerPulseTheme.Amber,
                fontFamily = FontFamily.Monospace,
                fontSize = 11.sp,
                letterSpacing = 1.sp,
                fontWeight = FontWeight.Bold,
            )
        }
        Spacer(Modifier.height(14.dp))
        Text(
            text = title,
            color = TowerPulseTheme.Cyan,
            fontFamily = FontFamily.Monospace,
            fontWeight = FontWeight.Bold,
            fontSize = 15.sp,
            lineHeight = 20.sp,
        )
        Spacer(Modifier.height(8.dp))
        Box(
            Modifier
                .width(36.dp)
                .height(2.dp)
                .background(TowerPulseTheme.Amber),
        )
        Spacer(Modifier.height(10.dp))
        Text(
            text = body,
            color = TowerPulseTheme.Mist,
            fontSize = 13.sp,
            lineHeight = 19.sp,
        )
    }
}
