package com.example.ui.components

import androidx.compose.animation.AnimatedContent
import androidx.compose.animation.fadeIn
import androidx.compose.animation.fadeOut
import androidx.compose.animation.togetherWith
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.horizontalScroll
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.ExperimentalLayoutApi
import androidx.compose.foundation.layout.FlowRow
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.heightIn
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.rounded.AddShoppingCart
import androidx.compose.material.icons.rounded.AutoAwesome
import androidx.compose.material.icons.rounded.LocalFireDepartment
import androidx.compose.material.icons.rounded.Shield
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.semantics.Role
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.R
import com.example.model.IntlCurrency
import com.example.model.MixologyIntensity
import com.example.model.MixologyMood
import com.example.model.MixologyRecommendation
import com.example.model.SessionStyle
import com.example.model.UserRegion
import com.example.model.formatPrice
import com.example.ui.theme.ElectricCyan
import com.example.ui.theme.HolographicHorizontalGradient
import com.example.ui.theme.HotMagenta
import com.example.ui.theme.IridescentBorderGradient
import com.example.ui.theme.LuxuryGold
import com.example.ui.theme.MistMuted
import com.example.ui.theme.MistSecondary
import com.example.ui.theme.NeonViolet
import com.example.ui.theme.ObsidianBorder
import com.example.ui.theme.ObsidianGlass
import com.example.ui.theme.ObsidianGlassStrong
import com.example.ui.theme.PureMist

@OptIn(ExperimentalLayoutApi::class)
@Composable
fun MixologyConciergeSection(
    region: UserRegion,
    currency: IntlCurrency,
    selectedMood: MixologyMood,
    selectedIntensity: MixologyIntensity,
    selectedStyle: SessionStyle,
    recommendation: MixologyRecommendation,
    onSelectMood: (MixologyMood) -> Unit,
    onSelectIntensity: (MixologyIntensity) -> Unit,
    onSelectStyle: (SessionStyle) -> Unit,
    onAddPairing: (MixologyRecommendation) -> Unit,
    modifier: Modifier = Modifier
) {
    Column(
        modifier = modifier
            .fillMaxWidth()
            .padding(horizontal = 16.dp, vertical = 14.dp),
        verticalArrangement = Arrangement.spacedBy(14.dp)
    ) {
        Column {
            EditionPill(
                text = "INTERACTIVE PAIRING ENGINE",
                accentColor = NeonViolet
            )
            Spacer(Modifier.height(8.dp))
            Text(
                text = stringResource(R.string.mixology_section_title),
                style = MaterialTheme.typography.displayMedium.copy(
                    brush = HolographicHorizontalGradient
                )
            )
            Spacer(Modifier.height(6.dp))
            Text(
                text = stringResource(R.string.mixology_section_subtitle),
                style = MaterialTheme.typography.bodyMedium
            )
        }

        // Control Glass Card
        GlassCard(
            modifier = Modifier.fillMaxWidth(),
            cornerRadius = 24.dp,
            borderBrush = IridescentBorderGradient,
            backgroundColor = ObsidianGlass
        ) {
            Column(
                modifier = Modifier.padding(16.dp),
                verticalArrangement = Arrangement.spacedBy(14.dp)
            ) {
                Text(
                    text = "1 · PICK YOUR MOOD",
                    style = MaterialTheme.typography.labelSmall.copy(
                        color = ElectricCyan,
                        letterSpacing = 0.9.sp
                    )
                )
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .horizontalScroll(rememberScrollState()),
                    horizontalArrangement = Arrangement.spacedBy(8.dp)
                ) {
                    MixologyMood.entries.forEach { mood ->
                        val active = mood == selectedMood
                        Column(
                            modifier = Modifier
                                .heightIn(min = 56.dp)
                                .clip(RoundedCornerShape(16.dp))
                                .background(
                                    if (active) ElectricCyan.copy(alpha = 0.18f)
                                    else Color(0x16FFFFFF)
                                )
                                .border(
                                    if (active) 1.5.dp else 1.dp,
                                    if (active) ElectricCyan else ObsidianBorder,
                                    RoundedCornerShape(16.dp)
                                )
                                .clickable(role = Role.RadioButton) { onSelectMood(mood) }
                                .padding(horizontal = 14.dp, vertical = 10.dp)
                                .testTag("mood_chip_${mood.name.lowercase()}"),
                            verticalArrangement = Arrangement.Center
                        ) {
                            Text(
                                text = mood.label,
                                style = MaterialTheme.typography.labelMedium.copy(
                                    color = if (active) ElectricCyan else PureMist,
                                    fontWeight = FontWeight.Bold
                                ),
                                maxLines = 1
                            )
                            Text(
                                text = mood.subtitle,
                                style = MaterialTheme.typography.bodySmall.copy(fontSize = 10.sp),
                                maxLines = 1
                            )
                        }
                    }
                }

                // Intensity & Session Style toggles
                FlowRow(
                    horizontalArrangement = Arrangement.spacedBy(10.dp),
                    verticalArrangement = Arrangement.spacedBy(10.dp),
                    modifier = Modifier.fillMaxWidth()
                ) {
                    Column(verticalArrangement = Arrangement.spacedBy(6.dp)) {
                        Text(
                            text = "2 · INTENSITY",
                            style = MaterialTheme.typography.labelSmall.copy(
                                color = HotMagenta,
                                letterSpacing = 0.9.sp
                            )
                        )
                        Row(horizontalArrangement = Arrangement.spacedBy(6.dp)) {
                            MixologyIntensity.entries.forEach { intensity ->
                                val active = intensity == selectedIntensity
                                Box(
                                    modifier = Modifier
                                        .heightIn(min = 48.dp)
                                        .clip(CircleShape)
                                        .background(
                                            if (active) HotMagenta.copy(alpha = 0.2f)
                                            else Color(0x16FFFFFF)
                                        )
                                        .border(
                                            1.dp,
                                            if (active) HotMagenta else ObsidianBorder,
                                            CircleShape
                                        )
                                        .clickable(role = Role.RadioButton) { onSelectIntensity(intensity) }
                                        .padding(horizontal = 14.dp),
                                    contentAlignment = Alignment.Center
                                ) {
                                    Text(
                                        text = intensity.label,
                                        style = MaterialTheme.typography.labelSmall.copy(
                                            color = if (active) HotMagenta else MistSecondary,
                                            fontWeight = FontWeight.Bold
                                        )
                                    )
                                }
                            }
                        }
                    }

                    Column(verticalArrangement = Arrangement.spacedBy(6.dp)) {
                        Text(
                            text = "3 · SESSION STYLE",
                            style = MaterialTheme.typography.labelSmall.copy(
                                color = LuxuryGold,
                                letterSpacing = 0.9.sp
                            )
                        )
                        Row(horizontalArrangement = Arrangement.spacedBy(6.dp)) {
                            SessionStyle.entries.forEach { style ->
                                val active = style == selectedStyle
                                Box(
                                    modifier = Modifier
                                        .heightIn(min = 48.dp)
                                        .clip(CircleShape)
                                        .background(
                                            if (active) LuxuryGold.copy(alpha = 0.2f)
                                            else Color(0x16FFFFFF)
                                        )
                                        .border(
                                            1.dp,
                                            if (active) LuxuryGold else ObsidianBorder,
                                            CircleShape
                                        )
                                        .clickable(role = Role.RadioButton) { onSelectStyle(style) }
                                        .padding(horizontal = 14.dp),
                                    contentAlignment = Alignment.Center
                                ) {
                                    Text(
                                        text = style.label,
                                        style = MaterialTheme.typography.labelSmall.copy(
                                            color = if (active) LuxuryGold else MistSecondary,
                                            fontWeight = FontWeight.Bold
                                        )
                                    )
                                }
                            }
                        }
                    }
                }
            }
        }

        // Dynamic Recommended Output Card — recolors live with the recommended blend!
        AnimatedContent(
            targetState = recommendation,
            transitionSpec = { fadeIn() togetherWith fadeOut() },
            label = "mixology_output"
        ) { rec ->
            GlassCard(
                modifier = Modifier.fillMaxWidth(),
                cornerRadius = 24.dp,
                borderBrush = flavorBorderBrush(rec.themePrimary, rec.themeSecondary),
                backgroundColor = ObsidianGlassStrong
            ) {
                Column(
                    modifier = Modifier.padding(18.dp),
                    verticalArrangement = Arrangement.spacedBy(12.dp)
                ) {
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.SpaceBetween
                    ) {
                        Row(
                            verticalAlignment = Alignment.CenterVertically,
                            horizontalArrangement = Arrangement.spacedBy(6.dp)
                        ) {
                            Icon(
                                imageVector = Icons.Rounded.AutoAwesome,
                                contentDescription = "Recommended mix",
                                tint = rec.themePrimary,
                                modifier = Modifier.size(18.dp)
                            )
                            Text(
                                text = "CUSTOM RECIPE",
                                style = MaterialTheme.typography.labelSmall.copy(
                                    color = rec.themePrimary,
                                    fontWeight = FontWeight.Bold
                                )
                            )
                        }
                        if (region == UserRegion.INDIA) {
                            Row(
                                verticalAlignment = Alignment.CenterVertically,
                                horizontalArrangement = Arrangement.spacedBy(4.dp)
                            ) {
                                Icon(
                                    imageVector = Icons.Rounded.Shield,
                                    contentDescription = "Herbal only",
                                    tint = LuxuryGold,
                                    modifier = Modifier.size(13.dp)
                                )
                                Text(
                                    text = "HERBAL ONLY",
                                    style = MaterialTheme.typography.labelSmall.copy(
                                        color = LuxuryGold,
                                        fontSize = 9.sp
                                    )
                                )
                            }
                        }
                    }

                    Text(
                        text = rec.blendName,
                        style = MaterialTheme.typography.headlineLarge.copy(
                            brush = flavorGradientBrush(rec.themePrimary, rec.themeSecondary)
                        )
                    )
                    Text(
                        text = rec.tagline,
                        style = MaterialTheme.typography.bodyMedium
                    )

                    // Ratio Visualization Bar colored by exact flavor layers
                    Row(
                        modifier = Modifier
                            .fillMaxWidth()
                            .height(10.dp)
                            .clip(CircleShape)
                    ) {
                        rec.layers.forEach { layer ->
                            Box(
                                modifier = Modifier
                                    .weight(layer.percentage.toFloat().coerceAtLeast(1f))
                                    .height(10.dp)
                                    .background(layer.color)
                            )
                        }
                    }

                    // Layer Breakdown Chips
                    Column(verticalArrangement = Arrangement.spacedBy(6.dp)) {
                        rec.layers.forEach { layer ->
                            Row(
                                modifier = Modifier.fillMaxWidth(),
                                horizontalArrangement = Arrangement.SpaceBetween,
                                verticalAlignment = Alignment.CenterVertically
                            ) {
                                Row(
                                    verticalAlignment = Alignment.CenterVertically,
                                    horizontalArrangement = Arrangement.spacedBy(8.dp)
                                ) {
                                    Box(
                                        modifier = Modifier
                                            .size(9.dp)
                                            .clip(CircleShape)
                                            .background(layer.color)
                                    )
                                    Text(
                                        text = layer.flavorName,
                                        style = MaterialTheme.typography.bodyMedium.copy(color = PureMist)
                                    )
                                }
                                Text(
                                    text = "${layer.percentage}%",
                                    style = MaterialTheme.typography.labelLarge.copy(
                                        color = layer.color
                                    )
                                )
                            }
                        }
                    }

                    // Heat & Coal guidance
                    Row(
                        modifier = Modifier
                            .fillMaxWidth()
                            .clip(RoundedCornerShape(14.dp))
                            .background(Color(0x16FFFFFF))
                            .border(1.dp, ObsidianBorder, RoundedCornerShape(14.dp))
                            .padding(12.dp),
                        horizontalArrangement = Arrangement.spacedBy(10.dp),
                        verticalAlignment = Alignment.Top
                    ) {
                        Icon(
                            imageVector = Icons.Rounded.LocalFireDepartment,
                            contentDescription = "Heat management",
                            tint = LuxuryGold,
                            modifier = Modifier.size(18.dp)
                        )
                        Column(verticalArrangement = Arrangement.spacedBy(2.dp)) {
                            Text(
                                text = rec.charcoalTip,
                                style = MaterialTheme.typography.labelMedium.copy(color = PureMist)
                            )
                            Text(
                                text = rec.heatTip,
                                style = MaterialTheme.typography.bodySmall.copy(color = MistSecondary)
                            )
                        }
                    }

                    // International-only Vape Pairing Slot
                    if (region == UserRegion.INTERNATIONAL && rec.intlVapePairing != null) {
                        val vape = rec.intlVapePairing
                        val vapePrice = formatPrice(vape.priceInr, vape.priceUsd, region, currency)
                        Row(
                            modifier = Modifier
                                .fillMaxWidth()
                                .clip(RoundedCornerShape(14.dp))
                                .background(
                                    Brush.horizontalGradient(
                                        listOf(vape.primaryColor.copy(alpha = 0.16f), vape.secondaryColor.copy(alpha = 0.12f))
                                    )
                                )
                                .border(1.dp, vape.primaryColor.copy(alpha = 0.50f), RoundedCornerShape(14.dp))
                                .padding(12.dp),
                            horizontalArrangement = Arrangement.SpaceBetween,
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            Column(modifier = Modifier.weight(1f)) {
                                Text(
                                    text = "MATCHED INTL VAPE PAIRING",
                                    style = MaterialTheme.typography.labelSmall.copy(
                                        color = vape.primaryColor,
                                        fontSize = 9.sp
                                    )
                                )
                                Text(
                                    text = vape.name,
                                    style = MaterialTheme.typography.titleMedium.copy(color = PureMist)
                                )
                                Text(
                                    text = vape.specLine,
                                    style = MaterialTheme.typography.bodySmall
                                )
                            }
                            Text(
                                text = vapePrice,
                                style = MaterialTheme.typography.labelLarge.copy(color = vape.primaryColor)
                            )
                        }
                    }

                    SensoryVisualizer(
                        sensory = rec.sensory,
                        compact = true,
                        accentPrimary = rec.themePrimary,
                        accentSecondary = rec.themeSecondary
                    )

                    HolographicPrimaryButton(
                        text = "Add Full Pairing to Bag",
                        leadingIcon = Icons.Rounded.AddShoppingCart,
                        primaryOverride = rec.themePrimary,
                        secondaryOverride = rec.themeSecondary,
                        onClick = { onAddPairing(rec) },
                        modifier = Modifier
                            .fillMaxWidth()
                            .testTag("add_mixology_pairing_cta")
                    )

                    Text(
                        text = "Interactive recommendation engine tailored to ${region.label} compliance rules.",
                        style = MaterialTheme.typography.bodySmall.copy(color = MistMuted)
                    )
                }
            }
        }
    }
}
