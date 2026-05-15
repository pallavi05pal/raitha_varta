package com.example.raitha_varta.data.local

import com.example.raitha_varta.domain.model.CropCategory
import com.example.raitha_varta.domain.model.DailyTip
import com.example.raitha_varta.domain.model.PriorityLevel
import com.example.raitha_varta.domain.model.TipType

fun DailyTipEntity.toDomain(): DailyTip {
    return DailyTip(
        id = id,
        titleKannada = titleKannada,
        actionKannada = actionKannada,
        cropCategory = CropCategory.entries.find { it.key == cropCategory } ?: CropCategory.ALL,
        imageResName = imageResName,
        dateLabel = dateLabel,
        isSuccessStory = isSuccessStory,
        farmerName = farmerName,
        district = district,
        resultKannada = resultKannada,
        titleEnglish = titleEnglish,
        actionEnglish = actionEnglish,
        resultEnglish = resultEnglish,
        districtEnglish = districtEnglish,
        
        // Mapping New Fields
        expertSourceKannada = expertSourceKannada,
        expertSourceEnglish = expertSourceEnglish,
        seasonTag = seasonTag,
        priorityLevel = try { PriorityLevel.valueOf(priorityLevel) } catch (e: Exception) { PriorityLevel.NORMAL },
        estimatedCost = estimatedCost,
        estimatedBenefit = estimatedBenefit,
        weatherRecommendation = weatherRecommendation,
        organicAlternative = organicAlternative,
        warningNote = warningNote,
        sprayIntervalDays = sprayIntervalDays,
        suitableMonth = suitableMonth,
        tipType = try { TipType.valueOf(tipType) } catch (e: Exception) { TipType.TIP },
        isGovernmentRecommended = isGovernmentRecommended,
        followedTipKannada = followedTipKannada,
        followedTipEnglish = followedTipEnglish
    )
}
