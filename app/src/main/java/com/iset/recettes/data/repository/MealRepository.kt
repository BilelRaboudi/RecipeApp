package com.iset.recettes.data.repository

import com.iset.recettes.data.model.Category
import com.iset.recettes.data.model.MealDetail
import com.iset.recettes.data.model.MealSummary
import com.iset.recettes.data.model.toMealDetail
import com.iset.recettes.data.remote.MealApiService
import com.iset.recettes.data.remote.RetrofitClient

class MealRepository(
    private val api: MealApiService = RetrofitClient.api
) {

    suspend fun getCategories(): List<Category> =
        api.getCategories().categories

    suspend fun getMealsByCategory(category: String): List<MealSummary> =
        api.getMealsByCategory(category).meals.orEmpty()

    suspend fun getMealDetail(id: String): MealDetail? =
        api.getMealById(id).meals?.firstOrNull()?.toMealDetail()

    suspend fun searchMeals(query: String): List<MealDetail> =
        api.searchMeals(query.trim()).meals.orEmpty().map { it.toMealDetail() }
}