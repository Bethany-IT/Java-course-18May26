package com.example.bethapp_javacourse18may26;
import android.graphics.Point;

import java.awt.*;

public class App {
    public static void main(String[] args) throws Exception {
        String firstName = "Reza";
        String lastName = "Aminian";

        String fullName = firstName + " " + lastName;
        System.out.println(fullName.toUpperCase());
        System.out.println(fullName.charAt(5));
        System.out.println(fullName.length());
        System.out.println(fullName.startsWith("bet"));
        System.out.println(fullName.indexOf("A"));
        System.out.println(fullName);

    }
}
// PascalCasing: SendEmailTo: Classes, Interfaces ...
// camelCasing: sendEmailTo: variables, functions
// scripting languages: js, PHP
// programming languages: Java, C++, Dart ...

// Dynamicly typed languages: JS, PHP
// let age = 25
// age = 'Reza'

// Strcit typed languages
// int age = 10
// age = 'Hi';
