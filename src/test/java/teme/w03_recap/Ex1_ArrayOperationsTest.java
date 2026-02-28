package teme.w03_recap;

import org.junit.Rule;
import org.junit.Test;
import org.junit.rules.Timeout;
import org.junit.runner.RunWith;
import teme.util.plugin.Grade;
import teme.util.plugin.GradeRunner;

import static org.junit.Assert.*;

/**
 * MAX GRADE: 14p
 */
@RunWith(GradeRunner.class)
public class Ex1_ArrayOperationsTest {

    @Rule
    public Timeout globalTimeout = Timeout.seconds(10); // max running time allowed per each test method

    @Test
    @Grade(2)
    public void appendTest() {
        assertArrayEquals(new int[]{1}, Ex1_ArrayOperations.append(new int[]{}, 1));
        assertArrayEquals(new int[]{1, 2, 3, 4}, Ex1_ArrayOperations.append(new int[]{1, 2, 3}, 4));
    }

    @Test
    @Grade(2)
    public void removeLastTest() {
        assertArrayEquals(new int[]{1, 2, 3}, Ex1_ArrayOperations.removeLast(new int[]{1, 2, 3, 4}));
        assertArrayEquals(new int[]{}, Ex1_ArrayOperations.removeLast(new int[]{1}));
    }

    @Test
    @Grade(2)
    public void removeLastTest_empty() {
        assertArrayEquals(new int[]{}, Ex1_ArrayOperations.removeLast(new int[]{}));
    }

    @Test
    @Grade(2)
    public void concatTest() {
        assertArrayEquals(new int[]{1, 2, 3, 4}, Ex1_ArrayOperations.concat(new int[]{1, 2}, new int[]{3, 4}));
        assertArrayEquals(new int[]{1, 2}, Ex1_ArrayOperations.concat(new int[]{1, 2}, new int[]{}));
        assertArrayEquals(new int[]{3, 4}, Ex1_ArrayOperations.concat(new int[]{}, new int[]{3, 4}));
        assertArrayEquals(new int[]{1, 3}, Ex1_ArrayOperations.concat(new int[]{1}, new int[]{3}));
        assertArrayEquals(new int[]{}, Ex1_ArrayOperations.concat(new int[]{}, new int[]{}));
    }

    @Test
    @Grade(2)
    public void containsTest() {
        assertTrue(Ex1_ArrayOperations.contains(new int[]{1}, 1));
        assertTrue(Ex1_ArrayOperations.contains(new int[]{1, 2, 3}, 1));
        assertTrue(Ex1_ArrayOperations.contains(new int[]{1, 2, 3}, 3));

        assertFalse(Ex1_ArrayOperations.contains(new int[]{}, 1));
        assertFalse(Ex1_ArrayOperations.contains(new int[]{1}, 7));
        assertFalse(Ex1_ArrayOperations.contains(new int[]{1, 2, 3}, 7));
    }

    @Test
    @Grade(2)
    public void indexOfTest() {
        assertEquals(0, Ex1_ArrayOperations.indexOf(new int[]{1}, 1));
        assertEquals(0, Ex1_ArrayOperations.indexOf(new int[]{1, 2, 3}, 1));
        assertEquals(2, Ex1_ArrayOperations.indexOf(new int[]{1, 2, 3}, 3));
        assertEquals(-1, Ex1_ArrayOperations.indexOf(new int[]{}, 1));
        assertEquals(-1, Ex1_ArrayOperations.indexOf(new int[]{1}, 7));
        assertEquals(-1, Ex1_ArrayOperations.indexOf(new int[]{1, 2, 3}, 7));
    }

    @Test
    @Grade(2)
    public void optional_lastIndexOfTest() {
        assertEquals(0, Ex1_ArrayOperations.lastIndexOf(new int[]{1}, 1));
        assertEquals(2, Ex1_ArrayOperations.lastIndexOf(new int[]{1, 2, 1, 3}, 1));
        assertEquals(4, Ex1_ArrayOperations.lastIndexOf(new int[]{1, 2, 3, 2, 3}, 3));
        assertEquals(-1, Ex1_ArrayOperations.lastIndexOf(new int[]{}, 1));
        assertEquals(-1, Ex1_ArrayOperations.lastIndexOf(new int[]{1}, 7));
        assertEquals(-1, Ex1_ArrayOperations.lastIndexOf(new int[]{1, 2, 3, 1}, 7));
    }

    @Test
    @Grade(2)
    public void filterPositivesTest() {
        assertArrayEquals(new int[]{}, Ex1_ArrayOperations.filterPositives(new int[]{}));
        assertArrayEquals(new int[]{}, Ex1_ArrayOperations.filterPositives(new int[]{-10}));
        assertArrayEquals(new int[]{10}, Ex1_ArrayOperations.filterPositives(new int[]{10}));
        assertArrayEquals(new int[]{30}, Ex1_ArrayOperations.filterPositives(new int[]{-10, -20, 30}));
        assertArrayEquals(new int[]{10, 30, 50}, Ex1_ArrayOperations.filterPositives(new int[]{10, -20, 30, -40, 50, -60}));
        assertArrayEquals(new int[]{10, 20, 30, 40, 50}, Ex1_ArrayOperations.filterPositives(new int[]{10, 20, 30, 40, 50}));
    }
}