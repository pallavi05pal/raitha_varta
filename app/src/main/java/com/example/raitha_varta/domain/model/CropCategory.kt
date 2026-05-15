package com.example.raitha_varta.domain.model

enum class CropCategory(
    val displayNameKannada: String,
    val displayNameEnglish: String,
    val key: String
) {
    ALL("ಎಲ್ಲವೂ", "All", "ALL"),
    PADDY("ಭತ್ತ", "Paddy", "PADDY"),
    ARECA("ಅಡಿಕೆ", "Areca", "ARECA"),
    COCONUT("ತೆಂಗು", "Coconut", "COCONUT"),
    TOMATO("ಟೊಮೆಟೊ", "Tomato", "TOMATO");

    fun getDisplayName(isEnglish: Boolean) = if (isEnglish) displayNameEnglish else displayNameKannada
}
