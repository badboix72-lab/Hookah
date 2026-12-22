package com.example.model

import androidx.annotation.DrawableRes
import androidx.compose.ui.graphics.Color
import java.util.Locale

enum class UserRegion(val code: String, val label: String, val shortTag: String) {
    INDIA(code = "IN", label = "India", shortTag = "IN · ₹"),
    INTERNATIONAL(code = "INTL", label = "International", shortTag = "INTL")
}

enum class IntlCurrency(
    val code: String,
    val symbol: String,
    val rateFromUsd: Double,
    val regionLabel: String
) {
    USD("USD", "$", 1.0, "USA / Global"),
    GBP("GBP", "£", 0.79, "United Kingdom"),
    EUR("EUR", "€", 0.92, "European Union"),
    AED("AED", "AED ", 3.67, "UAE")
}

enum class ProductCategory(
    val displayLabel: String,
    val isVapeRestrictedInIndia: Boolean
) {
    TRADITIONAL_HOOKAH("Traditional Hookahs", false),
    SHISHA_FLAVOR("Shisha Flavors", false),
    CHARCOAL_ACCESSORY("Coals & Setup", false),
    DISPOSABLE_VAPE("Disposable Vapes", true),
    POD_SYSTEM("Pod Systems", true)
}

enum class AppSection(val label: String) {
    EXPLORE("Explore"),
    FLAVORS("Flavors"),
    VAPES("Vapes"),
    MIXOLOGY("Mixology"),
    STORIES("Stories")
}

data class FlavorColorTheme(
    val id: String,
    val name: String,
    val primary: Color,
    val secondary: Color,
    val glow: Color,
    val isVapeOnly: Boolean = false
)

data class SensoryProfile(
    val coolingIce: Int,     // 1..100
    val sweetness: Int,      // 1..100
    val cloudDensity: Int,   // 1..100
    val throatHit: Int       // 1..100
)

data class Product(
    val id: String,
    val name: String,
    val subtitle: String,
    val category: ProductCategory,
    val description: String,
    val priceInr: Int,
    val priceUsd: Double,
    val flavorNotes: List<String>,
    val sensory: SensoryProfile,
    @DrawableRes val imageRes: Int,
    val accentKey: AccentStyle,
    val primaryColor: Color,
    val secondaryColor: Color,
    val availableSwatches: List<FlavorColorTheme> = emptyList(),
    val badge: String? = null,
    val specLine: String,
    val complianceNote: String,
    val isHerbalOrTraditional: Boolean = true,
    val nicotineMg: Int = 0
)

enum class AccentStyle {
    GOLD,
    CYAN,
    VIOLET,
    MAGENTA
}

data class CartItem(
    val product: Product,
    val quantity: Int,
    val selectedFinishName: String? = null,
    val selectedFinishColor: Color? = null
)

data class TrailStory(
    val id: String,
    val author: String,
    val city: String,
    val pairingTitle: String,
    val reviewText: String,
    val rating: Int,
    val regionTag: String,
    val isUserCreated: Boolean = false
)

enum class MixologyMood(val label: String, val subtitle: String) {
    FRUITY_ICY("Fruity & Icy", "Crisp chilled berries & bright finish"),
    RICH_SPICED("Rich & Spiced", "Heritage warmth, saffron & cardamom"),
    DENSE_LOUNGE("Dense Lounge Clouds", "Silky velvet draw built for late nights"),
    SWEET_DESSERT("Sweet Velvet", "Creamy citrus zest & smooth glaze"),
    CRISP_MINT("Crisp Mint Reset", "Sub-zero herbal palate cleanser")
}

enum class MixologyIntensity(val label: String) {
    MELLOW("Mellow"),
    BALANCED("Balanced"),
    BOLD("Bold")
}

enum class SessionStyle(val label: String) {
    SOLO_CHILL("Solo Chill"),
    GROUP_LOUNGE("Group Lounge")
}

data class BowlLayer(
    val flavorName: String,
    val percentage: Int,
    val color: Color
)

data class MixologyRecommendation(
    val blendName: String,
    val tagline: String,
    val themePrimary: Color,
    val themeSecondary: Color,
    val layers: List<BowlLayer>,
    val charcoalTip: String,
    val heatTip: String,
    val primaryProduct: Product,
    val companionProduct: Product,
    val intlVapePairing: Product? = null,
    val sensory: SensoryProfile
)

sealed interface CheckoutFeedback {
    data object Idle : CheckoutFeedback
    data class BlockedIndiaPeca(val restrictedNames: List<String>) : CheckoutFeedback
    data class ValidationError(val message: String) : CheckoutFeedback
    data class Confirmed(
        val orderCode: String,
        val destination: String,
        val totalFormatted: String,
        val itemCount: Int
    ) : CheckoutFeedback
}

fun formatPrice(
    priceInr: Int,
    priceUsd: Double,
    region: UserRegion,
    currency: IntlCurrency
): String {
    return if (region == UserRegion.INDIA) {
        if (priceInr <= 0) "INTL ONLY" else String.format(Locale.US, "₹%,d", priceInr)
    } else {
        val converted = priceUsd * currency.rateFromUsd
        if (currency == IntlCurrency.AED) {
            String.format(Locale.US, "%s%.0f", currency.symbol, converted)
        } else {
            String.format(Locale.US, "%s%.2f", currency.symbol, converted)
        }
    }
}

fun formatTotalAmount(
    totalInr: Int,
    totalUsd: Double,
    region: UserRegion,
    currency: IntlCurrency
): String = formatPrice(totalInr, totalUsd, region, currency)
