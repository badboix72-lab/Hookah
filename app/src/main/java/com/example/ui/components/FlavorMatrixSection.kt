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
import androidx.compose.foundation.layout.ExperimentalLayoutApi
import androidx.compose.foundation.layout.FlowRow
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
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
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.rounded.Add
import androidx.compose.material.icons.rounded.AddShoppingCart
import androidx.compose.material.icons.rounded.Close
import androidx.compose.material.icons.rounded.Remove
import androidx.compose.material.icons.rounded.Search
import androidx.compose.material.icons.rounded.SearchOff
import androidx.compose.material.icons.rounded.Shield
import androidx.compose.material.icons.rounded.VerifiedUser
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.ModalBottomSheet
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.OutlinedTextFieldDefaults
import androidx.compose.material3.Text
import androidx.compose.material3.rememberModalBottomSheetState
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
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
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.semantics.Role
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.R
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
import com.example.ui.theme.ObsidianBorder
import com.example.ui.theme.ObsidianElevated
import com.example.ui.theme.ObsidianGlass
import com.example.ui.theme.ObsidianGlassStrong
import com.example.ui.theme.ObsidianVoid
import com.example.ui.theme.PureMist

@Composable
fun FlavorMatrixSection(
    region: UserRegion,
    currency: IntlCurrency,
    categories: List<ProductCategory>,
    selectedCategory: ProductCategory?,
    searchQuery: String,
    products: List<Product>,
    selectedSwatches: Map<String, FlavorColorTheme>,
    onSelectCategory: (ProductCategory?) -> Unit,
    onSearchChange: (String) -> Unit,
    onSelectSwatch: (Product, FlavorColorTheme) -> Unit,
    onProductClick: (Product) -> Unit,
    onQuickAdd: (Product) -> Unit,
    onCurrencyChange: (IntlCurrency) -> Unit,
    isWideLayout: Boolean = false,
    modifier: Modifier = Modifier
) {
    Column(
        modifier = modifier
            .fillMaxWidth()
            .padding(horizontal = 16.dp, vertical = 12.dp),
        verticalArrangement = Arrangement.spacedBy(14.dp)
    ) {
        Row(
            modifier = Modifier.fillMaxWidth(),
            verticalAlignment = Alignment.Bottom,
            horizontalArrangement = Arrangement.SpaceBetween
        ) {
            Column(modifier = Modifier.weight(1f)) {
                EditionPill(
                    text = if (region == UserRegion.INDIA) "INDIA COMPLIANT CATALOG" else "FULL GLOBAL MATRIX",
                    accentColor = if (region == UserRegion.INDIA) LuxuryGold else ElectricCyan
                )
                Spacer(Modifier.height(8.dp))
                Text(
                    text = "HOOKAH & FLAVOR\nMATRIX",
                    style = MaterialTheme.typography.displayMedium.copy(
                        brush = Brush.horizontalGradient(listOf(ElectricCyan, Color(0xFF9B5DE5), HotMagenta))
                    )
                )
            }
            Text(
                text = "${products.size} SKUs",
                style = MaterialTheme.typography.labelMedium.copy(color = MistMuted)
            )
        }

        if (region == UserRegion.INTERNATIONAL) {
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .horizontalScroll(rememberScrollState()),
                horizontalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                IntlCurrency.entries.forEach { curr ->
                    val active = curr == currency
                    Box(
                        modifier = Modifier
                            .heightIn(min = 48.dp)
                            .clip(RoundedCornerShape(12.dp))
                            .background(if (active) ElectricCyan.copy(alpha = 0.16f) else Color(0x16FFFFFF))
                            .border(
                                1.dp,
                                if (active) ElectricCyan else ObsidianBorder,
                                RoundedCornerShape(12.dp)
                            )
                            .clickable(role = Role.RadioButton) { onCurrencyChange(curr) }
                            .padding(horizontal = 12.dp),
                        contentAlignment = Alignment.Center
                    ) {
                        Text(
                            text = "${curr.symbol.trim()} ${curr.code}",
                            style = MaterialTheme.typography.labelSmall.copy(
                                color = if (active) ElectricCyan else MistSecondary,
                                fontWeight = FontWeight.Bold
                            )
                        )
                    }
                }
            }
        }

        OutlinedTextField(
            value = searchQuery,
            onValueChange = onSearchChange,
            placeholder = {
                Text(
                    text = stringResource(R.string.search_flavors_hint),
                    style = MaterialTheme.typography.bodyMedium.copy(color = MistMuted)
                )
            },
            leadingIcon = {
                Icon(
                    imageVector = Icons.Rounded.Search,
                    contentDescription = "Search catalog",
                    tint = ElectricCyan
                )
            },
            trailingIcon = {
                if (searchQuery.isNotEmpty()) {
                    IconButton(onClick = { onSearchChange("") }) {
                        Icon(
                            imageVector = Icons.Rounded.Close,
                            contentDescription = "Clear search",
                            tint = MistSecondary
                        )
                    }
                }
            },
            singleLine = true,
            shape = RoundedCornerShape(16.dp),
            colors = OutlinedTextFieldDefaults.colors(
                focusedBorderColor = ElectricCyan,
                unfocusedBorderColor = ObsidianBorder,
                focusedContainerColor = ObsidianGlass,
                unfocusedContainerColor = ObsidianGlass,
                focusedTextColor = PureMist,
                unfocusedTextColor = PureMist,
                cursorColor = ElectricCyan
            ),
            modifier = Modifier
                .fillMaxWidth()
                .testTag("catalog_search_input")
        )

        Row(
            modifier = Modifier
                .fillMaxWidth()
                .horizontalScroll(rememberScrollState()),
            horizontalArrangement = Arrangement.spacedBy(8.dp)
        ) {
            FilterPill(
                label = "All",
                selected = selectedCategory == null,
                accentColor = ElectricCyan,
                onClick = { onSelectCategory(null) },
                modifier = Modifier.testTag("filter_pill_all")
            )
            categories.forEach { cat ->
                val accent = when (cat) {
                    ProductCategory.TRADITIONAL_HOOKAH, ProductCategory.CHARCOAL_ACCESSORY -> LuxuryGold
                    ProductCategory.DISPOSABLE_VAPE, ProductCategory.POD_SYSTEM -> HotMagenta
                    ProductCategory.SHISHA_FLAVOR -> ElectricCyan
                }
                FilterPill(
                    label = cat.displayLabel,
                    selected = selectedCategory == cat,
                    accentColor = accent,
                    onClick = { onSelectCategory(cat) },
                    modifier = Modifier.testTag("filter_pill_${cat.name.lowercase()}")
                )
            }
        }

        if (region == UserRegion.INDIA) {
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .clip(RoundedCornerShape(14.dp))
                    .background(ComplianceAmberBg)
                    .border(1.dp, ComplianceAmberBorder, RoundedCornerShape(14.dp))
                    .padding(horizontal = 12.dp, vertical = 9.dp),
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                Icon(
                    imageVector = Icons.Rounded.Shield,
                    contentDescription = "PECA compliance active",
                    tint = LuxuryGold,
                    modifier = Modifier.size(16.dp)
                )
                Text(
                    text = "PECA 2019 Filter Active: All e-cigarettes, pods & disposable vapes are removed from view.",
                    style = MaterialTheme.typography.bodySmall.copy(color = PureMist.copy(alpha = 0.9f))
                )
            }
        }

        if (products.isEmpty()) {
            GlassCard(
                modifier = Modifier.fillMaxWidth(),
                cornerRadius = 20.dp
            ) {
                Column(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(28.dp),
                    horizontalAlignment = Alignment.CenterHorizontally,
                    verticalArrangement = Arrangement.spacedBy(8.dp)
                ) {
                    Icon(
                        imageVector = Icons.Rounded.SearchOff,
                        contentDescription = "No products found",
                        tint = MistMuted,
                        modifier = Modifier.size(36.dp)
                    )
                    Text(
                        text = "No matching trails found",
                        style = MaterialTheme.typography.titleMedium
                    )
                    Text(
                        text = if (region == UserRegion.INDIA) {
                            "Electronic vapes are unavailable in the India Store. Try International Store or clear filters."
                        } else {
                            "Try clearing your search term or selecting All categories."
                        },
                        style = MaterialTheme.typography.bodySmall
                    )
                }
            }
        } else if (isWideLayout) {
            val rows = products.chunked(2)
            Column(verticalArrangement = Arrangement.spacedBy(12.dp)) {
                rows.forEach { pair ->
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.spacedBy(12.dp)
                    ) {
                        pair.forEach { product ->
                            ProductShowcaseCard(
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
                        if (pair.size == 1) Spacer(Modifier.weight(1f))
                    }
                }
            }
        } else {
            Column(verticalArrangement = Arrangement.spacedBy(14.dp)) {
                products.forEach { product ->
                    ProductShowcaseCard(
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

@Composable
private fun FilterPill(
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
                width = if (selected) 1.5.dp else 1.dp,
                color = if (selected) accentColor else ObsidianBorder,
                shape = CircleShape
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

@OptIn(ExperimentalLayoutApi::class)
@Composable
fun ProductShowcaseCard(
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
    val animPrimary by animateColorAsState(targetPrimary, tween(450), label = "card_p")
    val animSecondary by animateColorAsState(targetSecondary, tween(450), label = "card_s")
    val priceText = formatPrice(product.priceInr, product.priceUsd, region, currency)

    GlassCard(
        modifier = modifier
            .fillMaxWidth()
            .clickable(role = Role.Button, onClick = onCardClick)
            .testTag("product_card_${product.id}"),
        cornerRadius = 22.dp,
        borderBrush = flavorBorderBrush(animPrimary, animSecondary),
        backgroundColor = ObsidianGlass
    ) {
        Column(modifier = Modifier.fillMaxWidth()) {
            // Color-Matched Artwork Header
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
                    colorFilter = ColorFilter.tint(animPrimary.copy(alpha = 0.38f), BlendMode.Softlight),
                    modifier = Modifier.fillMaxSize()
                )
                Box(
                    modifier = Modifier
                        .fillMaxSize()
                        .background(
                            Brush.radialGradient(
                                colors = listOf(
                                    animPrimary.copy(alpha = 0.30f),
                                    animSecondary.copy(alpha = 0.14f),
                                    ObsidianVoid.copy(alpha = 0.86f)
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
                    if (product.badge != null || activeSwatch != null) {
                        EditionPill(
                            text = activeSwatch?.name ?: product.badge.orEmpty(),
                            accentColor = animPrimary
                        )
                    } else {
                        Spacer(Modifier.width(1.dp))
                    }
                    Box(
                        modifier = Modifier
                            .clip(CircleShape)
                            .background(ObsidianVoid.copy(alpha = 0.72f))
                            .border(1.dp, animPrimary.copy(alpha = 0.4f), CircleShape)
                            .padding(horizontal = 10.dp, vertical = 4.dp)
                    ) {
                        Text(
                            text = product.category.displayLabel.uppercase(),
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
                        text = product.subtitle,
                        style = MaterialTheme.typography.bodySmall.copy(
                            color = animPrimary,
                            fontWeight = FontWeight.Medium
                        ),
                        maxLines = 1
                    )
                }
            }

            Column(
                modifier = Modifier.padding(14.dp),
                verticalArrangement = Arrangement.spacedBy(9.dp)
            ) {
                // Live Hookah/Vape Finish Swatches
                if (product.availableSwatches.isNotEmpty()) {
                    ColorSwatchRow(
                        swatches = product.availableSwatches,
                        selectedId = activeSwatch?.id ?: product.availableSwatches.firstOrNull { it.primary == product.primaryColor }?.id,
                        onSelect = onSelectSwatch,
                        modifier = Modifier.horizontalScroll(rememberScrollState())
                    )
                }

                FlowRow(
                    horizontalArrangement = Arrangement.spacedBy(6.dp),
                    verticalArrangement = Arrangement.spacedBy(6.dp)
                ) {
                    product.flavorNotes.forEach { note ->
                        Box(
                            modifier = Modifier
                                .clip(RoundedCornerShape(8.dp))
                                .background(animPrimary.copy(alpha = 0.12f))
                                .border(0.8.dp, animPrimary.copy(alpha = 0.36f), RoundedCornerShape(8.dp))
                                .padding(horizontal = 8.dp, vertical = 4.dp)
                        ) {
                            Text(
                                text = note,
                                style = MaterialTheme.typography.labelSmall.copy(
                                    color = PureMist.copy(alpha = 0.94f),
                                    fontSize = 10.sp
                                )
                            )
                        }
                    }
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
                    Column(modifier = Modifier.weight(1f)) {
                        Text(
                            text = priceText,
                            style = MaterialTheme.typography.headlineMedium.copy(
                                color = animPrimary,
                                fontSize = 20.sp
                            )
                        )
                        Text(
                            text = product.specLine,
                            style = MaterialTheme.typography.bodySmall.copy(fontSize = 10.sp),
                            maxLines = 1,
                            overflow = TextOverflow.Ellipsis
                        )
                    }

                    HolographicPrimaryButton(
                        text = "Add",
                        leadingIcon = Icons.Rounded.AddShoppingCart,
                        primaryOverride = animPrimary,
                        secondaryOverride = animSecondary,
                        onClick = onAddToBag,
                        modifier = Modifier.testTag("add_to_bag_${product.id}")
                    )
                }
            }
        }
    }
}

@OptIn(ExperimentalMaterial3Api::class, ExperimentalLayoutApi::class)
@Composable
fun ProductDetailBottomSheet(
    product: Product,
    region: UserRegion,
    currency: IntlCurrency,
    activeSwatch: FlavorColorTheme?,
    onSelectSwatch: (Product, FlavorColorTheme) -> Unit,
    onDismiss: () -> Unit,
    onAddWithQuantity: (Product, Int) -> Unit
) {
    val sheetState = rememberModalBottomSheetState(skipPartiallyExpanded = true)
    var quantity by remember(product.id) { mutableIntStateOf(1) }
    val targetPrimary = activeSwatch?.primary ?: product.primaryColor
    val targetSecondary = activeSwatch?.secondary ?: product.secondaryColor
    val animPrimary by animateColorAsState(targetPrimary, tween(420), label = "detail_p")
    val animSecondary by animateColorAsState(targetSecondary, tween(420), label = "detail_s")
    val unitPrice = formatPrice(product.priceInr, product.priceUsd, region, currency)

    ModalBottomSheet(
        onDismissRequest = onDismiss,
        sheetState = sheetState,
        containerColor = ObsidianGlassStrong,
        contentColor = PureMist
    ) {
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .verticalScroll(rememberScrollState())
                .padding(horizontal = 20.dp, vertical = 8.dp),
            verticalArrangement = Arrangement.spacedBy(14.dp)
        ) {
            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .aspectRatio(16f / 10f)
                    .clip(RoundedCornerShape(22.dp))
                    .border(1.4.dp, flavorBorderBrush(animPrimary, animSecondary), RoundedCornerShape(22.dp))
            ) {
                Image(
                    painter = painterResource(id = product.imageRes),
                    contentDescription = product.name,
                    contentScale = ContentScale.Crop,
                    colorFilter = ColorFilter.tint(animPrimary.copy(alpha = 0.40f), BlendMode.Softlight),
                    modifier = Modifier.fillMaxSize()
                )
                Box(
                    modifier = Modifier
                        .fillMaxSize()
                        .background(
                            Brush.radialGradient(
                                listOf(
                                    animPrimary.copy(alpha = 0.28f),
                                    Color.Transparent,
                                    ObsidianVoid.copy(alpha = 0.6f)
                                )
                            )
                        )
                )
                EditionPill(
                    text = activeSwatch?.name ?: (product.badge ?: product.category.displayLabel),
                    accentColor = animPrimary,
                    modifier = Modifier
                        .align(Alignment.TopStart)
                        .padding(12.dp)
                )
            }

            Column(verticalArrangement = Arrangement.spacedBy(4.dp)) {
                Text(
                    text = product.name,
                    style = MaterialTheme.typography.headlineLarge.copy(
                        brush = flavorGradientBrush(animPrimary, animSecondary)
                    )
                )
                Text(
                    text = "${product.subtitle} · ${product.specLine}",
                    style = MaterialTheme.typography.bodyMedium.copy(color = animPrimary)
                )
            }

            if (product.availableSwatches.isNotEmpty()) {
                Column(verticalArrangement = Arrangement.spacedBy(4.dp)) {
                    Text(
                        text = "CHOOSE COLOR / FINISH (${activeSwatch?.name ?: "Signature"})",
                        style = MaterialTheme.typography.labelSmall.copy(color = MistMuted)
                    )
                    ColorSwatchRow(
                        swatches = product.availableSwatches,
                        selectedId = activeSwatch?.id ?: product.availableSwatches.firstOrNull { it.primary == product.primaryColor }?.id,
                        onSelect = { onSelectSwatch(product, it) },
                        modifier = Modifier.horizontalScroll(rememberScrollState())
                    )
                }
            }

            Text(
                text = product.description,
                style = MaterialTheme.typography.bodyLarge
            )

            FlowRow(
                horizontalArrangement = Arrangement.spacedBy(8.dp),
                verticalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                product.flavorNotes.forEach { note ->
                    EditionPill(text = note, accentColor = animPrimary)
                }
            }

            GlassCard(
                cornerRadius = 18.dp,
                borderBrush = flavorBorderBrush(animPrimary, animSecondary)
            ) {
                Column(
                    modifier = Modifier.padding(14.dp),
                    verticalArrangement = Arrangement.spacedBy(8.dp)
                ) {
                    Text(
                        text = "SENSORY PROFILE",
                        style = MaterialTheme.typography.labelMedium.copy(color = PureMist)
                    )
                    SensoryVisualizer(
                        sensory = product.sensory,
                        compact = false,
                        accentPrimary = animPrimary,
                        accentSecondary = animSecondary
                    )
                }
            }

            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .clip(RoundedCornerShape(14.dp))
                    .background(ComplianceAmberBg)
                    .border(1.dp, ComplianceAmberBorder, RoundedCornerShape(14.dp))
                    .padding(12.dp),
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                Icon(
                    imageVector = Icons.Rounded.VerifiedUser,
                    contentDescription = "Compliance",
                    tint = LuxuryGold,
                    modifier = Modifier.size(16.dp)
                )
                Text(
                    text = product.complianceNote,
                    style = MaterialTheme.typography.bodySmall.copy(color = PureMist.copy(alpha = 0.92f))
                )
            }

            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(bottom = 24.dp),
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.SpaceBetween
            ) {
                Row(
                    verticalAlignment = Alignment.CenterVertically,
                    modifier = Modifier
                        .clip(CircleShape)
                        .background(Color(0x1EFFFFFF))
                        .border(1.dp, animPrimary.copy(alpha = 0.45f), CircleShape)
                ) {
                    IconButton(
                        onClick = { if (quantity > 1) quantity-- },
                        modifier = Modifier.testTag("detail_qty_dec")
                    ) {
                        Icon(
                            imageVector = Icons.Rounded.Remove,
                            contentDescription = "Decrease quantity",
                            tint = PureMist
                        )
                    }
                    Text(
                        text = "$quantity",
                        style = MaterialTheme.typography.titleMedium,
                        modifier = Modifier.padding(horizontal = 8.dp)
                    )
                    IconButton(
                        onClick = { quantity++ },
                        modifier = Modifier.testTag("detail_qty_inc")
                    ) {
                        Icon(
                            imageVector = Icons.Rounded.Add,
                            contentDescription = "Increase quantity",
                            tint = animPrimary
                        )
                    }
                }

                HolographicPrimaryButton(
                    text = "Add · $unitPrice",
                    leadingIcon = Icons.Rounded.AddShoppingCart,
                    primaryOverride = animPrimary,
                    secondaryOverride = animSecondary,
                    onClick = {
                        onAddWithQuantity(product, quantity)
                        onDismiss()
                    },
                    modifier = Modifier.testTag("detail_add_to_bag_button")
                )
            }
        }
    }
}
