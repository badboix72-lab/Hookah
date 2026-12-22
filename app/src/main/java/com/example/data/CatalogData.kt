package com.example.data

import androidx.compose.ui.graphics.Color
import com.example.R
import com.example.model.AccentStyle
import com.example.model.BowlLayer
import com.example.model.FlavorColorTheme
import com.example.model.MixologyIntensity
import com.example.model.MixologyMood
import com.example.model.MixologyRecommendation
import com.example.model.Product
import com.example.model.ProductCategory
import com.example.model.SensoryProfile
import com.example.model.SessionStyle
import com.example.model.TrailStory
import com.example.model.UserRegion

object CatalogData {

    // Global Flavor-Reactive Palette Presets (User can tap these directly in Hero / Showcase)
    val blueRazzTheme = FlavorColorTheme(
        id = "blue_razz",
        name = "Blue Razz",
        primary = Color(0xFF00F5D4),
        secondary = Color(0xFF00BBF9),
        glow = Color(0x3800F5D4)
    )
    val paanRoseTheme = FlavorColorTheme(
        id = "paan_rose",
        name = "Paan Rose",
        primary = Color(0xFFF15BB5),
        secondary = Color(0xFFFF6B9D),
        glow = Color(0x38F15BB5)
    )
    val saffronGoldTheme = FlavorColorTheme(
        id = "saffron_gold",
        name = "Saffron Gold",
        primary = Color(0xFFFFB703),
        secondary = Color(0xFFFB8500),
        glow = Color(0x38FFB703)
    )
    val doubleAppleTheme = FlavorColorTheme(
        id = "double_apple",
        name = "Double Apple",
        primary = Color(0xFFFF4D6D),
        secondary = Color(0xFF2CE5A7),
        glow = Color(0x38FF4D6D)
    )
    val grapeFrostTheme = FlavorColorTheme(
        id = "grape_frost",
        name = "Sakura Grape",
        primary = Color(0xFFA855F7),
        secondary = Color(0xFFE879F9),
        glow = Color(0x38A855F7)
    )
    val watermelonTheme = FlavorColorTheme(
        id = "watermelon",
        name = "Watermelon",
        primary = Color(0xFFFF4D8D),
        secondary = Color(0xFFFF8FA3),
        glow = Color(0x38FF4D8D),
        isVapeOnly = true
    )
    val mangoPeachTheme = FlavorColorTheme(
        id = "mango_peach",
        name = "Mango Peach",
        primary = Color(0xFFFF9F1C),
        secondary = Color(0xFFFFBF69),
        glow = Color(0x38FF9F1C),
        isVapeOnly = true
    )
    val emeraldMintTheme = FlavorColorTheme(
        id = "emerald_mint",
        name = "Arctic Mint",
        primary = Color(0xFF10F5A0),
        secondary = Color(0xFF00D2FF),
        glow = Color(0x3810F5A0)
    )

    // Hookah finish color swatches
    val hookahSwatches = listOf(
        FlavorColorTheme("brass_gold", "Imperial Gold", Color(0xFFFFB703), Color(0xFFFB8500), Color(0x38FFB703)),
        FlavorColorTheme("obsidian_cyan", "Cyan Crystal", Color(0xFF00F5D4), Color(0xFF00BBF9), Color(0x3800F5D4)),
        FlavorColorTheme("royal_violet", "Amethyst Smoke", Color(0xFF9B5DE5), Color(0xFFE879F9), Color(0x389B5DE5)),
        FlavorColorTheme("rose_bronze", "Rose Amber", Color(0xFFFF4D6D), Color(0xFFFFB703), Color(0x38FF4D6D))
    )

    // Vape shell color swatches
    val vapeSwatches = listOf(
        FlavorColorTheme("vp_cyan", "Glacial Cyan", Color(0xFF00E5FF), Color(0xFF7B2CBF), Color(0x3800E5FF), true),
        FlavorColorTheme("vp_pink", "Lush Berry", Color(0xFFFF4D8D), Color(0xFFFF8FA3), Color(0x38FF4D8D), true),
        FlavorColorTheme("vp_mango", "Sunset Mango", Color(0xFFFF9F1C), Color(0xFFFFBF69), Color(0x38FF9F1C), true),
        FlavorColorTheme("vp_grape", "Ultraviolet", Color(0xFFA855F7), Color(0xFFE879F9), Color(0x38A855F7), true),
        FlavorColorTheme("vp_mint", "Emerald Ice", Color(0xFF10F5A0), Color(0xFF00D2FF), Color(0x3810F5A0), true)
    )

    val heroFlavorThemes: List<FlavorColorTheme> = listOf(
        blueRazzTheme,
        saffronGoldTheme,
        paanRoseTheme,
        doubleAppleTheme,
        grapeFrostTheme,
        emeraldMintTheme
    )

    val allProducts: List<Product> = listOf(
        // Traditional Hookahs (India & International)
        Product(
            id = "hk-sovereign-8",
            name = "Obsidian Sovereign Brass VIII",
            subtitle = "8th Edition Signature Hookah",
            category = ProductCategory.TRADITIONAL_HOOKAH,
            description = "Hand-lathed heavy brass stem paired with smoked borosilicate crystal base, silent honeycomb diffuser, and magnetic hose port engineered for effortless lounge draws.",
            priceInr = 12490,
            priceUsd = 189.0,
            flavorNotes = listOf("Heavy Brass", "Smoked Crystal", "Silent Diffuser"),
            sensory = SensoryProfile(coolingIce = 45, sweetness = 20, cloudDensity = 96, throatHit = 38),
            imageRes = R.drawable.img_product_hookah,
            accentKey = AccentStyle.GOLD,
            primaryColor = Color(0xFFFFB703),
            secondaryColor = Color(0xFFFB8500),
            availableSwatches = hookahSwatches,
            badge = "8TH EDITION",
            specLine = "62 cm · Dual-Chamber Glass · Matte Hose",
            complianceNote = "Non-electronic traditional hardware. Adults 21+ only."
        ),
        Product(
            id = "hk-mirage-crown",
            name = "Mirage Amethyst Heritage Pipe",
            subtitle = "Artisan Hand-Engraved Column",
            category = ProductCategory.TRADITIONAL_HOOKAH,
            description = "Inspired by royal craftsmanship with deep amethyst-tinted borosilicate glass and wide-gauge stainless downstem for rich heritage molasses sessions.",
            priceInr = 9850,
            priceUsd = 149.0,
            flavorNotes = listOf("Amethyst Tint", "Engraved Brass", "Wide Draw"),
            sensory = SensoryProfile(coolingIce = 35, sweetness = 25, cloudDensity = 92, throatHit = 48),
            imageRes = R.drawable.img_product_hookah,
            accentKey = AccentStyle.VIOLET,
            primaryColor = Color(0xFF9B5DE5),
            secondaryColor = Color(0xFFE879F9),
            availableSwatches = hookahSwatches,
            badge = "HERITAGE",
            specLine = "56 cm · Artisan Clay Bowl Included",
            complianceNote = "Non-electronic traditional hardware. Adults 21+ only."
        ),
        Product(
            id = "hk-aqua-prism",
            name = "Aqua Prism Crystal Hookah",
            subtitle = "Modern Smoked Cyan Edition",
            category = ProductCategory.TRADITIONAL_HOOKAH,
            description = "Architectural minimalist hookah with iridescent cyan-anodized stem sleeve, 360° purge valve, and cool-mist glass base for silky icy sessions.",
            priceInr = 11200,
            priceUsd = 169.0,
            flavorNotes = listOf("Cyan Anodized", "360° Purge", "Ice Base"),
            sensory = SensoryProfile(coolingIce = 78, sweetness = 22, cloudDensity = 95, throatHit = 32),
            imageRes = R.drawable.img_product_hookah,
            accentKey = AccentStyle.CYAN,
            primaryColor = Color(0xFF00F5D4),
            secondaryColor = Color(0xFF00BBF9),
            availableSwatches = hookahSwatches,
            badge = "COLOR EDITION",
            specLine = "58 cm · Silicone Soft Hose · LED Base Slot",
            complianceNote = "Non-electronic traditional hardware. Adults 21+ only."
        ),
        // Compliant Herbal / Molasses Shisha Flavors (India & International)
        Product(
            id = "sh-paan-rasna",
            name = "Paan Rasna Nocturne",
            subtitle = "Herbal Zero-Nicotine Molasses",
            category = ProductCategory.SHISHA_FLAVOR,
            description = "Iconic cooling betel leaf balanced with candied fennel, sweet rosewater petals, and a crisp cardamom exhale crafted on a silky sugarcane herbal base.",
            priceInr = 890,
            priceUsd = 18.0,
            flavorNotes = listOf("Sweet Paan", "Rosewater", "Cardamom Frost"),
            sensory = SensoryProfile(coolingIce = 86, sweetness = 78, cloudDensity = 91, throatHit = 42),
            imageRes = R.drawable.img_product_shisha,
            accentKey = AccentStyle.MAGENTA,
            primaryColor = Color(0xFFF15BB5),
            secondaryColor = Color(0xFFFF6B9D),
            badge = "TOP PICK",
            specLine = "200g Tin · 0% Nicotine Herbal Base",
            complianceNote = "Zero-nicotine herbal molasses blend. COTPA statutory rules apply."
        ),
        Product(
            id = "sh-double-apple-mint",
            name = "Double Apple Mint Reserve",
            subtitle = "Classic Red & Green Anise Blend",
            category = ProductCategory.SHISHA_FLAVOR,
            description = "Crisp orchard green apple folded into caramelized red apple, subtle licorice spice, and cool garden mint leaf for long evening lounge sessions.",
            priceInr = 840,
            priceUsd = 16.5,
            flavorNotes = listOf("Double Apple", "Crisp Mint", "Sweet Anise"),
            sensory = SensoryProfile(coolingIce = 72, sweetness = 68, cloudDensity = 94, throatHit = 55),
            imageRes = R.drawable.img_product_shisha,
            accentKey = AccentStyle.MAGENTA,
            primaryColor = Color(0xFFFF4D6D),
            secondaryColor = Color(0xFF2CE5A7),
            badge = "CLASSIC",
            specLine = "200g Tin · Long-Burn Glycerin Cut",
            complianceNote = "Herbal shisha molasses. Adults 21+ only."
        ),
        Product(
            id = "sh-saffron-chai",
            name = "Kashmir Saffron Velvet",
            subtitle = "Spiced Amber Molasses Edition",
            category = ProductCategory.SHISHA_FLAVOR,
            description = "Velvety golden saffron strands steeped with crushed green cardamom, roasted pistachio warmth, and a delicate honey finish.",
            priceInr = 950,
            priceUsd = 19.5,
            flavorNotes = listOf("Saffron Gold", "Cardamom", "Honey Cream"),
            sensory = SensoryProfile(coolingIce = 24, sweetness = 82, cloudDensity = 89, throatHit = 40),
            imageRes = R.drawable.img_product_shisha,
            accentKey = AccentStyle.GOLD,
            primaryColor = Color(0xFFFFB703),
            secondaryColor = Color(0xFFFF7B00),
            badge = "LIMITED",
            specLine = "200g Tin · 0% Nicotine Herbal Base",
            complianceNote = "Zero-nicotine herbal blend. Adults 21+ only."
        ),
        Product(
            id = "sh-blue-razz-ice",
            name = "Blue Razz Glacial Trail",
            subtitle = "Icy Berry Herbal Cloud Mix",
            category = ProductCategory.SHISHA_FLAVOR,
            description = "Electric wild blueberry and tart raspberry crystals layered with sub-zero glacier mint for neon-bright aroma and pillowy thick clouds.",
            priceInr = 880,
            priceUsd = 17.5,
            flavorNotes = listOf("Blue Razz", "Glacier Ice", "Wild Berry"),
            sensory = SensoryProfile(coolingIce = 94, sweetness = 80, cloudDensity = 95, throatHit = 36),
            imageRes = R.drawable.img_product_shisha,
            accentKey = AccentStyle.CYAN,
            primaryColor = Color(0xFF00F5D4),
            secondaryColor = Color(0xFF00BBF9),
            badge = "TRENDING",
            specLine = "200g Tin · Cold-Infused Aroma",
            complianceNote = "Herbal shisha blend. Adults 21+ only."
        ),
        Product(
            id = "sh-emerald-mint",
            name = "Arctic Emerald Mint Freeze",
            subtitle = "Pure Cooling Botanical Cut",
            category = ProductCategory.SHISHA_FLAVOR,
            description = "Triple-distilled crisp spearmint and sweet peppermint frost crafted specifically for mixing or refreshing solo palate-cleanser bowls.",
            priceInr = 820,
            priceUsd = 15.5,
            flavorNotes = listOf("Spearmint", "Arctic Frost", "Clean Exhale"),
            sensory = SensoryProfile(coolingIce = 99, sweetness = 42, cloudDensity = 90, throatHit = 48),
            imageRes = R.drawable.img_product_shisha,
            accentKey = AccentStyle.CYAN,
            primaryColor = Color(0xFF10F5A0),
            secondaryColor = Color(0xFF00D2FF),
            badge = "ICE MIX",
            specLine = "200g Tin · 0% Nicotine Herbal Base",
            complianceNote = "Zero-nicotine herbal blend. Adults 21+ only."
        ),
        // Coals & Accessories (India & International)
        Product(
            id = "ac-coco-ember",
            name = "Hexa Coco Ember Cubes",
            subtitle = "Ultra-Low Ash Coconut Charcoal",
            category = ProductCategory.CHARCOAL_ACCESSORY,
            description = "100% natural pressed coconut shell cubes engineered for 85-minute steady radiant heat with zero chemical spark or bitter aftertaste.",
            priceInr = 650,
            priceUsd = 14.0,
            flavorNotes = listOf("Low Ash <2%", "85 Min Burn", "Odorless Heat"),
            sensory = SensoryProfile(coolingIce = 10, sweetness = 5, cloudDensity = 98, throatHit = 20),
            imageRes = R.drawable.img_product_hookah,
            accentKey = AccentStyle.GOLD,
            primaryColor = Color(0xFFFF6D00),
            secondaryColor = Color(0xFFFFB703),
            specLine = "72 Cubes · 26mm Lounge Grade",
            complianceNote = "Natural coconut shell accessory. Keep ventilated."
        ),
        // INTERNATIONAL-ONLY VAPE & POD SKUS (Strictly purged when userRegion == UserRegion.INDIA)
        Product(
            id = "vp-nebula-8000",
            name = "Nebula Pulse 8000 Puff",
            subtitle = "Blue Razz Glacial Disposable",
            category = ProductCategory.DISPOSABLE_VAPE,
            description = "Dual-mesh ceramic atomizer delivering razor-sharp Blue Razz Ice vapor with an anodized obsidian shell and glowing cyan-to-violet power strip.",
            priceInr = 0,
            priceUsd = 26.0,
            flavorNotes = listOf("Blue Razz Ice", "Dual Mesh", "USB-C Recharge"),
            sensory = SensoryProfile(coolingIce = 92, sweetness = 76, cloudDensity = 84, throatHit = 68),
            imageRes = R.drawable.img_product_vape,
            accentKey = AccentStyle.CYAN,
            primaryColor = Color(0xFF00E5FF),
            secondaryColor = Color(0xFF00BBF9),
            availableSwatches = vapeSwatches,
            badge = "INTL ONLY",
            specLine = "8000 Puffs · 20mg/mL Salt · Dual Mesh",
            complianceNote = "WARNING: Contains nicotine. Prohibited in India (PECA 2019).",
            isHerbalOrTraditional = false,
            nicotineMg = 20
        ),
        Product(
            id = "vp-lush-watermelon",
            name = "Lush Watermelon Prism",
            subtitle = "Ruby Berry Mesh Disposable",
            category = ProductCategory.DISPOSABLE_VAPE,
            description = "Sun-ripened ruby watermelon chilled with crisp polar mist inside a featherweight rose-pink holographic edition silhouette.",
            priceInr = 0,
            priceUsd = 24.5,
            flavorNotes = listOf("Lush Watermelon", "Polar Chill", "Silky Draw"),
            sensory = SensoryProfile(coolingIce = 88, sweetness = 88, cloudDensity = 80, throatHit = 62),
            imageRes = R.drawable.img_product_vape,
            accentKey = AccentStyle.MAGENTA,
            primaryColor = Color(0xFFFF4D8D),
            secondaryColor = Color(0xFFFF8FA3),
            availableSwatches = vapeSwatches,
            badge = "BESTSELLER",
            specLine = "6500 Puffs · 20mg/mL Salt · Smart Display",
            complianceNote = "WARNING: Contains nicotine. Prohibited in India (PECA 2019).",
            isHerbalOrTraditional = false,
            nicotineMg = 20
        ),
        Product(
            id = "vp-mango-peach",
            name = "Mango Peach Sunset 9000",
            subtitle = "Tropical Amber Disposable",
            category = ProductCategory.DISPOSABLE_VAPE,
            description = "Golden Alphonso mango fused with nectar-sweet white peach in a glowing sunset amber anodized shell with turbo boost airflow.",
            priceInr = 0,
            priceUsd = 27.5,
            flavorNotes = listOf("Alphonso Mango", "White Peach", "Turbo Mode"),
            sensory = SensoryProfile(coolingIce = 68, sweetness = 94, cloudDensity = 86, throatHit = 58),
            imageRes = R.drawable.img_product_vape,
            accentKey = AccentStyle.GOLD,
            primaryColor = Color(0xFFFF9F1C),
            secondaryColor = Color(0xFFFFBF69),
            availableSwatches = vapeSwatches,
            badge = "NEW DROP",
            specLine = "9000 Puffs · 20mg/mL Salt · Mesh Turbo",
            complianceNote = "WARNING: Contains nicotine. Prohibited in India (PECA 2019).",
            isHerbalOrTraditional = false,
            nicotineMg = 20
        ),
        Product(
            id = "vp-sakura-grape",
            name = "Sakura Grape Frost 8000",
            subtitle = "Ultraviolet Blossom Disposable",
            category = ProductCategory.DISPOSABLE_VAPE,
            description = "Velvety Kyoho grape dipped in delicate cherry blossom aroma and sub-zero frost, wrapped in a radiant ultraviolet chassis.",
            priceInr = 0,
            priceUsd = 26.5,
            flavorNotes = listOf("Kyoho Grape", "Sakura Mist", "Icy Finish"),
            sensory = SensoryProfile(coolingIce = 84, sweetness = 82, cloudDensity = 83, throatHit = 64),
            imageRes = R.drawable.img_product_vape,
            accentKey = AccentStyle.VIOLET,
            primaryColor = Color(0xFFA855F7),
            secondaryColor = Color(0xFFE879F9),
            availableSwatches = vapeSwatches,
            badge = "8TH EDITION",
            specLine = "8000 Puffs · 20mg/mL Salt · OLED Gauge",
            complianceNote = "WARNING: Contains nicotine. Prohibited in India (PECA 2019).",
            isHerbalOrTraditional = false,
            nicotineMg = 20
        ),
        Product(
            id = "pod-aura-pro",
            name = "Aura X Obsidian Pod Kit",
            subtitle = "Precision Airflow Pod System",
            category = ProductCategory.POD_SYSTEM,
            description = "Flagship refillable anodized pod system featuring stepless airflow slider, magnetic pod snap, and iridescent edge telemetry strip.",
            priceInr = 0,
            priceUsd = 44.0,
            flavorNotes = listOf("Stepless Air", "Fast Charge", "Leak Guard"),
            sensory = SensoryProfile(coolingIce = 60, sweetness = 58, cloudDensity = 88, throatHit = 74),
            imageRes = R.drawable.img_product_vape,
            accentKey = AccentStyle.VIOLET,
            primaryColor = Color(0xFF7C3AED),
            secondaryColor = Color(0xFF00F5D4),
            availableSwatches = vapeSwatches,
            badge = "PRO KIT",
            specLine = "1100 mAh · 0.6/0.8Ω Pods · USB-C",
            complianceNote = "WARNING: Electronic nicotine delivery system. Prohibited in India (PECA 2019).",
            isHerbalOrTraditional = false,
            nicotineMg = 0
        ),
        Product(
            id = "pod-emerald-mint",
            name = "Emerald Mint Zero Pod",
            subtitle = "Arctic Menthol Refill Pod Pack",
            category = ProductCategory.POD_SYSTEM,
            description = "Snap-fit magnetic replacement pods pre-loaded with crisp arctic spearmint frost tuned specifically for the Aura X Obsidian device.",
            priceInr = 0,
            priceUsd = 19.0,
            flavorNotes = listOf("Emerald Mint", "Crisp Menthol", "2× Pods"),
            sensory = SensoryProfile(coolingIce = 97, sweetness = 46, cloudDensity = 78, throatHit = 66),
            imageRes = R.drawable.img_product_vape,
            accentKey = AccentStyle.CYAN,
            primaryColor = Color(0xFF10F5A0),
            secondaryColor = Color(0xFF00D2FF),
            availableSwatches = vapeSwatches,
            badge = "POD PACK",
            specLine = "2 × 2mL Pods · 0.8Ω Mesh · Leak-Free",
            complianceNote = "WARNING: Contains nicotine. Prohibited in India (PECA 2019).",
            isHerbalOrTraditional = false,
            nicotineMg = 20
        )
    )

    fun productsForRegion(region: UserRegion): List<Product> {
        return if (region == UserRegion.INDIA) {
            allProducts.filter { !it.category.isVapeRestrictedInIndia }
        } else {
            allProducts
        }
    }

    fun vapesOnly(): List<Product> {
        return allProducts.filter { it.category.isVapeRestrictedInIndia }
    }

    fun filterCategoriesForRegion(region: UserRegion): List<ProductCategory> {
        return if (region == UserRegion.INDIA) {
            listOf(
                ProductCategory.TRADITIONAL_HOOKAH,
                ProductCategory.SHISHA_FLAVOR,
                ProductCategory.CHARCOAL_ACCESSORY
            )
        } else {
            listOf(
                ProductCategory.TRADITIONAL_HOOKAH,
                ProductCategory.SHISHA_FLAVOR,
                ProductCategory.DISPOSABLE_VAPE,
                ProductCategory.POD_SYSTEM,
                ProductCategory.CHARCOAL_ACCESSORY
            )
        }
    }

    val seededStories: List<TrailStory> = listOf(
        TrailStory(
            id = "st-1",
            author = "Aarav M.",
            city = "Mumbai Lounge",
            pairingTitle = "70% Paan Rasna · 30% Double Apple",
            reviewText = "The Obsidian Sovereign draws silently with massive dense clouds. Zero ash taste after an hour on two coconut cubes.",
            rating = 5,
            regionTag = "IN"
        ),
        TrailStory(
            id = "st-2",
            author = "Layla K.",
            city = "Dubai Marina",
            pairingTitle = "Blue Razz Glacial + Nebula Pulse",
            reviewText = "Pure 8th edition nightclub energy. That icy berry lift with the cyan prism crystal base turns every terrace night into a vibe.",
            rating = 5,
            regionTag = "INTL"
        ),
        TrailStory(
            id = "st-3",
            author = "Kabir S.",
            city = "New Delhi",
            pairingTitle = "Kashmir Saffron Velvet",
            reviewText = "Subtle rose and warm cardamom without harshness. Love that the India store clearly separates herbal hookah craft cleanly.",
            rating = 5,
            regionTag = "IN"
        ),
        TrailStory(
            id = "st-4",
            author = "Devon R.",
            city = "London Soho",
            pairingTitle = "Aura X Obsidian · Lush Watermelon",
            reviewText = "Compact airflow precision on the go, and the Mirage Amethyst pipe stays home for Sunday lounge sessions.",
            rating = 4,
            regionTag = "INTL"
        ),
        TrailStory(
            id = "st-5",
            author = "Meera V.",
            city = "Bengaluru",
            pairingTitle = "Arctic Emerald Mint + Double Apple",
            reviewText = "Balanced cooling note that never masks the red apple sweetness. Super easy heat management with the Hexa Coco cubes.",
            rating = 5,
            regionTag = "IN"
        )
    )

    fun buildRecommendation(
        mood: MixologyMood,
        intensity: MixologyIntensity,
        style: SessionStyle,
        region: UserRegion
    ): MixologyRecommendation {
        val byId = allProducts.associateBy { it.id }
        val sovereign = byId.getValue("hk-sovereign-8")
        val mirage = byId.getValue("hk-mirage-crown")
        val aqua = byId.getValue("hk-aqua-prism")
        val paan = byId.getValue("sh-paan-rasna")
        val doubleApple = byId.getValue("sh-double-apple-mint")
        val saffron = byId.getValue("sh-saffron-chai")
        val blueRazz = byId.getValue("sh-blue-razz-ice")
        val emeraldMint = byId.getValue("sh-emerald-mint")
        val coals = byId.getValue("ac-coco-ember")
        val nebula = byId.getValue("vp-nebula-8000")
        val lush = byId.getValue("vp-lush-watermelon")
        val mango = byId.getValue("vp-mango-peach")
        val sakura = byId.getValue("vp-sakura-grape")
        val aura = byId.getValue("pod-aura-pro")

        val coalCount = if (style == SessionStyle.GROUP_LOUNGE) 3 else 2
        val heatPrefix = when (intensity) {
            MixologyIntensity.MELLOW -> "Fluff pack 2mm below rim · $coalCount cubes lid open"
            MixologyIntensity.BALANCED -> "Semi-dense pack · $coalCount cubes rotating every 18 min"
            MixologyIntensity.BOLD -> "Full phunnel pack · $coalCount cubes + 5 min pre-heat"
        }

        val vapeOption = { product: Product ->
            if (region == UserRegion.INTERNATIONAL) product else null
        }

        return when (mood) {
            MixologyMood.FRUITY_ICY -> MixologyRecommendation(
                blendName = "Neon Glacier Drift",
                tagline = "Electric blueberry burst lifted by frosty garden mint exhale.",
                themePrimary = Color(0xFF00F5D4),
                themeSecondary = Color(0xFF00BBF9),
                layers = listOf(
                    BowlLayer("Blue Razz Glacial Trail", 65, Color(0xFF00F5D4)),
                    BowlLayer("Double Apple Mint", 25, Color(0xFFFF4D6D)),
                    BowlLayer("Arctic Emerald Mint", 10, Color(0xFF10F5A0))
                ),
                charcoalTip = "$coalCount × Hexa Coco Ember Cubes (26mm)",
                heatTip = heatPrefix,
                primaryProduct = blueRazz,
                companionProduct = aqua,
                intlVapePairing = vapeOption(nebula),
                sensory = SensoryProfile(94, 82, 95, if (intensity == MixologyIntensity.BOLD) 64 else 38)
            )

            MixologyMood.RICH_SPICED -> MixologyRecommendation(
                blendName = "Royal Amber Mirage",
                tagline = "Saffron gold sweetness anchored by classic spiced betel leaf.",
                themePrimary = Color(0xFFFFB703),
                themeSecondary = Color(0xFFFB8500),
                layers = listOf(
                    BowlLayer("Kashmir Saffron Velvet", 55, Color(0xFFFFB703)),
                    BowlLayer("Paan Rasna Nocturne", 30, Color(0xFFF15BB5)),
                    BowlLayer("Double Apple Spice", 15, Color(0xFFFF4D6D))
                ),
                charcoalTip = "$coalCount × Hexa Coco Ember Cubes (low ash)",
                heatTip = heatPrefix,
                primaryProduct = saffron,
                companionProduct = mirage,
                intlVapePairing = vapeOption(mango),
                sensory = SensoryProfile(48, 79, 91, if (intensity == MixologyIntensity.BOLD) 68 else 44)
            )

            MixologyMood.DENSE_LOUNGE -> MixologyRecommendation(
                blendName = "Obsidian Cloud Protocol",
                tagline = "Maximum vapor velvet engineered for effortless late-night rings.",
                themePrimary = Color(0xFFA855F7),
                themeSecondary = Color(0xFFE879F9),
                layers = listOf(
                    BowlLayer("Double Apple Mint Reserve", 60, Color(0xFFFF4D6D)),
                    BowlLayer("Blue Razz Glacial Trail", 40, Color(0xFFA855F7))
                ),
                charcoalTip = "$coalCount × Hexa Coco Ember Cubes on HMD",
                heatTip = heatPrefix,
                primaryProduct = doubleApple,
                companionProduct = sovereign,
                intlVapePairing = vapeOption(sakura),
                sensory = SensoryProfile(72, 74, 98, if (intensity == MixologyIntensity.BOLD) 70 else 46)
            )

            MixologyMood.SWEET_DESSERT -> MixologyRecommendation(
                blendName = "Velvet Rose Nocturne",
                tagline = "Silky rosewater cream and warm honey cardamom trail.",
                themePrimary = Color(0xFFF15BB5),
                themeSecondary = Color(0xFFFF8FA3),
                layers = listOf(
                    BowlLayer("Paan Rasna Nocturne", 50, Color(0xFFF15BB5)),
                    BowlLayer("Kashmir Saffron Velvet", 50, Color(0xFFFFB703))
                ),
                charcoalTip = "$coalCount × Hexa Coco Ember Cubes (gentle dome)",
                heatTip = heatPrefix,
                primaryProduct = paan,
                companionProduct = saffron,
                intlVapePairing = vapeOption(lush),
                sensory = SensoryProfile(58, 92, 90, if (intensity == MixologyIntensity.BOLD) 55 else 34)
            )

            MixologyMood.CRISP_MINT -> MixologyRecommendation(
                blendName = "Sub-Zero Botanical Reset",
                tagline = "Crisp palate cleanser blending arctic mint, fennel, and berry chill.",
                themePrimary = Color(0xFF10F5A0),
                themeSecondary = Color(0xFF00D2FF),
                layers = listOf(
                    BowlLayer("Arctic Emerald Mint", 45, Color(0xFF10F5A0)),
                    BowlLayer("Paan Rasna Nocturne", 30, Color(0xFFF15BB5)),
                    BowlLayer("Blue Razz Glacial Trail", 25, Color(0xFF00D2FF))
                ),
                charcoalTip = "$coalCount × Hexa Coco Ember Cubes",
                heatTip = heatPrefix,
                primaryProduct = emeraldMint,
                companionProduct = coals,
                intlVapePairing = vapeOption(aura),
                sensory = SensoryProfile(98, 66, 92, if (intensity == MixologyIntensity.BOLD) 62 else 36)
            )
        }
    }
}
