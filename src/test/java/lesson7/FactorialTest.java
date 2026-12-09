package lesson7;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

public class FactorialTest {

    private Factorial factorial;

    @BeforeEach
    public void setUp() {
        factorial = new Factorial();
    }

    @Test
    public void testFactorialOfPositiveNumbers() {
        assertAll(
                () -> assertEquals(1L, factorial.calculate(1)),
                () -> assertEquals(2L, factorial.calculate(2)),
                () -> assertEquals(120L, factorial.calculate(5)),
                () -> assertEquals(3628800L, factorial.calculate(10))
        );
    }

    @Test
    public void testFactorialOfBoundaryValues() {
        assertAll(
                () -> assertEquals(1L, factorial.calculate(0)),
                () -> assertEquals(2432902008176640000L, factorial.calculate(20))
        );
    }

    @Test
    public void testFactorialOfInvalidNumbers() {
        assertAll(
                () -> assertThrows(IllegalArgumentException.class,
                        () -> factorial.calculate(-1)),
                () -> assertThrows(IllegalArgumentException.class,
                        () -> factorial.calculate(-5)),
                () -> assertThrows(IllegalArgumentException.class,
                        () -> factorial.calculate(21)),
                () -> assertThrows(IllegalArgumentException.class,
                        () -> factorial.calculate(25))
        );
    }
}

