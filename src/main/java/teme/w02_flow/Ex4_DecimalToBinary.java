package teme.w02_flow;

class Ex4_DecimalToBinary {

    static String decimalToBinary(int n) {

        //TODO: your code here!
        String numar = "";

        int restul;
        //System.out.println("restul: " + restul);

        if (n < 1) {
            return "0";
        } else if (n == 1) return "1";

        while (n >= 1) {
            restul = n % 2;
            numar += String.valueOf(restul);
            n = n / 2;
        }

        String realValue = "";
        for (int i = numar.length() - 1; i >= 0; i--) {
            realValue = realValue + numar.charAt(i);
        }

        return realValue;
    }

    /**
     * Just for manual testing
     */
    public static void main(String[] args) {
        System.out.println(decimalToBinary(0));
        System.out.println(decimalToBinary(1));
        System.out.println(decimalToBinary(2));
        System.out.println(decimalToBinary(3));
        System.out.println(decimalToBinary(4));
        System.out.println(decimalToBinary(10));
    }
}
