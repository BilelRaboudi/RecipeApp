package com.iset.recettes.ui.favorites


import android.app.Application
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.viewModelScope
import com.iset.recettes.data.local.FavoritesDataStore
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.launch

class FavoritesViewModel(
    application: Application
) : AndroidViewModel(application) {

    private val repository =
        FavoritesDataStore(application)

    val favoriteMealIds =
        repository.favoriteMealIds.stateIn(
            scope = viewModelScope,
            started = SharingStarted.WhileSubscribed(5000),
            initialValue = emptySet()
        )

    fun toggleFavorite(mealId: String) {

        viewModelScope.launch {
            repository.toggleFavorite(mealId)
        }
    }
}
