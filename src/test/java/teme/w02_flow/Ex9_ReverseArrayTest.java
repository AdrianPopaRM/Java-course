package teme.w02_flow;

import org.junit.Rule;
import org.junit.Test;
import org.junit.rules.Timeout;
import org.junit.runner.RunWith;
import teme.util.plugin.Grade;
import teme.util.plugin.GradeRunner;

import java.util.Arrays;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertNotSame;

/**
 * MAX GRADE: 16p
 */
@RunWith(GradeRunner.class)
public class Ex9_ReverseArrayTest {

    @Rule
    public Timeout globalTimeout = Timeout.seconds(3); // max running time allowed per each test method

    @Test
    @Grade(1)
    public void testReverse_basicArray() {
        String[] arr1 = {};
        String[] arr2 = {"aa"};

        Ex9_ReverseArray.reverse(arr1);
        Ex9_ReverseArray.reverse(arr2);

        assertEquals(Arrays.toString(new String[]{}), Arrays.toString(arr1));
        assertEquals(Arrays.toString(new String[]{"aa"}), Arrays.toString(arr2));
    }

    @Test
    @Grade(6)
    public void testReverse_longerArrays() {
        String[] arr3 = {"aa", "bb", "cc"};
        String[] arr4 = {"aa", "bb", "cc", "dd"};
        String[] arr5 = {"aa", "bb", "cc", "dd", "ee"};

        Ex9_ReverseArray.reverse(arr3);
        Ex9_ReverseArray.reverse(arr4);
        Ex9_ReverseArray.reverse(arr5);

        assertEquals(Arrays.toString(new String[]{"cc", "bb", "aa"}), Arrays.toString(arr3));
        assertEquals(Arrays.toString(new String[]{"dd", "cc", "bb", "aa"}), Arrays.toString(arr4));
        assertEquals(Arrays.toString(new String[]{"ee", "dd", "cc", "bb", "aa"}), Arrays.toString(arr5));
    }

    @Test
    @Grade(5)
    public void testReversedCopy_reverseWorks() {
        String[] arr1 = {};
        String[] arr2 = {"aa"};
        String[] arr3 = {"aa", "bb", "cc"};
        String[] arr4 = {"aa", "bb", "cc", "dd"};
        String[] arr5 = {"aa", "bb", "cc", "dd", "ee"};

        assertEquals(Arrays.toString(new String[]{}), Arrays.toString(Ex9_ReverseArray.reversedCopy(arr1)));
        assertEquals(Arrays.toString(new String[]{"aa"}), Arrays.toString(Ex9_ReverseArray.reversedCopy(arr2)));
        assertEquals(Arrays.toString(new String[]{"cc", "bb", "aa"}), Arrays.toString(Ex9_ReverseArray.reversedCopy(arr3)));
        assertEquals(Arrays.toString(new String[]{"dd", "cc", "bb", "aa"}), Arrays.toString(Ex9_ReverseArray.reversedCopy(arr4)));
        assertEquals(Arrays.toString(new String[]{"ee", "dd", "cc", "bb", "aa"}), Arrays.toString(Ex9_ReverseArray.reversedCopy(arr5)));
    }

    @Test
    @Grade(2)
    public void testReversedCopy_alwaysReturnsACopy() {
        String[] arr1 = {};
        String[] arr2 = {"aa"};
        String[] arr3 = {"aa", "bb", "cc"};
        String[] arr4 = {"aa", "bb", "cc", "dd"};
        String[] arr5 = {"aa", "bb", "cc", "dd", "ee"};

        //check that we get a copy (new array), not a reference to the initial array
        assertNotSame(Ex9_ReverseArray.reversedCopy(arr1), arr1);
        assertNotSame(Ex9_ReverseArray.reversedCopy(arr2), arr2);
        assertNotSame(Ex9_ReverseArray.reversedCopy(arr3), arr3);
        assertNotSame(Ex9_ReverseArray.reversedCopy(arr4), arr4);
        assertNotSame(Ex9_ReverseArray.reversedCopy(arr5), arr5);
    }

    @SuppressWarnings("ResultOfMethodCallIgnored")
    @Test
    @Grade(2)
    public void testReversedCopy_originalRemainsUnchanged() {
        String[] arr1 = {};
        String[] arr2 = {"aa"};
        String[] arr3 = {"aa", "bb", "cc"};
        String[] arr4 = {"aa", "bb", "cc", "dd"};
        String[] arr5 = {"aa", "bb", "cc", "dd", "ee"};

        //ok to ignore result here
        Ex9_ReverseArray.reversedCopy(arr1);
        Ex9_ReverseArray.reversedCopy(arr2);
        Ex9_ReverseArray.reversedCopy(arr3);
        Ex9_ReverseArray.reversedCopy(arr4);
        Ex9_ReverseArray.reversedCopy(arr5);

        //check that the original arrays remained unchanged
        assertEquals(Arrays.toString(new String[]{}), Arrays.toString(arr1));
        assertEquals(Arrays.toString(new String[]{"aa"}), Arrays.toString(arr2));
        assertEquals(Arrays.toString(new String[]{"aa", "bb", "cc"}), Arrays.toString(arr3));
        assertEquals(Arrays.toString(new String[]{"aa", "bb", "cc", "dd"}), Arrays.toString(arr4));
        assertEquals(Arrays.toString(new String[]{"aa", "bb", "cc", "dd", "ee"}), Arrays.toString(arr5));
    }
}
