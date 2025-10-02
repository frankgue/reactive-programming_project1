package com.gkfcsolution.reactiveprogramming_project1.service;

import com.gkfcsolution.reactiveprogramming_project1.domain.Review;
import reactor.core.publisher.Flux;

import java.util.List;

/**
 * Created on 2025 at 16:05
 * File: null.java
 * Project: reactive-programming_project1
 *
 * @author Frank GUEKENG
 * @date 02/10/2025
 * @time 16:05
 */
public class ReviewService {
    public Flux<Review> getReviews(long bookId){
        var reviewList = List.of(
                new Review(1, bookId, 9.1, "Good Book"),
                new Review(2, bookId, 8.6, "Worth Book")
        );
        return Flux.fromIterable(reviewList);
    }
}
