package teme.w03_recap;

import java.util.Arrays;

class Ex11_MergeSort {

    static int[] sort(int[] array) {
        int lowIdx = 0;
        int highIdx = array.length - 1;

        int mediumIdx = (lowIdx + highIdx) / 2;
        //System.out.println("med: " + mediumIdx);
        int[] leftArr = Arrays.copyOf(array, mediumIdx + 1);
        //System.out.println("left: " + Arrays.toString(leftArr));
        int[] rightArr = Arrays.copyOfRange(array, mediumIdx + 1, highIdx + 1);
        //System.out.println("right: " + Arrays.toString(rightArr));
        if (lowIdx != mediumIdx) {
            sort(leftArr);
        }
        if ((mediumIdx + 1) != highIdx) {
            sort(rightArr);
        }


        //System.out.println("rL: " + Arrays.toString(result));
        //System.out.println("rF: " + Arrays.toString(result));
        return array;
    }


    public static void main(String[] args) {
        //testSort(new int[]{});
        //testSort(new int[]{1});
        //testSort(new int[]{1, 2});
        //testSort(new int[]{2, 1});
        //testSort(new int[]{1, 3, 2});
        //testSort(new int[]{1, 3, 2, 4});
        //testSort(new int[]{3, 4, 1, 2});
        //testSort(new int[]{4, 3, 2, 1});
        testSort(new int[]{5, 3, 4, 2, 1, 6});
        //testSort(new int[]{2, 1, 3, 1, 3, 2});
    }

    private static void testSort(int[] arr) {
        System.out.println("Sorting " + Arrays.toString(arr) + " => " + Arrays.toString(sort(arr)));
    }
}
