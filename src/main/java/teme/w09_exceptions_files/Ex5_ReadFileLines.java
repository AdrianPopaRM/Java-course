package teme.w09_exceptions_files;

import java.io.*;
import java.util.*;
import java.util.stream.Collectors;

class Ex5_ReadFileLines {

    public static void main(String[] args) {

        String filePath = "D:\\Workspace\\teme_cristian_rotariu\\src\\main\\java\\teme\\w09_exceptions_files\\Ex5_ReadingFile";

        try (BufferedReader in = new BufferedReader(new FileReader(filePath));
             BufferedWriter out = new BufferedWriter(new FileWriter(filePath + "_statistics.txt"))) {

            List<String> lines = in.lines().collect(Collectors.toList());

            displayTotalNumberOfLines(lines);

            displayFirstNLines(lines);

            displayLongestLineAndItsLength(lines);

            displayAndWriteNumberOfWords(lines, out);

            displayAndWriteLongestWord(lines, out);

            displayAndWriteWordsAndUsageCount(lines, out);

        } catch (IOException e) {
            System.out.println("Exception: " + e);
        }

    }

    private static void displayAndWriteWordsAndUsageCount(List<String> lines, BufferedWriter out) throws IOException {
        Map<String, Long> wordsAndUsageCount = getWordsAndUsageCount(lines);
        out.write("Words and their usage count: \n" + wordsAndUsageCount + '\n');
        System.out.println("Words and their usage count: \n" + wordsAndUsageCount + '\n');
        out.write("Top 5 used words: \n" + getTop5UsedWords(wordsAndUsageCount));
        System.out.println("Top 5 used words: \n" + getTop5UsedWords(wordsAndUsageCount));
    }

    private static Map<String, Long> getTop5UsedWords(Map<String, Long> wordsAndUsageCount) {
        return wordsAndUsageCount.entrySet()
                .stream()
                .sorted((e1, e2) -> (int) (e2.getValue() - e1.getValue()))
                .limit(5)
                .collect(Collectors.toMap(Map.Entry::getKey, Map.Entry::getValue));
    }

    private static Map<String, Long> getWordsAndUsageCount(List<String> lines) {
        return lines.stream()
                .map(line -> Arrays.asList(line.split("\\s+")))
                .flatMap(List::stream)
                .collect(Collectors.groupingBy(String::toLowerCase, TreeMap::new, Collectors.counting()));
    }

    private static void displayAndWriteLongestWord(List<String> lines, BufferedWriter out) throws IOException {
        String longestWord = "";
        for (String line : lines) {
            String[] lineWords = line.split("\\s+");
            Optional<String> optionalLongestWord = Arrays.stream(lineWords).max(Comparator.comparingInt(String::length));
            if (optionalLongestWord.isPresent() && optionalLongestWord.get().length() > longestWord.length()) {
                longestWord = optionalLongestWord.get();
            }
        }
        out.write("Longest word is: " + longestWord + '\n');
        System.out.println("Longest word is: " + longestWord + '\n');
    }

    private static void displayAndWriteNumberOfWords(List<String> lines, BufferedWriter out) throws IOException {
        int numberOfWords = 0;
        for (String line : lines) {
            String[] lineWords = line.split("\\s+");
            numberOfWords += lineWords.length;
        }
        out.write("Number of words: " + numberOfWords + '\n');
        System.out.println("Number of words: " + numberOfWords + '\n');
    }

    private static void displayTotalNumberOfLines(List<String> lines) {
        System.out.println("Total number of lines: " + lines.size());
    }

    private static void displayFirstNLines(List<String> lines) throws IOException {
        System.out.print("\nEnter how many lines do you want to visualize: ");
        BufferedReader reader = new BufferedReader(new InputStreamReader(System.in));
        String numberOfLinesStr = reader.readLine();
        reader.close();

        long numberOfLines = verifyAndGetNumberOfLines(numberOfLinesStr, lines.size());

        for (int i = 0; i < numberOfLines; i++) {
            System.out.println("#" + (i + 1) + " " + lines.get(i));
        }
    }

    private static long verifyAndGetNumberOfLines(String numberOfLinesStr, long totalNumberOfLines) {
        int lines = 0;
        try {
            lines = Integer.parseInt(numberOfLinesStr);
        } catch (NumberFormatException e) {
            System.err.println("The value that you entered is not a number! " + e);
        }
        return Math.min(lines, totalNumberOfLines);
    }

    private static void displayLongestLineAndItsLength(List<String> lines) {

        String longestLine = lines.get(0);
        int lineNumber = 0;

        for (int i = 1; i < lines.size(); i++) {
            if (lines.get(i).toCharArray().length >= longestLine.toCharArray().length) {
                longestLine = lines.get(i);
                lineNumber = i;
            }
        }

        System.out.println("\nThe longest line is: " + "\n#" + lineNumber + " " + longestLine +
                "\nAnd it's length is: " + longestLine.toCharArray().length + '\n');
    }

}
