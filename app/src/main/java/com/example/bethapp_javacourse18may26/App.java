package com.example.bethapp_javacourse18may26;
import static java.lang.Math.*;
import java.text.NumberFormat;
import java.util.Scanner;


public class App {
    public static void main(String[] args) throws Exception {
        byte temprature = 5;
        if (temprature >= 30) {
            System.out.println("It is a hot day");
        } else if (temprature > 20) {
            System.out.println("It is a nice day");
        } else {
            System.out.println("It is a cold day");
        }
    }
}
