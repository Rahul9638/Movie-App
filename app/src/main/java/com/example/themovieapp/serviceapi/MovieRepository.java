package com.example.themovieapp.serviceapi;

import android.app.Application;
import android.util.Log;

import androidx.lifecycle.MutableLiveData;

import com.example.themovieapp.R;
import com.example.themovieapp.model.Movie;
import com.example.themovieapp.model.Result;

import java.util.ArrayList;
import java.util.List;

import retrofit2.Call;
import retrofit2.Callback;
import retrofit2.Response;

public class MovieRepository {

    private ArrayList<Movie> movies = new ArrayList<>();
    private MutableLiveData<List<Movie>> mutableList = new MutableLiveData<>();
    private static MovieServiceApi serviceApi;
   final private Application application;

    public MovieRepository(Application application) {
        this.application = application;
    }

    public MutableLiveData<List<Movie>> getMovies(){
        serviceApi = RetrofitInstance.getMovieServiceApi();
         Call<Result> result = serviceApi.getMovies(application.getApplicationContext().getString(R.string.movie_api_key));

        result.enqueue(new Callback<Result>() {
            @Override
            public void onResponse(Call<Result> call, Response<Result> response) {
                Log.d("TAGGY", "onResponse: " + response.code());
                Result result = response.body();
                Log.d("TAGGY", "onResponse: " + result.getResults().size());
                if(result!= null && result.getResults() != null){
                    movies = (ArrayList<Movie>) result.getResults();
                    mutableList.setValue(movies);
                }
            }

            @Override
            public void onFailure(Call<Result> call, Throwable t) {
                Log.d("TAGGY", "onFailure: " + t.getStackTrace() + "");
            }
        });
        return mutableList;
    }
}
