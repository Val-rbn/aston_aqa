package lesson7;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

public class CalculatorTest {

    private Calculator calculator;

    @BeforeEach
    public void setUp() {
        calculator = new Calculator();
    }

    @Test
    public void testAddition() {
        int expectedResult = 8;
        int actualResult = calculator.add(5, 3);

        assertEquals(expectedResult, actualResult);
    }

    @Test
    public void testSubtraction() {
        int expectedResult = 7;
        int actualResult = calculator.subtract(10, 3);

        assertEquals(expectedResult, actualResult);
    }

    @Test
    public void testMultiplication() {
        int expectedResult = 15;
        int actualResult = calculator.multiply(5, 3);

        assertEquals(expectedResult, actualResult);
    }

    @Test
    public void testDivision() {
        double expectedResult = 2.5;
        double actualResult = calculator.divide(5, 2);

        assertEquals(expectedResult, actualResult);
    }

    @Test
    public void testDivisionByZero() {
        assertThrows(ArithmeticException.class,
                () -> calculator.divide(5, 0));
    }
}
