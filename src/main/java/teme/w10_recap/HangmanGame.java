package teme.w10_recap;

import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;
import java.util.concurrent.ThreadLocalRandom;
import java.util.stream.Collectors;

public class HangmanGame {
    private static int charsToGuess;
    private static List<Character> usedChars = new ArrayList<>();

    public static void main(String[] args) {
        guessTheWord(getSecretWord());
    }

    private static String getDifficulty() {
        Scanner scan = new Scanner(System.in);
        String difficulty = "";
        System.out.println("Choose difficulty: e for easy, m for medium and h for hard.");

        while (true) {
            difficulty = scan.nextLine();
            if (difficulty.equalsIgnoreCase("e")
                    || difficulty.equalsIgnoreCase("m")
                    || difficulty.equalsIgnoreCase("h")) {
                break;
            } else {
                System.out.println("Choose again: e for easy, m for medium and h for hard.");
            }
        }

        return difficulty;
    }

    private static String readFromUser() {
        System.out.println("Choose a letter or the right word\n");
        String guessingChar = "";

        try {
            Scanner scan = new Scanner(System.in);
            guessingChar = scan.nextLine().toLowerCase();
            if (guessingChar.charAt(0) == 32) {
                readFromUser();
            }
        } catch (StringIndexOutOfBoundsException e) {
            readFromUser();
        }

        return guessingChar;
    }

    private static void guessTheWord(String secretWord) {
        char[] secretWordArr = secretWord.toCharArray();
        int noOfTries = 7;
        char[] wordToGuess = prepareWordForGuessing(secretWord);

        System.out.println(wordToGuess);
        System.out.println("\nYou have to guess " + charsToGuess + " letters.");

        while (noOfTries >= 1) {
            boolean letterGuessed = false;
            boolean letterUsed = false;
            String guessingChar = readFromUser();

            for (char letter : usedChars) {
                if (guessingChar.length() == 1 && letter == guessingChar.charAt(0)) {
                    System.out.println("Choose another letter, this one '"
                            + guessingChar + "' is already used.");
                    letterUsed = true;
                    break;
                }
            }

            //if the letter is already used, return to the while loop - line 46
            if (letterUsed) {
                continue;
            }

            for (int i = 1; i < secretWordArr.length - 1; i++) {
                if (guessingChar.charAt(0) == secretWordArr[i]) {
                    wordToGuess[i] = guessingChar.charAt(0);
                    letterGuessed = true;
                    charsToGuess--;
                }
            }

            if (guessingChar.equalsIgnoreCase(secretWord)) {
                System.out.println("\nCongrats! You win! The word was: " + secretWord);
                break;
            } else if (charsToGuess == 0) {
                System.out.println("\nCongrats! You win! The word was: " + secretWord);
                break;
            }

            System.out.println(wordToGuess);

            if (!letterGuessed) {
                noOfTries--;
                usedChars.add(guessingChar.charAt(0));
                System.out.println("\nLetters used: " + usedChars);
                System.out.println("Try again. You have " + noOfTries + " tries left!");
            }
        }

        if (noOfTries < 1) {
            System.out.println("\nGame Over! You lost!");
            System.out.println("The secret word was: " + secretWord);
        }
    }

    private static char[] prepareWordForGuessing(String secretWord) {
        char[] secretWordArr = secretWord.toCharArray();
        char[] wordToGuess = new char[secretWord.length()];
        int sizeWord = secretWord.length() - 1;

        //adding the first and last chars to the usedChars list
        wordToGuess[0] = secretWord.charAt(0);
        wordToGuess[sizeWord] = secretWord.charAt(sizeWord);
        usedChars.add(wordToGuess[0]);
        usedChars.add(wordToGuess[sizeWord]);

        //preparing the word and put first and last char inside the word if found again
        for (int i = 1; i < sizeWord; i++) {
            if (secretWordArr[i] == wordToGuess[0]) {
                wordToGuess[i] = wordToGuess[0];
                charsToGuess--;
            } else if (secretWordArr[i] == wordToGuess[sizeWord]) {
                charsToGuess--;
                wordToGuess[i] = wordToGuess[sizeWord];
            } else {
                wordToGuess[i] = '_';
            }
        }

        return wordToGuess;
    }

    private static String getSecretWord() {
        String path = "D:\\Workspace\\teme_cristian_rotariu\\curs\\enunturi_teme\\resources\\words_ro_big.txt";
        String secretWord = "";

        try (BufferedReader in = new BufferedReader(new FileReader(path))) {
            String difficulty = getDifficulty();
            if (difficulty.equalsIgnoreCase("e")) {
                int randomNumber = ThreadLocalRandom.current().nextInt(1, 6473);
                secretWord = in.lines().skip(randomNumber - 1).limit(1).collect(Collectors.joining());
            } else if (difficulty.equalsIgnoreCase("m")) {
                int randomNumber = ThreadLocalRandom.current().nextInt(6473, 40539);
                secretWord = in.lines().skip(randomNumber - 1).limit(1).collect(Collectors.joining());
            } else {
                int randomNumber = ThreadLocalRandom.current().nextInt(40539, 50743);
                secretWord = in.lines().skip(randomNumber - 1).limit(1).collect(Collectors.joining());
            }
            charsToGuess = secretWord.length() - 2;
        } catch (IOException e) {
            System.err.println("Exception: " + e);
        }

        return secretWord;
    }
}
