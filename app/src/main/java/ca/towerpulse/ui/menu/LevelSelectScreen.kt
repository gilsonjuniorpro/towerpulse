package ca.towerpulse.ui.menu

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.interaction.MutableInteractionSource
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
import androidx.compose.foundation.lazy.grid.itemsIndexed
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.alpha
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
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
    val totalStars = levels.sumOf { it.stars.coerceIn(0, 3) }
    // The "current" sector is the highest unlocked one without stars yet.
    val currentId = levels.lastOrNull { it.unlocked }?.id
    MenuShell {
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(horizontal = 24.dp, vertical = 14.dp),
        ) {
            ScreenHeader(
                eyebrow = stringResource(R.string.menu_levels_subtitle),
                title = stringResource(R.string.menu_levels_title).lowercase()
                    .replaceFirstChar { it.uppercase() },
                onBack = onBack,
                modifier = Modifier.enterRise(0),
            ) {
                Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                    StarTally(totalStars, levels.size * 3)
                    CreditsBadge(text = stringResource(R.string.menu_credits, credits))
                }
            }
            Spacer(Modifier.height(14.dp))
            LazyVerticalGrid(
                columns = GridCells.Adaptive(minSize = 168.dp),
                contentPadding = PaddingValues(bottom = 16.dp),
                verticalArrangement = Arrangement.spacedBy(12.dp),
                horizontalArrangement = Arrangement.spacedBy(12.dp),
                modifier = Modifier.fillMaxSize(),
            ) {
                itemsIndexed(levels, key = { _, it -> it.id }) { index, level ->
                    LevelTile(
                        level = level,
                        isCurrent = level.id == currentId && level.stars == 0,
                        onClick = { onSelect(level.id) },
                        modifier = Modifier.enterRise(index + 1, distance = 14.dp),
                    )
                }
            }
        }
    }
}

@Composable
private fun StarTally(stars: Int, max: Int) {
    Row(
        modifier = Modifier
            .glass(RoundedCornerShape(50))
            .padding(horizontal = 14.dp, vertical = 8.dp),
        verticalAlignment = Alignment.CenterVertically,
    ) {
        Text("★", color = TowerPulseTheme.Amber, fontSize = 13.sp)
        Spacer(Modifier.width(6.dp))
        Text(
            "$stars / $max",
            color = TowerPulseTheme.TextHigh,
            style = TowerPulseTheme.Type.Caption,
            fontWeight = FontWeight.SemiBold,
        )
    }
}

@Composable
private fun LevelTile(
    level: LevelCard,
    isCurrent: Boolean,
    onClick: () -> Unit,
    modifier: Modifier = Modifier,
) {
    val shape = RoundedCornerShape(20.dp)
    val unlocked = level.unlocked
    val tier = tierColor(level.id)
    val interaction = remember { MutableInteractionSource() }
    val border = when {
        isCurrent -> Brush.linearGradient(listOf(TowerPulseTheme.Cyan, TowerPulseTheme.Violet))
        unlocked -> TowerPulseTheme.GlassStroke
        else -> Brush.verticalGradient(listOf(Color(0x14FFFFFF), Color(0x05FFFFFF)))
    }
    Box(
        modifier = modifier
            .height(118.dp)
            .fillMaxWidth()
            .pressScale(interaction, 0.96f)
            .alpha(if (unlocked) 1f else 0.45f)
            .clip(shape)
            .background(
                Brush.linearGradient(
                    listOf(tier.copy(alpha = if (unlocked) 0.16f else 0.05f), Color(0x08FFFFFF)),
                ),
            )
            .border(if (isCurrent) 1.5.dp else 1.dp, border, shape)
            .clickable(
                interactionSource = interaction,
                indication = null,
                enabled = unlocked,
                onClick = onClick,
            )
            .padding(14.dp),
    ) {
        // Big faded sector number as a background graphic.
        Text(
            text = level.id.toString().padStart(2, '0'),
            color = Color.White.copy(alpha = if (unlocked) 0.07f else 0.04f),
            fontSize = 64.sp,
            fontWeight = FontWeight.Black,
            letterSpacing = (-3).sp,
            modifier = Modifier
                .align(Alignment.BottomEnd)
                .padding(end = 0.dp),
        )
        Column(Modifier.fillMaxSize()) {
            Row(verticalAlignment = Alignment.CenterVertically) {
                Box(
                    Modifier
                        .size(8.dp)
                        .clip(CircleShape)
                        .background(if (unlocked) tier else TowerPulseTheme.MistDim),
                )
                Spacer(Modifier.width(8.dp))
                Text(
                    text = level.subtitle.uppercase(),
                    color = if (unlocked) tier else TowerPulseTheme.MistDim,
                    style = TowerPulseTheme.Type.Eyebrow,
                    fontSize = 10.sp,
                    letterSpacing = 1.6.sp,
                    maxLines = 1,
                    overflow = TextOverflow.Ellipsis,
                    modifier = Modifier.weight(1f),
                )
                if (isCurrent) {
                    Spacer(Modifier.width(6.dp))
                    Text(
                        "NEXT",
                        color = TowerPulseTheme.Ink,
                        fontSize = 9.sp,
                        fontWeight = FontWeight.ExtraBold,
                        letterSpacing = 1.2.sp,
                        maxLines = 1,
                        softWrap = false,
                        modifier = Modifier
                            .clip(RoundedCornerShape(50))
                            .background(TowerPulseTheme.Accent)
                            .padding(horizontal = 8.dp, vertical = 3.dp),
                    )
                }
            }
            Spacer(Modifier.height(6.dp))
            Text(
                text = level.title,
                color = TowerPulseTheme.TextHigh,
                style = TowerPulseTheme.Type.CardTitle,
                fontSize = 17.sp,
                fontWeight = FontWeight.Bold,
            )
            Spacer(Modifier.weight(1f))
            if (unlocked) {
                Row(horizontalArrangement = Arrangement.spacedBy(3.dp)) {
                    repeat(3) { i ->
                        Text(
                            "★",
                            fontSize = 16.sp,
                            color = if (i < level.stars) TowerPulseTheme.Amber else Color.White.copy(alpha = 0.16f),
                        )
                    }
                }
            } else {
                Row(verticalAlignment = Alignment.CenterVertically) {
                    Text("🔒", fontSize = 12.sp)
                    Spacer(Modifier.width(6.dp))
                    Text(
                        stringResource(R.string.menu_locked),
                        color = TowerPulseTheme.MistDim,
                        style = TowerPulseTheme.Type.Eyebrow,
                        fontSize = 10.sp,
                    )
                }
            }
        }
    }
}

/** Lane tier accent: scout → industrial → core. */
private fun tierColor(id: Int): Color = when {
    id <= 3 -> TowerPulseTheme.Cyan
    id <= 8 -> TowerPulseTheme.Violet
    else -> TowerPulseTheme.Danger
}
