package ca.towerpulse.ui.menu

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.widthIn
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import ca.towerpulse.R

@Composable
fun StartScreen(
    credits: Int = 0,
    onPlay: () -> Unit,
    onHowTo: () -> Unit = {},
) {
    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(TowerPulseTheme.Backdrop),
        contentAlignment = Alignment.Center,
    ) {
        Text(
            text = stringResource(R.string.menu_credits, credits),
            color = TowerPulseTheme.Amber,
            fontFamily = FontFamily.Monospace,
            fontSize = 13.sp,
            modifier = Modifier
                .align(Alignment.TopEnd)
                .padding(20.dp),
        )
        Column(
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.Center,
            modifier = Modifier
                .widthIn(max = 420.dp)
                .padding(horizontal = 28.dp),
        ) {
            Text(
                text = stringResource(R.string.app_name).uppercase(),
                color = TowerPulseTheme.Cyan,
                fontSize = 40.sp,
                fontWeight = FontWeight.Bold,
                fontFamily = FontFamily.Monospace,
                letterSpacing = 2.sp,
            )
            Spacer(Modifier.height(8.dp))
            Text(
                text = stringResource(R.string.bootstrap_tagline),
                color = TowerPulseTheme.Mist,
                fontSize = 14.sp,
            )
            Spacer(Modifier.height(36.dp))
            Button(
                onClick = onPlay,
                shape = RoundedCornerShape(6.dp),
                colors = ButtonDefaults.buttonColors(
                    containerColor = TowerPulseTheme.Cyan,
                    contentColor = TowerPulseTheme.Ink,
                ),
                modifier = Modifier.widthIn(min = 220.dp),
            ) {
                Text(
                    text = stringResource(R.string.menu_play),
                    fontWeight = FontWeight.Bold,
                    fontFamily = FontFamily.Monospace,
                    letterSpacing = 1.sp,
                )
            }
            TextButton(onClick = onHowTo) {
                Text(
                    text = stringResource(R.string.menu_how_to),
                    color = TowerPulseTheme.Amber,
                    fontFamily = FontFamily.Monospace,
                )
            }
        }
    }
}
