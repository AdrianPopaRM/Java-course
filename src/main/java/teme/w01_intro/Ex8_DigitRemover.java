package teme.w01_intro;

class Ex8_DigitRemover {

    static int removeMiddleDigit(int n) {
        //todo: your code here!
        int valueNum = (10000 <= n) ? ((n <= 99999) ? n : -1) : -1;
        int firstGroup = valueNum / 1000;
        int secondGroup = valueNum % 1000;
        int thirdGroup = secondGroup % 100;
        int finalNum = firstGroup * 100 + thirdGroup;
        return finalNum;
    }

    //manual tests
    public static void main(String[] args) {
        //invalid:
        System.out.println("removeMiddleDigit(123)    = " + removeMiddleDigit(123));
        System.out.println("removeMiddleDigit(-12345) = " + removeMiddleDigit(-12345));
        System.out.println("removeMiddleDigit(9999)   = " + removeMiddleDigit(9999));
        System.out.println("removeMiddleDigit(100000) = " + removeMiddleDigit(100000));
        //valid:
        System.out.println("removeMiddleDigit(12345)  = " + removeMiddleDigit(12345));
    }
}

