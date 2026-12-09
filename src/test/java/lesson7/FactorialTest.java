package lesson7;

import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;
import org.testng.asserts.SoftAssert;

import static org.testng.Assert.assertEquals;
import static org.testng.Assert.assertThrows;

public class FactorialTest {

    private Factorial factorial;

    @BeforeMethod
    public void setUp() {
        factorial = new Factorial();
    }

    @Test
    public void testFactorialOfPositiveNumbers() {
        SoftAssert softAssert = new SoftAssert();

        softAssert.assertEquals(factorial.calculate(1), 1L);
        softAssert.assertEquals(factorial.calculate(2), 2L);
        softAssert.assertEquals(factorial.calculate(5), 120L);
        softAssert.assertEquals(factorial.calculate(10), 3628800L);

        softAssert.assertAll();
    }

    @Test
    public void testFactorialOfBoundaryValues() {
        SoftAssert softAssert = new SoftAssert();

        softAssert.assertEquals(factorial.calculate(0), 1L);
        softAssert.assertEquals(factorial.calculate(20), 2432902008176640000L);

        softAssert.assertAll();
    }

    @Test
    public void testFactorialOfInvalidNumbers() {
        assertThrows(IllegalArgumentException.class,
                () -> factorial.calculate(-1));

        assertThrows(IllegalArgumentException.class,
                () -> factorial.calculate(-5));

        assertThrows(IllegalArgumentException.class,
                () -> factorial.calculate(21));

        assertThrows(IllegalArgumentException.class,
                () -> factorial.calculate(25));
    }
}