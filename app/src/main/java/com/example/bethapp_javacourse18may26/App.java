package com.example.bethapp_javacourse18may26;
import android.graphics.Point;

import java.awt.*;

public class App {
    public static void main(String[] args) throws Exception {


// primitive types vs reference types
        int x = 10;
        int y = x;
        x = 15;
        System.out.println(y);

        Point point1 = new Point(1, 2);
        Point point2 = point1;
        point1.x = 5;
        point1.y = 6;
        System.out.println(point2);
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
