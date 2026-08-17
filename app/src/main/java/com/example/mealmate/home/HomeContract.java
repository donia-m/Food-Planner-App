package com.example.mealmate.home;

import com.example.mealmate.model.Category;
import com.example.mealmate.model.Country;
import com.example.mealmate.model.Meal;
import java.util.List;

public interface HomeContract {
    interface View {
        void showMealOfDay(Meal meal);
        void showCategories(List<Category> categories);
        void showCountries(List<Country> countries);
        void showError(String errorMsg);
    }

    interface Presenter {
        void getMealOfDay();
        void getCategories();
        void getCountries();
        void detachView();
    }
}