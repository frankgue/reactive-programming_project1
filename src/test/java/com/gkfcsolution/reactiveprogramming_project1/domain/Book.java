package com.gkfcsolution.reactiveprogramming_project1.domain;

import lombok.*;

import java.util.List;

/**
 * Created on 2025 at 15:57
 * File: null.java
 * Project: reactive-programming_project1
 *
 * @author Frank GUEKENG
 * @date 02/10/2025
 * @time 15:57
 */
@Data
@AllArgsConstructor
@NoArgsConstructor
@Builder
@ToString
public class Book {
    private BookInfo bookInfo;
    private List<Review> reviews;
}
