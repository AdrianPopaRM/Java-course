package teme.w03_recap;

import teme.util.TimeUtil;

class Ex2_CheckPrime {

    static boolean isPrime(int n) {
        if (n == 0 || n == 1) {
            return false;
        }
        int root = (int) Math.pow(n, 0.5);
        //Am dat peste o teorema in matematica, cum ca poti verifica daca numerele pana la
        // radacina patrata a numarului n nu sunt divizibile cu n, atunci numarul este prim.

        for (int i = 2; i <= root; i++) {
            if (n % i == 0) {
                return false;
            }
        }
        return true;

    }

    public static void main(String[] args) {

        System.out.println("\n--- NON-prime numbers ---");
        testIt(0);
        testIt(1);
        testIt(6);
        testIt(10003);

        System.out.println("\n--- PRIME numbers ---");
        testIt(2);
        testIt(13);
        testIt(997);
        testIt(10007);

        System.out.println("\n--- Huge NON-prime numbers ---");
        testIt(383 * 1087);
        testIt(10007 * 10007);

        System.out.println("\n--- Huge PRIME numbers ---");
        testIt(10_007);
        testIt(99_991);
        testIt(100_000_007);
        testIt(2_147_483_647); //MAX_INT

        System.out.println("\nQ: Did you manage to get the last one in under 10 ms?... (it's possible)");
    }

    //helper method for manual tests
    private static void testIt(int n) {
        TimeUtil.timeIt("isPrime(" + n + ")", () ->
                System.out.println("\n" + n + " is prime?: " + isPrime(n)));
    }
}
