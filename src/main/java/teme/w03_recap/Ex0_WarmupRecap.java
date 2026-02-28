package teme.w03_recap;

import java.util.Arrays;

class Ex0_WarmupRecap {

    static String ends(String text) {
        if (text.length() <= 2) {
            return text;
        }
        char first = text.charAt(0);
        char last = text.charAt(text.length() - 1);
        return String.valueOf(first) + last;
    }

    static String middle(String text) {
        if (text.length() <= 2) {
            return text;
        }
        int half = text.length() / 2;
        if (text.length() % 2 == 0) {
            return String.valueOf(text.charAt(half - 1)) + text.charAt(half);
        } else return String.valueOf(text.charAt(half));

    }

    static String onlyUpper(String text) {
        String result = "";
        for (char c : text.toCharArray()) {
            //if(Character.isUpperCase(c))

            //Ascii 'A'
            if (c >= 'A' && c <= 'Z') {
                result += c;
            }
        }
        return result;
    }

    static boolean contains(String text, char letter) {
        /*for (char c : text.toCharArray()) {
            if (c == letter) return true;
        }*/

        for (int i = 0; i < text.length(); i++) {
            if (text.charAt(i) == letter) {
                return true;
            }

        }
        return false;
    }

    static int count(String text, char letter) {
        int count = 0;
        for (char c : text.toCharArray()) {
            if (c == letter) {
                count++;
            }
        }
        return count;
    }

    static int countVowels(String s) {
        int count = 0;
        for (char c : s.toLowerCase().toCharArray()) {
            if (c == 'a' || c == 'e' || c == 'i' || c == 'o' || c == 'u') {
                count++;
            }
        }
        return count;
    }

    static boolean isSorted(String text) {
        if (text.length() <= 1) {
            return true;
        }

        for (int i = 1; i < text.length(); i++) {
            if (text.charAt(i - 1) > text.charAt(i)) {
                return false;
            }

        }
        return true;
    }

    static String sorted(String text) {
        char[] letters = text.toCharArray();
        Arrays.sort(letters);
        return new String(letters);
    }


    //some manual tests
    public static void main(String[] args) {
        System.out.println(ends(""));
        System.out.println(ends("a"));
        System.out.println(ends("ab"));
        System.out.println(ends("abcd"));

        System.out.println(middle(""));
        System.out.println(middle("a"));
        System.out.println(middle("ab"));
        System.out.println(middle("abc"));
        System.out.println(middle("abcd"));
        System.out.println(middle("abcde"));

        System.out.println(onlyUpper("A Fost OdaTa.."));

        System.out.println("\ncontains(\"abcd\", 'c'): " + contains("abcd", 'c'));
        System.out.println("\ncontains(\"abcd\", 'x'): " + contains("abcd", 'x'));

        System.out.println("\ncount(\"ab c d c ba c e\", 'c'): " + count("ab c d c ba c e", 'c'));
        System.out.println("\ncount(\"abc\", 'C'): " + count("abc", 'C'));

        System.out.println("\ncountVowels('Run, Forest, run!') = " + countVowels("Run, Forest, run!"));
        System.out.println("countVowels('I will..') = " + countVowels("I will.."));

        System.out.println("\nisSorted(\"abccd\"): " + isSorted("abccd"));
        System.out.println("isSorted(\"abec\"): " + isSorted("abec"));

        System.out.println("\nsorted(\"ba\"): " + sorted("ba"));
        System.out.println("\nsorted(\"badc\"): " + sorted("badc"));
    }
}
