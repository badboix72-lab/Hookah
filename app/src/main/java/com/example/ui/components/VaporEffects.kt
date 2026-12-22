package com.example.ui.components

import androidx.compose.animation.animateColorAsState
import androidx.compose.animation.core.FastOutSlowInEasing
import androidx.compose.animation.core.LinearEasing
import androidx.compose.animation.core.RepeatMode
import androidx.compose.animation.core.animateFloat
import androidx.compose.animation.core.animateFloatAsState
import androidx.compose.animation.core.infiniteRepeatable
import androidx.compose.animation.core.rememberInfiniteTransition
import androidx.compose.animation.core.tween
import androidx.compose.foundation.Canvas
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.BoxScope
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.heightIn
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.Path
import androidx.compose.ui.graphics.StrokeCap
import androidx.compose.ui.graphics.drawscope.Stroke
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.semantics.Role
import androidx.compose.ui.semantics.contentDescription
import androidx.compose.ui.semantics.semantics
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.model.AccentStyle
import com.example.model.FlavorColorTheme
import com.example.model.SensoryProfile
import com.example.ui.theme.ElectricCyan
import com.example.ui.theme.GoldBorderGradient
import com.example.ui.theme.HotMagenta
import com.example.ui.theme.IridescentBorderGradient
import com.example.ui.theme.LuxuryGold
import com.example.ui.theme.MistMuted
import com.example.ui.theme.MistSecondary
import com.example.ui.theme.NeonViolet
import com.example.ui.theme.ObsidianBorder
import com.example.ui.theme.ObsidianGlass
import com.example.ui.theme.ObsidianVoid
import com.example.ui.theme.PureMist
import kotlin.math.PI
import kotlin.math.sin

fun AccentStyle.color(): Color = when (this) {
    AccentStyle.GOLD -> LuxuryGold
    AccentStyle.CYAN -> ElectricCyan
    AccentStyle.VIOLET -> NeonViolet
    AccentStyle.MAGENTA -> HotMagenta
}

fun AccentStyle.borderBrush(): Brush = when (this) {
    AccentStyle.GOLD -> GoldBorderGradient
    else -> IridescentBorderGradient
}

@Composable
fun flavorGradientBrush(primary: Color, secondary: Color): Brush =
    Brush.horizontalGradient(listOf(primary, secondary))

@Composable
fun flavorBorderBrush(primary: Color, secondary: Color): Brush =
    Brush.linearGradient(
        listOf(
            primary.copy(alpha = 0.78f),
            secondary.copy(alpha = 0.50f),
            primary.copy(alpha = 0.42f)
        )
    )

@Composable
fun AnimatedVaporTrailsBackdrop(
    modifier: Modifier = Modifier,
    intensity: Float = 1f,
    primaryColor: Color = ElectricCyan,
    secondaryColor: Color = NeonViolet,
    tertiaryColor: Color = HotMagenta
) {
    val animPrimary by animateColorAsState(
        targetValue = primaryColor,
        animationSpec = tween(durationMillis = 650, easing = FastOutSlowInEasing),
        label = "vapor_primary"
    )
    val animSecondary by animateColorAsState(
        targetValue = secondaryColor,
        animationSpec = tween(durationMillis = 650, easing = FastOutSlowInEasing),
        label = "vapor_secondary"
    )
    val animTertiary by animateColorAsState(
        targetValue = tertiaryColor,
        animationSpec = tween(durationMillis = 650, easing = FastOutSlowInEasing),
        label = "vapor_tertiary"
    )

    val infiniteTransition = rememberInfiniteTransition(label = "vapor_trails")
    val phase by infiniteTransition.animateFloat(
        initialValue = 0f,
        targetValue = (2 * PI).toFloat(),
        animationSpec = infiniteRepeatable(
            animation = tween(durationMillis = 9500, easing = LinearEasing),
            repeatMode = RepeatMode.Restart
        ),
        label = "phase"
    )
    val pulse by infiniteTransition.animateFloat(
        initialValue = 0.76f,
        targetValue = 1.0f,
        animationSpec = infiniteRepeatable(
            animation = tween(durationMillis = 4200, easing = FastOutSlowInEasing),
            repeatMode = RepeatMode.Reverse
        ),
        label = "pulse"
    )

    // Reusable path avoids per-frame allocations for smooth 60/120fps scrolling
    val reusablePath = remember { Path() }

    Canvas(modifier = modifier) {
        val w = size.width
        val h = size.height

        drawCircle(
            brush = Brush.radialGradient(
                colors = listOf(
                    animPrimary.copy(alpha = 0.25f * pulse * intensity),
                    Color.Transparent
                ),
                center = Offset(w * 0.18f, h * 0.28f),
                radius = w * 0.70f
            ),
            radius = w * 0.70f,
            center = Offset(w * 0.18f, h * 0.28f)
        )
        drawCircle(
            brush = Brush.radialGradient(
                colors = listOf(
                    animSecondary.copy(alpha = 0.26f * pulse * intensity),
                    Color.Transparent
                ),
                center = Offset(w * 0.85f, h * 0.35f),
                radius = w * 0.62f
            ),
            radius = w * 0.62f,
            center = Offset(w * 0.85f, h * 0.35f)
        )
        drawCircle(
            brush = Brush.radialGradient(
                colors = listOf(
                    animTertiary.copy(alpha = 0.18f * pulse * intensity),
                    Color.Transparent
                ),
                center = Offset(w * 0.55f, h * 0.78f),
                radius = w * 0.55f
            ),
            radius = w * 0.55f,
            center = Offset(w * 0.55f, h * 0.78f)
        )

        val trailConfigs = listOf(
            Triple(0.26f, animPrimary, 0f),
            Triple(0.45f, animSecondary, 1.7f),
            Triple(0.64f, animTertiary, 3.1f)
        )
        trailConfigs.forEach { (yFrac, color, offset) ->
            reusablePath.reset()
            val startY = h * yFrac
            reusablePath.moveTo(-20f, startY)
            val steps = 22
            for (i in 1..steps) {
                val t = i.toFloat() / steps
                val x = t * (w + 40f) - 20f
                val wave = sin((t * 2.5f * PI + phase + offset).toDouble()).toFloat()
                val amp = h * 0.08f
                reusablePath.lineTo(x, startY + wave * amp)
            }
            drawPath(
                path = reusablePath,
                brush = Brush.horizontalGradient(
                    colors = listOf(
                        Color.Transparent,
                        color.copy(alpha = 0.20f * intensity),
                        color.copy(alpha = 0.08f * intensity),
                        Color.Transparent
                    )
                ),
                style = Stroke(width = 46f, cap = StrokeCap.Round)
            )
            drawPath(
                path = reusablePath,
                brush = Brush.horizontalGradient(
                    colors = listOf(
                        Color.Transparent,
                        color.copy(alpha = 0.44f * intensity),
                        Color.Transparent
                    )
                ),
                style = Stroke(width = 2.8f, cap = StrokeCap.Round)
            )
        }

        for (i in 0..9) {
            val fx = ((i * 0.13f + phase / (2 * PI).toFloat()) % 1f) * w
            val fy = h * (0.14f + (i % 5) * 0.16f) + sin(phase + i.toFloat()) * 14f
            val moteColor = when (i % 3) {
                0 -> animPrimary
                1 -> animSecondary
                else -> animTertiary
            }
            drawCircle(
                color = moteColor.copy(alpha = 0.48f * intensity),
                radius = if (i % 2 == 0) 3.5f else 2.2f,
                center = Offset(fx, fy)
            )
        }
    }
}

@Composable
fun GlassCard(
    modifier: Modifier = Modifier,
    cornerRadius: Dp = 20.dp,
    borderBrush: Brush? = null,
    backgroundColor: Color = ObsidianGlass,
    content: @Composable BoxScope.() -> Unit
) {
    val shape = RoundedCornerShape(cornerRadius)
    Box(
        modifier = modifier
            .clip(shape)
            .background(backgroundColor)
            .then(
                if (borderBrush != null) {
                    Modifier.border(width = 1.1.dp, brush = borderBrush, shape = shape)
                } else {
                    Modifier.border(width = 1.dp, color = ObsidianBorder, shape = shape)
                }
            ),
        content = content
    )
}

@Composable
fun HolographicPrimaryButton(
    text: String,
    onClick: () -> Unit,
    modifier: Modifier = Modifier,
    leadingIcon: ImageVector? = null,
    isGold: Boolean = false,
    primaryOverride: Color? = null,
    secondaryOverride: Color? = null
) {
    val shape = RoundedCornerShape(50)
    val bgBrush = when {
        primaryOverride != null && secondaryOverride != null -> {
            Brush.horizontalGradient(listOf(primaryOverride, secondaryOverride))
        }
        isGold -> {
            Brush.horizontalGradient(listOf(LuxuryGold, Color(0xFFFB8500)))
        }
        else -> {
            Brush.horizontalGradient(listOf(ElectricCyan, NeonViolet, HotMagenta))
        }
    }
    Row(
        modifier = modifier
            .heightIn(min = 48.dp)
            .clip(shape)
            .background(bgBrush)
            .clickable(role = Role.Button, onClick = onClick)
            .padding(horizontal = 20.dp, vertical = 12.dp),
        horizontalArrangement = Arrangement.Center,
        verticalAlignment = Alignment.CenterVertically
    ) {
        if (leadingIcon != null) {
            Icon(
                imageVector = leadingIcon,
                contentDescription = null,
                tint = ObsidianVoid,
                modifier = Modifier.size(18.dp)
            )
            Spacer(Modifier.width(8.dp))
        }
        Text(
            text = text.uppercase(),
            style = MaterialTheme.typography.labelLarge.copy(
                color = ObsidianVoid,
                fontWeight = FontWeight.Bold,
                letterSpacing = 0.7.sp
            ),
            maxLines = 1
        )
    }
}

@Composable
fun GlassSecondaryButton(
    text: String,
    onClick: () -> Unit,
    modifier: Modifier = Modifier,
    leadingIcon: ImageVector? = null,
    accentOverride: Color? = null
) {
    val shape = RoundedCornerShape(50)
    val border = if (accentOverride != null) {
        Brush.horizontalGradient(listOf(accentOverride.copy(alpha = 0.8f), accentOverride.copy(alpha = 0.4f)))
    } else {
        IridescentBorderGradient
    }
    Row(
        modifier = modifier
            .heightIn(min = 48.dp)
            .clip(shape)
            .background(Color(0x88121622))
            .border(1.dp, border, shape)
            .clickable(role = Role.Button, onClick = onClick)
            .padding(horizontal = 18.dp, vertical = 12.dp),
        horizontalArrangement = Arrangement.Center,
        verticalAlignment = Alignment.CenterVertically
    ) {
        if (leadingIcon != null) {
            Icon(
                imageVector = leadingIcon,
                contentDescription = null,
                tint = accentOverride ?: PureMist,
                modifier = Modifier.size(18.dp)
            )
            Spacer(Modifier.width(8.dp))
        }
        Text(
            text = text.uppercase(),
            style = MaterialTheme.typography.labelLarge.copy(
                color = PureMist,
                letterSpacing = 0.6.sp
            ),
            maxLines = 1
        )
    }
}

@Composable
fun ColorSwatchRow(
    swatches: List<FlavorColorTheme>,
    selectedId: String?,
    onSelect: (FlavorColorTheme) -> Unit,
    modifier: Modifier = Modifier
) {
    Row(
        modifier = modifier,
        verticalAlignment = Alignment.CenterVertically,
        horizontalArrangement = Arrangement.spacedBy(4.dp)
    ) {
        swatches.forEach { swatch ->
            val selected = swatch.id == selectedId
            // Full 48dp minimum touch target around crisp visual dot
            Box(
                modifier = Modifier
                    .size(48.dp)
                    .clip(CircleShape)
                    .clickable(role = Role.RadioButton) { onSelect(swatch) }
                    .semantics { contentDescription = "Select ${swatch.name} color finish" },
                contentAlignment = Alignment.Center
            ) {
                Box(
                    modifier = Modifier
                        .size(if (selected) 26.dp else 20.dp)
                        .clip(CircleShape)
                        .border(
                            width = if (selected) 2.dp else 1.dp,
                            color = if (selected) PureMist else ObsidianBorder,
                            shape = CircleShape
                        )
                        .padding(if (selected) 3.dp else 0.dp)
                        .clip(CircleShape)
                        .background(
                            Brush.linearGradient(listOf(swatch.primary, swatch.secondary))
                        )
                )
            }
        }
    }
}

@Composable
fun SensoryVisualizer(
    sensory: SensoryProfile,
    modifier: Modifier = Modifier,
    compact: Boolean = false,
    accentPrimary: Color = ElectricCyan,
    accentSecondary: Color = HotMagenta
) {
    Column(
        modifier = modifier.fillMaxWidth(),
        verticalArrangement = Arrangement.spacedBy(if (compact) 5.dp else 8.dp)
    ) {
        SensoryBarRow(
            label = "COOLING / ICE",
            value = sensory.coolingIce,
            color = accentPrimary,
            compact = compact
        )
        SensoryBarRow(
            label = "SWEETNESS",
            value = sensory.sweetness,
            color = accentSecondary,
            compact = compact
        )
        SensoryBarRow(
            label = "CLOUD DENSITY",
            value = sensory.cloudDensity,
            color = NeonViolet,
            compact = compact
        )
        SensoryBarRow(
            label = "THROAT HIT",
            value = sensory.throatHit,
            color = LuxuryGold,
            compact = compact
        )
    }
}

@Composable
private fun SensoryBarRow(
    label: String,
    value: Int,
    color: Color,
    compact: Boolean
) {
    val animatedFill by animateFloatAsState(
        targetValue = (value.coerceIn(0, 100) / 100f),
        animationSpec = tween(durationMillis = 480, easing = FastOutSlowInEasing),
        label = "sensory_bar"
    )
    Row(
        modifier = Modifier.fillMaxWidth(),
        verticalAlignment = Alignment.CenterVertically,
        horizontalArrangement = Arrangement.spacedBy(8.dp)
    ) {
        Text(
            text = label,
            style = MaterialTheme.typography.labelSmall.copy(
                color = if (compact) MistMuted else MistSecondary,
                fontSize = if (compact) 9.sp else 10.sp
            ),
            modifier = Modifier.width(if (compact) 84.dp else 98.dp),
            maxLines = 1
        )
        Box(
            modifier = Modifier
                .weight(1f)
                .height(if (compact) 5.dp else 6.dp)
                .clip(CircleShape)
                .background(Color(0x28FFFFFF))
        ) {
            Box(
                modifier = Modifier
                    .fillMaxWidth(animatedFill)
                    .height(if (compact) 5.dp else 6.dp)
                    .clip(CircleShape)
                    .background(
                        Brush.horizontalGradient(
                            colors = listOf(color.copy(alpha = 0.7f), color)
                        )
                    )
            )
        }
        Text(
            text = "$value",
            style = MaterialTheme.typography.labelSmall.copy(
                color = color,
                fontWeight = FontWeight.Bold,
                fontSize = if (compact) 9.sp else 10.sp
            ),
            modifier = Modifier.width(24.dp),
            maxLines = 1
        )
    }
}

@Composable
fun EditionPill(
    text: String,
    accentColor: Color = ElectricCyan,
    modifier: Modifier = Modifier
) {
    Row(
        modifier = modifier
            .clip(CircleShape)
            .background(accentColor.copy(alpha = 0.16f))
            .border(1.dp, accentColor.copy(alpha = 0.5f), CircleShape)
            .padding(horizontal = 10.dp, vertical = 4.dp),
        verticalAlignment = Alignment.CenterVertically,
        horizontalArrangement = Arrangement.spacedBy(6.dp)
    ) {
        Box(
            modifier = Modifier
                .size(6.dp)
                .clip(CircleShape)
                .background(accentColor)
        )
        Text(
            text = text.uppercase(),
            style = MaterialTheme.typography.labelSmall.copy(
                color = accentColor,
                fontWeight = FontWeight.Bold,
                letterSpacing = 0.7.sp
            ),
            maxLines = 1
        )
    }
}
