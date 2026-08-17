package com.example.mealmate.countries;

import com.example.mealmate.network.ApiClient;
import io.reactivex.rxjava3.android.schedulers.AndroidSchedulers;
import io.reactivex.rxjava3.disposables.CompositeDisposable;
import io.reactivex.rxjava3.schedulers.Schedulers;

public class CountryMealsPresenter implements CountryMealsContract.Presenter {

    private CountryMealsContract.View view;
    private final CompositeDisposable disposable = new CompositeDisposable();

    public CountryMealsPresenter(CountryMealsContract.View view) {
        this.view = view;
    }

    @Override
    public void getMealsByCountry(String area) {
        disposable.add(
                ApiClient.getService().getMealsByCountry(area)
                        .subscribeOn(Schedulers.io())
                        .observeOn(AndroidSchedulers.mainThread())
                        .subscribe(
                                response -> {
                                    if (view != null && response.getMeals() != null) {
                                        view.showCountryMeals(response.getMeals());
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