package com.mikeshaggy.task1;

public class CaloriesCalculator {

    public static double calculateBmr(boolean male, int age, double weightKg, double heightCm) {
        if (male) {
            return 66.47 + (13.75 * weightKg) + (5.003 * heightCm) - (6.755 * age);
        } else {
            return 655.1 + (9.563 * weightKg) + (1.850 * heightCm) - (4.676 * age);
        }
    }

    public static double applyActivityFactor(double bmr, int activityPosition) {
        double factor;
        switch (activityPosition) {
            case 1:  factor = 1.375; break;
            case 2:  factor = 1.55;  break;
            case 3:  factor = 1.725; break;
            case 4:  factor = 1.9;   break;
            default: factor = 1.2;   break;
        }
        return bmr * factor;
    }
}
