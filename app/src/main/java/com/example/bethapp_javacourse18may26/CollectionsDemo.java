package com.example.bethapp_javacourse18may26;

import java.util.HashMap;
import java.util.Map;

public class CollectionsDemo {
    public static void show() {

// 1. Map is NOT part of the collection framework
// 2. It is very handy when it comes to search

        User u1 = new User("a", "e1");
        User u2 = new User("b", "e2");

        Map<String, User> map = new HashMap<>();
        map.put(u1.getEmail(), u1);
        map.put(u2.getEmail(), u2);
        // System.out.println(map);
// System.out.println(map.get("e2").getName()); // o(1) o(1000000)
// map.get("e2") ---> u2 ---->u2.getName();
// map.get("e2").getName();
// u1: {name: a, email: e1}
// u2: {name: b}, email: e2}
// map: {e1: u1, e2: u2}
// map.get(e2) ---> u2
// map.get(e2).getName()

// Set<String> keys = map.keySet();
        for (String key : map.keySet()) {
            System.out.println(map.get(key));
        }

        for (Map.Entry<String, User> entry : map.entrySet()) {
            System.out.println(entry.getValue());
        }
    }
}
// a , b, c, d, c, a -----------> pass it to a set ----> a, b, c, d