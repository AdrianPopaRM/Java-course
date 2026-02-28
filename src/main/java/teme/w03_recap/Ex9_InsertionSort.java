package teme.w03_recap;

import java.util.Arrays;

class Ex9_InsertionSort {

    /**
     * Receives an array and sorts it in place, using Insertion sort algorithm
     */
    static void sort(int[] array) {
        int length = array.length;
        int[] intermediarArr = Arrays.copyOf(array, length);
        int i = 0;
        int index = -1;

        while (i < length) {

            int bigElem = Integer.MIN_VALUE;
            for (i = 0; i < length; i++) {

                if (bigElem <= intermediarArr[i]) {
                    bigElem = intermediarArr[i];
                    index = i;
                }
                if (i == length - 1) {
                    if (bigElem != intermediarArr[length - 1]) {
                        intermediarArr[index] = intermediarArr[length - 1];
                        array[length - 1] = bigElem;

                    } else {
                        intermediarArr[index] = bigElem;
                        array[length - 1] = bigElem;
                    }
                    intermediarArr = Arrays.copyOf(intermediarArr, length - 1);
                    length--;
                    i = 0;
                    break;
                }
            }
        }
    }

    /**
     * Some manual tests
     */
    public static void main(String[] args) {
        testSort(new int[]{});
        testSort(new int[]{1});
        testSort(new int[]{2, 1});
        testSort(new int[]{1, 2, 3});
        testSort(new int[]{1, 3, 2});
        testSort(new int[]{5, 2, 3, 1, 4});
        testSort(new int[]{6, 5, 4, 3, 2, 1});
    }

    //helper function for main
    private static void testSort(int[] arr) {
        String contentBeforeSort = Arrays.toString(arr);
        sort(arr);
        System.out.println("Sorting " + contentBeforeSort + " => " + Arrays.toString(arr));
    }
}
