package com.lpu.service;

import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

public class CalculatorServiceTest {

    CalculatorService service = new CalculatorService();

    @Test
    public void testAdd() {
        Assertions.assertEquals(10, service.add(5, 5));
    }

    @Test
    public void testSubtract() {
        Assertions.assertEquals(2, service.subtract(5, 3));
    }

    @Test
    public void testMultiply() {
        Assertions.assertEquals(15, service.multiply(5, 3));
    }

    @Test

    public void testDivideByZero() {
        CalculatorService service = new CalculatorService();

        Assertions.assertThrows(
                ArithmeticException.class,
                () -> service.divide(10, 0)
        );
    }

    @Test
    public void testModulus() {
        Assertions.assertEquals(2, service.modulus(5, 3));
    }

    @Test
    public void testPower() {
        Assertions.assertEquals(4, service.power(2, 2));
    }

    @Test
    public void testSquare() {
        Assertions.assertEquals(25, service.square(5));
    }

    @Test
    public void testIsPositive() {
        Assertions.assertTrue(service.isPositive(5));
    }

    @Test
    public void testIsNegative() {
        Assertions.assertTrue(service.isNegative(-3));
    }
}
