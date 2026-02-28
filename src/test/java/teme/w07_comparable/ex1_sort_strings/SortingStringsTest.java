package teme.w07_comparable.ex1_sort_strings;

import org.junit.Test;
import org.junit.runner.RunWith;
import teme.util.plugin.Grade;
import teme.util.plugin.GradeRunner;

import java.util.ArrayList;
import java.util.List;

import static org.junit.Assert.assertEquals;

/**
 * MAX GRADE: 20p
 */
@RunWith(GradeRunner.class)
public class SortingStringsTest {

    @Grade(3)
    @Test
    public void sortAlpha() {
        List<String> list = new ArrayList<>(List.of("ddd", "cc", "aaaaa", "b", "abc", "cd"));
        SortingStrings.sortAlpha(list);
        assertEquals(List.of("aaaaa", "abc", "b", "cc", "cd", "ddd"), list);

        list = new ArrayList<>(List.of("cine", "alearga", "dupa", "doi", "iepuri", "nu", "prinde", "nici", "unul"));
        SortingStrings.sortAlpha(list);
        assertEquals(List.of("alearga", "cine", "doi", "dupa", "iepuri", "nici", "nu", "prinde", "unul"), list);
    }

    @Grade(4)
    @Test
    public void sortAlphaReversed() {
        List<String> list = new ArrayList<>(List.of("ddd", "cc", "aaaaa", "b", "abc", "cd"));
        SortingStrings.sortAlphaReversed(list);
        assertEquals(List.of("ddd", "cd", "cc", "b", "abc", "aaaaa"), list);

        list = new ArrayList<>(List.of("cine", "alearga", "dupa", "doi", "iepuri", "nu", "prinde", "nici", "unul"));
        SortingStrings.sortAlphaReversed(list);
        assertEquals(List.of("unul", "prinde", "nu", "nici", "iepuri", "dupa", "doi", "cine", "alearga"), list);
    }


    @Grade(4)
    @Test
    public void sortByLengthAscending_distinctLength() {
        List<String> list = new ArrayList<>(List.of("aaaaaaa", "", "bbbbb", "cc", "dddd", "e", "ffffff", "ggg", "iiiiiiiiiiiii"));
        SortingStrings.sortByLengthAscending(list);
        assertEquals(List.of("", "e", "cc", "ggg", "dddd", "bbbbb", "ffffff", "aaaaaaa", "iiiiiiiiiiiii"), list);
    }

    @Grade(2)
    @Test
    public void sortByLengthAscending() {
        List<String> list = new ArrayList<>(List.of("cine", "alearga", "dupa", "doi", "iepuri", "nu", "prinde", "nici", "unul"));
        SortingStrings.sortByLengthAscending(list);
        assertEquals(List.of("nu", "doi", "cine", "dupa", "nici", "unul", "iepuri", "prinde", "alearga"), list);
    }


    @Grade(3)
    @Test
    public void sortByLengthDescThenAlphaAsc_distinctLength() {
        List<String> list = new ArrayList<>(List.of("aaaaaaa", "", "bbbbb", "cc", "dddd", "e", "ffffff", "ggg", "iiiiiiiiiiiii"));
        SortingStrings.sortByLengthDescThenAlphaAsc(list);
        assertEquals(List.of("iiiiiiiiiiiii", "aaaaaaa", "ffffff", "bbbbb", "dddd", "ggg", "cc", "e", ""), list);
    }

    @Grade(4)
    @Test
    public void sortByLengthDescThenAlphaAsc() {
        List<String> list = new ArrayList<>(List.of("cine", "alearga", "dupa", "doi", "iepuri", "nu", "prinde", "nici", "unul"));
        SortingStrings.sortByLengthDescThenAlphaAsc(list);
        assertEquals(List.of("alearga", "iepuri", "prinde", "cine", "dupa", "nici", "unul", "doi", "nu"), list);
    }
}