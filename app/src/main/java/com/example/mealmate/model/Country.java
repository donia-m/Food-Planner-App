package com.example.mealmate.model;

import com.google.gson.annotations.SerializedName;

public class Country {
    @SerializedName("strArea")
    private String strArea;

    public String getStrArea() { return strArea; }
}