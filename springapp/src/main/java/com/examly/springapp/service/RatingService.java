package com.examly.springapp.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.examly.springapp.repository.RatingRepo;

@Service
public class RatingService {
    @Autowired
    RatingRepo ratingrepo;
}
