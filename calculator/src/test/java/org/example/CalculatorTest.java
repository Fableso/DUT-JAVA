package org.example;

import org.example.exception.InvalidInputException;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;
import org.junit.jupiter.params.provider.ValueSource;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

class CalculatorTest {

    private Calculator calculator;

    @BeforeEach
    void setUp() {
        calculator = new Calculator();
    }

    @ParameterizedTest
    @CsvSource({
            "1.0, 2.0, 3.0",
            "5.5, 4.5, 10.0",
            "-1.0, 1.0, 0.0",
            "0.0, 0.0, 0.0",
            "10.5, -5.5, 5.0"
    })
    void testAdd(double a, double b, double expected) {
        assertEquals(expected, calculator.add(a, b), 0.001);
    }

    @ParameterizedTest
    @CsvSource({
            "5.0, 3.0, 2.0",
            "10.5, 5.5, 5.0",
            "-1.0, -1.0, 0.0",
            "0.0, 5.0, -5.0",
            "7.7, 2.2, 5.5"
    })
    void testSubtract(double a, double b, double expected) {
        assertEquals(expected, calculator.subtract(a, b), 0.001);
    }

    @ParameterizedTest
    @CsvSource({
            "2.0, 3.0, 6.0",
            "5.5, 2.0, 11.0",
            "-2.0, 3.0, -6.0",
            "0.0, 5.0, 0.0",
            "4.5, -2.0, -9.0"
    })
    void testMultiply(double a, double b, double expected) {
        assertEquals(expected, calculator.multiply(a, b), 0.001);
    }

    @ParameterizedTest
    @CsvSource({
            "6.0, 2.0, 3.0",
            "15.0, 3.0, 5.0",
            "-10.0, 2.0, -5.0",
            "0.0, 5.0, 0.0",
            "7.5, 2.5, 3.0"
    })
    void testDivide(double a, double b, double expected) {
        assertEquals(expected, calculator.divide(a, b), 0.001);
    }

    @Test
    void testDivideByZero() {
        ArithmeticException exception = assertThrows(ArithmeticException.class,
                () -> calculator.divide(5.0, 0.0));
        assertEquals("Division by zero is not allowed", exception.getMessage());
    }

    @ParameterizedTest
    @CsvSource({
            "4.0, 2.0",
            "9.0, 3.0",
            "16.0, 4.0",
            "0.0, 0.0",
            "2.25, 1.5"
    })
    void testSquareRoot(double input, double expected) throws InvalidInputException {
        assertEquals(expected, calculator.squareRoot(input), 0.001);
    }

    @ParameterizedTest
    @ValueSource(doubles = {-1.0, -5.5, -10.0, -0.1})
    void testSquareRootNegativeInput(double negativeInput) {
        InvalidInputException exception = assertThrows(InvalidInputException.class,
                () -> calculator.squareRoot(negativeInput));
        assertEquals("Square root of negative number is not allowed", exception.getMessage());
    }
}
