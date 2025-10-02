package com.gkfcsolution.reactiveprogramming_project1.domain;

import lombok.*;

/**
 * Created on 2025 at 15:56
 * File: null.java
 * Project: reactive-programming_project1
 *
 * @author Frank GUEKENG
 * @date 02/10/2025
 * @time 15:56
 */
@Data
@AllArgsConstructor
@NoArgsConstructor
@Builder
@ToString
public class Review {
    private long reviewId;
    private long bookId;
    private double ratings;
    private String comments;
}
