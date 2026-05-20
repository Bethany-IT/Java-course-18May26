package com.example.bethapp_javacourse18may26;

public class App {
    public static void main(String[] args) throws Exception {
        Employee employee = new Employee(6000, 20);
        Employee employee2 = new Employee(1000);

        System.out.println(Employee.getNumberOfEmplyees());

    }

}
// Method overloading: defining a method with the same name but DIFFERENT
// SIGNATURES(return type + parametrs) IN THE SAME CLASS.

// A & B
// A & B & C
// A & C
// V & B