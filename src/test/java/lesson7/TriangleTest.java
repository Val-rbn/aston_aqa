package lesson7;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

public class TriangleTest {

    private Triangle triangle;

    @BeforeEach
    public void setUp() {
        triangle = new Triangle();
    }

    @Test
    public void testTriangleArea() {
        double expectedResult = 7.5;
        double actualResult = triangle.calculateArea(5, 3);

        assertEquals(expectedResult, actualResult);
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
}
