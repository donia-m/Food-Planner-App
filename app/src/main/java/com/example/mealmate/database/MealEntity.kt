package com.example.mealmate.database

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "saved_meals")
data class MealEntity(

    @PrimaryKey
    val idMeal: String,

    val strMeal: String?,
    val strCategory: String?,
    val strArea: String?,
    val strMealThumb: String?,

    val strInstructions: String?,

    // Used to distinguish Favorites from Weekly Plan
    val isFavorite: Boolean = false,

)