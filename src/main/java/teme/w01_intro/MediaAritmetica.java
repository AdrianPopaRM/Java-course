package teme.w01_intro;

import java.util.Scanner;

public class MediaAritmetica {
    static double myAverage(double a, double b, double c) {
        double mySum = a + b + c;
        double myAverage = mySum / 3;
        return myAverage;
    }

    public static void main(String[] args) {
        Scanner myNumbers = new Scanner(System.in);

        System.out.println("Enter 3 numbers: ");

        double a = myNumbers.nextDouble();
        double b = myNumbers.nextDouble();
        double c = myNumbers.nextDouble();

        System.out.println("Numerele alese sunt: " + a + ", "
                + b + " si " + c + ". Iar media aritmetica este: " + myAverage(a, b, c));


    }
}
