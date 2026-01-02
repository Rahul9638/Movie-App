package com.example.themovieapp.serviceapi;

import com.example.themovieapp.model.Result;

import retrofit2.Call;
import retrofit2.http.GET;
import retrofit2.http.Query;

public interface MovieServiceApi {
    @GET("movie/popular")
    Call<Result> getMovies(@Query("api_key") String apiKey);

//    https://api.themoviedb.org/movie/popular?api_key=7b22928cc5cf1ce2f045e9f3b431b02b
//    https://api.themoviedb.org/3/movie/popular?api_key=7b22928cc5cf1ce2f045e9f3b431b02b
}
