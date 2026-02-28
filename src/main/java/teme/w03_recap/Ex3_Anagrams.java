package teme.w03_recap;

class Ex3_Anagrams {

    static boolean anagrams(String s1, String s2) {
        if (s1.length() != s2.length()) {
            return false;
        }
        String newS1 = s1.toLowerCase();
        String newS2 = s2.toLowerCase();
        int counterValoreaGasita = -1;

        for (int i = 0; i <= newS1.length() - 1; i++) {
            for (int j = 0; j <= newS2.length() - 1; j++) {
                if (newS1.charAt(i) != newS2.charAt(j) && j == newS2.length() - 1) {
                    return false;
                }
                if (counterValoreaGasita == j) {
                    continue;
                }
                if (newS1.charAt(i) == newS2.charAt(j)) {
                    counterValoreaGasita = j;
                    break;
                }
            }

        }

        // Verificare daca toate valorile din s2 se regasesc si in s1
        for (int j = 0; j <= newS2.length() - 1; j++) {
            for (int i = 0; i <= newS1.length() - 1; i++) {
                if (newS2.charAt(j) != newS1.charAt(i) && i == newS1.length() - 1) {
                    return false;
                }
                if (counterValoreaGasita == i) {
                    continue;
                }
                if (newS2.charAt(j) == newS1.charAt(i)) {
                    counterValoreaGasita = i;
                    break;
                }
            }

        }

        return true;
    }

    /**
     * Some manual tests:
     */
    public static void main(String[] args) {
        checkAnagrams("", "");
        checkAnagrams("A", "a");
        checkAnagrams("binary", "brainy");
        checkAnagrams("Listen", "Silent");
        checkAnagrams("anagram", "nagaram");

        checkAnagrams("ab", "ac");
        checkAnagrams("Aa", "a");
        checkAnagrams("anagram", "angrm");
    }

    private static void checkAnagrams(String s1, String s2) {
        System.out.println("'" + s1 + "' and '" + s2 + "' are anagrams? : " + anagrams(s1, s2));
    }
}
