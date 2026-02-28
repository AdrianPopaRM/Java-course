package teme.w02_flow;

public class ExClasaArr1 {
    public static void main(String[] args) {

        int[] numbers = {1, 2, 3, 4, 7, 9};
        int[] numbers2 = {1, 3, 5};

        checkEvenNumbers(numbers);
        checkEvenNumbers(numbers2);
        printEvenNumbers(numbers);
    }

    static void checkEvenNumbers(int[] numbers) {
        for (int i = 0; i < numbers.length; i++) {
            if (numbers[i] % 2 == 0) {
                System.out.println("true");
                break;
            }
        }
    }

    static void printEvenNumbers(int[] numbers) {
        for (int i = 0; i < numbers.length; i++) {
            if (numbers[i] % 2 == 0) {
                System.out.println(numbers[i]);
            }
        }
    }
}
