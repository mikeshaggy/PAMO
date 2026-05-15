package com.mikeshaggy.task1;

public class BmiCalculator {

    public static double calculate(double weightKg, double heightCm) {
        double heightM = heightCm / 100.0;
        return weightKg / (heightM * heightM);
    }

    public static String interpret(double bmi) {
        if (bmi < 18.5) return "Niedowaga";
        if (bmi < 25.0) return "Waga prawidłowa";
        if (bmi < 30.0) return "Nadwaga";
        return "Otyłość";
    }
}
