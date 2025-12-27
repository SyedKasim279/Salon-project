package com.examly.springapp.model;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;

@Entity

public class Rating {
    public Rating(){}
    public Rating(Long ratingId, Integer rating) {
        this.ratingId = ratingId;
        this.rating = rating;
    }
    @Id
    @GeneratedValue(strategy=GenerationType.IDENTITY)
    Long ratingId;
    Integer rating;
    public Long getRatingId() {
        return ratingId;
    }
    public void setRatingId(Long ratingId) {
        this.ratingId = ratingId;
    }
    public Integer getRating() {
        return rating;
    }
    public void setRating(Integer rating) {
        this.rating = rating;
    }

    
}
