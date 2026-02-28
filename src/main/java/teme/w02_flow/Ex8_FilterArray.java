package teme.w02_flow;

import java.util.Arrays;

class Ex8_FilterArray {

    static int[] onlyOdd(int[] array) {

        //TODO: your code here
        int[] noNumber = {};
        if (array.length == 0) {
            return noNumber;
        }

        if (array.length == 1 && array[0] % 2 == 0) {
            return noNumber;
        }

        int j = 0;

        for (int i = 0; i < array.length; i++) {
            if (array[i] % 2 == 1) {
                j++;
            }
        }

        int[] oddArr = new int[j];
        int k = 0;

        for (int i = 0; i < array.length; i++) {
            if (array[i] % 2 == 1) {
                oddArr[k] = array[i];
                k++;
            }
        }

        return oddArr;
    }

    public static void main(String[] args) {
        System.out.println(
                Arrays.toString(
                        onlyOdd(new int[]{1, 2, 3, 4, 5})));
    }
}
