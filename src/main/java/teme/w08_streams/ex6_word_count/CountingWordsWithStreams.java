package teme.w08_streams.ex6_word_count;

import java.util.*;
import java.util.stream.Collectors;

import static java.util.stream.Collectors.counting;

class CountingWordsWithStreams {

    /**
     * Given working implementation for this one.
     */
    static List<String> words(String text) {
        //need to handle the case of empty text as special case (to return empty list)
        return text.trim().isEmpty() ?
                new ArrayList<>() :
                new ArrayList<>(List.of(text.trim().split("\\s+"))); //using RegEx to split by one or multiple spaces
    }

    /**
     * Ok not to use streams for this one
     */
    static int wordsCount(String text) {
        List<String> wordsList = words(text);
        return wordsList.size();
    }


    //--- These should be done using streams operations! ---//

    static Collection<String> sortedWords(String text) {
        return words(text)
                .stream()
                .sorted()
                .collect(Collectors.toList());
    }

    static Collection<String> distinctWords(String text) {
        return words(text)
                .stream()
                .distinct()
                .collect(Collectors.toList());
    }

    static Collection<String> distinctSortedWords(String text) {
        return words(text)
                .stream()
                .distinct()
                .sorted()
                .collect(Collectors.toList());
    }


    /**
     * Hint: more advanced, read more about grouping collectors:
     * https://dzone.com/articles/the-ultimate-guide-to-the-java-stream-api-grouping
     */
    static Map<String, Long> wordsUsageCount(String text) {
        return words(text)
                .stream()
                .collect(Collectors.groupingBy(String::trim, counting()));
    }

    /**
     * Hint: you may solve it similar to previous one, read about how you can tell the
     * grouping collectors to use a custom implementation of Map (instead of the default HashMap)
     */
    static Map<String, Long> wordsUsageCountSortedByWord(String text) {
        return words(text)
                .stream()
                .sorted()
                .collect(Collectors.groupingBy(String::trim, TreeMap::new, counting()));
    }

    /**
     * Hint: start from result of wordsUsageCount(), which is a Map,
     * then build a stream() based on its entrySet(), and sort it in a custom way...
     */
    static List<Map.Entry<String, Long>> wordsUsageCountSortedByCountThenWord(String text) {
        return wordsUsageCount(text)
                .entrySet()
                .stream()
                .sorted(
                        (s1, s2) -> (int) (s2.getValue() - s1.getValue() != 0 ?
                                s2.getValue() - s1.getValue() : s1.getKey().compareTo(s2.getKey()))
                )
                .collect(Collectors.toList());
    }


    /**
     * Some manual tests
     */
    public static void main(String[] args) {

        String text = "Once upon a time in a land far far away there lived a great king whose name was a great mystery";
        System.out.println("initial text: " + text);

        System.out.println("\nall words (initial order): " + words(text));
        System.out.println("word count: " + wordsCount(text));
        System.out.println("all words (sorted): " + sortedWords(text));
        System.out.println("distinct words (initial order): " + distinctWords(text));
        System.out.println("distinct words (sorted): " + distinctSortedWords(text));

        System.out.println("\nword counts (initial order): " + wordsUsageCount(text));
        System.out.println("word counts (sorted by word): " + wordsUsageCountSortedByWord(text));
        System.out.println("word counts (sorted by count, then word): " + wordsUsageCountSortedByCountThenWord(text));
    }
}

