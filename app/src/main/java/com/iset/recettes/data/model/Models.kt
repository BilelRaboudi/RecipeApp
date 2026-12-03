package com.iset.recettes.data.model

// ---------- 1. Catégories (categories.php) ----------

// La réponse complète : un objet qui contient la liste sous la clé "categories"
data class CategoriesResponse(
    val categories: List<Category>
)

data class Category(
    val idCategory: String,
    val strCategory: String,
    val strCategoryThumb: String,
    val strCategoryDescription: String
)

// ---------- 2. Liste de plats (filter.php?c=...) ----------

// La liste est sous la clé "meals". Elle peut valoir null si rien n'est trouvé.
data class MealsResponse(
    val meals: List<MealSummary>?
)

data class MealSummary(
    val idMeal: String,
    val strMeal: String,
    val strMealThumb: String
)

// ---------- 3. Détail d'un plat (lookup.php?i=...) ----------

// Réponse brute : chaque plat est une "Map" clé -> valeur (voir explication)
data class MealDetailResponse(
    val meals: List<Map<String, String?>>?
)

// Le modèle propre, celui que l'interface utilisera
data class MealDetail(
    val id: String,
    val name: String,
    val category: String?,
    val area: String?,
    val instructions: String,
    val thumbnail: String,
    val youtubeUrl: String?,
    val ingredients: List<Ingredient>
)

data class Ingredient(
    val name: String,
    val measure: String
)

// Convertit la Map brute en MealDetail propre
fun Map<String, String?>.toMealDetail(): MealDetail {
    val ingredients = (1..20).mapNotNull { i ->
        val name = this["strIngredient$i"]?.trim()
        val measure = this["strMeasure$i"]?.trim().orEmpty()
        if (name.isNullOrBlank()) null else Ingredient(name, measure)
    }
    return MealDetail(
        id = this["idMeal"].orEmpty(),
        name = this["strMeal"].orEmpty(),
        category = this["strCategory"],
        area = this["strArea"] ?: this["strCountry"],
        instructions = this["strInstructions"].orEmpty(),
        thumbnail = this["strMealThumb"].orEmpty(),
        youtubeUrl = this["strYoutube"]?.takeIf { it.isNotBlank() },
        ingredients = ingredients
    )
}