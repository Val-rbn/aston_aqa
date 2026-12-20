package lesson7;

import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;
import org.testng.asserts.SoftAssert;

import static org.testng.Assert.assertThrows;

public class TriangleTest {

    private Triangle triangle;

    @BeforeMethod
    public void setUp() {
        triangle = new Triangle();
    }

    @Test
    public void testTriangleArea() {
        SoftAssert softAssert = new SoftAssert();

        softAssert.assertEquals(triangle.calculateArea(5, 3), 7.5);
        softAssert.assertEquals(triangle.calculateArea(6, 4), 12.0);
        softAssert.assertEquals(triangle.calculateArea(1, 1), 0.5);
        softAssert.assertEquals(triangle.calculateArea(2.5, 4), 5.0);
        softAssert.assertEquals(triangle.calculateArea(4, 2.5), 5.0);

        softAssert.assertAll();
    }

    @Test
    public void testTriangleAreaWithZeroValues() {
        assertThrows(IllegalArgumentException.class,
                () -> triangle.calculateArea(0, 4));

        assertThrows(IllegalArgumentException.class,
                () -> triangle.calculateArea(6, 0));

        assertThrows(IllegalArgumentException.class,
                () -> triangle.calculateArea(0, 0));
    }

    @Test
    public void testTriangleAreaWithNegativeValues() {
        assertThrows(IllegalArgumentException.class,
                () -> triangle.calculateArea(-6, 4));

        assertThrows(IllegalArgumentException.class,
                () -> triangle.calculateArea(6, -4));

        assertThrows(IllegalArgumentException.class,
                () -> triangle.calculateArea(-6, -4));
    }
}