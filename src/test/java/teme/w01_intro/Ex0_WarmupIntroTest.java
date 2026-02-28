package teme.w01_intro;

import org.junit.Test;
import org.junit.runner.RunWith;
import teme.util.plugin.Grade;
import teme.util.plugin.GradeRunner;

import static org.junit.Assert.*;

/*
 * Automatic (unit) tests for methods of Ex0 class.
 * <p>
 * - You can run all these tests by: right-click on class / 'Run..' option
 * - You should complete/fix your code (in Ex0 class) until all these tests pass with success! (are green on run)
 */

/**
 * MAX GRADE: 11p
 */
@RunWith(GradeRunner.class)
public class Ex0_WarmupIntroTest {

    private static final double DELTA = 0.0001; //precision used when comparing actual/expected values of type double

    @Test
    @Grade(1)
    public void testSum() {
        assertEquals(3, Ex0_WarmupIntro.computeSum(1, 2));
        assertEquals(0, Ex0_WarmupIntro.computeSum(10000, -10000));
    }

    @Test
    @Grade(1)
    public void testSquare() {
        assertEquals(9, Ex0_WarmupIntro.squareValue(3), DELTA);
        assertEquals(25, Ex0_WarmupIntro.squareValue(-5), DELTA);
        assertEquals(0.01, Ex0_WarmupIntro.squareValue(-0.1), DELTA);
    }

    @Test
    @Grade(1)
    public void testJoin() {
        assertEquals("abcd", Ex0_WarmupIntro.joinStrings("ab", "cd"));
        assertEquals("abc", Ex0_WarmupIntro.joinStrings("abc", ""));
        assertEquals("abab", Ex0_WarmupIntro.joinStrings("ab", "ab"));
    }

    @Test
    @Grade(1)
    public void testLengthOf() {
        assertEquals(0, Ex0_WarmupIntro.lengthOf(""));
        assertEquals(3, Ex0_WarmupIntro.lengthOf("abc"));
    }

    @Test
    @Grade(1)
    public void testTruncate() {
        assertEquals(3, Ex0_WarmupIntro.truncate(3.123));
        assertEquals(2, Ex0_WarmupIntro.truncate(2.999));
    }

    @Test
    @Grade(1)
    public void testIsInInterval() {
        assertTrue(Ex0_WarmupIntro.isInInterval(3, 0, 3));
        assertTrue(Ex0_WarmupIntro.isInInterval(0, 0, 3));
        assertTrue(Ex0_WarmupIntro.isInInterval(1, 0, 3));
        assertFalse(Ex0_WarmupIntro.isInInterval(3, 4, 5));
        assertFalse(Ex0_WarmupIntro.isInInterval(3, 0, 2));
    }

    @Test
    @Grade(1)
    public void testSameLength() {
        assertTrue(Ex0_WarmupIntro.sameLength("abc", "123"));
        assertFalse(Ex0_WarmupIntro.sameLength("ab", "1234"));
    }

    @Test
    @Grade(1)
    public void testAtLeastOneTrue() {
        assertFalse(Ex0_WarmupIntro.atLeastOneTrue(false, false, false));

        assertTrue(Ex0_WarmupIntro.atLeastOneTrue(true, false, false));
        assertTrue(Ex0_WarmupIntro.atLeastOneTrue(false, true, false));
        assertTrue(Ex0_WarmupIntro.atLeastOneTrue(false, false, true));
        assertTrue(Ex0_WarmupIntro.atLeastOneTrue(true, false, true));
        assertTrue(Ex0_WarmupIntro.atLeastOneTrue(true, true, true));
    }

    @Test
    @Grade(1)
    public void testAllTrue() {
        assertFalse(Ex0_WarmupIntro.allTrue(false, false, false));
        assertFalse(Ex0_WarmupIntro.allTrue(true, false, false));
        assertFalse(Ex0_WarmupIntro.allTrue(true, false, true));
        assertFalse(Ex0_WarmupIntro.allTrue(true, true, false));

        assertTrue(Ex0_WarmupIntro.allTrue(true, true, true));
    }

    @Test
    @Grade(1)
    public void testNoneTrue() {
        assertFalse(Ex0_WarmupIntro.noneTrue(true, false, false));
        assertFalse(Ex0_WarmupIntro.noneTrue(false, false, true));
        assertFalse(Ex0_WarmupIntro.noneTrue(true, true, false));
        assertFalse(Ex0_WarmupIntro.noneTrue(true, true, true));

        assertTrue(Ex0_WarmupIntro.noneTrue(false, false, false));
    }

    @Test
    @Grade(1)
    public void testExactlyTwoTrue() {
        assertFalse(Ex0_WarmupIntro.exactlyTwoTrue(false, false, false));
        assertFalse(Ex0_WarmupIntro.exactlyTwoTrue(true, false, false));
        assertFalse(Ex0_WarmupIntro.exactlyTwoTrue(false, false, true));
        assertFalse(Ex0_WarmupIntro.exactlyTwoTrue(true, true, true));

        assertTrue(Ex0_WarmupIntro.exactlyTwoTrue(true, true, false));
        assertTrue(Ex0_WarmupIntro.exactlyTwoTrue(true, false, true));
        assertTrue(Ex0_WarmupIntro.exactlyTwoTrue(false, true, true));
    }
}
