package com.example.bethapp_javacourse18may26;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.stream.Stream;

public class CollectionsDemo {
    public static void show() {

// when we need to transform data we can use the map method
        List<Movie> movies = List.of(
                new Movie("a", 10),
                new Movie("b", 20),
                new Movie("c", 30));

        movies.stream()
                .filter(movie -> movie.getNumberOfLikes() > 10)
                .forEach(movie -> System.out.println(movie.getTitle()));
    }
}