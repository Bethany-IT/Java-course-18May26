package com.example.bethapp_javacourse18may26;

import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Collections;
import java.util.HashSet;
import java.util.List;
import java.util.Queue;
import java.util.Set;

public class CollectionsDemo {
    public static void show() {
// Set<String> set = new HashSet<>();
// set.add("sky");
// set.add("is");
// set.add("blue");
// set.add("blue");

// System.out.println(set);

// 1. How to get rid of duplicated values
// Collection<String> collection = new ArrayList<>();
// Collections.addAll(collection, "a", "b", "c", "c");
// Set<String> set = new HashSet<>(collection);
// System.out.println(set);
        Set<String> set1 = new HashSet<>(Arrays.asList("a", "b", "c"));
        Set<String> set2 = new HashSet<>(Arrays.asList("b", "c", "d"));

// Union
// set1.addAll(set2);
// System.out.println(set1);

// Intersection
// set1.retainAll(set2);
// System.out.println(set1);

// Difference
        set1.removeAll(set2);
        System.out.println(set1);

    }
}
// a , b, c, d, c, a -----------> pass it to a set ----> a, b, c, d