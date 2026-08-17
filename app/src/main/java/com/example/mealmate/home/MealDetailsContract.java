package com.example.mealmate.home;

import com.example.mealmate.model.Meal;

public interface MealDetailsContract {
    interface View {
        void showMealDetails(Meal meal);
        void showError(String errorMsg);
    }

    interface Presenter {
        void getMealDetails(String mealId);
        void detachView();
    }
}