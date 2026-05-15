package com.example.raitha_varta.data.repository

import com.example.raitha_varta.data.local.DailyTipDao
import com.example.raitha_varta.data.local.toDomain
import com.example.raitha_varta.domain.model.CropCategory
import com.example.raitha_varta.domain.model.DailyTip
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map
import javax.inject.Inject
import javax.inject.Singleton

@Singleton
class DailyTipRepository @Inject constructor(
    private val dao: DailyTipDao
) {
    /**
     * Returns all tips ordered by id. Success stories are interspersed naturally
     * by their position in the DB (seeded at positions 7 and 14).
     */
    fun getTips(category: CropCategory): Flow<List<DailyTip>> {
        return if (category == CropCategory.ALL) {
            dao.getAllTips().map { list -> list.map { it.toDomain() } }
        } else {
            dao.getTipsByCategory(category.key).map { list -> list.map { it.toDomain() } }
        }
    }
}
