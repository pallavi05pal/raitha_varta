package com.example.raitha_varta.ui.home

import android.net.Uri
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.raitha_varta.data.repository.DailyTipRepository
import com.example.raitha_varta.domain.model.CropCategory
import com.example.raitha_varta.domain.model.DailyTip
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.combine
import kotlinx.coroutines.flow.flatMapLatest
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch
import javax.inject.Inject

data class HomeUiState(
    val selectedCategory: CropCategory = CropCategory.ALL,
    val currentPage: Int = 0,
    val showExpertSheet: Boolean = false,
    val selectedPhotoUri: Uri? = null,
    val isInEnglish: Boolean = false
)

@HiltViewModel
class HomeViewModel @Inject constructor(
    private val repository: DailyTipRepository
) : ViewModel() {

    private val _selectedCategory = MutableStateFlow(CropCategory.ALL)
    private val _isInEnglish = MutableStateFlow(false)

    private val _uiState = MutableStateFlow(HomeUiState())
    val uiState: StateFlow<HomeUiState> = combine(
        _uiState,
        _isInEnglish
    ) { state, isInEn ->
        state.copy(isInEnglish = isInEn)
    }.stateIn(viewModelScope, SharingStarted.WhileSubscribed(5_000), HomeUiState())

    private val _tips = MutableStateFlow<List<DailyTip>>(emptyList())
    val tips: StateFlow<List<DailyTip>> = _tips

    init {
        viewModelScope.launch {
            _selectedCategory
                .flatMapLatest { repository.getTips(it) }
                .collect { _tips.value = it }
        }
    }

    fun moveTipToBack() {
        val currentList = _tips.value.toMutableList()
        if (currentList.size > 1) {
            val first = currentList.removeAt(0)
            currentList.add(first)
            _tips.value = currentList
        }
    }

    fun onCategorySelected(category: CropCategory) {
        _selectedCategory.value = category
        _uiState.update { it.copy(selectedCategory = category, currentPage = 0) }
    }

    fun onPageChanged(page: Int) {
        _uiState.update { it.copy(currentPage = page) }
    }

    fun onExpertFabClicked() {
        _uiState.update { it.copy(showExpertSheet = true) }
    }

    fun onPhotoSelected(uri: Uri?) {
        _uiState.update { it.copy(selectedPhotoUri = uri, showExpertSheet = uri != null) }
    }

    fun onExpertSheetDismissed() {
        _uiState.update { it.copy(showExpertSheet = false, selectedPhotoUri = null) }
    }

    fun onLanguageToggle(toEnglish: Boolean) {
        _isInEnglish.value = toEnglish
    }
}
