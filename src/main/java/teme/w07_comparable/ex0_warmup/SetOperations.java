package teme.w07_comparable.ex0_warmup;

import java.util.HashSet;
import java.util.Set;

class SetOperations {

    // ---- String only versions ---- //
    static Set<String> unionStr(Set<String> set1, Set<String> set2) {
        Set<String> result = new HashSet<>(set1);
        result.addAll(set2);
        return result;
    }

    static Set<String> intersectionStr(Set<String> set1, Set<String> set2) {
        Set<String> result = new HashSet<>(set1);
        result.retainAll(set2);
        return result;
    }

    static Set<String> differenceStr(Set<String> set1, Set<String> set2) {
        Set<String> result = new HashSet<>(set1);
        result.removeAll(set2);
        return result;
    }

    // ---- Generic versions ---- //
    /*
     For optional point: implement separate methods named like below,
     which work with sets of any type of objects.
     After you are done, go and also uncomment the unit tests for them
     */
    //static ? union        ( ? set1, ? set2) { }
    //static ? intersection ( ? set1, ? set2) { }
    //static ? difference   ( ? set1, ? set2) { }


    // manual tests
    public static void main(String[] args) {

        Set<String> set1 = Set.of("aa", "bb", "cc");
        Set<String> set2 = Set.of("bb", "cc", "dd");
        System.out.println("set1: " + set1);
        System.out.println("set2: " + set2);

        System.out.println("union: " + unionStr(set1, set2));
        System.out.println("intersection: " + intersectionStr(set1, set2));
        System.out.println("set1-set2: " + differenceStr(set1, set2));
        System.out.println("set2-set1: " + differenceStr(set2, set1));

        //TODO: uncomment after implementing the generic versions
        /*
        System.out.println(union(Set.of(1, 3, 5), Set.of(3, 7, 8)));
        System.out.println(union(Set.of(true), Set.of(false)));
        System.out.println(intersection(Set.of(1.1, 3.3, 5.5), Set.of(2.2, 3.3, 4.4, 5.5, 6.6)));
        System.out.println(difference(Set.of("abc", "is", 1, 2.5, true), Set.of("abc", "def", 0.1, false)));
        */

    }
}
