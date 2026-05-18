package com.example.bethapp_javacourse18may26;

public class App {
    public static void main(String[] args) throws Exception {
        short a = 2;
// Implicit casting
        int b = a + 1;
        System.out.println(b);

        float c = 3.4F;
        float d = c + 1;
        System.out.println(d);

// Explicit casting
        float x = 5.4F;
        int y = (int) x + 2;
        System.out.println(y);
// int = float + float
// BIDMAS
// 30 - 1
    }
}
