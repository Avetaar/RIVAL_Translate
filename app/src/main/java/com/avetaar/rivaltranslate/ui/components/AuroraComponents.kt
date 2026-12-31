// © Rival — Avetaar | Developer: Avetaar | Telegram: @Avetaar | Team-Rights: Rival
// Official Channel: https://t.me/RivalStudio
package com.avetaar.rivaltranslate.ui.components

import androidx.activity.compose.BackHandler
import androidx.compose.animation.AnimatedVisibility
import androidx.compose.animation.core.tween
import androidx.compose.animation.fadeIn
import androidx.compose.animation.fadeOut
import androidx.compose.animation.slideInVertically
import androidx.compose.animation.slideOutVertically
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.interaction.MutableInteractionSource
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.BoxScope
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.ColumnScope
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.RowScope
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.navigationBarsPadding
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.outlined.Apps
import androidx.compose.material.icons.outlined.Close
import androidx.compose.material.icons.outlined.History
import androidx.compose.material.icons.outlined.Language
import androidx.compose.material.icons.outlined.Settings
import androidx.compose.material.icons.outlined.Translate
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.drawBehind
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.Shape
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import com.avetaar.rivaltranslate.RivalTab
import com.avetaar.rivaltranslate.ui.theme.LocalAuroraColors
import com.avetaar.rivaltranslate.ui.rivalStrings

@Composable
fun AuroraBackdrop(content: @Composable BoxScope.() -> Unit) {
    val colors = LocalAuroraColors.current
    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(Brush.verticalGradient(listOf(colors.backgroundTop, colors.backgroundBottom)))
            .drawBehind {
                val radius = size.width * 0.95f
                val center = Offset(size.width * 0.88f, size.height * 0.02f)
                drawCircle(
                    brush = Brush.radialGradient(
                        colors = listOf(
                            colors.glow.copy(alpha = if (colors.isDark) 0.18f else 0.09f),
                            Color.Transparent,
                        ),
                        center = center,
                        radius = radius,
                    ),
                    radius = radius,
                    center = center,
                )
                val lowerCenter = Offset(size.width * 0.1f, size.height * 0.92f)
                val lowerRadius = size.width * 0.7f
                drawCircle(
                    brush = Brush.radialGradient(
                        colors = listOf(
                            colors.glow.copy(alpha = if (colors.isDark) 0.07f else 0.05f),
                            Color.Transparent,
                        ),
                        center = lowerCenter,
                        radius = lowerRadius,
                    ),
                    radius = lowerRadius,
                    center = lowerCenter,
                )
            },
        content = content,
    )
}

@Composable
fun GlassCard(
    modifier: Modifier = Modifier,
    shape: Shape = RoundedCornerShape(24.dp),
    contentPadding: PaddingValues = PaddingValues(18.dp),
    content: @Composable ColumnScope.() -> Unit,
) {
    val colors = LocalAuroraColors.current
    Column(
        modifier = modifier
            .clip(shape)
            .background(colors.glass)
            .border(
                width = 1.dp,
                brush = Brush.verticalGradient(
                    listOf(colors.glassBorder, colors.glassBorder.copy(alpha = 0.18f))
                ),
                shape = shape,
            )
            .padding(contentPadding),
        content = content,
    )
}

@Composable
fun AuroraPrimaryButton(
    text: String,
    onClick: () -> Unit,
    modifier: Modifier = Modifier,
    icon: ImageVector? = null,
    enabled: Boolean = true,
) {
    val colors = LocalAuroraColors.current
    val background = if (enabled) {
        Brush.horizontalGradient(listOf(colors.accent, colors.accentDeep))
    } else {
        Brush.horizontalGradient(listOf(colors.textTertiary.copy(alpha = 0.4f), colors.textTertiary.copy(alpha = 0.4f)))
    }
    Box(
        modifier = modifier
            .height(52.dp)
            .clip(CircleShape)
            .background(background)
            .clickable(enabled = enabled, onClick = onClick)
            .padding(horizontal = 22.dp),
        contentAlignment = Alignment.Center,
    ) {
        Row(verticalAlignment = Alignment.CenterVertically, horizontalArrangement = Arrangement.Center) {
            if (icon != null) {
                Icon(icon, contentDescription = null, tint = colors.onAccent, modifier = Modifier.size(20.dp))
                Spacer(Modifier.width(8.dp))
            }
            Text(text, color = colors.onAccent, style = MaterialTheme.typography.labelLarge)
        }
    }
}

@Composable
fun AuroraPillButton(
    text: String,
    onClick: () -> Unit,
    modifier: Modifier = Modifier,
    icon: ImageVector? = null,
    enabled: Boolean = true,
) {
    val colors = LocalAuroraColors.current
    val tint = if (enabled) colors.accent else colors.textTertiary
    Row(
        modifier = modifier
            .height(38.dp)
            .clip(CircleShape)
            .border(1.dp, tint.copy(alpha = 0.7f), CircleShape)
            .clickable(enabled = enabled, onClick = onClick)
            .padding(horizontal = 14.dp),
        verticalAlignment = Alignment.CenterVertically,
    ) {
        if (icon != null) {
            Icon(icon, contentDescription = null, tint = tint, modifier = Modifier.size(17.dp))
            Spacer(Modifier.width(6.dp))
        }
        Text(text, color = tint, style = MaterialTheme.typography.labelMedium)
    }
}

@Composable
fun AuroraCapsule(
    text: String,
    selected: Boolean,
    onClick: () -> Unit,
    modifier: Modifier = Modifier,
    textStyle: TextStyle = MaterialTheme.typography.labelLarge,
) {
    val colors = LocalAuroraColors.current
    val shape = CircleShape
    val background = when {
        selected && colors.isDark -> Brush.horizontalGradient(listOf(colors.accent, colors.accentDeep))
        selected -> Brush.horizontalGradient(listOf(colors.accentPale, colors.accentPale))
        else -> Brush.horizontalGradient(listOf(colors.glass, colors.glass))
    }
    val contentColor = when {
        selected && colors.isDark -> colors.onAccent
        selected -> colors.textPrimary
        else -> colors.textSecondary
    }
    Box(
        modifier = modifier
            .height(46.dp)
            .clip(shape)
            .background(background)
            .border(1.dp, if (selected) colors.accent.copy(alpha = 0.5f) else colors.glassBorder, shape)
            .clickable(onClick = onClick)
            .padding(horizontal = 14.dp),
        contentAlignment = Alignment.Center,
    ) {
        Text(
            text = text,
            color = contentColor,
            style = textStyle,
            maxLines = 1,
            overflow = TextOverflow.Ellipsis,
        )
    }
}

@Composable
fun AuroraBottomBar(
    selected: RivalTab,
    onSelect: (RivalTab) -> Unit,
    modifier: Modifier = Modifier,
) {
    val colors = LocalAuroraColors.current
    val shape = CircleShape
    Row(
        modifier = modifier
            .clip(shape)
            .background(colors.glassStrong)
            .border(1.dp, colors.glassBorder, shape)
            .padding(6.dp),
        verticalAlignment = Alignment.CenterVertically,
    ) {
        RivalTab.values().forEach { tab ->
            val active = tab == selected
            BottomBarItem(tab = tab, active = active, onClick = { onSelect(tab) })
        }
    }
}

@Composable
private fun BottomBarItem(tab: RivalTab, active: Boolean, onClick: () -> Unit) {
    val colors = LocalAuroraColors.current
    val label = when (tab) {
        RivalTab.Translate -> rivalStrings().TAB_TRANSLATE
        RivalTab.Languages -> rivalStrings().TAB_LANGUAGES
        RivalTab.History -> rivalStrings().TAB_HISTORY
        RivalTab.Tools -> rivalStrings().TAB_TOOLS
    }
    val icon: ImageVector = when (tab) {
        RivalTab.Translate -> Icons.Outlined.Translate
        RivalTab.Languages -> Icons.Outlined.Language
        RivalTab.History -> Icons.Outlined.History
        RivalTab.Tools -> Icons.Outlined.Apps
    }
    val contentColor = if (active) colors.onAccent else colors.textSecondary
    Row(
        modifier = Modifier
            .clip(CircleShape)
            .then(
                if (active) {
                    Modifier.background(Brush.horizontalGradient(listOf(colors.accent, colors.accentDeep)))
                } else {
                    Modifier
                }
            )
            .clickable(onClick = onClick)
            .padding(horizontal = 16.dp, vertical = 11.dp),
        verticalAlignment = Alignment.CenterVertically,
    ) {
        Icon(icon, contentDescription = label, tint = contentColor, modifier = Modifier.size(21.dp))
        if (active) {
            Spacer(Modifier.width(6.dp))
            Text(label, color = contentColor, style = MaterialTheme.typography.labelMedium)
        }
    }
}

@Composable
fun AuroraTopBar(
    title: String,
    subtitle: String,
    onSettings: () -> Unit,
    modifier: Modifier = Modifier,
    leading: (@Composable () -> Unit)? = null,
) {
    val colors = LocalAuroraColors.current
    Row(
        modifier = modifier
            .fillMaxWidth()
            .padding(horizontal = 18.dp, vertical = 8.dp),
        verticalAlignment = Alignment.CenterVertically,
    ) {
        if (leading != null) {
            leading()
            Spacer(Modifier.width(10.dp))
        }
        Column(Modifier.weight(1f)) {
            Text(title, style = MaterialTheme.typography.titleLarge, color = colors.textPrimary, maxLines = 1)
            Text(
                subtitle,
                style = MaterialTheme.typography.bodySmall,
                color = colors.textTertiary,
                maxLines = 1,
                overflow = TextOverflow.Ellipsis,
            )
        }
        IconButton(onClick = onSettings) {
            Icon(
                imageVector = Icons.Outlined.Settings,
                contentDescription = rivalStrings().SETTINGS_TITLE,
                tint = colors.textSecondary,
            )
        }
    }
}

@Composable
fun AuroraSheet(
    visible: Boolean,
    onDismiss: () -> Unit,
    title: String,
    content: @Composable ColumnScope.() -> Unit,
) {
    val colors = LocalAuroraColors.current
    if (visible) {
        BackHandler(onBack = onDismiss)
    }
    AnimatedVisibility(
        visible = visible,
        enter = fadeIn(tween(180)) + slideInVertically(tween(260)) { height -> height / 4 },
        exit = fadeOut(tween(140)) + slideOutVertically(tween(220)) { height -> height / 4 },
    ) {
        Box(Modifier.fillMaxSize().background(colors.scrim), contentAlignment = Alignment.BottomCenter) {
            Box(
                Modifier
                    .fillMaxSize()
                    .clickable(
                        interactionSource = remember { MutableInteractionSource() },
                        indication = null,
                        onClick = onDismiss,
                    )
            )
            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .fillMaxHeight(0.88f)
                    .clip(RoundedCornerShape(topStart = 28.dp, topEnd = 28.dp))
                    .background(colors.backgroundTop)
                    .border(
                        width = 1.dp,
                        color = colors.glassBorder,
                        shape = RoundedCornerShape(topStart = 28.dp, topEnd = 28.dp),
                    )
                    .clickable(
                        interactionSource = remember { MutableInteractionSource() },
                        indication = null,
                        onClick = {},
                    )
                    .navigationBarsPadding()
                    .padding(top = 10.dp),
            ) {
                Box(
                    Modifier
                        .align(Alignment.CenterHorizontally)
                        .width(44.dp)
                        .height(4.dp)
                        .clip(CircleShape)
                        .background(colors.textTertiary.copy(alpha = 0.45f))
                )
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(horizontal = 18.dp, vertical = 8.dp),
                    verticalAlignment = Alignment.CenterVertically,
                ) {
                    Text(
                        text = title,
                        style = MaterialTheme.typography.titleLarge,
                        color = colors.textPrimary,
                        modifier = Modifier.weight(1f),
                    )
                    IconButton(onClick = onDismiss) {
                        Icon(Icons.Outlined.Close, contentDescription = rivalStrings().SETTINGS_TITLE, tint = colors.textSecondary)
                    }
                }
                Column(
                    modifier = Modifier
                        .fillMaxWidth()
                        .weight(1f)
                        .padding(horizontal = 18.dp),
                    content = content,
                )
            }
        }
    }
}
