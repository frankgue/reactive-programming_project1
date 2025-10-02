package com.gkfcsolution.reactiveprogramming_project1.service;

import com.gkfcsolution.reactiveprogramming_project1.domain.BookInfo;
import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;

import java.util.List;

/**
 * Created on 2025 at 15:58
 * File: null.java
 * Project: reactive-programming_project1
 *
 * @author Frank GUEKENG
 * @date 02/10/2025
 * @time 15:58
 */
public class BookInfoService {

    public Flux<BookInfo> getBooks(){
        var books = List.of(
                new BookInfo(1, "Book One", "Author One","1212121212"),
                new BookInfo(2, "Book Two", "Author Two","2425252525"),
                new BookInfo(3, "Book Three", "Author Three","3232323232")
        );
       return Flux.fromIterable(books);
    }

    public Mono<BookInfo> getBookById(long bookId){
        var book = new BookInfo(bookId,"Book One", "Author One","1212121212");
        return Mono.just(book);
    }
}
