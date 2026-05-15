package com.example.raitha_varta.domain.model

/**
 * Represents a daily tip flash-card OR a success story interspersed in the feed.
 * Enhanced with professional agricultural metadata.
 */
data class DailyTip(
    val id: Int,
    val titleKannada: String,
    val actionKannada: String,
    val cropCategory: CropCategory,
    val imageResName: String,
    val dateLabel: String,
    val isSuccessStory: Boolean = false,
    val farmerName: String? = null,
    val district: String? = null,
    val resultKannada: String? = null,
    
    // Translation fields
    val titleEnglish: String? = null,
    val actionEnglish: String? = null,
    val resultEnglish: String? = null,
    val districtEnglish: String? = null,

    // Rich Agricultural Metadata
    val expertSourceKannada: String? = null,
    val expertSourceEnglish: String? = null,
    val seasonTag: String? = null,
    val priorityLevel: PriorityLevel = PriorityLevel.NORMAL,
    val estimatedCost: String? = null,
    val estimatedBenefit: String? = null,
    val weatherRecommendation: String? = null,
    val organicAlternative: String? = null,
    val warningNote: String? = null,
    val sprayIntervalDays: Int? = null,
    val suitableMonth: String? = null,
    val tipType: TipType = TipType.TIP,
    val isGovernmentRecommended: Boolean = false,
    val followedTipKannada: String? = null,
    val followedTipEnglish: String? = null
) {
    fun getDisplayTitle(isEnglish: Boolean) = if (isEnglish) titleEnglish ?: titleKannada else titleKannada
    fun getDisplayAction(isEnglish: Boolean) = if (isEnglish) actionEnglish ?: actionKannada else actionKannada
    fun getDisplayResult(isEnglish: Boolean) = if (isEnglish) resultEnglish ?: resultKannada else resultKannada
    fun getDisplayDistrict(isEnglish: Boolean) = if (isEnglish) districtEnglish ?: district else district
    fun getDisplayExpertSource(isEnglish: Boolean) = if (isEnglish) expertSourceEnglish ?: expertSourceKannada else expertSourceKannada
    fun getDisplayFollowedTip(isEnglish: Boolean) = if (isEnglish) followedTipEnglish ?: followedTipKannada else followedTipKannada
}

enum class PriorityLevel {
    NORMAL, HIGH, URGENT
}

enum class TipType {
    TIP, WARNING, ORGANIC, GOVT, SUCCESS
}
