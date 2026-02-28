package teme.w02_flow;

import java.util.Scanner;

public class Ex22Clasa {
    public static void main(String[] args) {
        versiunea2();
    }

    static void versiunea2() {
        Scanner sc = new Scanner(System.in);
        double suma = 0;
        int contor = 0;

        while (true) {
            double x = sc.nextDouble();
            if (x == 0) {
                break;
            }
            suma += x;
            contor += 1;
        }
        double media = suma / (contor - 1);

        System.out.println("Suma este: " + suma);
        System.out.println("Media este: " + media);

    }

    static void versiunea1() {
        Scanner sc = new Scanner(System.in);
        double x;
        double suma = 0;
        int contor = 0;

        do {
            x = sc.nextDouble();
            System.out.println("x: " + x);
            suma += x;
            contor += 1;

        } while (x != 0);

        double media = suma / (contor - 1);

        System.out.println("Suma este: " + suma);
        System.out.println("Media este: " + media);
    }
}
