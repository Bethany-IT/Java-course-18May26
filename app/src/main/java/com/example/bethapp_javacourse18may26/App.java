package com.example.bethapp_javacourse18may26;
import static java.lang.Math.*;
import java.text.NumberFormat;

public class App {
    public static void main(String[] args) throws Exception {
        NumberFormat currency = NumberFormat.getCurrencyInstance();
        String result = currency.format(123.45);
        System.out.println(result);

        String percent = NumberFormat.getPercentInstance().format(0.2);
        System.out.println(percent);
    }
}
