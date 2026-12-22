package com.example.ui.components

import androidx.compose.animation.animateColorAsState
import androidx.compose.animation.core.tween
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.horizontalScroll
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.aspectRatio
import androidx.compose.foundation.layout.fillMaxSize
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
import androidx.compose.material.icons.rounded.Bolt
import androidx.compose.material.icons.rounded.Public
import androidx.compose.material.icons.rounded.Shield
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.BlendMode
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.ColorFilter
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.semantics.Role
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.model.FlavorColorTheme
import com.example.model.IntlCurrency
import com.example.model.Product
import com.example.model.ProductCategory
import com.example.model.UserRegion
import com.example.model.formatPrice
import com.example.ui.theme.ComplianceAmberBg
import com.example.ui.theme.ComplianceAmberBorder
import com.example.ui.theme.ElectricCyan
import com.example.ui.theme.HotMagenta
import com.example.ui.theme.LuxuryGold
import com.example.ui.theme.MistMuted
import com.example.ui.theme.MistSecondary
import com.example.ui.theme.NeonViolet
import com.example.ui.theme.ObsidianBorder
import com.example.ui.theme.ObsidianElevated
import com.example.ui.theme.ObsidianGlass
import com.example.ui.theme.ObsidianGlassStrong
import com.example.ui.theme.ObsidianVoid
import com.example.ui.theme.PureMist

@Composable
fun VapesSection(
    region: UserRegion,
    currency: IntlCurrency,
    selectedVapeFilter: ProductCategory?,
    vapeProducts: List<Product>,
    selectedSwatches: Map<String, FlavorColorTheme>,
    onSelectFilter: (ProductCategory?) -> Unit,
    onSelectSwatch: (Product, FlavorColorTheme) -> Unit,
    onProductClick: (Product) -> Unit,
    onQuickAdd: (Product) -> Unit,
    onSwitchToInternational: () -> Unit,
    isWideLayout: Boolean = false,
    modifier: Modifier = Modifier
) {
    Column(
        modifier = modifier
            .fillMaxWidth()
            .padding(horizontal = 16.dp, vertical = 14.dp),
        verticalArrangement = Arrangement.spacedBy(14.dp)
    ) {
        // Section Header
        Row(
            modifier = Modifier.fillMaxWidth(),
            verticalAlignment = Alignment.Bottom,
            horizontalArrangement = Arrangement.SpaceBetween
        ) {
            Column(modifier = Modifier.weight(1f)) {
                EditionPill(
                    text = if (region == UserRegion.INDIA) "GLOBAL PREVIEW LOCKED" else "DISPOSABLES & POD LAB",
                    accentColor = if (region == UserRegion.INDIA) LuxuryGold else HotMagenta
                )
                Spacer(Modifier.height(8.dp))
                Text(
                    text = "VAPES & POD\nCOLLECTION",
                    style = MaterialTheme.typography.displayMedium.copy(
                        brush = Brush.horizontalGradient(
                            if (region == UserRegion.INDIA) {
                                listOf(LuxuryGold, HotMagenta)
                            } else {
                                listOf(ElectricCyan, NeonViolet, HotMagenta)
                            }
                        )
                    )
                )
                Spacer(Modifier.height(4.dp))
                Text(
                    text = if (region == UserRegion.INDIA) {
                        "E-cigarettes are restricted in India under PECA 2019. Switch to International Store to explore and shop the full vape lineup."
                    } else {
                        "Tap any flavor dot to shift the device glow, puff aura, and app theme live."
                    },
                    style = MaterialTheme.typography.bodyMedium
                )
            }
        }

        if (region == UserRegion.INDIA) {
            // Compliant Locked Preview Banner with One-Tap Switch to International Store
            GlassCard(
                modifier = Modifier.fillMaxWidth(),
                cornerRadius = 24.dp,
                borderBrush = flavorBorderBrush(LuxuryGold, HotMagenta),
                backgroundColor = ObsidianGlassStrong
            ) {
                Column(
                    modifier = Modifier.padding(20.dp),
                    verticalArrangement = Arrangement.spacedBy(12.dp)
                ) {
                    Row(
                        modifier = Modifier
                            .fillMaxWidth()
                            .clip(RoundedCornerShape(14.dp))
                            .background(ComplianceAmberBg)
                            .border(1.dp, ComplianceAmberBorder, RoundedCornerShape(14.dp))
                            .padding(12.dp),
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.spacedBy(10.dp)
                    ) {
                        Icon(
                            imageVector = Icons.Rounded.Shield,
                            contentDescription = "PECA compliance lock",
                            tint = LuxuryGold,
                            modifier = Modifier.size(22.dp)
                        )
                        Column {
                            Text(
                                text = "PECA 2019 ACTIVE · INDIA STORE",
                                style = MaterialTheme.typography.labelMedium.copy(
                                    color = LuxuryGold,
                                    fontWeight = FontWeight.Bold
                                )
                            )
                            Text(
                                text = "Disposable vapes, pod kits, and e-liquids cannot be displayed or purchased for Indian delivery.",
                                style = MaterialTheme.typography.bodySmall.copy(color = PureMist)
                            )
                        }
                    }

                    // Subtle teaser color dots showing upcoming global flavor drops
                    Row(
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.spacedBy(8.dp)
                    ) {
                        listOf(
                            Color(0xFF00E5FF) to "Blue Razz",
                            Color(0xFFFF4D8D) to "Watermelon",
                            Color(0xFFFF9F1C) to "Mango",
                            Color(0xFFA855F7) to "Grape",
                            Color(0xFF10F5A0) to "Mint"
                        ).forEach { (col, _) ->
                            Box(
                                modifier = Modifier
                                    .size(16.dp)
                                    .clip(CircleShape)
                                    .background(col.copy(alpha = 0.72f))
                                    .border(1.dp, PureMist.copy(alpha = 0.35f), CircleShape)
                            )
                        }
                        Text(
                            text = "6 Global Editions · UAE / UK / EU / USA",
                            style = MaterialTheme.typography.labelSmall.copy(color = MistMuted)
                        )
                    }

                    HolographicPrimaryButton(
                        text = "Switch to International Vapes Store",
                        leadingIcon = Icons.Rounded.Public,
                        primaryOverride = ElectricCyan,
                        secondaryOverride = HotMagenta,
                        onClick = onSwitchToInternational,
                        modifier = Modifier
                            .fillMaxWidth()
                            .testTag("unlock_intl_vapes_button")
                    )
                }
            }
        } else {
            // International Unlocked Vapes Showcase!
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .horizontalScroll(rememberScrollState()),
                horizontalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                VapeFilterChip(
                    label = "All Vapes (${vapeProducts.size.coerceAtLeast(1)})",
                    selected = selectedVapeFilter == null,
                    accentColor = HotMagenta,
                    onClick = { onSelectFilter(null) },
                    modifier = Modifier.testTag("vape_filter_all")
                )
                VapeFilterChip(
                    label = "Disposables",
                    selected = selectedVapeFilter == ProductCategory.DISPOSABLE_VAPE,
                    accentColor = ElectricCyan,
                    onClick = { onSelectFilter(ProductCategory.DISPOSABLE_VAPE) },
                    modifier = Modifier.testTag("vape_filter_disposable")
                )
                VapeFilterChip(
                    label = "Pod Systems",
                    selected = selectedVapeFilter == ProductCategory.POD_SYSTEM,
                    accentColor = NeonViolet,
                    onClick = { onSelectFilter(ProductCategory.POD_SYSTEM) },
                    modifier = Modifier.testTag("vape_filter_pods")
                )
            }

            if (isWideLayout) {
                // Clean 2-column responsive grid on tablets / expanded screens
                val rows = vapeProducts.chunked(2)
                Column(verticalArrangement = Arrangement.spacedBy(12.dp)) {
                    rows.forEach { pair ->
                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            horizontalArrangement = Arrangement.spacedBy(12.dp)
                        ) {
                            pair.forEach { product ->
                                VapeShowcaseCard(
                                    product = product,
                                    region = region,
                                    currency = currency,
                                    activeSwatch = selectedSwatches[product.id],
                                    onSelectSwatch = { swatch -> onSelectSwatch(product, swatch) },
                                    onCardClick = { onProductClick(product) },
                                    onAddToBag = { onQuickAdd(product) },
                                    modifier = Modifier.weight(1f)
                                )
                            }
                            if (pair.size == 1) {
                                Spacer(Modifier.weight(1f))
                            }
                        }
                    }
                }
            } else {
                Column(verticalArrangement = Arrangement.spacedBy(14.dp)) {
                    vapeProducts.forEach { product ->
                        VapeShowcaseCard(
                            product = product,
                            region = region,
                            currency = currency,
                            activeSwatch = selectedSwatches[product.id],
                            onSelectSwatch = { swatch -> onSelectSwatch(product, swatch) },
                            onCardClick = { onProductClick(product) },
                            onAddToBag = { onQuickAdd(product) }
                        )
                    }
                }
            }
        }
    }
}

@Composable
private fun VapeFilterChip(
    label: String,
    selected: Boolean,
    accentColor: Color,
    onClick: () -> Unit,
    modifier: Modifier = Modifier
) {
    Box(
        modifier = modifier
            .heightIn(min = 48.dp)
            .clip(CircleShape)
            .background(if (selected) accentColor.copy(alpha = 0.22f) else Color(0x16FFFFFF))
            .border(
                if (selected) 1.5.dp else 1.dp,
                if (selected) accentColor else ObsidianBorder,
                CircleShape
            )
            .clickable(role = Role.Tab, onClick = onClick)
            .padding(horizontal = 16.dp),
        contentAlignment = Alignment.Center
    ) {
        Text(
            text = label,
            style = MaterialTheme.typography.labelMedium.copy(
                color = if (selected) accentColor else MistSecondary,
                fontWeight = if (selected) FontWeight.Bold else FontWeight.Medium
            ),
            maxLines = 1
        )
    }
}

@Composable
private fun VapeShowcaseCard(
    product: Product,
    region: UserRegion,
    currency: IntlCurrency,
    activeSwatch: FlavorColorTheme?,
    onSelectSwatch: (FlavorColorTheme) -> Unit,
    onCardClick: () -> Unit,
    onAddToBag: () -> Unit,
    modifier: Modifier = Modifier
) {
    val targetPrimary = activeSwatch?.primary ?: product.primaryColor
    val targetSecondary = activeSwatch?.secondary ?: product.secondaryColor
    val animPrimary by animateColorAsState(targetPrimary, tween(420), label = "vp_c1")
    val animSecondary by animateColorAsState(targetSecondary, tween(420), label = "vp_c2")
    val priceText = formatPrice(product.priceInr, product.priceUsd, region, currency)

    GlassCard(
        modifier = modifier
            .fillMaxWidth()
            .clickable(role = Role.Button, onClick = onCardClick)
            .testTag("vape_card_${product.id}"),
        cornerRadius = 22.dp,
        borderBrush = flavorBorderBrush(animPrimary, animSecondary),
        backgroundColor = ObsidianGlass
    ) {
        Column(modifier = Modifier.fillMaxWidth()) {
            // Color-Reactive Vape Render Stage
            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .aspectRatio(16f / 9f)
                    .background(ObsidianElevated)
            ) {
                Image(
                    painter = painterResource(id = product.imageRes),
                    contentDescription = product.name,
                    contentScale = ContentScale.Crop,
                    colorFilter = ColorFilter.tint(animPrimary.copy(alpha = 0.42f), BlendMode.Softlight),
                    modifier = Modifier.fillMaxSize()
                )
                // Vivid flavor aura wash so each vape clearly reflects its flavor color!
                Box(
                    modifier = Modifier
                        .fillMaxSize()
                        .background(
                            Brush.radialGradient(
                                colors = listOf(
                                    animPrimary.copy(alpha = 0.36f),
                                    animSecondary.copy(alpha = 0.14f),
                                    ObsidianVoid.copy(alpha = 0.85f)
                                )
                            )
                        )
                )

                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(12.dp),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    EditionPill(
                        text = activeSwatch?.name ?: (product.badge ?: "VAPE"),
                        accentColor = animPrimary
                    )
                    Row(
                        modifier = Modifier
                            .clip(CircleShape)
                            .background(ObsidianVoid.copy(alpha = 0.72f))
                            .border(1.dp, animPrimary.copy(alpha = 0.45f), CircleShape)
                            .padding(horizontal = 8.dp, vertical = 4.dp),
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.spacedBy(3.dp)
                    ) {
                        Icon(
                            imageVector = Icons.Rounded.Bolt,
                            contentDescription = null,
                            tint = animPrimary,
                            modifier = Modifier.size(11.dp)
                        )
                        Text(
                            text = if (product.nicotineMg > 0) "${product.nicotineMg}MG" else "POD KIT",
                            style = MaterialTheme.typography.labelSmall.copy(
                                color = PureMist,
                                fontSize = 9.sp
                            )
                        )
                    }
                }

                Column(
                    modifier = Modifier
                        .align(Alignment.BottomStart)
                        .padding(horizontal = 14.dp, vertical = 10.dp)
                ) {
                    Text(
                        text = product.name,
                        style = MaterialTheme.typography.titleLarge.copy(color = PureMist),
                        maxLines = 1,
                        overflow = TextOverflow.Ellipsis
                    )
                    Text(
                        text = "${product.subtitle} · ${product.specLine}",
                        style = MaterialTheme.typography.bodySmall.copy(
                            color = animPrimary,
                            fontWeight = FontWeight.Medium
                        ),
                        maxLines = 1,
                        overflow = TextOverflow.Ellipsis
                    )
                }
            }

            Column(
                modifier = Modifier.padding(14.dp),
                verticalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                // Live Shell / Flavor Color Swatch Selector
                if (product.availableSwatches.isNotEmpty()) {
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.SpaceBetween
                    ) {
                        Text(
                            text = "FINISH: ${(activeSwatch?.name ?: "Signature").uppercase()}",
                            style = MaterialTheme.typography.labelSmall.copy(
                                color = animPrimary,
                                fontSize = 9.sp
                            )
                        )
                        Text(
                            text = "Tap to recolor",
                            style = MaterialTheme.typography.labelSmall.copy(
                                color = MistMuted,
                                fontSize = 9.sp
                            )
                        )
                    }
                    ColorSwatchRow(
                        swatches = product.availableSwatches,
                        selectedId = activeSwatch?.id ?: product.availableSwatches.firstOrNull { it.primary == product.primaryColor }?.id,
                        onSelect = onSelectSwatch,
                        modifier = Modifier.horizontalScroll(rememberScrollState())
                    )
                }

                SensoryVisualizer(
                    sensory = product.sensory,
                    compact = true,
                    accentPrimary = animPrimary,
                    accentSecondary = animSecondary
                )

                Row(
                    modifier = Modifier.fillMaxWidth(),
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.SpaceBetween
                ) {
                    Text(
                        text = priceText,
                        style = MaterialTheme.typography.headlineMedium.copy(
                            color = animPrimary,
                            fontSize = 20.sp
                        )
                    )
                    HolographicPrimaryButton(
                        text = "Add Vape",
                        leadingIcon = Icons.Rounded.AddShoppingCart,
                        primaryOverride = animPrimary,
                        secondaryOverride = animSecondary,
                        onClick = onAddToBag,
                        modifier = Modifier.testTag("add_vape_${product.id}")
                    )
                }
            }
        }
    }
}
