
package com.iset.recettes.ui.meals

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

class SearchViewModel : ViewModel() {

    private val repository = MealRepository()

    private val _uiState =
        MutableStateFlow<UiState<List<MealDetail>>>(UiState.Success(emptyList()))

    val uiState: StateFlow<UiState<List<MealDetail>>> =
        _uiState.asStateFlow()

    fun searchMeals(query: String) {
        if (query.isBlank()) {
            _uiState.value = UiState.Success(emptyList())
            return
        }

        viewModelScope.launch {
            _uiState.value = UiState.Loading

            _uiState.value = safeCall {
                repository.searchMeals(query)
            }
        }
    }
}
