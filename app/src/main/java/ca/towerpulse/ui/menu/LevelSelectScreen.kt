package ca.towerpulse.ui.menu

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.grid.GridCells
import androidx.compose.foundation.lazy.grid.LazyVerticalGrid
import androidx.compose.foundation.lazy.grid.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.alpha
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import ca.towerpulse.R

@Composable
fun LevelSelectScreen(
    levels: List<LevelCard>,
    credits: Int = 0,
    onBack: () -> Unit,
    onSelect: (Int) -> Unit,
) {
    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(TowerPulseTheme.Backdrop)
            .padding(horizontal = 20.dp, vertical = 12.dp),
    ) {
        Row(
            modifier = Modifier.fillMaxWidth(),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.SpaceBetween,
        ) {
            TextButton(onClick = onBack) {
                Text(
                    text = stringResource(R.string.menu_back),
                    color = TowerPulseTheme.Mist,
                    fontFamily = FontFamily.Monospace,
                )
            }
            Text(
                text = stringResource(R.string.menu_levels_title),
                color = TowerPulseTheme.Cyan,
                fontSize = 22.sp,
                fontWeight = FontWeight.Bold,
                fontFamily = FontFamily.Monospace,
            )
            Text(
                text = stringResource(R.string.menu_credits, credits),
                color = TowerPulseTheme.Amber,
                fontFamily = FontFamily.Monospace,
                fontSize = 12.sp,
            )
        }
        Spacer(Modifier.height(8.dp))
        LazyVerticalGrid(
            columns = GridCells.Adaptive(minSize = 140.dp),
            contentPadding = PaddingValues(bottom = 16.dp),
            verticalArrangement = Arrangement.spacedBy(10.dp),
            horizontalArrangement = Arrangement.spacedBy(10.dp),
            modifier = Modifier.fillMaxSize(),
        ) {
            items(levels, key = { it.id }) { level ->
                LevelTile(level = level, onClick = { onSelect(level.id) })
            }
        }
    }
}

@Composable
private fun LevelTile(
    level: LevelCard,
    onClick: () -> Unit,
) {
    val shape = RoundedCornerShape(8.dp)
    Box(
        modifier = Modifier
            .height(96.dp)
            .fillMaxWidth()
            .alpha(if (level.unlocked) 1f else 0.45f)
            .background(TowerPulseTheme.Panel, shape)
            .border(1.dp, TowerPulseTheme.PanelEdge, shape)
            .clickable(enabled = level.unlocked, onClick = onClick)
            .padding(12.dp),
    ) {
        Column {
            Text(
                text = level.title.uppercase(),
                color = TowerPulseTheme.Cyan,
                fontFamily = FontFamily.Monospace,
                fontWeight = FontWeight.Bold,
                fontSize = 14.sp,
            )
            Text(
                text = level.subtitle,
                color = TowerPulseTheme.Mist,
                fontSize = 12.sp,
            )
            Spacer(Modifier.weight(1f))
            Text(
                text = if (level.unlocked) starLabel(level.stars) else stringResource(R.string.menu_locked),
                color = if (level.unlocked) TowerPulseTheme.Amber else TowerPulseTheme.Mist,
                fontFamily = FontFamily.Monospace,
                fontSize = 12.sp,
            )
        }
    }
}

private fun starLabel(stars: Int): String =
    buildString {
        repeat(stars.coerceIn(0, 3)) { append('★') }
        repeat((3 - stars).coerceAtLeast(0)) { append('☆') }
    }
