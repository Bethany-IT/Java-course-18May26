package com.example.bethapp_javacourse18may26;


public class App {
    public static void main(String[] args) throws Exception {
// Interfaces defines capabilities
// "is a" relationship
// since 26 implements TaxCalculator intrface, 26 is a TaxCalculator
// same goes for 27
        TaxCalculator26 calculator26 = new TaxCalculator26(100);
        TaxCalculator calculator262 = new TaxCalculator26(100);
        TaxCalculator27 calculator27 = new TaxCalculator27(100);

        TaxReport report = new TaxReport(calculator26);
        report.printTax();

        TaxReport report2 = new TaxReport(calculator27);
        report2.printTax();

    }

}
// Inheritance is an "is a" relationship