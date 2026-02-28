package teme.w07_comparable.ex5_generic_pair;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

public class PairUtils<T, U> {
    private int a;

    public static List<Pair> swappedList(List<Pair> list) {
        List<Pair> listSwapped = new ArrayList<>();

        Iterator<Pair> itPair = list.iterator();
        while (itPair.hasNext()) {
            listSwapped.add(itPair.next().swapped());
        }
        return listSwapped;
    }
}
