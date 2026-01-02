package com.example.themovieapp.serviceapi;

import okhttp3.Dns;
import okhttp3.OkHttpClient;
import okhttp3.logging.HttpLoggingInterceptor;
import retrofit2.Retrofit;
import retrofit2.converter.gson.GsonConverterFactory;

public class RetrofitInstance {

    public static Retrofit retrofit;

    public static String BASE_URL = "https://api.themoviedb.org/3/";

    public static MovieServiceApi getMovieServiceApi() {
        if(retrofit == null){
            // 1. Create a logging interceptor
            HttpLoggingInterceptor interceptor = new HttpLoggingInterceptor();
            // Set the desired level of logging (BODY includes URL, headers, and payload)
            interceptor.setLevel(HttpLoggingInterceptor.Level.BODY);

            // 2. Create an OkHttpClient and add the interceptor
            OkHttpClient client = new OkHttpClient.Builder()
                    .addInterceptor(interceptor)
                    .dns(Dns.SYSTEM)
                    .build();

            retrofit = new Retrofit.Builder()
                    .baseUrl(BASE_URL).client(client)
                    .addConverterFactory(GsonConverterFactory.create()).build();
        }
        return retrofit.create(MovieServiceApi.class);
    }
}
