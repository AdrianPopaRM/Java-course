package teme.w03_recap;

import org.junit.Rule;
import org.junit.Test;
import org.junit.rules.Timeout;
import org.junit.runner.RunWith;
import teme.util.plugin.Grade;
import teme.util.plugin.GradeRunner;

import static org.junit.Assert.assertFalse;
import static org.junit.Assert.assertTrue;

/**
 * MAX GRADE: 8p
 */
@RunWith(GradeRunner.class)
public class Ex3_AnagramsTest {

    @Rule
    public Timeout globalTimeout = Timeout.seconds(10); // max running time allowed per each test method

    @Test
    @Grade(2)
    public void anagramsTest_true() {
        assertTrue(Ex3_Anagrams.anagrams("", ""));
        assertTrue(Ex3_Anagrams.anagrams("binary", "brainy"));
        assertTrue(Ex3_Anagrams.anagrams("listen", "silent"));
    }

    @Test
    @Grade(1)
    public void anagramsTest_false() {
        assertFalse(Ex3_Anagrams.anagrams("a", ""));
        assertFalse(Ex3_Anagrams.anagrams("abc", "ac"));
        assertFalse(Ex3_Anagrams.anagrams("ac", "dac"));
        assertFalse(Ex3_Anagrams.anagrams("ac", "dac"));
    }

    @Test
    @Grade(2)
    public void anagramsTest_repeatingLetters() {
        assertTrue(Ex3_Anagrams.anagrams("baac", "abac"));

        assertFalse(Ex3_Anagrams.anagrams("Aa", "a"));
        assertFalse(Ex3_Anagrams.anagrams("anagram", "angrm"));
        assertFalse(Ex3_Anagrams.anagrams("baac", "cabb"));
    }

    @Test
    @Grade(1)
    public void anagramsTest_mixedCase() {
        assertTrue(Ex3_Anagrams.anagrams("A", "a"));
        assertTrue(Ex3_Anagrams.anagrams("aAa", "AaA"));
        assertTrue(Ex3_Anagrams.anagrams("Binary", "brainY"));
        assertTrue(Ex3_Anagrams.anagrams("Listen", "Silent"));

        assertFalse(Ex3_Anagrams.anagrams("aA", "a"));
    }

    @Test
    @Grade(1)
    public void anagramsTest_withSpacesAndSpecialChars() {
        assertTrue(Ex3_Anagrams.anagrams(" ab ", "b  a"));
        assertTrue(Ex3_Anagrams.anagrams("a1 b+!", "! b1+a"));

        assertFalse(Ex3_Anagrams.anagrams("ac ", "ac"));
        assertFalse(Ex3_Anagrams.anagrams("ac", " ac"));
    }

    @SuppressWarnings("StringOperationCanBeSimplified")
    @Test
    @Grade(1)
    public void anagramsTest_stringsOutsidePool() {
        assertTrue(Ex3_Anagrams.anagrams(new String(""), new String("")));
        assertTrue(Ex3_Anagrams.anagrams(new String("abc"), new String("abc")));
        assertTrue(Ex3_Anagrams.anagrams(
                new String(new char[]{0, 'b', 'a'}),
                new String(new char[]{'a', 0, 'b'})));

        assertFalse(Ex3_Anagrams.anagrams(
                new String(new char[]{0, 0, 'b'}),
                new String(new char[]{'a', 0, 'b'})));
    }
}