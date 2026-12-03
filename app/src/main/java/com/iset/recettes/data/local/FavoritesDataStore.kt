package com.iset.recettes.data.local


import android.content.Context
import androidx.datastore.preferences.core.edit
import androidx.datastore.preferences.core.stringSetPreferencesKey
import androidx.datastore.preferences.preferencesDataStore
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map

private val Context.dataStore by preferencesDataStore(
    name = "favorites_preferences"
)

class FavoritesDataStore(context: Context) {

    private val dataStore = context.dataStore

    companion object {
        private val FAVORITES_KEY =
            stringSetPreferencesKey("favorite_meals")
    }

    // Récupérer les identifiants des recettes favorites
    val favoriteMealIds: Flow<Set<String>> =
        dataStore.data.map { preferences ->
            preferences[FAVORITES_KEY] ?: emptySet()
        }

    // Ajouter ou supprimer une recette
    suspend fun toggleFavorite(mealId: String) {

        dataStore.edit { preferences ->

            val currentFavorites =
                preferences[FAVORITES_KEY] ?: emptySet()

            preferences[FAVORITES_KEY] =
                if (mealId in currentFavorites) {
                    currentFavorites - mealId
                } else {
                    currentFavorites + mealId
                }
        }
    }
}
