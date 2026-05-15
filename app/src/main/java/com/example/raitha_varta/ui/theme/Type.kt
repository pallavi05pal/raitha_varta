package com.example.raitha_varta.ui.theme

import androidx.compose.material3.Typography
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.Font
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.sp

/**
 * Noto Sans Kannada renders Kannada script (Unicode range U+0C80–U+0CFF) with
 * the highest clarity on small screens.
 *
 * Android ships Noto fonts for Indic scripts by default (since API 21), so
 * FontFamily.Default will naturally fall back to Noto Sans Kannada when
 * displaying Kannada Unicode text. We use FontFamily.Default here so the app
 * compiles without requiring .ttf files in res/font/, while still getting
 * correct Kannada rendering on device.
 *
 * To embed the font statically:
 *   1. Download NotoSansKannada-Regular/Medium/Bold.ttf from fonts.google.com
 *   2. Place them in app/src/main/res/font/
 *   3. Replace FontFamily.Default below with:
 *        FontFamily(
 *          Font(R.font.noto_sans_kannada_regular, FontWeight.Normal),
 *          Font(R.font.noto_sans_kannada_medium, FontWeight.Medium),
 *          Font(R.font.noto_sans_kannada_bold,   FontWeight.Bold)
 *        )
 */
private val NotoSansKannada = FontFamily.Default

val RaithaVartaTypography = Typography(
    // Card title — "ಇಂದಿನ ಸಲಹೆ"
    headlineMedium = TextStyle(
        fontFamily = NotoSansKannada,
        fontWeight = FontWeight.Bold,
        fontSize = 22.sp,
        letterSpacing = (-0.44).sp,
        lineHeight = 30.sp
    ),
    // 2-sentence body tip
    bodyLarge = TextStyle(
        fontFamily = NotoSansKannada,
        fontWeight = FontWeight.Medium,
        fontSize = 18.sp,
        lineHeight = 28.sp,
        letterSpacing = 0.sp
    ),
    // Chip text, date label
    labelMedium = TextStyle(
        fontFamily = NotoSansKannada,
        fontWeight = FontWeight.Normal,
        fontSize = 14.sp,
        lineHeight = 20.sp,
        letterSpacing = 0.1.sp
    ),
    // Farmer name, district — italic caption
    bodySmall = TextStyle(
        fontFamily = NotoSansKannada,
        fontWeight = FontWeight.Normal,
        fontStyle = FontStyle.Italic,
        fontSize = 13.sp,
        lineHeight = 18.sp,
        letterSpacing = 0.sp
    ),
    // Title bar
    titleLarge = TextStyle(
        fontFamily = NotoSansKannada,
        fontWeight = FontWeight.Bold,
        fontSize = 20.sp,
        lineHeight = 28.sp,
        letterSpacing = 0.sp
    ),
    labelSmall = TextStyle(
        fontFamily = NotoSansKannada,
        fontWeight = FontWeight.Normal,
        fontSize = 11.sp,
        lineHeight = 16.sp,
        letterSpacing = 0.5.sp
    )
)