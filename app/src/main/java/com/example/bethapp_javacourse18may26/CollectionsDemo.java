package com.example.bethapp_javacourse18may26;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class CollectionsDemo {
    public static void show() {
// water tank ---> collection
// pipe ----> stream
// stream workflow:
// 1: process data (Intermediate operations)
// 2: end the stream (Terminal operations)

        List<Integer> numbers = List.of(1, 2, 3);
        numbers.stream()
                .forEach(number -> System.out.println(number));

    }
}
// a , b, c, d, c, a -----------> pass it to a set ----> a, b, c, d