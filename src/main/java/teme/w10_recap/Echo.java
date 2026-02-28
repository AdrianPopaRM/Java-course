package teme.w10_recap;

import java.util.Scanner;

public class Echo {
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);

        while (true) {
            System.out.println("Enter a string value: ");
            String value = in.nextLine();
            if (value.equalsIgnoreCase("exit")) {
                break;
            }
            System.out.println(value);
            System.out.println(value.toUpperCase());
            System.out.println(value.toLowerCase());
        }
        in.close();
    }
}
