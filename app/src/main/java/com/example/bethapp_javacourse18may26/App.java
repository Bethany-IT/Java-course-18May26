package com.example.bethapp_javacourse18may26;


public class App {
    public static void main(String[] args) throws Exception {
        UIControl[] controls = {
                new UIControl(),
                new TextBox(),
                new CheckBox()
        };

// polymorphism
// poly: many
// morphism: form
        for (UIControl control : controls) {
            control.render();
        }

    }

}
// Inheritance is an "is a" relationship