package com.gkfcsolution.reactiveprogramming_project1.service;

import com.gkfcsolution.reactiveprogramming_project1.domain.Book;
import com.gkfcsolution.reactiveprogramming_project1.domain.Review;
import com.gkfcsolution.reactiveprogramming_project1.exception.BookException;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;

import java.util.List;

/**
 * Created on 2025 at 16:07
 * File: null.java
 * Project: reactive-programming_project1
 *
 * @author Frank GUEKENG
 * @date 02/10/2025
 * @time 16:07
 */
public class BookService {

    private Logger  log = LoggerFactory.getLogger(BookService.class);
    private BookInfoService bookInfoService;
    private ReviewService reviewService;

    public BookService(BookInfoService bookInfoService, ReviewService reviewService) {
        this.bookInfoService = bookInfoService;
        this.reviewService = reviewService;
    }

    public Flux<Book> getBooks(){
        var allBooks = bookInfoService.getBooks();
        return allBooks
                .flatMap(bookInfo -> {
                    Mono<List<Review>> reviews = reviewService.getReviews(bookInfo.getBookId()).collectList();
                    return reviews.map(review -> new Book(bookInfo, review));
                })
                .onErrorMap(throwable -> {
                    log.error("Exception is: " + throwable);
                    return new BookException("Exception occured while fetching book");
                })
                .log();
    }
    public Flux<Book> getBooksRetry(){
        var allBooks = bookInfoService.getBooks();
        return allBooks
                .flatMap(bookInfo -> {
                    Mono<List<Review>> reviews = reviewService.getReviews(bookInfo.getBookId()).collectList();
                    return reviews.map(review -> new Book(bookInfo, review));
                })
                .onErrorMap(throwable -> {
                    log.error("Exception is: " + throwable);
                    return new BookException("Exception occured while fetching book");
                })
                .retry(3)
                .log();
    }

    public Mono<Book> getBookById(long bookId){
        var book = bookInfoService.getBookById(bookId);
        var review = reviewService.getReviews(bookId)
                .collectList();

        return book.zipWith(review, Book::new);
    }
}
