package lesson7;

import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;
import org.testng.asserts.SoftAssert;

public class NumberComparatorTest {

    private NumberComparator numberComparator;

    @BeforeMethod
    public void setUp() {
        numberComparator = new NumberComparator();
    }

    @Test
    public void testFirstNumberIsGreater() {
        SoftAssert softAssert = new SoftAssert();
        int expectedResult = 1;

        softAssert.assertEquals(numberComparator.compare(10, 5), expectedResult);
        softAssert.assertEquals(numberComparator.compare(-5, -10), expectedResult);
        softAssert.assertEquals(numberComparator.compare(5, -5), expectedResult);
        softAssert.assertEquals(numberComparator.compare(5, 0), expectedResult);
        softAssert.assertEquals(numberComparator.compare(0, -5), expectedResult);

        softAssert.assertAll();
    }

    @Test
    public void testFirstNumberIsLess() {
        SoftAssert softAssert = new SoftAssert();
        int expectedResult = -1;

        softAssert.assertEquals(numberComparator.compare(5, 10), expectedResult);
        softAssert.assertEquals(numberComparator.compare(-10, -5), expectedResult);
        softAssert.assertEquals(numberComparator.compare(-5, 5), expectedResult);
        softAssert.assertEquals(numberComparator.compare(0, 5), expectedResult);
        softAssert.assertEquals(numberComparator.compare(-5, 0), expectedResult);

        softAssert.assertAll();
    }

    @Test
    public void testNumbersAreEqual() {
        SoftAssert softAssert = new SoftAssert();
        int expectedResult = 0;

        softAssert.assertEquals(numberComparator.compare(5, 5), expectedResult);
        softAssert.assertEquals(numberComparator.compare(-5, -5), expectedResult);
        softAssert.assertEquals(numberComparator.compare(0, 0), expectedResult);

        softAssert.assertAll();
    }
}