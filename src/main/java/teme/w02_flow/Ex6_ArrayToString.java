package teme.w02_flow;

class Ex6_ArrayToString {

    static String arrayToString(double[] array) {
        //TODO
        String newArr = "[";

        if (array.length == 0) {
            return "[]";
        }

        for (int i = 0; i <= array.length - 1; i++) {

            String numberFormat = String.format("%.2f", array[i]);
            if (i == array.length - 1) {
                return newArr = newArr + numberFormat + "]";
            }
            newArr = newArr + numberFormat + ", ";
        }

        return "?";
    }

    public static void main(String[] args) {
        System.out.println(arrayToString(new double[]{}));
        System.out.println(arrayToString(new double[]{1.1, 2.345, 3.0}));
    }
}
