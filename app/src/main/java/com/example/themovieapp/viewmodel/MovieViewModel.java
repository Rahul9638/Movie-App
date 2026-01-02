package com.example.themovieapp.viewmodel;

import android.app.Application;

import androidx.annotation.NonNull;
import androidx.lifecycle.AndroidViewModel;
import androidx.lifecycle.MutableLiveData;

import com.example.themovieapp.model.Movie;
import com.example.themovieapp.serviceapi.MovieRepository;

import java.util.List;

public class MovieViewModel extends AndroidViewModel {
    private MovieRepository movieRepository;

    MutableLiveData<List<Movie>> mutableLiveData = new MutableLiveData<>();

    public MovieViewModel(@NonNull Application application) {
        super(application);
        movieRepository = new MovieRepository(application);
    }


    public MutableLiveData<List<Movie>> getMovies(){
        mutableLiveData = movieRepository.getMovies();
        return mutableLiveData;
    }


}
