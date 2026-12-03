package com.iset.recettes

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import com.iset.recettes.ui.theme.RecettesTheme
import com.iset.recettes.ui.categories.CategoriesScreen
import android.net.Uri
import androidx.navigation.NavType
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import androidx.navigation.navArgument
import androidx.compose.material3.MaterialTheme
import com.iset.recettes.ui.meals.MealDetailScreen
import com.iset.recettes.ui.meals.MealsScreen
import com.iset.recettes.ui.meals.SearchScreen


class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()

        setContent {
            MaterialTheme {

                val navController = rememberNavController()

                NavHost(
                    navController = navController,
                    startDestination = "categories"

                ) {

                    // Écran 1 : catégories
                    composable("categories") {

                        CategoriesScreen(
                            onCategoryClick = { category ->
                                navController.navigate(
                                    "meals/${Uri.encode(category.strCategory)}"
                                )
                            },
                            onSearchClick = {
                                navController.navigate("search")
                            }
                        )
                    }


// Écran de recherche
                    composable("search") {
                        SearchScreen(
                            onMealClick = { mealId ->
                                navController.navigate("detail/$mealId")
                            }
                        )
                    }

                    // Écran 2 : recettes d'une catégorie

                    composable(
                        route = "meals/{category}",
                        arguments = listOf(
                            navArgument("category") {
                                type = NavType.StringType
                            }
                        )
                    ) {

                        MealsScreen(
                            onMealClick = { mealId ->

                                navController.navigate("detail/$mealId")
                            }
                        )
                    }

// الشاشة الثالثة: تفاصيل الوصفة
                    composable(
                        route = "detail/{mealId}",
                        arguments = listOf(
                            navArgument("mealId") {
                                type = NavType.StringType
                            }
                        )
                    ) {

                        MealDetailScreen(
                            onBackClick = {
                                navController.popBackStack()
                            }
                        )
                    }

                }
            }
        }

    }
}

@Composable
fun Greeting(name: String, modifier: Modifier = Modifier) {
    Text(
        text = "Hello $name!",
        modifier = modifier
    )
}

@Preview(showBackground = true)
@Composable
fun GreetingPreview() {
    RecettesTheme {
        Greeting("Android")
    }
}