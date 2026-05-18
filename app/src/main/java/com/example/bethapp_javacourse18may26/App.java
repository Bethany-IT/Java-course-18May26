package com.example.bethapp_javacourse18may26;
import static java.lang.Math.*;
import java.text.NumberFormat;
import java.util.Scanner;


public class App {
    public static void main(String[] args) throws Exception {
        int income = 100000;
        boolean isHighIncome;

        if (income > 10000) {
            isHighIncome = true;
        } else {
            isHighIncome = false;
        }

        System.out.println(isHighIncome);
    }
}
