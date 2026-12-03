package com.iset.recettes.ui.meals


import androidx.lifecycle.SavedStateHandle
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.iset.recettes.data.model.MealSummary
import com.iset.recettes.data.repository.MealRepository
import com.iset.recettes.ui.UiState
import com.iset.recettes.ui.safeCall
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch

class MealsViewModel(
    savedStateHandle: SavedStateHandle
) : ViewModel() {

    private val repository = MealRepository()

    // Récupérer la catégorie reçue par la navigation
    val category: String =
        savedStateHandle["category"] ?: ""

    private val _uiState =
        MutableStateFlow<UiState<List<MealSummary>>>(UiState.Loading)

    val uiState: StateFlow<UiState<List<MealSummary>>> =
        _uiState.asStateFlow()

    init {
        loadMeals()
    }

    fun loadMeals() {
        viewModelScope.launch {
            _uiState.value = UiState.Loading

            _uiState.value = safeCall {
                repository.getMealsByCategory(category)
            }
        }
    }
}
