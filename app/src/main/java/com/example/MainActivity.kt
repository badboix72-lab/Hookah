package com.example

import android.graphics.Color as AndroidColor
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.SystemBarStyle
import androidx.activity.compose.BackHandler
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.animation.AnimatedVisibility
import androidx.compose.animation.animateColorAsState
import androidx.compose.animation.core.tween
import androidx.compose.animation.fadeIn
import androidx.compose.animation.fadeOut
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.BoxWithConstraints
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.WindowInsets
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.navigationBars
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.widthIn
import androidx.compose.foundation.layout.windowInsetsPadding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.rememberLazyListState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.outlined.AutoAwesome
import androidx.compose.material.icons.outlined.Bolt
import androidx.compose.material.icons.outlined.Explore
import androidx.compose.material.icons.outlined.Forum
import androidx.compose.material.icons.outlined.LocalBar
import androidx.compose.material.icons.rounded.AutoAwesome
import androidx.compose.material.icons.rounded.Bolt
import androidx.compose.material.icons.rounded.Explore
import androidx.compose.material.icons.rounded.Forum
import androidx.compose.material.icons.rounded.LocalBar
import androidx.compose.material.icons.rounded.Shield
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.NavigationBar
import androidx.compose.material3.NavigationBarItem
import androidx.compose.material3.NavigationBarItemDefaults
import androidx.compose.material3.NavigationRail
import androidx.compose.material3.NavigationRailItem
import androidx.compose.material3.NavigationRailItemDefaults
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Snackbar
import androidx.compose.material3.SnackbarHost
import androidx.compose.material3.SnackbarHostState
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.derivedStateOf
import androidx.compose.runtime.getValue
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.lifecycle.viewmodel.compose.viewModel
import com.example.model.AppSection
import com.example.model.UserRegion
import com.example.ui.components.AgeRegionGateModal
import com.example.ui.components.AnimatedVaporTrailsBackdrop
import com.example.ui.components.CartComplianceSheet
import com.example.ui.components.FlavorMatrixSection
import com.example.ui.components.GlassCard
import com.example.ui.components.GlassSecondaryButton
import com.example.ui.components.HeroSection
import com.example.ui.components.LeaveYourMarkDialog
import com.example.ui.components.MixologyConciergeSection
import com.example.ui.components.ProductDetailBottomSheet
import com.example.ui.components.TopComplianceBar
import com.example.ui.components.TrailStoriesSection
import com.example.ui.components.VapesSection
import com.example.ui.theme.LuxuryGold
import com.example.ui.theme.MistMuted
import com.example.ui.theme.MistSecondary
import com.example.ui.theme.ObsidianBorder
import com.example.ui.theme.ObsidianGlassStrong
import com.example.ui.theme.ObsidianVoid
import com.example.ui.theme.PuffySmokeTrailsTheme
import com.example.ui.theme.PureMist
import com.example.viewmodel.StoreViewModel
import kotlinx.coroutines.launch

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge(
            statusBarStyle = SystemBarStyle.dark(AndroidColor.TRANSPARENT),
            navigationBarStyle = SystemBarStyle.dark(AndroidColor.TRANSPARENT)
        )
        setContent {
            PuffySmokeTrailsTheme {
                PuffySmokeTrailsApp()
            }
        }
    }
}

private data class NavDestination(
    val section: AppSection,
    val label: String,
    val selectedIcon: ImageVector,
    val unselectedIcon: ImageVector,
    val listIndex: Int
)

private val appDestinations = listOf(
    NavDestination(AppSection.EXPLORE, "Explore", Icons.Rounded.Explore, Icons.Outlined.Explore, 0),
    NavDestination(AppSection.FLAVORS, "Flavors", Icons.Rounded.LocalBar, Icons.Outlined.LocalBar, 1),
    NavDestination(AppSection.VAPES, "Vapes", Icons.Rounded.Bolt, Icons.Outlined.Bolt, 2),
    NavDestination(AppSection.MIXOLOGY, "Mix", Icons.Rounded.AutoAwesome, Icons.Outlined.AutoAwesome, 3),
    NavDestination(AppSection.STORIES, "Stories", Icons.Rounded.Forum, Icons.Outlined.Forum, 4)
)

@Composable
fun PuffySmokeTrailsApp(
    viewModel: StoreViewModel = viewModel()
) {
    val state by viewModel.uiState.collectAsStateWithLifecycle()
    val listState = rememberLazyListState()
    val scope = rememberCoroutineScope()
    val snackbarHostState = remember { SnackbarHostState() }

    val activeAccent by animateColorAsState(
        targetValue = state.activeFlavorTheme.primary,
        animationSpec = tween(550),
        label = "global_accent"
    )

    LaunchedEffect(state.snackbarMessage) {
        val msg = state.snackbarMessage
        if (msg != null) {
            snackbarHostState.showSnackbar(msg)
            viewModel.dismissSnackbar()
        }
    }

    val currentSection by remember {
        derivedStateOf {
            when (listState.firstVisibleItemIndex) {
                0 -> AppSection.EXPLORE
                1 -> AppSection.FLAVORS
                2 -> AppSection.VAPES
                3 -> AppSection.MIXOLOGY
                else -> AppSection.STORIES
            }
        }
    }

    BackHandler(enabled = state.showCartDrawer) {
        if (state.showCheckoutStep) viewModel.backToCartList() else viewModel.closeCartDrawer()
    }
    BackHandler(enabled = state.selectedProductDetail != null) {
        viewModel.closeProductDetail()
    }
    BackHandler(enabled = state.showLeaveStoryModal) {
        viewModel.closeLeaveStoryModal()
    }

    BoxWithConstraints(
        modifier = Modifier
            .fillMaxSize()
            .background(ObsidianVoid)
    ) {
        val isWideLayout = maxWidth >= 700.dp

        // Full-bleed Ambient Vapor Trails Canvas Backdrop colored by active flavor!
        AnimatedVaporTrailsBackdrop(
            modifier = Modifier.fillMaxSize(),
            intensity = 0.88f,
            primaryColor = state.activeFlavorTheme.primary,
            secondaryColor = state.activeFlavorTheme.secondary,
            tertiaryColor = if (state.userRegion == UserRegion.INDIA) LuxuryGold else Color(0xFFF15BB5)
        )

        Row(modifier = Modifier.fillMaxSize()) {
            if (isWideLayout) {
                NavigationRail(
                    containerColor = ObsidianGlassStrong,
                    contentColor = PureMist,
                    modifier = Modifier
                        .fillMaxHeight()
                        .windowInsetsPadding(WindowInsets.navigationBars)
                ) {
                    Spacer(Modifier.height(72.dp))
                    appDestinations.forEach { dest ->
                        val selected = currentSection == dest.section
                        NavigationRailItem(
                            selected = selected,
                            onClick = {
                                scope.launch { listState.animateScrollToItem(dest.listIndex) }
                            },
                            icon = {
                                Icon(
                                    imageVector = if (selected) dest.selectedIcon else dest.unselectedIcon,
                                    contentDescription = dest.label
                                )
                            },
                            label = {
                                Text(
                                    text = dest.label,
                                    style = MaterialTheme.typography.labelSmall,
                                    maxLines = 1,
                                    softWrap = false
                                )
                            },
                            colors = NavigationRailItemDefaults.colors(
                                selectedIconColor = ObsidianVoid,
                                selectedTextColor = activeAccent,
                                indicatorColor = activeAccent,
                                unselectedIconColor = MistSecondary,
                                unselectedTextColor = MistMuted
                            ),
                            modifier = Modifier.testTag("nav_rail_${dest.section.name.lowercase()}")
                        )
                    }
                }
            }

            Scaffold(
                containerColor = Color.Transparent,
                contentWindowInsets = WindowInsets(0, 0, 0, 0),
                topBar = {
                    TopComplianceBar(
                        region = state.userRegion,
                        currency = state.intlCurrency,
                        cartCount = state.cartItemCount,
                        complianceNoticeBanner = state.complianceNoticeBanner,
                        onToggleRegion = viewModel::toggleRegionQuick,
                        onOpenCart = viewModel::openCartDrawer,
                        onOpenGate = viewModel::reopenAgeGate,
                        onDismissBanner = viewModel::dismissComplianceBanner
                    )
                },
                bottomBar = {
                    if (!isWideLayout) {
                        NavigationBar(
                            containerColor = ObsidianGlassStrong,
                            contentColor = PureMist,
                            windowInsets = WindowInsets.navigationBars,
                            modifier = Modifier.border(0.7.dp, ObsidianBorder)
                        ) {
                            appDestinations.forEach { dest ->
                                val selected = currentSection == dest.section
                                NavigationBarItem(
                                    selected = selected,
                                    onClick = {
                                        scope.launch { listState.animateScrollToItem(dest.listIndex) }
                                    },
                                    icon = {
                                        Icon(
                                            imageVector = if (selected) dest.selectedIcon else dest.unselectedIcon,
                                            contentDescription = dest.label,
                                            modifier = Modifier.size(21.dp)
                                        )
                                    },
                                    label = {
                                        Text(
                                            text = dest.label,
                                            style = MaterialTheme.typography.labelSmall.copy(
                                                fontSize = 9.5.sp
                                            ),
                                            maxLines = 1,
                                            softWrap = false
                                        )
                                    },
                                    colors = NavigationBarItemDefaults.colors(
                                        selectedIconColor = ObsidianVoid,
                                        selectedTextColor = activeAccent,
                                        indicatorColor = activeAccent,
                                        unselectedIconColor = MistSecondary,
                                        unselectedTextColor = MistMuted
                                    ),
                                    modifier = Modifier.testTag("nav_bar_${dest.section.name.lowercase()}")
                                )
                            }
                        }
                    }
                },
                snackbarHost = {
                    SnackbarHost(hostState = snackbarHostState) { data ->
                        Snackbar(
                            snackbarData = data,
                            containerColor = ObsidianGlassStrong,
                            contentColor = activeAccent,
                            shape = RoundedCornerShape(16.dp),
                            modifier = Modifier.border(
                                1.dp,
                                activeAccent.copy(alpha = 0.5f),
                                RoundedCornerShape(16.dp)
                            )
                        )
                    }
                }
            ) { innerPadding ->
                LazyColumn(
                    state = listState,
                    contentPadding = PaddingValues(
                        top = innerPadding.calculateTopPadding(),
                        bottom = innerPadding.calculateBottomPadding() + 28.dp
                    ),
                    horizontalAlignment = Alignment.CenterHorizontally,
                    modifier = Modifier.fillMaxSize()
                ) {
                    // 0: Hero Section with live flavor color mood bar
                    item(key = "hero") {
                        HeroSection(
                            region = state.userRegion,
                            activeTheme = state.activeFlavorTheme,
                            onSelectFlavorTheme = viewModel::selectFlavorTheme,
                            onExploreFlavors = {
                                scope.launch { listState.animateScrollToItem(1) }
                            },
                            onOpenVapes = {
                                scope.launch { listState.animateScrollToItem(2) }
                            },
                            onBuildSetup = {
                                scope.launch { listState.animateScrollToItem(3) }
                            },
                            modifier = Modifier.widthIn(max = 920.dp)
                        )
                    }

                    // 1: Interactive Hookah & Flavor Matrix
                    item(key = "flavors") {
                        FlavorMatrixSection(
                            region = state.userRegion,
                            currency = state.intlCurrency,
                            categories = state.visibleCategories,
                            selectedCategory = state.selectedCategory,
                            searchQuery = state.searchQuery,
                            products = state.filteredProducts,
                            selectedSwatches = state.selectedProductSwatches,
                            onSelectCategory = viewModel::selectCategory,
                            onSearchChange = viewModel::updateSearchQuery,
                            onSelectSwatch = viewModel::selectProductSwatch,
                            onProductClick = viewModel::openProductDetail,
                            onQuickAdd = { product -> viewModel.addToCart(product, 1) },
                            onCurrencyChange = viewModel::selectIntlCurrency,
                            isWideLayout = isWideLayout,
                            modifier = Modifier.widthIn(max = 920.dp)
                        )
                    }

                    // 2: Dedicated Vapes & Pod Collection Section
                    item(key = "vapes") {
                        VapesSection(
                            region = state.userRegion,
                            currency = state.intlCurrency,
                            selectedVapeFilter = state.selectedVapeFilter,
                            vapeProducts = state.vapeProducts,
                            selectedSwatches = state.selectedProductSwatches,
                            onSelectFilter = viewModel::selectVapeFilter,
                            onSelectSwatch = viewModel::selectProductSwatch,
                            onProductClick = viewModel::openProductDetail,
                            onQuickAdd = { product -> viewModel.addToCart(product, 1) },
                            onSwitchToInternational = {
                                viewModel.switchRegion(UserRegion.INTERNATIONAL)
                            },
                            isWideLayout = isWideLayout,
                            modifier = Modifier.widthIn(max = 920.dp)
                        )
                    }

                    // 3: AI Mixology & Setup Concierge
                    item(key = "mixology") {
                        MixologyConciergeSection(
                            region = state.userRegion,
                            currency = state.intlCurrency,
                            selectedMood = state.selectedMood,
                            selectedIntensity = state.selectedIntensity,
                            selectedStyle = state.selectedStyle,
                            recommendation = state.recommendation,
                            onSelectMood = viewModel::selectMood,
                            onSelectIntensity = viewModel::selectIntensity,
                            onSelectStyle = viewModel::selectSessionStyle,
                            onAddPairing = viewModel::addMixologyPairingToCart,
                            modifier = Modifier.widthIn(max = 920.dp)
                        )
                    }

                    // 4: Trail Stories & Community Wall
                    item(key = "stories") {
                        TrailStoriesSection(
                            stories = state.allStories,
                            onLeaveMarkClick = viewModel::openLeaveStoryModal,
                            modifier = Modifier.widthIn(max = 920.dp)
                        )
                    }

                    // 5: Footer Compliance Card
                    item(key = "footer") {
                        Column(
                            modifier = Modifier
                                .fillMaxWidth()
                                .widthIn(max = 920.dp)
                                .padding(horizontal = 16.dp, vertical = 14.dp)
                        ) {
                            GlassCard(
                                modifier = Modifier.fillMaxWidth(),
                                cornerRadius = 22.dp
                            ) {
                                Column(
                                    modifier = Modifier
                                        .fillMaxWidth()
                                        .padding(18.dp),
                                    horizontalAlignment = Alignment.CenterHorizontally,
                                    verticalArrangement = Arrangement.spacedBy(10.dp)
                                ) {
                                    Icon(
                                        imageVector = Icons.Rounded.Shield,
                                        contentDescription = "Compliance shield",
                                        tint = if (state.userRegion == UserRegion.INDIA) LuxuryGold else activeAccent,
                                        modifier = Modifier.size(22.dp)
                                    )
                                    Text(
                                        text = if (state.userRegion == UserRegion.INDIA) {
                                            stringResource(R.string.warning_india_full)
                                        } else {
                                            stringResource(R.string.warning_intl_full)
                                        },
                                        style = MaterialTheme.typography.bodySmall.copy(
                                            color = MistSecondary,
                                            lineHeight = 16.sp
                                        ),
                                        textAlign = TextAlign.Center
                                    )
                                    GlassSecondaryButton(
                                        text = "Review 21+ & Region Gate",
                                        onClick = viewModel::reopenAgeGate,
                                        modifier = Modifier.testTag("footer_reopen_gate_button")
                                    )
                                    Text(
                                        text = "© Puffy Smoke Trails · 8th Edition Experience",
                                        style = MaterialTheme.typography.labelSmall.copy(color = MistMuted)
                                    )
                                }
                            }
                        }
                    }
                }
            }
        }

        // Prevent unverified flash while DataStore preferences load on launch
        if (!state.isPrefsLoaded) {
            Box(
                modifier = Modifier
                    .fillMaxSize()
                    .background(ObsidianVoid)
            )
        }

        // Mandatory Entry 21+ Age & Jurisdiction Gate Overlay
        AnimatedVisibility(
            visible = state.isPrefsLoaded && state.showAgeGateModal,
            enter = fadeIn(),
            exit = fadeOut()
        ) {
            AgeRegionGateModal(
                initialRegion = state.userRegion,
                initialCurrency = state.intlCurrency,
                isDenied = state.ageGateDenied,
                onConfirmEnter = viewModel::confirmAgeAndEnter,
                onDeny = viewModel::denyAgeGate,
                onResetDeny = viewModel::resetAgeDeny
            )
        }
    }

    val detailProduct = state.selectedProductDetail
    if (detailProduct != null) {
        ProductDetailBottomSheet(
            product = detailProduct,
            region = state.userRegion,
            currency = state.intlCurrency,
            activeSwatch = state.selectedProductSwatches[detailProduct.id],
            onSelectSwatch = viewModel::selectProductSwatch,
            onDismiss = viewModel::closeProductDetail,
            onAddWithQuantity = viewModel::addToCart
        )
    }

    if (state.showLeaveStoryModal) {
        LeaveYourMarkDialog(
            onDismiss = viewModel::closeLeaveStoryModal,
            onSubmit = viewModel::submitTrailStory
        )
    }

    if (state.showCartDrawer) {
        CartComplianceSheet(
            region = state.userRegion,
            currency = state.intlCurrency,
            cartItems = state.cartItems,
            subtotalFormatted = state.cartSubtotalFormatted,
            showCheckoutStep = state.showCheckoutStep,
            shippingPostalCode = state.shippingPostalCode,
            shippingCity = state.shippingCity,
            deliveryAdultConfirmed = state.deliveryAdultConfirmed,
            checkoutFeedback = state.checkoutFeedback,
            onDismiss = viewModel::closeCartDrawer,
            onIncrement = viewModel::incrementCartItem,
            onDecrement = viewModel::decrementCartItem,
            onRemove = viewModel::removeCartItem,
            onRemoveRestricted = viewModel::removeRestrictedVapeItems,
            onProceedToCheckout = viewModel::openCheckoutStep,
            onBackToCart = viewModel::backToCartList,
            onPostalCodeChange = viewModel::updateShippingPostalCode,
            onCityChange = viewModel::updateShippingCity,
            onAdultConfirmToggle = viewModel::toggleDeliveryAdultConfirmed,
            onSubmitCompliance = viewModel::submitPreCheckoutCompliance
        )
    }
}
