package com.example.bethapp_javacourse18may26;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

import java.util.Arrays;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.stream.Stream;

public class CollectionsDemo {
    public static void show() {
// water tank ---> collection
// pipe ----> stream
// stream workflow:
// 1: process data (Intermediate operations)
// 2: end the stream (Terminal operations)

// 1: From a collection
// List<Integer> numbers = List.of(1, 2, 3);
// numbers.stream()
// .forEach(number -> System.out.println(number));

// 2: From an array
// int[] numbers = { 1, 2, 3 };
// Arrays.stream(numbers)
// .forEach(number -> System.out.println(number));

// 3: From an orbitary number of objects
        Stream.of(1, 2, 3)
                .forEach(number -> System.out.println(number));
    }
}
// Functional interface: is an interface with only one abstract method
// 1. Consumers: (obj) -> void
// 2. Suppliers: () -> obj
// 3. Funtions: map(a, b) -> c
// 4. Predicates: test() -> boolean
