package com.example.ui.components

import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.rounded.ArrowBack
import androidx.compose.material.icons.rounded.Add
import androidx.compose.material.icons.rounded.Block
import androidx.compose.material.icons.rounded.CheckCircle
import androidx.compose.material.icons.rounded.DeleteOutline
import androidx.compose.material.icons.rounded.Remove
import androidx.compose.material.icons.rounded.Shield
import androidx.compose.material.icons.rounded.ShoppingBag
import androidx.compose.material3.Checkbox
import androidx.compose.material3.CheckboxDefaults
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
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.BlendMode
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.ColorFilter
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.semantics.Role
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.R
import com.example.model.CartItem
import com.example.model.CheckoutFeedback
import com.example.model.IntlCurrency
import com.example.model.UserRegion
import com.example.model.formatPrice
import com.example.ui.theme.ComplianceAmberBg
import com.example.ui.theme.ComplianceAmberBorder
import com.example.ui.theme.ComplianceDanger
import com.example.ui.theme.ComplianceDangerBg
import com.example.ui.theme.ComplianceSuccess
import com.example.ui.theme.ElectricCyan
import com.example.ui.theme.HolographicHorizontalGradient
import com.example.ui.theme.LuxuryGold
import com.example.ui.theme.MistMuted
import com.example.ui.theme.MistSecondary
import com.example.ui.theme.ObsidianBorder
import com.example.ui.theme.ObsidianGlass
import com.example.ui.theme.ObsidianGlassStrong
import com.example.ui.theme.ObsidianVoid
import com.example.ui.theme.PureMist

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun CartComplianceSheet(
    region: UserRegion,
    currency: IntlCurrency,
    cartItems: List<CartItem>,
    subtotalFormatted: String,
    showCheckoutStep: Boolean,
    shippingPostalCode: String,
    shippingCity: String,
    deliveryAdultConfirmed: Boolean,
    checkoutFeedback: CheckoutFeedback,
    onDismiss: () -> Unit,
    onIncrement: (String, String?) -> Unit,
    onDecrement: (String, String?) -> Unit,
    onRemove: (String, String?) -> Unit,
    onRemoveRestricted: () -> Unit,
    onProceedToCheckout: () -> Unit,
    onBackToCart: () -> Unit,
    onPostalCodeChange: (String) -> Unit,
    onCityChange: (String) -> Unit,
    onAdultConfirmToggle: (Boolean) -> Unit,
    onSubmitCompliance: () -> Unit
) {
    val sheetState = rememberModalBottomSheetState(skipPartiallyExpanded = true)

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
                .padding(horizontal = 20.dp)
                .padding(bottom = 28.dp),
            verticalArrangement = Arrangement.spacedBy(14.dp)
        ) {
            Row(
                modifier = Modifier.fillMaxWidth(),
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.SpaceBetween
            ) {
                Row(
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.spacedBy(8.dp)
                ) {
                    if (showCheckoutStep && checkoutFeedback !is CheckoutFeedback.Confirmed) {
                        IconButton(onClick = onBackToCart) {
                            Icon(
                                imageVector = Icons.AutoMirrored.Rounded.ArrowBack,
                                contentDescription = "Back to bag",
                                tint = PureMist
                            )
                        }
                    }
                    Text(
                        text = if (showCheckoutStep) "PRE-CHECKOUT" else stringResource(R.string.cart_title).uppercase(),
                        style = MaterialTheme.typography.headlineMedium.copy(
                            brush = HolographicHorizontalGradient
                        )
                    )
                }
                EditionPill(
                    text = if (region == UserRegion.INDIA) "IN · ₹" else "${currency.code} · INTL",
                    accentColor = if (region == UserRegion.INDIA) LuxuryGold else ElectricCyan
                )
            }

            if (checkoutFeedback is CheckoutFeedback.Confirmed) {
                OrderConfirmedCard(
                    feedback = checkoutFeedback,
                    onDone = onDismiss
                )
            } else if (!showCheckoutStep) {
                if (cartItems.isEmpty()) {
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
                                imageVector = Icons.Rounded.ShoppingBag,
                                contentDescription = null,
                                tint = MistMuted,
                                modifier = Modifier.size(38.dp)
                            )
                            Text(
                                text = stringResource(R.string.cart_empty_title),
                                style = MaterialTheme.typography.titleMedium
                            )
                            Text(
                                text = stringResource(R.string.cart_empty_subtitle),
                                style = MaterialTheme.typography.bodySmall
                            )
                        }
                    }
                } else {
                    Column(verticalArrangement = Arrangement.spacedBy(10.dp)) {
                        cartItems.forEach { item ->
                            CartItemRow(
                                item = item,
                                region = region,
                                currency = currency,
                                onIncrement = { onIncrement(item.product.id, item.selectedFinishName) },
                                onDecrement = { onDecrement(item.product.id, item.selectedFinishName) },
                                onRemove = { onRemove(item.product.id, item.selectedFinishName) }
                            )
                        }
                    }

                    GlassCard(
                        modifier = Modifier.fillMaxWidth(),
                        cornerRadius = 18.dp,
                        backgroundColor = ObsidianGlass
                    ) {
                        Row(
                            modifier = Modifier
                                .fillMaxWidth()
                                .padding(16.dp),
                            horizontalArrangement = Arrangement.SpaceBetween,
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            Column {
                                Text(
                                    text = "ESTIMATED SUBTOTAL",
                                    style = MaterialTheme.typography.labelSmall.copy(color = MistMuted)
                                )
                                Text(
                                    text = "Tax & jurisdiction check next",
                                    style = MaterialTheme.typography.bodySmall
                                )
                            }
                            Text(
                                text = subtotalFormatted,
                                style = MaterialTheme.typography.headlineMedium.copy(
                                    color = if (region == UserRegion.INDIA) LuxuryGold else ElectricCyan
                                )
                            )
                        }
                    }

                    HolographicPrimaryButton(
                        text = stringResource(R.string.checkout_button),
                        leadingIcon = Icons.Rounded.Shield,
                        isGold = region == UserRegion.INDIA,
                        onClick = onProceedToCheckout,
                        modifier = Modifier
                            .fillMaxWidth()
                            .testTag("proceed_compliance_checkout_button")
                    )
                }
            } else {
                val fieldColors = OutlinedTextFieldDefaults.colors(
                    focusedBorderColor = ElectricCyan,
                    unfocusedBorderColor = ObsidianBorder,
                    focusedTextColor = PureMist,
                    unfocusedTextColor = PureMist,
                    focusedLabelColor = ElectricCyan,
                    unfocusedLabelColor = MistSecondary,
                    cursorColor = ElectricCyan
                )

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
                        imageVector = Icons.Rounded.Shield,
                        contentDescription = null,
                        tint = LuxuryGold,
                        modifier = Modifier.size(16.dp)
                    )
                    Text(
                        text = "Shipping validator checks postal codes for Indian PECA 2019 vape restrictions (try entering a 6-digit Indian pincode like 400001 with vape items in bag to test the block).",
                        style = MaterialTheme.typography.bodySmall.copy(
                            color = PureMist.copy(alpha = 0.9f),
                            lineHeight = 15.sp
                        )
                    )
                }

                OutlinedTextField(
                    value = shippingCity,
                    onValueChange = onCityChange,
                    label = { Text("Shipping City") },
                    placeholder = { Text("e.g., Dubai, London, Mumbai") },
                    singleLine = true,
                    colors = fieldColors,
                    modifier = Modifier
                        .fillMaxWidth()
                        .testTag("checkout_city_input")
                )

                OutlinedTextField(
                    value = shippingPostalCode,
                    onValueChange = onPostalCodeChange,
                    label = { Text("Postal / Pincode") },
                    placeholder = { Text("e.g., 400001 or SW1A 1AA") },
                    singleLine = true,
                    colors = fieldColors,
                    modifier = Modifier
                        .fillMaxWidth()
                        .testTag("checkout_postal_input")
                )

                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .clip(RoundedCornerShape(14.dp))
                        .background(Color(0x16FFFFFF))
                        .border(1.dp, ObsidianBorder, RoundedCornerShape(14.dp))
                        .clickable(role = Role.Checkbox) {
                            onAdultConfirmToggle(!deliveryAdultConfirmed)
                        }
                        .padding(horizontal = 8.dp, vertical = 6.dp)
                        .testTag("checkout_adult_checkbox"),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Checkbox(
                        checked = deliveryAdultConfirmed,
                        onCheckedChange = onAdultConfirmToggle,
                        colors = CheckboxDefaults.colors(
                            checkedColor = ElectricCyan,
                            checkmarkColor = ObsidianVoid,
                            uncheckedColor = MistSecondary
                        )
                    )
                    Text(
                        text = "I acknowledge adult signature & 21+ government ID check is required upon delivery.",
                        style = MaterialTheme.typography.bodySmall.copy(color = PureMist)
                    )
                }

                when (checkoutFeedback) {
                    is CheckoutFeedback.BlockedIndiaPeca -> {
                        Column(
                            modifier = Modifier
                                .fillMaxWidth()
                                .clip(RoundedCornerShape(16.dp))
                                .background(ComplianceDangerBg)
                                .border(1.dp, ComplianceDanger.copy(alpha = 0.7f), RoundedCornerShape(16.dp))
                                .padding(14.dp),
                            verticalArrangement = Arrangement.spacedBy(8.dp)
                        ) {
                            Row(
                                verticalAlignment = Alignment.CenterVertically,
                                horizontalArrangement = Arrangement.spacedBy(8.dp)
                            ) {
                                Icon(
                                    imageVector = Icons.Rounded.Block,
                                    contentDescription = "Blocked",
                                    tint = ComplianceDanger,
                                    modifier = Modifier.size(20.dp)
                                )
                                Text(
                                    text = stringResource(R.string.peca_block_title),
                                    style = MaterialTheme.typography.labelLarge.copy(color = ComplianceDanger)
                                )
                            }
                            Text(
                                text = stringResource(R.string.peca_block_body),
                                style = MaterialTheme.typography.bodySmall.copy(color = PureMist)
                            )
                            Text(
                                text = "Restricted: ${checkoutFeedback.restrictedNames.joinToString(", ")}",
                                style = MaterialTheme.typography.labelSmall.copy(color = ComplianceDanger)
                            )
                            GlassSecondaryButton(
                                text = "Remove Restricted Vape Items",
                                onClick = onRemoveRestricted,
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .testTag("remove_restricted_items_button")
                            )
                        }
                    }

                    is CheckoutFeedback.ValidationError -> {
                        Text(
                            text = checkoutFeedback.message,
                            style = MaterialTheme.typography.bodySmall.copy(color = ComplianceDanger)
                        )
                    }

                    else -> Unit
                }

                HolographicPrimaryButton(
                    text = "${stringResource(R.string.confirm_order_button)} · $subtotalFormatted",
                    isGold = region == UserRegion.INDIA,
                    onClick = onSubmitCompliance,
                    modifier = Modifier
                        .fillMaxWidth()
                        .testTag("checkout_submit_button")
                )
            }
        }
    }
}

@Composable
private fun CartItemRow(
    item: CartItem,
    region: UserRegion,
    currency: IntlCurrency,
    onIncrement: () -> Unit,
    onDecrement: () -> Unit,
    onRemove: () -> Unit
) {
    val accent = item.selectedFinishColor ?: item.product.primaryColor
    val linePrice = formatPrice(
        item.product.priceInr * item.quantity,
        item.product.priceUsd * item.quantity,
        region,
        currency
    )
    GlassCard(
        modifier = Modifier.fillMaxWidth(),
        cornerRadius = 18.dp,
        borderBrush = flavorBorderBrush(accent, item.product.secondaryColor),
        backgroundColor = ObsidianGlass
    ) {
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .padding(10.dp),
            verticalArrangement = Arrangement.spacedBy(6.dp)
        ) {
            Row(
                modifier = Modifier.fillMaxWidth(),
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.spacedBy(10.dp)
            ) {
                Image(
                    painter = painterResource(id = item.product.imageRes),
                    contentDescription = item.product.name,
                    contentScale = ContentScale.Crop,
                    colorFilter = ColorFilter.tint(accent.copy(alpha = 0.36f), BlendMode.Softlight),
                    modifier = Modifier
                        .size(60.dp)
                        .clip(RoundedCornerShape(14.dp))
                        .border(1.dp, accent.copy(alpha = 0.5f), RoundedCornerShape(14.dp))
                )
                Column(
                    modifier = Modifier.weight(1f),
                    verticalArrangement = Arrangement.spacedBy(3.dp)
                ) {
                    Text(
                        text = item.product.name,
                        style = MaterialTheme.typography.titleMedium.copy(
                            color = PureMist,
                            fontSize = 14.sp
                        ),
                        maxLines = 1,
                        overflow = TextOverflow.Ellipsis
                    )
                    Row(
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.spacedBy(6.dp)
                    ) {
                        Box(
                            modifier = Modifier
                                .size(9.dp)
                                .clip(CircleShape)
                                .background(accent)
                        )
                        Text(
                            text = item.selectedFinishName ?: item.product.subtitle,
                            style = MaterialTheme.typography.bodySmall.copy(color = MistSecondary),
                            maxLines = 1,
                            overflow = TextOverflow.Ellipsis
                        )
                    }
                    if (item.product.category.isVapeRestrictedInIndia) {
                        Text(
                            text = "INTL ONLY · PECA RESTRICTED",
                            style = MaterialTheme.typography.labelSmall.copy(
                                color = ComplianceDanger,
                                fontSize = 9.sp
                            )
                        )
                    }
                }
                Text(
                    text = linePrice,
                    style = MaterialTheme.typography.labelLarge.copy(
                        color = accent,
                        fontSize = 14.sp
                    )
                )
            }

            // Full-width balanced stepper row avoids squeezing product titles on compact phones
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Row(
                    verticalAlignment = Alignment.CenterVertically,
                    modifier = Modifier
                        .clip(CircleShape)
                        .background(Color(0x16FFFFFF))
                        .border(0.8.dp, ObsidianBorder, CircleShape)
                ) {
                    IconButton(onClick = onDecrement) {
                        Icon(
                            imageVector = Icons.Rounded.Remove,
                            contentDescription = "Decrease quantity",
                            tint = PureMist,
                            modifier = Modifier.size(18.dp)
                        )
                    }
                    Text(
                        text = "${item.quantity}",
                        style = MaterialTheme.typography.labelLarge,
                        modifier = Modifier.padding(horizontal = 6.dp)
                    )
                    IconButton(onClick = onIncrement) {
                        Icon(
                            imageVector = Icons.Rounded.Add,
                            contentDescription = "Increase quantity",
                            tint = accent,
                            modifier = Modifier.size(18.dp)
                        )
                    }
                }
                IconButton(onClick = onRemove) {
                    Icon(
                        imageVector = Icons.Rounded.DeleteOutline,
                        contentDescription = "Remove item",
                        tint = MistMuted,
                        modifier = Modifier.size(20.dp)
                    )
                }
            }
        }
    }
}

@Composable
private fun OrderConfirmedCard(
    feedback: CheckoutFeedback.Confirmed,
    onDone: () -> Unit
) {
    GlassCard(
        modifier = Modifier.fillMaxWidth(),
        cornerRadius = 22.dp,
        backgroundColor = ObsidianGlass
    ) {
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .padding(24.dp),
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.spacedBy(10.dp)
        ) {
            Box(
                modifier = Modifier
                    .size(56.dp)
                    .clip(CircleShape)
                    .background(ComplianceSuccess.copy(alpha = 0.16f)),
                contentAlignment = Alignment.Center
            ) {
                Icon(
                    imageVector = Icons.Rounded.CheckCircle,
                    contentDescription = "Order confirmed",
                    tint = ComplianceSuccess,
                    modifier = Modifier.size(34.dp)
                )
            }
            Text(
                text = "ORDER VERIFIED",
                style = MaterialTheme.typography.headlineMedium.copy(
                    color = ComplianceSuccess
                )
            )
            Text(
                text = "Ref ${feedback.orderCode} · ${feedback.itemCount} item(s)",
                style = MaterialTheme.typography.labelLarge.copy(color = PureMist)
            )
            Text(
                text = "Destination: ${feedback.destination}\nTotal: ${feedback.totalFormatted}",
                style = MaterialTheme.typography.bodyMedium
            )
            Spacer(Modifier.height(4.dp))
            Text(
                text = "Simulated storefront checkout — no real payment was charged.",
                style = MaterialTheme.typography.bodySmall.copy(color = MistMuted)
            )
            Spacer(Modifier.height(6.dp))
            HolographicPrimaryButton(
                text = "Continue Exploring",
                onClick = onDone,
                modifier = Modifier.fillMaxWidth()
            )
        }
    }
}
