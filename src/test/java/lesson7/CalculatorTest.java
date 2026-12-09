package lesson7;

import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

import static org.testng.Assert.assertEquals;
import static org.testng.Assert.assertThrows;

public class CalculatorTest {

    private Calculator calculator;

    @BeforeMethod
    public void setUp() {
        calculator = new Calculator();
    }

    @Test
    public void testAddition() {
        int expectedResult = 8;
        int actualResult = calculator.add(5, 3);

        assertEquals(actualResult, expectedResult);
    }

    @Test
    public void testSubtraction() {
        int expectedResult = 7;
        int actualResult = calculator.subtract(10, 3);

        assertEquals(actualResult, expectedResult);
    }

    @Test
    public void testMultiplication() {
        int expectedResult = 15;
        int actualResult = calculator.multiply(5, 3);

        assertEquals(actualResult, expectedResult);
    }

    @Test
    public void testDivision() {
        double expectedResult = 2.5;
        double actualResult = calculator.divide(5, 2);

        assertEquals(actualResult, expectedResult);
    }

    @Test
    public void testDivisionByZero() {
        assertThrows(ArithmeticException.class,
                () -> calculator.divide(5, 0));
    }
}