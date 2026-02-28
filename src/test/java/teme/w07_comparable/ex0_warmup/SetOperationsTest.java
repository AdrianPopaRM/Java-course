package teme.w07_comparable.ex0_warmup;

import org.junit.Test;
import org.junit.runner.RunWith;
import teme.util.plugin.Grade;
import teme.util.plugin.GradeRunner;

import java.lang.reflect.Method;
import java.util.Set;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertTrue;

/**
 * MAX GRADE: 5+5p
 */
@RunWith(GradeRunner.class)
public class SetOperationsTest {

    @Test
    @Grade
    public void TODO_uncomment_rest_of_tests_when_done() {
        //useless, but just to keep a few imports (needed for commented code) from being optimized
        assertEquals(Method.class, Method.class);
        assertTrue(true);
        //fail("TODO: Uncomment rest of tests when done!"); //and also comment out this line...
    }

/*
    @Test
    @Grade(1)
    public void unionGeneric() {
        assertEquals(Set.of(), SetOperations.union(Set.of(), Set.of()));
        assertEquals(Set.of("ab"), SetOperations.union(Set.of(), Set.of("ab")));
        assertEquals(Set.of("ab", "cd"), SetOperations.union(Set.of("ab"), Set.of("cd")));
        assertEquals(Set.of("ab", "cd", "ef"), SetOperations.union(Set.of("ab", "cd"), Set.of("cd", "ef")));

        assertEquals(Set.of(true), SetOperations.union(Set.of(), Set.of(true)));
        assertEquals(Set.of(1.1, 2.2), SetOperations.union(Set.of(1.1), Set.of(2.2)));
        assertEquals(Set.of(1, 2, 3), SetOperations.union(Set.of(1, 2), Set.of(2, 3)));
    }

    @Test
    @Grade(2)
    public void intersectionGeneric() {
        assertEquals(Set.of(), SetOperations.intersection(Set.of(), Set.of()));
        assertEquals(Set.of(), SetOperations.intersection(Set.of("ab"), Set.of("cd")));
        assertEquals(Set.of("cd"), SetOperations.intersection(Set.of("ab", "cd"), Set.of("cd")));
        assertEquals(Set.of("cd", "ef"), SetOperations.intersection(Set.of("ab", "cd", "ef"), Set.of("cd", "ef", "gf")));

        assertEquals(Set.of(), SetOperations.intersection(Set.of(true), Set.of(false)));
        assertEquals(Set.of(2), SetOperations.intersection(Set.of(1, 2), Set.of(2)));
        assertEquals(Set.of(2.2, 3.3), SetOperations.intersection(Set.of(1.1, 2.2, 3.3), Set.of(2.2, 3.3, 4.4)));
    }

    @Test
    @Grade(2)
    public void differenceGeneric() {
        assertEquals(Set.of(), SetOperations.difference(Set.of(), Set.of()));

        assertEquals(Set.of(), SetOperations.difference(Set.of(), Set.of(true)));
        assertEquals(Set.of(true), SetOperations.difference(Set.of(true), Set.of()));
        assertEquals(Set.of(true), SetOperations.difference(Set.of(true), Set.of(false)));

        assertEquals(Set.of(2), SetOperations.difference(Set.of(2), Set.of(1)));
        assertEquals(Set.of(1), SetOperations.difference(Set.of(1, 2), Set.of(2, 3)));

        assertEquals(Set.of(3.3), SetOperations.difference(Set.of(2.2, 3.3), Set.of(1.1, 2.2)));
        assertEquals(Set.of(1.1, 3.3), SetOperations.difference(Set.of(1.1, 2.2, 3.3), Set.of(0.1, 2.2)));
    }

*/

    @Test
    @Grade(1)
    public void unionStr() {
        assertEquals(Set.of(), SetOperations.unionStr(Set.of(), Set.of()));
        assertEquals(Set.of("ab"), SetOperations.unionStr(Set.of(), Set.of("ab")));
        assertEquals(Set.of("ab", "cd"), SetOperations.unionStr(Set.of("ab"), Set.of("cd")));
        assertEquals(Set.of("ab", "cd", "ef"), SetOperations.unionStr(Set.of("ab", "cd"), Set.of("cd", "ef")));
    }

    @Test
    @Grade(2)
    public void intersectionStr() {
        assertEquals(Set.of(), SetOperations.intersectionStr(Set.of(), Set.of()));
        assertEquals(Set.of(), SetOperations.intersectionStr(Set.of("ab"), Set.of("cd")));
        assertEquals(Set.of("cd"), SetOperations.intersectionStr(Set.of("ab", "cd"), Set.of("cd")));
        assertEquals(Set.of("cd", "ef"), SetOperations.intersectionStr(Set.of("ab", "cd", "ef"), Set.of("cd", "ef", "gf")));
    }

    @Test
    @Grade(2)
    public void differenceStr() {
        assertEquals(Set.of(), SetOperations.differenceStr(Set.of(), Set.of()));
        assertEquals(Set.of(), SetOperations.differenceStr(Set.of(), Set.of("ab")));
        assertEquals(Set.of("ab"), SetOperations.differenceStr(Set.of("ab"), Set.of()));
        assertEquals(Set.of("ab"), SetOperations.differenceStr(Set.of("ab"), Set.of("cd")));
        assertEquals(Set.of("cd"), SetOperations.differenceStr(Set.of("cd"), Set.of("ab")));
        assertEquals(Set.of("ab"), SetOperations.differenceStr(Set.of("ab", "cd"), Set.of("cd", "ef")));
        assertEquals(Set.of("ef"), SetOperations.differenceStr(Set.of("cd", "ef"), Set.of("ab", "cd")));
        assertEquals(Set.of("ab", "ef"), SetOperations.differenceStr(Set.of("ab", "cd", "ef"), Set.of("xy", "cd")));
    }
}