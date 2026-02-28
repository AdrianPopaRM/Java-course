package teme.w03_recap;

import java.util.Arrays;

class Ex10_MergeSortedArrays {

    static int[] merge(int[] arr1, int[] arr2) {
        // M-am folosit de rezolvarea ex9 si l-am modificat ca sa imi returneze un array sortat

        int newLength = arr1.length + arr2.length;
        int[] array = Arrays.copyOf(arr1, newLength);

        for (int i = 0; i < arr2.length; i++) {
            array[arr1.length + i] = arr2[i];
        }

        return sort(array);
    }

    static int[] sort(int[] array) {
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
        return array;
    }

    /**
     * Some manual tests:
     */
    public static void main(String[] args) {
        testMerge(new int[]{}, new int[]{});

        testMerge(new int[]{}, new int[]{1});
        testMerge(new int[]{1}, new int[]{});

        testMerge(new int[]{1, 2}, new int[]{});
        testMerge(new int[]{}, new int[]{1, 2});

        testMerge(new int[]{1}, new int[]{2});
        testMerge(new int[]{2}, new int[]{1});

        testMerge(new int[]{3}, new int[]{1, 2});
        testMerge(new int[]{1, 2, 4}, new int[]{3});

        testMerge(new int[]{1, 3, 5}, new int[]{2, 4});
        testMerge(new int[]{1, 3, 5}, new int[]{0, 2, 4, 6});

        testMerge(new int[]{1, 2, 3}, new int[]{1, 2, 3});
    }

    private static void testMerge(int[] arr1, int[] arr2) {
        System.out.println("merging: " + Arrays.toString(arr1) + " + " + Arrays.toString(arr2) +
                " => " + Arrays.toString(merge(arr1, arr2)));
    }
}
