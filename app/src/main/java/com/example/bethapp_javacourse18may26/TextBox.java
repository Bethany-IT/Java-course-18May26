package com.example.bethapp_javacourse18may26;

public class TextBox extends UIControl {
    public String text;

    public void setText(String text) {
        this.text = text;
    }

    public void clear() {
        this.text = "";
    }

}
