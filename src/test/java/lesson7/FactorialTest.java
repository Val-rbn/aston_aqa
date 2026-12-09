package lesson7;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

public class FactorialTest {

    private Factorial factorial;

    @BeforeEach
    public void setUp() {
        factorial = new Factorial();
    }

    @Test
    public void testFactorialOfFive() {
        long expectedResult = 120;
        long actualResult = factorial.calculate(5);

        assertEquals(expectedResult, actualResult);
    }

    @Test
    public void testFactorialOfZero() {
        long expectedResult = 1;
        long actualResult = factorial.calculate(0);

        assertEquals(expectedResult, actualResult);
    }

    @Test
    public void testFactorialOfNegativeNumber() {
        assertThrows(IllegalArgumentException.class,
                () -> factorial.calculate(-1));
    }

    @Test
    public void testFactorialOfTwenty() {
        long expectedResult = 2432902008176640000L;
        long actualResult = factorial.calculate(20);

        assertEquals(expectedResult, actualResult);
    }

    @Test
    public void testFactorialOfNumberAboveTwenty() {
        assertThrows(IllegalArgumentException.class,
                () -> factorial.calculate(21));
    }
}

