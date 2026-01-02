package com.example.themovieapp.model;


import android.widget.ImageView;

import androidx.databinding.BaseObservable;
import androidx.databinding.Bindable;
import androidx.databinding.BindingAdapter;

import java.io.Serializable;
import java.util.List;

import com.bumptech.glide.Glide;
import com.example.themovieapp.BR;
import com.google.gson.annotations.Expose;
import com.google.gson.annotations.SerializedName;

public class Movie extends BaseObservable {

    @SerializedName("poster_path")
    @Expose
    private String posterPath;

    @BindingAdapter({"posterPath"})
    public static void loadImage(ImageView imageView, String imgUrl) {
        String imagePath = "https://image.tmdb.org/t/p/w500/";

        Glide.with(imageView.getContext()).load(imagePath + imgUrl).into(imageView);
    }

    @SerializedName("title")
    @Expose
    private String title;

    @SerializedName("vote_average")
    @Expose
    private Double voteAverage;


    public String getPosterPath() {
        return posterPath;
    }

    public void setPosterPath(String posterPath) {
        this.posterPath = posterPath;
    }


    @Bindable
    public String getTitle() {
        notifyPropertyChanged(BR.title);
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }


    @Bindable
    public Double getVoteAverage() {
        notifyPropertyChanged(BR.voteAverage);
        return voteAverage;
    }

    public void setVoteAverage(Double voteAverage) {
        this.voteAverage = voteAverage;
    }


}