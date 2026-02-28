package teme.w10_recap;

import java.util.Arrays;
import java.util.Scanner;

public class ReversedGuess {
    private static boolean compWins;
    private static boolean compLoses;
    private static int noOfTriesLeft = 7;
    private static boolean cheater;

    public static void main(String[] args) {
        System.out.println("Choose a number between 1 and 100, and the computer will try to guess it.");

        while (!compWins && !compLoses) {
            displayGuessingNumber(getIntArrayOf100(), 1, 100);
        }

        displayWhoWon();

        caughtCheater();
    }

    private static void displayGuessingNumber(int[] numbers, int leftIdx, int rightIdx) {
        int middleIdx = (leftIdx + rightIdx) / 2;
        int guessingNumber = Arrays.binarySearch(numbers, leftIdx, rightIdx, middleIdx) + 1;
        System.out.println("Is this the right number? " + guessingNumber);

        while (guessingNumber >= 0 && noOfTriesLeft > 0 && !compWins && !compLoses) {
            String lowOrHighStr = getLowOrHighStr().toLowerCase();

            switch (lowOrHighStr) {
                case "y": {
                    compWins = true;
                    break;
                }
                case "l": {
                    noOfTriesLeft--;
                    rightIdx = middleIdx;
                    displayGuessingNumber(numbers, leftIdx, rightIdx);
                    break;
                }
                case "h": {
                    noOfTriesLeft--;
                    leftIdx = middleIdx;
                    displayGuessingNumber(numbers, leftIdx, rightIdx);
                    break;
                }
            }
        }

        if (guessingNumber < 0) {
            cheater = true;
            compWins = true;
        }

        if (noOfTriesLeft < 1) {
            compLoses = true;
        }
    }

    private static int[] getIntArrayOf100() {
        int[] numbers = new int[100];

        //make an array from 1 to 100
        for (int i = 0; i < 100; i++) {
            numbers[i] = i + 1;
        }

        return numbers;
    }

    private static String getLowOrHighStr() {
        Scanner scan = new Scanner(System.in);
        String lowOrHighStr;

        while (true) {
            String word = scan.nextLine();
            lowOrHighStr = word;
            if (word.equalsIgnoreCase("y")
                    || word.equalsIgnoreCase("h")
                    || word.equalsIgnoreCase("l")) {
                break;
            } else {
                System.out.println("Not a valid answer. Choose 'l' for lower, " +
                        "'h' for higher or 'y' if guessed correctly.");
            }
        }

        return lowOrHighStr;
    }

    private static void displayWhoWon() {
        if (compWins) {
            System.out.println("The computer wins!");
        } else if (compLoses) {
            System.out.println("You win!");
        }
    }

    private static void caughtCheater() {
        if (cheater) {
            System.err.println("You are cheating!");
        }
    }
}
