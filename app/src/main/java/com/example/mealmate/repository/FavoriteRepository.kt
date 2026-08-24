package com.example.mealmate.repository

import com.example.mealmate.data.local.FavoriteMealDao
import com.example.mealmate.data.local.FavoriteMealEntity
import kotlinx.coroutines.flow.Flow

class FavoriteRepository(
    private val favoriteDao: FavoriteMealDao
) {

    suspend fun addFavorite(
        meal: FavoriteMealEntity
    ) {
        favoriteDao.addFavorite(meal)
    }

    suspend fun removeFavorite(
        mealId: String
    ) {
        favoriteDao.removeFavoriteById(mealId)
    }

    fun getFavorites(): Flow<List<FavoriteMealEntity>> {
        return favoriteDao.getAllFavorites()
    }

    fun isFavorite(
        mealId: String
    ): Flow<Boolean> {
        return favoriteDao.isFavorite(mealId)
    }

    suspend fun getFavoriteById(
        mealId: String
    ): FavoriteMealEntity? {
        return favoriteDao.getFavoriteById(mealId)
    }
}