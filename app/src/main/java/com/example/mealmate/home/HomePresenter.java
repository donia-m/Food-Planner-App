package com.example.mealmate.home;

import com.example.mealmate.network.ApiClient;
import io.reactivex.rxjava3.android.schedulers.AndroidSchedulers;
import io.reactivex.rxjava3.disposables.CompositeDisposable;
import io.reactivex.rxjava3.schedulers.Schedulers;

public class HomePresenter implements HomeContract.Presenter {

    private HomeContract.View view;
    private final CompositeDisposable disposable = new CompositeDisposable();

    public HomePresenter(HomeContract.View view) {
        this.view = view;
    }

    @Override
    public void getMealOfDay() {
        disposable.add(
                ApiClient.getService().getRandomMeal()
                        .subscribeOn(Schedulers.io())
                        .observeOn(AndroidSchedulers.mainThread())
                        .subscribe(
                                response -> {
                                    if (view != null && response.getMeals() != null && !response.getMeals().isEmpty()) {
                                        view.showMealOfDay(response.getMeals().get(0));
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
    public void getCategories() {
        disposable.add(
                ApiClient.getService().getCategories()
                        .subscribeOn(Schedulers.io())
                        .observeOn(AndroidSchedulers.mainThread())
                        .subscribe(
                                response -> {
                                    if (view != null && response.getCategories() != null) {
                                        view.showCategories(response.getCategories());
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
    public void getCountries() {
        disposable.add(
                ApiClient.getService().getCountries("list")
                        .subscribeOn(Schedulers.io())
                        .observeOn(AndroidSchedulers.mainThread())
                        .subscribe(
                                response -> {
                                    if (view != null && response.getMeals() != null) {
                                        view.showCountries(response.getMeals());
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