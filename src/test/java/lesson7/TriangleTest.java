package lesson7;

import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

import static org.testng.Assert.assertEquals;
import static org.testng.Assert.assertThrows;

public class TriangleTest {

    private Triangle triangle;

    @BeforeMethod
    public void setUp() {
        triangle = new Triangle();
    }

    @Test
    public void testTriangleArea() {
        double expectedResult = 7.5;
        double actualResult = triangle.calculateArea(5, 3);

        assertEquals(actualResult, expectedResult);
    }

    @Test
    public void testTriangleAreaWithZeroBase() {
        assertThrows(IllegalArgumentException.class,
                () -> triangle.calculateArea(0, 4));
    }

    @Test
    public void testTriangleAreaWithNegativeBase() {
        assertThrows(IllegalArgumentException.class,
                () -> triangle.calculateArea(-6, 4));
    }

    @Test
    public void testTriangleAreaWithZeroHeight() {
        assertThrows(IllegalArgumentException.class,
                () -> triangle.calculateArea(6, 0));
    }

    @Test
    public void testTriangleAreaWithNegativeHeight() {
        assertThrows(IllegalArgumentException.class,
                () -> triangle.calculateArea(6, -4));
    }

    @Test
    public void testTriangleAreaWithNegativeBaseAndHeight() {
        assertThrows(IllegalArgumentException.class,
                () -> triangle.calculateArea(-6, -4));
    }

    @Test
    public void testTriangleAreaWithZeroBaseAndHeight() {
        assertThrows(IllegalArgumentException.class,
                () -> triangle.calculateArea(0, 0));
    }
}