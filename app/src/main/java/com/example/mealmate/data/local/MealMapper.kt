package com.example.mealmate.data.local

import com.example.mealmate.model.Meal

fun Meal.toFavoriteEntity(): FavoriteMealEntity {

    return FavoriteMealEntity(

        idMeal = idMeal ?: "",

        name = strMeal ?: "",

        imageUrl = strMealThumb,

        category = strCategory,

        country = strArea,

        instructions = strInstructions,

        ingredient1 = strIngredient1,
        ingredient2 = strIngredient2,
        ingredient3 = strIngredient3,
        ingredient4 = strIngredient4,
        ingredient5 = strIngredient5,
        ingredient6 = strIngredient6,
        ingredient7 = strIngredient7,
        ingredient8 = strIngredient8,
        ingredient9 = strIngredient9,
        ingredient10 = strIngredient10,

        ingredient11 = strIngredient11,
        ingredient12 = strIngredient12,
        ingredient13 = strIngredient13,
        ingredient14 = strIngredient14,
        ingredient15 = strIngredient15,
        ingredient16 = strIngredient16,
        ingredient17 = strIngredient17,
        ingredient18 = strIngredient18,
        ingredient19 = strIngredient19,
        ingredient20 = strIngredient20
    )
}