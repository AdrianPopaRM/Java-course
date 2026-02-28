package teme.w02_flow;

class Ex7_CheckArrayIsSorted {

    /**
     * @param arr - array of numbers to be sorted (given as varargs here, for easier testing)
     * @return true if array is sorted in ascending order, false otherwise
     */
    static boolean isSorted(int[] arr) {
        //TODO
        for (int i = 1; i <= arr.length - 1; i++) {
            int newNumber = arr[i];
            //System.out.println("i => " + i + ": " + arr[i]);
            //System.out.println("i-1 => " + (i-1) + ": " + arr[i - 1]);

            if (newNumber < arr[i - 1]) {
                return false;
            }
        }
        return true;
    }

    public static void main(String[] args) {
        System.out.println(isSorted(new int[]{}));
        System.out.println(isSorted(new int[]{1}));
        System.out.println(isSorted(new int[]{1, 1, 2}));
        System.out.println(isSorted(new int[]{1, 2, 3, 5}));
        System.out.println(isSorted(new int[]{1, 2, 4, 3, 5}));
    }
}
