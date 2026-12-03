package com.iset.recettes.ui.meals


import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.LocalUriHandler
import androidx.compose.ui.unit.dp
import androidx.lifecycle.viewmodel.compose.viewModel
import coil.compose.AsyncImage
import com.iset.recettes.data.model.MealDetail
import com.iset.recettes.data.model.Ingredient
import com.iset.recettes.ui.UiState
import com.iset.recettes.ui.favorites.FavoritesViewModel


@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun MealDetailScreen(
    onBackClick: () -> Unit = {},
    viewModel: MealDetailViewModel = viewModel(),
    favoritesViewModel: FavoritesViewModel = viewModel()
) {

    val state by viewModel.uiState.collectAsState()
    val favoriteIds by favoritesViewModel
        .favoriteMealIds.collectAsState()

    val isFavorite =
        viewModel.mealId in favoriteIds

    val uriHandler = LocalUriHandler.current

    Scaffold(
        topBar = {
            TopAppBar(
                title = {
                    Text("Recipe Details")
                },
                navigationIcon = {
                    TextButton(
                        onClick = onBackClick
                    ) {
                        Text("← Back")
                    }
                }
            )
        }
    ) { padding ->

        when (val result = state) {

            is UiState.Loading -> {

                Box(
                    modifier = Modifier
                        .fillMaxSize()
                        .padding(padding),
                    contentAlignment = Alignment.Center
                ) {
                    CircularProgressIndicator()
                }
            }

            is UiState.Error -> {

                Column(
                    modifier = Modifier
                        .fillMaxSize()
                        .padding(padding),
                    horizontalAlignment = Alignment.CenterHorizontally,
                    verticalArrangement = Arrangement.Center
                ) {

                    Text(result.message)

                    Button(
                        onClick = {
                            viewModel.loadMealDetail()
                        }
                    ) {
                        Text("Retry")
                    }
                }
            }

            is UiState.Success -> {

                val meal = result.data

                if (meal == null) {

                    Box(
                        modifier = Modifier
                            .fillMaxSize()
                            .padding(padding),
                        contentAlignment = Alignment.Center
                    ) {
                        Text("Recipe not found.")
                    }

                } else {

                    MealDetailContent(
                        meal = meal,
                        modifier = Modifier.padding(padding),
                        isFavorite = isFavorite,
                        onFavoriteClick = {
                            favoritesViewModel.toggleFavorite(viewModel.mealId)
                        },
                        onYoutubeClick = { url ->
                            uriHandler.openUri(url)
                        }
                    )
                }
            }
        }
    }
}

@Composable
fun MealDetailContent(
    meal: MealDetail,
    modifier: Modifier = Modifier,
    isFavorite: Boolean,
    onFavoriteClick: () -> Unit,
    onYoutubeClick: (String) -> Unit
){

    LazyColumn(
        modifier = modifier.fillMaxSize(),
        contentPadding = PaddingValues(16.dp),
        verticalArrangement = Arrangement.spacedBy(12.dp)
    ) {

        // Recipe image
        item {

            AsyncImage(
                model = meal.thumbnail,
                contentDescription = meal.name,
                modifier = Modifier
                    .fillMaxWidth()
                    .height(230.dp),
                contentScale = ContentScale.Crop
            )
        }

        // Recipe name
        item {

            Text(
                text = meal.name,
                style = MaterialTheme.typography.headlineSmall
            )
        }

        item {

            Button(
                onClick = onFavoriteClick,
                modifier = Modifier.fillMaxWidth(),
                colors = ButtonDefaults.buttonColors(
                    containerColor = if (isFavorite) {
                        MaterialTheme.colorScheme.error
                    } else {
                        MaterialTheme.colorScheme.primary
                    }
                )
            ) {

                Text(
                    text = if (isFavorite) {
                        "❤️ Remove from Favorites"
                    } else {
                        "♡ Add to Favorites"
                    }
                )
            }
        }
        // Category and country
        item {

            Text(
                text = "Category: ${meal.category ?: "Unknown"}",
                style = MaterialTheme.typography.bodyLarge
            )

            Text(
                text = "Country: ${meal.area ?: "Unknown"}",
                style = MaterialTheme.typography.bodyLarge
            )
        }

        // Ingredients title
        item {

            HorizontalDivider()

            Text(
                text = "Ingredients",
                style = MaterialTheme.typography.titleLarge
            )
        }

        // Ingredients list
        items(meal.ingredients) { ingredient ->

            IngredientRow(ingredient)
        }

        // Instructions
        item {

            HorizontalDivider()

            Text(
                text = "Preparation Instructions",
                style = MaterialTheme.typography.titleLarge
            )

            Spacer(modifier = Modifier.height(8.dp))

            Text(
                text = meal.instructions,
                style = MaterialTheme.typography.bodyMedium
            )
        }

        // YouTube button
        if (meal.youtubeUrl != null) {

            item {

                Button(
                    onClick = {
                        onYoutubeClick(meal.youtubeUrl)
                    },
                    modifier = Modifier.fillMaxWidth()
                ) {
                    Text("Watch on YouTube ▶")
                }
            }
        }
    }
}

@Composable
fun IngredientRow(
    ingredient: Ingredient
) {

    Row(
        modifier = Modifier
            .fillMaxWidth()
            .padding(vertical = 4.dp),
        horizontalArrangement = Arrangement.SpaceBetween
    ) {

        Text(
            text = "• ${ingredient.name}",
            modifier = Modifier.weight(1f)
        )

        Text(
            text = ingredient.measure
        )
    }
}
