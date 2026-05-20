package com.example.bethapp_javacourse18may26;

public class TextBox extends UIControl {
    public String text;

    public void setText(String text) {//把文字放进去。
        this.text = text;
    }

    public void clear() {
        this.text = "";
    }

    public void render(){
        System.out.println("Render text box");
    }
}
