package com.example.ui.components

import androidx.compose.animation.AnimatedVisibility
import androidx.compose.animation.fadeIn
import androidx.compose.animation.fadeOut
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.ExperimentalLayoutApi
import androidx.compose.foundation.layout.FlowRow
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.heightIn
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.safeDrawingPadding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.layout.widthIn
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.rounded.Block
import androidx.compose.material.icons.rounded.CheckCircle
import androidx.compose.material.icons.rounded.Public
import androidx.compose.material.icons.rounded.RadioButtonUnchecked
import androidx.compose.material.icons.rounded.Shield
import androidx.compose.material.icons.rounded.VerifiedUser
import androidx.compose.material3.Checkbox
import androidx.compose.material3.CheckboxDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.semantics.Role
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.R
import com.example.model.IntlCurrency
import com.example.model.UserRegion
import com.example.ui.theme.ComplianceAmberBg
import com.example.ui.theme.ComplianceAmberBorder
import com.example.ui.theme.ComplianceDanger
import com.example.ui.theme.ComplianceDangerBg
import com.example.ui.theme.ElectricCyan
import com.example.ui.theme.GoldBorderGradient
import com.example.ui.theme.HolographicHorizontalGradient
import com.example.ui.theme.IridescentBorderGradient
import com.example.ui.theme.LuxuryGold
import com.example.ui.theme.MistMuted
import com.example.ui.theme.MistSecondary
import com.example.ui.theme.ObsidianBorder
import com.example.ui.theme.ObsidianGlassStrong
import com.example.ui.theme.ObsidianVoid
import com.example.ui.theme.PureMist

@OptIn(ExperimentalLayoutApi::class)
@Composable
fun AgeRegionGateModal(
    initialRegion: UserRegion,
    initialCurrency: IntlCurrency,
    isDenied: Boolean,
    onConfirmEnter: (UserRegion, IntlCurrency) -> Unit,
    onDeny: () -> Unit,
    onResetDeny: () -> Unit,
    modifier: Modifier = Modifier
) {
    var selectedRegion by remember(initialRegion) { mutableStateOf(initialRegion) }
    var selectedCurrency by remember(initialCurrency) { mutableStateOf(initialCurrency) }
    var isConfirmed21 by remember { mutableStateOf(false) }

    Box(
        modifier = modifier
            .fillMaxSize()
            .background(ObsidianVoid.copy(alpha = 0.94f))
    ) {
        AnimatedVaporTrailsBackdrop(
            modifier = Modifier.fillMaxSize(),
            intensity = 1.15f
        )

        Column(
            modifier = Modifier
                .fillMaxSize()
                .safeDrawingPadding()
                .verticalScroll(rememberScrollState())
                .padding(horizontal = 20.dp, vertical = 20.dp),
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.Center
        ) {
            GlassCard(
                modifier = Modifier
                    .fillMaxWidth()
                    .widthIn(max = 520.dp),
                cornerRadius = 28.dp,
                borderBrush = IridescentBorderGradient,
                backgroundColor = ObsidianGlassStrong
            ) {
                Column(
                    modifier = Modifier.padding(24.dp),
                    horizontalAlignment = Alignment.CenterHorizontally
                ) {
                    // Brand Crest
                    Image(
                        painter = painterResource(id = R.drawable.ic_launcher_art),
                        contentDescription = "Puffy Smoke Trails crest",
                        contentScale = ContentScale.Crop,
                        modifier = Modifier
                            .size(64.dp)
                            .clip(CircleShape)
                            .border(1.5.dp, IridescentBorderGradient, CircleShape)
                    )
                    Spacer(Modifier.height(12.dp))
                    EditionPill(
                        text = stringResource(R.string.brand_edition_badge),
                        accentColor = ElectricCyan
                    )
                    Spacer(Modifier.height(14.dp))

                    Text(
                        text = stringResource(R.string.age_gate_title),
                        style = MaterialTheme.typography.headlineLarge.copy(
                            brush = HolographicHorizontalGradient
                        ),
                        textAlign = TextAlign.Center
                    )
                    Spacer(Modifier.height(8.dp))
                    Text(
                        text = stringResource(R.string.age_gate_subtitle),
                        style = MaterialTheme.typography.bodyMedium,
                        textAlign = TextAlign.Center
                    )

                    if (isDenied) {
                        Spacer(Modifier.height(20.dp))
                        Row(
                            modifier = Modifier
                                .fillMaxWidth()
                                .clip(RoundedCornerShape(16.dp))
                                .background(ComplianceDangerBg)
                                .border(1.dp, ComplianceDanger.copy(alpha = 0.6f), RoundedCornerShape(16.dp))
                                .padding(14.dp),
                            verticalAlignment = Alignment.CenterVertically,
                            horizontalArrangement = Arrangement.spacedBy(12.dp)
                        ) {
                            Icon(
                                imageVector = Icons.Rounded.Block,
                                contentDescription = "Access blocked",
                                tint = ComplianceDanger,
                                modifier = Modifier.size(26.dp)
                            )
                            Text(
                                text = stringResource(R.string.age_gate_blocked_msg),
                                style = MaterialTheme.typography.bodyMedium.copy(color = PureMist)
                            )
                        }
                        Spacer(Modifier.height(18.dp))
                        GlassSecondaryButton(
                            text = "Re-check Eligibility",
                            onClick = onResetDeny,
                            modifier = Modifier
                                .fillMaxWidth()
                                .testTag("age_gate_recheck_button")
                        )
                    } else {
                        Spacer(Modifier.height(20.dp))

                        // Region Selector Cards
                        Text(
                            text = "SELECT JURISDICTION (GEO-COMPLIANCE)",
                            style = MaterialTheme.typography.labelSmall.copy(
                                color = MistMuted,
                                letterSpacing = 0.9.sp
                            ),
                            modifier = Modifier.align(Alignment.Start)
                        )
                        Spacer(Modifier.height(10.dp))

                        RegionChoiceCard(
                            title = stringResource(R.string.region_india_title),
                            badgeText = "INR ₹ · PECA 2019",
                            description = stringResource(R.string.region_india_desc),
                            selected = selectedRegion == UserRegion.INDIA,
                            accentColor = LuxuryGold,
                            icon = {
                                Icon(
                                    imageVector = Icons.Rounded.Shield,
                                    contentDescription = "India compliance shield",
                                    tint = LuxuryGold,
                                    modifier = Modifier.size(22.dp)
                                )
                            },
                            onClick = { selectedRegion = UserRegion.INDIA },
                            modifier = Modifier.testTag("gate_region_india")
                        )

                        Spacer(Modifier.height(10.dp))

                        RegionChoiceCard(
                            title = stringResource(R.string.region_intl_title),
                            badgeText = "GLOBAL · 21+ FULL",
                            description = stringResource(R.string.region_intl_desc),
                            selected = selectedRegion == UserRegion.INTERNATIONAL,
                            accentColor = ElectricCyan,
                            icon = {
                                Icon(
                                    imageVector = Icons.Rounded.Public,
                                    contentDescription = "International globe",
                                    tint = ElectricCyan,
                                    modifier = Modifier.size(22.dp)
                                )
                            },
                            onClick = { selectedRegion = UserRegion.INTERNATIONAL },
                            modifier = Modifier.testTag("gate_region_intl")
                        )

                        // Currency chips when International selected
                        AnimatedVisibility(
                            visible = selectedRegion == UserRegion.INTERNATIONAL,
                            enter = fadeIn(),
                            exit = fadeOut()
                        ) {
                            Column(
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .padding(top = 12.dp)
                            ) {
                                Text(
                                    text = "PREFERRED CURRENCY",
                                    style = MaterialTheme.typography.labelSmall.copy(
                                        color = MistMuted,
                                        letterSpacing = 0.8.sp
                                    )
                                )
                                Spacer(Modifier.height(8.dp))
                                FlowRow(
                                    horizontalArrangement = Arrangement.spacedBy(8.dp),
                                    verticalArrangement = Arrangement.spacedBy(8.dp)
                                ) {
                                    IntlCurrency.entries.forEach { curr ->
                                        val active = selectedCurrency == curr
                                        Row(
                                            modifier = Modifier
                                                .heightIn(min = 48.dp)
                                                .clip(RoundedCornerShape(14.dp))
                                                .background(
                                                    if (active) ElectricCyan.copy(alpha = 0.18f)
                                                    else Color(0x22FFFFFF)
                                                )
                                                .border(
                                                    1.dp,
                                                    if (active) ElectricCyan else ObsidianBorder,
                                                    RoundedCornerShape(14.dp)
                                                )
                                                .clickable(role = Role.RadioButton) {
                                                    selectedCurrency = curr
                                                }
                                                .padding(horizontal = 12.dp, vertical = 10.dp),
                                            verticalAlignment = Alignment.CenterVertically
                                        ) {
                                            Text(
                                                text = "${curr.symbol.trim()} ${curr.code}",
                                                style = MaterialTheme.typography.labelMedium.copy(
                                                    color = if (active) ElectricCyan else MistSecondary
                                                )
                                            )
                                        }
                                    }
                                }
                            }
                        }

                        Spacer(Modifier.height(16.dp))

                        // Dynamic Statutory Health Warning preview
                        Row(
                            modifier = Modifier
                                .fillMaxWidth()
                                .clip(RoundedCornerShape(14.dp))
                                .background(ComplianceAmberBg)
                                .border(1.dp, ComplianceAmberBorder, RoundedCornerShape(14.dp))
                                .padding(12.dp),
                            horizontalArrangement = Arrangement.spacedBy(8.dp),
                            verticalAlignment = Alignment.Top
                        ) {
                            Icon(
                                imageVector = Icons.Rounded.VerifiedUser,
                                contentDescription = "Compliance notice",
                                tint = LuxuryGold,
                                modifier = Modifier.size(16.dp)
                            )
                            Text(
                                text = if (selectedRegion == UserRegion.INDIA) {
                                    stringResource(R.string.warning_india_full)
                                } else {
                                    stringResource(R.string.warning_intl_full)
                                },
                                style = MaterialTheme.typography.bodySmall.copy(
                                    color = PureMist.copy(alpha = 0.9f),
                                    lineHeight = 15.sp
                                )
                            )
                        }

                        Spacer(Modifier.height(16.dp))

                        // Explicit 21+ Confirmation Checkbox
                        Row(
                            modifier = Modifier
                                .fillMaxWidth()
                                .clip(RoundedCornerShape(14.dp))
                                .background(Color(0x18FFFFFF))
                                .border(
                                    1.dp,
                                    if (isConfirmed21) ElectricCyan.copy(alpha = 0.65f) else ObsidianBorder,
                                    RoundedCornerShape(14.dp)
                                )
                                .clickable(role = Role.Checkbox) { isConfirmed21 = !isConfirmed21 }
                                .padding(horizontal = 8.dp, vertical = 6.dp)
                                .testTag("age_gate_checkbox"),
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            Checkbox(
                                checked = isConfirmed21,
                                onCheckedChange = { isConfirmed21 = it },
                                colors = CheckboxDefaults.colors(
                                    checkedColor = ElectricCyan,
                                    checkmarkColor = ObsidianVoid,
                                    uncheckedColor = MistSecondary
                                )
                            )
                            Text(
                                text = stringResource(R.string.age_checkbox_label),
                                style = MaterialTheme.typography.bodySmall.copy(
                                    color = PureMist,
                                    fontSize = 12.sp,
                                    lineHeight = 16.sp
                                ),
                                modifier = Modifier.padding(end = 8.dp)
                            )
                        }

                        Spacer(Modifier.height(18.dp))

                        // Action Buttons
                        val enterAlpha = if (isConfirmed21) 1f else 0.42f
                        Box(
                            modifier = Modifier
                                .fillMaxWidth()
                                .heightIn(min = 50.dp)
                                .clip(RoundedCornerShape(50))
                                .background(
                                    brush = if (selectedRegion == UserRegion.INDIA) {
                                        Brush.horizontalGradient(
                                            listOf(
                                                LuxuryGold.copy(alpha = enterAlpha),
                                                Color(0xFFFB8500).copy(alpha = enterAlpha)
                                            )
                                        )
                                    } else {
                                        Brush.horizontalGradient(
                                            listOf(
                                                ElectricCyan.copy(alpha = enterAlpha),
                                                Color(0xFF9B5DE5).copy(alpha = enterAlpha),
                                                Color(0xFFF15BB5).copy(alpha = enterAlpha)
                                            )
                                        )
                                    }
                                )
                                .clickable(
                                    enabled = isConfirmed21,
                                    role = Role.Button
                                ) {
                                    onConfirmEnter(selectedRegion, selectedCurrency)
                                }
                                .testTag("age_gate_enter_button"),
                            contentAlignment = Alignment.Center
                        ) {
                            Text(
                                text = stringResource(R.string.age_gate_enter).uppercase(),
                                style = MaterialTheme.typography.labelLarge.copy(
                                    color = ObsidianVoid,
                                    letterSpacing = 1.sp
                                )
                            )
                        }

                        Spacer(Modifier.height(10.dp))

                        Box(
                            modifier = Modifier
                                .fillMaxWidth()
                                .heightIn(min = 48.dp)
                                .clip(RoundedCornerShape(50))
                                .clickable(role = Role.Button, onClick = onDeny)
                                .testTag("age_gate_exit_button"),
                            contentAlignment = Alignment.Center
                        ) {
                            Text(
                                text = stringResource(R.string.age_gate_exit),
                                style = MaterialTheme.typography.labelMedium.copy(
                                    color = MistMuted
                                )
                            )
                        }
                    }
                }
            }
        }
    }
}

@Composable
private fun RegionChoiceCard(
    title: String,
    badgeText: String,
    description: String,
    selected: Boolean,
    accentColor: Color,
    icon: @Composable () -> Unit,
    onClick: () -> Unit,
    modifier: Modifier = Modifier
) {
    val shape = RoundedCornerShape(18.dp)
    Row(
        modifier = modifier
            .fillMaxWidth()
            .clip(shape)
            .background(
                if (selected) accentColor.copy(alpha = 0.14f) else Color(0x14FFFFFF)
            )
            .border(
                width = if (selected) 1.5.dp else 1.dp,
                brush = if (selected) {
                    if (accentColor == LuxuryGold) GoldBorderGradient else IridescentBorderGradient
                } else {
                    Brush.horizontalGradient(listOf(ObsidianBorder, ObsidianBorder))
                },
                shape = shape
            )
            .clickable(role = Role.RadioButton, onClick = onClick)
            .padding(14.dp),
        verticalAlignment = Alignment.CenterVertically,
        horizontalArrangement = Arrangement.spacedBy(12.dp)
    ) {
        Box(
            modifier = Modifier
                .size(44.dp)
                .clip(RoundedCornerShape(14.dp))
                .background(accentColor.copy(alpha = 0.15f)),
            contentAlignment = Alignment.Center
        ) {
            icon()
        }
        Column(modifier = Modifier.weight(1f)) {
            Row(
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                Text(
                    text = title,
                    style = MaterialTheme.typography.titleMedium.copy(color = PureMist)
                )
            }
            Spacer(Modifier.height(2.dp))
            Text(
                text = badgeText,
                style = MaterialTheme.typography.labelSmall.copy(
                    color = accentColor,
                    fontWeight = FontWeight.Bold
                )
            )
            Spacer(Modifier.height(4.dp))
            Text(
                text = description,
                style = MaterialTheme.typography.bodySmall.copy(
                    color = MistSecondary,
                    lineHeight = 15.sp
                )
            )
        }
        Icon(
            imageVector = if (selected) Icons.Rounded.CheckCircle else Icons.Rounded.RadioButtonUnchecked,
            contentDescription = if (selected) "Selected" else "Not selected",
            tint = if (selected) accentColor else MistMuted,
            modifier = Modifier.size(22.dp)
        )
    }
}
