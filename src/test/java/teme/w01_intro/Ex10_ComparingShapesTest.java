package teme.w01_intro;

import org.junit.Test;
import org.junit.runner.RunWith;
import teme.util.plugin.Grade;
import teme.util.plugin.GradeRunner;

import static org.junit.Assert.assertEquals;

/**
 * MAX GRADE: 14p
 */
@RunWith(GradeRunner.class)
public class Ex10_ComparingShapesTest {

    private static final double DELTA = 0.0001; //precision to use when comparing double values in asserts

    @Test
    @Grade(2)
    public void testCircleArea() {
        assertEquals(50.2654, Ex10_ComparingShapes.circleArea(4), DELTA);
        assertEquals(78.5398, Ex10_ComparingShapes.circleArea(5), DELTA);
        assertEquals(113.0973, Ex10_ComparingShapes.circleArea(6), DELTA);
        assertEquals(0.78539, Ex10_ComparingShapes.circleArea(0.5), DELTA);
    }

    @Test
    @Grade(2)
    public void testCircleLength() {
        assertEquals(25.1327, Ex10_ComparingShapes.circleLength(4), DELTA);
        assertEquals(31.4159, Ex10_ComparingShapes.circleLength(5), DELTA);
        assertEquals(37.6991, Ex10_ComparingShapes.circleLength(6), DELTA);
        assertEquals(3.14159, Ex10_ComparingShapes.circleLength(0.5), DELTA);
    }

    @Test
    @Grade(2)
    public void testRectangleArea() {
        assertEquals(64.0, Ex10_ComparingShapes.squareArea(8), DELTA);
        assertEquals(0.64, Ex10_ComparingShapes.squareArea(0.8), DELTA);
    }

    @Test
    @Grade(2)
    public void testRectanglePerimeter() {
        assertEquals(32.0, Ex10_ComparingShapes.squarePerimeter(8), DELTA);
        assertEquals(3.2, Ex10_ComparingShapes.squarePerimeter(0.8), DELTA);
    }

    @Test
    @Grade(3)
    public void testGreaterArea() {
        assertEquals("circle", Ex10_ComparingShapes.whichHasGreaterArea(5, 8).toLowerCase());
        assertEquals("square", Ex10_ComparingShapes.whichHasGreaterArea(4, 8).toLowerCase());
    }

    @Test
    @Grade(3)
    public void testGreaterPerimeter() {
        assertEquals("circle", Ex10_ComparingShapes.whichHasGreaterPerimeter(4, 6).toLowerCase());
        assertEquals("square", Ex10_ComparingShapes.whichHasGreaterPerimeter(5, 8).toLowerCase());
    }
}
