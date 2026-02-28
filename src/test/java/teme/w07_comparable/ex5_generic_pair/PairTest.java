package teme.w07_comparable.ex5_generic_pair;

import org.junit.Test;
import org.junit.runner.RunWith;
import teme.util.plugin.Grade;
import teme.util.plugin.GradeRunner;

import java.lang.reflect.Method;
import java.util.List;

import static org.junit.Assert.*;

/**
 * MAX GRADE: +25p (optional)
 */
@RunWith(GradeRunner.class)
public class PairTest {

    @Test
    @Grade
    public void TODO_uncomment_rest_of_tests_when_done() {
        //useless, but just to keep a few imports (needed for commented code) from being optimized
        assertEquals(Method.class, Method.class);
        assertTrue(List.of(1, 2).size() > 0);
        //fail("TODO: Uncomment rest of tests when done!"); //and also comment out this line...
    }


    //----- Tests for: generic Pair class (+13) -----//
    @Grade(4)
    @Test
    public void pair_constructorAndGetters() {
        Pair<Double, String> p1 = new Pair<>(1.23, "abc");
        Pair<Boolean, Long> p2 = new Pair<>(true, -9_000_000_000_000L);
        assertNotSame(p1, p2);

        assertEquals(1.23, p1.getPart1(), 0.01);
        assertEquals("abc", p1.getPart2());

        assertEquals(true, p2.getPart1());
        assertEquals(-9_000_000_000_000L, p2.getPart2().longValue());
    }

    @Grade(1)
    @Test
    public void pair_toString() {
        Pair<Double, String> p = new Pair<>(1.23, "abc");
        String s = p.toString();
        assertTrue(s.contains("Pair"));
        assertTrue(s.contains("abc"));
        assertTrue(s.contains("1.23"));
    }

    @Grade(2)
    @Test
    public void pair_equalsAndHashCode() {
        Pair<Double, String> p1 = new Pair<>(1.23, "abc");
        Pair<Double, String> p1b = new Pair<>(1.23, "abc");
        assertNotSame(p1, p1b);
        assertEquals(p1, p1b);
        assertEquals(p1.hashCode(), p1b.hashCode());

        Pair<Double, String> p2 = new Pair<>(1.23, "abd");
        Pair<Double, String> p3 = new Pair<>(1.24, "abc");
        assertNotEquals(p1, p2);
        assertNotEquals(p1, p3);
        assertNotEquals(p2, p3);
        assertNotEquals(p1.hashCode(), p2.hashCode());
        assertNotEquals(p1.hashCode(), p3.hashCode());
        assertNotEquals(p2.hashCode(), p3.hashCode());
    }

    @Grade(3)
    @Test
    public void pair_compareTo() {
        Pair<Integer, String> p = new Pair<>(123, "abc");
        assertTrue(p.compareTo(new Pair<>(122, "xyz")) > 0);
        assertTrue(p.compareTo(new Pair<>(123, "aba")) > 0);
        assertEquals(0, p.compareTo(new Pair<>(123, "abc")));
        assertTrue(p.compareTo(new Pair<>(123, "abd")) < 0);
        assertTrue(p.compareTo(new Pair<>(124, "abc")) < 0);
    }

    @Grade(3)
    @Test
    public void pair_swap() {
        assertEquals(new Pair<>(123, "abc"), new Pair<>("abc", 123).swapped());
    }

    //----- Tests for: PairUtils class (+5) -----//
    @Grade(5)
    @Test
    public void pairUtils_swapList() {
        assertEquals(
                List.of(new Pair<>(1, "a"), new Pair<>(2, "b"), new Pair<>(3, "c")),
                PairUtils.swappedList(List.of(new Pair<>("a", 1), new Pair<>("b", 2), new Pair<>("c", 3))));
    }


    //----- Tests for: StringIntPair class (+7) -----//
    @Grade(3)
    @Test
    public void stringIntPair_constructorAndGetters() {
        StringIntPair p1 = new StringIntPair("abc", 123);
        StringIntPair p2 = new StringIntPair("", -2_000_000_000);
        assertNotSame(p1, p2);

        assertEquals("abc", p1.getPart1());
        assertEquals(123, p1.getPart2().intValue());

        assertEquals("", p2.getPart1());
        assertEquals(-2_000_000_000, p2.getPart2().intValue());
    }

    @Grade(1)
    @Test
    public void stringIntPair_toString() {
        StringIntPair p = new StringIntPair("abc", 123);
        String s = p.toString();
        assertTrue(s.contains("StringIntPair"));
        assertTrue(s.contains("abc"));
        assertTrue(s.contains("123"));
    }

    @Grade(1)
    @Test
    public void stringIntPair_equalsAndHashCode() {
        StringIntPair p1 = new StringIntPair("abc", 123);
        StringIntPair p1b = new StringIntPair("abc", 123);
        assertNotSame(p1, p1b);
        assertEquals(p1, p1b);
        assertEquals(p1.hashCode(), p1b.hashCode());

        StringIntPair p2 = new StringIntPair("abc", 124);
        StringIntPair p3 = new StringIntPair("abd", 123);
        assertNotEquals(p1, p2);
        assertNotEquals(p1, p3);
        assertNotEquals(p2, p3);
        assertNotEquals(p1.hashCode(), p2.hashCode());
        assertNotEquals(p1.hashCode(), p3.hashCode());
        assertNotEquals(p2.hashCode(), p3.hashCode());
    }

    @Grade(2)
    @Test
    public void stringIntPair_compareTo() {
        StringIntPair p = new StringIntPair("abc", 123);
        assertTrue(p.compareTo(new StringIntPair("aba", 999)) > 0);
        assertTrue(p.compareTo(new StringIntPair("abc", 122)) > 0);
        assertEquals(0, p.compareTo(new StringIntPair("abc", 123)));
        assertTrue(p.compareTo(new StringIntPair("abc", 124)) < 0);
        assertTrue(p.compareTo(new StringIntPair("abd", 0)) < 0);
    }
}