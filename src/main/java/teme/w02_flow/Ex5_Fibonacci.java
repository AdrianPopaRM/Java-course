package teme.w02_flow;

import java.util.Arrays;

import static teme.util.TimeUtil.timeIt;

class Ex5_Fibonacci {

    static int fibonacci(int n) {
        //TODO
        if (n == 0) {
            return 0;
        }
        if (n == 1) {
            return 1;
        }

        if (n >= 2) {
            return fibonacci(n - 1) + fibonacci(n - 2);
        }

        return -1;
    }

    static int[] fibonacciSequence(int n) {
        //TODO
        int[] array = new int[n + 1];

        if (n == 0) {
            array[n] = 0;
        }
        if (n >= 1) {
            for (int i = 0; i <= n; i++) {

                int x = fibonacci(i);
                //System.out.println("x = " + x);
                array[i] = x;
            }
        }

        return array;
    }

    public static void main(String[] args) {
        System.out.println("fibonacci(0) = " + fibonacci(0));
        System.out.println("fibonacci(1) = " + fibonacci(1));
        System.out.println("fibonacci(2) = " + fibonacci(2));
        System.out.println("fibonacci(3) = " + fibonacci(3));
        System.out.println("fibonacci(4) = " + fibonacci(4));
        System.out.println("fibonacci(10) = " + fibonacci(10));
        System.out.println("fibonacci(20) = " + fibonacci(20));

        System.out.println("\nfibonacciSequence(0): " + Arrays.toString(fibonacciSequence(0)));
        System.out.println("fibonacciSequence(1): " + Arrays.toString(fibonacciSequence(1)));
        System.out.println("fibonacciSequence(5): " + Arrays.toString(fibonacciSequence(5)));
        System.out.println("fibonacciSequence(25): " + Arrays.toString(fibonacciSequence(25)));

        System.out.println("--- EXECUTION TIMES FOR: fibonacci() --- ");
        for (int i = 20; i <= 46; i += 2) { //TODO: increase max limit (to like 100) if you think your code is fast enough!
            final int n = i;
            timeIt("fibonacci(" + i + ")", () -> fibonacci(n));
        }
        System.out.println("--- EXECUTION TIMES FOR: fibonacciSequence() --- ");
        for (int i = 20; i <= 46; i += 2) { //TODO: increase max limit (to like 100) if you think your code is fast enough!
            final int n = i;
            timeIt("fibonacciSequence(" + i + ")", () -> fibonacciSequence(n));
        }
    }
}
