package ca.towerpulse.ui.menu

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
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.layout.widthIn
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.compose.material3.Text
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
                .padding(20.dp),
        )
        Row(
            modifier = Modifier
                .fillMaxSize()
                .padding(horizontal = 36.dp, vertical = 24.dp),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.SpaceBetween,
        ) {
            Column(
                modifier = Modifier
                    .weight(1.15f)
                    .fillMaxHeight(),
                verticalArrangement = Arrangement.Center,
            ) {
                Text(
                    text = stringResource(R.string.menu_ops_label),
                    color = TowerPulseTheme.Amber,
                    fontFamily = FontFamily.Monospace,
                    fontSize = 12.sp,
                    letterSpacing = 2.sp,
                    fontWeight = FontWeight.Bold,
                )
                Spacer(Modifier.height(10.dp))
                Text(
                    text = stringResource(R.string.app_name).uppercase(),
                    color = TowerPulseTheme.Cyan,
                    fontSize = 48.sp,
                    fontWeight = FontWeight.Bold,
                    fontFamily = FontFamily.Monospace,
                    letterSpacing = 3.sp,
                    lineHeight = 52.sp,
                )
                Spacer(Modifier.height(10.dp))
                Box(
                    Modifier
                        .width(72.dp)
                        .height(3.dp)
                        .background(TowerPulseTheme.Amber),
                )
                Spacer(Modifier.height(14.dp))
                Text(
                    text = stringResource(R.string.bootstrap_tagline),
                    color = TowerPulseTheme.Mist,
                    fontSize = 15.sp,
                    lineHeight = 22.sp,
                    modifier = Modifier.widthIn(max = 340.dp),
                )
                Spacer(Modifier.height(8.dp))
                Text(
                    text = stringResource(R.string.menu_start_blurb),
                    color = TowerPulseTheme.MistDim,
                    fontSize = 13.sp,
                    lineHeight = 18.sp,
                    modifier = Modifier.widthIn(max = 340.dp),
                )
            }
            Spacer(Modifier.width(20.dp))
            PanelFrame(
                modifier = Modifier
                    .weight(0.9f)
                    .widthIn(max = 320.dp),
                contentPadding = 22.dp,
            ) {
                Column(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalAlignment = Alignment.CenterHorizontally,
                    verticalArrangement = Arrangement.spacedBy(12.dp),
                ) {
                    Text(
                        text = stringResource(R.string.menu_ready_label),
                        color = TowerPulseTheme.Mist,
                        fontFamily = FontFamily.Monospace,
                        fontSize = 12.sp,
                        letterSpacing = 1.5.sp,
                    )
                    PrimaryCta(
                        text = stringResource(R.string.menu_play),
                        onClick = onPlay,
                        modifier = Modifier.fillMaxWidth(),
                    )
                    GhostCta(
                        text = stringResource(R.string.menu_how_to),
                        onClick = onHowTo,
                        color = TowerPulseTheme.Amber,
                    )
                }
            }
        }
    }
}
