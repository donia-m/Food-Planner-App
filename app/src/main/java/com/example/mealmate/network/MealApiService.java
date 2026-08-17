package com.example.mealmate.network;

import com.example.mealmate.model.CategoryResponse;
import com.example.mealmate.model.CountryResponse;
import com.example.mealmate.model.MealResponse;

import io.reactivex.rxjava3.core.Single;
import retrofit2.http.GET;
import retrofit2.http.Query;

public interface MealApiService {

    @GET("random.php")
    Single<MealResponse> getRandomMeal();

    @GET("categories.php")
    Single<CategoryResponse> getCategories();

    @GET("filter.php")
    Single<MealResponse> getMealsByCategory(@Query("c") String category);

    @GET("lookup.php")
    Single<MealResponse> getMealDetails(@Query("i") String mealId);

    @GET("list.php")
    Single<CountryResponse> getCountries(@Query("a") String list);

    @GET("filter.php")
    Single<MealResponse> getMealsByCountry(@Query("a") String area);
}