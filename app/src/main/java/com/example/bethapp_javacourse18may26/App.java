package com.example.bethapp_javacourse18may26;

public class App {
    public static void main(String[] args) throws Exception {
        int wage = calculateWage(6000, 20, 10);
        System.out.println(wage);

        Employee employee = new Employee();
        employee.baseSalary = 6000;
        employee.hourlyRate = 20;
        employee.extraHours = 10;
        int salary = employee.calculateWage();
        System.out.println(salary);
    }

    public static int calculateWage(
            int baseSalary,
            int hourlyRate,
            int extraHours) {
        return baseSalary + (hourlyRate * extraHours);
    }
}
// Encapsulation: Bundling the data and the operations on data in a single unit
// called class or object
// clean code Robert C Martin

