package teme.w01_intro;

import org.junit.Test;
import org.junit.runner.RunWith;
import teme.util.plugin.Grade;
import teme.util.plugin.GradeRunner;

import static org.junit.Assert.assertFalse;
import static org.junit.Assert.assertTrue;

/**
 * MAX GRADE: 12p
 */
@RunWith(GradeRunner.class)
public class Ex5_OrderCheckerTest {

    @Test
    @Grade(4)
    public void testSortAscending3() {
        assertTrue(Ex5_OrderChecker.numbersAreSortedAscending3(-5, 7, 8));
        assertFalse(Ex5_OrderChecker.numbersAreSortedAscending3(10, 11, 11));
        assertFalse(Ex5_OrderChecker.numbersAreSortedAscending3(2, 8, 7));
    }

    @Test
    @Grade(4)
    public void testSortDescending3() {
        assertTrue(Ex5_OrderChecker.numbersAreSortedDescending3(-5, -7, -8));
        assertFalse(Ex5_OrderChecker.numbersAreSortedDescending3(10, 7, 7));
        assertFalse(Ex5_OrderChecker.numbersAreSortedDescending3(3, 1, 2));
    }

    @Test
    @Grade(4)
    public void testSortDescending9() {
        assertTrue(Ex5_OrderChecker.numbersAreSortedDescending9(9, 8, 7, 6, 5, 4, 3, 2, 1));
        assertFalse(Ex5_OrderChecker.numbersAreSortedDescending9(9, 8, 8, 7, 6, 5, 4, 3, 2));
        assertFalse(Ex5_OrderChecker.numbersAreSortedDescending9(9, 7, 8, 6, 5, 4, 3, 2, 1));
        assertFalse(Ex5_OrderChecker.numbersAreSortedDescending9(3, 2, 1, 9, 8, 7, 6, 5, 4));
        assertFalse(Ex5_OrderChecker.numbersAreSortedDescending9(9, 8, 7, 7, 6, 5, 4, 3, 2));
    }
}
