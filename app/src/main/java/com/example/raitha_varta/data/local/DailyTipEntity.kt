package com.example.raitha_varta.data.local

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "daily_tips")
data class DailyTipEntity(
    @PrimaryKey val id: Int,
    val titleKannada: String,
    val actionKannada: String,
    val cropCategory: String,       // stores CropCategory.key
    val imageResName: String,
    val dateLabel: String,
    val isSuccessStory: Boolean = false,
    val farmerName: String? = null,
    val district: String? = null,
    val resultKannada: String? = null,

    // English translations
    val titleEnglish: String? = null,
    val actionEnglish: String? = null,
    val resultEnglish: String? = null,
    val districtEnglish: String? = null,

    // New Fields for Rich Content
    val expertSourceKannada: String? = null,
    val expertSourceEnglish: String? = null,
    val seasonTag: String? = null, // e.g. "Kharif", "Rabi"
    val priorityLevel: String = "NORMAL", // NORMAL, HIGH, URGENT
    val estimatedCost: String? = null,
    val estimatedBenefit: String? = null,
    val weatherRecommendation: String? = null,
    val organicAlternative: String? = null,
    val warningNote: String? = null,
    val sprayIntervalDays: Int? = null,
    val suitableMonth: String? = null,
    val tipType: String = "TIP", // TIP, WARNING, ORGANIC, GOVT
    val isGovernmentRecommended: Boolean = false,

    // Reference to the tip followed in a success story
    val followedTipKannada: String? = null,
    val followedTipEnglish: String? = null
)
