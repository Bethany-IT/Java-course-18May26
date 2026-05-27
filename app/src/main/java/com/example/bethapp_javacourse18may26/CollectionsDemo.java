package com.example.bethapp_javacourse18may26;

import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

import java.util.stream.Stream;
//hello
public class CollectionsDemo {
    public static void show() {

// when we need to transform data we can use the map method
        List<Movie> movies = List.of(
                new Movie("a", 10),
                new Movie("b", 20),
                new Movie("c", 30),
                new Movie("d", 35),
                new Movie("e", 15));

        Map<String, Movie> map = movies.stream()
                .filter(movie -> movie.getNumberOfLikes() > 10)
                .collect(Collectors.toMap(Movie::getTitle, m -> m));

        System.out.println(map);

    }
}