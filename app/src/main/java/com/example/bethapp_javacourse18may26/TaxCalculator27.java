package com.example.bethapp_javacourse18may26;

public class TaxCalculator27 implements TaxCalculator {
    private double taxableIncome;

    public TaxCalculator27(double taxableIncome) {
        this.taxableIncome = taxableIncome;
    }

    @Override
    public double calculateTax() {
        System.out.println("Tax calculator of 2027 is used");
        return taxableIncome * 0.3;
    }
}