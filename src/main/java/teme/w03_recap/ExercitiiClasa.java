package teme.w03_recap;

public class ExercitiiClasa {

    static void inInterval(int x, int a, int b) {
        if (x >= a && x <= b) {
            System.out.println("Este in interval.");
        } else System.out.println("Nu este in interval.");
    }

    static void acelasiSemn(int a, int b) {
        if ((a > 0 && b > 0) || (a < 0 && b < 0)) {
            System.out.println("Au acelasi semn.");
        } else System.out.println("Nu au acelasi semn.");
    }

    static void pythagoreanTriplets() {
        int k = 0;
        for (int a = 1; a <= 98; a++) {
            for (int b = a + 1; b <= 99; b++) {
                for (int c = b + 1; c <= 100; c++) {
                    if (pythagoraTheorem(a, b, c)) {
                        k++;
                        System.out.println("(" + a + "," + b + "," + c + ")");
                    }
                }

            }
        }
        System.out.println(k);
    }

    static boolean pythagoraTheorem(int a, int b, int c) {
        return a * a + b * b == c * c;
    }

    static void collatz(int n) {
        int steps = 0;
        while (n != 1) {
            if (n % 2 == 0) {
                n /= 2;
            } else {
                n = n * 3 + 1;
            }
            steps++;
        }
        System.out.println(steps);
    }

    public static void main(String[] args) {
        inInterval(1, 2, 3);
        inInterval(2, 1, 3);

        acelasiSemn(1, 2);
        acelasiSemn(-1, 2);
        acelasiSemn(-2, -3);

        //pythagoreanTriplets();

        collatz(8);
        collatz(9);
        collatz(19);
        collatz(20);

    }
}
