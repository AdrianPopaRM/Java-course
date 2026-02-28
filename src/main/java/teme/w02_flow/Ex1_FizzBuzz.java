package teme.w02_flow;

class Ex1_FizzBuzz {

    static String fizzBuzz(int i) {
        //TODO
        String fiz = "fizz";
        String buz = "buzz";
        String fizbuz = "fizzbuzz";
        String number = String.valueOf(i);

        if (i % 3 == 0 && i % 5 == 0) {
            return fizbuz;
        }
        if (i % 3 == 0) {
            return fiz;
        }
        if (i % 5 == 0) {
            return buz;
        }

        return number;
    }

    static void printAllFizzBuzzUpTo(int n) {
        //TODO
        for (int j = 1; j <= n; j++) {
            System.out.println(fizzBuzz(j));
        }
    }


    public static void main(String[] args) {
        System.out.println(" 2 -> " + fizzBuzz(2));
        System.out.println(" 6 -> " + fizzBuzz(6));
        System.out.println("10 -> " + fizzBuzz(10));
        System.out.println("30 -> " + fizzBuzz(30));

        System.out.println("\nAll up to 20:");
        printAllFizzBuzzUpTo(20);
    }
}
