package lesson7;

import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

import static org.testng.Assert.assertEquals;
import static org.testng.Assert.assertThrows;

public class FactorialTest {

    private Factorial factorial;

    @BeforeMethod
    public void setUp() {
        factorial = new Factorial();
    }

    @Test
    public void testFactorialOfFive() {
        long expectedResult = 120;
        long actualResult = factorial.calculate(5);

        assertEquals(actualResult, expectedResult);
    }

    @Test
    public void testFactorialOfZero() {
        long expectedResult = 1;
        long actualResult = factorial.calculate(0);

        assertEquals(actualResult, expectedResult);
    }

    @Test
    public void testFactorialOfTwenty() {
        long expectedResult = 2432902008176640000L;
        long actualResult = factorial.calculate(20);

        assertEquals(actualResult, expectedResult);
    }

    @Test
    public void testFactorialOfNegativeNumber() {
        assertThrows(IllegalArgumentException.class,
                () -> factorial.calculate(-1));
    }

    @Test
    public void testFactorialOfNumberAboveTwenty() {
        assertThrows(IllegalArgumentException.class,
                () -> factorial.calculate(21));
    }
}