package teme.w02_flow;

class Ex0b_WarmupLoops {

    static String xTimes(String text, int repeatCount) {
        //TODO
        String rezultat = "";
        for (int i = 1; i <= repeatCount; i++) {
            rezultat += text;
        }
        return rezultat;

        /*int i =1;
        while (i <= repeatCount) {
            rezultat += text;
            i++;
        }*/

    }

    static int sumSquares(int n) {
        //TODO
        int sumaPatrat = 0;
        for (int i = 1; i <= n; i++) {
            sumaPatrat += i * i;
        }
        return sumaPatrat;
    }

    static long factorial(int n) {
        //TODO
        long rezultat = 1;
        for (int i = 1; i <= n; i++) {
            rezultat *= i;
        }
        return rezultat;
    }

    static long factorialRec(int n) {
        //TODO
        if (n == 1) {
            return 1;
        } else {
            long rezultat = n * factorialRec(n - 1);
            return rezultat;
        }

    }


    public static void main(String[] args) {

        System.out.println("\nxTimes('a',4)= '" + xTimes("a", 4) + "'");
        System.out.println("xTimes('Abc',2)= '" + xTimes("Abc", 2) + "'");

        System.out.println("\nsumSquares(1)= " + sumSquares(1));
        System.out.println("sumSquares(4)= " + sumSquares(4));

        System.out.println("\nfactorial(1) = " + factorial(1));
        System.out.println("factorial(5) = " + factorial(5));
        System.out.println("factorial(13) = " + factorial(13));

        System.out.println("\nfactorialRec(1) = " + factorialRec(1));
        System.out.println("factorialRec(5) = " + factorialRec(5));
        System.out.println("factorialRec(13) = " + factorialRec(13));
    }
}
