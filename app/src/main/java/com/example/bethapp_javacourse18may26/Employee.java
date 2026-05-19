package com.example.bethapp_javacourse18may26;

public class Employee {
    public int baseSalary;
    public int hourlyRate;

    public Employee(int baseSalary, int hourlyRate){
       this.baseSalary = baseSalary;
       this.hourlyRate = hourlyRate;
    }

    public int calculateWage(int extraHours){
        return baseSalary + (hourlyRate * extraHours);
    }
}
