package teme.w03_recap;

import java.util.Arrays;

class Ex1_ArrayOperations {

    static int[] append(int[] array, int elem) {
        int[] result = Arrays.copyOf(array, array.length + 1);
        result[result.length - 1] = elem;
        return result;
    }

    static int[] removeLast(int[] array) {
        int newLength = array.length > 0 ? array.length - 1 : 0;
        return Arrays.copyOf(array, newLength);
    }

    static int[] concat(int[] array1, int[] array2) {
        int newLength = array1.length + array2.length;
        int[] result = Arrays.copyOf(array1, newLength);
        for (int i = 0; i < array2.length; i++) {
            result[array1.length + i] = array2[i];
        }
        return result;
    }

    static boolean contains(int[] array, int elem) {
        for (int c : array) {
            if (c == elem) {
                return true;
            }
        }
        return false;
    }

    static int indexOf(int[] array, int elem) {
        for (int i = 0; i < array.length; i++) {
            if (elem == array[i]) {
                return i;
            }
        }
        return -1;
    }

    static int lastIndexOf(int[] array, int elem) {
        for (int i = array.length - 1; i >= 0; i--) {
            if (elem == array[i]) {
                return i;
            }
        }
        return -1;
    }

    static int[] filterPositives(int[] array) {
        int[] result = new int[array.length];
        int positiveCounter = 0;
        for (int elem : array) {
            if (elem > 0) {
                result[positiveCounter] = elem;
                positiveCounter++;
            }
        }
        return Arrays.copyOf(result, positiveCounter);
    }


    //some manual tests
    public static void main(String[] args) {
        System.out.println(Arrays.toString(append(new int[]{1, 2, 3}, 4)));
        System.out.println(Arrays.toString(removeLast(new int[]{1, 2, 3})));
        System.out.println(Arrays.toString(concat(new int[]{1, 2, 3}, new int[]{4, 5, 6})));

        System.out.println(contains(new int[]{1, 2, 3}, 7));
        System.out.println(contains(new int[]{1, 2, 3}, 2));

        System.out.println(indexOf(new int[]{10, 20, 30, 20}, 20));
        System.out.println(indexOf(new int[]{10, 20, 30, 20}, 70));

        System.out.println(lastIndexOf(new int[]{10, 20, 30, 20}, 20));
        System.out.println(lastIndexOf(new int[]{10, 20, 30, 20}, 70));

        System.out.println(Arrays.toString(filterPositives(new int[]{10, -20, 30, -40, 50})));
    }
}
