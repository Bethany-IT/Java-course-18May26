package com.example.bethapp_javacourse18may26;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;



public class CollectionsDemo {

    public static void show() {
        Collection<String> collection = new ArrayList<>();
// collection.add("a");
// collection.add("b");
// collection.add("c");
        Collections.addAll(collection, "a", "b", "c");
        System.out.println(collection.contains("z"));
        collection.remove("a");
        System.out.println(collection.size());
        collection.clear();
        System.out.println(collection);
        System.out.println(collection.isEmpty());
    }

    //members who have the static keyword they are class member. So we want to use.
    //Static:This method belongs to the class, not to an object.
    //Interface just contract.



}
