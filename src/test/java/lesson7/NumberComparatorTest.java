package lesson7;

import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

import static org.testng.Assert.assertEquals;

public class NumberComparatorTest {

    private NumberComparator numberComparator;

    @BeforeMethod
    public void setUp() {
        numberComparator = new NumberComparator();
    }

    @Test
    public void testFirstNumberIsGreater() {
        int expectedResult = 1;
        int actualResult = numberComparator.compare(10, 5);

        assertEquals(actualResult, expectedResult);
    }

    @Test
    public void testFirstNumberIsLess() {
        int expectedResult = -1;
        int actualResult = numberComparator.compare(5, 10);

        assertEquals(actualResult, expectedResult);
    }

    @Test
    public void testNumbersAreEqual() {
        int expectedResult = 0;
        int actualResult = numberComparator.compare(5, 5);

        assertEquals(actualResult, expectedResult);
    }
}