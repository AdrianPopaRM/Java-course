package teme.w08_streams.ex1_set_ops_streams;

import org.junit.Test;
import org.junit.runner.RunWith;
import teme.util.plugin.Grade;
import teme.util.plugin.GradeRunner;

import java.util.Set;

import static org.junit.Assert.assertEquals;

/**
 * MAX GRADE: 15p
 */
@RunWith(GradeRunner.class)
public class SetOperationsWithStreamsTest {

    @Test
    @Grade(5)
    public void union() {
        assertEquals(Set.of(), SetOperationsWithStreams.union(Set.of(), Set.of()));
        assertEquals(Set.of("ab"), SetOperationsWithStreams.union(Set.of(), Set.of("ab")));
        assertEquals(Set.of("ab", "cd"), SetOperationsWithStreams.union(Set.of("ab"), Set.of("cd")));
        assertEquals(Set.of("ab", "cd", "ef"), SetOperationsWithStreams.union(Set.of("ab", "cd"), Set.of("cd", "ef")));
    }

    @Test
    @Grade(5)
    public void intersection() {
        assertEquals(Set.of(), SetOperationsWithStreams.intersection(Set.of(), Set.of()));
        assertEquals(Set.of(), SetOperationsWithStreams.intersection(Set.of("ab"), Set.of("cd")));
        assertEquals(Set.of("cd"), SetOperationsWithStreams.intersection(Set.of("ab", "cd"), Set.of("cd")));
        assertEquals(Set.of("cd", "ef"), SetOperationsWithStreams.intersection(Set.of("ab", "cd", "ef"), Set.of("cd", "ef", "gf")));
    }

    @Test
    @Grade(5)
    public void difference() {
        assertEquals(Set.of(), SetOperationsWithStreams.difference(Set.of(), Set.of()));
        assertEquals(Set.of(), SetOperationsWithStreams.difference(Set.of(), Set.of("ab")));
        assertEquals(Set.of("ab"), SetOperationsWithStreams.difference(Set.of("ab"), Set.of()));
        assertEquals(Set.of("ab"), SetOperationsWithStreams.difference(Set.of("ab"), Set.of("cd")));
        assertEquals(Set.of("cd"), SetOperationsWithStreams.difference(Set.of("cd"), Set.of("ab")));
        assertEquals(Set.of("ab"), SetOperationsWithStreams.difference(Set.of("ab", "cd"), Set.of("cd", "ef")));
        assertEquals(Set.of("ef"), SetOperationsWithStreams.difference(Set.of("cd", "ef"), Set.of("ab", "cd")));
        assertEquals(Set.of("ab"), SetOperationsWithStreams.difference(Set.of("ab", "cd", "ef"), Set.of("cd", "ef", "gf")));
    }
}