package teme.w02_flow;

import java.util.Arrays;

class Ex9_ReverseArray {

    static String[] reversedCopy(String[] arr) {
        //TODO
        String[] reversedArr = new String[arr.length];
        int j = 0;
        for (int i = arr.length - 1; i >= 0; i--) {
            reversedArr[j] = arr[i];
            j++;
        }
        return reversedArr;
    }

    static void reverse(String[] arr) {
        //TODO
        //fara swapPositions
        /*String[] newArr = reversedCopy(arr);
        for (int i = 0; i <= arr.length - 1; i++) {
            arr[i] = newArr[i];
        }*/

        //varianta cu swapPositions si fara temporary array
        int i = 0;
        int j = arr.length - 1;

        while (i <= (arr.length - 1) / 2 && j >= (arr.length - 1) / 2) {
            swapPositions(arr, i, j);
            i++;
            j--;
        }

    }

    //helper method - swaps the elements at 2 given indices, in an array
    static void swapPositions(String[] arr, int i, int j) {
        //TODO
        String savedElement = "";
        if (i <= (arr.length - 1) / 2 && j >= (arr.length - 1) / 2) {
            savedElement = arr[i];
            arr[i] = arr[j];
            arr[j] = savedElement;

        }
    }

    public static void main(String[] args) {
        String[] arr = {"aa", "bb", "cc", "dd", "ee"};
        //String[] arr = {"aa", "bb", "cc", "dd", "ee", "ff"};
        System.out.println("initial:  " + Arrays.toString(arr));

        System.out.println("a reversed copy: " + Arrays.toString(reversedCopy(arr)));

        System.out.println("initial after making the copy (should be unchanged): " + Arrays.toString(arr));

        reverse(arr);
        System.out.println("initial after reverse(): " + Arrays.toString(arr));
    }
}
