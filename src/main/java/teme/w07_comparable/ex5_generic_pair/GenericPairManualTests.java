package teme.w07_comparable.ex5_generic_pair;

import java.util.List;

/**
 * Some manual tests.
 */
public class GenericPairManualTests {
    public static void main(String[] args) {

        //limited pair:
        StringIntPair p1 = new StringIntPair("x", 10);
        StringIntPair p2 = new StringIntPair("x", 5);
        StringIntPair p3 = new StringIntPair("y", 10);
        StringIntPair p4 = new StringIntPair("x", 10);
        System.out.println("p1: " + p1 + ", p2: " + p2 + " -> equal?: " + p1.equals(p2) + ", compare(p1,p2)?: " + p1.compareTo(p2));
        System.out.println("p1: " + p1 + ", p3: " + p3 + " -> equal?: " + p1.equals(p3) + ", compare(p1,p3)?: " + p1.compareTo(p3));
        System.out.println("p1: " + p1 + ", p4: " + p4 + " -> equal?: " + p1.equals(p4) + ", compare(p1,p4)?: " + p1.compareTo(p4));

        List<StringIntPair> pairs = List.of(
                new StringIntPair("abc", 2),
                new StringIntPair("aaa", 3),
                new StringIntPair("abc", 1));
        System.out.println("initial list: " + pairs);
        //Collections.sort(pairs);
        System.out.println("after sort: " + pairs);

        //TODO: Uncomment after you create the StringIntPair, Pair and PairUtils classes

        //generic pair:
        Pair<Double, String> pair1 = new Pair<>(2.1, "ceva");
        System.out.println("pair1: " + pair1);
        System.out.println("pair1.part2: " + pair1.getPart2());
        System.out.println("pair1 swapped:" + pair1.swapped());

        Pair<Double, String> pair2 = new Pair<>(2.1, "ceva");
        System.out.println("pair1 equals pair2?: " + pair1.equals(pair2));

        //lists of generic pairs:
        List<Pair<String, Integer>> pairs2 = List.of(
                new Pair<>("abc", 2),
                new Pair<>("aaa", 3),
                new Pair<>("aaa", 1),
                new Pair<>("abc", 1));
        System.out.println("\ngeneric list - initial: " + pairs2);
        //Collections.sort(pairs2);
        System.out.println("generic list - after sort: " + pairs2);

        //swapping a whole list:
        //List<Pair<Integer, String>> pairs3 = PairUtils.swappedList(pairs2);
        //System.out.println("generic list - after swap: " + pairs3);
        //Collections.sort(pairs3);
        //System.out.println("generic list - after sort again: " + pairs3);
    }
}
