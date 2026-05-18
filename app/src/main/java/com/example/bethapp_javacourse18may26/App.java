package com.example.bethapp_javacourse18may26;
import static java.lang.Math.*;
import java.text.NumberFormat;
import java.util.Scanner;


public class App {
    public static void main(String[] args) throws Exception {
        int number = 15;

        if (number % 5 == 0 && number % 3 == 0) {
            System.out.println("FIZZ BUZZ");
        } else if (number % 5 == 0) {
            System.out.println("FIZZ");
        } else if (number % 3 == 0) {
            System.out.println("BUZZ");
        } else {
            System.out.println("No FIZZ No BUZZ");
        }
    }
}
