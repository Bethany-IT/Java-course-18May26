package com.example.bethapp_javacourse18may26;

public class Employee {
    private int baseSalary;
    private int hourlyRate;
    private static int numberOfEmployees;

    public Employee(int baseSalary, int hourlyRate) {
        setBaseSalary(baseSalary);
        setHourlyRate(hourlyRate);
        numberOfEmployees++;
    }

    public Employee(int baseSalary) { // setBaseSalary(baseSalary);
        this(baseSalary, 0); //改去呼叫上面那个 constructor
    }

    public int calculateWage(int extraHours) {
        return baseSalary + (hourlyRate * extraHours);
    }

    public int calculateWage() {// return baseSalary;
        return calculateWage(0);
    }

    public int getBaseSalary() { //读取资料。
        return baseSalary;
    }
    public int getHourlyRate() {
        return hourlyRate;
    }

    public void setBaseSalary(int baseSalary) {
        if (baseSalary <= 0)
            throw new IllegalArgumentException("Salary cannot be 0 or less ");
        this.baseSalary = baseSalary;
    }

    public void setHourlyRate(int hourlyRate) {
        if (hourlyRate < 0)
            throw new IllegalArgumentException("Hourly rate cannot be 0 or less");
        this.hourlyRate = hourlyRate;
    }

    public static int getNumberOfEmplyees() { //chk How many employees
        return numberOfEmployees;
    }

}
