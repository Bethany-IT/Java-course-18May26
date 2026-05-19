package com.example.bethapp_javacourse18may26

public class App {
    public static void main(String[] args) throws Exception {

        TextBox box1 = new TextBox();
        box1.setText("Hello World");
        System.out.println(box1.text.toUpperCase());

        TextBox box2 = new TextBox();
        box2.setText("Programming is easy");
        System.out.println(box2.text);

    }
}
