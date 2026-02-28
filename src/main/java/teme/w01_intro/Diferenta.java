package teme.w01_intro;

import java.util.Scanner;

public class Diferenta {
    static int theDifference(int a, int b) {
        int c = a - b;
        return c;
    }

    public static void main(String[] args) {
        Scanner myNumbers = new Scanner(System.in);
        System.out.println("Enter 2 numbers: ");

        int a = myNumbers.nextInt();
        int b = myNumbers.nextInt();

        System.out.println("Numerele alese sunt:" + a + " si "
                + b + ". Iar diferenta lor este: " + theDifference(a, b));

    }
}
