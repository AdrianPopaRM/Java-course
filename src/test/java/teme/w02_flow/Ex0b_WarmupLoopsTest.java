package teme.w02_flow;

import org.junit.Rule;
import org.junit.Test;
import org.junit.rules.Timeout;
import org.junit.runner.RunWith;
import teme.util.plugin.Grade;
import teme.util.plugin.GradeRunner;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.fail;

/**
 * MAX GRADE: 5p+3p
 */
@RunWith(GradeRunner.class)
public class Ex0b_WarmupLoopsTest {

    @Rule
    public Timeout globalTimeout = Timeout.seconds(3); // max running time allowed per each test method

    @Test
    @Grade(1)
    public void testXTimes() {
        assertEquals("", Ex0b_WarmupLoops.xTimes("", 0));
        assertEquals("", Ex0b_WarmupLoops.xTimes("abc", 0));
        assertEquals("abcabc", Ex0b_WarmupLoops.xTimes("abc", 2));
        assertEquals("AAA", Ex0b_WarmupLoops.xTimes("A", 3));
    }

    @Test
    @Grade(1)
    public void testSumSquares() {
        assertEquals(0, Ex0b_WarmupLoops.sumSquares(0));
        assertEquals(1, Ex0b_WarmupLoops.sumSquares(1));
        assertEquals(5, Ex0b_WarmupLoops.sumSquares(2));
        assertEquals(385, Ex0b_WarmupLoops.sumSquares(10));
    }


    @Test
    @Grade(1)
    public void testFactorial_valuesUpTo12_usingIntTypeIsEnough() {
        assertEquals(1, Ex0b_WarmupLoops.factorial(1));
        assertEquals(2, Ex0b_WarmupLoops.factorial(2));
        assertEquals(120, Ex0b_WarmupLoops.factorial(5));
        assertEquals(3628800, Ex0b_WarmupLoops.factorial(10));
        assertEquals(479001600, Ex0b_WarmupLoops.factorial(12));
    }

    @Test
    @Grade(1)
    public void testFactorial_valuesUpTo_16_requireUseOfLongType() {
        assertEquals(6227020800L, Ex0b_WarmupLoops.factorial(13));
        assertEquals(87178291200L, Ex0b_WarmupLoops.factorial(14));
        assertEquals(20922789888000L, Ex0b_WarmupLoops.factorial(16)); //about the max value that still fits in the range for long!
    }

    @Test
    @Grade(1)
    public void testFactorial_shouldNotUseRecursion() {
        assertEquals(1, Ex0b_WarmupLoops.factorial(1));
        try {
            System.out.println(Ex0b_WarmupLoops.factorial(100_000));
        } catch (StackOverflowError ignore) {
            fail("For big numbers (like 100000), factorial() - the iterative version - is not expected to produce correct results, BUT it should NOT fail with StackOverflowError.\nYour version just fails in this way. Is it really iterative?... (seems recursive to me)\n");
        }
    }

    @Test
    @Grade(1)
    public void testFactorialRec_valuesUpTo12_usingIntTypeIsEnough() {
        assertEquals(1, Ex0b_WarmupLoops.factorialRec(1));
        assertEquals(2, Ex0b_WarmupLoops.factorialRec(2));
        assertEquals(120, Ex0b_WarmupLoops.factorialRec(5));
        assertEquals(3628800, Ex0b_WarmupLoops.factorialRec(10));
        assertEquals(479001600, Ex0b_WarmupLoops.factorialRec(12));
    }

    @Test
    @Grade(1)
    public void testFactorialRec_valuesUpTo_16_requireUseOfLongType() {
        assertEquals(6227020800L, Ex0b_WarmupLoops.factorialRec(13));
        assertEquals(87178291200L, Ex0b_WarmupLoops.factorialRec(14));
        assertEquals(20922789888000L, Ex0b_WarmupLoops.factorialRec(16)); //about the max value that still fits in the range for long!
    }

    @Test
    @Grade(1)
    public void testFactorialRec_shouldUseRecursion() {
        assertEquals(1, Ex0b_WarmupLoops.factorial(1));
        try {
            System.out.println(Ex0b_WarmupLoops.factorialRec(100_000));
            fail("For big numbers (like 100000), factorialRec() - the recursive version - is expected to just fail with StackOverflowError.\nYour version didn't fail like that! Is it really recursive?... (seems iterative to me)\n");
        } catch (StackOverflowError ignore) {
            //ok, expected
        }
    }
}
