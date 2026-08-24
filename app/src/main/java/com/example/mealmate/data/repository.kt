package com.example.mealmate.data.repository

import com.example.mealmate.data.remote.MealApiService
import com.example.mealmate.data.remote.Meal
import com.example.mealmate.data.local.FavoriteMealDao
import com.example.mealmate.data.local.FavoriteMealEntity
import com.example.mealmate.data.local.PlannedMealDao
import com.example.mealmate.data.local.PlannedMealEntity
import kotlinx.coroutines.flow.Flow

class MealRepository(
    private val api: MealApiService,
    private val favoriteDao: FavoriteMealDao,
    private val plannedMealDao: PlannedMealDao
) {

    suspend fun searchByIngredient(
        ingredient: String
    ): List<Meal> {

        return api
            .searchByIngredient(ingredient)
            .meals
            ?: emptyList()
    }

    suspend fun searchByCountry(
        country: String
    ): List<Meal> {

        return api
            .searchByCountry(country)
            .meals
            ?: emptyList()
    }

    suspend fun searchByCategory(
        category: String
    ): List<Meal> {

        return api
            .searchByCategory(category)
            .meals
            ?: emptyList()
    }

    suspend fun getMealDetails(
        mealId: String
    ): Meal? {

        return api
            .getMealDetails(mealId)
            .meals
            ?.firstOrNull()
    }

    suspend fun getRandomMeal(): Meal? {

        return api
            .getRandomMeal()
            .meals
            ?.firstOrNull()
    }

    suspend fun addFavorite(
        meal: FavoriteMealEntity
    ) {

        favoriteDao.addFavorite(meal)
    }

    suspend fun removeFavorite(
        mealId: String
    ) {

        favoriteDao.removeFavoriteById(
            mealId
        )
    }

    fun getFavorites():
            Flow<List<FavoriteMealEntity>> {

        return favoriteDao.getAllFavorites()
    }

    fun isFavorite(
        mealId: String
    ): Flow<Boolean> {

        return favoriteDao.isFavorite(
            mealId
        )
    }

    suspend fun getFavoritesOnce():
            List<FavoriteMealEntity> {

        return favoriteDao.getAllFavoritesOnce()
    }

    suspend fun addToPlan(
        meal: PlannedMealEntity
    ) {

        plannedMealDao.addPlannedMeal(meal)
    }

    suspend fun removeFromPlan(
        date: String,
        mealId: String
    ) {

        plannedMealDao.deleteMealFromPlan(
            date,
            mealId
        )
    }

    fun getCurrentWeekPlan(
        startDate: String,
        endDate: String
    ): Flow<List<PlannedMealEntity>> {

        return plannedMealDao.getCurrentWeekPlan(
            startDate,
            endDate
        )
    }

    suspend fun getAllPlannedMeals():
            List<PlannedMealEntity> {

        return plannedMealDao.getAllPlannedMeals()
    }
}