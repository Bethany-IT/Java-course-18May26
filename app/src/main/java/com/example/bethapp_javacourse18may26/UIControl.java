package com.example.bethapp_javacourse18may26;

public class UIControl {
    private boolean isEnabled = true;

    public void enable(){
        isEnabled = true;
    }

    public void disable(){
        isEnabled = false;
    }

    public boolean isEnabled() {
        return isEnabled;
    }
    public void render(){
        System.out.println("Render UI Control");
    }
}