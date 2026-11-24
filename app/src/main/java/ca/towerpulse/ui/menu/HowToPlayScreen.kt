package ca.towerpulse.ui.menu

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import ca.towerpulse.R

@Composable
fun HowToPlayScreen(
    onBack: () -> Unit,
) {
    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(TowerPulseTheme.Backdrop)
            .padding(horizontal = 24.dp, vertical = 12.dp)
            .verticalScroll(rememberScrollState()),
    ) {
        TextButton(onClick = onBack) {
            Text(
                text = stringResource(R.string.menu_back),
                color = TowerPulseTheme.Mist,
                fontFamily = FontFamily.Monospace,
            )
        }
        Text(
            text = stringResource(R.string.menu_how_to),
            color = TowerPulseTheme.Cyan,
            fontSize = 22.sp,
            fontWeight = FontWeight.Bold,
            fontFamily = FontFamily.Monospace,
        )
        Spacer(Modifier.height(16.dp))
        HowToLine(stringResource(R.string.howto_step_place))
        HowToLine(stringResource(R.string.howto_step_kinds))
        HowToLine(stringResource(R.string.howto_step_leak))
        HowToLine(stringResource(R.string.howto_step_stars))
    }
}

@Composable
private fun HowToLine(text: String) {
    Text(
        text = "· $text",
        color = TowerPulseTheme.Mist,
        fontSize = 15.sp,
        modifier = Modifier.padding(vertical = 6.dp),
    )
}
