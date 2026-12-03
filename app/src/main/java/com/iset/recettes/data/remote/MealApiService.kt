package com.iset.recettes.data.remote

import com.iset.recettes.data.model.CategoriesResponse
import com.iset.recettes.data.model.MealDetailResponse
import com.iset.recettes.data.model.MealsResponse
import retrofit2.http.GET
import retrofit2.http.Query

interface MealApiService {

    // GET .../categories.php
    @GET("categories.php")
    suspend fun getCategories(): CategoriesResponse

    // GET .../filter.php?c=Seafood
    @GET("filter.php")
    suspend fun getMealsByCategory(@Query("c") category: String): MealsResponse

    // GET .../lookup.php?i=52772
    @GET("lookup.php")
    suspend fun getMealById(@Query("i") id: String): MealDetailResponse

    // GET .../search.php?s=chicken
    @GET("search.php")
    suspend fun searchMeals(@Query("s") query: String): MealDetailResponse
}