package com.example.bethapp_javacourse18may26;

public class App {
    public static void main(String[] args) throws Exception {
        Employee employee = new Employee(6000,20);
        int salary = employee.calculateWage(10); //DRY don't replicate yourself
        System.out.println(salary);
    }

    }
