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
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.grid.GridCells
import androidx.compose.foundation.lazy.grid.LazyVerticalGrid
import androidx.compose.foundation.lazy.grid.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.alpha
import androidx.compose.ui.draw.clip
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
    MenuShell {
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(horizontal = 20.dp, vertical = 12.dp),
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
                        text = stringResource(R.string.menu_levels_title),
                        color = TowerPulseTheme.Cyan,
                        fontSize = 22.sp,
                        fontWeight = FontWeight.Bold,
                        fontFamily = FontFamily.Monospace,
                        letterSpacing = 2.sp,
                    )
                    Text(
                        text = stringResource(R.string.menu_levels_subtitle),
                        color = TowerPulseTheme.MistDim,
                        fontSize = 12.sp,
                    )
                }
                CreditsBadge(text = stringResource(R.string.menu_credits, credits))
            }
            Spacer(Modifier.height(12.dp))
            LazyVerticalGrid(
                columns = GridCells.Adaptive(minSize = 156.dp),
                contentPadding = PaddingValues(bottom = 12.dp),
                verticalArrangement = Arrangement.spacedBy(12.dp),
                horizontalArrangement = Arrangement.spacedBy(12.dp),
                modifier = Modifier.fillMaxSize(),
            ) {
                items(levels, key = { it.id }) { level ->
                    LevelTile(level = level, onClick = { onSelect(level.id) })
                }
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
    val unlocked = level.unlocked
    Box(
        modifier = Modifier
            .height(108.dp)
            .fillMaxWidth()
            .alpha(if (unlocked) 1f else 0.5f)
            .clip(shape)
            .background(TowerPulseTheme.PanelFill, shape)
            .border(
                width = 1.dp,
                color = if (unlocked) TowerPulseTheme.Cyan.copy(alpha = 0.35f) else TowerPulseTheme.PanelEdge,
                shape = shape,
            )
            .clickable(enabled = unlocked, onClick = onClick)
            .padding(12.dp),
    ) {
        Row(modifier = Modifier.fillMaxSize()) {
            Box(
                modifier = Modifier
                    .size(44.dp)
                    .clip(RoundedCornerShape(6.dp))
                    .background(
                        if (unlocked) TowerPulseTheme.CyanDim.copy(alpha = 0.45f)
                        else TowerPulseTheme.InkLift,
                    )
                    .border(1.dp, TowerPulseTheme.PanelEdge, RoundedCornerShape(6.dp)),
                contentAlignment = Alignment.Center,
            ) {
                Text(
                    text = level.id.toString().padStart(2, '0'),
                    color = if (unlocked) TowerPulseTheme.Cyan else TowerPulseTheme.MistDim,
                    fontFamily = FontFamily.Monospace,
                    fontWeight = FontWeight.Bold,
                    fontSize = 16.sp,
                )
            }
            Spacer(Modifier.width(12.dp))
            Column(modifier = Modifier.weight(1f)) {
                Text(
                    text = level.title.uppercase(),
                    color = if (unlocked) TowerPulseTheme.Cyan else TowerPulseTheme.Mist,
                    fontFamily = FontFamily.Monospace,
                    fontWeight = FontWeight.Bold,
                    fontSize = 13.sp,
                    letterSpacing = 0.8.sp,
                )
                Text(
                    text = level.subtitle,
                    color = TowerPulseTheme.MistDim,
                    fontSize = 12.sp,
                )
                Spacer(Modifier.weight(1f))
                Text(
                    text = if (unlocked) starLabel(level.stars) else stringResource(R.string.menu_locked),
                    color = if (unlocked) TowerPulseTheme.Amber else TowerPulseTheme.MistDim,
                    fontFamily = FontFamily.Monospace,
                    fontSize = 12.sp,
                    letterSpacing = 1.sp,
                )
            }
        }
    }
}

private fun starLabel(stars: Int): String =
    buildString {
        repeat(stars.coerceIn(0, 3)) { append('★') }
        repeat((3 - stars).coerceAtLeast(0)) { append('☆') }
    }
