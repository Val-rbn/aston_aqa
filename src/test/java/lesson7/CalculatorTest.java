package lesson7;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

public class CalculatorTest {

    private Calculator calculator;

    @BeforeEach
    public void setUp() {
        calculator = new Calculator();
    }

    @Test
    public void testAddition() {
        assertAll(
                () -> assertEquals(8, calculator.add(5, 3)),
                () -> assertEquals(-8, calculator.add(-5, -3)),
                () -> assertEquals(2, calculator.add(5, -3)),
                () -> assertEquals(-2, calculator.add(-5, 3)),
                () -> assertEquals(5, calculator.add(5, 0)),
                () -> assertEquals(5, calculator.add(0, 5)),
                () -> assertEquals(0, calculator.add(0, 0)),
                () -> assertEquals(0, calculator.add(-5, 5))
        );
    }

    @Test
    public void testSubtraction() {
        assertAll(
                () -> assertEquals(7, calculator.subtract(10, 3)),
                () -> assertEquals(-7, calculator.subtract(-10, -3)),
                () -> assertEquals(13, calculator.subtract(10, -3)),
                () -> assertEquals(-13, calculator.subtract(-10, 3)),
                () -> assertEquals(5, calculator.subtract(5, 0)),
                () -> assertEquals(-5, calculator.subtract(0, 5)),
                () -> assertEquals(0, calculator.subtract(0, 0)),
                () -> assertEquals(0, calculator.subtract(5, 5)),
                () -> assertEquals(-7, calculator.subtract(3, 10))
        );
    }

    @Test
    public void testMultiplication() {
        assertAll(
                () -> assertEquals(15, calculator.multiply(5, 3)),
                () -> assertEquals(15, calculator.multiply(-5, -3)),
                () -> assertEquals(-15, calculator.multiply(5, -3)),
                () -> assertEquals(-15, calculator.multiply(-5, 3)),
                () -> assertEquals(0, calculator.multiply(5, 0)),
                () -> assertEquals(0, calculator.multiply(0, 5)),
                () -> assertEquals(0, calculator.multiply(0, 0)),
                () -> assertEquals(5, calculator.multiply(5, 1))
        );
    }

    @Test
    public void testDivision() {
        assertAll(
                () -> assertEquals(5.0, calculator.divide(10, 2)),
                () -> assertEquals(2.5, calculator.divide(5, 2)),
                () -> assertEquals(5.0, calculator.divide(-10, -2)),
                () -> assertEquals(-5.0, calculator.divide(10, -2)),
                () -> assertEquals(-5.0, calculator.divide(-10, 2)),
                () -> assertEquals(0.0, calculator.divide(0, 5)),
                () -> assertEquals(5.0, calculator.divide(5, 1)),
                () -> assertEquals(1.0, calculator.divide(5, 5)),
                () -> assertEquals(0.5, calculator.divide(2, 4))
        );
    }

    @Test
    public void testDivisionByZero() {
        assertAll(
                () -> assertThrows(ArithmeticException.class,
                        () -> calculator.divide(5, 0)),
                () -> assertThrows(ArithmeticException.class,
                        () -> calculator.divide(-5, 0)),
                () -> assertThrows(ArithmeticException.class,
                        () -> calculator.divide(0, 0))
        );
    }
}
