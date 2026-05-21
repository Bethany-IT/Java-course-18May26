package com.example.bethapp_javacourse18may26;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.List;


public class CollectionsDemo {
    public static void show() {
        List<String> list = new ArrayList<>();
// list.add("a");
// list.add("b");
// list.add("c");
// list.add(0, "!");
        Collections.addAll(list, "a", "b", "c", "b");
        list.set(0, "a+");
        System.out.println(list.get(2));
        list.remove(0); // b c b
        System.out.println(list.indexOf("b"));
        System.out.println(list.lastIndexOf("b"));
        System.out.println(list);
    }
}
