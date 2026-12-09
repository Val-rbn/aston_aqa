package lesson7;

import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;
import org.testng.asserts.SoftAssert;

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
        SoftAssert softAssert = new SoftAssert();

        softAssert.assertEquals(calculator.add(5, 3), 8);
        softAssert.assertEquals(calculator.add(-5, -3), -8);
        softAssert.assertEquals(calculator.add(5, -3), 2);
        softAssert.assertEquals(calculator.add(-5, 3), -2);
        softAssert.assertEquals(calculator.add(5, 0), 5);
        softAssert.assertEquals(calculator.add(0, 5), 5);
        softAssert.assertEquals(calculator.add(0, 0), 0);
        softAssert.assertEquals(calculator.add(-5, 5), 0);

        softAssert.assertAll();
    }

    @Test
    public void testSubtraction() {
        SoftAssert softAssert = new SoftAssert();

        softAssert.assertEquals(calculator.subtract(10, 3), 7);
        softAssert.assertEquals(calculator.subtract(-10, -3), -7);
        softAssert.assertEquals(calculator.subtract(10, -3), 13);
        softAssert.assertEquals(calculator.subtract(-10, 3), -13);
        softAssert.assertEquals(calculator.subtract(5, 0), 5);
        softAssert.assertEquals(calculator.subtract(0, 5), -5);
        softAssert.assertEquals(calculator.subtract(0, 0), 0);
        softAssert.assertEquals(calculator.subtract(5, 5), 0);
        softAssert.assertEquals(calculator.subtract(3, 10), -7);

        softAssert.assertAll();
    }

    @Test
    public void testMultiplication() {
        SoftAssert softAssert = new SoftAssert();

        softAssert.assertEquals(calculator.multiply(5, 3), 15);
        softAssert.assertEquals(calculator.multiply(-5, -3), 15);
        softAssert.assertEquals(calculator.multiply(5, -3), -15);
        softAssert.assertEquals(calculator.multiply(-5, 3), -15);
        softAssert.assertEquals(calculator.multiply(5, 0), 0);
        softAssert.assertEquals(calculator.multiply(0, 5), 0);
        softAssert.assertEquals(calculator.multiply(0, 0), 0);
        softAssert.assertEquals(calculator.multiply(5, 1), 5);

        softAssert.assertAll();
    }

    @Test
    public void testDivision() {
        SoftAssert softAssert = new SoftAssert();

        softAssert.assertEquals(calculator.divide(10, 2), 5.0);
        softAssert.assertEquals(calculator.divide(5, 2), 2.5);
        softAssert.assertEquals(calculator.divide(-10, -2), 5.0);
        softAssert.assertEquals(calculator.divide(10, -2), -5.0);
        softAssert.assertEquals(calculator.divide(-10, 2), -5.0);
        softAssert.assertEquals(calculator.divide(0, 5), 0.0);
        softAssert.assertEquals(calculator.divide(5, 1), 5.0);
        softAssert.assertEquals(calculator.divide(5, 5), 1.0);
        softAssert.assertEquals(calculator.divide(2, 4), 0.5);

        softAssert.assertAll();
    }

    @Test
    public void testDivisionByZero() {
        assertThrows(ArithmeticException.class,
                () -> calculator.divide(5, 0));

        assertThrows(ArithmeticException.class,
                () -> calculator.divide(-5, 0));

        assertThrows(ArithmeticException.class,
                () -> calculator.divide(0, 0));
    }
}