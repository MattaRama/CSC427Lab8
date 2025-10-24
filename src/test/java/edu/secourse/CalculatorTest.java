package edu.secourse;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class CalculatorTest {
    @org.junit.jupiter.api.Test
    @DisplayName("add(int, int): add two numbers")
    void add_1() {
        assertAll(
                () -> assertEquals(2, Calculator.add(1, 1)),
                () -> assertEquals(2, Calculator.add(2, 0)),
                () -> assertEquals(-1, Calculator.add(2, -3))
        );
    }


    @org.junit.jupiter.api.Test
    @DisplayName("add(double, double): add two numbers")
    void add_2() {
        assertAll(
                () -> assertEquals(2, Calculator.add(1d, 1d)),
                () -> assertEquals(2, Calculator.add(2d, 0d)),
                () -> assertEquals(-1, Calculator.add(2d, -3d))
        );
    }

    @org.junit.jupiter.api.Test
    @DisplayName("multiply(int, int): multiply two numbers")
    void multiply_1() {
        assertAll(
                () -> assertEquals(6, Calculator.multiply(2, 3)),
                () -> assertEquals(-6, Calculator.multiply(-2, 3)),
                () -> assertEquals(6, Calculator.multiply(-2, -3)),
                () -> assertEquals(0, Calculator.multiply(-3, 0))
        );
    }

    @org.junit.jupiter.api.Test
    @DisplayName("multiply(double double): multiply two numbers")
    void multiply_2() {
        assertAll(
                () -> assertEquals(6, Calculator.multiply(2d, 3d)),
                () -> assertEquals(-6, Calculator.multiply(-2d, 3d)),
                () -> assertEquals(6, Calculator.multiply(-2d, -3d)),
                () -> assertEquals(0, Calculator.multiply(-3d, 0d))
        );
    }

    @org.junit.jupiter.api.Test
    @DisplayName("sqrt(): square root of a number")
    void sqrt() {
        assertAll(
                () -> assertEquals(5, Calculator.sqrt(25)),
                () -> assertEquals(4, Calculator.sqrt(16)),
                () -> assertEquals(0, Calculator.sqrt(0)),
                () -> assertEquals(Double.NaN, Calculator.sqrt(-1))
        );
    }

    @Test
    void divide() {
        assertAll(
                () -> assertEquals(1, Calculator.divide(3, 2)),
                () -> assertEquals(5, Calculator.divide(25, 5)),
                () -> assertThrows(Exception.class, () -> Calculator.divide(5, 0))
        );
    }
}