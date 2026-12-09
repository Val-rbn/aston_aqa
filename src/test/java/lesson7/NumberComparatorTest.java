package lesson7;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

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
        int actualResult = numberComparator.compare(10, 5);

        assertEquals(expectedResult, actualResult);
    }

    @Test
    public void testFirstNumberIsLess() {
        int expectedResult = -1;
        int actualResult = numberComparator.compare(5, 10);

        assertEquals(expectedResult, actualResult);
    }

    @Test
    public void testNumbersAreEqual() {
        int expectedResult = 0;
        int actualResult = numberComparator.compare(5, 5);

        assertEquals(expectedResult, actualResult);
    }
}
