package com.example.bethapp_javacourse18may26;

public class CheckBox extends UIControl {
    private boolean isChecked;//propety in the class

        public void check(){
        isChecked = true;
        }

        public void uncheck(){
            isChecked = false;
        }

        public boolean isChecked(){ //method in the class
            return isChecked;
        }

    public void render(){
        System.out.println("Render check box");
    }

}
