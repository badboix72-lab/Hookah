package com.example.ui.components

import androidx.compose.animation.AnimatedVisibility
import androidx.compose.animation.expandVertically
import androidx.compose.animation.shrinkVertically
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.WindowInsets
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.heightIn
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.statusBars
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.layout.windowInsetsPadding
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.rounded.Close
import androidx.compose.material.icons.rounded.Public
import androidx.compose.material.icons.rounded.Shield
import androidx.compose.material.icons.rounded.ShoppingBag
import androidx.compose.material.icons.rounded.WarningAmber
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.semantics.Role
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.R
import com.example.model.IntlCurrency
import com.example.model.UserRegion
import com.example.ui.theme.ComplianceAmberBg
import com.example.ui.theme.ComplianceAmberBorder
import com.example.ui.theme.ElectricCyan
import com.example.ui.theme.HolographicHorizontalGradient
import com.example.ui.theme.HotMagenta
import com.example.ui.theme.IridescentBorderGradient
import com.example.ui.theme.LuxuryGold
import com.example.ui.theme.ObsidianBorder
import com.example.ui.theme.ObsidianGlassStrong
import com.example.ui.theme.ObsidianVoid
import com.example.ui.theme.PureMist

@Composable
fun TopComplianceBar(
    region: UserRegion,
    currency: IntlCurrency,
    cartCount: Int,
    complianceNoticeBanner: String?,
    onToggleRegion: () -> Unit,
    onOpenCart: () -> Unit,
    onOpenGate: () -> Unit,
    onDismissBanner: () -> Unit,
    modifier: Modifier = Modifier
) {
    Column(
        modifier = modifier
            .fillMaxWidth()
            .background(ObsidianGlassStrong)
            .windowInsetsPadding(WindowInsets.statusBars)
    ) {
        // Statutory Health Warning Strip (Dynamic per Jurisdiction)
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .background(
                    if (region == UserRegion.INDIA) ComplianceAmberBg else Color(0x28F15BB5)
                )
                .border(
                    width = 0.5.dp,
                    color = if (region == UserRegion.INDIA) ComplianceAmberBorder else HotMagenta.copy(alpha = 0.4f)
                )
                .clickable(onClick = onOpenGate)
                .padding(horizontal = 14.dp, vertical = 6.dp),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.spacedBy(6.dp)
        ) {
            Icon(
                imageVector = Icons.Rounded.WarningAmber,
                contentDescription = "Health warning",
                tint = if (region == UserRegion.INDIA) LuxuryGold else HotMagenta,
                modifier = Modifier.size(14.dp)
            )
            Text(
                text = if (region == UserRegion.INDIA) {
                    stringResource(R.string.warning_india_short)
                } else {
                    stringResource(R.string.warning_intl_short)
                },
                style = MaterialTheme.typography.labelSmall.copy(
                    color = PureMist,
                    fontSize = 10.sp,
                    letterSpacing = 0.2.sp
                ),
                maxLines = 1,
                overflow = TextOverflow.Ellipsis,
                modifier = Modifier.weight(1f)
            )
            Text(
                text = "21+",
                style = MaterialTheme.typography.labelSmall.copy(
                    color = if (region == UserRegion.INDIA) LuxuryGold else HotMagenta,
                    fontWeight = FontWeight.Bold
                )
            )
        }

        // Main Utility Row: Logo + Quick Region Toggle + Cart Badge
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 14.dp, vertical = 8.dp),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.SpaceBetween
        ) {
            // Brand Crest & Name
            Row(
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.spacedBy(10.dp),
                modifier = Modifier.weight(1f)
            ) {
                Image(
                    painter = painterResource(id = R.drawable.ic_launcher_art),
                    contentDescription = "Puffy Smoke Trails logo",
                    contentScale = ContentScale.Crop,
                    modifier = Modifier
                        .size(34.dp)
                        .clip(CircleShape)
                        .border(1.dp, IridescentBorderGradient, CircleShape)
                )
                Column {
                    Text(
                        text = "PUFFY SMOKE",
                        style = MaterialTheme.typography.labelLarge.copy(
                            brush = HolographicHorizontalGradient,
                            fontSize = 13.sp,
                            letterSpacing = 1.sp
                        ),
                        maxLines = 1
                    )
                    Text(
                        text = "TRAILS · VIII",
                        style = MaterialTheme.typography.labelSmall.copy(
                            color = PureMist.copy(alpha = 0.72f),
                            fontSize = 9.sp,
                            letterSpacing = 1.8.sp
                        ),
                        maxLines = 1
                    )
                }
            }

            Row(
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.spacedBy(6.dp)
            ) {
                // Quick Region Switcher Chip (min 48dp touch target)
                val accent = if (region == UserRegion.INDIA) LuxuryGold else ElectricCyan
                Row(
                    modifier = Modifier
                        .heightIn(min = 48.dp)
                        .clip(CircleShape)
                        .background(accent.copy(alpha = 0.14f))
                        .border(1.dp, accent.copy(alpha = 0.55f), CircleShape)
                        .clickable(role = Role.Button, onClick = onToggleRegion)
                        .padding(horizontal = 12.dp)
                        .testTag("header_region_toggle"),
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.spacedBy(5.dp)
                ) {
                    Icon(
                        imageVector = if (region == UserRegion.INDIA) Icons.Rounded.Shield else Icons.Rounded.Public,
                        contentDescription = "Switch region",
                        tint = accent,
                        modifier = Modifier.size(16.dp)
                    )
                    Text(
                        text = if (region == UserRegion.INDIA) "IN · ₹" else "${currency.code} · INTL",
                        style = MaterialTheme.typography.labelSmall.copy(
                            color = accent,
                            fontWeight = FontWeight.Bold,
                            letterSpacing = 0.4.sp
                        ),
                        maxLines = 1
                    )
                }

                // Cart Button with Live Badge (48dp touch target)
                Box(modifier = Modifier.size(48.dp), contentAlignment = Alignment.Center) {
                    IconButton(
                        onClick = onOpenCart,
                        modifier = Modifier.testTag("header_cart_button")
                    ) {
                        Box(
                            modifier = Modifier
                                .size(38.dp)
                                .clip(CircleShape)
                                .background(Color(0x1EFFFFFF))
                                .border(1.dp, ObsidianBorder, CircleShape),
                            contentAlignment = Alignment.Center
                        ) {
                            Icon(
                                imageVector = Icons.Rounded.ShoppingBag,
                                contentDescription = "Open Cloud Bag",
                                tint = PureMist,
                                modifier = Modifier.size(20.dp)
                            )
                        }
                    }
                    if (cartCount > 0) {
                        Box(
                            modifier = Modifier
                                .align(Alignment.TopEnd)
                                .padding(top = 4.dp, end = 4.dp)
                                .size(19.dp)
                                .clip(CircleShape)
                                .background(ElectricCyan),
                            contentAlignment = Alignment.Center
                        ) {
                            Text(
                                text = if (cartCount > 9) "9+" else "$cartCount",
                                style = MaterialTheme.typography.labelSmall.copy(
                                    color = ObsidianVoid,
                                    fontWeight = FontWeight.Bold,
                                    fontSize = 9.sp
                                )
                            )
                        }
                    }
                }
            }
        }

        // Dynamic Compliance Switch Notice
        AnimatedVisibility(
            visible = complianceNoticeBanner != null,
            enter = expandVertically(),
            exit = shrinkVertically()
        ) {
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .background(ElectricCyan.copy(alpha = 0.12f))
                    .padding(start = 14.dp, end = 4.dp, top = 4.dp, bottom = 4.dp),
                verticalAlignment = Alignment.CenterVertically
            ) {
                Text(
                    text = complianceNoticeBanner.orEmpty(),
                    style = MaterialTheme.typography.labelSmall.copy(color = ElectricCyan),
                    modifier = Modifier.weight(1f),
                    maxLines = 2,
                    overflow = TextOverflow.Ellipsis
                )
                IconButton(onClick = onDismissBanner) {
                    Icon(
                        imageVector = Icons.Rounded.Close,
                        contentDescription = "Dismiss compliance banner",
                        tint = ElectricCyan,
                        modifier = Modifier.size(16.dp)
                    )
                }
            }
        }

        // Subtle divider hairline
        Spacer(
            modifier = Modifier
                .fillMaxWidth()
                .background(ObsidianBorder)
                .padding(top = 1.dp)
        )
    }
}
