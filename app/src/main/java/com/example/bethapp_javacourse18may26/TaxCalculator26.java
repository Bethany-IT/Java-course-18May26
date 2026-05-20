package com.example.bethapp_javacourse18may26;

public class TaxCalculator26 implements TaxCalculator {
    private double taxableIncome;

    public TaxCalculator26(double taxableIncome) {
        this.taxableIncome = taxableIncome;
    }

    @Override
    public double calculateTax() {
        System.out.println("Tax calculator of 2026 is used");
        return taxableIncome * 0.2;
    }

}