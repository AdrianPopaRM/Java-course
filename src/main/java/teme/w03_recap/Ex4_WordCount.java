package teme.w03_recap;

class Ex4_WordCount {

    static int wordCount(String phrase) {
        int counterForWords = 0;
        int space = 32; // codul ascii pentru 'space'
        int counter = 0;

        for (int i = 0; i < phrase.length(); i++) {
            if (phrase.charAt(i) == space) {
                continue;
            }
            if (i == phrase.length() - 1 && phrase.charAt(i) != space) {
                counterForWords++;
            }
            counter = i + 1;
            if (phrase.charAt(i) != space && counter < phrase.length() &&
                    phrase.charAt(counter) == space) {
                counterForWords++;
            }

        }

        return counterForWords;
    }

    //some manual tests
    public static void main(String[] args) {
        testIt("");
        testIt("abc");
        testIt("aa bb");
        testIt("aa  bb");
        testIt("  ");
        testIt(" aa  bb");
        testIt("aa bb  cc  ");
    }

    //helper method for manual tests
    private static void testIt(String phrase) {
        System.out.println("wordCount('" + phrase + "') = " + wordCount(phrase));
    }
}
