package teme.w10_recap;

import java.util.Scanner;

public class CaesarCipher {
    private static String encryptedMessage;
    private static int shiftedValue;

    public static void main(String[] args) {
        encrypt();

        decrypt();
    }

    private static void encrypt() {
        String message = getEncryptOrDecryptMessage();

        if (message.equalsIgnoreCase("encrypt")) {
            String text = getEncryptText();
            shiftedValue = getShiftValue();
            encryptedMessage = encryptText(text, shiftedValue);
            System.out.println("\nEncrypted text is:\n" + encryptedMessage);
        }
    }

    private static void decrypt() {
        Scanner scan = new Scanner(System.in);
        String message = getEncryptOrDecryptMessage();

        if (message.equalsIgnoreCase("decrypt")) {
            System.out.println("Do you want to decrypt the previously encrypted text " +
                    "or decrypt a new text? Write prev for first option or new for second option.");
            while (true) {
                message = scan.nextLine();
                if (message.equalsIgnoreCase("prev")) {
                    System.out.println("\nDecrypted text is:\n" + decryptText(encryptedMessage, shiftedValue));
                    break;
                } else if (message.equalsIgnoreCase("new")) {
                    String text = getDecryptText();
                    int shiftValue = getShiftValue();
                    System.out.println("\nDecrypted text is:\n" + decryptText(text, shiftValue));
                    break;
                } else System.err.println("Write again! Write prev or new.");
                ;
            }
        }


    }

    private static String getEncryptOrDecryptMessage() {
        Scanner scan = new Scanner(System.in);
        String message;
        System.out.println("Choose encrypt or decrypt. Write it down: ");

        while (true) {
            message = scan.nextLine();
            if (message.equalsIgnoreCase("encrypt")
                    || message.equalsIgnoreCase("decrypt")) {
                break;
            } else {
                System.err.println("Write again please! Must be encrypt or decrypt.");
            }
        }

        return message;
    }

    private static String getEncryptText() {
        System.out.println("Write a text for me to encrypt: ");
        Scanner scan = new Scanner(System.in);
        String textToEncrypt = scan.nextLine();
        return textToEncrypt;
    }

    private static String getDecryptText() {
        System.out.println("Write a text for me to decrypt: ");
        Scanner scan = new Scanner(System.in);
        String textToEncrypt = scan.nextLine();
        return textToEncrypt;
    }

    private static int getShiftValue() {
        System.out.println("Write a positive number, between 1 and 25, to encrypt the text: ");
        Scanner scan = new Scanner(System.in);
        int shiftValue;

        while (true) {
            try {
                String word = scan.nextLine();
                shiftValue = Integer.parseInt(word);
                if (shiftValue < 1) {
                    throw new NegativeNumberException(shiftValue);
                } else if (shiftValue > 25) {
                    throw new NumberTooBigException(shiftValue);
                }
                break;
            } catch (NumberFormatException e) {
                System.err.println("Not a valid number! Please write again. " + e);
            } catch (NegativeNumberException e) {
                System.err.println("Negative number! Please write again. " + e);
            } catch (NumberTooBigException e) {
                System.err.println("Number too big! Please write again. " + e);
            }
        }
        return shiftValue;
    }

    private static String encryptText(String text, int shiftingValue) {
        char[] textToChars = text.toCharArray();
        String encryptedText = "";

        for (char c : textToChars) {
            int ascii = c;

            if (ascii >= 97 && ascii <= 122) {
                int newChar = ascii + shiftingValue;
                if (newChar >= 97 && newChar <= 122) {
                    encryptedText += (char) newChar;
                } else {
                    encryptedText += (char) (newChar - 122 + 96);
                }
            } else if (ascii >= 65 && ascii <= 90) {
                int newChar = ascii + shiftingValue;
                if (newChar >= 65 && newChar <= 90) {
                    encryptedText += (char) newChar;
                } else {
                    encryptedText += (char) (newChar - 90 + 64);
                }
            } else encryptedText += (char) ascii;
        }

        return encryptedText;
    }

    private static String decryptText(String text, int shiftingValue) {
        char[] textToChars = text.toCharArray();
        String decryptedText = "";

        for (char c : textToChars) {
            int ascii = c;

            if (ascii >= 97 && ascii <= 122) {
                int newChar = ascii - shiftingValue;
                if (newChar >= 97 && newChar <= 122) {
                    decryptedText += (char) newChar;
                } else {
                    decryptedText += (char) (newChar + 26);
                }
            } else if (ascii >= 65 && ascii <= 90) {
                int newChar = ascii - shiftingValue;
                if (newChar >= 65 && newChar <= 90) {
                    decryptedText += (char) newChar;
                } else {
                    decryptedText += (char) (newChar + 26);
                }
            } else decryptedText += (char) ascii;
        }

        return decryptedText;
    }
}

class NegativeNumberException extends Exception {
    public NegativeNumberException(int value) {
        super("Value " + value + " is negative.");
    }
}

class NumberTooBigException extends Exception {
    public NumberTooBigException(int value) {
        super("Value " + value + " is too big.");
    }
}
