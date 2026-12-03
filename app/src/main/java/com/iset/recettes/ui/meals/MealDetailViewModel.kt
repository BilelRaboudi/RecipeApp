package com.iset.recettes.ui.meals


import androidx.lifecycle.SavedStateHandle
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.iset.recettes.data.model.MealDetail
import com.iset.recettes.data.repository.MealRepository
import com.iset.recettes.ui.UiState
import com.iset.recettes.ui.safeCall
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch

class MealDetailViewModel(
    savedStateHandle: SavedStateHandle
) : ViewModel() {

    private val repository = MealRepository()

    // Récupérer l'identifiant de la recette
    val mealId: String =
        savedStateHandle["mealId"] ?: ""

    private val _uiState =
        MutableStateFlow<UiState<MealDetail?>>(UiState.Loading)

    val uiState: StateFlow<UiState<MealDetail?>> =
        _uiState.asStateFlow()

    init {
        loadMealDetail()
    }

    fun loadMealDetail() {
        viewModelScope.launch {

            _uiState.value = UiState.Loading

            _uiState.value = safeCall {
                repository.getMealDetail(mealId)
            }
        }
    }
}
