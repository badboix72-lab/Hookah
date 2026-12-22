package com.example.ui.theme

import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color

// Primary Obsidian Void Canvas & Layered Glass Surfaces
val ObsidianVoid = Color(0xFF06070B)
val ObsidianDeep = Color(0xFF0B0D14)
val ObsidianElevated = Color(0xFF121622)
val ObsidianGlass = Color(0xA6121622)       // ~65% alpha glass card
val ObsidianGlassStrong = Color(0xD9101420) // ~85% alpha modal/drawer glass
val ObsidianBorder = Color(0x1FFFFFFF)      // 12% white hairline border
val ObsidianBorderBright = Color(0x38FFFFFF)

// High-Energy 8th Edition Iridescent Accents
val ElectricCyan = Color(0xFF00F5D4)
val NeonViolet = Color(0xFF9B5DE5)
val HotMagenta = Color(0xFFF15BB5)
val SoftCyanGlow = Color(0x2E00F5D4)
val SoftVioletGlow = Color(0x2E9B5DE5)
val SoftMagentaGlow = Color(0x2EF15BB5)

// Warm Luxury Traditional Hookah Edition Accent
val LuxuryGold = Color(0xFFFFB703)
val WarmAmber = Color(0xFFFB8500)
val SoftGoldGlow = Color(0x2EFFB703)

// Typography & Semantic Text
val PureMist = Color(0xFFF6F7FB)
val MistSecondary = Color(0xFFA9B1C6)
val MistMuted = Color(0xFF6B748C)

// Compliance & Status Tokens
val ComplianceAmberBg = Color(0x29FFB703)
val ComplianceAmberBorder = Color(0x66FFB703)
val ComplianceDanger = Color(0xFFFF5C7A)
val ComplianceDangerBg = Color(0x24FF5C7A)
val ComplianceSuccess = Color(0xFF2CE5A7)
val ComplianceIndiaBadge = Color(0xFFFF9933)

// Reusable Brand Gradients
val HolographicGradient = Brush.linearGradient(
    colors = listOf(ElectricCyan, NeonViolet, HotMagenta)
)

val HolographicHorizontalGradient = Brush.horizontalGradient(
    colors = listOf(ElectricCyan, NeonViolet, HotMagenta)
)

val LuxuryGoldGradient = Brush.horizontalGradient(
    colors = listOf(LuxuryGold, WarmAmber, LuxuryGold)
)

val IridescentBorderGradient = Brush.linearGradient(
    colors = listOf(
        ElectricCyan.copy(alpha = 0.65f),
        NeonViolet.copy(alpha = 0.45f),
        HotMagenta.copy(alpha = 0.55f)
    )
)

val GoldBorderGradient = Brush.linearGradient(
    colors = listOf(
        LuxuryGold.copy(alpha = 0.72f),
        WarmAmber.copy(alpha = 0.35f),
        LuxuryGold.copy(alpha = 0.55f)
    )
)
