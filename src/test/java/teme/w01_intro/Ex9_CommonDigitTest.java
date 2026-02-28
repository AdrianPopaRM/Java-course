package teme.w01_intro;

import org.junit.Test;
import org.junit.runner.RunWith;
import teme.util.plugin.Grade;
import teme.util.plugin.GradeRunner;

import static org.junit.Assert.assertFalse;
import static org.junit.Assert.assertTrue;

/**
 * MAX GRADE: 7p
 */
@RunWith(GradeRunner.class)
public class Ex9_CommonDigitTest {

    @Test
    @Grade(3)
    public void testIsValid() {
        assertFalse(Ex9_CommonDigit.isValid(-90));
        assertFalse(Ex9_CommonDigit.isValid(12));
        assertTrue(Ex9_CommonDigit.isValid(13));
        assertTrue(Ex9_CommonDigit.isValid(89));
        assertFalse(Ex9_CommonDigit.isValid(90));
        assertFalse(Ex9_CommonDigit.isValid(999));
    }

    @Test
    @Grade(4)
    public void testCommonDigit() {
        assertFalse(Ex9_CommonDigit.haveACommonDigit(12, 22)); //x outside range
        assertFalse(Ex9_CommonDigit.haveACommonDigit(90, 29)); //x outside range
        assertFalse(Ex9_CommonDigit.haveACommonDigit(19, 90)); //y outside range
        assertFalse(Ex9_CommonDigit.haveACommonDigit(13, 89)); //no common digit

        assertTrue(Ex9_CommonDigit.haveACommonDigit(18, 28));
        assertTrue(Ex9_CommonDigit.haveACommonDigit(17, 72));
        assertTrue(Ex9_CommonDigit.haveACommonDigit(73, 47));
        assertTrue(Ex9_CommonDigit.haveACommonDigit(70, 71));
        assertTrue(Ex9_CommonDigit.haveACommonDigit(42, 24));
    }
}
