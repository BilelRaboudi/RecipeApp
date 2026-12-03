
package com.iset.recettes.ui

import kotlinx.coroutines.CancellationException
import retrofit2.HttpException
import java.io.IOException

sealed interface UiState<out T> {

    object Loading : UiState<Nothing>

    data class Success<T>(
        val data: T
    ) : UiState<T>

    data class Error(
        val message: String
    ) : UiState<Nothing>
}

suspend fun <T> safeCall(
    block: suspend () -> T
): UiState<T> {

    return try {

        UiState.Success(block())

    } catch (e: CancellationException) {

        // Ne pas intercepter l'annulation d'une coroutine
        throw e

    } catch (e: IOException) {

        UiState.Error(
            "Pas de connexion Internet. Vérifiez votre réseau."
        )

    } catch (e: HttpException) {

        UiState.Error(
            "Erreur du serveur (code ${e.code()})."
        )

    } catch (e: Exception) {

        UiState.Error(
            "Une erreur inattendue est survenue."
        )
    }
}
