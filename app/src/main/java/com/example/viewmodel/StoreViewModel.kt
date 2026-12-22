package com.example.viewmodel

import android.app.Application
import androidx.compose.ui.graphics.Color
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.viewModelScope
import com.example.data.CatalogData
import com.example.data.PreferencesRepository
import com.example.model.AppSection
import com.example.model.CartItem
import com.example.model.CheckoutFeedback
import com.example.model.FlavorColorTheme
import com.example.model.IntlCurrency
import com.example.model.MixologyIntensity
import com.example.model.MixologyMood
import com.example.model.MixologyRecommendation
import com.example.model.Product
import com.example.model.ProductCategory
import com.example.model.SessionStyle
import com.example.model.TrailStory
import com.example.model.UserRegion
import com.example.model.formatTotalAmount
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch
import java.util.UUID

data class StoreUiState(
    val isPrefsLoaded: Boolean = false,
    val ageVerified: Boolean = false,
    val showAgeGateModal: Boolean = true,
    val ageGateDenied: Boolean = false,
    val userRegion: UserRegion = UserRegion.INDIA,
    val intlCurrency: IntlCurrency = IntlCurrency.USD,
    val activeSection: AppSection = AppSection.EXPLORE,
    val selectedCategory: ProductCategory? = null, // null = All
    val selectedVapeFilter: ProductCategory? = null, // null = All Vapes
    val searchQuery: String = "",
    val selectedProductDetail: Product? = null,
    // Dynamic Flavor-Reactive Color Theme State
    val activeFlavorTheme: FlavorColorTheme = CatalogData.blueRazzTheme,
    // Per-product selected finish / flavor color swatch IDs
    val selectedProductSwatches: Map<String, FlavorColorTheme> = emptyMap(),
    val cartItems: List<CartItem> = emptyList(),
    val showCartDrawer: Boolean = false,
    val showCheckoutStep: Boolean = false,
    val shippingPostalCode: String = "",
    val shippingCity: String = "",
    val deliveryAdultConfirmed: Boolean = false,
    val checkoutFeedback: CheckoutFeedback = CheckoutFeedback.Idle,
    val complianceNoticeBanner: String? = null,
    val snackbarMessage: String? = null,
    // Mixology Concierge
    val selectedMood: MixologyMood = MixologyMood.FRUITY_ICY,
    val selectedIntensity: MixologyIntensity = MixologyIntensity.BALANCED,
    val selectedStyle: SessionStyle = SessionStyle.GROUP_LOUNGE,
    // Community Wall
    val userStories: List<TrailStory> = emptyList(),
    val showLeaveStoryModal: Boolean = false
) {
    val visibleCategories: List<ProductCategory>
        get() = CatalogData.filterCategoriesForRegion(userRegion)

    val filteredProducts: List<Product>
        get() {
            val base = CatalogData.productsForRegion(userRegion)
            val byCategory = if (selectedCategory == null) {
                base
            } else {
                base.filter { it.category == selectedCategory }
            }
            val q = searchQuery.trim().lowercase()
            return if (q.isEmpty()) {
                byCategory
            } else {
                byCategory.filter { product ->
                    product.name.lowercase().contains(q) ||
                        product.subtitle.lowercase().contains(q) ||
                        product.flavorNotes.any { it.lowercase().contains(q) } ||
                        product.category.displayLabel.lowercase().contains(q)
                }
            }
        }

    val vapeProducts: List<Product>
        get() {
            val allVapes = CatalogData.vapesOnly()
            return if (selectedVapeFilter == null) {
                allVapes
            } else {
                allVapes.filter { it.category == selectedVapeFilter }
            }
        }

    val recommendation: MixologyRecommendation
        get() = CatalogData.buildRecommendation(
            mood = selectedMood,
            intensity = selectedIntensity,
            style = selectedStyle,
            region = userRegion
        )

    val allStories: List<TrailStory>
        get() = userStories + CatalogData.seededStories

    val cartItemCount: Int
        get() = cartItems.sumOf { it.quantity }

    val cartSubtotalInr: Int
        get() = cartItems.sumOf { it.product.priceInr * it.quantity }

    val cartSubtotalUsd: Double
        get() = cartItems.sumOf { it.product.priceUsd * it.quantity }

    val cartSubtotalFormatted: String
        get() = formatTotalAmount(cartSubtotalInr, cartSubtotalUsd, userRegion, intlCurrency)

    val restrictedItemsInCart: List<CartItem>
        get() = cartItems.filter { it.product.category.isVapeRestrictedInIndia }

    fun activePrimaryFor(product: Product): Color {
        return selectedProductSwatches[product.id]?.primary ?: product.primaryColor
    }

    fun activeSecondaryFor(product: Product): Color {
        return selectedProductSwatches[product.id]?.secondary ?: product.secondaryColor
    }

    fun activeSwatchNameFor(product: Product): String? {
        return selectedProductSwatches[product.id]?.name
    }
}

class StoreViewModel(application: Application) : AndroidViewModel(application) {

    private val prefsRepo = PreferencesRepository(application.applicationContext)

    private val _uiState = MutableStateFlow(StoreUiState())
    val uiState: StateFlow<StoreUiState> = _uiState.asStateFlow()

    init {
        viewModelScope.launch {
            prefsRepo.preferencesFlow.collect { saved ->
                _uiState.update { current ->
                    val regionIsIndia = saved.region == UserRegion.INDIA
                    val cleanedCart = if (regionIsIndia) {
                        current.cartItems.filterNot { it.product.category.isVapeRestrictedInIndia }
                    } else {
                        current.cartItems
                    }
                    val cleanedCategory = if (
                        regionIsIndia &&
                        current.selectedCategory?.isVapeRestrictedInIndia == true
                    ) {
                        null
                    } else {
                        current.selectedCategory
                    }
                    val cleanedDetail = if (
                        regionIsIndia &&
                        current.selectedProductDetail?.category?.isVapeRestrictedInIndia == true
                    ) {
                        null
                    } else {
                        current.selectedProductDetail
                    }
                    current.copy(
                        isPrefsLoaded = true,
                        ageVerified = saved.ageVerified,
                        showAgeGateModal = !saved.ageVerified,
                        userRegion = saved.region,
                        intlCurrency = saved.intlCurrency,
                        userStories = saved.userStories,
                        cartItems = cleanedCart,
                        selectedCategory = cleanedCategory,
                        selectedProductDetail = cleanedDetail
                    )
                }
            }
        }
    }

    fun selectFlavorTheme(theme: FlavorColorTheme) {
        _uiState.update { it.copy(activeFlavorTheme = theme) }
    }

    fun selectProductSwatch(product: Product, swatch: FlavorColorTheme) {
        _uiState.update { current ->
            val updated = current.selectedProductSwatches.toMutableMap()
            updated[product.id] = swatch
            current.copy(
                selectedProductSwatches = updated,
                activeFlavorTheme = swatch
            )
        }
    }

    fun applyProductColorsToTheme(product: Product) {
        _uiState.update { current ->
            val activePrimary = current.activePrimaryFor(product)
            val activeSecondary = current.activeSecondaryFor(product)
            current.copy(
                activeFlavorTheme = FlavorColorTheme(
                    id = product.id,
                    name = product.name,
                    primary = activePrimary,
                    secondary = activeSecondary,
                    glow = activePrimary.copy(alpha = 0.28f)
                )
            )
        }
    }

    fun confirmAgeAndEnter(region: UserRegion, intlCurrency: IntlCurrency) {
        viewModelScope.launch {
            prefsRepo.saveAgeVerificationAndRegion(true, region, intlCurrency)
        }
        _uiState.update { current ->
            val cleanedCart = if (region == UserRegion.INDIA) {
                current.cartItems.filterNot { it.product.category.isVapeRestrictedInIndia }
            } else {
                current.cartItems
            }
            val cleanedCategory = if (
                region == UserRegion.INDIA &&
                current.selectedCategory?.isVapeRestrictedInIndia == true
            ) {
                null
            } else {
                current.selectedCategory
            }
            current.copy(
                ageVerified = true,
                ageGateDenied = false,
                showAgeGateModal = false,
                userRegion = region,
                intlCurrency = intlCurrency,
                cartItems = cleanedCart,
                selectedCategory = cleanedCategory,
                activeFlavorTheme = if (region == UserRegion.INDIA) {
                    CatalogData.saffronGoldTheme
                } else {
                    CatalogData.blueRazzTheme
                },
                complianceNoticeBanner = null,
                checkoutFeedback = CheckoutFeedback.Idle
            )
        }
    }

    fun denyAgeGate() {
        _uiState.update { it.copy(ageGateDenied = true) }
    }

    fun resetAgeDeny() {
        _uiState.update { it.copy(ageGateDenied = false) }
    }

    fun reopenAgeGate() {
        _uiState.update { it.copy(showAgeGateModal = true, ageGateDenied = false) }
    }

    fun toggleRegionQuick() {
        val next = if (_uiState.value.userRegion == UserRegion.INDIA) {
            UserRegion.INTERNATIONAL
        } else {
            UserRegion.INDIA
        }
        switchRegion(next)
    }

    fun switchRegion(newRegion: UserRegion) {
        viewModelScope.launch {
            prefsRepo.saveRegion(newRegion)
        }
        _uiState.update { current ->
            val removed = if (newRegion == UserRegion.INDIA) {
                current.cartItems.filter { it.product.category.isVapeRestrictedInIndia }
            } else {
                emptyList()
            }
            val nextCart = if (newRegion == UserRegion.INDIA) {
                current.cartItems.filterNot { it.product.category.isVapeRestrictedInIndia }
            } else {
                current.cartItems
            }
            val nextCategory = if (
                newRegion == UserRegion.INDIA &&
                current.selectedCategory?.isVapeRestrictedInIndia == true
            ) {
                null
            } else {
                current.selectedCategory
            }
            val nextDetail = if (
                newRegion == UserRegion.INDIA &&
                current.selectedProductDetail?.category?.isVapeRestrictedInIndia == true
            ) {
                null
            } else {
                current.selectedProductDetail
            }
            val notice = if (removed.isNotEmpty()) {
                "PECA 2019: Removed ${removed.size} vape item(s) upon switching to India Store."
            } else if (newRegion == UserRegion.INDIA) {
                "India Store active · Traditional hookahs & herbal blends only."
            } else {
                "International Store active · Vapes & full catalog unlocked (${current.intlCurrency.code})."
            }
            current.copy(
                userRegion = newRegion,
                cartItems = nextCart,
                selectedCategory = nextCategory,
                selectedProductDetail = nextDetail,
                complianceNoticeBanner = notice,
                checkoutFeedback = CheckoutFeedback.Idle,
                snackbarMessage = notice
            )
        }
    }

    fun selectIntlCurrency(currency: IntlCurrency) {
        viewModelScope.launch {
            prefsRepo.saveIntlCurrency(currency)
        }
        _uiState.update {
            it.copy(
                intlCurrency = currency,
                snackbarMessage = "Currency switched to ${currency.code} (${currency.regionLabel})."
            )
        }
    }

    fun setActiveSection(section: AppSection) {
        _uiState.update { it.copy(activeSection = section) }
    }

    fun selectCategory(category: ProductCategory?) {
        _uiState.update { it.copy(selectedCategory = category) }
    }

    fun selectVapeFilter(category: ProductCategory?) {
        _uiState.update { it.copy(selectedVapeFilter = category) }
    }

    fun updateSearchQuery(query: String) {
        _uiState.update { it.copy(searchQuery = query) }
    }

    fun openProductDetail(product: Product) {
        applyProductColorsToTheme(product)
        _uiState.update { it.copy(selectedProductDetail = product) }
    }

    fun closeProductDetail() {
        _uiState.update { it.copy(selectedProductDetail = null) }
    }

    fun addToCart(product: Product, quantity: Int = 1) {
        val currentState = _uiState.value
        if (currentState.userRegion == UserRegion.INDIA && product.category.isVapeRestrictedInIndia) {
            _uiState.update {
                it.copy(
                    snackbarMessage = "Blocked: Vape SKUs cannot be added in India (PECA 2019)."
                )
            }
            return
        }
        _uiState.update { current ->
            val finishName = current.activeSwatchNameFor(product)
            val finishColor = current.activePrimaryFor(product)
            val updatedCart = mergeCartItem(current.cartItems, product, quantity, finishName, finishColor)
            current.copy(
                cartItems = updatedCart,
                activeFlavorTheme = FlavorColorTheme(
                    id = product.id,
                    name = finishName ?: product.name,
                    primary = finishColor,
                    secondary = current.activeSecondaryFor(product),
                    glow = finishColor.copy(alpha = 0.28f)
                ),
                snackbarMessage = "Added ${product.name} to your Cloud Bag",
                checkoutFeedback = CheckoutFeedback.Idle
            )
        }
    }

    // Atomic batch add so snackbar and cart badge update once cleanly
    fun addMixologyPairingToCart(rec: MixologyRecommendation) {
        _uiState.update { current ->
            val itemsToAdd = buildList {
                add(rec.primaryProduct)
                if (rec.companionProduct.id != rec.primaryProduct.id) {
                    add(rec.companionProduct)
                }
                if (current.userRegion == UserRegion.INTERNATIONAL && rec.intlVapePairing != null) {
                    add(rec.intlVapePairing)
                }
            }
            var updatedCart = current.cartItems
            itemsToAdd.forEach { prod ->
                updatedCart = mergeCartItem(
                    updatedCart,
                    prod,
                    1,
                    current.activeSwatchNameFor(prod),
                    current.activePrimaryFor(prod)
                )
            }
            current.copy(
                cartItems = updatedCart,
                activeFlavorTheme = FlavorColorTheme(
                    id = "mix-${rec.blendName}",
                    name = rec.blendName,
                    primary = rec.themePrimary,
                    secondary = rec.themeSecondary,
                    glow = rec.themePrimary.copy(alpha = 0.28f)
                ),
                snackbarMessage = "Added \"${rec.blendName}\" (${itemsToAdd.size} items) to bag",
                checkoutFeedback = CheckoutFeedback.Idle
            )
        }
    }

    private fun mergeCartItem(
        list: List<CartItem>,
        product: Product,
        quantity: Int,
        finishName: String?,
        finishColor: Color
    ): List<CartItem> {
        val existing = list.find { it.product.id == product.id && it.selectedFinishName == finishName }
        return if (existing != null) {
            list.map {
                if (it.product.id == product.id && it.selectedFinishName == finishName) {
                    it.copy(quantity = it.quantity + quantity)
                } else {
                    it
                }
            }
        } else {
            list + CartItem(
                product = product,
                quantity = quantity,
                selectedFinishName = finishName,
                selectedFinishColor = finishColor
            )
        }
    }

    fun incrementCartItem(productId: String, finishName: String?) {
        _uiState.update { current ->
            current.copy(
                cartItems = current.cartItems.map {
                    if (it.product.id == productId && it.selectedFinishName == finishName) {
                        it.copy(quantity = it.quantity + 1)
                    } else it
                },
                checkoutFeedback = CheckoutFeedback.Idle
            )
        }
    }

    fun decrementCartItem(productId: String, finishName: String?) {
        _uiState.update { current ->
            current.copy(
                cartItems = current.cartItems.mapNotNull {
                    if (it.product.id == productId && it.selectedFinishName == finishName) {
                        if (it.quantity > 1) it.copy(quantity = it.quantity - 1) else null
                    } else {
                        it
                    }
                },
                checkoutFeedback = CheckoutFeedback.Idle
            )
        }
    }

    fun removeCartItem(productId: String, finishName: String?) {
        _uiState.update { current ->
            current.copy(
                cartItems = current.cartItems.filterNot {
                    it.product.id == productId && it.selectedFinishName == finishName
                },
                checkoutFeedback = CheckoutFeedback.Idle
            )
        }
    }

    fun removeRestrictedVapeItems() {
        _uiState.update { current ->
            current.copy(
                cartItems = current.cartItems.filterNot { it.product.category.isVapeRestrictedInIndia },
                checkoutFeedback = CheckoutFeedback.Idle,
                snackbarMessage = "Removed restricted electronic vape items."
            )
        }
    }

    fun openCartDrawer() {
        _uiState.update { it.copy(showCartDrawer = true, checkoutFeedback = CheckoutFeedback.Idle) }
    }

    fun closeCartDrawer() {
        _uiState.update { it.copy(showCartDrawer = false, showCheckoutStep = false) }
    }

    fun openCheckoutStep() {
        _uiState.update { it.copy(showCheckoutStep = true, checkoutFeedback = CheckoutFeedback.Idle) }
    }

    fun backToCartList() {
        _uiState.update { it.copy(showCheckoutStep = false, checkoutFeedback = CheckoutFeedback.Idle) }
    }

    fun updateShippingPostalCode(code: String) {
        _uiState.update { it.copy(shippingPostalCode = code, checkoutFeedback = CheckoutFeedback.Idle) }
    }

    fun updateShippingCity(city: String) {
        _uiState.update { it.copy(shippingCity = city, checkoutFeedback = CheckoutFeedback.Idle) }
    }

    fun toggleDeliveryAdultConfirmed(confirmed: Boolean) {
        _uiState.update { it.copy(deliveryAdultConfirmed = confirmed, checkoutFeedback = CheckoutFeedback.Idle) }
    }

    fun submitPreCheckoutCompliance() {
        val state = _uiState.value
        val postal = state.shippingPostalCode.trim()
        val city = state.shippingCity.trim()

        if (state.cartItems.isEmpty()) {
            _uiState.update {
                it.copy(checkoutFeedback = CheckoutFeedback.ValidationError("Your bag is empty."))
            }
            return
        }
        if (postal.length < 4 || city.length < 2) {
            _uiState.update {
                it.copy(
                    checkoutFeedback = CheckoutFeedback.ValidationError(
                        "Enter a valid city and postal / pincode to verify jurisdiction compliance."
                    )
                )
            }
            return
        }
        val looksLikeIndianPincode = Regex("^[1-8][0-9]{5}$").matches(postal)
        val restricted = state.restrictedItemsInCart
        if (restricted.isNotEmpty() && (looksLikeIndianPincode || state.userRegion == UserRegion.INDIA)) {
            _uiState.update {
                it.copy(
                    checkoutFeedback = CheckoutFeedback.BlockedIndiaPeca(
                        restricted.map { item -> item.product.name }
                    )
                )
            }
            return
        }
        if (!state.deliveryAdultConfirmed) {
            _uiState.update {
                it.copy(
                    checkoutFeedback = CheckoutFeedback.ValidationError(
                        "Please confirm 21+ government ID verification on delivery."
                    )
                )
            }
            return
        }

        val orderCode = "PST-" + UUID.randomUUID().toString().take(6).uppercase()
        val total = state.cartSubtotalFormatted
        val count = state.cartItemCount
        _uiState.update {
            it.copy(
                cartItems = emptyList(),
                checkoutFeedback = CheckoutFeedback.Confirmed(
                    orderCode = orderCode,
                    destination = "$city ($postal)",
                    totalFormatted = total,
                    itemCount = count
                )
            )
        }
    }

    // Mixology Concierge controls — automatically shifts global flavor glow!
    fun selectMood(mood: MixologyMood) {
        _uiState.update { current ->
            val rec = CatalogData.buildRecommendation(mood, current.selectedIntensity, current.selectedStyle, current.userRegion)
            current.copy(
                selectedMood = mood,
                activeFlavorTheme = FlavorColorTheme(
                    id = "mood-${mood.name}",
                    name = rec.blendName,
                    primary = rec.themePrimary,
                    secondary = rec.themeSecondary,
                    glow = rec.themePrimary.copy(alpha = 0.28f)
                )
            )
        }
    }

    fun selectIntensity(intensity: MixologyIntensity) {
        _uiState.update { it.copy(selectedIntensity = intensity) }
    }

    fun selectSessionStyle(style: SessionStyle) {
        _uiState.update { it.copy(selectedStyle = style) }
    }

    // Community Wall
    fun openLeaveStoryModal() {
        _uiState.update { it.copy(showLeaveStoryModal = true) }
    }

    fun closeLeaveStoryModal() {
        _uiState.update { it.copy(showLeaveStoryModal = false) }
    }

    fun submitTrailStory(
        author: String,
        city: String,
        pairingTitle: String,
        reviewText: String,
        rating: Int
    ) {
        val state = _uiState.value
        val newStory = TrailStory(
            id = "usr-${UUID.randomUUID().toString().take(8)}",
            author = author.trim().ifEmpty { "Trail Member" },
            city = city.trim().ifEmpty { if (state.userRegion == UserRegion.INDIA) "Mumbai" else "Global" },
            pairingTitle = pairingTitle.trim().ifEmpty { "Signature House Blend" },
            reviewText = reviewText.trim(),
            rating = rating.coerceIn(1, 5),
            regionTag = state.userRegion.code,
            isUserCreated = true
        )
        viewModelScope.launch {
            prefsRepo.appendUserStory(newStory, state.userStories)
        }
        _uiState.update {
            it.copy(
                userStories = listOf(newStory) + it.userStories,
                showLeaveStoryModal = false,
                snackbarMessage = "Your story is live on the Trail Wall!"
            )
        }
    }

    fun dismissSnackbar() {
        _uiState.update { it.copy(snackbarMessage = null) }
    }

    fun dismissComplianceBanner() {
        _uiState.update { it.copy(complianceNoticeBanner = null) }
    }
}
