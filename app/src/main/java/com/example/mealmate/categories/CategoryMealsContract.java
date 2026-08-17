package com.example.mealmate.categories;

import com.example.mealmate.model.Meal;
import java.util.List;

public interface CategoryMealsContract {
    interface View {
        void showCategoryMeals(List<Meal> meals);
        void showError(String errorMsg);
    }

    interface Presenter {
        void getMealsByCategory(String categoryName);
        void detachView();
    }
}