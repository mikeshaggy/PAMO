package com.mikeshaggy.task1;

import org.junit.Test;

import static org.junit.Assert.assertEquals;

public class BmiCalculatorTest {

    private static final double DELTA = 0.01;

    @Test
    public void calculate_typicalMale_returnsCorrectBmi() {
        // 70 kg, 175 cm  →  70 / 1.75^2 = 22.857…
        assertEquals(22.86, BmiCalculator.calculate(70, 175), DELTA);
    }

    @Test
    public void calculate_highBmi_returnsCorrectBmi() {
        // 90 kg, 160 cm  →  90 / 1.60^2 = 35.156…
        assertEquals(35.16, BmiCalculator.calculate(90, 160), DELTA);
    }

    @Test
    public void calculate_lowBmi_returnsCorrectBmi() {
        // 50 kg, 175 cm  →  50 / 1.75^2 = 16.326…
        assertEquals(16.33, BmiCalculator.calculate(50, 175), DELTA);
    }

    @Test
    public void interpret_belowUnderweightBoundary_returnsUnderweight() {
        assertEquals("Niedowaga", BmiCalculator.interpret(17.0));
    }

    @Test
    public void interpret_justBelowNormalBoundary_returnsUnderweight() {
        assertEquals("Niedowaga", BmiCalculator.interpret(18.49));
    }

    @Test
    public void interpret_atNormalBoundary_returnsNormal() {
        assertEquals("Waga prawidłowa", BmiCalculator.interpret(18.5));
    }

    @Test
    public void interpret_midNormal_returnsNormal() {
        assertEquals("Waga prawidłowa", BmiCalculator.interpret(22.0));
    }

    @Test
    public void interpret_atOverweightBoundary_returnsOverweight() {
        assertEquals("Nadwaga", BmiCalculator.interpret(25.0));
    }

    @Test
    public void interpret_midOverweight_returnsOverweight() {
        assertEquals("Nadwaga", BmiCalculator.interpret(27.5));
    }

    @Test
    public void interpret_atObeseBoundary_returnsObese() {
        assertEquals("Otyłość", BmiCalculator.interpret(30.0));
    }

    @Test
    public void interpret_highObese_returnsObese() {
        assertEquals("Otyłość", BmiCalculator.interpret(40.0));
    }
}
