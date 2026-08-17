package com.example.mealmate.home;

import com.example.mealmate.network.ApiClient;
import io.reactivex.rxjava3.android.schedulers.AndroidSchedulers;
import io.reactivex.rxjava3.disposables.CompositeDisposable;
import io.reactivex.rxjava3.schedulers.Schedulers;

public class MealDetailsPresenter implements MealDetailsContract.Presenter {

    private MealDetailsContract.View view;
    private final CompositeDisposable disposable = new CompositeDisposable();

    public MealDetailsPresenter(MealDetailsContract.View view) {
        this.view = view;
    }

    @Override
    public void getMealDetails(String mealId) {
        disposable.add(
                ApiClient.getService().getMealDetails(mealId)
                        .subscribeOn(Schedulers.io())
                        .observeOn(AndroidSchedulers.mainThread())
                        .subscribe(
                                response -> {
                                    if (view != null && response.getMeals() != null && !response.getMeals().isEmpty()) {
                                        view.showMealDetails(response.getMeals().get(0));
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