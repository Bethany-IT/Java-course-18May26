package com.example.bethapp_javacourse18may26;

public class App {
    public static void main(String[] args) throws Exception {
        TextBox box1 = new TextBox();
        TextBox box2 = box1;
        box1.setText("Hello BB");
        System.out.println(box2.text);
    }

}

// F1 -> String String name = F1();
// F2 -> double double num = F2();
// F3 -> Date Date date = F3();
// F4 var x = F4