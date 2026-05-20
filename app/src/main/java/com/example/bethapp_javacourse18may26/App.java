package com.example.bethapp_javacourse18may26;

public class App {
    public static void main(String[] args) throws Exception {
        Employee employee = new Employee(6000, 20);
        int salary = employee.calculateWage(10);
        System.out.println(salary);
    }

}
// Encapsulation: Bundling the data and the operations on data in a single unit
// called class or object
// Abstraction: reducing the complexity by hiding unnecessary details(it helps
// us to enforce rules as well)
