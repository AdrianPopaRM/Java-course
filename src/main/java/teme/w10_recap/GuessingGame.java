package teme.w10_recap;

import java.util.Scanner;

public class GuessingGame {
    public static void main(String[] args) {
        int secretNumber = (int) (Math.random() * 100);
        int noOfTrys = 7;

        System.out.println("Guess the number: ");
        Scanner in = new Scanner(System.in);
        do {
            int number = in.nextInt();
            if (number == secretNumber) {
                System.out.println("Congrats, you guesses correct!");
                break;
            } else if (number > secretNumber) {
                noOfTrys--;
                System.out.println("Secret number is LOWER. Number of tries left: " + noOfTrys);
            } else if (number < secretNumber) {
                noOfTrys--;
                System.out.println("Secret number is HIGHER. Number of tries left: " + noOfTrys);
            }
        } while (noOfTrys != 0);

        if (noOfTrys == 0) {
            System.out.println("You lost! The number was: " + secretNumber);
        }
        in.close();
    }
}
