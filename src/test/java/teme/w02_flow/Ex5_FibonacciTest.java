package teme.w02_flow;

import org.junit.Rule;
import org.junit.Test;
import org.junit.rules.Timeout;
import org.junit.runner.RunWith;
import teme.util.plugin.Grade;
import teme.util.plugin.GradeRunner;

import java.util.Arrays;

import static org.junit.Assert.assertEquals;

/**
 * MAX GRADE: +20p
 */
@RunWith(GradeRunner.class)
public class Ex5_FibonacciTest {

    @Rule
    public Timeout globalTimeout = Timeout.seconds(10); // max running time allowed per each test method

    @Test
    @Grade(3)
    public void fibonacciTest_basicCases() {
        assertEquals(0, Ex5_Fibonacci.fibonacci(0));
        assertEquals(1, Ex5_Fibonacci.fibonacci(1));
    }

    @Test
    @Grade(4)
    public void fibonacciTest_smallNumbers() {
        assertEquals(1, Ex5_Fibonacci.fibonacci(2));
        assertEquals(2, Ex5_Fibonacci.fibonacci(3));
        assertEquals(3, Ex5_Fibonacci.fibonacci(4));
        assertEquals(5, Ex5_Fibonacci.fibonacci(5));
        assertEquals(8, Ex5_Fibonacci.fibonacci(6));
        assertEquals(13, Ex5_Fibonacci.fibonacci(7));
    }

    @Test
    @Grade(4)
    public void fibonacciTest_longerNumbers() {
        assertEquals(55, Ex5_Fibonacci.fibonacci(10));
        assertEquals(6765, Ex5_Fibonacci.fibonacci(20));
        assertEquals(832040, Ex5_Fibonacci.fibonacci(30));
    }


    @Test
    @Grade(3)
    public void fibonacciSequenceTest_basicCases() {
        assertEquals(
                Arrays.toString(new int[]{0}),
                Arrays.toString(Ex5_Fibonacci.fibonacciSequence(0)));

        assertEquals(
                Arrays.toString(new int[]{0, 1}),
                Arrays.toString(Ex5_Fibonacci.fibonacciSequence(1)));
    }

    @Test
    @Grade(4)
    public void fibonacciSequenceTest() {
        assertEquals(
                Arrays.toString(new int[]{0, 1, 1}),
                Arrays.toString(Ex5_Fibonacci.fibonacciSequence(2)));

        assertEquals(
                Arrays.toString(new int[]{0, 1, 1, 2}),
                Arrays.toString(Ex5_Fibonacci.fibonacciSequence(3)));

        assertEquals(
                Arrays.toString(new int[]{0, 1, 1, 2, 3, 5, 8}),
                Arrays.toString(Ex5_Fibonacci.fibonacciSequence(6)));

        assertEquals(
                Arrays.toString(new int[]{0, 1, 1, 2, 3, 5, 8, 13, 21, 34, 55}),
                Arrays.toString(Ex5_Fibonacci.fibonacciSequence(10)));

        assertEquals(
                Arrays.toString(new int[]{0, 1, 1, 2, 3, 5, 8, 13, 21, 34, 55, 89, 144, 233, 377, 610, 987, 1597, 2584, 4181, 6765}),
                Arrays.toString(Ex5_Fibonacci.fibonacciSequence(20)));

        assertEquals(
                Arrays.toString(new int[]{0, 1, 1, 2, 3, 5, 8, 13, 21, 34, 55, 89, 144, 233, 377, 610, 987, 1597, 2584, 4181, 6765, 10946, 17711, 28657, 46368, 75025, 121393, 196418, 317811, 514229, 832040}),
                Arrays.toString(Ex5_Fibonacci.fibonacciSequence(30)));
    }
}
