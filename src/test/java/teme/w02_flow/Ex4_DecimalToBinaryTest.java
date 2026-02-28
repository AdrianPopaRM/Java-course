package teme.w02_flow;

import org.junit.Rule;
import org.junit.Test;
import org.junit.rules.Timeout;
import org.junit.runner.RunWith;
import teme.util.plugin.Grade;
import teme.util.plugin.GradeRunner;

import static org.junit.Assert.assertEquals;

/**
 * MAX GRADE: +14p
 */
@RunWith(GradeRunner.class)
public class Ex4_DecimalToBinaryTest {

    @Rule
    public Timeout globalTimeout = Timeout.seconds(3); // max running time allowed per each test method

    @Test
    @Grade(3)
    public void testBinaryConversion_basicNumbers() {
        assertEquals("0", Ex4_DecimalToBinary.decimalToBinary(0));
        assertEquals("1", Ex4_DecimalToBinary.decimalToBinary(1));
    }

    @Test
    @Grade(4)
    public void testBinaryConversion_mediumNumbers() {
        assertEquals("10", Ex4_DecimalToBinary.decimalToBinary(2));
        assertEquals("11", Ex4_DecimalToBinary.decimalToBinary(3));
        assertEquals("100", Ex4_DecimalToBinary.decimalToBinary(4));
        assertEquals("1000", Ex4_DecimalToBinary.decimalToBinary(8));
        assertEquals("1010", Ex4_DecimalToBinary.decimalToBinary(10));
    }

    @Test
    @Grade(4)
    public void testBinaryConversion_longerNumbers() {
        assertEquals("1111111", Ex4_DecimalToBinary.decimalToBinary(127));
        assertEquals("101100101", Ex4_DecimalToBinary.decimalToBinary(357));
    }

    @Test
    @Grade(3)
    public void testBinaryConversion_longestNumber() {
        assertEquals("1111111111111111111111111111111", Ex4_DecimalToBinary.decimalToBinary(Integer.MAX_VALUE));
    }
}
