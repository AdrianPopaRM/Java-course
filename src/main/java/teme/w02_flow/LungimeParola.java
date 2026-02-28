package teme.w02_flow;

import java.util.Scanner;

public class LungimeParola {

    public static void main(String[] args) {

        System.out.println("Introdu un cuvant: ");

        Scanner sc = new Scanner(System.in);
        String cuvant = sc.nextLine();

        System.out.println("Ai introdus: " + cuvant);

        if (3 <= cuvant.length() && cuvant.length() <= 8) {
            System.out.println("Cuvantul este valid");
        } else if (cuvant.length() < 3) {
            System.out.println("Cuvantul este prea scurt");
        } else {
            System.out.println("Cuvantul este prea lung");
        }
    }
}
