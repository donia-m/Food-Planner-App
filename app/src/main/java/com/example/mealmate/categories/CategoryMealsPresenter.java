package com.example.mealmate.categories;

import com.example.mealmate.network.ApiClient;
import io.reactivex.rxjava3.android.schedulers.AndroidSchedulers;
import io.reactivex.rxjava3.disposables.CompositeDisposable;
import io.reactivex.rxjava3.schedulers.Schedulers;

public class CategoryMealsPresenter implements CategoryMealsContract.Presenter {

    private CategoryMealsContract.View view;
    private final CompositeDisposable disposable = new CompositeDisposable();

    public CategoryMealsPresenter(CategoryMealsContract.View view) {
        this.view = view;
    }

    @Override
    public void getMealsByCategory(String categoryName) {
        disposable.add(
                ApiClient.getService().getMealsByCategory(categoryName)
                        .subscribeOn(Schedulers.io())
                        .observeOn(AndroidSchedulers.mainThread())
                        .subscribe(
                                response -> {
                                    if (view != null && response.getMeals() != null) {
                                        view.showCategoryMeals(response.getMeals());
                                    }
                                },
                                error -> {
                                    if (view != null) {
                                        view.showError(error.getLocalizedMessage());
                                    }
                                }
                        )
        );
    }

    @Override
    public void detachView() {
        disposable.clear();
        view = null;
    }
}