package org.example;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

class CalculatorTest {
    private final Calculator calculator = new Calculator();

    @Test
    void arithmeticOperationsWork() {
        assertEquals(15, calculator.add(10, 5));
        assertEquals(5, calculator.subtract(10, 5));
        assertEquals(50, calculator.multiply(10, 5));
        assertEquals(2.0, calculator.divide(10, 5), 0.0001);
        assertEquals(1, calculator.modulus(10, 3));
    }

    @Test
    void divisionByZeroThrows() {
        assertThrows(ArithmeticException.class, () -> calculator.divide(10, 0));
    }

    @Test
    void modulusByZeroThrows() {
        assertThrows(ArithmeticException.class, () -> calculator.modulus(10, 0));
    }
}
