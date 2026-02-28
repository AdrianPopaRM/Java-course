package teme.w03_recap;

import org.junit.Rule;
import org.junit.Test;
import org.junit.rules.Timeout;
import org.junit.runner.RunWith;
import teme.util.plugin.Grade;
import teme.util.plugin.GradeRunner;

import static org.junit.Assert.*;

/**
 * MAX GRADE: 10p
 */
@RunWith(GradeRunner.class)
public class Ex5_DistinctWordCountTest {

    @Rule
    public Timeout globalTimeout = Timeout.seconds(10); // max running time allowed per each test method

    @Test
    @Grade(1)
    public void testSplitToWords() {
        assertArrayEquals(new String[]{}, Ex5_DistinctWordCount.splitToWords(""));
        assertArrayEquals(new String[]{"abc"}, Ex5_DistinctWordCount.splitToWords("abc"));
        assertArrayEquals(new String[]{"ab", "cd"}, Ex5_DistinctWordCount.splitToWords("ab cd"));
        assertArrayEquals(new String[]{"ab", "cd", "ab"}, Ex5_DistinctWordCount.splitToWords("ab cd ab"));
    }

    @Test
    @Grade(1)
    public void testSplitToWords_extraSpaces() {
        assertArrayEquals(new String[]{}, Ex5_DistinctWordCount.splitToWords("  "));
        assertArrayEquals(new String[]{"abc"}, Ex5_DistinctWordCount.splitToWords("  abc "));
        assertArrayEquals(new String[]{"ab", "cd", "ef"}, Ex5_DistinctWordCount.splitToWords(" ab  cd ef  "));
    }

    @Test
    @Grade(1)
    public void testContains() {
        assertFalse(Ex5_DistinctWordCount.contains(new String[]{}, ""));
        assertFalse(Ex5_DistinctWordCount.contains(new String[]{}, "x"));
        assertFalse(Ex5_DistinctWordCount.contains(new String[]{"ab", "cd"}, "x"));
        assertTrue(Ex5_DistinctWordCount.contains(new String[]{"ab", "cd", "ef"}, "cd"));
        assertTrue(Ex5_DistinctWordCount.contains(new String[]{"ab", "cd", "ef"}, "ef"));
    }

    @SuppressWarnings("StringOperationCanBeSimplified")
    @Test
    @Grade(1)
    public void testContains_stringsOutsidePool() {
        //Using here explicit constructor new String() to force Java to build new String instances, instead of reusing the ones from String pool
        //Will cause problems if strings are improperly compared using '==' (instead of .equals())
        assertTrue(Ex5_DistinctWordCount.contains(new String[]{new String("ab"), "cd", "ef"}, "ab"));
        assertTrue(Ex5_DistinctWordCount.contains(new String[]{"ab", "cd", "ef"}, new String("ab")));
    }

    @Test
    @Grade(1)
    public void testCount_emptyCase() {
        assertEquals(0, Ex5_DistinctWordCount.distinctWordCount(""));
    }

    @Test
    @Grade(2)
    public void testCount_simpleCases_noDuplicates() {
        assertEquals(1, Ex5_DistinctWordCount.distinctWordCount("abc"));
        assertEquals(3, Ex5_DistinctWordCount.distinctWordCount("aa bb cc"));
    }

    @Test
    @Grade(2)
    public void testCount_simpleCases_someDuplicates() {
        assertEquals(1, Ex5_DistinctWordCount.distinctWordCount("aa aa"));
        assertEquals(3, Ex5_DistinctWordCount.distinctWordCount("aa bb aa cc"));
    }

    @Test
    @Grade(1)
    public void testCount_trickyCases() {
        assertEquals(0, Ex5_DistinctWordCount.distinctWordCount(" "));
        assertEquals(0, Ex5_DistinctWordCount.distinctWordCount("  "));
        assertEquals(1, Ex5_DistinctWordCount.distinctWordCount(" abc "));
        assertEquals(3, Ex5_DistinctWordCount.distinctWordCount("  aa   bb cc  AA  aA "));
    }
}
