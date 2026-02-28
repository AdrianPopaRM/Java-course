package teme.w01_intro;

import java.util.Scanner;

public class FinalPrice {

    static double getTotalPrice(int units, double price) {
        int caseA = (units % 2 == 0) ? (units / 2) : 0;
        int caseB = (units % 2 != 0) ? (units - 1) / 2 : 0;
        double priceA = caseA * price + caseA * price / 2;
        double priceB = units != 0 ? (caseB * price + caseB * price / 2 + price) : 0;

        return priceA > priceB ? priceA : (priceB > priceA ? priceB : 0);
    }

    public static void main(String[] args) {

        Scanner myScanner = new Scanner(System.in);

        System.out.println("Enter unit price: ");
        double price = myScanner.nextDouble();

        System.out.println("Enter number of units: ");
        int units = myScanner.nextInt();

        System.out.println("Total price to pay is: " + getTotalPrice(units, price));
    }
}
