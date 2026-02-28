package teme.w03_recap;

import java.util.Arrays;

class Ex5_DistinctWordCount {

    static String[] splitToWords(String text) {
        String newText = text.toLowerCase().trim();

        String newWords = "";
        int space = 32; // codul ascii pentru 'space'
        int counter = 0;

        for (int i = 0; i < newText.length(); i++) {
            if (newText.charAt(i) != space) {
                newWords += newText.charAt(i);
            }

            counter = i + 1;
            if (newText.charAt(i) == space && counter < newText.length() && newText.charAt(counter) == space) {
                continue;
            }
            if (newText.charAt(i) == space && counter < newText.length() && newText.charAt(counter) != space) {
                newWords += " ";
            }
        }
        if (newWords.equals("")) {
            String[] myString = {};
            return myString;
        }

        String[] splitedWords = newWords.split(" ");

        return splitedWords;
    }

    static boolean contains(String[] wordsArray, String word) {
        for (String element : wordsArray) {
            if (element.equals(word)) {
                return true;
            }
        }
        return false;
    }

    static int distinctWordCount(String newText) {
        String[] splitedWords = splitToWords(newText);
        String[] noDuplicatedWords = new String[splitedWords.length];

        if (splitedWords.length == 0) {
            return 0;
        }
        if (splitedWords.length == 1) {
            return 1;
        }
        for (int i = 1; i < noDuplicatedWords.length; i++) {
            noDuplicatedWords[0] = splitedWords[0];
            noDuplicatedWords[i] = "-1";
        }

        int j = 1;
        for (int i = 1; i < splitedWords.length; i++) {
            if (!contains(noDuplicatedWords, splitedWords[i])) {
                noDuplicatedWords[j] = splitedWords[i];
                j++;
            }
        }
        return Arrays.copyOf(noDuplicatedWords, j).length;
    }

    //some manual tests
    public static void main(String[] args) {
        testIt("");
        testIt("abc");
        testIt("aa bb");
        testIt("aa  bb");
        testIt("  ");
        testIt(" aa  bb");
        testIt(" aa  bb aa");
        testIt("aa Cc bb  AA cc  ");
        testIt("  aa   bb cc  AA  aA aa");
    }

    //helper method for manual tests
    private static void testIt(String newText) {
        System.out.println("distinctWordCount('" + newText + "') = " + distinctWordCount(newText));
    }
}
