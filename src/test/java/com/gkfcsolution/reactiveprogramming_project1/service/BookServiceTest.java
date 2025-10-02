package com.gkfcsolution.reactiveprogramming_project1.service;

import org.junit.jupiter.api.Test;
import reactor.test.StepVerifier;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Created on 2025 at 16:17
 * File: JUnit5 Test Class.java.java
 * Project: reactive-programming_project1
 *
 * @author Frank GUEKENG
 * @date 02/10/2025
 * @time 16:17
 */
class BookServiceTest {

    private BookInfoService bookInfoService = new BookInfoService();
    private ReviewService reviewService = new ReviewService();
    private BookService bookService = new BookService(bookInfoService, reviewService);

    @Test
    void getBooks() {
        var books = bookService.getBooks();

        StepVerifier.create(books)
                .assertNext(book -> {
                    assertEquals("Book One", book.getBookInfo().getTitle());
                    assertEquals(2, book.getReviews().size());
                })
                .assertNext(book -> {
                    assertEquals("Book Two", book.getBookInfo().getTitle());
                    assertEquals(2, book.getReviews().size());
                })
                .assertNext(book -> {
                    assertEquals("Book Three", book.getBookInfo().getTitle());
                    assertEquals(2, book.getReviews().size());
                })
                .verifyComplete();
    }

    @Test
    void getBookById() {
        var book = bookService.getBookById(1);
        StepVerifier.create(book)
                .assertNext(newBook -> {
                    assertEquals("Book One", newBook.getBookInfo().getTitle());
                    assertEquals(2, newBook.getReviews().size());
                })
                .verifyComplete();
    }
}