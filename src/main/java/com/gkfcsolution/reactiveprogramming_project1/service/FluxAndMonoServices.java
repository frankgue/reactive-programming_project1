package com.gkfcsolution.reactiveprogramming_project1.service;

import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;

import java.time.Duration;
import java.util.List;
import java.util.Random;

/**
 * Created on 2025 at 13:36
 * File: null.java
 * Project: reactive-programming_project1
 *
 * @author Frank GUEKENG
 * @date 02/10/2025
 * @time 13:36
 */
public class FluxAndMonoServices {
    public Flux<String> fruitsFlux(){
        return Flux.fromIterable(List.of("Mango","Orange","Banana")).log();
    }
    public Flux<String> fruitsFluxMap(){
        return Flux.fromIterable(List.of("Mango","Orange","Banana"))
                .map(String::toUpperCase)
                .log();
    }
    public Flux<String> fruitsFluxFilter(int number){
        return Flux.fromIterable(List.of("Mango","Orange","Banana"))
                .filter(fruit -> fruit.length() > number)
                .log();
    }
    public Flux<String> fruitsFluxFilterMap(int number){
        return Flux.fromIterable(List.of("Mango","Orange","Banana"))
                .filter(fruit -> fruit.length() > number)
                .map(String::toUpperCase)
                .log();
    }

    public Flux<String> fruitsFluxFlatMap(){
        return Flux.fromIterable(List.of("Mango","Orange","Banana"))
                .flatMap(fruit -> Flux.just(fruit.split("")))
                .log();
    }
    public Flux<String> fruitsFluxFlatMapAsync(){
        return Flux.fromIterable(List.of("Mango","Orange","Banana"))
                .flatMap(fruit -> Flux.just(fruit.split("")))
                .delayElements(Duration.ofMillis(new Random().nextInt(1000)))
                .log();
    }
    public Flux<String> fruitsFluxFlatConcatMap(){
        return Flux.fromIterable(List.of("Mango","Orange","Banana"))
                .concatMap(fruit -> Flux.just(fruit.split("")))
                .delayElements(Duration.ofMillis(new Random().nextInt(1000)))
                .log();
    }
    public Mono<List<String>> fruitsMonoFlatMap(){
        return Mono.just("Mango")
                .flatMap(f -> Mono.just(List.of(f.split(""))))
                .log();
    }

    public Mono<String> fruitMono(){
        return Mono.justOrEmpty("Mango").log();
    }

    public static void main(String[] args) {
        FluxAndMonoServices fluxAndMonoServices = new FluxAndMonoServices();
        fluxAndMonoServices.fruitsFlux().subscribe(System.out::println);

        fluxAndMonoServices.fruitMono().subscribe(fruit -> System.out.println("Mono -> fruit = " + fruit));
    }
}
