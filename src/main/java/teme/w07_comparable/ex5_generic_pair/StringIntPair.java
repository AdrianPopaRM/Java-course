package teme.w07_comparable.ex5_generic_pair;

import java.util.Objects;

public final class StringIntPair implements Comparable<StringIntPair> {
    private final String part1;
    private final Integer part2;

    StringIntPair(String part1, Integer part2) {
        this.part1 = part1;
        this.part2 = part2;
    }

    public String getPart1() {
        return part1;
    }

    public Integer getPart2() {
        return part2;
    }

    @Override
    public int compareTo(StringIntPair other) {
        if (!part1.equals(other.part1)) {
            return part1.compareTo(other.part1);
        } else return part2 - other.part2;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        StringIntPair that = (StringIntPair) o;
        return Objects.equals(part1, that.part1) &&
                Objects.equals(part2, that.part2);
    }

    @Override
    public int hashCode() {
        return Objects.hash(part1, part2);
    }

    @Override
    public String toString() {
        return "StringIntPair{" +
                "part1='" + part1 + '\'' +
                ", part2=" + part2 +
                '}';
    }
}
