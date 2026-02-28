package teme.w07_comparable.ex5_generic_pair;

import java.util.Objects;

public class Pair<T extends Comparable<T>, U extends Comparable<U>> implements Comparable<Pair<T, U>> {
    private final T part1;
    private final U part2;

    public Pair(T part1, U part2) {
        this.part1 = part1;
        this.part2 = part2;
    }

    public T getPart1() {
        return part1;
    }

    public U getPart2() {
        return part2;
    }

    public Pair<U, T> swapped() {
        Pair<U, T> swappedPair = new Pair(part2, part1);
        return swappedPair;
    }

    @Override
    public int compareTo(Pair pair) {
        if (!part1.equals(pair.part1)) {
            return part1.compareTo((T) pair.part1);
        } else return part2.compareTo((U) pair.part2);
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        Pair<T, U> pair = (Pair<T, U>) o;
        return Objects.equals(part1, pair.part1) &&
                Objects.equals(part2, pair.part2);
    }

    @Override
    public int hashCode() {
        return Objects.hash(part1, part2);
    }

    @Override
    public String toString() {
        return "Pair{" +
                "part1=" + part1 +
                ", part2=" + part2 +
                '}';
    }
}
