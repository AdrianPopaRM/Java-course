package teme.w01_intro;

import org.junit.Test;
import org.junit.runner.RunWith;
import teme.util.plugin.Grade;
import teme.util.plugin.GradeRunner;

import static org.junit.Assert.assertEquals;

/**
 * MAX GRADE: 8p
 */
@RunWith(GradeRunner.class)
public class Ex4_EvenOddCheckerTest {

    @Test
    @Grade(2)
    public void testConvertEvenOddToNumber_forInvalidValue() {
        assertEquals(-1, Ex4_EvenOddChecker.convertEvenOddToZeroOne(0));
        assertEquals(-1, Ex4_EvenOddChecker.convertEvenOddToZeroOne(1001));
    }

    @Test
    @Grade(2)
    public void testConvertEvenOddToNumber_forValidValue() {
        assertEquals(1, Ex4_EvenOddChecker.convertEvenOddToZeroOne(1));
        assertEquals(1, Ex4_EvenOddChecker.convertEvenOddToZeroOne(17));
        assertEquals(0, Ex4_EvenOddChecker.convertEvenOddToZeroOne(200));
        assertEquals(0, Ex4_EvenOddChecker.convertEvenOddToZeroOne(1000));
    }

    @Test
    @Grade(2)
    public void testConvertEvenOddToString_forInvalidValue() {
        assertEquals("invalid", Ex4_EvenOddChecker.convertEvenOddToString(0));
        assertEquals("invalid", Ex4_EvenOddChecker.convertEvenOddToString(1001));
    }

    @Test
    @Grade(2)
    public void testConvertEvenOddToString_forValidValue() {
        assertEquals("odd", Ex4_EvenOddChecker.convertEvenOddToString(1));
        assertEquals("odd", Ex4_EvenOddChecker.convertEvenOddToString(17));
        assertEquals("even", Ex4_EvenOddChecker.convertEvenOddToString(200));
        assertEquals("even", Ex4_EvenOddChecker.convertEvenOddToString(1000));
    }
}
