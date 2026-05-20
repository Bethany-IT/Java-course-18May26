package com.example.bethapp_javacourse18may26;

public class TaxReport {
    private TaxCalculator calculator;

    public TaxReport(TaxCalculator calculator) {
        this.calculator = calculator;
    }

    public void printTax() {
        System.out.println(calculator.calculateTax());
    }
}
