package com.example.mealmate.model;

import com.google.gson.annotations.SerializedName;
import java.util.List;

public class CountryResponse {
    @SerializedName("meals")
    private List<Country> meals;

    public List<Country> getMeals() { return meals; }
}