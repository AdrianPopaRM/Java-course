package teme.w03_recap;

import org.junit.Rule;
import org.junit.Test;
import org.junit.rules.Timeout;
import org.junit.runner.RunWith;
import teme.util.plugin.Grade;
import teme.util.plugin.GradeRunner;

import static org.junit.Assert.assertArrayEquals;
import static org.junit.Assert.assertEquals;

/**
 * MAX GRADE: 10p
 */
@RunWith(GradeRunner.class)
public class Ex7_MatrixIteratorTest {

    @Rule
    public Timeout globalTimeout = Timeout.seconds(10); // max running time allowed per each test method

    @Test
    @Grade(3)
    public void testSumAll() {
        assertEquals(0, Ex7_MatrixIterator.sumAll(new int[][]{}));
        assertEquals(1, Ex7_MatrixIterator.sumAll(new int[][]{{1}}));
        assertEquals(9, Ex7_MatrixIterator.sumAll(new int[][]{{9}}));

        assertEquals(10, Ex7_MatrixIterator.sumAll(new int[][]{
                {1, 2},
                {3, 4}}));

        assertEquals(45, Ex7_MatrixIterator.sumAll(new int[][]{
                {1, 2, 3},
                {4, 5, 6},
                {7, 8, 9}}));

        assertEquals(26, Ex7_MatrixIterator.sumAll(new int[][]{
                {1, 1, 1, 1},
                {1, 2, 3, 1},
                {1, 4, 5, 1},
                {1, 1, 1, 1}}));

        assertEquals(136, Ex7_MatrixIterator.sumAll(new int[][]{
                {1, 2, 3, 4},
                {5, 6, 7, 8},
                {9, 10, 11, 12},
                {13, 14, 15, 16}}));
    }

    @Test
    @Grade(3)
    public void testSumDiag1() {
        assertEquals(0, Ex7_MatrixIterator.sumDiag1(new int[][]{}));
        assertEquals(1, Ex7_MatrixIterator.sumDiag1(new int[][]{{1}}));
        assertEquals(9, Ex7_MatrixIterator.sumDiag1(new int[][]{{9}}));

        assertEquals(5, Ex7_MatrixIterator.sumDiag1(new int[][]{
                {1, 2},
                {3, 4}}));

        assertEquals(15, Ex7_MatrixIterator.sumDiag1(new int[][]{
                {1, 2, 3},
                {4, 5, 6},
                {7, 8, 9}}));

        assertEquals(9, Ex7_MatrixIterator.sumDiag1(new int[][]{
                {1, 1, 1, 1},
                {1, 2, 3, 1},
                {1, 4, 5, 1},
                {1, 1, 1, 1}}));

        assertEquals(34, Ex7_MatrixIterator.sumDiag1(new int[][]{
                {1, 2, 3, 4},
                {5, 6, 7, 8},
                {9, 10, 11, 12},
                {13, 14, 15, 16}}));
    }

    @Test
    @Grade(4)
    public void testElementsDiag2() {
        assertArrayEquals(new int[]{}, Ex7_MatrixIterator.elementsDiag2(new int[][]{}));
        assertArrayEquals(new int[]{1}, Ex7_MatrixIterator.elementsDiag2(new int[][]{{1}}));
        assertArrayEquals(new int[]{9}, Ex7_MatrixIterator.elementsDiag2(new int[][]{{9}}));

        assertArrayEquals(new int[]{2, 3}, Ex7_MatrixIterator.elementsDiag2(new int[][]{
                {1, 2},
                {3, 4}}));

        assertArrayEquals(new int[]{3, 5, 7}, Ex7_MatrixIterator.elementsDiag2(new int[][]{
                {1, 2, 3},
                {4, 5, 6},
                {7, 8, 9}}));

        assertArrayEquals(new int[]{1, 3, 4, 1}, Ex7_MatrixIterator.elementsDiag2(new int[][]{
                {1, 1, 1, 1},
                {1, 2, 3, 1},
                {1, 4, 5, 1},
                {1, 1, 1, 1}}));

        assertArrayEquals(new int[]{4, 7, 10, 13}, Ex7_MatrixIterator.elementsDiag2(new int[][]{
                {1, 2, 3, 4},
                {5, 6, 7, 8},
                {9, 10, 11, 12},
                {13, 14, 15, 16}}));
    }

    @Test
    @Grade(3)
    public void optional_testSumPerimeter() {
        assertEquals(0, Ex7_MatrixIterator.sumPerimeter(new int[][]{}));
        assertEquals(1, Ex7_MatrixIterator.sumPerimeter(new int[][]{{1}}));

        assertEquals(10, Ex7_MatrixIterator.sumPerimeter(new int[][]{
                {1, 2},
                {3, 4}}));

        assertEquals(40, Ex7_MatrixIterator.sumPerimeter(new int[][]{
                {1, 2, 3},
                {4, 5, 6},
                {7, 8, 9}}));

        assertEquals(12, Ex7_MatrixIterator.sumPerimeter(new int[][]{
                {1, 1, 1, 1},
                {1, 2, 3, 1},
                {1, 4, 5, 1},
                {1, 1, 1, 1}}));

        assertEquals(102, Ex7_MatrixIterator.sumPerimeter(new int[][]{
                {1, 2, 3, 4},
                {5, 6, 7, 8},
                {9, 10, 11, 12},
                {13, 14, 15, 16}}));
    }
}