package com.example.ui.components

import androidx.compose.animation.animateColorAsState
import androidx.compose.animation.core.FastOutSlowInEasing
import androidx.compose.animation.core.RepeatMode
import androidx.compose.animation.core.animateFloat
import androidx.compose.animation.core.infiniteRepeatable
import androidx.compose.animation.core.rememberInfiniteTransition
import androidx.compose.animation.core.tween
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.gestures.detectDragGestures
import androidx.compose.foundation.horizontalScroll
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.ExperimentalLayoutApi
import androidx.compose.foundation.layout.FlowRow
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.aspectRatio
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.heightIn
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.rounded.AutoAwesome
import androidx.compose.material.icons.rounded.Bolt
import androidx.compose.material.icons.rounded.Explore
import androidx.compose.material.icons.rounded.TouchApp
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableFloatStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.BlendMode
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.ColorFilter
import androidx.compose.ui.graphics.graphicsLayer
import androidx.compose.ui.input.pointer.pointerInput
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.semantics.Role
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.R
import com.example.data.CatalogData
import com.example.model.FlavorColorTheme
import com.example.model.UserRegion
import com.example.ui.theme.HotMagenta
import com.example.ui.theme.LuxuryGold
import com.example.ui.theme.MistMuted
import com.example.ui.theme.MistSecondary
import com.example.ui.theme.NeonViolet
import com.example.ui.theme.ObsidianBorder
import com.example.ui.theme.ObsidianGlass
import com.example.ui.theme.ObsidianVoid
import com.example.ui.theme.PureMist

@OptIn(ExperimentalLayoutApi::class)
@Composable
fun HeroSection(
    region: UserRegion,
    activeTheme: FlavorColorTheme,
    onSelectFlavorTheme: (FlavorColorTheme) -> Unit,
    onExploreFlavors: () -> Unit,
    onOpenVapes: () -> Unit,
    onBuildSetup: () -> Unit,
    modifier: Modifier = Modifier
) {
    var dragTiltX by remember { mutableFloatStateOf(0f) }
    var dragTiltY by remember { mutableFloatStateOf(0f) }

    val animPrimary by animateColorAsState(
        targetValue = activeTheme.primary,
        animationSpec = tween(550, easing = FastOutSlowInEasing),
        label = "hero_primary"
    )
    val animSecondary by animateColorAsState(
        targetValue = activeTheme.secondary,
        animationSpec = tween(550, easing = FastOutSlowInEasing),
        label = "hero_secondary"
    )

    val infiniteTransition = rememberInfiniteTransition(label = "hero_float")
    val floatOffsetY by infiniteTransition.animateFloat(
        initialValue = -5f,
        targetValue = 5f,
        animationSpec = infiniteRepeatable(
            animation = tween(durationMillis = 3600, easing = FastOutSlowInEasing),
            repeatMode = RepeatMode.Reverse
        ),
        label = "floatY"
    )

    Column(
        modifier = modifier
            .fillMaxWidth()
            .padding(horizontal = 16.dp, vertical = 12.dp),
        verticalArrangement = Arrangement.spacedBy(14.dp)
    ) {
        // Edition Status Row
        Row(
            modifier = Modifier.fillMaxWidth(),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.SpaceBetween
        ) {
            EditionPill(
                text = stringResource(R.string.brand_edition_badge),
                accentColor = animPrimary
            )
            EditionPill(
                text = if (region == UserRegion.INDIA) "PECA COMPLIANT" else "GLOBAL EDITION",
                accentColor = if (region == UserRegion.INDIA) LuxuryGold else HotMagenta
            )
        }

        // Interactive 3D Hero Showcase Card (color shifts smoothly with active flavor!)
        Box(
            modifier = Modifier
                .fillMaxWidth()
                .aspectRatio(16f / 10f)
                .graphicsLayer {
                    rotationX = dragTiltX.coerceIn(-10f, 10f)
                    rotationY = dragTiltY.coerceIn(-12f, 12f)
                    cameraDistance = 14f * density
                    translationY = floatOffsetY
                }
                .pointerInput(Unit) {
                    detectDragGestures(
                        onDragEnd = {
                            dragTiltX = 0f
                            dragTiltY = 0f
                        },
                        onDragCancel = {
                            dragTiltX = 0f
                            dragTiltY = 0f
                        }
                    ) { _, dragAmount ->
                        dragTiltY += dragAmount.x * 0.08f
                        dragTiltX -= dragAmount.y * 0.08f
                    }
                }
                .clip(RoundedCornerShape(26.dp))
                .border(1.4.dp, flavorBorderBrush(animPrimary, animSecondary), RoundedCornerShape(26.dp))
                .background(ObsidianVoid)
        ) {
            Image(
                painter = painterResource(id = R.drawable.img_hero_hookah),
                contentDescription = "Puffy Smoke Trails luxury hookah illuminated in ${activeTheme.name} flavor glow",
                contentScale = ContentScale.Crop,
                colorFilter = ColorFilter.tint(animPrimary.copy(alpha = 0.24f), BlendMode.Softlight),
                modifier = Modifier.fillMaxSize()
            )
            // Dynamic color atmospheric gradient wash
            Box(
                modifier = Modifier
                    .fillMaxSize()
                    .background(
                        Brush.radialGradient(
                            colors = listOf(
                                animPrimary.copy(alpha = 0.30f),
                                animSecondary.copy(alpha = 0.14f),
                                Color.Transparent
                            )
                        )
                    )
            )
            Box(
                modifier = Modifier
                    .fillMaxSize()
                    .background(
                        Brush.horizontalGradient(
                            colors = listOf(
                                ObsidianVoid.copy(alpha = 0.90f),
                                ObsidianVoid.copy(alpha = 0.45f),
                                Color.Transparent
                            )
                        )
                    )
            )

            Column(
                modifier = Modifier
                    .align(Alignment.CenterStart)
                    .padding(20.dp)
                    .fillMaxWidth(0.70f),
                verticalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                Text(
                    text = stringResource(R.string.hero_headline),
                    style = MaterialTheme.typography.displayLarge.copy(
                        brush = Brush.horizontalGradient(listOf(animPrimary, animSecondary, PureMist)),
                        fontSize = 35.sp,
                        lineHeight = 37.sp
                    )
                )
                Text(
                    text = "Active aura: ${activeTheme.name} · ${if (region == UserRegion.INDIA) "Herbal & Hookahs" else "Hookahs, Shisha & Vapes"}",
                    style = MaterialTheme.typography.bodySmall.copy(
                        color = PureMist.copy(alpha = 0.90f),
                        fontSize = 11.5.sp,
                        lineHeight = 15.sp
                    )
                )
            }

            Row(
                modifier = Modifier
                    .align(Alignment.BottomEnd)
                    .padding(12.dp)
                    .clip(RoundedCornerShape(50))
                    .background(ObsidianVoid.copy(alpha = 0.68f))
                    .border(1.dp, animPrimary.copy(alpha = 0.5f), RoundedCornerShape(50))
                    .padding(horizontal = 8.dp, vertical = 4.dp),
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.spacedBy(4.dp)
            ) {
                Icon(
                    imageVector = Icons.Rounded.TouchApp,
                    contentDescription = "Drag to tilt",
                    tint = animPrimary,
                    modifier = Modifier.height(12.dp)
                )
                Text(
                    text = "TILT 3D",
                    style = MaterialTheme.typography.labelSmall.copy(
                        color = PureMist.copy(alpha = 0.88f),
                        fontSize = 9.sp
                    )
                )
            }
        }

        // Interactive Flavor Mood Color Selector — transforms the whole app's glow!
        Column(verticalArrangement = Arrangement.spacedBy(6.dp)) {
            Text(
                text = "TAP A FLAVOR TO SHIFT TRAIL COLOR",
                style = MaterialTheme.typography.labelSmall.copy(
                    color = MistMuted,
                    letterSpacing = 0.8.sp
                )
            )
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .horizontalScroll(rememberScrollState()),
                horizontalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                CatalogData.heroFlavorThemes.forEach { preset ->
                    val selected = preset.id == activeTheme.id
                    Row(
                        modifier = Modifier
                            .heightIn(min = 48.dp)
                            .clip(CircleShape)
                            .background(
                                if (selected) preset.primary.copy(alpha = 0.22f)
                                else Color(0x16FFFFFF)
                            )
                            .border(
                                width = if (selected) 1.5.dp else 1.dp,
                                color = if (selected) preset.primary else ObsidianBorder,
                                shape = CircleShape
                            )
                            .clickable(role = Role.RadioButton) { onSelectFlavorTheme(preset) }
                            .padding(horizontal = 12.dp)
                            .testTag("hero_theme_${preset.id}"),
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.spacedBy(6.dp)
                    ) {
                        Box(
                            modifier = Modifier
                                .size(12.dp)
                                .clip(CircleShape)
                                .background(
                                    Brush.linearGradient(listOf(preset.primary, preset.secondary))
                                )
                        )
                        Text(
                            text = preset.name,
                            style = MaterialTheme.typography.labelMedium.copy(
                                color = if (selected) preset.primary else MistSecondary,
                                fontWeight = if (selected) FontWeight.Bold else FontWeight.Medium
                            ),
                            maxLines = 1
                        )
                    }
                }
            }
        }

        Text(
            text = stringResource(R.string.hero_subheadline),
            style = MaterialTheme.typography.bodyLarge.copy(color = MistSecondary)
        )

        // Triple Quick Action CTAs
        FlowRow(
            horizontalArrangement = Arrangement.spacedBy(8.dp),
            verticalArrangement = Arrangement.spacedBy(8.dp),
            modifier = Modifier.fillMaxWidth()
        ) {
            HolographicPrimaryButton(
                text = "Flavors",
                leadingIcon = Icons.Rounded.Explore,
                primaryOverride = animPrimary,
                secondaryOverride = animSecondary,
                onClick = onExploreFlavors,
                modifier = Modifier.testTag("hero_explore_flavors_cta")
            )
            GlassSecondaryButton(
                text = "Vapes Lab",
                leadingIcon = Icons.Rounded.Bolt,
                accentOverride = HotMagenta,
                onClick = onOpenVapes,
                modifier = Modifier.testTag("hero_vapes_lab_cta")
            )
            GlassSecondaryButton(
                text = "Mixology",
                leadingIcon = Icons.Rounded.AutoAwesome,
                accentOverride = animPrimary,
                onClick = onBuildSetup,
                modifier = Modifier.testTag("hero_build_setup_cta")
            )
        }

        // Anniversary Milestone Stats Strip
        GlassCard(
            modifier = Modifier.fillMaxWidth(),
            cornerRadius = 20.dp,
            borderBrush = flavorBorderBrush(animPrimary, animSecondary),
            backgroundColor = ObsidianGlass
        ) {
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = 12.dp, vertical = 14.dp),
                horizontalArrangement = Arrangement.SpaceEvenly,
                verticalAlignment = Alignment.CenterVertically
            ) {
                MilestoneStat("8 YRS", "CRAFT", animPrimary)
                StatDivider()
                MilestoneStat("140+", "BLENDS", NeonViolet)
                StatDivider()
                MilestoneStat("6", "VAPES", HotMagenta)
                StatDivider()
                MilestoneStat("24K+", "MEMBERS", LuxuryGold)
            }
        }
    }
}

@Composable
private fun MilestoneStat(value: String, label: String, color: Color) {
    Column(horizontalAlignment = Alignment.CenterHorizontally) {
        Text(
            text = value,
            style = MaterialTheme.typography.headlineMedium.copy(
                color = color,
                fontSize = 17.sp,
                fontWeight = FontWeight.Bold
            )
        )
        Text(
            text = label,
            style = MaterialTheme.typography.labelSmall.copy(
                color = MistMuted,
                fontSize = 9.sp,
                letterSpacing = 0.8.sp
            )
        )
    }
}

@Composable
private fun StatDivider() {
    Box(
        modifier = Modifier
            .width(1.dp)
            .height(26.dp)
            .background(ObsidianBorder)
    )
}
