package teme.w06_collections.ex0_word_count;

import java.util.*;

class CountingWords {

    static List<String> words(String text) {
        text = text.trim().toLowerCase();
        if (text.isEmpty()) { //need to handle this case separately, as String.split() produces an array with 1 empty element in this case
            return new ArrayList<>();
        }
        //String[] wordsArray = text.split(" "); //simpler, but does not handle multiple spaces between words
        String[] wordsArray = text.split("\\s+"); //with regular expressions, can split also on multiple spaces between words
        List<String> wordsList = Arrays.asList(wordsArray);
        return wordsList;
    }

    static int wordsCount(String text) {
        List<String> wordsList = words(text);
        return wordsList.size();
    }

    static Collection<String> sortedWords(String text) {
        List<String> wordsList = words(text);
        Collections.sort(wordsList);
        return wordsList;
    }

    static Collection<String> distinctWords(String text) {
        List<String> wordsList = words(text);

        Set<String> setDoarUnice = new LinkedHashSet<>();
        setDoarUnice.addAll(wordsList);

        return setDoarUnice;
    }

    static Collection<String> distinctSortedWords(String text) {
        return new TreeSet<>(words(text));
    }

    static Map<String, Long> wordsUsageCount(String text) {
        List<String> wordsList = words(text);

        Map<String, Long> map = new HashMap<>();
        for (String word : wordsList) {
            if (!map.containsKey(word)) { //key not found yet
                map.put(word, 1L); //insert new pair
            } else { //has key already
                long oldCount = map.get(word); //key exists, get its old value
                long newCount = oldCount + 1; //compute new value based on old
                map.put(word, newCount); //update existing pair (new value)
            }
        }
        return map;
    }

    static Map<String, Long> wordsUsageCount_v2(String text) {
        List<String> wordsList = words(text);

        Map<String, Long> map = new HashMap<>();
        for (String word : wordsList) {
            long oldCount = map.getOrDefault(word, 0L); //key exists, get its old value
            long newCount = oldCount + 1; //compute new value based on old
            map.put(word, newCount); //update existing pair (new value)
        }
        return map;
    }

    static Map<String, Long> wordsUsageCountSortedByWord(String text) {
        Map<String, Long> hashMap = wordsUsageCount(text);
        return new TreeMap<>(hashMap); //new map already filled, but of right type!
    }

    static List<Map.Entry<String, Long>> wordsUsageCountSortedByCountThenWord(String text) {
        return null;
    }

    //some manual tests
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
