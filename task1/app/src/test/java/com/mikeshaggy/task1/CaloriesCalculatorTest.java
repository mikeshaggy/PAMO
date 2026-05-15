package com.mikeshaggy.task1;

import org.junit.Test;

import static org.junit.Assert.assertEquals;

public class CaloriesCalculatorTest {

    private static final double DELTA = 0.01;


    @Test
    public void calculateBmr_male_returnsCorrectValue() {
        // Male, age=30, weight=80 kg, height=180 cm
        // 66.47 + (13.75*80) + (5.003*180) - (6.755*30)
        // = 66.47 + 1100 + 900.54 - 202.65 = 1864.36
        double bmr = CaloriesCalculator.calculateBmr(true, 30, 80, 180);
        assertEquals(1864.36, bmr, DELTA);
    }

    @Test
    public void calculateBmr_female_returnsCorrectValue() {
        // Female, age=25, weight=60 kg, height=165 cm
        // 655.1 + (9.563*60) + (1.850*165) - (4.676*25)
        // = 655.1 + 573.78 + 305.25 - 116.9 = 1417.23
        double bmr = CaloriesCalculator.calculateBmr(false, 25, 60, 165);
        assertEquals(1417.23, bmr, DELTA);
    }

    @Test
    public void calculateBmr_maleYoungLight_returnsCorrectValue() {
        // Male, age=20, weight=65 kg, height=170 cm
        // 66.47 + (13.75*65) + (5.003*170) - (6.755*20)
        // = 66.47 + 893.75 + 850.51 - 135.10 = 1675.63
        double bmr = CaloriesCalculator.calculateBmr(true, 20, 65, 170);
        assertEquals(1675.63, bmr, DELTA);
    }


    @Test
    public void applyActivityFactor_sedentary_multipliesBy1_2() {
        // position 0 → factor 1.2
        assertEquals(2400.0, CaloriesCalculator.applyActivityFactor(2000.0, 0), DELTA);
    }

    @Test
    public void applyActivityFactor_lightlyActive_multipliesBy1_375() {
        // position 1 → factor 1.375
        assertEquals(2750.0, CaloriesCalculator.applyActivityFactor(2000.0, 1), DELTA);
    }

    @Test
    public void applyActivityFactor_moderatelyActive_multipliesBy1_55() {
        // position 2 → factor 1.55
        assertEquals(3100.0, CaloriesCalculator.applyActivityFactor(2000.0, 2), DELTA);
    }

    @Test
    public void applyActivityFactor_veryActive_multipliesBy1_725() {
        // position 3 → factor 1.725
        assertEquals(3450.0, CaloriesCalculator.applyActivityFactor(2000.0, 3), DELTA);
    }

    @Test
    public void applyActivityFactor_extraActive_multipliesBy1_9() {
        // position 4 → factor 1.9
        assertEquals(3800.0, CaloriesCalculator.applyActivityFactor(2000.0, 4), DELTA);
    }

    @Test
    public void applyActivityFactor_unknownPosition_fallsBackToSedentary() {
        // unknown position → same as sedentary (1.2)
        assertEquals(2400.0, CaloriesCalculator.applyActivityFactor(2000.0, 99), DELTA);
    }
}
