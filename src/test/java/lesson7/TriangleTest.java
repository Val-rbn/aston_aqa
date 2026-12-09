package lesson7;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

public class TriangleTest {

    private Triangle triangle;

    @BeforeEach
    public void setUp() {
        triangle = new Triangle();
    }

    @Test
    public void testTriangleArea() {
        assertAll(
                () -> assertEquals(7.5, triangle.calculateArea(5, 3)),
                () -> assertEquals(12.0, triangle.calculateArea(6, 4)),
                () -> assertEquals(0.5, triangle.calculateArea(1, 1)),
                () -> assertEquals(5.0, triangle.calculateArea(2.5, 4)),
                () -> assertEquals(5.0, triangle.calculateArea(4, 2.5))
        );
    }

    @Test
    public void testTriangleAreaWithZeroValues() {
        assertAll(
                () -> assertThrows(IllegalArgumentException.class,
                        () -> triangle.calculateArea(0, 4)),
                () -> assertThrows(IllegalArgumentException.class,
                        () -> triangle.calculateArea(6, 0)),
                () -> assertThrows(IllegalArgumentException.class,
                        () -> triangle.calculateArea(0, 0))
        );
    }

    @Test
    public void testTriangleAreaWithNegativeValues() {
        assertAll(
                () -> assertThrows(IllegalArgumentException.class,
                        () -> triangle.calculateArea(-6, 4)),
                () -> assertThrows(IllegalArgumentException.class,
                        () -> triangle.calculateArea(6, -4)),
                () -> assertThrows(IllegalArgumentException.class,
                        () -> triangle.calculateArea(-6, -4))
        );
    }
}
