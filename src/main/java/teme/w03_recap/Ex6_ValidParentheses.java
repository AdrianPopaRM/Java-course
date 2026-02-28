package teme.w03_recap;

class Ex6_ValidParentheses {

    static boolean isValid(String expression) {
        if (expression.length() == 0) {
            return true;
        }
        int openBracket = 0;
        int closedBracket = 0;
        for (char element : expression.toCharArray()) {
            if (element == '(') {
                openBracket++;
            }
            if (element == ')') {
                closedBracket++;
            }
            if (openBracket < closedBracket) {
                return false;
            }
        }
        if (openBracket == closedBracket) {
            return true;
        }

        return false;
    }

    /**
     * Some manual tests:
     */
    public static void main(String[] args) {
        testIt("");
        testIt("Abc 123");
        testIt("()");
        testIt("ab ()");
        testIt("x*(y+z), (2+3)");
        testIt("(1+(2+3))-((4))");
        testIt("(.()..((?))..)..");

        testIt("(..");
        testIt(")( abc ()");
        testIt("() )( ()");
    }

    private static void testIt(String s) {
        System.out.println();
        System.out.println("'" + s + "' - is valid? : " + isValid(s));
    }
}
