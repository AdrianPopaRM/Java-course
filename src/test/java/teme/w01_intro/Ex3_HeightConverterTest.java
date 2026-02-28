package teme.w01_intro;

import org.junit.Test;
import org.junit.runner.RunWith;
import teme.util.plugin.Grade;
import teme.util.plugin.GradeRunner;

import static org.junit.Assert.assertEquals;

/**
 * MAX GRADE: 10p
 */
@RunWith(GradeRunner.class)
public class Ex3_HeightConverterTest {

    @Test
    @Grade(2)
    public void testConvertInchesToCentimeters() {
        assertEquals(0, Ex3_HeightConverter.convertToCentimeters(0, 0));
        assertEquals(254, Ex3_HeightConverter.convertToCentimeters(0, 100));
        assertEquals(7, Ex3_HeightConverter.convertToCentimeters(0, 3));
    }

    @Test
    @Grade(3)
    public void testConvertFeetAndInchesToCentimeters() {
        assertEquals(254, Ex3_HeightConverter.convertToCentimeters(8, 4));
        assertEquals(60, Ex3_HeightConverter.convertToCentimeters(2, 0));
        assertEquals(104, Ex3_HeightConverter.convertToCentimeters(3, 5));
    }

    @Test
    @Grade(2)
    public void testConvertCentimetersToInches() {
        assertEquals("0 feet, 0 inches", Ex3_HeightConverter.convertToFeetAndInches(0));
        assertEquals("0 feet, 10 inches", Ex3_HeightConverter.convertToFeetAndInches(26));
    }

    @Test
    @Grade(3)
    public void testConvertCentimetersToFeetAndInches() {
        assertEquals("2 feet, 0 inches", Ex3_HeightConverter.convertToFeetAndInches(61));
        assertEquals("3 feet, 8 inches", Ex3_HeightConverter.convertToFeetAndInches(112));
    }
}
