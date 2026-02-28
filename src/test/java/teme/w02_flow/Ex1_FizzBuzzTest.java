package teme.w02_flow;

import org.junit.Rule;
import org.junit.Test;
import org.junit.rules.Timeout;
import org.junit.runner.RunWith;
import teme.util.TestUtil;
import teme.util.plugin.Grade;
import teme.util.plugin.GradeRunner;

import static org.junit.Assert.assertEquals;

/**
 * MAX GRADE: 9p
 */
@RunWith(GradeRunner.class)
public class Ex1_FizzBuzzTest {

    @Rule
    public Timeout globalTimeout = Timeout.seconds(3); // max running time allowed per each test method

    @Test
    @Grade(1)
    public void testFizzBuzz_number() {
        assertEquals("1", Ex1_FizzBuzz.fizzBuzz(1));
        assertEquals("2", Ex1_FizzBuzz.fizzBuzz(2));
        assertEquals("8", Ex1_FizzBuzz.fizzBuzz(8));
    }

    @Test
    @Grade(2)
    public void testFizzBuzz_fizz() {
        assertEquals("fizz", Ex1_FizzBuzz.fizzBuzz(3));
        assertEquals("fizz", Ex1_FizzBuzz.fizzBuzz(9));
        assertEquals("fizz", Ex1_FizzBuzz.fizzBuzz(21));
    }

    @Test
    @Grade(2)
    public void testFizzBuzz_buzz() {
        assertEquals("buzz", Ex1_FizzBuzz.fizzBuzz(5));
        assertEquals("buzz", Ex1_FizzBuzz.fizzBuzz(10));
        assertEquals("buzz", Ex1_FizzBuzz.fizzBuzz(40));
    }

    @Test
    @Grade(1)
    public void testFizzBuzz_fizzbuzz() {
        assertEquals("fizzbuzz", Ex1_FizzBuzz.fizzBuzz(15));
        assertEquals("fizzbuzz", Ex1_FizzBuzz.fizzBuzz(45));
    }

    @Test
    @Grade(1)
    public void testPrintAllFizzBuzzUpTo_5() {
        assertEquals("1,2,fizz,4,buzz",
                trimIt(TestUtil.runCapturingOutput(() -> Ex1_FizzBuzz.printAllFizzBuzzUpTo(5))));
    }

    @Test
    @Grade(2)
    public void testPrintAllFizzBuzzUpTo_32() {
        assertEquals("1,2,fizz,4,buzz,fizz,7,8,fizz,buzz,11,fizz,13,14,fizzbuzz,16,17,fizz,19,buzz,fizz,22,23,fizz,buzz,26,fizz,28,29,fizzbuzz,31,32",
                trimIt(TestUtil.runCapturingOutput(() -> Ex1_FizzBuzz.printAllFizzBuzzUpTo(32))));
    }

    private String trimIt(String out) {
        return out.trim().replace(System.lineSeparator(), ",").replace(" ", "");
    }
}