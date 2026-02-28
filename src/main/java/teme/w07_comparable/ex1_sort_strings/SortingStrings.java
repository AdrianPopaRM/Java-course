package teme.w07_comparable.ex1_sort_strings;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;

public class SortingStrings {

    static void sortAlpha(List<String> list) {
        Collections.sort(list);
    }

    static void sortAlphaReversed(List<String> list) {
        sortAlpha(list);
        Collections.reverse(list);
    }

    static void sortByLengthAscending(List<String> list) {
        Collections.sort(list, new sortByLengthAscComparator());
    }

    static void sortByLengthDescThenAlphaAsc(List<String> list) {
        Collections.sort(list, new sortByLengthDescThenAlphaAscComparator());
    }

    static class sortByLengthAscComparator implements Comparator<String> {

        @Override
        public int compare(String s, String t1) {
            return s.length() - t1.length();
        }

    }

    static class sortByLengthDescThenAlphaAscComparator implements Comparator<String> {

        @Override
        public int compare(String s, String t1) {
            int result = t1.length() - s.length();
            if (result != 0) {
                return result;
            }
            return s.compareTo(t1);
        }
    }

    //manual tests
    public static void main(String[] args) {

        List<String> initial = List.of("cine", "alearga", "dupa", "doi", "iepuri", "nu", "prinde", "nici", "unul");
        System.out.println("initial list:        " + initial);

        List<String> list = new ArrayList<>(initial);
        sortAlpha(list);
        System.out.println("alphabetically:      " + list);

        list = new ArrayList<>(initial);
        sortAlphaReversed(list);
        System.out.println("alpha reversed:      " + list);

        list = new ArrayList<>(initial);
        sortByLengthAscending(list);
        System.out.println("by length asc:       " + list);

        list = new ArrayList<>(initial);
        sortByLengthDescThenAlphaAsc(list);
        System.out.println("length desc + alpha: " + list);
    }
}
