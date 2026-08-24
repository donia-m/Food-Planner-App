package com.example.mealmate.data.remote

import retrofit2.http.GET
import retrofit2.http.Query

interface MealApiService {

    @GET("filter.php")
    suspend fun searchByIngredient(
        @Query("i") ingredient: String
    ): MealResponse

    @GET("filter.php")
    suspend fun searchByCountry(
        @Query("a") country: String
    ): MealResponse

    @GET("filter.php")
    suspend fun searchByCategory(
        @Query("c") category: String
    ): MealResponse

    @GET("lookup.php")
    suspend fun getMealDetails(
        @Query("i") mealId: String
    ): MealResponse

    @GET("random.php")
    suspend fun getRandomMeal(): MealResponse
}