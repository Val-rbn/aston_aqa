package lesson7;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertAll;
import static org.junit.jupiter.api.Assertions.assertEquals;

public class NumberComparatorTest {

    private NumberComparator numberComparator;

    @BeforeEach
    public void setUp() {
        numberComparator = new NumberComparator();
    }

    @Test
    public void testFirstNumberIsGreater() {
        int expectedResult = 1;

        assertAll(
                () -> assertEquals(expectedResult, numberComparator.compare(10, 5)),
                () -> assertEquals(expectedResult, numberComparator.compare(-5, -10)),
                () -> assertEquals(expectedResult, numberComparator.compare(5, -5)),
                () -> assertEquals(expectedResult, numberComparator.compare(5, 0)),
                () -> assertEquals(expectedResult, numberComparator.compare(0, -5))
        );
    }

    @Test
    public void testFirstNumberIsLess() {
        int expectedResult = -1;

        assertAll(
                () -> assertEquals(expectedResult, numberComparator.compare(5, 10)),
                () -> assertEquals(expectedResult, numberComparator.compare(-10, -5)),
                () -> assertEquals(expectedResult, numberComparator.compare(-5, 5)),
                () -> assertEquals(expectedResult, numberComparator.compare(0, 5)),
                () -> assertEquals(expectedResult, numberComparator.compare(-5, 0))
        );
    }

    @Test
    public void testNumbersAreEqual() {
        int expectedResult = 0;

        assertAll(
                () -> assertEquals(expectedResult, numberComparator.compare(5, 5)),
                () -> assertEquals(expectedResult, numberComparator.compare(-5, -5)),
                () -> assertEquals(expectedResult, numberComparator.compare(0, 0))
        );
    }
}
