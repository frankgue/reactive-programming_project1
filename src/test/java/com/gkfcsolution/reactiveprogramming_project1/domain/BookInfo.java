package com.gkfcsolution.reactiveprogramming_project1.domain;

import lombok.*;

/**
 * Created on 2025 at 15:40
 * File: null.java
 * Project: reactive-programming_project1
 *
 * @author Frank GUEKENG
 * @date 02/10/2025
 * @time 15:40
 */
@Data
@AllArgsConstructor
@NoArgsConstructor
@Builder
@ToString
public class BookInfo {
    private long bookId;
    private String title;
    private String author;
    private String ISBN;
}
