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

        List<User> list = List.of(
                new User("a", "e1"),
                new User("b", "e2"),
                new User("c", "e3"));

// what is the name of the user with email "e2"
// cost o(n)
        for (User user : list) {
            if (user.getEmail().equals("e2"))
                System.out.println(user.getName());
        }

    }
}
// a , b, c, d, c, a -----------> pass it to a set ----> a, b, c, d