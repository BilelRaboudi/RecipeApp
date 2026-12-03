
package com.iset.recettes.ui.meals

import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Search
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.unit.dp
import androidx.lifecycle.viewmodel.compose.viewModel
import coil.compose.AsyncImage
import com.iset.recettes.ui.UiState

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun SearchScreen(
    onMealClick: (String) -> Unit,
    viewModel: SearchViewModel = viewModel()
) {
    val state by viewModel.uiState.collectAsState()
    var query by remember { mutableStateOf("") }

    Scaffold(
        topBar = {
            TopAppBar(title = { Text("Rechercher une recette") })
        }
    ) { padding ->

        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(padding)
                .padding(16.dp)
        ) {
            OutlinedTextField(
                value = query,
                onValueChange = { query = it },
                modifier = Modifier.fillMaxWidth(),
                label = { Text("Nom de la recette") },
                singleLine = true,
                trailingIcon = {
                    IconButton(
                        onClick = { viewModel.searchMeals(query) }
                    ) {
                        Icon(
                            imageVector = Icons.Default.Search,
                            contentDescription = "Rechercher"
                        )
                    }
                }
            )

            Spacer(modifier = Modifier.height(16.dp))

            when (val result = state) {

                is UiState.Loading -> {
                    Box(
                        modifier = Modifier.fillMaxSize(),
                        contentAlignment = Alignment.Center
                    ) {
                        CircularProgressIndicator()
                    }
                }

                is UiState.Error -> {
                    Text(result.message)
                }

                is UiState.Success -> {
                    if (result.data.isEmpty()) {
                        Text("Recherchez une recette pour commencer.")
                    } else {
                        LazyColumn {
                            items(
                                items = result.data,
                                key = { it.id }
                            ) { meal ->
                                Card(
                                    modifier = Modifier
                                        .fillMaxWidth()
                                        .padding(vertical = 6.dp)
                                        .clickable {
                                            onMealClick(meal.id)
                                        },
                                    elevation = CardDefaults.cardElevation(
                                        defaultElevation = 4.dp
                                    )
                                ) {
                                    Row(
                                        modifier = Modifier.padding(12.dp),
                                        verticalAlignment = Alignment.CenterVertically
                                    ) {
                                        AsyncImage(
                                            model = meal.thumbnail,
                                            contentDescription = meal.name,
                                            modifier = Modifier.size(100.dp),
                                            contentScale = ContentScale.Crop
                                        )

                                        Spacer(
                                            modifier = Modifier.width(12.dp)
                                        )

                                        Column {
                                            Text(
                                                text = meal.name,
                                                style = MaterialTheme.typography.titleMedium
                                            )

                                            meal.category?.let {
                                                Text(
                                                    text = it,
                                                    style = MaterialTheme.typography.bodySmall
                                                )
                                            }
                                        }
                                    }
                                }
                            }
                        }
                    }
                }
            }
        }
    }
}
