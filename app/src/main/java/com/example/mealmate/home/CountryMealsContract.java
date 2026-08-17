package com.example.mealmate.countries;

import com.example.mealmate.model.Meal;
import java.util.List;

public interface CountryMealsContract {
    interface View {
        void showCountryMeals(List<Meal> meals);
        void showError(String errorMsg);
    }

    interface Presenter {
        void getMealsByCountry(String area);
        void detachView();
    }
}