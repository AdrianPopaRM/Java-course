package teme.w03_recap;

import org.junit.Rule;
import org.junit.Test;
import org.junit.rules.Timeout;
import org.junit.runner.RunWith;
import teme.util.plugin.Grade;
import teme.util.plugin.GradeRunner;

import static org.junit.Assert.*;

/**
 * MAX GRADE: 16p
 */
@RunWith(GradeRunner.class)
public class Ex0_WarmupRecapTest {

    @Rule
    public Timeout globalTimeout = Timeout.seconds(10); // max running time allowed per each test method

    @Test
    @Grade(2)
    public void endsTest() {
        assertEquals("", Ex0_WarmupRecap.ends(""));
        assertEquals("a", Ex0_WarmupRecap.ends("a"));
        assertEquals("ab", Ex0_WarmupRecap.ends("ab"));
        assertEquals("ad", Ex0_WarmupRecap.ends("abcd"));
        assertEquals("af", Ex0_WarmupRecap.ends("abcdef"));
    }

    @Test
    @Grade(2)
    public void middleTest() {
        assertEquals("", Ex0_WarmupRecap.middle(""));
        assertEquals("a", Ex0_WarmupRecap.middle("a"));
        assertEquals("ab", Ex0_WarmupRecap.middle("ab"));
        assertEquals("b", Ex0_WarmupRecap.middle("abc"));
        assertEquals("bc", Ex0_WarmupRecap.middle("abcd"));
        assertEquals("c", Ex0_WarmupRecap.middle("abcde"));
        assertEquals("cd", Ex0_WarmupRecap.middle("abcdef"));
    }

    @Test
    @Grade(2)
    public void onlyUpperTest() {
        assertEquals("", Ex0_WarmupRecap.onlyUpper(""));
        assertEquals("", Ex0_WarmupRecap.onlyUpper("?"));
        assertEquals("", Ex0_WarmupRecap.onlyUpper("no caps here...123"));
        assertEquals("F", Ex0_WarmupRecap.onlyUpper("First cap"));
        assertEquals("AFOT", Ex0_WarmupRecap.onlyUpper("A Fost OdaTa.."));
        assertEquals("ONLYCAPS", Ex0_WarmupRecap.onlyUpper("ONLYCAPS"));
    }

    @Test
    @Grade(2)
    public void containsTest() {
        assertFalse(Ex0_WarmupRecap.contains("", 'x'));
        assertFalse(Ex0_WarmupRecap.contains("a", 'x'));
        assertFalse(Ex0_WarmupRecap.contains("ab", 'x'));
        assertFalse(Ex0_WarmupRecap.contains("abcde", 'x'));
        assertTrue(Ex0_WarmupRecap.contains("abcdef", 'a'));
        assertTrue(Ex0_WarmupRecap.contains("abcdef", 'd'));
        assertTrue(Ex0_WarmupRecap.contains("abcdef", 'f'));
    }

    @Test
    @Grade(2)
    public void countTest() {
        assertEquals(0, Ex0_WarmupRecap.count("", 'x'));
        assertEquals(0, Ex0_WarmupRecap.count("abcde", 'x'));
        assertEquals(1, Ex0_WarmupRecap.count("abcde", 'a'));
        assertEquals(1, Ex0_WarmupRecap.count("abcde", 'e'));
        assertEquals(3, Ex0_WarmupRecap.count("eaebcdfe", 'e'));
    }

    @Test
    @Grade(2)
    public void countVowelsTest() {
        assertEquals(4, Ex0_WarmupRecap.countVowels("Run, Forest, run!"));
        assertEquals(2, Ex0_WarmupRecap.countVowels("I will.."));
        assertEquals(0, Ex0_WarmupRecap.countVowels("n.v.w.ls"));
        assertEquals(0, Ex0_WarmupRecap.countVowels(""));
    }

    @Test
    @Grade(2)
    public void isSortedTest() {
        assertFalse(Ex0_WarmupRecap.isSorted("ba"));
        assertFalse(Ex0_WarmupRecap.isSorted("aba"));
        assertFalse(Ex0_WarmupRecap.isSorted("bbac"));
        assertFalse(Ex0_WarmupRecap.isSorted("abcdea"));
        assertTrue(Ex0_WarmupRecap.isSorted(""));
        assertTrue(Ex0_WarmupRecap.isSorted("x"));
        assertTrue(Ex0_WarmupRecap.isSorted("abcz"));
        assertTrue(Ex0_WarmupRecap.isSorted("aabbcc"));
    }

    @Test
    @Grade(2)
    public void sortedTest() {
        assertEquals("", Ex0_WarmupRecap.sorted(""));
        assertEquals("a", Ex0_WarmupRecap.sorted("a"));
        assertEquals("ab", Ex0_WarmupRecap.sorted("ba"));
        assertEquals("abc", Ex0_WarmupRecap.sorted("cba"));
        assertEquals("aab", Ex0_WarmupRecap.sorted("aab"));
        assertEquals("abdde", Ex0_WarmupRecap.sorted("eddab"));
    }
}